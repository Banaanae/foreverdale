package com.banaanae.foreverdale.titan.crypto.pepper;

import com.banaanae.foreverdale.logic.server.LogicConfig;
import com.banaanae.foreverdale.titan.ArrayUtils;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.crypto.StreamEncrypter.Encrypter;
import com.iwebpp.crypto.TweetNacl;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HexFormat;

public class PepperEncrypter implements Encrypter {
    byte[] server_public_key;
    byte[] client_private_key;
    byte[] client_public_key;
    byte[] session_key;
    Nonce decryptNonce;
    Nonce encryptNonce;
    byte[] shared_encryption_key;
    Nonce nonce;
    byte[] s;

    public PepperEncrypter() {
        SecureRandom sr = new SecureRandom();

        server_public_key = HexFormat.of().parseHex(LogicConfig.Crypto.Pepper.SERVER_PUBLIC_KEY);
        client_private_key = HexFormat.of().parseHex(LogicConfig.Crypto.Pepper.CLIENT_SECRET_KEY);
        client_public_key = new byte[32];
        TweetNacl.crypto_scalarmult_base(client_public_key, client_private_key);
        encryptNonce = new Nonce(new byte[24], null, null);
        sr.nextBytes(encryptNonce.nonce);
        shared_encryption_key = new byte[32];
        sr.nextBytes(shared_encryption_key);
        s = new byte[32];
    }

    @Override
    public byte[] decrypt(int type, byte[] bytes) {
        if (type == 10100) {
            return bytes;
        } else if (type == 10101) {
            if (!Arrays.equals(Arrays.copyOfRange(bytes, 0, 32), client_public_key))
                Debugger.error("Client public key mismatch");

            bytes = Arrays.copyOfRange(bytes, 32, bytes.length);
            nonce = new Nonce(null, client_public_key, server_public_key);
            TweetNacl.crypto_box_beforenm(s, server_public_key, client_private_key);

            byte[] cpad = new byte[bytes.length + 16];
            System.arraycopy(bytes, 0, cpad, 16, bytes.length);
            byte[] decrypted = new byte[cpad.length];
            int res = TweetNacl.crypto_secretbox_open(decrypted, cpad, cpad.length, nonce.nonce, s);

            if (res != 0)
                Debugger.error("10101: crypto_secretbox_open failed");

            if (!Arrays.equals(Arrays.copyOfRange(decrypted, 32, 56), session_key))
                Debugger.error("LoginMessage SessionKey does not match with server key!");

            decryptNonce = new Nonce(Arrays.copyOfRange(decrypted, 56, 80), null, null);
            return Arrays.copyOfRange(decrypted, 80, decrypted.length);
        } else {
            decryptNonce.increment();

            byte[] cpad = new byte[bytes.length + 16];
            System.arraycopy(bytes, 0, cpad, 16, bytes.length);
            byte[] mpad = new byte[cpad.length];

            int res = TweetNacl.crypto_secretbox_open(mpad, cpad, cpad.length, decryptNonce.nonce, shared_encryption_key);

            if (res != 0)
                Debugger.error(type + ": crypto_secretbox_open failed");

            return Arrays.copyOfRange(mpad, 32, mpad.length);
        }
    }

    @Override
    public byte[] encrypt(int type, byte[] bytes) {
        if (type == 20100) {
            session_key = Arrays.copyOfRange(bytes, 4, 28);
            return bytes;
        } else if (type == 29125) {
            Nonce nonce2 = new Nonce(decryptNonce.nonce, client_public_key, server_public_key);
            bytes = ArrayUtils.concat(ArrayUtils.concat(encryptNonce.nonce, shared_encryption_key), bytes);
            byte[] mpad = new byte[bytes.length + 32]; // crypto_secretbox_ZEROBYTES
            System.arraycopy(bytes, 0, mpad, 32, bytes.length);

            byte[] cpad = new byte[mpad.length];

            TweetNacl.crypto_secretbox(cpad, mpad, mpad.length, nonce2.nonce, s);

            return Arrays.copyOfRange(cpad, 16, // crypto_secretbox_BOXZEROBYTES
                    cpad.length);
        } else {
            encryptNonce.increment();
            byte[] mpad = new byte[bytes.length + 32]; // crypto_secretbox_ZEROBYTES
            System.arraycopy(bytes, 0, mpad, 32, bytes.length);

            byte[] cpad = new byte[mpad.length];

            TweetNacl.crypto_secretbox(cpad, mpad, mpad.length, encryptNonce.nonce, shared_encryption_key);

            return Arrays.copyOfRange(cpad, 16, // crypto_secretbox_BOXZEROBYTES
                    cpad.length);
        }
    }
}
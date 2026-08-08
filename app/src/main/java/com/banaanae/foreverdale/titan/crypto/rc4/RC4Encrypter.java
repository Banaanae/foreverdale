package com.banaanae.foreverdale.titan.crypto.rc4;

import com.banaanae.foreverdale.logic.server.LogicConfig;
import com.banaanae.foreverdale.titan.ArrayUtils;
import java.util.HexFormat;

public class RC4Encrypter {
    byte[] key;
    byte[] nonce;
    RC4 encryptStream;
    RC4 decryptStream;
    
    public RC4Encrypter() {
        this.key = HexFormat.of().parseHex(LogicConfig.Crypto.RC4.KEY);
        this.nonce = HexFormat.of().parseHex(LogicConfig.Crypto.RC4.NONCE);
        byte[] keyNonce = ArrayUtils.concat(key, nonce);
        this.encryptStream = new RC4(keyNonce);
        encryptStream.update(keyNonce);
        decryptStream.update(keyNonce);
    }

    public byte[] decrypt(int type, byte[] bytes) {
        return this.decryptStream.update(bytes);
    }

    public byte[] encrypt(int type, byte[] bytes) {
        return this.encryptStream.update(bytes);
    }
}

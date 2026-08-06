package com.banaanae.foreverdale.titan.crypto;

import com.banaanae.foreverdale.titan.crypto.pepper.PepperEncrypter;
import com.banaanae.foreverdale.titan.enums.CryptoTypes;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.crypto.rc4.RC4Encrypter;

public class StreamEncrypter {
    public PepperEncrypter crypto;
    int cryptoType;

    
    public StreamEncrypter(int type) {
        this.crypto = null;
        this.cryptoType = type;

        this.crypto = new PepperEncrypter();
    }

    public byte[] encrypt(int type, byte[] bytes) {
        return this.crypto.encrypt(type, bytes);
    }

    public byte[] decrypt(int type, byte[] bytes) {
        return this.crypto.decrypt(type, bytes);
    }
}

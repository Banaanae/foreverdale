package com.banaanae.foreverdale.titan.crypto.pepper;

import ove.crypto.digest.Blake2b;

public class Nonce {
    byte[] nonce;

    public Nonce(byte[] nonce, byte[] clientKey, byte[] serverKey) {
        if (clientKey == null) {
            this.nonce = nonce;
        } else {
            Blake2b b2 = Blake2b.Digest.newInstance(24);
            if (nonce != null) b2.update(nonce);

            b2.update(clientKey);
            b2.update(serverKey);
            this.nonce = b2.digest();
        }
    }

    public void increment() {
        byte[] newNonce = nonce.clone();

        int carry = 2;
        for (int i = 0; i < 24 && carry != 0; i++) {
            int sum = (newNonce[i] & 0xFF) + carry;
            newNonce[i] = (byte) sum;
            carry = sum >>> 8;
        }
        nonce = newNonce;
    }
}
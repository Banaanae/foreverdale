package com.banaanae.foreverdale.titan;

import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;

import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

public class LogicCompressedString {
    byte[] compressed = {};
    int strLen = -1;

    public LogicCompressedString() {
    }

    public LogicCompressedString(String stringValue) {
        this.strLen = stringValue.length();
        this.compressed = ZlibHelper.compressInMySQLFormat(stringValue.getBytes(StandardCharsets.UTF_8));
    }

    public LogicCompressedString(int strLen, byte[] compressed) {
        this.strLen = strLen;
        this.compressed = compressed;
    }

    public void clear() {
        this.strLen = -1;
        this.compressed = new byte[]{};
    }

    public byte[] encode(ByteStream stream) {
        stream.writeBytes(compressed, compressed.length);
        return compressed;
    }

    public byte[] decode(ByteStream stream) {
        this.compressed = stream.readBytes(stream.readBytesLength());
        return this.compressed;
    }

    public byte[] decodeRef(ByteStream stream) {
        this.compressed = stream.readBytes(stream.readBytesLength());
        return this.compressed;
    }

    public String getString() {
        byte[] c = ZlibHelper.decompressInMySQLFormat(compressed);
        if (c == null) {
            return "";
        }

        return new String(c);
    }
}

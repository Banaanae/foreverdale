package com.banaanae.foreverdale.titan;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public class ZlibHelper {
    public static byte[] compressInMySQLFormat(byte[] buffer) {
        int length = buffer.length;

        Deflater deflater = new Deflater();
        deflater.setInput(buffer);
        deflater.finish();

        byte[] compressed = new byte[length + 64];
        int compressedLength = deflater.deflate(compressed);
        deflater.end();

        byte[] result = new byte[compressedLength + 4];

        // Original size, little-endian
        result[0] = (byte) (length);
        result[1] = (byte) (length >>> 8);
        result[2] = (byte) (length >>> 16);
        result[3] = (byte) ((length >>> 24) & 0x3F);

        System.arraycopy(compressed, 0, result, 4, compressedLength);

        return result;
    }

    public static byte[] decompressInMySQLFormat(byte[] compressedBuffer)  {
        if (compressedBuffer.length < 4) {
            throw new IllegalArgumentException("Input too small");
        }

        // First 4 bytes = decompressed size, little-endian
        int outputSize =
                (compressedBuffer[0] & 0xFF)
                        | ((compressedBuffer[1] & 0xFF) << 8)
                        | ((compressedBuffer[2] & 0xFF) << 16)
                        | ((compressedBuffer[3] & 0xFF) << 24);

        byte[] output = new byte[outputSize];

        // Compressed data starts after the 4-byte size
        byte[] compressed = Arrays.copyOfRange(
                compressedBuffer,
                4,
                compressedBuffer.length
        );

        Inflater inflater = new Inflater();
        inflater.setInput(compressed);

        try {
            int result = inflater.inflate(output);

            if (!inflater.finished()) {
                return null;
            }

            return Arrays.copyOf(output, result);

        } catch (DataFormatException e) {
            return null;
        } finally {
            inflater.end();
        }
    }
}

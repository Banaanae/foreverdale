package com.banaanae.foreverdale.titan.datastream.checksumencoder;

import com.banaanae.foreverdale.titan.LogicLong;

public class ChecksumEncoder {
    private long checksum = 0;
    private long snapshotChecksum = 0;
    private boolean enabled = false;
    
    public ChecksumEncoder() {
        this.enabled = true;
    }
    
    public void enableChecksum(boolean enable) {
        if (!this.enabled || enable) {
            if (!this.enabled && enable) {
                this.checksum = this.snapshotChecksum;
            }
            
            this.enabled = enable;
        } else {
            this.snapshotChecksum = this.checksum;
            this.enabled = false;
        }
    }
    
    public void resetChecksum() {
        this.checksum = 0;
    }
    
    public void writeBoolean(boolean value) {
        this.checksum = (value ? 13 : 7) + rotateRight(this.checksum, 31);
    }
    
    public void writePackedBoolean(boolean value) {
        this.checksum = (value ? 13 : 7) + rotateRight(this.checksum, 31);
    }
    
    public void writeByte(byte value) {
        this.checksum = value + rotateRight(this.checksum, 31) + 11;
    }
    
    public void writeShort(short value) {
        this.checksum = value + rotateRight(this.checksum, 31) + 19;
    }
    
    public void writeInt(int value) {
        this.checksum = value + this.rotateRight(this.checksum, 31) + 9;
    }
    
    public void writeInt8(byte value) {
        this.checksum = value + rotateRight(this.checksum, 31) + 11;
    }
    
    public void writeInt16(short value) {
        this.checksum = value + rotateRight(this.checksum, 31) + 19;
    }
        
    public void writeInt24(int value) {
        this.checksum = (value & 0xFFFFFF) + rotateRight(this.checksum, 31) + 21;
    }
    
    public void writeVInt(int value) {
        this.checksum = value + rotateRight(this.checksum, 31) + 33;
    }
    
    public void writeLongLong(long value) {
        final int high = LogicLong.getHigherInt(value);
        final int low = LogicLong.getLowerInt(value);
        
        this.checksum = high + low + this.rotateRight(low + this.rotateRight(this.checksum, 31) + 67, 31) + 91;
    }
    
    public void writeVLong(long value) {
        final int high = LogicLong.getHigherInt(value);
        final int low = LogicLong.getLowerInt(value);
        
        this.checksum = low + this.rotateRight(high + this.rotateRight(this.checksum, 31) + 65, 31) + 88;
    }
    
    public void writeString(String value) {
        this.checksum = (value != null ? value.length() + 28 : 27) + this.rotateRight(this.checksum, 31);
    }
    
    public void writeStringReference(String value) {
        this.checksum = value.length() + this.rotateRight(this.checksum, 31) + 38;
    };
    
    public void writeFilteredStringReference(String value) {
        writeStringReference(value);
    }

    public void writeBytes(byte[] buffer, int length) {
        // TODO: Buffer validation
        this.checksum = (length != 0 ? length + 38 : 37) + this.rotateRight(this.checksum, 31);
    }
    
    public boolean isChecksumEnabled() {
        return enabled;
    }
    
    public boolean isChecksumOnlyMode() {
        return true;
    }
    
    public boolean equals(ChecksumEncoder encoder) {
        long testChecksum = encoder.enabled ? encoder.checksum : encoder.snapshotChecksum;
        long currentChecksum = enabled ? checksum : snapshotChecksum;

        return testChecksum == currentChecksum;
    }
    
    private long rotateRight(long checksum, int count) {
        return (checksum >> count) | (checksum << (32 - count));
    }
}

package com.banaanae.foreverdale.titan.time;

import java.time.Instant;

public class xTimer {
    public static long getNativeTime() {
        Instant now = Instant.now();
        return now.getEpochSecond() * 1_000_000_000L + now.getNano();
    }

    public static double getPassedTimeUs(long startTime, long endTime) {
        if (endTime >= startTime)
            return ((endTime - startTime) & 0xFFFFFFFFFFFFL) * 0.000001;
        return 0;
    }
}

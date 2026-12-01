package com.qix.library.legacysdk.internal.transfer;

/* JADX INFO: loaded from: classes3.dex */
public final class MemoryCheck {
    private MemoryCheck() {
    }

    public static boolean hasEnoughMemory(long j10, int i10) {
        return i10 > 0 && j10 <= ((long) i10) * 1024;
    }
}

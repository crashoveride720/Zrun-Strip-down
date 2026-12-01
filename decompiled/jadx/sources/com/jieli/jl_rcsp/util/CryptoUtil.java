package com.jieli.jl_rcsp.util;

/* JADX INFO: loaded from: classes4.dex */
public class CryptoUtil {
    static {
        System.loadLibrary("jl_crc");
    }

    public static short CRC16(byte[] bArr, short s10) {
        if (bArr == null) {
            return (short) 0;
        }
        return crc16(bArr, s10);
    }

    private static native short crc16(byte[] bArr, short s10);
}

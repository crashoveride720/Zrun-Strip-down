package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class x95 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f59669a;

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f59670b;

    static {
        byte[] bArr = new byte[0];
        f59669a = bArr;
        f59670b = ByteBuffer.wrap(bArr);
        i85.m50647g(bArr, 0, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static int m57777a() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX INFO: renamed from: b */
    public static int m57778b(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: c */
    public static int m57779c(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}

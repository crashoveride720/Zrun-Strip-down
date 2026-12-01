package com.baidu.p057b.p058a;

import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.a.c */
/* JADX INFO: loaded from: classes.dex */
class C3521c {
    /* JADX INFO: renamed from: a */
    public static void m15268a(byte[] bArr, byte[] bArr2, int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("start should be more than zero!");
            return;
        }
        if (bArr == null || bArr.length == 0) {
            C16412h0.m82600a("dst array should not be null or empty");
            return;
        }
        if (bArr2 == null || bArr2.length == 0) {
            C16412h0.m82600a("src array should not be null or empty");
            return;
        }
        if (bArr.length < bArr2.length) {
            C3533o.m15302a("dst array length should be longer than:", bArr2.length);
            return;
        }
        if (bArr.length >= bArr2.length + i10) {
            System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        } else {
            C3533o.m15302a("start should be less than:", bArr.length - bArr2.length);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15269a(byte[] bArr, int i10) {
        String str;
        if (bArr == null || bArr.length == 0) {
            str = "original array should not be null or empty";
        } else {
            if (i10 >= 0) {
                return Arrays.copyOf(bArr, i10);
            }
            str = "length should be more than zero!";
        }
        C16412h0.m82600a(str);
        return null;
    }
}

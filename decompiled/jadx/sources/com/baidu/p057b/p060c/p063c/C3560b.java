package com.baidu.p057b.p060c.p063c;

import java.math.BigInteger;

/* JADX INFO: renamed from: com.baidu.b.c.c.b */
/* JADX INFO: loaded from: classes.dex */
public class C3560b {

    /* JADX INFO: renamed from: a */
    private static byte[] f16402a;

    /* JADX INFO: renamed from: b */
    private static byte[] f16403b;

    /* JADX INFO: renamed from: a */
    public static byte[] m15417a() {
        byte[] bArr = f16402a;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(C3559a.f16397a).modPow(new BigInteger(C3559a.f16398b), new BigInteger(C3559a.f16401e)).toByteArray();
        f16402a = byteArray;
        return byteArray;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m15418b() {
        byte[] bArr = f16403b;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(C3559a.f16399c).modPow(new BigInteger(C3559a.f16400d), new BigInteger(C3559a.f16401e)).toByteArray();
        f16403b = byteArray;
        return byteArray;
    }
}

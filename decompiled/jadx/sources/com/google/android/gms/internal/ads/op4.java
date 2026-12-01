package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class op4 {

    /* JADX INFO: renamed from: d */
    public static final op4 f54008d;

    /* JADX INFO: renamed from: a */
    public final BigInteger f54009a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f54010b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f54011c;

    static {
        BigInteger bigInteger = BigInteger.ONE;
        f54008d = new op4(bigInteger, bigInteger, BigInteger.ZERO);
    }

    public op4(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f54009a = bigInteger;
        this.f54010b = bigInteger2;
        this.f54011c = bigInteger3;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m53972a() {
        return this.f54011c.equals(BigInteger.ZERO);
    }
}

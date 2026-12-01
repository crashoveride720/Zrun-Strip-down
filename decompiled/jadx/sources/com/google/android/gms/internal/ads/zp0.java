package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class zp0 {

    /* JADX INFO: renamed from: a */
    public BigInteger f61195a = BigInteger.ONE;

    /* JADX INFO: renamed from: b */
    public String f61196b = "0";

    /* JADX INFO: renamed from: a */
    public final synchronized String m58763a() {
        String string;
        string = this.f61195a.toString();
        this.f61195a = this.f61195a.add(BigInteger.ONE);
        this.f61196b = string;
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized String m58764b() {
        return this.f61196b;
    }
}

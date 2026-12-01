package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class ms4 {

    /* JADX INFO: renamed from: a */
    public Integer f52829a = null;

    /* JADX INFO: renamed from: b */
    public Integer f52830b = null;

    /* JADX INFO: renamed from: c */
    public ns4 f52831c = ns4.f53498e;

    public /* synthetic */ ms4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final ms4 m53114a(int i10) throws GeneralSecurityException {
        if (i10 != 16 && i10 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
        }
        this.f52829a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final ms4 m53115b(int i10) throws GeneralSecurityException {
        if (i10 >= 10 && i10 <= 16) {
            this.f52830b = Integer.valueOf(i10);
            return this;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 40);
        sb2.append("Invalid tag size for AesCmacParameters: ");
        sb2.append(i10);
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public final ms4 m53116c(ns4 ns4Var) {
        this.f52831c = ns4Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final os4 m53117d() throws GeneralSecurityException {
        Integer num = this.f52829a;
        if (num == null) {
            C3558d.m15416a("key size not set");
            return null;
        }
        if (this.f52830b == null) {
            C3558d.m15416a("tag size not set");
            return null;
        }
        if (this.f52831c != null) {
            return new os4(num.intValue(), this.f52830b.intValue(), this.f52831c, null);
        }
        C3558d.m15416a("variant not set");
        return null;
    }
}

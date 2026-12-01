package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class ik4 {

    /* JADX INFO: renamed from: a */
    public Integer f49957a = null;

    /* JADX INFO: renamed from: b */
    public jk4 f49958b = jk4.f50875d;

    public /* synthetic */ ik4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final ik4 m50751a(int i10) throws GeneralSecurityException {
        if (i10 != 16 && i10 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
        }
        this.f49957a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final ik4 m50752b(jk4 jk4Var) {
        this.f49958b = jk4Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final kk4 m50753c() throws GeneralSecurityException {
        Integer num = this.f49957a;
        if (num == null) {
            C3558d.m15416a("Key size is not set");
            return null;
        }
        if (this.f49958b != null) {
            return new kk4(num.intValue(), this.f49958b, null);
        }
        C3558d.m15416a("Variant is not set");
        return null;
    }
}

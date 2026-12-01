package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class yj4 {

    /* JADX INFO: renamed from: a */
    public Integer f60302a = null;

    /* JADX INFO: renamed from: b */
    public Integer f60303b = null;

    /* JADX INFO: renamed from: c */
    public Integer f60304c = null;

    /* JADX INFO: renamed from: d */
    public zj4 f60305d = zj4.f61116d;

    public /* synthetic */ yj4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final yj4 m58261a(int i10) throws GeneralSecurityException {
        if (i10 != 16 && i10 != 24 && i10 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
        }
        this.f60302a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final yj4 m58262b(int i10) throws GeneralSecurityException {
        this.f60303b = 12;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final yj4 m58263c(int i10) throws GeneralSecurityException {
        this.f60304c = 16;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final yj4 m58264d(zj4 zj4Var) {
        this.f60305d = zj4Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final ak4 m58265e() throws GeneralSecurityException {
        Integer num = this.f60302a;
        if (num == null) {
            C3558d.m15416a("Key size is not set");
            return null;
        }
        if (this.f60305d == null) {
            C3558d.m15416a("Variant is not set");
            return null;
        }
        if (this.f60303b == null) {
            C3558d.m15416a("IV size is not set");
            return null;
        }
        if (this.f60304c == null) {
            C3558d.m15416a("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        this.f60303b.getClass();
        this.f60304c.getClass();
        return new ak4(iIntValue, 12, 16, this.f60305d, null);
    }
}

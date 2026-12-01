package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class pj4 {

    /* JADX INFO: renamed from: a */
    public Integer f54536a = null;

    /* JADX INFO: renamed from: b */
    public Integer f54537b = null;

    /* JADX INFO: renamed from: c */
    public Integer f54538c = null;

    /* JADX INFO: renamed from: d */
    public qj4 f54539d = qj4.f55031d;

    public /* synthetic */ pj4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final pj4 m54289a(int i10) throws GeneralSecurityException {
        if (i10 != 16 && i10 != 24 && i10 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
        }
        this.f54536a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final pj4 m54290b(int i10) throws GeneralSecurityException {
        if (i10 != 12 && i10 != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i10)));
        }
        this.f54537b = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final pj4 m54291c(int i10) throws GeneralSecurityException {
        this.f54538c = 16;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final pj4 m54292d(qj4 qj4Var) {
        this.f54539d = qj4Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final rj4 m54293e() throws GeneralSecurityException {
        Integer num = this.f54536a;
        if (num == null) {
            C3558d.m15416a("Key size is not set");
            return null;
        }
        if (this.f54537b == null) {
            C3558d.m15416a("IV size is not set");
            return null;
        }
        if (this.f54539d == null) {
            C3558d.m15416a("Variant is not set");
            return null;
        }
        if (this.f54538c == null) {
            C3558d.m15416a("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = this.f54537b.intValue();
        this.f54538c.getClass();
        return new rj4(iIntValue, iIntValue2, 16, this.f54539d, null);
    }
}

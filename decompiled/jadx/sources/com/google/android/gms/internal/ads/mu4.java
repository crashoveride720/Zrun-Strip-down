package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class mu4 extends pu4 {

    /* JADX INFO: renamed from: a */
    public final int f52879a;

    public mu4(int i10) {
        this.f52879a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static mu4 m53147b(int i10) throws GeneralSecurityException {
        if (i10 == 16 || i10 == 32) {
            return new mu4(i10);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i10 * 8)));
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final int m53148c() {
        return this.f52879a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mu4) && ((mu4) obj).f52879a == this.f52879a;
    }

    public final int hashCode() {
        return Objects.hash(mu4.class, Integer.valueOf(this.f52879a));
    }

    public final String toString() {
        int i10 = this.f52879a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 34);
        sb2.append("AesCmac PRF Parameters (");
        sb2.append(i10);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}

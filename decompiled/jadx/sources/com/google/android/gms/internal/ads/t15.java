package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class t15 {

    /* JADX INFO: renamed from: a */
    public q15 f56744a = null;

    /* JADX INFO: renamed from: b */
    public BigInteger f56745b = null;

    /* JADX INFO: renamed from: c */
    public Integer f56746c = null;

    public /* synthetic */ t15(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final t15 m55941a(q15 q15Var) {
        this.f56744a = q15Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final t15 m55942b(BigInteger bigInteger) {
        this.f56745b = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final t15 m55943c(Integer num) {
        this.f56746c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final u15 m55944d() throws GeneralSecurityException {
        a65 a65VarM47903a;
        if (this.f56744a == null) {
            C3558d.m15416a("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = this.f56745b;
        if (bigInteger == null) {
            C3558d.m15416a("Cannot build without modulus");
            return null;
        }
        int iBitLength = bigInteger.bitLength();
        int iM54519c = this.f56744a.m54519c();
        if (iBitLength != iM54519c) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(iM54519c).length());
            sb2.append("Got modulus size ");
            sb2.append(iBitLength);
            sb2.append(", but parameters requires modulus size ");
            sb2.append(iM54519c);
            throw new GeneralSecurityException(sb2.toString());
        }
        if (this.f56744a.mo46318a() && this.f56746c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f56744a.mo46318a() && this.f56746c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f56744a.m54521e() == p15.f54175e) {
            a65VarM47903a = cr4.f45469a;
        } else if (this.f56744a.m54521e() == p15.f54174d || this.f56744a.m54521e() == p15.f54173c) {
            a65VarM47903a = cr4.m47903a(this.f56746c.intValue());
        } else {
            if (this.f56744a.m54521e() != p15.f54172b) {
                C18248r0.m88772a("Unknown RsaSsaPssParameters.Variant: ".concat(String.valueOf(this.f56744a.m54521e())));
                return null;
            }
            a65VarM47903a = cr4.m47904b(this.f56746c.intValue());
        }
        return new u15(this.f56744a, this.f56745b, a65VarM47903a, this.f56746c, null);
    }
}

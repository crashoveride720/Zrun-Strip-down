package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class h15 {

    /* JADX INFO: renamed from: a */
    public e15 f49064a = null;

    /* JADX INFO: renamed from: b */
    public BigInteger f49065b = null;

    /* JADX INFO: renamed from: c */
    public Integer f49066c = null;

    public /* synthetic */ h15(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final h15 m50146a(e15 e15Var) {
        this.f49064a = e15Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final h15 m50147b(BigInteger bigInteger) {
        this.f49065b = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final h15 m50148c(Integer num) {
        this.f49066c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final i15 m50149d() throws GeneralSecurityException {
        a65 a65VarM47903a;
        if (this.f49064a == null) {
            C3558d.m15416a("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = this.f49065b;
        if (bigInteger == null) {
            C3558d.m15416a("Cannot build without modulus");
            return null;
        }
        int iBitLength = bigInteger.bitLength();
        int iM48485c = this.f49064a.m48485c();
        if (iBitLength != iM48485c) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(iM48485c).length());
            sb2.append("Got modulus size ");
            sb2.append(iBitLength);
            sb2.append(", but parameters requires modulus size ");
            sb2.append(iM48485c);
            throw new GeneralSecurityException(sb2.toString());
        }
        if (this.f49064a.mo46318a() && this.f49066c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f49064a.mo46318a() && this.f49066c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f49064a.m48487e() == d15.f45679e) {
            a65VarM47903a = cr4.f45469a;
        } else if (this.f49064a.m48487e() == d15.f45678d || this.f49064a.m48487e() == d15.f45677c) {
            a65VarM47903a = cr4.m47903a(this.f49066c.intValue());
        } else {
            if (this.f49064a.m48487e() != d15.f45676b) {
                C18248r0.m88772a("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(this.f49064a.m48487e())));
                return null;
            }
            a65VarM47903a = cr4.m47904b(this.f49066c.intValue());
        }
        return new i15(this.f49064a, this.f49065b, a65VarM47903a, this.f49066c, null);
    }
}

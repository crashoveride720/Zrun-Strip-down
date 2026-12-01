package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class f15 {

    /* JADX INFO: renamed from: a */
    public i15 f47287a = null;

    /* JADX INFO: renamed from: b */
    public b65 f47288b = null;

    /* JADX INFO: renamed from: c */
    public b65 f47289c = null;

    /* JADX INFO: renamed from: d */
    public b65 f47290d = null;

    /* JADX INFO: renamed from: e */
    public b65 f47291e = null;

    /* JADX INFO: renamed from: f */
    public b65 f47292f = null;

    /* JADX INFO: renamed from: g */
    public b65 f47293g = null;

    public /* synthetic */ f15(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final f15 m49024a(i15 i15Var) {
        this.f47287a = i15Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final f15 m49025b(b65 b65Var, b65 b65Var2) {
        this.f47289c = b65Var;
        this.f47290d = b65Var2;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final f15 m49026c(b65 b65Var) {
        this.f47288b = b65Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final f15 m49027d(b65 b65Var, b65 b65Var2) {
        this.f47291e = b65Var;
        this.f47292f = b65Var2;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final f15 m49028e(b65 b65Var) {
        this.f47293g = b65Var;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final g15 m49029f() throws GeneralSecurityException {
        i15 i15Var = this.f47287a;
        if (i15Var == null) {
            C3558d.m15416a("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        if (this.f47289c == null || this.f47290d == null) {
            C3558d.m15416a("Cannot build without prime factors");
            return null;
        }
        if (this.f47288b == null) {
            C3558d.m15416a("Cannot build without private exponent");
            return null;
        }
        if (this.f47291e == null || this.f47292f == null) {
            C3558d.m15416a("Cannot build without prime exponents");
            return null;
        }
        if (this.f47293g == null) {
            C3558d.m15416a("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigIntegerM48486d = i15Var.m50565f().m48486d();
        BigInteger bigIntegerM50564e = this.f47287a.m50564e();
        BigInteger bigIntegerM46848b = this.f47289c.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b2 = this.f47290d.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b3 = this.f47288b.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b4 = this.f47291e.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b5 = this.f47292f.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b6 = this.f47293g.m46848b(eh4.m48731a());
        if (!bigIntegerM46848b.isProbablePrime(10)) {
            C3558d.m15416a("p is not a prime");
            return null;
        }
        if (!bigIntegerM46848b2.isProbablePrime(10)) {
            C3558d.m15416a("q is not a prime");
            return null;
        }
        if (!bigIntegerM46848b.multiply(bigIntegerM46848b2).equals(bigIntegerM50564e)) {
            C3558d.m15416a("Prime p times prime q is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigIntegerM46848b.subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigIntegerM46848b2.subtract(bigInteger);
        if (!bigIntegerM48486d.multiply(bigIntegerM46848b3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
            C3558d.m15416a("D is invalid.");
            return null;
        }
        if (!bigIntegerM48486d.multiply(bigIntegerM46848b4).mod(bigIntegerSubtract).equals(bigInteger)) {
            C3558d.m15416a("dP is invalid.");
            return null;
        }
        if (!bigIntegerM48486d.multiply(bigIntegerM46848b5).mod(bigIntegerSubtract2).equals(bigInteger)) {
            C3558d.m15416a("dQ is invalid.");
            return null;
        }
        if (bigIntegerM46848b2.multiply(bigIntegerM46848b6).mod(bigIntegerM46848b).equals(bigInteger)) {
            return new g15(this.f47287a, this.f47289c, this.f47290d, this.f47288b, this.f47291e, this.f47292f, this.f47293g, null);
        }
        C3558d.m15416a("qInv is invalid.");
        return null;
    }
}

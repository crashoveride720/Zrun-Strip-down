package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class r15 {

    /* JADX INFO: renamed from: a */
    public u15 f55296a = null;

    /* JADX INFO: renamed from: b */
    public b65 f55297b = null;

    /* JADX INFO: renamed from: c */
    public b65 f55298c = null;

    /* JADX INFO: renamed from: d */
    public b65 f55299d = null;

    /* JADX INFO: renamed from: e */
    public b65 f55300e = null;

    /* JADX INFO: renamed from: f */
    public b65 f55301f = null;

    /* JADX INFO: renamed from: g */
    public b65 f55302g = null;

    public /* synthetic */ r15(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final r15 m54918a(u15 u15Var) {
        this.f55296a = u15Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final r15 m54919b(b65 b65Var, b65 b65Var2) {
        this.f55298c = b65Var;
        this.f55299d = b65Var2;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final r15 m54920c(b65 b65Var) {
        this.f55297b = b65Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final r15 m54921d(b65 b65Var, b65 b65Var2) {
        this.f55300e = b65Var;
        this.f55301f = b65Var2;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final r15 m54922e(b65 b65Var) {
        this.f55302g = b65Var;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final s15 m54923f() throws GeneralSecurityException {
        u15 u15Var = this.f55296a;
        if (u15Var == null) {
            C3558d.m15416a("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        if (this.f55298c == null || this.f55299d == null) {
            C3558d.m15416a("Cannot build without prime factors");
            return null;
        }
        if (this.f55297b == null) {
            C3558d.m15416a("Cannot build without private exponent");
            return null;
        }
        if (this.f55300e == null || this.f55301f == null) {
            C3558d.m15416a("Cannot build without prime exponents");
            return null;
        }
        if (this.f55302g == null) {
            C3558d.m15416a("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigIntegerM54520d = u15Var.m56408f().m54520d();
        BigInteger bigIntegerM56407e = this.f55296a.m56407e();
        BigInteger bigIntegerM46848b = this.f55298c.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b2 = this.f55299d.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b3 = this.f55297b.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b4 = this.f55300e.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b5 = this.f55301f.m46848b(eh4.m48731a());
        BigInteger bigIntegerM46848b6 = this.f55302g.m46848b(eh4.m48731a());
        if (!bigIntegerM46848b.isProbablePrime(10)) {
            C3558d.m15416a("p is not a prime");
            return null;
        }
        if (!bigIntegerM46848b2.isProbablePrime(10)) {
            C3558d.m15416a("q is not a prime");
            return null;
        }
        if (!bigIntegerM46848b.multiply(bigIntegerM46848b2).equals(bigIntegerM56407e)) {
            C3558d.m15416a("Prime p times prime q is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigIntegerM46848b.subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigIntegerM46848b2.subtract(bigInteger);
        if (!bigIntegerM54520d.multiply(bigIntegerM46848b3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
            C3558d.m15416a("D is invalid.");
            return null;
        }
        if (!bigIntegerM54520d.multiply(bigIntegerM46848b4).mod(bigIntegerSubtract).equals(bigInteger)) {
            C3558d.m15416a("dP is invalid.");
            return null;
        }
        if (!bigIntegerM54520d.multiply(bigIntegerM46848b5).mod(bigIntegerSubtract2).equals(bigInteger)) {
            C3558d.m15416a("dQ is invalid.");
            return null;
        }
        if (bigIntegerM46848b2.multiply(bigIntegerM46848b6).mod(bigIntegerM46848b).equals(bigInteger)) {
            return new s15(this.f55296a, this.f55298c, this.f55299d, this.f55297b, this.f55300e, this.f55301f, this.f55302g, null);
        }
        C3558d.m15416a("qInv is invalid.");
        return null;
    }
}

package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q15 extends c25 {

    /* JADX INFO: renamed from: g */
    public static final BigInteger f54747g = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a */
    public final int f54748a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f54749b;

    /* JADX INFO: renamed from: c */
    public final p15 f54750c;

    /* JADX INFO: renamed from: d */
    public final o15 f54751d;

    /* JADX INFO: renamed from: e */
    public final o15 f54752e;

    /* JADX INFO: renamed from: f */
    public final int f54753f;

    public /* synthetic */ q15(int i10, BigInteger bigInteger, p15 p15Var, o15 o15Var, o15 o15Var2, int i11, byte[] bArr) {
        this.f54748a = i10;
        this.f54749b = bigInteger;
        this.f54750c = p15Var;
        this.f54751d = o15Var;
        this.f54752e = o15Var2;
        this.f54753f = i11;
    }

    /* JADX INFO: renamed from: b */
    public static n15 m54518b() {
        return new n15(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f54750c != p15.f54175e;
    }

    /* JADX INFO: renamed from: c */
    public final int m54519c() {
        return this.f54748a;
    }

    /* JADX INFO: renamed from: d */
    public final BigInteger m54520d() {
        return this.f54749b;
    }

    /* JADX INFO: renamed from: e */
    public final p15 m54521e() {
        return this.f54750c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q15)) {
            return false;
        }
        q15 q15Var = (q15) obj;
        return q15Var.f54748a == this.f54748a && Objects.equals(q15Var.f54749b, this.f54749b) && Objects.equals(q15Var.f54750c, this.f54750c) && Objects.equals(q15Var.f54751d, this.f54751d) && Objects.equals(q15Var.f54752e, this.f54752e) && q15Var.f54753f == this.f54753f;
    }

    /* JADX INFO: renamed from: f */
    public final o15 m54522f() {
        return this.f54751d;
    }

    /* JADX INFO: renamed from: g */
    public final o15 m54523g() {
        return this.f54752e;
    }

    /* JADX INFO: renamed from: h */
    public final int m54524h() {
        return this.f54753f;
    }

    public final int hashCode() {
        return Objects.hash(q15.class, Integer.valueOf(this.f54748a), this.f54749b, this.f54750c, this.f54751d, this.f54752e, Integer.valueOf(this.f54753f));
    }

    public final String toString() {
        BigInteger bigInteger = this.f54749b;
        o15 o15Var = this.f54752e;
        o15 o15Var2 = this.f54751d;
        String strValueOf = String.valueOf(this.f54750c);
        String strValueOf2 = String.valueOf(o15Var2);
        String strValueOf3 = String.valueOf(o15Var);
        String strValueOf4 = String.valueOf(bigInteger);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i10 = this.f54753f;
        int length4 = String.valueOf(i10).length();
        int length5 = strValueOf4.length();
        int i11 = this.f54748a;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i11).length() + 13);
        sb2.append("RSA SSA PSS Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", signature hashType: ");
        sb2.append(strValueOf2);
        sb2.append(", mgf1 hashType: ");
        sb2.append(strValueOf3);
        sb2.append(", saltLengthBytes: ");
        sb2.append(i10);
        sb2.append(", publicExponent: ");
        sb2.append(strValueOf4);
        sb2.append(", and ");
        sb2.append(i11);
        sb2.append("-bit modulus)");
        return sb2.toString();
    }
}

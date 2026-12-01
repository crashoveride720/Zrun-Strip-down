package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class e15 extends c25 {

    /* JADX INFO: renamed from: e */
    public static final BigInteger f46685e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a */
    public final int f46686a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f46687b;

    /* JADX INFO: renamed from: c */
    public final d15 f46688c;

    /* JADX INFO: renamed from: d */
    public final c15 f46689d;

    public /* synthetic */ e15(int i10, BigInteger bigInteger, d15 d15Var, c15 c15Var, byte[] bArr) {
        this.f46686a = i10;
        this.f46687b = bigInteger;
        this.f46688c = d15Var;
        this.f46689d = c15Var;
    }

    /* JADX INFO: renamed from: b */
    public static b15 m48484b() {
        return new b15(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f46688c != d15.f45679e;
    }

    /* JADX INFO: renamed from: c */
    public final int m48485c() {
        return this.f46686a;
    }

    /* JADX INFO: renamed from: d */
    public final BigInteger m48486d() {
        return this.f46687b;
    }

    /* JADX INFO: renamed from: e */
    public final d15 m48487e() {
        return this.f46688c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e15)) {
            return false;
        }
        e15 e15Var = (e15) obj;
        return e15Var.f46686a == this.f46686a && Objects.equals(e15Var.f46687b, this.f46687b) && e15Var.f46688c == this.f46688c && e15Var.f46689d == this.f46689d;
    }

    /* JADX INFO: renamed from: f */
    public final c15 m48488f() {
        return this.f46689d;
    }

    public final int hashCode() {
        return Objects.hash(e15.class, Integer.valueOf(this.f46686a), this.f46687b, this.f46688c, this.f46689d);
    }

    public final String toString() {
        BigInteger bigInteger = this.f46687b;
        c15 c15Var = this.f46689d;
        String strValueOf = String.valueOf(this.f46688c);
        String strValueOf2 = String.valueOf(c15Var);
        String strValueOf3 = String.valueOf(bigInteger);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i10 = this.f46686a;
        StringBuilder sb2 = new StringBuilder(length + 47 + length2 + 18 + length3 + 6 + String.valueOf(i10).length() + 13);
        sb2.append("RSA SSA PKCS1 Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", hashType: ");
        sb2.append(strValueOf2);
        sb2.append(", publicExponent: ");
        sb2.append(strValueOf3);
        sb2.append(", and ");
        sb2.append(i10);
        sb2.append("-bit modulus)");
        return sb2.toString();
    }
}

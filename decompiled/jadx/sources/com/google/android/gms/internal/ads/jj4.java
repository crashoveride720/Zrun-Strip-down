package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jj4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final int f50847a;

    /* JADX INFO: renamed from: b */
    public final int f50848b;

    /* JADX INFO: renamed from: c */
    public final int f50849c;

    /* JADX INFO: renamed from: d */
    public final int f50850d;

    /* JADX INFO: renamed from: e */
    public final ij4 f50851e;

    /* JADX INFO: renamed from: f */
    public final hj4 f50852f;

    public /* synthetic */ jj4(int i10, int i11, int i12, int i13, ij4 ij4Var, hj4 hj4Var, byte[] bArr) {
        this.f50847a = i10;
        this.f50848b = i11;
        this.f50849c = i12;
        this.f50850d = i13;
        this.f50851e = ij4Var;
        this.f50852f = hj4Var;
    }

    /* JADX INFO: renamed from: b */
    public static fj4 m51372b() {
        return new fj4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f50851e != ij4.f49939d;
    }

    /* JADX INFO: renamed from: c */
    public final int m51373c() {
        return this.f50847a;
    }

    /* JADX INFO: renamed from: d */
    public final int m51374d() {
        return this.f50848b;
    }

    /* JADX INFO: renamed from: e */
    public final int m51375e() {
        return this.f50850d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jj4)) {
            return false;
        }
        jj4 jj4Var = (jj4) obj;
        return jj4Var.f50847a == this.f50847a && jj4Var.f50848b == this.f50848b && jj4Var.f50849c == this.f50849c && jj4Var.f50850d == this.f50850d && jj4Var.f50851e == this.f50851e && jj4Var.f50852f == this.f50852f;
    }

    /* JADX INFO: renamed from: f */
    public final int m51376f() {
        return this.f50849c;
    }

    /* JADX INFO: renamed from: g */
    public final ij4 m51377g() {
        return this.f50851e;
    }

    /* JADX INFO: renamed from: h */
    public final hj4 m51378h() {
        return this.f50852f;
    }

    public final int hashCode() {
        return Objects.hash(jj4.class, Integer.valueOf(this.f50847a), Integer.valueOf(this.f50848b), Integer.valueOf(this.f50849c), Integer.valueOf(this.f50850d), this.f50851e, this.f50852f);
    }

    public final String toString() {
        hj4 hj4Var = this.f50852f;
        String strValueOf = String.valueOf(this.f50851e);
        String strValueOf2 = String.valueOf(hj4Var);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i10 = this.f50849c;
        int length3 = String.valueOf(i10).length();
        int i11 = this.f50850d;
        int length4 = String.valueOf(i11).length();
        int i12 = this.f50847a;
        int length5 = String.valueOf(i12).length();
        int i13 = this.f50848b;
        StringBuilder sb2 = new StringBuilder(length + 48 + length2 + 2 + length3 + 14 + length4 + 16 + length5 + 19 + String.valueOf(i13).length() + 15);
        sb2.append("AesCtrHmacAead Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", hashType: ");
        sb2.append(strValueOf2);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("-byte IV, and ");
        sb2.append(i11);
        sb2.append("-byte tags, and ");
        sb2.append(i12);
        sb2.append("-byte AES key, and ");
        sb2.append(i13);
        sb2.append("-byte HMAC key)");
        return sb2.toString();
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rj4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final int f55655a;

    /* JADX INFO: renamed from: b */
    public final int f55656b;

    /* JADX INFO: renamed from: c */
    public final int f55657c = 16;

    /* JADX INFO: renamed from: d */
    public final qj4 f55658d;

    public /* synthetic */ rj4(int i10, int i11, int i12, qj4 qj4Var, byte[] bArr) {
        this.f55655a = i10;
        this.f55656b = i11;
        this.f55658d = qj4Var;
    }

    /* JADX INFO: renamed from: b */
    public static pj4 m55132b() {
        return new pj4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f55658d != qj4.f55031d;
    }

    /* JADX INFO: renamed from: c */
    public final int m55133c() {
        return this.f55655a;
    }

    /* JADX INFO: renamed from: d */
    public final int m55134d() {
        return this.f55656b;
    }

    /* JADX INFO: renamed from: e */
    public final qj4 m55135e() {
        return this.f55658d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rj4)) {
            return false;
        }
        rj4 rj4Var = (rj4) obj;
        return rj4Var.f55655a == this.f55655a && rj4Var.f55656b == this.f55656b && rj4Var.f55658d == this.f55658d;
    }

    public final int hashCode() {
        return Objects.hash(rj4.class, Integer.valueOf(this.f55655a), Integer.valueOf(this.f55656b), 16, this.f55658d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f55658d);
        int length = strValueOf.length();
        int i10 = this.f55656b;
        int length2 = String.valueOf(i10).length();
        int length3 = String.valueOf(16).length();
        int i11 = this.f55655a;
        StringBuilder sb2 = new StringBuilder(length + 30 + length2 + 10 + length3 + 15 + String.valueOf(i11).length() + 10);
        sb2.append("AesEax Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("-byte IV, 16-byte tag, and ");
        sb2.append(i11);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}

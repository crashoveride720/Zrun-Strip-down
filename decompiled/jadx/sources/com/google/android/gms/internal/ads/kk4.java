package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class kk4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final int f51467a;

    /* JADX INFO: renamed from: b */
    public final jk4 f51468b;

    public /* synthetic */ kk4(int i10, jk4 jk4Var, byte[] bArr) {
        this.f51467a = i10;
        this.f51468b = jk4Var;
    }

    /* JADX INFO: renamed from: b */
    public static ik4 m51854b() {
        return new ik4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f51468b != jk4.f50875d;
    }

    /* JADX INFO: renamed from: c */
    public final int m51855c() {
        return this.f51467a;
    }

    /* JADX INFO: renamed from: d */
    public final jk4 m51856d() {
        return this.f51468b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kk4)) {
            return false;
        }
        kk4 kk4Var = (kk4) obj;
        return kk4Var.f51467a == this.f51467a && kk4Var.f51468b == this.f51468b;
    }

    public final int hashCode() {
        return Objects.hash(kk4.class, Integer.valueOf(this.f51467a), this.f51468b);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f51468b);
        int length = strValueOf.length();
        int i10 = this.f51467a;
        StringBuilder sb2 = new StringBuilder(length + 33 + String.valueOf(i10).length() + 10);
        sb2.append("AesGcmSiv Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}

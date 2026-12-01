package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ak4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final int f42820a;

    /* JADX INFO: renamed from: b */
    public final int f42821b = 12;

    /* JADX INFO: renamed from: c */
    public final int f42822c = 16;

    /* JADX INFO: renamed from: d */
    public final zj4 f42823d;

    public /* synthetic */ ak4(int i10, int i11, int i12, zj4 zj4Var, byte[] bArr) {
        this.f42820a = i10;
        this.f42823d = zj4Var;
    }

    /* JADX INFO: renamed from: b */
    public static yj4 m46317b() {
        return new yj4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f42823d != zj4.f61116d;
    }

    /* JADX INFO: renamed from: c */
    public final int m46319c() {
        return this.f42820a;
    }

    /* JADX INFO: renamed from: d */
    public final zj4 m46320d() {
        return this.f42823d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ak4)) {
            return false;
        }
        ak4 ak4Var = (ak4) obj;
        return ak4Var.f42820a == this.f42820a && ak4Var.f42823d == this.f42823d;
    }

    public final int hashCode() {
        return Objects.hash(ak4.class, Integer.valueOf(this.f42820a), 12, 16, this.f42823d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f42823d);
        int length = strValueOf.length();
        int length2 = String.valueOf(12).length();
        int length3 = String.valueOf(16).length();
        int i10 = this.f42820a;
        StringBuilder sb2 = new StringBuilder(length + 30 + length2 + 10 + length3 + 15 + String.valueOf(i10).length() + 10);
        sb2.append("AesGcm Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", 12-byte IV, 16-byte tag, and ");
        sb2.append(i10);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}

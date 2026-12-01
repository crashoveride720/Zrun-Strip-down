package com.google.android.gms.internal.ads;

import java.util.Objects;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class os4 extends ft4 {

    /* JADX INFO: renamed from: a */
    public final int f54039a;

    /* JADX INFO: renamed from: b */
    public final int f54040b;

    /* JADX INFO: renamed from: c */
    public final ns4 f54041c;

    public /* synthetic */ os4(int i10, int i11, ns4 ns4Var, byte[] bArr) {
        this.f54039a = i10;
        this.f54040b = i11;
        this.f54041c = ns4Var;
    }

    /* JADX INFO: renamed from: b */
    public static ms4 m53990b() {
        return new ms4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f54041c != ns4.f53498e;
    }

    /* JADX INFO: renamed from: c */
    public final int m53991c() {
        return this.f54039a;
    }

    /* JADX INFO: renamed from: d */
    public final int m53992d() {
        return this.f54040b;
    }

    /* JADX INFO: renamed from: e */
    public final int m53993e() {
        ns4 ns4Var = this.f54041c;
        if (ns4Var == ns4.f53498e) {
            return this.f54040b;
        }
        if (ns4Var == ns4.f53495b || ns4Var == ns4.f53496c || ns4Var == ns4.f53497d) {
            return this.f54040b + 5;
        }
        C18248r0.m88772a("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof os4)) {
            return false;
        }
        os4 os4Var = (os4) obj;
        return os4Var.f54039a == this.f54039a && os4Var.m53993e() == m53993e() && os4Var.f54041c == this.f54041c;
    }

    /* JADX INFO: renamed from: f */
    public final ns4 m53994f() {
        return this.f54041c;
    }

    public final int hashCode() {
        return Objects.hash(os4.class, Integer.valueOf(this.f54039a), Integer.valueOf(this.f54040b), this.f54041c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f54041c);
        int length = strValueOf.length();
        int i10 = this.f54040b;
        int length2 = String.valueOf(i10).length();
        int i11 = this.f54039a;
        StringBuilder sb2 = new StringBuilder(length + 32 + length2 + 16 + String.valueOf(i11).length() + 10);
        sb2.append("AES-CMAC Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("-byte tags, and ");
        sb2.append(i11);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}

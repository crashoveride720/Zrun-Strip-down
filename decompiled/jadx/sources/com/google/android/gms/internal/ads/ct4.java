package com.google.android.gms.internal.ads;

import java.util.Objects;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class ct4 extends ft4 {

    /* JADX INFO: renamed from: a */
    public final int f45529a;

    /* JADX INFO: renamed from: b */
    public final int f45530b;

    /* JADX INFO: renamed from: c */
    public final bt4 f45531c;

    /* JADX INFO: renamed from: d */
    public final at4 f45532d;

    public /* synthetic */ ct4(int i10, int i11, bt4 bt4Var, at4 at4Var, byte[] bArr) {
        this.f45529a = i10;
        this.f45530b = i11;
        this.f45531c = bt4Var;
        this.f45532d = at4Var;
    }

    /* JADX INFO: renamed from: b */
    public static zs4 m47935b() {
        return new zs4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f45531c != bt4.f44725e;
    }

    /* JADX INFO: renamed from: c */
    public final int m47936c() {
        return this.f45529a;
    }

    /* JADX INFO: renamed from: d */
    public final int m47937d() {
        return this.f45530b;
    }

    /* JADX INFO: renamed from: e */
    public final int m47938e() {
        bt4 bt4Var = this.f45531c;
        if (bt4Var == bt4.f44725e) {
            return this.f45530b;
        }
        if (bt4Var == bt4.f44722b || bt4Var == bt4.f44723c || bt4Var == bt4.f44724d) {
            return this.f45530b + 5;
        }
        C18248r0.m88772a("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ct4)) {
            return false;
        }
        ct4 ct4Var = (ct4) obj;
        return ct4Var.f45529a == this.f45529a && ct4Var.m47938e() == m47938e() && ct4Var.f45531c == this.f45531c && ct4Var.f45532d == this.f45532d;
    }

    /* JADX INFO: renamed from: f */
    public final bt4 m47939f() {
        return this.f45531c;
    }

    /* JADX INFO: renamed from: g */
    public final at4 m47940g() {
        return this.f45532d;
    }

    public final int hashCode() {
        return Objects.hash(ct4.class, Integer.valueOf(this.f45529a), Integer.valueOf(this.f45530b), this.f45531c, this.f45532d);
    }

    public final String toString() {
        at4 at4Var = this.f45532d;
        String strValueOf = String.valueOf(this.f45531c);
        String strValueOf2 = String.valueOf(at4Var);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i10 = this.f45530b;
        int length3 = String.valueOf(i10).length();
        int i11 = this.f45529a;
        StringBuilder sb2 = new StringBuilder(length + 38 + length2 + 2 + length3 + 16 + String.valueOf(i11).length() + 10);
        sb2.append("HMAC Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", hashType: ");
        sb2.append(strValueOf2);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("-byte tags, and ");
        sb2.append(i11);
        sb2.append("-byte key)");
        return sb2.toString();
    }
}

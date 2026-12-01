package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class gz4 extends c25 {

    /* JADX INFO: renamed from: a */
    public final ez4 f48893a;

    /* JADX INFO: renamed from: b */
    public final cz4 f48894b;

    /* JADX INFO: renamed from: c */
    public final dz4 f48895c;

    /* JADX INFO: renamed from: d */
    public final fz4 f48896d;

    public /* synthetic */ gz4(ez4 ez4Var, cz4 cz4Var, dz4 dz4Var, fz4 fz4Var, byte[] bArr) {
        this.f48893a = ez4Var;
        this.f48894b = cz4Var;
        this.f48895c = dz4Var;
        this.f48896d = fz4Var;
    }

    /* JADX INFO: renamed from: b */
    public static bz4 m50116b() {
        return new bz4(null);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f48896d != fz4.f47803e;
    }

    /* JADX INFO: renamed from: c */
    public final ez4 m50117c() {
        return this.f48893a;
    }

    /* JADX INFO: renamed from: d */
    public final cz4 m50118d() {
        return this.f48894b;
    }

    /* JADX INFO: renamed from: e */
    public final dz4 m50119e() {
        return this.f48895c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gz4)) {
            return false;
        }
        gz4 gz4Var = (gz4) obj;
        return gz4Var.f48893a == this.f48893a && gz4Var.f48894b == this.f48894b && gz4Var.f48895c == this.f48895c && gz4Var.f48896d == this.f48896d;
    }

    /* JADX INFO: renamed from: f */
    public final fz4 m50120f() {
        return this.f48896d;
    }

    public final int hashCode() {
        return Objects.hash(gz4.class, this.f48893a, this.f48894b, this.f48895c, this.f48896d);
    }

    public final String toString() {
        String string = this.f48896d.toString();
        int length = string.length();
        String string2 = this.f48895c.toString();
        int length2 = string2.length();
        String string3 = this.f48893a.toString();
        int length3 = string3.length();
        String string4 = this.f48894b.toString();
        StringBuilder sb2 = new StringBuilder(length + 39 + length2 + 12 + length3 + 9 + string4.length() + 1);
        sb2.append("ECDSA Parameters (variant: ");
        sb2.append(string);
        sb2.append(", hashType: ");
        sb2.append(string2);
        sb2.append(", encoding: ");
        sb2.append(string3);
        sb2.append(", curve: ");
        sb2.append(string4);
        sb2.append(")");
        return sb2.toString();
    }
}

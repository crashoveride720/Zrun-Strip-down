package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class b05 extends c25 {

    /* JADX INFO: renamed from: a */
    public final zz4 f43301a;

    /* JADX INFO: renamed from: b */
    public final a05 f43302b;

    public b05(zz4 zz4Var, a05 a05Var) {
        this.f43301a = zz4Var;
        this.f43302b = a05Var;
    }

    /* JADX INFO: renamed from: b */
    public static b05 m46787b(zz4 zz4Var, a05 a05Var) {
        return new b05(zz4Var, a05Var);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f43302b != a05.f42480c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b05)) {
            return false;
        }
        b05 b05Var = (b05) obj;
        return b05Var.f43301a == this.f43301a && b05Var.f43302b == this.f43302b;
    }

    public final int hashCode() {
        return Objects.hash(b05.class, this.f43301a, this.f43302b);
    }

    public final String toString() {
        String string = this.f43301a.toString();
        int length = string.length();
        String string2 = this.f43302b.toString();
        StringBuilder sb2 = new StringBuilder(length + 47 + string2.length() + 1);
        sb2.append("ML-DSA Parameters (ML-DSA instance: ");
        sb2.append(string);
        sb2.append(", variant: ");
        sb2.append(string2);
        sb2.append(")");
        return sb2.toString();
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class al4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final String f42843a;

    /* JADX INFO: renamed from: b */
    public final zk4 f42844b;

    public al4(String str, zk4 zk4Var) {
        this.f42843a = str;
        this.f42844b = zk4Var;
    }

    /* JADX INFO: renamed from: b */
    public static al4 m46339b(String str, zk4 zk4Var) {
        return new al4(str, zk4Var);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f42844b != zk4.f61126c;
    }

    /* JADX INFO: renamed from: c */
    public final String m46340c() {
        return this.f42843a;
    }

    /* JADX INFO: renamed from: d */
    public final zk4 m46341d() {
        return this.f42844b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof al4)) {
            return false;
        }
        al4 al4Var = (al4) obj;
        return al4Var.f42843a.equals(this.f42843a) && al4Var.f42844b.equals(this.f42844b);
    }

    public final int hashCode() {
        return Objects.hash(al4.class, this.f42843a, this.f42844b);
    }

    public final String toString() {
        String string = this.f42844b.toString();
        String str = this.f42843a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 45 + string.length() + 1);
        sb2.append("LegacyKmsAead Parameters (keyUri: ");
        sb2.append(str);
        sb2.append(", variant: ");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}

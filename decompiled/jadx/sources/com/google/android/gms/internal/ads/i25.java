package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i25 extends c25 {

    /* JADX INFO: renamed from: a */
    public final f25 f49730a;

    /* JADX INFO: renamed from: b */
    public final g25 f49731b;

    /* JADX INFO: renamed from: c */
    public final h25 f49732c;

    public i25(f25 f25Var, int i10, g25 g25Var, h25 h25Var) {
        this.f49730a = f25Var;
        this.f49731b = g25Var;
        this.f49732c = h25Var;
    }

    /* JADX INFO: renamed from: b */
    public static i25 m50578b(h25 h25Var) {
        return new i25(f25.f47310b, 64, g25.f48100b, h25Var);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f49732c != h25.f49073c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i25)) {
            return false;
        }
        i25 i25Var = (i25) obj;
        return i25Var.f49730a == this.f49730a && i25Var.f49731b == this.f49731b && i25Var.f49732c == this.f49732c;
    }

    public final int hashCode() {
        return Objects.hash(i25.class, this.f49730a, 64, this.f49731b, this.f49732c);
    }

    public final String toString() {
        String string = this.f49730a.toString();
        int length = string.length();
        String string2 = this.f49731b.toString();
        int length2 = string2.length();
        String string3 = this.f49732c.toString();
        StringBuilder sb2 = new StringBuilder(length + 12 + length2 + 20 + string3.length());
        sb2.append("SLH-DSA-");
        sb2.append(string);
        sb2.append("-128");
        sb2.append(string2);
        sb2.append(" instance, variant: ");
        sb2.append(string3);
        return sb2.toString();
    }
}

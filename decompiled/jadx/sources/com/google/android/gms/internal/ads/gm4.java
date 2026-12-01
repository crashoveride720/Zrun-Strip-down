package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class gm4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final fm4 f48416a;

    /* JADX INFO: renamed from: b */
    public final int f48417b;

    public gm4(fm4 fm4Var, int i10) {
        this.f48416a = fm4Var;
        this.f48417b = i10;
    }

    /* JADX INFO: renamed from: b */
    public static gm4 m49785b(fm4 fm4Var, int i10) throws GeneralSecurityException {
        if (i10 >= 8 && i10 <= 12) {
            return new gm4(fm4Var, i10);
        }
        C3558d.m15416a("Salt size must be between 8 and 12 bytes");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f48416a != fm4.f47659c;
    }

    /* JADX INFO: renamed from: c */
    public final fm4 m49786c() {
        return this.f48416a;
    }

    /* JADX INFO: renamed from: d */
    public final int m49787d() {
        return this.f48417b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gm4)) {
            return false;
        }
        gm4 gm4Var = (gm4) obj;
        return gm4Var.f48416a == this.f48416a && gm4Var.f48417b == this.f48417b;
    }

    public final int hashCode() {
        return Objects.hash(gm4.class, this.f48416a, Integer.valueOf(this.f48417b));
    }

    public final String toString() {
        String string = this.f48416a.toString();
        int length = string.length();
        int i10 = this.f48417b;
        StringBuilder sb2 = new StringBuilder(length + 48 + String.valueOf(i10).length() + 1);
        sb2.append("X-AES-GCM Parameters (variant: ");
        sb2.append(string);
        sb2.append("salt_size_bytes: ");
        sb2.append(i10);
        sb2.append(")");
        return sb2.toString();
    }
}

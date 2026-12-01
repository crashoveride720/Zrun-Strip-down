package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class om4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final nm4 f53974a;

    public om4(nm4 nm4Var) {
        this.f53974a = nm4Var;
    }

    /* JADX INFO: renamed from: b */
    public static om4 m53944b(nm4 nm4Var) {
        return new om4(nm4Var);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f53974a != nm4.f53424d;
    }

    /* JADX INFO: renamed from: c */
    public final nm4 m53945c() {
        return this.f53974a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof om4) && ((om4) obj).f53974a == this.f53974a;
    }

    public final int hashCode() {
        return Objects.hash(om4.class, this.f53974a);
    }

    public final String toString() {
        String string = this.f53974a.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 40);
        sb2.append("XChaCha20Poly1305 Parameters (variant: ");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}

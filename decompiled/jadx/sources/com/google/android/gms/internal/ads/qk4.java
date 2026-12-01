package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class qk4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final pk4 f55039a;

    public qk4(pk4 pk4Var) {
        this.f55039a = pk4Var;
    }

    /* JADX INFO: renamed from: b */
    public static qk4 m54726b(pk4 pk4Var) {
        return new qk4(pk4Var);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f55039a != pk4.f54548d;
    }

    /* JADX INFO: renamed from: c */
    public final pk4 m54727c() {
        return this.f55039a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qk4) && ((qk4) obj).f55039a == this.f55039a;
    }

    public final int hashCode() {
        return Objects.hash(qk4.class, this.f55039a);
    }

    public final String toString() {
        String string = this.f55039a.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 39);
        sb2.append("ChaCha20Poly1305 Parameters (variant: ");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}

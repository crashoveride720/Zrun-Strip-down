package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class qz4 extends c25 {

    /* JADX INFO: renamed from: a */
    public final pz4 f55268a;

    public qz4(pz4 pz4Var) {
        this.f55268a = pz4Var;
    }

    /* JADX INFO: renamed from: b */
    public static qz4 m54899b(pz4 pz4Var) {
        return new qz4(pz4Var);
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f55268a != pz4.f54719e;
    }

    /* JADX INFO: renamed from: c */
    public final pz4 m54900c() {
        return this.f55268a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qz4) && ((qz4) obj).f55268a == this.f55268a;
    }

    public final int hashCode() {
        return Objects.hash(qz4.class, this.f55268a);
    }

    public final String toString() {
        String string = this.f55268a.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 30);
        sb2.append("Ed25519 Parameters (variant: ");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class iq4 extends yh4 {

    /* JADX INFO: renamed from: a */
    public final ei4 f50034a;

    public iq4(ei4 ei4Var) {
        this.f50034a = ei4Var;
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return !this.f50034a.m48739b().equals(bi4.f44493e);
    }

    /* JADX INFO: renamed from: b */
    public final ei4 m50825b() {
        return this.f50034a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iq4)) {
            return false;
        }
        ei4 ei4Var = ((iq4) obj).f50034a;
        ei4 ei4Var2 = this.f50034a;
        return ei4Var2.m48739b().equals(ei4Var.m48739b()) && ei4Var2.m48740c().equals(ei4Var.m48740c()) && ei4Var2.m48741d().equals(ei4Var.m48741d());
    }

    public final int hashCode() {
        ei4 ei4Var = this.f50034a;
        return Objects.hash(ei4Var.m48740c(), ei4Var.m48741d(), ei4Var.m48739b());
    }

    public final String toString() {
        ei4 ei4Var = this.f50034a;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", ei4Var.m48740c(), ei4Var.m48739b());
    }
}

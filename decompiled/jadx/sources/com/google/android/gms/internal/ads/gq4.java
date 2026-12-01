package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class gq4 extends yh4 {

    /* JADX INFO: renamed from: a */
    public final String f48480a;

    /* JADX INFO: renamed from: b */
    public final bi4 f48481b;

    public /* synthetic */ gq4(String str, bi4 bi4Var, byte[] bArr) {
        this.f48480a = str;
        this.f48481b = bi4Var;
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f48481b != bi4.f44493e;
    }

    public final String toString() {
        return String.format("(typeUrl=%s, outputPrefixType=%s)", this.f48480a, this.f48481b.toString());
    }
}

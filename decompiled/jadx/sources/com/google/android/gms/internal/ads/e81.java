package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class e81 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46812a;

    /* JADX INFO: renamed from: b */
    public final bi5 f46813b;

    public e81(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f46812a = bi5Var2;
        this.f46813b = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static e81 m48590a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new e81(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return true == Boolean.valueOf(c81.m47675a()).booleanValue() ? ((li2) this.f46812a).mo45900p() : ((mk2) this.f46813b).mo45900p();
    }
}

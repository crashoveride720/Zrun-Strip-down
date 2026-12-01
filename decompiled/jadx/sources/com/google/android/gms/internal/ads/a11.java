package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class a11 implements xa2 {

    /* JADX INFO: renamed from: a */
    public final b01 f42487a;

    /* JADX INFO: renamed from: b */
    public final y01 f42488b;

    /* JADX INFO: renamed from: c */
    public b92 f42489c;

    public /* synthetic */ a11(b01 b01Var, y01 y01Var, byte[] bArr) {
        this.f42487a = b01Var;
        this.f42488b = y01Var;
    }

    @Override // com.google.android.gms.internal.ads.xa2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ xa2 mo45897a(b92 b92Var) {
        this.f42489c = b92Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa2
    /* JADX INFO: renamed from: k */
    public final ya2 mo45898k() {
        ai5.m46274c(this.f42489c, b92.class);
        return new b11(this.f42487a, this.f42488b, this.f42489c);
    }
}

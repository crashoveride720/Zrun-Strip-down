package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class uu2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58115a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58116b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58117c;

    public uu2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f58115a = bi5Var2;
        this.f58116b = bi5Var3;
        this.f58117c = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static uu2 m56719a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new uu2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new su2(x83.m57770b(), ((he1) this.f58115a).m50317a(), (PackageInfo) this.f58116b.mo45900p(), ((oy0) this.f58117c).mo45900p());
    }
}

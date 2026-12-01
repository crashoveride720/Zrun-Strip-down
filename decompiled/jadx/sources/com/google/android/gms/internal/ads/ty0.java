package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class ty0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f57454a;

    public ty0(bi5 bi5Var) {
        this.f57454a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ty0 m56357a(bi5 bi5Var) {
        return new ty0(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        ApplicationInfo applicationInfo = ((uy0) this.f57454a).m56801a().getApplicationInfo();
        ai5.m46273b(applicationInfo);
        return applicationInfo;
    }
}

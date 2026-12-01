package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class kz1 implements mf1 {

    /* JADX INFO: renamed from: a */
    public final sv0 f51731a;

    public kz1(sv0 sv0Var) {
        this.f51731a = sv0Var;
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: a */
    public final void mo50160a(Context context) {
        sv0 sv0Var = this.f51731a;
        if (sv0Var != null) {
            sv0Var.destroy();
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: g */
    public final void mo50161g(Context context) {
        sv0 sv0Var = this.f51731a;
        if (sv0Var != null) {
            sv0Var.onPause();
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: h */
    public final void mo50162h(Context context) {
        sv0 sv0Var = this.f51731a;
        if (sv0Var != null) {
            sv0Var.onResume();
        }
    }
}

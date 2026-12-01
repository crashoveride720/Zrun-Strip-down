package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes4.dex */
public final class ot3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54049a;

    public ot3(bi5 bi5Var) {
        this.f54049a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ot3 m54007a(bi5 bi5Var) {
        return new ot3(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        DisplayMetrics displayMetrics = ((Context) this.f54049a.mo45900p()).getResources().getDisplayMetrics();
        ai5.m46273b(displayMetrics);
        return displayMetrics;
    }
}

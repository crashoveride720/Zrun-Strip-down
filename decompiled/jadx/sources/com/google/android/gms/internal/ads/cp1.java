package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class cp1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45438a;

    public cp1(mo1 mo1Var, bi5 bi5Var) {
        this.f45438a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static cp1 m47878a(mo1 mo1Var, bi5 bi5Var) {
        return new cp1(mo1Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = Collections.singleton(new ym1((ed1) this.f45438a.mo45900p(), kq0.f51524h));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

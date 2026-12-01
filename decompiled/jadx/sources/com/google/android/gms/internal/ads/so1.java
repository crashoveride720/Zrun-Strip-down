package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class so1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56530a;

    public so1(mo1 mo1Var, bi5 bi5Var) {
        this.f56530a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static so1 m55754a(mo1 mo1Var, bi5 bi5Var) {
        return new so1(mo1Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = Collections.singleton(new ym1((ed1) this.f56530a.mo45900p(), kq0.f51524h));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

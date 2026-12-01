package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class no1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53443a;

    public no1(mo1 mo1Var, bi5 bi5Var) {
        this.f53443a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static no1 m53534a(mo1 mo1Var, bi5 bi5Var) {
        return new no1(mo1Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = Collections.singleton(new ym1((ed1) this.f53443a.mo45900p(), kq0.f51524h));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

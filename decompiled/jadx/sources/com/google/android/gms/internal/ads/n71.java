package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class n71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final c71 f53156a;

    /* JADX INFO: renamed from: b */
    public final bi5 f53157b;

    public n71(c71 c71Var, bi5 bi5Var) {
        this.f53156a = c71Var;
        this.f53157b = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static n71 m53293a(c71 c71Var, bi5 bi5Var) {
        return new n71(c71Var, bi5Var);
    }

    /* JADX INFO: renamed from: b */
    public static Set m53294b(c71 c71Var, u81 u81Var) {
        Set setSingleton = Collections.singleton(new ym1(u81Var, kq0.f51524h));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return m53294b(this.f53156a, (u81) this.f53157b.mo45900p());
    }
}

package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class q71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54856a;

    public q71(c71 c71Var, bi5 bi5Var) {
        this.f54856a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static q71 m54619a(c71 c71Var, bi5 bi5Var) {
        return new q71(c71Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = Collections.singleton(new ym1((u81) this.f54856a.mo45900p(), kq0.f51524h));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

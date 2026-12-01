package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ip1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f50020a;

    public ip1(bi5 bi5Var) {
        this.f50020a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ip1 m50802a(bi5 bi5Var) {
        return new ip1(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = Collections.singleton(new ym1((cq1) this.f50020a.mo45900p(), kq0.f51524h));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

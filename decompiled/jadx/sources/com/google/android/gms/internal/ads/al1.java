package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class al1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final xk1 f42841a;

    public al1(xk1 xk1Var) {
        this.f42841a = xk1Var;
    }

    /* JADX INFO: renamed from: a */
    public static al1 m46335a(xk1 xk1Var) {
        return new al1(xk1Var);
    }

    /* JADX INFO: renamed from: b */
    public static Set m46336b(xk1 xk1Var) {
        Set set = Collections.EMPTY_SET;
        ai5.m46273b(set);
        return set;
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m46336b(this.f42841a);
    }
}

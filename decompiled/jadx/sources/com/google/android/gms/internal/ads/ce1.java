package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class ce1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final ae1 f45264a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45265b;

    public ce1(ae1 ae1Var, bi5 bi5Var) {
        this.f45264a = ae1Var;
        this.f45265b = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ce1 m47739a(ae1 ae1Var, bi5 bi5Var) {
        return new ce1(ae1Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Context contextM46209f = this.f45264a.m46209f(((uy0) this.f45265b).m56801a());
        ai5.m46273b(contextM46209f);
        return contextM46209f;
    }
}

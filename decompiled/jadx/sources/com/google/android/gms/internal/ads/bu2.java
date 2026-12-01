package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class bu2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44734a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44735b;

    /* JADX INFO: renamed from: c */
    public final bi5 f44736c;

    public bu2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f44734a = bi5Var2;
        this.f44735b = bi5Var3;
        this.f44736c = bi5Var4;
    }

    /* JADX INFO: renamed from: b */
    public static bu2 m47363b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new bu2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zt2 mo45900p() {
        return new zt2(x83.m57770b(), ((t61) this.f44734a).m56018a(), (Context) this.f44735b.mo45900p(), ((ei5) this.f44736c).mo45900p());
    }
}

package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class fd1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47487a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47488b;

    /* JADX INFO: renamed from: c */
    public final bi5 f47489c;

    /* JADX INFO: renamed from: d */
    public final bi5 f47490d;

    /* JADX INFO: renamed from: e */
    public final bi5 f47491e;

    public fd1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        this.f47487a = bi5Var;
        this.f47488b = bi5Var2;
        this.f47489c = bi5Var3;
        this.f47490d = bi5Var5;
        this.f47491e = bi5Var6;
    }

    /* JADX INFO: renamed from: a */
    public static fd1 m49190a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        return new fd1(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ed1((jf1) this.f47487a.mo45900p(), ((x91) this.f47488b).m57774a(), (ScheduledExecutorService) this.f47489c.mo45900p(), x83.m57770b(), ((y91) this.f47490d).m58175a(), (mh1) this.f47491e.mo45900p());
    }
}

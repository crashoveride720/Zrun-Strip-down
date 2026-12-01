package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public final class lg3 extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ mg3 f51977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Timer f51978b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ng3 f51979c;

    public lg3(ng3 ng3Var, mg3 mg3Var, Timer timer) {
        this.f51977a = mg3Var;
        this.f51978b = timer;
        Objects.requireNonNull(ng3Var);
        this.f51979c = ng3Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f51979c.m53468g().m58235b();
        this.f51977a.mo52786X(true);
        this.f51978b.cancel();
    }
}

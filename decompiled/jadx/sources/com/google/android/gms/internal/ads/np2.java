package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class np2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f53455a;

    /* JADX INFO: renamed from: b */
    public final t53 f53456b;

    /* JADX INFO: renamed from: c */
    public final bq0 f53457c;

    public np2(tf4 tf4Var, t53 t53Var, bq0 bq0Var) {
        this.f53455a = tf4Var;
        this.f53456b = t53Var;
        this.f53457c = bq0Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ op2 m53540a() {
        return new op2(this.f53456b.f56834k, this.f53457c.m47210k());
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f53455a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.mp2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f52781a.m53540a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 9;
    }
}

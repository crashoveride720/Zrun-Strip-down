package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9623x1 implements InterfaceExecutorC9660y1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Executor f59471a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ev1 f59472b;

    public C9623x1(Executor executor, ev1 ev1Var) {
        this.f59471a = executor;
        this.f59472b = ev1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f59471a.execute(runnable);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceExecutorC9660y1
    /* JADX INFO: renamed from: k */
    public final void mo57675k() {
        this.f59472b.mo48188a(this.f59471a);
    }
}

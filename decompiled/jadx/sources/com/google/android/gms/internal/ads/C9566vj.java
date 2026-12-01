package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9566vj {

    /* JADX INFO: renamed from: a */
    public final Executor f58504a;

    public C9566vj(Handler handler) {
        this.f58504a = new ExecutorC9492tj(this, handler);
    }

    /* JADX INFO: renamed from: a */
    public final void m56988a(AbstractC8971fk abstractC8971fk, C9194lk c9194lk, Runnable runnable) {
        abstractC8971fk.m49317s();
        abstractC8971fk.m49303b("post-response");
        ((ExecutorC9492tj) this.f58504a).f57039a.post(new RunnableC9529uj(abstractC8971fk, c9194lk, runnable));
    }

    /* JADX INFO: renamed from: b */
    public final void m56989b(AbstractC8971fk abstractC8971fk, C9306ok c9306ok) {
        abstractC8971fk.m49303b("post-error");
        ((ExecutorC9492tj) this.f58504a).f57039a.post(new RunnableC9529uj(abstractC8971fk, C9194lk.m52326b(c9306ok), null));
    }
}

package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tj */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC9492tj implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Handler f57039a;

    public ExecutorC9492tj(C9566vj c9566vj, Handler handler) {
        this.f57039a = handler;
        Objects.requireNonNull(c9566vj);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f57039a.post(runnable);
    }
}

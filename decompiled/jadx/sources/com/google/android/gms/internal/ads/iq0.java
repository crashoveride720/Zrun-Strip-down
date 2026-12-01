package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p657ud.C19070s;
import p781zd.C21148d2;
import p781zd.HandlerC21187n1;

/* JADX INFO: loaded from: classes4.dex */
public final class iq0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Handler f50030a = new HandlerC21187n1(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            this.f50030a.post(runnable);
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th2) {
            C19070s.m92441g();
            C21148d2.m98838p(C19070s.m92446l().m57520u(), th2);
            throw th2;
        }
    }
}

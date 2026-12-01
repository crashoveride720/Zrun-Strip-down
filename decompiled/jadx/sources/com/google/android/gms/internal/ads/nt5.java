package com.google.android.gms.internal.ads;

import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class nt5 {

    /* JADX INFO: renamed from: a */
    public final Handler f53518a;

    /* JADX INFO: renamed from: b */
    public final AudioTrack$StreamEventCallback f53519b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ot5 f53520c;

    public /* synthetic */ nt5(ot5 ot5Var, byte[] bArr) {
        Objects.requireNonNull(ot5Var);
        this.f53520c = ot5Var;
        final Handler handlerM52683D = m93.m52683D(null);
        this.f53518a = handlerM52683D;
        lt5 lt5Var = new lt5(this);
        this.f53519b = lt5Var;
        Objects.requireNonNull(handlerM52683D);
        ot5Var.m54014g().registerStreamEventCallback(new Executor() { // from class: com.google.android.gms.internal.ads.mt5
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handlerM52683D.post(runnable);
            }
        }, lt5Var);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m53619a() {
        this.f53520c.m54014g().unregisterStreamEventCallback(this.f53519b);
        this.f53518a.removeCallbacksAndMessages(null);
    }
}

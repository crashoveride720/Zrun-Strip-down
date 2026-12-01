package com.zijun.baidu.location;

import android.os.Handler;
import android.os.Looper;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
final class HandlerTimeoutScheduler implements TimeoutScheduler {
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m66776a(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.invoke();
    }

    @Override // com.zijun.baidu.location.TimeoutScheduler
    public TimeoutScheduler.CancelHandle postDelayed(long j10, final InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        final Runnable runnable = new Runnable() { // from class: com.zijun.baidu.location.b
            @Override // java.lang.Runnable
            public final void run() {
                HandlerTimeoutScheduler.m66776a(interfaceC16556a);
            }
        };
        this.handler.postDelayed(runnable, j10);
        return new TimeoutScheduler.CancelHandle() { // from class: com.zijun.baidu.location.HandlerTimeoutScheduler.postDelayed.1
            @Override // com.zijun.baidu.location.TimeoutScheduler.CancelHandle
            public void cancel() {
                HandlerTimeoutScheduler.this.handler.removeCallbacks(runnable);
            }
        };
    }
}

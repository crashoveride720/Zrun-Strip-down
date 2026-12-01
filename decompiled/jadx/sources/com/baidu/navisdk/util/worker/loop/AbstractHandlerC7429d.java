package com.baidu.navisdk.util.worker.loop;

import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.crash.C4644c;
import com.baidu.navisdk.util.common.C7295v0;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.loop.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC7429d extends AbstractHandlerC4544d {
    public AbstractHandlerC7429d() {
        super(C7295v0.m38318d().m38203b());
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        try {
            onMessage(message);
        } catch (Throwable th2) {
            C4644c.f22156c.m20819a().m20817a(Thread.currentThread(), th2);
        }
    }

    public abstract void onMessage(Message message);

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j10) {
        return super.sendMessageAtTime(message, j10);
    }
}

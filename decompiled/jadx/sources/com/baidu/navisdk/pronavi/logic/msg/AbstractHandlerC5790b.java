package com.baidu.navisdk.pronavi.logic.msg;

import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.crash.C4644c;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.msg.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractHandlerC5790b extends AbstractHandlerC4544d {
    public AbstractHandlerC5790b() {
        super(C5789a.m28265d().m38203b());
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

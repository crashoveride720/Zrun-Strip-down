package com.baidu.navisdk.base.msg;

import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;

/* JADX INFO: renamed from: com.baidu.navisdk.base.msg.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractHandlerC4459b extends AbstractHandlerC4544d {
    public AbstractHandlerC4459b() {
        super(C4458a.m19736d().m38203b());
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
        onMessage(message);
    }

    public abstract void onMessage(Message message);

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j10) {
        return super.sendMessageAtTime(message, j10);
    }
}

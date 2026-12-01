package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC7696i extends Handler {
    public AbstractHandlerC7696i(Looper looper) {
        super(looper);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo16916a(Message message);

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.copyFrom(message);
        mo16916a(messageObtain);
        messageObtain.recycle();
    }
}

package com.efs.sdk.base.core.p244d;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.concurrent.C8318a;

/* JADX INFO: renamed from: com.efs.sdk.base.core.d.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC8301a extends Handler {

    /* JADX INFO: renamed from: a */
    public ControllerCenter f40186a;

    public AbstractHandlerC8301a() {
        super(C8318a.f40248a.getLooper());
        sendEmptyMessageDelayed(0, 60000L);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo44008a();

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        mo44008a();
        sendEmptyMessageDelayed(0, 60000L);
    }
}

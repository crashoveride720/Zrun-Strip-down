package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.l */
/* JADX INFO: loaded from: classes2.dex */
class HandlerC3623l extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ LBSAuthManager f16542a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3623l(LBSAuthManager lBSAuthManager, Looper looper) {
        super(looper);
        this.f16542a = lBSAuthManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C3613b.m15622a("handleMessage !!");
        if (message.what == 0) {
            this.f16542a.m15603a((JSONObject) message.obj);
        }
        LBSAuthManagerListener lBSAuthManagerListener = (LBSAuthManagerListener) LBSAuthManager.f16501j.get(message.getData().getString("listenerKey"));
        C3613b.m15622a("handleMessage listener = " + lBSAuthManagerListener);
        if (lBSAuthManagerListener != null) {
            lBSAuthManagerListener.onAuthResult(message.what, message.obj.toString());
        }
    }
}

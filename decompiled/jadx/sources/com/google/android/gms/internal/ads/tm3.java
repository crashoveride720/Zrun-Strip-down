package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class tm3 extends Handler {
    public tm3(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: a */
    public void mo56182a(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        mo56182a(message);
    }
}

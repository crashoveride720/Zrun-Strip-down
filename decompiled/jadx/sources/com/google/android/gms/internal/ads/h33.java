package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class h33 implements k02 {

    /* JADX INFO: renamed from: a */
    public Message f49079a;

    public /* synthetic */ h33(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final h33 m50156a(Message message, i43 i43Var) {
        this.f49079a = message;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m50157b(Handler handler) {
        Message message = this.f49079a;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        this.f49079a = null;
        i43.m50582n(this);
        return zSendMessageAtFrontOfQueue;
    }

    @Override // com.google.android.gms.internal.ads.k02
    /* JADX INFO: renamed from: k */
    public final void mo50158k() {
        Message message = this.f49079a;
        message.getClass();
        message.sendToTarget();
        this.f49079a = null;
        i43.m50582n(this);
    }

    public h33() {
        throw null;
    }
}

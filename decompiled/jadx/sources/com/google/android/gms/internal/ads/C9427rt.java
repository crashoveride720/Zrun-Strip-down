package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9427rt extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC9464st f55792a;

    public C9427rt(ViewOnAttachStateChangeListenerC9464st viewOnAttachStateChangeListenerC9464st) {
        Objects.requireNonNull(viewOnAttachStateChangeListenerC9464st);
        this.f55792a = viewOnAttachStateChangeListenerC9464st;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f55792a.m55820d();
    }
}

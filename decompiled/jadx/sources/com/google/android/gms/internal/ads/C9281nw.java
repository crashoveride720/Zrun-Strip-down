package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9281nw extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC9430rw f53538a;

    public C9281nw(ViewOnAttachStateChangeListenerC9430rw viewOnAttachStateChangeListenerC9430rw) {
        Objects.requireNonNull(viewOnAttachStateChangeListenerC9430rw);
        this.f53538a = viewOnAttachStateChangeListenerC9430rw;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f53538a.m55319g(3);
    }
}

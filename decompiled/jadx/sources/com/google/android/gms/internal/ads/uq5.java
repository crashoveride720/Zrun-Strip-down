package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class uq5 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wq5 f58048a;

    public /* synthetic */ uq5(wq5 wq5Var, byte[] bArr) {
        Objects.requireNonNull(wq5Var);
        this.f58048a = wq5Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (isInitialStickyBroadcast()) {
            return;
        }
        wq5 wq5Var = this.f58048a;
        wq5Var.m57542h(qq5.m54798b(context, intent, wq5Var.m57546l(), wq5Var.m57544j(), wq5Var.m57541g()));
    }
}

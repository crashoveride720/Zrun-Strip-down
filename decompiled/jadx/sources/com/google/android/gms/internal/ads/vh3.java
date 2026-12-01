package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vh3 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wh3 f58496a;

    public vh3(wh3 wh3Var) {
        Objects.requireNonNull(wh3Var);
        this.f58496a = wh3Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            wh3 wh3Var = this.f58496a;
            wh3Var.m57408d(true, wh3Var.m57410f());
            wh3Var.m57409e(true);
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            wh3 wh3Var2 = this.f58496a;
            wh3Var2.m57408d(false, wh3Var2.m57410f());
            wh3Var2.m57409e(false);
        }
    }
}

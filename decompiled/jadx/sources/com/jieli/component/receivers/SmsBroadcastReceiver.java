package com.jieli.component.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
public class SmsBroadcastReceiver extends BroadcastReceiver {
    private Context context;
    private final String tag = getClass().getSimpleName();

    public SmsBroadcastReceiver(Context context) {
        this.context = context;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
        context.registerReceiver(this, intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
    }

    public void release() {
        this.context.unregisterReceiver(this);
        this.context = null;
    }
}

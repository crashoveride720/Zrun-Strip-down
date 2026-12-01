package com.zijun.zrun.core.services;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p710wl.C19732c;

/* JADX INFO: loaded from: classes5.dex */
public final class BluetoothStateReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    @SuppressLint({"ImplicitSamInstance"})
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        String action = intent.getAction();
        if (action != null && action.hashCode() == -1530327060 && action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
            if (intExtra == 10) {
                C19732c.f98433a.m94242c(context, "BluetoothStateReceiver.STATE_OFF");
            } else {
                if (intExtra != 12) {
                    return;
                }
                C19732c.m94240b(C19732c.f98433a, context, "BluetoothStateReceiver.STATE_ON", null, 4, null);
            }
        }
    }
}

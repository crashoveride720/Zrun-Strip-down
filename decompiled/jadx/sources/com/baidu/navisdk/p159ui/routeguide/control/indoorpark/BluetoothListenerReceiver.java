package com.baidu.navisdk.p159ui.routeguide.control.indoorpark;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public class BluetoothListenerReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private InterfaceC6809a f32277a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.BluetoothListenerReceiver$a */
    public interface InterfaceC6809a {
        /* JADX INFO: renamed from: a */
        void mo30801a(boolean z10);
    }

    public BluetoothListenerReceiver(InterfaceC6809a interfaceC6809a) {
        this.f32277a = interfaceC6809a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        InterfaceC6809a interfaceC6809a;
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0);
            if (intExtra != 10) {
                if (intExtra == 12 && (interfaceC6809a = this.f32277a) != null) {
                    interfaceC6809a.mo30801a(true);
                    return;
                }
                return;
            }
            InterfaceC6809a interfaceC6809a2 = this.f32277a;
            if (interfaceC6809a2 != null) {
                interfaceC6809a2.mo30801a(false);
            }
        }
    }
}

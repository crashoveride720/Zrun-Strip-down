package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6845a;

/* JADX INFO: loaded from: classes3.dex */
public class RGHMHeatStrategy {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6845a f32430a;

    /* JADX INFO: renamed from: b */
    private final C6840e f32431b;

    /* JADX INFO: renamed from: c */
    private final BatteryReceiver f32432c = new BatteryReceiver();

    public class BatteryReceiver extends BroadcastReceiver {
        private BatteryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            RGHMHeatStrategy.this.m34998a(intent);
        }
    }

    public RGHMHeatStrategy(C6840e c6840e, InterfaceC6845a interfaceC6845a) {
        this.f32430a = interfaceC6845a;
        this.f32431b = c6840e;
    }

    /* JADX INFO: renamed from: a */
    private int m34997a(int i10, int i11) {
        if (this.f32431b == null) {
            return -1;
        }
        int i12 = 0;
        for (int i13 = 1; i13 <= 3 && m35000a(i10, i11, this.f32431b.m35052a().get(Integer.valueOf(i13))); i13++) {
            i12 = i13;
        }
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public void m35002b(Context context) {
        try {
            context.unregisterReceiver(this.f32432c);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35001a(Context context) {
        Intent intentRegisterReceiver;
        int i10 = Build.VERSION.SDK_INT;
        BatteryReceiver batteryReceiver = this.f32432c;
        if (i10 >= 33) {
            intentRegisterReceiver = context.registerReceiver(batteryReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        } else {
            intentRegisterReceiver = context.registerReceiver(batteryReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        }
        m34998a(intentRegisterReceiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34998a(Intent intent) {
        int iM34997a;
        InterfaceC6845a interfaceC6845a;
        if (intent == null || (iM34997a = m34997a(intent.getIntExtra("temperature", 0) / 10, intent.getIntExtra("health", 0))) == -1 || (interfaceC6845a = this.f32430a) == null) {
            return;
        }
        interfaceC6845a.mo35091a(iM34997a);
    }

    /* JADX INFO: renamed from: a */
    private boolean m35000a(int i10, int i11, C6840e.a aVar) {
        if (aVar == null) {
            return false;
        }
        boolean z10 = aVar.m35056b() == -1 || i10 >= aVar.m35056b();
        if (aVar.m35055a() == -1 || i11 == aVar.m35055a()) {
            return z10;
        }
        return false;
    }
}

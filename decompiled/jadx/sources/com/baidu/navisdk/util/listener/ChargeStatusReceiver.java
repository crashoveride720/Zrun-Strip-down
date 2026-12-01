package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4760h;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class ChargeStatusReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static boolean f35067a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f35068b = false;

    /* JADX INFO: renamed from: c */
    private static ChargeStatusReceiver f35069c = new ChargeStatusReceiver();

    private ChargeStatusReceiver() {
    }

    /* JADX INFO: renamed from: a */
    public static void m38597a(Context context) {
        if (context == null || f35067a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.setPriority(Integer.MAX_VALUE);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(f35069c, intentFilter, 4);
            } else {
                context.registerReceiver(f35069c, intentFilter);
            }
            f35067a = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38598b(Context context) {
        if (context == null || !f35067a) {
            return;
        }
        f35067a = false;
        try {
            context.unregisterReceiver(f35069c);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BatteryStatusReceiver", "battery action:" + action);
        }
        if ("android.intent.action.ACTION_POWER_CONNECTED".equals(action)) {
            f35068b = true;
        } else if ("android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
            f35068b = false;
        }
        C4751a.m21395a().m21403a(new C4760h(f35068b, -1));
    }
}

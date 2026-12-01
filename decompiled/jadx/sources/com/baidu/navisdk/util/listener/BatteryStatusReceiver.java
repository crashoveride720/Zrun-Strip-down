package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes3.dex */
public class BatteryStatusReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static boolean f35065a = false;

    /* JADX INFO: renamed from: b */
    private static BatteryStatusReceiver f35066b = new BatteryStatusReceiver();

    private BatteryStatusReceiver() {
    }

    /* JADX INFO: renamed from: a */
    public static void m38595a(Context context) {
        if (context == null || f35065a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        intentFilter.setPriority(Integer.MAX_VALUE);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(f35066b, intentFilter, 4);
            } else {
                context.registerReceiver(f35066b, intentFilter);
            }
            f35065a = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38596b(Context context) {
        if (context == null || !f35065a) {
            return;
        }
        f35065a = false;
        try {
            context.unregisterReceiver(f35066b);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.intent.action.BATTERY_CHANGED".equals(action)) {
            int i10 = intent.getExtras().getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
            int i11 = intent.getExtras().getInt("scale", 100);
            if (100 != i11 && i11 != 0) {
                int i12 = (i10 * 100) / i11;
            }
            LogUtil.m37974e("BatteryStatusReceiver", "battery action:" + action + "status = " + intent.getIntExtra("status", 1));
        }
    }
}

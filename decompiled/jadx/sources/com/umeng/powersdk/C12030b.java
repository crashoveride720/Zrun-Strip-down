package com.umeng.powersdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: renamed from: com.umeng.powersdk.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12030b {

    /* JADX INFO: renamed from: a */
    private static Context f68737a;

    /* JADX INFO: renamed from: com.umeng.powersdk.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C12030b f68738a = new C12030b(0);
    }

    private C12030b() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C12029a m66053a() {
        C12029a c12029a;
        C12029a c12029a2 = null;
        try {
            Intent intentRegisterReceiver = f68737a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i10 = 0;
            int intExtra = intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", 0);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", 0);
            int i11 = -1;
            if (intExtra4 != 1) {
                if (intExtra4 == 2) {
                    i11 = 1;
                } else if (intExtra4 == 3 || intExtra4 == 4) {
                    i11 = 0;
                } else if (intExtra4 == 5) {
                    i11 = 2;
                }
            }
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", 0);
            if (intExtra5 == 1) {
                i10 = 1;
            } else if (intExtra5 == 2) {
                i10 = 2;
            }
            c12029a = new C12029a();
            try {
                c12029a.f68731a = intExtra;
                c12029a.f68732b = intExtra2;
                c12029a.f68734d = i11;
                c12029a.f68733c = intExtra3;
                c12029a.f68735e = i10;
                c12029a.f68736f = System.currentTimeMillis();
            } catch (Throwable unused) {
                c12029a2 = c12029a;
                c12029a = c12029a2;
            }
        } catch (Throwable unused2) {
        }
        return c12029a;
    }

    public /* synthetic */ C12030b(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C12030b m66052a(Context context) {
        if (f68737a == null && context != null) {
            f68737a = context.getApplicationContext();
        }
        return a.f68738a;
    }
}

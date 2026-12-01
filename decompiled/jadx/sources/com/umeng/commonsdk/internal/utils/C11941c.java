package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.internal.C11935b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11941c {

    /* JADX INFO: renamed from: a */
    private static final String f68157a = "BatteryUtils";

    /* JADX INFO: renamed from: b */
    private static boolean f68158b = false;

    /* JADX INFO: renamed from: c */
    private static Context f68159c;

    /* JADX INFO: renamed from: d */
    private BroadcastReceiver f68160d;

    /* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11941c f68162a = new C11941c();

        private a() {
        }
    }

    private C11941c() {
        this.f68160d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.c.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "ACTION_BATTERY_CHANGED：battery info cc.");
                        int i10 = 0;
                        int intExtra = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
                        int intExtra2 = intent.getIntExtra("voltage", 0);
                        int intExtra3 = intent.getIntExtra("temperature", 0);
                        int intExtra4 = intent.getIntExtra("status", 0);
                        int i11 = -1;
                        if (intExtra4 != 1) {
                            if (intExtra4 == 2) {
                                i11 = 1;
                            } else if (intExtra4 == 4) {
                                i11 = 0;
                            } else if (intExtra4 == 5) {
                                i11 = 2;
                            }
                        }
                        int intExtra5 = intent.getIntExtra("plugged", 0);
                        if (intExtra5 == 1) {
                            i10 = 1;
                        } else if (intExtra5 == 2) {
                            i10 = 2;
                        }
                        C11940b c11940b = new C11940b();
                        c11940b.f68151a = intExtra;
                        c11940b.f68152b = intExtra2;
                        c11940b.f68154d = i11;
                        c11940b.f68153c = intExtra3;
                        c11940b.f68155e = i10;
                        c11940b.f68156f = System.currentTimeMillis();
                        UMWorkDispatch.sendEvent(context, C11934a.f68106h, C11935b.m65413a(C11941c.f68159c).m65414a(), c11940b);
                        C11941c.this.m65472c();
                    }
                } catch (Throwable th2) {
                    UMCrashManager.reportCrash(C11941c.f68159c, th2);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static C11941c m65468a(Context context) {
        if (f68159c == null && context != null) {
            f68159c = context.getApplicationContext();
        }
        return a.f68162a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m65471b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f68159c.registerReceiver(this.f68160d, intentFilter);
            f68158b = true;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f68159c, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m65472c() {
        try {
            f68159c.unregisterReceiver(this.f68160d);
            f68158b = false;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f68159c, th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m65470a() {
        return f68158b;
    }
}

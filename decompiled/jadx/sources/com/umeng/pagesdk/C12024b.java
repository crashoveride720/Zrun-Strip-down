package com.umeng.pagesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: renamed from: com.umeng.pagesdk.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12024b {

    /* JADX INFO: renamed from: a */
    private static boolean f68697a = false;

    /* JADX INFO: renamed from: b */
    private static Context f68698b;

    /* JADX INFO: renamed from: c */
    private b f68699c;

    /* JADX INFO: renamed from: d */
    private BroadcastReceiver f68700d;

    /* JADX INFO: renamed from: com.umeng.pagesdk.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C12024b f68702a = new C12024b(0);
    }

    /* JADX INFO: renamed from: com.umeng.pagesdk.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo66042a(C12023a c12023a);
    }

    private C12024b() {
        this.f68700d = new BroadcastReceiver() { // from class: com.umeng.pagesdk.b.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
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
                        C12023a c12023a = new C12023a();
                        c12023a.f68691a = intExtra;
                        c12023a.f68692b = intExtra2;
                        c12023a.f68694d = i11;
                        c12023a.f68693c = intExtra3;
                        c12023a.f68695e = i10;
                        c12023a.f68696f = System.currentTimeMillis();
                        if (C12024b.this.f68699c != null) {
                            C12024b.this.f68699c.mo66042a(c12023a);
                        }
                        C12024b.this.m66037b();
                    }
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m66037b() {
        try {
            f68698b.unregisterReceiver(this.f68700d);
            f68697a = false;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C12023a m66039a() {
        C12023a c12023a;
        C12023a c12023a2 = null;
        try {
            Intent intentRegisterReceiver = f68698b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i10 = 0;
            int intExtra = intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", 0);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", 0);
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
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", 0);
            if (intExtra5 == 1) {
                i10 = 1;
            } else if (intExtra5 == 2) {
                i10 = 2;
            }
            c12023a = new C12023a();
            try {
                c12023a.f68691a = intExtra;
                c12023a.f68692b = intExtra2;
                c12023a.f68694d = i11;
                c12023a.f68693c = intExtra3;
                c12023a.f68695e = i10;
                c12023a.f68696f = System.currentTimeMillis();
            } catch (Throwable unused) {
                c12023a2 = c12023a;
                c12023a = c12023a2;
            }
        } catch (Throwable unused2) {
        }
        return c12023a;
    }

    public /* synthetic */ C12024b(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C12024b m66036a(Context context) {
        if (f68698b == null && context != null) {
            f68698b = context.getApplicationContext();
        }
        return a.f68702a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66040a(b bVar) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f68698b.registerReceiver(this.f68700d, intentFilter);
            f68697a = true;
            this.f68699c = bVar;
        } catch (Throwable unused) {
        }
    }
}

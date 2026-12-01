package com.umeng.powersdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class PowerManager {
    public static final String TAG = "PowerManager";

    /* JADX INFO: renamed from: a */
    private static Context f68727a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f68728b = false;

    /* JADX INFO: renamed from: c */
    private static EfsReporter f68729c = null;

    /* JADX INFO: renamed from: d */
    private static PowerConfigManager f68730d = null;
    public static boolean isDebug = true;

    public static Context getApplicationContext() {
        return f68727a;
    }

    public static PowerConfigManager getPowerConfigManager() {
        return f68730d;
    }

    public static EfsReporter getReporter() {
        return f68729c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[Catch: all -> 0x007f, TryCatch #1 {all -> 0x007f, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:31:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x001d A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #1 {all -> 0x007f, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:31:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x007f, TryCatch #1 {all -> 0x007f, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:31:0x0006 }] */
    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init power manager error! parameter is null!";
                } else {
                    if (isInit()) {
                        f68727a = context.getApplicationContext();
                        f68729c = efsReporter;
                        f68730d = new PowerConfigManager(context, efsReporter);
                        f68728b = true;
                        final C12031c c12031c = C12031c.a.f68755a;
                        try {
                            if (getPowerConfigManager() == null && getPowerConfigManager().enableTracer()) {
                                SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("efs_power", 0);
                                if (sharedPreferences != null) {
                                    c12031c.f68740b = sharedPreferences.getInt("apm_powerperf_collect_interval", 5);
                                    c12031c.f68741c = sharedPreferences.getInt("apm_powerperf_collect_max_period_sec", 100);
                                }
                                final HandlerThread handlerThread = new HandlerThread("power-info");
                                handlerThread.start();
                                final Handler handler = new Handler(handlerThread.getLooper()) { // from class: com.umeng.powersdk.c.1
                                    @Override // android.os.Handler
                                    public final void handleMessage(Message message) {
                                        super.handleMessage(message);
                                        if (message.what == C12031c.this.f68739a) {
                                            try {
                                                handlerThread.quit();
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    }
                                };
                                handler.post(new Runnable() { // from class: com.umeng.powersdk.c.2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            final C12031c c12031c2 = C12031c.this;
                                            final Handler handler2 = handler;
                                            final int i10 = c12031c2.f68740b;
                                            final int i11 = c12031c2.f68741c;
                                            final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                            handler2.post(new Runnable() { // from class: com.umeng.powersdk.c.3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    if (C12031c.this.f68743e) {
                                                        if (SystemClock.elapsedRealtime() - jElapsedRealtime > i11 * 1000) {
                                                            handler2.sendEmptyMessage(C12031c.this.f68739a);
                                                            return;
                                                        }
                                                        try {
                                                            EfsJSONLog efsJSONLog = new EfsJSONLog("powerperf");
                                                            efsJSONLog.put("power", C12031c.this.m66055a());
                                                            EfsReporter reporter = PowerManager.getReporter();
                                                            if (reporter != null) {
                                                                reporter.send(efsJSONLog);
                                                            }
                                                        } catch (Throwable unused) {
                                                        }
                                                    }
                                                    handler2.postDelayed(this, i10 * 1000);
                                                }
                                            });
                                        } catch (Throwable unused) {
                                            handler.sendEmptyMessage(C12031c.this.f68739a);
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    if (isDebug) {
                        return;
                    } else {
                        str = "invalid init ！";
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else {
            if (isInit()) {
                f68727a = context.getApplicationContext();
                f68729c = efsReporter;
                f68730d = new PowerConfigManager(context, efsReporter);
                f68728b = true;
                final C12031c c12031c2 = C12031c.a.f68755a;
                if (getPowerConfigManager() == null) {
                    return;
                } else {
                    return;
                }
            }
            if (isDebug) {
                return;
            } else {
                str = "invalid init ！";
            }
        }
        Log.e(TAG, str);
    }

    public static boolean isInit() {
        return f68728b;
    }

    public static void onActivityResumed(Activity activity) {
        C12031c c12031c = C12031c.a.f68755a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer()) {
                c12031c.f68742d = new WeakReference<>(activity);
            }
        } catch (Throwable unused) {
        }
    }

    public static void onActivityStarted(Activity activity) {
        C12031c c12031c = C12031c.a.f68755a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer() && activity != null) {
                if (c12031c.f68745g) {
                    c12031c.f68745g = false;
                    return;
                }
                int i10 = c12031c.f68744f + 1;
                c12031c.f68744f = i10;
                if (i10 == 1) {
                    c12031c.f68743e = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void onActivityStopped(Activity activity) {
        C12031c c12031c = C12031c.a.f68755a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer() && activity != null) {
                if (activity.isChangingConfigurations()) {
                    c12031c.f68745g = true;
                    return;
                }
                int i10 = c12031c.f68744f - 1;
                c12031c.f68744f = i10;
                if (i10 == 0) {
                    c12031c.f68743e = false;
                }
            }
        } catch (Throwable unused) {
        }
    }
}

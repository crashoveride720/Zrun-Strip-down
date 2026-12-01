package com.efs.sdk.launch;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;

/* JADX INFO: loaded from: classes3.dex */
public class LaunchManager {
    public static final String APP_ATTACH_BASE_CONTEXT = "app_attachBaseContext";
    public static final String APP_CONSTRUCT = "app_<init>";
    public static final String APP_ON_CREATE = "app_onCreate";
    public static final String PAGE_ON_CREATE = "page_onCreate";
    public static final String PAGE_ON_RESUME = "page_onResume";
    public static final String PAGE_ON_RE_START = "page_onReStart";
    public static final String PAGE_ON_START = "page_onStart";
    public static final String PAGE_ON_STOP = "page_onStop";
    public static final String PAGE_ON_WINDOW = "page_on_window";

    /* JADX INFO: renamed from: a */
    private static LaunchConfigManager f40290a = null;

    /* JADX INFO: renamed from: b */
    private static Context f40291b = null;

    /* JADX INFO: renamed from: c */
    private static EfsReporter f40292c = null;

    /* JADX INFO: renamed from: d */
    private static boolean f40293d = false;
    public static boolean isDebug = true;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m44093a() {
        f40293d = true;
        return true;
    }

    public static LaunchConfigManager getLaunchConfigManager() {
        return f40290a;
    }

    public static EfsReporter getReporter() {
        return f40292c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:8:0x000d, B:10:0x0017, B:18:0x002a, B:13:0x001e, B:15:0x0024, B:20:0x002e, B:5:0x0006), top: B:25:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:8:0x000d, B:10:0x0017, B:18:0x002a, B:13:0x001e, B:15:0x0024, B:20:0x002e, B:5:0x0006), top: B:25:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0024 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:8:0x000d, B:10:0x0017, B:18:0x002a, B:13:0x001e, B:15:0x0024, B:20:0x002e, B:5:0x0006), top: B:25:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #0 {all -> 0x003f, blocks: (B:8:0x000d, B:10:0x0017, B:18:0x002a, B:13:0x001e, B:15:0x0024, B:20:0x002e, B:5:0x0006), top: B:25:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:8:0x000d, B:10:0x0017, B:18:0x002a, B:13:0x001e, B:15:0x0024, B:20:0x002e, B:5:0x0006), top: B:25:0x0006 }] */
    public static void init(Context context, final EfsReporter efsReporter) {
        String str;
        final Context applicationContext;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init launch manager error! parameter is null!";
                } else {
                    applicationContext = context.getApplicationContext();
                    if (C8338c.m44108e(applicationContext)) {
                        if (isInit()) {
                            f40291b = context.getApplicationContext();
                            f40292c = efsReporter;
                            C8336a.m44095a(new Runnable() { // from class: com.efs.sdk.launch.LaunchManager.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        LaunchConfigManager unused = LaunchManager.f40290a = new LaunchConfigManager(applicationContext, efsReporter);
                                        LaunchManager.m44093a();
                                        C8337b.m44098a(applicationContext, (String) null);
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                }
                            });
                            return;
                        } else if (isDebug) {
                            return;
                        } else {
                            str = "invalid init ！";
                        }
                    } else if (isDebug) {
                        return;
                    } else {
                        str = "Non main process !";
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else {
            applicationContext = context.getApplicationContext();
            if (C8338c.m44108e(applicationContext)) {
                if (isDebug) {
                    return;
                } else {
                    str = "Non main process !";
                }
            } else if (isInit()) {
                f40291b = context.getApplicationContext();
                f40292c = efsReporter;
                C8336a.m44095a(new Runnable() { // from class: com.efs.sdk.launch.LaunchManager.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            LaunchConfigManager unused = LaunchManager.f40290a = new LaunchConfigManager(applicationContext, efsReporter);
                            LaunchManager.m44093a();
                            C8337b.m44098a(applicationContext, (String) null);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                });
                return;
            } else if (isDebug) {
                return;
            } else {
                str = "invalid init ！";
            }
        }
        Log.e("LaunchManager", str);
    }

    public static boolean isInit() {
        return f40293d;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    public static void onTraceApp(Application application, String str, boolean z10) {
        String str2;
        if (application != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "--->>> onTrace parameter is Illegal !";
                    }
                } else if (str.equals(APP_ATTACH_BASE_CONTEXT) || Looper.getMainLooper() == Looper.myLooper()) {
                    C8337b.m44100a(str, z10);
                    return;
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "Non main thread ！";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "--->>> onTrace parameter is Illegal !";
        }
        Log.e("LaunchManager", str2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public static void onTraceBegin(Context context, String str, long j10) {
        String str2;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    context.getApplicationContext();
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        if (!isDebug) {
                            return;
                        } else {
                            str2 = "Non main thread ！";
                        }
                    } else if (str.length() <= 10) {
                        C8337b.m44099a(str, j10);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        str2 = "--->>> method name over length !";
                    }
                } else if (isDebug) {
                    return;
                } else {
                    str2 = "--->>> onTraceBegin parameter is Illegal !";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "--->>> onTraceBegin parameter is Illegal !";
        }
        Log.e("LaunchManager", str2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public static void onTraceEnd(Context context, String str, long j10) {
        String str2;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    context.getApplicationContext();
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        if (!isDebug) {
                            return;
                        } else {
                            str2 = "Non main thread ！";
                        }
                    } else if (str.length() <= 10) {
                        C8337b.m44102b(str, j10);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        str2 = "--->>> method name over length !";
                    }
                } else if (isDebug) {
                    return;
                } else {
                    str2 = "--->>> onTraceBegin parameter is Illegal !";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "--->>> onTraceBegin parameter is Illegal !";
        }
        Log.e("LaunchManager", str2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public static void onTracePage(Activity activity, String str, boolean z10) {
        String str2;
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    activity.getApplicationContext();
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        C8337b.m44096a(activity, str, z10);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        str2 = "Non main thread ！";
                    }
                } else if (isDebug) {
                    return;
                } else {
                    str2 = "--->>> onTrace parameter is Illegal !";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "--->>> onTrace parameter is Illegal !";
        }
        Log.e("LaunchManager", str2);
    }

    public static void sendLaunchCache(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C8337b.m44098a(context, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}

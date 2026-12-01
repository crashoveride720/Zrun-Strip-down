package com.umeng.pagesdk;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes5.dex */
public class PageManger {
    public static final String TAG = "PageManger";

    /* JADX INFO: renamed from: a */
    private static Context f68685a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f68686b = false;

    /* JADX INFO: renamed from: c */
    private static EfsReporter f68687c = null;

    /* JADX INFO: renamed from: d */
    private static PageConfigManger f68688d = null;

    /* JADX INFO: renamed from: e */
    private static boolean f68689e = true;

    /* JADX INFO: renamed from: f */
    private static float f68690f = 0.0f;
    public static boolean isDebug = true;

    public static Context getApplicationContext() {
        return f68685a;
    }

    public static PageConfigManger getPageConfigManger() {
        return f68688d;
    }

    public static float getRefreshRate() {
        return f68690f;
    }

    public static EfsReporter getReporter() {
        return f68687c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x001d A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init page manager error! parameter is null!";
                } else {
                    if (isInit()) {
                        f68685a = context.getApplicationContext();
                        f68687c = efsReporter;
                        f68688d = new PageConfigManger(context, efsReporter);
                        f68686b = true;
                        return;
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
                f68685a = context.getApplicationContext();
                f68687c = efsReporter;
                f68688d = new PageConfigManger(context, efsReporter);
                f68686b = true;
                return;
            }
            if (isDebug) {
                return;
            } else {
                str = "invalid init ！";
            }
        }
        Log.e("PageManger", str);
    }

    public static boolean isControlMainThread() {
        return f68689e;
    }

    public static boolean isInit() {
        return f68686b;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static void onTracePageBegin(Activity activity, String str, boolean z10) {
        String str2;
        if (activity != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "tracePageBegin. parameter null!";
                    }
                } else if (z10 || !(str.equals("onCreate") || str.equals("onStart") || str.equals("onResume") || str.equals("onPause"))) {
                    if (str.length() <= 10) {
                        if (f68689e && !C12027e.m66050a(activity.getApplicationContext()) && isDebug) {
                            Log.e("PageManger", "tracePageBegin. Non main process !");
                        }
                        String name = activity.getClass().getName();
                        if (f68690f <= LlmConfig.TEMPERATURE_MIN) {
                            f68690f = (Build.VERSION.SDK_INT >= 30 ? activity.getDisplay() : activity.getWindowManager().getDefaultDisplay()).getRefreshRate();
                        }
                        C12026d.m66048a(name, str, z10);
                        return;
                    }
                    if (!isDebug) {
                        return;
                    }
                    str2 = "tracePageBegin. method name is " + str + "method name over length !";
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "tracePageBegin. parameter illegality!";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "tracePageBegin. parameter null!";
        }
        Log.e("PageManger", str2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static void onTracePageEnd(Activity activity, String str, boolean z10) {
        String str2;
        if (activity != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "tracePageEnd. parameter null!";
                    }
                } else if (z10 || !(str.equals("onCreate") || str.equals("onStart") || str.equals("onResume") || str.equals("onPause"))) {
                    if (str.length() <= 10) {
                        if (f68689e && !C12027e.m66050a(activity.getApplicationContext()) && isDebug) {
                            Log.e("PageManger", "tracePageBegin. Non main process !");
                        }
                        C12026d.m66049b(activity.getClass().getName(), str, z10);
                        return;
                    }
                    if (!isDebug) {
                        return;
                    }
                    str2 = "tracePageEnd. method name is " + str + "method name over length !";
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "tracePageEnd. parameter illegality!";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "tracePageEnd. parameter null!";
        }
        Log.e("PageManger", str2);
    }

    public static void setControlMainThread(boolean z10) {
        f68689e = z10;
    }

    public static void onTracePageEnd(Activity activity, String str) {
        try {
            onTracePageEnd(activity, str, false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void onTracePageBegin(Activity activity, String str) {
        try {
            onTracePageBegin(activity, str, false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}

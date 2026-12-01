package com.umeng.logsdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.commonsdk.framework.UMModuleRegister;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ULogManager {
    public static final String TAG = "CodeLogManager";

    /* JADX INFO: renamed from: a */
    private static Context f68635a = null;

    /* JADX INFO: renamed from: b */
    private static ULogConfigManager f68636b = null;

    /* JADX INFO: renamed from: c */
    private static EfsReporter f68637c = null;

    /* JADX INFO: renamed from: d */
    private static boolean f68638d = false;

    /* JADX INFO: renamed from: e */
    private static String f68639e = "";

    /* JADX INFO: renamed from: f */
    private static String f68640f = "";

    /* JADX INFO: renamed from: h */
    private static long f68642h = 0;

    /* JADX INFO: renamed from: i */
    private static long f68643i = 0;
    public static boolean isDebug = true;

    /* JADX INFO: renamed from: g */
    private static JSONArray f68641g = new JSONArray();

    /* JADX INFO: renamed from: j */
    private static Handler f68644j = new Handler(Looper.getMainLooper()) { // from class: com.umeng.logsdk.ULogManager.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i10 = message.what;
            if (i10 == 0) {
                ULogManager.m66021a(message);
            } else {
                if (i10 != 1) {
                    return;
                }
                ULogManager.m66026e();
            }
        }
    };

    /* JADX INFO: renamed from: k */
    private static int f68645k = 0;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66021a(Message message) {
        String str;
        JSONObject jSONObject;
        if (message != null && message.getData() != null) {
            Bundle data = message.getData();
            if (data != null) {
                String string = data.getString(MapItem.KEY_CLICK_TAG);
                String string2 = data.getString("message");
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    if (isDebug) {
                        Log.e(TAG, "ULog parameter null!");
                        return;
                    }
                    return;
                }
                if (string.length() > C12019a.f68654a || string2.length() > C12019a.f68655b) {
                    if (isDebug) {
                        Log.e(TAG, "ULog tag or message over length!");
                        return;
                    }
                    return;
                }
                if (!isInit()) {
                    if (isDebug) {
                        Log.e(TAG, "ULog not init!");
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(getDeviceID()) && TextUtils.isEmpty(getUserID())) {
                    if (isDebug) {
                        Log.e(TAG, "ULog not set device id or user id!");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = null;
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put(MapItem.KEY_CLICK_TAG, string);
                        jSONObject.put("msg", string2);
                        jSONObject.put(MapBundleKey.MapObjKey.OBJ_LEVEL, message.arg1);
                        jSONObject.put("time", System.currentTimeMillis());
                        jSONObject.put(UMModuleRegister.PROCESS, ProcessUtil.getCurrentProcessName());
                        jSONObject.put("thread", Thread.currentThread().getName());
                    } catch (Throwable th2) {
                        th = th2;
                        jSONObject2 = jSONObject;
                        th.printStackTrace();
                        jSONObject = jSONObject2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                if (jSONObject != null) {
                    if (f68641g.length() == 0) {
                        f68642h = System.currentTimeMillis();
                    }
                    f68641g.put(jSONObject);
                    if (isDebug) {
                        Log.i(TAG, "add mem is " + jSONObject.toString());
                    }
                }
                if (f68641g.toString().getBytes().length >= 18432) {
                    if (isDebug) {
                        Log.i(TAG, "over max size upload. size is " + f68641g.toString().getBytes().length);
                    }
                    m66026e();
                    return;
                }
                return;
            }
            if (!isDebug) {
                return;
            } else {
                str = "writeMemory bundle is null!";
            }
        } else if (!isDebug) {
            return;
        } else {
            str = "writeMemory msg or msg data is null!";
        }
        Log.e(TAG, str);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m66022b() {
        int i10 = f68645k;
        f68645k = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m66023c() {
        int i10 = f68645k;
        f68645k = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static void m66025d(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 1;
        Bundle bundle = new Bundle();
        bundle.putString(MapItem.KEY_CLICK_TAG, str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f68644j.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m66026e() {
        JSONObject jSONObject;
        Throwable th2;
        if (f68641g.length() > 0) {
            f68643i = System.currentTimeMillis();
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("taskid", "");
                    jSONObject.put("status", 0);
                    jSONObject.put("time_start", f68642h);
                    jSONObject.put("time_end", f68643i);
                    jSONObject.put("uid", C12021c.m66033b(getUserID().getBytes()));
                    jSONObject.put("did", getDeviceID());
                    jSONObject.put("body", f68641g);
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                }
            } catch (Throwable th4) {
                jSONObject = null;
                th2 = th4;
            }
            if (jSONObject != null) {
                EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_CODELOGPERF);
                efsJSONLog.setLogBeginTime(f68642h);
                efsJSONLog.setLogEndTime(f68643i);
                efsJSONLog.put("codelog", jSONObject);
                EfsReporter reporter = getReporter();
                if (reporter != null) {
                    if (isDebug) {
                        Log.i(TAG, "upload and send.");
                    }
                    reporter.send(efsJSONLog);
                    f68641g = new JSONArray();
                }
            }
        }
    }

    public static String getDeviceID() {
        return f68639e;
    }

    public static EfsReporter getReporter() {
        return f68637c;
    }

    public static ULogConfigManager getULogConfigManager() {
        return f68636b;
    }

    public static String getUserID() {
        return f68640f;
    }

    /* JADX INFO: renamed from: i */
    public static void m66028i(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 2;
        Bundle bundle = new Bundle();
        bundle.putString(MapItem.KEY_CLICK_TAG, str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f68644j.sendMessage(message);
    }

    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        try {
            if (isDebug) {
                Log.i(TAG, "begin init code log.");
            }
            if (context == null || efsReporter == null) {
                if (!isDebug) {
                    return;
                } else {
                    str = "init code log manager error! parameter is null!";
                }
            } else {
                if (!isInit()) {
                    Context applicationContext = context.getApplicationContext();
                    f68635a = applicationContext;
                    f68637c = efsReporter;
                    f68636b = new ULogConfigManager(applicationContext, efsReporter);
                    registerActivityCallback(context);
                    f68638d = true;
                    if (isDebug) {
                        Log.i(TAG, "finish init code log.");
                        return;
                    }
                    return;
                }
                if (!isDebug) {
                    return;
                } else {
                    str = "invalid init ！";
                }
            }
            Log.e(TAG, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean isInit() {
        return f68638d;
    }

    public static void registerActivityCallback(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.logsdk.ULogManager.2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    ULogManager.m66022b();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    ULogManager.m66023c();
                    if (ULogManager.f68645k == 0) {
                        ULogManager.m66026e();
                    }
                }
            });
        }
    }

    public static void setDeviceID(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 128) {
            f68639e = str;
        } else if (isDebug) {
            Log.e(TAG, "device id over length!");
        }
    }

    public static void setUserID(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 128) {
            f68640f = C12021c.m66032a(str.getBytes());
        } else if (isDebug) {
            Log.e(TAG, "user id over length!");
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m66029v(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 0;
        Bundle bundle = new Bundle();
        bundle.putString(MapItem.KEY_CLICK_TAG, str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f68644j.sendMessage(message);
    }

    /* JADX INFO: renamed from: w */
    public static void m66030w(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 3;
        Bundle bundle = new Bundle();
        bundle.putString(MapItem.KEY_CLICK_TAG, str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f68644j.sendMessage(message);
    }

    /* JADX INFO: renamed from: e */
    public static void m66027e(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 4;
        Bundle bundle = new Bundle();
        bundle.putString(MapItem.KEY_CLICK_TAG, str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f68644j.sendMessage(message);
    }
}

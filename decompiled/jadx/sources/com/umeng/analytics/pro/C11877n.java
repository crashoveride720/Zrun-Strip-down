package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.C11752b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.vshelper.C11901b;
import com.umeng.analytics.vshelper.InterfaceC11900a;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.C11996d;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.n */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(14)
public class C11877n {

    /* JADX INFO: renamed from: a */
    public static String f67631a;

    /* JADX INFO: renamed from: b */
    boolean f67640b;

    /* JADX INFO: renamed from: c */
    boolean f67641c;

    /* JADX INFO: renamed from: f */
    InterfaceC11900a f67642f;

    /* JADX INFO: renamed from: g */
    Application.ActivityLifecycleCallbacks f67643g;

    /* JADX INFO: renamed from: h */
    private final Map<String, Long> f67644h;

    /* JADX INFO: renamed from: l */
    private boolean f67645l;

    /* JADX INFO: renamed from: m */
    private int f67646m;

    /* JADX INFO: renamed from: n */
    private int f67647n;

    /* JADX INFO: renamed from: i */
    private static JSONArray f67634i = new JSONArray();

    /* JADX INFO: renamed from: j */
    private static Object f67635j = new Object();

    /* JADX INFO: renamed from: k */
    private static Application f67636k = null;

    /* JADX INFO: renamed from: d */
    static String f67632d = null;

    /* JADX INFO: renamed from: e */
    static int f67633e = -1;

    /* JADX INFO: renamed from: o */
    private static boolean f67637o = true;

    /* JADX INFO: renamed from: p */
    private static Object f67638p = new Object();

    /* JADX INFO: renamed from: q */
    private static InterfaceC11819cd f67639q = new C11901b();

    /* JADX INFO: renamed from: com.umeng.analytics.pro.n$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11877n f67649a = new C11877n();

        private a() {
        }
    }

    private C11877n() {
        this.f67644h = new HashMap();
        this.f67645l = false;
        this.f67640b = false;
        this.f67641c = false;
        this.f67646m = 0;
        this.f67647n = 0;
        this.f67642f = PageNameMonitor.getInstance();
        this.f67643g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.n.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C11877n.f67639q.mo64833a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(C11996d.f68473F)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (C11877n.f67638p) {
                        try {
                            if (C11877n.f67637o) {
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                        C11752b.m64425a().m64478i();
                    }
                } else {
                    C11877n.this.m65119c(activity);
                    C11752b.m64425a().m64478i();
                    C11877n.this.f67640b = false;
                    C11877n.f67639q.mo64839d(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(C11996d.f68473F)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (C11877n.f67638p) {
                        try {
                            if (C11877n.f67637o) {
                                boolean unused = C11877n.f67637o = false;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C11877n.this.m65111a(activity);
                } else {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                    C11877n.this.m65111a(activity);
                }
                C11877n.f67639q.mo64838c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (activity != null) {
                    if (C11877n.this.f67646m <= 0) {
                        if (C11877n.f67632d == null) {
                            C11877n.f67632d = UUID.randomUUID().toString();
                        }
                        if (C11877n.f67633e == -1) {
                            C11877n.f67633e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (C11877n.f67633e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap map = new HashMap();
                            map.put("activityName", activity.toString());
                            map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            C11752b c11752bM64425a = C11752b.m64425a();
                            if (c11752bM64425a != null) {
                                c11752bM64425a.m64442a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) map);
                            }
                            C11877n.f67633e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, C11875l.f67605ar);
                            }
                        } else if (C11877n.f67633e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap map2 = new HashMap();
                            map2.put("pairUUID", C11877n.f67632d);
                            map2.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(Process.myPid()));
                            map2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map2.put("activityName", activity.toString());
                            if (C11752b.m64425a() != null) {
                                C11752b.m64425a().m64442a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) map2);
                            }
                        }
                    }
                    int i10 = C11877n.this.f67647n;
                    C11877n c11877n = C11877n.this;
                    if (i10 < 0) {
                        C11877n.m65123e(c11877n);
                    } else {
                        C11877n.m65125f(c11877n);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                UMLog uMLog = UMConfigure.umDebugLog;
                MobclickAgent.PageMode pageMode = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    boolean zIsChangingConfigurations = activity.isChangingConfigurations();
                    C11877n c11877n = C11877n.this;
                    if (zIsChangingConfigurations) {
                        C11877n.m65109a(c11877n);
                        return;
                    }
                    C11877n.m65115b(c11877n);
                    if (C11877n.this.f67646m <= 0) {
                        if (C11877n.f67633e == 0 && UMUtils.isMainProgress(activity)) {
                            return;
                        }
                        int i10 = C11877n.f67633e;
                        if (i10 == 1 || (i10 == 0 && !UMUtils.isMainProgress(activity))) {
                            HashMap map = new HashMap();
                            map.put("pairUUID", C11877n.f67632d);
                            map.put("reason", "Normal");
                            map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map.put("activityName", activity.toString());
                            C11752b c11752bM64425a = C11752b.m64425a();
                            if (c11752bM64425a != null) {
                                c11752bM64425a.m64442a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) map);
                            }
                            if (C11877n.f67632d != null) {
                                C11877n.f67632d = null;
                            }
                        }
                    }
                }
            }
        };
        synchronized (this) {
            try {
                if (f67636k != null) {
                    m65127g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65111a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                synchronized (f67638p) {
                    C11752b.m64425a().m64477h();
                }
                return;
            }
            return;
        }
        if (activity != null) {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            this.f67642f.activityResume(str);
            if (!this.f67640b) {
                m65116b(activity);
                synchronized (f67638p) {
                    C11752b.m64425a().m64477h();
                }
                return;
            }
            this.f67640b = false;
            if (TextUtils.isEmpty(f67631a)) {
                f67631a = str;
            } else {
                if (f67631a.equals(str)) {
                    return;
                }
                m65116b(activity);
                synchronized (f67638p) {
                    C11752b.m64425a().m64477h();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m65119c(Activity activity) {
        long jLongValue;
        long jCurrentTimeMillis;
        try {
            synchronized (this.f67644h) {
                try {
                    if (f67631a == null && activity != null) {
                        f67631a = activity.getPackageName() + "." + activity.getLocalClassName();
                    }
                    if (TextUtils.isEmpty(f67631a) || !this.f67644h.containsKey(f67631a)) {
                        jLongValue = 0;
                        jCurrentTimeMillis = 0;
                    } else {
                        jLongValue = this.f67644h.get(f67631a).longValue();
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                        this.f67644h.remove(f67631a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (f67635j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C11869f.f67461v, f67631a);
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put(C11869f.f67463x, jLongValue);
                    jSONObject.put("type", 0);
                    f67634i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m65123e(C11877n c11877n) {
        int i10 = c11877n.f67647n;
        c11877n.f67647n = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m65125f(C11877n c11877n) {
        int i10 = c11877n.f67646m;
        c11877n.f67646m = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: g */
    private void m65127g() {
        if (this.f67645l) {
            return;
        }
        this.f67645l = true;
        Application application = f67636k;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.f67643g);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65130b(Context context) {
        synchronized (f67638p) {
            if (!f67637o) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
                return;
            }
            f67637o = false;
            Activity globleActivity = DeviceConfig.getGlobleActivity(context);
            if (globleActivity == null) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                return;
            }
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + globleActivity.getLocalClassName());
            m65111a(globleActivity);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m65115b(C11877n c11877n) {
        int i10 = c11877n.f67646m;
        c11877n.f67646m = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public void m65129b() {
        this.f67645l = false;
        Application application = f67636k;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.f67643g);
            f67636k = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65116b(Activity activity) {
        f67631a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f67644h) {
            this.f67644h.put(f67631a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m65128a() {
        return this.f67645l;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C11877n m65110a(Context context) {
        try {
            if (f67636k == null && context != null) {
                if (context instanceof Activity) {
                    f67636k = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    f67636k = (Application) context;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a.f67649a;
    }

    /* JADX INFO: renamed from: a */
    public static void m65112a(Context context, String str) {
        if (f67633e == 1 && UMUtils.isMainProgress(context)) {
            HashMap map = new HashMap();
            map.put("pairUUID", f67632d);
            map.put("reason", str);
            if (f67632d != null) {
                f67632d = null;
            }
            if (context != null) {
                map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(Process.myPid()));
                map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
                map.put("Context", context.toString());
                C11752b.m64425a().m64442a(context, "$$_onUMengEnterBackground", (Map<String, Object>) map);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m65131c() {
        m65119c((Activity) null);
        m65129b();
    }

    /* JADX INFO: renamed from: c */
    public static void m65120c(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f67635j) {
                    string = f67634i.toString();
                    f67634i = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put(C11870g.d.a.f67511c, new JSONArray(string));
                    C11874k.m65073a(context).m65092a(C11886w.m65230a().m65244c(), jSONObject, C11874k.a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m65109a(C11877n c11877n) {
        int i10 = c11877n.f67647n;
        c11877n.f67647n = i10 - 1;
        return i10;
    }
}

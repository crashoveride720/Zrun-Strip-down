package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C11939a;
import com.umeng.commonsdk.internal.utils.C11942d;
import com.umeng.commonsdk.internal.utils.C11948j;
import com.umeng.commonsdk.internal.utils.C11949k;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C11996d;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11938d {
    /* JADX INFO: renamed from: a */
    public static JSONObject m65434a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("a_pr", Build.PRODUCT);
            jSONObject.put("a_bl", Build.BOOTLOADER);
            jSONObject.put("a_rv", Build.getRadioVersion());
            jSONObject.put("a_fp", Build.FINGERPRINT);
            jSONObject.put("a_hw", Build.HARDWARE);
            jSONObject.put("a_host", Build.HOST);
            JSONArray jSONArray = new JSONArray();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                if (i11 >= strArr.length) {
                    break;
                }
                jSONArray.put(strArr[i11]);
                i11++;
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("a_s32", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            int i12 = 0;
            while (true) {
                String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
                if (i12 >= strArr2.length) {
                    break;
                }
                jSONArray2.put(strArr2[i12]);
                i12++;
            }
            if (jSONArray2.length() > 0) {
                jSONObject.put("a_s64", jSONArray2);
            }
            JSONArray jSONArray3 = new JSONArray();
            while (true) {
                String[] strArr3 = Build.SUPPORTED_ABIS;
                if (i10 >= strArr3.length) {
                    break;
                }
                jSONArray3.put(strArr3[i10]);
                i10++;
            }
            if (jSONArray3.length() > 0) {
                jSONObject.put("a_sa", jSONArray3);
            }
            jSONObject.put("a_ta", Build.TAGS);
            jSONObject.put("a_uk", NetworkUtil.NETWORK_CLASS_UNKNOWN);
            jSONObject.put("a_user", Build.USER);
            jSONObject.put("a_cpu1", Build.CPU_ABI);
            jSONObject.put("a_cpu2", Build.CPU_ABI2);
            jSONObject.put("a_ra", Build.RADIO);
            jSONObject.put("a_bos", Build.VERSION.BASE_OS);
            jSONObject.put("a_pre", Build.VERSION.PREVIEW_SDK_INT);
            jSONObject.put("a_sp", Build.VERSION.SECURITY_PATCH);
            jSONObject.put("a_cn", Build.VERSION.CODENAME);
            jSONObject.put("a_intl", Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m65438b() throws Throwable {
        try {
            C11942d.a aVarM65474a = C11942d.m65474a();
            if (aVarM65474a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pro", aVarM65474a.f68163a);
                jSONObject.put("pla", aVarM65474a.f68164b);
                jSONObject.put("cpus", aVarM65474a.f68165c);
                jSONObject.put("fea", aVarM65474a.f68166d);
                jSONObject.put(C11791bd.f66930c, aVarM65474a.f68167e);
                jSONObject.put("arc", aVarM65474a.f68168f);
                jSONObject.put("var", aVarM65474a.f68169g);
                jSONObject.put("par", aVarM65474a.f68170h);
                jSONObject.put("rev", aVarM65474a.f68171i);
                jSONObject.put("har", aVarM65474a.f68172j);
                jSONObject.put("rev", aVarM65474a.f68173k);
                jSONObject.put("ser", aVarM65474a.f68174l);
                jSONObject.put("cur_cpu", C11942d.m65477d());
                jSONObject.put("max_cpu", C11942d.m65475b());
                jSONObject.put("min_cpu", C11942d.m65476c());
                jSONObject.put("ts", System.currentTimeMillis());
                return jSONObject;
            } catch (Exception unused) {
                return jSONObject;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m65441c(Context context) {
        ULog.m65606i("walle", "[internal] begin by stateful--->>>");
        if (context == null || !UMEnvelopeBuild.getTransmissionSendFlag()) {
            return;
        }
        m65447i(context);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m65442d(Context context) {
        JSONObject jSONObjectM65438b;
        JSONArray jSONArrayM65445g;
        JSONObject jSONObjectM65434a;
        JSONArray jSONArrayM65449k;
        JSONArray jSONArrayM65448j;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (FieldManager.allow(C11996d.f68479L) && (jSONArrayM65448j = m65448j(applicationContext)) != null && jSONArrayM65448j.length() > 0) {
                    jSONObject2.put("rs", jSONArrayM65448j);
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
            try {
                if (FieldManager.allow(C11996d.f68511aq) && (jSONArrayM65449k = m65449k(applicationContext)) != null && jSONArrayM65449k.length() > 0) {
                    jSONObject2.put("by", jSONArrayM65449k);
                }
            } catch (Exception e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
            try {
                m65436a(applicationContext, jSONObject2);
            } catch (Exception e12) {
                UMCrashManager.reportCrash(applicationContext, e12);
            }
            try {
                m65440b(applicationContext, jSONObject2);
            } catch (Exception e13) {
                UMCrashManager.reportCrash(applicationContext, e13);
            }
            try {
                if (FieldManager.allow(C11996d.f68512ar) && (jSONObjectM65434a = m65434a()) != null && jSONObjectM65434a.length() > 0) {
                    jSONObject2.put("build", jSONObjectM65434a);
                }
            } catch (Exception e14) {
                UMCrashManager.reportCrash(applicationContext, e14);
            }
            try {
                JSONObject jSONObjectM65443e = m65443e(applicationContext);
                if (jSONObjectM65443e != null && jSONObjectM65443e.length() > 0) {
                    jSONObject2.put("scr", jSONObjectM65443e);
                }
            } catch (Exception e15) {
                UMCrashManager.reportCrash(applicationContext, e15);
            }
            try {
                JSONObject jSONObjectM65444f = m65444f(applicationContext);
                if (jSONObjectM65444f != null && jSONObjectM65444f.length() > 0) {
                    jSONObject2.put("sinfo", jSONObjectM65444f);
                }
            } catch (Exception e16) {
                UMCrashManager.reportCrash(applicationContext, e16);
            }
            try {
                if (UMConfigure.shouldCollectApl()) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "shouldCollectApl switch is on.");
                    if (FieldManager.allow(C11996d.f68503ai) && (jSONArrayM65445g = m65445g(applicationContext)) != null && jSONArrayM65445g.length() > 0) {
                        jSONObject2.put("appls", jSONArrayM65445g);
                    }
                } else {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "shouldCollectApl switch is off.");
                }
            } catch (Exception e17) {
                UMCrashManager.reportCrash(applicationContext, e17);
            }
            try {
                JSONObject jSONObjectM65446h = m65446h(applicationContext);
                if (jSONObjectM65446h != null && jSONObjectM65446h.length() > 0) {
                    jSONObject2.put("mem", jSONObjectM65446h);
                }
            } catch (Exception e18) {
                UMCrashManager.reportCrash(applicationContext, e18);
            }
            try {
                if (FieldManager.allow(C11996d.f68513as) && (jSONObjectM65438b = m65438b()) != null && jSONObjectM65438b.length() > 0) {
                    jSONObject2.put(C11807bt.f67115w, jSONObjectM65438b);
                }
            } catch (Exception unused) {
            }
            try {
                jSONObject.put(C11807bt.f67017aA, jSONObject2);
            } catch (JSONException e19) {
                UMCrashManager.reportCrash(applicationContext, e19);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public static JSONObject m65443e(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", C11939a.m65456c(context));
                jSONObject.put("a_nav_h", C11939a.m65459d(context));
                if (context.getResources() != null && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
                    jSONObject.put("a_den", displayMetrics.density);
                    jSONObject.put("a_dpi", displayMetrics.densityDpi);
                    return jSONObject;
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(context, e10);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: f */
    public static JSONObject m65444f(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", C11939a.m65451a(applicationContext, packageName));
                jSONObject.put("a_alut", C11939a.m65453b(applicationContext, packageName));
                jSONObject.put("a_c", C11939a.m65458c(applicationContext, packageName));
                jSONObject.put("a_uid", C11939a.m65460d(applicationContext, packageName));
                if (C11939a.m65452a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", C11939a.m65454b());
                jSONObject.put("s_fs", C11939a.m65450a(applicationContext));
                jSONObject.put("a_meid", DeviceConfig.getMeid(applicationContext));
                jSONObject.put("a_imsi", DeviceConfig.getImsi(applicationContext));
                jSONObject.put("st", C11939a.m65457c());
                String simICCID = DeviceConfig.getSimICCID(applicationContext);
                if (!TextUtils.isEmpty(simICCID)) {
                    try {
                        jSONObject.put("a_iccid", simICCID);
                    } catch (Exception unused) {
                    }
                }
                String secondSimIMEi = DeviceConfig.getSecondSimIMEi(applicationContext);
                if (!TextUtils.isEmpty(secondSimIMEi)) {
                    try {
                        jSONObject.put("a_simei", secondSimIMEi);
                    } catch (Exception unused2) {
                    }
                }
                jSONObject.put("hn", C11939a.m65461d());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public static JSONArray m65445g(Context context) {
        Context applicationContext;
        List<C11939a.a> listM65464f;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (listM65464f = C11939a.m65464f((applicationContext = context.getApplicationContext()))) != null && !listM65464f.isEmpty()) {
            for (C11939a.a aVar : listM65464f) {
                if (aVar != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", aVar.f68149a);
                        jSONObject.put("a_la", aVar.f68150b);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception e10) {
                        UMCrashManager.reportCrash(applicationContext, e10);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: h */
    public static JSONObject m65446h(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo memoryInfoM65465g;
        JSONObject jSONObject = new JSONObject();
        if (context != null && (memoryInfoM65465g = C11939a.m65465g((applicationContext = context.getApplicationContext()))) != null) {
            try {
                jSONObject.put(C11807bt.f67031aO, memoryInfoM65465g.totalMem);
                jSONObject.put("f", memoryInfoM65465g.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
                return jSONObject;
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: i */
    private static void m65447i(Context context) {
        Context context2;
        try {
            if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                context2 = context;
                try {
                    UMWorkDispatch.sendEvent(context2, C11934a.f68104f, C11935b.m65413a(context).m65414a(), null, 5000L);
                } catch (Throwable th2) {
                    th = th2;
                    UMCrashManager.reportCrash(context2, th);
                }
            } else {
                context2 = context;
            }
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
            Context context3 = context2;
            try {
                UMWorkDispatch.sendEvent(context3, C11934a.f68120v, C11935b.m65413a(context2).m65414a(), null, 5000L);
            } catch (Throwable th3) {
                th = th3;
                context2 = context3;
                UMCrashManager.reportCrash(context2, th);
            }
        } catch (Throwable th4) {
            th = th4;
            context2 = context;
        }
    }

    /* JADX INFO: renamed from: j */
    private static JSONArray m65448j(Context context) {
        JSONArray jSONArray;
        List<ActivityManager.RunningServiceInfo> runningServices;
        JSONArray jSONArray2 = null;
        jSONArray2 = null;
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null || runningServices.isEmpty()) {
                return null;
            }
            int i10 = 0;
            while (i10 < runningServices.size()) {
                if (runningServices.get(i10) != null && runningServices.get(i10).service != null && runningServices.get(i10).service.getClassName() != null && runningServices.get(i10).service.getPackageName() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("sn", runningServices.get(i10).service.getClassName().toString());
                        jSONObject.put("pn", runningServices.get(i10).service.getPackageName().toString());
                        jSONArray2 = jSONArray2;
                        if (jSONArray2 == null) {
                            jSONArray2 = new JSONArray();
                        }
                        jSONArray2.put(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                i10++;
                jSONArray2 = jSONArray2;
            }
            if (jSONArray2 == null) {
                return jSONArray2;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject2.put("ls", jSONArray2);
            } catch (JSONException unused2) {
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("sers", jSONObject2);
            } catch (JSONException unused3) {
            }
            JSONArray jSONArray3 = new JSONArray();
            try {
                jSONArray3.put(jSONObject3);
                return jSONArray3;
            } catch (Throwable th2) {
                th = th2;
                jSONArray = jSONArray3;
            }
        } catch (Throwable th3) {
            th = th3;
            jSONArray = jSONArray2;
        }
        UMCrashManager.reportCrash(context, th);
        return jSONArray;
    }

    /* JADX INFO: renamed from: k */
    private static JSONArray m65449k(Context context) {
        JSONArray jSONArray = new JSONArray();
        String strM65486a = C11948j.m65486a(context);
        if (!TextUtils.isEmpty(strM65486a)) {
            try {
                jSONArray.put(new JSONObject(strM65486a));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public static void m65439b(Context context) {
        ULog.m65606i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            m65447i(context);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m65440b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String strM65490a = C11949k.m65490a(context);
            if (TextUtils.isEmpty(strM65490a)) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strM65490a);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject2.has(C11949k.f68186d)) {
                    jSONObject.put(C11949k.f68186d, jSONObject2.opt(C11949k.f68186d));
                }
                if (jSONObject2.has(C11949k.f68185c)) {
                    jSONObject.put(C11949k.f68185c, jSONObject2.opt(C11949k.f68185c));
                }
                if (jSONObject2.has(C11949k.f68184b)) {
                    jSONObject.put(C11949k.f68184b, jSONObject2.opt(C11949k.f68184b));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m65436a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getApplicationContext().getPackageManager()) == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        m65437a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
        m65437a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
        m65437a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
        m65437a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
        m65437a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
    }

    /* JADX INFO: renamed from: a */
    private static void m65437a(JSONObject jSONObject, String str, boolean z10) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (z10) {
                jSONObject.put(str, 1);
            } else {
                jSONObject.put(str, 0);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65435a(Context context) {
        Context context2;
        try {
            ULog.m65606i("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C11807bt.f67036aT, "1.2.0");
            context2 = context;
            try {
                JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context2, jSONObject, m65442d(context), UMServerURL.PATH_ANALYTICS, C11807bt.f67025aI, "1.2.0");
                if (jSONObjectBuildEnvelopeWithExtHeader == null || jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    return;
                }
                ULog.m65606i("walle", "[internal] workEvent send envelope back, result is ok");
            } catch (Exception e10) {
                e = e10;
                UMCrashManager.reportCrash(context2, e);
            }
        } catch (Exception e11) {
            e = e11;
            context2 = context;
        }
    }
}

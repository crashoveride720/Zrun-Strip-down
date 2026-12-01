package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.mapsdkplatform.comjni.util.C4121a;
import com.baidu.mshield.C4122MH;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4119f {

    /* JADX INFO: renamed from: C */
    private static String f20623C;

    /* JADX INFO: renamed from: F */
    public static String f20626F;

    /* JADX INFO: renamed from: c */
    private static String f20629c;

    /* JADX INFO: renamed from: d */
    private static String f20630d;

    /* JADX INFO: renamed from: e */
    private static String f20631e;

    /* JADX INFO: renamed from: f */
    private static String f20632f;

    /* JADX INFO: renamed from: g */
    private static String f20633g;

    /* JADX INFO: renamed from: h */
    private static String f20634h;

    /* JADX INFO: renamed from: i */
    private static int f20635i;

    /* JADX INFO: renamed from: j */
    private static int f20636j;

    /* JADX INFO: renamed from: k */
    private static int f20637k;

    /* JADX INFO: renamed from: l */
    private static int f20638l;

    /* JADX INFO: renamed from: m */
    private static int f20639m;

    /* JADX INFO: renamed from: n */
    private static int f20640n;

    /* JADX INFO: renamed from: o */
    private static String f20641o;

    /* JADX INFO: renamed from: t */
    private static String f20646t;

    /* JADX INFO: renamed from: u */
    private static String f20647u;

    /* JADX INFO: renamed from: x */
    public static Context f20650x;

    /* JADX INFO: renamed from: a */
    private static C4121a f20627a = new C4121a();

    /* JADX INFO: renamed from: b */
    private static String f20628b = "02";

    /* JADX INFO: renamed from: p */
    private static String f20642p = "baidu";

    /* JADX INFO: renamed from: q */
    private static String f20643q = "";

    /* JADX INFO: renamed from: r */
    private static String f20644r = "";

    /* JADX INFO: renamed from: s */
    private static String f20645s = "";

    /* JADX INFO: renamed from: v */
    private static String f20648v = "-1";

    /* JADX INFO: renamed from: w */
    private static String f20649w = "-1";

    /* JADX INFO: renamed from: y */
    public static float f20651y = 1.0f;

    /* JADX INFO: renamed from: z */
    private static String f20652z = "";

    /* JADX INFO: renamed from: A */
    private static Map<String, String> f20621A = new HashMap();

    /* JADX INFO: renamed from: B */
    private static String f20622B = "";

    /* JADX INFO: renamed from: D */
    private static boolean f20624D = false;

    /* JADX INFO: renamed from: E */
    private static boolean f20625E = false;

    /* JADX INFO: renamed from: a */
    public static byte[] m17883a(Context context) {
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            }
            if (apkContentsSigners != null && apkContentsSigners.length > 0) {
                return apkContentsSigners[0].toByteArray();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m17885b(Context context) {
        f20650x = context;
        if (context.getFilesDir() != null) {
            f20646t = context.getFilesDir().getAbsolutePath();
        }
        if (context.getCacheDir() != null) {
            f20647u = context.getCacheDir().getAbsolutePath();
        }
        C4122MH.setAgreePolicy(f20650x, f20625E);
        if (Initializer.isAgreePrivacyMode()) {
            f20631e = AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK;
            f20632f = Build.VERSION.RELEASE;
            f20630d = Build.MODEL;
            f20633g = String.valueOf(Build.VERSION.SDK_INT);
            if (!f20624D) {
                m17903p();
                f20624D = true;
            }
        } else {
            f20631e = AnalyticsConstants.SDK_TYPE;
            f20632f = "";
            f20630d = "";
            f20633g = "";
        }
        f20629c = context.getPackageName();
        m17888c(context);
        m17890d(context);
        m17904q();
        f20621A.put(C11807bt.f67054al, m17902o());
        f20621A.put("resid", AppMD5.encodeUrlParamsValue(f20628b));
        f20621A.put("channel", AppMD5.encodeUrlParamsValue(m17884b()));
        f20621A.put("mb", AppMD5.encodeUrlParamsValue(m17898k()));
        f20621A.put("sv", AppMD5.encodeUrlParamsValue(m17901n()));
        f20621A.put(C11807bt.f67116x, AppMD5.encodeUrlParamsValue(m17897j()));
        f20621A.put("dpi", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(m17889d()), Integer.valueOf(m17889d()))));
        if (!TextUtils.isEmpty(f20652z)) {
            f20621A.put("cuid", AppMD5.encodeUrlParamsValue(f20652z));
        }
        Context context2 = f20650x;
        if (context2 != null) {
            f20621A.put("pcn", AppMD5.encodeUrlParamsValue(context2.getPackageName()));
        }
        f20621A.put("screen", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(m17899l()), Integer.valueOf(m17900m()))));
        C4121a c4121a = f20627a;
        if (c4121a != null) {
            c4121a.m17915a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m17887c() {
        String cuid;
        try {
            cuid = LBSAuthManager.getInstance(f20650x).getCUID();
            if (!TextUtils.isEmpty(cuid) && !cuid.equals(f20652z)) {
                f20652z = cuid;
                if (f20621A != null) {
                    f20621A.put("cuid", AppMD5.encodeUrlParamsValue(m17887c()));
                }
                SysUpdateObservable.getInstance().updateCuid(f20652z);
                HashMap map = new HashMap();
                map.put("cuid", f20652z);
                C4122MH.m17918ud(f20650x, map);
            }
        } catch (Exception unused) {
            cuid = "";
        }
        return cuid == null ? "" : cuid;
    }

    /* JADX INFO: renamed from: d */
    private static void m17890d(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay != null) {
            f20636j = defaultDisplay.getWidth();
            f20637k = defaultDisplay.getHeight();
            defaultDisplay.getMetrics(displayMetrics);
        }
        f20651y = displayMetrics.density;
        f20638l = (int) displayMetrics.xdpi;
        f20639m = (int) displayMetrics.ydpi;
        int i10 = displayMetrics.densityDpi;
        f20640n = i10;
        if (i10 == 0) {
            f20640n = 160;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m17892e(Context context) {
        f20650x = context;
    }

    /* JADX INFO: renamed from: f */
    public static String m17893f() {
        return f20641o;
    }

    /* JADX INFO: renamed from: g */
    public static String m17894g() {
        return f20629c;
    }

    /* JADX INFO: renamed from: h */
    public static String m17895h() {
        if (f20621A == null) {
            return null;
        }
        if (TextUtils.isEmpty(f20652z)) {
            f20621A.put("cuid", AppMD5.encodeUrlParamsValue(m17887c()));
        }
        f20621A.put(C11807bt.f67054al, m17902o());
        Date date = new Date();
        long time = date.getTime() + ((long) (date.getSeconds() * 1000));
        f20621A.put("ctm", AppMD5.encodeUrlParamsValue(String.format("%f", Double.valueOf((time / 1000) + ((time % 1000) / 1000.0d)))));
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : f20621A.entrySet()) {
            sb2.append("&");
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static String m17896i() {
        return f20622B;
    }

    /* JADX INFO: renamed from: j */
    public static String m17897j() {
        return f20631e;
    }

    /* JADX INFO: renamed from: k */
    public static String m17898k() {
        return f20630d;
    }

    /* JADX INFO: renamed from: l */
    public static int m17899l() {
        return f20636j;
    }

    /* JADX INFO: renamed from: m */
    public static int m17900m() {
        return f20637k;
    }

    /* JADX INFO: renamed from: n */
    public static String m17901n() {
        return f20634h;
    }

    /* JADX INFO: renamed from: o */
    private static String m17902o() {
        String strGzfi;
        Context context = f20650x;
        if (context == null || (strGzfi = C4122MH.gzfi(context, null, 3041, null, null)) == null || strGzfi.length() <= 0) {
            return "";
        }
        if (!strGzfi.equals(f20623C)) {
            f20623C = strGzfi;
            SysUpdateObservable.getInstance().updateZid(f20623C);
        }
        return strGzfi;
    }

    /* JADX INFO: renamed from: p */
    private static boolean m17903p() {
        if (f20650x == null) {
            return false;
        }
        HashMap map = new HashMap();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.arrayValue();
        byte[] bArrM17883a = m17883a(f20650x);
        if (bArrM17883a != null) {
            for (byte b10 : bArrM17883a) {
                jsonBuilder.value((int) b10);
            }
        }
        jsonBuilder.endArrayValue();
        map.put("cuid", f20652z);
        map.put("p", f20650x.getPackageName());
        map.put("s", jsonBuilder.getJson());
        map.put("arv", f20632f);
        map.put("arl", f20633g);
        map.put("mod", f20630d);
        map.put("ws", f20641o);
        if (Initializer.getCommonInfo() != null) {
            map.put(EngineImpl.KEY_OAID, Initializer.getCommonInfo().getOAID());
        }
        C4122MH.init(f20650x, map);
        return true;
    }

    /* JADX INFO: renamed from: q */
    private static void m17904q() {
        f20641o = "0";
    }

    /* JADX INFO: renamed from: r */
    public static String m17905r() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.putStringValue(C11807bt.f67115w, f20643q);
        jsonBuilder.putStringValue("resid", f20628b);
        jsonBuilder.putStringValue("channel", f20642p);
        jsonBuilder.putStringValue("glr", f20644r);
        jsonBuilder.putStringValue("glv", f20645s);
        jsonBuilder.putStringValue("mb", m17898k());
        jsonBuilder.putStringValue("sv", m17901n());
        jsonBuilder.putStringValue(C11807bt.f67116x, m17897j());
        jsonBuilder.key("dpi_x").value(m17889d());
        jsonBuilder.key("dpi_y").value(m17889d());
        jsonBuilder.putStringValue("net", f20641o);
        jsonBuilder.putStringValue("cuid", f20652z);
        jsonBuilder.putStringValue(C11807bt.f67054al, m17902o());
        if (f20650x == null) {
            f20650x = JNIInitializer.getCachedContext();
        }
        Context context = f20650x;
        if (context != null) {
            jsonBuilder.putStringValue("pcn", context.getPackageName());
        }
        jsonBuilder.key("screen_x").value(m17899l());
        jsonBuilder.key("screen_y").value(m17900m());
        jsonBuilder.endObject();
        String json = jsonBuilder.getJson();
        f20622B = json;
        return json;
    }

    /* JADX INFO: renamed from: s */
    public static void m17906s() {
        C4121a c4121a = f20627a;
        if (c4121a != null) {
            c4121a.m17916b();
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m17907t() {
        f20626F = null;
    }

    /* JADX INFO: renamed from: u */
    public static void m17908u() {
        m17906s();
    }

    /* JADX INFO: renamed from: v */
    public static void m17909v() {
        f20621A.put("net", AppMD5.encodeUrlParamsValue(m17893f()));
        f20621A.put(TtsStatsUploadBag.KEY_APP_ID, AppMD5.encodeUrlParamsValue(f20648v));
        f20621A.put("bduid", "");
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        if (Initializer.isAgreePrivacyMode()) {
            f20631e = AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK;
            f20632f = Build.VERSION.RELEASE;
            f20630d = Build.MODEL;
            f20633g = String.valueOf(Build.VERSION.SDK_INT);
        } else {
            f20631e = AnalyticsConstants.SDK_TYPE;
            f20632f = "";
            f20630d = "";
            f20633g = "";
        }
        HashMap map = new HashMap();
        map.put("arv", f20632f);
        map.put("arl", f20633g);
        map.put("mod", f20630d);
        map.put("ws", f20641o);
        if (f20624D) {
            m17882a((HashMap<String, String>) map);
        }
        jsonBuilder.putStringValue(C11807bt.f67115w, f20643q);
        jsonBuilder.putStringValue("resid", f20628b);
        jsonBuilder.putStringValue("channel", f20642p);
        jsonBuilder.putStringValue("glr", f20644r);
        jsonBuilder.putStringValue("glv", f20645s);
        jsonBuilder.putStringValue("mb", m17898k());
        jsonBuilder.putStringValue("sv", m17901n());
        jsonBuilder.putStringValue(C11807bt.f67116x, m17897j());
        jsonBuilder.key("dpi_x").value(m17889d());
        jsonBuilder.key("dpi_y").value(m17889d());
        jsonBuilder.putStringValue("net", f20641o);
        jsonBuilder.putStringValue("cuid", f20652z);
        Context context = f20650x;
        if (context != null) {
            jsonBuilder.putStringValue("pcn", context.getPackageName());
        }
        jsonBuilder.key("screen_x").value(m17899l());
        jsonBuilder.key("screen_y").value(m17900m());
        jsonBuilder.putStringValue(TtsStatsUploadBag.KEY_APP_ID, f20648v);
        jsonBuilder.putStringValue("duid", f20649w);
        jsonBuilder.putStringValue(C11807bt.f67054al, m17902o());
        if (!TextUtils.isEmpty(f20626F)) {
            jsonBuilder.putStringValue("token", f20626F);
        }
        jsonBuilder.endObject();
        SysUpdateObservable.getInstance().updatePhoneInfo(jsonBuilder.getJson());
    }

    /* JADX INFO: renamed from: e */
    public static String m17891e() {
        return f20646t;
    }

    /* JADX INFO: renamed from: d */
    public static int m17889d() {
        return f20640n;
    }

    /* JADX INFO: renamed from: c */
    private static void m17888c(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String apiVersion = VersionInfo.getApiVersion();
            f20634h = apiVersion;
            if (apiVersion != null && !apiVersion.equals("")) {
                f20634h = f20634h.replace('_', '.');
            }
            f20635i = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            f20634h = "1.0.0";
            f20635i = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17878a() {
        return f20626F;
    }

    /* JADX INFO: renamed from: a */
    public static void m17881a(boolean z10) {
        Context context = f20650x;
        if (context == null) {
            return;
        }
        C4122MH.setAppStatus(context, z10);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17882a(HashMap<String, String> map) {
        Context context = f20650x;
        if (context == null) {
            return false;
        }
        C4122MH.m17918ud(context, map);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m17879a(String str) {
        f20641o = str;
        m17909v();
    }

    /* JADX INFO: renamed from: a */
    public static void m17880a(String str, String str2) {
        f20648v = str2;
        f20649w = str;
        m17909v();
    }

    /* JADX INFO: renamed from: b */
    public static void m17886b(boolean z10) {
        if (f20625E == z10) {
            return;
        }
        f20625E = z10;
        Context context = f20650x;
        if (context == null) {
            return;
        }
        C4122MH.setAgreePolicy(context, z10);
        if (!f20624D && z10) {
            m17903p();
            f20624D = true;
        }
        m17909v();
    }

    /* JADX INFO: renamed from: b */
    public static String m17884b() {
        return f20642p;
    }
}

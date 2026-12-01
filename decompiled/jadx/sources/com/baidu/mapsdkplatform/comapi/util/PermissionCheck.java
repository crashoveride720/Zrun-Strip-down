package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.umeng.analytics.pro.C11807bt;
import java.util.Hashtable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PermissionCheck {

    /* JADX INFO: renamed from: a */
    private static final String f20564a = "PermissionCheck";

    /* JADX INFO: renamed from: b */
    private static Context f20565b = null;

    /* JADX INFO: renamed from: c */
    private static String f20566c = null;

    /* JADX INFO: renamed from: d */
    private static Hashtable<String, String> f20567d = null;

    /* JADX INFO: renamed from: e */
    private static LBSAuthManager f20568e = null;

    /* JADX INFO: renamed from: f */
    private static LBSAuthManagerListener f20569f = null;

    /* JADX INFO: renamed from: g */
    private static InterfaceC4113d f20570g = null;

    /* JADX INFO: renamed from: h */
    private static int f20571h = 601;

    /* JADX INFO: renamed from: i */
    private static boolean f20572i = false;

    /* JADX INFO: renamed from: j */
    public static int f20573j = 200;

    /* JADX INFO: renamed from: k */
    public static int f20574k = 202;

    /* JADX INFO: renamed from: l */
    public static int f20575l = 252;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.PermissionCheck$b */
    public static class C4111b implements LBSAuthManagerListener {
        private C4111b() {
        }

        @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
        public void onAuthResult(int i10, String str) {
            if (str == null) {
                Log.e(PermissionCheck.f20564a, "The result is null");
                int iPermissionCheck = PermissionCheck.permissionCheck();
                Log.d(PermissionCheck.f20564a, "onAuthResult try permissionCheck result is: " + iPermissionCheck);
                return;
            }
            C4112c c4112c = new C4112c();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    c4112c.f20576a = jSONObject.optInt("status");
                }
                if (jSONObject.has(TtsStatsUploadBag.KEY_APP_ID)) {
                    c4112c.f20578c = jSONObject.optString(TtsStatsUploadBag.KEY_APP_ID);
                }
                if (jSONObject.has("uid")) {
                    c4112c.f20577b = jSONObject.optString("uid");
                }
                if (jSONObject.has("message")) {
                    c4112c.f20579d = jSONObject.optString("message");
                }
                if (jSONObject.has("token")) {
                    c4112c.f20580e = jSONObject.optString("token");
                }
                if (jSONObject.has("ak_permission")) {
                    c4112c.f20581f = jSONObject.optInt("ak_permission");
                }
                if (jSONObject.has("user_permission")) {
                    c4112c.f20582g = jSONObject.optInt("user_permission");
                }
                if (jSONObject.has("ap")) {
                    c4112c.f20583h = jSONObject.optLong("ap");
                }
                if (jSONObject.has("up")) {
                    c4112c.f20584i = jSONObject.optLong("up");
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            int unused = PermissionCheck.f20571h = c4112c.f20576a;
            if (PermissionCheck.f20570g == null || !PermissionCheck.f20572i) {
                return;
            }
            PermissionCheck.f20570g.mo17446a(c4112c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.PermissionCheck$c */
    public static class C4112c {

        /* JADX INFO: renamed from: a */
        public int f20576a = 0;

        /* JADX INFO: renamed from: b */
        public String f20577b = "-1";

        /* JADX INFO: renamed from: c */
        public String f20578c = "-1";

        /* JADX INFO: renamed from: d */
        public String f20579d = "";

        /* JADX INFO: renamed from: e */
        public String f20580e;

        /* JADX INFO: renamed from: f */
        public int f20581f;

        /* JADX INFO: renamed from: g */
        public int f20582g;

        /* JADX INFO: renamed from: h */
        public long f20583h;

        /* JADX INFO: renamed from: i */
        public long f20584i;

        public String toString() {
            return String.format("=============================================\n----------------- 鉴权错误信息 ------------\nsha1;package:%s\nkey:%s\nerrorcode: %d uid: %s appid %s msg: %s\n请仔细核查 SHA1、package与key申请信息是否对应，key是否删除，平台是否匹配\n=============================================\n", C4114a.m17834a(PermissionCheck.f20565b), PermissionCheck.f20566c, Integer.valueOf(this.f20576a), this.f20577b, this.f20578c, this.f20579d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.PermissionCheck$d */
    public interface InterfaceC4113d {
        /* JADX INFO: renamed from: a */
        void mo17446a(C4112c c4112c);
    }

    public static void destory() {
        f20570g = null;
        f20565b = null;
        f20569f = null;
    }

    public static String getApiKey() {
        return f20566c;
    }

    public static int getPermissionResult() {
        return f20571h;
    }

    public static void init(Context context) {
        ApplicationInfo applicationInfo;
        String string;
        f20565b = context;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(f20565b.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null && TextUtils.isEmpty(f20566c)) {
            f20566c = applicationInfo.metaData.getString("com.baidu.lbsapi.API_KEY");
        }
        if (f20567d == null) {
            f20567d = new Hashtable<>();
        }
        if (f20568e == null) {
            f20568e = LBSAuthManager.getInstance(f20565b);
        }
        if (f20569f == null) {
            f20569f = new C4111b();
        }
        try {
            string = context.getPackageManager().getPackageInfo(f20565b.getPackageName(), 0).applicationInfo.loadLabel(f20565b.getPackageManager()).toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            string = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(C4119f.m17905r());
            f20567d.put("mb", jSONObject.optString("mb"));
            f20567d.put(C11807bt.f67116x, jSONObject.optString(C11807bt.f67116x));
            f20567d.put("sv", jSONObject.optString("sv"));
            f20567d.put("imt", "1");
            f20567d.put("net", jSONObject.optString("net"));
            f20567d.put(C11807bt.f67115w, jSONObject.optString(C11807bt.f67115w));
            f20567d.put("glr", jSONObject.optString("glr"));
            f20567d.put("glv", jSONObject.optString("glv"));
            f20567d.put("resid", jSONObject.optString("resid"));
            f20567d.put(TtsStatsUploadBag.KEY_APP_ID, "-1");
            f20567d.put("ver", "1");
            f20567d.put("screen", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("screen_x")), Integer.valueOf(jSONObject.optInt("screen_y"))));
            f20567d.put("dpi", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("dpi_x")), Integer.valueOf(jSONObject.optInt("dpi_y"))));
            f20567d.put("pcn", jSONObject.optString("pcn"));
            f20567d.put("cuid", jSONObject.optString("cuid"));
            f20567d.put("name", string);
        } catch (Exception unused) {
        }
    }

    public static synchronized int permissionCheck() {
        try {
            if (!f20572i) {
                return 0;
            }
            LBSAuthManager lBSAuthManager = f20568e;
            if (lBSAuthManager != null && f20569f != null && f20565b != null) {
                lBSAuthManager.setKey(f20566c);
                CommonInfo commonInfo = Initializer.getCommonInfo();
                if (commonInfo != null) {
                    String androidID = commonInfo.getAndroidID();
                    if (!TextUtils.isEmpty(androidID)) {
                        f20568e.setAndroidId(androidID);
                    }
                }
                int iAuthenticate = f20568e.authenticate(false, "lbs_androidsdk", f20567d, f20569f);
                if (iAuthenticate != 0) {
                    Log.e(f20564a, "permission check result is: " + iAuthenticate);
                }
                return iAuthenticate;
            }
            Log.e(f20564a, "The authManager is: " + f20568e + "; the authCallback is: " + f20569f + "; the mContext is: " + f20565b);
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void setApiKey(String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        f20566c = str;
    }

    public static void setPermissionCheckResultListener(InterfaceC4113d interfaceC4113d) {
        f20570g = interfaceC4113d;
    }

    public static void setPrivacyMode(boolean z10) {
        f20572i = z10;
        if (z10) {
            permissionCheck();
        } else {
            C4119f.m17907t();
        }
    }
}

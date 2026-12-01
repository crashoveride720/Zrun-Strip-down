package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.EfsReporter;
import com.umeng.analytics.pro.C11785az;
import com.umeng.analytics.pro.C11788ba;
import com.umeng.analytics.pro.C11789bb;
import com.umeng.analytics.pro.C11875l;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.umcrash.UMCrash;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MobclickAgent {

    public enum EScenarioType {
        E_UM_NORMAL(0),
        E_UM_GAME(1);


        /* JADX INFO: renamed from: a */
        private int f66708a;

        EScenarioType(int i10) {
            this.f66708a = i10;
        }

        public int toValue() {
            return this.f66708a;
        }
    }

    public enum PageMode {
        AUTO,
        MANUAL,
        LEGACY_AUTO,
        LEGACY_MANUAL
    }

    public static void clearPreProperties(Context context) {
        getAgent().m64475g(context);
    }

    public static void disable() {
        AnalyticsConfig.enable = false;
    }

    private static void disableExceptionCatch() {
        C11752b.m64425a().m64454a(false);
        AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    }

    @Deprecated
    public static void enableEncrypt(boolean z10) {
    }

    public static C11752b getAgent() {
        return C11752b.m64425a();
    }

    public static JSONObject getPreProperties(Context context) {
        return getAgent().m64476h(context);
    }

    private static void init(Context context) {
        C11752b.m64425a().m64435a(context);
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        HashMap map2;
        try {
            C11789bb c11789bb = new C11789bb();
            if (map != null) {
                map2 = new HashMap();
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            } else {
                map2 = null;
            }
            c11789bb.m64654a(C11789bb.a.STRING_MAP).m64655a(str).m64656a(map2);
            C11785az.m64628a(context, 101, C11788ba.m64640a(), c11789bb);
        } catch (Throwable unused) {
        }
        if (map == null) {
            UMLog.m65373aq(C11875l.f67587a, 0, "\\|");
        } else {
            C11752b.m64425a().m64443a(context, str, new HashMap(map), -1L);
        }
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        HashMap map2;
        try {
            C11789bb c11789bb = new C11789bb();
            if (map != null) {
                map2 = new HashMap();
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            } else {
                map2 = null;
            }
            c11789bb.m64654a(C11789bb.a.OBJECT_MAP).m64655a(str).m64659b(map2);
            C11785az.m64628a(context, 101, C11788ba.m64640a(), c11789bb);
        } catch (Throwable unused) {
        }
        if (map == null) {
            UMLog.m65373aq(C11875l.f67587a, 0, "\\|");
        } else {
            C11752b.m64425a().m64443a(context, str, map, -1L);
        }
    }

    public static void onEventValue(Context context, String str, Map<String, String> map, int i10) {
        HashMap map2;
        try {
            C11789bb c11789bb = new C11789bb();
            if (map != null) {
                map2 = new HashMap();
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            } else {
                map2 = null;
            }
            c11789bb.m64654a(C11789bb.a.STRING_MAP).m64655a(str).m64656a(map2).m64657a(true);
            C11785az.m64628a(context, 101, C11788ba.m64640a(), c11789bb);
        } catch (Throwable unused) {
        }
        HashMap map3 = map == null ? new HashMap() : new HashMap(map);
        map3.put("__ct__", Integer.valueOf(i10));
        C11752b.m64425a().m64443a(context, str, map3, -1L);
    }

    private static void onGKVEvent(Context context, String str, HashMap<String, Object> map) {
        C11752b.m64425a().m64441a(context, str, map);
    }

    public static void onKillProcess(Context context) {
        C11752b.m64425a().m64465d(context);
    }

    public static void onPageEnd(String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m65373aq(C11875l.f67564D, 0, "\\|");
        } else {
            C11752b.m64425a().m64459b(str);
        }
    }

    public static void onPageStart(String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m65373aq(C11875l.f67563C, 0, "\\|");
        } else {
            C11752b.m64425a().m64449a(str);
        }
    }

    public static void onPause(Context context) {
        C11752b.m64425a().m64461c(context);
    }

    public static void onProfileSignIn(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.m65373aq(C11875l.f67624t, 0, "\\|");
            return;
        }
        if (str2.length() > 64) {
            UMLog.m65373aq(C11875l.f67625u, 0, "\\|");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C11752b.m64425a().m64451a("_adhoc", str2);
        } else if (str.length() > 32) {
            UMLog.m65373aq(C11875l.f67626v, 0, "\\|");
        } else {
            C11752b.m64425a().m64451a(str, str2);
        }
    }

    public static void onProfileSignOff() {
        C11752b.m64425a().m64479j();
    }

    public static void onResume(Context context) {
        if (context == null) {
            UMLog.m65373aq(C11875l.f67618n, 0, "\\|");
        } else {
            C11752b.m64425a().m64456b(context);
        }
    }

    public static void registerPreProperties(Context context, JSONObject jSONObject) {
        getAgent().m64446a(context, jSONObject);
    }

    public static void reportError(Context context, Throwable th2) {
        try {
            EfsReporter efsReporter = UMCrash.sReporter;
            Method declaredMethod = UMCrash.class.getDeclaredMethod("generateCustomLog", Throwable.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(UMCrash.class, th2, "DEFAULT");
            }
        } catch (Throwable unused) {
        }
    }

    public static void setCatchUncaughtExceptions(boolean z10) {
        C11752b.m64425a().m64454a(z10);
    }

    @Deprecated
    public static void setCheckDevice(boolean z10) {
    }

    @Deprecated
    public static void setDebugMode(boolean z10) {
    }

    public static void setFirstLaunchEvent(Context context, List<String> list) {
        getAgent().m64445a(context, list);
    }

    private static void setGameScenarioType(Context context) {
        C11752b.m64425a().m64437a(context, EScenarioType.E_UM_GAME);
    }

    @Deprecated
    public static void setLatencyWindow(long j10) {
    }

    public static void setLocation(double d10, double d11) {
        C11752b.m64425a().m64433a(d10, d11);
    }

    public static void setOpenGLContext(GL10 gl10) {
        C11752b.m64425a().m64453a(gl10);
    }

    public static void setPageCollectionMode(PageMode pageMode) {
        UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION = pageMode;
    }

    @Deprecated
    public static void setScenarioType(Context context, EScenarioType eScenarioType) {
    }

    public static void setSecret(Context context, String str) {
        C11752b.m64425a().m64462c(context, str);
    }

    public static void setSessionContinueMillis(long j10) {
        if (j10 <= 30000) {
            j10 = 30000;
        }
        C11752b.m64425a().m64434a(j10);
    }

    private static void setSysListener(ISysListener iSysListener) {
        C11752b.m64425a().m64447a(iSysListener);
    }

    public static void unregisterPreProperty(Context context, String str) {
        getAgent().m64473f(context, str);
    }

    public static void userProfile(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            MLog.m65567e("userProfile: key is null or empty, please check!");
            return;
        }
        if (str.startsWith(JNISearchConst.LAYER_ID_DIVIDER)) {
            MLog.m65567e("userProfile: The user-defined key cannot start with an underscore, please check!");
            return;
        }
        if (Character.isDigit(str.charAt(0))) {
            MLog.m65567e("userProfile: The user-defined key cannot start with an number, please check!");
            return;
        }
        for (char c10 : str.toCharArray()) {
            if ((c10 < 'a' || c10 > 'z') && !((c10 >= 'A' && c10 <= 'Z') || Character.isDigit(c10) || c10 == '_')) {
                MLog.m65567e("userProfile: The user-defined key contains invalid characters, please check!");
                return;
            }
        }
        if (obj == null) {
            MLog.m65567e("userProfile: value is null, please check!");
        } else {
            C11752b.m64425a().m64450a(str, obj);
        }
    }

    public static void userProfileEMail(String str) {
        if (str == null) {
            MLog.m65567e("userProfileEMail: email value is null, please check!");
        } else {
            C11752b.m64425a().m64467d(str);
        }
    }

    public static void userProfileMobile(String str) {
        if (str == null) {
            MLog.m65567e("userProfileMobile: mobile value is null, please check!");
        } else {
            C11752b.m64425a().m64463c(str);
        }
    }

    public static void reportError(Context context, String str) {
        try {
            EfsReporter efsReporter = UMCrash.sReporter;
            Method declaredMethod = UMCrash.class.getDeclaredMethod("generateCustomLog", String.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(UMCrash.class, str, "DEFAULT");
            }
        } catch (Throwable unused) {
        }
    }

    public static void onProfileSignIn(String str) {
        onProfileSignIn("_adhoc", str);
    }

    public static void onEvent(Context context, String str, String str2) {
        try {
            C11789bb c11789bb = new C11789bb();
            c11789bb.m64654a(C11789bb.a.LABEL).m64655a(str).m64658b(str2);
            C11785az.m64628a(context, 101, C11788ba.m64640a(), c11789bb);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str2)) {
            UMLog.m65373aq(C11875l.f67615k, 0, "\\|");
        } else {
            C11752b.m64425a().m64440a(context, str, str2, -1L, 1);
        }
    }

    public static void onEvent(Context context, String str) {
        try {
            C11789bb c11789bb = new C11789bb();
            c11789bb.m64654a(C11789bb.a.ID).m64655a(str);
            C11785az.m64628a(context, 101, C11788ba.m64640a(), c11789bb);
        } catch (Throwable unused) {
        }
        C11752b.m64425a().m64440a(context, str, (String) null, -1L, 1);
    }
}

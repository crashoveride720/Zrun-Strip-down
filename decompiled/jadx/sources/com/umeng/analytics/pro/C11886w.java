package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C11752b;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C11996d;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.w */
/* JADX INFO: loaded from: classes3.dex */
public class C11886w implements C11760aa.a {

    /* JADX INFO: renamed from: a */
    public static final String f67745a = "session_start_time";

    /* JADX INFO: renamed from: b */
    public static final String f67746b = "session_end_time";

    /* JADX INFO: renamed from: c */
    public static final String f67747c = "session_id";

    /* JADX INFO: renamed from: d */
    public static final String f67748d = "pre_session_id";

    /* JADX INFO: renamed from: e */
    public static final String f67749e = "a_start_time";

    /* JADX INFO: renamed from: f */
    public static final String f67750f = "a_end_time";

    /* JADX INFO: renamed from: g */
    public static final String f67751g = "fg_count";

    /* JADX INFO: renamed from: h */
    private static String f67752h = null;

    /* JADX INFO: renamed from: i */
    private static Context f67753i = null;

    /* JADX INFO: renamed from: j */
    private static boolean f67754j = false;

    /* JADX INFO: renamed from: k */
    private static long f67755k = 0;

    /* JADX INFO: renamed from: l */
    private static boolean f67756l = true;

    /* JADX INFO: renamed from: m */
    private static long f67757m;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.w$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11886w f67758a = new C11886w();

        private a() {
        }
    }

    private C11886w() {
        C11760aa.m64512a().m64522a(this);
    }

    /* JADX INFO: renamed from: d */
    private void m65234d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putLong(f67751g, 0L);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private String m65235e(Context context) {
        if (f67753i == null && context != null) {
            f67753i = context.getApplicationContext();
        }
        String strM64527d = C11760aa.m64512a().m64527d(f67753i);
        try {
            m65236f(context);
            C11880q.m65141a(f67753i).m65187d((Object) null);
        } catch (Throwable unused) {
        }
        return strM64527d;
    }

    /* JADX INFO: renamed from: f */
    private void m65236f(Context context) {
        C11880q.m65141a(context).m65182b(context);
        C11880q.m65141a(context).m65186d();
    }

    /* JADX INFO: renamed from: a */
    public void m65239a(Context context, Object obj) {
        SharedPreferences.Editor editorEdit;
        try {
            if (f67753i == null && context != null) {
                f67753i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67753i);
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                String string = sharedPreferences.getString(C11869f.f67406aF, "");
                String appVersionName = UMUtils.getAppVersionName(f67753i);
                if (TextUtils.isEmpty(string)) {
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(C11869f.f67406aF, appVersionName);
                    editorEdit.commit();
                } else if (!string.equals(appVersionName)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                    int i10 = sharedPreferences.getInt("versioncode", 0);
                    String string2 = sharedPreferences.getString("pre_date", "");
                    String string3 = sharedPreferences.getString("pre_version", "");
                    String string4 = sharedPreferences.getString(C11869f.f67406aF, "");
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(C11869f.f67406aF, appVersionName);
                    editorEdit.putString("vers_date", string2);
                    editorEdit.putString("vers_pre_version", string3);
                    editorEdit.putString("cur_version", string4);
                    editorEdit.putInt("vers_code", i10);
                    editorEdit.putString("vers_name", string);
                    editorEdit.commit();
                    if (f67756l) {
                        f67756l = false;
                    }
                    if (f67754j) {
                        f67754j = false;
                        m65243b(f67753i, jLongValue, true);
                        m65241b(f67753i, jLongValue);
                        return;
                    }
                    return;
                }
                if (f67754j) {
                    f67754j = false;
                    if (f67756l) {
                        f67756l = false;
                    }
                    f67752h = m65235e(context);
                    MLog.m65561d("创建新会话: " + f67752h);
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f67752h);
                    return;
                }
                f67752h = sharedPreferences.getString("session_id", null);
                editorEdit.putLong(f67749e, jLongValue);
                editorEdit.putLong(f67750f, 0L);
                editorEdit.commit();
                MLog.m65561d("延续上一个会话: " + f67752h);
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Extend current session: " + f67752h);
                if (f67756l) {
                    f67756l = false;
                    if (FieldManager.allow(C11996d.f68472E)) {
                        Context context2 = f67753i;
                        UMWorkDispatch.sendEventEx(context2, C11880q.a.f67688E, CoreProtocol.getInstance(context2), null, 0L);
                    }
                }
                m65236f(context);
                C11880q.m65141a(f67753i).m65178a(false);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m65243b(Context context, long j10, boolean z10) {
        String strM64519a;
        long j11;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences != null && (strM64519a = C11760aa.m64512a().m64519a(f67753i)) != null) {
                long j12 = sharedPreferences.getLong(f67749e, 0L);
                long j13 = sharedPreferences.getLong(f67750f, 0L);
                if (j12 <= 0 || j13 != 0) {
                    return false;
                }
                try {
                    if (z10) {
                        j11 = f67755k;
                        if (j11 == 0) {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j10);
                            j11 = j10;
                        } else {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f67755k);
                        }
                        m65246c(f67753i, Long.valueOf(j11));
                    } else {
                        m65246c(f67753i, Long.valueOf(j10));
                        j11 = j10;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (z10) {
                        jSONObject.put(C11870g.d.a.f67515g, j11);
                    } else {
                        jSONObject.put(C11870g.d.a.f67515g, j10);
                    }
                    JSONObject jSONObjectM64455b = C11752b.m64425a().m64455b();
                    if (jSONObjectM64455b != null && jSONObjectM64455b.length() > 0) {
                        jSONObject.put("__sp", jSONObjectM64455b);
                    }
                    JSONObject jSONObjectM64460c = C11752b.m64425a().m64460c();
                    if (jSONObjectM64460c != null && jSONObjectM64460c.length() > 0) {
                        jSONObject.put("__pp", jSONObjectM64460c);
                    }
                    if (FieldManager.allow(C11996d.f68472E)) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f67757m);
                        jSONObject.put(C11870g.d.a.f67516h, f67757m);
                        f67757m = 0L;
                    } else {
                        jSONObject.put(C11870g.d.a.f67516h, 0L);
                    }
                    C11874k.m65073a(context).m65092a(strM64519a, jSONObject, C11874k.a.END);
                    C11880q.m65141a(f67753i).m65188e();
                } catch (Throwable unused) {
                }
                return true;
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m65246c(Context context, Object obj) {
        try {
            if (f67753i == null && context != null) {
                f67753i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f67749e, 0L) == 0) {
                MLog.m65567e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + jLongValue);
            editorEdit.putLong(f67750f, jLongValue);
            editorEdit.putLong(f67746b, jLongValue);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public String m65245c(Context context) {
        try {
            if (f67752h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f67752h;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public String m65244c() {
        return m65245c(f67753i);
    }

    /* JADX INFO: renamed from: b */
    public void m65242b(Context context, Object obj) {
        long jLongValue;
        try {
            if (f67753i == null) {
                f67753i = UMGlobalContext.getAppContext(context);
            }
            if (obj == null) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = ((Long) obj).longValue();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67753i);
            if (sharedPreferences == null) {
                return;
            }
            f67755k = sharedPreferences.getLong(f67750f, 0L);
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f67755k);
            String string = sharedPreferences.getString(C11869f.f67406aF, "");
            String appVersionName = UMUtils.getAppVersionName(f67753i);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit == null) {
                return;
            }
            if (!TextUtils.isEmpty(string) && !string.equals(appVersionName)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
                editorEdit.putLong(f67745a, jLongValue);
                editorEdit.commit();
                C11880q.m65141a(f67753i).m65177a((Object) null, true);
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + C11760aa.m64512a().m64526c(f67753i));
                f67754j = true;
                m65237a(f67753i, jLongValue, true);
                return;
            }
            if (C11760aa.m64512a().m64528e(f67753i)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f67754j = true;
                editorEdit.putLong(f67745a, jLongValue);
                editorEdit.commit();
                m65237a(f67753i, jLongValue, false);
                return;
            }
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
            f67754j = false;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m65233b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67753i);
        if (sharedPreferences != null) {
            long j10 = sharedPreferences.getLong(f67751g, 0L);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.putLong(f67751g, j10 + 1);
                editorEdit.commit();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65241b(Context context, long j10) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            C11880q.m65141a(f67753i).m65185c((Object) null);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public String m65240b() {
        return f67752h;
    }

    /* JADX INFO: renamed from: a */
    public static long m65229a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f67751g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65238a(Context context, long j10) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67753i);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putLong(f67745a, j10);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public static C11886w m65230a() {
        return a.f67758a;
    }

    /* JADX INFO: renamed from: a */
    public String m65237a(Context context, long j10, boolean z10) {
        String strM64524b = C11760aa.m64512a().m64524b(context);
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + strM64524b);
        if (TextUtils.isEmpty(strM64524b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j10);
            JSONObject jSONObjectM64455b = C11752b.m64425a().m64455b();
            if (jSONObjectM64455b != null && jSONObjectM64455b.length() > 0) {
                jSONObject.put("__sp", jSONObjectM64455b);
            }
            JSONObject jSONObjectM64460c = C11752b.m64425a().m64460c();
            if (jSONObjectM64460c != null && jSONObjectM64460c.length() > 0) {
                jSONObject.put("__pp", jSONObjectM64460c);
            }
            C11874k.m65073a(context).m65092a(strM64524b, jSONObject, C11874k.a.INSTANTSESSIONBEGIN);
            C11880q.m65141a(context).m65177a(jSONObject, z10);
        } catch (Throwable unused) {
        }
        return strM64524b;
    }

    @Override // com.umeng.analytics.pro.C11760aa.a
    /* JADX INFO: renamed from: a */
    public void mo64530a(String str, String str2, long j10, long j11, long j12) {
        m65231a(f67753i, str2, j10, j11, j12);
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f67753i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.umeng.analytics.pro.C11760aa.a
    /* JADX INFO: renamed from: a */
    public void mo64529a(String str, long j10, long j11, long j12) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m65232a(str, j10);
    }

    /* JADX INFO: renamed from: a */
    private void m65231a(Context context, String str, long j10, long j11, long j12) {
        if (TextUtils.isEmpty(f67752h)) {
            f67752h = C11760aa.m64512a().m64519a(f67753i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f67752h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C11870g.d.a.f67515g, j11);
            jSONObject.put(C11870g.d.a.f67516h, j12);
            JSONObject jSONObjectM64455b = C11752b.m64425a().m64455b();
            if (jSONObjectM64455b != null && jSONObjectM64455b.length() > 0) {
                jSONObject.put("__sp", jSONObjectM64455b);
            }
            JSONObject jSONObjectM64460c = C11752b.m64425a().m64460c();
            if (jSONObjectM64460c != null && jSONObjectM64460c.length() > 0) {
                jSONObject.put("__pp", jSONObjectM64460c);
            }
            C11874k.m65073a(context).m65092a(f67752h, jSONObject, C11874k.a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j10);
            C11874k.m65073a(context).m65092a(str, jSONObject2, C11874k.a.BEGIN);
            if (FieldManager.allow(C11996d.f68472E)) {
                f67757m = j12;
                m65234d(context);
                Context context2 = f67753i;
                UMWorkDispatch.sendEventEx(context2, C11880q.a.f67688E, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f67752h = str;
    }

    /* JADX INFO: renamed from: a */
    private void m65232a(String str, long j10) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67753i);
        if (sharedPreferences == null) {
            return;
        }
        long j11 = sharedPreferences.getLong(f67746b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j10);
            jSONObject.put(C11870g.d.a.f67515g, j11);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("lat", location[0]);
                jSONObject2.put(C11869f.f67377D, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(C11870g.d.a.f67513e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i10 = f67753i.getApplicationInfo().uid;
            if (i10 == -1) {
                return;
            }
            long jLongValue = ((Long) method.invoke(null, Integer.valueOf(i10))).longValue();
            long jLongValue2 = ((Long) method2.invoke(null, Integer.valueOf(i10))).longValue();
            if (jLongValue > 0 && jLongValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C11869f.f67381H, jLongValue);
                jSONObject3.put(C11869f.f67380G, jLongValue2);
                jSONObject.put(C11870g.d.a.f67512d, jSONObject3);
            }
            C11874k.m65073a(f67753i).m65092a(str, jSONObject, C11874k.a.NEWSESSION);
            C11887x.m65248a(f67753i);
            C11877n.m65120c(f67753i);
        } catch (Throwable unused) {
        }
    }
}

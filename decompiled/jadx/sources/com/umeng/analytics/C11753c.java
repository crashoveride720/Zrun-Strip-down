package com.umeng.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.C11783ax;
import com.umeng.analytics.pro.C11869f;
import com.umeng.common.C11907b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.MLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

/* JADX INFO: renamed from: com.umeng.analytics.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11753c {

    /* JADX INFO: renamed from: a */
    private static final int f66749a = 20;

    /* JADX INFO: renamed from: b */
    private static final String f66750b = "umeng_pcp";

    /* JADX INFO: renamed from: c */
    private static final String f66751c = "mob";

    /* JADX INFO: renamed from: d */
    private static final String f66752d = "em";

    /* JADX INFO: renamed from: e */
    private static final String f66753e = "cp";

    /* JADX INFO: renamed from: f */
    private static final String f66754f = "pk";

    /* JADX INFO: renamed from: g */
    private static final String f66755g = "pv";

    /* JADX INFO: renamed from: h */
    private static String[] f66756h = new String[2];

    /* JADX INFO: renamed from: i */
    private static Object f66757i = new Object();

    /* JADX INFO: renamed from: j */
    private static Map<String, Object> f66758j = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m64489a(String str, Object obj) {
        synchronized (f66757i) {
            try {
                if (f66758j.containsKey(str)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "更新账号自定义KV: key=" + str + "; val=" + obj);
                    f66758j.put(str, obj);
                    m64487a(UMGlobalContext.getAppContext(), f66758j);
                } else {
                    if (f66758j.size() >= 20) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "设置账号自定义KV: 已经设置20个KV键值对，忽略设置请求。");
                        MLog.m65567e("userProfile: Only 20 user-defined key-value pairs can be configured, please check!");
                        return;
                    }
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "设置账号自定义KV: key=" + str + "; val=" + obj);
                    f66758j.put(str, obj);
                    m64487a(UMGlobalContext.getAppContext(), f66758j);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m64491b() {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f66750b, 0);
                String string = sharedPreferences.getString(f66752d, "");
                if (C11869f.f67390Q.equals(string)) {
                    sharedPreferences.edit().putString(f66752d, "").apply();
                    return "";
                }
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                sharedPreferences.edit().putString(f66752d, "").apply();
                return new String(C11783ax.m64624a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static Map<String, Object> m64494c(Context context) throws JSONException {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f66750b, 0);
        String string = sharedPreferences.getString(f66753e, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            String str = new String(C11783ax.m64624a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            if (str.length() <= 0) {
                return null;
            }
            HashMap map = new HashMap();
            try {
                JSONArray jSONArray = (JSONArray) new JSONTokener(str).nextValue();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    map.put(jSONObject.getString("pk"), jSONObject.get("pv"));
                }
                sharedPreferences.edit().putString(f66753e, "").apply();
                return map;
            } catch (Throwable unused) {
                return map;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64493b(String str) {
        String strEncodeToString;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f66750b, 0);
                byte[] bArrM64624a = C11783ax.m64624a(str.getBytes(), UMConfigure.sAppkey.getBytes());
                if (bArrM64624a.length == 0) {
                    strEncodeToString = C11869f.f67390Q;
                } else {
                    strEncodeToString = Base64.encodeToString(bArrM64624a, 0);
                }
                sharedPreferences.edit().putString(f66752d, strEncodeToString).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64492b(Context context) {
        String[] strArr = f66756h;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            C11907b.m65327a(context).m65336b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m64490a(Context context) {
        String[] strArrM65335a;
        if (!TextUtils.isEmpty(f66756h[0]) && !TextUtils.isEmpty(f66756h[1])) {
            return f66756h;
        }
        if (context == null || (strArrM65335a = C11907b.m65327a(context).m65335a()) == null) {
            return null;
        }
        String[] strArr = f66756h;
        strArr[0] = strArrM65335a[0];
        strArr[1] = strArrM65335a[1];
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m64488a(String str) {
        String strEncodeToString;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f66750b, 0);
                byte[] bArrM64624a = C11783ax.m64624a(str.getBytes(), UMConfigure.sAppkey.getBytes());
                if (bArrM64624a.length == 0) {
                    strEncodeToString = C11869f.f67390Q;
                } else {
                    strEncodeToString = Base64.encodeToString(bArrM64624a, 0);
                }
                sharedPreferences.edit().putString(f66751c, strEncodeToString).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64485a() {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(f66750b, 0);
                String string = sharedPreferences.getString(f66751c, "");
                if (C11869f.f67390Q.equals(string)) {
                    sharedPreferences.edit().putString(f66751c, "").apply();
                    return "";
                }
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                sharedPreferences.edit().putString(f66751c, "").apply();
                return new String(C11783ax.m64624a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m64487a(Context context, Map<String, Object> map) {
        if (map != null) {
            JSONStringer jSONStringer = new JSONStringer();
            try {
                synchronized (f66757i) {
                    try {
                        jSONStringer.array();
                        for (String str : map.keySet()) {
                            jSONStringer.object();
                            jSONStringer.key("pk");
                            jSONStringer.value(str);
                            jSONStringer.key("pv");
                            jSONStringer.value(map.get(str));
                            jSONStringer.endObject();
                        }
                        jSONStringer.endArray();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences(f66750b, 0);
                sharedPreferences.edit().putString(f66753e, Base64.encodeToString(C11783ax.m64624a(jSONStringer.toString().getBytes(), UMConfigure.sAppkey.getBytes()), 0)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64486a(Context context, String str, String str2) {
        String[] strArr = f66756h;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            C11907b.m65327a(context).m65334a(str, str2);
        }
    }
}

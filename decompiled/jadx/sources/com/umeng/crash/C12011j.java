package com.umeng.crash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.crash.j */
/* JADX INFO: loaded from: classes5.dex */
final class C12011j {
    /* JADX INFO: renamed from: a */
    public static boolean m65964a(Context context, File file) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_upload", null);
            UCrash.m65937a().mo65951a("UCrash.Upload", "get upload cfg: ".concat(String.valueOf(string)));
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            String str = "crash";
            if (!C12012k.m65978d(file.getPath()) && !C12012k.m65977c(file.getPath()) && !C12012k.m65974b(file.getPath())) {
                if (C12012k.m65979e(file.getPath())) {
                    str = "custom";
                }
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (jSONObjectOptJSONObject == null) {
                    return true;
                }
                if ("custom".equals(str)) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("ts", 0L);
                    int iOptInt = jSONObjectOptJSONObject.optInt("cnt", 0);
                    if (!m65962a(System.currentTimeMillis(), jOptLong)) {
                        iOptInt = 0;
                    }
                    return iOptInt < C12004c.m65944a().f68590p;
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("time");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 25) {
                    JSONArray jSONArray = new JSONArray();
                    for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                        long jOptLong2 = jSONArrayOptJSONArray.optLong(length, 0L);
                        if (jOptLong2 >= System.currentTimeMillis() - 86400000) {
                            jSONArray.put(jOptLong2);
                        }
                    }
                    jSONObjectOptJSONObject.put("time", jSONArray);
                    sharedPreferences.edit().putString("k_upload", jSONObject.toString()).apply();
                    return jSONArray.length() < 25;
                }
                return true;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* JADX INFO: renamed from: b */
    public static void m65965b(Context context, File file) {
        JSONObject jSONObject;
        try {
            String str = "crash";
            if (!C12012k.m65978d(file.getPath()) && !C12012k.m65977c(file.getPath()) && !C12012k.m65974b(file.getPath())) {
                if (!C12012k.m65979e(file.getPath())) {
                    return;
                } else {
                    str = "custom";
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_upload", null);
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if ("custom".equals(str)) {
                long jOptLong = jSONObjectOptJSONObject.optLong("ts", 0L);
                int iOptInt = jSONObjectOptJSONObject.optInt("cnt", 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i10 = m65962a(jCurrentTimeMillis, jOptLong) ? 1 + iOptInt : 1;
                jSONObjectOptJSONObject.put("ts", jCurrentTimeMillis);
                jSONObjectOptJSONObject.put("cnt", i10);
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("time");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(System.currentTimeMillis());
                jSONObjectOptJSONObject.put("time", jSONArrayOptJSONArray);
            }
            jSONObject.put(str, jSONObjectOptJSONObject);
            sharedPreferences.edit().putString("k_upload", jSONObject.toString()).commit();
            UCrash.m65937a().mo65951a("UCrash.Upload", "save cfg: ".concat(String.valueOf(jSONObject)));
        } catch (Exception e10) {
            UCrash.m65937a().mo65952a("UCrash.Upload", "save cfg failed", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65962a(long j10, long j11) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar2.setTimeInMillis(j11);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    /* JADX INFO: renamed from: a */
    public static String m65961a(Context context, String str) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String str2 = "k_ver";
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(SystemInfoUtil.COLON);
                if (strArrSplit.length > 1) {
                    str2 = "k_ver_" + strArrSplit[1];
                }
            }
            return sharedPreferences.getString(str2, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65963a(Context context) {
        try {
            String string = context.getSharedPreferences("um_crash_cfg", 0).getString("k_generate", null);
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            JSONObject jSONObject = new JSONObject(string);
            long jOptLong = jSONObject.optLong("ts", 0L);
            int iOptInt = jSONObject.optInt("cnt", 0);
            if (!m65962a(System.currentTimeMillis(), jOptLong)) {
                iOptInt = 0;
            }
            return iOptInt < C12004c.m65944a().f68589o;
        } catch (Exception unused) {
            return true;
        }
    }
}

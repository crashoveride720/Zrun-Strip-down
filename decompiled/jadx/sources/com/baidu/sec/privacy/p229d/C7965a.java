package com.baidu.sec.privacy.p229d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.sec.privacy.p228b.C7963b;
import com.baidu.sec.privacy.p232f.C7971a;
import com.baidu.sec.privacy.p232f.C7973c;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.sec.privacy.d.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7965a {

    /* JADX INFO: renamed from: a */
    public static JSONObject f38437a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f38438b = true;

    /* JADX INFO: renamed from: c */
    public static SharedPreferences f38439c = null;

    /* JADX INFO: renamed from: d */
    public static SharedPreferences.Editor f38440d = null;

    /* JADX INFO: renamed from: e */
    public static String f38441e = "sofire";

    /* JADX INFO: renamed from: f */
    public static HashSet<Integer> f38442f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    public static HashSet<Integer> f38443g = new HashSet<>();

    /* JADX INFO: renamed from: h */
    public static boolean f38444h = true;

    /* JADX INFO: renamed from: i */
    public static SharedPreferences.OnSharedPreferenceChangeListener f38445i = new a();

    /* JADX INFO: renamed from: com.baidu.sec.privacy.d.a$a */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* JADX INFO: renamed from: com.baidu.sec.privacy.d.a$a$a, reason: collision with other inner class name */
        public class RunnableC21545a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SharedPreferences f38446a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f38447b;

            public RunnableC21545a(a aVar, SharedPreferences sharedPreferences, String str) {
                this.f38446a = sharedPreferences;
                this.f38447b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C7965a.m42704c(this.f38446a.getString(this.f38447b, ""));
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (C7966b.f38449b.equals(str)) {
                new Thread(new RunnableC21545a(this, sharedPreferences, str)).start();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42694a(String str, String str2) {
        try {
            String string = f38439c.getString(str, str2);
            if (TextUtils.isEmpty(string)) {
                return str2;
            }
            try {
                return C7971a.m42751a(string);
            } catch (Exception unused) {
                return str2;
            }
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return str2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m42700b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            f38440d.putString(str, C7971a.m42752a(str2.getBytes()));
            f38440d.putLong(str + "la_in", System.currentTimeMillis());
            f38440d.commit();
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m42703c() {
        if (f38437a.optInt("0", 1) == 1) {
            f38438b = true;
        } else {
            f38438b = false;
        }
        JSONArray jSONArrayOptJSONArray = f38437a.optJSONArray("1");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    f38442f.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i10)));
                } catch (JSONException unused) {
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = f38437a.optJSONArray("3");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                try {
                    f38443g.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i11)));
                } catch (JSONException unused2) {
                }
            }
        }
        if (f38437a.optInt("4", 1) == 1) {
            f38444h = true;
        } else {
            f38444h = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42696a(int i10) {
        try {
            return f38443g.contains(Integer.valueOf(i10));
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42695a() {
        return f38438b;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42697a(String str) {
        return f38439c.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public static long m42693a(String str, long j10) {
        return f38439c.getLong(str, j10);
    }

    /* JADX INFO: renamed from: a */
    public static int m42692a(String str, int i10) {
        return f38439c.getInt(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42702b(int i10) {
        try {
            if (C7966b.m42710b(f38441e)) {
                return !f38442f.contains(Integer.valueOf(i10));
            }
            return false;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m42698b(String str) {
        try {
            SharedPreferences sharedPreferences = C7963b.m42680a().getSharedPreferences("prv_config", 0);
            f38439c = sharedPreferences;
            f38440d = sharedPreferences.edit();
            f38441e = str;
            m42704c(C7966b.m42706a(str, f38445i));
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m42699b(String str, int i10) {
        try {
            f38440d.putInt(str, i10);
            f38440d.putLong(str + "la_in", System.currentTimeMillis());
            f38440d.commit();
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42701b() {
        return f38444h;
    }

    /* JADX INFO: renamed from: c */
    public static void m42704c(String str) {
        try {
            f38437a = null;
            f38442f.clear();
            f38443g.clear();
            f38444h = true;
            try {
                f38437a = new JSONObject(str);
            } catch (Throwable unused) {
                f38437a = new JSONObject();
            }
            m42703c();
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }
}

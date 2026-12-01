package com.baidu.xclient.gdid;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p089a.C4130e;
import com.baidu.mshield.p088b.p089a.C4132g;
import com.baidu.mshield.p088b.p090b.C4133a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.xclient.gdid.jni.C8177b;
import com.baidu.xclient.gdid.jni.C8178c;
import com.baidu.xclient.gdid.p234b.C8159a;
import com.baidu.xclient.gdid.p235d.C8162a;
import com.baidu.xclient.gdid.p235d.C8163b;
import com.baidu.xclient.gdid.p236g.C8166a;
import com.baidu.xclient.gdid.p237i.C8169a;
import com.baidu.xclient.gdid.p238j.C8170a;
import com.baidu.xclient.gdid.p238j.C8172c;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.baidu.xclient.gdid.p238j.C8174e;
import com.baidu.xclient.gdid.p238j.HandlerThreadC8171b;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8161d {

    /* JADX INFO: renamed from: a */
    public static volatile C8161d f39543a = null;

    /* JADX INFO: renamed from: b */
    public static Context f39544b = null;

    /* JADX INFO: renamed from: c */
    public static String f39545c = "";

    /* JADX INFO: renamed from: d */
    public static String f39546d = "";

    /* JADX INFO: renamed from: e */
    public static final HashMap<String, String> f39547e = new HashMap<>();

    /* JADX INFO: renamed from: f */
    public C8163b f39548f;

    /* JADX INFO: renamed from: h */
    public String f39550h;

    /* JADX INFO: renamed from: g */
    public AtomicBoolean f39549g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public ConcurrentHashMap<String, String> f39551i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.baidu.xclient.gdid.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C8161d.this.m43143g();
                C8161d.this.m43132a(true, true);
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.xclient.gdid.d$b */
    public class b implements Runnable {
        public b(C8161d c8161d) {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C8168h.m43232a().m43234a(C8161d.f39544b);
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43132a(boolean z10, boolean z11) {
        try {
            C8160c.m43116a().m43117a(f39544b);
            m43131a(z10);
            if (z11) {
                long jM43206l = C8164e.m43150e().m43206l();
                long jM43208m = C8164e.m43150e().m43208m();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = jCurrentTimeMillis - jM43206l;
                if (j10 >= jM43208m) {
                    C8164e.m43150e().m43181e(jCurrentTimeMillis);
                } else {
                    jM43208m -= j10;
                }
                C8162a.m43146a(f39544b, jM43208m);
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m43136b(JSONObject jSONObject, StringBuilder sb2) {
        StringBuilder sb3;
        String str;
        try {
            m43129a(jSONObject, "02018", C8172c.m43258a("02018", m43138c("arid"), sb2));
            jSONObject.put("02015", m43138c("arv"));
            jSONObject.put("02016", m43138c("arl"));
            jSONObject.put("02002", C8178c.m43295a(f39544b).m43308f());
            jSONObject.put("02003", m43138c("mod"));
            jSONObject.put("02004", C8178c.m43295a(f39544b).m43313k());
            jSONObject.put("02005", C8178c.m43295a(f39544b).m43312j());
            jSONObject.put("02006", C8178c.m43295a(f39544b).m43311i());
            jSONObject.put("02007", C8178c.m43295a(f39544b).m43310h());
            jSONObject.put("02008", C8178c.m43295a(f39544b).m43309g());
            jSONObject.put("15023", C8169a.m43236a());
            jSONObject.put("15021", C8169a.m43242c());
            jSONObject.put("15020", C8169a.m43240b());
            jSONObject.put("15022", C8169a.m43245d());
            String strM17958b = C4132g.m17958b(f39544b);
            String strM17960c = C4132g.m17960c(f39544b);
            jSONObject.put("15029", strM17958b);
            jSONObject.put("15030", strM17960c);
            m43129a(jSONObject, "15048", C8177b.m43283a(f39544b).m43284a());
            m43129a(jSONObject, "p", C4130e.m17950c() ? "1" : "0");
            m43129a(jSONObject, "s", C8178c.m43295a(f39544b).m43297a());
            m43129a(jSONObject, "11005", String.valueOf(C4130e.m17949b()));
            String strM17948a = C4130e.m17948a();
            if (!TextUtils.isEmpty(strM17948a)) {
                if (strM17948a.contains("64")) {
                    sb3 = new StringBuilder();
                    str = "64 ";
                } else {
                    sb3 = new StringBuilder();
                    str = "32 ";
                }
                sb3.append(str);
                sb3.append(strM17948a);
                strM17948a = sb3.toString();
            }
            m43129a(jSONObject, "11003", strM17948a);
            m43129a(jSONObject, "02010", C8169a.m43238a(f39544b));
            m43129a(jSONObject, "02012", C8169a.m43241b(f39544b));
            m43129a(jSONObject, "02059", C8178c.m43295a(f39544b).m43306e());
            try {
                C8174e c8174e = new C8174e();
                c8174e.m43272a(10, 10);
                String strGlGetString = c8174e.f39585f.glGetString(7937);
                m43129a(jSONObject, "20081", c8174e.f39585f.glGetString(7936));
                m43129a(jSONObject, "20082", strGlGetString);
                c8174e.m43273b();
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
            m43129a(jSONObject, "12001", C8169a.m43243c(f39544b));
            m43129a(jSONObject, "12007", String.valueOf(C8169a.m43244d(f39544b)));
            m43129a(jSONObject, "06011", String.valueOf(C8169a.m43246e(f39544b)));
            m43129a(jSONObject, "06012", String.valueOf(C8169a.m43249f(f39544b) ? 1 : 0));
        } catch (Throwable th3) {
            C8173d.m43262a(th3);
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m43139c() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = new StringBuilder();
            m43130a(jSONObject, sb2);
            m43128a(jSONObject);
            m43136b(jSONObject, sb2);
            m43135b(jSONObject);
            jSONObject.put("15057", sb2);
            jSONObject.put("15006", TextUtils.isEmpty(C8178c.m43295a(f39544b).m43297a()) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized String[] m43140d() {
        String[] strArr = {"", ""};
        String str = this.f39550h;
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        String str2 = this.f39551i.get(str);
        strArr[0] = str;
        strArr[1] = str2;
        return strArr;
    }

    /* JADX INFO: renamed from: e */
    public String m43141e() {
        return "";
    }

    /* JADX INFO: renamed from: f */
    public final void m43142f() {
        JSONObject jSONObjectM43139c;
        try {
            if (C8173d.m43263a(f39544b) && C4139a.m17997d(f39544b) && (jSONObjectM43139c = m43139c()) != null) {
                if (!new C8166a(f39544b, null).m43224a(C8173d.m43261a(f39544b, jSONObjectM43139c, "1072101").toString())) {
                    C8168h.m43232a().m43234a(f39544b);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C8164e.m43150e().m43191g(jCurrentTimeMillis);
                C8164e.m43150e().m43171c(jCurrentTimeMillis);
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m43143g() {
        try {
            this.f39548f = new C8163b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C8163b.f39556a);
            if (Build.VERSION.SDK_INT < 33) {
                f39544b.registerReceiver(this.f39548f, intentFilter);
                return;
            }
            try {
                f39544b.registerReceiver(this.f39548f, intentFilter, 4);
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        } catch (Throwable th3) {
            C8173d.m43262a(th3);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m43144h() {
        try {
            f39544b.unregisterReceiver(this.f39548f);
            this.f39548f = null;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m43145i() {
        JSONObject jSONObject;
        String strM43211p = C8164e.m43150e().m43211p();
        String strM43216u = C8164e.m43150e().m43216u();
        C8164e.m43150e().m43215t();
        if (TextUtils.isEmpty(strM43216u)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(strM43216u);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        if (TextUtils.isEmpty(strM43211p)) {
            return;
        }
        this.f39551i.put(strM43211p, jSONObject.toString());
        this.f39550h = strM43211p;
    }

    /* JADX INFO: renamed from: c */
    public String m43138c(String str) {
        try {
            HashMap<String, String> map = f39547e;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C8173d.m43262a(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m43122a(int i10, Object obj, Object obj2, Object obj3) {
        return C8178c.m43295a(f39544b).m43296a(i10, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: a */
    public String m43123a(Context context) {
        try {
            String strM43138c = m43138c("p");
            if (!TextUtils.isEmpty(strM43138c)) {
                return strM43138c;
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return context.getPackageName();
    }

    /* JADX INFO: renamed from: a */
    public String m43124a(String str) {
        return C8178c.m43295a(f39544b).m43298a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m43125a(Context context, String str, String str2) {
        try {
            if (this.f39549g.get()) {
                return;
            }
            f39544b = context;
            f39545c = str;
            f39546d = str2;
            m43145i();
            this.f39549g.set(true);
            new Thread(new a()).start();
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43126a(Context context, String str, String str2, HashMap<String, String> map) {
        f39544b = context;
        f39545c = str;
        f39546d = str2;
        if (map != null) {
            HashMap<String, String> map2 = f39547e;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43127a(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f39547e) {
                    try {
                        for (String str : map.keySet()) {
                            f39547e.put(str, map.get(str));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C8173d.m43262a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43128a(JSONObject jSONObject) {
        try {
            m43129a(jSONObject, "15027", C8159a.m43111a(f39544b));
            m43129a(jSONObject, "15003", C4133a.m17961a(f39544b));
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43129a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            jSONObject.put(str, str2);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43130a(JSONObject jSONObject, StringBuilder sb2) {
        try {
            m43129a(jSONObject, "15200", "C");
            m43129a(jSONObject, "01001", C8170a.m43253a(f39544b));
            m43129a(jSONObject, "15017", (String) C8173d.m43268c(f39544b).first);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43131a(boolean z10) {
        if (C8164e.m43150e().m43217v()) {
            return;
        }
        if (C8164e.m43150e().m43218w()) {
            m43137b(z10);
            return;
        }
        long jM43194h = C8164e.m43150e().m43194h();
        if (System.currentTimeMillis() - jM43194h < C8164e.m43150e().m43198i()) {
            m43137b(z10);
        } else {
            m43142f();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8161d m43120a() {
        if (f39543a == null) {
            synchronized (C8161d.class) {
                try {
                    if (f39543a == null) {
                        f39543a = new C8161d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39543a;
    }

    /* JADX INFO: renamed from: b */
    public void m43134b() {
        try {
            m43144h();
            this.f39549g.set(false);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m43135b(JSONObject jSONObject) {
        try {
            jSONObject.put("12006", C4139a.m17994c(f39544b, "screen_brightness"));
        } catch (Throwable unused) {
            try {
                jSONObject.put("12006", -1);
            } catch (Throwable th2) {
                try {
                    C8173d.m43262a(th2);
                } catch (Throwable th3) {
                    C8173d.m43262a(th3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m43133b(String str) {
        return C8178c.m43295a(f39544b).m43305d(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m43137b(boolean z10) {
        if (z10) {
            HandlerThreadC8171b.m43255b().postDelayed(new b(this), 65000L);
        } else {
            C8168h.m43232a().m43234a(f39544b);
        }
    }
}

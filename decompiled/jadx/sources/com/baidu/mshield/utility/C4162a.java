package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.MyProvider;
import com.baidu.mshield.core.C4148a;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4140b;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p095rp.C4152a;
import com.baidu.mshield.p095rp.Report;
import com.baidu.mshield.p095rp.p096b.C4153a;
import com.baidu.mshield.p095rp.p098d.C4155a;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8158a;
import com.jieli.component.utils.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.utility.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4162a {

    /* JADX INFO: renamed from: a */
    public static String f20743a = null;

    /* JADX INFO: renamed from: b */
    public static String f20744b = null;

    /* JADX INFO: renamed from: c */
    public static String f20745c = "";

    /* JADX INFO: renamed from: d */
    public static String f20746d = "";

    /* JADX INFO: renamed from: e */
    public static int f20747e = -1;

    /* JADX INFO: renamed from: a */
    public static JSONObject m18179a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        long jOptLong;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strOptString2;
        Context context2;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2 = jSONObject.getJSONObject("Common_section");
        } catch (Throwable th2) {
            m18186a(th2);
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            String strOptString3 = jSONObject2.optString("10");
            jOptLong = jSONObject2.optLong("0");
            String strOptString4 = jSONObject2.optString("1");
            String strOptString5 = jSONObject2.optString("3");
            strOptString2 = jSONObject2.optString(ResultKt.QUERY_DEVICE_TYPE);
            str3 = strOptString5;
            str2 = strOptString4;
            str = strOptString3;
            strOptString = jSONObject2.optString("9");
        } else {
            jOptLong = jCurrentTimeMillis;
            strOptString = "";
            str = strOptString;
            str2 = str;
            str3 = str2;
            strOptString2 = str3;
        }
        try {
            String string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            try {
                str5 = string;
                str4 = "";
                context2 = context;
                try {
                    str6 = C4141c.m17999a(context2, context.getPackageName(), 0).versionName;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        m18186a(th);
                        str6 = str4;
                    } catch (Throwable th4) {
                        m18186a(th4);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                str5 = string;
                str4 = "";
                context2 = context;
            }
        } catch (Throwable th6) {
            th = th6;
            context2 = context;
            str4 = "";
            str5 = str4;
        }
        jSONObject3.put("1", str5);
        jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C4148a.m18025a("p"));
        jSONObject3.put("3", str6);
        jSONObject3.put("4", C4164c.m18212b(context2));
        jSONObject3.put("5", str);
        jSONObject3.put("6", jOptLong);
        jSONObject3.put("7", str2);
        jSONObject3.put(ResultKt.QUERY_DEVICE_TYPE, str3);
        jSONObject3.put("9", strOptString2);
        jSONObject3.put("10", strOptString);
        C4159a c4159aM18089a = C4159a.m18089a(context2);
        jSONObject3.put("11", c4159aM18089a.m18155o());
        jSONObject3.put("12", c4159aM18089a.m18162t());
        jSONObject3.put("13", 0);
        jSONObject3.put("14", C4148a.m18025a("ws"));
        jSONObject3.put("20", C4164c.m18220j(context2));
        jSONObject3.put("21", C4164c.m18214d(context2));
        jSONObject3.put("22", C4164c.m18218h(context2));
        String strM18160r = c4159aM18089a.m18160r();
        if (TextUtils.isEmpty(strM18160r)) {
            try {
                strM18160r = C8158a.m43104c(context2);
                if (TextUtils.isEmpty(strM18160r)) {
                    strM18160r = str4;
                }
                c4159aM18089a.m18142j(strM18160r);
            } catch (Throwable unused) {
            }
        }
        jSONObject3.put("23", strM18160r);
        jSONObject3.put("25", C4152a.m18046b(context2));
        jSONObject3.put("26", C4152a.m18045a(context2));
        jSONObject3.put("27", C4152a.m18047c(context2));
        jSONObject3.put("28", EngineImpl.getInstance(context2).getNui());
        jSONObject3.put("30", str4);
        Object obj = jSONObject.get("Module_section");
        if (obj instanceof JSONArray) {
            jSONObject3.put("module_section", obj);
        } else {
            jSONObject3.put("module_section", new JSONArray().put(obj));
        }
        return jSONObject3;
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m18187b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strM43093a = C8158a.m43093a(context);
            if (strM43093a == null) {
                strM43093a = "";
            }
            jSONObject.put("0", strM43093a);
            String strM43101b = C8158a.m43101b(context);
            if (strM43101b == null) {
                strM43101b = "";
            }
            jSONObject.put("1", strM43101b);
            String strM43107e = C8158a.m43107e(context);
            if (strM43107e == null) {
                strM43107e = "";
            }
            jSONObject.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, strM43107e);
            String str = Build.HOST;
            if (str == null) {
                str = "";
            }
            jSONObject.put("3", str);
            String strM18206a = C4164c.m18206a();
            if (strM18206a == null) {
                strM18206a = "";
            }
            jSONObject.put("4", strM18206a);
            String strM43110h = C8158a.m43110h(context);
            if (strM43110h == null) {
                strM43110h = "";
            }
            jSONObject.put("5", strM43110h);
            String str2 = Build.VERSION.CODENAME;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("6", str2);
            String str3 = Build.VERSION.INCREMENTAL;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("7", str3);
            jSONObject.put(ResultKt.QUERY_DEVICE_TYPE, C4164c.m18212b(context));
            String strM43109g = C8158a.m43109g(context);
            if (strM43109g == null) {
                strM43109g = "";
            }
            jSONObject.put("9", strM43109g);
            String strM18025a = C4148a.m18025a("mod");
            if (strM18025a == null) {
                strM18025a = "";
            }
            jSONObject.put("10", strM18025a);
            jSONObject.put("11", C4164c.m18217g(context));
            String strM18025a2 = C4148a.m18025a("arv");
            jSONObject.put("12", strM18025a2 != null ? strM18025a2 : "");
            jSONObject.put("13", C4164c.m18218h(context));
            jSONObject.put("20", C4148a.m18025a("arl"));
            return jSONObject;
        } catch (Throwable th2) {
            m18186a(th2);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String[] m18189c(Context context) {
        if (!TextUtils.isEmpty(f20743a) && !TextUtils.isEmpty(f20744b)) {
            return new String[]{f20743a, f20744b};
        }
        String strM18100K = C4159a.m18089a(context).m18100K();
        if (TextUtils.isEmpty(strM18100K)) {
            return new String[0];
        }
        String[] strArrSplit = strM18100K.split("-");
        if (strArrSplit == null || strArrSplit.length != 2) {
            return new String[2];
        }
        f20743a = strArrSplit[0];
        f20744b = strArrSplit[1];
        return strArrSplit;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: d */
    public static int m18190d(Context context) {
        NetworkInfo networkInfoM17998a;
        try {
            networkInfoM17998a = C4140b.m17998a(context);
        } catch (Throwable th2) {
            m18186a(th2);
            networkInfoM17998a = null;
        }
        if (networkInfoM17998a == null) {
            return 0;
        }
        if (1 == networkInfoM17998a.getType()) {
            return 2;
        }
        networkInfoM17998a.getType();
        return 1;
    }

    /* JADX INFO: renamed from: e */
    public static String m18191e(Context context) {
        try {
            if (TextUtils.isEmpty(f20746d) && f20747e != 1) {
                try {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(context.getPackageName() + ".mshield.ac.provider", 0);
                    if (providerInfoResolveContentProvider != null && !providerInfoResolveContentProvider.multiprocess) {
                        f20746d = providerInfoResolveContentProvider.processName;
                    }
                } catch (Throwable th2) {
                    m18186a(th2);
                }
                f20747e = 1;
                return f20746d;
            }
            return f20746d;
        } catch (Throwable th3) {
            m18186a(th3);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m18192f(Context context) {
        try {
            StringBuilder sb2 = new StringBuilder("host=");
            String str = C4167f.f20755a;
            sb2.append(str);
            C4134a.m17967b(sb2.toString());
            return new String(C4124F.getInstance().mo17926ad(Base64.decode(str, 0), C4142a.m18001a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m18193g(Context context) {
        C4159a c4159aM18089a = C4159a.m18089a(context);
        if (System.currentTimeMillis() - c4159aM18089a.m18110b() <= 86400000) {
            c4159aM18089a.m18104a(c4159aM18089a.m18146l() + 1);
            return;
        }
        HashMap map = new HashMap();
        map.put("0", Integer.valueOf(c4159aM18089a.m18146l() + 1));
        c4159aM18089a.m18104a(0);
        c4159aM18089a.m18143k();
        m18183a(context, "1067119", map);
    }

    /* JADX INFO: renamed from: h */
    public static int m18194h(Context context) {
        int iM18171a;
        try {
            if (MyProvider.m17920a() || TextUtils.isEmpty(m18191e(context)) || (iM18171a = m18171a(context)) == 1) {
                return 1;
            }
            if (iM18171a == 2) {
                return 0;
            }
            return MyProvider.m17920a() ? 1 : 0;
        } catch (Throwable th2) {
            m18186a(th2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String[] m18195i(Context context) {
        String str = f20743a;
        String str2 = f20744b;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C4134a.m17967b("get key key select by in memory!");
            return new String[]{str, str2};
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strM18100K = C4159a.m18089a(context).m18100K();
            if (!TextUtils.isEmpty(strM18100K)) {
                String[] strArrSplit = strM18100K.split("-");
                if (strArrSplit.length == 2) {
                    C4134a.m17967b("get key key select by  from Info");
                    return strArrSplit;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strM18103a = C4159a.m18089a(context).m18103a();
            if (!TextUtils.isEmpty(strM18103a)) {
                String[] strArrSplit2 = strM18103a.split("-");
                if (strArrSplit2.length == 2) {
                    C4134a.m17967b("get key key select by  in mark");
                    return strArrSplit2;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C4134a.m17967b("get key key select by by default");
            str = "985050001";
            str2 = "83162820e470e3b72501f0683504560e";
        }
        return new String[]{str, str2};
    }

    /* JADX INFO: renamed from: b */
    public static void m18188b(Context context, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("Common_section");
            long jOptLong = jSONObjectOptJSONObject.optLong("0");
            String strOptString = jSONObjectOptJSONObject.optString("10");
            int iOptInt = jSONObjectOptJSONObject.optInt("5");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("6");
            int iOptInt3 = jSONObjectOptJSONObject.optInt("7");
            int iOptInt4 = jSONObjectOptJSONObject.optInt("11");
            String strOptString2 = jSONObjectOptJSONObject.optString("12", "");
            if (iOptInt2 == 0) {
                iOptInt2 = 1;
            }
            C4155a c4155a = new C4155a();
            c4155a.f20702d = str;
            c4155a.f20700b = strOptString;
            c4155a.f20705g = iOptInt;
            c4155a.f20701c = 3;
            c4155a.f20703e = jOptLong;
            c4155a.f20704f = iOptInt2;
            c4155a.f20706h = iOptInt3;
            c4155a.f20707i = iOptInt4;
            c4155a.f20708j = strOptString2;
            C4163b.m18196a(context).m18199a(c4155a);
        } catch (Throwable th2) {
            m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18185a(String str, String str2) {
        f20743a = str;
        f20744b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static void m18183a(Context context, String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "");
            jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "");
            String[] strArrM18195i = m18195i(context);
            jSONObject2.put("3", (strArrM18195i == null || strArrM18195i.length != 2 || TextUtils.isEmpty(strArrM18195i[0]) || TextUtils.isEmpty(strArrM18195i[1])) ? "985050001" : strArrM18195i[0]);
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, "mshield");
            jSONObject2.put("9", "4.2.6");
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            if (map != null && map.size() > 0) {
                jSONObject.put("Module_section", new JSONObject(map));
            } else {
                jSONObject.put("Module_section", new JSONObject());
            }
            Report report = Report.getInstance(context);
            String string = jSONObject.toString();
            C4134a.m17967b("sendEventUDC:" + string);
            report.m18042s(string);
        } catch (Throwable th2) {
            m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18184a(Context context, byte[] bArr) {
        try {
            String[] strArrM18195i = m18195i(context);
            if (strArrM18195i.length == 2) {
                if (TextUtils.isEmpty(strArrM18195i[0]) || TextUtils.isEmpty(strArrM18195i[1]) || !"200080".equals(strArrM18195i[0]) || !context.getPackageName().equals(Constants.PACKAGE_NAME_MAP_BAIDU) || bArr == null) {
                    return;
                }
                for (int i10 = 0; i10 < bArr.length; i10++) {
                    bArr[i10] = (byte) (bArr[i10] ^ 246);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m18177a(Context context, C4153a c4153a, String str, boolean z10) {
        return m18178a(context, c4153a.f20690a, c4153a.f20692c, z10 ? c4153a.f20693d : c4153a.f20694e, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m18182a(Context context, String str, String str2, String str3, String str4, String str5) {
        C4163b.m18196a(context).m18201a(false);
        C4163b.m18196a(context).m18205e();
        C4153a c4153a = new C4153a();
        c4153a.f20690a = str;
        c4153a.f20691b = str2;
        c4153a.f20692c = str3;
        c4153a.f20693d = str4;
        c4153a.f20694e = str5;
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            return;
        }
        C4159a c4159aM18089a = C4159a.m18089a(context);
        List<C4153a> listM18158p = c4159aM18089a.m18158p();
        if (listM18158p == null || !listM18158p.contains(c4153a)) {
            c4159aM18089a.m18106a(c4153a);
            if (!c4159aM18089a.m18127e(c4153a.f20694e)) {
                C4163b.m18196a(context).m18198a(c4153a);
            }
            C4163b.m18196a(context).m18202b();
            C4163b.m18196a(context).m18204d();
            return;
        }
        c4159aM18089a.m18109a(listM18158p, c4153a);
        C4163b.m18196a(context).m18202b();
    }

    /* JADX INFO: renamed from: a */
    public static void m18181a(Context context, String str) {
        String strValueOf = "";
        C4159a c4159aM18089a = C4159a.m18089a(context);
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("0");
                if (jSONObjectOptJSONObject != null) {
                    String strValueOf2 = "";
                    while (jSONObjectOptJSONObject.keys().hasNext()) {
                        strValueOf2 = String.valueOf(jSONObjectOptJSONObject.keys().next());
                        if (!TextUtils.isEmpty(strValueOf2)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        c4159aM18089a.m18107a(strValueOf2, jSONObjectOptJSONObject.optString(strValueOf2));
                    }
                }
            } catch (Throwable th2) {
                m18186a(th2);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("1");
                if (jSONObjectOptJSONObject2 != null) {
                    while (jSONObjectOptJSONObject2.keys().hasNext()) {
                        strValueOf = String.valueOf(jSONObjectOptJSONObject2.keys().next());
                        if (!TextUtils.isEmpty(strValueOf)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf)) {
                        c4159aM18089a.m18114b(strValueOf, jSONObjectOptJSONObject2.optString(strValueOf));
                    }
                }
            } catch (Throwable th3) {
                m18186a(th3);
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                if (jSONArrayOptJSONArray != null) {
                    C4134a.m17967b("setAliveData rp= " + jSONArrayOptJSONArray.toString());
                    c4159aM18089a.m18130f(jSONArrayOptJSONArray.toString());
                }
            } catch (Throwable th4) {
                m18186a(th4);
            }
        } catch (Throwable th5) {
            m18186a(th5);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18172a() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m18178a(Context context, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "0");
            String[] strArrM18195i = m18195i(context);
            if (strArrM18195i.length == 2) {
                jSONObject2.put("3", strArrM18195i[0]);
            } else {
                jSONObject2.put("3", "985050001");
            }
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, str);
            jSONObject2.put("9", str2);
            jSONObject2.put("10", str3);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str4)) {
                try {
                    jSONObject3 = new JSONObject(str4);
                } catch (Throwable th2) {
                    m18186a(th2);
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
        } catch (Throwable th3) {
            m18186a(th3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m18180a(Context context, long j10) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            new Intent("com.b.r.p").setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, new Intent("com.b.r.p"), 201326592);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                m18186a(th2);
            }
            try {
                alarmManager.set(0, System.currentTimeMillis() + j10, broadcast);
            } catch (Throwable th3) {
                m18186a(th3);
            }
        } catch (Throwable th4) {
            m18186a(th4);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18176a(byte[] bArr) {
        String str = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            str = str + hexString.toUpperCase();
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m18186a(Throwable th2) {
        C4134a.m17966a(th2);
    }

    /* JADX INFO: renamed from: a */
    public static int m18171a(Context context) {
        try {
            String strM18191e = m18191e(context);
            if (TextUtils.isEmpty(f20745c)) {
                f20745c = m18173a(Process.myPid());
            }
            if (TextUtils.isEmpty(f20745c)) {
                return 0;
            }
            if (TextUtils.isEmpty(strM18191e)) {
                return context.getPackageName().equals(f20745c) ? 3 : 4;
            }
            return strM18191e.equals(f20745c) ? 1 : 2;
        } catch (Throwable th2) {
            m18186a(th2);
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: a */
    public static String m18173a(int i10) {
        ?? r10;
        String processName;
        ?? M18175a = 0;
        M18175a = 0;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                try {
                    if (!TextUtils.isEmpty(processName)) {
                        C4134a.m17967b("getProcessName return by P+:" + processName);
                        return processName.trim();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    M18175a = processName;
                    m18186a(th);
                    r10 = M18175a;
                }
            } else {
                processName = null;
            }
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                M18175a = objInvoke instanceof String;
                if (M18175a != 0) {
                    processName = (String) objInvoke;
                }
                if (!TextUtils.isEmpty(processName)) {
                    C4134a.m17967b("getProcessName return by reflect:" + processName);
                    return processName.trim();
                }
            } catch (Throwable th3) {
                m18186a(th3);
            }
            M18175a = m18175a(String.format("/proc/%d/cmdline", Integer.valueOf(i10)));
            boolean zIsEmpty = TextUtils.isEmpty(M18175a);
            r10 = M18175a;
            if (!zIsEmpty) {
                C4134a.m17967b("getProcessName return by cmdline:" + M18175a);
                return M18175a.trim();
            }
        } catch (Throwable th4) {
            th = th4;
            m18186a(th);
            r10 = M18175a;
        }
        return r10;
    }

    /* JADX INFO: renamed from: a */
    public static String m18175a(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                String strM18174a = m18174a(fileInputStream);
                try {
                    fileInputStream.close();
                    return strM18174a;
                } catch (Throwable th2) {
                    m18186a(th2);
                    return strM18174a;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    m18186a(th);
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            m18186a(th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18174a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append('\n');
                }
                sb2.append(line);
            } else {
                return sb2.toString();
            }
        }
    }
}

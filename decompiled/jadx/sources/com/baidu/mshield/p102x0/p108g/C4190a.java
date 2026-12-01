package com.baidu.mshield.p102x0.p108g;

import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p109h.C4191a;
import com.baidu.mshield.p102x0.p109h.C4192b;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8158a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.g.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4190a {

    /* JADX INFO: renamed from: a */
    public static int f20812a = -1;

    /* JADX INFO: renamed from: b */
    public static int f20813b = -1;

    /* JADX INFO: renamed from: c */
    public static String f20814c = "";

    /* JADX INFO: renamed from: d */
    public static long f20815d = -1;

    /* JADX INFO: renamed from: e */
    public static long f20816e;

    /* JADX INFO: renamed from: f */
    public static Map<Integer, Boolean> f20817f = new HashMap(100);

    /* JADX INFO: renamed from: a */
    public static String m18332a(Context context, String str, int i10, String str2) {
        synchronized (C4190a.class) {
            try {
                C4134a.m17967b("accountId: " + str + " eventId: " + i10);
                C4198a c4198a = new C4198a(context);
                ArrayList arrayList = new ArrayList();
                try {
                    String strM18257a = C4179d.m18257a(context, c4198a, "plc104", "7");
                    if (!TextUtils.isEmpty(strM18257a)) {
                        JSONArray jSONArray = new JSONArray(strM18257a);
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            arrayList.add(jSONArray.getString(i11));
                        }
                    }
                } catch (Throwable th2) {
                    C4179d.m18270a(th2);
                }
                if (f20815d == -1) {
                    f20815d = c4198a.m18403f();
                }
                if (f20816e == 0) {
                    f20816e = c4198a.m18411i();
                }
                if (!arrayList.contains(String.valueOf(i10))) {
                    return "";
                }
                if (f20817f.get(Integer.valueOf(i10)) == null && f20817f.size() <= 100) {
                    f20817f.put(Integer.valueOf(i10), Boolean.TRUE);
                } else if (System.currentTimeMillis() - f20816e < f20815d * 1000) {
                    return "";
                }
                new C4191a().m18346a(context, 2, 0, 0L);
                EngineImpl.getInstance(context).bdsd(4, false);
                c4198a.m18388b(System.currentTimeMillis());
                f20816e = System.currentTimeMillis();
                return "";
            } catch (Throwable th3) {
                C4179d.m18270a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18335b(Context context, JSONObject jSONObject) {
        try {
            boolean zM18272a = C4179d.m18272a(context, "plc16", true);
            C4134a.m17967b("getSafetyFactor status key : KEY_POLICY_APP_DEBUG  status : " + zM18272a);
            if (!zM18272a) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) C8158a.m43092a(18, C4179d.m18291h(context), (Object) null, (Object) null);
            C4134a.m17967b("jni debug result=" + str + ", time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            StringBuilder sb2 = new StringBuilder("Debug.isDebuggerConnected()=");
            sb2.append(Debug.isDebuggerConnected());
            C4134a.m17967b(sb2.toString());
            if (!TextUtils.isEmpty(str)) {
                str.startsWith("1");
            }
            String strM18016a = TextUtils.isEmpty(str) ? " " : C4146e.m18016a(str);
            C4198a c4198a = new C4198a(context);
            String strM18386b = c4198a.m18386b("n_l_c_n_k_i_d");
            c4198a.m18383a("n_l_c_n_k_i_d", strM18016a);
            C4134a.m17967b("report debug : 2 compare: " + strM18386b + " : " + strM18016a + ":-" + str);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, str);
            return (strM18016a == null || strM18016a.equalsIgnoreCase(strM18386b)) ? false : true;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m18336c(Context context, JSONObject jSONObject) {
        try {
            boolean zM18272a = C4179d.m18272a(context, "plc20", true);
            C4134a.m17967b("getSafetyFactor status key : KEY_POLICY_USB_DEBUG  status : " + zM18272a);
            if (zM18272a) {
                f20813b = C4179d.m18298o(context) ? 1 : 0;
                C4198a c4198a = new C4198a(context);
                String strM18386b = c4198a.m18386b("n_l_c_n_k_d_m");
                String strValueOf = String.valueOf(f20813b);
                c4198a.m18383a("n_l_c_n_k_d_m", strValueOf);
                C4134a.m17967b("report debug : 7 compare: " + strM18386b + " : " + strValueOf);
                jSONObject.put("7", strValueOf);
                StringBuilder sb2 = new StringBuilder("getSafetyFactor isDebugMode finish Time:");
                sb2.append(f20813b);
                C4134a.m17967b(sb2.toString());
                if (!strValueOf.equalsIgnoreCase(strM18386b)) {
                    return true;
                }
            } else {
                f20813b = -1;
            }
            return false;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18337d(Context context, JSONObject jSONObject) {
        try {
            if (C4179d.m18272a(context, "plc36", true)) {
                jSONObject.put("30", String.valueOf(C4192b.m18354e(context)));
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m18338e(Context context, JSONObject jSONObject) {
        try {
            int i10 = 1;
            if (!C4179d.m18272a(context, "plc03", true)) {
                f20812a = -1;
                return;
            }
            C4134a.m17967b("injectStatus is true");
            C4198a c4198a = new C4198a(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) C8158a.m43092a(19, context.getPackageName(), C4179d.m18291h(context), Integer.valueOf(c4198a.m18407g()));
            C4134a.m17967b("jni inject result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(str)) {
                if (!str.startsWith("1")) {
                    i10 = str.startsWith("-1") ? -1 : 0;
                }
                f20812a = i10;
                C4134a.m17967b("injectRet is not empty, isjnject: " + f20812a);
            }
            jSONObject.put("1", TextUtils.isEmpty(str) ? "" : str);
            C4134a.m17967b("getSafetyFactor isInject finish Time: " + str);
        } catch (Throwable th2) {
            C4134a.m17967b("load jni lib fail: " + th2);
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m18339f(Context context, JSONObject jSONObject) {
        String strM18351b;
        try {
            if (C4179d.m18272a(context, "plc84", true)) {
                try {
                    strM18351b = C4192b.m18351b(context);
                } catch (Throwable th2) {
                    C4179d.m18270a(th2);
                    strM18351b = "";
                }
                jSONObject.put("71", strM18351b);
            }
        } catch (Throwable th3) {
            C4179d.m18270a(th3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m18340g(Context context, JSONObject jSONObject) {
        try {
            if (C4179d.m18272a(context, "plc71", false)) {
                jSONObject.put("59", m18333a(C4192b.m18353d(context)));
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m18341h(Context context, JSONObject jSONObject) {
        try {
            boolean zM18272a = C4179d.m18272a(context, "plc18", true);
            C4134a.m17967b("getSafetyFactor status key : KEY_POLICY_PROXY  status : " + zM18272a);
            if (zM18272a) {
                f20814c = C4179d.m18255a();
                C4198a c4198a = new C4198a(context);
                String strM18386b = c4198a.m18386b("n_l_c_n_k_p_p");
                String strM18016a = TextUtils.isEmpty(f20814c) ? " " : C4146e.m18016a(f20814c);
                c4198a.m18383a("n_l_c_n_k_p_p", strM18016a);
                C4134a.m17967b("report debug : 10 compare: " + strM18386b + " : " + strM18016a);
                jSONObject.put("10", f20814c);
                if (strM18016a != null && !strM18016a.equalsIgnoreCase(strM18386b)) {
                    return true;
                }
            } else {
                f20814c = "";
            }
            C4134a.m17967b("getSafetyFactor proxyIp finish Time:" + f20814c);
            return false;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m18342i(Context context, JSONObject jSONObject) {
        String[] strArr;
        try {
            boolean zM18272a = C4179d.m18272a(context, "plc15", true);
            C4134a.m17967b("getSafetyFactor status key : KEY_POLICY_SAFE_SCAN_COMMON status : " + zM18272a);
            if (zM18272a) {
                JSONObject jSONObjectM18290g = C4179d.m18290g(context);
                C4198a c4198a = new C4198a(context);
                String strM18386b = c4198a.m18386b("n_l_c_n_k_i_r");
                StringBuilder sb2 = new StringBuilder();
                int i10 = 0;
                while (true) {
                    strArr = C4179d.f20784b;
                    if (i10 >= strArr.length) {
                        break;
                    }
                    sb2.append(jSONObjectM18290g.opt(Integer.toString(i10)));
                    i10++;
                }
                sb2.append(jSONObjectM18290g.opt(Integer.toString(strArr.length)));
                sb2.toString().contains("1");
                String strM18016a = C4146e.m18016a(sb2.toString());
                c4198a.m18383a("n_l_c_n_k_i_r", strM18016a);
                C4134a.m17967b("report debug : 12 compare: " + strM18386b + " : " + strM18016a);
                jSONObject.put("12", jSONObjectM18290g);
                if (strM18016a != null && !strM18016a.equalsIgnoreCase(strM18386b)) {
                    return true;
                }
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static void m18343j(Context context, JSONObject jSONObject) {
        try {
            boolean zM18272a = C4179d.m18272a(context, "plc83", true);
            C4134a.m17967b("new roo=" + zM18272a);
            if (zM18272a) {
                jSONObject.put("69", "");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = (String) C8158a.m43092a(20, (Object) null, (Object) null, (Object) null);
                C4134a.m17967b("jni root result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                jSONObject.put("69", str);
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18334a(Context context, JSONObject jSONObject) {
        m18338e(context, jSONObject);
        m18335b(context, jSONObject);
        m18336c(context, jSONObject);
        m18342i(context, jSONObject);
        m18337d(context, jSONObject);
        m18339f(context, jSONObject);
        m18340g(context, jSONObject);
        m18341h(context, jSONObject);
        m18343j(context, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static String m18333a(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next());
                stringBuffer.append(";");
            }
            return stringBuffer.substring(0, stringBuffer.length() - 1);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }
}

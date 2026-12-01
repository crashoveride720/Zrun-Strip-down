package com.baidu.mshield.p114x6.p119f;

import android.content.Context;
import android.nfc.NfcManager;
import android.text.TextUtils;
import android.util.Base64;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.C4122MH;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p115b.C4203a;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p115b.C4205c;
import com.baidu.mshield.p114x6.p116c.C4206a;
import com.baidu.mshield.p114x6.p118e.C4217h;
import com.baidu.mshield.utility.C4164c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4223f {
    /* JADX INFO: renamed from: a */
    public static JSONObject m18634a(Context context, JSONObject jSONObject, String str, String str2, boolean z10) {
        String str3;
        String string;
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            str3 = C4141c.m17999a(context, context.getPackageName(), 0).versionName;
            try {
                string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            } catch (Throwable th2) {
                th = th2;
                try {
                    m18642b(th);
                    string = "";
                } catch (Throwable th3) {
                    m18642b(th3);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            str3 = "";
        }
        jSONObject2.put("1", string);
        jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject2.put("3", str3);
        jSONObject2.put("4", C4164c.m18212b(context));
        jSONObject2.put("5", str);
        jSONObject2.put("6", jCurrentTimeMillis);
        jSONObject2.put("7", "");
        jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, m18629a());
        String str4 = EngineImpl.sLoadVersion;
        if (TextUtils.isEmpty(str4)) {
            jSONObject2.put("9", str2);
            jSONObject2.put("10", "0");
        } else {
            String[] strArrSplit = str4.split(WatchConstant.FAT_FS_ROOT);
            if (strArrSplit.length == 2) {
                jSONObject2.put("9", strArrSplit[0]);
                jSONObject2.put("10", strArrSplit[1]);
            } else if (strArrSplit.length == 1) {
                jSONObject2.put("9", str2);
                jSONObject2.put("10", strArrSplit[0]);
            } else {
                jSONObject2.put("9", str2);
                jSONObject2.put("10", "0");
            }
        }
        jSONObject2.put("11", "");
        jSONObject2.put("12", "");
        jSONObject2.put("13", 1);
        jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        if (jSONObject != null) {
            jSONObject.put("989", m18649e(context));
            jSONObject2.put("module_section", new JSONArray().put(jSONObject));
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: b */
    public static String m18641b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(C4142a.m18003b(str.getBytes(), C4142a.m18000a()), 0);
        } catch (Throwable th2) {
            m18642b(th2);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005c A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x0009, B:8:0x0012, B:11:0x0019, B:41:0x0061, B:14:0x0022, B:33:0x0052, B:34:0x0054, B:35:0x0056, B:36:0x0058, B:37:0x005a, B:38:0x005c, B:39:0x005e, B:40:0x0060, B:42:0x0064), top: B:48:0x0009 }] */
    /* JADX INFO: renamed from: c */
    public static int m18643c(String str) {
        int numericValue = -1;
        if (str == null || str == "") {
            C4134a.m17965a("illegalArithmetic expr is empty : " + str);
            return -1;
        }
        try {
            char[] charArray = str.trim().toCharArray();
            int i10 = 0;
            while (i10 < charArray.length - 1) {
                if (i10 == 0) {
                    numericValue = Character.getNumericValue(charArray[i10]);
                } else {
                    char c10 = charArray[i10];
                    i10++;
                    int numericValue2 = Character.getNumericValue(charArray[i10]);
                    if (c10 == '%') {
                        numericValue %= numericValue2;
                    } else if (c10 == '&') {
                        numericValue &= numericValue2;
                    } else if (c10 == '*') {
                        numericValue *= numericValue2;
                    } else if (c10 == '+') {
                        numericValue += numericValue2;
                    } else if (c10 == '-') {
                        numericValue -= numericValue2;
                    } else if (c10 == '/') {
                        numericValue /= numericValue2;
                    } else if (c10 == '^') {
                        numericValue ^= numericValue2;
                    } else if (c10 != 'x') {
                        numericValue = c10 != '|' ? numericValue2 : numericValue | numericValue2;
                    } else {
                        numericValue *= numericValue2;
                    }
                }
                i10++;
            }
            C4134a.m17965a("illegalArithmetic expr：" + str + "，res：" + numericValue);
            return numericValue;
        } catch (Throwable th2) {
            m18642b(th2);
            return numericValue;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m18647d(Context context) {
        try {
            return m18638a(context, false) ? new C4204b(context).m18484g() : C4229l.f20919e;
        } catch (Throwable th2) {
            m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m18649e(Context context) {
        try {
            return C4122MH.getVersion(context);
        } catch (Throwable th2) {
            m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m18650f(Context context) {
        try {
            return new String(C4225h.m18656a(Base64.decode(C4224g.f20911b, 0), C4142a.m18001a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m18651g(Context context) {
        String strM18533b = "";
        try {
            C4205c c4205c = new C4205c(context);
            strM18533b = c4205c.m18533b();
            if (TextUtils.isEmpty(strM18533b)) {
                C4134a.m17965a("cloud token is empty");
                strM18533b = c4205c.m18539e();
            }
            C4134a.m17965a("getUserHoldToken : " + strM18533b);
            return strM18533b;
        } catch (Throwable th2) {
            m18642b(th2);
            return strM18533b;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m18652h(Context context) {
        try {
            C4219b.m18615c(context);
            C4204b c4204b = new C4204b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM18508o = ((long) c4204b.m18508o()) * 60000;
            long jM18446K = c4204b.m18446K();
            if (!c4204b.m18507n() || jCurrentTimeMillis - jM18446K > jM18508o) {
                C4217h.m18597a(context).m18599a(3);
            }
            if (!c4204b.m18483f()) {
                m18654j(context);
                c4204b.m18475d(true);
            }
            C4217h.m18597a(context).m18601a(1, false);
            if (c4204b.m18460a()) {
                return;
            }
            C4217h.m18597a(context).m18598a();
        } catch (Throwable th2) {
            m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m18653i(Context context) {
        try {
            String strM18668a = C4229l.m18668a(context);
            C4204b c4204b = new C4204b(context);
            if (TextUtils.isEmpty(strM18668a)) {
                c4204b.m18457a(System.currentTimeMillis(), false);
                return;
            }
            JSONObject jSONObject = new JSONObject(strM18668a);
            try {
                String strOptString = jSONObject.optString("sig");
                if (TextUtils.isEmpty(strOptString)) {
                    C4134a.m17965a("sig sdata is empty ");
                } else {
                    String strM18016a = C4146e.m18016a(strOptString);
                    C4229l.f20917c = strM18016a;
                    c4204b.m18490h(strM18016a);
                    String str = new String(AbstractC4128c.m17944b(Base64.decode(strOptString.getBytes(), 0)), DataUtil.UTF8);
                    C4134a.m17965a("requestSigPolicy ungzSig : ".concat(str));
                    C4229l.f20915a = str;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sgs");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("3", "");
                    C4229l.f20916b = strOptString2;
                    C4134a.m17965a("requestSgsPolicy : " + strOptString2);
                }
            } catch (Throwable th2) {
                m18642b(th2);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("drf");
                if (jSONObjectOptJSONObject2 != null) {
                    C4229l.f20918d = jSONObjectOptJSONObject2.toString();
                    C4134a.m17965a("requestSigPolicy ungzDrf : ".concat(new String(AbstractC4128c.m17944b(Base64.decode(jSONObjectOptJSONObject2.optString("1").getBytes(), 0)), DataUtil.UTF8)));
                    c4204b.m18486g(jSONObjectOptJSONObject2.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON));
                } else {
                    C4229l.f20918d = "";
                }
            } catch (Throwable th3) {
                m18642b(th3);
            }
            c4204b.m18457a(System.currentTimeMillis(), true);
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject3 == null) {
                    C4229l.f20919e = "";
                    return;
                }
                if (m18638a(context, false)) {
                    c4204b.m18523v(jSONObjectOptJSONObject3.toString());
                    C4229l.f20919e = "";
                } else {
                    C4229l.f20919e = jSONObjectOptJSONObject3.toString();
                    c4204b.m18510p();
                }
                C4134a.m17965a("requestSigPolicy ungzRmf : ".concat(new String(AbstractC4128c.m17944b(Base64.decode(jSONObjectOptJSONObject3.optString("1").getBytes(), 0)), DataUtil.UTF8)));
            } catch (Throwable th4) {
                m18642b(th4);
            }
        } catch (Throwable th5) {
            m18642b(th5);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m18654j(Context context) {
        try {
            String strM18542a = C4206a.m18542a(context);
            String strM18548b = C4206a.m18548b(context);
            C4204b c4204b = new C4204b(context);
            if (!TextUtils.isEmpty(strM18542a)) {
                c4204b.m18509o(C4146e.m18016a(strM18542a));
            }
            if (TextUtils.isEmpty(strM18548b)) {
                return;
            }
            c4204b.m18506n(C4146e.m18016a(strM18548b));
        } catch (Throwable th2) {
            m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m18648e() {
        return C4229l.f20916b;
    }

    /* JADX INFO: renamed from: d */
    public static String m18646d() {
        return C4229l.f20917c;
    }

    /* JADX INFO: renamed from: b */
    public static void m18642b(Throwable th2) {
        C4134a.m17966a(th2);
    }

    /* JADX INFO: renamed from: b */
    public static String m18640b(Context context) {
        if (!TextUtils.isEmpty(C4229l.f20918d)) {
            return C4229l.f20918d;
        }
        m18653i(context);
        return C4229l.f20918d;
    }

    /* JADX INFO: renamed from: b */
    public static String m18639b() {
        String str = EngineImpl.sSecKey;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: c */
    public static String m18644c() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th2) {
            m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m18645c(Context context) {
        try {
            if (!TextUtils.isEmpty(C4229l.f20915a)) {
                return C4229l.f20915a;
            }
            m18653i(context);
            return C4229l.f20915a;
        } catch (Throwable th2) {
            m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18629a() {
        String str = EngineImpl.sAppkey;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m18635a(Context context, JSONObject jSONObject, String str, boolean z10) {
        return m18634a(context, jSONObject, str, "mshield_x6", z10);
    }

    /* JADX INFO: renamed from: a */
    public static String m18632a(String str, String str2, long j10) throws UnsupportedEncodingException {
        return C4146e.m18016a(str + j10 + str2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18637a(Context context, String str, boolean z10) {
        try {
            String strM18435a = new C4203a(context).m18435a(str);
            if (TextUtils.isEmpty(strM18435a)) {
                return z10;
            }
            return new JSONObject(strM18435a).optInt("1") == 1;
        } catch (Throwable th2) {
            m18642b(th2);
            return z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18633a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            try {
                if (cause instanceof UnknownHostException) {
                    return "";
                }
            } catch (Throwable th3) {
                m18642b(th3);
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        String string = stringWriter.toString();
        printWriter.close();
        return string.replaceAll("\t", ";").replaceAll("\n", ";");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18636a(Context context) {
        try {
            return ((NfcManager) context.getSystemService("nfc")).getDefaultAdapter() != null;
        } catch (Throwable th2) {
            m18642b(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18638a(Context context, boolean z10) {
        try {
            String strM18630a = m18630a(context, "plc104");
            if (!TextUtils.isEmpty(strM18630a)) {
                JSONObject jSONObject = new JSONObject(strM18630a).getJSONObject("5");
                if (jSONObject.has("34")) {
                    return jSONObject.optInt("34") == 1;
                }
            }
            return z10;
        } catch (Throwable th2) {
            m18642b(th2);
            return z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18630a(Context context, String str) {
        try {
            return new C4203a(context).m18435a(str);
        } catch (Throwable th2) {
            m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18631a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(C4142a.m18002a(Base64.decode(str, 0), C4142a.m18000a()));
        } catch (Throwable th2) {
            m18642b(th2);
            return "";
        }
    }
}

package com.baidu.mshield.p114x6.p119f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p089a.C4132g;
import com.baidu.mshield.p088b.p090b.C4133a;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p115b.C4205c;
import com.baidu.mshield.p114x6.p116c.C4207b;
import com.baidu.mshield.p114x6.p117d.C4208a;
import com.baidu.mshield.p114x6.p118e.C4217h;
import com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a;
import com.baidu.mshield.p114x6.p119f.p120m.C4232c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4229l {

    /* JADX INFO: renamed from: a */
    public static String f20915a = null;

    /* JADX INFO: renamed from: b */
    public static String f20916b = "";

    /* JADX INFO: renamed from: c */
    public static String f20917c = "";

    /* JADX INFO: renamed from: d */
    public static String f20918d = "";

    /* JADX INFO: renamed from: e */
    public static String f20919e = "";

    /* JADX INFO: renamed from: com.baidu.mshield.x6.f.l$a */
    public static class a extends AbstractC4230a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f20920b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f20921c;

        public a(int i10, Context context) {
            this.f20920b = i10;
            this.f20921c = context;
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            try {
                C4134a.m17965a("token respone order trigger token delay : " + this.f20920b);
                Thread.sleep((long) (this.f20920b * 1000));
                C4217h.m18597a(this.f20921c).m18599a(7);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18668a(Context context) {
        try {
            C4208a c4208a = new C4208a(context, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("4", C4133a.m17961a(context));
            JSONObject jSONObject2 = new JSONObject();
            C4204b c4204b = new C4204b(context);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("1", c4204b.m18526x());
            String strM18447L = c4204b.m18447L();
            if (TextUtils.isEmpty(strM18447L)) {
                String strM17954a = C4132g.m17954a(context);
                C4134a.m17965a(" manufacturer: " + strM17954a.toLowerCase());
                if (!TextUtils.isEmpty(strM17954a)) {
                    strM18447L = C4146e.m18016a(strM17954a.toLowerCase());
                    c4204b.m18501l(strM18447L);
                }
            }
            jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, strM18447L);
            String strM18448M = c4204b.m18448M();
            if (TextUtils.isEmpty(strM18448M)) {
                String propertyByType = EngineImpl.getInstance(context).getPropertyByType("mod");
                C4134a.m17965a(" model: " + propertyByType.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType)) {
                    strM18448M = C4146e.m18016a(propertyByType.toLowerCase());
                    c4204b.m18505m(strM18448M);
                }
            }
            jSONObject3.put("3", strM18448M);
            String strM18516s = c4204b.m18516s();
            if (TextUtils.isEmpty(strM18516s)) {
                String lowerCase = Build.ID.toLowerCase();
                C4134a.m17965a(" buildId: " + lowerCase);
                strM18516s = C4146e.m18016a(lowerCase);
                c4204b.m18474d(strM18516s);
            }
            jSONObject3.put("4", strM18516s);
            String strM18471d = c4204b.m18471d();
            if (TextUtils.isEmpty(strM18471d)) {
                String strM17958b = C4132g.m17958b(context);
                C4134a.m17965a(" romName: " + strM17958b.toLowerCase());
                if (!TextUtils.isEmpty(strM17958b)) {
                    strM18471d = C4146e.m18016a(strM17958b.toLowerCase());
                    c4204b.m18519t(strM18471d);
                }
            }
            jSONObject3.put("5", strM18471d);
            String strM18476e = c4204b.m18476e();
            if (TextUtils.isEmpty(strM18476e)) {
                String strM17960c = C4132g.m17960c(context);
                C4134a.m17965a(" romVersion: " + strM17960c.toLowerCase());
                if (!TextUtils.isEmpty(strM17960c)) {
                    strM18476e = C4146e.m18016a(strM17960c.toLowerCase());
                    c4204b.m18521u(strM18476e);
                }
            }
            jSONObject3.put("6", strM18476e);
            String strM18518t = c4204b.m18518t();
            if (TextUtils.isEmpty(strM18518t)) {
                String propertyByType2 = EngineImpl.getInstance(context).getPropertyByType("arv");
                C4134a.m17965a(" romVersion: " + propertyByType2.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType2)) {
                    strM18518t = C4146e.m18016a(propertyByType2.toLowerCase());
                    c4204b.m18478e(strM18518t);
                }
            }
            jSONObject3.put("7", strM18518t);
            String strM18647d = C4223f.m18647d(context);
            if (TextUtils.isEmpty(strM18647d)) {
                jSONObject3.put("9", "");
            } else {
                try {
                    jSONObject3.put("9", new JSONObject(strM18647d).optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, ""));
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                }
            }
            jSONObject2.put("f", jSONObject3);
            jSONObject.put("module_section", new JSONArray().put(jSONObject2));
            C4134a.m17965a("f/2/sig post body : " + jSONObject.toString());
            return c4208a.m18566c(jSONObject.toString());
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18669b(Context context, String str) {
        int i10;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C4204b c4204b = new C4204b(context);
            JSONObject jSONObject = new JSONObject(str);
            C4134a.m17965a("sdata:" + str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("1");
            if (jSONObjectOptJSONObject != null) {
                c4204b.m18458a(C4204b.f20850a, jSONObjectOptJSONObject.toString());
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            if (jSONObjectOptJSONObject2 != null) {
                c4204b.m18458a(C4204b.f20851b, jSONObjectOptJSONObject2.toString());
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject3 != null) {
                c4204b.m18458a(C4204b.f20852c, jSONObjectOptJSONObject3.toString());
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("4");
            if (jSONObjectOptJSONObject4 != null) {
                c4204b.m18458a(C4204b.f20853d, jSONObjectOptJSONObject4.toString());
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("5");
            if (jSONObjectOptJSONObject5 != null) {
                c4204b.m18458a(C4204b.f20854e, jSONObjectOptJSONObject5.toString());
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("6");
            if (jSONObjectOptJSONObject6 != null) {
                c4204b.m18458a(C4204b.f20855f, jSONObjectOptJSONObject6.toString());
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("7");
            if (jSONObjectOptJSONObject7 != null) {
                c4204b.m18458a(C4204b.f20856g, jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject(ResultKt.QUERY_DEVICE_TYPE);
            if (jSONObjectOptJSONObject8 != null) {
                c4204b.m18458a(C4204b.f20857h, jSONObjectOptJSONObject8.toString());
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("9");
            if (jSONObjectOptJSONObject9 != null) {
                c4204b.m18458a(C4204b.f20858i, jSONObjectOptJSONObject9.toString());
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("10");
            if (jSONObjectOptJSONObject10 != null) {
                c4204b.m18458a(C4204b.f20859j, jSONObjectOptJSONObject10.toString());
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("11");
            if (jSONObjectOptJSONObject11 != null) {
                c4204b.m18458a(C4204b.f20860k, jSONObjectOptJSONObject11.toString());
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("12");
            if (jSONObjectOptJSONObject12 != null) {
                c4204b.m18458a(C4204b.f20861l, jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("13");
            if (jSONObjectOptJSONObject13 != null) {
                c4204b.m18458a(C4204b.f20862m, jSONObjectOptJSONObject13.toString());
            }
            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("14");
            if (jSONObjectOptJSONObject14 != null) {
                try {
                    JSONObject jSONObjectOptJSONObject15 = jSONObjectOptJSONObject14.optJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    if (jSONObjectOptJSONObject15 != null && jSONObjectOptJSONObject15.has("1")) {
                        String strOptString = jSONObjectOptJSONObject15.optString("1");
                        C4134a.m17965a("14 prv 1 origin : " + strOptString);
                        jSONObjectOptJSONObject15.put("1", Base64.encodeToString(AbstractC4128c.m17942a(strOptString.getBytes()), 0));
                        jSONObjectOptJSONObject14.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, jSONObjectOptJSONObject15);
                    }
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                }
                c4204b.m18458a(C4204b.f20863n, jSONObjectOptJSONObject14.toString());
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject16 != null) {
                try {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject16.getJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    if (jSONObject2 != null && (i10 = jSONObject2.getInt("1")) != c4204b.m18508o() && i10 > 0) {
                        c4204b.m18500l(i10);
                    }
                } catch (Throwable th3) {
                    C4223f.m18642b(th3);
                }
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("19");
            if (jSONObjectOptJSONObject17 != null) {
                C4134a.m17965a("emulator retry policy:" + jSONObjectOptJSONObject17.toString());
                JSONObject jSONObjectOptJSONObject18 = jSONObjectOptJSONObject17.optJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                new StringBuilder("emulator 2 json:").append(jSONObjectOptJSONObject18);
                C4134a.m17965a(jSONObjectOptJSONObject18.toString());
                if (jSONObjectOptJSONObject18 != null) {
                    int iOptInt = jSONObjectOptJSONObject18.optInt("1", 0);
                    C4134a.m17965a("emulator set totalCount:" + iOptInt);
                    c4204b.m18467c(iOptInt);
                }
            }
            JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject19 != null) {
                c4204b.m18458a(C4204b.f20864o, jSONObjectOptJSONObject19.toString());
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("22");
            if (jSONObjectOptJSONObject20 != null) {
                JSONObject jSONObjectOptJSONObject21 = jSONObjectOptJSONObject20.optJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                C4134a.m17967b("intervalJson=" + jSONObjectOptJSONObject21);
                if (jSONObjectOptJSONObject21 != null) {
                    c4204b.m18480f(jSONObjectOptJSONObject21.optInt("1", 180));
                    c4204b.m18489h(jSONObjectOptJSONObject21.optInt(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 360));
                    c4204b.m18485g(jSONObjectOptJSONObject21.optInt("3", 360));
                    c4204b.m18462b(jSONObjectOptJSONObject21.optInt("6", 10));
                    c4204b.m18495j(jSONObjectOptJSONObject21.optInt("7", 10));
                }
            }
            JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("23");
            if (jSONObjectOptJSONObject22 != null) {
                c4204b.m18458a(C4204b.f20865p, jSONObjectOptJSONObject22.toString());
            }
            JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("24");
            if (jSONObjectOptJSONObject23 != null) {
                c4204b.m18458a(C4204b.f20866q, jSONObjectOptJSONObject23.toString());
            }
            JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("25");
            if (jSONObjectOptJSONObject24 != null) {
                c4204b.m18458a(C4204b.f20867r, jSONObjectOptJSONObject24.toString());
            }
            JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("26");
            if (jSONObjectOptJSONObject25 != null) {
                c4204b.m18458a(C4204b.f20868s, jSONObjectOptJSONObject25.toString());
            }
            JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("27");
            if (jSONObjectOptJSONObject26 != null) {
                c4204b.m18458a(C4204b.f20869t, jSONObjectOptJSONObject26.toString());
            }
            JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("28");
            if (jSONObjectOptJSONObject27 != null) {
                c4204b.m18458a(C4204b.f20870u, jSONObjectOptJSONObject27.toString());
            }
            c4204b.m18515r(C4223f.m18644c());
            C4134a.m17965a("pull static Policy for load success");
        } catch (Throwable th4) {
            C4223f.m18642b(th4);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m18667a(Context context, String str, int i10) {
        String strOptString;
        try {
            C4204b c4204b = new C4204b(context);
            if (!C4129d.m17946b(context)) {
                c4204b.m18472d(-1);
                return -100;
            }
            String strM18564a = new C4208a(context, null).m18564a(str);
            if (TextUtils.isEmpty(strM18564a)) {
                if (c4204b.m18441F() == 0) {
                    c4204b.m18472d(-2);
                }
                return -100;
            }
            c4204b.m18527x(strM18564a);
            JSONObject jSONObject = new JSONObject(strM18564a);
            C4205c c4205c = new C4205c(context);
            try {
                String strOptString2 = jSONObject.optString("token");
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (i10 == 1) {
                        c4205c.m18534b(strOptString2);
                        c4205c.m18536c(String.valueOf(System.currentTimeMillis()));
                    } else {
                        c4205c.m18532a(strOptString2);
                        c4205c.m18538d(String.valueOf(System.currentTimeMillis()));
                        c4205c.m18534b("");
                        c4205c.m18536c("");
                        c4204b.m18473d(System.currentTimeMillis());
                    }
                }
                c4204b.m18487g(true);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
            try {
                strOptString = jSONObject.optString("nc");
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
                strOptString = "";
            }
            if (c4204b.m18530z()) {
                c4204b.m18459a(false);
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject != null) {
                    if (C4223f.m18638a(context, false)) {
                        c4204b.m18523v(jSONObjectOptJSONObject.toString());
                        f20919e = "";
                    } else {
                        f20919e = jSONObjectOptJSONObject.toString();
                        c4204b.m18510p();
                    }
                    C4134a.m17965a("getZidChecktor ungzRmf : ".concat(new String(AbstractC4128c.m17944b(Base64.decode(jSONObjectOptJSONObject.optString("1").getBytes(), 0)), DataUtil.UTF8)));
                } else {
                    f20919e = "";
                }
            } catch (Throwable th4) {
                C4223f.m18642b(th4);
            }
            if (!((TextUtils.equals(strOptString, "1") || (jSONObject.has("nt") && jSONObject.optInt("nt") > 0)) ? m18670b(context) : false)) {
                return 0;
            }
            try {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "1")) {
                    C4217h.m18597a(context).m18601a(2, true);
                }
            } catch (Throwable th5) {
                C4223f.m18642b(th5);
            }
            try {
                int iOptInt = jSONObject.optInt("op");
                c4204b.m18525w(jSONObject.optJSONArray("da").toString());
                c4204b.m18492i(iOptInt);
                if (jSONObject.has("nt") && jSONObject.optInt("nt") > 0) {
                    c4204b.m18487g(false);
                    C4232c.m18672b().m18674a(new a(jSONObject.optInt("nt"), context));
                }
                return 0;
            } catch (Throwable th6) {
                C4223f.m18642b(th6);
                return -100;
            }
        } catch (Throwable th7) {
            C4223f.m18642b(th7);
            try {
                C4204b c4204b2 = new C4204b(context);
                if (c4204b2.m18441F() == 0) {
                    c4204b2.m18472d(-4);
                }
            } catch (Throwable th8) {
                C4223f.m18642b(th8);
            }
            return -100;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m18666a(Context context, String str) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strM18520u;
        String strM18613b;
        String strM18608a;
        String strM18436A;
        String strM18613b2;
        String strM18608a2;
        synchronized (C4229l.class) {
            try {
                C4204b c4204b = new C4204b(context);
                if (System.currentTimeMillis() - c4204b.m18439D() < 300000) {
                    return -1;
                }
                String strOptString4 = null;
                String strM18565b = new C4208a(context, null).m18565b(str);
                c4204b.m18455a(System.currentTimeMillis());
                C4134a.m17968c("ret: " + strM18565b);
                if (TextUtils.isEmpty(strM18565b)) {
                    return -1;
                }
                JSONObject jSONObject = new JSONObject(strM18565b);
                try {
                    strOptString = jSONObject.optString("status");
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                    strOptString = null;
                }
                try {
                    strOptString2 = jSONObject.optString("xid");
                } catch (Throwable th3) {
                    C4223f.m18642b(th3);
                    strOptString2 = null;
                }
                try {
                    strOptString3 = jSONObject.optString("bs");
                } catch (Throwable th4) {
                    C4223f.m18642b(th4);
                    strOptString3 = null;
                }
                if (strOptString != null && strOptString.equals("99999999")) {
                    return -99;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (C4207b.m18563b()) {
                        strM18436A = new C4204b(context).m18452Q();
                        strM18613b2 = C4219b.m18613b(context, "x_o_b_d");
                        strM18608a2 = C4219b.m18608a(context, ".x_o_b_d");
                    } else {
                        strM18436A = new C4204b(context).m18436A();
                        strM18613b2 = C4219b.m18613b(context, "x_b_d");
                        strM18608a2 = C4219b.m18608a(context, ".x_b_d");
                    }
                    if (!strOptString2.equals(strM18613b2) || !strOptString2.equals(strM18608a2) || !strOptString2.equals(strM18436A)) {
                        C4219b.m18617d(context, strOptString2);
                    }
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    if (C4207b.m18563b()) {
                        strM18520u = new C4204b(context).m18451P();
                        strM18613b = C4219b.m18613b(context, "g_m_o_bs");
                        strM18608a = C4219b.m18608a(context, ".g_m_o_bs");
                    } else {
                        strM18520u = new C4204b(context).m18520u();
                        strM18613b = C4219b.m18613b(context, "g_m_b_s");
                        strM18608a = C4219b.m18608a(context, ".g_m_b_s");
                    }
                    if (!strOptString3.equals(strM18613b) || !strOptString3.equals(strM18608a) || !strOptString3.equals(strM18520u)) {
                        C4219b.m18616c(context, strOptString3);
                    }
                }
                try {
                    strOptString4 = jSONObject.optString("ver");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        C4219b.m18618e(context, strOptString4);
                    }
                } catch (Throwable th5) {
                    C4134a.m17968c("1" + th5.toString());
                    C4223f.m18642b(th5);
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    C4219b.m18618e(context, strOptString4);
                }
                return 0;
            } catch (Throwable th6) {
                C4134a.m17968c(SpeechSynthesizer.REQUEST_HTTP_DNS_ON + th6.toString());
                C4223f.m18642b(th6);
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18670b(Context context) {
        try {
            C4204b c4204b = new C4204b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c4204b.m18444I() > 86400000) {
                c4204b.m18477e(1);
                c4204b.m18463b(jCurrentTimeMillis);
                C4134a.m17965a("time limit , reset last time and count");
            }
            int iM18443H = c4204b.m18443H();
            if (iM18443H < c4204b.m18497k()) {
                int i10 = iM18443H + 1;
                c4204b.m18477e(i10);
                C4134a.m17965a("count not limit return true , count : " + i10);
                return true;
            }
            C4134a.m17965a("count limit return false ");
            return false;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return false;
        }
    }
}

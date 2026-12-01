package com.baidu.mshield.p102x0.p111j;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p103c.C4173a;
import com.baidu.mshield.p102x0.p103c.C4175c;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b;
import com.baidu.mshield.p102x0.p104d.p105h.C4186d;
import com.baidu.mshield.p102x0.p108g.C4190a;
import com.baidu.mshield.p102x0.p110i.C4193a;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.mshield.p102x0.p113l.C4200c;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.C4229l;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.j.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4196a {

    /* JADX INFO: renamed from: a */
    public static C4196a f20828a;

    /* JADX INFO: renamed from: b */
    public final Context f20829b;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.j.a$a */
    public class a extends AbstractC4184b {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ b f20830b;

        public a(b bVar) {
            this.f20830b = bVar;
        }

        @Override // com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b
        /* JADX INFO: renamed from: a */
        public void mo18238a() {
            C4196a.this.m18366a(this.f20830b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x0.j.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo18375a(int i10);
    }

    public C4196a(Context context) {
        this.f20829b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m18371a(JSONObject jSONObject, String str, String str2, String str3) {
        String strOptString;
        String strOptString2;
        int iOptInt;
        try {
            C4134a.m17967b("handleSecPolicy:" + jSONObject.toString());
            C4198a c4198a = new C4198a(this.f20829b);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject != null) {
                try {
                    c4198a.m18389b("plc03", jSONObjectOptJSONObject.toString());
                    C4134a.m17967b("3" + jSONObjectOptJSONObject);
                } catch (Throwable th2) {
                    th = th2;
                    C4179d.m18270a(th);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject2 != null) {
                c4198a.m18389b("plc15", jSONObjectOptJSONObject2.toString());
                C4134a.m17967b("15" + jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("16");
            if (jSONObjectOptJSONObject3 != null) {
                c4198a.m18389b("plc16", jSONObjectOptJSONObject3.toString());
                C4134a.m17967b("16" + jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("18");
            if (jSONObjectOptJSONObject4 != null) {
                c4198a.m18389b("plc18", jSONObjectOptJSONObject4.toString());
                C4134a.m17967b("18" + jSONObjectOptJSONObject4);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject5 != null) {
                c4198a.m18389b("plc20", jSONObjectOptJSONObject5.toString());
                C4134a.m17967b("20" + jSONObjectOptJSONObject5);
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("36");
            if (jSONObjectOptJSONObject6 != null) {
                c4198a.m18389b("plc36", jSONObjectOptJSONObject6.toString());
                C4134a.m17967b("36" + jSONObjectOptJSONObject6);
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("62");
            if (jSONObjectOptJSONObject7 != null) {
                c4198a.m18389b("plc62", jSONObjectOptJSONObject7.toString());
                C4134a.m17967b("62" + jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("71");
            if (jSONObjectOptJSONObject8 != null) {
                c4198a.m18389b("plc71", jSONObjectOptJSONObject8.toString());
                C4134a.m17967b("71" + jSONObjectOptJSONObject8);
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("83");
            if (jSONObjectOptJSONObject9 != null) {
                c4198a.m18389b("plc83", jSONObjectOptJSONObject9.toString());
                C4134a.m17967b("83" + jSONObjectOptJSONObject9);
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("84");
            if (jSONObjectOptJSONObject10 != null) {
                c4198a.m18389b("plc84", jSONObjectOptJSONObject10.toString());
                C4134a.m17967b("84" + jSONObjectOptJSONObject10);
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("94");
            if (jSONObjectOptJSONObject11 != null) {
                c4198a.m18389b("plc94", jSONObjectOptJSONObject11.toString());
                C4134a.m17967b("94" + jSONObjectOptJSONObject11);
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("95");
            if (jSONObjectOptJSONObject12 != null) {
                c4198a.m18389b("plc95", jSONObjectOptJSONObject12.toString());
                C4134a.m17967b("95" + jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("107");
            if (jSONObjectOptJSONObject13 != null) {
                c4198a.m18389b("plc107", jSONObjectOptJSONObject13.toString());
                C4134a.m17967b("107" + jSONObjectOptJSONObject13.toString());
                if (jSONObjectOptJSONObject13.has("5")) {
                    JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject13.optJSONObject("5");
                    if (jSONObjectOptJSONObject14.has(C11807bt.f67031aO)) {
                        c4198a.m18396d(jSONObjectOptJSONObject14.optInt(C11807bt.f67031aO, 180));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("51");
            if (jSONObjectOptJSONObject15 != null) {
                c4198a.m18389b("plc51", jSONObjectOptJSONObject15.toString());
                try {
                    m18368a(c4198a, jSONObjectOptJSONObject15);
                    C4134a.m17967b("51" + jSONObjectOptJSONObject15.toString());
                } catch (Throwable th3) {
                    th = th3;
                    C4179d.m18270a(th);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("102");
            if (jSONObjectOptJSONObject16 != null) {
                c4198a.m18389b("plc102", jSONObjectOptJSONObject16.toString());
                int iOptInt2 = jSONObjectOptJSONObject16.optJSONObject("5").optInt("1", 60);
                c4198a.m18392c(iOptInt2);
                C4190a.f20815d = iOptInt2;
                C4134a.m17967b("102" + jSONObjectOptJSONObject16.toString());
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("104");
            if (jSONObjectOptJSONObject17 != null) {
                c4198a.m18389b("plc104", jSONObjectOptJSONObject17.toString());
                C4134a.m17967b("104" + jSONObjectOptJSONObject17.toString());
            }
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("114");
            if (jSONObjectOptJSONObject18 != null) {
                C4134a.m17967b("114" + jSONObjectOptJSONObject18.toString());
                JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject18.optJSONObject("5");
                if (jSONObjectOptJSONObject19.has("uv6") && jSONObjectOptJSONObject19.optJSONObject("uv6").has(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
                    C4173a.f20765a = jSONObjectOptJSONObject19.optJSONObject("uv6").optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    C4134a.m17967b("policy detect app encrypt===" + C4173a.f20765a);
                    jSONObjectOptJSONObject19.optJSONObject("uv6").remove(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    C4134a.m17967b("policy detect encryptStr====" + C4173a.f20765a);
                    c4198a.m18389b("plc114", jSONObjectOptJSONObject18.toString());
                } else {
                    c4198a.m18389b("plc114", jSONObjectOptJSONObject18.toString());
                }
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("115");
            if (jSONObjectOptJSONObject20 != null) {
                String strM18391c = c4198a.m18391c("plc115");
                String strOptString3 = "";
                if (TextUtils.isEmpty(strM18391c)) {
                    strOptString = "";
                    strOptString2 = strOptString;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strM18391c);
                    c4198a.m18381a(jSONObject2.optInt("3"));
                    JSONObject jSONObjectOptJSONObject21 = jSONObject2.optJSONObject("5");
                    strOptString2 = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON) : "";
                    strOptString = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("4")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("4") : "";
                }
                C4134a.m17967b("115" + jSONObjectOptJSONObject20.toString());
                JSONObject jSONObjectOptJSONObject22 = jSONObjectOptJSONObject20.optJSONObject("5");
                if (jSONObjectOptJSONObject22.has("uv4")) {
                    JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject22.optJSONObject("uv4");
                    if (jSONObjectOptJSONObject23.has("4")) {
                        strOptString3 = jSONObjectOptJSONObject23.optString("4");
                        c4198a.m18402e(strOptString3);
                    }
                    int i10 = 0;
                    if (jSONObjectOptJSONObject23.has("7")) {
                        int iOptInt3 = jSONObjectOptJSONObject23.optJSONObject("7").optInt(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 0);
                        iOptInt = jSONObjectOptJSONObject23.optJSONObject("7").optInt("3", 0);
                        i10 = iOptInt3;
                    } else {
                        iOptInt = 0;
                    }
                    if (jSONObjectOptJSONObject23.has(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
                        String strOptString4 = jSONObjectOptJSONObject23.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        if (i10 == 0 || TextUtils.isEmpty(strOptString3)) {
                            C4175c.f20769a = strOptString4;
                            jSONObjectOptJSONObject23.remove(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        } else if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString3) && strOptString3.equals(strOptString)) {
                            jSONObjectOptJSONObject23.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, strOptString2);
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString3) && !strOptString3.equals(strOptString) && iOptInt == 1) {
                        c4198a.m18382a(0L);
                    }
                    c4198a.m18389b("plc115", jSONObjectOptJSONObject20.toString());
                } else {
                    c4198a.m18389b("plc115", jSONObjectOptJSONObject20.toString());
                }
            }
            c4198a.m18384a(true);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18374b(JSONObject jSONObject) {
        try {
            C4134a.m17967b("handleRmfPolicy:" + jSONObject);
            if (jSONObject == null) {
                C4229l.f20919e = "";
                return;
            }
            boolean zM18638a = C4223f.m18638a(this.f20829b, false);
            C4204b c4204b = new C4204b(this.f20829b);
            if (zM18638a) {
                c4204b.m18523v(jSONObject.toString());
                C4229l.f20919e = "";
            } else {
                C4229l.f20919e = jSONObject.toString();
                c4204b.m18510p();
            }
            C4134a.m17967b("handleRmfPolicy ungz:".concat(new String(AbstractC4128c.m17944b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), DataUtil.UTF8)));
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18373b(String str) {
        try {
            C4134a.m17967b("handleFgPolicy:" + str);
            C4229l.m18669b(this.f20829b, str);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4196a m18365a(Context context) {
        try {
            if (f20828a == null) {
                f20828a = new C4196a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20828a;
    }

    /* JADX INFO: renamed from: a */
    public final int m18366a(b bVar) {
        boolean zM18372a;
        try {
            C4198a c4198a = new C4198a(this.f20829b);
            long jM18412j = c4198a.m18412j();
            long jM18415m = ((long) c4198a.m18415m()) * 60000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jM18415m <= 0) {
                if (bVar != null) {
                    bVar.mo18375a(1);
                }
                return 1;
            }
            if (jCurrentTimeMillis - jM18412j >= jM18415m) {
                zM18372a = C4179d.m18297n(this.f20829b) ? m18372a() : false;
                c4198a.m18393c(jCurrentTimeMillis);
            } else {
                zM18372a = false;
            }
            if (zM18372a) {
                if (bVar != null) {
                    bVar.mo18375a(0);
                }
                return 0;
            }
            if (bVar != null) {
                bVar.mo18375a(1);
            }
            return 1;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            if (bVar != null) {
                bVar.mo18375a(2);
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m18367a(b bVar, boolean z10) {
        if (z10) {
            C4186d.m18317b().m18319a(new a(bVar));
            return 0;
        }
        return m18366a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[Catch: all -> 0x0168, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0168, blocks: (B:6:0x0010, B:23:0x0052, B:27:0x0061, B:83:0x0162, B:79:0x0140, B:71:0x0126, B:63:0x010c, B:55:0x00db, B:51:0x00b7, B:43:0x00a0, B:35:0x0089, B:22:0x004d, B:80:0x0143, B:28:0x0075, B:30:0x007d, B:33:0x0083, B:56:0x00de, B:58:0x00e6, B:61:0x0106, B:44:0x00a3, B:46:0x00ab, B:49:0x00b1, B:72:0x0129, B:74:0x0131, B:77:0x0137, B:36:0x008c, B:38:0x0094, B:41:0x009a, B:52:0x00ba, B:64:0x010f, B:66:0x0117, B:69:0x011d), top: B:104:0x0010, inners: #0, #1, #3, #8, #9, #10, #11, #12 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x0081, TryCatch #1 {all -> 0x0081, blocks: (B:28:0x0075, B:30:0x007d, B:33:0x0083), top: B:97:0x0075, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #1 {all -> 0x0081, blocks: (B:28:0x0075, B:30:0x007d, B:33:0x0083), top: B:97:0x0075, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: all -> 0x0098, TryCatch #10 {all -> 0x0098, blocks: (B:36:0x008c, B:38:0x0094, B:41:0x009a), top: B:112:0x008c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009a A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #10 {all -> 0x0098, blocks: (B:36:0x008c, B:38:0x0094, B:41:0x009a), top: B:112:0x008c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[Catch: all -> 0x00af, TryCatch #8 {all -> 0x00af, blocks: (B:44:0x00a3, B:46:0x00ab, B:49:0x00b1), top: B:110:0x00a3, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #8 {all -> 0x00af, blocks: (B:44:0x00a3, B:46:0x00ab, B:49:0x00b1), top: B:110:0x00a3, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[Catch: all -> 0x0104, TryCatch #3 {all -> 0x0104, blocks: (B:56:0x00de, B:58:0x00e6, B:61:0x0106), top: B:101:0x00de, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0106 A[Catch: all -> 0x0104, TRY_LEAVE, TryCatch #3 {all -> 0x0104, blocks: (B:56:0x00de, B:58:0x00e6, B:61:0x0106), top: B:101:0x00de, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0117 A[Catch: all -> 0x011b, TryCatch #12 {all -> 0x011b, blocks: (B:64:0x010f, B:66:0x0117, B:69:0x011d), top: B:115:0x010f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #12 {all -> 0x011b, blocks: (B:64:0x010f, B:66:0x0117, B:69:0x011d), top: B:115:0x010f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0131 A[Catch: all -> 0x0135, TryCatch #9 {all -> 0x0135, blocks: (B:72:0x0129, B:74:0x0131, B:77:0x0137), top: B:111:0x0129, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0137 A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #9 {all -> 0x0135, blocks: (B:72:0x0129, B:74:0x0131, B:77:0x0137), top: B:111:0x0129, outer: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x005f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0061, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x00e6, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m18372a() {
        String str;
        Throwable th2;
        String str2;
        String str3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        String str4 = "";
        String str5 = "";
        try {
            C4198a c4198a = new C4198a(this.f20829b);
            try {
                HashMap<String, String> mapM18355b = new C4193a(this.f20829b, null).m18355b();
                if (mapM18355b == null) {
                    return false;
                }
                str2 = mapM18355b.get("decrpt");
                try {
                    str3 = mapM18355b.get("url");
                    try {
                        str5 = mapM18355b.get("source");
                    } catch (Throwable th3) {
                        th2 = th3;
                        str = str3;
                        str4 = str2;
                        C4179d.m18270a(th2);
                        str2 = str4;
                        str3 = str;
                    }
                } catch (Throwable th4) {
                    str = "";
                    th2 = th4;
                }
                c4198a.m18397d(System.currentTimeMillis());
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                C4134a.m17967b("policy sdata====" + str2);
                JSONObject jSONObject2 = new JSONObject(str2);
                try {
                    jSONObject = jSONObject2.getJSONObject("sec");
                    if (jSONObject != null) {
                        m18371a(jSONObject, str2, str3, str5);
                    } else {
                        C4134a.m17967b("sec sdata is empty ");
                    }
                } catch (Throwable th5) {
                    C4179d.m18270a(th5);
                }
                try {
                    strOptString2 = jSONObject2.optString("fig");
                    if (strOptString2 != null) {
                        m18373b(strOptString2);
                    } else {
                        C4134a.m17967b("finger sdata is empty ");
                    }
                } catch (Throwable th6) {
                    C4179d.m18270a(th6);
                }
                try {
                    strOptString = jSONObject2.optString("sig");
                    if (strOptString != null) {
                        m18369a(strOptString);
                    } else {
                        C4134a.m17967b("sig sdata is empty ");
                    }
                } catch (Throwable th7) {
                    C4179d.m18270a(th7);
                }
                try {
                    String strOptString3 = jSONObject2.optString("prv");
                    C4134a.m17967b("privacyPolicy===" + strOptString3);
                    new C4200c(this.f20829b).m18425c(strOptString3);
                } catch (Throwable th8) {
                    C4179d.m18270a(th8);
                }
                try {
                    jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("sgs");
                    if (jSONObjectOptJSONObject3 != null) {
                        C4134a.m17967b("sgs data ：" + jSONObjectOptJSONObject3.toString());
                        C4229l.f20916b = jSONObjectOptJSONObject3.optString("3", "");
                    } else {
                        C4134a.m17967b("sgs sdata is empty ");
                    }
                } catch (Throwable th9) {
                    C4179d.m18270a(th9);
                }
                try {
                    jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("drf");
                    if (jSONObjectOptJSONObject2 != null) {
                        m18370a(jSONObjectOptJSONObject2);
                    } else {
                        C4134a.m17967b("drf sdata is empty ");
                        m18370a((JSONObject) null);
                    }
                } catch (Throwable th10) {
                    C4179d.m18270a(th10);
                }
                try {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("rmf");
                    if (jSONObjectOptJSONObject != null) {
                        m18374b(jSONObjectOptJSONObject);
                    } else {
                        C4134a.m17967b("rmf sdata is empty ");
                        m18374b((JSONObject) null);
                    }
                } catch (Throwable th11) {
                    C4179d.m18270a(th11);
                }
                try {
                    String strOptString4 = jSONObject2.optString("ids");
                    C4134a.m17967b("ids===" + strOptString4);
                    EngineImpl.getInstance(this.f20829b).ids = strOptString4;
                } catch (Throwable th12) {
                    C4179d.m18270a(th12);
                }
                return true;
            } catch (Throwable th13) {
                str = "";
                th2 = th13;
            }
            C4179d.m18270a(th2);
            str2 = str4;
            str3 = str;
            c4198a.m18397d(System.currentTimeMillis());
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            C4134a.m17967b("policy sdata====" + str2);
            JSONObject jSONObject3 = new JSONObject(str2);
            jSONObject = jSONObject3.getJSONObject("sec");
            if (jSONObject != null) {
                m18371a(jSONObject, str2, str3, str5);
            } else {
                C4134a.m17967b("sec sdata is empty ");
            }
            strOptString2 = jSONObject3.optString("fig");
            if (strOptString2 != null) {
                m18373b(strOptString2);
            } else {
                C4134a.m17967b("finger sdata is empty ");
            }
            strOptString = jSONObject3.optString("sig");
            if (strOptString != null) {
                m18369a(strOptString);
            } else {
                C4134a.m17967b("sig sdata is empty ");
            }
            String strOptString5 = jSONObject3.optString("prv");
            C4134a.m17967b("privacyPolicy===" + strOptString5);
            new C4200c(this.f20829b).m18425c(strOptString5);
            jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("sgs");
            if (jSONObjectOptJSONObject3 != null) {
                C4134a.m17967b("sgs data ：" + jSONObjectOptJSONObject3.toString());
                C4229l.f20916b = jSONObjectOptJSONObject3.optString("3", "");
            } else {
                C4134a.m17967b("sgs sdata is empty ");
            }
            jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("drf");
            if (jSONObjectOptJSONObject2 != null) {
                m18370a(jSONObjectOptJSONObject2);
            } else {
                C4134a.m17967b("drf sdata is empty ");
                m18370a((JSONObject) null);
            }
            jSONObjectOptJSONObject = jSONObject3.optJSONObject("rmf");
            if (jSONObjectOptJSONObject != null) {
                m18374b(jSONObjectOptJSONObject);
            } else {
                C4134a.m17967b("rmf sdata is empty ");
                m18374b((JSONObject) null);
            }
            String strOptString6 = jSONObject3.optString("ids");
            C4134a.m17967b("ids===" + strOptString6);
            EngineImpl.getInstance(this.f20829b).ids = strOptString6;
            return true;
        } catch (Throwable th14) {
            C4179d.m18270a(th14);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18370a(JSONObject jSONObject) {
        try {
            C4134a.m17967b("handleDrfPolicy:" + jSONObject);
            C4204b c4204b = new C4204b(this.f20829b);
            if (jSONObject == null) {
                C4229l.f20918d = "";
                return;
            }
            C4229l.f20918d = jSONObject.toString();
            C4134a.m17967b("handleDrfPolicy ungz:".concat(new String(AbstractC4128c.m17944b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), DataUtil.UTF8)));
            c4204b.m18486g(jSONObject.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON));
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18368a(C4198a c4198a, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5");
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("1", 0);
            if (iOptInt == 0 && c4198a.m18398d()) {
                EngineImpl.getInstance(this.f20829b).unload();
            }
            c4198a.m18387b(iOptInt);
            c4198a.m18404f(jSONObjectOptJSONObject.optInt("9", 0));
            c4198a.m18408g(jSONObjectOptJSONObject.optInt("15", 3));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18369a(String str) {
        try {
            C4134a.m17967b("handleEmulatorSig:" + str);
            if (!TextUtils.isEmpty(str)) {
                String strM18016a = C4146e.m18016a(str);
                C4229l.f20917c = strM18016a;
                new C4204b(this.f20829b).m18490h(strM18016a);
                String str2 = new String(AbstractC4128c.m17944b(Base64.decode(str.getBytes(), 0)), DataUtil.UTF8);
                C4134a.m17967b("handleEmulatorSig ungz:".concat(str2));
                C4229l.f20915a = str2;
                return;
            }
            C4223f.m18645c(this.f20829b);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }
}

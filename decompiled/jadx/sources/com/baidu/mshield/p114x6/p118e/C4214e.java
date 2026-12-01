package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p115b.C4205c;
import com.baidu.mshield.p114x6.p119f.C4219b;
import com.baidu.mshield.p114x6.p119f.C4221d;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.C4224g;
import com.baidu.mshield.p114x6.p119f.C4227j;
import com.baidu.mshield.p114x6.p119f.C4229l;
import com.baidu.mshield.utility.C4164c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8158a;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4214e {

    /* JADX INFO: renamed from: a */
    public Context f20885a;

    /* JADX INFO: renamed from: b */
    public C4205c f20886b;

    /* JADX INFO: renamed from: c */
    public int f20887c;

    /* JADX INFO: renamed from: d */
    public int f20888d;

    public C4214e(Context context, int i10, int i11) {
        this.f20885a = context;
        this.f20887c = i10;
        this.f20888d = i11;
        this.f20886b = new C4205c(context);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0246 A[Catch: all -> 0x0015, TryCatch #3 {all -> 0x0015, blocks: (B:5:0x0006, B:7:0x000e, B:8:0x0013, B:12:0x0018, B:14:0x0074, B:16:0x007a, B:30:0x00a5, B:32:0x00ab, B:36:0x00b3, B:38:0x00c5, B:40:0x00d5, B:42:0x00f7, B:44:0x0107, B:48:0x011e, B:50:0x0125, B:52:0x013f, B:54:0x0148, B:56:0x0156, B:58:0x0164, B:60:0x0174, B:62:0x0181, B:64:0x018e, B:66:0x019f, B:68:0x01a9, B:69:0x01b0, B:71:0x01bb, B:75:0x01c6, B:77:0x01d5, B:83:0x01f4, B:90:0x0209, B:93:0x0211, B:98:0x0230, B:100:0x0246, B:102:0x0251, B:104:0x0264, B:103:0x025e, B:88:0x0204, B:82:0x01f1, B:19:0x0081, B:21:0x0087, B:29:0x00a2, B:79:0x01dd, B:23:0x008d, B:25:0x0099, B:85:0x01fc), top: B:118:0x0006, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0251 A[Catch: all -> 0x0015, TryCatch #3 {all -> 0x0015, blocks: (B:5:0x0006, B:7:0x000e, B:8:0x0013, B:12:0x0018, B:14:0x0074, B:16:0x007a, B:30:0x00a5, B:32:0x00ab, B:36:0x00b3, B:38:0x00c5, B:40:0x00d5, B:42:0x00f7, B:44:0x0107, B:48:0x011e, B:50:0x0125, B:52:0x013f, B:54:0x0148, B:56:0x0156, B:58:0x0164, B:60:0x0174, B:62:0x0181, B:64:0x018e, B:66:0x019f, B:68:0x01a9, B:69:0x01b0, B:71:0x01bb, B:75:0x01c6, B:77:0x01d5, B:83:0x01f4, B:90:0x0209, B:93:0x0211, B:98:0x0230, B:100:0x0246, B:102:0x0251, B:104:0x0264, B:103:0x025e, B:88:0x0204, B:82:0x01f1, B:19:0x0081, B:21:0x0087, B:29:0x00a2, B:79:0x01dd, B:23:0x008d, B:25:0x0099, B:85:0x01fc), top: B:118:0x0006, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x025e A[Catch: all -> 0x0015, TryCatch #3 {all -> 0x0015, blocks: (B:5:0x0006, B:7:0x000e, B:8:0x0013, B:12:0x0018, B:14:0x0074, B:16:0x007a, B:30:0x00a5, B:32:0x00ab, B:36:0x00b3, B:38:0x00c5, B:40:0x00d5, B:42:0x00f7, B:44:0x0107, B:48:0x011e, B:50:0x0125, B:52:0x013f, B:54:0x0148, B:56:0x0156, B:58:0x0164, B:60:0x0174, B:62:0x0181, B:64:0x018e, B:66:0x019f, B:68:0x01a9, B:69:0x01b0, B:71:0x01bb, B:75:0x01c6, B:77:0x01d5, B:83:0x01f4, B:90:0x0209, B:93:0x0211, B:98:0x0230, B:100:0x0246, B:102:0x0251, B:104:0x0264, B:103:0x025e, B:88:0x0204, B:82:0x01f1, B:19:0x0081, B:21:0x0087, B:29:0x00a2, B:79:0x01dd, B:23:0x008d, B:25:0x0099, B:85:0x01fc), top: B:118:0x0006, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x019f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #3 {all -> 0x0015, blocks: (B:5:0x0006, B:7:0x000e, B:8:0x0013, B:12:0x0018, B:14:0x0074, B:16:0x007a, B:30:0x00a5, B:32:0x00ab, B:36:0x00b3, B:38:0x00c5, B:40:0x00d5, B:42:0x00f7, B:44:0x0107, B:48:0x011e, B:50:0x0125, B:52:0x013f, B:54:0x0148, B:56:0x0156, B:58:0x0164, B:60:0x0174, B:62:0x0181, B:64:0x018e, B:66:0x019f, B:68:0x01a9, B:69:0x01b0, B:71:0x01bb, B:75:0x01c6, B:77:0x01d5, B:83:0x01f4, B:90:0x0209, B:93:0x0211, B:98:0x0230, B:100:0x0246, B:102:0x0251, B:104:0x0264, B:103:0x025e, B:88:0x0204, B:82:0x01f1, B:19:0x0081, B:21:0x0087, B:29:0x00a2, B:79:0x01dd, B:23:0x008d, B:25:0x0099, B:85:0x01fc), top: B:118:0x0006, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d5 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #3 {all -> 0x0015, blocks: (B:5:0x0006, B:7:0x000e, B:8:0x0013, B:12:0x0018, B:14:0x0074, B:16:0x007a, B:30:0x00a5, B:32:0x00ab, B:36:0x00b3, B:38:0x00c5, B:40:0x00d5, B:42:0x00f7, B:44:0x0107, B:48:0x011e, B:50:0x0125, B:52:0x013f, B:54:0x0148, B:56:0x0156, B:58:0x0164, B:60:0x0174, B:62:0x0181, B:64:0x018e, B:66:0x019f, B:68:0x01a9, B:69:0x01b0, B:71:0x01bb, B:75:0x01c6, B:77:0x01d5, B:83:0x01f4, B:90:0x0209, B:93:0x0211, B:98:0x0230, B:100:0x0246, B:102:0x0251, B:104:0x0264, B:103:0x025e, B:88:0x0204, B:82:0x01f1, B:19:0x0081, B:21:0x0087, B:29:0x00a2, B:79:0x01dd, B:23:0x008d, B:25:0x0099, B:85:0x01fc), top: B:118:0x0006, outer: #4, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x020f  */
    /* JADX INFO: renamed from: a */
    public void m18585a() {
        JSONObject jSONObject;
        C4204b c4204b;
        long jCurrentTimeMillis;
        String strM18488h;
        Object obj;
        String strM18647d;
        String strM18212b;
        JSONObject jSONObjectM18635a;
        int iM18667a;
        int i10;
        try {
            synchronized (C4214e.class) {
                try {
                    if (!C4139a.m17997d(this.f20885a)) {
                        C4134a.m17965a("run isCanRequestNetBackground=false");
                        return;
                    }
                    C4134a.m17965a("startzidcheck===" + this.f20887c + ";" + C4217h.f20895b);
                    C4217h.f20895b = true;
                    Object objM18612b = C4219b.m18612b(this.f20885a);
                    String strM18533b = this.f20886b.m18533b();
                    String strM18539e = this.f20886b.m18539e();
                    String strM18535c = this.f20886b.m18535c();
                    String strM18540f = this.f20886b.m18540f();
                    String strM18537d = this.f20886b.m18537d();
                    Object obj2 = strM18533b + "#" + strM18535c;
                    if (!TextUtils.isEmpty(strM18540f) || TextUtils.isEmpty(strM18537d)) {
                        if (!TextUtils.isEmpty(strM18540f) && !TextUtils.isEmpty(strM18537d)) {
                            try {
                                if (Long.parseLong(strM18537d) > Long.parseLong(strM18540f) && !TextUtils.isEmpty(strM18535c)) {
                                    strM18533b = strM18535c;
                                }
                            } catch (Throwable th2) {
                                C4223f.m18642b(th2);
                            }
                        }
                        if (TextUtils.isEmpty(strM18533b) || TextUtils.isEmpty(strM18539e)) {
                            strM18539e = strM18533b;
                        }
                        Object objM18212b = C4164c.m18212b(this.f20885a);
                        jSONObject = new JSONObject();
                        jSONObject.put("token", strM18539e);
                        jSONObject.put("ut", C4223f.m18651g(this.f20885a));
                        jSONObject.put("magic", objM18612b);
                        jSONObject.put("token_rt", this.f20886b.m18540f());
                        c4204b = new C4204b(this.f20885a);
                        c4204b.m18498k(this.f20887c);
                        Object objM18212b2 = C4164c.m18212b(this.f20885a);
                        jSONObject.put("mz", objM18212b);
                        jSONObject.put("ds", C4219b.m18607a(this.f20885a));
                        jSONObject.put(C11807bt.f67054al, objM18212b2);
                        jSONObject.put("act_st", String.valueOf(this.f20888d));
                        jSONObject.put("chn_st", C4223f.m18637a(this.f20885a, "plc95", false) ? "1" : "0");
                        jSONObject.put("os_ver", EngineImpl.getInstance(this.f20885a).getPropertyByType("arl"));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("1", c4204b.m18445J());
                        jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c4204b.m18446K());
                        jSONObject2.put("3", jCurrentTimeMillis);
                        jSONObject2.put("4", c4204b.m18503m());
                        jSONObject.put("reason", jSONObject2);
                        jSONObject.put("tp", String.valueOf(this.f20887c));
                        jSONObject.put("tk", obj2);
                        jSONObject.put("pd", String.valueOf(Process.myPid()));
                        jSONObject.put("lrc", String.valueOf(c4204b.m18441F()));
                        jSONObject.put(C11902a.f67816a, c4204b.m18437B());
                        strM18488h = c4204b.m18488h();
                        if (!TextUtils.isEmpty(strM18488h)) {
                            jSONObject.put("dc", String.valueOf(C4221d.m18621a(c4204b.m18491i(), strM18488h)));
                        }
                        jSONObject.put("lre", c4204b.m18494j());
                        if (c4204b.m18530z()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        jSONObject.put("ipo", obj);
                        strM18647d = C4223f.m18647d(this.f20885a);
                        if (TextUtils.isEmpty(strM18647d)) {
                            jSONObject.put("rmf", "");
                        } else {
                            try {
                                jSONObject.put("rmf", new JSONObject(strM18647d).optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, ""));
                            } catch (Throwable th3) {
                                C4223f.m18642b(th3);
                            }
                        }
                        m18586a(jSONObject);
                        c4204b.m18472d(0);
                        strM18212b = "";
                        try {
                            strM18212b = C4164c.m18212b(this.f20885a);
                        } catch (Throwable th4) {
                            C4223f.m18642b(th4);
                        }
                        if (TextUtils.isEmpty(strM18212b)) {
                            strM18212b = "";
                        }
                        jSONObject.put("cuid", strM18212b);
                        jSONObjectM18635a = C4223f.m18635a(this.f20885a, jSONObject, C4224g.f20913d, false);
                        iM18667a = C4229l.m18667a(this.f20885a, jSONObjectM18635a.toString(), this.f20888d);
                        for (i10 = 1; iM18667a == -100 && i10 < 3; i10++) {
                            Thread.sleep(2000L);
                            iM18667a = C4229l.m18667a(this.f20885a, jSONObjectM18635a.toString(), this.f20888d);
                        }
                        if (iM18667a == -100) {
                            c4204b.m18487g(false);
                            if (C4129d.m17946b(this.f20885a)) {
                                C4215f.m18589b(this.f20885a).m18590a(300000L);
                            }
                        } else {
                            c4204b.m18468c(jCurrentTimeMillis);
                            c4204b.m18472d(1);
                        }
                    } else {
                        if (!TextUtils.isEmpty(strM18535c)) {
                            strM18533b = strM18535c;
                        }
                        if (TextUtils.isEmpty(strM18533b)) {
                            strM18539e = strM18533b;
                        } else {
                            strM18539e = strM18533b;
                        }
                        Object objM18212b3 = C4164c.m18212b(this.f20885a);
                        jSONObject = new JSONObject();
                        jSONObject.put("token", strM18539e);
                        jSONObject.put("ut", C4223f.m18651g(this.f20885a));
                        jSONObject.put("magic", objM18612b);
                        jSONObject.put("token_rt", this.f20886b.m18540f());
                        c4204b = new C4204b(this.f20885a);
                        c4204b.m18498k(this.f20887c);
                        Object objM18212b4 = C4164c.m18212b(this.f20885a);
                        jSONObject.put("mz", objM18212b3);
                        jSONObject.put("ds", C4219b.m18607a(this.f20885a));
                        jSONObject.put(C11807bt.f67054al, objM18212b4);
                        jSONObject.put("act_st", String.valueOf(this.f20888d));
                        jSONObject.put("chn_st", C4223f.m18637a(this.f20885a, "plc95", false) ? "1" : "0");
                        jSONObject.put("os_ver", EngineImpl.getInstance(this.f20885a).getPropertyByType("arl"));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("1", c4204b.m18445J());
                        jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c4204b.m18446K());
                        jSONObject3.put("3", jCurrentTimeMillis);
                        jSONObject3.put("4", c4204b.m18503m());
                        jSONObject.put("reason", jSONObject3);
                        jSONObject.put("tp", String.valueOf(this.f20887c));
                        jSONObject.put("tk", obj2);
                        jSONObject.put("pd", String.valueOf(Process.myPid()));
                        jSONObject.put("lrc", String.valueOf(c4204b.m18441F()));
                        jSONObject.put(C11902a.f67816a, c4204b.m18437B());
                        strM18488h = c4204b.m18488h();
                        if (!TextUtils.isEmpty(strM18488h)) {
                            jSONObject.put("dc", String.valueOf(C4221d.m18621a(c4204b.m18491i(), strM18488h)));
                        }
                        jSONObject.put("lre", c4204b.m18494j());
                        if (c4204b.m18530z()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        jSONObject.put("ipo", obj);
                        strM18647d = C4223f.m18647d(this.f20885a);
                        if (TextUtils.isEmpty(strM18647d)) {
                            jSONObject.put("rmf", "");
                        } else {
                            jSONObject.put("rmf", new JSONObject(strM18647d).optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, ""));
                        }
                        m18586a(jSONObject);
                        c4204b.m18472d(0);
                        strM18212b = "";
                        strM18212b = C4164c.m18212b(this.f20885a);
                        if (TextUtils.isEmpty(strM18212b)) {
                            strM18212b = "";
                        }
                        jSONObject.put("cuid", strM18212b);
                        jSONObjectM18635a = C4223f.m18635a(this.f20885a, jSONObject, C4224g.f20913d, false);
                        iM18667a = C4229l.m18667a(this.f20885a, jSONObjectM18635a.toString(), this.f20888d);
                        while (iM18667a == -100) {
                            Thread.sleep(2000L);
                            iM18667a = C4229l.m18667a(this.f20885a, jSONObjectM18635a.toString(), this.f20888d);
                        }
                        if (iM18667a == -100) {
                            c4204b.m18487g(false);
                            if (C4129d.m17946b(this.f20885a)) {
                                C4215f.m18589b(this.f20885a).m18590a(300000L);
                            }
                        } else {
                            c4204b.m18468c(jCurrentTimeMillis);
                            c4204b.m18472d(1);
                        }
                    }
                    C4217h.f20895b = false;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            C4223f.m18642b(th6);
        }
    }

    public C4214e(Context context, int i10) {
        this(context, i10, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m18586a(JSONObject jSONObject) {
        Throwable th2;
        String strOptString;
        String str;
        Object obj;
        String str2;
        String strOptString2 = "";
        try {
            String strM18647d = C4223f.m18647d(this.f20885a);
            if (TextUtils.isEmpty(strM18647d)) {
                str2 = "";
                obj = str2;
            } else {
                JSONObject jSONObject2 = new JSONObject(strM18647d);
                String strOptString3 = jSONObject2.optString("1");
                if (TextUtils.isEmpty(strOptString3)) {
                    str = "";
                } else {
                    str = new String(AbstractC4128c.m17944b(Base64.decode(strOptString3.getBytes(), 0)), DataUtil.UTF8);
                    C4134a.m17965a("doRmfDetect ungzDrf : ".concat(str));
                }
                try {
                    strOptString = jSONObject2.optString("3");
                    try {
                        strOptString2 = jSONObject2.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            C4223f.m18642b(th2);
                            try {
                                jSONObject.put("15094", C4223f.m18633a(th2));
                            } catch (Throwable th4) {
                                C4223f.m18642b(th4);
                            }
                        } catch (Throwable th5) {
                            C4223f.m18642b(th5);
                            return;
                        }
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    strOptString = "";
                }
                obj = strOptString;
                str2 = strOptString2;
                strOptString2 = str;
            }
        } catch (Throwable th7) {
            th2 = th7;
            strOptString = "";
            str = strOptString;
        }
        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
        C4204b c4204b = new C4204b(this.f20885a);
        String strM18440E = c4204b.m18440E();
        if (TextUtils.isEmpty(strM18440E)) {
            strM18440E = "#";
        }
        boolean zM18638a = C4223f.m18638a(this.f20885a, false);
        jSONObject.put("15082", str2 + "#" + strM18440E + "#" + (zM18638a ? 1 : 0));
        jSONObject.put("15083", obj);
        String strM18442G = c4204b.m18442G();
        if (TextUtils.isEmpty(strM18442G)) {
            strM18442G = "#";
        }
        jSONObject.put("15112", str2 + "#" + strM18442G + "#" + (zM18638a ? 1 : 0));
        boolean zM43108f = C8158a.m43108f(this.f20885a);
        jSONObject.put("15006", zM43108f ? "1" : "0");
        if (TextUtils.isEmpty(strOptString2)) {
            C4134a.m17965a("real machine sig is empty");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zM43108f) {
            String strM18584a = m18584a(strOptString2, true);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C4134a.m17965a("cpp param 2 result : " + strM18584a);
            jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
            jSONObject.put("15085", strM18584a);
            jSONObject.put("isj", "0");
            jSONObject.put("ise", "1");
            C4134a.m17967b("native cpp=" + strM18584a);
            return;
        }
        String strM18584a2 = m18584a(strOptString2, false);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        C4134a.m17965a("java param 2 result : " + strM18584a2);
        jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis));
        jSONObject.put("15085", strM18584a2);
        jSONObject.put("isj", "1");
        jSONObject.put("ise", "0");
    }

    /* JADX INFO: renamed from: a */
    public final String m18584a(String str, boolean z10) {
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    int iOptInt = jSONObjectOptJSONObject.optInt("eid");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("pattern");
                    String strOptString = jSONObjectOptJSONObject.optString("item");
                    String strOptString2 = jSONObjectOptJSONObject.optString("value");
                    if (iOptInt2 != 0) {
                        str2 = "";
                        if (iOptInt2 == 2 || iOptInt2 == 3) {
                            String[] strArrSplit = strOptString.split("\\|");
                            String str3 = strArrSplit[0];
                            String str4 = strArrSplit[1];
                            str2 = strArrSplit.length == 3 ? strArrSplit[2] : "";
                            if (iOptInt2 == 2) {
                                if (z10) {
                                    strValueOf = (String) C8158a.m43092a(25, strOptString, strOptString2, (Object) null);
                                } else {
                                    strValueOf = C4227j.m18664b(str3, str4, str2, strOptString2);
                                }
                            } else if (z10) {
                                strValueOf = (String) C8158a.m43092a(26, strOptString, strOptString2, (Object) null);
                            } else {
                                strValueOf = C4227j.m18660a(str3, str4, str2, strOptString2);
                            }
                        }
                        jSONObject.put(String.valueOf(iOptInt), str2);
                    } else if (z10) {
                        strValueOf = (String) C8158a.m43092a(24, strOptString, strOptString2, (Object) null);
                    } else {
                        strValueOf = String.valueOf(C4223f.m18643c(strOptString));
                    }
                    str2 = strValueOf;
                    jSONObject.put(String.valueOf(iOptInt), str2);
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                }
            }
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
        }
        return jSONObject.toString();
    }
}

package com.baidu.mshield.p102x0.p110i;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p089a.C4132g;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p092d.C4135a;
import com.baidu.mshield.p088b.p094f.C4145d;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p115b.C4205c;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.utility.C4164c;
import com.baidu.tts.client.SpeechSynthesizer;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.i.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4193a extends C4135a {

    /* JADX INFO: renamed from: c */
    public C4194b f20824c;

    public C4193a(Context context, Handler handler) {
        super(context, handler);
        this.f20665b = context;
        this.f20824c = C4194b.m18356a(context);
    }

    /* JADX INFO: renamed from: b */
    public HashMap<String, String> m18355b() {
        HashMap<String, String> map;
        String strM18358a;
        String str;
        HashMap<String, String> map2 = new HashMap<>();
        String strOptString = "";
        try {
            byte[] bArrM18285d = C4179d.m18285d();
            map = null;
            try {
                try {
                    strM18358a = this.f20824c.m18358a(URLEncoder.encode(Base64.encodeToString(C4145d.m18013d(bArrM18285d, C4146e.m18016a(C4164c.m18212b(this.f20665b)).getBytes()), 0)));
                } catch (Throwable th2) {
                    C4179d.m18270a(th2);
                    strM18358a = "";
                }
                if (TextUtils.isEmpty(strM18358a)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    C4198a c4198a = new C4198a(this.f20665b);
                    String str2 = strM18358a;
                    jSONObject2.put("so", c4198a.m18418p());
                    jSONObject.put("jwl", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    String strM18391c = c4198a.m18391c("plc114");
                    if (TextUtils.isEmpty(strM18391c)) {
                        jSONObject4.put("4", "0");
                        jSONObject4.put("5", "0");
                        jSONObject4.put("6", "0");
                    } else {
                        JSONObject jSONObject5 = new JSONObject(strM18391c);
                        if (jSONObject5.has("5") && jSONObject5.optJSONObject("5").has("uv6")) {
                            String strOptString2 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("4", "");
                            String strOptString3 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("5", "");
                            String strOptString4 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("6", "");
                            jSONObject4.put("4", strOptString2);
                            jSONObject4.put("5", strOptString3);
                            jSONObject4.put("6", strOptString4);
                        }
                    }
                    jSONObject3.put("uv6", jSONObject4);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("4", "");
                    String strM18391c2 = c4198a.m18391c("plc115");
                    if (!TextUtils.isEmpty(strM18391c2)) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strM18391c2).optJSONObject("5");
                        if (jSONObjectOptJSONObject.has("uv4") && jSONObjectOptJSONObject.optJSONObject("uv4").has("4")) {
                            jSONObject6.put("4", jSONObjectOptJSONObject.optJSONObject("uv4").optString("4"));
                        }
                    }
                    jSONObject3.put("uv4", jSONObject6);
                    jSONObject.put("sec", jSONObject3);
                    try {
                        String strM18528y = new C4204b(this.f20665b).m18528y();
                        if (!TextUtils.isEmpty(strM18528y)) {
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("ver", strM18528y);
                            jSONObject.put("sig", jSONObject7);
                        }
                    } catch (Throwable th3) {
                        C4179d.m18270a(th3);
                    }
                    try {
                        C4204b c4204b = new C4204b(this.f20665b);
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("1", c4204b.m18526x());
                        String strM18447L = c4204b.m18447L();
                        if (TextUtils.isEmpty(strM18447L)) {
                            String strM17954a = C4132g.m17954a(this.f20665b);
                            C4134a.m17967b(" manufacturer: " + strM17954a.toLowerCase());
                            if (!TextUtils.isEmpty(strM17954a)) {
                                strM18447L = C4146e.m18016a(strM17954a.toLowerCase());
                                c4204b.m18501l(strM18447L);
                            }
                        }
                        jSONObject8.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, strM18447L);
                        String strM18448M = c4204b.m18448M();
                        if (TextUtils.isEmpty(strM18448M)) {
                            String propertyByType = EngineImpl.getInstance(this.f20665b).getPropertyByType("mod");
                            C4134a.m17967b(" model: " + propertyByType.toLowerCase());
                            if (!TextUtils.isEmpty(propertyByType)) {
                                strM18448M = C4146e.m18016a(propertyByType.toLowerCase());
                                c4204b.m18505m(strM18448M);
                            }
                        }
                        jSONObject8.put("3", strM18448M);
                        String strM18516s = c4204b.m18516s();
                        if (TextUtils.isEmpty(strM18516s)) {
                            String lowerCase = Build.ID.toLowerCase();
                            C4134a.m17967b(" buildId: " + lowerCase);
                            strM18516s = C4146e.m18016a(lowerCase);
                            c4204b.m18474d(strM18516s);
                        }
                        jSONObject8.put("4", strM18516s);
                        String strM18471d = c4204b.m18471d();
                        if (TextUtils.isEmpty(strM18471d)) {
                            String strM17958b = C4132g.m17958b(this.f20665b);
                            C4134a.m17967b(" romName: " + strM17958b.toLowerCase());
                            if (!TextUtils.isEmpty(strM17958b)) {
                                strM18471d = C4146e.m18016a(strM17958b.toLowerCase());
                                c4204b.m18519t(strM18471d);
                            }
                        }
                        jSONObject8.put("5", strM18471d);
                        String strM18476e = c4204b.m18476e();
                        if (TextUtils.isEmpty(strM18476e)) {
                            String strM17960c = C4132g.m17960c(this.f20665b);
                            C4134a.m17967b(" romVersion: " + strM17960c.toLowerCase());
                            if (!TextUtils.isEmpty(strM17960c)) {
                                strM18476e = C4146e.m18016a(strM17960c.toLowerCase());
                                c4204b.m18521u(strM18476e);
                            }
                        }
                        jSONObject8.put("6", strM18476e);
                        String strM18518t = c4204b.m18518t();
                        if (TextUtils.isEmpty(strM18518t)) {
                            String propertyByType2 = EngineImpl.getInstance(this.f20665b).getPropertyByType("arv");
                            C4134a.m17967b(" romVersion: " + propertyByType2.toLowerCase());
                            if (!TextUtils.isEmpty(propertyByType2)) {
                                strM18518t = C4146e.m18016a(propertyByType2.toLowerCase());
                                c4204b.m18478e(strM18518t);
                            }
                        }
                        jSONObject8.put("7", strM18518t);
                        String strM18647d = C4223f.m18647d(this.f20665b);
                        if (TextUtils.isEmpty(strM18647d)) {
                            jSONObject8.put("9", "");
                        } else {
                            try {
                                jSONObject8.put("9", new JSONObject(strM18647d).optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, ""));
                            } catch (Throwable th4) {
                                C4179d.m18270a(th4);
                            }
                        }
                        jSONObject.put("f", jSONObject8);
                    } catch (Throwable th5) {
                        C4179d.m18270a(th5);
                    }
                    try {
                        jSONObject.put("prv", "1");
                        JSONObject jSONObject9 = new JSONObject();
                        jSONObject9.put("cu", C4179d.m18292i(this.f20665b));
                        jSONObject9.put("zi", C4164c.m18212b(this.f20665b));
                        jSONObject9.put("cuw", new C4205c(this.f20665b).m18531a());
                        jSONObject.put("ids", jSONObject9);
                    } catch (Throwable th6) {
                        C4179d.m18270a(th6);
                    }
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    String string = C4179d.m18262a(this.f20665b, "1044103", jSONArray).toString();
                    byte[] bArrM18361a = this.f20824c.m18361a(bArrM18285d, string);
                    C4134a.m17967b("getPolicy: " + string);
                    String strM17970a = m17970a(str2, bArrM18361a);
                    new C4204b(this.f20665b).m18457a(System.currentTimeMillis(), !TextUtils.isEmpty(strM17970a));
                    C4134a.m17967b("get policy r: " + strM17970a);
                    if (TextUtils.isEmpty(strM17970a)) {
                        return null;
                    }
                    try {
                        JSONObject jSONObject10 = new JSONObject(strM17970a);
                        String strOptString5 = jSONObject10.optString("skey");
                        strOptString = jSONObject10.optString("data");
                        str = new String(AbstractC4128c.m17944b(C4145d.m18010a(Base64.decode(strOptString.getBytes(), 0), C4145d.m18012c(Base64.decode(strOptString5.getBytes(), 0), m17969a().getBytes()))));
                    } catch (Throwable th7) {
                        C4179d.m18270a(th7);
                        str = strOptString;
                    }
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    C4134a.m17967b("policy d: " + str);
                    map2.put("url", str2);
                    map2.put("source", strM17970a);
                    map2.put("decrpt", str);
                    return map2;
                } catch (Throwable th8) {
                    C4179d.m18270a(th8);
                    return null;
                }
            } catch (Throwable th9) {
                th = th9;
                C4179d.m18270a(th);
                return map;
            }
        } catch (Throwable th10) {
            th = th10;
            map = null;
        }
    }
}

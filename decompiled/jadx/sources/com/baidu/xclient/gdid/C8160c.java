package com.baidu.xclient.gdid;

import android.content.Context;
import android.util.Base64;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.p235d.C8162a;
import com.baidu.xclient.gdid.p236g.C8166a;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.umeng.analytics.pro.C11807bt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8160c {

    /* JADX INFO: renamed from: a */
    public static volatile C8160c f39541a;

    /* JADX INFO: renamed from: b */
    public Context f39542b;

    /* JADX INFO: renamed from: a */
    public static C8160c m43116a() {
        if (f39541a == null) {
            synchronized (C8160c.class) {
                try {
                    if (f39541a == null) {
                        f39541a = new C8160c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39541a;
    }

    /* JADX INFO: renamed from: b */
    public void m43118b() {
        long jM43184f = C8164e.m43150e().m43184f();
        if (System.currentTimeMillis() - jM43184f < C8164e.m43150e().m43189g()) {
            return;
        }
        m43119c();
    }

    /* JADX INFO: renamed from: c */
    public final void m43119c() {
        String strM43225b;
        try {
            if (C8173d.m43263a(this.f39542b) && C4139a.m17997d(this.f39542b) && (strM43225b = new C8166a(this.f39542b, null).m43225b()) != null) {
                C8164e.m43150e().m43154a(System.currentTimeMillis());
                if ("".equals(strM43225b)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strM43225b);
                C8164e.m43150e().m43153a(jSONObject.optInt("1", 1));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                if (jSONObjectOptJSONObject != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("j");
                    if (jOptLong >= 0) {
                        C8164e.m43150e().m43177d(jOptLong * C8162a.f39553a);
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("m", -1);
                    if (iOptInt != -1) {
                        if (iOptInt == 1) {
                            C8164e.m43150e().m43160a(true);
                        } else {
                            C8164e.m43150e().m43160a(false);
                        }
                    }
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("e", -1);
                    if (iOptInt2 != -1) {
                        if (iOptInt2 == 1) {
                            C8164e.m43150e().m43168b(true);
                        } else {
                            C8164e.m43150e().m43168b(false);
                        }
                    }
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("d", -1);
                    if (iOptInt3 == 1) {
                        C8164e.m43150e().m43173c(true);
                    } else if (iOptInt3 == 0) {
                        C8164e.m43150e().m43173c(false);
                    }
                    int iOptInt4 = jSONObjectOptJSONObject.optInt(C11807bt.f67025aI, -1);
                    if (iOptInt4 != -1) {
                        if (iOptInt4 == 1) {
                            C8164e.m43150e().m43193g(true);
                        } else {
                            C8164e.m43150e().m43193g(false);
                        }
                    }
                    int iOptInt5 = jSONObjectOptJSONObject.optInt("w", -1);
                    if (iOptInt5 != -1) {
                        if (iOptInt5 == 1) {
                            C8164e.m43150e().m43200i(true);
                        } else {
                            C8164e.m43150e().m43200i(false);
                        }
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("p", "-1");
                    if (!strOptString.equals("-1")) {
                        C8164e.m43150e().m43187f(strOptString);
                    }
                    C8164e.m43150e().m43167b(Base64.encodeToString(jSONObjectOptJSONObject.toString().getBytes(), 1));
                    int iOptInt6 = jSONObjectOptJSONObject.optInt("o", -1);
                    if (iOptInt6 == 1) {
                        C8164e.m43150e().m43197h(true);
                    } else if (iOptInt6 == 0) {
                        C8164e.m43150e().m43197h(false);
                    }
                    int iOptInt7 = jSONObjectOptJSONObject.optInt(C11807bt.f67018aB, -1);
                    if (iOptInt7 == 1) {
                        C8164e.m43150e().m43203j(true);
                    } else if (iOptInt7 == 0) {
                        C8164e.m43150e().m43203j(false);
                    }
                    int iOptInt8 = jSONObjectOptJSONObject.optInt(C11807bt.f67031aO, -1);
                    if (iOptInt8 == 1) {
                        C8164e.m43150e().m43205k(true);
                    } else if (iOptInt8 == 0) {
                        C8164e.m43150e().m43205k(false);
                    }
                    int iOptInt9 = jSONObjectOptJSONObject.optInt("n", -1);
                    if (iOptInt9 == 1) {
                        C8164e.m43150e().m43207l(true);
                    } else if (iOptInt9 == 0) {
                        C8164e.m43150e().m43207l(false);
                    }
                    int iOptInt10 = jSONObjectOptJSONObject.optInt(C11807bt.f67029aM, -1);
                    if (iOptInt10 == 1) {
                        C8164e.m43150e().m43183e(true);
                    } else if (iOptInt10 == 0) {
                        C8164e.m43150e().m43183e(false);
                    }
                    int iOptInt11 = jSONObjectOptJSONObject.optInt("f", -1);
                    if (iOptInt11 == 1) {
                        C8164e.m43150e().m43188f(true);
                    } else if (iOptInt11 == 0) {
                        C8164e.m43150e().m43188f(false);
                    }
                    int iOptInt12 = jSONObjectOptJSONObject.optInt("aa", -1);
                    if (iOptInt12 == 1) {
                        C8164e.m43150e().m43179d(true);
                    } else if (iOptInt12 == 0) {
                        C8164e.m43150e().m43179d(false);
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("6");
                if (jSONObjectOptJSONObject2 != null) {
                    C8164e.m43150e().m43166b(((long) jSONObjectOptJSONObject2.optInt("1", 0)) * C8162a.f39553a);
                    C8164e.m43150e().m43186f(((long) jSONObjectOptJSONObject2.optInt(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 0)) * C8162a.f39553a);
                    C8164e.m43150e().m43196h(((long) jSONObjectOptJSONObject2.optInt("4", 0)) * C8162a.f39553a);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("7");
                if (jSONObjectOptJSONObject3 != null) {
                    C8164e.m43150e().m43180e(jSONObjectOptJSONObject3.optInt("s", -1));
                    C8164e.m43150e().m43165b(jSONObjectOptJSONObject3.optInt("d", -1));
                    C8164e.m43150e().m43170c(jSONObjectOptJSONObject3.optInt("j", -1));
                    C8164e.m43150e().m43176d(jSONObjectOptJSONObject3.optInt(C11807bt.f67028aL, -1));
                    C8164e.m43150e().m43185f(jSONObjectOptJSONObject3.optInt("o", -1));
                }
                String strOptString2 = jSONObject.optString("5");
                if (C8164e.m43150e().m43201j().equals(strOptString2)) {
                    return;
                }
                C8164e.m43150e().m43155a(strOptString2);
                String strOptString3 = jSONObject.optString("3", "");
                String strOptString4 = jSONObject.optString("4", "");
                String strOptString5 = jSONObject.optString(ResultKt.QUERY_DEVICE_TYPE, "");
                C8164e.m43150e().m43178d(strOptString3);
                C8164e.m43150e().m43182e(strOptString4);
                C8164e.m43150e().m43192g(strOptString5);
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43117a(Context context) {
        this.f39542b = context;
        m43118b();
    }
}

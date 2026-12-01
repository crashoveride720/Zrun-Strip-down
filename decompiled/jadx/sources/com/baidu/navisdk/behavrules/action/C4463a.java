package com.baidu.navisdk.behavrules.action;

import com.baidu.navisdk.behavrules.C4462a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.action.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4463a {

    /* JADX INFO: renamed from: a */
    private String f21553a;

    /* JADX INFO: renamed from: b */
    private String f21554b;

    public C4463a(C4462a c4462a) {
    }

    /* JADX INFO: renamed from: a */
    public static C4463a m19763a(String str, C4462a c4462a) {
        C4463a c4463a = new C4463a(c4462a);
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4463a.f21553a = jSONObject.optString("order", null);
            c4463a.f21554b = jSONObject.optString("params");
            return c4463a;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return c4463a;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m19765b() {
        return this.f21554b;
    }

    /* JADX INFO: renamed from: a */
    public String m19764a() {
        return this.f21553a;
    }
}

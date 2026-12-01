package com.baidu.navisdk.model.asr;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.model.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4865a {

    /* JADX INFO: renamed from: a */
    public String f22929a;

    /* JADX INFO: renamed from: b */
    public String f22930b;

    /* JADX INFO: renamed from: c */
    public String f22931c;

    /* JADX INFO: renamed from: d */
    public String f22932d;

    /* JADX INFO: renamed from: e */
    public String f22933e;

    /* JADX INFO: renamed from: f */
    public String f22934f;

    /* JADX INFO: renamed from: g */
    public String f22935g;

    /* JADX INFO: renamed from: a */
    public static C4865a m22019a(String str) {
        try {
            C4865a c4865a = new C4865a();
            JSONObject jSONObject = new JSONObject(str);
            c4865a.f22929a = jSONObject.optString("id");
            c4865a.f22930b = jSONObject.optString("content");
            c4865a.f22931c = jSONObject.optString("pgname");
            c4865a.f22932d = jSONObject.optString("score");
            c4865a.f22933e = jSONObject.optString("src");
            c4865a.f22934f = jSONObject.optString("default");
            c4865a.f22935g = jSONObject.optString("shell");
            return c4865a;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return "BNAsrRecommendModel{\n\t id='" + this.f22929a + "'\n\t content='" + this.f22930b + "'\n\t pgname='" + this.f22931c + "'\n\t score='" + this.f22932d + "'\n\t src='" + this.f22933e + "'\n\t defaul='" + this.f22934f + "'\n\t shell='" + this.f22935g + "'}";
    }
}

package com.baidu.navisdk.ugc.https.detail;

import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.detail.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6517a {

    /* JADX INFO: renamed from: a */
    private int f30595a;

    /* JADX INFO: renamed from: b */
    private String f30596b;

    /* JADX INFO: renamed from: c */
    private C6493c f30597c;

    /* JADX INFO: renamed from: a */
    public static C6517a m32363a(String str) {
        C6517a c6517aM32364c = m32364c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c6517aM32364c.f30595a = jSONObject.getInt("errno");
            c6517aM32364c.f30596b = jSONObject.optString("errmsg");
            c6517aM32364c.f30597c = C6493c.m31883u(jSONObject.getString("data"));
            return c6517aM32364c;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return c6517aM32364c;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C6517a m32364c() {
        C6517a c6517a = new C6517a();
        c6517a.f30595a = -1;
        return c6517a;
    }

    /* JADX INFO: renamed from: b */
    public int m32366b() {
        return this.f30595a;
    }

    public String toString() {
        return "UgcDetailModel{errno=" + this.f30595a + ", errmsg='" + this.f30596b + "', mData=" + this.f30597c + '}';
    }

    /* JADX INFO: renamed from: a */
    public C6493c m32365a() {
        return this.f30597c;
    }
}

package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.model.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6782b {

    /* JADX INFO: renamed from: a */
    public String f32133a;

    /* JADX INFO: renamed from: b */
    public Integer f32134b;

    /* JADX INFO: renamed from: c */
    public String f32135c;

    /* JADX INFO: renamed from: d */
    public Integer f32136d;

    /* JADX INFO: renamed from: e */
    public List<C6781a> f32137e = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static C6782b m34167a(String str) {
        try {
            C6782b c6782b = new C6782b();
            JSONObject jSONObject = new JSONObject(str);
            c6782b.f32133a = jSONObject.optString("QueryKeyWord");
            c6782b.f32134b = Integer.valueOf(jSONObject.optInt("errno", -1));
            c6782b.f32135c = jSONObject.optString("msg");
            c6782b.f32136d = Integer.valueOf(jSONObject.optInt("index"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    C6781a c6781aM34163a = C6781a.m34163a(jSONArrayOptJSONArray.getString(i10));
                    c6781aM34163a.m34165a(i10);
                    c6782b.f32137e.add(c6781aM34163a);
                }
            }
            return c6782b;
        } catch (Exception e10) {
            e10.printStackTrace();
            return new C6782b();
        }
    }

    public String toString() {
        return "JPoiRequestModel{queryKeyWord='" + this.f32133a + "', errno=" + this.f32134b + ", msg='" + this.f32135c + "', index=" + this.f32136d + ", pois=" + this.f32137e + '}';
    }
}

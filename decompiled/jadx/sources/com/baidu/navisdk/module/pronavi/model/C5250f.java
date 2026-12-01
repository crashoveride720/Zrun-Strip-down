package com.baidu.navisdk.module.pronavi.model;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5250f {

    /* JADX INFO: renamed from: d */
    private static final String f25633d = "f";

    /* JADX INFO: renamed from: a */
    private int f25634a;

    /* JADX INFO: renamed from: b */
    private String f25635b;

    /* JADX INFO: renamed from: c */
    private String f25636c;

    /* JADX INFO: renamed from: a */
    public void m24900a(JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            int i10 = jSONObject.getInt("id");
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("config");
            m24898a(i10);
            m24902b(string);
            m24899a(string2);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f25633d, "fillData->model=" + toString());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m24901b() {
        return this.f25635b;
    }

    public String toString() {
        return "BNServiceAreaZoneTypeBean{id=" + this.f25634a + ", name='" + this.f25635b + "', config='" + this.f25636c + "'}";
    }

    /* JADX INFO: renamed from: b */
    public void m24902b(String str) {
        this.f25635b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m24897a() {
        return this.f25636c;
    }

    /* JADX INFO: renamed from: a */
    public void m24899a(String str) {
        this.f25636c = str;
    }

    /* JADX INFO: renamed from: a */
    public void m24898a(int i10) {
        this.f25634a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static List<C5250f> m24896a(JSONArray jSONArray) throws Exception {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            if (jSONObject != null) {
                C5250f c5250f = new C5250f();
                c5250f.m24900a(jSONObject);
                arrayList.add(c5250f);
            }
        }
        return arrayList;
    }
}

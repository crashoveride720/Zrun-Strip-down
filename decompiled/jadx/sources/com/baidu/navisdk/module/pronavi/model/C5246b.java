package com.baidu.navisdk.module.pronavi.model;

import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5246b {

    /* JADX INFO: renamed from: f */
    private static final String f25583f = "b";

    /* JADX INFO: renamed from: a */
    private String f25584a;

    /* JADX INFO: renamed from: b */
    private String f25585b;

    /* JADX INFO: renamed from: c */
    private int f25586c;

    /* JADX INFO: renamed from: d */
    private String f25587d;

    /* JADX INFO: renamed from: e */
    private String f25588e;

    /* JADX INFO: renamed from: a */
    public void m24834a(JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            int i10 = jSONObject.getInt("parkleft");
            String string = jSONObject.getString("parktype");
            String string2 = jSONObject.getString("point_x");
            String string3 = jSONObject.getString("point_y");
            m24837d(jSONObject.getString("park_uid"));
            m24833a(string);
            m24832a(i10);
            m24835b(string2);
            m24836c(string3);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f25583f, "fillParkLotDetailData->model=" + toString());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24835b(String str) {
        this.f25587d = str;
    }

    /* JADX INFO: renamed from: c */
    public void m24836c(String str) {
        this.f25588e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m24837d(String str) {
        this.f25584a = str;
    }

    public String toString() {
        return "BNParkingLotDetailBean{uid='" + this.f25584a + "', parkType='" + this.f25585b + "', parkLeft=" + this.f25586c + ", pointX='" + this.f25587d + "', pointY='" + this.f25588e + "'}";
    }

    /* JADX INFO: renamed from: a */
    public void m24832a(int i10) {
        this.f25586c = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m24833a(String str) {
        this.f25585b = str;
    }

    /* JADX INFO: renamed from: a */
    public int m24831a() {
        return this.f25586c;
    }
}

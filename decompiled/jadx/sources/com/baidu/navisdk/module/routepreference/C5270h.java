package com.baidu.navisdk.module.routepreference;

import android.text.TextUtils;
import com.baidu.navisdk.module.userclassification.C5366f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.UIMsg;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5270h {

    /* JADX INFO: renamed from: e */
    public String f25747e;

    /* JADX INFO: renamed from: a */
    public int f25743a = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;

    /* JADX INFO: renamed from: b */
    public int f25744b = 20;

    /* JADX INFO: renamed from: c */
    public int f25745c = 90;

    /* JADX INFO: renamed from: d */
    public ArrayList<Integer> f25746d = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public int f25748f = 0;

    /* JADX INFO: renamed from: g */
    public String f25749g = "";

    /* JADX INFO: renamed from: h */
    public int f25750h = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;

    /* JADX INFO: renamed from: a */
    public static C5270h m25073a(String str, String str2) {
        C5270h c5270h = new C5270h();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            c5270h.f25743a = jSONObject.optInt("mileage", UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("charge"));
            String strOptString = jSONObject2.optString("start");
            if (!TextUtils.isEmpty(strOptString)) {
                c5270h.f25744b = (int) (Float.parseFloat(strOptString) * 100.0f);
            }
            String strOptString2 = jSONObject2.optString("end");
            if (!TextUtils.isEmpty(strOptString2)) {
                c5270h.f25745c = (int) (Float.parseFloat(strOptString2) * 100.0f);
            }
            String strOptString3 = jSONObject.optString("pile");
            c5270h.f25747e = m25075b(str, jSONObject.has("brand_pile") ? jSONObject.optString("brand_pile", "") : null);
            int iOptInt = jSONObject.optInt("real_mileage", UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
            c5270h.f25750h = iOptInt;
            int i10 = c5270h.f25743a;
            if (i10 < iOptInt) {
                c5270h.f25750h = i10;
            }
            JSONArray jSONArray = new JSONArray(strOptString3);
            if (jSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    Integer num = (Integer) jSONArray.opt(i11);
                    int iIntValue = num.intValue();
                    c5270h.f25746d.add(num);
                    if (iIntValue == 5) {
                        c5270h.f25749g = "国家电网";
                    } else {
                        c5270h.f25748f += 1 << iIntValue;
                    }
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(c5270h.f25749g);
            String str3 = c5270h.f25747e;
            if (zIsEmpty) {
                if (!TextUtils.isEmpty(str3)) {
                    c5270h.f25749g = c5270h.f25747e;
                }
            } else if (!TextUtils.isEmpty(str3)) {
                c5270h.f25749g += "|" + c5270h.f25747e;
            }
            if (EnumC7268i.CAR_PLATE.m38120d()) {
                EnumC7268i.ROUTE_RESULT.m38121e(c5270h.toString());
            }
        } catch (JSONException unused) {
        }
        return c5270h;
    }

    /* JADX INFO: renamed from: b */
    private static String m25075b(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectM25737a = C5366f.m25719a().m25737a("new_eng_car_plate_info");
        if (jSONObjectM25737a == null || (jSONObjectOptJSONObject = jSONObjectM25737a.optJSONObject(str)) == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject.optString("brand_pile");
        String strOptString2 = jSONObjectOptJSONObject.optString("brand_std");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return (str2 == null || !TextUtils.isEmpty(str2)) ? strOptString2 : "";
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C5270h m99654clone() {
        C5270h c5270h = new C5270h();
        c5270h.f25743a = this.f25743a;
        c5270h.f25744b = this.f25744b;
        c5270h.f25745c = this.f25745c;
        c5270h.f25748f = this.f25748f;
        c5270h.f25749g = this.f25749g;
        c5270h.f25746d.addAll(this.f25746d);
        c5270h.f25747e = this.f25747e;
        c5270h.f25750h = this.f25750h;
        return c5270h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5270h)) {
            return false;
        }
        C5270h c5270h = (C5270h) obj;
        if (this.f25743a != c5270h.f25743a || this.f25744b != c5270h.f25744b || this.f25745c != c5270h.f25745c || this.f25748f != c5270h.f25748f) {
            return false;
        }
        ArrayList<Integer> arrayList = this.f25746d;
        ArrayList<Integer> arrayList2 = c5270h.f25746d;
        if (arrayList == null ? arrayList2 != null : !arrayList.equals(arrayList2)) {
            return false;
        }
        String str = this.f25747e;
        String str2 = c5270h.f25747e;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        if (this.f25750h != c5270h.f25750h) {
            return false;
        }
        String str3 = this.f25749g;
        String str4 = c5270h.f25749g;
        if (str3 != null) {
            return str3.equals(str4);
        }
        return str4 == null;
    }

    public int hashCode() {
        int i10 = ((((this.f25743a * 31) + this.f25744b) * 31) + this.f25745c) * 31;
        ArrayList<Integer> arrayList = this.f25746d;
        int iHashCode = (i10 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str = this.f25747e;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f25748f) * 31;
        String str2 = this.f25749g;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f25750h;
    }

    public String toString() {
        return "ChargingPrefer{mileage=" + this.f25743a + ", chargeStart=" + this.f25744b + ", chargeEnd=" + this.f25745c + ", pileList=" + this.f25746d + ", brandPile='" + this.f25747e + "', pilePrefers=" + this.f25748f + ", pileBrandPrefers='" + this.f25749g + "', realMileage=" + this.f25750h + '}';
    }

    /* JADX INFO: renamed from: a */
    public static String m25074a(C5270h c5270h) {
        if (c5270h == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mileage", c5270h.f25743a);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("start", c5270h.f25744b / 100.0f);
            jSONObject2.put("end", c5270h.f25745c / 100.0f);
            jSONObject.put("charge", jSONObject2);
            jSONObject.put("pile", new JSONArray((Collection) c5270h.f25746d));
            jSONObject.put("real_mileage", c5270h.f25750h);
            String str = c5270h.f25747e;
            if (str != null) {
                jSONObject.put("brand_pile", str);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}

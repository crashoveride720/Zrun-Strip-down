package com.baidu.navisdk.model.datastruct;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.c0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4876c0 {

    /* JADX INFO: renamed from: a */
    public String f23069a;

    /* JADX INFO: renamed from: b */
    public String f23070b;

    /* JADX INFO: renamed from: c */
    public int f23071c;

    /* JADX INFO: renamed from: d */
    public long f23072d;

    /* JADX INFO: renamed from: e */
    public long f23073e;

    /* JADX INFO: renamed from: f */
    public int f23074f;

    /* JADX INFO: renamed from: g */
    public String f23075g;

    /* JADX INFO: renamed from: i */
    public String f23077i;

    /* JADX INFO: renamed from: j */
    public String f23078j;

    /* JADX INFO: renamed from: k */
    public String f23079k;

    /* JADX INFO: renamed from: h */
    public int f23076h = -1;

    /* JADX INFO: renamed from: l */
    public int f23080l = 0;

    private C4876c0() {
    }

    /* JADX INFO: renamed from: a */
    public static C4876c0 m22049a(JSONObject jSONObject) {
        C4876c0 c4876c0 = new C4876c0();
        if (jSONObject != null) {
            c4876c0.f23069a = jSONObject.optString("pass_id", "");
            c4876c0.f23070b = jSONObject.optString("plate", "");
            c4876c0.f23071c = jSONObject.optInt("vehicle_type", 1);
            c4876c0.f23072d = jSONObject.optLong("register_date", 0L);
            c4876c0.f23073e = jSONObject.optLong("expire_date", 0L);
            c4876c0.f23074f = jSONObject.optInt("status", 0);
            c4876c0.f23075g = jSONObject.optString("pass_title", "");
            c4876c0.f23076h = jSONObject.optInt("city_id", -1);
            c4876c0.f23077i = jSONObject.optString("city_name", "");
            c4876c0.f23078j = jSONObject.optString("info_ids", "");
            c4876c0.f23079k = jSONObject.optString("limit_rule", "");
        }
        return c4876c0;
    }

    /* JADX INFO: renamed from: b */
    public String m22052b() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j10 = this.f23072d;
        if (jCurrentTimeMillis < j10) {
            return "待生效";
        }
        return (jCurrentTimeMillis <= j10 || jCurrentTimeMillis >= this.f23073e) ? "已过期" : "生效中";
    }

    /* JADX INFO: renamed from: c */
    public boolean m22053c() {
        return !TextUtils.isEmpty(this.f23069a);
    }

    /* JADX INFO: renamed from: d */
    public Bundle m22054d() {
        if (!m22053c()) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("pass_id", this.f23069a);
        bundle.putInt("pass_rule_flag", this.f23080l);
        long j10 = this.f23072d;
        if (j10 != 0 && this.f23073e != 0) {
            bundle.putLong("register_date", j10);
            bundle.putLong("expire_date", this.f23073e);
        }
        int i10 = this.f23076h;
        if (i10 != -1) {
            bundle.putInt("city_id", i10);
        }
        if (!TextUtils.isEmpty(this.f23078j)) {
            bundle.putString("info_ids", this.f23078j);
        }
        if (!TextUtils.isEmpty(this.f23075g)) {
            bundle.putString("pass_title", this.f23075g);
        }
        return bundle;
    }

    public String toString() {
        return "VehiclePassportInfo{id='" + this.f23069a + "', plate='" + this.f23070b + "', vehicleType=" + this.f23071c + ", registerDate=" + this.f23072d + ", expireDate=" + this.f23073e + ", status=" + this.f23074f + ", passportTitle='" + this.f23075g + "', cityId=" + this.f23076h + ", cityName='" + this.f23077i + "', infoIds='" + this.f23078j + "', limitRule='" + this.f23079k + "'}";
    }

    /* JADX INFO: renamed from: a */
    public static C4876c0 m22048a(String str, JSONArray jSONArray) {
        ArrayList<C4876c0> arrayListM22050a = m22050a(jSONArray);
        for (int i10 = 0; i10 < arrayListM22050a.size(); i10++) {
            if (arrayListM22050a.get(i10).f23069a.equals(str)) {
                return arrayListM22050a.get(i10);
            }
        }
        return new C4876c0();
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<C4876c0> m22050a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new ArrayList<>();
        }
        ArrayList<C4876c0> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(m22049a(jSONArray.getJSONObject(i10)));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static C4876c0 m22047a(String str) {
        C4876c0 c4876c0 = new C4876c0();
        c4876c0.f23069a = str;
        return c4876c0;
    }

    /* JADX INFO: renamed from: a */
    public int m22051a() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j10 = this.f23072d;
        if (jCurrentTimeMillis < j10) {
            return 2;
        }
        return (jCurrentTimeMillis <= j10 || jCurrentTimeMillis >= this.f23073e) ? 1 : 3;
    }
}

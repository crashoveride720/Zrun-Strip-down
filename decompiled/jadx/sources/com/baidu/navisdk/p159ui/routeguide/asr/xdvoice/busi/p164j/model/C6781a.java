package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.model.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6781a {

    /* JADX INFO: renamed from: a */
    public String f32112a;

    /* JADX INFO: renamed from: b */
    public String f32113b;

    /* JADX INFO: renamed from: c */
    public String f32114c;

    /* JADX INFO: renamed from: d */
    public a f32115d;

    /* JADX INFO: renamed from: e */
    public String f32116e;

    /* JADX INFO: renamed from: f */
    public String f32117f;

    /* JADX INFO: renamed from: g */
    public String f32118g;

    /* JADX INFO: renamed from: h */
    public String f32119h;

    /* JADX INFO: renamed from: i */
    public String f32120i;

    /* JADX INFO: renamed from: j */
    public String[] f32121j;

    /* JADX INFO: renamed from: k */
    public Integer f32122k;

    /* JADX INFO: renamed from: l */
    public int f32123l;

    /* JADX INFO: renamed from: m */
    public int f32124m;

    /* JADX INFO: renamed from: n */
    public String f32125n;

    /* JADX INFO: renamed from: o */
    public String f32126o;

    /* JADX INFO: renamed from: p */
    public Integer f32127p;

    /* JADX INFO: renamed from: q */
    public String f32128q;

    /* JADX INFO: renamed from: r */
    public Integer f32129r;

    /* JADX INFO: renamed from: s */
    public String f32130s;

    /* JADX INFO: renamed from: t */
    public String f32131t;

    /* JADX INFO: renamed from: u */
    public C4873b f32132u;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.model.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static a m34166a(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a();
                jSONObject.optString("id");
                jSONObject.optString("name");
                return aVar;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6781a m34163a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C6781a c6781a = new C6781a();
            c6781a.f32112a = jSONObject.optString("distance");
            c6781a.f32113b = jSONObject.optString("address");
            c6781a.f32114c = jSONObject.optString("area");
            c6781a.f32115d = a.m34166a(jSONObject.optString("brand_id"));
            c6781a.f32116e = jSONObject.optString("name");
            c6781a.f32117f = jSONObject.optString("street_id");
            c6781a.f32118g = jSONObject.optString(MapItem.KEY_CLICK_TAG);
            c6781a.f32119h = jSONObject.optString("tel");
            c6781a.f32120i = jSONObject.optString("uid");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bubble_contents");
            if (jSONArrayOptJSONArray != null) {
                String[] strArr = new String[jSONArrayOptJSONArray.length()];
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    strArr[i10] = jSONArrayOptJSONArray.getString(i10);
                }
                c6781a.f32121j = strArr;
            }
            c6781a.f32122k = Integer.valueOf(jSONObject.optInt("bubble_patternid"));
            String[] strArrSplit = jSONObject.optString("xy").split(SystemInfoUtil.COMMA);
            Bundle bundleM38260b = C7286r.m38260b(Double.valueOf(strArrSplit[0]).doubleValue(), Double.valueOf(strArrSplit[1]).doubleValue());
            c6781a.f32123l = bundleM38260b.getInt("MCx");
            c6781a.f32124m = bundleM38260b.getInt("MCy");
            c6781a.f32125n = jSONObject.optString("business_time");
            c6781a.f32126o = jSONObject.optString("location");
            c6781a.f32127p = Integer.valueOf(jSONObject.optInt("history_action"));
            c6781a.f32128q = jSONObject.optString("std_tag");
            c6781a.f32129r = Integer.valueOf(jSONObject.optInt("route_dist"));
            c6781a.f32130s = jSONObject.optString("eta");
            c6781a.f32131t = jSONObject.optString("bubble_tag");
            return c6781a;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return "JPoiModel{distance='" + this.f32112a + "', address='" + this.f32113b + "', area='" + this.f32114c + "', brand=" + this.f32115d + ", name='" + this.f32116e + "', streetId='" + this.f32117f + "', tag='" + this.f32118g + "', tel='" + this.f32119h + "', uid='" + this.f32120i + "', bubbleContens=" + Arrays.toString(this.f32121j) + ", bubblePatternid=" + this.f32122k + ", pointX=" + this.f32123l + ", pointY=" + this.f32124m + ", businessTime='" + this.f32125n + "', location='" + this.f32126o + "', historyAction=" + this.f32127p + ", stdTag='" + this.f32128q + "', routeDist=" + this.f32129r + ", eta='" + this.f32130s + "', bubbleTag='" + this.f32131t + "', mapGData=" + this.f32132u + '}';
    }

    /* JADX INFO: renamed from: a */
    public static C6781a m34164a(List<C6781a> list, String str) {
        if (list == null) {
            return null;
        }
        for (C6781a c6781a : list) {
            if (TextUtils.equals(c6781a.f32120i, str)) {
                return c6781a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m34165a(int i10) {
        C4873b c4873b = new C4873b();
        c4873b.f23040a = i10;
        c4873b.m22042b(this.f32122k.intValue());
        c4873b.m22040a(this.f32121j);
        c4873b.f23041b = this.f32120i;
        c4873b.m22037a(new C7505c(this.f32123l, this.f32124m));
        this.f32132u = c4873b;
    }
}

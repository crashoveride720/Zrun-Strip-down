package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6840e {

    /* JADX INFO: renamed from: a */
    private Map<Integer, a> f32479a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m35050a(JSONObject jSONObject, C6840e c6840e, int i10) {
        if (c6840e == null) {
            return;
        }
        try {
            if (jSONObject.has(String.valueOf(i10))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(String.valueOf(i10));
                a aVar = new a();
                aVar.f32480a = jSONObject2.optInt("temp", -1);
                aVar.f32481b = jSONObject2.optInt(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
                c6840e.f32479a.put(Integer.valueOf(i10), aVar);
            }
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHMControlModel", "addItem(), jsonObject = " + jSONObject + " e = " + e10);
            }
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C6840e m35051b() {
        C6840e c6840e = new C6840e();
        c6840e.m35052a().put(1, new a(100, -1));
        c6840e.m35052a().put(2, new a(110, -1));
        c6840e.m35052a().put(3, new a(UMErrorCode.E_UM_BE_NOT_MAINPROCESS, -1));
        return c6840e;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private int f32480a;

        /* JADX INFO: renamed from: b */
        private int f32481b;

        public a(int i10, int i11) {
            this.f32480a = i10;
            this.f32481b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m35055a() {
            return this.f32481b;
        }

        /* JADX INFO: renamed from: b */
        public int m35056b() {
            return this.f32480a;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6840e m35049a(String str) {
        try {
            C6840e c6840e = new C6840e();
            JSONObject jSONObject = new JSONObject(str);
            m35050a(jSONObject, c6840e, 1);
            m35050a(jSONObject, c6840e, 2);
            m35050a(jSONObject, c6840e, 3);
            return c6840e;
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHMControlModel", "parseFromJson(), json = " + str + " e = " + e10);
            }
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<Integer, a> m35052a() {
        return this.f32479a;
    }
}

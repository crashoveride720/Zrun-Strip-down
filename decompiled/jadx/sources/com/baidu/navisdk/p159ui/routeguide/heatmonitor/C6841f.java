package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6841f {

    /* JADX INFO: renamed from: a */
    private EnumC6836a f32482a = EnumC6836a.CLOUND;

    /* JADX INFO: renamed from: b */
    private final a f32483b = new a(this);

    /* JADX INFO: renamed from: c */
    private final Map<Integer, C6842g> f32484c = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C6841f m35057a(String str) {
        try {
            C6841f c6841f = new C6841f();
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject("config");
            if (jSONObject2 != null) {
                c6841f.f32483b.f32485a = jSONObject2.getInt("duration");
                c6841f.f32483b.f32486b = jSONObject2.getInt("min_fps");
                c6841f.f32483b.f32487c = jSONObject2.getInt("space");
                c6841f.f32483b.f32488d = jSONObject2.optInt("record_time", 10);
                c6841f.f32483b.f32489e = jSONObject2.optBoolean("record_high_trace", false);
            }
            m35058a(c6841f, jSONObject, 0);
            m35058a(c6841f, jSONObject, 1);
            m35058a(c6841f, jSONObject, 2);
            m35058a(c6841f, jSONObject, 3);
            return c6841f;
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHMModel", "parseFromJson(), json = " + str + " e = " + e10);
            }
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public EnumC6836a m35061b() {
        return this.f32482a;
    }

    /* JADX INFO: renamed from: c */
    public Map<Integer, C6842g> m35062c() {
        return this.f32484c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.f$a */
    public class a {

        /* JADX INFO: renamed from: a */
        private int f32485a;

        /* JADX INFO: renamed from: b */
        private int f32486b;

        /* JADX INFO: renamed from: c */
        private int f32487c;

        /* JADX INFO: renamed from: d */
        private int f32488d;

        /* JADX INFO: renamed from: e */
        private boolean f32489e;

        public a(C6841f c6841f) {
        }

        /* JADX INFO: renamed from: e */
        public boolean m35072e() {
            return this.f32489e;
        }

        /* JADX INFO: renamed from: b */
        public int m35069b() {
            return this.f32487c;
        }

        /* JADX INFO: renamed from: c */
        public int m35070c() {
            return this.f32486b;
        }

        /* JADX INFO: renamed from: d */
        public int m35071d() {
            return this.f32488d;
        }

        /* JADX INFO: renamed from: a */
        public int m35068a() {
            return this.f32485a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m35058a(C6841f c6841f, JSONObject jSONObject, int i10) {
        if (c6841f == null || jSONObject == null) {
            return;
        }
        try {
            c6841f.f32484c.put(Integer.valueOf(i10), C6842g.m35073a(jSONObject.getString(String.valueOf(i10)), c6841f));
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHMModel", "addState(), jsonObject = " + jSONObject + " e = " + e10);
            }
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public a m35059a() {
        return this.f32483b;
    }

    /* JADX INFO: renamed from: a */
    public void m35060a(EnumC6836a enumC6836a) {
        this.f32482a = enumC6836a;
    }
}

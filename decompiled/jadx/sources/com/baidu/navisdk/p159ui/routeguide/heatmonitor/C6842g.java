package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.g */
/* JADX INFO: loaded from: classes3.dex */
public class C6842g {

    /* JADX INFO: renamed from: a */
    @Deprecated
    private int f32490a;

    /* JADX INFO: renamed from: b */
    private int f32491b;

    /* JADX INFO: renamed from: c */
    private boolean f32492c;

    /* JADX INFO: renamed from: d */
    private int f32493d;

    /* JADX INFO: renamed from: e */
    private int f32494e;

    /* JADX INFO: renamed from: f */
    private int f32495f;

    /* JADX INFO: renamed from: g */
    private int f32496g;

    /* JADX INFO: renamed from: h */
    @Deprecated
    private int f32497h;

    /* JADX INFO: renamed from: k */
    private int f32500k;

    /* JADX INFO: renamed from: l */
    private boolean f32501l;

    /* JADX INFO: renamed from: m */
    private int f32502m;

    /* JADX INFO: renamed from: n */
    private int f32503n;

    /* JADX INFO: renamed from: o */
    private int f32504o;

    /* JADX INFO: renamed from: p */
    private long f32505p;

    /* JADX INFO: renamed from: i */
    private int f32498i = -1;

    /* JADX INFO: renamed from: j */
    private int f32499j = -1;

    /* JADX INFO: renamed from: q */
    private int f32506q = -1;

    /* JADX INFO: renamed from: a */
    public static C6842g m35073a(String str, C6841f c6841f) {
        try {
            C6842g c6842g = new C6842g();
            JSONObject jSONObject = new JSONObject(str);
            c6842g.f32491b = jSONObject.optInt("disable_detector", -1);
            c6842g.f32492c = jSONObject.optBoolean("disable_vdr", false);
            c6842g.f32493d = jSONObject.optInt("disable_asr", -1);
            c6842g.f32494e = jSONObject.optInt("disable_poi", -1);
            c6842g.f32495f = jSONObject.optInt("link_road", -1);
            c6842g.f32496g = jSONObject.optInt("fps", -1);
            c6842g.f32498i = jSONObject.optInt("hd_fps", -1);
            c6842g.f32499j = jSONObject.optInt("hd_native_fps", -1);
            c6842g.f32500k = jSONObject.optInt("disable_animation", -1);
            c6842g.f32501l = jSONObject.optBoolean("switch_voice", false);
            c6842g.f32504o = jSONObject.optInt("expand_hide_type", -1);
            c6842g.f32505p = jSONObject.optLong("diy_model", -1L);
            c6842g.f32502m = c6841f.m35059a().m35071d();
            c6842g.f32503n = jSONObject.optInt("avoid_expand", -1);
            c6842g.f32506q = jSONObject.optInt("nhd_fps", -1);
            return c6842g;
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
            if (!enumC7268i.m38120d()) {
                return null;
            }
            enumC7268i.m38122e("RGHMSateModel", "parseFormJson() error, json = " + str + " e = " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m35075b() {
        return this.f32493d;
    }

    /* JADX INFO: renamed from: c */
    public int m35076c() {
        return this.f32500k;
    }

    /* JADX INFO: renamed from: d */
    public int m35077d() {
        return this.f32491b;
    }

    /* JADX INFO: renamed from: e */
    public int m35078e() {
        return this.f32494e;
    }

    /* JADX INFO: renamed from: f */
    public long m35079f() {
        return this.f32505p;
    }

    /* JADX INFO: renamed from: g */
    public int m35080g() {
        return this.f32504o;
    }

    /* JADX INFO: renamed from: h */
    public int m35081h() {
        return this.f32498i;
    }

    /* JADX INFO: renamed from: i */
    public int m35082i() {
        return this.f32499j;
    }

    /* JADX INFO: renamed from: j */
    public int m35083j() {
        return this.f32495f;
    }

    /* JADX INFO: renamed from: k */
    public int m35084k() {
        return this.f32496g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m35085l() {
        return this.f32492c;
    }

    public String toString() {
        return "RGHMSateConfigModel{disableScale=" + this.f32490a + ", disableDetector=" + this.f32491b + ", disableVDR=" + this.f32492c + ", disableASR=" + this.f32493d + ", disablePoi=" + this.f32494e + ", linkRoad=" + this.f32495f + ", mapFPS=" + this.f32496g + ", nativeFPS=" + this.f32497h + ", disableAni=" + this.f32500k + ", switchVoice=" + this.f32501l + ", recordTime=" + this.f32502m + ", avoidExpand=" + this.f32503n + ", nhdMapFps=" + this.f32506q + '}';
    }

    /* JADX INFO: renamed from: a */
    public int m35074a() {
        return this.f32503n;
    }
}

package com.baidu.navisdk.module.pronavi.model;

import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.model.service.C4928a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.json.JSONObject;
import p687vo.C19614g0;
import p743y0.C20363a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5249e implements Serializable {

    /* JADX INFO: renamed from: x */
    public static final a f25609x = new a(null);

    /* JADX INFO: renamed from: a */
    private String f25610a;

    /* JADX INFO: renamed from: b */
    private String f25611b;

    /* JADX INFO: renamed from: c */
    private String f25612c;

    /* JADX INFO: renamed from: d */
    private C5251g f25613d;

    /* JADX INFO: renamed from: e */
    private int f25614e;

    /* JADX INFO: renamed from: f */
    private String f25615f;

    /* JADX INFO: renamed from: g */
    private int f25616g;

    /* JADX INFO: renamed from: h */
    private int f25617h;

    /* JADX INFO: renamed from: j */
    private boolean f25619j;

    /* JADX INFO: renamed from: k */
    private boolean f25620k;

    /* JADX INFO: renamed from: l */
    private String f25621l;

    /* JADX INFO: renamed from: m */
    private String f25622m;

    /* JADX INFO: renamed from: n */
    private String f25623n;

    /* JADX INFO: renamed from: o */
    private int f25624o;

    /* JADX INFO: renamed from: p */
    private String f25625p;

    /* JADX INFO: renamed from: q */
    private String f25626q;

    /* JADX INFO: renamed from: r */
    private int f25627r;

    /* JADX INFO: renamed from: s */
    private GeoPoint f25628s;

    /* JADX INFO: renamed from: t */
    private C4928a f25629t;

    /* JADX INFO: renamed from: u */
    private boolean f25630u;

    /* JADX INFO: renamed from: v */
    private String f25631v;

    /* JADX INFO: renamed from: i */
    private final List<Integer> f25618i = new ArrayList();

    /* JADX INFO: renamed from: w */
    private final Map<String, Object> f25632w = new C20363a();

    /* JADX INFO: renamed from: h */
    public static final String m24845h(int i10) {
        return f25609x.m24895a(i10);
    }

    /* JADX INFO: renamed from: x */
    private final void m24846x() {
        StringBuilder sb2 = new StringBuilder();
        this.f25626q = C7283p0.m38212a(this.f25627r, sb2);
        if (sb2.length() > 1 && sb2.charAt(sb2.length() - 1) == '0' && sb2.charAt(sb2.length() - 2) == '.') {
            this.f25625p = sb2.substring(0, sb2.length() - 2);
        } else {
            this.f25625p = sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24853a(List<Integer> list) {
        this.f25618i.clear();
        List<Integer> list2 = this.f25618i;
        list.getClass();
        list2.addAll(list);
    }

    /* JADX INFO: renamed from: b */
    public final void m24856b(String str) {
        this.f25612c = str;
        this.f25613d = C5251g.f25637f.m24942a(str);
    }

    /* JADX INFO: renamed from: c */
    public final C5251g m24860c() {
        return this.f25613d;
    }

    /* JADX INFO: renamed from: d */
    public final void m24865d(int i10) {
        this.f25617h = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m24868e(int i10) {
        this.f25627r = i10;
        m24846x();
    }

    /* JADX INFO: renamed from: f */
    public final void m24872f(String str) {
        this.f25610a = str;
    }

    /* JADX INFO: renamed from: g */
    public final void m24874g(int i10) {
        this.f25614e = i10;
    }

    /* JADX INFO: renamed from: i */
    public final String m24878i() {
        return this.f25610a;
    }

    /* JADX INFO: renamed from: j */
    public final String m24880j() {
        return this.f25615f;
    }

    /* JADX INFO: renamed from: k */
    public final String m24881k() {
        return this.f25631v;
    }

    /* JADX INFO: renamed from: l */
    public final GeoPoint m24882l() {
        return this.f25628s;
    }

    /* JADX INFO: renamed from: m */
    public final int m24883m() {
        return this.f25627r;
    }

    /* JADX INFO: renamed from: n */
    public final String m24884n() {
        return C15526s.m79938b("km", this.f25626q) ? "公里" : "米";
    }

    /* JADX INFO: renamed from: o */
    public final String m24885o() {
        return this.f25625p;
    }

    /* JADX INFO: renamed from: p */
    public final String m24886p() {
        return this.f25626q;
    }

    /* JADX INFO: renamed from: q */
    public final List<Integer> m24887q() {
        return this.f25618i;
    }

    /* JADX INFO: renamed from: r */
    public final int m24888r() {
        return this.f25616g;
    }

    /* JADX INFO: renamed from: s */
    public final int m24889s() {
        return this.f25614e;
    }

    /* JADX INFO: renamed from: t */
    public final String m24890t() {
        return this.f25611b;
    }

    public String toString() {
        return "BNServiceAreaBean(id=" + this.f25610a + ", uid=" + this.f25611b + ", dynaJson=" + this.f25612c + ", dynaBean=" + this.f25613d + ", type=" + this.f25614e + ", name=" + this.f25615f + ", subType=" + this.f25616g + ", buttonType=" + this.f25617h + ", mServiceAreaSubType=" + this.f25618i + ", serviceAreaType=" + m24887q() + ", isSubscribed=" + this.f25619j + ", isApproachNode=" + this.f25620k + ", exitIDName=" + this.f25621l + ", exitDrName=" + this.f25622m + ", exitRoadName=" + this.f25623n + ", addDist=" + this.f25624o + ", remainDistStr=" + this.f25625p + ", remainDistUnitKm=" + this.f25626q + ", mRemainDist=" + this.f25627r + ", point=" + this.f25628s + ", gasInfo=" + this.f25629t + ", isParkingAvailable=" + this.f25630u + ", parkingLotUid=" + this.f25631v + ", mExtraData=" + this.f25632w + ", remainDistChinaUnit='" + m24884n() + "', remainDist=" + m24883m() + ", dynaInfoJson=" + m24864d() + ')';
    }

    /* JADX INFO: renamed from: u */
    public final boolean m24891u() {
        return this.f25620k;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m24892v() {
        return this.f25630u;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m24893w() {
        return this.f25619j;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5249e m24894a(JSONObject jSONObject) {
            jSONObject.getClass();
            C5249e c5249e = new C5249e();
            c5249e.m24872f(jSONObject.optString("id", null));
            c5249e.m24879i(jSONObject.optString("uid", null));
            c5249e.m24874g(jSONObject.optInt("type", 0));
            c5249e.m24875g(jSONObject.optString("name", null));
            c5249e.m24871f(jSONObject.optInt("subType", 0));
            c5249e.m24865d(jSONObject.optInt("buttonType", 0));
            c5249e.m24863c(jSONObject.optBoolean("isSubscribed", false));
            c5249e.m24866d(jSONObject.optString("exitIDName", null));
            c5249e.m24862c(jSONObject.optString("exitDrName", null));
            c5249e.m24869e(jSONObject.optString("exitRoadName", null));
            c5249e.m24861c(jSONObject.optInt("addDist", 0));
            c5249e.m24868e(jSONObject.optInt("remainDist", 0));
            String strOptString = jSONObject.optString("gasInfo");
            if (strOptString != null && !C19614g0.m93923o0(strOptString)) {
                c5249e.m24851a(C4928a.f23653e.m22539a(new JSONObject(strOptString)));
            }
            c5249e.m24858b(jSONObject.optBoolean("isParkingAvailable", false));
            c5249e.m24877h(jSONObject.optString("parkingLotUid"));
            c5249e.m24856b(jSONObject.optString("dynaInfo"));
            return c5249e;
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final String m24895a(int i10) {
            if (i10 == 1) {
                return "加油";
            }
            if (i10 == 2) {
                return "充电";
            }
            if (i10 == 4) {
                return "充气";
            }
            if (i10 == 8) {
                return "停车";
            }
            if (i10 == 16) {
                return "汽修";
            }
            if (i10 == 32) {
                return IBNRouteResultManager.NearbySearchKeyword.Restaurant;
            }
            if (i10 == 64) {
                return "卫生间";
            }
            if (i10 == 128) {
                return "超市购物";
            }
            if (i10 != 256) {
                return null;
            }
            return "休闲娱乐";
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24863c(boolean z10) {
        this.f25619j = z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m24866d(String str) {
        this.f25621l = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m24871f(int i10) {
        this.f25616g = i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m24875g(String str) {
        this.f25615f = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m24879i(String str) {
        this.f25611b = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m24862c(String str) {
        this.f25622m = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m24864d() {
        return this.f25612c;
    }

    /* JADX INFO: renamed from: f */
    public final String m24870f() {
        return this.f25621l;
    }

    /* JADX INFO: renamed from: g */
    public final String m24873g() {
        return this.f25623n;
    }

    /* JADX INFO: renamed from: c */
    public final void m24861c(int i10) {
        this.f25624o = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m24869e(String str) {
        this.f25623n = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m24867e() {
        return this.f25622m;
    }

    /* JADX INFO: renamed from: h */
    public final C4928a m24876h() {
        return this.f25629t;
    }

    /* JADX INFO: renamed from: h */
    public final void m24877h(String str) {
        this.f25631v = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m24858b(boolean z10) {
        this.f25630u = z10;
    }

    /* JADX INFO: renamed from: b */
    public final int m24855b() {
        return this.f25617h;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24859b(int i10) {
        return this.f25618i.contains(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m24854a(boolean z10) {
        this.f25620k = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m24857b(String str, Object obj) {
        str.getClass();
        this.f25632w.put(str, obj);
    }

    /* JADX INFO: renamed from: a */
    public final int m24847a() {
        return this.f25624o;
    }

    /* JADX INFO: renamed from: a */
    public final void m24852a(GeoPoint geoPoint) {
        this.f25628s = geoPoint;
    }

    /* JADX INFO: renamed from: a */
    public final void m24851a(C4928a c4928a) {
        this.f25629t = c4928a;
    }

    /* JADX INFO: renamed from: a */
    public final void m24850a(int i10) {
        this.f25627r = this.f25624o - i10;
        m24846x();
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m24848a(String str) {
        str.getClass();
        return (T) m24849a(str, null);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m24849a(String str, T t10) {
        str.getClass();
        T t11 = (T) this.f25632w.get(str);
        return t11 == null ? t10 : t11;
    }
}

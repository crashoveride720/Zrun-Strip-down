package com.zijun.zrun.p266ui.device.altitude;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.mapapi.http.HttpClient;
import com.zijun.voicelib.llm.LlmConfig;
import fo.C13782b;
import fo.InterfaceC13781a;
import im.C14663a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p583qj.C17709h;
import p610rk.C18158g;
import p610rk.InterfaceC18153b;
import p610rk.InterfaceC18157f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12405a extends C1637f {

    /* JADX INFO: renamed from: H */
    public static final a f69926H = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<String> f69927A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<String> f69928B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<b> f69929C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<b> f69930D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2057v<c> f69931E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2021a0<c> f69932F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC18153b f69933G;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<Double> f69934s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<Double> f69935t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Double> f69936u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Double> f69937v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Float> f69938w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Float> f69939x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Float> f69940y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Float> f69941z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$b */
    public enum b {
        IDLE,
        LOADING,
        SUCCESS,
        ERROR;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f69947f = C13782b.m73170a(m67320a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeViewModel$loadAltitudeAndPressure$1", m71961f = "AltitudeViewModel.kt", m71962l = {90}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69949h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$d$a */
        public static final class a implements InterfaceC18157f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12405a f69951a;

            public a(C12405a c12405a) {
                this.f69951a = c12405a;
            }

            @Override // p610rk.InterfaceC18157f
            /* JADX INFO: renamed from: a */
            public void mo67323a(C18158g c18158g) {
                c18158g.getClass();
                this.f69951a.m67317d0(c18158g);
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12405a.this.new d(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69949h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC18153b interfaceC18153b = C12405a.this.f69933G;
                if (interfaceC18153b != null && interfaceC18153b.isAvailable()) {
                    C12405a.this.f69929C.setValue(b.LOADING);
                    C12405a.this.f69933G.requestLocation(new a(C12405a.this));
                    C15836a.f84054a.m80962q(C12405a.this.m8338O()).mo80953a("开始定位...", new Object[0]);
                    return C20221e0.f100007a;
                }
                C12405a.this.f69929C.setValue(b.ERROR);
                InterfaceC2057v interfaceC2057v = C12405a.this.f69931E;
                c.a aVar = new c.a("百度定位服务未启用");
                this.f69949h = 1;
                if (interfaceC2057v.emit(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(C12405a.this.m8338O()).mo80954b("定位服务不可用", new Object[0]);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeViewModel$setLocationError$1", m71961f = "AltitudeViewModel.kt", m71962l = {153}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69952h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f69954j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f69954j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12405a.this.new e(this.f69954j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69952h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12405a.this.f69931E;
                c.a aVar = new c.a(this.f69954j);
                this.f69952h = 1;
                if (interfaceC2057v.emit(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12405a() {
        Double dValueOf = Double.valueOf(0.0d);
        InterfaceC2058w<Double> interfaceC2058wM8759a = C2045m0.m8759a(dValueOf);
        this.f69934s = interfaceC2058wM8759a;
        this.f69935t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Double> interfaceC2058wM8759a2 = C2045m0.m8759a(dValueOf);
        this.f69936u = interfaceC2058wM8759a2;
        this.f69937v = C2030f.m8696b(interfaceC2058wM8759a2);
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        InterfaceC2058w<Float> interfaceC2058wM8759a3 = C2045m0.m8759a(fValueOf);
        this.f69938w = interfaceC2058wM8759a3;
        this.f69939x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Float> interfaceC2058wM8759a4 = C2045m0.m8759a(fValueOf);
        this.f69940y = interfaceC2058wM8759a4;
        this.f69941z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<String> interfaceC2058wM8759a5 = C2045m0.m8759a("");
        this.f69927A = interfaceC2058wM8759a5;
        this.f69928B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<b> interfaceC2058wM8759a6 = C2045m0.m8759a(b.IDLE);
        this.f69929C = interfaceC2058wM8759a6;
        this.f69930D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2057v<c> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f69931E = interfaceC2057vM8675a;
        this.f69932F = C2030f.m8695a(interfaceC2057vM8675a);
        this.f69933G = (InterfaceC18153b) C17709h.m86337d(InterfaceC18153b.class, new Object[0]);
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ float m67309W(C12405a c12405a, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 1013.25f;
        }
        return c12405a.m67310V(f10, f11);
    }

    /* JADX INFO: renamed from: V */
    public final float m67310V(float f10, float f11) {
        double d10;
        double dPow;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            double d11 = 1.0d - (((double) f10) / 44330.0d);
            d10 = f11;
            dPow = Math.pow(d11, 5.255d);
        } else {
            double d12 = 1.0d - (((double) f10) / 44330.0d);
            d10 = f11;
            dPow = Math.pow(d12, 5.255d);
        }
        return (float) (d10 * dPow);
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC2041k0<Float> m67311X() {
        return this.f69939x;
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC2041k0<String> m67312Y() {
        return this.f69928B;
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC2041k0<Double> m67313Z() {
        return this.f69935t;
    }

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2041k0<b> m67314a0() {
        return this.f69930D;
    }

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2041k0<Double> m67315b0() {
        return this.f69937v;
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC2041k0<Float> m67316c0() {
        return this.f69941z;
    }

    public final void cleanup() {
        C15836a.f84054a.m80962q(m8338O()).mo80953a("资源清理完成", new Object[0]);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m67317d0(C18158g c18158g) {
        if (!c18158g.m88472g()) {
            C15836a.f84054a.m80962q(m8338O()).mo80954b("定位失败: " + c18158g.m88469d(), new Object[0]);
            m67319f0(c18158g.m88469d());
            return;
        }
        this.f69934s.setValue(Double.valueOf(c18158g.m88470e()));
        this.f69936u.setValue(Double.valueOf(c18158g.m88471f()));
        float fM76312b = C14663a.f80205a.m76312b((float) c18158g.m88467b(), c18158g.m88470e(), c18158g.m88471f());
        this.f69938w.setValue(Float.valueOf(fM76312b));
        float fM67309W = m67309W(this, fM76312b, LlmConfig.TEMPERATURE_MIN, 2, null);
        this.f69940y.setValue(Float.valueOf(fM67309W));
        String strM88468c = c18158g.m88468c();
        if (strM88468c.length() <= 0) {
            strM88468c = null;
        }
        if (strM88468c == null) {
            String strM88466a = c18158g.m88466a();
            String str = strM88466a.length() > 0 ? strM88466a : null;
            strM88468c = str == null ? HttpClient.ENDFLAG : str;
        }
        this.f69927A.setValue(strM88468c);
        this.f69929C.setValue(b.SUCCESS);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("定位成功: lat=" + c18158g.m88470e() + ", lng=" + c18158g.m88471f() + ", altitude=" + fM76312b + "m, pressure=" + fM67309W + "hPa, city=" + strM88468c, new Object[0]);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m67318e0() {
        m8339P(new d(null));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m67319f0(String str) {
        this.f69929C.setValue(b.ERROR);
        InterfaceC2058w<Double> interfaceC2058w = this.f69934s;
        Double dValueOf = Double.valueOf(0.0d);
        interfaceC2058w.setValue(dValueOf);
        this.f69936u.setValue(dValueOf);
        InterfaceC2058w<Float> interfaceC2058w2 = this.f69938w;
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        interfaceC2058w2.setValue(fValueOf);
        this.f69940y.setValue(fValueOf);
        this.f69927A.setValue(HttpClient.ENDFLAG);
        m8339P(new e(str, null));
        C15836a.f84054a.m80962q(m8338O()).mo80954b("定位错误: " + str, new Object[0]);
    }

    public final InterfaceC2021a0<c> getUiEvents() {
        return this.f69932F;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.a$c$a */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            public final String f69948a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(null);
                str.getClass();
                this.f69948a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m67321a() {
                return this.f69948a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && C15526s.m79938b(this.f69948a, ((a) obj).f69948a);
            }

            public int hashCode() {
                return this.f69948a.hashCode();
            }

            public String toString() {
                return "ShowError(message=" + this.f69948a + ")";
            }
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }
    }
}

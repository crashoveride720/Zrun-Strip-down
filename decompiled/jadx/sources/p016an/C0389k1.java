package p016an;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.AbstractC2273l0;
import cm.C2276m0;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.model.WeatherResponse;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import nl.C16498a0;
import nl.C16500b0;
import nl.C16501c;
import nl.C16503d;
import nl.C16507f;
import nl.C16508g;
import nl.C16515n;
import nl.C16519r;
import nl.C16523v;
import nl.C16524w;
import nl.C16526y;
import nl.C16527z;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p512oa.C16731a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p663ul.C19108l;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;
import p789zl.C21328y0;
import to.C18912h;
import zm.C21339e;

/* JADX INFO: renamed from: an.k1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0389k1 extends C1637f {

    /* JADX INFO: renamed from: H */
    public static final s f1364H = new s(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2041k0<WeatherResponse.C12371b> f1365A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2058w<Integer> f1366B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2041k0<Integer> f1367C;

    /* JADX INFO: renamed from: D */
    public final List<Object> f1368D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2041k0<Integer> f1369E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Integer> f1370F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2041k0<v> f1371G;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<t> f1372s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<Date> f1373t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<Date> f1374u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2057v<u> f1375v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2021a0<u> f1376w;

    /* JADX INFO: renamed from: x */
    public final C19108l f1377x;

    /* JADX INFO: renamed from: y */
    public String f1378y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2058w<WeatherResponse.C12371b> f1379z;

    /* JADX INFO: renamed from: an.k1$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$10", m71961f = "HomeViewModel.kt", m71962l = {140}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1380h;

        /* JADX INFO: renamed from: an.k1$a$a, reason: collision with other inner class name */
        public static final class C21395a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1382a;

            public C21395a(C0389k1 c0389k1) {
                this.f1382a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1382a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, null, c16508g, null, null, null, null, null, 64511, null)));
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1380h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16508g> interfaceC2026dM1438k0 = C0389k1.this.m1438k0();
                C21395a c21395a = new C21395a(C0389k1.this);
                this.f1380h = 1;
                if (interfaceC2026dM1438k0.mo1397a(c21395a, this) == objM10689f) {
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
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$a0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryMet$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class a0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16519r>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1383h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1384i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1385j;

        public a0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1383h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1384i;
                Object obj2 = this.f1385j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16519r> interfaceC2026dMo81950b = C17726d0.f90531a.m86442b().mo66947u().mo81950b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1384i = C13441l.m71974a(interfaceC2028e);
                this.f1385j = C13441l.m71974a(obj2);
                this.f1383h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81950b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16519r> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            a0 a0Var = new a0(interfaceC2014e);
            a0Var.f1384i = interfaceC2028e;
            a0Var.f1385j = date;
            return a0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$11", m71961f = "HomeViewModel.kt", m71962l = {141}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1386h;

        /* JADX INFO: renamed from: an.k1$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1388a;

            public a(C0389k1 c0389k1) {
                this.f1388a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1388a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, null, null, c16507f, null, null, null, null, 63487, null)));
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1386h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16507f> interfaceC2026dM1437j0 = C0389k1.this.m1437j0();
                a aVar = new a(C0389k1.this);
                this.f1386h = 1;
                if (interfaceC2026dM1437j0.mo1397a(aVar, this) == objM10689f) {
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
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$b0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$querySport$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class b0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16524w>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1389h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1390i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1391j;

        public b0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1389h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1390i;
                Object obj2 = this.f1391j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16524w> interfaceC2026dMo81714b = C17726d0.f90531a.m86442b().mo66952z().mo81714b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1390i = C13441l.m71974a(interfaceC2028e);
                this.f1391j = C13441l.m71974a(obj2);
                this.f1389h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81714b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16524w> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            b0 b0Var = new b0(interfaceC2014e);
            b0Var.f1390i = interfaceC2028e;
            b0Var.f1391j = date;
            return b0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$12", m71961f = "HomeViewModel.kt", m71962l = {142}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1392h;

        /* JADX INFO: renamed from: an.k1$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1394a;

            public a(C0389k1 c0389k1) {
                this.f1394a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1394a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, null, null, null, c16500b0, null, null, null, 61439, null)));
                return C20221e0.f100007a;
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new c(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1392h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16500b0> interfaceC2026dM1446s0 = C0389k1.this.m1446s0();
                a aVar = new a(C0389k1.this);
                this.f1392h = 1;
                if (interfaceC2026dM1446s0.mo1397a(aVar, this) == objM10689f) {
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
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$c0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryStress$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class c0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16527z>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1395h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1396i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1397j;

        public c0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1395h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1396i;
                Object obj2 = this.f1397j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16527z> interfaceC2026dMo81824b = C17726d0.f90531a.m86442b().mo66925C().mo81824b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1396i = C13441l.m71974a(interfaceC2028e);
                this.f1397j = C13441l.m71974a(obj2);
                this.f1395h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81824b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16527z> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            c0 c0Var = new c0(interfaceC2014e);
            c0Var.f1396i = interfaceC2028e;
            c0Var.f1397j = date;
            return c0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$13", m71961f = "HomeViewModel.kt", m71962l = {143}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1398h;

        /* JADX INFO: renamed from: an.k1$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1400a;

            public a(C0389k1 c0389k1) {
                this.f1400a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1400a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, c16519r, null, null, 57343, null)));
                return C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new d(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1398h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16519r> interfaceC2026dM1439l0 = C0389k1.this.m1439l0();
                a aVar = new a(C0389k1.this);
                this.f1398h = 1;
                if (interfaceC2026dM1439l0.mo1397a(aVar, this) == objM10689f) {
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
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$d0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryTemp$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class d0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16498a0>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1401h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1402i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1403j;

        public d0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1401h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1402i;
                Object obj2 = this.f1403j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16498a0> interfaceC2026dMo81847b = C17726d0.f90531a.m86442b().mo66926D().mo81847b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1402i = C13441l.m71974a(interfaceC2028e);
                this.f1403j = C13441l.m71974a(obj2);
                this.f1401h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81847b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16498a0> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            d0 d0Var = new d0(interfaceC2014e);
            d0Var.f1402i = interfaceC2028e;
            d0Var.f1403j = date;
            return d0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$14", m71961f = "HomeViewModel.kt", m71962l = {144}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1404h;

        /* JADX INFO: renamed from: an.k1$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1406a;

            public a(C0389k1 c0389k1) {
                this.f1406a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16527z c16527z, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1406a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, c16527z, null, 49151, null)));
                return C20221e0.f100007a;
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new e(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1404h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16527z> interfaceC2026dM1441n0 = C0389k1.this.m1441n0();
                a aVar = new a(C0389k1.this);
                this.f1404h = 1;
                if (interfaceC2026dM1441n0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: an.k1$e0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryTodayBo$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class e0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16501c>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1407h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1408i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1409j;

        public e0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1407h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1408i;
                Object obj2 = this.f1409j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16501c> interfaceC2026dMo82000b = C17726d0.f90531a.m86442b().mo66936j().mo82000b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1408i = C13441l.m71974a(interfaceC2028e);
                this.f1409j = C13441l.m71974a(obj2);
                this.f1407h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo82000b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16501c> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            e0 e0Var = new e0(interfaceC2014e);
            e0Var.f1408i = interfaceC2028e;
            e0Var.f1409j = date;
            return e0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$15", m71961f = "HomeViewModel.kt", m71962l = {145}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1410h;

        /* JADX INFO: renamed from: an.k1$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1412a;

            public a(C0389k1 c0389k1) {
                this.f1412a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public final Object m1470a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1412a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, i10, null, null, null, null, null, null, null, null, null, null, null, 65519, null)));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m1470a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new f(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1410h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d interfaceC2026dM1452y0 = C0389k1.this.m1452y0();
                a aVar = new a(C0389k1.this);
                this.f1410h = 1;
                if (interfaceC2026dM1452y0.mo1397a(aVar, this) == objM10689f) {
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
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$f0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryTodayBp$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class f0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16503d>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1413h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1414i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1415j;

        public f0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1413h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1414i;
                Object obj2 = this.f1415j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16503d> interfaceC2026dMo81774b = C17726d0.f90531a.m86442b().mo66937k().mo81774b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1414i = C13441l.m71974a(interfaceC2028e);
                this.f1415j = C13441l.m71974a(obj2);
                this.f1413h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81774b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16503d> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            f0 f0Var = new f0(interfaceC2014e);
            f0Var.f1414i = interfaceC2028e;
            f0Var.f1415j = date;
            return f0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$16", m71961f = "HomeViewModel.kt", m71962l = {149}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1416h;

        /* JADX INFO: renamed from: an.k1$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1418a;

            public a(C0389k1 c0389k1) {
                this.f1418a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(WeatherResponse.C12371b c12371b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                if (c12371b.m67129d() != -1) {
                    InterfaceC2058w interfaceC2058w = this.f1418a.f1372s;
                    C0389k1 c0389k1 = this.f1418a;
                    do {
                        value = interfaceC2058w.getValue();
                    } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, c0389k1.m1430c0(c12371b.m67129d()), (int) c12371b.m67126a(), 0, null, null, null, null, null, null, null, null, null, null, null, 65523, null)));
                }
                return C20221e0.f100007a;
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new g(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1416h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2058w interfaceC2058w = C0389k1.this.f1379z;
                a aVar = new a(C0389k1.this);
                this.f1416h = 1;
                if (interfaceC2058w.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$g0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryTodayHr$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class g0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16515n>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1419h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1420i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1421j;

        public g0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1419h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1420i;
                Object obj2 = this.f1421j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16515n> interfaceC2026dMo81941b = C17726d0.f90531a.m86442b().mo66944r().mo81941b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1420i = C13441l.m71974a(interfaceC2028e);
                this.f1421j = C13441l.m71974a(obj2);
                this.f1419h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81941b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16515n> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            g0 g0Var = new g0(interfaceC2014e);
            g0Var.f1420i = interfaceC2028e;
            g0Var.f1421j = date;
            return g0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$17", m71961f = "HomeViewModel.kt", m71962l = {Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1422h;

        /* JADX INFO: renamed from: an.k1$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1424a;

            public a(C0389k1 c0389k1) {
                this.f1424a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public final Object m1476a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                if (i10 == C17762r.f90892k1.m86960c()) {
                    this.f1424a.m1428A0();
                    InterfaceC2058w interfaceC2058w = this.f1424a.f1372s;
                    C0389k1 c0389k1 = this.f1424a;
                    do {
                        value = interfaceC2058w.getValue();
                    } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, c0389k1.m1433f0(), 32767, null)));
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m1476a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new h(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1422h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M1431d0 = C0389k1.this.m1431d0();
                a aVar = new a(C0389k1.this);
                this.f1422h = 1;
                if (interfaceC2041k0M1431d0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$h0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryUricAcid$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class h0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16500b0>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1425h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1426i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1427j;

        public h0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1425h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1426i;
                Object obj2 = this.f1427j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16500b0> interfaceC2026dMo82016b = C17726d0.f90531a.m86442b().mo66927E().mo82016b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1426i = C13441l.m71974a(interfaceC2028e);
                this.f1427j = C13441l.m71974a(obj2);
                this.f1425h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo82016b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16500b0> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            h0 h0Var = new h0(interfaceC2014e);
            h0Var.f1426i = interfaceC2028e;
            h0Var.f1427j = date;
            return h0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$19", m71961f = "HomeViewModel.kt", m71962l = {176}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1428h;

        /* JADX INFO: renamed from: an.k1$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1430a;

            public a(C0389k1 c0389k1) {
                this.f1430a = c0389k1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC2273l0 abstractC2273l0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objEmit;
                u uVarM1498a = C0389k1.f1364H.m1498a(abstractC2273l0);
                return (uVarM1498a == null || (objEmit = this.f1430a.f1375v.emit(uVarM1498a, interfaceC2014e)) != C2524c.m10689f()) ? C20221e0.f100007a : objEmit;
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new i(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1428h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<AbstractC2273l0> interfaceC2021a0M86844X1 = C17762r.f90892k1.m86958a().m86844X1();
                a aVar = new a(C0389k1.this);
                this.f1428h = 1;
                if (interfaceC2021a0M86844X1.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$i0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$requestWeather$1", m71961f = "HomeViewModel.kt", m71962l = {683}, m71963m = "invokeSuspend")
    public static final class i0 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1431h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2276m0 f1433j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(C2276m0 c2276m0, InterfaceC2014e<? super i0> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f1433j = c2276m0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new i0(this.f1433j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i0) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            i0 i0Var;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1431h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C19108l c19108l = C0389k1.this.f1377x;
                double dM9509b = this.f1433j.m9509b();
                double dM9510c = this.f1433j.m9510c();
                this.f1431h = 1;
                i0Var = this;
                obj = c19108l.m92545b(dM9509b, dM9510c, i0Var);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                i0Var = this;
            }
            WeatherResponse weatherResponse = (WeatherResponse) obj;
            C15836a.f84054a.m80962q(C0389k1.this.m8338O()).mo80953a("天气数据：" + weatherResponse, new Object[0]);
            C0389k1.this.m1451x0(weatherResponse.m67122e());
            if (!weatherResponse.m67121d().isEmpty()) {
                C0389k1.this.f1379z.setValue(C20771a0.m97532X(weatherResponse.m67121d()));
                String strM9508a = i0Var.f1433j.m9508a();
                if (strM9508a == null) {
                    strM9508a = "";
                }
                C17762r.f90892k1.m86958a().m86801K3(strM9508a, weatherResponse);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: an.k1$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$1", m71961f = "HomeViewModel.kt", m71962l = {117}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1434h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new j(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1434h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C0389k1 c0389k1 = C0389k1.this;
                this.f1434h = 1;
                if (c0389k1.m1453z0(this) == objM10689f) {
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
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$j0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$sleepFlow$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class j0 extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super Integer>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1436h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1437i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1438j;

        public j0(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1436h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1437i;
                Object obj2 = this.f1438j;
                Date date = (Date) obj2;
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                String str = strM99174n == null ? "" : strM99174n;
                C20232n<Long, Long> c20232nM99346l = C21318t0.f103244a.m99346l(date);
                k0 k0Var = new k0(C17726d0.f90531a.m86442b().mo66951y().mo82064e(str, c20232nM99346l.m95606a().longValue(), c20232nM99346l.m95607b().longValue()));
                this.f1437i = C13441l.m71974a(interfaceC2028e);
                this.f1438j = C13441l.m71974a(obj2);
                this.f1436h = 1;
                if (C2030f.m8710p(interfaceC2028e, k0Var, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super Integer> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            j0 j0Var = new j0(interfaceC2014e);
            j0Var.f1437i = interfaceC2028e;
            j0Var.f1438j = date;
            return j0Var.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$2", m71961f = "HomeViewModel.kt", m71962l = {UMErrorCode.E_UM_BE_EMPTY_URL_PATH}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1439h;

        /* JADX INFO: renamed from: an.k1$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1441a;

            public a(C0389k1 c0389k1) {
                this.f1441a = c0389k1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2276m0 c2276m0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f1441a.m8338O()).mo80953a("locationInfo 收到值: " + c2276m0, new Object[0]);
                this.f1441a.m1450w0(c2276m0);
                return C20221e0.f100007a;
            }
        }

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new k(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1439h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2276m0> interfaceC2021a0M86848Y1 = C17762r.f90892k1.m86958a().m86848Y1();
                a aVar = new a(C0389k1.this);
                this.f1439h = 1;
                if (interfaceC2021a0M86848Y1.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$k0 */
    public static final class k0 implements InterfaceC2026d<Integer> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f1442a;

        /* JADX INFO: renamed from: an.k1$k0$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f1443a;

            /* JADX INFO: renamed from: an.k1$k0$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$sleepFlow$lambda$15$$inlined$map$1$2", m71961f = "HomeViewModel.kt", m71962l = {50}, m71963m = "emit")
            public static final class C21396a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f1444h;

                /* JADX INFO: renamed from: i */
                public int f1445i;

                /* JADX INFO: renamed from: j */
                public Object f1446j;

                /* JADX INFO: renamed from: l */
                public Object f1448l;

                /* JADX INFO: renamed from: m */
                public Object f1449m;

                /* JADX INFO: renamed from: n */
                public Object f1450n;

                /* JADX INFO: renamed from: o */
                public int f1451o;

                public C21396a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f1444h = obj;
                    this.f1445i |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC2028e interfaceC2028e) {
                this.f1443a = interfaceC2028e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                C21396a c21396a;
                int iM83077a;
                if (interfaceC2014e instanceof C21396a) {
                    c21396a = (C21396a) interfaceC2014e;
                    int i10 = c21396a.f1445i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21396a.f1445i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21396a = new C21396a(interfaceC2014e);
                    }
                } else {
                    c21396a = new C21396a(interfaceC2014e);
                }
                Object obj2 = c21396a.f1444h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21396a.f1445i;
                if (i11 == 0) {
                    C20234p.m95621b(obj2);
                    InterfaceC2028e interfaceC2028e = this.f1443a;
                    List list = (List) obj;
                    if (list.isEmpty()) {
                        iM83077a = 0;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (T t10 : list) {
                            if (((C16523v) t10).m83081e() != 0) {
                                arrayList.add(t10);
                            }
                        }
                        Iterator<T> it = arrayList.iterator();
                        iM83077a = 0;
                        while (it.hasNext()) {
                            iM83077a += ((C16523v) it.next()).m83077a();
                        }
                    }
                    Integer numM71958e = C13431b.m71958e(iM83077a);
                    c21396a.f1446j = C13441l.m71974a(obj);
                    c21396a.f1448l = C13441l.m71974a(c21396a);
                    c21396a.f1449m = C13441l.m71974a(obj);
                    c21396a.f1450n = C13441l.m71974a(interfaceC2028e);
                    c21396a.f1451o = 0;
                    c21396a.f1445i = 1;
                    if (interfaceC2028e.emit(numM71958e, c21396a) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj2);
                }
                return C20221e0.f100007a;
            }
        }

        public k0(InterfaceC2026d interfaceC2026d) {
            this.f1442a = interfaceC2026d;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super Integer> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f1442a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: an.k1$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$3", m71961f = "HomeViewModel.kt", m71962l = {129}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1452h;

        /* JADX INFO: renamed from: an.k1$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1454a;

            public a(C0389k1 c0389k1) {
                this.f1454a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                C15836a.f84054a.m80962q(this.f1454a.m8338O()).mo80953a("步数Flow收到: step=" + (c16526y != null ? C13431b.m71958e(c16526y.m83115g()) : null) + ", dist=" + (c16526y != null ? C13431b.m71958e(c16526y.m83110b()) : null) + ", cal=" + (c16526y != null ? C13431b.m71958e(c16526y.m83109a()) : null) + ", model=" + (c16526y != null ? C13431b.m71958e(c16526y.m83113e()) : null), new Object[0]);
                InterfaceC2058w interfaceC2058w = this.f1454a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, c16526y, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, 65534, null)));
                return C20221e0.f100007a;
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new l(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1452h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16526y> interfaceC2026dM1434g0 = C0389k1.this.m1434g0();
                a aVar = new a(C0389k1.this);
                this.f1452h = 1;
                if (interfaceC2026dM1434g0.mo1397a(aVar, this) == objM10689f) {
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
            return ((l) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$l0 */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel", m71961f = "HomeViewModel.kt", m71962l = {195}, m71963m = "startDateWatcher")
    public static final class l0 extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f1455h;

        /* JADX INFO: renamed from: i */
        public long f1456i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1457j;

        /* JADX INFO: renamed from: l */
        public int f1459l;

        public l0(InterfaceC2014e<? super l0> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f1457j = obj;
            this.f1459l |= Integer.MIN_VALUE;
            return C0389k1.this.m1453z0(this);
        }
    }

    /* JADX INFO: renamed from: an.k1$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$4", m71961f = "HomeViewModel.kt", m71962l = {134}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1460h;

        /* JADX INFO: renamed from: an.k1$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1462a;

            public a(C0389k1 c0389k1) {
                this.f1462a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public final Object m1487a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1462a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, i10, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, 65533, null)));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m1487a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new m(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1460h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M1435h0 = C0389k1.this.m1435h0();
                a aVar = new a(C0389k1.this);
                this.f1460h = 1;
                if (interfaceC2041k0M1435h0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$5", m71961f = "HomeViewModel.kt", m71962l = {135}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1463h;

        /* JADX INFO: renamed from: an.k1$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1465a;

            public a(C0389k1 c0389k1) {
                this.f1465a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16501c c16501c, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1465a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, c16501c, null, null, null, null, null, null, null, null, 65407, null)));
                return C20221e0.f100007a;
            }
        }

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new n(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1463h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16501c> interfaceC2026dM1443p0 = C0389k1.this.m1443p0();
                a aVar = new a(C0389k1.this);
                this.f1463h = 1;
                if (interfaceC2026dM1443p0.mo1397a(aVar, this) == objM10689f) {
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
            return ((n) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$6", m71961f = "HomeViewModel.kt", m71962l = {136}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1466h;

        /* JADX INFO: renamed from: an.k1$o$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1468a;

            public a(C0389k1 c0389k1) {
                this.f1468a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16503d c16503d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1468a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, c16503d, null, null, null, null, null, null, null, 65279, null)));
                return C20221e0.f100007a;
            }
        }

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new o(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1466h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16503d> interfaceC2026dM1444q0 = C0389k1.this.m1444q0();
                a aVar = new a(C0389k1.this);
                this.f1466h = 1;
                if (interfaceC2026dM1444q0.mo1397a(aVar, this) == objM10689f) {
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
            return ((o) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$7", m71961f = "HomeViewModel.kt", m71962l = {137}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1469h;

        /* JADX INFO: renamed from: an.k1$p$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1471a;

            public a(C0389k1 c0389k1) {
                this.f1471a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1471a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, c16515n, null, null, null, null, null, null, null, null, null, null, 65503, null)));
                return C20221e0.f100007a;
            }
        }

        public p(InterfaceC2014e<? super p> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new p(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1469h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16515n> interfaceC2026dM1445r0 = C0389k1.this.m1445r0();
                a aVar = new a(C0389k1.this);
                this.f1469h = 1;
                if (interfaceC2026dM1445r0.mo1397a(aVar, this) == objM10689f) {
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
            return ((p) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$8", m71961f = "HomeViewModel.kt", m71962l = {138}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1472h;

        /* JADX INFO: renamed from: an.k1$q$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1474a;

            public a(C0389k1 c0389k1) {
                this.f1474a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1474a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, c16524w, null, null, null, null, null, null, null, null, null, 65471, null)));
                return C20221e0.f100007a;
            }
        }

        public q(InterfaceC2014e<? super q> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new q(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1472h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16524w> interfaceC2026dM1440m0 = C0389k1.this.m1440m0();
                a aVar = new a(C0389k1.this);
                this.f1472h = 1;
                if (interfaceC2026dM1440m0.mo1397a(aVar, this) == objM10689f) {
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
            return ((q) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$9", m71961f = "HomeViewModel.kt", m71962l = {139}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1475h;

        /* JADX INFO: renamed from: an.k1$r$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0389k1 f1477a;

            public a(C0389k1 c0389k1) {
                this.f1477a = c0389k1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object value;
                InterfaceC2058w interfaceC2058w = this.f1477a.f1372s;
                do {
                    value = interfaceC2058w.getValue();
                } while (!interfaceC2058w.mo8749e(value, t.m1499b((t) value, null, 0, 0, 0, 0, null, null, null, null, c16498a0, null, null, null, null, null, null, 65023, null)));
                return C20221e0.f100007a;
            }
        }

        public r(InterfaceC2014e<? super r> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0389k1.this.new r(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1475h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16498a0> interfaceC2026dM1442o0 = C0389k1.this.m1442o0();
                a aVar = new a(C0389k1.this);
                this.f1475h = 1;
                if (interfaceC2026dM1442o0.mo1397a(aVar, this) == objM10689f) {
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
            return ((r) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$w */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$getStepEntity$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class w extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16526y>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1498h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1499i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1500j;

        public w(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1498h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1499i;
                Object obj2 = this.f1500j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16526y> interfaceC2026dMo82030h = C17726d0.f90531a.m86442b().mo66924B().mo82030h(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1499i = C13441l.m71974a(interfaceC2028e);
                this.f1500j = C13441l.m71974a(obj2);
                this.f1498h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo82030h, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16526y> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            w wVar = new w(interfaceC2014e);
            wVar.f1499i = interfaceC2028e;
            wVar.f1500j = date;
            return wVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$x */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$homeUiState$1", m71961f = "HomeViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class x extends AbstractC13442m implements InterfaceC16572q<t, Integer, InterfaceC2014e<? super v>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1501h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1502i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ int f1503j;

        public x(InterfaceC2014e<? super x> interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(t tVar, Integer num, InterfaceC2014e<? super v> interfaceC2014e) {
            return m1522j(tVar, num.intValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            t tVar = (t) this.f1502i;
            int i10 = this.f1503j;
            C2524c.m10689f();
            if (this.f1501h == 0) {
                C20234p.m95621b(obj);
                return new v(C0389k1.this.m1429b0(tVar), i10 != C17762r.f90892k1.m86960c());
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        /* JADX INFO: renamed from: j */
        public final Object m1522j(t tVar, int i10, InterfaceC2014e<? super v> interfaceC2014e) {
            x xVar = C0389k1.this.new x(interfaceC2014e);
            xVar.f1502i = tVar;
            xVar.f1503j = i10;
            return xVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$y */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryBloodFat$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class y extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16507f>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1505h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1506i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1507j;

        public y(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1505h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1506i;
                Object obj2 = this.f1507j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16507f> interfaceC2026dMo81892b = C17726d0.f90531a.m86442b().mo66934h().mo81892b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1506i = C13441l.m71974a(interfaceC2028e);
                this.f1507j = C13441l.m71974a(obj2);
                this.f1505h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81892b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16507f> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            y yVar = new y(interfaceC2014e);
            yVar.f1506i = interfaceC2028e;
            yVar.f1507j = date;
            return yVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.k1$z */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeViewModel$queryBloodSugar$$inlined$flatMapLatest$1", m71961f = "HomeViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class z extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super C16508g>, Date, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1508h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1509i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f1510j;

        public z(InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1508h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f1509i;
                Object obj2 = this.f1510j;
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m((Date) obj2);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC2026d<C16508g> interfaceC2026dMo81805b = C17726d0.f90531a.m86442b().mo66935i().mo81805b(strM99174n == null ? "" : strM99174n, jLongValue, jLongValue2);
                this.f1509i = C13441l.m71974a(interfaceC2028e);
                this.f1510j = C13441l.m71974a(obj2);
                this.f1508h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dMo81805b, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super C16508g> interfaceC2028e, Date date, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            z zVar = new z(interfaceC2014e);
            zVar.f1509i = interfaceC2028e;
            zVar.f1510j = date;
            return zVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0389k1() {
        t value;
        InterfaceC2058w<t> interfaceC2058wM8759a = C2045m0.m8759a(new t(null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, 65535, null));
        this.f1372s = interfaceC2058wM8759a;
        InterfaceC2058w<Date> interfaceC2058wM8759a2 = C2045m0.m8759a(new Date());
        this.f1373t = interfaceC2058wM8759a2;
        this.f1374u = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2057v<u> interfaceC2057vM8675a = C2025c0.m8675a(0, 1, EnumC1304a.DROP_OLDEST);
        this.f1375v = interfaceC2057vM8675a;
        this.f1376w = C2030f.m8695a(interfaceC2057vM8675a);
        this.f1377x = new C19108l();
        this.f1378y = "";
        C15836a.f84054a.m80962q(m8338O()).mo80953a("HomeViewModel init", new Object[0]);
        List list = null;
        m8339P(new j(null));
        m8339P(new k(null));
        m8339P(new l(null));
        m8339P(new m(null));
        m8339P(new n(null));
        m8339P(new o(null));
        m8339P(new p(null));
        m8339P(new q(null));
        m8339P(new r(null));
        m8339P(new a(null));
        m8339P(new b(null));
        m8339P(new c(null));
        m8339P(new d(null));
        m8339P(new e(null));
        m8339P(new f(null));
        m8339P(new g(null));
        m8339P(new h(null));
        do {
            value = interfaceC2058wM8759a.getValue();
        } while (!interfaceC2058wM8759a.mo8749e(value, t.m1499b(value, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, m1433f0(), 32767, null)));
        m8339P(new i(null));
        InterfaceC2058w<WeatherResponse.C12371b> interfaceC2058wM8759a3 = C2045m0.m8759a(new WeatherResponse.C12371b("", 0.0d, -1, 0.0d, "", 0.0d));
        this.f1379z = interfaceC2058wM8759a3;
        this.f1365A = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        this.f1366B = interfaceC2058wM8759a4;
        this.f1367C = C2030f.m8696b(interfaceC2058wM8759a4);
        this.f1368D = new ArrayList();
        C17762r.a aVar = C17762r.f90892k1;
        InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = aVar.m86958a().m86799K1();
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar2 = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<Integer> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2041k0M86799K1, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Integer.valueOf(aVar.m86963f()));
        this.f1369E = interfaceC2041k0M8692F;
        this.f1370F = C2030f.m8692F(aVar.m86958a().m86916p2(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Integer.valueOf(C21275b0.f103086a.m99171i("target_step", 10000)));
        this.f1371G = C2030f.m8692F(C2030f.m8704j(this.f1372s, interfaceC2041k0M8692F, new x(null)), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), new v(list, null == true ? 1 : 0, 3, null == true ? 1 : 0));
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m1418R(C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m1419S(C0389k1 c0389k1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c0389k1.m8338O()).mo80954b("请求天气数据异常：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m1428A0() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[]{0, 0, 0, 0});
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        if (aVar.m99412h(bArrM99168c, 5) == 1) {
            C17762r.f90892k1.m86958a().m86808N1();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final List<InterfaceC0380i0> m1429b0(t tVar) {
        List listM97716c = C20802q.m97716c();
        C16526y c16526yM1511m = tVar.m1511m();
        int iM83115g = c16526yM1511m != null ? c16526yM1511m.m83115g() : 0;
        C16526y c16526yM1511m2 = tVar.m1511m();
        int iM83110b = c16526yM1511m2 != null ? c16526yM1511m2.m83110b() : 0;
        C16526y c16526yM1511m3 = tVar.m1511m();
        listM97716c.add(new C0434v2(iM83115g, iM83110b, c16526yM1511m3 != null ? c16526yM1511m3.m83109a() : 0, tVar.m1513o(), tVar.m1516r(), tVar.m1505g()));
        byte[] bArrM99161d = C21275b0.m99161d(C21275b0.f103086a, "function_bytes", null, 2, null);
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 13) == 1) {
            C16524w c16524wM1510l = tVar.m1510l();
            listM97716c.add(new C0362d2(c16524wM1510l != null ? c16524wM1510l.m83095m() : -1, c16524wM1510l != null ? c16524wM1510l.m83091i() : 0L, c16524wM1510l != null ? c16524wM1510l.m83090h() : 0, c16524wM1510l != null ? c16524wM1510l.m83089g() : 0, c16524wM1510l != null ? c16524wM1510l.m83086d() : 0, c16524wM1510l != null ? c16524wM1510l.m83088f() : 0));
        }
        int iM1509k = tVar.m1509k();
        C16515n c16515nM1506h = tVar.m1506h();
        listM97716c.add(new C0358c2(iM1509k, c16515nM1506h != null ? c16515nM1506h.m83030a() : 0));
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 1) == 1) {
            C16503d c16503dM1504f = tVar.m1504f();
            int iM82948d = c16503dM1504f != null ? c16503dM1504f.m82948d() : 0;
            C16503d c16503dM1504f2 = tVar.m1504f();
            listM97716c.add(new C0355c(iM82948d, c16503dM1504f2 != null ? c16503dM1504f2.m82945a() : 0));
        }
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 2) == 1) {
            C16501c c16501cM1503e = tVar.m1503e();
            listM97716c.add(new C0351b(c16501cM1503e != null ? c16501cM1503e.m82929a() : 0));
        }
        float fM83056c = LlmConfig.TEMPERATURE_MIN;
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 19) == 1) {
            C16498a0 c16498a0M1514p = tVar.m1514p();
            listM97716c.add(new C0442x2(c16498a0M1514p != null ? c16498a0M1514p.m82904a() / 100.0f : 0.0f));
        }
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 39) == 1) {
            listM97716c.add(new C0421s1(tVar.m1507i()));
        }
        boolean z10 = bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 43) == 1;
        boolean z11 = bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 45) == 1;
        if (z10 || z11) {
            C16508g c16508gM1502d = tVar.m1502d();
            float fM82976a = c16508gM1502d != null ? c16508gM1502d.m82976a() : 0.0f;
            C16507f c16507fM1501c = tVar.m1501c();
            listM97716c.add(new C0347a(fM82976a, c16507fM1501c != null ? c16507fM1501c.m82973f() : 0.0f, z10, z11));
        }
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 44) == 1) {
            C16500b0 c16500b0M1515q = tVar.m1515q();
            listM97716c.add(new C0446y2(c16500b0M1515q != null ? c16500b0M1515q.m82927d() : 0));
        }
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 64) == 1) {
            C16519r c16519rM1508j = tVar.m1508j();
            if (c16519rM1508j != null) {
                fM83056c = c16519rM1508j.m83056c();
            }
            listM97716c.add(new C0425t1(fM83056c));
        }
        if (bArrM99161d != null && C21328y0.f103277a.m99412h(bArrM99161d, 65) == 1) {
            C16527z c16527zM1512n = tVar.m1512n();
            listM97716c.add(new C0438w2(c16527zM1512n != null ? c16527zM1512n.m83124c() : 0));
        }
        return C20802q.m97714a(listM97716c);
    }

    /* JADX INFO: renamed from: c0 */
    public final int m1430c0(int i10) {
        String str = this.f1378y;
        if (C15526s.m79938b(str, "QWeather")) {
            return C21328y0.f103277a.m99406b(i10);
        }
        return C15526s.m79938b(str, "BaiduWeather") ? C21328y0.f103277a.m99405a(i10) : C21328y0.f103277a.m99407c(i10);
    }

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC2041k0<Integer> m1431d0() {
        return this.f1369E;
    }

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC2041k0<v> m1432e0() {
        return this.f1371G;
    }

    /* JADX INFO: renamed from: f0 */
    public final String m1433f0() {
        String strM99443a = C21339e.m99443a();
        strM99443a.getClass();
        return strM99443a;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2026d<C16526y> m1434g0() {
        return C2030f.m8694H(this.f1374u, new w(null));
    }

    public final InterfaceC2021a0<u> getUiEvents() {
        return this.f1376w;
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2041k0<Integer> m1435h0() {
        return this.f1370F;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m1436i0() {
        C17762r.a aVar = C17762r.f90892k1;
        if (aVar.m86958a().m86784F2()) {
            aVar.m86958a().m86929s4();
            m1428A0();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2026d<C16507f> m1437j0() {
        return C2030f.m8694H(this.f1374u, new y(null));
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2026d<C16508g> m1438k0() {
        return C2030f.m8694H(this.f1374u, new z(null));
    }

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC2026d<C16519r> m1439l0() {
        return C2030f.m8694H(this.f1374u, new a0(null));
    }

    /* JADX INFO: renamed from: m0 */
    public final InterfaceC2026d<C16524w> m1440m0() {
        return C2030f.m8694H(this.f1374u, new b0(null));
    }

    /* JADX INFO: renamed from: n0 */
    public final InterfaceC2026d<C16527z> m1441n0() {
        return C2030f.m8694H(this.f1374u, new c0(null));
    }

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2026d<C16498a0> m1442o0() {
        return C2030f.m8694H(this.f1374u, new d0(null));
    }

    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2026d<C16501c> m1443p0() {
        return C2030f.m8694H(this.f1374u, new e0(null));
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC2026d<C16503d> m1444q0() {
        return C2030f.m8694H(this.f1374u, new f0(null));
    }

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC2026d<C16515n> m1445r0() {
        return C2030f.m8694H(this.f1374u, new g0(null));
    }

    /* JADX INFO: renamed from: s0 */
    public final InterfaceC2026d<C16500b0> m1446s0() {
        return C2030f.m8694H(this.f1374u, new h0(null));
    }

    /* JADX INFO: renamed from: t0 */
    public final void m1447t0() {
        Date date = new Date();
        if (C21318t0.f103244a.m99348n(this.f1373t.getValue(), date)) {
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("refreshDate 触发日期刷新: " + date, new Object[0]);
        this.f1373t.setValue(date);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m1448u0() {
        t value;
        InterfaceC2058w<t> interfaceC2058w = this.f1372s;
        do {
            value = interfaceC2058w.getValue();
        } while (!interfaceC2058w.mo8749e(value, t.m1499b(value, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, m1433f0(), 32767, null)));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m1449v0() {
        C17762r.f90892k1.m86958a().m86933t4();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m1450w0(C2276m0 c2276m0) {
        c2276m0.getClass();
        C1054s0.m5352b(this, null, new i0(c2276m0, null), 1, null).m83781e(new InterfaceC16571p() { // from class: an.i1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0389k1.m1419S(this.f1356a, (C16731a) obj, (Throwable) obj2);
            }
        }).m83783j(new InterfaceC16571p() { // from class: an.j1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0389k1.m1418R((C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final void m1451x0(String str) {
        str.getClass();
        this.f1378y = str;
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC2026d<Integer> m1452y0() {
        return C2030f.m8694H(this.f1374u, new j0(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z0 */
    public final Object m1453z0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l0 l0Var;
        long jM91897i;
        if (interfaceC2014e instanceof l0) {
            l0Var = (l0) interfaceC2014e;
            int i10 = l0Var.f1459l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l0Var.f1459l = i10 - Integer.MIN_VALUE;
            } else {
                l0Var = new l0(interfaceC2014e);
            }
        } else {
            l0Var = new l0(interfaceC2014e);
        }
        Object obj = l0Var.f1457j;
        Object objM10689f = C2524c.m10689f();
        int i11 = l0Var.f1459l;
        if (i11 != 0) {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        C20234p.m95621b(obj);
        do {
            Date date = new Date();
            C21318t0 c21318t0 = C21318t0.f103244a;
            if (!c21318t0.m99348n(this.f1373t.getValue(), date)) {
                C15836a.f84054a.m80962q(m8338O()).mo80953a("日期已跨越，刷新 todayFlow: " + date, new Object[0]);
                this.f1373t.setValue(date);
            }
            jM91897i = C18912h.m91897i(c21318t0.m99349o(), 300000L);
            l0Var.f1455h = C13441l.m71974a(date);
            l0Var.f1456i = jM91897i;
            l0Var.f1459l = 1;
        } while (C20917x0.m98062a(jM91897i, l0Var) != objM10689f);
        return objM10689f;
    }

    /* JADX INFO: renamed from: an.k1$s */
    public static final class s {
        public /* synthetic */ s(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final u m1498a(AbstractC2273l0 abstractC2273l0) {
            abstractC2273l0.getClass();
            if (abstractC2273l0 instanceof AbstractC2273l0.d) {
                return new u.a(R.string.location_error_timeout);
            }
            if (abstractC2273l0 instanceof AbstractC2273l0.b) {
                return new u.a(R.string.location_error_no_provider);
            }
            if (abstractC2273l0 instanceof AbstractC2273l0.c) {
                return new u.a(R.string.location_error_permission);
            }
            if (abstractC2273l0 instanceof AbstractC2273l0.a) {
                return null;
            }
            if (!(abstractC2273l0 instanceof AbstractC2273l0.e)) {
                C16666h.m83504a();
                return null;
            }
            return new u.b("定位异常: " + ((AbstractC2273l0.e) abstractC2273l0).m9505a());
        }

        public s() {
        }
    }

    /* JADX INFO: renamed from: an.k1$u */
    public static abstract class u {

        /* JADX INFO: renamed from: an.k1$u$a */
        public static final class a extends u {

            /* JADX INFO: renamed from: a */
            public final int f1494a;

            public a(int i10) {
                super(null);
                this.f1494a = i10;
            }

            /* JADX INFO: renamed from: a */
            public final int m1517a() {
                return this.f1494a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && this.f1494a == ((a) obj).f1494a;
            }

            public int hashCode() {
                return Integer.hashCode(this.f1494a);
            }

            public String toString() {
                return "ShowToast(messageResId=" + this.f1494a + ")";
            }
        }

        /* JADX INFO: renamed from: an.k1$u$b */
        public static final class b extends u {

            /* JADX INFO: renamed from: a */
            public final String f1495a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(null);
                str.getClass();
                this.f1495a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m1518a() {
                return this.f1495a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && C15526s.m79938b(this.f1495a, ((b) obj).f1495a);
            }

            public int hashCode() {
                return this.f1495a.hashCode();
            }

            public String toString() {
                return "ShowToastRaw(message=" + this.f1495a + ")";
            }
        }

        public /* synthetic */ u(C15509j c15509j) {
            this();
        }

        public u() {
        }
    }

    /* JADX INFO: renamed from: an.k1$v */
    public static final class v {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC0380i0> f1496a;

        /* JADX INFO: renamed from: b */
        public final boolean f1497b;

        public /* synthetic */ v(List list, boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? C20803r.m97725l() : list, (i10 & 2) != 0 ? true : z10);
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC0380i0> m1519a() {
            return this.f1496a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m1520b() {
            return this.f1497b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof v)) {
                return false;
            }
            v vVar = (v) obj;
            return C15526s.m79938b(this.f1496a, vVar.f1496a) && this.f1497b == vVar.f1497b;
        }

        public int hashCode() {
            return (this.f1496a.hashCode() * 31) + Boolean.hashCode(this.f1497b);
        }

        public String toString() {
            return "HomeUiState(cards=" + this.f1496a + ", showAddIcon=" + this.f1497b + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public v(List<? extends InterfaceC0380i0> list, boolean z10) {
            list.getClass();
            this.f1496a = list;
            this.f1497b = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public v() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: an.k1$t */
    public static final class t {

        /* JADX INFO: renamed from: a */
        public final C16526y f1478a;

        /* JADX INFO: renamed from: b */
        public final int f1479b;

        /* JADX INFO: renamed from: c */
        public final int f1480c;

        /* JADX INFO: renamed from: d */
        public final int f1481d;

        /* JADX INFO: renamed from: e */
        public final int f1482e;

        /* JADX INFO: renamed from: f */
        public final C16515n f1483f;

        /* JADX INFO: renamed from: g */
        public final C16524w f1484g;

        /* JADX INFO: renamed from: h */
        public final C16501c f1485h;

        /* JADX INFO: renamed from: i */
        public final C16503d f1486i;

        /* JADX INFO: renamed from: j */
        public final C16498a0 f1487j;

        /* JADX INFO: renamed from: k */
        public final C16508g f1488k;

        /* JADX INFO: renamed from: l */
        public final C16507f f1489l;

        /* JADX INFO: renamed from: m */
        public final C16500b0 f1490m;

        /* JADX INFO: renamed from: n */
        public final C16519r f1491n;

        /* JADX INFO: renamed from: o */
        public final C16527z f1492o;

        /* JADX INFO: renamed from: p */
        public final String f1493p;

        public /* synthetic */ t(C16526y c16526y, int i10, int i11, int i12, int i13, C16515n c16515n, C16524w c16524w, C16501c c16501c, C16503d c16503d, C16498a0 c16498a0, C16508g c16508g, C16507f c16507f, C16500b0 c16500b0, C16519r c16519r, C16527z c16527z, String str, int i14, C15509j c15509j) {
            this((i14 & 1) != 0 ? null : c16526y, (i14 & 2) != 0 ? 10000 : i10, (i14 & 4) != 0 ? -1 : i11, (i14 & 8) != 0 ? 0 : i12, (i14 & 16) == 0 ? i13 : 0, (i14 & 32) != 0 ? null : c16515n, (i14 & 64) != 0 ? null : c16524w, (i14 & 128) != 0 ? null : c16501c, (i14 & 256) != 0 ? null : c16503d, (i14 & 512) != 0 ? null : c16498a0, (i14 & 1024) != 0 ? null : c16508g, (i14 & 2048) != 0 ? null : c16507f, (i14 & 4096) != 0 ? null : c16500b0, (i14 & 8192) != 0 ? null : c16519r, (i14 & 16384) != 0 ? null : c16527z, (i14 & 32768) != 0 ? "" : str);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ t m1499b(t tVar, C16526y c16526y, int i10, int i11, int i12, int i13, C16515n c16515n, C16524w c16524w, C16501c c16501c, C16503d c16503d, C16498a0 c16498a0, C16508g c16508g, C16507f c16507f, C16500b0 c16500b0, C16519r c16519r, C16527z c16527z, String str, int i14, Object obj) {
            return tVar.m1500a((i14 & 1) != 0 ? tVar.f1478a : c16526y, (i14 & 2) != 0 ? tVar.f1479b : i10, (i14 & 4) != 0 ? tVar.f1480c : i11, (i14 & 8) != 0 ? tVar.f1481d : i12, (i14 & 16) != 0 ? tVar.f1482e : i13, (i14 & 32) != 0 ? tVar.f1483f : c16515n, (i14 & 64) != 0 ? tVar.f1484g : c16524w, (i14 & 128) != 0 ? tVar.f1485h : c16501c, (i14 & 256) != 0 ? tVar.f1486i : c16503d, (i14 & 512) != 0 ? tVar.f1487j : c16498a0, (i14 & 1024) != 0 ? tVar.f1488k : c16508g, (i14 & 2048) != 0 ? tVar.f1489l : c16507f, (i14 & 4096) != 0 ? tVar.f1490m : c16500b0, (i14 & 8192) != 0 ? tVar.f1491n : c16519r, (i14 & 16384) != 0 ? tVar.f1492o : c16527z, (i14 & 32768) != 0 ? tVar.f1493p : str);
        }

        /* JADX INFO: renamed from: a */
        public final t m1500a(C16526y c16526y, int i10, int i11, int i12, int i13, C16515n c16515n, C16524w c16524w, C16501c c16501c, C16503d c16503d, C16498a0 c16498a0, C16508g c16508g, C16507f c16507f, C16500b0 c16500b0, C16519r c16519r, C16527z c16527z, String str) {
            str.getClass();
            return new t(c16526y, i10, i11, i12, i13, c16515n, c16524w, c16501c, c16503d, c16498a0, c16508g, c16507f, c16500b0, c16519r, c16527z, str);
        }

        /* JADX INFO: renamed from: c */
        public final C16507f m1501c() {
            return this.f1489l;
        }

        /* JADX INFO: renamed from: d */
        public final C16508g m1502d() {
            return this.f1488k;
        }

        /* JADX INFO: renamed from: e */
        public final C16501c m1503e() {
            return this.f1485h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof t)) {
                return false;
            }
            t tVar = (t) obj;
            return C15526s.m79938b(this.f1478a, tVar.f1478a) && this.f1479b == tVar.f1479b && this.f1480c == tVar.f1480c && this.f1481d == tVar.f1481d && this.f1482e == tVar.f1482e && C15526s.m79938b(this.f1483f, tVar.f1483f) && C15526s.m79938b(this.f1484g, tVar.f1484g) && C15526s.m79938b(this.f1485h, tVar.f1485h) && C15526s.m79938b(this.f1486i, tVar.f1486i) && C15526s.m79938b(this.f1487j, tVar.f1487j) && C15526s.m79938b(this.f1488k, tVar.f1488k) && C15526s.m79938b(this.f1489l, tVar.f1489l) && C15526s.m79938b(this.f1490m, tVar.f1490m) && C15526s.m79938b(this.f1491n, tVar.f1491n) && C15526s.m79938b(this.f1492o, tVar.f1492o) && C15526s.m79938b(this.f1493p, tVar.f1493p);
        }

        /* JADX INFO: renamed from: f */
        public final C16503d m1504f() {
            return this.f1486i;
        }

        /* JADX INFO: renamed from: g */
        public final int m1505g() {
            return this.f1481d;
        }

        /* JADX INFO: renamed from: h */
        public final C16515n m1506h() {
            return this.f1483f;
        }

        public int hashCode() {
            C16526y c16526y = this.f1478a;
            int iHashCode = (((((((((c16526y == null ? 0 : c16526y.hashCode()) * 31) + Integer.hashCode(this.f1479b)) * 31) + Integer.hashCode(this.f1480c)) * 31) + Integer.hashCode(this.f1481d)) * 31) + Integer.hashCode(this.f1482e)) * 31;
            C16515n c16515n = this.f1483f;
            int iHashCode2 = (iHashCode + (c16515n == null ? 0 : c16515n.hashCode())) * 31;
            C16524w c16524w = this.f1484g;
            int iHashCode3 = (iHashCode2 + (c16524w == null ? 0 : c16524w.hashCode())) * 31;
            C16501c c16501c = this.f1485h;
            int iHashCode4 = (iHashCode3 + (c16501c == null ? 0 : c16501c.hashCode())) * 31;
            C16503d c16503d = this.f1486i;
            int iHashCode5 = (iHashCode4 + (c16503d == null ? 0 : c16503d.hashCode())) * 31;
            C16498a0 c16498a0 = this.f1487j;
            int iHashCode6 = (iHashCode5 + (c16498a0 == null ? 0 : c16498a0.hashCode())) * 31;
            C16508g c16508g = this.f1488k;
            int iHashCode7 = (iHashCode6 + (c16508g == null ? 0 : c16508g.hashCode())) * 31;
            C16507f c16507f = this.f1489l;
            int iHashCode8 = (iHashCode7 + (c16507f == null ? 0 : c16507f.hashCode())) * 31;
            C16500b0 c16500b0 = this.f1490m;
            int iHashCode9 = (iHashCode8 + (c16500b0 == null ? 0 : c16500b0.hashCode())) * 31;
            C16519r c16519r = this.f1491n;
            int iHashCode10 = (iHashCode9 + (c16519r == null ? 0 : c16519r.hashCode())) * 31;
            C16527z c16527z = this.f1492o;
            return ((iHashCode10 + (c16527z != null ? c16527z.hashCode() : 0)) * 31) + this.f1493p.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public final String m1507i() {
            return this.f1493p;
        }

        /* JADX INFO: renamed from: j */
        public final C16519r m1508j() {
            return this.f1491n;
        }

        /* JADX INFO: renamed from: k */
        public final int m1509k() {
            return this.f1482e;
        }

        /* JADX INFO: renamed from: l */
        public final C16524w m1510l() {
            return this.f1484g;
        }

        /* JADX INFO: renamed from: m */
        public final C16526y m1511m() {
            return this.f1478a;
        }

        /* JADX INFO: renamed from: n */
        public final C16527z m1512n() {
            return this.f1492o;
        }

        /* JADX INFO: renamed from: o */
        public final int m1513o() {
            return this.f1479b;
        }

        /* JADX INFO: renamed from: p */
        public final C16498a0 m1514p() {
            return this.f1487j;
        }

        /* JADX INFO: renamed from: q */
        public final C16500b0 m1515q() {
            return this.f1490m;
        }

        /* JADX INFO: renamed from: r */
        public final int m1516r() {
            return this.f1480c;
        }

        public String toString() {
            return "HomeRawData(step=" + this.f1478a + ", targetStep=" + this.f1479b + ", weatherCode=" + this.f1480c + ", curTemp=" + this.f1481d + ", sleepMinutes=" + this.f1482e + ", heartRate=" + this.f1483f + ", sport=" + this.f1484g + ", bo=" + this.f1485h + ", bp=" + this.f1486i + ", temp=" + this.f1487j + ", bloodSugar=" + this.f1488k + ", bloodFat=" + this.f1489l + ", uricAcid=" + this.f1490m + ", met=" + this.f1491n + ", stress=" + this.f1492o + ", menstrualStatus=" + this.f1493p + ")";
        }

        public t(C16526y c16526y, int i10, int i11, int i12, int i13, C16515n c16515n, C16524w c16524w, C16501c c16501c, C16503d c16503d, C16498a0 c16498a0, C16508g c16508g, C16507f c16507f, C16500b0 c16500b0, C16519r c16519r, C16527z c16527z, String str) {
            str.getClass();
            this.f1478a = c16526y;
            this.f1479b = i10;
            this.f1480c = i11;
            this.f1481d = i12;
            this.f1482e = i13;
            this.f1483f = c16515n;
            this.f1484g = c16524w;
            this.f1485h = c16501c;
            this.f1486i = c16503d;
            this.f1487j = c16498a0;
            this.f1488k = c16508g;
            this.f1489l = c16507f;
            this.f1490m = c16500b0;
            this.f1491n = c16519r;
            this.f1492o = c16527z;
            this.f1493p = str;
        }

        public t() {
            this(null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
        }
    }
}

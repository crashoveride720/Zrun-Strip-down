package bn;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.C2243b0;
import cm.C2276m0;
import cm.C2293t;
import cm.C2295u;
import cm.C2299w;
import cm.EnumC2246c0;
import cm.EnumC2305z;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import com.blankj.utilcode.util.C8191c;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.bean.MoreDial;
import com.qix.library.bean.Theme;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.zrun.R;
import com.zijun.zrun.model.DetailedDialResponse;
import com.zijun.zrun.model.ThemeConfig;
import com.zijun.zrun.model.WeatherResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import kotlinx.coroutines.sync.Mutex;
import ml.InterfaceC16204w1;
import nl.C16512k;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p016an.AbstractC0359d;
import p016an.C0423t;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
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
import p378hp.C14410g;
import p467lq.C15836a;
import p512oa.C16731a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p663ul.C19098b;
import p663ul.C19103g;
import p663ul.C19108l;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.InterfaceC20227i;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import to.C18912h;

/* JADX INFO: renamed from: bn.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C2009w extends C1637f {

    /* JADX INFO: renamed from: A */
    public final InterfaceC2057v<C2299w> f9195A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2021a0<C2299w> f9196B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<List<C2293t>> f9197C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<List<C2293t>> f9198D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<AbstractC0359d> f9199E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<AbstractC0359d> f9200F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<Integer> f9201G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<Integer> f9202H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<List<Object>> f9203I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<List<Object>> f9204J;

    /* JADX INFO: renamed from: K */
    public final C19108l f9205K;

    /* JADX INFO: renamed from: L */
    public String f9206L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2058w<WeatherResponse.C12371b> f9207M;

    /* JADX INFO: renamed from: N */
    public final InterfaceC2041k0<WeatherResponse.C12371b> f9208N;

    /* JADX INFO: renamed from: O */
    public Integer f9209O;

    /* JADX INFO: renamed from: P */
    public long f9210P;

    /* JADX INFO: renamed from: Q */
    public final long f9211Q;

    /* JADX INFO: renamed from: s */
    public ThemeConfig f9212s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC20227i f9213t = C20228j.m95603a(new InterfaceC16556a() { // from class: bn.o
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2009w.m8550R();
        }
    });

    /* JADX INFO: renamed from: u */
    public final InterfaceC20227i f9214u = C20228j.m95603a(new InterfaceC16556a() { // from class: bn.p
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2009w.m8551S();
        }
    });

    /* JADX INFO: renamed from: v */
    public List<C16512k> f9215v = C20803r.m97725l();

    /* JADX INFO: renamed from: w */
    public final Mutex f9216w = C14410g.m75290b(false, 1, null);

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Integer> f9217x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2041k0<Integer> f9218y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Theme> f9219z;

    /* JADX INFO: renamed from: bn.w$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$1", m71961f = "AudioViewModel.kt", m71962l = {132}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9220h;

        /* JADX INFO: renamed from: bn.w$a$a, reason: collision with other inner class name */
        public static final class C21440a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2009w f9222a;

            public C21440a(C2009w c2009w) {
                this.f9222a = c2009w;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2276m0 c2276m0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f9222a.m8579G0(c2276m0);
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9220h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2276m0> interfaceC2021a0M86848Y1 = C17762r.f90892k1.m86958a().m86848Y1();
                C21440a c21440a = new C21440a(C2009w.this);
                this.f9220h = 1;
                if (interfaceC2021a0M86848Y1.mo1397a(c21440a, this) == objM10689f) {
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
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bn.w$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$2", m71961f = "AudioViewModel.kt", m71962l = {139}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9223h;

        /* JADX INFO: renamed from: bn.w$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2009w f9225a;

            public a(C2009w c2009w) {
                this.f9225a = c2009w;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (massiveDialInfo != null && C17762r.f90892k1.m86958a().m86800K2()) {
                    C2009w c2009w = this.f9225a;
                    List<Integer> serials = massiveDialInfo.getSerials();
                    serials.getClass();
                    c2009w.m8549K0(serials);
                }
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9223h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MassiveDialInfo> interfaceC2041k0M86852Z1 = C17762r.f90892k1.m86958a().m86852Z1();
                a aVar = new a(C2009w.this);
                this.f9223h = 1;
                if (interfaceC2041k0M86852Z1.mo1397a(aVar, this) == objM10689f) {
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
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bn.w$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$3", m71961f = "AudioViewModel.kt", m71962l = {149}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9226h;

        /* JADX INFO: renamed from: bn.w$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2009w f9228a;

            public a(C2009w c2009w) {
                this.f9228a = c2009w;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MoreDial moreDial, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C17762r.a aVar = C17762r.f90892k1;
                MassiveDialInfo value = aVar.m86958a().m86852Z1().getValue();
                List<Integer> serials = value != null ? value.getSerials() : null;
                List<Integer> list = serials;
                if (list != null && !list.isEmpty() && aVar.m86958a().m86800K2()) {
                    this.f9228a.m8549K0(serials);
                }
                return C20221e0.f100007a;
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new c(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9226h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MoreDial> interfaceC2041k0M86817Q1 = C17762r.f90892k1.m86958a().m86817Q1();
                a aVar = new a(C2009w.this);
                this.f9226h = 1;
                if (interfaceC2041k0M86817Q1.mo1397a(aVar, this) == objM10689f) {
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
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bn.w$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$4", m71961f = "AudioViewModel.kt", m71962l = {161}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9229h;

        /* JADX INFO: renamed from: bn.w$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2009w f9231a;

            public a(C2009w c2009w) {
                this.f9231a = c2009w;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Theme theme, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Integer num = this.f9231a.f9209O;
                if (num != null) {
                    if (theme.getDialIndex() == num.intValue() || System.currentTimeMillis() - this.f9231a.f9210P >= this.f9231a.f9211Q) {
                        this.f9231a.f9209O = null;
                    } else {
                        C15836a.f84054a.m80962q(this.f9231a.m8338O()).mo80953a("忽略滞后的 0x1C 应答: dialIndex=" + theme.getDialIndex() + ", 目标=" + num + ", 等重拉包裁决", new Object[0]);
                    }
                }
                this.f9231a.m8577E0(theme);
                return C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new d(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9229h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Theme> interfaceC2021a0M86923r2 = C17762r.f90892k1.m86958a().m86923r2();
                a aVar = new a(C2009w.this);
                this.f9229h = 1;
                if (interfaceC2021a0M86923r2.mo1397a(aVar, this) == objM10689f) {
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
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bn.w$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$fetchDialPreview$1", m71961f = "AudioViewModel.kt", m71962l = {367, 369}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9232h;

        /* JADX INFO: renamed from: i */
        public Object f9233i;

        /* JADX INFO: renamed from: j */
        public int f9234j;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
        
            if (r2.emit(r8, r7) == r0) goto L17;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int iM99171i;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9234j;
            if (i10 != 0) {
                if (i10 == 1) {
                    iM99171i = this.f9232h;
                    C20234p.m95621b(obj);
                    C2299w c2299w = (C2299w) obj;
                    C15836a.f84054a.m80962q(C2009w.this.m8338O()).mo80953a("请求网络表盘预览：" + c2299w, new Object[0]);
                    InterfaceC2057v interfaceC2057v = C2009w.this.f9195A;
                    this.f9233i = C13441l.m71974a(c2299w);
                    this.f9232h = iM99171i;
                    this.f9234j = 2;
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            iM99171i = C21275b0.f103086a.m99171i("device_serial_num", -1);
            if (iM99171i != -1) {
                C19103g c19103gM8548B0 = C2009w.this.m8548B0();
                String strValueOf = String.valueOf(iM99171i);
                this.f9232h = iM99171i;
                this.f9234j = 1;
                obj = c19103gM8548B0.m92540a(strValueOf, this);
                if (obj != objM10689f) {
                    C2299w c2299w2 = (C2299w) obj;
                    C15836a.f84054a.m80962q(C2009w.this.m8338O()).mo80953a("请求网络表盘预览：" + c2299w2, new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = C2009w.this.f9195A;
                    this.f9233i = C13441l.m71974a(c2299w2);
                    this.f9232h = iM99171i;
                    this.f9234j = 2;
                }
                return objM10689f;
            }
            C15836a.f84054a.m80962q(C2009w.this.m8338O()).mo80954b("请求参数错误！", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: bn.w$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel", m71961f = "AudioViewModel.kt", m71962l = {554, 579, 592, 607}, m71963m = "fetchMissingDialDetails")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9236h;

        /* JADX INFO: renamed from: i */
        public Object f9237i;

        /* JADX INFO: renamed from: j */
        public Object f9238j;

        /* JADX INFO: renamed from: k */
        public Object f9239k;

        /* JADX INFO: renamed from: l */
        public Object f9240l;

        /* JADX INFO: renamed from: m */
        public Object f9241m;

        /* JADX INFO: renamed from: n */
        public Object f9242n;

        /* JADX INFO: renamed from: o */
        public Object f9243o;

        /* JADX INFO: renamed from: p */
        public Object f9244p;

        /* JADX INFO: renamed from: q */
        public Object f9245q;

        /* JADX INFO: renamed from: r */
        public /* synthetic */ Object f9246r;

        /* JADX INFO: renamed from: t */
        public int f9248t;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9246r = obj;
            this.f9248t |= Integer.MIN_VALUE;
            return C2009w.this.m8571o0(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: bn.w$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$requestWeather$1", m71961f = "AudioViewModel.kt", m71962l = {180}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9249h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2276m0 f9251j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2276m0 c2276m0, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f9251j = c2276m0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new g(this.f9251j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            g gVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9249h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C19108l c19108l = C2009w.this.f9205K;
                double dM9509b = this.f9251j.m9509b();
                double dM9510c = this.f9251j.m9510c();
                this.f9249h = 1;
                gVar = this;
                obj = c19108l.m92545b(dM9509b, dM9510c, gVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                gVar = this;
            }
            WeatherResponse weatherResponse = (WeatherResponse) obj;
            C15836a.f84054a.m80962q(C2009w.this.m8338O()).mo80953a("天气数据：" + weatherResponse, new Object[0]);
            C2009w.this.m8581I0(weatherResponse.m67122e());
            if (!weatherResponse.m67121d().isEmpty()) {
                C2009w.this.f9207M.setValue(C20771a0.m97532X(weatherResponse.m67121d()));
                String strM9508a = gVar.f9251j.m9508a();
                if (strM9508a == null) {
                    strM9508a = "";
                }
                C17762r.f90892k1.m86958a().m86801K3(strM9508a, weatherResponse);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: bn.w$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$setCurrentDial$1", m71961f = "AudioViewModel.kt", m71962l = {730, 732}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9252h;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new h(interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
        
            if (p766yo.C20917x0.m98062a(1800, r5) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9252h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f9252h = 1;
                if (C20917x0.m98062a(JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (C2009w.this.f9209O != null) {
                C15836a.f84054a.m80962q(C2009w.this.m8338O()).mo80959n("0x1C 重拉后选中态未收敛(目标=" + C2009w.this.f9209O + "),再拉一次", new Object[0]);
                C17762r.f90892k1.m86958a().m86919q2();
            }
            return C20221e0.f100007a;
            C17762r.f90892k1.m86958a().m86919q2();
            this.f9252h = 2;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bn.w$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioViewModel$syncMassiveDialInstances$1", m71961f = "AudioViewModel.kt", m71962l = {753, 506, 522, UIMsg.MsgDefine.MSG_COMMON_ENGINE}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f9254h;

        /* JADX INFO: renamed from: i */
        public Object f9255i;

        /* JADX INFO: renamed from: j */
        public Object f9256j;

        /* JADX INFO: renamed from: k */
        public Object f9257k;

        /* JADX INFO: renamed from: l */
        public Object f9258l;

        /* JADX INFO: renamed from: m */
        public Object f9259m;

        /* JADX INFO: renamed from: n */
        public Object f9260n;

        /* JADX INFO: renamed from: o */
        public Object f9261o;

        /* JADX INFO: renamed from: p */
        public Object f9262p;

        /* JADX INFO: renamed from: q */
        public int f9263q;

        /* JADX INFO: renamed from: r */
        public int f9264r;

        /* JADX INFO: renamed from: s */
        public int f9265s;

        /* JADX INFO: renamed from: t */
        public int f9266t;

        /* JADX INFO: renamed from: u */
        public int f9267u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ List<Integer> f9269w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<Integer> list, InterfaceC2014e<? super i> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f9269w = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2009w.this.new i(this.f9269w, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:117:0x0167 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:119:0x014f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:0x018a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x0174 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x01bc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:130:0x0238 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x021e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x0155 A[Catch: all -> 0x0044, Exception -> 0x0048, TRY_ENTER, TryCatch #3 {all -> 0x0044, blocks: (B:9:0x003c, B:18:0x0079, B:49:0x0155, B:51:0x0167, B:56:0x017a, B:58:0x018a), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:56:0x017a A[Catch: all -> 0x0044, Exception -> 0x0048, TRY_ENTER, TryCatch #3 {all -> 0x0044, blocks: (B:9:0x003c, B:18:0x0079, B:49:0x0155, B:51:0x0167, B:56:0x017a, B:58:0x018a), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01a3 A[Catch: Exception -> 0x0048, all -> 0x01be, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:65:0x01b9 A[Catch: Exception -> 0x0048, all -> 0x01be, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01c8 A[Catch: Exception -> 0x0048, all -> 0x01be, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:73:0x0201 A[Catch: Exception -> 0x0048, all -> 0x01be, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0224 A[Catch: Exception -> 0x0048, all -> 0x01be, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:80:0x023e A[Catch: Exception -> 0x0048, all -> 0x01be, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:84:0x0280  */
        /* JADX WARN: Code duplicated, block: B:88:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:91:0x02d2 A[Catch: Exception -> 0x0048, all -> 0x01be, TRY_ENTER, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:94:0x02e5 A[Catch: Exception -> 0x0048, all -> 0x01be, TRY_LEAVE, TryCatch #5 {Exception -> 0x0048, blocks: (B:9:0x003c, B:92:0x02d5, B:94:0x02e5, B:46:0x0140, B:47:0x014f, B:49:0x0155, B:51:0x0167, B:53:0x016b, B:54:0x0174, B:56:0x017a, B:58:0x018a, B:60:0x018e, B:61:0x019d, B:63:0x01a3, B:65:0x01b9, B:69:0x01c2, B:71:0x01c8, B:73:0x0201, B:74:0x021e, B:76:0x0224, B:78:0x0238, B:81:0x0242, B:80:0x023e, B:91:0x02d2), top: B:107:0x000e }] */
        /* JADX WARN: Instruction removed from duplicated block: B:71:0x01c8, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v19, types: [bn.w] */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r15v20, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v21 */
        /* JADX WARN: Type inference failed for: r15v22 */
        /* JADX WARN: Type inference failed for: r15v24, types: [bn.w] */
        /* JADX WARN: Type inference failed for: r15v25 */
        /* JADX WARN: Type inference failed for: r15v26 */
        /* JADX WARN: Type inference failed for: r15v27 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12, types: [bl.f, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v14, types: [bl.f, bn.w, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v20, types: [bn.w] */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v25 */
        /* JADX WARN: Type inference failed for: r2v28 */
        /* JADX WARN: Type inference failed for: r2v29 */
        /* JADX WARN: Type inference failed for: r2v3, types: [bl.f] */
        /* JADX WARN: Type inference failed for: r2v46 */
        /* JADX WARN: Type inference failed for: r2v47 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r3v28 */
        /* JADX WARN: Type inference failed for: r3v3, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r3v30, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r3v33 */
        /* JADX WARN: Type inference failed for: r3v34 */
        /* JADX WARN: Type inference failed for: r3v35 */
        /* JADX WARN: Type inference failed for: r3v36 */
        /* JADX WARN: Type inference failed for: r3v37 */
        /* JADX WARN: Type inference failed for: r3v38 */
        /* JADX WARN: Type inference failed for: r3v39 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r3v41 */
        /* JADX WARN: Type inference failed for: r3v42 */
        /* JADX WARN: Type inference failed for: r3v43 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6, types: [kotlinx.coroutines.sync.Mutex] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            ?? r10;
            List<Integer> list;
            Mutex mutex;
            int i10;
            int iM99171i;
            Object objMo81726c;
            int i11;
            InterfaceC16204w1 interfaceC16204w1;
            List<Integer> list2;
            int i12;
            ?? r11;
            List list3;
            ArrayList arrayList;
            ArrayList arrayList2;
            Iterator it;
            Set setM97519H0;
            ArrayList arrayList3;
            int iM99171i2;
            String strM99174n;
            List listM97725l;
            String strValueOf;
            String strValueOf2;
            Set set;
            int i13;
            int i14;
            ?? r15;
            int i15;
            int i16;
            String str;
            List list4;
            ArrayList arrayList4;
            Iterator it2;
            Integer numM93802v;
            Integer numM93802v2;
            List list5;
            ?? r12;
            Object objMo81726c2;
            ?? r13;
            ?? r16;
            Theme value;
            Object objM10689f = C2524c.m10689f();
            ?? r14 = this.f9267u;
            ?? r17 = 4;
            ?? r18 = 4;
            try {
                try {
                    try {
                        try {
                            if (r14 == 0) {
                                C20234p.m95621b(obj);
                                Mutex mutex2 = C2009w.this.f9216w;
                                C2009w c2009w = C2009w.this;
                                List<Integer> list6 = this.f9269w;
                                this.f9254h = mutex2;
                                this.f9255i = c2009w;
                                this.f9256j = list6;
                                this.f9263q = 0;
                                this.f9267u = 1;
                                if (mutex2.mo73556c(null, this) != objM10689f) {
                                    list = list6;
                                    mutex = mutex2;
                                    r14 = c2009w;
                                    i10 = 0;
                                }
                                return objM10689f;
                            }
                            if (r14 == 1) {
                                int i17 = this.f9263q;
                                List<Integer> list7 = (List) this.f9256j;
                                C2009w c2009w2 = (C2009w) this.f9255i;
                                mutex = (Mutex) this.f9254h;
                                C20234p.m95621b(obj);
                                i10 = i17;
                                r14 = c2009w2;
                                list = list7;
                            } else {
                                if (r14 == 2) {
                                    int i18 = this.f9265s;
                                    int i19 = this.f9264r;
                                    int i20 = this.f9263q;
                                    InterfaceC16204w1 interfaceC16204w2 = (InterfaceC16204w1) this.f9257k;
                                    List<Integer> list8 = (List) this.f9256j;
                                    C2009w c2009w3 = (C2009w) this.f9255i;
                                    Mutex mutex3 = (Mutex) this.f9254h;
                                    try {
                                        C20234p.m95621b(obj);
                                        iM99171i = i18;
                                        r11 = c2009w3;
                                        interfaceC16204w1 = interfaceC16204w2;
                                        i12 = i19;
                                        r10 = mutex3;
                                        list2 = list8;
                                        i11 = i20;
                                        objMo81726c = obj;
                                        try {
                                            list3 = (List) objMo81726c;
                                            arrayList = new ArrayList();
                                            for (Object obj3 : list3) {
                                                if (((C16512k) obj3).m83013i().length() > 0) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            arrayList2 = new ArrayList();
                                            it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                numM93802v2 = C19604b0.m93802v(((C16512k) it.next()).m83010f());
                                                if (numM93802v2 != null) {
                                                    arrayList2.add(numM93802v2);
                                                }
                                            }
                                            setM97519H0 = C20771a0.m97519H0(arrayList2);
                                            arrayList3 = new ArrayList();
                                            for (Object obj4 : list2) {
                                                if (!setM97519H0.contains(C13431b.m71958e(((Number) obj4).intValue()))) {
                                                    arrayList3.add(obj4);
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                C15836a.f84054a.m80962q(r11.m8338O()).mo80953a("设备端海量表盘与本地记录数量对不上,主动拉取详情: missing=" + arrayList3, new Object[0]);
                                                C21275b0 c21275b0 = C21275b0.f103086a;
                                                iM99171i2 = c21275b0.m99171i("dial_type", 0);
                                                strM99174n = c21275b0.m99174n("massive_dial_id", "");
                                                strM99174n.getClass();
                                                if (C19614g0.m93923o0(strM99174n)) {
                                                    listM97725l = C20803r.m97725l();
                                                } else {
                                                    List listM93879P0 = C19614g0.m93879P0(strM99174n, new String[]{SystemInfoUtil.COMMA}, false, 0, 6, null);
                                                    arrayList4 = new ArrayList();
                                                    it2 = listM93879P0.iterator();
                                                    while (it2.hasNext()) {
                                                        numM93802v = C19604b0.m93802v(C19614g0.m93920m1((String) it2.next()).toString());
                                                        if (numM93802v != null) {
                                                            arrayList4.add(numM93802v);
                                                        }
                                                    }
                                                    listM97725l = arrayList4;
                                                }
                                                strValueOf = String.valueOf(iM99171i);
                                                strValueOf2 = String.valueOf(iM99171i2);
                                                this.f9254h = r10;
                                                this.f9255i = r11;
                                                this.f9256j = interfaceC16204w1;
                                                this.f9257k = C13441l.m71974a(list3);
                                                this.f9258l = C13441l.m71974a(arrayList3);
                                                this.f9259m = C13441l.m71974a(strM99174n);
                                                this.f9260n = C13441l.m71974a(listM97725l);
                                                this.f9261o = C13441l.m71974a(setM97519H0);
                                                this.f9263q = i11;
                                                this.f9264r = i12;
                                                this.f9265s = iM99171i;
                                                this.f9266t = iM99171i2;
                                                this.f9267u = 3;
                                                if (r11.m8571o0(strValueOf, strValueOf2, listM97725l, this) != objM10689f) {
                                                    int i21 = i11;
                                                    set = setM97519H0;
                                                    i13 = i12;
                                                    i14 = i21;
                                                    r15 = r11;
                                                    i15 = iM99171i;
                                                    i16 = iM99171i2;
                                                    str = strM99174n;
                                                    list4 = listM97725l;
                                                    r12 = r10;
                                                    list5 = arrayList3;
                                                    String strValueOf3 = String.valueOf(i15);
                                                    this.f9254h = r12;
                                                    this.f9255i = r15;
                                                    this.f9256j = C13441l.m71974a(interfaceC16204w1);
                                                    this.f9257k = C13441l.m71974a(list3);
                                                    this.f9258l = C13441l.m71974a(list5);
                                                    this.f9259m = C13441l.m71974a(str);
                                                    this.f9260n = C13441l.m71974a(list4);
                                                    this.f9261o = C13441l.m71974a(set);
                                                    this.f9262p = r15;
                                                    this.f9263q = i14;
                                                    this.f9264r = i13;
                                                    this.f9265s = i15;
                                                    this.f9266t = i16;
                                                    this.f9267u = 4;
                                                    objMo81726c2 = interfaceC16204w1.mo81726c(strValueOf3, this);
                                                    if (objMo81726c2 != objM10689f) {
                                                        r13 = r15;
                                                        r17 = r12;
                                                        r16 = r15;
                                                        r13.f9215v = (List) objMo81726c2;
                                                        r14 = r16;
                                                        r17 = r17;
                                                    }
                                                }
                                                return objM10689f;
                                            }
                                            r11.f9215v = list3;
                                            r14 = r11;
                                            r17 = r10;
                                            value = r14.m8595y0().getValue();
                                            r10 = r17;
                                            if (value.getCount() > 0) {
                                                r14.m8577E0(value);
                                                r10 = r17;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = null;
                                            r18 = r10;
                                            r18.mo73557d(obj2);
                                            throw th;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        r14 = c2009w3;
                                        r17 = mutex3;
                                        C15836a.f84054a.m80962q(r14.m8338O()).mo80955c(e, "同步海量表盘详情失败", new Object[0]);
                                        r10 = r17;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = null;
                                        r18 = mutex3;
                                        r18.mo73557d(obj2);
                                        throw th;
                                    }
                                    C20221e0 c20221e0 = C20221e0.f100007a;
                                    r10.mo73557d(null);
                                    return C20221e0.f100007a;
                                }
                                if (r14 != 3) {
                                    if (r14 != 4) {
                                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    C2009w c2009w4 = (C2009w) this.f9262p;
                                    C2009w c2009w5 = (C2009w) this.f9255i;
                                    Mutex mutex4 = (Mutex) this.f9254h;
                                    C20234p.m95621b(obj);
                                    r16 = c2009w5;
                                    objMo81726c2 = obj;
                                    r13 = c2009w4;
                                    r17 = mutex4;
                                    r13.f9215v = (List) objMo81726c2;
                                    r14 = r16;
                                    r17 = r17;
                                    value = r14.m8595y0().getValue();
                                    r10 = r17;
                                    if (value.getCount() > 0) {
                                        r14.m8577E0(value);
                                        r10 = r17;
                                    }
                                    C20221e0 c20221e1 = C20221e0.f100007a;
                                    r10.mo73557d(null);
                                    return C20221e0.f100007a;
                                }
                                i16 = this.f9266t;
                                i15 = this.f9265s;
                                i13 = this.f9264r;
                                i14 = this.f9263q;
                                set = (Set) this.f9261o;
                                list4 = (List) this.f9260n;
                                str = (String) this.f9259m;
                                List list9 = (List) this.f9258l;
                                list3 = (List) this.f9257k;
                                interfaceC16204w1 = (InterfaceC16204w1) this.f9256j;
                                r16 = (C2009w) this.f9255i;
                                r17 = (Mutex) this.f9254h;
                                try {
                                    C20234p.m95621b(obj);
                                    r12 = r17;
                                    list5 = list9;
                                    r15 = r16;
                                    String strValueOf4 = String.valueOf(i15);
                                    this.f9254h = r12;
                                    this.f9255i = r15;
                                    this.f9256j = C13441l.m71974a(interfaceC16204w1);
                                    this.f9257k = C13441l.m71974a(list3);
                                    this.f9258l = C13441l.m71974a(list5);
                                    this.f9259m = C13441l.m71974a(str);
                                    this.f9260n = C13441l.m71974a(list4);
                                    this.f9261o = C13441l.m71974a(set);
                                    this.f9262p = r15;
                                    this.f9263q = i14;
                                    this.f9264r = i13;
                                    this.f9265s = i15;
                                    this.f9266t = i16;
                                    this.f9267u = 4;
                                    objMo81726c2 = interfaceC16204w1.mo81726c(strValueOf4, this);
                                    if (objMo81726c2 != objM10689f) {
                                        r13 = r15;
                                        r17 = r12;
                                        r16 = r15;
                                        r13.f9215v = (List) objMo81726c2;
                                        r14 = r16;
                                        r17 = r17;
                                        value = r14.m8595y0().getValue();
                                        r10 = r17;
                                        if (value.getCount() > 0) {
                                            r14.m8577E0(value);
                                            r10 = r17;
                                        }
                                        C20221e0 c20221e2 = C20221e0.f100007a;
                                        r10.mo73557d(null);
                                        return C20221e0.f100007a;
                                    }
                                    return objM10689f;
                                } catch (Exception e11) {
                                    e = e11;
                                    r14 = r16;
                                    C15836a.f84054a.m80962q(r14.m8338O()).mo80955c(e, "同步海量表盘详情失败", new Object[0]);
                                    r10 = r17;
                                }
                            }
                            iM99171i = C21275b0.f103086a.m99171i("device_serial_num", -1);
                            if (iM99171i != -1) {
                                InterfaceC16204w1 interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                                String strValueOf5 = String.valueOf(iM99171i);
                                this.f9254h = mutex;
                                this.f9255i = r14;
                                this.f9256j = list;
                                this.f9257k = interfaceC16204w1Mo66941o;
                                this.f9263q = i10;
                                this.f9264r = 0;
                                this.f9265s = iM99171i;
                                this.f9267u = 2;
                                objMo81726c = interfaceC16204w1Mo66941o.mo81726c(strValueOf5, this);
                                if (objMo81726c != objM10689f) {
                                    Mutex mutex5 = mutex;
                                    i11 = i10;
                                    r10 = mutex5;
                                    interfaceC16204w1 = interfaceC16204w1Mo66941o;
                                    list2 = list;
                                    i12 = 0;
                                    r11 = r14;
                                    list3 = (List) objMo81726c;
                                    arrayList = new ArrayList();
                                    while (r5.hasNext()) {
                                        if (((C16512k) obj3).m83013i().length() > 0) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        numM93802v2 = C19604b0.m93802v(((C16512k) it.next()).m83010f());
                                        if (numM93802v2 != null) {
                                            arrayList2.add(numM93802v2);
                                        }
                                    }
                                    setM97519H0 = C20771a0.m97519H0(arrayList2);
                                    arrayList3 = new ArrayList();
                                    while (r11.hasNext()) {
                                        if (!setM97519H0.contains(C13431b.m71958e(((Number) obj4).intValue()))) {
                                            arrayList3.add(obj4);
                                        }
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        C15836a.f84054a.m80962q(r11.m8338O()).mo80953a("设备端海量表盘与本地记录数量对不上,主动拉取详情: missing=" + arrayList3, new Object[0]);
                                        C21275b0 c21275b1 = C21275b0.f103086a;
                                        iM99171i2 = c21275b1.m99171i("dial_type", 0);
                                        strM99174n = c21275b1.m99174n("massive_dial_id", "");
                                        strM99174n.getClass();
                                        if (C19614g0.m93923o0(strM99174n)) {
                                            List listM93879P1 = C19614g0.m93879P0(strM99174n, new String[]{SystemInfoUtil.COMMA}, false, 0, 6, null);
                                            arrayList4 = new ArrayList();
                                            it2 = listM93879P1.iterator();
                                            while (it2.hasNext()) {
                                                numM93802v = C19604b0.m93802v(C19614g0.m93920m1((String) it2.next()).toString());
                                                if (numM93802v != null) {
                                                    arrayList4.add(numM93802v);
                                                }
                                            }
                                            listM97725l = arrayList4;
                                        } else {
                                            listM97725l = C20803r.m97725l();
                                        }
                                        strValueOf = String.valueOf(iM99171i);
                                        strValueOf2 = String.valueOf(iM99171i2);
                                        this.f9254h = r10;
                                        this.f9255i = r11;
                                        this.f9256j = interfaceC16204w1;
                                        this.f9257k = C13441l.m71974a(list3);
                                        this.f9258l = C13441l.m71974a(arrayList3);
                                        this.f9259m = C13441l.m71974a(strM99174n);
                                        this.f9260n = C13441l.m71974a(listM97725l);
                                        this.f9261o = C13441l.m71974a(setM97519H0);
                                        this.f9263q = i11;
                                        this.f9264r = i12;
                                        this.f9265s = iM99171i;
                                        this.f9266t = iM99171i2;
                                        this.f9267u = 3;
                                        if (r11.m8571o0(strValueOf, strValueOf2, listM97725l, this) != objM10689f) {
                                            int i22 = i11;
                                            set = setM97519H0;
                                            i13 = i12;
                                            i14 = i22;
                                            r15 = r11;
                                            i15 = iM99171i;
                                            i16 = iM99171i2;
                                            str = strM99174n;
                                            list4 = listM97725l;
                                            r12 = r10;
                                            list5 = arrayList3;
                                            String strValueOf6 = String.valueOf(i15);
                                            this.f9254h = r12;
                                            this.f9255i = r15;
                                            this.f9256j = C13441l.m71974a(interfaceC16204w1);
                                            this.f9257k = C13441l.m71974a(list3);
                                            this.f9258l = C13441l.m71974a(list5);
                                            this.f9259m = C13441l.m71974a(str);
                                            this.f9260n = C13441l.m71974a(list4);
                                            this.f9261o = C13441l.m71974a(set);
                                            this.f9262p = r15;
                                            this.f9263q = i14;
                                            this.f9264r = i13;
                                            this.f9265s = i15;
                                            this.f9266t = i16;
                                            this.f9267u = 4;
                                            objMo81726c2 = interfaceC16204w1.mo81726c(strValueOf6, this);
                                            if (objMo81726c2 != objM10689f) {
                                                r13 = r15;
                                                r17 = r12;
                                                r16 = r15;
                                                r13.f9215v = (List) objMo81726c2;
                                                r14 = r16;
                                                r17 = r17;
                                            }
                                        }
                                    } else {
                                        r11.f9215v = list3;
                                        r14 = r11;
                                        r17 = r10;
                                    }
                                    value = r14.m8595y0().getValue();
                                    r10 = r17;
                                    if (value.getCount() > 0) {
                                        r14.m8577E0(value);
                                        r10 = r17;
                                    }
                                }
                                return objM10689f;
                            }
                            try {
                                C15836a.f84054a.m80962q(r14.m8338O()).mo80959n("设备序列号为空,无法同步海量表盘详情", new Object[0]);
                                r10 = mutex;
                            } catch (Throwable th4) {
                                th = th4;
                                obj2 = null;
                                r18 = mutex;
                                r18.mo73557d(obj2);
                                throw th;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            r17 = mutex;
                            C15836a.f84054a.m80962q(r14.m8338O()).mo80955c(e, "同步海量表盘详情失败", new Object[0]);
                            r10 = r17;
                        }
                        C20221e0 c20221e3 = C20221e0.f100007a;
                        r10.mo73557d(null);
                        return C20221e0.f100007a;
                    } catch (Throwable th5) {
                        th = th5;
                        r10 = mutex;
                        obj2 = null;
                        r18 = r10;
                        r18.mo73557d(obj2);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj2 = null;
                }
            } catch (Exception e13) {
                e = e13;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C2009w() {
        C17762r.a aVar = C17762r.f90892k1;
        InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = aVar.m86958a().m86799K1();
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar2 = InterfaceC2033g0.f9327a;
        this.f9217x = C2030f.m8692F(interfaceC2041k0M86799K1, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Integer.valueOf(aVar.m86963f()));
        this.f9218y = C2030f.m8692F(aVar.m86958a().m86775D1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), 0);
        this.f9219z = C2030f.m8692F(aVar.m86958a().m86814P1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), new Theme());
        InterfaceC2057v<C2299w> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f9195A = interfaceC2057vM8675a;
        this.f9196B = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2058w<List<C2293t>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f9197C = interfaceC2058wM8759a;
        this.f9198D = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<AbstractC0359d> interfaceC2058wM8759a2 = C2045m0.m8759a(AbstractC0359d.b.f1174a);
        this.f9199E = interfaceC2058wM8759a2;
        this.f9200F = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Integer> interfaceC2058wM8759a3 = C2045m0.m8759a(Integer.valueOf(R.mipmap.device_battery_0));
        this.f9201G = interfaceC2058wM8759a3;
        this.f9202H = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<List<Object>> interfaceC2058wM8759a4 = C2045m0.m8759a(m8596z0());
        this.f9203I = interfaceC2058wM8759a4;
        this.f9204J = C2030f.m8696b(interfaceC2058wM8759a4);
        this.f9205K = new C19108l();
        this.f9206L = "";
        InterfaceC2058w<WeatherResponse.C12371b> interfaceC2058wM8759a5 = C2045m0.m8759a(new WeatherResponse.C12371b("", 0.0d, -1, 0.0d, "", 0.0d));
        this.f9207M = interfaceC2058wM8759a5;
        this.f9208N = C2030f.m8696b(interfaceC2058wM8759a5);
        m8339P(new a(null));
        m8339P(new b(null));
        m8339P(new c(null));
        m8339P(new d(null));
        this.f9211Q = 1000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public final C19103g m8548B0() {
        return (C19103g) this.f9213t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final void m8549K0(List<Integer> list) {
        m8339P(new i(list, null));
    }

    /* JADX INFO: renamed from: R */
    public static C19103g m8550R() {
        return new C19103g();
    }

    /* JADX INFO: renamed from: S */
    public static C19098b m8551S() {
        return new C19098b();
    }

    /* JADX INFO: renamed from: T */
    public static boolean m8552T(InterfaceC16567l interfaceC16567l, Object obj) {
        return ((Boolean) interfaceC16567l.invoke(obj)).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public static CharSequence m8553U(int i10) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%03d", Arrays.copyOf(new Object[]{Integer.valueOf(i10 - 10000)}, 1));
    }

    /* JADX INFO: renamed from: V */
    public static boolean m8554V(Object obj) {
        obj.getClass();
        return obj instanceof C0423t.a;
    }

    /* JADX INFO: renamed from: W */
    public static C20221e0 m8555W(C2009w c2009w, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c2009w.m8338O()).mo80954b("请求天气数据异常：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    public static C20221e0 m8556X(C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Y */
    public static C20221e0 m8557Y(C2009w c2009w, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c2009w.m8338O()).mo80954b("请求预览图错误：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l0 */
    private final void m8570l0() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        List<Object> listM97517F0 = C20771a0.m97517F0(this.f9203I.getValue());
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        if (aVar.m99412h(bArrM99168c, 58) != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM97517F0) {
                if ((obj instanceof C2243b0) && ((C2243b0) obj).m9369d() == EnumC2246c0.ELECTRONIC_CARD) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                listM97517F0.add(5, new C2243b0(EnumC2246c0.ELECTRONIC_CARD, R.mipmap.device_electronic_card, R.string.device_card, R.mipmap.device_electronic_card_bg));
                this.f9203I.setValue(listM97517F0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x0303  */
    /* JADX WARN: Code duplicated, block: B:110:0x0312  */
    /* JADX WARN: Code duplicated, block: B:111:0x0314  */
    /* JADX WARN: Code duplicated, block: B:116:0x0321 A[Catch: Exception -> 0x0066, TRY_ENTER, TryCatch #6 {Exception -> 0x0066, blocks: (B:15:0x0061, B:22:0x008f, B:120:0x037b, B:121:0x038c, B:123:0x0392, B:125:0x03a2, B:128:0x03d2, B:129:0x03d6, B:131:0x03dc, B:116:0x0321), top: B:149:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0372  */
    /* JADX WARN: Code duplicated, block: B:119:0x0374  */
    /* JADX WARN: Code duplicated, block: B:123:0x0392 A[Catch: Exception -> 0x0066, TryCatch #6 {Exception -> 0x0066, blocks: (B:15:0x0061, B:22:0x008f, B:120:0x037b, B:121:0x038c, B:123:0x0392, B:125:0x03a2, B:128:0x03d2, B:129:0x03d6, B:131:0x03dc, B:116:0x0321), top: B:149:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:125:0x03a2 A[Catch: Exception -> 0x0066, TryCatch #6 {Exception -> 0x0066, blocks: (B:15:0x0061, B:22:0x008f, B:120:0x037b, B:121:0x038c, B:123:0x0392, B:125:0x03a2, B:128:0x03d2, B:129:0x03d6, B:131:0x03dc, B:116:0x0321), top: B:149:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:131:0x03dc A[Catch: Exception -> 0x0066, TRY_LEAVE, TryCatch #6 {Exception -> 0x0066, blocks: (B:15:0x0061, B:22:0x008f, B:120:0x037b, B:121:0x038c, B:123:0x0392, B:125:0x03a2, B:128:0x03d2, B:129:0x03d6, B:131:0x03dc, B:116:0x0321), top: B:149:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0250 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01d8 A[Catch: Exception -> 0x0216, TryCatch #5 {Exception -> 0x0216, blocks: (B:65:0x01c1, B:66:0x01d2, B:68:0x01d8, B:73:0x01ed, B:77:0x021b, B:79:0x0225), top: B:147:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ed A[Catch: Exception -> 0x0216, TryCatch #5 {Exception -> 0x0216, blocks: (B:65:0x01c1, B:66:0x01d2, B:68:0x01d8, B:73:0x01ed, B:77:0x021b, B:79:0x0225), top: B:147:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x021b A[Catch: Exception -> 0x0216, TryCatch #5 {Exception -> 0x0216, blocks: (B:65:0x01c1, B:66:0x01d2, B:68:0x01d8, B:73:0x01ed, B:77:0x021b, B:79:0x0225), top: B:147:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0225 A[Catch: Exception -> 0x0216, TRY_LEAVE, TryCatch #5 {Exception -> 0x0216, blocks: (B:65:0x01c1, B:66:0x01d2, B:68:0x01d8, B:73:0x01ed, B:77:0x021b, B:79:0x0225), top: B:147:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:88:0x0263 A[Catch: Exception -> 0x0254, TRY_LEAVE, TryCatch #7 {Exception -> 0x0254, blocks: (B:82:0x0250, B:86:0x025b, B:88:0x0263), top: B:150:0x0250 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x028e  */
    /* JADX WARN: Code duplicated, block: B:93:0x029a A[PHI: r1 r5 r8 r9 r14 r15
      0x029a: PHI (r1v7 java.util.List) = (r1v6 java.util.List), (r1v8 java.util.List) binds: [B:87:0x0261, B:100:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x029a: PHI (r5v6 ml.w1) = (r5v5 ml.w1), (r5v8 ml.w1) binds: [B:87:0x0261, B:100:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x029a: PHI (r8v15 java.lang.String) = (r8v14 java.lang.String), (r8v17 java.lang.String) binds: [B:87:0x0261, B:100:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x029a: PHI (r9v16 java.lang.String) = (r9v7 java.lang.String), (r9v17 java.lang.String) binds: [B:87:0x0261, B:100:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x029a: PHI (r14v9 java.util.List<java.lang.Integer>) = (r14v7 java.util.List<java.lang.Integer>), (r14v10 java.util.List<java.lang.Integer>) binds: [B:87:0x0261, B:100:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x029a: PHI (r15v12 java.lang.String) = (r15v10 java.lang.String), (r15v13 java.lang.String) binds: [B:87:0x0261, B:100:0x02b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x041f, code lost:
    
        if (r8.mo81724a(r9, r2) == r4) goto L133;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x01ed, please report this as an issue */
    /* JADX INFO: renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8571o0(String str, String str2, List<Integer> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        f fVar;
        C2009w c2009w;
        String language;
        List<Integer> list2;
        String str3;
        InterfaceC16204w1 interfaceC16204w1;
        List list3;
        String str4;
        String str5;
        String str6;
        String str7;
        InterfaceC16204w1 interfaceC16204w2;
        List list4;
        String str8;
        DetailedDialResponse detailedDialResponse;
        ArrayList arrayList;
        List<Integer> list5;
        String str9;
        String str10;
        boolean z10;
        C16512k c16512k;
        ArrayList arrayList2;
        String strM97542h0;
        String str11;
        String str12;
        List<Integer> list6;
        String str13;
        List list7;
        boolean z11;
        DetailedDialResponse detailedDialResponse2;
        ArrayList arrayList3;
        String strM67106e;
        Integer numM93802v;
        C16512k c16512k2;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f9248t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9248t = i10 - Integer.MIN_VALUE;
                c2009w = this;
            } else {
                c2009w = this;
                fVar = c2009w.new f(interfaceC2014e);
            }
        } else {
            c2009w = this;
            fVar = c2009w.new f(interfaceC2014e);
        }
        Object objM92533d = fVar.f9246r;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f9248t;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM92533d);
                language = C8191c.m43374c().getLanguage();
                InterfaceC16204w1 interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list) {
                    if (((Number) obj).intValue() < 10000) {
                        arrayList4.add(obj);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    Integer numM93802v2 = C19604b0.m93802v(str2);
                    if ((numM93802v2 != null ? numM93802v2.intValue() : 0) > 0) {
                        try {
                            C19098b c19098bM8573u0 = c2009w.m8573u0();
                            ArrayList arrayList5 = new ArrayList(C20804s.m97735v(arrayList4, 10));
                            Iterator it = arrayList4.iterator();
                            while (it.hasNext()) {
                                try {
                                    int iIntValue = ((Number) it.next()).intValue();
                                    str8 = str2;
                                    try {
                                        C20232n c20232nM95628a = C20238t.m95628a("dialNum", str8);
                                        C15518n0 c15518n0 = C15518n0.f83341a;
                                        arrayList5.add(C20795m0.m97645k(c20232nM95628a, C20238t.m95628a("dialId", String.format("%03d", Arrays.copyOf(new Object[]{C13431b.m71958e(iIntValue)}, 1)))));
                                    } catch (Exception e10) {
                                        e = e10;
                                        list2 = list;
                                        str7 = language;
                                        str3 = str8;
                                        interfaceC16204w2 = interfaceC16204w1Mo66941o;
                                        list4 = arrayList4;
                                        str4 = str;
                                        C15836a.f84054a.m80962q(c2009w.m8338O()).mo80955c(e, "拉取普通海量表盘详情失败", new Object[0]);
                                        String str14 = str7;
                                        interfaceC16204w1 = interfaceC16204w2;
                                        language = str14;
                                        list3 = list4;
                                        arrayList2 = new ArrayList();
                                        for (Object obj2 : list2) {
                                            if (((Number) obj2).intValue() >= 10000) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            if (z11) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                                                @Override // no.InterfaceC16567l
                                                public final Object invoke(Object obj3) {
                                                    return C2009w.m8553U(((Integer) obj3).intValue());
                                                }
                                            }, 30, null);
                                            C19098b c19098bM8573u1 = c2009w.m8573u0();
                                            language.getClass();
                                            fVar.f9236h = str4;
                                            fVar.f9237i = C13441l.m71974a(str3);
                                            fVar.f9238j = C13441l.m71974a(list2);
                                            fVar.f9239k = C13441l.m71974a(language);
                                            fVar.f9240l = interfaceC16204w1;
                                            fVar.f9241m = C13441l.m71974a(list3);
                                            fVar.f9242n = C13441l.m71974a(arrayList2);
                                            fVar.f9243o = C13441l.m71974a(strM97542h0);
                                            fVar.f9248t = 3;
                                            objM92533d = c19098bM8573u1.m92534e(str4, strM97542h0, language, fVar);
                                            if (objM92533d == objM10689f) {
                                                str11 = language;
                                                str12 = str4;
                                                list6 = list2;
                                                str13 = str3;
                                                list7 = arrayList2;
                                                detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                                                List<DetailedDialResponse.C12365b> listM67098d = detailedDialResponse2.m67098d();
                                                arrayList3 = new ArrayList();
                                                for (DetailedDialResponse.C12365b c12365b : listM67098d) {
                                                    strM67106e = c12365b.m67106e();
                                                    numM93802v = C19604b0.m93802v(strM67106e);
                                                    if (numM93802v != null) {
                                                        c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                                                    } else {
                                                        c16512k2 = null;
                                                    }
                                                    if (c16512k2 != null) {
                                                        arrayList3.add(c16512k2);
                                                    }
                                                }
                                                if (!arrayList3.isEmpty()) {
                                                    fVar.f9236h = C13441l.m71974a(str12);
                                                    fVar.f9237i = C13441l.m71974a(str13);
                                                    fVar.f9238j = C13441l.m71974a(list6);
                                                    fVar.f9239k = C13441l.m71974a(str11);
                                                    fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                                                    fVar.f9241m = C13441l.m71974a(list3);
                                                    fVar.f9242n = C13441l.m71974a(list7);
                                                    fVar.f9243o = C13441l.m71974a(strM97542h0);
                                                    fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                                                    fVar.f9245q = C13441l.m71974a(arrayList3);
                                                    fVar.f9248t = 4;
                                                }
                                            }
                                            return objM10689f;
                                        }
                                        return C20221e0.f100007a;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    str8 = str2;
                                }
                            }
                            str6 = str2;
                            try {
                                language.getClass();
                                str5 = str;
                                try {
                                    fVar.f9236h = str5;
                                    fVar.f9237i = C13441l.m71974a(str6);
                                    fVar.f9238j = list;
                                    fVar.f9239k = language;
                                    fVar.f9240l = interfaceC16204w1Mo66941o;
                                    fVar.f9241m = C13441l.m71974a(arrayList4);
                                    fVar.f9248t = 1;
                                    objM92533d = c19098bM8573u0.m92533d(arrayList5, language, fVar);
                                    if (objM92533d != objM10689f) {
                                        list2 = list;
                                        str7 = language;
                                        str4 = str5;
                                        str3 = str6;
                                        interfaceC16204w2 = interfaceC16204w1Mo66941o;
                                        list4 = arrayList4;
                                        detailedDialResponse = (DetailedDialResponse) objM92533d;
                                        List<DetailedDialResponse.C12365b> listM67098d2 = detailedDialResponse.m67098d();
                                        arrayList = new ArrayList();
                                        for (DetailedDialResponse.C12365b c12365b2 : listM67098d2) {
                                            if (c12365b2.m67105d().length() == 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                C15836a.f84054a.m80962q(c2009w.m8338O()).mo80959n("普通表盘详情为空壳,dialNum 可能不匹配: dialId=" + c12365b2.m67106e(), new Object[0]);
                                            } else {
                                                String strM67106e2 = c12365b2.m67106e();
                                                Integer numM93802v3 = C19604b0.m93802v(strM67106e2);
                                                if (numM93802v3 != null) {
                                                }
                                                if (c16512k != null) {
                                                    arrayList.add(c16512k);
                                                }
                                                str4 = str4;
                                            }
                                            if (c16512k != null) {
                                                arrayList.add(c16512k);
                                            }
                                            str4 = str4;
                                        }
                                        str4 = str4;
                                        if (!arrayList.isEmpty()) {
                                            String str15 = str7;
                                            interfaceC16204w1 = interfaceC16204w2;
                                            language = str15;
                                            list3 = list4;
                                            arrayList2 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (((Number) obj2).intValue() >= 10000) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                                                    @Override // no.InterfaceC16567l
                                                    public final Object invoke(Object obj3) {
                                                        return C2009w.m8553U(((Integer) obj3).intValue());
                                                    }
                                                }, 30, null);
                                                C19098b c19098bM8573u2 = c2009w.m8573u0();
                                                language.getClass();
                                                fVar.f9236h = str4;
                                                fVar.f9237i = C13441l.m71974a(str3);
                                                fVar.f9238j = C13441l.m71974a(list2);
                                                fVar.f9239k = C13441l.m71974a(language);
                                                fVar.f9240l = interfaceC16204w1;
                                                fVar.f9241m = C13441l.m71974a(list3);
                                                fVar.f9242n = C13441l.m71974a(arrayList2);
                                                fVar.f9243o = C13441l.m71974a(strM97542h0);
                                                fVar.f9248t = 3;
                                                objM92533d = c19098bM8573u2.m92534e(str4, strM97542h0, language, fVar);
                                                if (objM92533d == objM10689f) {
                                                    str11 = language;
                                                    str12 = str4;
                                                    list6 = list2;
                                                    str13 = str3;
                                                    list7 = arrayList2;
                                                    detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                                                    List<DetailedDialResponse.C12365b> listM67098d3 = detailedDialResponse2.m67098d();
                                                    arrayList3 = new ArrayList();
                                                    while (r6.hasNext()) {
                                                        strM67106e = c12365b.m67106e();
                                                        numM93802v = C19604b0.m93802v(strM67106e);
                                                        if (numM93802v != null) {
                                                            c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                                                        } else {
                                                            c16512k2 = null;
                                                        }
                                                        if (c16512k2 != null) {
                                                            arrayList3.add(c16512k2);
                                                        }
                                                    }
                                                    if (!arrayList3.isEmpty()) {
                                                        fVar.f9236h = C13441l.m71974a(str12);
                                                        fVar.f9237i = C13441l.m71974a(str13);
                                                        fVar.f9238j = C13441l.m71974a(list6);
                                                        fVar.f9239k = C13441l.m71974a(str11);
                                                        fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                                                        fVar.f9241m = C13441l.m71974a(list3);
                                                        fVar.f9242n = C13441l.m71974a(list7);
                                                        fVar.f9243o = C13441l.m71974a(strM97542h0);
                                                        fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                                                        fVar.f9245q = C13441l.m71974a(arrayList3);
                                                        fVar.f9248t = 4;
                                                    }
                                                }
                                            }
                                            return C20221e0.f100007a;
                                        }
                                        fVar.f9236h = str4;
                                        fVar.f9237i = C13441l.m71974a(str3);
                                        fVar.f9238j = list2;
                                        fVar.f9239k = str7;
                                        fVar.f9240l = interfaceC16204w2;
                                        fVar.f9241m = C13441l.m71974a(list4);
                                        fVar.f9242n = C13441l.m71974a(detailedDialResponse);
                                        fVar.f9243o = C13441l.m71974a(arrayList);
                                        fVar.f9248t = 2;
                                        if (interfaceC16204w2.mo81724a(arrayList, fVar) != objM10689f) {
                                            list5 = list2;
                                            str9 = str3;
                                            str10 = str4;
                                            String str16 = str7;
                                            interfaceC16204w1 = interfaceC16204w2;
                                            language = str16;
                                            list3 = list4;
                                            str4 = str10;
                                            str3 = str9;
                                            list2 = list5;
                                            arrayList2 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (((Number) obj2).intValue() >= 10000) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                                                    @Override // no.InterfaceC16567l
                                                    public final Object invoke(Object obj3) {
                                                        return C2009w.m8553U(((Integer) obj3).intValue());
                                                    }
                                                }, 30, null);
                                                C19098b c19098bM8573u3 = c2009w.m8573u0();
                                                language.getClass();
                                                fVar.f9236h = str4;
                                                fVar.f9237i = C13441l.m71974a(str3);
                                                fVar.f9238j = C13441l.m71974a(list2);
                                                fVar.f9239k = C13441l.m71974a(language);
                                                fVar.f9240l = interfaceC16204w1;
                                                fVar.f9241m = C13441l.m71974a(list3);
                                                fVar.f9242n = C13441l.m71974a(arrayList2);
                                                fVar.f9243o = C13441l.m71974a(strM97542h0);
                                                fVar.f9248t = 3;
                                                objM92533d = c19098bM8573u3.m92534e(str4, strM97542h0, language, fVar);
                                                if (objM92533d == objM10689f) {
                                                    str11 = language;
                                                    str12 = str4;
                                                    list6 = list2;
                                                    str13 = str3;
                                                    list7 = arrayList2;
                                                    detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                                                    List<DetailedDialResponse.C12365b> listM67098d4 = detailedDialResponse2.m67098d();
                                                    arrayList3 = new ArrayList();
                                                    while (r6.hasNext()) {
                                                        strM67106e = c12365b.m67106e();
                                                        numM93802v = C19604b0.m93802v(strM67106e);
                                                        if (numM93802v != null) {
                                                            c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                                                        } else {
                                                            c16512k2 = null;
                                                        }
                                                        if (c16512k2 != null) {
                                                            arrayList3.add(c16512k2);
                                                        }
                                                    }
                                                    if (!arrayList3.isEmpty()) {
                                                        fVar.f9236h = C13441l.m71974a(str12);
                                                        fVar.f9237i = C13441l.m71974a(str13);
                                                        fVar.f9238j = C13441l.m71974a(list6);
                                                        fVar.f9239k = C13441l.m71974a(str11);
                                                        fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                                                        fVar.f9241m = C13441l.m71974a(list3);
                                                        fVar.f9242n = C13441l.m71974a(list7);
                                                        fVar.f9243o = C13441l.m71974a(strM97542h0);
                                                        fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                                                        fVar.f9245q = C13441l.m71974a(arrayList3);
                                                        fVar.f9248t = 4;
                                                    }
                                                }
                                            }
                                            return C20221e0.f100007a;
                                        }
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    list2 = list;
                                    str7 = language;
                                    str3 = str6;
                                    interfaceC16204w2 = interfaceC16204w1Mo66941o;
                                    list4 = arrayList4;
                                    str4 = str5;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                str5 = str;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            str5 = str;
                            str6 = str2;
                        }
                    }
                    return objM10689f;
                }
                if (!arrayList4.isEmpty()) {
                    C15836a.f84054a.m80962q(c2009w.m8338O()).mo80959n("dialNum 未就绪(0x1C MoreDial 未到),跳过普通表盘详情拉取: ids=" + arrayList4, new Object[0]);
                }
                list2 = list;
                str3 = str2;
                interfaceC16204w1 = interfaceC16204w1Mo66941o;
                list3 = arrayList4;
                str4 = str;
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    if (((Number) obj2).intValue() >= 10000) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj3) {
                            return C2009w.m8553U(((Integer) obj3).intValue());
                        }
                    }, 30, null);
                    C19098b c19098bM8573u4 = c2009w.m8573u0();
                    language.getClass();
                    fVar.f9236h = str4;
                    fVar.f9237i = C13441l.m71974a(str3);
                    fVar.f9238j = C13441l.m71974a(list2);
                    fVar.f9239k = C13441l.m71974a(language);
                    fVar.f9240l = interfaceC16204w1;
                    fVar.f9241m = C13441l.m71974a(list3);
                    fVar.f9242n = C13441l.m71974a(arrayList2);
                    fVar.f9243o = C13441l.m71974a(strM97542h0);
                    fVar.f9248t = 3;
                    objM92533d = c19098bM8573u4.m92534e(str4, strM97542h0, language, fVar);
                    if (objM92533d == objM10689f) {
                        str11 = language;
                        str12 = str4;
                        list6 = list2;
                        str13 = str3;
                        list7 = arrayList2;
                        detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                        List<DetailedDialResponse.C12365b> listM67098d5 = detailedDialResponse2.m67098d();
                        arrayList3 = new ArrayList();
                        while (r6.hasNext()) {
                            strM67106e = c12365b.m67106e();
                            numM93802v = C19604b0.m93802v(strM67106e);
                            if (numM93802v != null) {
                                c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                            } else {
                                c16512k2 = null;
                            }
                            if (c16512k2 != null) {
                                arrayList3.add(c16512k2);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            fVar.f9236h = C13441l.m71974a(str12);
                            fVar.f9237i = C13441l.m71974a(str13);
                            fVar.f9238j = C13441l.m71974a(list6);
                            fVar.f9239k = C13441l.m71974a(str11);
                            fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                            fVar.f9241m = C13441l.m71974a(list3);
                            fVar.f9242n = C13441l.m71974a(list7);
                            fVar.f9243o = C13441l.m71974a(strM97542h0);
                            fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                            fVar.f9245q = C13441l.m71974a(arrayList3);
                            fVar.f9248t = 4;
                        }
                    }
                    return objM10689f;
                }
                return C20221e0.f100007a;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    list4 = (List) fVar.f9241m;
                    interfaceC16204w2 = (InterfaceC16204w1) fVar.f9240l;
                    str7 = (String) fVar.f9239k;
                    list5 = (List) fVar.f9238j;
                    str9 = (String) fVar.f9237i;
                    str10 = (String) fVar.f9236h;
                    try {
                        C20234p.m95621b(objM92533d);
                        String str17 = str7;
                        interfaceC16204w1 = interfaceC16204w2;
                        language = str17;
                        list3 = list4;
                        str4 = str10;
                        str3 = str9;
                        list2 = list5;
                    } catch (Exception e15) {
                        e = e15;
                        str4 = str10;
                        str3 = str9;
                        list2 = list5;
                        C15836a.f84054a.m80962q(c2009w.m8338O()).mo80955c(e, "拉取普通海量表盘详情失败", new Object[0]);
                        String str18 = str7;
                        interfaceC16204w1 = interfaceC16204w2;
                        language = str18;
                        list3 = list4;
                    }
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        if (((Number) obj2).intValue() >= 10000) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                            @Override // no.InterfaceC16567l
                            public final Object invoke(Object obj3) {
                                return C2009w.m8553U(((Integer) obj3).intValue());
                            }
                        }, 30, null);
                        C19098b c19098bM8573u5 = c2009w.m8573u0();
                        language.getClass();
                        fVar.f9236h = str4;
                        fVar.f9237i = C13441l.m71974a(str3);
                        fVar.f9238j = C13441l.m71974a(list2);
                        fVar.f9239k = C13441l.m71974a(language);
                        fVar.f9240l = interfaceC16204w1;
                        fVar.f9241m = C13441l.m71974a(list3);
                        fVar.f9242n = C13441l.m71974a(arrayList2);
                        fVar.f9243o = C13441l.m71974a(strM97542h0);
                        fVar.f9248t = 3;
                        objM92533d = c19098bM8573u5.m92534e(str4, strM97542h0, language, fVar);
                        if (objM92533d == objM10689f) {
                            str11 = language;
                            str12 = str4;
                            list6 = list2;
                            str13 = str3;
                            list7 = arrayList2;
                            detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                            List<DetailedDialResponse.C12365b> listM67098d6 = detailedDialResponse2.m67098d();
                            arrayList3 = new ArrayList();
                            while (r6.hasNext()) {
                                strM67106e = c12365b.m67106e();
                                numM93802v = C19604b0.m93802v(strM67106e);
                                if (numM93802v != null) {
                                    c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                                } else {
                                    c16512k2 = null;
                                }
                                if (c16512k2 != null) {
                                    arrayList3.add(c16512k2);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                fVar.f9236h = C13441l.m71974a(str12);
                                fVar.f9237i = C13441l.m71974a(str13);
                                fVar.f9238j = C13441l.m71974a(list6);
                                fVar.f9239k = C13441l.m71974a(str11);
                                fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                                fVar.f9241m = C13441l.m71974a(list3);
                                fVar.f9242n = C13441l.m71974a(list7);
                                fVar.f9243o = C13441l.m71974a(strM97542h0);
                                fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                                fVar.f9245q = C13441l.m71974a(arrayList3);
                                fVar.f9248t = 4;
                            }
                        }
                        return objM10689f;
                    }
                } else if (i11 == 3) {
                    strM97542h0 = (String) fVar.f9243o;
                    list7 = (List) fVar.f9242n;
                    list3 = (List) fVar.f9241m;
                    interfaceC16204w1 = (InterfaceC16204w1) fVar.f9240l;
                    str11 = (String) fVar.f9239k;
                    list6 = (List) fVar.f9238j;
                    str13 = (String) fVar.f9237i;
                    String str19 = (String) fVar.f9236h;
                    C20234p.m95621b(objM92533d);
                    str12 = str19;
                    detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                    List<DetailedDialResponse.C12365b> listM67098d7 = detailedDialResponse2.m67098d();
                    arrayList3 = new ArrayList();
                    while (r6.hasNext()) {
                        strM67106e = c12365b.m67106e();
                        numM93802v = C19604b0.m93802v(strM67106e);
                        if (numM93802v != null) {
                            c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                        } else {
                            c16512k2 = null;
                        }
                        if (c16512k2 != null) {
                            arrayList3.add(c16512k2);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        fVar.f9236h = C13441l.m71974a(str12);
                        fVar.f9237i = C13441l.m71974a(str13);
                        fVar.f9238j = C13441l.m71974a(list6);
                        fVar.f9239k = C13441l.m71974a(str11);
                        fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                        fVar.f9241m = C13441l.m71974a(list3);
                        fVar.f9242n = C13441l.m71974a(list7);
                        fVar.f9243o = C13441l.m71974a(strM97542h0);
                        fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                        fVar.f9245q = C13441l.m71974a(arrayList3);
                        fVar.f9248t = 4;
                    }
                } else {
                    if (i11 != 4) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(objM92533d);
                }
                return C20221e0.f100007a;
            }
            list4 = (List) fVar.f9241m;
            interfaceC16204w2 = (InterfaceC16204w1) fVar.f9240l;
            String str20 = (String) fVar.f9239k;
            list2 = (List) fVar.f9238j;
            str3 = (String) fVar.f9237i;
            str4 = (String) fVar.f9236h;
            try {
                C20234p.m95621b(objM92533d);
                str4 = str4;
                str7 = str20;
                try {
                    detailedDialResponse = (DetailedDialResponse) objM92533d;
                    List<DetailedDialResponse.C12365b> listM67098d8 = detailedDialResponse.m67098d();
                    arrayList = new ArrayList();
                    while (r6.hasNext()) {
                        if (c12365b2.m67105d().length() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            C15836a.f84054a.m80962q(c2009w.m8338O()).mo80959n("普通表盘详情为空壳,dialNum 可能不匹配: dialId=" + c12365b2.m67106e(), new Object[0]);
                        } else {
                            String strM67106e3 = c12365b2.m67106e();
                            Integer numM93802v4 = C19604b0.m93802v(strM67106e3);
                            c16512k = numM93802v4 != null ? new C16512k(0, str4, String.valueOf(numM93802v4.intValue()), strM67106e3, 1, c12365b2.m67105d(), c12365b2.m67102a(), c12365b2.m67103b(), c12365b2.m67104c(), 1, null) : null;
                            if (c16512k != null) {
                                try {
                                    arrayList.add(c16512k);
                                } catch (Exception e16) {
                                    e = e16;
                                }
                            }
                            str4 = str4;
                        }
                        if (c16512k != null) {
                            arrayList.add(c16512k);
                        }
                        str4 = str4;
                    }
                    str4 = str4;
                    if (!arrayList.isEmpty()) {
                        String str110 = str7;
                        interfaceC16204w1 = interfaceC16204w2;
                        language = str110;
                        list3 = list4;
                        arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                            if (((Number) obj2).intValue() >= 10000) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                                @Override // no.InterfaceC16567l
                                public final Object invoke(Object obj3) {
                                    return C2009w.m8553U(((Integer) obj3).intValue());
                                }
                            }, 30, null);
                            C19098b c19098bM8573u6 = c2009w.m8573u0();
                            language.getClass();
                            fVar.f9236h = str4;
                            fVar.f9237i = C13441l.m71974a(str3);
                            fVar.f9238j = C13441l.m71974a(list2);
                            fVar.f9239k = C13441l.m71974a(language);
                            fVar.f9240l = interfaceC16204w1;
                            fVar.f9241m = C13441l.m71974a(list3);
                            fVar.f9242n = C13441l.m71974a(arrayList2);
                            fVar.f9243o = C13441l.m71974a(strM97542h0);
                            fVar.f9248t = 3;
                            objM92533d = c19098bM8573u6.m92534e(str4, strM97542h0, language, fVar);
                            if (objM92533d == objM10689f) {
                                str11 = language;
                                str12 = str4;
                                list6 = list2;
                                str13 = str3;
                                list7 = arrayList2;
                                detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                                List<DetailedDialResponse.C12365b> listM67098d9 = detailedDialResponse2.m67098d();
                                arrayList3 = new ArrayList();
                                while (r6.hasNext()) {
                                    strM67106e = c12365b.m67106e();
                                    numM93802v = C19604b0.m93802v(strM67106e);
                                    if (numM93802v != null) {
                                        c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                                    } else {
                                        c16512k2 = null;
                                    }
                                    if (c16512k2 != null) {
                                        arrayList3.add(c16512k2);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    fVar.f9236h = C13441l.m71974a(str12);
                                    fVar.f9237i = C13441l.m71974a(str13);
                                    fVar.f9238j = C13441l.m71974a(list6);
                                    fVar.f9239k = C13441l.m71974a(str11);
                                    fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                                    fVar.f9241m = C13441l.m71974a(list3);
                                    fVar.f9242n = C13441l.m71974a(list7);
                                    fVar.f9243o = C13441l.m71974a(strM97542h0);
                                    fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                                    fVar.f9245q = C13441l.m71974a(arrayList3);
                                    fVar.f9248t = 4;
                                }
                            }
                        }
                        return C20221e0.f100007a;
                    }
                    fVar.f9236h = str4;
                    fVar.f9237i = C13441l.m71974a(str3);
                    fVar.f9238j = list2;
                    fVar.f9239k = str7;
                    fVar.f9240l = interfaceC16204w2;
                    fVar.f9241m = C13441l.m71974a(list4);
                    fVar.f9242n = C13441l.m71974a(detailedDialResponse);
                    fVar.f9243o = C13441l.m71974a(arrayList);
                    fVar.f9248t = 2;
                    if (interfaceC16204w2.mo81724a(arrayList, fVar) != objM10689f) {
                        list5 = list2;
                        str9 = str3;
                        str10 = str4;
                        String str111 = str7;
                        interfaceC16204w1 = interfaceC16204w2;
                        language = str111;
                        list3 = list4;
                        str4 = str10;
                        str3 = str9;
                        list2 = list5;
                        arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                            if (((Number) obj2).intValue() >= 10000) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                                @Override // no.InterfaceC16567l
                                public final Object invoke(Object obj3) {
                                    return C2009w.m8553U(((Integer) obj3).intValue());
                                }
                            }, 30, null);
                            C19098b c19098bM8573u7 = c2009w.m8573u0();
                            language.getClass();
                            fVar.f9236h = str4;
                            fVar.f9237i = C13441l.m71974a(str3);
                            fVar.f9238j = C13441l.m71974a(list2);
                            fVar.f9239k = C13441l.m71974a(language);
                            fVar.f9240l = interfaceC16204w1;
                            fVar.f9241m = C13441l.m71974a(list3);
                            fVar.f9242n = C13441l.m71974a(arrayList2);
                            fVar.f9243o = C13441l.m71974a(strM97542h0);
                            fVar.f9248t = 3;
                            objM92533d = c19098bM8573u7.m92534e(str4, strM97542h0, language, fVar);
                            if (objM92533d == objM10689f) {
                                str11 = language;
                                str12 = str4;
                                list6 = list2;
                                str13 = str3;
                                list7 = arrayList2;
                                detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                                List<DetailedDialResponse.C12365b> listM67098d10 = detailedDialResponse2.m67098d();
                                arrayList3 = new ArrayList();
                                while (r6.hasNext()) {
                                    strM67106e = c12365b.m67106e();
                                    numM93802v = C19604b0.m93802v(strM67106e);
                                    if (numM93802v != null) {
                                        c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                                    } else {
                                        c16512k2 = null;
                                    }
                                    if (c16512k2 != null) {
                                        arrayList3.add(c16512k2);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    fVar.f9236h = C13441l.m71974a(str12);
                                    fVar.f9237i = C13441l.m71974a(str13);
                                    fVar.f9238j = C13441l.m71974a(list6);
                                    fVar.f9239k = C13441l.m71974a(str11);
                                    fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                                    fVar.f9241m = C13441l.m71974a(list3);
                                    fVar.f9242n = C13441l.m71974a(list7);
                                    fVar.f9243o = C13441l.m71974a(strM97542h0);
                                    fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                                    fVar.f9245q = C13441l.m71974a(arrayList3);
                                    fVar.f9248t = 4;
                                }
                            }
                        }
                        return C20221e0.f100007a;
                    }
                } catch (Exception e17) {
                    e = e17;
                    str4 = str4;
                }
            } catch (Exception e18) {
                e = e18;
                str7 = str20;
            }
            return objM10689f;
            C15836a.f84054a.m80962q(c2009w.m8338O()).mo80955c(e, "拉取普通海量表盘详情失败", new Object[0]);
            String str112 = str7;
            interfaceC16204w1 = interfaceC16204w2;
            language = str112;
            list3 = list4;
            arrayList2 = new ArrayList();
            while (r0.hasNext()) {
                if (((Number) obj2).intValue() >= 10000) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: bn.s
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj3) {
                        return C2009w.m8553U(((Integer) obj3).intValue());
                    }
                }, 30, null);
                C19098b c19098bM8573u8 = c2009w.m8573u0();
                language.getClass();
                fVar.f9236h = str4;
                fVar.f9237i = C13441l.m71974a(str3);
                fVar.f9238j = C13441l.m71974a(list2);
                fVar.f9239k = C13441l.m71974a(language);
                fVar.f9240l = interfaceC16204w1;
                fVar.f9241m = C13441l.m71974a(list3);
                fVar.f9242n = C13441l.m71974a(arrayList2);
                fVar.f9243o = C13441l.m71974a(strM97542h0);
                fVar.f9248t = 3;
                objM92533d = c19098bM8573u8.m92534e(str4, strM97542h0, language, fVar);
                if (objM92533d == objM10689f) {
                    str11 = language;
                    str12 = str4;
                    list6 = list2;
                    str13 = str3;
                    list7 = arrayList2;
                    detailedDialResponse2 = (DetailedDialResponse) objM92533d;
                    List<DetailedDialResponse.C12365b> listM67098d11 = detailedDialResponse2.m67098d();
                    arrayList3 = new ArrayList();
                    while (r6.hasNext()) {
                        strM67106e = c12365b.m67106e();
                        numM93802v = C19604b0.m93802v(strM67106e);
                        if (numM93802v != null) {
                            c16512k2 = new C16512k(0, str12, String.valueOf(numM93802v.intValue() + 10000), strM67106e, 2, c12365b.m67105d(), c12365b.m67102a(), c12365b.m67103b(), c12365b.m67104c(), 1, null);
                        } else {
                            c16512k2 = null;
                        }
                        if (c16512k2 != null) {
                            arrayList3.add(c16512k2);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        fVar.f9236h = C13441l.m71974a(str12);
                        fVar.f9237i = C13441l.m71974a(str13);
                        fVar.f9238j = C13441l.m71974a(list6);
                        fVar.f9239k = C13441l.m71974a(str11);
                        fVar.f9240l = C13441l.m71974a(interfaceC16204w1);
                        fVar.f9241m = C13441l.m71974a(list3);
                        fVar.f9242n = C13441l.m71974a(list7);
                        fVar.f9243o = C13441l.m71974a(strM97542h0);
                        fVar.f9244p = C13441l.m71974a(detailedDialResponse2);
                        fVar.f9245q = C13441l.m71974a(arrayList3);
                        fVar.f9248t = 4;
                    }
                }
                return objM10689f;
            }
            return C20221e0.f100007a;
        } catch (Exception e19) {
            C15836a.f84054a.m80962q(c2009w.m8338O()).mo80955c(e19, "拉取VIP海量表盘详情失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r0 */
    private final int m8572r0(int i10) {
        if (i10 == 0) {
            return R.mipmap.device_battery_0;
        }
        if (i10 <= 20) {
            return R.mipmap.device_battery_20;
        }
        if (i10 <= 40) {
            return R.mipmap.device_battery_40;
        }
        if (i10 <= 60) {
            return R.mipmap.device_battery_60;
        }
        return i10 <= 80 ? R.mipmap.device_battery_80 : R.mipmap.device_battery_100;
    }

    /* JADX INFO: renamed from: u0 */
    private final C19098b m8573u0() {
        return (C19098b) this.f9214u.getValue();
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2021a0<C2299w> m8574A0() {
        return this.f9196B;
    }

    /* JADX INFO: renamed from: C0 */
    public final ThemeConfig m8575C0() {
        return this.f9212s;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m8576D0(int i10) {
        C17762r.a aVar = C17762r.f90892k1;
        if (i10 == aVar.m86960c()) {
            InterfaceC2058w<AbstractC0359d> interfaceC2058w = this.f9199E;
            C21275b0 c21275b0 = C21275b0.f103086a;
            String strM99166o = C21275b0.m99166o(c21275b0, C11807bt.f66999J, null, 2, null);
            String str = strM99166o == null ? "" : strM99166o;
            String strM99166o2 = C21275b0.m99166o(c21275b0, "device_mac", null, 2, null);
            String str2 = strM99166o2 == null ? "" : strM99166o2;
            String strM99166o3 = C21275b0.m99166o(c21275b0, "device_firmware_version", null, 2, null);
            interfaceC2058w.setValue(new AbstractC0359d.a(str, str2, strM99166o3 == null ? "" : strM99166o3, true, false, 16, null));
            m8570l0();
            m8582J0();
            return;
        }
        if (i10 == aVar.m86963f()) {
            C21275b0 c21275b1 = C21275b0.f103086a;
            boolean zM99160b = C21275b0.m99160b(c21275b1, "device_bind_state", false, 2, null);
            InterfaceC2058w<AbstractC0359d> interfaceC2058w2 = this.f9199E;
            if (!zM99160b) {
                interfaceC2058w2.setValue(AbstractC0359d.b.f1174a);
                return;
            }
            String strM99166o4 = C21275b0.m99166o(c21275b1, C11807bt.f66999J, null, 2, null);
            String str3 = strM99166o4 == null ? "" : strM99166o4;
            String strM99166o5 = C21275b0.m99166o(c21275b1, "device_mac", null, 2, null);
            String str4 = strM99166o5 == null ? "" : strM99166o5;
            String strM99166o6 = C21275b0.m99166o(c21275b1, "device_firmware_version", null, 2, null);
            interfaceC2058w2.setValue(new AbstractC0359d.a(str3, str4, strM99166o6 == null ? "" : strM99166o6, false, false, 16, null));
            return;
        }
        if (i10 == aVar.m86964g()) {
            C21275b0 c21275b2 = C21275b0.f103086a;
            if (!C21275b0.m99160b(c21275b2, "device_bind_state", false, 2, null)) {
                InterfaceC2058w<AbstractC0359d> interfaceC2058w3 = this.f9199E;
                String strM99166o7 = C21275b0.m99166o(c21275b2, C11807bt.f66999J, null, 2, null);
                if (strM99166o7 == null) {
                    strM99166o7 = "";
                }
                String strM99166o8 = C21275b0.m99166o(c21275b2, "device_mac", null, 2, null);
                if (strM99166o8 == null) {
                    strM99166o8 = "";
                }
                String strM99166o9 = C21275b0.m99166o(c21275b2, "device_firmware_version", null, 2, null);
                interfaceC2058w3.setValue(new AbstractC0359d.c(strM99166o7, strM99166o8, strM99166o9 != null ? strM99166o9 : ""));
            }
            m8570l0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E0 */
    public final void m8577E0(Theme theme) {
        List<Integer> listM97725l;
        List<Integer> list;
        int i10;
        String strM99174n;
        Object next;
        String strM83013i;
        String strM99174n2;
        String strM83009e;
        int iM83012h;
        String strM83007c;
        String strM83006b;
        MassiveDialInfo value;
        theme.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        ThemeConfig themeConfig = (ThemeConfig) c21275b0.m99172k().m63907f("theme_config", ThemeConfig.class);
        this.f9212s = themeConfig;
        if (themeConfig != null) {
            ArrayList arrayList = new ArrayList();
            if (theme.getCount() > 0) {
                int i11 = 1;
                byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[]{0});
                C21328y0.a aVar = C21328y0.f103277a;
                bArrM99168c.getClass();
                if (aVar.m99412h(bArrM99168c, 42) == 1) {
                    arrayList.add(new C2293t(EnumC2305z.AI, R.mipmap.device_ai_dial, null, null, false, false, null, false, null, null, 0, null, 0, 0, 0, null, 65532, null));
                }
                if (aVar.m99412h(bArrM99168c, 62) == 1) {
                    arrayList.add(new C2293t(EnumC2305z.VIDEO, R.mipmap.device_video_dial, null, null, false, false, null, false, null, null, 0, null, 0, 0, 0, null, 65532, null));
                }
                arrayList.add(new C2293t(EnumC2305z.MASSIVE, R.mipmap.device_massive_dial, null, null, false, false, null, false, null, null, 0, null, 0, 0, 0, null, 65532, null));
                Integer num = this.f9209O;
                int iIntValue = num != null ? num.intValue() : theme.getDialIndex();
                C17762r.a aVar2 = C17762r.f90892k1;
                boolean zM86800K2 = aVar2.m86958a().m86800K2();
                if (!zM86800K2 || (value = aVar2.m86958a().m86852Z1().getValue()) == null || (listM97725l = value.getSerials()) == null) {
                    listM97725l = C20803r.m97725l();
                }
                int count = theme.getCount() - listM97725l.size();
                boolean z10 = !listM97725l.isEmpty() && count >= 0;
                if (zM86800K2 && listM97725l.size() > theme.getCount()) {
                    C15836a.f84054a.m80962q(m8338O()).mo80959n("0x4B 表盘数(" + listM97725l.size() + ")超过 0x1C 槽位数(" + theme.getCount() + "),按旧逻辑处理", new Object[0]);
                }
                Iterator<Integer> it = C18912h.m91904p(0, theme.getCount()).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((AbstractC20787i0) it).nextInt();
                    C21328y0.a aVar3 = C21328y0.f103277a;
                    ThemeConfig themeConfig2 = this.f9212s;
                    themeConfig2.getClass();
                    int iM99411g = aVar3.m99411g(themeConfig2.getSupportBgValue(), iNextInt);
                    ThemeConfig themeConfig3 = this.f9212s;
                    themeConfig3.getClass();
                    int iM99411g2 = aVar3.m99411g(themeConfig3.getBgStateValue(), iNextInt);
                    if (!z10 || iNextInt < count) {
                        list = listM97725l;
                        if (iM99411g == 0) {
                            arrayList.add(new C2293t(EnumC2305z.FIXED, R.mipmap.device_massive_dial, null, null, iM99411g2 == 1, false, null, iNextInt == iIntValue, null, null, 0, null, 0, 0, 0, null, 65388, null));
                        } else {
                            i10 = 1;
                            arrayList.add(new C2293t(EnumC2305z.CUSTOM, R.mipmap.device_custom_dial, null, null, iM99411g2 == 1, false, (iM99411g2 != 1 || (strM99174n = C21275b0.f103086a.m99174n("custom_dial_image_path", "")) == null) ? "" : strM99174n, iNextInt == iIntValue, null, null, 0, null, 0, 0, 0, null, 65324, null));
                        }
                        i11 = i10;
                        listM97725l = list;
                    } else {
                        Integer num2 = listM97725l.get(iNextInt - count);
                        Iterator<T> it2 = this.f9215v.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!C15526s.m79938b(C19604b0.m93802v(((C16512k) next).m83010f()), num2));
                        C16512k c16512k = (C16512k) next;
                        EnumC2305z enumC2305z = EnumC2305z.MASSIVE_INSTANCE;
                        int i12 = R.mipmap.device_massive_dial;
                        if (c16512k == null || (strM83013i = c16512k.m83013i()) == null) {
                            strM83013i = "";
                        }
                        boolean z11 = iM99411g == i11 ? i11 : 0;
                        boolean z12 = iM99411g2 == i11 ? i11 : 0;
                        if (iM99411g2 != i11 || (strM99174n2 = C21275b0.f103086a.m99174n("custom_dial_image_path", "")) == null) {
                            strM99174n2 = "";
                        }
                        String str = strM83013i;
                        boolean z13 = iNextInt == iIntValue ? i11 : 0;
                        if (c16512k == null || (strM83009e = c16512k.m83009e()) == null) {
                            strM83009e = "";
                        }
                        if (c16512k != null) {
                            iM83012h = c16512k.m83012h();
                            list = listM97725l;
                        } else {
                            list = listM97725l;
                            iM83012h = num2.intValue() >= 10000 ? 2 : 1;
                        }
                        String str2 = (c16512k == null || (strM83006b = c16512k.m83006b()) == null) ? "" : strM83006b;
                        num2.getClass();
                        arrayList.add(new C2293t(enumC2305z, i12, null, str, z11, z12, strM99174n2, z13, null, strM83009e, iM83012h, str2, num2.intValue(), iNextInt, c16512k != null ? c16512k.m83005a() : 0, (c16512k == null || (strM83007c = c16512k.m83007c()) == null) ? "" : strM83007c, BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER, null));
                    }
                    i10 = 1;
                    i11 = i10;
                    listM97725l = list;
                }
                m8587n0();
            }
            this.f9197C.setValue(arrayList);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m8578F0() {
        List<Object> listM97517F0 = C20771a0.m97517F0(this.f9203I.getValue());
        final InterfaceC16567l interfaceC16567l = new InterfaceC16567l() { // from class: bn.t
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2009w.m8554V(obj));
            }
        };
        if (listM97517F0.removeIf(new Predicate() { // from class: bn.u
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C2009w.m8552T(interfaceC16567l, obj);
            }
        })) {
            this.f9203I.setValue(listM97517F0);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m8579G0(C2276m0 c2276m0) {
        c2276m0.getClass();
        C1054s0.m5352b(this, null, new g(c2276m0, null), 1, null).m83781e(new InterfaceC16571p() { // from class: bn.q
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2009w.m8555W(this.f9192a, (C16731a) obj, (Throwable) obj2);
            }
        }).m83783j(new InterfaceC16571p() { // from class: bn.r
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2009w.m8556X((C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: H0 */
    public final void m8580H0(int i10) {
        List<C2293t> value = this.f9197C.getValue();
        if (value.isEmpty()) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("表盘列表为空，无法设置当前表盘", new Object[0]);
            return;
        }
        C2293t c2293t = (C2293t) C20771a0.m97535a0(value, i10);
        int iM9593b = ((c2293t != null ? c2293t.m9588o() : null) != EnumC2305z.MASSIVE_INSTANCE || c2293t.m9580g() < 0) ? C2295u.m9593b(value, i10) : c2293t.m9580g();
        this.f9209O = Integer.valueOf(iM9593b);
        this.f9210P = System.currentTimeMillis();
        C17762r.f90892k1.m86958a().m86813O3(iM9593b);
        m8339P(new h(null));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m8581I0(String str) {
        str.getClass();
        this.f9206L = str;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m8582J0() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[]{0, 0, 0, 0});
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        if (aVar.m99412h(bArrM99168c, 5) == 1) {
            C17762r.f90892k1.m86958a().m86808N1();
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m8583L0() {
        C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m8584M0(int i10) {
        this.f9201G.setValue(Integer.valueOf(m8572r0(C18912h.m91900l(i10, 0, 100))));
    }

    /* JADX INFO: renamed from: N0 */
    public final void m8585N0(C2299w c2299w, List<C2293t> list) {
        int i10;
        if (c2299w == null || list == null) {
            return;
        }
        List<C2293t> listM97517F0 = C20771a0.m97517F0(list);
        int iM9592a = C2295u.m9592a(listM97517F0);
        int size = listM97517F0.size();
        for (int i11 = iM9592a; i11 < size; i11++) {
            C2293t c2293t = listM97517F0.get(i11);
            if (c2293t.m9588o() != EnumC2305z.MASSIVE_INSTANCE && (i10 = i11 - iM9592a) < c2299w.m9611d().size()) {
                listM97517F0.set(i11, c2293t.m9575a((65527 & 1) != 0 ? c2293t.f10291a : null, (65527 & 2) != 0 ? c2293t.f10292b : 0, (65527 & 4) != 0 ? c2293t.f10293c : null, (65527 & 8) != 0 ? c2293t.f10294d : c2299w.m9611d().get(i10), (65527 & 16) != 0 ? c2293t.f10295e : false, (65527 & 32) != 0 ? c2293t.f10296f : false, (65527 & 64) != 0 ? c2293t.f10297g : null, (65527 & 128) != 0 ? c2293t.f10298h : false, (65527 & 256) != 0 ? c2293t.f10299i : null, (65527 & 512) != 0 ? c2293t.f10300j : null, (65527 & 1024) != 0 ? c2293t.f10301k : 0, (65527 & 2048) != 0 ? c2293t.f10302l : null, (65527 & 4096) != 0 ? c2293t.f10303m : 0, (65527 & 8192) != 0 ? c2293t.f10304n : 0, (65527 & 16384) != 0 ? c2293t.f10305o : 0, (65527 & 32768) != 0 ? c2293t.f10306p : null));
            }
        }
        this.f9197C.setValue(listM97517F0);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m8586m0() {
        List<Object> listM97517F0 = C20771a0.m97517F0(this.f9203I.getValue());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM97517F0) {
            if (obj instanceof C0423t.a) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            listM97517F0.add(new C0423t.a());
            this.f9203I.setValue(listM97517F0);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m8587n0() {
        C1054s0.m5352b(this, null, new e(null), 1, null).m83781e(new InterfaceC16571p() { // from class: bn.v
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2009w.m8557Y(this.f9194a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    public final void m8588p0() {
        C17762r.f90892k1.m86958a().m86942w1();
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC2041k0<Integer> m8589q0() {
        return this.f9202H;
    }

    /* JADX INFO: renamed from: s0 */
    public final InterfaceC2041k0<Integer> m8590s0() {
        return this.f9218y;
    }

    /* JADX INFO: renamed from: t0 */
    public final InterfaceC2041k0<List<Object>> m8591t0() {
        return this.f9204J;
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC2041k0<Integer> m8592v0() {
        return this.f9217x;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<AbstractC0359d> m8593w0() {
        return this.f9200F;
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<List<C2293t>> m8594x0() {
        return this.f9198D;
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC2041k0<Theme> m8595y0() {
        return this.f9219z;
    }

    /* JADX INFO: renamed from: z0 */
    public final List<Object> m8596z0() {
        List<Object> listM97730q = C20803r.m97730q(new C2243b0(EnumC2246c0.ALARM_CLOCK, R.mipmap.audio_alarm_clock, R.string.device_alarm_clock_reminder, R.mipmap.device_alarm_clock_bg), new C2243b0(EnumC2246c0.SMART_TAKE_PHOTO, R.mipmap.audio_take_photo, R.string.device_smart_photography, R.mipmap.device_smart_take_photo_bg), new C2243b0(EnumC2246c0.NOTIFICATION_PUSH, R.mipmap.audio_notification_push, R.string.device_message_push, R.mipmap.device_notification_push_bg), new C2243b0(EnumC2246c0.FIND_DEVICE, R.mipmap.audio_find_device, R.string.device_find_device, R.mipmap.device_find_device_bg), new C2243b0(EnumC2246c0.SYC_CONTACT, R.mipmap.audio_sync_contacts, R.string.device_sync_contacts, R.mipmap.device_sync_contacts_bg), new C2243b0(EnumC2246c0.MUSIC, R.mipmap.audio_music, R.string.device_music, R.mipmap.device_music_bg), new C2243b0(EnumC2246c0.FEEDBACK, R.mipmap.audio_feedback_icon, R.string.feedback_title, R.mipmap.device_electronic_card_bg), new C2243b0(EnumC2246c0.ABOUT, R.mipmap.audio_about_icon, R.string.mine_about, R.mipmap.device_album_bg));
        if (C21275b0.f103086a.m99167a("device_bind_state", false)) {
            listM97730q.add(new C0423t.a());
        }
        return listM97730q;
    }
}

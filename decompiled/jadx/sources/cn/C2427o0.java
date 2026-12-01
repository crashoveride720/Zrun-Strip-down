package cn;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.C2276m0;
import cm.EnumC2240a0;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.location.BDLocation;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.BuildConfig;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.bean.BadgeInfoReturn;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.zrun.R;
import com.zijun.zrun.model.WeatherResponse;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16036c2;
import ml.InterfaceC16041c7;
import nl.C16504d0;
import nl.C16505e;
import nl.C16513l;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import no.InterfaceC16573r;
import p016an.AbstractC0359d;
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
import p585ql.C17732f0;
import p585ql.C17762r;
import p585ql.C17774x;
import p614rp.C18248r0;
import p663ul.C19108l;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20230l;
import p739xn.C20234p;
import p766yo.C20841f3;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: cn.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2427o0 extends C1637f {

    /* JADX INFO: renamed from: S */
    public static final d f11184S = new d(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2057v<j> f11185A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2021a0<j> f11186B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<AbstractC0359d> f11187C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<AbstractC0359d> f11188D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2041k0<h> f11189E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2058w<c> f11190F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2041k0<c> f11191G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<Boolean> f11192H;

    /* JADX INFO: renamed from: I */
    public C17732f0 f11193I;

    /* JADX INFO: renamed from: J */
    public C17732f0.b f11194J;

    /* JADX INFO: renamed from: K */
    public String f11195K;

    /* JADX INFO: renamed from: L */
    public f f11196L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2041k0<BadgeInfoReturn> f11197M;

    /* JADX INFO: renamed from: N */
    public InterfaceC20820b2 f11198N;

    /* JADX INFO: renamed from: O */
    public long f11199O;

    /* JADX INFO: renamed from: P */
    public int f11200P;

    /* JADX INFO: renamed from: Q */
    public final C19108l f11201Q;

    /* JADX INFO: renamed from: R */
    public String f11202R;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<i> f11203s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<i> f11204t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<Integer> f11205u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Boolean> f11206v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<g> f11207w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<g> f11208x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f11209y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f11210z;

    /* JADX INFO: renamed from: cn.o0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$1", m71961f = "BadgeViewModel.kt", m71962l = {267}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11211h;

        /* JADX INFO: renamed from: i */
        public int f11212i;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2427o0.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11212i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                    if (strM99174n == null || strM99174n.length() == 0) {
                        C15836a.a aVar = C15836a.f84054a;
                        aVar.m80962q(C2427o0.this.m8338O()).mo80953a("💾 数据库设备状态:", new Object[0]);
                        aVar.m80962q(C2427o0.this.m8338O()).mo80953a("  └─ 设备存在: NO (KV中无设备MAC)", new Object[0]);
                    } else {
                        InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                        this.f11211h = C13441l.m71974a(strM99174n);
                        this.f11212i = 1;
                        obj = interfaceC16036c2Mo66942p.mo81755a(strM99174n, this);
                        if (obj == objM10689f) {
                            return objM10689f;
                        }
                    }
                    return C20221e0.f100007a;
                }
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C16513l c16513l = (C16513l) obj;
                C15836a.a aVar2 = C15836a.f84054a;
                aVar2.m80962q(C2427o0.this.m8338O()).mo80953a("💾 数据库设备状态:", new Object[0]);
                if (c16513l != null) {
                    aVar2.m80962q(C2427o0.this.m8338O()).mo80953a("  ├─ 设备存在: YES", new Object[0]);
                    aVar2.m80962q(C2427o0.this.m8338O()).mo80953a("  ├─ MAC: " + c16513l.m83016c(), new Object[0]);
                    aVar2.m80962q(C2427o0.this.m8338O()).mo80953a("  ├─ DeviceType: " + c16513l.m83014a(), new Object[0]);
                    aVar2.m80962q(C2427o0.this.m8338O()).mo80953a("  └─ ShapeType: " + c16513l.m83017d(), new Object[0]);
                } else {
                    aVar2.m80962q(C2427o0.this.m8338O()).mo80953a("  └─ 设备存在: NO (MAC地址对应的设备不存在)", new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80955c(e10, "查询数据库设备状态失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.o0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$2", m71961f = "BadgeViewModel.kt", m71962l = {304}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11214h;

        /* JADX INFO: renamed from: cn.o0$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2427o0 f11216a;

            public a(C2427o0 c2427o0) {
                this.f11216a = c2427o0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2276m0 c2276m0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f11216a.m10263w0(c2276m0);
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2427o0.this.new b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11214h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2276m0> interfaceC2021a0M86848Y1 = C17762r.f90892k1.m86958a().m86848Y1();
                a aVar = new a(C2427o0.this);
                this.f11214h = 1;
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
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.o0$c */
    public enum c {
        IDLE,
        FETCHING,
        SUCCESS,
        FAILED,
        TIMEOUT;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f11223g = C13782b.m73170a(m10270a());
    }

    /* JADX INFO: renamed from: cn.o0$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final int f11228a;

        /* JADX INFO: renamed from: b */
        public final String f11229b;

        /* JADX INFO: renamed from: c */
        public final String f11230c;

        public f(int i10, String str, String str2) {
            str.getClass();
            str2.getClass();
            this.f11228a = i10;
            this.f11229b = str;
            this.f11230c = str2;
        }

        /* JADX INFO: renamed from: a */
        public final int m10273a() {
            return this.f11228a;
        }

        /* JADX INFO: renamed from: b */
        public final String m10274b() {
            return this.f11229b;
        }

        /* JADX INFO: renamed from: c */
        public final String m10275c() {
            return this.f11230c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f11228a == fVar.f11228a && C15526s.m79938b(this.f11229b, fVar.f11229b) && C15526s.m79938b(this.f11230c, fVar.f11230c);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f11228a) * 31) + this.f11229b.hashCode()) * 31) + this.f11230c.hashCode();
        }

        public String toString() {
            return "PendingBadgeMedia(mediaType=" + this.f11228a + ", previewPath=" + this.f11229b + ", pushPath=" + this.f11230c + ")";
        }
    }

    /* JADX INFO: renamed from: cn.o0$g */
    public enum g {
        IDLE,
        PUSHING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f11236f = C13782b.m73170a(m10276a());
    }

    /* JADX INFO: renamed from: cn.o0$h */
    public enum h {
        ACTIVE_SYNC,
        INACTIVE_SYNC,
        ACTIVE_ADD_DEVICE;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f11241e = C13782b.m73170a(m10277a());
    }

    /* JADX INFO: renamed from: cn.o0$i */
    public enum i {
        VIDEO,
        DANMAKU,
        GIF,
        SINGLE,
        MULTI;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f11248g = C13782b.m73170a(m10278a());
    }

    /* JADX INFO: renamed from: cn.o0$k */
    public static final class k implements TaskListener {

        /* JADX INFO: renamed from: cn.o0$k$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$actionSend$1$onBegin$1", m71961f = "BadgeViewModel.kt", m71962l = {495}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11258h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2427o0 f11259i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2427o0 c2427o0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11259i = c2427o0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11259i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11258h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f11259i.f11207w.setValue(g.PUSHING);
                    this.f11259i.f11209y.setValue(C13431b.m71958e(0));
                    InterfaceC2057v interfaceC2057v = this.f11259i.f11185A;
                    j.d dVar = j.d.f11252a;
                    this.f11258h = 1;
                    if (interfaceC2057v.emit(dVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f11259i.m10244G0();
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.o0$k$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$actionSend$1$onCancel$1", m71961f = "BadgeViewModel.kt", m71962l = {548, 549}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11260h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2427o0 f11261i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2427o0 c2427o0, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11261i = c2427o0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f11261i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
            
                if (r5.emit(r1, r4) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11260h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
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
                this.f11261i.m10265y0();
                this.f11261i.m10264x0();
                this.f11261i.f11207w.setValue(g.FAILED);
                InterfaceC2057v interfaceC2057v = this.f11261i.f11185A;
                j.c cVar = j.c.f11251a;
                this.f11260h = 1;
                if (interfaceC2057v.emit(cVar, this) != objM10689f) {
                }
                return objM10689f;
                InterfaceC2057v interfaceC2057v2 = this.f11261i.f11185A;
                String string = StringUtils.getString(R.string.badge_error_transfer_canceled);
                string.getClass();
                j.i iVar = new j.i(string);
                this.f11260h = 2;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.o0$k$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$actionSend$1$onError$1", m71961f = "BadgeViewModel.kt", m71962l = {535}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11262h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2427o0 f11263i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2427o0 c2427o0, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11263i = c2427o0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f11263i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11262h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f11263i.m10265y0();
                    this.f11263i.m10264x0();
                    this.f11263i.f11207w.setValue(g.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f11263i.f11185A;
                    j.c cVar = j.c.f11251a;
                    this.f11262h = 1;
                    if (interfaceC2057v.emit(cVar, this) == objM10689f) {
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

        /* JADX INFO: renamed from: cn.o0$k$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$actionSend$1$onFinish$1", m71961f = "BadgeViewModel.kt", m71962l = {513, 522}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11264h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2427o0 f11265i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2427o0 c2427o0, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11265i = c2427o0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f11265i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
            
                if (r5.emit(r1, r4) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11264h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C2427o0 c2427o0 = this.f11265i;
                    this.f11264h = 1;
                    if (c2427o0.m10249h0(this) != objM10689f) {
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
                return C20221e0.f100007a;
                this.f11265i.m10262v0();
                this.f11265i.m10265y0();
                this.f11265i.m10264x0();
                this.f11265i.f11207w.setValue(g.SUCCESS);
                this.f11265i.f11209y.setValue(C13431b.m71958e(100));
                InterfaceC2057v interfaceC2057v = this.f11265i.f11185A;
                j.b bVar = j.b.f11250a;
                this.f11264h = 2;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.o0$k$e */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$actionSend$1$onProgress$1", m71961f = "BadgeViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11266h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2427o0 f11267i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f11268j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C2427o0 c2427o0, int i10, InterfaceC2014e<? super e> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11267i = c2427o0;
                this.f11268j = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new e(this.f11267i, this.f11268j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11266h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f11267i.m10245H0(this.f11268j);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public k() {
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("开始传输文件！", new Object[0]);
            C2427o0 c2427o0 = C2427o0.this;
            c2427o0.m8339P(new a(c2427o0, null));
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("文件传输已取消！", new Object[0]);
            C2427o0 c2427o0 = C2427o0.this;
            c2427o0.m8339P(new b(c2427o0, null));
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("文件传输错误：" + i10 + " " + str, new Object[0]);
            C2427o0 c2427o0 = C2427o0.this;
            c2427o0.m8339P(new c(c2427o0, null));
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("文件传输完成！", new Object[0]);
            C2427o0 c2427o0 = C2427o0.this;
            c2427o0.m8339P(new d(c2427o0, null));
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("文件传输进度：" + i10, new Object[0]);
            C2427o0 c2427o0 = C2427o0.this;
            c2427o0.m8339P(new e(c2427o0, i10, null));
        }
    }

    /* JADX INFO: renamed from: cn.o0$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel", m71961f = "BadgeViewModel.kt", m71962l = {701, BuildConfig.VERSION_CODE}, m71963m = "commitPendingBadgeMediaIfNeeded")
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f11269h;

        /* JADX INFO: renamed from: i */
        public Object f11270i;

        /* JADX INFO: renamed from: j */
        public Object f11271j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f11272k;

        /* JADX INFO: renamed from: m */
        public int f11274m;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f11272k = obj;
            this.f11274m |= Integer.MIN_VALUE;
            return C2427o0.this.m10249h0(this);
        }
    }

    /* JADX INFO: renamed from: cn.o0$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel", m71961f = "BadgeViewModel.kt", m71962l = {638}, m71963m = "fetchLatestBadgeInfo")
    public static final class m extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f11275h;

        /* JADX INFO: renamed from: i */
        public Object f11276i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11277j;

        /* JADX INFO: renamed from: l */
        public int f11279l;

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f11277j = obj;
            this.f11279l |= Integer.MIN_VALUE;
            return C2427o0.this.m10250i0(0L, this);
        }
    }

    /* JADX INFO: renamed from: cn.o0$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$fetchLatestBadgeInfo$2", m71961f = "BadgeViewModel.kt", m71962l = {641}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super BadgeInfoReturn>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11280h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BadgeInfoReturn f11281i;

        /* JADX INFO: renamed from: cn.o0$n$a */
        public static final class a implements InterfaceC2026d<BadgeInfoReturn> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f11282a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BadgeInfoReturn f11283b;

            /* JADX INFO: renamed from: cn.o0$n$a$a, reason: collision with other inner class name */
            public static final class C21470a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f11284a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ BadgeInfoReturn f11285b;

                /* JADX INFO: renamed from: cn.o0$n$a$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$fetchLatestBadgeInfo$2$invokeSuspend$$inlined$filter$1$2", m71961f = "BadgeViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21471a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f11286h;

                    /* JADX INFO: renamed from: i */
                    public int f11287i;

                    /* JADX INFO: renamed from: j */
                    public Object f11288j;

                    /* JADX INFO: renamed from: k */
                    public Object f11289k;

                    /* JADX INFO: renamed from: m */
                    public Object f11291m;

                    /* JADX INFO: renamed from: n */
                    public Object f11292n;

                    /* JADX INFO: renamed from: o */
                    public int f11293o;

                    public C21471a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f11286h = obj;
                        this.f11287i |= Integer.MIN_VALUE;
                        return C21470a.this.emit(null, this);
                    }
                }

                public C21470a(InterfaceC2028e interfaceC2028e, BadgeInfoReturn badgeInfoReturn) {
                    this.f11284a = interfaceC2028e;
                    this.f11285b = badgeInfoReturn;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21471a c21471a;
                    if (interfaceC2014e instanceof C21471a) {
                        c21471a = (C21471a) interfaceC2014e;
                        int i10 = c21471a.f11287i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21471a.f11287i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21471a = new C21471a(interfaceC2014e);
                        }
                    } else {
                        c21471a = new C21471a(interfaceC2014e);
                    }
                    Object obj2 = c21471a.f11286h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21471a.f11287i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f11284a;
                        BadgeInfoReturn badgeInfoReturn = (BadgeInfoReturn) obj;
                        if (badgeInfoReturn != null && badgeInfoReturn != this.f11285b) {
                            c21471a.f11288j = C13441l.m71974a(obj);
                            c21471a.f11289k = C13441l.m71974a(c21471a);
                            c21471a.f11291m = C13441l.m71974a(obj);
                            c21471a.f11292n = C13441l.m71974a(interfaceC2028e);
                            c21471a.f11293o = 0;
                            c21471a.f11287i = 1;
                            if (interfaceC2028e.emit(obj, c21471a) == objM10689f) {
                                return objM10689f;
                            }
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

            public a(InterfaceC2026d interfaceC2026d, BadgeInfoReturn badgeInfoReturn) {
                this.f11282a = interfaceC2026d;
                this.f11283b = badgeInfoReturn;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super BadgeInfoReturn> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f11282a.mo1397a(new C21470a(interfaceC2028e, this.f11283b), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(BadgeInfoReturn badgeInfoReturn, InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11281i = badgeInfoReturn;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new n(this.f11281i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super BadgeInfoReturn> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11280h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            a aVar = new a(C17762r.f90892k1.m86958a().m86767B1(), this.f11281i);
            this.f11280h = 1;
            Object objM8713s = C2030f.m8713s(aVar, this);
            return objM8713s == objM10689f ? objM10689f : objM8713s;
        }
    }

    /* JADX INFO: renamed from: cn.o0$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$isFullyConnected$1", m71961f = "BadgeViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16573r<Integer, Boolean, Integer, InterfaceC2014e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11294h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ int f11295i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ boolean f11296j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ int f11297k;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(4, interfaceC2014e);
        }

        @Override // no.InterfaceC16573r
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo10289a(Integer num, Boolean bool, Integer num2, InterfaceC2014e<? super Boolean> interfaceC2014e) {
            return m10290j(num.intValue(), bool.booleanValue(), num2.intValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f11295i;
            boolean z10 = this.f11296j;
            int i11 = this.f11297k;
            C2524c.m10689f();
            if (this.f11294h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.a aVar = C17762r.f90892k1;
            return C13431b.m71954a(i10 == aVar.m86960c() && z10 && (!aVar.m86958a().m86921q4() || i11 == 12));
        }

        /* JADX INFO: renamed from: j */
        public final Object m10290j(int i10, boolean z10, int i11, InterfaceC2014e<? super Boolean> interfaceC2014e) {
            o oVar = new o(interfaceC2014e);
            oVar.f11295i = i10;
            oVar.f11296j = z10;
            oVar.f11297k = i11;
            return oVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.o0$p */
    public static final class p implements C17732f0.b {
        public p() {
        }

        @Override // p585ql.C17732f0.b
        public void OnFlayCallback(boolean z10) {
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadFailed(int i10) {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80954b("文件列表读取失败！", new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStart() {
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("开始读取文件", new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStop(boolean z10) {
        }

        @Override // p585ql.C17732f0.b
        public void onFileReceiver(List<? extends FileStruct> list) {
            list.getClass();
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("读取到文件列表：" + list, new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFolderReceiver(List<? extends FileStruct> list) {
            C17732f0 c17732f0;
            list.getClass();
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("读取到文件夹列表：" + list, new Object[0]);
            C2427o0 c2427o0 = C2427o0.this;
            for (FileStruct fileStruct : list) {
                if (C15526s.m79938b(fileStruct.getName(), "BAG") && (c17732f0 = c2427o0.f11193I) != null) {
                    c17732f0.m86449d(fileStruct);
                }
            }
        }

        @Override // p585ql.C17732f0.b
        public void onSdCardStatusChange(List<? extends SDCardBean> list) {
            list.getClass();
        }
    }

    /* JADX INFO: renamed from: cn.o0$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$requestWeather$1", m71961f = "BadgeViewModel.kt", m71962l = {313}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11299h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2276m0 f11301j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C2276m0 c2276m0, InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11301j = c2276m0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2427o0.this.new q(this.f11301j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            q qVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11299h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C19108l c19108l = C2427o0.this.f11201Q;
                double dM9509b = this.f11301j.m9509b();
                double dM9510c = this.f11301j.m9510c();
                this.f11299h = 1;
                qVar = this;
                obj = c19108l.m92545b(dM9509b, dM9510c, qVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                qVar = this;
            }
            WeatherResponse weatherResponse = (WeatherResponse) obj;
            C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80953a("天气数据：" + weatherResponse, new Object[0]);
            C2427o0.this.m10242E0(weatherResponse.m67122e());
            if (!weatherResponse.m67121d().isEmpty()) {
                String strM9508a = qVar.f11301j.m9508a();
                if (strM9508a == null) {
                    strM9508a = "";
                }
                C17762r.f90892k1.m86958a().m86801K3(strM9508a, weatherResponse);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.o0$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$sendCommand$1", m71961f = "BadgeViewModel.kt", m71962l = {408}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11302h;

        /* JADX INFO: renamed from: cn.o0$r$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2427o0 f11304a;

            public a(C2427o0 c2427o0) {
                this.f11304a = c2427o0;
            }

            /* JADX INFO: renamed from: a */
            public final Object m10292a(byte b10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f11304a.m8338O()).mo80953a("收到0xDC响应，开始传输文件", new Object[0]);
                this.f11304a.m10248g0();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10292a(((Number) obj).byteValue(), interfaceC2014e);
            }
        }

        /* JADX INFO: renamed from: cn.o0$r$b */
        public static final class b implements InterfaceC2026d<Byte> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f11305a;

            /* JADX INFO: renamed from: cn.o0$r$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f11306a;

                /* JADX INFO: renamed from: cn.o0$r$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$sendCommand$1$invokeSuspend$$inlined$filter$1$2", m71961f = "BadgeViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21472a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f11307h;

                    /* JADX INFO: renamed from: i */
                    public int f11308i;

                    /* JADX INFO: renamed from: j */
                    public Object f11309j;

                    /* JADX INFO: renamed from: k */
                    public Object f11310k;

                    /* JADX INFO: renamed from: m */
                    public Object f11312m;

                    /* JADX INFO: renamed from: n */
                    public Object f11313n;

                    /* JADX INFO: renamed from: o */
                    public int f11314o;

                    public C21472a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f11307h = obj;
                        this.f11308i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f11306a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21472a c21472a;
                    if (interfaceC2014e instanceof C21472a) {
                        c21472a = (C21472a) interfaceC2014e;
                        int i10 = c21472a.f11308i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21472a.f11308i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21472a = new C21472a(interfaceC2014e);
                        }
                    } else {
                        c21472a = new C21472a(interfaceC2014e);
                    }
                    Object obj2 = c21472a.f11307h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21472a.f11308i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f11306a;
                        if (((Number) obj).byteValue() == -36) {
                            c21472a.f11309j = C13441l.m71974a(obj);
                            c21472a.f11310k = C13441l.m71974a(c21472a);
                            c21472a.f11312m = C13441l.m71974a(obj);
                            c21472a.f11313n = C13441l.m71974a(interfaceC2028e);
                            c21472a.f11314o = 0;
                            c21472a.f11308i = 1;
                            if (interfaceC2028e.emit(obj, c21472a) == objM10689f) {
                                return objM10689f;
                            }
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

            public b(InterfaceC2026d interfaceC2026d) {
                this.f11305a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Byte> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f11305a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public r(InterfaceC2014e<? super r> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2427o0.this.new r(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11302h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d interfaceC2026dM8693G = C2030f.m8693G(new b(C17762r.f90892k1.m86958a().m86793I1()), 1);
                a aVar = new a(C2427o0.this);
                this.f11302h = 1;
                if (interfaceC2026dM8693G.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o0$s */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel", m71961f = "BadgeViewModel.kt", m71962l = {433, 435, 439, 444, 449, 456, 466}, m71963m = "sendFileWithPreflight")
    public static final class s extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f11315h;

        /* JADX INFO: renamed from: i */
        public Object f11316i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11317j;

        /* JADX INFO: renamed from: l */
        public int f11319l;

        public s(InterfaceC2014e<? super s> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f11317j = obj;
            this.f11319l |= Integer.MIN_VALUE;
            return C2427o0.this.m10240C0(null, this);
        }
    }

    /* JADX INFO: renamed from: cn.o0$t */
    public static final class t implements InterfaceC2026d<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f11320a;

        /* JADX INFO: renamed from: cn.o0$t$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f11321a;

            /* JADX INFO: renamed from: cn.o0$t$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$special$$inlined$map$1$2", m71961f = "BadgeViewModel.kt", m71962l = {50}, m71963m = "emit")
            public static final class C21473a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f11322h;

                /* JADX INFO: renamed from: i */
                public int f11323i;

                /* JADX INFO: renamed from: j */
                public Object f11324j;

                /* JADX INFO: renamed from: l */
                public Object f11326l;

                /* JADX INFO: renamed from: m */
                public Object f11327m;

                /* JADX INFO: renamed from: n */
                public Object f11328n;

                /* JADX INFO: renamed from: o */
                public int f11329o;

                public C21473a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f11322h = obj;
                    this.f11323i |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC2028e interfaceC2028e) {
                this.f11321a = interfaceC2028e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                C21473a c21473a;
                if (interfaceC2014e instanceof C21473a) {
                    c21473a = (C21473a) interfaceC2014e;
                    int i10 = c21473a.f11323i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21473a.f11323i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21473a = new C21473a(interfaceC2014e);
                    }
                } else {
                    c21473a = new C21473a(interfaceC2014e);
                }
                Object obj2 = c21473a.f11322h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21473a.f11323i;
                if (i11 == 0) {
                    C20234p.m95621b(obj2);
                    InterfaceC2028e interfaceC2028e = this.f11321a;
                    Boolean boolM71954a = C13431b.m71954a(((c) obj) == c.FETCHING);
                    c21473a.f11324j = C13441l.m71974a(obj);
                    c21473a.f11326l = C13441l.m71974a(c21473a);
                    c21473a.f11327m = C13441l.m71974a(obj);
                    c21473a.f11328n = C13441l.m71974a(interfaceC2028e);
                    c21473a.f11329o = 0;
                    c21473a.f11323i = 1;
                    if (interfaceC2028e.emit(boolM71954a, c21473a) == objM10689f) {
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

        public t(InterfaceC2026d interfaceC2026d) {
            this.f11320a = interfaceC2026d;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super Boolean> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f11320a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.o0$u */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$startProgressTimeoutCheck$1", m71961f = "BadgeViewModel.kt", m71962l = {735, 747, 748}, m71963m = "invokeSuspend")
    public static final class u extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public long f11330h;

        /* JADX INFO: renamed from: i */
        public long f11331i;

        /* JADX INFO: renamed from: j */
        public int f11332j;

        public u(InterfaceC2014e<? super u> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2427o0.this.new u(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        /* JADX WARN: Code duplicated, block: B:15:0x003b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        /* JADX WARN: Code duplicated, block: B:20:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x009e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0043 -> B:18:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.C2427o0.u.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: cn.o0$v */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$syncButtonState$1", m71961f = "BadgeViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class v extends AbstractC13442m implements InterfaceC16572q<AbstractC0359d, Boolean, InterfaceC2014e<? super h>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11334h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11335i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ boolean f11336j;

        public v(InterfaceC2014e<? super v> interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(AbstractC0359d abstractC0359d, Boolean bool, InterfaceC2014e<? super h> interfaceC2014e) {
            return m10293j(abstractC0359d, bool.booleanValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractC0359d abstractC0359d = (AbstractC0359d) this.f11335i;
            boolean z10 = this.f11336j;
            C2524c.m10689f();
            if (this.f11334h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (abstractC0359d instanceof AbstractC0359d.a) {
                AbstractC0359d.a aVar = (AbstractC0359d.a) abstractC0359d;
                if (aVar.m1288d() && z10) {
                    return h.ACTIVE_SYNC;
                }
                return (!aVar.m1288d() || z10) ? h.INACTIVE_SYNC : h.INACTIVE_SYNC;
            }
            if (!(abstractC0359d instanceof AbstractC0359d.b) && !(abstractC0359d instanceof AbstractC0359d.c)) {
                C16666h.m83504a();
                return null;
            }
            return h.ACTIVE_ADD_DEVICE;
        }

        /* JADX INFO: renamed from: j */
        public final Object m10293j(AbstractC0359d abstractC0359d, boolean z10, InterfaceC2014e<? super h> interfaceC2014e) {
            v vVar = new v(interfaceC2014e);
            vVar.f11335i = abstractC0359d;
            vVar.f11336j = z10;
            return vVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.o0$w */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel", m71961f = "BadgeViewModel.kt", m71962l = {574}, m71963m = "validateFileMemory")
    public static final class w extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f11337h;

        /* JADX INFO: renamed from: i */
        public Object f11338i;

        /* JADX INFO: renamed from: j */
        public long f11339j;

        /* JADX INFO: renamed from: k */
        public long f11340k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f11341l;

        /* JADX INFO: renamed from: n */
        public int f11343n;

        public w(InterfaceC2014e<? super w> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f11341l = obj;
            this.f11343n |= Integer.MIN_VALUE;
            return C2427o0.this.m10246I0(null, this);
        }
    }

    /* JADX INFO: renamed from: cn.o0$x */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel", m71961f = "BadgeViewModel.kt", m71962l = {UIMsg.MSG_MAP_PANO_DATA}, m71963m = "validateFileMemoryWithRefresh")
    public static final class x extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f11344h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11345i;

        /* JADX INFO: renamed from: k */
        public int f11347k;

        public x(InterfaceC2014e<? super x> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f11345i = obj;
            this.f11347k |= Integer.MIN_VALUE;
            return C2427o0.this.m10247J0(null, this);
        }
    }

    /* JADX INFO: renamed from: cn.o0$y */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeViewModel$validateFileMemoryWithRefresh$2", m71961f = "BadgeViewModel.kt", m71962l = {BDLocation.TYPE_LANE_HD_LOCATION, 605}, m71963m = "invokeSuspend")
    public static final class y extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super e>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11348h;

        /* JADX INFO: renamed from: i */
        public int f11349i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f11351k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(String str, InterfaceC2014e<? super y> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11351k = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2427o0.this.new y(this.f11351k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super e> interfaceC2014e) {
            return ((y) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x003f A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:32:0x006b, B:21:0x003b, B:23:0x003f, B:27:0x0055, B:29:0x0058, B:18:0x0034), top: B:38:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0055 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:32:0x006b, B:21:0x003b, B:23:0x003f, B:27:0x0055, B:29:0x0058, B:18:0x0034), top: B:38:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0058 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:32:0x006b, B:21:0x003b, B:23:0x003f, B:27:0x0055, B:29:0x0058, B:18:0x0034), top: B:38:0x0034 }] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
        
            if (r10 == r0) goto L31;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Exception exc;
            y yVar;
            BadgeInfoReturn value;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11349i;
            if (i10 != 0) {
                try {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        yVar = this;
                        value = (BadgeInfoReturn) obj;
                        if (value == null) {
                            value = C17762r.f90892k1.m86958a().m86767B1().getValue();
                        }
                        if (value == null) {
                            return e.c.f11227a;
                        }
                        C2427o0 c2427o0 = C2427o0.this;
                        String str = yVar.f11351k;
                        yVar.f11348h = C13441l.m71974a(value);
                        yVar.f11349i = 2;
                        obj = c2427o0.m10246I0(str, this);
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return (e) obj;
                } catch (Exception e10) {
                    exc = e10;
                    yVar = this;
                    C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80955c(exc, "获取Badge信息过程中发生异常", new Object[0]);
                    return e.c.f11227a;
                }
            }
            C20234p.m95621b(obj);
            try {
                C2427o0 c2427o1 = C2427o0.this;
                this.f11349i = 1;
                yVar = this;
                try {
                    obj = C2427o0.m10237j0(c2427o1, 0L, yVar, 1, null);
                    if (obj != objM10689f) {
                        value = (BadgeInfoReturn) obj;
                        if (value == null) {
                            value = C17762r.f90892k1.m86958a().m86767B1().getValue();
                        }
                        if (value == null) {
                            return e.c.f11227a;
                        }
                        C2427o0 c2427o2 = C2427o0.this;
                        String str2 = yVar.f11351k;
                        yVar.f11348h = C13441l.m71974a(value);
                        yVar.f11349i = 2;
                        obj = c2427o2.m10246I0(str2, this);
                    }
                    return objM10689f;
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    C15836a.f84054a.m80962q(C2427o0.this.m8338O()).mo80955c(exc, "获取Badge信息过程中发生异常", new Object[0]);
                    return e.c.f11227a;
                }
            } catch (Exception e12) {
                e = e12;
                yVar = this;
            }
        }
    }

    public C2427o0() {
        InterfaceC2058w<i> interfaceC2058wM8759a = C2045m0.m8759a(i.VIDEO);
        this.f11203s = interfaceC2058wM8759a;
        this.f11204t = C2030f.m8696b(interfaceC2058wM8759a);
        C17762r.a aVar = C17762r.f90892k1;
        InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = aVar.m86958a().m86799K1();
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar2 = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<Integer> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2041k0M86799K1, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Integer.valueOf(aVar.m86963f()));
        this.f11205u = interfaceC2041k0M8692F;
        InterfaceC2026d interfaceC2026dM8703i = C2030f.m8703i(interfaceC2041k0M8692F, aVar.m86958a().m86840W1(), aVar.m86958a().m86783F1(), new o(null));
        InterfaceC20877n0 interfaceC20877n0M5375a2 = C1064x0.m5375a(this);
        InterfaceC2033g0 interfaceC2033g0M8724b = InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null);
        Boolean bool = Boolean.FALSE;
        this.f11206v = C2030f.m8692F(interfaceC2026dM8703i, interfaceC20877n0M5375a2, interfaceC2033g0M8724b, bool);
        InterfaceC2058w<g> interfaceC2058wM8759a2 = C2045m0.m8759a(g.IDLE);
        this.f11207w = interfaceC2058wM8759a2;
        this.f11208x = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Integer> interfaceC2058wM8759a3 = C2045m0.m8759a(0);
        this.f11209y = interfaceC2058wM8759a3;
        this.f11210z = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2057v<j> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f11185A = interfaceC2057vM8675a;
        this.f11186B = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2058w<AbstractC0359d> interfaceC2058wM8759a4 = C2045m0.m8759a(AbstractC0359d.b.f1174a);
        this.f11187C = interfaceC2058wM8759a4;
        InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M8696b = C2030f.m8696b(interfaceC2058wM8759a4);
        this.f11188D = interfaceC2041k0M8696b;
        this.f11189E = C2030f.m8692F(C2030f.m8704j(interfaceC2041k0M8696b, aVar.m86958a().m86840W1(), new v(null)), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), h.ACTIVE_ADD_DEVICE);
        InterfaceC2058w<c> interfaceC2058wM8759a5 = C2045m0.m8759a(c.IDLE);
        this.f11190F = interfaceC2058wM8759a5;
        this.f11191G = C2030f.m8696b(interfaceC2058wM8759a5);
        this.f11192H = C2030f.m8692F(new t(interfaceC2058wM8759a5), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), bool);
        this.f11195K = "";
        this.f11197M = C2030f.m8692F(aVar.m86958a().m86767B1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), null);
        this.f11200P = -1;
        this.f11201Q = new C19108l();
        this.f11202R = "";
        C15836a.a aVar3 = C15836a.f84054a;
        aVar3.m80962q(m8338O()).mo80953a("=================================================", new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("===== BadgeViewModel 初始化开始 =====", new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("=================================================", new Object[0]);
        C21275b0 c21275b0 = C21275b0.f103086a;
        boolean zM99167a = c21275b0.m99167a("connected_flag", false);
        boolean zM99167a2 = c21275b0.m99167a("device_bind_state", false);
        String strM99174n = c21275b0.m99174n("device_mac", "");
        String strM99174n2 = c21275b0.m99174n(C11807bt.f66999J, "");
        String strM99174n3 = c21275b0.m99174n("device_firmware_version", "");
        aVar3.m80962q(m8338O()).mo80953a("📦 KV存储状态:", new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  ├─ CONNECTED_FLAG: " + zM99167a, new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  ├─ DEVICE_BIND_STATE: " + zM99167a2, new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  ├─ DEVICE_MAC: " + ((strM99174n == null || strM99174n.length() == 0) ? "未设置" : strM99174n), new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  ├─ DEVICE_NAME: " + ((strM99174n2 == null || strM99174n2.length() == 0) ? "未设置" : strM99174n2), new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  └─ FIRMWARE_VERSION: " + ((strM99174n3 == null || strM99174n3.length() == 0) ? "未设置" : strM99174n3), new Object[0]);
        m8339P(new a(null));
        int iIntValue = aVar.m86958a().m86799K1().getValue().intValue();
        boolean zBooleanValue = aVar.m86958a().m86840W1().getValue().booleanValue();
        aVar3.m80962q(m8338O()).mo80953a("📡 连接状态:", new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  ├─ BLE连接状态: " + iIntValue, new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("  └─ 杰里连接状态: " + zBooleanValue, new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("🎨 初始设备绑定UI状态: " + interfaceC2058wM8759a4.getValue(), new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("=================================================", new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("===== BadgeViewModel 初始化完成 =====", new Object[0]);
        aVar3.m80962q(m8338O()).mo80953a("=================================================", new Object[0]);
        m8339P(new b(null));
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m10222R(C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m10223S(C2427o0 c2427o0, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c2427o0.m8338O()).mo80954b("请求天气数据异常：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ Object m10237j0(C2427o0 c2427o0, long j10, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 10000;
        }
        return c2427o0.m10250i0(j10, interfaceC2014e);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m10238A0() {
        C17762r.f90892k1.m86958a().m86838V3(EnumC2240a0.BADGE);
        m8339P(new r(null));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m10239B0(String str) {
        str.getClass();
        this.f11195K = str;
        m10238A0();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4 A[Catch: Exception -> 0x0047, PHI: r10 r11
      0x00b4: PHI (r10v11 java.lang.String) = (r10v8 java.lang.String), (r10v16 java.lang.String) binds: [B:41:0x00b0, B:27:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r11v19 java.lang.Object) = (r11v18 java.lang.Object), (r11v1 java.lang.Object) binds: [B:41:0x00b0, B:27:0x006c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x0142 A[Catch: Exception -> 0x0047, TRY_ENTER, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0150 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:14:0x0042, B:24:0x0064, B:48:0x00d6, B:27:0x006c, B:43:0x00b4, B:45:0x00ba, B:49:0x00db, B:51:0x00df, B:57:0x0142, B:59:0x0146, B:61:0x0150, B:64:0x0176, B:67:0x01a3, B:68:0x01a8, B:30:0x0074, B:40:0x00a7, B:37:0x0091), top: B:82:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01db, code lost:
    
        if (r11.emit(r0, r1) == r2) goto L74;
     */
    /* JADX INFO: renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10240C0(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        s sVar;
        String str2;
        Exception e10;
        e eVar;
        InterfaceC2057v<j> interfaceC2057v;
        j.g gVar;
        InterfaceC2057v<j> interfaceC2057v2;
        j.h hVar;
        InterfaceC2057v<j> interfaceC2057v3;
        j.i iVar;
        e eVar2;
        if (interfaceC2014e instanceof s) {
            sVar = (s) interfaceC2014e;
            int i10 = sVar.f11319l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f11319l = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(interfaceC2014e);
            }
        } else {
            sVar = new s(interfaceC2014e);
        }
        Object objM10247J0 = sVar.f11317j;
        Object objM10689f = C2524c.m10689f();
        try {
            switch (sVar.f11319l) {
                case 0:
                    C20234p.m95621b(objM10247J0);
                    if (this.f11207w.getValue() != g.PUSHING) {
                        c value = this.f11190F.getValue();
                        c cVar = c.FETCHING;
                        if (value != cVar) {
                            this.f11190F.setValue(cVar);
                            InterfaceC2057v<j> interfaceC2057v4 = this.f11185A;
                            j.a aVar = j.a.f11249a;
                            sVar.f11315h = str;
                            sVar.f11319l = 1;
                            if (interfaceC2057v4.emit(aVar, sVar) != objM10689f) {
                                sVar.f11315h = str;
                                sVar.f11319l = 2;
                                objM10247J0 = m10247J0(str, sVar);
                                if (objM10247J0 == objM10689f) {
                                    eVar = (e) objM10247J0;
                                    if (eVar instanceof e.b) {
                                        this.f11190F.setValue(c.SUCCESS);
                                        sVar.f11315h = str;
                                        sVar.f11316i = C13441l.m71974a(eVar);
                                        sVar.f11319l = 3;
                                        if (C20917x0.m98062a(100L, sVar) == objM10689f) {
                                        }
                                        m10239B0(str);
                                        return C20221e0.f100007a;
                                    }
                                    if (!(eVar instanceof e.a)) {
                                        if (!(eVar instanceof e.c)) {
                                            throw new C20230l();
                                        }
                                        if (this.f11190F.getValue() == c.TIMEOUT) {
                                            interfaceC2057v2 = this.f11185A;
                                            String string = StringUtils.getString(R.string.badge_error_fetch_timeout);
                                            string.getClass();
                                            hVar = new j.h(string);
                                            sVar.f11315h = C13441l.m71974a(str);
                                            sVar.f11316i = C13441l.m71974a(eVar);
                                            sVar.f11319l = 5;
                                            if (interfaceC2057v2.emit(hVar, sVar) == objM10689f) {
                                            }
                                            return C20221e0.f100007a;
                                        }
                                        this.f11190F.setValue(c.FAILED);
                                        interfaceC2057v = this.f11185A;
                                        String string2 = StringUtils.getString(R.string.badge_error_fetch_device_info);
                                        string2.getClass();
                                        gVar = new j.g(string2);
                                        sVar.f11315h = C13441l.m71974a(str);
                                        sVar.f11316i = C13441l.m71974a(eVar);
                                        sVar.f11319l = 6;
                                        if (interfaceC2057v.emit(gVar, sVar) == objM10689f) {
                                        }
                                        return C20221e0.f100007a;
                                    }
                                    this.f11190F.setValue(c.FAILED);
                                    interfaceC2057v3 = this.f11185A;
                                    String string3 = StringUtils.getString(R.string.badge_error_memory_full);
                                    string3.getClass();
                                    iVar = new j.i(string3);
                                    sVar.f11315h = C13441l.m71974a(str);
                                    sVar.f11316i = eVar;
                                    sVar.f11319l = 4;
                                    if (interfaceC2057v3.emit(iVar, sVar) != objM10689f) {
                                        str2 = str;
                                        eVar2 = eVar;
                                        C15836a.f84054a.m80962q(m8338O()).mo80959n("内存不足: 需要" + ((e.a) eVar2).m10272b() + "KB, 可用" + ((e.a) eVar2).m10271a() + "KB", new Object[0]);
                                        return C20221e0.f100007a;
                                    }
                                }
                            }
                            return objM10689f;
                        }
                    }
                    C15836a.f84054a.m80962q(m8338O()).mo80959n("已有操作在进行中，忽略本次请求", new Object[0]);
                    return C20221e0.f100007a;
                case 1:
                    str = (String) sVar.f11315h;
                    C20234p.m95621b(objM10247J0);
                    sVar.f11315h = str;
                    sVar.f11319l = 2;
                    objM10247J0 = m10247J0(str, sVar);
                    if (objM10247J0 == objM10689f) {
                        eVar = (e) objM10247J0;
                        if (eVar instanceof e.b) {
                            this.f11190F.setValue(c.SUCCESS);
                            sVar.f11315h = str;
                            sVar.f11316i = C13441l.m71974a(eVar);
                            sVar.f11319l = 3;
                            if (C20917x0.m98062a(100L, sVar) == objM10689f) {
                            }
                            m10239B0(str);
                            return C20221e0.f100007a;
                        }
                        if (!(eVar instanceof e.a)) {
                            if (!(eVar instanceof e.c)) {
                                throw new C20230l();
                            }
                            if (this.f11190F.getValue() == c.TIMEOUT) {
                                interfaceC2057v2 = this.f11185A;
                                String string4 = StringUtils.getString(R.string.badge_error_fetch_timeout);
                                string4.getClass();
                                hVar = new j.h(string4);
                                sVar.f11315h = C13441l.m71974a(str);
                                sVar.f11316i = C13441l.m71974a(eVar);
                                sVar.f11319l = 5;
                                if (interfaceC2057v2.emit(hVar, sVar) == objM10689f) {
                                }
                                return C20221e0.f100007a;
                            }
                            this.f11190F.setValue(c.FAILED);
                            interfaceC2057v = this.f11185A;
                            String string5 = StringUtils.getString(R.string.badge_error_fetch_device_info);
                            string5.getClass();
                            gVar = new j.g(string5);
                            sVar.f11315h = C13441l.m71974a(str);
                            sVar.f11316i = C13441l.m71974a(eVar);
                            sVar.f11319l = 6;
                            if (interfaceC2057v.emit(gVar, sVar) == objM10689f) {
                            }
                            return C20221e0.f100007a;
                        }
                        this.f11190F.setValue(c.FAILED);
                        interfaceC2057v3 = this.f11185A;
                        String string6 = StringUtils.getString(R.string.badge_error_memory_full);
                        string6.getClass();
                        iVar = new j.i(string6);
                        sVar.f11315h = C13441l.m71974a(str);
                        sVar.f11316i = eVar;
                        sVar.f11319l = 4;
                        if (interfaceC2057v3.emit(iVar, sVar) != objM10689f) {
                            str2 = str;
                            eVar2 = eVar;
                            C15836a.f84054a.m80962q(m8338O()).mo80959n("内存不足: 需要" + ((e.a) eVar2).m10272b() + "KB, 可用" + ((e.a) eVar2).m10271a() + "KB", new Object[0]);
                            return C20221e0.f100007a;
                        }
                    }
                    return objM10689f;
                case 2:
                    str = (String) sVar.f11315h;
                    C20234p.m95621b(objM10247J0);
                    eVar = (e) objM10247J0;
                    if (eVar instanceof e.b) {
                        this.f11190F.setValue(c.SUCCESS);
                        sVar.f11315h = str;
                        sVar.f11316i = C13441l.m71974a(eVar);
                        sVar.f11319l = 3;
                        if (C20917x0.m98062a(100L, sVar) == objM10689f) {
                        }
                        m10239B0(str);
                        return C20221e0.f100007a;
                    }
                    if (!(eVar instanceof e.a)) {
                        if (!(eVar instanceof e.c)) {
                            throw new C20230l();
                        }
                        if (this.f11190F.getValue() == c.TIMEOUT) {
                            interfaceC2057v2 = this.f11185A;
                            String string7 = StringUtils.getString(R.string.badge_error_fetch_timeout);
                            string7.getClass();
                            hVar = new j.h(string7);
                            sVar.f11315h = C13441l.m71974a(str);
                            sVar.f11316i = C13441l.m71974a(eVar);
                            sVar.f11319l = 5;
                            if (interfaceC2057v2.emit(hVar, sVar) == objM10689f) {
                            }
                            return C20221e0.f100007a;
                        }
                        this.f11190F.setValue(c.FAILED);
                        interfaceC2057v = this.f11185A;
                        String string8 = StringUtils.getString(R.string.badge_error_fetch_device_info);
                        string8.getClass();
                        gVar = new j.g(string8);
                        sVar.f11315h = C13441l.m71974a(str);
                        sVar.f11316i = C13441l.m71974a(eVar);
                        sVar.f11319l = 6;
                        if (interfaceC2057v.emit(gVar, sVar) == objM10689f) {
                        }
                        return C20221e0.f100007a;
                    }
                    this.f11190F.setValue(c.FAILED);
                    interfaceC2057v3 = this.f11185A;
                    String string9 = StringUtils.getString(R.string.badge_error_memory_full);
                    string9.getClass();
                    iVar = new j.i(string9);
                    sVar.f11315h = C13441l.m71974a(str);
                    sVar.f11316i = eVar;
                    sVar.f11319l = 4;
                    if (interfaceC2057v3.emit(iVar, sVar) != objM10689f) {
                        str2 = str;
                        eVar2 = eVar;
                        C15836a.f84054a.m80962q(m8338O()).mo80959n("内存不足: 需要" + ((e.a) eVar2).m10272b() + "KB, 可用" + ((e.a) eVar2).m10271a() + "KB", new Object[0]);
                        return C20221e0.f100007a;
                    }
                    return objM10689f;
                case 3:
                    str = (String) sVar.f11315h;
                    C20234p.m95621b(objM10247J0);
                    m10239B0(str);
                    return C20221e0.f100007a;
                case 4:
                    eVar2 = (e) sVar.f11316i;
                    str2 = (String) sVar.f11315h;
                    try {
                        C20234p.m95621b(objM10247J0);
                        C15836a.f84054a.m80962q(m8338O()).mo80959n("内存不足: 需要" + ((e.a) eVar2).m10272b() + "KB, 可用" + ((e.a) eVar2).m10271a() + "KB", new Object[0]);
                        break;
                    } catch (Exception e11) {
                        e10 = e11;
                        this.f11190F.setValue(c.FAILED);
                        InterfaceC2057v<j> interfaceC2057v5 = this.f11185A;
                        int i11 = R.string.badge_error_device_info_exception;
                        String message = e10.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        String string10 = StringUtils.getString(i11, message);
                        string10.getClass();
                        j.g gVar2 = new j.g(string10);
                        sVar.f11315h = C13441l.m71974a(str2);
                        sVar.f11316i = e10;
                        sVar.f11319l = 7;
                        break;
                    }
                    return C20221e0.f100007a;
                case 5:
                case 6:
                    C20234p.m95621b(objM10247J0);
                    return C20221e0.f100007a;
                case 7:
                    e10 = (Exception) sVar.f11316i;
                    C20234p.m95621b(objM10247J0);
                    C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "获取设备信息异常", new Object[0]);
                    return C20221e0.f100007a;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception e12) {
            str2 = str;
            e10 = e12;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m10241D0(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f11196L = new f(i10, str, str2);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m10242E0(String str) {
        str.getClass();
        this.f11202R = str;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m10243F0() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[]{0, 0, 0, 0});
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        if (aVar.m99412h(bArrM99168c, 5) == 1) {
            C17762r.f90892k1.m86958a().m86808N1();
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m10244G0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f11198N;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f11199O = System.currentTimeMillis();
        this.f11200P = -1;
        this.f11198N = C20852i.m97865d(C1064x0.m5375a(this), null, null, new u(null), 3, null);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m10245H0(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i10 != this.f11200P) {
            this.f11200P = i10;
            this.f11199O = jCurrentTimeMillis;
            this.f11209y.setValue(Integer.valueOf(i10));
            C15836a.f84054a.m80962q(m8338O()).mo80953a("进度更新：" + i10 + "%, 重置超时计时器", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: I0 */
    public final Object m10246I0(String str, InterfaceC2014e<? super e> interfaceC2014e) throws Throwable {
        w wVar;
        long j10;
        if (interfaceC2014e instanceof w) {
            wVar = (w) interfaceC2014e;
            int i10 = wVar.f11343n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wVar.f11343n = i10 - Integer.MIN_VALUE;
            } else {
                wVar = new w(interfaceC2014e);
            }
        } else {
            wVar = new w(interfaceC2014e);
        }
        Object objM10252l0 = wVar.f11341l;
        Object objM10689f = C2524c.m10689f();
        int i11 = wVar.f11343n;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM10252l0);
                File file = new File(str);
                if (!file.exists()) {
                    C15836a.f84054a.m80962q(m8338O()).mo80954b("文件不存在: " + str, new Object[0]);
                    return e.c.f11227a;
                }
                long length = file.length();
                long j11 = length / ((long) 1024);
                wVar.f11337h = C13441l.m71974a(str);
                wVar.f11338i = C13441l.m71974a(file);
                wVar.f11339j = length;
                wVar.f11340k = j11;
                wVar.f11343n = 1;
                objM10252l0 = m10252l0(wVar);
                if (objM10252l0 == objM10689f) {
                    return objM10689f;
                }
                j10 = j11;
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j10 = wVar.f11340k;
                C20234p.m95621b(objM10252l0);
            }
            BadgeInfoReturn badgeInfoReturn = (BadgeInfoReturn) objM10252l0;
            if (badgeInfoReturn == null) {
                C15836a.f84054a.m80962q(m8338O()).mo80954b("无法获取Badge内存信息，校验失败", new Object[0]);
                return e.c.f11227a;
            }
            long memory = badgeInfoReturn.getMemory();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("文件大小校验: 文件=" + j10 + "KB, 可用内存=" + memory + "KB", new Object[0]);
            return j10 <= memory ? e.b.f11226a : new e.a(j10, memory);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "文件大小校验异常", new Object[0]);
            return e.c.f11227a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J0 */
    public final Object m10247J0(String str, InterfaceC2014e<? super e> interfaceC2014e) throws Throwable {
        x xVar;
        if (interfaceC2014e instanceof x) {
            xVar = (x) interfaceC2014e;
            int i10 = xVar.f11347k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f11347k = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(interfaceC2014e);
            }
        } else {
            xVar = new x(interfaceC2014e);
        }
        Object objM97835e = xVar.f11345i;
        Object objM10689f = C2524c.m10689f();
        int i11 = xVar.f11347k;
        if (i11 == 0) {
            C20234p.m95621b(objM97835e);
            y yVar = new y(str, null);
            xVar.f11344h = C13441l.m71974a(str);
            xVar.f11347k = 1;
            objM97835e = C20841f3.m97835e(10000L, yVar, xVar);
            if (objM97835e == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM97835e);
        }
        e eVar = (e) objM97835e;
        if (eVar != null) {
            return eVar;
        }
        this.f11190F.setValue(c.TIMEOUT);
        C15836a.f84054a.m80962q(m8338O()).mo80959n("获取Badge信息超时", new Object[0]);
        return e.c.f11227a;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m10248g0() {
        C17732f0 c17732f0;
        if (this.f11193I == null) {
            this.f11193I = C17732f0.m86447h();
        }
        if (this.f11195K.length() <= 0 || (c17732f0 = this.f11193I) == null) {
            return;
        }
        c17732f0.m86462r(this.f11195K, new k());
    }

    public final InterfaceC2021a0<j> getUiEvents() {
        return this.f11186B;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fc, code lost:
    
        if (r4.m86984b(r8, r2) == r3) goto L51;
     */
    /* JADX INFO: renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10249h0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l lVar;
        f fVar;
        f fVar2;
        String str;
        String str2;
        if (interfaceC2014e instanceof l) {
            lVar = (l) interfaceC2014e;
            int i10 = lVar.f11274m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f11274m = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC2014e);
            }
        } else {
            lVar = new l(interfaceC2014e);
        }
        Object obj = lVar.f11272k;
        Object objM10689f = C2524c.m10689f();
        int i11 = lVar.f11274m;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    str = (String) lVar.f11270i;
                    fVar2 = (f) lVar.f11269h;
                    C20234p.m95621b(obj);
                } else {
                    if (i11 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            fVar = this.f11196L;
            if (fVar == null) {
                return C20221e0.f100007a;
            }
            String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
            String str3 = strM99174n == null ? "" : strM99174n;
            if (str3.length() == 0) {
                this.f11196L = null;
                return C20221e0.f100007a;
            }
            if (fVar.m10273a() == 1 || fVar.m10273a() == 2 || fVar.m10273a() == 3) {
                C16504d0 c16504d0 = new C16504d0(0, str3, fVar.m10275c(), fVar.m10274b(), System.currentTimeMillis(), 1, null);
                InterfaceC16041c7 interfaceC16041c7Mo66929G = C17726d0.f90531a.m86442b().mo66929G();
                lVar.f11269h = fVar;
                lVar.f11270i = str3;
                lVar.f11271j = C13441l.m71974a(c16504d0);
                lVar.f11274m = 1;
                if (interfaceC16041c7Mo66929G.mo81760c(c16504d0, lVar) != objM10689f) {
                    fVar2 = fVar;
                    str = str3;
                }
            } else {
                str2 = str3;
                C17774x c17774x = new C17774x();
                C16505e c16505e = new C16505e(0, str2, fVar.m10273a(), fVar.m10274b(), fVar.m10275c(), System.currentTimeMillis(), 1, null);
                lVar.f11269h = C13441l.m71974a(fVar);
                lVar.f11270i = C13441l.m71974a(str2);
                lVar.f11271j = null;
                lVar.f11274m = 2;
            }
            return objM10689f;
            str2 = str;
            fVar = fVar2;
            C17774x c17774x2 = new C17774x();
            C16505e c16505e2 = new C16505e(0, str2, fVar.m10273a(), fVar.m10274b(), fVar.m10275c(), System.currentTimeMillis(), 1, null);
            lVar.f11269h = C13441l.m71974a(fVar);
            lVar.f11270i = C13441l.m71974a(str2);
            lVar.f11271j = null;
            lVar.f11274m = 2;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "保存推送记录失败", new Object[0]);
        } finally {
            this.f11196L = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i0 */
    public final Object m10250i0(long j10, InterfaceC2014e<? super BadgeInfoReturn> interfaceC2014e) throws Throwable {
        m mVar;
        if (interfaceC2014e instanceof m) {
            mVar = (m) interfaceC2014e;
            int i10 = mVar.f11279l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f11279l = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(interfaceC2014e);
            }
        } else {
            mVar = new m(interfaceC2014e);
        }
        Object objM97835e = mVar.f11277j;
        Object objM10689f = C2524c.m10689f();
        int i11 = mVar.f11279l;
        if (i11 == 0) {
            C20234p.m95621b(objM97835e);
            C17762r.a aVar = C17762r.f90892k1;
            BadgeInfoReturn value = aVar.m86958a().m86767B1().getValue();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("主动请求Badge信息（强制刷新）", new Object[0]);
            aVar.m86958a().m86771C1();
            n nVar = new n(value, null);
            mVar.f11276i = C13441l.m71974a(value);
            mVar.f11275h = j10;
            mVar.f11279l = 1;
            objM97835e = C20841f3.m97835e(j10, nVar, mVar);
            if (objM97835e == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM97835e);
        }
        BadgeInfoReturn badgeInfoReturn = (BadgeInfoReturn) objM97835e;
        if (badgeInfoReturn == null) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("获取最新Badge信息超时或失败，可能沿用旧值", new Object[0]);
            return objM97835e;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("成功获取最新Badge信息: memory=" + badgeInfoReturn.getMemory() + "KB", new Object[0]);
        return objM97835e;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2041k0<c> m10251k0() {
        return this.f11191G;
    }

    /* JADX INFO: renamed from: l0 */
    public final Object m10252l0(InterfaceC2014e<? super BadgeInfoReturn> interfaceC2014e) {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        if (value == null) {
            return m10237j0(this, 0L, interfaceC2014e, 1, null);
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("获取到缓存的Badge信息: memory=" + value.getMemory() + "KB", new Object[0]);
        return value;
    }

    /* JADX INFO: renamed from: m0 */
    public final InterfaceC2041k0<Integer> m10253m0() {
        return this.f11205u;
    }

    /* JADX INFO: renamed from: n0 */
    public final InterfaceC2041k0<AbstractC0359d> m10254n0() {
        return this.f11188D;
    }

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2041k0<Integer> m10255o0() {
        return this.f11210z;
    }

    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2041k0<g> m10256p0() {
        return this.f11208x;
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC2041k0<i> m10257q0() {
        return this.f11204t;
    }

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC2041k0<h> m10258r0() {
        return this.f11189E;
    }

    /* JADX INFO: renamed from: s0 */
    public final InterfaceC2041k0<Boolean> m10259s0() {
        return this.f11206v;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m10260t0(int i10) {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8338O()).mo80953a("─────────────────────────────────────────────────", new Object[0]);
        aVar.m80962q(m8338O()).mo80953a("🔄 处理连接状态变化: state=" + i10, new Object[0]);
        C17762r.a aVar2 = C17762r.f90892k1;
        if (i10 == aVar2.m86960c()) {
            aVar.m80962q(m8338O()).mo80953a("📱 状态: STATE_BIND_SUCCESS (绑定成功)", new Object[0]);
            C21275b0 c21275b0 = C21275b0.f103086a;
            String strM99166o = C21275b0.m99166o(c21275b0, C11807bt.f66999J, null, 2, null);
            if (strM99166o == null) {
                strM99166o = "";
            }
            String strM99166o2 = C21275b0.m99166o(c21275b0, "device_mac", null, 2, null);
            if (strM99166o2 == null) {
                strM99166o2 = "";
            }
            String strM99166o3 = C21275b0.m99166o(c21275b0, "device_firmware_version", null, 2, null);
            String str = strM99166o3 != null ? strM99166o3 : "";
            aVar.m80962q(m8338O()).mo80953a("📦 读取KV数据:", new Object[0]);
            aVar.m80962q(m8338O()).mo80953a("  ├─ DEVICE_NAME: ".concat(strM99166o), new Object[0]);
            aVar.m80962q(m8338O()).mo80953a("  ├─ DEVICE_MAC: ".concat(strM99166o2), new Object[0]);
            aVar.m80962q(m8338O()).mo80953a("  └─ FIRMWARE_VERSION: ".concat(str), new Object[0]);
            this.f11187C.setValue(new AbstractC0359d.a(strM99166o, strM99166o2, str, true, false, 16, null));
            aVar.m80962q(m8338O()).mo80953a("✅ 更新UI状态为: Bound(isConnected=true)", new Object[0]);
            aVar2.m86958a().m86887i1();
            aVar.m80962q(m8338O()).mo80953a("🔗 触发杰里蓝牙连接", new Object[0]);
            m10243F0();
        } else if (i10 == aVar2.m86963f()) {
            aVar.m80962q(m8338O()).mo80953a("📱 状态: STATE_DISCONNECTED (已断开)", new Object[0]);
            C21275b0 c21275b1 = C21275b0.f103086a;
            boolean zM99160b = C21275b0.m99160b(c21275b1, "device_bind_state", false, 2, null);
            aVar.m80962q(m8338O()).mo80953a("📦 读取KV_DEVICE_BIND_STATE: " + zM99160b, new Object[0]);
            if (zM99160b) {
                String strM99166o4 = C21275b0.m99166o(c21275b1, C11807bt.f66999J, null, 2, null);
                if (strM99166o4 == null) {
                    strM99166o4 = "";
                }
                String strM99166o5 = C21275b0.m99166o(c21275b1, "device_mac", null, 2, null);
                if (strM99166o5 == null) {
                    strM99166o5 = "";
                }
                String strM99166o6 = C21275b0.m99166o(c21275b1, "device_firmware_version", null, 2, null);
                String str2 = strM99166o6 == null ? "" : strM99166o6;
                aVar.m80962q(m8338O()).mo80953a("📦 读取KV数据:", new Object[0]);
                aVar.m80962q(m8338O()).mo80953a("  ├─ DEVICE_NAME: ".concat(strM99166o4), new Object[0]);
                aVar.m80962q(m8338O()).mo80953a("  ├─ DEVICE_MAC: ".concat(strM99166o5), new Object[0]);
                aVar.m80962q(m8338O()).mo80953a("  └─ FIRMWARE_VERSION: ".concat(str2), new Object[0]);
                this.f11187C.setValue(new AbstractC0359d.a(strM99166o4, strM99166o5, str2, false, false, 16, null));
                aVar.m80962q(m8338O()).mo80953a("⚠️ 更新UI状态为: Bound(isConnected=false) - 设备断开但保持绑定状态", new Object[0]);
            } else {
                this.f11187C.setValue(AbstractC0359d.b.f1174a);
                aVar.m80962q(m8338O()).mo80953a("✅ 更新UI状态为: DisConnected - 用户主动断开", new Object[0]);
            }
        } else if (i10 == aVar2.m86964g()) {
            aVar.m80962q(m8338O()).mo80953a("📱 状态: STATE_UNBIND (未绑定)", new Object[0]);
            C21275b0 c21275b2 = C21275b0.f103086a;
            boolean zM99160b2 = C21275b0.m99160b(c21275b2, "device_bind_state", false, 2, null);
            aVar.m80962q(m8338O()).mo80953a("📦 读取KV_DEVICE_BIND_STATE: " + zM99160b2, new Object[0]);
            if (!zM99160b2) {
                String strM99166o7 = C21275b0.m99166o(c21275b2, C11807bt.f66999J, null, 2, null);
                if (strM99166o7 == null) {
                    strM99166o7 = "";
                }
                String strM99166o8 = C21275b0.m99166o(c21275b2, "device_mac", null, 2, null);
                if (strM99166o8 == null) {
                    strM99166o8 = "";
                }
                String strM99166o9 = C21275b0.m99166o(c21275b2, "device_firmware_version", null, 2, null);
                String str3 = strM99166o9 == null ? "" : strM99166o9;
                aVar.m80962q(m8338O()).mo80953a("📦 读取KV数据:", new Object[0]);
                aVar.m80962q(m8338O()).mo80953a("  ├─ DEVICE_NAME: ".concat(strM99166o7), new Object[0]);
                aVar.m80962q(m8338O()).mo80953a("  ├─ DEVICE_MAC: ".concat(strM99166o8), new Object[0]);
                aVar.m80962q(m8338O()).mo80953a("  └─ FIRMWARE_VERSION: ".concat(str3), new Object[0]);
                this.f11187C.setValue(new AbstractC0359d.c(strM99166o7, strM99166o8, str3));
                aVar.m80962q(m8338O()).mo80953a("✅ 更新UI状态为: NotBound - 设备未绑定", new Object[0]);
            }
        }
        aVar.m80962q(m8338O()).mo80953a("🎨 最终设备绑定UI状态: " + this.f11187C.getValue(), new Object[0]);
        aVar.m80962q(m8338O()).mo80953a("─────────────────────────────────────────────────", new Object[0]);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m10261u0() {
        this.f11193I = C17732f0.m86447h();
        if (this.f11194J == null) {
            p pVar = new p();
            this.f11194J = pVar;
            C17732f0 c17732f0 = this.f11193I;
            if (c17732f0 != null) {
                c17732f0.m86448c(pVar);
            }
        }
        C17732f0 c17732f1 = this.f11193I;
        if (c17732f1 != null) {
            c17732f1.m86457m();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m10262v0() {
        C17762r.f90892k1.m86958a().m86771C1();
        C15836a.f84054a.m80962q(m8338O()).mo80953a("请求刷新Badge内存信息", new Object[0]);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m10263w0(C2276m0 c2276m0) {
        c2276m0.getClass();
        C1054s0.m5352b(this, null, new q(c2276m0, null), 1, null).m83781e(new InterfaceC16571p() { // from class: cn.m0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2427o0.m10223S(this.f11091a, (C16731a) obj, (Throwable) obj2);
            }
        }).m83783j(new InterfaceC16571p() { // from class: cn.n0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2427o0.m10222R((C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final void m10264x0() {
        this.f11190F.setValue(c.IDLE);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m10265y0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f11198N;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f11198N = null;
        this.f11199O = 0L;
        this.f11200P = -1;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m10266z0(i iVar) {
        iVar.getClass();
        this.f11203s.setValue(iVar);
    }

    /* JADX INFO: renamed from: cn.o0$d */
    public static final class d {
        public /* synthetic */ d(C15509j c15509j) {
            this();
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: cn.o0$e */
    public static abstract class e {

        /* JADX INFO: renamed from: cn.o0$e$a */
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            public final long f11224a;

            /* JADX INFO: renamed from: b */
            public final long f11225b;

            public a(long j10, long j11) {
                super(null);
                this.f11224a = j10;
                this.f11225b = j11;
            }

            /* JADX INFO: renamed from: a */
            public final long m10271a() {
                return this.f11225b;
            }

            /* JADX INFO: renamed from: b */
            public final long m10272b() {
                return this.f11224a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f11224a == aVar.f11224a && this.f11225b == aVar.f11225b;
            }

            public int hashCode() {
                return (Long.hashCode(this.f11224a) * 31) + Long.hashCode(this.f11225b);
            }

            public String toString() {
                return "Insufficient(requiredKB=" + this.f11224a + ", availableKB=" + this.f11225b + ")";
            }
        }

        /* JADX INFO: renamed from: cn.o0$e$b */
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            public static final b f11226a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.o0$e$c */
        public static final class c extends e {

            /* JADX INFO: renamed from: a */
            public static final c f11227a = new c();

            public c() {
                super(null);
            }
        }

        public /* synthetic */ e(C15509j c15509j) {
            this();
        }

        public e() {
        }
    }

    /* JADX INFO: renamed from: cn.o0$j */
    public static abstract class j {

        /* JADX INFO: renamed from: cn.o0$j$a */
        public static final class a extends j {

            /* JADX INFO: renamed from: a */
            public static final a f11249a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$b */
        public static final class b extends j {

            /* JADX INFO: renamed from: a */
            public static final b f11250a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$c */
        public static final class c extends j {

            /* JADX INFO: renamed from: a */
            public static final c f11251a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$d */
        public static final class d extends j {

            /* JADX INFO: renamed from: a */
            public static final d f11252a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$e */
        public static final class e extends j {

            /* JADX INFO: renamed from: a */
            public static final e f11253a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$f */
        public static final class f extends j {
            /* JADX INFO: renamed from: a */
            public final String m10279a() {
                throw null;
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$g */
        public static final class g extends j {

            /* JADX INFO: renamed from: a */
            public final String f11254a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(String str) {
                super(null);
                str.getClass();
                this.f11254a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10280a() {
                return this.f11254a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && C15526s.m79938b(this.f11254a, ((g) obj).f11254a);
            }

            public int hashCode() {
                return this.f11254a.hashCode();
            }

            public String toString() {
                return "ShowFetchDeviceInfoFailed(message=" + this.f11254a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$h */
        public static final class h extends j {

            /* JADX INFO: renamed from: a */
            public final String f11255a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(String str) {
                super(null);
                str.getClass();
                this.f11255a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10281a() {
                return this.f11255a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof h) && C15526s.m79938b(this.f11255a, ((h) obj).f11255a);
            }

            public int hashCode() {
                return this.f11255a.hashCode();
            }

            public String toString() {
                return "ShowFetchDeviceInfoTimeout(message=" + this.f11255a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$i */
        public static final class i extends j {

            /* JADX INFO: renamed from: a */
            public final String f11256a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(String str) {
                super(null);
                str.getClass();
                this.f11256a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10282a() {
                return this.f11256a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && C15526s.m79938b(this.f11256a, ((i) obj).f11256a);
            }

            public int hashCode() {
                return this.f11256a.hashCode();
            }

            public String toString() {
                return "ShowPopTip(message=" + this.f11256a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.o0$j$j, reason: collision with other inner class name */
        public static final class C21469j extends j {
            /* JADX INFO: renamed from: a */
            public final String m10283a() {
                throw null;
            }
        }

        public /* synthetic */ j(C15509j c15509j) {
            this();
        }

        public j() {
        }
    }
}

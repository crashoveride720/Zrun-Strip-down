package p016an;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.C2243b0;
import cm.C2293t;
import cm.C2295u;
import cm.C2299w;
import cm.EnumC2246c0;
import cm.EnumC2301x;
import cm.EnumC2305z;
import co.C2524c;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.blankj.utilcode.util.C8191c;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.bean.AIFunctionReturn;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.bean.MoreDial;
import com.qix.library.bean.Theme;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.zrun.R;
import com.zijun.zrun.model.DetailedDialResponse;
import com.zijun.zrun.model.ThemeConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import kotlinx.coroutines.sync.Mutex;
import ml.InterfaceC16036c2;
import ml.InterfaceC16204w1;
import nl.C16512k;
import nl.C16513l;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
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
import p378hp.C14410g;
import p421jl.C14946d0;
import p467lq.C15836a;
import p512oa.C16731a;
import p585ql.AbstractC17776y;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p663ul.C19098b;
import p663ul.C19103g;
import p687vo.C19601a;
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
import p765yn.C20808w;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21295i;
import p789zl.C21328y0;
import to.C18912h;

/* JADX INFO: renamed from: an.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0376h0 extends C1637f {

    /* JADX INFO: renamed from: A */
    public final InterfaceC2021a0<C2299w> f1205A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2058w<List<C2293t>> f1206B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2041k0<List<C2293t>> f1207C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2058w<EnumC2301x> f1208D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2041k0<EnumC2301x> f1209E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2058w<AbstractC0359d> f1210F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2041k0<AbstractC0359d> f1211G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2058w<Integer> f1212H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2041k0<Integer> f1213I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2058w<List<Object>> f1214J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2041k0<List<Object>> f1215K;

    /* JADX INFO: renamed from: L */
    public ThemeConfig f1216L;

    /* JADX INFO: renamed from: M */
    public Integer f1217M;

    /* JADX INFO: renamed from: N */
    public long f1218N;

    /* JADX INFO: renamed from: O */
    public final long f1219O;

    /* JADX INFO: renamed from: P */
    public String f1220P;

    /* JADX INFO: renamed from: s */
    public final InterfaceC20227i f1221s = C20228j.m95603a(new InterfaceC16556a() { // from class: an.b0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C0376h0.m1348W();
        }
    });

    /* JADX INFO: renamed from: t */
    public final InterfaceC20227i f1222t = C20228j.m95603a(new InterfaceC16556a() { // from class: an.c0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C0376h0.m1347V();
        }
    });

    /* JADX INFO: renamed from: u */
    public List<C16512k> f1223u = C20803r.m97725l();

    /* JADX INFO: renamed from: v */
    public final Mutex f1224v = C14410g.m75290b(false, 1, null);

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<Integer> f1225w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Integer> f1226x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2041k0<Theme> f1227y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2057v<C2299w> f1228z;

    /* JADX INFO: renamed from: an.h0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$1", m71961f = "DeviceViewModel.kt", m71962l = {130}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1229h;

        /* JADX INFO: renamed from: an.h0$a$a, reason: collision with other inner class name */
        public static final class C21383a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1231a;

            public C21383a(C0376h0 c0376h0) {
                this.f1231a = c0376h0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17776y.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f1231a.m8338O()).mo80953a("收到AI配置更新事件，执行addCard", new Object[0]);
                this.f1231a.m1387r0();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: an.h0$a$b */
        public static final class b implements InterfaceC2026d<Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f1232a;

            /* JADX INFO: renamed from: an.h0$a$b$a, reason: collision with other inner class name */
            public static final class C21384a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f1233a;

                /* JADX INFO: renamed from: an.h0$a$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$1$invokeSuspend$$inlined$filterIsInstance$1$2", m71961f = "DeviceViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21385a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f1234h;

                    /* JADX INFO: renamed from: i */
                    public int f1235i;

                    /* JADX INFO: renamed from: j */
                    public Object f1236j;

                    /* JADX INFO: renamed from: k */
                    public Object f1237k;

                    /* JADX INFO: renamed from: m */
                    public Object f1239m;

                    /* JADX INFO: renamed from: n */
                    public Object f1240n;

                    /* JADX INFO: renamed from: o */
                    public int f1241o;

                    public C21385a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f1234h = obj;
                        this.f1235i |= Integer.MIN_VALUE;
                        return C21384a.this.emit(null, this);
                    }
                }

                public C21384a(InterfaceC2028e interfaceC2028e) {
                    this.f1233a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21385a c21385a;
                    if (interfaceC2014e instanceof C21385a) {
                        c21385a = (C21385a) interfaceC2014e;
                        int i10 = c21385a.f1235i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21385a.f1235i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21385a = new C21385a(interfaceC2014e);
                        }
                    } else {
                        c21385a = new C21385a(interfaceC2014e);
                    }
                    Object obj2 = c21385a.f1234h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21385a.f1235i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f1233a;
                        if (obj instanceof AbstractC17776y.a) {
                            c21385a.f1236j = C13441l.m71974a(obj);
                            c21385a.f1237k = C13441l.m71974a(c21385a);
                            c21385a.f1239m = C13441l.m71974a(obj);
                            c21385a.f1240n = C13441l.m71974a(interfaceC2028e);
                            c21385a.f1241o = 0;
                            c21385a.f1235i = 1;
                            if (interfaceC2028e.emit(obj, c21385a) == objM10689f) {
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
                this.f1232a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Object> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f1232a.mo1397a(new C21384a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1229h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86779E1());
                C21383a c21383a = new C21383a(C0376h0.this);
                this.f1229h = 1;
                if (bVar.mo1397a(c21383a, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: an.h0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$2", m71961f = "DeviceViewModel.kt", m71962l = {140}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1242h;

        /* JADX INFO: renamed from: an.h0$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1244a;

            public a(C0376h0 c0376h0) {
                this.f1244a = c0376h0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17776y.e eVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f1244a.m8338O()).mo80953a("聊天助手协商选中微信，刷新功能卡片", new Object[0]);
                this.f1244a.m1387r0();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: an.h0$b$b, reason: collision with other inner class name */
        public static final class C21386b implements InterfaceC2026d<Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f1245a;

            /* JADX INFO: renamed from: an.h0$b$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f1246a;

                /* JADX INFO: renamed from: an.h0$b$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$2$invokeSuspend$$inlined$filterIsInstance$1$2", m71961f = "DeviceViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21387a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f1247h;

                    /* JADX INFO: renamed from: i */
                    public int f1248i;

                    /* JADX INFO: renamed from: j */
                    public Object f1249j;

                    /* JADX INFO: renamed from: k */
                    public Object f1250k;

                    /* JADX INFO: renamed from: m */
                    public Object f1252m;

                    /* JADX INFO: renamed from: n */
                    public Object f1253n;

                    /* JADX INFO: renamed from: o */
                    public int f1254o;

                    public C21387a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f1247h = obj;
                        this.f1248i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f1246a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21387a c21387a;
                    if (interfaceC2014e instanceof C21387a) {
                        c21387a = (C21387a) interfaceC2014e;
                        int i10 = c21387a.f1248i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21387a.f1248i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21387a = new C21387a(interfaceC2014e);
                        }
                    } else {
                        c21387a = new C21387a(interfaceC2014e);
                    }
                    Object obj2 = c21387a.f1247h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21387a.f1248i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f1246a;
                        if (obj instanceof AbstractC17776y.e) {
                            c21387a.f1249j = C13441l.m71974a(obj);
                            c21387a.f1250k = C13441l.m71974a(c21387a);
                            c21387a.f1252m = C13441l.m71974a(obj);
                            c21387a.f1253n = C13441l.m71974a(interfaceC2028e);
                            c21387a.f1254o = 0;
                            c21387a.f1248i = 1;
                            if (interfaceC2028e.emit(obj, c21387a) == objM10689f) {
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

            public C21386b(InterfaceC2026d interfaceC2026d) {
                this.f1245a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Object> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f1245a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1242h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21386b c21386b = new C21386b(C17762r.f90892k1.m86958a().m86779E1());
                a aVar = new a(C0376h0.this);
                this.f1242h = 1;
                if (c21386b.mo1397a(aVar, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: an.h0$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$3", m71961f = "DeviceViewModel.kt", m71962l = {147}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1255h;

        /* JADX INFO: renamed from: an.h0$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1257a;

            public a(C0376h0 c0376h0) {
                this.f1257a = c0376h0;
            }

            /* JADX INFO: renamed from: a */
            public final Object m1399a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f1257a.m1341L0(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m1399a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1255h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M1371C0 = C0376h0.this.m1371C0();
                a aVar = new a(C0376h0.this);
                this.f1255h = 1;
                if (interfaceC2041k0M1371C0.mo1397a(aVar, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: an.h0$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$4", m71961f = "DeviceViewModel.kt", m71962l = {151}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1258h;

        /* JADX INFO: renamed from: an.h0$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1260a;

            /* JADX INFO: renamed from: an.h0$d$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$4$1", m71961f = "DeviceViewModel.kt", m71962l = {155}, m71963m = "emit")
            public static final class C21388a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f1261h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f1262i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f1263j;

                /* JADX INFO: renamed from: k */
                public int f1264k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21388a(a<? super T> aVar, InterfaceC2014e<? super C21388a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f1263j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f1262i = obj;
                    this.f1264k |= Integer.MIN_VALUE;
                    return this.f1263j.emit(null, this);
                }
            }

            public a(C0376h0 c0376h0) {
                this.f1260a = c0376h0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Theme theme, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21388a c21388a;
                if (interfaceC2014e instanceof C21388a) {
                    c21388a = (C21388a) interfaceC2014e;
                    int i10 = c21388a.f1264k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21388a.f1264k = i10 - Integer.MIN_VALUE;
                    } else {
                        c21388a = new C21388a(this, interfaceC2014e);
                    }
                } else {
                    c21388a = new C21388a(this, interfaceC2014e);
                }
                Object obj = c21388a.f1262i;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21388a.f1264k;
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    C0376h0 c0376h0 = this.f1260a;
                    c21388a.f1261h = theme;
                    c21388a.f1264k = 1;
                    if (c0376h0.m1389t0(c21388a) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    theme = (Theme) c21388a.f1261h;
                    C20234p.m95621b(obj);
                }
                this.f1260a.m1342M0(theme);
                return C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1258h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Theme> interfaceC2041k0M1374F0 = C0376h0.this.m1374F0();
                a aVar = new a(C0376h0.this);
                this.f1258h = 1;
                if (interfaceC2041k0M1374F0.mo1397a(aVar, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: an.h0$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$5", m71961f = "DeviceViewModel.kt", m71962l = {Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1265h;

        /* JADX INFO: renamed from: an.h0$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1267a;

            /* JADX INFO: renamed from: an.h0$e$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$5$1", m71961f = "DeviceViewModel.kt", m71962l = {Command.CMD_HEALTH_SETTING}, m71963m = "emit")
            public static final class C21389a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f1268h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f1269i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f1270j;

                /* JADX INFO: renamed from: k */
                public int f1271k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21389a(a<? super T> aVar, InterfaceC2014e<? super C21389a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f1270j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f1269i = obj;
                    this.f1271k |= Integer.MIN_VALUE;
                    return this.f1270j.emit(null, this);
                }
            }

            public a(C0376h0 c0376h0) {
                this.f1267a = c0376h0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Theme theme, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21389a c21389a;
                if (interfaceC2014e instanceof C21389a) {
                    c21389a = (C21389a) interfaceC2014e;
                    int i10 = c21389a.f1271k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21389a.f1271k = i10 - Integer.MIN_VALUE;
                    } else {
                        c21389a = new C21389a(this, interfaceC2014e);
                    }
                } else {
                    c21389a = new C21389a(this, interfaceC2014e);
                }
                Object obj = c21389a.f1269i;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21389a.f1271k;
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    C0376h0 c0376h0 = this.f1267a;
                    c21389a.f1268h = theme;
                    c21389a.f1271k = 1;
                    if (c0376h0.m1389t0(c21389a) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    theme = (Theme) c21389a.f1268h;
                    C20234p.m95621b(obj);
                }
                Integer num = this.f1267a.f1217M;
                if (num != null) {
                    if (theme.getDialIndex() == num.intValue() || System.currentTimeMillis() - this.f1267a.f1218N >= this.f1267a.f1219O) {
                        this.f1267a.f1217M = null;
                    } else {
                        C15836a.f84054a.m80962q(this.f1267a.m8338O()).mo80953a("忽略滞后的 0x1C 应答: dialIndex=" + theme.getDialIndex() + ", 目标=" + num + ", 等重拉包裁决", new Object[0]);
                    }
                }
                this.f1267a.m1342M0(theme);
                return C20221e0.f100007a;
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1265h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Theme> interfaceC2021a0M86923r2 = C17762r.f90892k1.m86958a().m86923r2();
                a aVar = new a(C0376h0.this);
                this.f1265h = 1;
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
    }

    /* JADX INFO: renamed from: an.h0$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$6", m71961f = "DeviceViewModel.kt", m71962l = {181}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1272h;

        /* JADX INFO: renamed from: an.h0$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1274a;

            public a(C0376h0 c0376h0) {
                this.f1274a = c0376h0;
            }

            /* JADX INFO: renamed from: a */
            public final Object m1402a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f1274a.f1214J.setValue(this.f1274a.m1375G0(z10));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m1402a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1272h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M86820R1 = C17762r.f90892k1.m86958a().m86820R1();
                a aVar = new a(C0376h0.this);
                this.f1272h = 1;
                if (interfaceC2041k0M86820R1.mo1397a(aVar, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: an.h0$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$7", m71961f = "DeviceViewModel.kt", m71962l = {187}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1275h;

        /* JADX INFO: renamed from: an.h0$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$7$1", m71961f = "DeviceViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<C2299w, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f1277h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f1278i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0376h0 f1279j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0376h0 c0376h0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f1279j = c0376h0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f1279j, interfaceC2014e);
                aVar.f1278i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2299w c2299w = (C2299w) this.f1278i;
                C2524c.m10689f();
                if (this.f1277h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f1279j.m1386T0(c2299w);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C2299w c2299w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(c2299w, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1275h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2299w> interfaceC2021a0M1376H0 = C0376h0.this.m1376H0();
                a aVar = new a(C0376h0.this, null);
                this.f1275h = 1;
                if (C2030f.m8702h(interfaceC2021a0M1376H0, aVar, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: an.h0$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$8", m71961f = "DeviceViewModel.kt", m71962l = {192}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1280h;

        /* JADX INFO: renamed from: an.h0$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1282a;

            public a(C0376h0 c0376h0) {
                this.f1282a = c0376h0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (massiveDialInfo != null && C17762r.f90892k1.m86958a().m86800K2()) {
                    C0376h0 c0376h0 = this.f1282a;
                    List<Integer> serials = massiveDialInfo.getSerials();
                    serials.getClass();
                    c0376h0.m1382P0(serials);
                }
                return C20221e0.f100007a;
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1280h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MassiveDialInfo> interfaceC2041k0M86852Z1 = C17762r.f90892k1.m86958a().m86852Z1();
                a aVar = new a(C0376h0.this);
                this.f1280h = 1;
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
    }

    /* JADX INFO: renamed from: an.h0$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$9", m71961f = "DeviceViewModel.kt", m71962l = {202}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1283h;

        /* JADX INFO: renamed from: an.h0$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0376h0 f1285a;

            public a(C0376h0 c0376h0) {
                this.f1285a = c0376h0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MoreDial moreDial, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C17762r.a aVar = C17762r.f90892k1;
                MassiveDialInfo value = aVar.m86958a().m86852Z1().getValue();
                List<Integer> serials = value != null ? value.getSerials() : null;
                List<Integer> list = serials;
                if (list != null && !list.isEmpty() && aVar.m86958a().m86800K2()) {
                    this.f1285a.m1382P0(serials);
                }
                return C20221e0.f100007a;
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1283h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MoreDial> interfaceC2041k0M86817Q1 = C17762r.f90892k1.m86958a().m86817Q1();
                a aVar = new a(C0376h0.this);
                this.f1283h = 1;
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
    }

    /* JADX INFO: renamed from: an.h0$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$fetchDialPreview$1", m71961f = "DeviceViewModel.kt", m71962l = {635, 637}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1286h;

        /* JADX INFO: renamed from: i */
        public Object f1287i;

        /* JADX INFO: renamed from: j */
        public int f1288j;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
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
            int i10 = this.f1288j;
            if (i10 != 0) {
                if (i10 == 1) {
                    iM99171i = this.f1286h;
                    C20234p.m95621b(obj);
                    C2299w c2299w = (C2299w) obj;
                    C15836a.f84054a.m80962q(C0376h0.this.m8338O()).mo80953a("请求网络表盘预览：" + c2299w, new Object[0]);
                    InterfaceC2057v interfaceC2057v = C0376h0.this.f1228z;
                    this.f1287i = C13441l.m71974a(c2299w);
                    this.f1286h = iM99171i;
                    this.f1288j = 2;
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
                C19103g c19103gM1377I0 = C0376h0.this.m1377I0();
                String strValueOf = String.valueOf(iM99171i);
                this.f1286h = iM99171i;
                this.f1288j = 1;
                obj = c19103gM1377I0.m92540a(strValueOf, this);
                if (obj != objM10689f) {
                    C2299w c2299w2 = (C2299w) obj;
                    C15836a.f84054a.m80962q(C0376h0.this.m8338O()).mo80953a("请求网络表盘预览：" + c2299w2, new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = C0376h0.this.f1228z;
                    this.f1287i = C13441l.m71974a(c2299w2);
                    this.f1286h = iM99171i;
                    this.f1288j = 2;
                }
                return objM10689f;
            }
            C15836a.f84054a.m80962q(C0376h0.this.m8338O()).mo80954b("请求参数错误！", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: an.h0$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel", m71961f = "DeviceViewModel.kt", m71962l = {868, 893, 906, 921}, m71963m = "fetchMissingDialDetails")
    public static final class k extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f1290h;

        /* JADX INFO: renamed from: i */
        public Object f1291i;

        /* JADX INFO: renamed from: j */
        public Object f1292j;

        /* JADX INFO: renamed from: k */
        public Object f1293k;

        /* JADX INFO: renamed from: l */
        public Object f1294l;

        /* JADX INFO: renamed from: m */
        public Object f1295m;

        /* JADX INFO: renamed from: n */
        public Object f1296n;

        /* JADX INFO: renamed from: o */
        public Object f1297o;

        /* JADX INFO: renamed from: p */
        public Object f1298p;

        /* JADX INFO: renamed from: q */
        public Object f1299q;

        /* JADX INFO: renamed from: r */
        public /* synthetic */ Object f1300r;

        /* JADX INFO: renamed from: t */
        public int f1302t;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f1300r = obj;
            this.f1302t |= Integer.MIN_VALUE;
            return C0376h0.this.m1391v0(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: an.h0$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel", m71961f = "DeviceViewModel.kt", m71962l = {1101}, m71963m = "loadDeviceShape")
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f1303h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1304i;

        /* JADX INFO: renamed from: k */
        public int f1306k;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f1304i = obj;
            this.f1306k |= Integer.MIN_VALUE;
            return C0376h0.this.m1379K0(null, this);
        }
    }

    /* JADX INFO: renamed from: an.h0$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$setCurrentDial$1", m71961f = "DeviceViewModel.kt", m71962l = {1066, 1068}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1307h;

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new m(interfaceC2014e);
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
            int i10 = this.f1307h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f1307h = 1;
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
            if (C0376h0.this.f1217M != null) {
                C15836a.f84054a.m80962q(C0376h0.this.m8338O()).mo80959n("0x1C 重拉后选中态未收敛(目标=" + C0376h0.this.f1217M + "),再拉一次", new Object[0]);
                C17762r.f90892k1.m86958a().m86919q2();
            }
            return C20221e0.f100007a;
            C17762r.f90892k1.m86958a().m86919q2();
            this.f1307h = 2;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.h0$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$syncMassiveDialInstances$1", m71961f = "DeviceViewModel.kt", m71962l = {1184, 820, 836, 837}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f1309h;

        /* JADX INFO: renamed from: i */
        public Object f1310i;

        /* JADX INFO: renamed from: j */
        public Object f1311j;

        /* JADX INFO: renamed from: k */
        public Object f1312k;

        /* JADX INFO: renamed from: l */
        public Object f1313l;

        /* JADX INFO: renamed from: m */
        public Object f1314m;

        /* JADX INFO: renamed from: n */
        public Object f1315n;

        /* JADX INFO: renamed from: o */
        public Object f1316o;

        /* JADX INFO: renamed from: p */
        public Object f1317p;

        /* JADX INFO: renamed from: q */
        public int f1318q;

        /* JADX INFO: renamed from: r */
        public int f1319r;

        /* JADX INFO: renamed from: s */
        public int f1320s;

        /* JADX INFO: renamed from: t */
        public int f1321t;

        /* JADX INFO: renamed from: u */
        public int f1322u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ List<Integer> f1324w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<Integer> list, InterfaceC2014e<? super n> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f1324w = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C0376h0.this.new n(this.f1324w, interfaceC2014e);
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
        /* JADX WARN: Type inference failed for: r0v19, types: [an.h0] */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r15v20, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v21 */
        /* JADX WARN: Type inference failed for: r15v22 */
        /* JADX WARN: Type inference failed for: r15v24, types: [an.h0] */
        /* JADX WARN: Type inference failed for: r15v25 */
        /* JADX WARN: Type inference failed for: r15v26 */
        /* JADX WARN: Type inference failed for: r15v27 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12, types: [bl.f, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v14, types: [an.h0, bl.f, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v20, types: [an.h0] */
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
            ?? r14 = this.f1322u;
            ?? r17 = 4;
            ?? r18 = 4;
            try {
                try {
                    try {
                        try {
                            if (r14 == 0) {
                                C20234p.m95621b(obj);
                                Mutex mutex2 = C0376h0.this.f1224v;
                                C0376h0 c0376h0 = C0376h0.this;
                                List<Integer> list6 = this.f1324w;
                                this.f1309h = mutex2;
                                this.f1310i = c0376h0;
                                this.f1311j = list6;
                                this.f1318q = 0;
                                this.f1322u = 1;
                                if (mutex2.mo73556c(null, this) != objM10689f) {
                                    list = list6;
                                    mutex = mutex2;
                                    r14 = c0376h0;
                                    i10 = 0;
                                }
                                return objM10689f;
                            }
                            if (r14 == 1) {
                                int i17 = this.f1318q;
                                List<Integer> list7 = (List) this.f1311j;
                                C0376h0 c0376h1 = (C0376h0) this.f1310i;
                                mutex = (Mutex) this.f1309h;
                                C20234p.m95621b(obj);
                                i10 = i17;
                                r14 = c0376h1;
                                list = list7;
                            } else {
                                if (r14 == 2) {
                                    int i18 = this.f1320s;
                                    int i19 = this.f1319r;
                                    int i20 = this.f1318q;
                                    InterfaceC16204w1 interfaceC16204w2 = (InterfaceC16204w1) this.f1312k;
                                    List<Integer> list8 = (List) this.f1311j;
                                    C0376h0 c0376h2 = (C0376h0) this.f1310i;
                                    Mutex mutex3 = (Mutex) this.f1309h;
                                    try {
                                        C20234p.m95621b(obj);
                                        iM99171i = i18;
                                        r11 = c0376h2;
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
                                                this.f1309h = r10;
                                                this.f1310i = r11;
                                                this.f1311j = interfaceC16204w1;
                                                this.f1312k = C13441l.m71974a(list3);
                                                this.f1313l = C13441l.m71974a(arrayList3);
                                                this.f1314m = C13441l.m71974a(strM99174n);
                                                this.f1315n = C13441l.m71974a(listM97725l);
                                                this.f1316o = C13441l.m71974a(setM97519H0);
                                                this.f1318q = i11;
                                                this.f1319r = i12;
                                                this.f1320s = iM99171i;
                                                this.f1321t = iM99171i2;
                                                this.f1322u = 3;
                                                if (r11.m1391v0(strValueOf, strValueOf2, listM97725l, this) != objM10689f) {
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
                                                    this.f1309h = r12;
                                                    this.f1310i = r15;
                                                    this.f1311j = C13441l.m71974a(interfaceC16204w1);
                                                    this.f1312k = C13441l.m71974a(list3);
                                                    this.f1313l = C13441l.m71974a(list5);
                                                    this.f1314m = C13441l.m71974a(str);
                                                    this.f1315n = C13441l.m71974a(list4);
                                                    this.f1316o = C13441l.m71974a(set);
                                                    this.f1317p = r15;
                                                    this.f1318q = i14;
                                                    this.f1319r = i13;
                                                    this.f1320s = i15;
                                                    this.f1321t = i16;
                                                    this.f1322u = 4;
                                                    objMo81726c2 = interfaceC16204w1.mo81726c(strValueOf3, this);
                                                    if (objMo81726c2 != objM10689f) {
                                                        r13 = r15;
                                                        r17 = r12;
                                                        r16 = r15;
                                                        r13.f1223u = (List) objMo81726c2;
                                                        r14 = r16;
                                                        r17 = r17;
                                                    }
                                                }
                                                return objM10689f;
                                            }
                                            r11.f1223u = list3;
                                            r14 = r11;
                                            r17 = r10;
                                            value = r14.m1374F0().getValue();
                                            r10 = r17;
                                            if (value.getCount() > 0) {
                                                r14.m1342M0(value);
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
                                        r14 = c0376h2;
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
                                    C0376h0 c0376h3 = (C0376h0) this.f1317p;
                                    C0376h0 c0376h4 = (C0376h0) this.f1310i;
                                    Mutex mutex4 = (Mutex) this.f1309h;
                                    C20234p.m95621b(obj);
                                    r16 = c0376h4;
                                    objMo81726c2 = obj;
                                    r13 = c0376h3;
                                    r17 = mutex4;
                                    r13.f1223u = (List) objMo81726c2;
                                    r14 = r16;
                                    r17 = r17;
                                    value = r14.m1374F0().getValue();
                                    r10 = r17;
                                    if (value.getCount() > 0) {
                                        r14.m1342M0(value);
                                        r10 = r17;
                                    }
                                    C20221e0 c20221e1 = C20221e0.f100007a;
                                    r10.mo73557d(null);
                                    return C20221e0.f100007a;
                                }
                                i16 = this.f1321t;
                                i15 = this.f1320s;
                                i13 = this.f1319r;
                                i14 = this.f1318q;
                                set = (Set) this.f1316o;
                                list4 = (List) this.f1315n;
                                str = (String) this.f1314m;
                                List list9 = (List) this.f1313l;
                                list3 = (List) this.f1312k;
                                interfaceC16204w1 = (InterfaceC16204w1) this.f1311j;
                                r16 = (C0376h0) this.f1310i;
                                r17 = (Mutex) this.f1309h;
                                try {
                                    C20234p.m95621b(obj);
                                    r12 = r17;
                                    list5 = list9;
                                    r15 = r16;
                                    String strValueOf4 = String.valueOf(i15);
                                    this.f1309h = r12;
                                    this.f1310i = r15;
                                    this.f1311j = C13441l.m71974a(interfaceC16204w1);
                                    this.f1312k = C13441l.m71974a(list3);
                                    this.f1313l = C13441l.m71974a(list5);
                                    this.f1314m = C13441l.m71974a(str);
                                    this.f1315n = C13441l.m71974a(list4);
                                    this.f1316o = C13441l.m71974a(set);
                                    this.f1317p = r15;
                                    this.f1318q = i14;
                                    this.f1319r = i13;
                                    this.f1320s = i15;
                                    this.f1321t = i16;
                                    this.f1322u = 4;
                                    objMo81726c2 = interfaceC16204w1.mo81726c(strValueOf4, this);
                                    if (objMo81726c2 != objM10689f) {
                                        r13 = r15;
                                        r17 = r12;
                                        r16 = r15;
                                        r13.f1223u = (List) objMo81726c2;
                                        r14 = r16;
                                        r17 = r17;
                                        value = r14.m1374F0().getValue();
                                        r10 = r17;
                                        if (value.getCount() > 0) {
                                            r14.m1342M0(value);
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
                                this.f1309h = mutex;
                                this.f1310i = r14;
                                this.f1311j = list;
                                this.f1312k = interfaceC16204w1Mo66941o;
                                this.f1318q = i10;
                                this.f1319r = 0;
                                this.f1320s = iM99171i;
                                this.f1322u = 2;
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
                                        this.f1309h = r10;
                                        this.f1310i = r11;
                                        this.f1311j = interfaceC16204w1;
                                        this.f1312k = C13441l.m71974a(list3);
                                        this.f1313l = C13441l.m71974a(arrayList3);
                                        this.f1314m = C13441l.m71974a(strM99174n);
                                        this.f1315n = C13441l.m71974a(listM97725l);
                                        this.f1316o = C13441l.m71974a(setM97519H0);
                                        this.f1318q = i11;
                                        this.f1319r = i12;
                                        this.f1320s = iM99171i;
                                        this.f1321t = iM99171i2;
                                        this.f1322u = 3;
                                        if (r11.m1391v0(strValueOf, strValueOf2, listM97725l, this) != objM10689f) {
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
                                            this.f1309h = r12;
                                            this.f1310i = r15;
                                            this.f1311j = C13441l.m71974a(interfaceC16204w1);
                                            this.f1312k = C13441l.m71974a(list3);
                                            this.f1313l = C13441l.m71974a(list5);
                                            this.f1314m = C13441l.m71974a(str);
                                            this.f1315n = C13441l.m71974a(list4);
                                            this.f1316o = C13441l.m71974a(set);
                                            this.f1317p = r15;
                                            this.f1318q = i14;
                                            this.f1319r = i13;
                                            this.f1320s = i15;
                                            this.f1321t = i16;
                                            this.f1322u = 4;
                                            objMo81726c2 = interfaceC16204w1.mo81726c(strValueOf6, this);
                                            if (objMo81726c2 != objM10689f) {
                                                r13 = r15;
                                                r17 = r12;
                                                r16 = r15;
                                                r13.f1223u = (List) objMo81726c2;
                                                r14 = r16;
                                                r17 = r17;
                                            }
                                        }
                                    } else {
                                        r11.f1223u = list3;
                                        r14 = r11;
                                        r17 = r10;
                                    }
                                    value = r14.m1374F0().getValue();
                                    r10 = r17;
                                    if (value.getCount() > 0) {
                                        r14.m1342M0(value);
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
            return ((n) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: an.h0$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceViewModel$updateDeviceShapeFromDatabase$1", m71961f = "DeviceViewModel.kt", m71962l = {1130}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1325h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1326i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0376h0 f1327j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, C0376h0 c0376h0, InterfaceC2014e<? super o> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f1326i = str;
            this.f1327j = c0376h0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new o(this.f1326i, this.f1327j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1325h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (this.f1326i.length() == 0) {
                    C15836a.f84054a.m80962q(this.f1327j.m8338O()).mo80959n("MAC地址为空，无法查询设备形状", new Object[0]);
                    return C20221e0.f100007a;
                }
                C0376h0 c0376h0 = this.f1327j;
                String str = this.f1326i;
                this.f1325h = 1;
                if (c0376h0.m1379K0(str, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            Theme value = this.f1327j.m1374F0().getValue();
            if (value.getCount() > 0) {
                this.f1327j.m1342M0(value);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C0376h0() {
        C17762r.a aVar = C17762r.f90892k1;
        InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = aVar.m86958a().m86799K1();
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar2 = InterfaceC2033g0.f9327a;
        this.f1225w = C2030f.m8692F(interfaceC2041k0M86799K1, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Integer.valueOf(aVar.m86963f()));
        this.f1226x = C2030f.m8692F(aVar.m86958a().m86775D1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), 0);
        this.f1227y = C2030f.m8692F(aVar.m86958a().m86814P1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), new Theme());
        InterfaceC2057v<C2299w> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f1228z = interfaceC2057vM8675a;
        this.f1205A = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2058w<List<C2293t>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f1206B = interfaceC2058wM8759a;
        this.f1207C = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<EnumC2301x> interfaceC2058wM8759a2 = C2045m0.m8759a(EnumC2301x.RECTANGLE);
        this.f1208D = interfaceC2058wM8759a2;
        this.f1209E = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<AbstractC0359d> interfaceC2058wM8759a3 = C2045m0.m8759a(AbstractC0359d.b.f1174a);
        this.f1210F = interfaceC2058wM8759a3;
        this.f1211G = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(Integer.valueOf(R.mipmap.device_battery_0));
        this.f1212H = interfaceC2058wM8759a4;
        this.f1213I = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<List<Object>> interfaceC2058wM8759a5 = C2045m0.m8759a(m1375G0(true));
        this.f1214J = interfaceC2058wM8759a5;
        this.f1215K = C2030f.m8696b(interfaceC2058wM8759a5);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new a(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new c(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new f(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new g(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new h(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new i(null), 3, null);
        this.f1219O = 1000L;
        this.f1220P = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public final void m1341L0(int i10) {
        C17762r.a aVar = C17762r.f90892k1;
        if (i10 == aVar.m86960c()) {
            C21275b0 c21275b0 = C21275b0.f103086a;
            String strM99166o = C21275b0.m99166o(c21275b0, "device_mac", null, 2, null);
            String str = strM99166o == null ? "" : strM99166o;
            InterfaceC2058w<AbstractC0359d> interfaceC2058w = this.f1210F;
            String strM99166o2 = C21275b0.m99166o(c21275b0, C11807bt.f66999J, null, 2, null);
            String str2 = strM99166o2 == null ? "" : strM99166o2;
            String strM99166o3 = C21275b0.m99166o(c21275b0, "device_firmware_version", null, 2, null);
            interfaceC2058w.setValue(new AbstractC0359d.a(str2, str, strM99166o3 == null ? "" : strM99166o3, true, false, 16, null));
            m1387r0();
            m1385S0(str);
            return;
        }
        if (i10 == aVar.m86962e() || i10 == aVar.m86961d()) {
            C21275b0 c21275b1 = C21275b0.f103086a;
            if (C21275b0.m99160b(c21275b1, "device_bind_state", false, 2, null)) {
                String strM99166o4 = C21275b0.m99166o(c21275b1, "device_mac", null, 2, null);
                String str3 = strM99166o4 == null ? "" : strM99166o4;
                InterfaceC2058w<AbstractC0359d> interfaceC2058w2 = this.f1210F;
                String strM99166o5 = C21275b0.m99166o(c21275b1, C11807bt.f66999J, null, 2, null);
                String str4 = strM99166o5 == null ? "" : strM99166o5;
                String strM99166o6 = C21275b0.m99166o(c21275b1, "device_firmware_version", null, 2, null);
                interfaceC2058w2.setValue(new AbstractC0359d.a(str4, str3, strM99166o6 == null ? "" : strM99166o6, false, true));
                m1385S0(str3);
                return;
            }
            return;
        }
        if (i10 == aVar.m86963f()) {
            C21275b0 c21275b2 = C21275b0.f103086a;
            boolean zM99160b = C21275b0.m99160b(c21275b2, "device_bind_state", false, 2, null);
            InterfaceC2058w<AbstractC0359d> interfaceC2058w3 = this.f1210F;
            if (!zM99160b) {
                interfaceC2058w3.setValue(AbstractC0359d.b.f1174a);
                return;
            }
            String strM99166o7 = C21275b0.m99166o(c21275b2, C11807bt.f66999J, null, 2, null);
            String str5 = strM99166o7 == null ? "" : strM99166o7;
            String strM99166o8 = C21275b0.m99166o(c21275b2, "device_mac", null, 2, null);
            String str6 = strM99166o8 == null ? "" : strM99166o8;
            String strM99166o9 = C21275b0.m99166o(c21275b2, "device_firmware_version", null, 2, null);
            interfaceC2058w3.setValue(new AbstractC0359d.a(str5, str6, strM99166o9 == null ? "" : strM99166o9, false, false, 16, null));
            String strM99166o10 = C21275b0.m99166o(c21275b2, "device_mac", null, 2, null);
            m1385S0(strM99166o10 != null ? strM99166o10 : "");
            return;
        }
        if (i10 == aVar.m86964g()) {
            C21275b0 c21275b3 = C21275b0.f103086a;
            if (!C21275b0.m99160b(c21275b3, "device_bind_state", false, 2, null)) {
                InterfaceC2058w<AbstractC0359d> interfaceC2058w4 = this.f1210F;
                String strM99166o11 = C21275b0.m99166o(c21275b3, C11807bt.f66999J, null, 2, null);
                if (strM99166o11 == null) {
                    strM99166o11 = "";
                }
                String strM99166o12 = C21275b0.m99166o(c21275b3, "device_mac", null, 2, null);
                if (strM99166o12 == null) {
                    strM99166o12 = "";
                }
                String strM99166o13 = C21275b0.m99166o(c21275b3, "device_firmware_version", null, 2, null);
                if (strM99166o13 == null) {
                    strM99166o13 = "";
                }
                interfaceC2058w4.setValue(new AbstractC0359d.c(strM99166o11, strM99166o12, strM99166o13));
            }
            this.f1220P = "";
            this.f1214J.setValue(m1375G0(aVar.m86958a().m86820R1().getValue().booleanValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:102:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:108:0x0311  */
    /* JADX WARN: Code duplicated, block: B:111:0x031e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0327  */
    /* JADX WARN: Code duplicated, block: B:118:0x033d  */
    /* JADX WARN: Code duplicated, block: B:89:0x02be  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public final void m1342M0(Theme theme) {
        List listM97725l;
        byte[] bArr;
        C21328y0.a aVar;
        C15836a.a aVar2;
        String str;
        List<Integer> listM97725l2;
        int i10;
        List<Integer> list;
        int i11;
        int i12;
        int i13;
        List list2;
        String str2;
        String strM99174n;
        Object next;
        String str3;
        String str4;
        String str5;
        boolean z10;
        Integer num;
        String str6;
        Integer num2;
        int i14;
        int i15;
        int i16;
        int iM83012h;
        C16512k c16512k;
        String str7;
        int iIntValue;
        int iM83005a;
        int i17;
        String str8;
        String strM83007c;
        String strM83006b;
        String strM83009e;
        String strM83013i;
        MassiveDialInfo value;
        List listM93879P0;
        C21275b0 c21275b0 = C21275b0.f103086a;
        ThemeConfig themeConfig = (ThemeConfig) c21275b0.m99172k().m63907f("theme_config", ThemeConfig.class);
        this.f1216L = themeConfig;
        if (themeConfig != null) {
            ArrayList arrayList = new ArrayList();
            if (theme.getCount() > 0) {
                EnumC2301x value2 = this.f1208D.getValue();
                byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[]{0});
                int iM99171i = c21275b0.m99171i("device_serial_num", -1);
                String strM99174n2 = c21275b0.m99174n("dial_preview_urls_" + iM99171i, "");
                if (strM99174n2 == null || (listM93879P0 = C19614g0.m93879P0(strM99174n2, new String[]{SystemInfoUtil.COMMA}, false, 0, 6, null)) == null) {
                    listM97725l = C20803r.m97725l();
                } else {
                    listM97725l = new ArrayList();
                    for (Object obj : listM93879P0) {
                        if (((String) obj).length() > 0) {
                            listM97725l.add(obj);
                        }
                    }
                }
                List list3 = listM97725l;
                C15836a.a aVar3 = C15836a.f84054a;
                aVar3.m80962q(m8338O()).mo80953a("读取缓存的表盘预览URL: deviceNum=" + iM99171i + ", urls=" + list3.size() + "个", new Object[0]);
                C21328y0.a aVar4 = C21328y0.f103277a;
                bArrM99168c.getClass();
                if (aVar4.m99412h(bArrM99168c, 42) == 1) {
                    aVar2 = aVar3;
                    aVar = aVar4;
                    str = "";
                    bArr = bArrM99168c;
                    arrayList.add(new C2293t(EnumC2305z.AI, R.mipmap.device_ai_dial, null, null, false, false, null, false, value2, null, 0, null, 0, 0, 0, null, 65276, null));
                } else {
                    bArr = bArrM99168c;
                    aVar = aVar4;
                    aVar2 = aVar3;
                    str = "";
                }
                if (aVar.m99412h(bArr, 62) == 1) {
                    arrayList.add(new C2293t(EnumC2305z.VIDEO, R.mipmap.device_video_dial, null, null, false, false, null, false, value2, null, 0, null, 0, 0, 0, null, 65276, null));
                }
                arrayList.add(new C2293t(EnumC2305z.MASSIVE, R.mipmap.device_massive_dial, null, null, false, false, null, false, value2, null, 0, null, 0, 0, 0, null, 65276, null));
                Integer num3 = this.f1217M;
                int iIntValue2 = num3 != null ? num3.intValue() : theme.getDialIndex();
                C17762r.a aVar5 = C17762r.f90892k1;
                boolean zM86800K2 = aVar5.m86958a().m86800K2();
                if (!zM86800K2 || (value = aVar5.m86958a().m86852Z1().getValue()) == null || (listM97725l2 = value.getSerials()) == null) {
                    listM97725l2 = C20803r.m97725l();
                }
                int count = theme.getCount() - listM97725l2.size();
                boolean z11 = !listM97725l2.isEmpty() && count >= 0;
                if (!zM86800K2 || listM97725l2.size() <= theme.getCount()) {
                    i10 = 0;
                } else {
                    i10 = 0;
                    aVar2.m80962q(m8338O()).mo80959n("0x4B 表盘数(" + listM97725l2.size() + ")超过 0x1C 槽位数(" + theme.getCount() + "),按旧逻辑处理", new Object[0]);
                }
                Iterator<Integer> it = C18912h.m91904p(i10, theme.getCount()).iterator();
                int i18 = i10;
                while (it.hasNext()) {
                    int iNextInt = ((AbstractC20787i0) it).nextInt();
                    C21328y0.a aVar6 = C21328y0.f103277a;
                    ThemeConfig themeConfig2 = this.f1216L;
                    themeConfig2.getClass();
                    int iM99411g = aVar6.m99411g(themeConfig2.getSupportBgValue(), iNextInt);
                    ThemeConfig themeConfig3 = this.f1216L;
                    themeConfig3.getClass();
                    int iM99411g2 = aVar6.m99411g(themeConfig3.getBgStateValue(), iNextInt);
                    List list4 = list3;
                    String str9 = (String) C20771a0.m97535a0(list4, i18);
                    if (str9 == null) {
                        str9 = str;
                    }
                    if (!z11 || iNextInt < count) {
                        list = listM97725l2;
                        i11 = i18;
                        i12 = count;
                        i13 = i10;
                        list2 = list4;
                        str2 = str;
                        if (iM99411g == 0) {
                            arrayList.add(new C2293t(EnumC2305z.FIXED, R.mipmap.device_massive_dial, null, str9, iM99411g2 == 1 ? 1 : i13, false, null, iNextInt == iIntValue2 ? 1 : i13, value2, null, 0, null, 0, 0, 0, null, 65124, null));
                        } else {
                            EnumC2305z enumC2305z = EnumC2305z.CUSTOM;
                            int i19 = R.mipmap.device_custom_dial;
                            int i20 = iM99411g2 == 1 ? 1 : i13;
                            if (iM99411g2 != 1 || (strM99174n = C21275b0.f103086a.m99174n("custom_dial_image_path", str2)) == null) {
                                strM99174n = str2;
                            }
                            arrayList.add(new C2293t(enumC2305z, i19, null, str9, i20, false, strM99174n, iNextInt == iIntValue2 ? 1 : i13, value2, null, 0, null, 0, 0, 0, null, 65060, null));
                        }
                        i18 = i11 + 1;
                        str = str2;
                        listM97725l2 = list;
                        list3 = list2;
                        i10 = i13;
                        count = i12;
                    } else {
                        Integer num4 = listM97725l2.get(iNextInt - count);
                        Iterator<T> it2 = this.f1223u.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!C15526s.m79938b(C19604b0.m93802v(((C16512k) next).m83010f()), num4));
                        C16512k c16512k2 = (C16512k) next;
                        int i21 = count;
                        EnumC2305z enumC2305z2 = EnumC2305z.MASSIVE_INSTANCE;
                        int i22 = R.mipmap.device_massive_dial;
                        if (c16512k2 != null && (strM83013i = c16512k2.m83013i()) != null) {
                            String str10 = strM83013i.length() > 0 ? strM83013i : null;
                            if (str10 != null) {
                                str9 = str10;
                            }
                        }
                        list = listM97725l2;
                        boolean z12 = iM99411g == 1;
                        boolean z13 = iM99411g2 == 1;
                        if (iM99411g2 == 1) {
                            String str11 = str;
                            String strM99174n3 = C21275b0.f103086a.m99174n("custom_dial_image_path", str11);
                            str3 = str11;
                            str4 = str9;
                            if (strM99174n3 != null) {
                                str5 = strM99174n3;
                            }
                            if (iNextInt == iIntValue2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (c16512k2 != null || (strM83009e = c16512k2.m83009e()) == null) {
                                num = num4;
                                str6 = str3;
                            } else {
                                str6 = strM83009e;
                                num = num4;
                            }
                            if (c16512k2 != null) {
                                i16 = i22;
                                iM83012h = c16512k2.m83012h();
                                num2 = num;
                                i15 = i18;
                            } else {
                                num2 = num;
                                i14 = i18;
                                if (num2.intValue() >= 10000) {
                                    iM83012h = 2;
                                    i15 = i14;
                                    i16 = i22;
                                } else {
                                    i15 = i14;
                                    i16 = i22;
                                    iM83012h = 1;
                                }
                            }
                            if (c16512k2 != null || (strM83006b = c16512k2.m83006b()) == null) {
                                c16512k = c16512k2;
                                str7 = str3;
                            } else {
                                str7 = strM83006b;
                                c16512k = c16512k2;
                            }
                            num2.getClass();
                            iIntValue = num2.intValue();
                            if (c16512k != null) {
                                iM83005a = c16512k.m83005a();
                            } else {
                                iM83005a = 0;
                            }
                            if (c16512k != null || (strM83007c = c16512k.m83007c()) == null) {
                                i17 = iIntValue;
                                str8 = str3;
                            } else {
                                str8 = strM83007c;
                                i17 = iIntValue;
                            }
                            list2 = list4;
                            i12 = i21;
                            i11 = i15;
                            str2 = str3;
                            i13 = 0;
                            arrayList.add(new C2293t(enumC2305z2, i16, null, str4, z12, z13, str5, z10, value2, str6, iM83012h, str7, i17, iNextInt, iM83005a, str8, 4, null));
                        } else {
                            str3 = str;
                            str4 = str9;
                        }
                        str5 = str3;
                        if (iNextInt == iIntValue2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c16512k2 != null) {
                            num = num4;
                            str6 = str3;
                        } else {
                            num = num4;
                            str6 = str3;
                        }
                        if (c16512k2 != null) {
                            i16 = i22;
                            iM83012h = c16512k2.m83012h();
                            num2 = num;
                            i15 = i18;
                        } else {
                            num2 = num;
                            i14 = i18;
                            if (num2.intValue() >= 10000) {
                                iM83012h = 2;
                                i15 = i14;
                                i16 = i22;
                            } else {
                                i15 = i14;
                                i16 = i22;
                                iM83012h = 1;
                            }
                        }
                        if (c16512k2 != null) {
                            c16512k = c16512k2;
                            str7 = str3;
                        } else {
                            c16512k = c16512k2;
                            str7 = str3;
                        }
                        num2.getClass();
                        iIntValue = num2.intValue();
                        if (c16512k != null) {
                            iM83005a = c16512k.m83005a();
                        } else {
                            iM83005a = 0;
                        }
                        if (c16512k != null) {
                            i17 = iIntValue;
                            str8 = str3;
                        } else {
                            i17 = iIntValue;
                            str8 = str3;
                        }
                        list2 = list4;
                        i12 = i21;
                        i11 = i15;
                        str2 = str3;
                        i13 = 0;
                        arrayList.add(new C2293t(enumC2305z2, i16, null, str4, z12, z13, str5, z10, value2, str6, iM83012h, str7, i17, iNextInt, iM83005a, str8, 4, null));
                    }
                    i18 = i11 + 1;
                    str = str2;
                    listM97725l2 = list;
                    list3 = list2;
                    i10 = i13;
                    count = i12;
                }
                m1390u0();
            }
            this.f1206B.setValue(arrayList);
        }
    }

    /* JADX INFO: renamed from: R */
    public static boolean m1343R(Object obj) {
        obj.getClass();
        return obj instanceof C0423t.a;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m1344S(Object obj) {
        obj.getClass();
        return (obj instanceof C2243b0) && ((C2243b0) obj).m9369d() == EnumC2246c0.SYC_CONTACT;
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m1345T(C0376h0 c0376h0, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80954b("请求预览图错误：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m1346U(Object obj) {
        obj.getClass();
        return (obj instanceof C2243b0) && ((C2243b0) obj).m9369d() == EnumC2246c0.HEALTH_MONITORING;
    }

    /* JADX INFO: renamed from: V */
    public static C19098b m1347V() {
        return new C19098b();
    }

    /* JADX INFO: renamed from: W */
    public static C19103g m1348W() {
        return new C19103g();
    }

    /* JADX INFO: renamed from: X */
    public static CharSequence m1349X(int i10) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%03d", Arrays.copyOf(new Object[]{Integer.valueOf(i10 - 10000)}, 1));
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m1350Y(InterfaceC16567l interfaceC16567l, Object obj) {
        return ((Boolean) interfaceC16567l.invoke(obj)).booleanValue();
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2041k0<List<Object>> m1369A0() {
        return this.f1215K;
    }

    /* JADX INFO: renamed from: B0 */
    public final C19098b m1370B0() {
        return (C19098b) this.f1222t.getValue();
    }

    /* JADX INFO: renamed from: C0 */
    public final InterfaceC2041k0<Integer> m1371C0() {
        return this.f1225w;
    }

    /* JADX INFO: renamed from: D0 */
    public final InterfaceC2041k0<AbstractC0359d> m1372D0() {
        return this.f1211G;
    }

    /* JADX INFO: renamed from: E0 */
    public final InterfaceC2041k0<List<C2293t>> m1373E0() {
        return this.f1207C;
    }

    /* JADX INFO: renamed from: F0 */
    public final InterfaceC2041k0<Theme> m1374F0() {
        return this.f1227y;
    }

    /* JADX INFO: renamed from: G0 */
    public final List<Object> m1375G0(boolean z10) {
        List<Object> listM97730q = C20803r.m97730q(new C2243b0(EnumC2246c0.APP_PERMISSION, R.mipmap.device_more_settings, R.string.permission_title, R.mipmap.device_more_settings_bg), new C2243b0(EnumC2246c0.ALARM_CLOCK, R.mipmap.device_alarm_clock, R.string.device_alarm_clock_reminder, R.mipmap.device_alarm_clock_bg), new C2243b0(EnumC2246c0.SMART_TAKE_PHOTO, R.mipmap.device_take_photo, R.string.device_smart_photography, R.mipmap.device_smart_take_photo_bg), new C2243b0(EnumC2246c0.NOTIFICATION_PUSH, R.mipmap.device_notification_push, R.string.device_message_push, R.mipmap.device_notification_push_bg), new C2243b0(EnumC2246c0.FIND_DEVICE, R.mipmap.device_find_device, R.string.device_find_device, R.mipmap.device_find_device_bg), new C2243b0(EnumC2246c0.HEALTH_MONITORING, R.mipmap.device_health_monitoring, R.string.device_health_monitoring, R.mipmap.device_health_monitoring_bg), new C2243b0(EnumC2246c0.SMART_REMINDER, R.mipmap.device_intelligent_reminder, R.string.device_smart_reminder, R.mipmap.device_intelligent_reminder_bg));
        C21295i.a aVar = C21295i.f103124a;
        if (aVar.m99217c() && C14946d0.m77396D()) {
            listM97730q.add(new C2243b0(EnumC2246c0.WECHAT_REMIND, R.mipmap.notify_wechat_icon, R.string.wechat_remind_title, R.mipmap.device_more_settings_bg));
        }
        if (aVar.m99218d() && C14946d0.m77397E()) {
            listM97730q.add(new C2243b0(EnumC2246c0.WHATSAPP_REMIND, R.mipmap.device_whatsapp_card, R.string.whatsapp_remind_title, R.mipmap.device_whatsapp_bg));
        }
        listM97730q.add(new C2243b0(EnumC2246c0.MORE_SETTING, R.mipmap.device_more_settings, R.string.device_more_setting, R.mipmap.device_more_settings_bg));
        if (!z10) {
            C20808w.m97746G(listM97730q, new InterfaceC16567l() { // from class: an.e0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C0376h0.m1346U(obj));
                }
            });
        }
        if (C21275b0.f103086a.m99167a("device_bind_state", false)) {
            listM97730q.add(new C0423t.a());
        }
        return listM97730q;
    }

    /* JADX INFO: renamed from: H0 */
    public final InterfaceC2021a0<C2299w> m1376H0() {
        return this.f1205A;
    }

    /* JADX INFO: renamed from: I0 */
    public final C19103g m1377I0() {
        return (C19103g) this.f1221s.getValue();
    }

    /* JADX INFO: renamed from: J0 */
    public final ThemeConfig m1378J0() {
        return this.f1216L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: K0 */
    public final Object m1379K0(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l lVar;
        if (interfaceC2014e instanceof l) {
            lVar = (l) interfaceC2014e;
            int i10 = lVar.f1306k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f1306k = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC2014e);
            }
        } else {
            lVar = new l(interfaceC2014e);
        }
        Object objMo81755a = lVar.f1304i;
        Object objM10689f = C2524c.m10689f();
        int i11 = lVar.f1306k;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objMo81755a);
                InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                lVar.f1303h = str;
                lVar.f1306k = 1;
                objMo81755a = interfaceC16036c2Mo66942p.mo81755a(str, lVar);
                if (objMo81755a == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) lVar.f1303h;
                C20234p.m95621b(objMo81755a);
            }
            C16513l c16513l = (C16513l) objMo81755a;
            if (c16513l != null) {
                EnumC2301x enumC2301xM9630a = EnumC2301x.f10362b.m9630a(c16513l.m83017d());
                if (enumC2301xM9630a == null) {
                    enumC2301xM9630a = EnumC2301x.RECTANGLE;
                }
                this.f1208D.setValue(enumC2301xM9630a);
                this.f1220P = str;
                C15836a.b bVarM80962q = C15836a.f84054a.m80962q(m8338O());
                String string = Integer.toString(c16513l.m83017d(), C19601a.m93794a(16));
                string.getClass();
                String upperCase = string.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                bVarM80962q.mo80953a("设备形状更新成功: MAC=" + str + ", shapeType=0x" + upperCase + ", dialShape=" + enumC2301xM9630a, new Object[0]);
            } else {
                C15836a.f84054a.m80962q(m8338O()).mo80959n("未在数据库中找到设备: MAC=" + str + "，使用默认形状(矩形)", new Object[0]);
                this.f1208D.setValue(EnumC2301x.RECTANGLE);
                this.f1220P = str;
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "查询设备形状失败: MAC=" + str, new Object[0]);
            this.f1208D.setValue(EnumC2301x.RECTANGLE);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m1380N0() {
        List<Object> listM97517F0 = C20771a0.m97517F0(this.f1214J.getValue());
        final InterfaceC16567l interfaceC16567l = new InterfaceC16567l() { // from class: an.z
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C0376h0.m1343R(obj));
            }
        };
        if (listM97517F0.removeIf(new Predicate() { // from class: an.a0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C0376h0.m1350Y(interfaceC16567l, obj);
            }
        })) {
            this.f1214J.setValue(listM97517F0);
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final void m1381O0(int i10) {
        List<C2293t> value = this.f1206B.getValue();
        if (value.isEmpty()) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("表盘列表为空，无法设置当前表盘", new Object[0]);
            return;
        }
        C2293t c2293t = (C2293t) C20771a0.m97535a0(value, i10);
        int iM9593b = ((c2293t != null ? c2293t.m9588o() : null) != EnumC2305z.MASSIVE_INSTANCE || c2293t.m9580g() < 0) ? C2295u.m9593b(value, i10) : c2293t.m9580g();
        this.f1217M = Integer.valueOf(iM9593b);
        this.f1218N = System.currentTimeMillis();
        C17762r.f90892k1.m86958a().m86813O3(iM9593b);
        m8339P(new m(null));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m1382P0(List<Integer> list) {
        m8339P(new n(list, null));
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m1383Q0() {
        C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m1384R0(int i10) {
        this.f1212H.setValue(Integer.valueOf(m1394y0(C18912h.m91900l(i10, 0, 100))));
    }

    /* JADX INFO: renamed from: S0 */
    public final void m1385S0(String str) {
        m8339P(new o(str, this, null));
    }

    /* JADX INFO: renamed from: T0 */
    public final void m1386T0(C2299w c2299w) {
        int i10;
        if (c2299w != null) {
            List<C2293t> listM97517F0 = C20771a0.m97517F0(this.f1206B.getValue());
            int iM9592a = C2295u.m9592a(listM97517F0);
            int size = listM97517F0.size();
            for (int i11 = iM9592a; i11 < size; i11++) {
                C2293t c2293t = listM97517F0.get(i11);
                if (c2293t.m9588o() != EnumC2305z.MASSIVE_INSTANCE && (i10 = i11 - iM9592a) < c2299w.m9611d().size()) {
                    listM97517F0.set(i11, c2293t.m9575a((65527 & 1) != 0 ? c2293t.f10291a : null, (65527 & 2) != 0 ? c2293t.f10292b : 0, (65527 & 4) != 0 ? c2293t.f10293c : null, (65527 & 8) != 0 ? c2293t.f10294d : c2299w.m9611d().get(i10), (65527 & 16) != 0 ? c2293t.f10295e : false, (65527 & 32) != 0 ? c2293t.f10296f : false, (65527 & 64) != 0 ? c2293t.f10297g : null, (65527 & 128) != 0 ? c2293t.f10298h : false, (65527 & 256) != 0 ? c2293t.f10299i : null, (65527 & 512) != 0 ? c2293t.f10300j : null, (65527 & 1024) != 0 ? c2293t.f10301k : 0, (65527 & 2048) != 0 ? c2293t.f10302l : null, (65527 & 4096) != 0 ? c2293t.f10303m : 0, (65527 & 8192) != 0 ? c2293t.f10304n : 0, (65527 & 16384) != 0 ? c2293t.f10305o : 0, (65527 & 32768) != 0 ? c2293t.f10306p : null));
                }
            }
            C21275b0 c21275b0 = C21275b0.f103086a;
            int iM99171i = c21275b0.m99171i("device_serial_num", -1);
            if (iM99171i != -1 && !c2299w.m9611d().isEmpty()) {
                c21275b0.m99175p("dial_preview_urls_" + iM99171i, C20771a0.m97542h0(c2299w.m9611d(), SystemInfoUtil.COMMA, null, null, 0, null, null, 62, null));
                C15836a.f84054a.m80962q(m8338O()).mo80953a("缓存表盘预览URL: deviceNum=" + iM99171i + ", urls=" + c2299w.m9611d().size() + "个", new Object[0]);
            }
            this.f1206B.setValue(listM97517F0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0067  */
    /* JADX WARN: Code duplicated, block: B:254:0x056c  */
    /* JADX INFO: renamed from: r0 */
    public final void m1387r0() {
        boolean z10;
        int i10 = 0;
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        List<Object> listM97517F0 = C20771a0.m97517F0(this.f1214J.getValue());
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        boolean z11 = true;
        if (aVar.m99412h(bArrM99168c, 58) != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM97517F0) {
                if ((obj instanceof C2243b0) && ((C2243b0) obj).m9369d() == EnumC2246c0.ELECTRONIC_CARD) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                listM97517F0.add(5, new C2243b0(EnumC2246c0.ELECTRONIC_CARD, R.mipmap.device_electronic_card, R.string.device_card, R.mipmap.device_electronic_card_bg));
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (C21328y0.f103277a.m99412h(bArrM99168c, 41) != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listM97517F0) {
                if ((obj2 instanceof C2243b0) && ((C2243b0) obj2).m9369d() == EnumC2246c0.NAVIGATION) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                listM97517F0.add(5, new C2243b0(EnumC2246c0.NAVIGATION, R.mipmap.device_navigation, R.string.device_navigation, R.mipmap.device_navigation_bg));
                z10 = true;
            }
        }
        if (C21328y0.f103277a.m99412h(bArrM99168c, 66) != 0) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listM97517F0) {
                if ((obj3 instanceof C2243b0) && ((C2243b0) obj3).m9369d() == EnumC2246c0.ALTITUDE) {
                    arrayList3.add(obj3);
                }
            }
            if (arrayList3.isEmpty()) {
                listM97517F0.add(6, new C2243b0(EnumC2246c0.ALTITUDE, R.mipmap.device_altitude_card, R.string.device_altitude, R.mipmap.device_altitude_card_bg));
                z10 = true;
            }
        }
        if (C21328y0.f103277a.m99412h(bArrM99168c, 35) != 0) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : listM97517F0) {
                if ((obj4 instanceof C2243b0) && ((C2243b0) obj4).m9369d() == EnumC2246c0.ALBUM) {
                    arrayList4.add(obj4);
                }
            }
            if (arrayList4.isEmpty()) {
                listM97517F0.add(6, new C2243b0(EnumC2246c0.ALBUM, R.mipmap.device_album, R.string.qr_album, R.mipmap.device_album_bg));
                z10 = true;
            }
        }
        AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
        if (aIFunctionReturn != null) {
            if (aIFunctionReturn.isSupportInterpretation()) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : listM97517F0) {
                    if ((obj5 instanceof C2243b0) && ((C2243b0) obj5).m9369d() == EnumC2246c0.INTERPRETATION) {
                        arrayList5.add(obj5);
                    }
                }
                if (arrayList5.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.INTERPRETATION, R.mipmap.device_interpretation_card, R.string.interpretation_title, R.mipmap.device_interpretaion_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportAIRecord()) {
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : listM97517F0) {
                    if ((obj6 instanceof C2243b0) && ((C2243b0) obj6).m9369d() == EnumC2246c0.AI_RECORD) {
                        arrayList6.add(obj6);
                    }
                }
                if (arrayList6.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.AI_RECORD, R.mipmap.device_ai_metting, R.string.record_list_title, R.mipmap.device_doubao_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportAIChat()) {
                ArrayList arrayList7 = new ArrayList();
                for (Object obj7 : listM97517F0) {
                    if ((obj7 instanceof C2243b0) && ((C2243b0) obj7).m9369d() == EnumC2246c0.AI_CHAT) {
                        arrayList7.add(obj7);
                    }
                }
                if (arrayList7.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.AI_CHAT, R.mipmap.device_ai_chat_card, R.string.ai_chat_title, R.mipmap.device_sync_contacts_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportChatgpt()) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj8 : listM97517F0) {
                    if ((obj8 instanceof C2243b0) && ((C2243b0) obj8).m9369d() == EnumC2246c0.CHATGPT) {
                        arrayList8.add(obj8);
                    }
                }
                if (arrayList8.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.CHATGPT, R.mipmap.device_chat_gpt_card, R.string.ai_chatgpt_title, R.mipmap.device_chat_gpt_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportDeepSeek()) {
                ArrayList arrayList9 = new ArrayList();
                for (Object obj9 : listM97517F0) {
                    if ((obj9 instanceof C2243b0) && ((C2243b0) obj9).m9369d() == EnumC2246c0.DEEPSEEK) {
                        arrayList9.add(obj9);
                    }
                }
                if (arrayList9.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.DEEPSEEK, R.mipmap.device_deepseek_card, R.string.ai_deepseek_title, R.mipmap.device_deepseek_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportDoubao()) {
                ArrayList arrayList10 = new ArrayList();
                for (Object obj10 : listM97517F0) {
                    if ((obj10 instanceof C2243b0) && ((C2243b0) obj10).m9369d() == EnumC2246c0.DOUBAO) {
                        arrayList10.add(obj10);
                    }
                }
                if (arrayList10.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.DOUBAO, R.mipmap.device_doubao_card, R.string.ai_doubao_title, R.mipmap.device_doubao_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportSchedule()) {
                ArrayList arrayList11 = new ArrayList();
                for (Object obj11 : listM97517F0) {
                    if ((obj11 instanceof C2243b0) && ((C2243b0) obj11).m9369d() == EnumC2246c0.SCHEDULE) {
                        arrayList11.add(obj11);
                    }
                }
                if (arrayList11.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.SCHEDULE, R.mipmap.device_schedule_reminder, R.string.schedule_reminder, R.mipmap.device_doubao_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportQwen()) {
                ArrayList arrayList12 = new ArrayList();
                for (Object obj12 : listM97517F0) {
                    if ((obj12 instanceof C2243b0) && ((C2243b0) obj12).m9369d() == EnumC2246c0.QWEN) {
                        arrayList12.add(obj12);
                    }
                }
                if (arrayList12.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.QWEN, R.mipmap.device_qwen, R.string.device_qwen_title, R.mipmap.device_qwen_bg));
                    z10 = true;
                }
            }
            if (aIFunctionReturn.isSupportNewAIRecord()) {
                ArrayList arrayList13 = new ArrayList();
                for (Object obj13 : listM97517F0) {
                    if ((obj13 instanceof C2243b0) && ((C2243b0) obj13).m9369d() == EnumC2246c0.NEW_AI_RECORD) {
                        arrayList13.add(obj13);
                    }
                }
                if (arrayList13.isEmpty()) {
                    listM97517F0.add(6, new C2243b0(EnumC2246c0.NEW_AI_RECORD, R.mipmap.device_record_card, R.string.record_list_title, R.mipmap.device_find_device_bg));
                    z10 = true;
                }
            }
        }
        if (C21275b0.f103086a.m99167a("kv_ai_qa_support", false)) {
            ArrayList arrayList14 = new ArrayList();
            for (Object obj14 : listM97517F0) {
                if ((obj14 instanceof C2243b0) && ((C2243b0) obj14).m9369d() == EnumC2246c0.AI_QA) {
                    arrayList14.add(obj14);
                }
            }
            if (arrayList14.isEmpty()) {
                listM97517F0.add(6, new C2243b0(EnumC2246c0.AI_QA, R.mipmap.device_qa, R.string.ai_qa_title, R.mipmap.device_qa_bg));
                z10 = true;
            }
        }
        if (C21275b0.f103086a.m99167a("kv_spoken_language_support", false)) {
            ArrayList arrayList15 = new ArrayList();
            for (Object obj15 : listM97517F0) {
                if ((obj15 instanceof C2243b0) && ((C2243b0) obj15).m9369d() == EnumC2246c0.SPOKEN_LANGUAGE) {
                    arrayList15.add(obj15);
                }
            }
            if (arrayList15.isEmpty()) {
                listM97517F0.add(6, new C2243b0(EnumC2246c0.SPOKEN_LANGUAGE, R.mipmap.device_spoken_language, R.string.spoken_language_title, R.mipmap.device_spoken_language_bg));
                z10 = true;
            }
        }
        C20808w.m97746G(listM97517F0, new InterfaceC16567l() { // from class: an.d0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj16) {
                return Boolean.valueOf(C0376h0.m1344S(obj16));
            }
        });
        int i11 = -1;
        if (C21275b0.f103086a.m99171i("device_serial_num", -1) != 1367) {
            listM97517F0.add(6, new C2243b0(EnumC2246c0.SYC_CONTACT, R.mipmap.device_sync_contacts, R.string.device_sync_contacts, R.mipmap.device_sync_contacts_bg));
            z10 = true;
        }
        if (C21295i.f103124a.m99217c() && C14946d0.m77396D()) {
            ArrayList arrayList16 = new ArrayList();
            for (Object obj16 : listM97517F0) {
                if ((obj16 instanceof C2243b0) && ((C2243b0) obj16).m9369d() == EnumC2246c0.WECHAT_REMIND) {
                    arrayList16.add(obj16);
                }
            }
            if (arrayList16.isEmpty()) {
                Iterator<Object> it = listM97517F0.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i12 = -1;
                        break;
                    }
                    Object next = it.next();
                    if ((next instanceof C2243b0) && ((C2243b0) next).m9369d() == EnumC2246c0.MORE_SETTING) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    listM97517F0.add(i12, new C2243b0(EnumC2246c0.WECHAT_REMIND, R.mipmap.notify_wechat_icon, R.string.wechat_remind_title, R.mipmap.device_more_settings_bg));
                    z10 = true;
                }
            }
        }
        if (C21295i.f103124a.m99218d() && C14946d0.m77397E()) {
            ArrayList arrayList17 = new ArrayList();
            for (Object obj17 : listM97517F0) {
                if ((obj17 instanceof C2243b0) && ((C2243b0) obj17).m9369d() == EnumC2246c0.WHATSAPP_REMIND) {
                    arrayList17.add(obj17);
                }
            }
            if (arrayList17.isEmpty()) {
                for (Object obj18 : listM97517F0) {
                    if ((obj18 instanceof C2243b0) && ((C2243b0) obj18).m9369d() == EnumC2246c0.MORE_SETTING) {
                        i11 = i10;
                        break;
                    }
                    i10++;
                }
                if (i11 >= 0) {
                    listM97517F0.add(i11, new C2243b0(EnumC2246c0.WHATSAPP_REMIND, R.mipmap.device_whatsapp_card, R.string.whatsapp_remind_title, R.mipmap.device_whatsapp_bg));
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
        } else {
            z11 = z10;
        }
        if (z11) {
            this.f1214J.setValue(listM97517F0);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m1388s0() {
        List<Object> listM97517F0 = C20771a0.m97517F0(this.f1214J.getValue());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM97517F0) {
            if (obj instanceof C0423t.a) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            listM97517F0.add(new C0423t.a());
            this.f1214J.setValue(listM97517F0);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final Object m1389t0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        String strM99166o = C21275b0.m99166o(C21275b0.f103086a, "device_mac", null, 2, null);
        if (strM99166o == null) {
            strM99166o = "";
        }
        if (strM99166o.length() == 0 || C15526s.m79938b(strM99166o, this.f1220P)) {
            return C20221e0.f100007a;
        }
        Object objM1379K0 = m1379K0(strM99166o, interfaceC2014e);
        return objM1379K0 == C2524c.m10689f() ? objM1379K0 : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m1390u0() {
        C1054s0.m5352b(this, null, new j(null), 1, null).m83781e(new InterfaceC16571p() { // from class: an.g0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0376h0.m1345T(this.f1199a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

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
    /* JADX INFO: renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1391v0(String str, String str2, List<Integer> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        k kVar;
        C0376h0 c0376h0;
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
        if (interfaceC2014e instanceof k) {
            kVar = (k) interfaceC2014e;
            int i10 = kVar.f1302t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f1302t = i10 - Integer.MIN_VALUE;
                c0376h0 = this;
            } else {
                c0376h0 = this;
                kVar = c0376h0.new k(interfaceC2014e);
            }
        } else {
            c0376h0 = this;
            kVar = c0376h0.new k(interfaceC2014e);
        }
        Object objM92533d = kVar.f1300r;
        Object objM10689f = C2524c.m10689f();
        int i11 = kVar.f1302t;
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
                            C19098b c19098bM1370B0 = c0376h0.m1370B0();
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
                                        C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80955c(e, "拉取普通海量表盘详情失败", new Object[0]);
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
                                            strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                                                @Override // no.InterfaceC16567l
                                                public final Object invoke(Object obj3) {
                                                    return C0376h0.m1349X(((Integer) obj3).intValue());
                                                }
                                            }, 30, null);
                                            C19098b c19098bM1370B1 = c0376h0.m1370B0();
                                            language.getClass();
                                            kVar.f1290h = str4;
                                            kVar.f1291i = C13441l.m71974a(str3);
                                            kVar.f1292j = C13441l.m71974a(list2);
                                            kVar.f1293k = C13441l.m71974a(language);
                                            kVar.f1294l = interfaceC16204w1;
                                            kVar.f1295m = C13441l.m71974a(list3);
                                            kVar.f1296n = C13441l.m71974a(arrayList2);
                                            kVar.f1297o = C13441l.m71974a(strM97542h0);
                                            kVar.f1302t = 3;
                                            objM92533d = c19098bM1370B1.m92534e(str4, strM97542h0, language, kVar);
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
                                                    kVar.f1290h = C13441l.m71974a(str12);
                                                    kVar.f1291i = C13441l.m71974a(str13);
                                                    kVar.f1292j = C13441l.m71974a(list6);
                                                    kVar.f1293k = C13441l.m71974a(str11);
                                                    kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                                                    kVar.f1295m = C13441l.m71974a(list3);
                                                    kVar.f1296n = C13441l.m71974a(list7);
                                                    kVar.f1297o = C13441l.m71974a(strM97542h0);
                                                    kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                                                    kVar.f1299q = C13441l.m71974a(arrayList3);
                                                    kVar.f1302t = 4;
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
                                    kVar.f1290h = str5;
                                    kVar.f1291i = C13441l.m71974a(str6);
                                    kVar.f1292j = list;
                                    kVar.f1293k = language;
                                    kVar.f1294l = interfaceC16204w1Mo66941o;
                                    kVar.f1295m = C13441l.m71974a(arrayList4);
                                    kVar.f1302t = 1;
                                    objM92533d = c19098bM1370B0.m92533d(arrayList5, language, kVar);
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
                                                C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80959n("普通表盘详情为空壳,dialNum 可能不匹配: dialId=" + c12365b2.m67106e(), new Object[0]);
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
                                                strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                                                    @Override // no.InterfaceC16567l
                                                    public final Object invoke(Object obj3) {
                                                        return C0376h0.m1349X(((Integer) obj3).intValue());
                                                    }
                                                }, 30, null);
                                                C19098b c19098bM1370B2 = c0376h0.m1370B0();
                                                language.getClass();
                                                kVar.f1290h = str4;
                                                kVar.f1291i = C13441l.m71974a(str3);
                                                kVar.f1292j = C13441l.m71974a(list2);
                                                kVar.f1293k = C13441l.m71974a(language);
                                                kVar.f1294l = interfaceC16204w1;
                                                kVar.f1295m = C13441l.m71974a(list3);
                                                kVar.f1296n = C13441l.m71974a(arrayList2);
                                                kVar.f1297o = C13441l.m71974a(strM97542h0);
                                                kVar.f1302t = 3;
                                                objM92533d = c19098bM1370B2.m92534e(str4, strM97542h0, language, kVar);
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
                                                        kVar.f1290h = C13441l.m71974a(str12);
                                                        kVar.f1291i = C13441l.m71974a(str13);
                                                        kVar.f1292j = C13441l.m71974a(list6);
                                                        kVar.f1293k = C13441l.m71974a(str11);
                                                        kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                                                        kVar.f1295m = C13441l.m71974a(list3);
                                                        kVar.f1296n = C13441l.m71974a(list7);
                                                        kVar.f1297o = C13441l.m71974a(strM97542h0);
                                                        kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                                                        kVar.f1299q = C13441l.m71974a(arrayList3);
                                                        kVar.f1302t = 4;
                                                    }
                                                }
                                            }
                                            return C20221e0.f100007a;
                                        }
                                        kVar.f1290h = str4;
                                        kVar.f1291i = C13441l.m71974a(str3);
                                        kVar.f1292j = list2;
                                        kVar.f1293k = str7;
                                        kVar.f1294l = interfaceC16204w2;
                                        kVar.f1295m = C13441l.m71974a(list4);
                                        kVar.f1296n = C13441l.m71974a(detailedDialResponse);
                                        kVar.f1297o = C13441l.m71974a(arrayList);
                                        kVar.f1302t = 2;
                                        if (interfaceC16204w2.mo81724a(arrayList, kVar) != objM10689f) {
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
                                                strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                                                    @Override // no.InterfaceC16567l
                                                    public final Object invoke(Object obj3) {
                                                        return C0376h0.m1349X(((Integer) obj3).intValue());
                                                    }
                                                }, 30, null);
                                                C19098b c19098bM1370B3 = c0376h0.m1370B0();
                                                language.getClass();
                                                kVar.f1290h = str4;
                                                kVar.f1291i = C13441l.m71974a(str3);
                                                kVar.f1292j = C13441l.m71974a(list2);
                                                kVar.f1293k = C13441l.m71974a(language);
                                                kVar.f1294l = interfaceC16204w1;
                                                kVar.f1295m = C13441l.m71974a(list3);
                                                kVar.f1296n = C13441l.m71974a(arrayList2);
                                                kVar.f1297o = C13441l.m71974a(strM97542h0);
                                                kVar.f1302t = 3;
                                                objM92533d = c19098bM1370B3.m92534e(str4, strM97542h0, language, kVar);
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
                                                        kVar.f1290h = C13441l.m71974a(str12);
                                                        kVar.f1291i = C13441l.m71974a(str13);
                                                        kVar.f1292j = C13441l.m71974a(list6);
                                                        kVar.f1293k = C13441l.m71974a(str11);
                                                        kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                                                        kVar.f1295m = C13441l.m71974a(list3);
                                                        kVar.f1296n = C13441l.m71974a(list7);
                                                        kVar.f1297o = C13441l.m71974a(strM97542h0);
                                                        kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                                                        kVar.f1299q = C13441l.m71974a(arrayList3);
                                                        kVar.f1302t = 4;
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
                    C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80959n("dialNum 未就绪(0x1C MoreDial 未到),跳过普通表盘详情拉取: ids=" + arrayList4, new Object[0]);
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
                    strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj3) {
                            return C0376h0.m1349X(((Integer) obj3).intValue());
                        }
                    }, 30, null);
                    C19098b c19098bM1370B4 = c0376h0.m1370B0();
                    language.getClass();
                    kVar.f1290h = str4;
                    kVar.f1291i = C13441l.m71974a(str3);
                    kVar.f1292j = C13441l.m71974a(list2);
                    kVar.f1293k = C13441l.m71974a(language);
                    kVar.f1294l = interfaceC16204w1;
                    kVar.f1295m = C13441l.m71974a(list3);
                    kVar.f1296n = C13441l.m71974a(arrayList2);
                    kVar.f1297o = C13441l.m71974a(strM97542h0);
                    kVar.f1302t = 3;
                    objM92533d = c19098bM1370B4.m92534e(str4, strM97542h0, language, kVar);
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
                            kVar.f1290h = C13441l.m71974a(str12);
                            kVar.f1291i = C13441l.m71974a(str13);
                            kVar.f1292j = C13441l.m71974a(list6);
                            kVar.f1293k = C13441l.m71974a(str11);
                            kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                            kVar.f1295m = C13441l.m71974a(list3);
                            kVar.f1296n = C13441l.m71974a(list7);
                            kVar.f1297o = C13441l.m71974a(strM97542h0);
                            kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                            kVar.f1299q = C13441l.m71974a(arrayList3);
                            kVar.f1302t = 4;
                        }
                    }
                    return objM10689f;
                }
                return C20221e0.f100007a;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    list4 = (List) kVar.f1295m;
                    interfaceC16204w2 = (InterfaceC16204w1) kVar.f1294l;
                    str7 = (String) kVar.f1293k;
                    list5 = (List) kVar.f1292j;
                    str9 = (String) kVar.f1291i;
                    str10 = (String) kVar.f1290h;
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
                        C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80955c(e, "拉取普通海量表盘详情失败", new Object[0]);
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
                        strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                            @Override // no.InterfaceC16567l
                            public final Object invoke(Object obj3) {
                                return C0376h0.m1349X(((Integer) obj3).intValue());
                            }
                        }, 30, null);
                        C19098b c19098bM1370B5 = c0376h0.m1370B0();
                        language.getClass();
                        kVar.f1290h = str4;
                        kVar.f1291i = C13441l.m71974a(str3);
                        kVar.f1292j = C13441l.m71974a(list2);
                        kVar.f1293k = C13441l.m71974a(language);
                        kVar.f1294l = interfaceC16204w1;
                        kVar.f1295m = C13441l.m71974a(list3);
                        kVar.f1296n = C13441l.m71974a(arrayList2);
                        kVar.f1297o = C13441l.m71974a(strM97542h0);
                        kVar.f1302t = 3;
                        objM92533d = c19098bM1370B5.m92534e(str4, strM97542h0, language, kVar);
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
                                kVar.f1290h = C13441l.m71974a(str12);
                                kVar.f1291i = C13441l.m71974a(str13);
                                kVar.f1292j = C13441l.m71974a(list6);
                                kVar.f1293k = C13441l.m71974a(str11);
                                kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                                kVar.f1295m = C13441l.m71974a(list3);
                                kVar.f1296n = C13441l.m71974a(list7);
                                kVar.f1297o = C13441l.m71974a(strM97542h0);
                                kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                                kVar.f1299q = C13441l.m71974a(arrayList3);
                                kVar.f1302t = 4;
                            }
                        }
                        return objM10689f;
                    }
                } else if (i11 == 3) {
                    strM97542h0 = (String) kVar.f1297o;
                    list7 = (List) kVar.f1296n;
                    list3 = (List) kVar.f1295m;
                    interfaceC16204w1 = (InterfaceC16204w1) kVar.f1294l;
                    str11 = (String) kVar.f1293k;
                    list6 = (List) kVar.f1292j;
                    str13 = (String) kVar.f1291i;
                    String str19 = (String) kVar.f1290h;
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
                        kVar.f1290h = C13441l.m71974a(str12);
                        kVar.f1291i = C13441l.m71974a(str13);
                        kVar.f1292j = C13441l.m71974a(list6);
                        kVar.f1293k = C13441l.m71974a(str11);
                        kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                        kVar.f1295m = C13441l.m71974a(list3);
                        kVar.f1296n = C13441l.m71974a(list7);
                        kVar.f1297o = C13441l.m71974a(strM97542h0);
                        kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                        kVar.f1299q = C13441l.m71974a(arrayList3);
                        kVar.f1302t = 4;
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
            list4 = (List) kVar.f1295m;
            interfaceC16204w2 = (InterfaceC16204w1) kVar.f1294l;
            String str20 = (String) kVar.f1293k;
            list2 = (List) kVar.f1292j;
            str3 = (String) kVar.f1291i;
            str4 = (String) kVar.f1290h;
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
                            C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80959n("普通表盘详情为空壳,dialNum 可能不匹配: dialId=" + c12365b2.m67106e(), new Object[0]);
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
                            strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                                @Override // no.InterfaceC16567l
                                public final Object invoke(Object obj3) {
                                    return C0376h0.m1349X(((Integer) obj3).intValue());
                                }
                            }, 30, null);
                            C19098b c19098bM1370B6 = c0376h0.m1370B0();
                            language.getClass();
                            kVar.f1290h = str4;
                            kVar.f1291i = C13441l.m71974a(str3);
                            kVar.f1292j = C13441l.m71974a(list2);
                            kVar.f1293k = C13441l.m71974a(language);
                            kVar.f1294l = interfaceC16204w1;
                            kVar.f1295m = C13441l.m71974a(list3);
                            kVar.f1296n = C13441l.m71974a(arrayList2);
                            kVar.f1297o = C13441l.m71974a(strM97542h0);
                            kVar.f1302t = 3;
                            objM92533d = c19098bM1370B6.m92534e(str4, strM97542h0, language, kVar);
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
                                    kVar.f1290h = C13441l.m71974a(str12);
                                    kVar.f1291i = C13441l.m71974a(str13);
                                    kVar.f1292j = C13441l.m71974a(list6);
                                    kVar.f1293k = C13441l.m71974a(str11);
                                    kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                                    kVar.f1295m = C13441l.m71974a(list3);
                                    kVar.f1296n = C13441l.m71974a(list7);
                                    kVar.f1297o = C13441l.m71974a(strM97542h0);
                                    kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                                    kVar.f1299q = C13441l.m71974a(arrayList3);
                                    kVar.f1302t = 4;
                                }
                            }
                        }
                        return C20221e0.f100007a;
                    }
                    kVar.f1290h = str4;
                    kVar.f1291i = C13441l.m71974a(str3);
                    kVar.f1292j = list2;
                    kVar.f1293k = str7;
                    kVar.f1294l = interfaceC16204w2;
                    kVar.f1295m = C13441l.m71974a(list4);
                    kVar.f1296n = C13441l.m71974a(detailedDialResponse);
                    kVar.f1297o = C13441l.m71974a(arrayList);
                    kVar.f1302t = 2;
                    if (interfaceC16204w2.mo81724a(arrayList, kVar) != objM10689f) {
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
                            strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                                @Override // no.InterfaceC16567l
                                public final Object invoke(Object obj3) {
                                    return C0376h0.m1349X(((Integer) obj3).intValue());
                                }
                            }, 30, null);
                            C19098b c19098bM1370B7 = c0376h0.m1370B0();
                            language.getClass();
                            kVar.f1290h = str4;
                            kVar.f1291i = C13441l.m71974a(str3);
                            kVar.f1292j = C13441l.m71974a(list2);
                            kVar.f1293k = C13441l.m71974a(language);
                            kVar.f1294l = interfaceC16204w1;
                            kVar.f1295m = C13441l.m71974a(list3);
                            kVar.f1296n = C13441l.m71974a(arrayList2);
                            kVar.f1297o = C13441l.m71974a(strM97542h0);
                            kVar.f1302t = 3;
                            objM92533d = c19098bM1370B7.m92534e(str4, strM97542h0, language, kVar);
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
                                    kVar.f1290h = C13441l.m71974a(str12);
                                    kVar.f1291i = C13441l.m71974a(str13);
                                    kVar.f1292j = C13441l.m71974a(list6);
                                    kVar.f1293k = C13441l.m71974a(str11);
                                    kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                                    kVar.f1295m = C13441l.m71974a(list3);
                                    kVar.f1296n = C13441l.m71974a(list7);
                                    kVar.f1297o = C13441l.m71974a(strM97542h0);
                                    kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                                    kVar.f1299q = C13441l.m71974a(arrayList3);
                                    kVar.f1302t = 4;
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
            C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80955c(e, "拉取普通海量表盘详情失败", new Object[0]);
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
                strM97542h0 = C20771a0.m97542h0(arrayList2, SystemInfoUtil.COMMA, null, null, 0, null, new InterfaceC16567l() { // from class: an.f0
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj3) {
                        return C0376h0.m1349X(((Integer) obj3).intValue());
                    }
                }, 30, null);
                C19098b c19098bM1370B8 = c0376h0.m1370B0();
                language.getClass();
                kVar.f1290h = str4;
                kVar.f1291i = C13441l.m71974a(str3);
                kVar.f1292j = C13441l.m71974a(list2);
                kVar.f1293k = C13441l.m71974a(language);
                kVar.f1294l = interfaceC16204w1;
                kVar.f1295m = C13441l.m71974a(list3);
                kVar.f1296n = C13441l.m71974a(arrayList2);
                kVar.f1297o = C13441l.m71974a(strM97542h0);
                kVar.f1302t = 3;
                objM92533d = c19098bM1370B8.m92534e(str4, strM97542h0, language, kVar);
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
                        kVar.f1290h = C13441l.m71974a(str12);
                        kVar.f1291i = C13441l.m71974a(str13);
                        kVar.f1292j = C13441l.m71974a(list6);
                        kVar.f1293k = C13441l.m71974a(str11);
                        kVar.f1294l = C13441l.m71974a(interfaceC16204w1);
                        kVar.f1295m = C13441l.m71974a(list3);
                        kVar.f1296n = C13441l.m71974a(list7);
                        kVar.f1297o = C13441l.m71974a(strM97542h0);
                        kVar.f1298p = C13441l.m71974a(detailedDialResponse2);
                        kVar.f1299q = C13441l.m71974a(arrayList3);
                        kVar.f1302t = 4;
                    }
                }
                return objM10689f;
            }
            return C20221e0.f100007a;
        } catch (Exception e19) {
            C15836a.f84054a.m80962q(c0376h0.m8338O()).mo80955c(e19, "拉取VIP海量表盘详情失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m1392w0() {
        C17762r.f90892k1.m86958a().m86942w1();
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<Integer> m1393x0() {
        return this.f1213I;
    }

    /* JADX INFO: renamed from: y0 */
    public final int m1394y0(int i10) {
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

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC2041k0<Integer> m1395z0() {
        return this.f1226x;
    }
}

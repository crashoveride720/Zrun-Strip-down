package p585ql;

import bo.InterfaceC2014e;
import co.C2524c;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14800v;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p766yo.C20852i;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: ql.q0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17761q0 {

    /* JADX INFO: renamed from: d */
    public static final a f90858d = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f90859a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20820b2 f90860b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20820b2 f90861c;

    /* JADX INFO: renamed from: ql.q0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaCheckTrigger$startObserving$1", m71961f = "OtaCheckTrigger.kt", m71962l = {37}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90862h;

        /* JADX INFO: renamed from: ql.q0$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaCheckTrigger$startObserving$1$1", m71961f = "OtaCheckTrigger.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16572q<Integer, Integer, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Integer>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f90864h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ int f90865i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ int f90866j;

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(3, interfaceC2014e);
            }

            @Override // no.InterfaceC16572q
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Integer num2, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Integer>> interfaceC2014e) {
                return m86664j(num.intValue(), num2.intValue(), interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                int i10 = this.f90865i;
                int i11 = this.f90866j;
                C2524c.m10689f();
                if (this.f90864h == 0) {
                    C20234p.m95621b(obj);
                    return C20238t.m95628a(C13431b.m71958e(i10), C13431b.m71958e(i11));
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }

            /* JADX INFO: renamed from: j */
            public final Object m86664j(int i10, int i11, InterfaceC2014e<? super C20232n<Integer, Integer>> interfaceC2014e) {
                a aVar = new a(interfaceC2014e);
                aVar.f90865i = i10;
                aVar.f90866j = i11;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: ql.q0$b$b, reason: collision with other inner class name */
        public static final class C21762b<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17761q0 f90867a;

            public C21762b(C17761q0 c17761q0) {
                this.f90867a = c17761q0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C20232n<Integer, Integer> c20232n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                int iIntValue = c20232n.m95606a().intValue();
                int iIntValue2 = c20232n.m95607b().intValue();
                boolean zM86662e = this.f90867a.m86662e();
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q("OtaCheckTrigger").mo80953a("OTA 检测条件检查: connState=" + iIntValue + ", bondState=" + iIntValue2 + ", supportsClassic=" + zM86662e, new Object[0]);
                if (zM86662e && iIntValue2 == 12) {
                    aVar.m80962q("OtaCheckTrigger").mo80956h("支持经典蓝牙，配对成功, 触发 OTA 检测", new Object[0]);
                    this.f90867a.m86663f();
                } else if (!zM86662e && iIntValue == C17762r.f90892k1.m86960c()) {
                    aVar.m80962q("OtaCheckTrigger").mo80956h("不支持经典蓝牙, BLE 绑定成功, 触发 OTA 检测", new Object[0]);
                    this.f90867a.m86663f();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: ql.q0$b$c */
        public static final class c implements InterfaceC2026d<C20232n<? extends Integer, ? extends Integer>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f90868a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C17761q0 f90869b;

            /* JADX INFO: renamed from: ql.q0$b$c$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f90870a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C17761q0 f90871b;

                /* JADX INFO: renamed from: ql.q0$b$c$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaCheckTrigger$startObserving$1$invokeSuspend$$inlined$filter$1$2", m71961f = "OtaCheckTrigger.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21763a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f90872h;

                    /* JADX INFO: renamed from: i */
                    public int f90873i;

                    /* JADX INFO: renamed from: j */
                    public Object f90874j;

                    /* JADX INFO: renamed from: k */
                    public Object f90875k;

                    /* JADX INFO: renamed from: m */
                    public Object f90877m;

                    /* JADX INFO: renamed from: n */
                    public Object f90878n;

                    /* JADX INFO: renamed from: o */
                    public int f90879o;

                    public C21763a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f90872h = obj;
                        this.f90873i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e, C17761q0 c17761q0) {
                    this.f90870a = interfaceC2028e;
                    this.f90871b = c17761q0;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21763a c21763a;
                    if (interfaceC2014e instanceof C21763a) {
                        c21763a = (C21763a) interfaceC2014e;
                        int i10 = c21763a.f90873i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21763a.f90873i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21763a = new C21763a(interfaceC2014e);
                        }
                    } else {
                        c21763a = new C21763a(interfaceC2014e);
                    }
                    Object obj2 = c21763a.f90872h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21763a.f90873i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f90870a;
                        C20232n c20232n = (C20232n) obj;
                        int iIntValue = ((Number) c20232n.m95606a()).intValue();
                        int iIntValue2 = ((Number) c20232n.m95607b()).intValue();
                        if (iIntValue == C17762r.f90892k1.m86960c() && (iIntValue2 == 12 || !this.f90871b.m86662e())) {
                            c21763a.f90874j = C13441l.m71974a(obj);
                            c21763a.f90875k = C13441l.m71974a(c21763a);
                            c21763a.f90877m = C13441l.m71974a(obj);
                            c21763a.f90878n = C13441l.m71974a(interfaceC2028e);
                            c21763a.f90879o = 0;
                            c21763a.f90873i = 1;
                            if (interfaceC2028e.emit(obj, c21763a) == objM10689f) {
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

            public c(InterfaceC2026d interfaceC2026d, C17761q0 c17761q0) {
                this.f90868a = interfaceC2026d;
                this.f90869b = c17761q0;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super C20232n<? extends Integer, ? extends Integer>> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f90868a.mo1397a(new a(interfaceC2028e, this.f90869b), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17761q0.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90862h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17762r.a aVar = C17762r.f90892k1;
                c cVar = new c(C2030f.m8717w(aVar.m86958a().m86799K1(), aVar.m86958a().m86783F1(), new a(null)), C17761q0.this);
                C21762b c21762b = new C21762b(C17761q0.this);
                this.f90862h = 1;
                if (cVar.mo1397a(c21762b, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.q0$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaCheckTrigger$triggerOtaCheckAfterBattery$1", m71961f = "OtaCheckTrigger.kt", m71962l = {63}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90880h;

        /* JADX INFO: renamed from: ql.q0$c$a */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f90881a;

            static {
                int[] iArr = new int[EnumC17747k0.values().length];
                try {
                    iArr[EnumC17747k0.NORMAL_CHECK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC17747k0.SKIP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f90881a = iArr;
            }
        }

        /* JADX INFO: renamed from: ql.q0$c$b */
        public static final class b implements InterfaceC2026d<Integer> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f90882a;

            /* JADX INFO: renamed from: ql.q0$c$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f90883a;

                /* JADX INFO: renamed from: ql.q0$c$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OtaCheckTrigger$triggerOtaCheckAfterBattery$1$invokeSuspend$$inlined$filter$1$2", m71961f = "OtaCheckTrigger.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21764a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f90884h;

                    /* JADX INFO: renamed from: i */
                    public int f90885i;

                    /* JADX INFO: renamed from: j */
                    public Object f90886j;

                    /* JADX INFO: renamed from: k */
                    public Object f90887k;

                    /* JADX INFO: renamed from: m */
                    public Object f90889m;

                    /* JADX INFO: renamed from: n */
                    public Object f90890n;

                    /* JADX INFO: renamed from: o */
                    public int f90891o;

                    public C21764a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f90884h = obj;
                        this.f90885i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f90883a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21764a c21764a;
                    if (interfaceC2014e instanceof C21764a) {
                        c21764a = (C21764a) interfaceC2014e;
                        int i10 = c21764a.f90885i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21764a.f90885i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21764a = new C21764a(interfaceC2014e);
                        }
                    } else {
                        c21764a = new C21764a(interfaceC2014e);
                    }
                    Object obj2 = c21764a.f90884h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21764a.f90885i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f90883a;
                        if (((Number) obj).intValue() > 0) {
                            c21764a.f90886j = C13441l.m71974a(obj);
                            c21764a.f90887k = C13441l.m71974a(c21764a);
                            c21764a.f90889m = C13441l.m71974a(obj);
                            c21764a.f90890n = C13441l.m71974a(interfaceC2028e);
                            c21764a.f90891o = 0;
                            c21764a.f90885i = 1;
                            if (interfaceC2028e.emit(obj, c21764a) == objM10689f) {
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
                this.f90882a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Integer> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f90882a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90880h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86775D1());
                this.f90880h = 1;
                obj = C2030f.m8713s(bVar, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            C17755n0 c17755n0 = C17755n0.f90816a;
            boolean zM86631p = c17755n0.m86631p();
            boolean z10 = c17755n0.m86630o() && !zM86631p;
            C17750l0 c17750l0 = C17750l0.f90799a;
            EnumC17747k0 enumC17747k0M86609a = c17750l0.m86609a(C13431b.m71958e(iIntValue), z10);
            if (enumC17747k0M86609a == EnumC17747k0.SKIP && c17750l0.m86610b(C13431b.m71958e(iIntValue))) {
                PopTip.show(C14800v.m76699b(R.string.upgrade_battery_low)).iconWarning();
            }
            C15836a.f84054a.m80962q("OtaCheckTrigger").mo80953a("OTA 检测决策: " + enumC17747k0M86609a + ", 电量: " + iIntValue + ", 待弹窗: " + zM86631p, new Object[0]);
            int i11 = a.f90881a[enumC17747k0M86609a.ordinal()];
            if (i11 == 1) {
                C17755n0.m86621g(c17755n0, zM86631p, null, 2, null);
            } else if (i11 != 2) {
                C16666h.m83504a();
                return null;
            }
            return C20221e0.f100007a;
        }
    }

    public C17761q0(InterfaceC20877n0 interfaceC20877n0) {
        interfaceC20877n0.getClass();
        this.f90859a = interfaceC20877n0;
    }

    /* JADX INFO: renamed from: c */
    public final void m86660c() {
        InterfaceC20820b2 interfaceC20820b2 = this.f90860b;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f90861c;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        this.f90860b = null;
        this.f90861c = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m86661d() {
        this.f90860b = C20852i.m97865d(this.f90859a, null, null, new b(null), 3, null);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m86662e() {
        return C17762r.f90892k1.m86958a().m86921q4();
    }

    /* JADX INFO: renamed from: f */
    public final void m86663f() {
        InterfaceC20820b2 interfaceC20820b2 = this.f90861c;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f90861c = C20852i.m97865d(this.f90859a, null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: ql.q0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

package com.zijun.zrun.p266ui.sport;

import android.content.Context;
import android.location.Location;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.p266ui.sport.C12841a;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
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
import p610rk.C18163l;
import p610rk.InterfaceC18154c;
import p610rk.InterfaceC18162k;
import p614rp.C18248r0;
import p737xl.C20206a;
import p737xl.C20207b;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import pl.C17472a;
import to.C18912h;

/* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12841a {

    /* JADX INFO: renamed from: A */
    public static boolean f72385A;

    /* JADX INFO: renamed from: B */
    public static C20207b f72386B;

    /* JADX INFO: renamed from: C */
    public static float f72387C;

    /* JADX INFO: renamed from: D */
    public static int f72388D;

    /* JADX INFO: renamed from: E */
    public static long f72389E;

    /* JADX INFO: renamed from: F */
    public static int f72390F;

    /* JADX INFO: renamed from: G */
    public static int f72391G;

    /* JADX INFO: renamed from: H */
    public static long f72392H;

    /* JADX INFO: renamed from: I */
    public static Context f72393I;

    /* JADX INFO: renamed from: J */
    public static C18163l f72394J;

    /* JADX INFO: renamed from: K */
    public static final d f72395K;

    /* JADX INFO: renamed from: a */
    public static final C12841a f72396a = new C12841a();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20877n0 f72397b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97803a()));

    /* JADX INFO: renamed from: c */
    public static final InterfaceC2058w<b> f72398c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC2041k0<b> f72399d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC2058w<Double> f72400e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC2041k0<Double> f72401f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC2058w<Long> f72402g;

    /* JADX INFO: renamed from: h */
    public static final InterfaceC2041k0<Long> f72403h;

    /* JADX INFO: renamed from: i */
    public static final InterfaceC2058w<Integer> f72404i;

    /* JADX INFO: renamed from: j */
    public static final InterfaceC2041k0<Integer> f72405j;

    /* JADX INFO: renamed from: k */
    public static final InterfaceC2058w<String> f72406k;

    /* JADX INFO: renamed from: l */
    public static final InterfaceC2041k0<String> f72407l;

    /* JADX INFO: renamed from: m */
    public static final InterfaceC2058w<List<C18163l>> f72408m;

    /* JADX INFO: renamed from: n */
    public static final InterfaceC2041k0<List<C18163l>> f72409n;

    /* JADX INFO: renamed from: o */
    public static final ArrayList<C18163l> f72410o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC2057v<C18163l> f72411p;

    /* JADX INFO: renamed from: q */
    public static final InterfaceC2021a0<C18163l> f72412q;

    /* JADX INFO: renamed from: r */
    public static final InterfaceC2058w<C18163l> f72413r;

    /* JADX INFO: renamed from: s */
    public static final InterfaceC2041k0<C18163l> f72414s;

    /* JADX INFO: renamed from: t */
    public static final InterfaceC2058w<Integer> f72415t;

    /* JADX INFO: renamed from: u */
    public static final InterfaceC2041k0<Integer> f72416u;

    /* JADX INFO: renamed from: v */
    public static final InterfaceC2057v<String> f72417v;

    /* JADX INFO: renamed from: w */
    public static final InterfaceC2021a0<String> f72418w;

    /* JADX INFO: renamed from: x */
    public static InterfaceC18154c f72419x;

    /* JADX INFO: renamed from: y */
    public static InterfaceC20820b2 f72420y;

    /* JADX INFO: renamed from: z */
    public static EnumC12842b f72421z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a$b */
    public enum b {
        IDLE,
        RUNNING,
        PAUSED;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f72433e = C13782b.m73170a(m69384a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackManager$accumulateDistance$1$1", m71961f = "SportTrackManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72434h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f72435i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C18163l f72436j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, C18163l c18163l, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72435i = context;
            this.f72436j = c18163l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f72435i, this.f72436j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f72434h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C20206a.f99975a.m95548a(this.f72435i, this.f72436j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a$d */
    public static final class d implements InterfaceC18162k {
        @Override // p610rk.InterfaceC18162k
        /* JADX INFO: renamed from: a */
        public void mo1606a(C18163l c18163l, float f10, float f11, int i10) {
            c18163l.getClass();
            C12841a.f72413r.setValue(c18163l);
            InterfaceC2058w interfaceC2058w = C12841a.f72415t;
            C12841a c12841a = C12841a.f72396a;
            interfaceC2058w.setValue(Integer.valueOf(c12841a.m69367q(i10, f10)));
            if (C12841a.f72398c.getValue() != b.RUNNING) {
                return;
            }
            if ((1.0f <= f10 && f10 <= 50.0f) || f10 <= LlmConfig.TEMPERATURE_MIN) {
                c12841a.m69366p(c18163l, f11);
                return;
            }
            C15836a.f84054a.m80962q("SportTrackManager").mo80953a("精度不达标(" + f10 + "m)，跳过该点", new Object[0]);
        }

        @Override // p610rk.InterfaceC18162k
        public void onError(int i10, String str) {
            str.getClass();
            C15836a.f84054a.m80962q("SportTrackManager").mo80954b("定位错误[" + i10 + "] " + str, new Object[0]);
            C12841a.f72417v.mo8667b(str);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackManager$startStepCounter$1$1$1$1", m71961f = "SportTrackManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72437h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f72438i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C18163l f72439j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, C18163l c18163l, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72438i = context;
            this.f72439j = c18163l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f72438i, this.f72439j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f72437h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C20206a.f99975a.m95548a(this.f72438i, this.f72439j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackManager$startTimer$1", m71961f = "SportTrackManager.kt", m71962l = {403}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72440h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f72441i;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            f fVar = new f(interfaceC2014e);
            fVar.f72441i = obj;
            return fVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0023  */
        /* JADX WARN: Code duplicated, block: B:13:0x002f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x003c  */
        /* JADX WARN: Code duplicated, block: B:18:0x0067  */
        /* JADX WARN: Code duplicated, block: B:21:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002d -> B:14:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x002f
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.sport.C12841a.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        InterfaceC2058w<b> interfaceC2058wM8759a = C2045m0.m8759a(b.IDLE);
        f72398c = interfaceC2058wM8759a;
        f72399d = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Double> interfaceC2058wM8759a2 = C2045m0.m8759a(Double.valueOf(0.0d));
        f72400e = interfaceC2058wM8759a2;
        f72401f = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Long> interfaceC2058wM8759a3 = C2045m0.m8759a(0L);
        f72402g = interfaceC2058wM8759a3;
        f72403h = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        f72404i = interfaceC2058wM8759a4;
        f72405j = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<String> interfaceC2058wM8759a5 = C2045m0.m8759a("0'00\"");
        f72406k = interfaceC2058wM8759a5;
        f72407l = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<List<C18163l>> interfaceC2058wM8759a6 = C2045m0.m8759a(C20803r.m97725l());
        f72408m = interfaceC2058wM8759a6;
        f72409n = C2030f.m8696b(interfaceC2058wM8759a6);
        f72410o = new ArrayList<>();
        InterfaceC2057v<C18163l> interfaceC2057vM8676b = C2025c0.m8676b(0, 64, null, 5, null);
        f72411p = interfaceC2057vM8676b;
        f72412q = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2058w<C18163l> interfaceC2058wM8759a7 = C2045m0.m8759a(null);
        f72413r = interfaceC2058wM8759a7;
        f72414s = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<Integer> interfaceC2058wM8759a8 = C2045m0.m8759a(0);
        f72415t = interfaceC2058wM8759a8;
        f72416u = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2057v<String> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 4, null, 5, null);
        f72417v = interfaceC2057vM8676b2;
        f72418w = C2030f.m8695a(interfaceC2057vM8676b2);
        f72421z = EnumC12842b.RUN;
        f72391G = 60;
        f72395K = new d();
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m69332a(long j10, float f10) {
        double d10 = f72387C + f10;
        f72400e.setValue(Double.valueOf(d10));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f72389E >= 1000) {
            f72389E = jCurrentTimeMillis;
            C18163l c18163l = new C18163l(d10, 0.0d, jCurrentTimeMillis);
            f72410o.add(c18163l);
            Context context = f72393I;
            if (context != null) {
                C20852i.m97865d(f72397b, C20834e1.m97804b(), null, new e(context, c18163l, null), 2, null);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC2041k0<C18163l> m69347A() {
        return f72414s;
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC2021a0<String> m69348B() {
        return f72418w;
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC2021a0<C18163l> m69349C() {
        return f72412q;
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<String> m69350D() {
        return f72407l;
    }

    /* JADX INFO: renamed from: E */
    public final int m69351E() {
        return f72390F;
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<b> m69352F() {
        return f72399d;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m69353G() {
        return f72398c.getValue() != b.IDLE;
    }

    /* JADX INFO: renamed from: H */
    public final synchronized void m69354H() {
        try {
            InterfaceC2058w<b> interfaceC2058w = f72398c;
            if (interfaceC2058w.getValue() != b.RUNNING) {
                return;
            }
            interfaceC2058w.setValue(b.PAUSED);
            InterfaceC20820b2 interfaceC20820b2 = f72420y;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            if (f72385A) {
                m69365S();
            }
            m69359M();
            C15836a.f84054a.m80962q("SportTrackManager").mo80953a("运动暂停", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: I */
    public final a m69355I() {
        if (f72398c.getValue() == b.IDLE) {
            return null;
        }
        return new a(f72421z, f72392H, f72402g.getValue().longValue(), (int) f72400e.getValue().doubleValue(), f72404i.getValue().intValue(), false, m69369s(), 32, null);
    }

    /* JADX INFO: renamed from: J */
    public final void m69356J() {
        m69364R();
        f72394J = null;
        f72387C = LlmConfig.TEMPERATURE_MIN;
        f72389E = 0L;
        f72385A = false;
        f72410o.clear();
        f72400e.setValue(Double.valueOf(0.0d));
        f72402g.setValue(0L);
        f72404i.setValue(0);
        f72406k.setValue("0'00\"");
        f72408m.setValue(C20803r.m97725l());
        f72413r.setValue(null);
        f72415t.setValue(0);
    }

    /* JADX INFO: renamed from: K */
    public final synchronized void m69357K(Context context, C20206a.a aVar, List<C18163l> list) {
        context.getClass();
        aVar.getClass();
        list.getClass();
        InterfaceC2058w<b> interfaceC2058w = f72398c;
        if (interfaceC2058w.getValue() != b.IDLE) {
            C15836a.f84054a.m80962q("SportTrackManager").mo80959n("当前已有运动进行中，放弃快照恢复", new Object[0]);
            return;
        }
        f72393I = context.getApplicationContext();
        f72421z = EnumC12842b.f72442f.m69392a(aVar.m95560g());
        f72385A = aVar.m95557d();
        f72391G = aVar.m95562i();
        f72392H = aVar.m95561h();
        f72390F = aVar.m95558e();
        f72402g.setValue(Long.valueOf(aVar.m95556c()));
        f72400e.setValue(Double.valueOf(aVar.m95555b()));
        if (aVar.m95557d()) {
            f72387C = (float) aVar.m95555b();
        }
        f72404i.setValue(Integer.valueOf(aVar.m95554a()));
        ArrayList<C18163l> arrayList = f72410o;
        arrayList.clear();
        arrayList.addAll(list);
        f72408m.setValue(C20771a0.m97515D0(arrayList));
        f72394J = (C18163l) C20771a0.m97545k0(arrayList);
        interfaceC2058w.setValue(b.PAUSED);
        f72406k.setValue(m69368r());
        if (!f72385A) {
            InterfaceC18154c interfaceC18154cM85424a = C17472a.f89091a.m85424a();
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            interfaceC18154cM85424a.start(applicationContext, f72395K);
            f72419x = interfaceC18154cM85424a;
        }
        C15836a.f84054a.m80962q("SportTrackManager").mo80953a("快照恢复：" + f72421z.name() + "，时长" + aVar.m95556c() + "s，距离" + aVar.m95555b() + "m，轨迹" + list.size() + "点", new Object[0]);
    }

    /* JADX INFO: renamed from: L */
    public final synchronized void m69358L() {
        Context context;
        try {
            InterfaceC2058w<b> interfaceC2058w = f72398c;
            if (interfaceC2058w.getValue() != b.PAUSED) {
                return;
            }
            interfaceC2058w.setValue(b.RUNNING);
            f72394J = (C18163l) C20771a0.m97545k0(f72410o);
            if (f72385A && (context = f72393I) != null) {
                f72396a.m69362P(context, f72388D);
            }
            m69363Q();
            m69359M();
            C15836a.f84054a.m80962q("SportTrackManager").mo80953a("运动继续", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m69359M() {
        if (f72398c.getValue() == b.IDLE) {
            return;
        }
        C20206a.f99975a.m95553f(new C20206a.a(f72421z.m69391g(), f72392H, f72402g.getValue().longValue(), f72400e.getValue().doubleValue(), f72404i.getValue().intValue(), f72391G, f72385A, f72390F, System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: N */
    public final void m69360N(int i10) {
        f72390F = i10;
    }

    /* JADX INFO: renamed from: O */
    public final synchronized void m69361O(Context context, EnumC12842b enumC12842b, int i10, boolean z10, int i11) {
        try {
            context.getClass();
            enumC12842b.getClass();
            m69356J();
            Context applicationContext = context.getApplicationContext();
            f72393I = applicationContext;
            if (applicationContext != null) {
                C20206a.f99975a.m95549b(applicationContext);
            }
            f72421z = enumC12842b;
            f72385A = z10;
            if (i10 <= 0) {
                i10 = 60;
            }
            f72391G = i10;
            f72388D = i11;
            f72392H = System.currentTimeMillis();
            f72398c.setValue(b.RUNNING);
            if (z10) {
                Context applicationContext2 = context.getApplicationContext();
                applicationContext2.getClass();
                m69362P(applicationContext2, i11);
            } else {
                InterfaceC18154c interfaceC18154cM85424a = C17472a.f89091a.m85424a();
                Context applicationContext3 = context.getApplicationContext();
                applicationContext3.getClass();
                interfaceC18154cM85424a.start(applicationContext3, f72395K);
                f72419x = interfaceC18154cM85424a;
            }
            m69363Q();
            m69359M();
            C15836a.f84054a.m80962q("SportTrackManager").mo80953a("运动开始：" + enumC12842b.name() + "，体重" + f72391G + "kg，室内=" + z10, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m69362P(Context context, int i10) {
        C20207b c20207b = new C20207b(C20207b.f99985g.m95569a(i10, f72421z == EnumC12842b.RUN));
        c20207b.m95567e(context, new InterfaceC16571p() { // from class: kn.z0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12841a.m69332a(((Long) obj).longValue(), ((Float) obj2).floatValue());
            }
        });
        f72386B = c20207b;
    }

    /* JADX INFO: renamed from: Q */
    public final void m69363Q() {
        InterfaceC20820b2 interfaceC20820b2 = f72420y;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        f72420y = C20852i.m97865d(f72397b, null, null, new f(null), 3, null);
    }

    /* JADX INFO: renamed from: R */
    public final void m69364R() {
        InterfaceC20820b2 interfaceC20820b2 = f72420y;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        f72420y = null;
        InterfaceC18154c interfaceC18154c = f72419x;
        if (interfaceC18154c != null) {
            interfaceC18154c.stop();
        }
        f72419x = null;
        m69365S();
        f72398c.setValue(b.IDLE);
    }

    /* JADX INFO: renamed from: S */
    public final void m69365S() {
        if (f72386B != null) {
            f72387C = (float) f72400e.getValue().doubleValue();
            C20207b c20207b = f72386B;
            if (c20207b != null) {
                c20207b.m95568f();
            }
            f72386B = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m69366p(C18163l c18163l, float f10) {
        C18163l c18163l2 = f72394J;
        if (c18163l2 == null) {
            f72394J = c18163l;
            ArrayList<C18163l> arrayList = f72410o;
            arrayList.add(c18163l);
            f72408m.setValue(C20771a0.m97515D0(arrayList));
            f72411p.mo8667b(c18163l);
            return;
        }
        float[] fArr = new float[1];
        Location.distanceBetween(c18163l2.m88476a(), c18163l2.m88477b(), c18163l.m88476a(), c18163l.m88477b(), fArr);
        float f11 = fArr[0];
        if (f11 > 50.0f) {
            C15836a.f84054a.m80962q("SportTrackManager").mo80953a("漂移点(" + f11 + "m)，丢弃", new Object[0]);
            return;
        }
        if (f11 < 9.0f) {
            return;
        }
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = f11 / (C18912h.m91893e(c18163l.m88478c() - c18163l2.m88478c(), 1000L) / 1000.0f);
        }
        if (f72421z != EnumC12842b.WALK || f10 >= 0.2f) {
            f72394J = c18163l;
            InterfaceC2058w<Double> interfaceC2058w = f72400e;
            interfaceC2058w.setValue(Double.valueOf(interfaceC2058w.getValue().doubleValue() + ((double) f11)));
            f72410o.add(c18163l);
            f72411p.mo8667b(c18163l);
            f72404i.setValue(Integer.valueOf((int) (((double) f72391G) * (interfaceC2058w.getValue().doubleValue() / 1000.0d) * f72421z.m69387b())));
            Context context = f72393I;
            if (context != null) {
                C20852i.m97865d(f72397b, C20834e1.m97804b(), null, new c(context, c18163l, null), 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m69367q(int i10, float f10) {
        if (i10 >= 10) {
            return 3;
        }
        if (i10 >= 6) {
            return 2;
        }
        if (1 <= i10 && i10 < 6) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (1.0f <= f10 && f10 <= 10.0f) {
            return 3;
        }
        if (10.0f <= f10 && f10 <= 30.0f) {
            return 2;
        }
        if (f10 > 30.0f) {
            return 1;
        }
        return f72415t.getValue().intValue();
    }

    /* JADX INFO: renamed from: r */
    public final String m69368r() {
        double dDoubleValue = f72400e.getValue().doubleValue() / 1000.0d;
        if (1000.0d * dDoubleValue < 10.0d) {
            return "0'00\"";
        }
        long jDoubleValue = (long) (f72402g.getValue().doubleValue() / dDoubleValue);
        if (jDoubleValue <= 0 || jDoubleValue > 5999) {
            return "0'00\"";
        }
        C15518n0 c15518n0 = C15518n0.f83341a;
        long j10 = 60;
        return String.format(Locale.US, "%d'%02d\"", Arrays.copyOf(new Object[]{Long.valueOf(jDoubleValue / j10), Long.valueOf(jDoubleValue % j10)}, 2));
    }

    /* JADX INFO: renamed from: s */
    public final List<C18163l> m69369s() {
        return C20771a0.m97515D0(f72410o);
    }

    /* JADX INFO: renamed from: t */
    public final synchronized a m69370t() {
        try {
            if (f72398c.getValue() == b.IDLE) {
                return null;
            }
            a aVar = new a(f72421z, f72392H, f72402g.getValue().longValue(), (int) f72400e.getValue().doubleValue(), f72404i.getValue().intValue(), f72385A, m69369s());
            Context context = f72393I;
            if (context != null) {
                C20206a.f99975a.m95549b(context);
            }
            f72390F = 0;
            m69364R();
            C15836a.f84054a.m80962q("SportTrackManager").mo80953a("运动结束：" + aVar, new Object[0]);
            return aVar;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<Integer> m69371u() {
        return f72405j;
    }

    /* JADX INFO: renamed from: v */
    public final EnumC12842b m69372v() {
        return f72421z;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<Double> m69373w() {
        return f72401f;
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Long> m69374x() {
        return f72403h;
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC2041k0<Integer> m69375y() {
        return f72416u;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m69376z() {
        return f72385A;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final EnumC12842b f72422a;

        /* JADX INFO: renamed from: b */
        public final long f72423b;

        /* JADX INFO: renamed from: c */
        public final long f72424c;

        /* JADX INFO: renamed from: d */
        public final int f72425d;

        /* JADX INFO: renamed from: e */
        public final int f72426e;

        /* JADX INFO: renamed from: f */
        public final boolean f72427f;

        /* JADX INFO: renamed from: g */
        public final List<C18163l> f72428g;

        public /* synthetic */ a(EnumC12842b enumC12842b, long j10, long j11, int i10, int i11, boolean z10, List list, int i12, C15509j c15509j) {
            this(enumC12842b, j10, j11, i10, i11, (i12 & 32) != 0 ? false : z10, (i12 & 64) != 0 ? C20803r.m97725l() : list);
        }

        /* JADX INFO: renamed from: a */
        public final int m69377a() {
            return this.f72426e;
        }

        /* JADX INFO: renamed from: b */
        public final int m69378b() {
            return this.f72425d;
        }

        /* JADX INFO: renamed from: c */
        public final long m69379c() {
            return this.f72424c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m69380d() {
            return this.f72427f;
        }

        /* JADX INFO: renamed from: e */
        public final EnumC12842b m69381e() {
            return this.f72422a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f72422a == aVar.f72422a && this.f72423b == aVar.f72423b && this.f72424c == aVar.f72424c && this.f72425d == aVar.f72425d && this.f72426e == aVar.f72426e && this.f72427f == aVar.f72427f && C15526s.m79938b(this.f72428g, aVar.f72428g);
        }

        /* JADX INFO: renamed from: f */
        public final long m69382f() {
            return this.f72423b;
        }

        /* JADX INFO: renamed from: g */
        public final List<C18163l> m69383g() {
            return this.f72428g;
        }

        public int hashCode() {
            return (((((((((((this.f72422a.hashCode() * 31) + Long.hashCode(this.f72423b)) * 31) + Long.hashCode(this.f72424c)) * 31) + Integer.hashCode(this.f72425d)) * 31) + Integer.hashCode(this.f72426e)) * 31) + Boolean.hashCode(this.f72427f)) * 31) + this.f72428g.hashCode();
        }

        public String toString() {
            return "SportResult(sportType=" + this.f72422a + ", startTime=" + this.f72423b + ", durationSec=" + this.f72424c + ", distanceMeter=" + this.f72425d + ", caloriesKcal=" + this.f72426e + ", indoor=" + this.f72427f + ", trackPoints=" + this.f72428g + ")";
        }

        public a(EnumC12842b enumC12842b, long j10, long j11, int i10, int i11, boolean z10, List<C18163l> list) {
            enumC12842b.getClass();
            list.getClass();
            this.f72422a = enumC12842b;
            this.f72423b = j10;
            this.f72424c = j11;
            this.f72425d = i10;
            this.f72426e = i11;
            this.f72427f = z10;
            this.f72428g = list;
        }
    }
}

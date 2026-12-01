package cn;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16172s1;
import nl.C16511j;
import no.InterfaceC16567l;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p789zl.C21275b0;

/* JADX INFO: renamed from: cn.c2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2328c2 extends C1637f {

    /* JADX INFO: renamed from: O */
    public static final a f10585O = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Integer> f10586A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Integer> f10587B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<c> f10588C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<c> f10589D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<Integer> f10590E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Integer> f10591F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<String> f10592G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<String> f10593H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<String> f10594I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<String> f10595J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2057v<d> f10596K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2021a0<d> f10597L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2041k0<List<C16511j>> f10598M;

    /* JADX INFO: renamed from: N */
    public C2319b2 f10599N;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<String> f10600s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<String> f10601t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Integer> f10602u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Integer> f10603v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<b> f10604w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<b> f10605x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f10606y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f10607z;

    /* JADX INFO: renamed from: cn.c2$b */
    public enum b {
        SMALL(R.string.danmaku_font_size_small, 16),
        MEDIUM(R.string.danmaku_font_size_medium, 24),
        LARGE(R.string.danmaku_font_size_large, 32),
        EXTRA_LARGE(R.string.danmaku_font_size_extra_large, 64);


        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ InterfaceC13781a f10613h = C13782b.m73170a(m9827a());

        /* JADX INFO: renamed from: a */
        public final int f10614a;

        /* JADX INFO: renamed from: b */
        public final int f10615b;

        b(int i10, int i11) {
            this.f10614a = i10;
            this.f10615b = i11;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC13781a<b> m9828b() {
            return f10613h;
        }

        /* JADX INFO: renamed from: c */
        public final int m9829c() {
            return this.f10615b;
        }
    }

    /* JADX INFO: renamed from: cn.c2$c */
    public enum c {
        IDLE,
        GENERATING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f10621f = C13782b.m73170a(m9830a());
    }

    /* JADX INFO: renamed from: cn.c2$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$clearDanmakuConfig$1", m71961f = "DanmakuViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10625h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2328c2.this.new e(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f10625h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2328c2.this.f10592G.setValue(null);
            C2328c2.this.f10594I.setValue(null);
            C2328c2.this.f10588C.setValue(c.IDLE);
            C2328c2.this.f10590E.setValue(C13431b.m71958e(0));
            C15836a.f84054a.m80962q(C2328c2.this.m8338O()).mo80953a("已清空弹幕配置和生成状态", new Object[0]);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.c2$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$deleteHistory$1", m71961f = "DanmakuViewModel.kt", m71962l = {222}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10627h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f10628i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2328c2 f10629j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j10, C2328c2 c2328c2, InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f10628i = j10;
            this.f10629j = c2328c2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new f(this.f10628i, this.f10629j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10627h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16172s1 interfaceC16172s1Mo66940n = C17726d0.f90531a.m86442b().mo66940n();
                    long j10 = this.f10628i;
                    this.f10627h = 1;
                    if (interfaceC16172s1Mo66940n.mo82038a(j10, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(this.f10629j.m8338O()).mo80953a("删除历史记录: " + this.f10628i, new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f10629j.m8338O()).mo80955c(e10, "删除历史记录失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.c2$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$generateDanmakuVideo$1", m71961f = "DanmakuViewModel.kt", m71962l = {159}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10630h;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2328c2.this.new g(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10630h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2328c2.this.f10596K;
                String string = StringUtils.getString(R.string.danmaku_error_empty_text);
                string.getClass();
                d.c cVar = new d.c(string);
                this.f10630h = 1;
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
            return ((g) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.c2$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$generateDanmakuVideo$2", m71961f = "DanmakuViewModel.kt", m71962l = {168}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10632h;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2328c2.this.new h(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10632h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2328c2.this.f10596K;
                d.b bVar = d.b.f10623a;
                this.f10632h = 1;
                if (interfaceC2057v.emit(bVar, this) == objM10689f) {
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
            return ((h) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.c2$i */
    public static final class i implements C2319b2.c {

        /* JADX INFO: renamed from: cn.c2$i$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$generateDanmakuVideo$3$onError$1", m71961f = "DanmakuViewModel.kt", m71962l = {200}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10635h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2328c2 f10636i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f10637j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2328c2 c2328c2, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10636i = c2328c2;
                this.f10637j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10636i, this.f10637j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10635h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f10636i.f10596K;
                    d.c cVar = new d.c(this.f10637j);
                    this.f10635h = 1;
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
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.c2$i$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$generateDanmakuVideo$3$onSuccess$1", m71961f = "DanmakuViewModel.kt", m71962l = {192}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10638h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2328c2 f10639i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2328c2 c2328c2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10639i = c2328c2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f10639i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10638h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f10639i.f10596K;
                    d.a aVar = d.a.f10622a;
                    this.f10638h = 1;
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
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public i() {
        }

        @Override // cn.C2319b2.c
        /* JADX INFO: renamed from: a */
        public void mo9799a(String str, String str2) {
            str.getClass();
            str2.getClass();
            C2328c2.this.f10592G.setValue(str);
            C2328c2.this.f10594I.setValue(str2);
            C2328c2.this.f10588C.setValue(c.SUCCESS);
            C2328c2 c2328c2 = C2328c2.this;
            c2328c2.m8339P(new b(c2328c2, null));
            C15836a.f84054a.m80962q(C2328c2.this.m8338O()).mo80953a("弹幕视频生成成功: mp4=" + str + ", avi=" + str2, new Object[0]);
        }

        @Override // cn.C2319b2.c
        public void onError(String str) {
            str.getClass();
            C2328c2.this.f10588C.setValue(c.FAILED);
            C2328c2 c2328c2 = C2328c2.this;
            c2328c2.m8339P(new a(c2328c2, str, null));
            C15836a.f84054a.m80962q(C2328c2.this.m8338O()).mo80954b("弹幕视频生成失败: " + str, new Object[0]);
        }

        @Override // cn.C2319b2.c
        public void onProgress(int i10) {
            C2328c2.this.f10590E.setValue(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: cn.c2$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuViewModel$setDanmakuText$1", m71961f = "DanmakuViewModel.kt", m71962l = {96}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10640h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2328c2.this.new j(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10640h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2328c2.this.f10596K;
                String string = StringUtils.getString(R.string.danmaku_error_text_too_long);
                string.getClass();
                d.c cVar = new d.c(string);
                this.f10640h = 1;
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
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C2328c2() {
        InterfaceC2058w<String> interfaceC2058wM8759a = C2045m0.m8759a("");
        this.f10600s = interfaceC2058wM8759a;
        this.f10601t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(5);
        this.f10602u = interfaceC2058wM8759a2;
        this.f10603v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<b> interfaceC2058wM8759a3 = C2045m0.m8759a(b.SMALL);
        this.f10604w = interfaceC2058wM8759a3;
        this.f10605x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(-1);
        this.f10606y = interfaceC2058wM8759a4;
        this.f10607z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<Integer> interfaceC2058wM8759a5 = C2045m0.m8759a(-16777216);
        this.f10586A = interfaceC2058wM8759a5;
        this.f10587B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<c> interfaceC2058wM8759a6 = C2045m0.m8759a(c.IDLE);
        this.f10588C = interfaceC2058wM8759a6;
        this.f10589D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<Integer> interfaceC2058wM8759a7 = C2045m0.m8759a(0);
        this.f10590E = interfaceC2058wM8759a7;
        this.f10591F = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<String> interfaceC2058wM8759a8 = C2045m0.m8759a(null);
        this.f10592G = interfaceC2058wM8759a8;
        this.f10593H = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<String> interfaceC2058wM8759a9 = C2045m0.m8759a(null);
        this.f10594I = interfaceC2058wM8759a9;
        this.f10595J = C2030f.m8696b(interfaceC2058wM8759a9);
        InterfaceC2057v<d> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f10596K = interfaceC2057vM8675a;
        this.f10597L = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC16172s1 interfaceC16172s1Mo66940n = C17726d0.f90531a.m86442b().mo66940n();
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        this.f10598M = C2030f.m8692F(interfaceC16172s1Mo66940n.mo82039b(strM99174n != null ? strM99174n : ""), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(InterfaceC2033g0.f9327a, 5000L, 0L, 2, null), C20803r.m97725l());
    }

    /* JADX INFO: renamed from: X */
    public final void m9808X() {
        m8339P(new e(null));
    }

    /* JADX INFO: renamed from: Y */
    public final void m9809Y(long j10) {
        m8339P(new f(j10, this, null));
    }

    /* JADX INFO: renamed from: Z */
    public final void m9810Z() {
        if (C19614g0.m93923o0(this.f10600s.getValue())) {
            m8339P(new g(null));
            return;
        }
        this.f10588C.setValue(c.GENERATING);
        this.f10590E.setValue(0);
        m8339P(new h(null));
        C2319b2.b bVar = new C2319b2.b(this.f10600s.getValue(), this.f10602u.getValue().intValue(), this.f10604w.getValue().m9829c(), this.f10606y.getValue().intValue(), this.f10586A.getValue().intValue(), 368, 368);
        C2319b2 c2319b2 = new C2319b2(MyApp.f69527f.m66896a());
        this.f10599N = c2319b2;
        c2319b2.m9783p(bVar, new i());
    }

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2041k0<Integer> m9811a0() {
        return this.f10587B;
    }

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2041k0<String> m9812b0() {
        return this.f10601t;
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC2041k0<Integer> m9813c0() {
        return this.f10603v;
    }

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC2041k0<Integer> m9814d0() {
        return this.f10607z;
    }

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC2041k0<b> m9815e0() {
        return this.f10605x;
    }

    /* JADX INFO: renamed from: f0 */
    public final InterfaceC2041k0<c> m9816f0() {
        return this.f10589D;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2041k0<String> m9817g0() {
        return this.f10595J;
    }

    public final InterfaceC2041k0<List<C16511j>> getHistoryList() {
        return this.f10598M;
    }

    public final InterfaceC2021a0<d> getUiEvents() {
        return this.f10597L;
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2041k0<String> m9818h0() {
        return this.f10593H;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m9819i0() {
        this.f10592G.setValue(null);
        this.f10594I.setValue(null);
        this.f10588C.setValue(c.IDLE);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("配置已变更，清空已生成视频", new Object[0]);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m9820j0() {
        C15836a.f84054a.m80962q(m8338O()).mo80953a("刷新预览", new Object[0]);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m9821k0(C16511j c16511j) {
        b next;
        c16511j.getClass();
        this.f10600s.setValue(c16511j.m83003i());
        this.f10602u.setValue(Integer.valueOf(c16511j.m82996b()));
        InterfaceC2058w<b> interfaceC2058w = this.f10604w;
        Iterator<b> it = b.m9828b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.m9829c() != c16511j.m82998d());
        b bVar = next;
        if (bVar == null) {
            bVar = b.SMALL;
        }
        interfaceC2058w.setValue(bVar);
        this.f10606y.setValue(Integer.valueOf(c16511j.m82997c()));
        this.f10586A.setValue(Integer.valueOf(c16511j.m82995a()));
        this.f10592G.setValue(c16511j.m83001g());
        this.f10594I.setValue(c16511j.m83002h());
        C15836a.f84054a.m80962q(m8338O()).mo80953a("加载历史配置: " + c16511j.m83003i(), new Object[0]);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m9822l0(int i10) {
        if (this.f10586A.getValue().intValue() != i10) {
            this.f10586A.setValue(Integer.valueOf(i10));
            m9819i0();
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m9823m0(String str) {
        str.getClass();
        if (str.length() > 100) {
            m8339P(new j(null));
        } else {
            if (C15526s.m79938b(this.f10600s.getValue(), str)) {
                return;
            }
            this.f10600s.setValue(str);
            m9819i0();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m9824n0(int i10) {
        if (3 > i10 || i10 >= 16 || this.f10602u.getValue().intValue() == i10) {
            return;
        }
        this.f10602u.setValue(Integer.valueOf(i10));
        m9819i0();
    }

    /* JADX INFO: renamed from: o0 */
    public final void m9825o0(int i10) {
        if (this.f10606y.getValue().intValue() != i10) {
            this.f10606y.setValue(Integer.valueOf(i10));
            m9819i0();
        }
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C2319b2 c2319b2 = this.f10599N;
        if (c2319b2 != null) {
            c2319b2.m9779l();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m9826p0(b bVar) {
        bVar.getClass();
        if (this.f10604w.getValue() != bVar) {
            this.f10604w.setValue(bVar);
            m9819i0();
        }
    }

    /* JADX INFO: renamed from: cn.c2$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: cn.c2$d */
    public static abstract class d {

        /* JADX INFO: renamed from: cn.c2$d$a */
        public static final class a extends d {

            /* JADX INFO: renamed from: a */
            public static final a f10622a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.c2$d$b */
        public static final class b extends d {

            /* JADX INFO: renamed from: a */
            public static final b f10623a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.c2$d$c */
        public static final class c extends d {

            /* JADX INFO: renamed from: a */
            public final String f10624a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(null);
                str.getClass();
                this.f10624a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m9831a() {
                return this.f10624a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && C15526s.m79938b(this.f10624a, ((c) obj).f10624a);
            }

            public int hashCode() {
                return this.f10624a.hashCode();
            }

            public String toString() {
                return "ShowError(error=" + this.f10624a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.c2$d$d, reason: collision with other inner class name */
        public static final class C21463d extends d {
            /* JADX INFO: renamed from: a */
            public final String m9832a() {
                throw null;
            }
        }

        public /* synthetic */ d(C15509j c15509j) {
            this();
        }

        public d() {
        }
    }
}

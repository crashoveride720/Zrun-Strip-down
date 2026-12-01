package p500nn;

import android.content.Context;
import androidx.lifecycle.C1064x0;
import androidx.recyclerview.widget.C1167l;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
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
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p526on.C16996a;
import p526on.C16998c;
import p526on.EnumC16997b;
import p614rp.C18248r0;
import p736xk.C20204c;
import p736xk.C20205d;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import pn.C17517a;
import to.C18912h;

/* JADX INFO: renamed from: nn.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C16555j extends C1637f {

    /* JADX INFO: renamed from: U */
    public static final a f86243U = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<C20204c> f86244A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<C20204c> f86245B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Float> f86246C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Float> f86247D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<C20232n<Float, Float>> f86248E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<C20232n<Float, Float>> f86249F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<C16996a> f86250G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<C16996a> f86251H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<Integer> f86252I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<Integer> f86253J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2058w<Long> f86254K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2041k0<Long> f86255L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2058w<Boolean> f86256M;

    /* JADX INFO: renamed from: N */
    public final InterfaceC2041k0<Boolean> f86257N;

    /* JADX INFO: renamed from: O */
    public final InterfaceC2057v<String> f86258O;

    /* JADX INFO: renamed from: P */
    public final InterfaceC2021a0<String> f86259P;

    /* JADX INFO: renamed from: Q */
    public final InterfaceC2057v<String> f86260Q;

    /* JADX INFO: renamed from: R */
    public final InterfaceC2021a0<String> f86261R;

    /* JADX INFO: renamed from: S */
    public final InterfaceC2057v<String> f86262S;

    /* JADX INFO: renamed from: T */
    public final InterfaceC2021a0<String> f86263T;

    /* JADX INFO: renamed from: s */
    public C17517a f86264s;

    /* JADX INFO: renamed from: t */
    public long f86265t;

    /* JADX INFO: renamed from: u */
    public int f86266u;

    /* JADX INFO: renamed from: v */
    public int f86267v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<C20205d> f86268w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<C20205d> f86269x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<EnumC16997b> f86270y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<EnumC16997b> f86271z;

    /* JADX INFO: renamed from: nn.j$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditViewModel$loadVideo$1", m71961f = "VideoEditViewModel.kt", m71962l = {142, Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f86272h;

        /* JADX INFO: renamed from: i */
        public int f86273i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f86275k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f86275k = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16555j.this.new b(this.f86275k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x011a, code lost:
        
            if (r0.emit(r2, r14) == r1) goto L36;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f86273i;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                C16555j.this.f86270y.setValue(EnumC16997b.LOADING);
                C17517a c17517a = C16555j.this.f86264s;
                C20205d c20205dM85528f = c17517a != null ? c17517a.m85528f(this.f86275k) : null;
                C16555j c16555j = C16555j.this;
                if (c20205dM85528f == null) {
                    c16555j.f86270y.setValue(EnumC16997b.FAILED);
                    InterfaceC2057v interfaceC2057v = C16555j.this.f86258O;
                    this.f86272h = C13441l.m71974a(c20205dM85528f);
                    this.f86273i = 1;
                    if (interfaceC2057v.emit("视频加载失败", this) == objM10689f) {
                        return objM10689f;
                    }
                    return C20221e0.f100007a;
                }
                c16555j.f86268w.setValue(c20205dM85528f);
                C16555j.this.f86244A.setValue(new C20204c(c20205dM85528f.m95544a(), 0L, C16555j.this.f86265t > 0 ? C18912h.m91897i(C16555j.this.f86265t, c20205dM85528f.m95544a()) : c20205dM85528f.m95544a()));
                C16555j.this.f86270y.setValue(EnumC16997b.READY);
                C15836a.f84054a.m80962q(C16555j.this.m8338O()).mo80956h("视频加载成功: " + c20205dM85528f, new Object[0]);
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C16555j.this.m8338O()).mo80955c(e10, "加载视频失败", new Object[0]);
                C16555j.this.f86270y.setValue(EnumC16997b.FAILED);
                InterfaceC2057v interfaceC2057v2 = C16555j.this.f86258O;
                String str = "加载视频失败: " + e10.getMessage();
                this.f86272h = C13441l.m71974a(e10);
                this.f86273i = 2;
            }
        }
    }

    /* JADX INFO: renamed from: nn.j$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditViewModel$startCrop$1", m71961f = "VideoEditViewModel.kt", m71962l = {198}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f86276h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16555j.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f86276h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C16555j.this.f86258O;
                this.f86276h = 1;
                if (interfaceC2057v.emit("视频信息未就绪", this) == objM10689f) {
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

    /* JADX INFO: renamed from: nn.j$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditViewModel$startCrop$2", m71961f = "VideoEditViewModel.kt", m71962l = {215, BNMapObserver.EventMapView.EVENT_CLICKED_POI_BKG_LAYER}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f86278h;

        /* JADX INFO: renamed from: i */
        public int f86279i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C20205d f86281k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C16996a f86282l;

        /* JADX INFO: renamed from: nn.j$d$a */
        public static final class a implements C17517a.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16555j f86283a;

            /* JADX INFO: renamed from: nn.j$d$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditViewModel$startCrop$2$1$onCancel$1", m71961f = "VideoEditViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED}, m71963m = "invokeSuspend")
            public static final class C21746a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f86284h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16555j f86285i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21746a(C16555j c16555j, InterfaceC2014e<? super C21746a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f86285i = c16555j;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21746a(this.f86285i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21746a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f86284h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        this.f86285i.f86270y.setValue(EnumC16997b.READY);
                        InterfaceC2057v interfaceC2057v = this.f86285i.f86262S;
                        this.f86284h = 1;
                        if (interfaceC2057v.emit("已取消裁剪", this) == objM10689f) {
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

            /* JADX INFO: renamed from: nn.j$d$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditViewModel$startCrop$2$1$onError$1", m71961f = "VideoEditViewModel.kt", m71962l = {C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f86286h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16555j f86287i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f86288j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C16555j c16555j, String str, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f86287i = c16555j;
                    this.f86288j = str;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f86287i, this.f86288j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f86286h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        this.f86287i.f86270y.setValue(EnumC16997b.FAILED);
                        InterfaceC2057v interfaceC2057v = this.f86287i.f86258O;
                        String str = this.f86288j;
                        this.f86286h = 1;
                        if (interfaceC2057v.emit(str, this) == objM10689f) {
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

            /* JADX INFO: renamed from: nn.j$d$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditViewModel$startCrop$2$1$onSuccess$1", m71961f = "VideoEditViewModel.kt", m71962l = {243}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f86289h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16555j f86290i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f86291j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C16555j c16555j, String str, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f86290i = c16555j;
                    this.f86291j = str;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f86290i, this.f86291j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f86289h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        this.f86290i.f86270y.setValue(EnumC16997b.SUCCESS);
                        InterfaceC2057v interfaceC2057v = this.f86290i.f86260Q;
                        String str = this.f86291j;
                        this.f86289h = 1;
                        if (interfaceC2057v.emit(str, this) == objM10689f) {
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

            public a(C16555j c16555j) {
                this.f86283a = c16555j;
            }

            @Override // pn.C17517a.b
            public void onCancel() {
                C20852i.m97865d(C1064x0.m5375a(this.f86283a), null, null, new C21746a(this.f86283a, null), 3, null);
            }

            @Override // pn.C17517a.b
            public void onError(String str) {
                str.getClass();
                C20852i.m97865d(C1064x0.m5375a(this.f86283a), null, null, new b(this.f86283a, str, null), 3, null);
            }

            @Override // pn.C17517a.b
            public void onProgress(int i10) {
                this.f86283a.f86252I.setValue(Integer.valueOf(i10));
            }

            @Override // pn.C17517a.b
            public void onSuccess(String str) {
                str.getClass();
                C20852i.m97865d(C1064x0.m5375a(this.f86283a), null, null, new c(this.f86283a, str, null), 3, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C20205d c20205d, C16996a c16996a, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f86281k = c20205d;
            this.f86282l = c16996a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16555j.this.new d(this.f86281k, this.f86282l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0132, code lost:
        
            if (r0.emit(r2, r13) == r1) goto L37;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f86279i;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                C16555j.this.f86270y.setValue(EnumC16997b.PROCESSING);
                C16555j.this.f86252I.setValue(C13431b.m71958e(0));
                C16998c c16998cM83140b0 = C16555j.this.m83140b0(this.f86281k, this.f86282l);
                C16555j c16555j = C16555j.this;
                if (c16998cM83140b0 == null) {
                    c16555j.f86270y.setValue(EnumC16997b.FAILED);
                    InterfaceC2057v interfaceC2057v = C16555j.this.f86258O;
                    this.f86278h = C13441l.m71974a(c16998cM83140b0);
                    this.f86279i = 1;
                    if (interfaceC2057v.emit("无法计算裁剪参数，请重试", this) == objM10689f) {
                        return objM10689f;
                    }
                    return C20221e0.f100007a;
                }
                C20204c c20204c = (C20204c) c16555j.f86244A.getValue();
                if (c20204c == null || (c20204c.m95541e() == 0 && c20204c.m95539c() == this.f86281k.m95544a())) {
                    c20204c = null;
                }
                C20204c c20204c2 = c20204c;
                C15836a.f84054a.m80962q(C16555j.this.m8338O()).mo80956h("开始裁剪 cropParam=" + c16998cM83140b0 + ", timeRange=" + c20204c2 + ", deviceSize=" + this.f86282l.m84460c(), new Object[0]);
                C17517a c17517a = C16555j.this.f86264s;
                if (c17517a != null) {
                    c17517a.m85527e(this.f86281k, c16998cM83140b0, c20204c2, this.f86282l.m84460c(), new a(C16555j.this));
                }
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C16555j.this.m8338O()).mo80955c(e10, "裁剪失败", new Object[0]);
                C16555j.this.f86270y.setValue(EnumC16997b.FAILED);
                InterfaceC2057v interfaceC2057v2 = C16555j.this.f86258O;
                String str = "裁剪失败: " + e10.getMessage();
                this.f86278h = C13441l.m71974a(e10);
                this.f86279i = 2;
            }
        }
    }

    public C16555j() {
        InterfaceC2058w<C20205d> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f86268w = interfaceC2058wM8759a;
        this.f86269x = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<EnumC16997b> interfaceC2058wM8759a2 = C2045m0.m8759a(EnumC16997b.IDLE);
        this.f86270y = interfaceC2058wM8759a2;
        this.f86271z = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<C20204c> interfaceC2058wM8759a3 = C2045m0.m8759a(null);
        this.f86244A = interfaceC2058wM8759a3;
        this.f86245B = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Float> interfaceC2058wM8759a4 = C2045m0.m8759a(Float.valueOf(1.0f));
        this.f86246C = interfaceC2058wM8759a4;
        this.f86247D = C2030f.m8696b(interfaceC2058wM8759a4);
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        InterfaceC2058w<C20232n<Float, Float>> interfaceC2058wM8759a5 = C2045m0.m8759a(new C20232n(fValueOf, fValueOf));
        this.f86248E = interfaceC2058wM8759a5;
        this.f86249F = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<C16996a> interfaceC2058wM8759a6 = C2045m0.m8759a(null);
        this.f86250G = interfaceC2058wM8759a6;
        this.f86251H = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<Integer> interfaceC2058wM8759a7 = C2045m0.m8759a(0);
        this.f86252I = interfaceC2058wM8759a7;
        this.f86253J = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<Long> interfaceC2058wM8759a8 = C2045m0.m8759a(0L);
        this.f86254K = interfaceC2058wM8759a8;
        this.f86255L = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a9 = C2045m0.m8759a(Boolean.FALSE);
        this.f86256M = interfaceC2058wM8759a9;
        this.f86257N = C2030f.m8696b(interfaceC2058wM8759a9);
        EnumC1304a enumC1304a = EnumC1304a.DROP_OLDEST;
        InterfaceC2057v<String> interfaceC2057vM8675a = C2025c0.m8675a(0, 1, enumC1304a);
        this.f86258O = interfaceC2057vM8675a;
        this.f86259P = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2057v<String> interfaceC2057vM8675a2 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f86260Q = interfaceC2057vM8675a2;
        this.f86261R = C2030f.m8695a(interfaceC2057vM8675a2);
        InterfaceC2057v<String> interfaceC2057vM8675a3 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f86262S = interfaceC2057vM8675a3;
        this.f86263T = C2030f.m8695a(interfaceC2057vM8675a3);
    }

    /* JADX INFO: renamed from: b0 */
    public final C16998c m83140b0(C20205d c20205d, C16996a c16996a) {
        C20232n<Float, Float> c20232nM83142d0 = m83142d0(c20205d);
        if (c20232nM83142d0 == null) {
            return null;
        }
        float fFloatValue = c20232nM83142d0.m95608c().floatValue();
        float fFloatValue2 = c20232nM83142d0.m95609d().floatValue();
        if (fFloatValue <= LlmConfig.TEMPERATURE_MIN || fFloatValue2 <= LlmConfig.TEMPERATURE_MIN) {
            return null;
        }
        float fFloatValue3 = this.f86246C.getValue().floatValue();
        C20232n<Float, Float> value = this.f86248E.getValue();
        float fFloatValue4 = value.m95606a().floatValue();
        float fFloatValue5 = value.m95607b().floatValue();
        float fM95547d = (fFloatValue / c20205d.m95547d()) * fFloatValue3;
        return new C16998c(c20205d.m95547d(), c20205d.m95546c(), 1.0f, fFloatValue4 / fM95547d, (-fFloatValue5) / fM95547d, c16996a.m84461d() / fM95547d);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m83141c0() {
        C17517a c17517a = this.f86264s;
        if (c17517a != null) {
            c17517a.m85525c();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final C20232n<Float, Float> m83142d0(C20205d c20205d) {
        int i10;
        int i11 = this.f86266u;
        if (i11 <= 0 || (i10 = this.f86267v) <= 0) {
            return null;
        }
        float f10 = i11;
        float f11 = i10;
        float fM95547d = c20205d.m95547d() / c20205d.m95546c();
        return fM95547d > f10 / f11 ? new C20232n<>(Float.valueOf(f10), Float.valueOf(f10 / fM95547d)) : new C20232n<>(Float.valueOf(fM95547d * f11), Float.valueOf(f11));
    }

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC2041k0<C16996a> m83143e0() {
        return this.f86251H;
    }

    /* JADX INFO: renamed from: f0 */
    public final InterfaceC2021a0<String> m83144f0() {
        return this.f86259P;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2041k0<EnumC16997b> m83145g0() {
        return this.f86271z;
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2021a0<String> m83146h0() {
        return this.f86261R;
    }

    /* JADX INFO: renamed from: i0 */
    public final long m83147i0() {
        return this.f86265t;
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2041k0<C20204c> m83148j0() {
        return this.f86245B;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2021a0<String> m83149k0() {
        return this.f86263T;
    }

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC2041k0<C20205d> m83150l0() {
        return this.f86269x;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m83151m0(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("无效的屏幕尺寸: width=" + i10 + ", height=" + i11, new Object[0]);
            return;
        }
        try {
            C16996a c16996aM84462a = C16996a.f87554f.m84462a(i10, i11);
            this.f86250G.setValue(c16996aM84462a);
            C15836a.f84054a.m80962q(m8338O()).mo80953a("圆形区域参数: " + c16996aM84462a, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "初始化圆形参数失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m83152n0(Context context) {
        context.getClass();
        this.f86264s = new C17517a(context);
    }

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2041k0<Boolean> m83153o0() {
        return this.f86257N;
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        if (this.f86270y.getValue() == EnumC16997b.PROCESSING) {
            m83141c0();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m83154p0(String str) {
        str.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), C20834e1.m97804b(), null, new b(str, null), 2, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m83155q0(boolean z10) {
        this.f86256M.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: r0 */
    public final void m83156r0(long j10) {
        this.f86265t = j10;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置目标裁剪时长: " + j10 + "ms", new Object[0]);
        if (this.f86265t <= 0 || this.f86268w.getValue() == null) {
            return;
        }
        InterfaceC2058w<C20204c> interfaceC2058w = this.f86244A;
        C20205d value = this.f86268w.getValue();
        value.getClass();
        long jM95544a = value.m95544a();
        long j11 = this.f86265t;
        C20205d value2 = this.f86268w.getValue();
        value2.getClass();
        interfaceC2058w.setValue(new C20204c(jM95544a, 0L, C18912h.m91897i(j11, value2.m95544a())));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m83157s0() {
        C20205d value = this.f86268w.getValue();
        C16996a value2 = this.f86250G.getValue();
        if (value == null || value2 == null) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new c(null), 3, null);
        } else if (this.f86270y.getValue() == EnumC16997b.PROCESSING) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("正在处理，忽略重复请求", new Object[0]);
        } else {
            C20852i.m97865d(C1064x0.m5375a(this), C20834e1.m97804b(), null, new d(value, value2, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m83158t0(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f86266u = i10;
        this.f86267v = i11;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("更新容器尺寸: " + i10 + "x" + i11, new Object[0]);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m83159u0(long j10) {
        this.f86254K.setValue(Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m83160v0(long j10, long j11) {
        C20205d value = this.f86268w.getValue();
        if (value == null) {
            return;
        }
        C20204c c20204c = new C20204c(value.m95544a(), j10, j11);
        if (c20204c.m95543g()) {
            this.f86244A.setValue(c20204c);
            C15836a.f84054a.m80962q(m8338O()).mo80953a("时间范围更新: " + c20204c, new Object[0]);
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80959n("无效的时间范围 start=" + j10 + ", end=" + j11, new Object[0]);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m83161w0(float f10, float f11, float f12) {
        this.f86246C.setValue(Float.valueOf(f10));
        this.f86248E.setValue(new C20232n<>(Float.valueOf(f11), Float.valueOf(f12)));
        C15836a.f84054a.m80962q(m8338O()).mo80953a("视频变换更新: uiScale=" + f10 + ", uiOffset=(" + f11 + ", " + f12 + ")", new Object[0]);
    }

    /* JADX INFO: renamed from: nn.j$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

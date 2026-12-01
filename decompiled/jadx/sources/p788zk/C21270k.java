package p788zk;

import android.content.Context;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.jieli.jl_rcsp.constant.Command;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p736xk.C20202a;
import p736xk.C20204c;
import p736xk.C20205d;
import p736xk.EnumC20203b;
import p739xn.C20221e0;
import p739xn.C20234p;
import p762yk.C20694b;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: zk.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C21270k extends AbstractC1062w0 {

    /* JADX INFO: renamed from: I */
    public static final a f103017I = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Integer> f103018A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Integer> f103019B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2057v<String> f103020C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2021a0<String> f103021D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2057v<String> f103022E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2021a0<String> f103023F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2057v<String> f103024G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2021a0<String> f103025H;

    /* JADX INFO: renamed from: r */
    public C20694b f103026r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<C20205d> f103027s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<C20205d> f103028t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<C20202a> f103029u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<C20202a> f103030v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<C20204c> f103031w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<C20204c> f103032x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<EnumC20203b> f103033y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<EnumC20203b> f103034z;

    /* JADX INFO: renamed from: zk.k$b */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$loadVideo$1", m71961f = "VideoCropViewModel.kt", m71962l = {119, 130, 157, 162}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f103035h;

        /* JADX INFO: renamed from: i */
        public Object f103036i;

        /* JADX INFO: renamed from: j */
        public int f103037j;

        /* JADX INFO: renamed from: k */
        public int f103038k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f103039l;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f103041n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f103041n = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = C21270k.this.new b(this.f103041n, interfaceC2014e);
            bVar.f103039l = obj;
            return bVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x0198, code lost:
        
            if (r0.emit("视频加载成功", r24) == r4) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x01e0, code lost:
        
            if (r2.emit(r5, r24) == r4) goto L42;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f103039l;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103038k;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 2) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 3) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 4) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                C21270k.this.f103033y.setValue(EnumC20203b.LOADING);
                C20694b c20694b = C21270k.this.f103026r;
                if (c20694b == null) {
                    C21270k c21270k = C21270k.this;
                    c21270k.f103033y.setValue(EnumC20203b.FAILED);
                    InterfaceC2057v interfaceC2057v = c21270k.f103020C;
                    this.f103039l = C13441l.m71974a(interfaceC20877n0);
                    this.f103035h = C13441l.m71974a(interfaceC20877n0);
                    this.f103037j = 0;
                    this.f103038k = 1;
                    if (interfaceC2057v.emit("VideoProcessor未初始化", this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q("VideoCropViewModel").mo80953a("开始加载视频: " + this.f103041n, new Object[0]);
                C20205d c20205dM97298g = c20694b.m97298g(this.f103041n);
                if (c20205dM97298g == null) {
                    C21270k.this.f103033y.setValue(EnumC20203b.FAILED);
                    InterfaceC2057v interfaceC2057v2 = C21270k.this.f103020C;
                    this.f103039l = C13441l.m71974a(interfaceC20877n0);
                    this.f103035h = C13441l.m71974a(c20694b);
                    this.f103036i = C13441l.m71974a(c20205dM97298g);
                    this.f103038k = 2;
                    if (interfaceC2057v2.emit("加载视频失败，无法读取视频信息。请确保文件存在且格式正确。", this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                aVar.m80962q("VideoCropViewModel").mo80956h("视频加载成功: " + c20205dM97298g.m95547d() + "x" + c20205dM97298g.m95546c() + ", " + c20205dM97298g.m95544a() + "ms", new Object[0]);
                C21270k.this.f103027s.setValue(c20205dM97298g);
                C21270k.this.f103029u.setValue(new C20202a(c20205dM97298g.m95547d(), c20205dM97298g.m95546c(), 0, 0, c20205dM97298g.m95547d(), c20205dM97298g.m95546c(), null, null, null, 448, null));
                C21270k.this.f103031w.setValue(new C20204c(c20205dM97298g.m95544a(), 0L, c20205dM97298g.m95544a()));
                C21270k.this.f103033y.setValue(EnumC20203b.READY);
                InterfaceC2057v interfaceC2057v3 = C21270k.this.f103024G;
                this.f103039l = C13441l.m71974a(interfaceC20877n0);
                this.f103035h = C13441l.m71974a(c20694b);
                this.f103036i = C13441l.m71974a(c20205dM97298g);
                this.f103038k = 3;
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("VideoCropViewModel").mo80955c(e10, "加载视频异常", new Object[0]);
                C21270k.this.f103033y.setValue(EnumC20203b.FAILED);
                InterfaceC2057v interfaceC2057v4 = C21270k.this.f103020C;
                String str = "加载视频异常: " + e10.getMessage();
                this.f103039l = C13441l.m71974a(interfaceC20877n0);
                this.f103035h = C13441l.m71974a(e10);
                this.f103036i = null;
                this.f103038k = 4;
            }
        }
    }

    /* JADX INFO: renamed from: zk.k$c */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$reset$1", m71961f = "VideoCropViewModel.kt", m71962l = {222}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103042h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103042h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103024G;
                this.f103042h = 1;
                if (interfaceC2057v.emit("已重置为全屏全时长", this) == objM10689f) {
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

    /* JADX INFO: renamed from: zk.k$d */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$1", m71961f = "VideoCropViewModel.kt", m71962l = {252}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103044h;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103044h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103020C;
                this.f103044h = 1;
                if (interfaceC2057v.emit("当前状态不允许开始裁剪", this) == objM10689f) {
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

    /* JADX INFO: renamed from: zk.k$e */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$2", m71961f = "VideoCropViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103046h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103046h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103020C;
                this.f103046h = 1;
                if (interfaceC2057v.emit("裁剪参数不合法", this) == objM10689f) {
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

    /* JADX INFO: renamed from: zk.k$f */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$3", m71961f = "VideoCropViewModel.kt", m71962l = {267}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103048h;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103048h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103020C;
                this.f103048h = 1;
                if (interfaceC2057v.emit("时间范围参数不合法", this) == objM10689f) {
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

    /* JADX INFO: renamed from: zk.k$g */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$4", m71961f = "VideoCropViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103050h;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103050h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103024G;
                this.f103050h = 1;
                if (interfaceC2057v.emit("未设置任何裁剪，无需处理", this) == objM10689f) {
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

    /* JADX INFO: renamed from: zk.k$h */
    public static final class h implements C20694b.b {

        /* JADX INFO: renamed from: zk.k$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$5$onCancel$1", m71961f = "VideoCropViewModel.kt", m71962l = {321}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f103053h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C21270k f103054i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C21270k c21270k, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f103054i = c21270k;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f103054i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f103053h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f103054i.f103024G;
                    this.f103053h = 1;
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

        /* JADX INFO: renamed from: zk.k$h$b */
        @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$5$onError$1", m71961f = "VideoCropViewModel.kt", m71962l = {312}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f103055h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C21270k f103056i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f103057j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C21270k c21270k, String str, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f103056i = c21270k;
                this.f103057j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f103056i, this.f103057j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f103055h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f103056i.f103020C;
                    String str = this.f103057j;
                    this.f103055h = 1;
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

        /* JADX INFO: renamed from: zk.k$h$c */
        @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$5$onSuccess$1", m71961f = "VideoCropViewModel.kt", m71962l = {302, 303}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f103058h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C21270k f103059i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f103060j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C21270k c21270k, String str, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f103059i = c21270k;
                this.f103060j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f103059i, this.f103060j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
            
                if (r5.emit("裁剪成功", r4) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f103058h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f103059i.f103022E;
                    String str = this.f103060j;
                    this.f103058h = 1;
                    if (interfaceC2057v.emit(str, this) != objM10689f) {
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
                InterfaceC2057v interfaceC2057v2 = this.f103059i.f103024G;
                this.f103058h = 2;
            }
        }

        public h() {
        }

        @Override // p762yk.C20694b.b
        public void onCancel() {
            C21270k.this.f103033y.setValue(EnumC20203b.READY);
            C21270k.this.f103018A.setValue(0);
            C20852i.m97865d(C1064x0.m5375a(C21270k.this), null, null, new a(C21270k.this, null), 3, null);
            C15836a.f84054a.m80962q("VideoCropViewModel").mo80959n("裁剪已取消", new Object[0]);
        }

        @Override // p762yk.C20694b.b
        public void onError(String str) {
            str.getClass();
            C21270k.this.f103033y.setValue(EnumC20203b.FAILED);
            C21270k.this.f103018A.setValue(0);
            C20852i.m97865d(C1064x0.m5375a(C21270k.this), null, null, new b(C21270k.this, str, null), 3, null);
            C15836a.f84054a.m80962q("VideoCropViewModel").mo80954b("裁剪失败: " + str, new Object[0]);
        }

        @Override // p762yk.C20694b.b
        public void onProgress(int i10) {
            C21270k.this.f103018A.setValue(Integer.valueOf(i10));
        }

        @Override // p762yk.C20694b.b
        public void onSuccess(String str) {
            str.getClass();
            C21270k.this.f103033y.setValue(EnumC20203b.SUCCESS);
            C21270k.this.f103018A.setValue(100);
            C20852i.m97865d(C1064x0.m5375a(C21270k.this), null, null, new c(C21270k.this, str, null), 3, null);
            C15836a.f84054a.m80962q("VideoCropViewModel").mo80956h("裁剪成功: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: zk.k$i */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$info$1$1", m71961f = "VideoCropViewModel.kt", m71962l = {Command.CMD_PHONE_NUMBER_PLAY_MODE}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103061h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103061h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103020C;
                this.f103061h = 1;
                if (interfaceC2057v.emit("视频未加载", this) == objM10689f) {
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

    /* JADX INFO: renamed from: zk.k$j */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropViewModel$startCrop$processor$1$1", m71961f = "VideoCropViewModel.kt", m71962l = {234}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103063h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21270k.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103063h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C21270k.this.f103020C;
                this.f103063h = 1;
                if (interfaceC2057v.emit("VideoProcessor未初始化", this) == objM10689f) {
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

    public C21270k() {
        InterfaceC2058w<C20205d> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f103027s = interfaceC2058wM8759a;
        this.f103028t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C20202a> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f103029u = interfaceC2058wM8759a2;
        this.f103030v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<C20204c> interfaceC2058wM8759a3 = C2045m0.m8759a(null);
        this.f103031w = interfaceC2058wM8759a3;
        this.f103032x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<EnumC20203b> interfaceC2058wM8759a4 = C2045m0.m8759a(EnumC20203b.IDLE);
        this.f103033y = interfaceC2058wM8759a4;
        this.f103034z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<Integer> interfaceC2058wM8759a5 = C2045m0.m8759a(0);
        this.f103018A = interfaceC2058wM8759a5;
        this.f103019B = C2030f.m8696b(interfaceC2058wM8759a5);
        EnumC1304a enumC1304a = EnumC1304a.DROP_OLDEST;
        InterfaceC2057v<String> interfaceC2057vM8675a = C2025c0.m8675a(0, 1, enumC1304a);
        this.f103020C = interfaceC2057vM8675a;
        this.f103021D = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2057v<String> interfaceC2057vM8675a2 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f103022E = interfaceC2057vM8675a2;
        this.f103023F = C2030f.m8695a(interfaceC2057vM8675a2);
        InterfaceC2057v<String> interfaceC2057vM8675a3 = C2025c0.m8675a(0, 1, enumC1304a);
        this.f103024G = interfaceC2057vM8675a3;
        this.f103025H = C2030f.m8695a(interfaceC2057vM8675a3);
    }

    /* JADX INFO: renamed from: O */
    public final void m99115O() {
        C20694b c20694b = this.f103026r;
        if (c20694b != null) {
            c20694b.m97295d();
        }
        C15836a.f84054a.m80962q("VideoCropViewModel").mo80953a("取消裁剪", new Object[0]);
    }

    /* JADX INFO: renamed from: P */
    public final InterfaceC2021a0<String> m99116P() {
        return this.f103021D;
    }

    /* JADX INFO: renamed from: Q */
    public final InterfaceC2041k0<EnumC20203b> m99117Q() {
        return this.f103034z;
    }

    /* JADX INFO: renamed from: R */
    public final InterfaceC2041k0<Integer> m99118R() {
        return this.f103019B;
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2021a0<String> m99119S() {
        return this.f103023F;
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<C20204c> m99120T() {
        return this.f103032x;
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2021a0<String> m99121U() {
        return this.f103025H;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<C20205d> m99122V() {
        return this.f103028t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W */
    public final void m99123W(Context context) {
        context.getClass();
        if (this.f103026r == null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            this.f103026r = new C20694b(applicationContext, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: X */
    public final boolean m99124X(C20204c c20204c) {
        return c20204c.m95541e() == 0 && c20204c.m95539c() == c20204c.m95542f();
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m99125Y(C20202a c20202a, C20205d c20205d) {
        return c20202a.m95531e() == 0 && c20202a.m95532f() == 0 && c20202a.m95530d() == c20205d.m95547d() && c20202a.m95529c() == c20205d.m95546c();
    }

    /* JADX INFO: renamed from: Z */
    public final void m99126Z(String str) {
        str.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), C20834e1.m97804b(), null, new b(str, null), 2, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m99127a0() {
        C20205d value = this.f103027s.getValue();
        if (value == null) {
            return;
        }
        this.f103029u.setValue(new C20202a(value.m95547d(), value.m95546c(), 0, 0, value.m95547d(), value.m95546c(), null, null, null, 448, null));
        this.f103031w.setValue(new C20204c(value.m95544a(), 0L, value.m95544a()));
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new c(null), 3, null);
        C15836a.f84054a.m80962q("VideoCropViewModel").mo80953a("重置裁剪参数", new Object[0]);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m99128b0() {
        C20694b c20694b = this.f103026r;
        if (c20694b == null) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new j(null), 3, null);
            return;
        }
        C20205d value = this.f103027s.getValue();
        if (value == null) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new i(null), 3, null);
            return;
        }
        C20202a value2 = this.f103029u.getValue();
        C20204c value3 = this.f103031w.getValue();
        if (!this.f103033y.getValue().m95536b()) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
            return;
        }
        if (value2 != null && !value2.m95533g()) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(null), 3, null);
            return;
        }
        if (value3 != null && !value3.m95543g()) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new f(null), 3, null);
            return;
        }
        boolean z10 = (value2 == null || m99125Y(value2, value)) ? false : true;
        boolean z11 = (value3 == null || m99124X(value3)) ? false : true;
        if (!z10 && !z11) {
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new g(null), 3, null);
            return;
        }
        this.f103033y.setValue(EnumC20203b.PROCESSING);
        this.f103018A.setValue(0);
        C15836a.f84054a.m80962q("VideoCropViewModel").mo80956h("开始视频裁剪，画面裁剪:" + z10 + ", 时长裁剪:" + z11, new Object[0]);
        if (!z10) {
            value2 = null;
        }
        c20694b.m97297f(value, value2, z11 ? value3 : null, new h());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m99129c0(int i10, int i11, int i12, int i13) {
        C20205d value = this.f103027s.getValue();
        if (value == null) {
            return;
        }
        this.f103029u.setValue(new C20202a(value.m95547d(), value.m95546c(), i10, i11, i12, i13, null, null, null, 448, null));
        C15836a.f84054a.m80962q("VideoCropViewModel").mo80953a("更新裁剪参数: (" + i10 + ", " + i11 + ", " + i12 + ", " + i13 + ")", new Object[0]);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m99130d0(long j10, long j11) {
        C20205d value = this.f103027s.getValue();
        if (value == null) {
            return;
        }
        this.f103031w.setValue(new C20204c(value.m95544a(), j10, j11));
        C15836a.f84054a.m80962q("VideoCropViewModel").mo80953a("更新时间范围: " + j10 + " - " + j11, new Object[0]);
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C15836a.f84054a.m80962q("VideoCropViewModel").mo80953a("ViewModel cleared", new Object[0]);
    }

    /* JADX INFO: renamed from: zk.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

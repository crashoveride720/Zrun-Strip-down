package com.zijun.zrun.p266ui.device.dial;

import android.content.Context;
import android.net.Uri;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.qix.library.bean.VideoDialInfoReturn;
import com.qix.library.sdk.DialTool;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16041c7;
import nl.C16504d0;
import no.InterfaceC16567l;
import p009a8.C0154h;
import p009a8.C0162p;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.C17778z;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.C18172i;
import p611rl.InterfaceC18164a;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p766yo.C20917x0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import to.C18912h;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12537b extends C1637f {

    /* JADX INFO: renamed from: S */
    public static final b f70642S = new b(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Integer> f70643A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Integer> f70644B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<c> f70645C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<c> f70646D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<Integer> f70647E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Integer> f70648F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<String> f70649G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<String> f70650H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<String> f70651I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<String> f70652J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2058w<String> f70653K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2041k0<String> f70654L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2057v<e> f70655M;

    /* JADX INFO: renamed from: N */
    public final InterfaceC2021a0<e> f70656N;

    /* JADX INFO: renamed from: O */
    public int f70657O;

    /* JADX INFO: renamed from: P */
    public C18172i f70658P;

    /* JADX INFO: renamed from: Q */
    public VideoDialInfoReturn f70659Q;

    /* JADX INFO: renamed from: R */
    public final n f70660R;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<Uri> f70661s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<Uri> f70662t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Integer> f70663u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Integer> f70664v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<String> f70665w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<String> f70666x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<d> f70667y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<d> f70668z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$1", m71961f = "VideoDialViewModel.kt", m71962l = {111}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70669h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$a$a, reason: collision with other inner class name */
        public static final class C21620a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12537b f70671a;

            public C21620a(C12537b c12537b) {
                this.f70671a = c12537b;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(VideoDialInfoReturn videoDialInfoReturn, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (videoDialInfoReturn != null) {
                    this.f70671a.f70659Q = videoDialInfoReturn;
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70669h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<VideoDialInfoReturn> interfaceC2041k0M86927s2 = C17762r.f90892k1.m86958a().m86927s2();
                C21620a c21620a = new C21620a(C12537b.this);
                this.f70669h = 1;
                if (interfaceC2041k0M86927s2.mo1397a(c21620a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$c */
    public enum c {
        IDLE,
        CONVERTING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f70677f = C13782b.m73170a(m67963a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$d */
    public enum d {
        IDLE,
        PUSHING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f70683f = C13782b.m73170a(m67964a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$f */
    public static final class f implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f70692b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f70693c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f70694d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f70695e;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$convertToAvi$1$onCancel$1", m71961f = "VideoDialViewModel.kt", m71962l = {585}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70696h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70697i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12537b c12537b, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70697i = c12537b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70697i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70696h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f70697i.m8338O()).mo80959n("AVI视频转换被取消", new Object[0]);
                    this.f70697i.f70645C.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f70697i.f70655M;
                    e.C21621e c21621e = new e.C21621e("AVI转换被取消");
                    this.f70696h = 1;
                    if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$f$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$convertToAvi$1$onError$1", m71961f = "VideoDialViewModel.kt", m71962l = {604, 605, 608}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f70698h;

            /* JADX INFO: renamed from: i */
            public int f70699i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f70700j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f70701k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C12537b f70702l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f70703m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C12537b c12537b, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70700j = str;
                this.f70701k = th2;
                this.f70702l = c12537b;
                this.f70703m = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70700j, this.f70701k, this.f70702l, this.f70703m, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x00c0, code lost:
            
                if (r10.emit(r2, r9) == r0) goto L30;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x00e9, code lost:
            
                if (r10.emit(r3, r9) == r0) goto L30;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                String str;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70699i;
                if (i10 != 0) {
                    if (i10 == 1) {
                        str = (String) this.f70698h;
                        C20234p.m95621b(obj);
                        InterfaceC2057v interfaceC2057v = this.f70702l.f70655M;
                        e.a aVar = e.a.f70684a;
                        this.f70698h = C13441l.m71974a(str);
                        this.f70699i = 2;
                    } else {
                        if (i10 != 2 && i10 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    this.f70702l.m67945k0(this.f70703m);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String message = this.f70700j;
                if (message == null) {
                    Throwable th2 = this.f70701k;
                    message = th2 != null ? th2.getMessage() : null;
                    if (message == null) {
                        message = "";
                    }
                }
                str = message;
                C15836a.a aVar2 = C15836a.f84054a;
                aVar2.m80962q(this.f70702l.m8338O()).mo80954b("AVI视频转换错误：".concat(str), new Object[0]);
                Object value = this.f70702l.f70651I.getValue();
                C12537b c12537b = this.f70702l;
                if (value != null) {
                    aVar2.m80962q(c12537b.m8338O()).mo80959n("AVI转换失败，但MP4可用，提供降级方案", new Object[0]);
                    this.f70702l.f70645C.setValue(c.SUCCESS);
                    this.f70702l.f70647E.setValue(C13431b.m71958e(100));
                    InterfaceC2057v interfaceC2057v2 = this.f70702l.f70655M;
                    e.f fVar = new e.f("MP4转换成功，AVI转换失败");
                    this.f70698h = C13441l.m71974a(str);
                    this.f70699i = 1;
                    if (interfaceC2057v2.emit(fVar, this) != objM10689f) {
                        InterfaceC2057v interfaceC2057v3 = this.f70702l.f70655M;
                        e.a aVar3 = e.a.f70684a;
                        this.f70698h = C13441l.m71974a(str);
                        this.f70699i = 2;
                    }
                } else {
                    c12537b.f70645C.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v4 = this.f70702l.f70655M;
                    e.C21621e c21621e = new e.C21621e("AVI转换失败：".concat(str));
                    this.f70698h = C13441l.m71974a(str);
                    this.f70699i = 3;
                }
                return objM10689f;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$f$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$convertToAvi$1$onFinish$1", m71961f = "VideoDialViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70704h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70705i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f70706j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f70707k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f70708l;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$f$c$a */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$convertToAvi$1$onFinish$1$1", m71961f = "VideoDialViewModel.kt", m71962l = {558, 559, 560}, m71963m = "invokeSuspend")
            public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70709h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C12537b f70710i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C12537b c12537b, InterfaceC2014e<? super a> interfaceC2014e) {
                    super(1, interfaceC2014e);
                    this.f70710i = c12537b;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                    return new a(this.f70710i, interfaceC2014e);
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
                
                    if (r7.emit(r1, r6) == r0) goto L20;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70709h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q(this.f70710i.m8338O()).mo80956h("=== 双格式转换完成，发送ConvertComplete事件 ===", new Object[0]);
                        InterfaceC2057v interfaceC2057v = this.f70710i.f70655M;
                        e.a aVar = e.a.f70684a;
                        this.f70709h = 1;
                        if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                    } else if (i10 == 2) {
                        C20234p.m95621b(obj);
                        InterfaceC2057v interfaceC2057v2 = this.f70710i.f70655M;
                        e.f fVar = new e.f("视频转换完成（MP4+AVI）");
                        this.f70709h = 3;
                    } else {
                        if (i10 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                    this.f70709h = 2;
                    if (C20917x0.m98062a(50L, this) != objM10689f) {
                        InterfaceC2057v interfaceC2057v3 = this.f70710i.f70655M;
                        e.f fVar2 = new e.f("视频转换完成（MP4+AVI）");
                        this.f70709h = 3;
                    }
                    return objM10689f;
                }

                @Override // no.InterfaceC16567l
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C12537b c12537b, String str, String str2, String str3, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70705i = c12537b;
                this.f70706j = str;
                this.f70707k = str2;
                this.f70708l = str3;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f70705i, this.f70706j, this.f70707k, this.f70708l, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70704h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(this.f70705i.m8338O()).mo80956h("第二阶段完成：AVI文件生成成功 - " + this.f70706j, new Object[0]);
                this.f70705i.f70645C.setValue(c.SUCCESS);
                this.f70705i.f70653K.setValue(this.f70706j);
                this.f70705i.f70649G.setValue(this.f70706j);
                this.f70705i.f70647E.setValue(C13431b.m71958e(100));
                this.f70705i.f70665w.setValue(this.f70706j);
                C12537b c12537b = this.f70705i;
                c12537b.m8339P(new a(c12537b, null));
                this.f70705i.m67938A0(this.f70706j, this.f70707k);
                this.f70705i.m67945k0(this.f70708l);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$f$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$convertToAvi$1$onStatistics$1", m71961f = "VideoDialViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70711h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C0162p f70712i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ long f70713j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C12537b f70714k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C0162p c0162p, long j10, C12537b c12537b, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70712i = c0162p;
                this.f70713j = j10;
                this.f70714k = c12537b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f70712i, this.f70713j, this.f70714k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70711h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int iM91900l = C18912h.m91900l((int) ((this.f70712i.m785a() / this.f70713j) * ((double) 100)), 0, 100);
                int i10 = (iM91900l / 2) + 50;
                this.f70714k.f70647E.setValue(C13431b.m71958e(i10));
                C15836a.f84054a.m80962q(this.f70714k.m8338O()).mo80953a("AVI转换进度：" + iM91900l + "% -> 总进度：" + i10 + "%", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public f(String str, String str2, String str3, long j10) {
            this.f70692b = str;
            this.f70693c = str2;
            this.f70694d = str3;
            this.f70695e = j10;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new a(c12537b, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new b(str, th2, c12537b, this.f70694d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new c(c12537b, this.f70692b, this.f70693c, this.f70694d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new d(c0162p, this.f70695e, c12537b, null));
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$convertToAvi$2", m71961f = "VideoDialViewModel.kt", m71962l = {619}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70715h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f70717j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Exception exc, InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70717j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new g(this.f70717j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70715h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12537b.this.f70655M;
                e.C21621e c21621e = new e.C21621e("AVI转换启动失败: " + this.f70717j.getMessage());
                this.f70715h = 1;
                if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$deleteVideo$1", m71961f = "VideoDialViewModel.kt", m71962l = {658}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70718h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C16504d0 f70719i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C16504d0 c16504d0, InterfaceC2014e<? super h> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70719i = c16504d0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new h(this.f70719i, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70718h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16041c7 interfaceC16041c7Mo66929G = C17726d0.f90531a.m86442b().mo66929G();
                C16504d0 c16504d0 = this.f70719i;
                this.f70718h = 1;
                if (interfaceC16041c7Mo66929G.mo81759b(c16504d0, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            String strM82954d = this.f70719i.m82954d();
            String strM82951a = this.f70719i.m82951a();
            File file = new File(strM82954d);
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(strM82951a);
            if (file2.exists()) {
                file2.delete();
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$handleEditedVideo$1", m71961f = "VideoDialViewModel.kt", m71962l = {162}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70720h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new i(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70720h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12537b.this.f70655M;
                e.g gVar = e.g.f70690a;
                this.f70720h = 1;
                if (interfaceC2057v.emit(gVar, this) == objM10689f) {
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
            return ((i) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$resetUIState$1", m71961f = "VideoDialViewModel.kt", m71962l = {689, 690, 691, 697}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70722h;

        /* JADX INFO: renamed from: i */
        public int f70723i;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new j(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00cb  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x011c, code lost:
        
            if (r1.emit(r3, r8) == r0) goto L31;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2057v interfaceC2057v;
            e.f fVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70723i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80953a("开始重置UI状态", new Object[0]);
                    C12537b.this.f70661s.setValue(null);
                    C12537b.this.f70665w.setValue("");
                    C12537b.this.f70649G.setValue(null);
                    C12537b.this.f70645C.setValue(c.IDLE);
                    C12537b.this.f70667y.setValue(d.IDLE);
                    C12537b.this.f70643A.setValue(C13431b.m71958e(0));
                    C12537b.this.f70647E.setValue(C13431b.m71958e(0));
                    InterfaceC2057v interfaceC2057v2 = C12537b.this.f70655M;
                    e.d dVar = e.d.f70687a;
                    this.f70723i = 1;
                    if (interfaceC2057v2.emit(dVar, this) == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    C20234p.m95621b(obj);
                    interfaceC2057v = C12537b.this.f70655M;
                    fVar = new e.f("已重置到初始状态");
                    this.f70723i = 3;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                        return objM10689f;
                    }
                    C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80953a("UI状态重置完成", new Object[0]);
                } else if (i10 == 3) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80953a("UI状态重置完成", new Object[0]);
                } else {
                    if (i10 != 4) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                this.f70723i = 2;
                if (C20917x0.m98062a(50L, this) != objM10689f) {
                    interfaceC2057v = C12537b.this.f70655M;
                    fVar = new e.f("已重置到初始状态");
                    this.f70723i = 3;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                    }
                    C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80953a("UI状态重置完成", new Object[0]);
                    return C20221e0.f100007a;
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80955c(e10, "重置UI状态失败", new Object[0]);
                InterfaceC2057v interfaceC2057v3 = C12537b.this.f70655M;
                e.C21621e c21621e = new e.C21621e("重置失败: " + e10.getMessage());
                this.f70722h = C13441l.m71974a(e10);
                this.f70723i = 4;
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$saveVideInfo$1", m71961f = "VideoDialViewModel.kt", m71962l = {646}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70725h;

        /* JADX INFO: renamed from: i */
        public Object f70726i;

        /* JADX INFO: renamed from: j */
        public Object f70727j;

        /* JADX INFO: renamed from: k */
        public int f70728k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f70729l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f70730m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, String str2, InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70729l = str;
            this.f70730m = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f70729l, this.f70730m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70728k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16041c7 interfaceC16041c7Mo66929G = C17726d0.f90531a.m86442b().mo66929G();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                if (strM99174n != null && strM99174n.length() != 0) {
                    C16504d0 c16504d0 = new C16504d0(0, strM99174n, this.f70729l, this.f70730m, System.currentTimeMillis(), 1, null);
                    this.f70725h = C13441l.m71974a(interfaceC16041c7Mo66929G);
                    this.f70726i = C13441l.m71974a(strM99174n);
                    this.f70727j = C13441l.m71974a(c16504d0);
                    this.f70728k = 1;
                    if (interfaceC16041c7Mo66929G.mo81760c(c16504d0, this) == objM10689f) {
                        return objM10689f;
                    }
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
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$startPushDial$1", m71961f = "VideoDialViewModel.kt", m71962l = {323, 348, 351, 358, 363}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70731h;

        /* JADX INFO: renamed from: i */
        public Object f70732i;

        /* JADX INFO: renamed from: j */
        public int f70733j;

        /* JADX INFO: renamed from: k */
        public int f70734k;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new l(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:51:0x0130 A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:13:0x0032, B:18:0x0042, B:54:0x0171, B:21:0x0051, B:49:0x0128, B:51:0x0130, B:56:0x0174, B:24:0x005d, B:33:0x0097, B:27:0x0064, B:30:0x0075, B:35:0x009a, B:37:0x00b8, B:39:0x00d3, B:41:0x00d9, B:43:0x00e1, B:45:0x00e7, B:57:0x018a), top: B:66:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x016f  */
        /* JADX WARN: Code duplicated, block: B:56:0x0174 A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:13:0x0032, B:18:0x0042, B:54:0x0171, B:21:0x0051, B:49:0x0128, B:51:0x0130, B:56:0x0174, B:24:0x005d, B:33:0x0097, B:27:0x0064, B:30:0x0075, B:35:0x009a, B:37:0x00b8, B:39:0x00d3, B:41:0x00d9, B:43:0x00e1, B:45:0x00e7, B:57:0x018a), top: B:66:0x0012 }] */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x01ae, code lost:
        
            if (r0.emit(r1, r16) == r8) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x01f9, code lost:
        
            if (r1.emit(r2, r16) == r8) goto L62;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int iM99415k;
            Object objM86989b;
            String str;
            byte[] bArr;
            InterfaceC2057v interfaceC2057v;
            e.C21621e c21621e;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70734k;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 != 2) {
                        if (i10 == 3) {
                            C20234p.m95621b(obj);
                            return C20221e0.f100007a;
                        }
                        if (i10 == 4) {
                            C20234p.m95621b(obj);
                        } else {
                            if (i10 != 5) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            C20234p.m95621b(obj);
                            C17778z.f91519a.m86991c("video_dial");
                        }
                        return C20221e0.f100007a;
                    }
                    int i11 = this.f70733j;
                    bArr = (byte[]) this.f70732i;
                    str = (String) this.f70731h;
                    C20234p.m95621b(obj);
                    iM99415k = i11;
                    objM86989b = obj;
                    if (!((Boolean) objM86989b).booleanValue()) {
                        UpdateManager.getInstance().init(C12537b.this.f70660R, false);
                        UpdateManager.getInstance().startUpdate(bArr);
                        return C20221e0.f100007a;
                    }
                    C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
                    C12537b.this.f70667y.setValue(d.FAILED);
                    interfaceC2057v = C12537b.this.f70655M;
                    c21621e = new e.C21621e("推送表盘失败");
                    this.f70731h = C13441l.m71974a(str);
                    this.f70732i = C13441l.m71974a(bArr);
                    this.f70733j = iM99415k;
                    this.f70734k = 3;
                    if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
                        return objM10689f;
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String str2 = (String) C12537b.this.f70665w.getValue();
                C12537b c12537b = C12537b.this;
                if (str2 == null) {
                    InterfaceC2057v interfaceC2057v2 = c12537b.f70655M;
                    String string = StringUtils.getString(R.string.badge_error_image_crop_required);
                    string.getClass();
                    e.C21621e c21621e2 = new e.C21621e(string);
                    this.f70731h = C13441l.m71974a(str2);
                    this.f70734k = 1;
                    if (interfaceC2057v2.emit(c21621e2, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                c12537b.f70667y.setValue(d.PUSHING);
                C12537b.this.f70643A.setValue(C13431b.m71958e(0));
                if (C12537b.this.f70659Q != null) {
                    C21328y0.a aVar = C21328y0.f103277a;
                    VideoDialInfoReturn videoDialInfoReturn = C12537b.this.f70659Q;
                    videoDialInfoReturn.getClass();
                    iM99415k = aVar.m99415k(videoDialInfoReturn.getBgSupportFlag());
                    VideoDialInfoReturn videoDialInfoReturn2 = C12537b.this.f70659Q;
                    int width = videoDialInfoReturn2 != null ? videoDialInfoReturn2.getWidth() : 0;
                    VideoDialInfoReturn videoDialInfoReturn3 = C12537b.this.f70659Q;
                    byte[] bArrSendVideoFile = DialTool.sendVideoFile(str2, width, videoDialInfoReturn3 != null ? videoDialInfoReturn3.getHeight() : 0, iM99415k, true);
                    C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80953a("表盘数据大小：" + bArrSendVideoFile.length, new Object[0]);
                    C17778z c17778z = C17778z.f91519a;
                    this.f70731h = C13441l.m71974a(str2);
                    this.f70732i = bArrSendVideoFile;
                    this.f70733j = iM99415k;
                    this.f70734k = 2;
                    objM86989b = C17778z.m86989b(c17778z, "video_dial", 0, 0L, this, 6, null);
                    if (objM86989b != objM10689f) {
                        str = str2;
                        bArr = bArrSendVideoFile;
                        if (!((Boolean) objM86989b).booleanValue()) {
                            UpdateManager.getInstance().init(C12537b.this.f70660R, false);
                            UpdateManager.getInstance().startUpdate(bArr);
                            return C20221e0.f100007a;
                        }
                        C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
                        C12537b.this.f70667y.setValue(d.FAILED);
                        interfaceC2057v = C12537b.this.f70655M;
                        c21621e = new e.C21621e("推送表盘失败");
                        this.f70731h = C13441l.m71974a(str);
                        this.f70732i = C13441l.m71974a(bArr);
                        this.f70733j = iM99415k;
                        this.f70734k = 3;
                        if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
                        }
                        return C20221e0.f100007a;
                    }
                } else {
                    C12537b.this.f70667y.setValue(d.FAILED);
                    InterfaceC2057v interfaceC2057v3 = C12537b.this.f70655M;
                    e.C21621e c21621e3 = new e.C21621e("获取主题配置失败");
                    this.f70731h = C13441l.m71974a(str2);
                    this.f70734k = 4;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80955c(e10, "推送表盘失败", new Object[0]);
                C12537b.this.f70667y.setValue(d.FAILED);
                InterfaceC2057v interfaceC2057v4 = C12537b.this.f70655M;
                e.C21621e c21621e4 = new e.C21621e("推送表盘失败: " + e10.getMessage());
                this.f70731h = C13441l.m71974a(e10);
                this.f70732i = null;
                this.f70734k = 5;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$startVideoConversionFromPath$1", m71961f = "VideoDialViewModel.kt", m71962l = {228}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70736h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f70738j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f70739k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$m$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$startVideoConversionFromPath$1$1", m71961f = "VideoDialViewModel.kt", m71962l = {245}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70740h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70741i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Exception f70742j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12537b c12537b, Exception exc, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70741i = c12537b;
                this.f70742j = exc;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70741i, this.f70742j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70740h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f70741i.f70655M;
                    e.C21621e c21621e = new e.C21621e("视频转换启动失败: " + this.f70742j.getMessage());
                    this.f70740h = 1;
                    if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context, String str, InterfaceC2014e<? super m> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70738j = context;
            this.f70739k = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new m(this.f70738j, this.f70739k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70736h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C12537b.this.f70645C.setValue(c.CONVERTING);
                    C12537b.this.f70647E.setValue(C13431b.m71958e(0));
                    InterfaceC2057v interfaceC2057v = C12537b.this.f70655M;
                    e.b bVar = e.b.f70685a;
                    this.f70736h = 1;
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
                C20232n c20232nM67947m0 = C12537b.this.m67947m0(this.f70738j);
                String str = (String) c20232nM67947m0.m95606a();
                String str2 = (String) c20232nM67947m0.m95607b();
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C12537b.this.m8338O()).mo80953a("开始双格式视频转换:", new Object[0]);
                aVar.m80962q(C12537b.this.m8338O()).mo80953a("输入: " + this.f70739k, new Object[0]);
                aVar.m80962q(C12537b.this.m8338O()).mo80953a("MP4输出: " + str, new Object[0]);
                aVar.m80962q(C12537b.this.m8338O()).mo80953a("AVI输出: " + str2, new Object[0]);
                C12537b.this.m67944G0(this.f70739k, str, str2);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80955c(e10, "视频转换启动失败", new Object[0]);
                C12537b.this.f70645C.setValue(c.FAILED);
                C12537b c12537b = C12537b.this;
                c12537b.m8339P(new a(c12537b, e10, null));
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$n */
    public static final class n implements UpdateListener {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$n$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$updateListener$1$onUpdateCompleted$1", m71961f = "VideoDialViewModel.kt", m71962l = {406, 407, 408}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70744h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70745i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12537b c12537b, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70745i = c12537b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70745i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
            
                if (r7.emit(r1, r6) == r0) goto L20;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70744h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f70745i.f70655M;
                    e.f fVar = new e.f("表盘推送成功");
                    this.f70744h = 1;
                    if (interfaceC2057v.emit(fVar, this) != objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v2 = this.f70745i.f70655M;
                    e.c cVar = e.c.f70686a;
                    this.f70744h = 3;
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                this.f70744h = 2;
                if (C20917x0.m98062a(50L, this) != objM10689f) {
                    InterfaceC2057v interfaceC2057v3 = this.f70745i.f70655M;
                    e.c cVar2 = e.c.f70686a;
                    this.f70744h = 3;
                }
                return objM10689f;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$n$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$updateListener$1$onUpdateError$1", m71961f = "VideoDialViewModel.kt", m71962l = {419}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70746h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70747i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C12537b c12537b, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70747i = c12537b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70747i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70746h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f70747i.f70655M;
                    e.C21621e c21621e = new e.C21621e("表盘推送失败");
                    this.f70746h = 1;
                    if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

        public n() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80956h("推送表盘进度：" + f10, new Object[0]);
            C12537b.this.f70643A.setValue(Integer.valueOf((int) f10));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80956h("推送表盘成功", new Object[0]);
            C12537b.this.f70667y.setValue(d.SUCCESS);
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new a(c12537b, null));
            UpdateManager.getInstance().close();
            C17778z.f91519a.m86991c("video_dial");
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C15836a.f84054a.m80962q(C12537b.this.m8338O()).mo80954b("推送表盘失败", new Object[0]);
            C12537b.this.f70667y.setValue(d.FAILED);
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new b(c12537b, null));
            UpdateManager.getInstance().close();
            C17778z.f91519a.m86991c("video_dial");
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$validateVideoAccess$2", m71961f = "VideoDialViewModel.kt", m71962l = {182}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70748h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f70750j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Exception exc, InterfaceC2014e<? super o> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70750j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new o(this.f70750j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70748h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12537b.this.f70655M;
                e.C21621e c21621e = new e.C21621e("视频文件无法访问: " + this.f70750j.getMessage());
                this.f70748h = 1;
                if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$p */
    public static final class p implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f70752b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f70753c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f70754d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f70755e;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$p$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$videoFormatConvertDual$1$onCancel$1", m71961f = "VideoDialViewModel.kt", m71962l = {485}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70756h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70757i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12537b c12537b, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70757i = c12537b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70757i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70756h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f70757i.m8338O()).mo80959n("MP4视频转换被取消", new Object[0]);
                    this.f70757i.f70645C.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f70757i.f70655M;
                    e.C21621e c21621e = new e.C21621e("视频转换被取消");
                    this.f70756h = 1;
                    if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$p$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$videoFormatConvertDual$1$onError$1", m71961f = "VideoDialViewModel.kt", m71962l = {499}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f70758h;

            /* JADX INFO: renamed from: i */
            public int f70759i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f70760j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f70761k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C12537b f70762l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f70763m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C12537b c12537b, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70760j = str;
                this.f70761k = th2;
                this.f70762l = c12537b;
                this.f70763m = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70760j, this.f70761k, this.f70762l, this.f70763m, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70759i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f70760j;
                    if (message == null) {
                        Throwable th2 = this.f70761k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    C15836a.f84054a.m80962q(this.f70762l.m8338O()).mo80954b("MP4视频转换错误：".concat(message), new Object[0]);
                    this.f70762l.f70645C.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f70762l.f70655M;
                    e.C21621e c21621e = new e.C21621e("MP4转换失败：".concat(message));
                    this.f70758h = C13441l.m71974a(message);
                    this.f70759i = 1;
                    if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f70762l.m67945k0(this.f70763m);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$p$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$videoFormatConvertDual$1$onFinish$1", m71961f = "VideoDialViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70764h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12537b f70765i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f70766j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f70767k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f70768l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C12537b c12537b, String str, String str2, String str3, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70765i = c12537b;
                this.f70766j = str;
                this.f70767k = str2;
                this.f70768l = str3;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f70765i, this.f70766j, this.f70767k, this.f70768l, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70764h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(this.f70765i.m8338O()).mo80956h("第一阶段完成：MP4文件生成成功 - " + this.f70766j, new Object[0]);
                this.f70765i.f70651I.setValue(this.f70766j);
                this.f70765i.f70647E.setValue(C13431b.m71958e(50));
                this.f70765i.m67946l0(this.f70767k, this.f70766j, this.f70768l);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$p$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$videoFormatConvertDual$1$onStatistics$1", m71961f = "VideoDialViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70769h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C0162p f70770i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ long f70771j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C12537b f70772k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C0162p c0162p, long j10, C12537b c12537b, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70770i = c0162p;
                this.f70771j = j10;
                this.f70772k = c12537b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f70770i, this.f70771j, this.f70772k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70769h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int iM91900l = C18912h.m91900l((int) ((this.f70770i.m785a() / this.f70771j) * ((double) 100)), 0, 100);
                int i10 = iM91900l / 2;
                this.f70772k.f70647E.setValue(C13431b.m71958e(i10));
                C15836a.f84054a.m80962q(this.f70772k.m8338O()).mo80953a("MP4转换进度：" + iM91900l + "% -> 总进度：" + i10 + "%", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public p(String str, String str2, String str3, long j10) {
            this.f70752b = str;
            this.f70753c = str2;
            this.f70754d = str3;
            this.f70755e = j10;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new a(c12537b, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new b(str, th2, c12537b, this.f70753c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new c(c12537b, this.f70752b, this.f70753c, this.f70754d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C12537b c12537b = C12537b.this;
            c12537b.m8339P(new d(c0162p, this.f70755e, c12537b, null));
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialViewModel$videoFormatConvertDual$2", m71961f = "VideoDialViewModel.kt", m71962l = {510}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70773h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f70775j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Exception exc, InterfaceC2014e<? super q> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70775j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12537b.this.new q(this.f70775j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70773h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12537b.this.f70655M;
                e.C21621e c21621e = new e.C21621e("启动视频转换失败: " + this.f70775j.getMessage());
                this.f70773h = 1;
                if (interfaceC2057v.emit(c21621e, this) == objM10689f) {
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

    public C12537b() {
        InterfaceC2058w<Uri> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f70661s = interfaceC2058wM8759a;
        this.f70662t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(4);
        this.f70663u = interfaceC2058wM8759a2;
        this.f70664v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<String> interfaceC2058wM8759a3 = C2045m0.m8759a(null);
        this.f70665w = interfaceC2058wM8759a3;
        this.f70666x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<d> interfaceC2058wM8759a4 = C2045m0.m8759a(d.IDLE);
        this.f70667y = interfaceC2058wM8759a4;
        this.f70668z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<Integer> interfaceC2058wM8759a5 = C2045m0.m8759a(0);
        this.f70643A = interfaceC2058wM8759a5;
        this.f70644B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<c> interfaceC2058wM8759a6 = C2045m0.m8759a(c.IDLE);
        this.f70645C = interfaceC2058wM8759a6;
        this.f70646D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<Integer> interfaceC2058wM8759a7 = C2045m0.m8759a(0);
        this.f70647E = interfaceC2058wM8759a7;
        this.f70648F = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<String> interfaceC2058wM8759a8 = C2045m0.m8759a(null);
        this.f70649G = interfaceC2058wM8759a8;
        this.f70650H = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<String> interfaceC2058wM8759a9 = C2045m0.m8759a(null);
        this.f70651I = interfaceC2058wM8759a9;
        this.f70652J = C2030f.m8696b(interfaceC2058wM8759a9);
        InterfaceC2058w<String> interfaceC2058wM8759a10 = C2045m0.m8759a(null);
        this.f70653K = interfaceC2058wM8759a10;
        this.f70654L = C2030f.m8696b(interfaceC2058wM8759a10);
        InterfaceC2057v<e> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f70655M = interfaceC2057vM8675a;
        this.f70656N = C2030f.m8695a(interfaceC2057vM8675a);
        this.f70657O = -1;
        m8339P(new a(null));
        this.f70660R = new n();
    }

    /* JADX INFO: renamed from: A0 */
    public final void m67938A0(String str, String str2) {
        m8339P(new k(str, str2, null));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m67939B0(String str) {
        str.getClass();
        this.f70665w.setValue(str);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m67940C0(int i10) {
        this.f70663u.setValue(Integer.valueOf(C18912h.m91900l(i10, 2, 4)));
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置视频时长: " + i10 + "s", new Object[0]);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m67941D0() {
        m8339P(new l(null));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m67942E0(Context context, String str) {
        m8339P(new m(context, str, null));
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m67943F0(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return false;
            }
            try {
                C15836a.f84054a.m80962q(m8338O()).mo80953a("视频文件验证成功，可正常访问", new Object[0]);
                C15099c.m78093a(inputStreamOpenInputStream, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(inputStreamOpenInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "视频文件验证失败", new Object[0]);
            m8339P(new o(e10, null));
            return false;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m67944G0(String str, String str2, String str3) {
        try {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("开始第一阶段：生成MP4预览文件", new Object[0]);
            VideoDialInfoReturn videoDialInfoReturn = this.f70659Q;
            if (videoDialInfoReturn == null) {
                return;
            }
            int width = videoDialInfoReturn != null ? videoDialInfoReturn.getWidth() : 0;
            VideoDialInfoReturn videoDialInfoReturn2 = this.f70659Q;
            int height = videoDialInfoReturn2 != null ? videoDialInfoReturn2.getHeight() : 0;
            int iIntValue = this.f70663u.getValue().intValue();
            long j10 = ((long) iIntValue) * 1000;
            this.f70658P = C18170g.f93269a.m88487d(new C18166c().m88481b("-i", str).m88481b("-ss", "0").m88481b("-t", String.valueOf(iIntValue)).m88481b("-vf", "scale=" + width + SystemInfoUtil.COLON + height + ":force_original_aspect_ratio=disable,setsar=1,fps=24").m88481b("-c:v", "mpeg4").m88481b("-q:v", SpeechSynthesizer.REQUEST_HTTP_DNS_ON).m88481b("-pix_fmt", "yuv420p").m88481b("-c:a", "aac").m88481b("-ar", "44100").m88481b("-ac", SpeechSynthesizer.REQUEST_HTTP_DNS_ON).m88481b("-b:a", "64k").m88481b("-movflags", "+faststart").m88481b(str2), new p(str2, str, str3, j10));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "启动双格式视频转换失败", new Object[0]);
            this.f70645C.setValue(c.FAILED);
            m8339P(new q(e10, null));
        }
    }

    public final InterfaceC2021a0<e> getUiEvents() {
        return this.f70656N;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m67945k0(String str) {
        try {
            new File(str).delete();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("临时文件清理成功: " + str, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80960o(e10, "清理临时文件失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m67946l0(String str, String str2, String str3) {
        try {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("开始第二阶段：生成AVI推送文件", new Object[0]);
            VideoDialInfoReturn videoDialInfoReturn = this.f70659Q;
            if (videoDialInfoReturn == null) {
                return;
            }
            int width = videoDialInfoReturn != null ? videoDialInfoReturn.getWidth() : 0;
            VideoDialInfoReturn videoDialInfoReturn2 = this.f70659Q;
            int height = videoDialInfoReturn2 != null ? videoDialInfoReturn2.getHeight() : 0;
            int iIntValue = this.f70663u.getValue().intValue();
            long j10 = ((long) iIntValue) * 1000;
            this.f70658P = C18170g.f93269a.m88487d(new C18166c().m88481b("-i", str).m88481b("-t", String.valueOf(iIntValue)).m88481b("-vf", "scale=" + width + SystemInfoUtil.COLON + height + ":force_original_aspect_ratio=disable,setsar=1,fps=24").m88481b("-c:v", "mjpeg").m88481b("-q:v", "5").m88481b("-pix_fmt", "yuvj420p").m88481b("-c:a", "pcm_s16le").m88481b("-ar", "16000").m88481b("-ac", "1").m88481b("-f", "avi").m88481b("-y").m88481b(str3), new f(str3, str2, str, j10));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "启动AVI转换失败", new Object[0]);
            m8339P(new g(e10, null));
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final C20232n<String, String> m67947m0(Context context) {
        File file = new File(context.getExternalFilesDir(null), "converted_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        return new C20232n<>(new File(file, "v_" + jCurrentTimeMillis + "_preview.mp4").getAbsolutePath(), new File(file, "v_" + jCurrentTimeMillis + "_push.avi").getAbsolutePath());
    }

    /* JADX INFO: renamed from: n0 */
    public final void m67948n0(C16504d0 c16504d0) {
        c16504d0.getClass();
        m8339P(new h(c16504d0, null));
    }

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2026d<List<C16504d0>> m67949o0() {
        InterfaceC16041c7 interfaceC16041c7Mo66929G = C17726d0.f90531a.m86442b().mo66929G();
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        strM99174n.getClass();
        return interfaceC16041c7Mo66929G.mo81758a(strM99174n);
    }

    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2041k0<Integer> m67950p0() {
        return this.f70648F;
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC2041k0<c> m67951q0() {
        return this.f70646D;
    }

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC2041k0<String> m67952r0() {
        return this.f70654L;
    }

    /* JADX INFO: renamed from: s0 */
    public final InterfaceC2041k0<String> m67953s0() {
        return this.f70652J;
    }

    /* JADX INFO: renamed from: t0 */
    public final InterfaceC2041k0<String> m67954t0() {
        return this.f70650H;
    }

    /* JADX INFO: renamed from: u0 */
    public final InterfaceC2041k0<Integer> m67955u0() {
        return this.f70644B;
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC2041k0<d> m67956v0() {
        return this.f70668z;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<Integer> m67957w0() {
        return this.f70664v;
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<Uri> m67958x0() {
        return this.f70662t;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m67959y0(Context context, String str, int i10) {
        context.getClass();
        str.getClass();
        m67940C0(i10);
        this.f70661s.setValue(Uri.fromFile(new File(str)));
        m8339P(new i(null));
        C15836a.f84054a.m80962q(m8338O()).mo80953a("收到编辑后视频: " + str + ", 目标时长: " + i10 + "s", new Object[0]);
        m67942E0(context, str);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m67960z0() {
        m8339P(new j(null));
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e */
    public static abstract class e {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$a */
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            public static final a f70684a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$b */
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            public static final b f70685a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$c */
        public static final class c extends e {

            /* JADX INFO: renamed from: a */
            public static final c f70686a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$d */
        public static final class d extends e {

            /* JADX INFO: renamed from: a */
            public static final d f70687a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$e, reason: collision with other inner class name */
        public static final class C21621e extends e {

            /* JADX INFO: renamed from: a */
            public final String f70688a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21621e(String str) {
                super(null);
                str.getClass();
                this.f70688a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m67965a() {
                return this.f70688a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21621e) && C15526s.m79938b(this.f70688a, ((C21621e) obj).f70688a);
            }

            public int hashCode() {
                return this.f70688a.hashCode();
            }

            public String toString() {
                return "ShowError(error=" + this.f70688a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$f */
        public static final class f extends e {

            /* JADX INFO: renamed from: a */
            public final String f70689a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(null);
                str.getClass();
                this.f70689a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && C15526s.m79938b(this.f70689a, ((f) obj).f70689a);
            }

            public int hashCode() {
                return this.f70689a.hashCode();
            }

            public String toString() {
                return "ShowToast(message=" + this.f70689a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.b$e$g */
        public static final class g extends e {

            /* JADX INFO: renamed from: a */
            public static final g f70690a = new g();

            public g() {
                super(null);
            }
        }

        public /* synthetic */ e(C15509j c15509j) {
            this();
        }

        public e() {
        }
    }
}

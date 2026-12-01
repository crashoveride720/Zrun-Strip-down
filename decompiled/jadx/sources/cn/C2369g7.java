package cn;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.qix.library.bean.BadgeInfoReturn;
import com.qix.library.bean.VideoDialInfoReturn;
import com.qix.library.sdk.DialTool;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import jo.C15098b;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import nl.C16505e;
import no.InterfaceC16567l;
import no.InterfaceC16572q;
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
import p585ql.C17762r;
import p585ql.C17774x;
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
import p739xn.C20238t;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import to.C18912h;

/* JADX INFO: renamed from: cn.g7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2369g7 extends C1637f {

    /* JADX INFO: renamed from: Z */
    public static final b f10773Z = new b(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<c> f10774A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<c> f10775B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Integer> f10776C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Integer> f10777D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<String> f10778E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<String> f10779F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<String> f10780G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<String> f10781H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<String> f10782I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<String> f10783J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2058w<d> f10784K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2041k0<d> f10785L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2058w<Boolean> f10786M;

    /* JADX INFO: renamed from: N */
    public final InterfaceC2041k0<Boolean> f10787N;

    /* JADX INFO: renamed from: O */
    public final InterfaceC2058w<Integer> f10788O;

    /* JADX INFO: renamed from: P */
    public final InterfaceC2041k0<Integer> f10789P;

    /* JADX INFO: renamed from: Q */
    public final InterfaceC2057v<e> f10790Q;

    /* JADX INFO: renamed from: R */
    public final InterfaceC2021a0<e> f10791R;

    /* JADX INFO: renamed from: S */
    public VideoDialInfoReturn f10792S;

    /* JADX INFO: renamed from: T */
    public int f10793T;

    /* JADX INFO: renamed from: U */
    public C18172i f10794U;

    /* JADX INFO: renamed from: V */
    public final C17774x f10795V;

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<String> f10796W;

    /* JADX INFO: renamed from: X */
    public final InterfaceC2041k0<List<C16505e>> f10797X;

    /* JADX INFO: renamed from: Y */
    public final q f10798Y;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<Integer> f10799s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<Integer> f10800t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Uri> f10801u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Uri> f10802v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<String> f10803w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<String> f10804x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Boolean> f10805y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Boolean> f10806z;

    /* JADX INFO: renamed from: cn.g7$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$1", m71961f = "VideoViewModel.kt", m71962l = {202}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10807h;

        /* JADX INFO: renamed from: cn.g7$a$a, reason: collision with other inner class name */
        public static final class C21465a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2369g7 f10809a;

            public C21465a(C2369g7 c2369g7) {
                this.f10809a = c2369g7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(VideoDialInfoReturn videoDialInfoReturn, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (videoDialInfoReturn != null) {
                    this.f10809a.f10792S = videoDialInfoReturn;
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10807h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<VideoDialInfoReturn> interfaceC2041k0M86927s2 = C17762r.f90892k1.m86958a().m86927s2();
                C21465a c21465a = new C21465a(C2369g7.this);
                this.f10807h = 1;
                if (interfaceC2041k0M86927s2.mo1397a(c21465a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.g7$c */
    public enum c {
        IDLE,
        CONVERTING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f10815f = C13782b.m73170a(m10023a());
    }

    /* JADX INFO: renamed from: cn.g7$d */
    public enum d {
        IDLE,
        PUSHING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f10821f = C13782b.m73170a(m10024a());
    }

    /* JADX INFO: renamed from: cn.g7$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$clearVideoSelection$1", m71961f = "VideoViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10829h;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new f(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f10829h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2369g7.this.f10805y.setValue(C13431b.m71954a(false));
            C2369g7.this.f10780G.setValue(null);
            C2369g7.this.f10782I.setValue(null);
            C2369g7.this.f10774A.setValue(c.IDLE);
            C2369g7.this.f10784K.setValue(d.IDLE);
            C2369g7.this.f10776C.setValue(C13431b.m71958e(0));
            C2369g7.this.f10801u.setValue(null);
            C2369g7.this.f10803w.setValue(null);
            C2369g7.this.f10778E.setValue(null);
            C15836a.f84054a.m80962q(C2369g7.this.m8338O()).mo80953a("已清空视频选择状态", new Object[0]);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$g */
    public static final class g implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f10832b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f10833c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f10834d;

        /* JADX INFO: renamed from: cn.g7$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$convertToAvi$1$onCancel$1", m71961f = "VideoViewModel.kt", m71962l = {648}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10835h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10836i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2369g7 c2369g7, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10836i = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10836i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10835h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f10836i.m8338O()).mo80959n("AVI视频转换被取消", new Object[0]);
                    this.f10836i.f10774A.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f10836i.f10790Q;
                    String string = StringUtils.getString(R.string.badge_error_avi_convert_canceled);
                    string.getClass();
                    e.C21466e c21466e = new e.C21466e(string);
                    this.f10835h = 1;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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

        /* JADX INFO: renamed from: cn.g7$g$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$convertToAvi$1$onError$1", m71961f = "VideoViewModel.kt", m71962l = {668, 671}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f10837h;

            /* JADX INFO: renamed from: i */
            public int f10838i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f10839j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f10840k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C2369g7 f10841l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f10842m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C2369g7 c2369g7, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10839j = str;
                this.f10840k = th2;
                this.f10841l = c2369g7;
                this.f10842m = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f10839j, this.f10840k, this.f10841l, this.f10842m, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
            
                if (r1.emit(r2, r8) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x00c7, code lost:
            
                if (r1.emit(r3, r8) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00c9, code lost:
            
                return r0;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10838i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f10839j;
                    if (message == null) {
                        Throwable th2 = this.f10840k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(this.f10841l.m8338O()).mo80954b("AVI视频转换错误：".concat(message), new Object[0]);
                    Object value = this.f10841l.f10780G.getValue();
                    C2369g7 c2369g7 = this.f10841l;
                    if (value != null) {
                        aVar.m80962q(c2369g7.m8338O()).mo80959n("AVI转换失败，但MP4可用，提供降级方案", new Object[0]);
                        this.f10841l.f10774A.setValue(c.SUCCESS);
                        this.f10841l.f10776C.setValue(C13431b.m71958e(100));
                        InterfaceC2057v interfaceC2057v = this.f10841l.f10790Q;
                        e.a aVar2 = e.a.f10822a;
                        this.f10837h = C13441l.m71974a(message);
                        this.f10838i = 1;
                    } else {
                        c2369g7.f10774A.setValue(c.FAILED);
                        InterfaceC2057v interfaceC2057v2 = this.f10841l.f10790Q;
                        String string = StringUtils.getString(R.string.badge_error_avi_convert_failed, message);
                        string.getClass();
                        e.C21466e c21466e = new e.C21466e(string);
                        this.f10837h = C13441l.m71974a(message);
                        this.f10838i = 2;
                    }
                } else {
                    if (i10 != 1 && i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f10841l.m9995o0(this.f10842m);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.g7$g$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$convertToAvi$1$onFinish$1", m71961f = "VideoViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10843h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10844i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f10845j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f10846k;

            /* JADX INFO: renamed from: cn.g7$g$c$a */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$convertToAvi$1$onFinish$1$1", m71961f = "VideoViewModel.kt", m71962l = {619, 620}, m71963m = "invokeSuspend")
            public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f10847h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2369g7 f10848i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2369g7 c2369g7, InterfaceC2014e<? super a> interfaceC2014e) {
                    super(1, interfaceC2014e);
                    this.f10848i = c2369g7;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                    return new a(this.f10848i, interfaceC2014e);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
                
                    if (p766yo.C20917x0.m98062a(50, r5) == r0) goto L15;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f10847h;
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
                    C15836a.f84054a.m80962q(this.f10848i.m8338O()).mo80956h("=== 双格式转换完成，发送ConvertComplete事件 ===", new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f10848i.f10790Q;
                    e.a aVar = e.a.f10822a;
                    this.f10847h = 1;
                    if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                    }
                    return objM10689f;
                    this.f10847h = 2;
                }

                @Override // no.InterfaceC16567l
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2369g7 c2369g7, String str, String str2, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10844i = c2369g7;
                this.f10845j = str;
                this.f10846k = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f10844i, this.f10845j, this.f10846k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10843h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(this.f10844i.m8338O()).mo80956h("第二阶段完成：AVI文件生成成功 - " + this.f10845j, new Object[0]);
                this.f10844i.f10774A.setValue(c.SUCCESS);
                this.f10844i.f10782I.setValue(this.f10845j);
                this.f10844i.f10778E.setValue(this.f10845j);
                this.f10844i.f10776C.setValue(C13431b.m71958e(100));
                this.f10844i.f10803w.setValue(this.f10845j);
                C2369g7 c2369g7 = this.f10844i;
                c2369g7.m8339P(new a(c2369g7, null));
                this.f10844i.m9995o0(this.f10846k);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.g7$g$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$convertToAvi$1$onStatistics$1", m71961f = "VideoViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10849h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f10850i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0162p f10851j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2369g7 f10852k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(long j10, C0162p c0162p, C2369g7 c2369g7, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10850i = j10;
                this.f10851j = c0162p;
                this.f10852k = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f10850i, this.f10851j, this.f10852k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10849h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int iM91900l = this.f10850i > 0 ? C18912h.m91900l((int) ((this.f10851j.m785a() / this.f10850i) * ((double) 100)), 0, 100) : 0;
                int i10 = (iM91900l / 2) + 50;
                this.f10852k.f10776C.setValue(C13431b.m71958e(i10));
                C15836a.f84054a.m80962q(this.f10852k.m8338O()).mo80953a("AVI转换进度：安全progress=" + iM91900l + "%, 总进度：" + i10 + "%", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public g(String str, String str2, long j10) {
            this.f10832b = str;
            this.f10833c = str2;
            this.f10834d = j10;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new a(c2369g7, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new b(str, th2, c2369g7, this.f10833c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new c(c2369g7, this.f10832b, this.f10833c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new d(this.f10834d, c0162p, c2369g7, null));
        }
    }

    /* JADX INFO: renamed from: cn.g7$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$convertToAvi$2", m71961f = "VideoViewModel.kt", m71962l = {686}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10853h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f10855j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Exception exc, InterfaceC2014e<? super h> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f10855j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new h(this.f10855j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10853h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2369g7.this.f10790Q;
                int i11 = R.string.badge_error_avi_convert_start_failed;
                String message = this.f10855j.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                e.C21466e c21466e = new e.C21466e(string);
                this.f10853h = 1;
                if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.g7$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel", m71961f = "VideoViewModel.kt", m71962l = {161}, m71963m = "ensureBadgeParamsReady")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f10856h;

        /* JADX INFO: renamed from: i */
        public int f10857i;

        /* JADX INFO: renamed from: j */
        public int f10858j;

        /* JADX INFO: renamed from: k */
        public int f10859k;

        /* JADX INFO: renamed from: l */
        public int f10860l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f10861m;

        /* JADX INFO: renamed from: o */
        public int f10863o;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f10861m = obj;
            this.f10863o |= Integer.MIN_VALUE;
            return C2369g7.this.m10014t0(this);
        }
    }

    /* JADX INFO: renamed from: cn.g7$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$selectHistory$1", m71961f = "VideoViewModel.kt", m71962l = {778}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10864h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10865i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10866j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2369g7 f10867k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, String str2, C2369g7 c2369g7, InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f10865i = str;
            this.f10866j = str2;
            this.f10867k = c2369g7;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new j(this.f10865i, this.f10866j, this.f10867k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10864h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String str2 = this.f10865i;
                if (str2 != null) {
                    C2369g7 c2369g7 = this.f10867k;
                    c2369g7.f10780G.setValue(str2);
                    C15836a.f84054a.m80962q(c2369g7.m8338O()).mo80953a("设置历史预览路径: ".concat(str2), new Object[0]);
                }
                String str3 = this.f10866j;
                if (str3 != null) {
                    C2369g7 c2369g8 = this.f10867k;
                    c2369g8.f10782I.setValue(str3);
                    c2369g8.f10803w.setValue(str3);
                    C15836a.f84054a.m80962q(c2369g8.m8338O()).mo80953a("设置历史推送路径: ".concat(str3), new Object[0]);
                }
                String str4 = this.f10865i;
                if ((str4 != null && str4.length() != 0) || ((str = this.f10866j) != null && str.length() != 0)) {
                    this.f10867k.f10805y.setValue(C13431b.m71954a(true));
                    C15836a.f84054a.m80962q(this.f10867k.m8338O()).mo80953a("历史记录选择完成，更新hasSelectedVideo状态为true", new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f10867k.f10790Q;
                    e.g gVar = e.g.f10828a;
                    this.f10864h = 1;
                    if (interfaceC2057v.emit(gVar, this) == objM10689f) {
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
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$setSelectedVideo$1", m71961f = "VideoViewModel.kt", m71962l = {236}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10868h;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new k(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10868h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2369g7.this.f10790Q;
                e.g gVar = e.g.f10828a;
                this.f10868h = 1;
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
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$special$$inlined$flatMapLatest$1", m71961f = "VideoViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super String>, Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10870h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f10871i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f10872j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2369g7 f10873k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC2014e interfaceC2014e, C2369g7 c2369g7) {
            super(3, interfaceC2014e);
            this.f10873k = c2369g7;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10870h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f10871i;
                Object obj2 = this.f10872j;
                int iIntValue = ((Number) obj2).intValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                String str = strM99174n != null ? strM99174n : "";
                C15836a.f84054a.m80962q(this.f10873k.m8338O()).mo80953a("设备连接状态变化，当前MAC: " + str + ", 连接状态: " + iIntValue, new Object[0]);
                InterfaceC2026d interfaceC2026dM8718x = C2030f.m8718x(str);
                this.f10871i = C13441l.m71974a(interfaceC2028e);
                this.f10872j = C13441l.m71974a(obj2);
                this.f10870h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dM8718x, this) == objM10689f) {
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
        public final Object invoke(InterfaceC2028e<? super String> interfaceC2028e, Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            l lVar = new l(interfaceC2014e, this.f10873k);
            lVar.f10871i = interfaceC2028e;
            lVar.f10872j = num;
            return lVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$special$$inlined$flatMapLatest$2", m71961f = "VideoViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super List<? extends C16505e>>, String, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10874h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f10875i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f10876j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2369g7 f10877k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC2014e interfaceC2014e, C2369g7 c2369g7) {
            super(3, interfaceC2014e);
            this.f10877k = c2369g7;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2026d<List<C16505e>> interfaceC2026dM8718x;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10874h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f10875i;
                Object obj2 = this.f10876j;
                String str = (String) obj2;
                if (str.length() > 0) {
                    C15836a.f84054a.m80962q(this.f10877k.m8338O()).mo80953a("查询MAC[" + str + "]的视频历史记录", new Object[0]);
                    interfaceC2026dM8718x = this.f10877k.f10795V.m86985c(str, 1);
                } else {
                    C15836a.f84054a.m80962q(this.f10877k.m8338O()).mo80953a("MAC为空，返回空历史记录", new Object[0]);
                    interfaceC2026dM8718x = C2030f.m8718x(C20803r.m97725l());
                }
                this.f10875i = C13441l.m71974a(interfaceC2028e);
                this.f10876j = C13441l.m71974a(obj2);
                this.f10874h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dM8718x, this) == objM10689f) {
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
        public final Object invoke(InterfaceC2028e<? super List<? extends C16505e>> interfaceC2028e, String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            m mVar = new m(interfaceC2014e, this.f10877k);
            mVar.f10875i = interfaceC2028e;
            mVar.f10876j = str;
            return mVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$startPushDial$1", m71961f = "VideoViewModel.kt", m71962l = {379, 399, 403, 411, 418}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f10878h;

        /* JADX INFO: renamed from: i */
        public Object f10879i;

        /* JADX INFO: renamed from: j */
        public int f10880j;

        /* JADX INFO: renamed from: k */
        public int f10881k;

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new n(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x011e A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:13:0x002e, B:18:0x003e, B:51:0x0175, B:21:0x004d, B:46:0x0116, B:48:0x011e, B:53:0x0178, B:24:0x0059, B:60:0x01ed, B:27:0x0061, B:29:0x0070, B:32:0x0078, B:34:0x00a5, B:36:0x00c0, B:38:0x00c6, B:40:0x00ce, B:42:0x00d4, B:54:0x018e, B:57:0x01ca), top: B:71:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0173  */
        /* JADX WARN: Code duplicated, block: B:53:0x0178 A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:13:0x002e, B:18:0x003e, B:51:0x0175, B:21:0x004d, B:46:0x0116, B:48:0x011e, B:53:0x0178, B:24:0x0059, B:60:0x01ed, B:27:0x0061, B:29:0x0070, B:32:0x0078, B:34:0x00a5, B:36:0x00c0, B:38:0x00c6, B:40:0x00ce, B:42:0x00d4, B:54:0x018e, B:57:0x01ca), top: B:71:0x000e }] */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x024a, code lost:
        
            if (r1.emit(r2, r15) == r8) goto L67;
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
            e.C21466e c21466e;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10881k;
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
                            C17778z.f91519a.m86991c("badge_video");
                        }
                        return C20221e0.f100007a;
                    }
                    int i11 = this.f10880j;
                    bArr = (byte[]) this.f10879i;
                    str = (String) this.f10878h;
                    C20234p.m95621b(obj);
                    iM99415k = i11;
                    objM86989b = obj;
                    if (!((Boolean) objM86989b).booleanValue()) {
                        UpdateManager.getInstance().init(C2369g7.this.f10798Y, false);
                        UpdateManager.getInstance().startUpdate(bArr);
                        return C20221e0.f100007a;
                    }
                    C15836a.f84054a.m80962q(C2369g7.this.m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
                    C2369g7.this.f10784K.setValue(d.FAILED);
                    C2369g7.this.f10786M.setValue(C13431b.m71954a(false));
                    interfaceC2057v = C2369g7.this.f10790Q;
                    String string = StringUtils.getString(R.string.badge_push_failed);
                    string.getClass();
                    c21466e = new e.C21466e(string);
                    this.f10878h = C13441l.m71974a(str);
                    this.f10879i = C13441l.m71974a(bArr);
                    this.f10880j = iM99415k;
                    this.f10881k = 3;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
                        return objM10689f;
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String str2 = (String) C2369g7.this.f10803w.getValue();
                if (str2 == null || str2.length() == 0) {
                    InterfaceC2057v interfaceC2057v2 = C2369g7.this.f10790Q;
                    String string2 = StringUtils.getString(R.string.badge_error_video_path_empty);
                    string2.getClass();
                    e.C21466e c21466e2 = new e.C21466e(string2);
                    this.f10878h = C13441l.m71974a(str2);
                    this.f10881k = 1;
                    if (interfaceC2057v2.emit(c21466e2, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                C2369g7.this.f10784K.setValue(d.PUSHING);
                C2369g7.this.f10786M.setValue(C13431b.m71954a(true));
                C2369g7.this.f10788O.setValue(C13431b.m71958e(0));
                if (C2369g7.this.f10792S == null) {
                    C2369g7.this.f10784K.setValue(d.FAILED);
                    C2369g7.this.f10786M.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v3 = C2369g7.this.f10790Q;
                    String string3 = StringUtils.getString(R.string.badge_error_dial_config_failed);
                    string3.getClass();
                    e.C21466e c21466e3 = new e.C21466e(string3);
                    this.f10878h = C13441l.m71974a(str2);
                    this.f10881k = 4;
                    if (interfaceC2057v3.emit(c21466e3, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                C21328y0.a aVar = C21328y0.f103277a;
                VideoDialInfoReturn videoDialInfoReturn = C2369g7.this.f10792S;
                videoDialInfoReturn.getClass();
                iM99415k = aVar.m99415k(videoDialInfoReturn.getBgSupportFlag());
                VideoDialInfoReturn videoDialInfoReturn2 = C2369g7.this.f10792S;
                int width = videoDialInfoReturn2 != null ? videoDialInfoReturn2.getWidth() : 0;
                VideoDialInfoReturn videoDialInfoReturn3 = C2369g7.this.f10792S;
                byte[] bArrSendVideoFile = DialTool.sendVideoFile(str2, width, videoDialInfoReturn3 != null ? videoDialInfoReturn3.getHeight() : 0, iM99415k, false);
                C15836a.f84054a.m80962q(C2369g7.this.m8338O()).mo80953a("表盘数据大小：" + bArrSendVideoFile.length, new Object[0]);
                C17778z c17778z = C17778z.f91519a;
                this.f10878h = C13441l.m71974a(str2);
                this.f10879i = bArrSendVideoFile;
                this.f10880j = iM99415k;
                this.f10881k = 2;
                objM86989b = C17778z.m86989b(c17778z, "badge_video", 0, 0L, this, 6, null);
                if (objM86989b != objM10689f) {
                    str = str2;
                    bArr = bArrSendVideoFile;
                    if (!((Boolean) objM86989b).booleanValue()) {
                        UpdateManager.getInstance().init(C2369g7.this.f10798Y, false);
                        UpdateManager.getInstance().startUpdate(bArr);
                        return C20221e0.f100007a;
                    }
                    C15836a.f84054a.m80962q(C2369g7.this.m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
                    C2369g7.this.f10784K.setValue(d.FAILED);
                    C2369g7.this.f10786M.setValue(C13431b.m71954a(false));
                    interfaceC2057v = C2369g7.this.f10790Q;
                    String string4 = StringUtils.getString(R.string.badge_push_failed);
                    string4.getClass();
                    c21466e = new e.C21466e(string4);
                    this.f10878h = C13441l.m71974a(str);
                    this.f10879i = C13441l.m71974a(bArr);
                    this.f10880j = iM99415k;
                    this.f10881k = 3;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2369g7.this.m8338O()).mo80955c(e10, "推送表盘失败", new Object[0]);
                C2369g7.this.f10784K.setValue(d.FAILED);
                C2369g7.this.f10786M.setValue(C13431b.m71954a(false));
                InterfaceC2057v interfaceC2057v4 = C2369g7.this.f10790Q;
                int i12 = R.string.badge_error_push_failed_with_reason;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                String string5 = StringUtils.getString(i12, message);
                string5.getClass();
                e.C21466e c21466e4 = new e.C21466e(string5);
                this.f10878h = C13441l.m71974a(e10);
                this.f10879i = null;
                this.f10881k = 5;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$startSync$1", m71961f = "VideoViewModel.kt", m71962l = {363}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10883h;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new o(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10883h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2369g7.this.f10790Q;
                String string = StringUtils.getString(R.string.badge_error_no_video_selected);
                string.getClass();
                e.C21466e c21466e = new e.C21466e(string);
                this.f10883h = 1;
                if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.g7$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$startVideoConversion$1", m71961f = "VideoViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_POI_LAYER, 280, 282}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10885h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f10887j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Uri f10888k;

        /* JADX INFO: renamed from: cn.g7$p$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$startVideoConversion$1$1", m71961f = "VideoViewModel.kt", m71962l = {302}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10889h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10890i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Exception f10891j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2369g7 c2369g7, Exception exc, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10890i = c2369g7;
                this.f10891j = exc;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10890i, this.f10891j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10889h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f10890i.f10790Q;
                    int i11 = R.string.badge_error_video_convert_start_failed;
                    String message = this.f10891j.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    String string = StringUtils.getString(i11, message);
                    string.getClass();
                    e.C21466e c21466e = new e.C21466e(string);
                    this.f10889h = 1;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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
        public p(Context context, Uri uri, InterfaceC2014e<? super p> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f10887j = context;
            this.f10888k = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new p(this.f10887j, this.f10888k, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070 A[Catch: Exception -> 0x001d, TRY_ENTER, TryCatch #0 {Exception -> 0x001d, blocks: (B:7:0x0018, B:29:0x0096, B:13:0x0027, B:23:0x0066, B:26:0x0070, B:31:0x0099, B:14:0x002b, B:20:0x005b, B:17:0x0032), top: B:36:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: Exception -> 0x001d, TRY_LEAVE, TryCatch #0 {Exception -> 0x001d, blocks: (B:7:0x0018, B:29:0x0096, B:13:0x0027, B:23:0x0066, B:26:0x0070, B:31:0x0099, B:14:0x002b, B:20:0x005b, B:17:0x0032), top: B:36:0x0010 }] */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0093, code lost:
        
            if (r11.emit(r0, r10) == r3) goto L28;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:31:0x0099, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean zBooleanValue;
            C2369g7 c2369g7;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10885h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C2369g7.this.f10774A.setValue(c.CONVERTING);
                    C2369g7.this.f10776C.setValue(C13431b.m71958e(0));
                    InterfaceC2057v interfaceC2057v = C2369g7.this.f10790Q;
                    e.b bVar = e.b.f10823a;
                    this.f10885h = 1;
                    if (interfaceC2057v.emit(bVar, this) == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    C20234p.m95621b(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    c2369g7 = C2369g7.this;
                    if (!zBooleanValue) {
                        C20232n c20232nM9997s0 = c2369g7.m9997s0(this.f10887j);
                        String str = (String) c20232nM9997s0.m95606a();
                        String str2 = (String) c20232nM9997s0.m95607b();
                        String strM10013r0 = C2369g7.this.m10013r0(this.f10887j, this.f10888k);
                        C15836a.a aVar = C15836a.f84054a;
                        aVar.m80962q(C2369g7.this.m8338O()).mo80953a("开始双格式视频转换:", new Object[0]);
                        aVar.m80962q(C2369g7.this.m8338O()).mo80953a("输入: " + strM10013r0, new Object[0]);
                        aVar.m80962q(C2369g7.this.m8338O()).mo80953a("MP4输出: " + str, new Object[0]);
                        aVar.m80962q(C2369g7.this.m8338O()).mo80953a("AVI输出: " + str2, new Object[0]);
                        C2369g7.this.m9971O0(strM10013r0, str, str2);
                        return C20221e0.f100007a;
                    }
                    c2369g7.f10774A.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v2 = C2369g7.this.f10790Q;
                    String string = StringUtils.getString(R.string.badge_params_not_synced);
                    string.getClass();
                    e.C21466e c21466e = new e.C21466e(string);
                    this.f10885h = 3;
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                C2369g7 c2369g8 = C2369g7.this;
                this.f10885h = 2;
                obj = c2369g8.m10014t0(this);
                if (obj != objM10689f) {
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    c2369g7 = C2369g7.this;
                    if (!zBooleanValue) {
                        C20232n c20232nM9997s1 = c2369g7.m9997s0(this.f10887j);
                        String str3 = (String) c20232nM9997s1.m95606a();
                        String str4 = (String) c20232nM9997s1.m95607b();
                        String strM10013r1 = C2369g7.this.m10013r0(this.f10887j, this.f10888k);
                        C15836a.a aVar2 = C15836a.f84054a;
                        aVar2.m80962q(C2369g7.this.m8338O()).mo80953a("开始双格式视频转换:", new Object[0]);
                        aVar2.m80962q(C2369g7.this.m8338O()).mo80953a("输入: " + strM10013r1, new Object[0]);
                        aVar2.m80962q(C2369g7.this.m8338O()).mo80953a("MP4输出: " + str3, new Object[0]);
                        aVar2.m80962q(C2369g7.this.m8338O()).mo80953a("AVI输出: " + str4, new Object[0]);
                        C2369g7.this.m9971O0(strM10013r1, str3, str4);
                        return C20221e0.f100007a;
                    }
                    c2369g7.f10774A.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v3 = C2369g7.this.f10790Q;
                    String string2 = StringUtils.getString(R.string.badge_params_not_synced);
                    string2.getClass();
                    e.C21466e c21466e2 = new e.C21466e(string2);
                    this.f10885h = 3;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2369g7.this.m8338O()).mo80955c(e10, "视频转换启动失败", new Object[0]);
                C2369g7.this.f10774A.setValue(c.FAILED);
                C2369g7 c2369g9 = C2369g7.this;
                c2369g9.m8339P(new a(c2369g9, e10, null));
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.g7$q */
    public static final class q implements UpdateListener {

        /* JADX INFO: renamed from: cn.g7$q$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$updateListener$1$onResponseUpdateProgress$1", m71961f = "VideoViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10893h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ float f10894i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2369g7 f10895j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f10, C2369g7 c2369g7, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10894i = f10;
                this.f10895j = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10894i, this.f10895j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10893h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int i10 = (int) (this.f10894i * 100);
                this.f10895j.f10788O.setValue(C13431b.m71958e(i10));
                C15836a.f84054a.m80962q(this.f10895j.m8338O()).mo80953a("推送进度: " + i10 + "%", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.g7$q$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$updateListener$1$onUpdateCompleted$1", m71961f = "VideoViewModel.kt", m71962l = {457, 458}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10896h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10897i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2369g7 c2369g7, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10897i = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f10897i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
            
                if (r6.emit(r1, r5) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10896h;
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
                    C15836a.f84054a.m80962q(this.f10897i.m8338O()).mo80953a("表盘推送完成", new Object[0]);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                this.f10897i.f10784K.setValue(d.SUCCESS);
                this.f10897i.f10786M.setValue(C13431b.m71954a(false));
                this.f10897i.f10788O.setValue(C13431b.m71958e(100));
                InterfaceC2057v interfaceC2057v = this.f10897i.f10790Q;
                e.c cVar = e.c.f10824a;
                this.f10896h = 1;
                if (interfaceC2057v.emit(cVar, this) != objM10689f) {
                }
                return objM10689f;
                InterfaceC2057v interfaceC2057v2 = this.f10897i.f10790Q;
                String string = StringUtils.getString(R.string.badge_push_success);
                string.getClass();
                e.f fVar = new e.f(string);
                this.f10896h = 2;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.g7$q$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$updateListener$1$onUpdateError$1", m71961f = "VideoViewModel.kt", m71962l = {469}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10898h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10899i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2369g7 c2369g7, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10899i = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f10899i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10898h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f10899i.f10784K.setValue(d.FAILED);
                    this.f10899i.f10786M.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f10899i.f10790Q;
                    String string = StringUtils.getString(R.string.badge_push_failed);
                    string.getClass();
                    e.C21466e c21466e = new e.C21466e(string);
                    this.f10898h = 1;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(this.f10899i.m8338O()).mo80954b("表盘推送失败", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public q() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new a(f10, c2369g7, null));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new b(c2369g7, null));
            C17778z.f91519a.m86991c("badge_video");
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new c(c2369g7, null));
            C17778z.f91519a.m86991c("badge_video");
        }
    }

    /* JADX INFO: renamed from: cn.g7$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$validateVideoAccess$2", m71961f = "VideoViewModel.kt", m71962l = {256}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10900h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f10902j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Exception exc, InterfaceC2014e<? super r> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f10902j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new r(this.f10902j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10900h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2369g7.this.f10790Q;
                int i11 = R.string.badge_error_video_access_with_reason;
                String message = this.f10902j.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                e.C21466e c21466e = new e.C21466e(string);
                this.f10900h = 1;
                if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.g7$s */
    public static final class s implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f10904b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f10905c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f10906d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f10907e;

        /* JADX INFO: renamed from: cn.g7$s$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$videoFormatConvertDual$1$onCancel$1", m71961f = "VideoViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10908h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10909i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2369g7 c2369g7, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10909i = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10909i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10908h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f10909i.m8338O()).mo80959n("MP4视频转换被取消", new Object[0]);
                    this.f10909i.f10774A.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f10909i.f10790Q;
                    String string = StringUtils.getString(R.string.badge_error_video_convert_canceled);
                    string.getClass();
                    e.C21466e c21466e = new e.C21466e(string);
                    this.f10908h = 1;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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

        /* JADX INFO: renamed from: cn.g7$s$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$videoFormatConvertDual$1$onError$1", m71961f = "VideoViewModel.kt", m71962l = {545}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f10910h;

            /* JADX INFO: renamed from: i */
            public int f10911i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f10912j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f10913k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C2369g7 f10914l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f10915m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C2369g7 c2369g7, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10912j = str;
                this.f10913k = th2;
                this.f10914l = c2369g7;
                this.f10915m = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f10912j, this.f10913k, this.f10914l, this.f10915m, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f10911i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f10912j;
                    if (message == null) {
                        Throwable th2 = this.f10913k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    C15836a.f84054a.m80962q(this.f10914l.m8338O()).mo80954b("MP4视频转换错误：".concat(message), new Object[0]);
                    this.f10914l.f10774A.setValue(c.FAILED);
                    InterfaceC2057v interfaceC2057v = this.f10914l.f10790Q;
                    String string = StringUtils.getString(R.string.badge_error_mp4_convert_failed, message);
                    string.getClass();
                    e.C21466e c21466e = new e.C21466e(string);
                    this.f10910h = C13441l.m71974a(message);
                    this.f10911i = 1;
                    if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f10914l.m9995o0(this.f10915m);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.g7$s$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$videoFormatConvertDual$1$onFinish$1", m71961f = "VideoViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10916h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2369g7 f10917i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f10918j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f10919k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f10920l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2369g7 c2369g7, String str, String str2, String str3, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10917i = c2369g7;
                this.f10918j = str;
                this.f10919k = str2;
                this.f10920l = str3;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f10917i, this.f10918j, this.f10919k, this.f10920l, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10916h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(this.f10917i.m8338O()).mo80956h("第一阶段完成：MP4文件生成成功 - " + this.f10918j, new Object[0]);
                this.f10917i.f10780G.setValue(this.f10918j);
                this.f10917i.f10776C.setValue(C13431b.m71958e(50));
                this.f10917i.m9996q0(this.f10919k, this.f10918j, this.f10920l);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.g7$s$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$videoFormatConvertDual$1$onStatistics$1", m71961f = "VideoViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10921h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f10922i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0162p f10923j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2369g7 f10924k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(long j10, C0162p c0162p, C2369g7 c2369g7, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f10922i = j10;
                this.f10923j = c0162p;
                this.f10924k = c2369g7;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f10922i, this.f10923j, this.f10924k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10921h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int iM91900l = this.f10922i > 0 ? C18912h.m91900l((int) ((this.f10923j.m785a() / this.f10922i) * ((double) 100)), 0, 100) : 0;
                int i10 = iM91900l / 2;
                this.f10924k.f10776C.setValue(C13431b.m71958e(i10));
                C15836a.f84054a.m80962q(this.f10924k.m8338O()).mo80953a("MP4转换进度：安全progress=" + iM91900l + "%, 总进度：" + i10 + "%", new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public s(String str, String str2, String str3, long j10) {
            this.f10904b = str;
            this.f10905c = str2;
            this.f10906d = str3;
            this.f10907e = j10;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new a(c2369g7, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new b(str, th2, c2369g7, this.f10905c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new c(c2369g7, this.f10904b, this.f10905c, this.f10906d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C2369g7 c2369g7 = C2369g7.this;
            c2369g7.m8339P(new d(this.f10907e, c0162p, c2369g7, null));
        }
    }

    /* JADX INFO: renamed from: cn.g7$t */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoViewModel$videoFormatConvertDual$2", m71961f = "VideoViewModel.kt", m71962l = {560}, m71963m = "invokeSuspend")
    public static final class t extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10925h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f10927j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Exception exc, InterfaceC2014e<? super t> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f10927j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2369g7.this.new t(this.f10927j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10925h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2369g7.this.f10790Q;
                int i11 = R.string.badge_error_video_convert_start_failed;
                String message = this.f10927j.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                e.C21466e c21466e = new e.C21466e(string);
                this.f10925h = 1;
                if (interfaceC2057v.emit(c21466e, this) == objM10689f) {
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
            return ((t) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C2369g7() {
        InterfaceC2058w<Integer> interfaceC2058wM8759a = C2045m0.m8759a(5);
        this.f10799s = interfaceC2058wM8759a;
        this.f10800t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Uri> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f10801u = interfaceC2058wM8759a2;
        this.f10802v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<String> interfaceC2058wM8759a3 = C2045m0.m8759a(null);
        this.f10803w = interfaceC2058wM8759a3;
        this.f10804x = C2030f.m8696b(interfaceC2058wM8759a3);
        Boolean bool = Boolean.FALSE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a4 = C2045m0.m8759a(bool);
        this.f10805y = interfaceC2058wM8759a4;
        this.f10806z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<c> interfaceC2058wM8759a5 = C2045m0.m8759a(c.IDLE);
        this.f10774A = interfaceC2058wM8759a5;
        this.f10775B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<Integer> interfaceC2058wM8759a6 = C2045m0.m8759a(0);
        this.f10776C = interfaceC2058wM8759a6;
        this.f10777D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<String> interfaceC2058wM8759a7 = C2045m0.m8759a(null);
        this.f10778E = interfaceC2058wM8759a7;
        this.f10779F = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<String> interfaceC2058wM8759a8 = C2045m0.m8759a(null);
        this.f10780G = interfaceC2058wM8759a8;
        this.f10781H = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<String> interfaceC2058wM8759a9 = C2045m0.m8759a(null);
        this.f10782I = interfaceC2058wM8759a9;
        this.f10783J = C2030f.m8696b(interfaceC2058wM8759a9);
        InterfaceC2058w<d> interfaceC2058wM8759a10 = C2045m0.m8759a(d.IDLE);
        this.f10784K = interfaceC2058wM8759a10;
        this.f10785L = C2030f.m8696b(interfaceC2058wM8759a10);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a11 = C2045m0.m8759a(bool);
        this.f10786M = interfaceC2058wM8759a11;
        this.f10787N = C2030f.m8696b(interfaceC2058wM8759a11);
        InterfaceC2058w<Integer> interfaceC2058wM8759a12 = C2045m0.m8759a(0);
        this.f10788O = interfaceC2058wM8759a12;
        this.f10789P = C2030f.m8696b(interfaceC2058wM8759a12);
        InterfaceC2057v<e> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f10790Q = interfaceC2057vM8675a;
        this.f10791R = C2030f.m8695a(interfaceC2057vM8675a);
        this.f10793T = -1;
        this.f10795V = new C17774x();
        InterfaceC2026d interfaceC2026dM8694H = C2030f.m8694H(C17762r.f90892k1.m86958a().m86799K1(), new l(null, this));
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<String> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2026dM8694H, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), "");
        this.f10796W = interfaceC2041k0M8692F;
        this.f10797X = C2030f.m8692F(C2030f.m8694H(interfaceC2041k0M8692F, new m(null, this)), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), C20803r.m97725l());
        m8339P(new a(null));
        this.f10798Y = new q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public final void m9971O0(String str, String str2, String str3) {
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80953a("开始第一阶段：生成MP4预览文件", new Object[0]);
            int iIntValue = this.f10800t.getValue().intValue();
            long j10 = ((long) iIntValue) * 1000;
            C18166c c18166cM88481b = new C18166c().m88481b("-i", str).m88481b("-ss", "0").m88481b("-t", String.valueOf(iIntValue)).m88481b("-vf", "scale='min(1080,iw)':'min(1080,ih)':force_divisible_by=2,setsar=1").m88481b("-c:v", "mpeg4").m88481b("-q:v", "1").m88481b("-pix_fmt", "yuv420p").m88481b("-an").m88481b("-movflags", "+faststart").m88481b(str2);
            aVar.m80962q(m8338O()).mo80953a("FFmpeg MP4命令: " + C20796n.m97686b0(c18166cM88481b.m88482c(), " ", null, null, 0, null, null, 62, null), new Object[0]);
            this.f10794U = C18170g.f93269a.m88487d(c18166cM88481b, new s(str2, str, str3, j10));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "启动双格式视频转换失败", new Object[0]);
            this.f10774A.setValue(c.FAILED);
            m8339P(new t(e10, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final void m9995o0(String str) {
        try {
            new File(str).delete();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("临时文件清理成功: " + str, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80960o(e10, "清理临时文件失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final void m9996q0(String str, String str2, String str3) {
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80953a("开始第二阶段：生成AVI推送文件", new Object[0]);
            boolean zM99167a = C21275b0.f103086a.m99167a("video_voice_state", true);
            C20232n<Integer, Integer> c20232nM10015u0 = m10015u0();
            int iIntValue = c20232nM10015u0.m95606a().intValue();
            int iIntValue2 = c20232nM10015u0.m95607b().intValue();
            int iIntValue3 = this.f10800t.getValue().intValue();
            long j10 = ((long) iIntValue3) * 1000;
            C18166c c18166cM88481b = new C18166c().m88481b("-i", str).m88481b("-t", String.valueOf(iIntValue3)).m88481b("-vf", C2490w.f11666a.m10577b(iIntValue, iIntValue2, m10002E0())).m88481b("-c:v", "mjpeg").m88481b("-q:v", String.valueOf(m10003F0()));
            if (zM99167a) {
                c18166cM88481b.m88481b("-c:a", "pcm_s16le").m88481b("-ar", "16000").m88481b("-ac", "1");
            } else {
                c18166cM88481b.m88481b("-an");
            }
            c18166cM88481b.m88481b("-f", "avi").m88481b("-y").m88481b(str3);
            aVar.m80962q(m8338O()).mo80953a("FFmpeg AVI命令: " + C20796n.m97686b0(c18166cM88481b.m88482c(), " ", null, null, 0, null, null, 62, null), new Object[0]);
            this.f10794U = C18170g.f93269a.m88487d(c18166cM88481b, new g(str3, str, j10));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "启动AVI转换失败", new Object[0]);
            m8339P(new h(e10, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final C20232n<String, String> m9997s0(Context context) {
        File file = new File(context.getExternalFilesDir(null), "converted_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new C20232n<>(new File(file, "v_" + jCurrentTimeMillis + "_preview.mp4").getAbsolutePath(), new File(file, "v_" + jCurrentTimeMillis + ".avi").getAbsolutePath());
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2041k0<Integer> m9998A0() {
        return this.f10789P;
    }

    /* JADX INFO: renamed from: B0 */
    public final InterfaceC2041k0<d> m9999B0() {
        return this.f10785L;
    }

    /* JADX INFO: renamed from: C0 */
    public final long m10000C0() {
        return this.f10799s.getValue().longValue() * 1000;
    }

    /* JADX INFO: renamed from: D0 */
    public final InterfaceC2041k0<Integer> m10001D0() {
        return this.f10800t;
    }

    /* JADX INFO: renamed from: E0 */
    public final int m10002E0() {
        return C2490w.f11666a.m10583h(C21275b0.f103086a.m99171i("video_fps", 1));
    }

    /* JADX INFO: renamed from: F0 */
    public final int m10003F0() {
        C2490w c2490w = C2490w.f11666a;
        return c2490w.m10584i(c2490w.m10582g());
    }

    /* JADX INFO: renamed from: G0 */
    public final InterfaceC2041k0<Boolean> m10004G0() {
        return this.f10787N;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m10005H0(String str, String str2) {
        m8339P(new j(str, str2, this, null));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m10006I0(Context context, Uri uri, String str) {
        context.getClass();
        uri.getClass();
        str.getClass();
        this.f10801u.setValue(uri);
        this.f10805y.setValue(Boolean.TRUE);
        m8339P(new k(null));
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置选中视频: " + uri + ", 路径: " + str, new Object[0]);
        m10010M0(context, uri);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m10007J0(int i10) {
        this.f10799s.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m10008K0() {
        m8339P(new n(null));
    }

    /* JADX INFO: renamed from: L0 */
    public final void m10009L0() {
        if (this.f10805y.getValue().booleanValue()) {
            m10008K0();
        } else {
            m8339P(new o(null));
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m10010M0(Context context, Uri uri) {
        m8339P(new p(context, uri, null));
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m10011N0(Context context, Uri uri) {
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
            m8339P(new r(e10, null));
            return false;
        }
    }

    public final InterfaceC2041k0<List<C16505e>> getHistoryList() {
        return this.f10797X;
    }

    public final InterfaceC2021a0<e> getUiEvents() {
        return this.f10791R;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m10012p0() {
        m8339P(new f(null));
    }

    /* JADX INFO: renamed from: r0 */
    public final String m10013r0(Context context, Uri uri) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = new File(context.getCacheDir(), "temp_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "temp_input_" + System.currentTimeMillis() + ".mp4");
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                    C15099c.m78093a(fileOutputStream, null);
                    C15099c.m78093a(inputStreamOpenInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C15099c.m78093a(inputStreamOpenInputStream, th4);
                    throw th5;
                }
            }
        }
        String absolutePath = file2.getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a3 -> B:29:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: t0 */
    public final java.lang.Object m10014t0(bo.InterfaceC2014e<? super java.lang.Boolean> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.C2369g7.m10014t0(bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: u0 */
    public final C20232n<Integer, Integer> m10015u0() {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        int pictureWidth = value != null ? value.getPictureWidth() : 368;
        int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
        return (pictureWidth <= 0 || pictureHeigh <= 0) ? C20238t.m95628a(368, 368) : C20238t.m95628a(Integer.valueOf(pictureWidth), Integer.valueOf(pictureHeigh));
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC2041k0<Integer> m10016v0() {
        return this.f10777D;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<c> m10017w0() {
        return this.f10775B;
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<String> m10018x0() {
        return this.f10783J;
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC2041k0<String> m10019y0() {
        return this.f10781H;
    }

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC2041k0<Boolean> m10020z0() {
        return this.f10806z;
    }

    /* JADX INFO: renamed from: cn.g7$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: cn.g7$e */
    public static abstract class e {

        /* JADX INFO: renamed from: cn.g7$e$a */
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            public static final a f10822a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.g7$e$b */
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            public static final b f10823a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.g7$e$c */
        public static final class c extends e {

            /* JADX INFO: renamed from: a */
            public static final c f10824a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.g7$e$d */
        public static final class d extends e {

            /* JADX INFO: renamed from: a */
            public static final d f10825a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.g7$e$e, reason: collision with other inner class name */
        public static final class C21466e extends e {

            /* JADX INFO: renamed from: a */
            public final String f10826a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21466e(String str) {
                super(null);
                str.getClass();
                this.f10826a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10025a() {
                return this.f10826a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21466e) && C15526s.m79938b(this.f10826a, ((C21466e) obj).f10826a);
            }

            public int hashCode() {
                return this.f10826a.hashCode();
            }

            public String toString() {
                return "ShowError(error=" + this.f10826a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.g7$e$f */
        public static final class f extends e {

            /* JADX INFO: renamed from: a */
            public final String f10827a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(null);
                str.getClass();
                this.f10827a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10026a() {
                return this.f10827a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && C15526s.m79938b(this.f10827a, ((f) obj).f10827a);
            }

            public int hashCode() {
                return this.f10827a.hashCode();
            }

            public String toString() {
                return "ShowToast(message=" + this.f10827a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.g7$e$g */
        public static final class g extends e {

            /* JADX INFO: renamed from: a */
            public static final g f10828a = new g();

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

package cn;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.p055ar.C3119f0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.bean.BadgeInfoReturn;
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
import jo.C15110n;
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
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17762r;
import p585ql.C17774x;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.C18172i;
import p611rl.InterfaceC18164a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import to.C18912h;

/* JADX INFO: renamed from: cn.k3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2398k3 extends C1637f {

    /* JADX INFO: renamed from: M */
    public static final a f10988M = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<String> f10989A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<String> f10990B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<String> f10991C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<String> f10992D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<Boolean> f10993E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Boolean> f10994F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2057v<c> f10995G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2021a0<c> f10996H;

    /* JADX INFO: renamed from: I */
    public final C17774x f10997I;

    /* JADX INFO: renamed from: J */
    public C18172i f10998J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2041k0<String> f10999K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2041k0<List<C16505e>> f11000L;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<Uri> f11001s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<Uri> f11002t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Boolean> f11003u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Boolean> f11004v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<b> f11005w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<b> f11006x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f11007y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f11008z;

    /* JADX INFO: renamed from: cn.k3$b */
    public enum b {
        IDLE,
        CONVERTING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f11014f = C13782b.m73170a(m10102a());
    }

    /* JADX INFO: renamed from: cn.k3$d */
    public static final class d implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11021b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f11022c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f11023d;

        /* JADX INFO: renamed from: cn.k3$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertGifToMp4$1$onCancel$1", m71961f = "GifViewModel.kt", m71962l = {235}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11024h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2398k3 f11025i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11026j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2398k3 c2398k3, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11025i = c2398k3;
                this.f11026j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11025i, this.f11026j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11024h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f11025i.m8338O()).mo80959n("GIF->MP4转换被取消", new Object[0]);
                    this.f11025i.f11005w.setValue(b.FAILED);
                    this.f11025i.f10993E.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11025i.f10995G;
                    String string = StringUtils.getString(R.string.badge_error_gif_convert_canceled);
                    string.getClass();
                    c.d dVar = new c.d(string);
                    this.f11024h = 1;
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
                this.f11025i.m10087h0(this.f11026j);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.k3$d$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertGifToMp4$1$onError$1", m71961f = "GifViewModel.kt", m71962l = {251}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f11027h;

            /* JADX INFO: renamed from: i */
            public int f11028i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11029j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f11030k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C2398k3 f11031l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f11032m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C2398k3 c2398k3, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11029j = str;
                this.f11030k = th2;
                this.f11031l = c2398k3;
                this.f11032m = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f11029j, this.f11030k, this.f11031l, this.f11032m, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11028i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f11029j;
                    if (message == null) {
                        Throwable th2 = this.f11030k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    C15836a.f84054a.m80962q(this.f11031l.m8338O()).mo80954b("GIF->MP4转换错误：".concat(message), new Object[0]);
                    this.f11031l.f11005w.setValue(b.FAILED);
                    this.f11031l.f10993E.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11031l.f10995G;
                    String string = StringUtils.getString(R.string.badge_error_gif_mp4_failed, message);
                    string.getClass();
                    c.d dVar = new c.d(string);
                    this.f11027h = C13441l.m71974a(message);
                    this.f11028i = 1;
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
                this.f11031l.m10087h0(this.f11032m);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.k3$d$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertGifToMp4$1$onFinish$1", m71961f = "GifViewModel.kt", m71962l = {Command.CMD_SET_DEVICE_STORAGE}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11033h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2398k3 f11034i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11035j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f11036k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f11037l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2398k3 c2398k3, String str, String str2, String str3, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11034i = c2398k3;
                this.f11035j = str;
                this.f11036k = str2;
                this.f11037l = str3;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f11034i, this.f11035j, this.f11036k, this.f11037l, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11033h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f11034i.m8338O()).mo80956h("阶段一完成：GIF->MP4预览文件生成成功 - " + this.f11035j, new Object[0]);
                    this.f11034i.f10989A.setValue(this.f11035j);
                    this.f11034i.f11007y.setValue(C13431b.m71958e(50));
                    this.f11033h = 1;
                    if (C20917x0.m98062a(500L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f11034i.m10089j0(this.f11035j, this.f11036k, this.f11037l);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.k3$d$d, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertGifToMp4$1$onStatistics$1", m71961f = "GifViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class C21468d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11038h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2398k3 f11039i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21468d(C2398k3 c2398k3, InterfaceC2014e<? super C21468d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11039i = c2398k3;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new C21468d(this.f11039i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11038h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                if (((Number) this.f11039i.f11007y.getValue()).intValue() < 49) {
                    this.f11039i.f11007y.setValue(C13431b.m71958e(C18912h.m91896h(((Number) this.f11039i.f11007y.getValue()).intValue() + 1, 49)));
                }
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21468d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public d(String str, String str2, String str3) {
            this.f11021b = str;
            this.f11022c = str2;
            this.f11023d = str3;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new a(c2398k3, this.f11023d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new b(str, th2, c2398k3, this.f11023d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new c(c2398k3, this.f11021b, this.f11022c, this.f11023d, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new C21468d(c2398k3, null));
        }
    }

    /* JADX INFO: renamed from: cn.k3$e */
    public static final class e implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11041b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f11042c;

        /* JADX INFO: renamed from: cn.k3$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertMp4ToAvi$1$onCancel$1", m71961f = "GifViewModel.kt", m71962l = {315}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11043h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2398k3 f11044i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11045j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2398k3 c2398k3, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11044i = c2398k3;
                this.f11045j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11044i, this.f11045j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11043h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(this.f11044i.m8338O()).mo80959n("MP4->AVI转换被取消", new Object[0]);
                    this.f11044i.f11005w.setValue(b.FAILED);
                    this.f11044i.f10993E.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11044i.f10995G;
                    String string = StringUtils.getString(R.string.badge_error_gif_avi_canceled);
                    string.getClass();
                    c.d dVar = new c.d(string);
                    this.f11043h = 1;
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
                this.f11044i.m10087h0(this.f11045j);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.k3$e$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertMp4ToAvi$1$onError$1", m71961f = "GifViewModel.kt", m71962l = {331}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f11046h;

            /* JADX INFO: renamed from: i */
            public int f11047i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11048j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f11049k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C2398k3 f11050l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f11051m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C2398k3 c2398k3, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11048j = str;
                this.f11049k = th2;
                this.f11050l = c2398k3;
                this.f11051m = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f11048j, this.f11049k, this.f11050l, this.f11051m, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11047i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f11048j;
                    if (message == null) {
                        Throwable th2 = this.f11049k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    C15836a.f84054a.m80962q(this.f11050l.m8338O()).mo80954b("MP4->AVI转换错误：".concat(message), new Object[0]);
                    this.f11050l.f11005w.setValue(b.FAILED);
                    this.f11050l.f10993E.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11050l.f10995G;
                    String string = StringUtils.getString(R.string.badge_error_gif_avi_failed, message);
                    string.getClass();
                    c.d dVar = new c.d(string);
                    this.f11046h = C13441l.m71974a(message);
                    this.f11047i = 1;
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
                this.f11050l.m10087h0(this.f11051m);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.k3$e$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertMp4ToAvi$1$onFinish$1", m71961f = "GifViewModel.kt", m71962l = {295, 296}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11052h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2398k3 f11053i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11054j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f11055k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2398k3 c2398k3, String str, String str2, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11053i = c2398k3;
                this.f11054j = str;
                this.f11055k = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f11053i, this.f11054j, this.f11055k, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0080, code lost:
            
                if (p766yo.C20917x0.m98062a(50, r6) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11052h;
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
                    this.f11053i.m10087h0(this.f11055k);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(this.f11053i.m8338O()).mo80956h("阶段二完成：MP4->AVI推送文件生成成功 - " + this.f11054j, new Object[0]);
                this.f11053i.f10991C.setValue(this.f11054j);
                this.f11053i.f11005w.setValue(b.SUCCESS);
                this.f11053i.f11007y.setValue(C13431b.m71958e(100));
                InterfaceC2057v interfaceC2057v = this.f11053i.f10995G;
                c.a aVar = c.a.f11015a;
                this.f11052h = 1;
                if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                }
                return objM10689f;
                this.f11052h = 2;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.k3$e$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertMp4ToAvi$1$onStatistics$1", m71961f = "GifViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11056h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2398k3 f11057i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2398k3 c2398k3, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11057i = c2398k3;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f11057i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11056h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                if (((Number) this.f11057i.f11007y.getValue()).intValue() < 99) {
                    this.f11057i.f11007y.setValue(C13431b.m71958e(C18912h.m91900l(((Number) this.f11057i.f11007y.getValue()).intValue() + 1, 50, 99)));
                }
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public e(String str, String str2) {
            this.f11041b = str;
            this.f11042c = str2;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new a(c2398k3, this.f11042c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new b(str, th2, c2398k3, this.f11042c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new c(c2398k3, this.f11041b, this.f11042c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C2398k3 c2398k3 = C2398k3.this;
            c2398k3.m8339P(new d(c2398k3, null));
        }
    }

    /* JADX INFO: renamed from: cn.k3$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$convertMp4ToAvi$2", m71961f = "GifViewModel.kt", m71962l = {345}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11058h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f11060j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Exception exc, InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11060j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2398k3.this.new f(this.f11060j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11058h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2398k3.this.f10995G;
                int i11 = R.string.badge_error_gif_avi_failed;
                String message = this.f11060j.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                c.d dVar = new c.d(string);
                this.f11058h = 1;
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
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.k3$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$selectHistory$1", m71961f = "GifViewModel.kt", m71962l = {375}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11061h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f11062i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f11063j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2398k3 f11064k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, C2398k3 c2398k3, InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11062i = str;
            this.f11063j = str2;
            this.f11064k = c2398k3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f11062i, this.f11063j, this.f11064k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11061h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String str2 = this.f11062i;
                if (str2 != null) {
                    C2398k3 c2398k3 = this.f11064k;
                    c2398k3.f10989A.setValue(str2);
                    C15836a.f84054a.m80962q(c2398k3.m8338O()).mo80953a("设置GIF历史预览路径: ".concat(str2), new Object[0]);
                }
                String str3 = this.f11063j;
                if (str3 != null) {
                    C2398k3 c2398k4 = this.f11064k;
                    c2398k4.f10991C.setValue(str3);
                    C15836a.f84054a.m80962q(c2398k4.m8338O()).mo80953a("设置GIF历史推送路径: ".concat(str3), new Object[0]);
                }
                String str4 = this.f11062i;
                if ((str4 != null && str4.length() != 0) || ((str = this.f11063j) != null && str.length() != 0)) {
                    this.f11064k.f11003u.setValue(C13431b.m71954a(true));
                    InterfaceC2057v interfaceC2057v = this.f11064k.f10995G;
                    c.e eVar = new c.e("");
                    this.f11061h = 1;
                    if (interfaceC2057v.emit(eVar, this) == objM10689f) {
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
            return ((g) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.k3$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$special$$inlined$flatMapLatest$1", m71961f = "GifViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super String>, Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11065h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11066i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11067j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2398k3 f11068k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC2014e interfaceC2014e, C2398k3 c2398k3) {
            super(3, interfaceC2014e);
            this.f11068k = c2398k3;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11065h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f11066i;
                Object obj2 = this.f11067j;
                int iIntValue = ((Number) obj2).intValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                String str = strM99174n != null ? strM99174n : "";
                C15836a.f84054a.m80962q(this.f11068k.m8338O()).mo80953a("设备连接状态变化，当前MAC: " + str + ", 连接状态: " + iIntValue, new Object[0]);
                InterfaceC2026d interfaceC2026dM8718x = C2030f.m8718x(str);
                this.f11066i = C13441l.m71974a(interfaceC2028e);
                this.f11067j = C13441l.m71974a(obj2);
                this.f11065h = 1;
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
            h hVar = new h(interfaceC2014e, this.f11068k);
            hVar.f11066i = interfaceC2028e;
            hVar.f11067j = num;
            return hVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.k3$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$special$$inlined$flatMapLatest$2", m71961f = "GifViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super List<? extends C16505e>>, String, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11069h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11070i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11071j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2398k3 f11072k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC2014e interfaceC2014e, C2398k3 c2398k3) {
            super(3, interfaceC2014e);
            this.f11072k = c2398k3;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2026d<List<C16505e>> interfaceC2026dM8718x;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11069h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f11070i;
                Object obj2 = this.f11071j;
                String str = (String) obj2;
                if (str.length() > 0) {
                    C15836a.f84054a.m80962q(this.f11072k.m8338O()).mo80953a("查询MAC[" + str + "]的GIF历史记录", new Object[0]);
                    interfaceC2026dM8718x = this.f11072k.f10997I.m86985c(str, 3);
                } else {
                    C15836a.f84054a.m80962q(this.f11072k.m8338O()).mo80953a("MAC为空，返回空历史记录", new Object[0]);
                    interfaceC2026dM8718x = C2030f.m8718x(C20803r.m97725l());
                }
                this.f11070i = C13441l.m71974a(interfaceC2028e);
                this.f11071j = C13441l.m71974a(obj2);
                this.f11069h = 1;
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
            i iVar = new i(interfaceC2014e, this.f11072k);
            iVar.f11070i = interfaceC2028e;
            iVar.f11071j = str;
            return iVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.k3$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifViewModel$startConvert$1", m71961f = "GifViewModel.kt", m71962l = {119, 123, 146}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11073h;

        /* JADX INFO: renamed from: i */
        public int f11074i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Uri f11076k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Uri uri, InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11076k = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2398k3.this.new j(this.f11076k, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x01d3, code lost:
        
            if (r2.emit(r3, r17) == r6) goto L43;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2398k3 c2398k3;
            File file;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11074i;
            C20221e0 c20221e0 = null;
            try {
                try {
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C2398k3.this.f11005w.setValue(b.CONVERTING);
                        C2398k3.this.f11007y.setValue(C13431b.m71958e(0));
                        C2398k3.this.f10993E.setValue(C13431b.m71954a(true));
                        InterfaceC2057v interfaceC2057v = C2398k3.this.f10995G;
                        c.b bVar = c.b.f11016a;
                        this.f11074i = 1;
                        if (interfaceC2057v.emit(bVar, this) == objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                    } else if (i10 == 2) {
                        C20234p.m95621b(obj);
                        Context contextM10091l0 = C2398k3.this.m10091l0();
                        File fileM10098s0 = C2398k3.this.m10098s0(contextM10091l0, this.f11076k);
                        String absolutePath = new File(fileM10098s0, "input.gif").getAbsolutePath();
                        C20232n c20232nM10090k0 = C2398k3.this.m10090k0(contextM10091l0);
                        String str = (String) c20232nM10090k0.m95606a();
                        String str2 = (String) c20232nM10090k0.m95607b();
                        file = new File(absolutePath);
                        if (file.exists() || file.length() == 0) {
                            throw new IllegalStateException("GIF temp file invalid: " + file.length() + " bytes");
                        }
                        C15836a.a aVar = C15836a.f84054a;
                        aVar.m80962q(C2398k3.this.m8338O()).mo80953a("开始GIF转换:", new Object[0]);
                        aVar.m80962q(C2398k3.this.m8338O()).mo80953a("输入GIF: " + absolutePath + " (" + file.length() + " bytes)", new Object[0]);
                        C15836a.b bVarM80962q = aVar.m80962q(C2398k3.this.m8338O());
                        StringBuilder sb2 = new StringBuilder("MP4输出: ");
                        sb2.append(str);
                        bVarM80962q.mo80953a(sb2.toString(), new Object[0]);
                        aVar.m80962q(C2398k3.this.m8338O()).mo80953a("AVI输出: " + str2, new Object[0]);
                        C2398k3 c2398k4 = C2398k3.this;
                        absolutePath.getClass();
                        String absolutePath2 = fileM10098s0.getAbsolutePath();
                        absolutePath2.getClass();
                        c2398k4.m10088i0(absolutePath, str, str2, absolutePath2);
                    } else {
                        if (i10 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                    C20233o.a aVar2 = C20233o.f100018b;
                    C18172i c18172i = c2398k3.f10998J;
                    if (c18172i != null) {
                        c18172i.m88490b();
                        c20221e0 = C20221e0.f100007a;
                    }
                    C20233o.m95611b(c20221e0);
                } catch (Throwable th2) {
                    C20233o.a aVar3 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th2));
                }
                c2398k3 = C2398k3.this;
                this.f11074i = 2;
                if (C20917x0.m98062a(300L, this) == objM10689f) {
                    return objM10689f;
                }
                Context contextM10091l1 = C2398k3.this.m10091l0();
                File fileM10098s1 = C2398k3.this.m10098s0(contextM10091l1, this.f11076k);
                String absolutePath3 = new File(fileM10098s1, "input.gif").getAbsolutePath();
                C20232n c20232nM10090k1 = C2398k3.this.m10090k0(contextM10091l1);
                String str3 = (String) c20232nM10090k1.m95606a();
                String str4 = (String) c20232nM10090k1.m95607b();
                file = new File(absolutePath3);
                if (file.exists()) {
                }
                throw new IllegalStateException("GIF temp file invalid: " + file.length() + " bytes");
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2398k3.this.m8338O()).mo80955c(e10, "GIF转换启动失败", new Object[0]);
                C2398k3.this.f11005w.setValue(b.FAILED);
                C2398k3.this.f10993E.setValue(C13431b.m71954a(false));
                InterfaceC2057v interfaceC2057v2 = C2398k3.this.f10995G;
                int i11 = R.string.badge_error_gif_convert_failed;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                c.d dVar = new c.d(string);
                this.f11073h = C13441l.m71974a(e10);
                this.f11074i = 3;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C2398k3() {
        InterfaceC2058w<Uri> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f11001s = interfaceC2058wM8759a;
        this.f11002t = C2030f.m8696b(interfaceC2058wM8759a);
        Boolean bool = Boolean.FALSE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(bool);
        this.f11003u = interfaceC2058wM8759a2;
        this.f11004v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<b> interfaceC2058wM8759a3 = C2045m0.m8759a(b.IDLE);
        this.f11005w = interfaceC2058wM8759a3;
        this.f11006x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        this.f11007y = interfaceC2058wM8759a4;
        this.f11008z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<String> interfaceC2058wM8759a5 = C2045m0.m8759a(null);
        this.f10989A = interfaceC2058wM8759a5;
        this.f10990B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<String> interfaceC2058wM8759a6 = C2045m0.m8759a(null);
        this.f10991C = interfaceC2058wM8759a6;
        this.f10992D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a7 = C2045m0.m8759a(bool);
        this.f10993E = interfaceC2058wM8759a7;
        this.f10994F = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2057v<c> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f10995G = interfaceC2057vM8675a;
        this.f10996H = C2030f.m8695a(interfaceC2057vM8675a);
        this.f10997I = new C17774x();
        InterfaceC2026d interfaceC2026dM8694H = C2030f.m8694H(C17762r.f90892k1.m86958a().m86799K1(), new h(null, this));
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<String> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2026dM8694H, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), "");
        this.f10999K = interfaceC2041k0M8692F;
        this.f11000L = C2030f.m8692F(C2030f.m8694H(interfaceC2041k0M8692F, new i(null, this)), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), C20803r.m97725l());
    }

    public final InterfaceC2041k0<List<C16505e>> getHistoryList() {
        return this.f11000L;
    }

    public final InterfaceC2021a0<c> getUiEvents() {
        return this.f10996H;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m10087h0(String str) {
        try {
            C15110n.m78132w(new File(str));
            C15836a.f84054a.m80962q(m8338O()).mo80953a("临时目录清理成功: " + str, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80960o(e10, "清理临时目录失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m10088i0(String str, String str2, String str3, String str4) {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        int pictureWidth = value != null ? value.getPictureWidth() : 368;
        if (pictureWidth <= 0) {
            pictureWidth = 368;
        }
        int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
        int i10 = pictureWidth * 2;
        int i11 = (pictureHeigh > 0 ? pictureHeigh : 368) * 2;
        String[] strArrM88482c = new C18166c().m88481b("-y").m88481b("-i", str).m88481b("-vf", "fps=12,scale=" + i10 + SystemInfoUtil.COLON + i11 + ":force_original_aspect_ratio=increase:flags=lanczos,setsar=1,crop=" + i10 + SystemInfoUtil.COLON + i11).m88481b("-c:v", "mpeg4").m88481b("-r", "12").m88481b("-q:v", SpeechSynthesizer.REQUEST_HTTP_DNS_ON).m88481b("-pix_fmt", "yuv420p").m88481b("-an").m88481b("-movflags", "+faststart").m88481b(str2).m88482c();
        C15836a.b bVarM80962q = C15836a.f84054a.m80962q(m8338O());
        String strM97686b0 = C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null);
        StringBuilder sb2 = new StringBuilder("GIF->MP4命令: ");
        sb2.append(strM97686b0);
        bVarM80962q.mo80953a(sb2.toString(), new Object[0]);
        this.f10998J = C18170g.f93269a.m88488e(strArrM88482c, new d(str2, str3, str4));
    }

    /* JADX INFO: renamed from: j0 */
    public final void m10089j0(String str, String str2, String str3) {
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80953a("开始阶段二：MP4->AVI推送文件", new Object[0]);
            BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
            int pictureWidth = value != null ? value.getPictureWidth() : 368;
            if (pictureWidth <= 0) {
                pictureWidth = 368;
            }
            int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
            int i10 = pictureHeigh > 0 ? pictureHeigh : 368;
            String[] strArrM88482c = new C18166c().m88481b("-i", str).m88481b("-vf", "scale=" + pictureWidth + SystemInfoUtil.COLON + i10 + ":force_original_aspect_ratio=disable:flags=lanczos,setsar=1").m88481b("-c:v", "mjpeg").m88481b("-q:v", "5").m88481b("-an").m88481b("-f", "avi").m88481b("-y", str2).m88482c();
            C15836a.b bVarM80962q = aVar.m80962q(m8338O());
            String strM97686b0 = C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null);
            StringBuilder sb2 = new StringBuilder("MP4->AVI命令: ");
            sb2.append(strM97686b0);
            bVarM80962q.mo80953a(sb2.toString(), new Object[0]);
            this.f10998J = C18170g.f93269a.m88488e(strArrM88482c, new e(str2, str3));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "启动MP4->AVI转换失败", new Object[0]);
            this.f11005w.setValue(b.FAILED);
            this.f10993E.setValue(Boolean.FALSE);
            m8339P(new f(e10, null));
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final C20232n<String, String> m10090k0(Context context) {
        File file = new File(context.getExternalFilesDir(null), "converted_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        return new C20232n<>(new File(file, "gif_" + jCurrentTimeMillis + "_preview.mp4").getAbsolutePath(), new File(file, "gif_" + jCurrentTimeMillis + "_push.avi").getAbsolutePath());
    }

    /* JADX INFO: renamed from: l0 */
    public final Context m10091l0() {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            objInvoke.getClass();
            return (Context) objInvoke;
        } catch (Exception e10) {
            C3119f0.m13693a(StringUtils.getString(R.string.error_application_context_unavailable), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final InterfaceC2041k0<Integer> m10092m0() {
        return this.f11008z;
    }

    /* JADX INFO: renamed from: n0 */
    public final InterfaceC2041k0<b> m10093n0() {
        return this.f11006x;
    }

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2041k0<String> m10094o0() {
        return this.f10992D;
    }

    /* JADX INFO: renamed from: p0 */
    public final InterfaceC2041k0<String> m10095p0() {
        return this.f10990B;
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC2041k0<Boolean> m10096q0() {
        return this.f11004v;
    }

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC2041k0<Boolean> m10097r0() {
        return this.f10994F;
    }

    /* JADX INFO: renamed from: s0 */
    public final File m10098s0(Context context, Uri uri) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = new File(context.getCacheDir(), "temp_gif_" + System.currentTimeMillis());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "input.gif");
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            C18248r0.m88772a("Cannot open GIF file");
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                C15099c.m78093a(fileOutputStream, null);
                C15099c.m78093a(inputStreamOpenInputStream, null);
                C15836a.f84054a.m80962q(m8338O()).mo80953a("GIF复制到临时目录: " + file2.getAbsolutePath() + " (" + file2.length() + " bytes)", new Object[0]);
                return file;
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

    /* JADX INFO: renamed from: t0 */
    public final void m10099t0(String str, String str2) {
        m8339P(new g(str, str2, this, null));
    }

    /* JADX INFO: renamed from: u0 */
    public final void m10100u0(Uri uri) {
        uri.getClass();
        this.f11001s.setValue(uri);
        this.f11003u.setValue(Boolean.TRUE);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置选中GIF: " + uri, new Object[0]);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m10101v0(Uri uri) {
        uri.getClass();
        if (this.f11005w.getValue() == b.CONVERTING) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("转换已在进行中，忽略重复操作", new Object[0]);
        } else {
            m8339P(new j(uri, null));
        }
    }

    /* JADX INFO: renamed from: cn.k3$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: cn.k3$c */
    public static abstract class c {

        /* JADX INFO: renamed from: cn.k3$c$a */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            public static final a f11015a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.k3$c$b */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f11016a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.k3$c$c, reason: collision with other inner class name */
        public static final class C21467c extends c {

            /* JADX INFO: renamed from: a */
            public static final C21467c f11017a = new C21467c();

            public C21467c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.k3$c$d */
        public static final class d extends c {

            /* JADX INFO: renamed from: a */
            public final String f11018a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str) {
                super(null);
                str.getClass();
                this.f11018a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10103a() {
                return this.f11018a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && C15526s.m79938b(this.f11018a, ((d) obj).f11018a);
            }

            public int hashCode() {
                return this.f11018a.hashCode();
            }

            public String toString() {
                return "ShowError(error=" + this.f11018a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.k3$c$e */
        public static final class e extends c {

            /* JADX INFO: renamed from: a */
            public final String f11019a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str) {
                super(null);
                str.getClass();
                this.f11019a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10104a() {
                return this.f11019a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && C15526s.m79938b(this.f11019a, ((e) obj).f11019a);
            }

            public int hashCode() {
                return this.f11019a.hashCode();
            }

            public String toString() {
                return "ShowToast(message=" + this.f11019a + ")";
            }
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }
    }
}

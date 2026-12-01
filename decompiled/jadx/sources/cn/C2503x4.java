package cn;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C3119f0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.qix.library.bean.BadgeInfoReturn;
import com.qix.library.bean.VideoDialInfoReturn;
import com.qix.library.sdk.UpdateListener;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jo.C15098b;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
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
import p383i2.C14461a;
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
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import to.C18912h;

/* JADX INFO: renamed from: cn.x4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2503x4 extends C1637f {

    /* JADX INFO: renamed from: U */
    public static final b f11681U = new b(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<String> f11682A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<String> f11683B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<String> f11684C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<String> f11685D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<d> f11686E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<d> f11687F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<Boolean> f11688G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<Boolean> f11689H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<Integer> f11690I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<Integer> f11691J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2057v<e> f11692K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2021a0<e> f11693L;

    /* JADX INFO: renamed from: M */
    public VideoDialInfoReturn f11694M;

    /* JADX INFO: renamed from: N */
    public C18172i f11695N;

    /* JADX INFO: renamed from: O */
    public final InterfaceC2058w<Float> f11696O;

    /* JADX INFO: renamed from: P */
    public final InterfaceC2041k0<Float> f11697P;

    /* JADX INFO: renamed from: Q */
    public final C17774x f11698Q;

    /* JADX INFO: renamed from: R */
    public final InterfaceC2041k0<String> f11699R;

    /* JADX INFO: renamed from: S */
    public final InterfaceC2041k0<List<C16505e>> f11700S;

    /* JADX INFO: renamed from: T */
    public final q f11701T;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<List<Uri>> f11702s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<List<Uri>> f11703t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Boolean> f11704u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Boolean> f11705v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<c> f11706w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<c> f11707x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f11708y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f11709z;

    /* JADX INFO: renamed from: cn.x4$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$1", m71961f = "MultiImageViewModel.kt", m71962l = {147}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11710h;

        /* JADX INFO: renamed from: cn.x4$a$a, reason: collision with other inner class name */
        public static final class C21492a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2503x4 f11712a;

            public C21492a(C2503x4 c2503x4) {
                this.f11712a = c2503x4;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(VideoDialInfoReturn videoDialInfoReturn, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (videoDialInfoReturn != null) {
                    this.f11712a.f11694M = videoDialInfoReturn;
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11710h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<VideoDialInfoReturn> interfaceC2041k0M86927s2 = C17762r.f90892k1.m86958a().m86927s2();
                C21492a c21492a = new C21492a(C2503x4.this);
                this.f11710h = 1;
                if (interfaceC2041k0M86927s2.mo1397a(c21492a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.x4$c */
    public enum c {
        IDLE,
        CONVERTING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f11718f = C13782b.m73170a(m10638a());
    }

    /* JADX INFO: renamed from: cn.x4$d */
    public enum d {
        IDLE,
        PUSHING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f11724f = C13782b.m73170a(m10639a());
    }

    /* JADX INFO: renamed from: cn.x4$f */
    public static final class f implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11733b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f11734c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f11735d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f11736e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ long f11737f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String[] f11738g;

        /* JADX INFO: renamed from: cn.x4$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertImagesToVideoDualOptimized$1$onCancel$1", m71961f = "MultiImageViewModel.kt", m71962l = {495}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11739h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11740i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11741j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2503x4 c2503x4, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11740i = c2503x4;
                this.f11741j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11740i, this.f11741j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11739h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f11740i.m10618H0(null, "MP4视频转换被取消");
                    this.f11740i.f11706w.setValue(c.FAILED);
                    this.f11740i.f11688G.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11740i.f11692K;
                    String string = StringUtils.getString(R.string.badge_error_video_convert_canceled);
                    string.getClass();
                    e.f fVar = new e.f(string);
                    this.f11739h = 1;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f11740i.m10608p0(this.f11741j);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$f$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertImagesToVideoDualOptimized$1$onError$1", m71961f = "MultiImageViewModel.kt", m71962l = {512}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f11742h;

            /* JADX INFO: renamed from: i */
            public int f11743i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11744j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f11745k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C2503x4 f11746l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String[] f11747m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f11748n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C2503x4 c2503x4, String[] strArr, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11744j = str;
                this.f11745k = th2;
                this.f11746l = c2503x4;
                this.f11747m = strArr;
                this.f11748n = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f11744j, this.f11745k, this.f11746l, this.f11747m, this.f11748n, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11743i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f11744j;
                    if (message == null) {
                        Throwable th2 = this.f11745k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    this.f11746l.m10616F0("MP4视频转换错误：".concat(message));
                    this.f11746l.m10614D0("失败的FFmpeg命令: " + C20796n.m97686b0(this.f11747m, " ", null, null, 0, null, null, 62, null));
                    this.f11746l.f11706w.setValue(c.FAILED);
                    this.f11746l.f11688G.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11746l.f11692K;
                    String string = StringUtils.getString(R.string.badge_error_mp4_convert_failed, message);
                    string.getClass();
                    e.f fVar = new e.f(string);
                    this.f11742h = C13441l.m71974a(message);
                    this.f11743i = 1;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f11746l.m10608p0(this.f11748n);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$f$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertImagesToVideoDualOptimized$1$onFinish$1", m71961f = "MultiImageViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11749h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11750i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11751j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f11752k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f11753l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f11754m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2503x4 c2503x4, String str, String str2, String str3, int i10, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11750i = c2503x4;
                this.f11751j = str;
                this.f11752k = str2;
                this.f11753l = str3;
                this.f11754m = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f11750i, this.f11751j, this.f11752k, this.f11753l, this.f11754m, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11749h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f11750i.m10617G0("第一阶段完成：MP4流畅播放文件生成成功 - " + this.f11751j);
                this.f11750i.f11682A.setValue(this.f11751j);
                this.f11750i.m10630s0(this.f11752k, this.f11753l, this.f11754m);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$f$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertImagesToVideoDualOptimized$1$onStatistics$1", m71961f = "MultiImageViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11755h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f11756i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0162p f11757j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2503x4 f11758k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(long j10, C0162p c0162p, C2503x4 c2503x4, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11756i = j10;
                this.f11757j = c0162p;
                this.f11758k = c2503x4;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f11756i, this.f11757j, this.f11758k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11755h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int iM91900l = (this.f11756i > 0 ? C18912h.m91900l((int) ((this.f11757j.m785a() / this.f11756i) * ((double) 100)), 0, 100) : 0) / 2;
                this.f11758k.f11708y.setValue(C13431b.m71958e(iM91900l));
                this.f11758k.m10614D0("MP4流畅播放转换进度: " + iM91900l + "%");
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public f(String str, String str2, String str3, int i10, long j10, String[] strArr) {
            this.f11733b = str;
            this.f11734c = str2;
            this.f11735d = str3;
            this.f11736e = i10;
            this.f11737f = j10;
            this.f11738g = strArr;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new a(c2503x4, this.f11734c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new b(str, th2, c2503x4, this.f11738g, this.f11734c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new c(c2503x4, this.f11733b, this.f11734c, this.f11735d, this.f11736e, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new d(this.f11737f, c0162p, c2503x4, null));
        }
    }

    /* JADX INFO: renamed from: cn.x4$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertImagesToVideoDualOptimized$2", m71961f = "MultiImageViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_DEST_NODE_BUBBLE}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11759h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f11761j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Exception exc, InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11761j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new g(this.f11761j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11759h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2503x4.this.f11692K;
                int i11 = R.string.badge_error_slideshow_start_failed;
                String message = this.f11761j.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                e.f fVar = new e.f(string);
                this.f11759h = 1;
                if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.x4$h */
    public static final class h implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f11763b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f11764c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f11765d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String[] f11766e;

        /* JADX INFO: renamed from: cn.x4$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertToAviOptimized$1$onCancel$1", m71961f = "MultiImageViewModel.kt", m71962l = {620}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11767h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11768i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11769j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2503x4 c2503x4, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11768i = c2503x4;
                this.f11769j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11768i, this.f11769j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11767h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f11768i.m10618H0(null, "AVI视频转换被取消");
                    this.f11768i.f11706w.setValue(c.FAILED);
                    this.f11768i.f11688G.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11768i.f11692K;
                    String string = StringUtils.getString(R.string.badge_error_avi_convert_canceled);
                    string.getClass();
                    e.f fVar = new e.f(string);
                    this.f11767h = 1;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f11768i.m10608p0(this.f11769j);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$h$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertToAviOptimized$1$onError$1", m71961f = "MultiImageViewModel.kt", m71962l = {637}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f11770h;

            /* JADX INFO: renamed from: i */
            public int f11771i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11772j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Throwable f11773k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C2503x4 f11774l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String[] f11775m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f11776n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Throwable th2, C2503x4 c2503x4, String[] strArr, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11772j = str;
                this.f11773k = th2;
                this.f11774l = c2503x4;
                this.f11775m = strArr;
                this.f11776n = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f11772j, this.f11773k, this.f11774l, this.f11775m, this.f11776n, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11771i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String message = this.f11772j;
                    if (message == null) {
                        Throwable th2 = this.f11773k;
                        message = th2 != null ? th2.getMessage() : null;
                        if (message == null) {
                            message = "";
                        }
                    }
                    this.f11774l.m10616F0("AVI视频转换错误：".concat(message));
                    this.f11774l.m10614D0("失败的FFmpeg命令: " + C20796n.m97686b0(this.f11775m, " ", null, null, 0, null, null, 62, null));
                    this.f11774l.f11706w.setValue(c.FAILED);
                    this.f11774l.f11688G.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11774l.f11692K;
                    String string = StringUtils.getString(R.string.badge_error_avi_convert_failed, message);
                    string.getClass();
                    e.f fVar = new e.f(string);
                    this.f11770h = C13441l.m71974a(message);
                    this.f11771i = 1;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f11774l.m10608p0(this.f11776n);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$h$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertToAviOptimized$1$onFinish$1", m71961f = "MultiImageViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11777h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11778i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f11779j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f11780k;

            /* JADX INFO: renamed from: cn.x4$h$c$a */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertToAviOptimized$1$onFinish$1$1", m71961f = "MultiImageViewModel.kt", m71962l = {591, 592}, m71963m = "invokeSuspend")
            public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11781h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2503x4 f11782i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2503x4 c2503x4, InterfaceC2014e<? super a> interfaceC2014e) {
                    super(1, interfaceC2014e);
                    this.f11782i = c2503x4;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                    return new a(this.f11782i, interfaceC2014e);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
                
                    if (p766yo.C20917x0.m98062a(50, r4) == r0) goto L15;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11781h;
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
                    this.f11782i.m10617G0("=== 双格式转换完成，发送ConvertComplete事件 ===");
                    InterfaceC2057v interfaceC2057v = this.f11782i.f11692K;
                    e.a aVar = e.a.f11725a;
                    this.f11781h = 1;
                    if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                    }
                    return objM10689f;
                    this.f11781h = 2;
                }

                @Override // no.InterfaceC16567l
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2503x4 c2503x4, String str, String str2, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11778i = c2503x4;
                this.f11779j = str;
                this.f11780k = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f11778i, this.f11779j, this.f11780k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11777h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f11778i.m10617G0("第二阶段完成：AVI文件生成成功 - " + this.f11779j);
                this.f11778i.f11706w.setValue(c.SUCCESS);
                this.f11778i.f11684C.setValue(this.f11779j);
                C2503x4 c2503x4 = this.f11778i;
                c2503x4.m8339P(new a(c2503x4, null));
                this.f11778i.m10608p0(this.f11780k);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$h$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertToAviOptimized$1$onStatistics$1", m71961f = "MultiImageViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11783h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f11784i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0162p f11785j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2503x4 f11786k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(long j10, C0162p c0162p, C2503x4 c2503x4, InterfaceC2014e<? super d> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11784i = j10;
                this.f11785j = c0162p;
                this.f11786k = c2503x4;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f11784i, this.f11785j, this.f11786k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11783h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                int iM91900l = ((this.f11784i > 0 ? C18912h.m91900l((int) ((this.f11785j.m785a() / this.f11784i) * ((double) 100)), 0, 100) : 0) / 2) + 50;
                this.f11786k.f11708y.setValue(C13431b.m71958e(iM91900l));
                this.f11786k.m10614D0("AVI推送文件转换进度: " + iM91900l + "%");
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public h(String str, String str2, long j10, String[] strArr) {
            this.f11763b = str;
            this.f11764c = str2;
            this.f11765d = j10;
            this.f11766e = strArr;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new a(c2503x4, this.f11764c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new b(str, th2, c2503x4, this.f11766e, this.f11764c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new c(c2503x4, this.f11763b, this.f11764c, null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new d(this.f11765d, c0162p, c2503x4, null));
        }
    }

    /* JADX INFO: renamed from: cn.x4$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$convertToAviOptimized$2", m71961f = "MultiImageViewModel.kt", m71962l = {654}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11787h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f11789j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Exception exc, InterfaceC2014e<? super i> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11789j = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new i(this.f11789j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11787h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2503x4.this.f11692K;
                int i11 = R.string.badge_error_avi_convert_start_failed;
                String message = this.f11789j.getMessage();
                if (message == null) {
                    message = "";
                }
                String string = StringUtils.getString(i11, message);
                string.getClass();
                e.f fVar = new e.f(string);
                this.f11787h = 1;
                if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.x4$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$selectHistory$1", m71961f = "MultiImageViewModel.kt", m71962l = {816}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11790h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f11791i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f11792j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2503x4 f11793k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, String str2, C2503x4 c2503x4, InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11791i = str;
            this.f11792j = str2;
            this.f11793k = c2503x4;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new j(this.f11791i, this.f11792j, this.f11793k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11790h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String str2 = this.f11791i;
                if (str2 != null) {
                    C2503x4 c2503x4 = this.f11793k;
                    c2503x4.f11682A.setValue(str2);
                    C15836a.f84054a.m80962q(c2503x4.m8338O()).mo80953a("设置多图历史预览路径: ".concat(str2), new Object[0]);
                }
                String str3 = this.f11792j;
                if (str3 != null) {
                    C2503x4 c2503x5 = this.f11793k;
                    c2503x5.f11684C.setValue(str3);
                    C15836a.f84054a.m80962q(c2503x5.m8338O()).mo80953a("设置多图历史推送路径: ".concat(str3), new Object[0]);
                }
                String str4 = this.f11791i;
                if ((str4 != null && str4.length() != 0) || ((str = this.f11792j) != null && str.length() != 0)) {
                    this.f11793k.f11704u.setValue(C13431b.m71954a(true));
                    C15836a.f84054a.m80962q(this.f11793k.m8338O()).mo80953a("多图历史记录选择完成，更新hasSelectedImages状态为true", new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f11793k.f11692K;
                    e.c cVar = e.c.f11727a;
                    this.f11790h = 1;
                    if (interfaceC2057v.emit(cVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.x4$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$setSelectedImage$2", m71961f = "MultiImageViewModel.kt", m71962l = {172}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11794h;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new k(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11794h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2503x4.this.f11692K;
                e.c cVar = e.c.f11727a;
                this.f11794h = 1;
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
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x4$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$special$$inlined$flatMapLatest$1", m71961f = "MultiImageViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super String>, Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11796h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11797i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11798j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2503x4 f11799k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC2014e interfaceC2014e, C2503x4 c2503x4) {
            super(3, interfaceC2014e);
            this.f11799k = c2503x4;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11796h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f11797i;
                Object obj2 = this.f11798j;
                int iIntValue = ((Number) obj2).intValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                String str = strM99174n != null ? strM99174n : "";
                C15836a.f84054a.m80962q(this.f11799k.m8338O()).mo80953a("设备连接状态变化，当前MAC: " + str + ", 连接状态: " + iIntValue, new Object[0]);
                InterfaceC2026d interfaceC2026dM8718x = C2030f.m8718x(str);
                this.f11797i = C13441l.m71974a(interfaceC2028e);
                this.f11798j = C13441l.m71974a(obj2);
                this.f11796h = 1;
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
            l lVar = new l(interfaceC2014e, this.f11799k);
            lVar.f11797i = interfaceC2028e;
            lVar.f11798j = num;
            return lVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x4$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$special$$inlined$flatMapLatest$2", m71961f = "MultiImageViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super List<? extends C16505e>>, String, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11800h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11801i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11802j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2503x4 f11803k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC2014e interfaceC2014e, C2503x4 c2503x4) {
            super(3, interfaceC2014e);
            this.f11803k = c2503x4;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2026d<List<C16505e>> interfaceC2026dM8718x;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11800h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f11801i;
                Object obj2 = this.f11802j;
                String str = (String) obj2;
                if (str.length() > 0) {
                    C15836a.f84054a.m80962q(this.f11803k.m8338O()).mo80953a("查询MAC[" + str + "]的多图历史记录", new Object[0]);
                    interfaceC2026dM8718x = this.f11803k.f11698Q.m86985c(str, 2);
                } else {
                    C15836a.f84054a.m80962q(this.f11803k.m8338O()).mo80953a("MAC为空，返回空历史记录", new Object[0]);
                    interfaceC2026dM8718x = C2030f.m8718x(C20803r.m97725l());
                }
                this.f11801i = C13441l.m71974a(interfaceC2028e);
                this.f11802j = C13441l.m71974a(obj2);
                this.f11800h = 1;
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
            m mVar = new m(interfaceC2014e, this.f11803k);
            mVar.f11801i = interfaceC2028e;
            mVar.f11802j = str;
            return mVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x4$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$startImageToVideoConversion$1", m71961f = "MultiImageViewModel.kt", m71962l = {237}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11804h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<Uri> f11806j;

        /* JADX INFO: renamed from: cn.x4$n$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$startImageToVideoConversion$1$1", m71961f = "MultiImageViewModel.kt", m71962l = {256}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11807h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11808i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Exception f11809j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2503x4 c2503x4, Exception exc, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11808i = c2503x4;
                this.f11809j = exc;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11808i, this.f11809j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11807h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f11808i.f11692K;
                    int i11 = R.string.badge_error_image_to_video_start_failed;
                    String message = this.f11809j.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    String string = StringUtils.getString(i11, message);
                    string.getClass();
                    e.f fVar = new e.f(string);
                    this.f11807h = 1;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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
        /* JADX WARN: Multi-variable type inference failed */
        public n(List<? extends Uri> list, InterfaceC2014e<? super n> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11806j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new n(this.f11806j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11804h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C2503x4.this.f11706w.setValue(c.CONVERTING);
                    C2503x4.this.f11708y.setValue(C13431b.m71958e(0));
                    C2503x4.this.f11688G.setValue(C13431b.m71954a(true));
                    InterfaceC2057v interfaceC2057v = C2503x4.this.f11692K;
                    e.b bVar = e.b.f11726a;
                    this.f11804h = 1;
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
                Context contextM10610u0 = C2503x4.this.m10610u0();
                C20232n c20232nM10609t0 = C2503x4.this.m10609t0(contextM10610u0);
                String str = (String) c20232nM10609t0.m95606a();
                String str2 = (String) c20232nM10609t0.m95607b();
                File fileM10620J0 = C2503x4.this.m10620J0(contextM10610u0, this.f11806j);
                C2503x4.this.m10614D0("开始多图片转视频转换:");
                C2503x4.this.m10614D0("临时目录: " + fileM10620J0.getAbsolutePath());
                C2503x4.this.m10614D0("MP4输出: " + str);
                C2503x4.this.m10614D0("AVI输出: " + str2);
                C2503x4 c2503x4 = C2503x4.this;
                String absolutePath = fileM10620J0.getAbsolutePath();
                absolutePath.getClass();
                c2503x4.m10629r0(absolutePath, str, str2, this.f11806j.size());
            } catch (Exception e10) {
                C2503x4.this.m10615E0(e10, "图片转视频启动失败");
                C2503x4.this.f11706w.setValue(c.FAILED);
                C2503x4.this.f11688G.setValue(C13431b.m71954a(false));
                C2503x4 c2503x5 = C2503x4.this;
                c2503x5.m8339P(new a(c2503x5, e10, null));
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x4$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$startSync$1", m71961f = "MultiImageViewModel.kt", m71962l = {203}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11810h;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new o(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11810h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2503x4.this.f11692K;
                String string = StringUtils.getString(R.string.badge_error_min_two_images);
                string.getClass();
                e.f fVar = new e.f(string);
                this.f11810h = 1;
                if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.x4$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$startSync$2", m71961f = "MultiImageViewModel.kt", m71962l = {209}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11812h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<Uri> f11814j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(List<? extends Uri> list, InterfaceC2014e<? super p> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11814j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2503x4.this.new p(this.f11814j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11812h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2503x4.this.f11692K;
                String string = StringUtils.getString(R.string.badge_error_insufficient_images_with_count, C13431b.m71958e(this.f11814j.size()));
                string.getClass();
                e.f fVar = new e.f(string);
                this.f11812h = 1;
                if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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
            return ((p) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x4$q */
    public static final class q implements UpdateListener {

        /* JADX INFO: renamed from: cn.x4$q$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$updateListener$1$onResponseUpdateProgress$1", m71961f = "MultiImageViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11816h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ float f11817i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2503x4 f11818j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f10, C2503x4 c2503x4, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11817i = f10;
                this.f11818j = c2503x4;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11817i, this.f11818j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11816h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f11818j.f11690I.setValue(C13431b.m71958e((int) (this.f11817i * 100)));
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$q$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$updateListener$1$onUpdateCompleted$1", m71961f = "MultiImageViewModel.kt", m71962l = {752, 753}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11819h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11820i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2503x4 c2503x4, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11820i = c2503x4;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f11820i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
            
                if (r5.emit(r1, r4) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11819h;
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
                this.f11820i.f11686E.setValue(d.SUCCESS);
                this.f11820i.f11688G.setValue(C13431b.m71954a(false));
                this.f11820i.f11690I.setValue(C13431b.m71958e(100));
                InterfaceC2057v interfaceC2057v = this.f11820i.f11692K;
                e.d dVar = e.d.f11728a;
                this.f11819h = 1;
                if (interfaceC2057v.emit(dVar, this) != objM10689f) {
                }
                return objM10689f;
                InterfaceC2057v interfaceC2057v2 = this.f11820i.f11692K;
                String string = StringUtils.getString(R.string.badge_push_success);
                string.getClass();
                e.g gVar = new e.g(string);
                this.f11819h = 2;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: cn.x4$q$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageViewModel$updateListener$1$onUpdateError$1", m71961f = "MultiImageViewModel.kt", m71962l = {763}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11821h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2503x4 f11822i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2503x4 c2503x4, InterfaceC2014e<? super c> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f11822i = c2503x4;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f11822i, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11821h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f11822i.f11686E.setValue(d.FAILED);
                    this.f11822i.f11688G.setValue(C13431b.m71954a(false));
                    InterfaceC2057v interfaceC2057v = this.f11822i.f11692K;
                    String string = StringUtils.getString(R.string.badge_push_failed);
                    string.getClass();
                    e.f fVar = new e.f(string);
                    this.f11821h = 1;
                    if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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

        public q() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new a(f10, c2503x4, null));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new b(c2503x4, null));
            C17778z.f91519a.m86991c("badge_multi_image");
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C2503x4 c2503x4 = C2503x4.this;
            c2503x4.m8339P(new c(c2503x4, null));
            C17778z.f91519a.m86991c("badge_multi_image");
        }
    }

    public C2503x4() {
        ArrayList arrayList = new ArrayList(15);
        for (int i10 = 0; i10 < 15; i10++) {
            arrayList.add(null);
        }
        InterfaceC2058w<List<Uri>> interfaceC2058wM8759a = C2045m0.m8759a(arrayList);
        this.f11702s = interfaceC2058wM8759a;
        this.f11703t = C2030f.m8696b(interfaceC2058wM8759a);
        Boolean bool = Boolean.FALSE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(bool);
        this.f11704u = interfaceC2058wM8759a2;
        this.f11705v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<c> interfaceC2058wM8759a3 = C2045m0.m8759a(c.IDLE);
        this.f11706w = interfaceC2058wM8759a3;
        this.f11707x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        this.f11708y = interfaceC2058wM8759a4;
        this.f11709z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<String> interfaceC2058wM8759a5 = C2045m0.m8759a(null);
        this.f11682A = interfaceC2058wM8759a5;
        this.f11683B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<String> interfaceC2058wM8759a6 = C2045m0.m8759a(null);
        this.f11684C = interfaceC2058wM8759a6;
        this.f11685D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<d> interfaceC2058wM8759a7 = C2045m0.m8759a(d.IDLE);
        this.f11686E = interfaceC2058wM8759a7;
        this.f11687F = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a8 = C2045m0.m8759a(bool);
        this.f11688G = interfaceC2058wM8759a8;
        this.f11689H = C2030f.m8696b(interfaceC2058wM8759a8);
        InterfaceC2058w<Integer> interfaceC2058wM8759a9 = C2045m0.m8759a(0);
        this.f11690I = interfaceC2058wM8759a9;
        this.f11691J = C2030f.m8696b(interfaceC2058wM8759a9);
        InterfaceC2057v<e> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f11692K = interfaceC2057vM8675a;
        this.f11693L = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2058w<Float> interfaceC2058wM8759a10 = C2045m0.m8759a(Float.valueOf(3.0f));
        this.f11696O = interfaceC2058wM8759a10;
        this.f11697P = C2030f.m8696b(interfaceC2058wM8759a10);
        this.f11698Q = new C17774x();
        InterfaceC2026d interfaceC2026dM8694H = C2030f.m8694H(C17762r.f90892k1.m86958a().m86799K1(), new l(null, this));
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<String> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2026dM8694H, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), "");
        this.f11699R = interfaceC2041k0M8692F;
        this.f11700S = C2030f.m8692F(C2030f.m8694H(interfaceC2041k0M8692F, new m(null, this)), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), C20803r.m97725l());
        m8339P(new a(null));
        this.f11701T = new q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public final void m10608p0(String str) {
        try {
            C15110n.m78132w(new File(str));
            m10614D0("临时目录清理成功: " + str);
        } catch (Exception e10) {
            m10618H0(e10, "清理临时目录失败: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public final C20232n<String, String> m10609t0(Context context) {
        File file = new File(context.getExternalFilesDir(null), "converted_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        return new C20232n<>(new File(file, "slideshow_" + jCurrentTimeMillis + "_preview.mp4").getAbsolutePath(), new File(file, "slideshow_" + jCurrentTimeMillis + "_push.avi").getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final Context m10610u0() {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            objInvoke.getClass();
            return (Context) objInvoke;
        } catch (Exception e10) {
            C3119f0.m13693a(StringUtils.getString(R.string.error_application_context_unavailable), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2041k0<Integer> m10611A0() {
        return this.f11691J;
    }

    /* JADX INFO: renamed from: B0 */
    public final InterfaceC2041k0<List<Uri>> m10612B0() {
        return this.f11703t;
    }

    /* JADX INFO: renamed from: C0 */
    public final InterfaceC2041k0<Boolean> m10613C0() {
        return this.f11689H;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m10614D0(String str) {
        C15836a.f84054a.m80962q(m8338O()).mo80953a(str, new Object[0]);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m10615E0(Exception exc, String str) {
        C15836a.f84054a.m80962q(m8338O()).mo80955c(exc, str, new Object[0]);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m10616F0(String str) {
        C15836a.f84054a.m80962q(m8338O()).mo80954b(str, new Object[0]);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m10617G0(String str) {
        C15836a.f84054a.m80962q(m8338O()).mo80956h(str, new Object[0]);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m10618H0(Exception exc, String str) {
        C15836a.f84054a.m80962q(m8338O()).mo80960o(exc, str, new Object[0]);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m10619I0(Context context, Uri uri, File file, int i10, int i11) throws IllegalAccessException, IOException, InvocationTargetException {
        Object objM95611b;
        int iM75640m;
        try {
            C20233o.a aVar = C20233o.f100018b;
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    iM75640m = new C14461a(inputStreamOpenInputStream).m75640m("Orientation", 1);
                    C15099c.m78093a(inputStreamOpenInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(inputStreamOpenInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                iM75640m = 1;
            }
            objM95611b = C20233o.m95611b(Integer.valueOf(iM75640m));
        } catch (Throwable th4) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th4));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = 1;
        }
        int iIntValue = ((Number) objM95611b).intValue();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream2 != null) {
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                C15099c.m78093a(inputStreamOpenInputStream2, null);
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    C15099c.m78093a(inputStreamOpenInputStream2, th5);
                    throw th6;
                }
            }
        }
        C20232n c20232nM95628a = C20238t.m95628a(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        int iM10627o0 = m10627o0(((Number) c20232nM95628a.m95606a()).intValue(), ((Number) c20232nM95628a.m95607b()).intValue(), i10, i11);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = iM10627o0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        options2.inPreferredConfig = config;
        InputStream inputStreamOpenInputStream3 = context.getContentResolver().openInputStream(uri);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream3, null, options2);
            if (bitmapDecodeStream == null) {
                String string = StringUtils.getString(R.string.badge_error_image_decode_failed, uri.toString());
                string.getClass();
                throw new IllegalArgumentException(string.toString());
            }
            C15099c.m78093a(inputStreamOpenInputStream3, null);
            Bitmap bitmapM10621K0 = m10621K0(bitmapDecodeStream, iIntValue);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, config);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f10 = i10;
            float f11 = i11;
            float fMax = Math.max(f10 / bitmapM10621K0.getWidth(), f11 / bitmapM10621K0.getHeight());
            float width = (f10 - (bitmapM10621K0.getWidth() * fMax)) / 2.0f;
            float height = (f11 - (bitmapM10621K0.getHeight() * fMax)) / 2.0f;
            Matrix matrix = new Matrix();
            matrix.postScale(fMax, fMax);
            matrix.postTranslate(width, height);
            canvas.drawBitmap(bitmapM10621K0, matrix, null);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, C2490w.f11666a.m10578c(), fileOutputStream);
                C15099c.m78093a(fileOutputStream, null);
                if (bitmapM10621K0 != bitmapDecodeStream) {
                    bitmapM10621K0.recycle();
                }
                bitmapDecodeStream.recycle();
                bitmapCreateBitmap.recycle();
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    C15099c.m78093a(fileOutputStream, th7);
                    throw th8;
                }
            }
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                C15099c.m78093a(inputStreamOpenInputStream3, th9);
                throw th10;
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final File m10620J0(Context context, List<? extends Uri> list) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = new File(context.getCacheDir(), "temp_slideshow_" + System.currentTimeMillis());
        if (!file.exists()) {
            file.mkdirs();
        }
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        int pictureWidth = value != null ? value.getPictureWidth() : 368;
        if (pictureWidth <= 0) {
            pictureWidth = 368;
        }
        int i10 = pictureWidth * 2;
        int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
        int i11 = (pictureHeigh > 0 ? pictureHeigh : 368) * 2;
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C20803r.m97734u();
            }
            Uri uri = (Uri) obj;
            C15518n0 c15518n0 = C15518n0.f83341a;
            File file2 = new File(file, String.format(Locale.US, "frame_%05d.jpg", Arrays.copyOf(new Object[]{Integer.valueOf(i13)}, 1)));
            Context context2 = context;
            try {
                m10619I0(context2, uri, file2, i10, i11);
                m10614D0("生成标准化JPEG: " + file2.getAbsolutePath());
            } catch (Exception e10) {
                m10615E0(e10, "标准化图片失败: uri=" + uri);
                InputStream inputStreamOpenInputStream = context2.getContentResolver().openInputStream(uri);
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
                } else {
                    continue;
                }
            }
            context = context2;
            i12 = i13;
        }
        return file;
    }

    /* JADX INFO: renamed from: K0 */
    public final Bitmap m10621K0(Bitmap bitmap, int i10) {
        float f10;
        if (i10 != 3) {
            f10 = 90.0f;
            if (i10 != 5 && i10 != 6) {
                f10 = 270.0f;
                if (i10 != 7 && i10 != 8) {
                    f10 = 0.0f;
                }
            }
        } else {
            f10 = 180.0f;
        }
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(f10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m10622L0(String str, String str2) {
        m8339P(new j(str, str2, this, null));
    }

    /* JADX INFO: renamed from: M0 */
    public final void m10623M0(int i10, Uri uri) {
        uri.getClass();
        List<Uri> listM97517F0 = C20771a0.m97517F0(this.f11702s.getValue());
        while (listM97517F0.size() <= i10) {
            listM97517F0.add(null);
        }
        listM97517F0.set(i10, uri);
        this.f11702s.setValue(listM97517F0);
        InterfaceC2058w<Boolean> interfaceC2058w = this.f11704u;
        List<Uri> list = listM97517F0;
        boolean z10 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Uri) it.next()) != null) {
                    z10 = true;
                    break;
                }
            }
        }
        interfaceC2058w.setValue(Boolean.valueOf(z10));
        m8339P(new k(null));
        m10614D0("设置选中图片[" + i10 + "]: " + uri);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m10624N0(float f10) {
        this.f11696O.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: O0 */
    public final void m10625O0(List<? extends Uri> list) {
        m8339P(new n(list, null));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m10626P0() {
        List<? extends Uri> listM97529U = C20771a0.m97529U(this.f11702s.getValue());
        if (listM97529U.isEmpty()) {
            m8339P(new o(null));
            return;
        }
        if (listM97529U.size() < 2) {
            m8339P(new p(listM97529U, null));
            return;
        }
        m10614D0("开始转换" + listM97529U.size() + "张图片为幻灯片");
        m10625O0(listM97529U);
    }

    public final InterfaceC2041k0<List<C16505e>> getHistoryList() {
        return this.f11700S;
    }

    public final InterfaceC2021a0<e> getUiEvents() {
        return this.f11693L;
    }

    /* JADX INFO: renamed from: o0 */
    public final int m10627o0(int i10, int i11, int i12, int i13) {
        int i14;
        if (i11 > i13 || i10 > i12) {
            int i15 = i11 / 2;
            int i16 = i10 / 2;
            i14 = 1;
            while (i15 / i14 >= i13 && i16 / i14 >= i12) {
                i14 *= 2;
            }
        } else {
            i14 = 1;
        }
        return C18912h.m91892d(i14, 1);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m10628q0() {
        InterfaceC2058w<List<Uri>> interfaceC2058w = this.f11702s;
        ArrayList arrayList = new ArrayList(15);
        for (int i10 = 0; i10 < 15; i10++) {
            arrayList.add(null);
        }
        interfaceC2058w.setValue(arrayList);
        this.f11704u.setValue(Boolean.FALSE);
        m10614D0("清空所有选中的图片");
    }

    /* JADX INFO: renamed from: r0 */
    public final void m10629r0(String str, String str2, String str3, int i10) {
        try {
            float fFloatValue = this.f11697P.getValue().floatValue();
            float f10 = i10 * fFloatValue;
            C15518n0 c15518n0 = C15518n0.f83341a;
            String str4 = String.format(Locale.US, "%.6f", Arrays.copyOf(new Object[]{Double.valueOf(1.0d / ((double) fFloatValue))}, 1));
            long j10 = (long) (1000 * f10);
            m10614D0("双格式转换策略:");
            m10614D0("- " + i10 + "张图片，每张显示" + fFloatValue + "秒");
            StringBuilder sb2 = new StringBuilder("- MP4策略：输入");
            sb2.append(str4);
            sb2.append("fps → 输出24fps（流畅播放）");
            m10614D0(sb2.toString());
            m10614D0("- AVI策略：保持" + str4 + "fps（设备推送优化）");
            m10614D0("- 总时长: " + f10 + "秒");
            BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
            int pictureWidth = value != null ? value.getPictureWidth() : 368;
            if (pictureWidth <= 0) {
                pictureWidth = 368;
            }
            int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
            int i11 = pictureHeigh > 0 ? pictureHeigh : 368;
            C18166c c18166c = new C18166c();
            c18166c.m88481b("-framerate", str4).m88481b("-i", str + "/frame_%05d.jpg").m88481b("-vf", "scale=" + (pictureWidth * 2) + SystemInfoUtil.COLON + (i11 * 2) + ":force_original_aspect_ratio=disable,setsar=1").m88481b("-c:v", "mpeg4").m88481b("-r", "24").m88481b("-q:v", SpeechSynthesizer.REQUEST_HTTP_DNS_ON).m88481b("-pix_fmt", "yuv420p").m88481b("-t", String.valueOf(f10)).m88481b("-movflags", "+faststart").m88481b("-y").m88481b(str2);
            String[] strArrM88482c = c18166c.m88482c();
            String strM97686b0 = C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null);
            StringBuilder sb3 = new StringBuilder("MP4转换命令: ");
            sb3.append(strM97686b0);
            m10614D0(sb3.toString());
            if (1 <= i10) {
                int i12 = 1;
                while (true) {
                    C15518n0 c15518n1 = C15518n0.f83341a;
                    File file = new File(str, String.format(Locale.US, "frame_%05d.jpg", Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1)));
                    if (!file.exists()) {
                        throw new Exception(StringUtils.getString(R.string.badge_error_temp_file_missing, Integer.valueOf(i12)));
                    }
                    m10614D0("验证临时文件: frame_" + i12 + ".jpg (" + file.length() + "字节)");
                    if (i12 != i10) {
                        i12++;
                    }
                }
            }
            this.f11695N = C18170g.f93269a.m88487d(c18166c, new f(str2, str, str3, i10, j10, strArrM88482c));
        } catch (Exception e10) {
            m10615E0(e10, "启动双格式幻灯片转换失败");
            this.f11706w.setValue(c.FAILED);
            this.f11688G.setValue(Boolean.FALSE);
            m8339P(new g(e10, null));
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m10630s0(String str, String str2, int i10) {
        try {
            float fFloatValue = this.f11697P.getValue().floatValue();
            float f10 = i10 * fFloatValue;
            C15518n0 c15518n0 = C15518n0.f83341a;
            String str3 = String.format(Locale.US, "%.6f", Arrays.copyOf(new Object[]{Double.valueOf(1.0d / ((double) fFloatValue))}, 1));
            long j10 = (long) (1000 * f10);
            m10614D0("开始第二阶段：生成AVI推送文件（保持原有优化策略）");
            m10614D0("- " + i10 + "张图片 → " + i10 + "帧视频");
            StringBuilder sb2 = new StringBuilder("- AVI帧率: ");
            sb2.append(str3);
            sb2.append(" fps（超低帧率优化）");
            m10614D0(sb2.toString());
            m10614D0("- AVI总时长: " + f10 + "秒");
            BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
            int pictureWidth = value != null ? value.getPictureWidth() : 368;
            if (pictureWidth <= 0) {
                pictureWidth = 368;
            }
            int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
            int i11 = pictureHeigh > 0 ? pictureHeigh : 368;
            C18166c c18166c = new C18166c();
            c18166c.m88481b("-r", str3).m88481b("-i", str + "/frame_%05d.jpg").m88481b("-vf", "scale=" + pictureWidth + SystemInfoUtil.COLON + i11 + ":force_original_aspect_ratio=disable:flags=lanczos,setsar=1").m88481b("-c:v", "mjpeg").m88481b("-q:v", "5").m88481b("-t", String.valueOf(f10)).m88481b("-an").m88481b("-f", "avi").m88481b("-y").m88481b(str2);
            String[] strArrM88482c = c18166c.m88482c();
            String strM97686b0 = C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null);
            StringBuilder sb3 = new StringBuilder("AVI转换命令: ");
            sb3.append(strM97686b0);
            m10614D0(sb3.toString());
            this.f11695N = C18170g.f93269a.m88487d(c18166c, new h(str2, str, j10, strArrM88482c));
        } catch (Exception e10) {
            m10615E0(e10, "启动AVI转换失败");
            this.f11706w.setValue(c.FAILED);
            this.f11688G.setValue(Boolean.FALSE);
            m8339P(new i(e10, null));
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC2041k0<Integer> m10631v0() {
        return this.f11709z;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<c> m10632w0() {
        return this.f11707x;
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<String> m10633x0() {
        return this.f11685D;
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC2041k0<String> m10634y0() {
        return this.f11683B;
    }

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC2041k0<Boolean> m10635z0() {
        return this.f11705v;
    }

    /* JADX INFO: renamed from: cn.x4$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: cn.x4$e */
    public static abstract class e {

        /* JADX INFO: renamed from: cn.x4$e$a */
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            public static final a f11725a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x4$e$b */
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            public static final b f11726a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x4$e$c */
        public static final class c extends e {

            /* JADX INFO: renamed from: a */
            public static final c f11727a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x4$e$d */
        public static final class d extends e {

            /* JADX INFO: renamed from: a */
            public static final d f11728a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x4$e$e, reason: collision with other inner class name */
        public static final class C21493e extends e {

            /* JADX INFO: renamed from: a */
            public static final C21493e f11729a = new C21493e();

            public C21493e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x4$e$f */
        public static final class f extends e {

            /* JADX INFO: renamed from: a */
            public final String f11730a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(null);
                str.getClass();
                this.f11730a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10640a() {
                return this.f11730a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && C15526s.m79938b(this.f11730a, ((f) obj).f11730a);
            }

            public int hashCode() {
                return this.f11730a.hashCode();
            }

            public String toString() {
                return "ShowError(error=" + this.f11730a + ")";
            }
        }

        /* JADX INFO: renamed from: cn.x4$e$g */
        public static final class g extends e {

            /* JADX INFO: renamed from: a */
            public final String f11731a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(String str) {
                super(null);
                str.getClass();
                this.f11731a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m10641a() {
                return this.f11731a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && C15526s.m79938b(this.f11731a, ((g) obj).f11731a);
            }

            public int hashCode() {
                return this.f11731a.hashCode();
            }

            public String toString() {
                return "ShowToast(message=" + this.f11731a + ")";
            }
        }

        public /* synthetic */ e(C15509j c15509j) {
            this();
        }

        public e() {
        }
    }
}

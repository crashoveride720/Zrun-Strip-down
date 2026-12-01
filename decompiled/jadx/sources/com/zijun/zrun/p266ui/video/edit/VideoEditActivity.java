package com.zijun.zrun.p266ui.video.edit;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0759b3;
import androidx.core.view.C0808n1;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1727g4;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.video.edit.VideoEditActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import jo.C15098b;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p500nn.C16555j;
import p508o6.C16666h;
import p526on.C16996a;
import p526on.EnumC16997b;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p736xk.C20204c;
import p736xk.C20205d;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoEditActivity extends AbstractActivityC12349a<AbstractC1727g4> {

    /* JADX INFO: renamed from: i */
    public static final C12856a f72600i = new C12856a(null);

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72601h = new C1066y0(C15512k0.m79893b(C16555j.class), new C12861f(this), new C12860e(this), new C12862g(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$b */
    public static final /* synthetic */ class C12857b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72602a;

        static {
            int[] iArr = new int[EnumC16997b.values().length];
            try {
                iArr[EnumC16997b.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC16997b.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC16997b.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC16997b.PROCESSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC16997b.SUCCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC16997b.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f72602a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$c */
    public static final class RunnableC12858c implements Runnable {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20204c f72604b;

        public RunnableC12858c(C20204c c20204c) {
            this.f72604b = c20204c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoEditActivity.this.getMBind().f7953M.isPlaying()) {
                long currentPosition = VideoEditActivity.this.getMBind().f7953M.getCurrentPosition();
                VideoEditActivity.this.m69548b0().m83159u0(currentPosition);
                long jM95539c = this.f72604b.m95539c();
                VideoEditActivity videoEditActivity = VideoEditActivity.this;
                if (currentPosition < jM95539c) {
                    videoEditActivity.getMBind().f7953M.postDelayed(this, 100L);
                    return;
                }
                videoEditActivity.getMBind().f7953M.pause();
                VideoEditActivity.this.getMBind().f7953M.seekTo((int) this.f72604b.m95541e());
                VideoEditActivity.this.m69548b0().m83155q0(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1", m71961f = "VideoEditActivity.kt", m71962l = {147}, m71963m = "invokeSuspend")
    public static final class C12859d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72605h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1", m71961f = "VideoEditActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72607h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f72608i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ VideoEditActivity f72609j;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$1", m71961f = "VideoEditActivity.kt", m71962l = {BNExpandConstraintLayout.MIN_DISTANCE}, m71963m = "invokeSuspend")
            public static final class C21686a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72610h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72611i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$a$a, reason: collision with other inner class name */
                public static final class C21687a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72612a;

                    public C21687a(VideoEditActivity videoEditActivity) {
                        this.f72612a = videoEditActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(EnumC16997b enumC16997b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f72612a.m69549c0(enumC16997b);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21686a(VideoEditActivity videoEditActivity, InterfaceC2014e<? super C21686a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72611i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21686a(this.f72611i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21686a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72610h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<EnumC16997b> interfaceC2041k0M83145g0 = this.f72611i.m69548b0().m83145g0();
                        C21687a c21687a = new C21687a(this.f72611i);
                        this.f72610h = 1;
                        if (interfaceC2041k0M83145g0.mo1397a(c21687a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$2", m71961f = "VideoEditActivity.kt", m71962l = {157}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72613h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72614i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$b$a, reason: collision with other inner class name */
                public static final class C21688a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72615a;

                    public C21688a(VideoEditActivity videoEditActivity) {
                        this.f72615a = videoEditActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public static void m69554a(VideoEditActivity videoEditActivity) {
                        if (videoEditActivity.isFinishing() || videoEditActivity.isDestroyed()) {
                            return;
                        }
                        int width = videoEditActivity.getMBind().f7951K.getWidth();
                        int height = videoEditActivity.getMBind().f7951K.getHeight();
                        if (width <= 0 || height <= 0) {
                            return;
                        }
                        videoEditActivity.m69548b0().m83158t0(width, height);
                        videoEditActivity.m69548b0().m83151m0(width, height);
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C20205d c20205d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (c20205d != null) {
                            try {
                                final VideoEditActivity videoEditActivity = this.f72615a;
                                videoEditActivity.getMBind().f7951K.post(new Runnable() { // from class: nn.i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        VideoEditActivity.C12859d.a.b.C21688a.m69554a(videoEditActivity);
                                    }
                                });
                                videoEditActivity.getMBind().f7952L.setTotalDuration(c20205d.m95544a());
                                videoEditActivity.getMBind().f7952L.setVideoPath(c20205d.m95545b());
                                long jM83147i0 = videoEditActivity.m69548b0().m83147i0();
                                if (jM83147i0 > 0) {
                                    videoEditActivity.getMBind().f7952L.setTargetDuration(jM83147i0);
                                }
                                videoEditActivity.getMBind().f7946F.setText(videoEditActivity.m69547Z(c20205d.m95544a()));
                            } catch (Exception e10) {
                                C15836a.f84054a.m80962q(this.f72615a.getTAG()).mo80955c(e10, "更新视频信息失败", new Object[0]);
                            }
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(VideoEditActivity videoEditActivity, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72614i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f72614i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72613h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C20205d> interfaceC2041k0M83150l0 = this.f72614i.m69548b0().m83150l0();
                        C21688a c21688a = new C21688a(this.f72614i);
                        this.f72613h = 1;
                        if (interfaceC2041k0M83150l0.mo1397a(c21688a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$3", m71961f = "VideoEditActivity.kt", m71962l = {192}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72616h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72617i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$c$a, reason: collision with other inner class name */
                public static final class C21689a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72618a;

                    public C21689a(VideoEditActivity videoEditActivity) {
                        this.f72618a = videoEditActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C16996a c16996a, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (c16996a != null) {
                            try {
                                VideoEditActivity videoEditActivity = this.f72618a;
                                videoEditActivity.getMBind().f7945E.m69562a(c16996a.m84458a(), c16996a.m84459b(), c16996a.m84461d());
                                videoEditActivity.getMBind().f7948H.m69577o(c16996a.m84458a(), c16996a.m84459b(), c16996a.m84461d());
                                C20205d value = videoEditActivity.m69548b0().m83150l0().getValue();
                                if (value != null) {
                                    videoEditActivity.getMBind().f7948H.m69578p(value.m95547d(), value.m95546c());
                                }
                            } catch (Exception e10) {
                                C15836a.f84054a.m80962q(this.f72618a.getTAG()).mo80955c(e10, "更新圆形参数失败", new Object[0]);
                            }
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(VideoEditActivity videoEditActivity, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72617i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f72617i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72616h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C16996a> interfaceC2041k0M83143e0 = this.f72617i.m69548b0().m83143e0();
                        C21689a c21689a = new C21689a(this.f72617i);
                        this.f72616h = 1;
                        if (interfaceC2041k0M83143e0.mo1397a(c21689a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$4", m71961f = "VideoEditActivity.kt", m71962l = {223}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72619h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72620i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$d$a, reason: collision with other inner class name */
                public static final class C21690a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72621a;

                    public C21690a(VideoEditActivity videoEditActivity) {
                        this.f72621a = videoEditActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C20204c c20204c, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (c20204c != null) {
                            this.f72621a.m69546j0(c20204c.m95541e(), c20204c.m95539c());
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(VideoEditActivity videoEditActivity, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72620i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f72620i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72619h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C20204c> interfaceC2041k0M83148j0 = this.f72620i.m69548b0().m83148j0();
                        C21690a c21690a = new C21690a(this.f72620i);
                        this.f72619h = 1;
                        if (interfaceC2041k0M83148j0.mo1397a(c21690a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$e */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$5", m71961f = "VideoEditActivity.kt", m71962l = {232}, m71963m = "invokeSuspend")
            public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72622h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72623i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$e$a, reason: collision with other inner class name */
                public static final class C21691a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72624a;

                    public C21691a(VideoEditActivity videoEditActivity) {
                        this.f72624a = videoEditActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m69558a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f72624a.m69545i0(z10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m69558a(((Boolean) obj).booleanValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(VideoEditActivity videoEditActivity, InterfaceC2014e<? super e> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72623i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new e(this.f72623i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72622h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Boolean> interfaceC2041k0M83153o0 = this.f72623i.m69548b0().m83153o0();
                        C21691a c21691a = new C21691a(this.f72623i);
                        this.f72622h = 1;
                        if (interfaceC2041k0M83153o0.mo1397a(c21691a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$f */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$6", m71961f = "VideoEditActivity.kt", m71962l = {239}, m71963m = "invokeSuspend")
            public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72625h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72626i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$f$a, reason: collision with other inner class name */
                public static final class C21692a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72627a;

                    public C21692a(VideoEditActivity videoEditActivity) {
                        this.f72627a = videoEditActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        Toast.makeText(this.f72627a, str, 1).show();
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(VideoEditActivity videoEditActivity, InterfaceC2014e<? super f> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72626i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new f(this.f72626i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72625h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M83144f0 = this.f72626i.m69548b0().m83144f0();
                        C21692a c21692a = new C21692a(this.f72626i);
                        this.f72625h = 1;
                        if (interfaceC2021a0M83144f0.mo1397a(c21692a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$g */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$7", m71961f = "VideoEditActivity.kt", m71962l = {246}, m71963m = "invokeSuspend")
            public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72628h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72629i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$g$a, reason: collision with other inner class name */
                public static final class C21693a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72630a;

                    public C21693a(VideoEditActivity videoEditActivity) {
                        this.f72630a = videoEditActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        Intent intent = new Intent();
                        intent.putExtra("output_video_path", str);
                        this.f72630a.setResult(-1, intent);
                        VideoEditActivity videoEditActivity = this.f72630a;
                        Toast.makeText(videoEditActivity, videoEditActivity.getString(R.string.video_edit_success_crop_complete), 0).show();
                        this.f72630a.finish();
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(VideoEditActivity videoEditActivity, InterfaceC2014e<? super g> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72629i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new g(this.f72629i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72628h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M83146h0 = this.f72629i.m69548b0().m83146h0();
                        C21693a c21693a = new C21693a(this.f72629i);
                        this.f72628h = 1;
                        if (interfaceC2021a0M83146h0.mo1397a(c21693a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$h */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.VideoEditActivity$observeViewModel$1$1$8", m71961f = "VideoEditActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_POPUP_LAYER}, m71963m = "invokeSuspend")
            public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72631h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoEditActivity f72632i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$d$a$h$a, reason: collision with other inner class name */
                public static final class C21694a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoEditActivity f72633a;

                    public C21694a(VideoEditActivity videoEditActivity) {
                        this.f72633a = videoEditActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        Toast.makeText(this.f72633a, str, 0).show();
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(VideoEditActivity videoEditActivity, InterfaceC2014e<? super h> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72632i = videoEditActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new h(this.f72632i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72631h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M83149k0 = this.f72632i.m69548b0().m83149k0();
                        C21694a c21694a = new C21694a(this.f72632i);
                        this.f72631h = 1;
                        if (interfaceC2021a0M83149k0.mo1397a(c21694a, this) == objM10689f) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VideoEditActivity videoEditActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72609j = videoEditActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f72609j, interfaceC2014e);
                aVar.f72608i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f72608i;
                C2524c.m10689f();
                if (this.f72607h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21686a(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new e(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new f(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new g(this.f72609j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new h(this.f72609j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public C12859d(InterfaceC2014e<? super C12859d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoEditActivity.this.new C12859d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12859d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72605h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                VideoEditActivity videoEditActivity = VideoEditActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(videoEditActivity, null);
                this.f72605h = 1;
                if (C1030g0.m5278b(videoEditActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$e */
    public static final class C12860e extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72634f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12860e(ActivityC12919j activityC12919j) {
            super(0);
            this.f72634f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72634f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$f */
    public static final class C12861f extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72635f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12861f(ActivityC12919j activityC12919j) {
            super(0);
            this.f72635f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72635f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$g */
    public static final class C12862g extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72636f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72637g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12862g(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72636f = interfaceC16556a;
            this.f72637g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72636f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72637g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69528K(VideoEditActivity videoEditActivity, View view) {
        videoEditActivity.m69548b0().m83157s0();
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m69529M(VideoEditActivity videoEditActivity) {
        if (videoEditActivity.getMBind().f7953M.isPlaying()) {
            videoEditActivity.getMBind().f7953M.pause();
            videoEditActivity.m69548b0().m83155q0(false);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static void m69530N(VideoEditActivity videoEditActivity, MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(false);
        videoEditActivity.getMBind().f7953M.seekTo(0);
        C15836a.f84054a.m80962q(videoEditActivity.getTAG()).mo80953a("VideoView准备完成,已显示第一帧", new Object[0]);
    }

    /* JADX INFO: renamed from: O */
    public static void m69531O(VideoEditActivity videoEditActivity, View view) {
        videoEditActivity.finish();
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m69532P(VideoEditActivity videoEditActivity, long j10, long j11) {
        videoEditActivity.m69548b0().m83160v0(j10, j11);
        videoEditActivity.m69546j0(j10, j11);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static void m69533Q(VideoEditActivity videoEditActivity, View view) {
        videoEditActivity.m69552h0();
    }

    /* JADX INFO: renamed from: R */
    public static boolean m69534R(VideoEditActivity videoEditActivity, MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q(videoEditActivity.getTAG()).mo80954b("VideoView播放错误: what=" + i10 + ", extra=" + i11, new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m69535S(VideoEditActivity videoEditActivity, float f10, float f11, float f12) {
        videoEditActivity.m69548b0().m83161w0(f10, f11, f12);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Y */
    private final String m69541Y(Uri uri) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = new File(getCacheDir(), "temp_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "edit_input_" + System.currentTimeMillis() + ".mp4");
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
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
        C15836a.f84054a.m80962q(getTAG()).mo80953a("Content URI已复制到: " + file2.getAbsolutePath(), new Object[0]);
        String absolutePath = file2.getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX INFO: renamed from: a0 */
    private final String m69542a0(long j10) {
        long j11 = j10 / ((long) 1000);
        long j12 = 60;
        long j13 = j11 / j12;
        long j14 = j11 % j12;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j14)}, 2));
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0057 -> B:31:0x0068). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d0 */
    private final void m69543d0() {
        String stringExtra = getIntent().getStringExtra("video_path");
        if (stringExtra == null || stringExtra.length() == 0) {
            Toast.makeText(this, getString(R.string.video_edit_error_load_video), 0).show();
            finish();
            return;
        }
        C15836a.f84054a.m80962q(getTAG()).mo80953a("加载视频: " + stringExtra, new Object[0]);
        try {
            if (C19606c0.m93828U(stringExtra, "content://", false, 2, null)) {
                Uri uri = Uri.parse(stringExtra);
                uri.getClass();
                stringExtra = m69541Y(uri);
            } else if (C19606c0.m93828U(stringExtra, "file://", false, 2, null)) {
                stringExtra = C19614g0.m93892Y0(stringExtra, "file://", null, 2, null);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "视频路径处理失败", new Object[0]);
        }
        try {
            getMBind().f7953M.setVideoURI(C19606c0.m93828U(stringExtra, WatchConstant.FAT_FS_ROOT, false, 2, null) ? Uri.fromFile(new File(stringExtra)) : Uri.parse(stringExtra));
            getMBind().f7953M.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: nn.h
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    VideoEditActivity.m69530N(this.f86241a, mediaPlayer);
                }
            });
        } catch (Exception e11) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e11, "VideoView加载失败", new Object[0]);
        }
        m69548b0().m83154p0(stringExtra);
    }

    /* JADX INFO: renamed from: g0 */
    private final void m69544g0() {
        getMBind().f7942B.setOnClickListener(new View.OnClickListener() { // from class: nn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoEditActivity.m69531O(this.f86234a, view);
            }
        });
        getMBind().f7944D.setOnClickListener(new View.OnClickListener() { // from class: nn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoEditActivity.m69533Q(this.f86235a, view);
            }
        });
        getMBind().f7943C.setOnClickListener(new View.OnClickListener() { // from class: nn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoEditActivity.m69528K(this.f86236a, view);
            }
        });
        getMBind().f7948H.setOnTransformChangedListener(new InterfaceC16572q() { // from class: nn.d
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return VideoEditActivity.m69535S(this.f86237a, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
            }
        });
        getMBind().f7952L.setOnTimeRangeChangedListener(new InterfaceC16571p() { // from class: nn.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return VideoEditActivity.m69532P(this.f86238a, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        });
        getMBind().f7952L.setOnScrollStartListener(new InterfaceC16556a() { // from class: nn.f
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return VideoEditActivity.m69529M(this.f86239a);
            }
        });
        getMBind().f7953M.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: nn.g
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return VideoEditActivity.m69534R(this.f86240a, mediaPlayer, i10, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m69545i0(boolean z10) {
        if (z10) {
            getMBind().f7944D.setImageResource(android.R.drawable.ic_media_pause);
        } else {
            getMBind().f7944D.setImageResource(android.R.drawable.ic_media_play);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final void m69546j0(long j10, long j11) {
        getMBind().f7949I.setText(getString(R.string.video_edit_time_range, m69542a0(j10), m69542a0(j11), m69542a0(j11 - j10)));
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12859d(null), 3, null);
    }

    /* JADX INFO: renamed from: Z */
    public final String m69547Z(long j10) {
        long j11 = 1000;
        long j12 = j10 / j11;
        long j13 = 60;
        long j14 = j12 / j13;
        long j15 = j12 % j13;
        long j16 = (j10 % j11) / ((long) 100);
        if (j14 > 0) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j14), Long.valueOf(j15)}, 2));
        }
        C15518n0 c15518n1 = C15518n0.f83341a;
        return String.format("00:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j15)}, 1));
    }

    /* JADX INFO: renamed from: b0 */
    public final C16555j m69548b0() {
        return (C16555j) this.f72601h.getValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m69549c0(EnumC16997b enumC16997b) {
        switch (C12857b.f72602a[enumC16997b.ordinal()]) {
            case 1:
                getMBind().f7947G.setVisibility(8);
                break;
            case 2:
                getMBind().f7947G.setVisibility(0);
                getMBind().f7943C.setEnabled(false);
                break;
            case 3:
                getMBind().f7947G.setVisibility(8);
                getMBind().f7943C.setEnabled(true);
                break;
            case 4:
                getMBind().f7943C.setEnabled(false);
                WaitDialog.show(getString(R.string.video_edit_processing_title));
                break;
            case 5:
                WaitDialog.dismiss();
                getMBind().f7943C.setEnabled(true);
                break;
            case 6:
                WaitDialog.dismiss();
                getMBind().f7943C.setEnabled(true);
                break;
            default:
                C16666h.m83504a();
                break;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m69550e0() {
        C20204c value = m69548b0().m83148j0().getValue();
        if (value == null) {
            return;
        }
        getMBind().f7953M.postDelayed(new RunnableC12858c(value), 100L);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m69551f0() {
        String string = getString(R.string.video_edit_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7950J.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getWindow().setStatusBarColor(-16777216);
        getWindow().setNavigationBarColor(-16777216);
        C0759b3 c0759b3M4222a = C0808n1.m4222a(getWindow(), getWindow().getDecorView());
        c0759b3M4222a.getClass();
        c0759b3M4222a.m3933c(false);
        c0759b3M4222a.m3932b(false);
        getMBind().f7950J.f8961D.setBackgroundColor(-16777216);
        getMBind().f7950J.f8962E.setTextColor(-1);
        Drawable navigationIcon = getMBind().f7950J.f8961D.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setTint(-1);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_video_edit;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m69552h0() {
        if (getMBind().f7953M.isPlaying()) {
            getMBind().f7953M.pause();
            m69548b0().m83155q0(false);
            return;
        }
        C20204c value = m69548b0().m83148j0().getValue();
        if (value != null) {
            getMBind().f7953M.seekTo((int) value.m95541e());
        }
        getMBind().f7953M.start();
        m69548b0().m83155q0(true);
        m69550e0();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        m69551f0();
        m69548b0().m83152n0(this);
        long longExtra = getIntent().getLongExtra("target_duration", 0L);
        if (longExtra > 0) {
            m69548b0().m83156r0(longExtra);
            C15836a.f84054a.m80962q(getTAG()).mo80953a("目标裁剪时长: " + longExtra + "ms", new Object[0]);
        }
        getMBind().mo8393O(m69548b0());
        getMBind().mo4547H(this);
        m69544g0();
        observeViewModel();
        m69543d0();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getMBind().f7953M.stopPlayback();
        if (m69548b0().m83145g0().getValue() == EnumC16997b.PROCESSING) {
            m69548b0().m83141c0();
        }
        WaitDialog.dismiss();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getMBind().f7953M.pause();
        m69548b0().m83155q0(false);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.VideoEditActivity$a */
    public static final class C12856a {
        public /* synthetic */ C12856a(C15509j c15509j) {
            this();
        }

        public C12856a() {
        }
    }
}

package com.zijun.zrun.p266ui.device.camera;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.icu.text.SimpleDateFormat;
import android.os.Build;
import android.provider.MediaStore;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0667d;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import bm.AbstractC1723g0;
import bo.InterfaceC2014e;
import cm.EnumC2240a0;
import co.C2524c;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.jl_rcsp.task.TaskListener;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.PictureSizeModel;
import com.zijun.zrun.p266ui.device.camera.CameraActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p409j8.C14787i;
import p467lq.C15836a;
import p518og.InterfaceFutureC16850n;
import p585ql.C17732f0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p616s0.C18319g;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p742y.C20318l0;
import p742y.C20332p1;
import p742y.C20345u;
import p742y.C20355x0;
import p765yn.C20799o0;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class CameraActivity extends AbstractActivityC12349a<AbstractC1723g0> {

    /* JADX INFO: renamed from: x */
    public static final C12406a f69955x = new C12406a(null);

    /* JADX INFO: renamed from: h */
    public ImageCapture f69956h;

    /* JADX INFO: renamed from: i */
    public C20318l0 f69957i;

    /* JADX INFO: renamed from: j */
    public C18319g f69958j;

    /* JADX INFO: renamed from: k */
    public ExecutorService f69959k;

    /* JADX INFO: renamed from: n */
    public volatile boolean f69962n;

    /* JADX INFO: renamed from: p */
    public volatile boolean f69964p;

    /* JADX INFO: renamed from: q */
    public volatile boolean f69965q;

    /* JADX INFO: renamed from: r */
    public InterfaceC20820b2 f69966r;

    /* JADX INFO: renamed from: s */
    public long f69967s;

    /* JADX INFO: renamed from: w */
    public PictureSizeModel f69971w;

    /* JADX INFO: renamed from: l */
    public int f69960l = 1;

    /* JADX INFO: renamed from: m */
    public final C17732f0 f69961m = C17732f0.m86447h();

    /* JADX INFO: renamed from: o */
    public String f69963o = "";

    /* JADX INFO: renamed from: t */
    public long f69968t = 100;

    /* JADX INFO: renamed from: u */
    public int f69969u = 80;

    /* JADX INFO: renamed from: v */
    public int f69970v = ScreenUtil.DEFAULT_HEIGHT;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$b */
    public static final class C12407b {

        /* JADX INFO: renamed from: a */
        public final int f69972a;

        /* JADX INFO: renamed from: b */
        public final int f69973b;

        /* JADX INFO: renamed from: c */
        public final int f69974c;

        /* JADX INFO: renamed from: d */
        public final int f69975d;

        public C12407b(int i10, int i11, int i12, int i13) {
            this.f69972a = i10;
            this.f69973b = i11;
            this.f69974c = i12;
            this.f69975d = i13;
        }

        /* JADX INFO: renamed from: a */
        public final int m67363a() {
            return this.f69975d;
        }

        /* JADX INFO: renamed from: b */
        public final int m67364b() {
            return this.f69974c;
        }

        /* JADX INFO: renamed from: c */
        public final int m67365c() {
            return this.f69973b;
        }

        /* JADX INFO: renamed from: d */
        public final int m67366d() {
            return this.f69972a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12407b)) {
                return false;
            }
            C12407b c12407b = (C12407b) obj;
            return this.f69972a == c12407b.f69972a && this.f69973b == c12407b.f69973b && this.f69974c == c12407b.f69974c && this.f69975d == c12407b.f69975d;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.f69972a) * 31) + Integer.hashCode(this.f69973b)) * 31) + Integer.hashCode(this.f69974c)) * 31) + Integer.hashCode(this.f69975d);
        }

        public String toString() {
            return "TargetSize(requestedWidth=" + this.f69972a + ", requestedHeight=" + this.f69973b + ", alignedWidth=" + this.f69974c + ", alignedHeight=" + this.f69975d + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$init$4", m71961f = "CameraActivity.kt", m71962l = {111}, m71963m = "invokeSuspend")
    public static final class C12408c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69976h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$init$4$1", m71961f = "CameraActivity.kt", m71962l = {112}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69978h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CameraActivity f69979i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21594a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ CameraActivity f69980a;

                public C21594a(CameraActivity cameraActivity) {
                    this.f69980a = cameraActivity;
                }

                /* JADX WARN: Code duplicated, block: B:18:0x009f  */
                /* JADX INFO: renamed from: a */
                public final Object m67367a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (i10 == 1) {
                        this.f69980a.m67359t0();
                    } else if (i10 == 2) {
                        this.f69980a.finish();
                    } else if (i10 == 3) {
                        this.f69980a.m67359t0();
                    } else if (i10 == 4) {
                        C15836a.a aVar = C15836a.f84054a;
                        aVar.m80962q(this.f69980a.getTAG()).mo80953a("设备请求传输预览图，当前状态: inProgress=" + this.f69980a.f69962n + ", isNeed=" + this.f69980a.f69964p, new Object[0]);
                        if (this.f69980a.f69962n || !this.f69980a.f69964p) {
                            aVar.m80962q(this.f69980a.getTAG()).mo80953a("忽略请求: inProgress=" + this.f69980a.f69962n + ", isNeed=" + this.f69980a.f69964p, new Object[0]);
                        } else {
                            this.f69980a.f69965q = true;
                            aVar.m80962q(this.f69980a.getTAG()).mo80953a("设置待发送标志 pendingSend=true", new Object[0]);
                        }
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67367a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CameraActivity cameraActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69979i = cameraActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69979i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69978h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<Integer> interfaceC2021a0M86912o2 = C17762r.f90892k1.m86958a().m86912o2();
                    C21594a c21594a = new C21594a(this.f69979i);
                    this.f69978h = 1;
                    if (interfaceC2021a0M86912o2.mo1397a(c21594a, this) == objM10689f) {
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

        public C12408c(InterfaceC2014e<? super C12408c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraActivity.this.new C12408c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12408c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69976h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                CameraActivity cameraActivity = CameraActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(cameraActivity, null);
                this.f69976h = 1;
                if (C1030g0.m5278b(cameraActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$init$5", m71961f = "CameraActivity.kt", m71962l = {133}, m71963m = "invokeSuspend")
    public static final class C12409d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69981h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CameraActivity f69983a;

            public a(CameraActivity cameraActivity) {
                this.f69983a = cameraActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67368a(byte b10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (b10 != -37 && b10 == -36) {
                    this.f69983a.f69964p = true;
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67368a(((Number) obj).byteValue(), interfaceC2014e);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$d$b */
        public static final class b implements InterfaceC2026d<Byte> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f69984a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$d$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f69985a;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$d$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$init$5$invokeSuspend$$inlined$filter$1$2", m71961f = "CameraActivity.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21595a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f69986h;

                    /* JADX INFO: renamed from: i */
                    public int f69987i;

                    /* JADX INFO: renamed from: j */
                    public Object f69988j;

                    /* JADX INFO: renamed from: k */
                    public Object f69989k;

                    /* JADX INFO: renamed from: m */
                    public Object f69991m;

                    /* JADX INFO: renamed from: n */
                    public Object f69992n;

                    /* JADX INFO: renamed from: o */
                    public int f69993o;

                    public C21595a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f69986h = obj;
                        this.f69987i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f69985a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21595a c21595a;
                    if (interfaceC2014e instanceof C21595a) {
                        c21595a = (C21595a) interfaceC2014e;
                        int i10 = c21595a.f69987i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21595a.f69987i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21595a = new C21595a(interfaceC2014e);
                        }
                    } else {
                        c21595a = new C21595a(interfaceC2014e);
                    }
                    Object obj2 = c21595a.f69986h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21595a.f69987i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f69985a;
                        byte bByteValue = ((Number) obj).byteValue();
                        if (bByteValue == -37 || bByteValue == -36) {
                            c21595a.f69988j = C13441l.m71974a(obj);
                            c21595a.f69989k = C13441l.m71974a(c21595a);
                            c21595a.f69991m = C13441l.m71974a(obj);
                            c21595a.f69992n = C13441l.m71974a(interfaceC2028e);
                            c21595a.f69993o = 0;
                            c21595a.f69987i = 1;
                            if (interfaceC2028e.emit(obj, c21595a) == objM10689f) {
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
                this.f69984a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Byte> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f69984a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public C12409d(InterfaceC2014e<? super C12409d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraActivity.this.new C12409d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12409d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69981h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86793I1());
                a aVar = new a(CameraActivity.this);
                this.f69981h = 1;
                if (bVar.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$init$6", m71961f = "CameraActivity.kt", m71962l = {145}, m71963m = "invokeSuspend")
    public static final class C12410e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69994h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$init$6$1", m71961f = "CameraActivity.kt", m71962l = {146}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69996h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CameraActivity f69997i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$e$a$a, reason: collision with other inner class name */
            public static final class C21596a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ CameraActivity f69998a;

                public C21596a(CameraActivity cameraActivity) {
                    this.f69998a = cameraActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67369a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (i10 == C17762r.f90892k1.m86963f()) {
                        this.f69998a.f69965q = false;
                        this.f69998a.f69962n = false;
                        this.f69998a.f69964p = false;
                        C15836a.f84054a.m80962q(this.f69998a.getTAG()).mo80953a("蓝牙断开，重置传输状态", new Object[0]);
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67369a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CameraActivity cameraActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69997i = cameraActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69997i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69996h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                    C21596a c21596a = new C21596a(this.f69997i);
                    this.f69996h = 1;
                    if (interfaceC2041k0M86799K1.mo1397a(c21596a, this) == objM10689f) {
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

        public C12410e(InterfaceC2014e<? super C12410e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraActivity.this.new C12410e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12410e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69994h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                CameraActivity cameraActivity = CameraActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(cameraActivity, null);
                this.f69994h = 1;
                if (C1030g0.m5278b(cameraActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$sendCommand$1", m71961f = "CameraActivity.kt", m71962l = {BDLocation.TypeServerError}, m71963m = "invokeSuspend")
    public static final class C12411f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69999h;

        public C12411f(InterfaceC2014e<? super C12411f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12411f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12411f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69999h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17762r.f90892k1.m86958a().m86872e2();
                this.f69999h = 1;
                if (C20917x0.m98062a(1000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C17762r.a aVar = C17762r.f90892k1;
            aVar.m86958a().m86834U3(true);
            aVar.m86958a().m86838V3(EnumC2240a0.IMAGE_CAPTURE);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$sendPhotoFile$1", m71961f = "CameraActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12412g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70000h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Bitmap f70002j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$g$a */
        public static final class a implements TaskListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CameraActivity f70003a;

            public a(CameraActivity cameraActivity) {
                this.f70003a = cameraActivity;
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onBegin() {
                C15836a.f84054a.m80962q(this.f70003a.getTAG()).mo80953a("开始图片传输！", new Object[0]);
                this.f70003a.m67345e0();
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i10) {
                C15836a.f84054a.m80962q(this.f70003a.getTAG()).mo80953a("传输图片取消！", new Object[0]);
                this.f70003a.m67345e0();
                this.f70003a.m67353m0();
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i10, String str) {
                C15836a.f84054a.m80962q(this.f70003a.getTAG()).mo80954b("传输图片错误：" + i10 + " " + str, new Object[0]);
                this.f70003a.m67345e0();
                this.f70003a.m67353m0();
                C17762r.f90892k1.m86958a().m86838V3(EnumC2240a0.IMAGE_CAPTURE);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() {
                C15836a.f84054a.m80962q(this.f70003a.getTAG()).mo80953a("传输图片完成！", new Object[0]);
                this.f70003a.m67345e0();
                this.f70003a.m67353m0();
                C17762r.f90892k1.m86958a().m86838V3(EnumC2240a0.IMAGE_CAPTURE);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onProgress(int i10) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12412g(Bitmap bitmap, InterfaceC2014e<? super C12412g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70002j = bitmap;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraActivity.this.new C12412g(this.f70002j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12412g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70000h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                boolean zM67355o0 = CameraActivity.this.m67355o0(this.f70002j);
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(CameraActivity.this.getTAG()).mo80953a("图片保存结果: " + zM67355o0, new Object[0]);
                if (!this.f70002j.isRecycled()) {
                    this.f70002j.recycle();
                }
                if (!zM67355o0 || CameraActivity.this.f69963o.length() <= 0) {
                    aVar.m80962q(CameraActivity.this.getTAG()).mo80959n("图片保存失败或路径为空，重置状态", new Object[0]);
                    CameraActivity.this.m67353m0();
                } else {
                    CameraActivity.this.m67358s0();
                    CameraActivity.this.f69961m.m86461q(CameraActivity.this.f69963o, new a(CameraActivity.this));
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(CameraActivity.this.getTAG()).mo80955c(e10, "发送图片失败", new Object[0]);
                if (!this.f70002j.isRecycled()) {
                    this.f70002j.recycle();
                }
                CameraActivity.this.m67353m0();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraActivity$startTimeoutCheck$1", m71961f = "CameraActivity.kt", m71962l = {ScreenUtil.SCREEN_SIZE_Y_LARGE}, m71963m = "invokeSuspend")
    public static final class C12413h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70004h;

        public C12413h(InterfaceC2014e<? super C12413h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraActivity.this.new C12413h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12413h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70004h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f70004h = 1;
                    if (C20917x0.m98062a(5000L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(CameraActivity.this.getTAG()).mo80959n("文件传输超时！自动重置状态", new Object[0]);
                CameraActivity.this.m67353m0();
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(CameraActivity.this.getTAG()).mo80953a("超时检测任务被取消或异常: " + e10.getMessage(), new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$i */
    public static final class C12414i implements ImageCapture.OnImageSavedCallback {
        public C12414i() {
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        /* JADX INFO: renamed from: c */
        public void mo3039c(ImageCapture.C0660f c0660f) {
            c0660f.getClass();
            String str = CameraActivity.this.getString(R.string.camera_phone_saved) + c0660f.m3072a();
            Toast.makeText(CameraActivity.this.getBaseContext(), str, 0).show();
            C15836a.f84054a.m80962q(CameraActivity.this.getTAG()).mo80953a(" 图片保存—> ".concat(str), new Object[0]);
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        /* JADX INFO: renamed from: d */
        public void mo3040d(C20355x0 c20355x0) {
            c20355x0.getClass();
            C15836a.f84054a.m80962q(CameraActivity.this.getTAG()).mo80955c(c20355x0, "拍照失败: %s", c20355x0.getMessage());
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67325K(CameraActivity cameraActivity, List list, boolean z10) {
        list.getClass();
        if (z10) {
            C15836a.f84054a.m80962q(cameraActivity.getTAG()).mo80953a("onGranted:  权限申请成功", new Object[0]);
            C17762r.f90892k1.m86958a().m86867d1(true);
            cameraActivity.m67341r0();
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m67326M(CameraActivity cameraActivity, View view) {
        cameraActivity.m67361v0();
    }

    /* JADX INFO: renamed from: N */
    public static void m67327N(CameraActivity cameraActivity, View view) {
        cameraActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public static void m67328O(CameraActivity cameraActivity, InterfaceFutureC16850n interfaceFutureC16850n) throws ExecutionException, InterruptedException {
        V v10 = interfaceFutureC16850n.get();
        v10.getClass();
        cameraActivity.f69958j = (C18319g) v10;
        cameraActivity.m67344d0(cameraActivity.f69960l);
    }

    /* JADX INFO: renamed from: P */
    public static void m67329P(final CameraActivity cameraActivity, InterfaceC0667d interfaceC0667d) {
        interfaceC0667d.getClass();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - cameraActivity.f69967s < cameraActivity.f69968t) {
                interfaceC0667d.close();
                return;
            }
            cameraActivity.f69967s = jCurrentTimeMillis;
            if (cameraActivity.f69965q && !cameraActivity.f69962n && cameraActivity.f69964p) {
                cameraActivity.f69965q = false;
                final Bitmap bitmapM67349i0 = cameraActivity.m67349i0(interfaceC0667d);
                if (bitmapM67349i0 == null || bitmapM67349i0.isRecycled()) {
                    C15836a.f84054a.m80962q(cameraActivity.getTAG()).mo80959n("Bitmap转换失败，等待下次类型4请求", new Object[0]);
                    if (bitmapM67349i0 != null && !bitmapM67349i0.isRecycled()) {
                        bitmapM67349i0.recycle();
                    }
                } else {
                    C15836a.f84054a.m80962q(cameraActivity.getTAG()).mo80953a("Bitmap转换成功，准备发送: " + bitmapM67349i0.getWidth() + "x" + bitmapM67349i0.getHeight(), new Object[0]);
                    cameraActivity.runOnUiThread(new Runnable() { // from class: jm.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            CameraActivity.m67330Q(this.f81688a, bitmapM67349i0);
                        }
                    });
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(cameraActivity.getTAG()).mo80955c(e10, "图像分析处理失败: " + e10.getMessage(), new Object[0]);
        } finally {
            interfaceC0667d.close();
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m67330Q(CameraActivity cameraActivity, Bitmap bitmap) {
        cameraActivity.m67357q0(bitmap);
    }

    /* JADX INFO: renamed from: r0 */
    private final void m67341r0() {
        final InterfaceFutureC16850n<C18319g> interfaceFutureC16850nM88943b = C18319g.f93537i.m88943b(this);
        interfaceFutureC16850nM88943b.mo245e(new Runnable() { // from class: jm.e
            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                CameraActivity.m67328O(this.f81686a, interfaceFutureC16850nM88943b);
            }
        }, C14715a.m76426g(this));
    }

    /* JADX INFO: renamed from: b0 */
    public final int m67342b0(int i10) {
        return ((i10 + 15) / 16) * 16;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m67343c0(int i10) {
        getMBind().f7897C.setScaleX(i10 == 0 ? -1.0f : 1.0f);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m67344d0(int i10) {
        Integer numValueOf;
        int rotation;
        C20332p1 c20332p1M95958c = new C20332p1.a().m95964j(1).m95958c();
        c20332p1M95958c.m95954j0(getMBind().f7897C.getSurfaceProvider());
        C18319g c18319g = null;
        try {
            Display display = getMBind().f7897C.getDisplay();
            numValueOf = display != null ? Integer.valueOf(display.getRotation()) : null;
        } catch (Throwable unused) {
        }
        if (numValueOf != null) {
            rotation = numValueOf.intValue();
        } else {
            Object systemService = getSystemService("window");
            systemService.getClass();
            rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        }
        this.f69956h = new ImageCapture.C0656b().m3053f(1).m3062o(rotation).m3051c();
        C20318l0.a aVar = new C20318l0.a() { // from class: jm.d
            @Override // p742y.C20318l0.a
            /* JADX INFO: renamed from: b */
            public final void mo76314b(InterfaceC0667d interfaceC0667d) {
                CameraActivity.m67329P(this.f81685a, interfaceC0667d);
            }
        };
        C20318l0 c20318l0M95899c = new C20318l0.c().m95907l(1).m95901f(0).m95899c();
        ExecutorService executorService = this.f69959k;
        if (executorService == null) {
            C15526s.m79949m("cameraExecutor");
            executorService = null;
        }
        c20318l0M95899c.m95895k0(executorService, aVar);
        this.f69957i = c20318l0M95899c;
        C20345u c20345uM95983a = new C20345u.a().m95984b(i10).m95983a();
        c20345uM95983a.getClass();
        try {
            C18319g c18319g2 = this.f69958j;
            if (c18319g2 == null) {
                C15526s.m79949m("cameraProvider");
                c18319g2 = null;
            }
            c18319g2.m88941x();
            C18319g c18319g3 = this.f69958j;
            if (c18319g3 == null) {
                C15526s.m79949m("cameraProvider");
            } else {
                c18319g = c18319g3;
            }
            c18319g.m88931n(this, c20345uM95983a, c20332p1M95958c, this.f69956h, this.f69957i);
            m67343c0(i10);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80954b("Use case binding failed: " + e10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m67345e0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f69966r;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69966r = null;
    }

    /* JADX INFO: renamed from: f0 */
    public final byte m67346f0(int i10) {
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 > 255) {
            i10 = 255;
        }
        return (byte) i10;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m67347g0(Bitmap bitmap, File file, int i10) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width % 2 == 0 && height % 2 == 0) {
                YuvImage yuvImage = new YuvImage(m67360u0(bitmap), 17, width, height, null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    if (!yuvImage.compressToJpeg(new Rect(0, 0, width, height), i10, byteArrayOutputStream)) {
                        C15836a.f84054a.m80962q(getTAG()).mo80954b("compressToJpeg returned false", new Object[0]);
                        C15099c.m78093a(byteArrayOutputStream, null);
                        return false;
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C15099c.m78093a(byteArrayOutputStream, null);
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(byteArray);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        C15099c.m78093a(fileOutputStream, null);
                        C15836a.f84054a.m80962q(getTAG()).mo80953a("Encoded JPEG420 " + width + "x" + height + " q=" + i10 + " -> " + file.getPath(), new Object[0]);
                        return true;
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
                        C15099c.m78093a(byteArrayOutputStream, th4);
                        throw th5;
                    }
                }
            }
            C15836a.f84054a.m80962q(getTAG()).mo80954b("NV21 requires even dimensions, got " + width + "x" + height, new Object[0]);
            return false;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "encodeAsJpeg420 failed", new Object[0]);
            return false;
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_camera;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX INFO: renamed from: h0 */
    public final boolean m67348h0(Bitmap bitmap, File file, int i10) {
        Bitmap bitmapCreateScaledBitmap;
        try {
            PictureSizeModel pictureSizeModel = this.f69971w;
            if (pictureSizeModel != null) {
                pictureSizeModel.getClass();
                Integer numValueOf = Integer.valueOf(pictureSizeModel.getPhotoWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : bitmap.getWidth();
                PictureSizeModel pictureSizeModel2 = this.f69971w;
                pictureSizeModel2.getClass();
                Integer numValueOf2 = Integer.valueOf(pictureSizeModel2.getPhotoHeight());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : bitmap.getHeight();
                if (bitmap.getWidth() == iIntValue && bitmap.getHeight() == iIntValue2) {
                    bitmapCreateScaledBitmap = bitmap;
                } else {
                    C15836a.f84054a.m80962q(getTAG()).mo80953a("Resize to target: " + iIntValue + "x" + iIntValue2, new Object[0]);
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iIntValue, iIntValue2, true);
                }
            } else {
                bitmapCreateScaledBitmap = bitmap;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean zCompress = bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i10, fileOutputStream);
                C15099c.m78093a(fileOutputStream, null);
                if (bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
                    bitmapCreateScaledBitmap.recycle();
                }
                if (!zCompress) {
                    C15836a.f84054a.m80962q(getTAG()).mo80954b("Standard JPEG compress returned false", new Object[0]);
                    return zCompress;
                }
                C15836a.f84054a.m80962q(getTAG()).mo80953a("Encoded standard JPEG " + bitmapCreateScaledBitmap.getWidth() + "x" + bitmapCreateScaledBitmap.getHeight() + " q=" + i10 + " -> " + file.getPath(), new Object[0]);
                return zCompress;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "encodeAsStandardJpeg failed", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final Bitmap m67349i0(InterfaceC0667d interfaceC0667d) {
        try {
            if (interfaceC0667d.getFormat() == 35) {
                return m67362w0(interfaceC0667d);
            }
            ByteBuffer byteBufferMo163q = interfaceC0667d.mo162z0()[0].mo163q();
            byteBufferMo163q.getClass();
            int iRemaining = byteBufferMo163q.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBufferMo163q.get(bArr);
            return BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "转换ImageProxy到Bitmap失败", new Object[0]);
            return null;
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.f69959k = executorServiceNewSingleThreadExecutor;
        m67352l0();
        getMBind().f7896B.setOnClickListener(new View.OnClickListener() { // from class: jm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraActivity.m67327N(this.f81682a, view);
            }
        });
        try {
            getMBind().f7898D.setOnClickListener(new View.OnClickListener() { // from class: jm.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraActivity.m67326M(this.f81683a, view);
                }
            });
        } catch (Throwable unused) {
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12408c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12409d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12410e(null), 3, null);
        m67356p0();
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m67350j0() {
        String str = Build.DEVICE;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        boolean zContains = C20799o0.m97711f("dada", "haotian", "xuanyuan").contains(lowerCase);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("Device check: " + Build.MANUFACTURER + " " + Build.MODEL + " (" + str + "), needs strict JPEG validation: " + zContains, new Object[0]);
        return zContains;
    }

    /* JADX INFO: renamed from: k0 */
    public final Bitmap m67351k0(Bitmap bitmap, C12407b c12407b) {
        Bitmap bitmapCopy;
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2 || (bitmapCopy = bitmap.copy(config2, false)) == null) {
            bitmapCopy = bitmap;
        }
        if (bitmapCopy.hasAlpha()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), config2);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(bitmapCopy, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
            bitmapCopy = bitmapCreateBitmap;
        }
        if (bitmapCopy.getWidth() != c12407b.m67366d() || bitmapCopy.getHeight() != c12407b.m67365c()) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCopy, c12407b.m67366d(), c12407b.m67365c(), true);
            if (bitmapCopy != bitmap && !bitmapCopy.isRecycled()) {
                bitmapCopy.recycle();
            }
            bitmapCopy = bitmapCreateScaledBitmap;
        }
        if (bitmapCopy.getWidth() == c12407b.m67364b() && bitmapCopy.getHeight() == c12407b.m67363a()) {
            return bitmapCopy;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(c12407b.m67364b(), c12407b.m67363a(), config2);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        canvas2.drawColor(-1);
        canvas2.drawBitmap(bitmapCopy, (c12407b.m67364b() - bitmapCopy.getWidth()) / 2.0f, (c12407b.m67363a() - bitmapCopy.getHeight()) / 2.0f, (Paint) null);
        if (bitmapCopy != bitmap && !bitmapCopy.isRecycled()) {
            bitmapCopy.recycle();
        }
        return bitmapCreateBitmap2;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m67352l0() {
        XXPermissions.with(this).permission(Permission.CAMERA).request(new OnPermissionCallback() { // from class: jm.c
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                CameraActivity.m67325K(this.f81684a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: m0 */
    public final void m67353m0() {
        this.f69962n = false;
        this.f69965q = false;
        C15836a.f84054a.m80962q(getTAG()).mo80953a("传输状态已重置: inProgress=" + this.f69962n + ", pendingSend=" + this.f69965q + ", isNeed=" + this.f69964p, new Object[0]);
    }

    /* JADX INFO: renamed from: n0 */
    public final C12407b m67354n0() {
        if (this.f69971w == null) {
            this.f69971w = (PictureSizeModel) C21275b0.f103086a.m99172k().m63907f("device_picture_info", PictureSizeModel.class);
        }
        PictureSizeModel pictureSizeModel = this.f69971w;
        int photoWidth = pictureSizeModel != null ? pictureSizeModel.getPhotoWidth() : 368;
        PictureSizeModel pictureSizeModel2 = this.f69971w;
        int photoHeight = pictureSizeModel2 != null ? pictureSizeModel2.getPhotoHeight() : 368;
        int iM67342b0 = m67342b0(photoWidth);
        int iM67342b1 = m67342b0(photoHeight);
        if (iM67342b0 != photoWidth || iM67342b1 != photoHeight) {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("Target size not MCU aligned, adjust to " + iM67342b0 + "x" + iM67342b1 + " from " + photoWidth + "x" + photoHeight, new Object[0]);
        }
        return new C12407b(photoWidth, photoHeight, iM67342b0, iM67342b1);
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m67355o0(Bitmap bitmap) {
        bitmap.getClass();
        if (this.f69971w == null) {
            this.f69971w = (PictureSizeModel) C21275b0.f103086a.m99172k().m63907f("device_picture_info", PictureSizeModel.class);
        }
        String str = getCacheDir() + "/photo/photopreview.jpeg";
        this.f69963o = str;
        C14787i.m76639c(str);
        if (!m67350j0()) {
            return m67348h0(bitmap, new File(this.f69963o), 82);
        }
        Bitmap bitmapM67351k0 = m67351k0(bitmap, m67354n0());
        boolean zM67347g0 = m67347g0(bitmapM67351k0, new File(this.f69963o), 82);
        if (bitmapM67351k0 != bitmap && !bitmapM67351k0.isRecycled()) {
            bitmapM67351k0.recycle();
        }
        return zM67347g0;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86867d1(false);
        this.f69965q = false;
        this.f69962n = false;
        this.f69964p = false;
        m67345e0();
        C18319g c18319g = this.f69958j;
        ExecutorService executorService = null;
        if (c18319g != null) {
            if (c18319g == null) {
                C15526s.m79949m("cameraProvider");
                c18319g = null;
            }
            c18319g.m88941x();
        }
        ExecutorService executorService2 = this.f69959k;
        if (executorService2 != null) {
            if (executorService2 == null) {
                C15526s.m79949m("cameraExecutor");
            } else {
                executorService = executorService2;
            }
            executorService.shutdown();
        }
        this.f69961m.m86463s();
        aVar.m86958a().m86834U3(false);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m67356p0() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        if (aVar.m99412h(bArrM99168c, 47) == 1) {
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12411f(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m67357q0(Bitmap bitmap) {
        bitmap.getClass();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(getTAG()).mo80953a("sendPhotoFile: inProgress=" + this.f69962n + ", isNeed=" + this.f69964p, new Object[0]);
        if (!this.f69962n && this.f69964p) {
            this.f69962n = true;
            aVar.m80962q(getTAG()).mo80953a("开始准备传输图片", new Object[0]);
            C20852i.m97865d(C1049q.m5330a(this), C20834e1.m97804b(), null, new C12412g(bitmap, null), 2, null);
            return;
        }
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        aVar.m80962q(getTAG()).mo80953a("跳过发送: inProgress=" + this.f69962n + ", isNeed=" + this.f69964p, new Object[0]);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m67358s0() {
        m67345e0();
        this.f69966r = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12413h(null), 3, null);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m67359t0() {
        ImageCapture imageCapture = this.f69956h;
        if (imageCapture == null) {
            return;
        }
        String str = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", "IMG_" + str + ".jpg");
        contentValues.put("mime_type", "image/jpeg");
        if (Build.VERSION.SDK_INT > 28) {
            contentValues.put("relative_path", "Pictures/CameraX-Image");
        }
        ImageCapture.OutputFileOptions outputFileOptionsM3047a = new ImageCapture.OutputFileOptions.C0654a(getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues).m3047a();
        outputFileOptionsM3047a.getClass();
        imageCapture.m3034y0(outputFileOptionsM3047a, C14715a.m76426g(this), new C12414i());
    }

    /* JADX INFO: renamed from: u0 */
    public final byte[] m67360u0(Bitmap bitmap) {
        int i10;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int i12 = (i11 * 3) / 2;
        byte[] bArr = new byte[i12];
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            int i15 = 0;
            while (i15 < width) {
                int i16 = iArr[(i14 * width) + i15];
                int i17 = (i16 >> 16) & 255;
                int i18 = (i16 >> 8) & 255;
                int i19 = i16 & 255;
                int i20 = (((((i17 * 66) + (i18 * 129)) + (i19 * 25)) + 128) >> 8) + 16;
                int i21 = (((((i17 * (-38)) - (i18 * 74)) + (i19 * 112)) + 128) >> 8) + 128;
                int i22 = (((((i17 * 112) - (i18 * 94)) - (i19 * 18)) + 128) >> 8) + 128;
                int i23 = i13 + 1;
                bArr[i13] = m67346f0(i20);
                if (i14 % 2 == 0 && i15 % 2 == 0 && (i10 = i11 + 1) < i12) {
                    bArr[i11] = m67346f0(i22);
                    i11 += 2;
                    bArr[i10] = m67346f0(i21);
                }
                i15++;
                i13 = i23;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m67361v0() {
        int i10 = this.f69960l == 1 ? 0 : 1;
        try {
            C20345u c20345uM95983a = new C20345u.a().m95984b(i10).m95983a();
            c20345uM95983a.getClass();
            C18319g c18319g = this.f69958j;
            if (c18319g != null) {
                if (c18319g == null) {
                    C15526s.m79949m("cameraProvider");
                    c18319g = null;
                }
                if (c18319g.m88937t(c20345uM95983a)) {
                    this.f69960l = i10;
                    m67344d0(i10);
                    Toast.makeText(this, getString(R.string.camera_switch_lens), 0).show();
                    return;
                }
            }
            Toast.makeText(this, getString(R.string.camera_switch_no_lens), 0).show();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "切换镜头失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final Bitmap m67362w0(InterfaceC0667d interfaceC0667d) {
        try {
            InterfaceC0667d.a[] aVarArrMo162z0 = interfaceC0667d.mo162z0();
            aVarArrMo162z0.getClass();
            InterfaceC0667d.a aVar = aVarArrMo162z0[0];
            InterfaceC0667d.a aVar2 = aVarArrMo162z0[1];
            InterfaceC0667d.a aVar3 = aVarArrMo162z0[2];
            ByteBuffer byteBufferMo163q = aVar.mo163q();
            byteBufferMo163q.getClass();
            ByteBuffer byteBufferMo163q2 = aVar2.mo163q();
            byteBufferMo163q2.getClass();
            ByteBuffer byteBufferMo163q3 = aVar3.mo163q();
            byteBufferMo163q3.getClass();
            int iRemaining = byteBufferMo163q.remaining();
            int iRemaining2 = byteBufferMo163q2.remaining();
            int iRemaining3 = byteBufferMo163q3.remaining();
            int iMo165s = aVar.mo165s();
            int iMo164r = aVar.mo164r();
            int iMo165s2 = aVar2.mo165s();
            int iMo164r2 = aVar2.mo164r();
            int width = interfaceC0667d.getWidth();
            int height = interfaceC0667d.getHeight();
            int i10 = width * height;
            byte[] bArr = new byte[(i10 * 3) / 2];
            if (iMo165s == 1 && iMo164r == width) {
                byteBufferMo163q.get(bArr, 0, iRemaining);
            } else {
                int i11 = 0;
                for (int i12 = 0; i12 < height; i12++) {
                    byteBufferMo163q.position(i12 * iMo164r);
                    byteBufferMo163q.get(bArr, i11, width);
                    i11 += width;
                }
            }
            if (iMo165s2 != 1) {
                int i13 = height / 2;
                int i14 = width / 2;
                for (int i15 = 0; i15 < i13; i15++) {
                    int i16 = i15 * iMo164r2;
                    for (int i17 = 0; i17 < i14; i17++) {
                        int i18 = (i17 * iMo165s2) + i16;
                        int i19 = i10 + 1;
                        bArr[i10] = byteBufferMo163q3.get(i18);
                        i10 += 2;
                        bArr[i19] = byteBufferMo163q2.get(i18);
                    }
                }
            } else if (iRemaining2 == iRemaining3) {
                for (int i20 = 0; i20 < iRemaining2; i20++) {
                    int i21 = i10 + 1;
                    bArr[i10] = byteBufferMo163q3.get(i20);
                    i10 += 2;
                    bArr[i21] = byteBufferMo163q2.get(i20);
                }
            }
            YuvImage yuvImage = new YuvImage(bArr, 17, width, height, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, width, height), 90, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            int iMo168c = interfaceC0667d.mo160e1().mo168c();
            if (bitmapDecodeByteArray == null || iMo168c == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iMo168c);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
            bitmapCreateBitmap.getClass();
            if (!C15526s.m79938b(bitmapCreateBitmap, bitmapDecodeByteArray)) {
                bitmapDecodeByteArray.recycle();
            }
            return bitmapCreateBitmap;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "YUV转RGB失败: " + e10.getMessage(), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraActivity$a */
    public static final class C12406a {
        public /* synthetic */ C12406a(C15509j c15509j) {
            this();
        }

        public C12406a() {
        }
    }
}

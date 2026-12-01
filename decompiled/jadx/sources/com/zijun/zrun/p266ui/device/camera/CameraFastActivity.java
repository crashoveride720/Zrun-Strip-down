package com.zijun.zrun.p266ui.device.camera;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.icu.text.SimpleDateFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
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
import co.C2524c;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.PictureSizeModel;
import com.zijun.zrun.p266ui.device.camera.CameraFastActivity;
import il.C14646a;
import il.C14661p;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p467lq.C15836a;
import p518og.InterfaceFutureC16850n;
import p585ql.C17762r;
import p614rp.C18248r0;
import p616s0.C18319g;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p742y.C20318l0;
import p742y.C20332p1;
import p742y.C20345u;
import p742y.C20355x0;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: loaded from: classes5.dex */
public final class CameraFastActivity extends AbstractActivityC12349a<AbstractC1723g0> implements C14661p.c {

    /* JADX INFO: renamed from: r */
    public static final C12415a f70007r = new C12415a(null);

    /* JADX INFO: renamed from: s */
    public static final int[] f70008s = {80, 60, 45, 30, 20, 12};

    /* JADX INFO: renamed from: h */
    public ImageCapture f70009h;

    /* JADX INFO: renamed from: i */
    public C20318l0 f70010i;

    /* JADX INFO: renamed from: j */
    public C18319g f70011j;

    /* JADX INFO: renamed from: k */
    public ExecutorService f70012k;

    /* JADX INFO: renamed from: m */
    public C14661p f70014m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f70015n;

    /* JADX INFO: renamed from: p */
    public volatile long f70017p;

    /* JADX INFO: renamed from: q */
    public PictureSizeModel f70018q;

    /* JADX INFO: renamed from: l */
    public int f70013l = 1;

    /* JADX INFO: renamed from: o */
    public final Handler f70016o = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraFastActivity$init$4", m71961f = "CameraFastActivity.kt", m71962l = {105}, m71963m = "invokeSuspend")
    public static final class C12416b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70019h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraFastActivity$init$4$1", m71961f = "CameraFastActivity.kt", m71962l = {106}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70021h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CameraFastActivity f70022i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$b$a$a, reason: collision with other inner class name */
            public static final class C21597a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ CameraFastActivity f70023a;

                public C21597a(CameraFastActivity cameraFastActivity) {
                    this.f70023a = cameraFastActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67397a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            this.f70023a.finish();
                        } else if (i10 == 3) {
                            this.f70023a.m67394f0();
                        } else if (i10 == 4) {
                            C15836a.f84054a.m80962q(this.f70023a.getTAG()).mo80953a("忽略设备预览图请求(4)，SWCF 为推模式", new Object[0]);
                        }
                    } else if (this.f70023a.f70015n) {
                        C15836a.f84054a.m80962q(this.f70023a.getTAG()).mo80953a("推流中收到 0x81/0x01，按旧协议语义拍照", new Object[0]);
                        this.f70023a.m67394f0();
                    } else {
                        this.f70023a.f70015n = true;
                        C15836a.f84054a.m80962q(this.f70023a.getTAG()).mo80953a("设备页面就绪，开始 SWCF 推流", new Object[0]);
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67397a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CameraFastActivity cameraFastActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70022i = cameraFastActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70022i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70021h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<Integer> interfaceC2021a0M86912o2 = C17762r.f90892k1.m86958a().m86912o2();
                    C21597a c21597a = new C21597a(this.f70022i);
                    this.f70021h = 1;
                    if (interfaceC2021a0M86912o2.mo1397a(c21597a, this) == objM10689f) {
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

        public C12416b(InterfaceC2014e<? super C12416b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraFastActivity.this.new C12416b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12416b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70019h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                CameraFastActivity cameraFastActivity = CameraFastActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(cameraFastActivity, null);
                this.f70019h = 1;
                if (C1030g0.m5278b(cameraFastActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraFastActivity$init$5", m71961f = "CameraFastActivity.kt", m71962l = {132}, m71963m = "invokeSuspend")
    public static final class C12417c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70024h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.camera.CameraFastActivity$init$5$1", m71961f = "CameraFastActivity.kt", m71962l = {133}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70026h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CameraFastActivity f70027i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21598a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ CameraFastActivity f70028a;

                public C21598a(CameraFastActivity cameraFastActivity) {
                    this.f70028a = cameraFastActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67398a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (i10 == C17762r.f90892k1.m86963f()) {
                        this.f70028a.f70015n = false;
                        C15836a.f84054a.m80962q(this.f70028a.getTAG()).mo80953a("蓝牙断开，退出 SWCF 相机页", new Object[0]);
                        this.f70028a.finish();
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67398a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CameraFastActivity cameraFastActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70027i = cameraFastActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70027i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70026h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                    C21598a c21598a = new C21598a(this.f70027i);
                    this.f70026h = 1;
                    if (interfaceC2041k0M86799K1.mo1397a(c21598a, this) == objM10689f) {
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

        public C12417c(InterfaceC2014e<? super C12417c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CameraFastActivity.this.new C12417c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12417c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70024h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                CameraFastActivity cameraFastActivity = CameraFastActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(cameraFastActivity, null);
                this.f70024h = 1;
                if (C1030g0.m5278b(cameraFastActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$d */
    public static final class C12418d implements C14661p.d {
        @Override // il.C14661p.d
        /* JADX INFO: renamed from: a */
        public int mo67399a() {
            return C17762r.f90892k1.m86958a().m86868d2();
        }

        @Override // il.C14661p.d
        /* JADX INFO: renamed from: b */
        public int mo67400b(byte[] bArr) {
            bArr.getClass();
            return C17762r.f90892k1.m86958a().m86786F4(bArr);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$e */
    public static final class C12419e implements ImageCapture.OnImageSavedCallback {
        public C12419e() {
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        /* JADX INFO: renamed from: c */
        public void mo3039c(ImageCapture.C0660f c0660f) {
            c0660f.getClass();
            String str = CameraFastActivity.this.getString(R.string.camera_phone_saved) + c0660f.m3072a();
            Toast.makeText(CameraFastActivity.this.getBaseContext(), str, 0).show();
            C15836a.f84054a.m80962q(CameraFastActivity.this.getTAG()).mo80953a(" 图片保存—> ".concat(str), new Object[0]);
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        /* JADX INFO: renamed from: d */
        public void mo3040d(C20355x0 c20355x0) {
            c20355x0.getClass();
            C15836a.f84054a.m80962q(CameraFastActivity.this.getTAG()).mo80955c(c20355x0, "拍照失败: %s", c20355x0.getMessage());
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67370K(CameraFastActivity cameraFastActivity) {
        C14661p c14661p = cameraFastActivity.f70014m;
        if (c14661p != null) {
            c14661p.m76270C();
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m67371M() {
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86867d1(false);
        aVar.m86958a().m86924r3(false);
        aVar.m86958a().m86930t1(false);
    }

    /* JADX INFO: renamed from: N */
    public static void m67372N(CameraFastActivity cameraFastActivity, InterfaceC0667d interfaceC0667d) {
        interfaceC0667d.getClass();
        try {
            cameraFastActivity.m67388V(interfaceC0667d);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(cameraFastActivity.getTAG()).mo80955c(e10, "推流帧处理失败: " + e10.getMessage(), new Object[0]);
        } finally {
            interfaceC0667d.close();
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m67373O(CameraFastActivity cameraFastActivity, View view) {
        cameraFastActivity.m67386g0();
    }

    /* JADX INFO: renamed from: P */
    public static void m67374P(CameraFastActivity cameraFastActivity) {
        Toast.makeText(cameraFastActivity, R.string.camera_fast_connect_failed, 0).show();
        cameraFastActivity.finish();
    }

    /* JADX INFO: renamed from: Q */
    public static void m67375Q(CameraFastActivity cameraFastActivity, List list, boolean z10) {
        list.getClass();
        if (z10) {
            C15836a.f84054a.m80962q(cameraFastActivity.getTAG()).mo80953a("onGranted:  权限申请成功", new Object[0]);
            cameraFastActivity.m67385e0();
            C17762r.f90892k1.m86958a().m86930t1(true);
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m67376R(CameraFastActivity cameraFastActivity, View view) {
        cameraFastActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public static void m67377S(CameraFastActivity cameraFastActivity, InterfaceFutureC16850n interfaceFutureC16850n) throws ExecutionException, InterruptedException {
        V v10 = interfaceFutureC16850n.get();
        v10.getClass();
        cameraFastActivity.f70011j = (C18319g) v10;
        cameraFastActivity.m67381X(cameraFastActivity.f70013l);
    }

    /* JADX INFO: renamed from: W */
    private final void m67380W(int i10) {
        getMBind().f7897C.setScaleX(i10 == 0 ? -1.0f : 1.0f);
    }

    /* JADX INFO: renamed from: X */
    private final void m67381X(int i10) {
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
        this.f70009h = new ImageCapture.C0656b().m3053f(1).m3062o(rotation).m3051c();
        C20318l0.a aVar = new C20318l0.a() { // from class: jm.k
            @Override // p742y.C20318l0.a
            /* JADX INFO: renamed from: b */
            public final void mo76314b(InterfaceC0667d interfaceC0667d) {
                CameraFastActivity.m67372N(this.f81693a, interfaceC0667d);
            }
        };
        C20318l0 c20318l0M95899c = new C20318l0.c().m95907l(1).m95901f(0).m95899c();
        ExecutorService executorService = this.f70012k;
        if (executorService == null) {
            C15526s.m79949m("cameraExecutor");
            executorService = null;
        }
        c20318l0M95899c.m95895k0(executorService, aVar);
        this.f70010i = c20318l0M95899c;
        C20345u c20345uM95983a = new C20345u.a().m95984b(i10).m95983a();
        c20345uM95983a.getClass();
        try {
            C18319g c18319g2 = this.f70011j;
            if (c18319g2 == null) {
                C15526s.m79949m("cameraProvider");
                c18319g2 = null;
            }
            c18319g2.m88941x();
            C18319g c18319g3 = this.f70011j;
            if (c18319g3 == null) {
                C15526s.m79949m("cameraProvider");
            } else {
                c18319g = c18319g3;
            }
            c18319g.m88931n(this, c20345uM95983a, c20332p1M95958c, this.f70009h, this.f70010i);
            m67380W(i10);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80954b("Use case binding failed: " + e10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: Z */
    private final Bitmap m67382Z(InterfaceC0667d interfaceC0667d) {
        try {
            if (interfaceC0667d.getFormat() == 35) {
                return m67387h0(interfaceC0667d);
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

    /* JADX INFO: renamed from: b0 */
    private final void m67383b0() {
        XXPermissions.with(this).permission(Permission.CAMERA).request(new OnPermissionCallback() { // from class: jm.j
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                CameraFastActivity.m67375Q(this.f81692a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    private final void m67384d0() {
        C17762r.a aVar = C17762r.f90892k1;
        if (aVar.m86958a().m86797J2()) {
            aVar.m86958a().m86872e2();
        }
    }

    /* JADX INFO: renamed from: e0 */
    private final void m67385e0() {
        final InterfaceFutureC16850n<C18319g> interfaceFutureC16850nM88943b = C18319g.f93537i.m88943b(this);
        interfaceFutureC16850nM88943b.mo245e(new Runnable() { // from class: jm.l
            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                CameraFastActivity.m67377S(this.f81694a, interfaceFutureC16850nM88943b);
            }
        }, C14715a.m76426g(this));
    }

    /* JADX INFO: renamed from: g0 */
    private final void m67386g0() {
        int i10 = this.f70013l == 1 ? 0 : 1;
        try {
            C20345u c20345uM95983a = new C20345u.a().m95984b(i10).m95983a();
            c20345uM95983a.getClass();
            C18319g c18319g = this.f70011j;
            if (c18319g != null) {
                if (c18319g == null) {
                    C15526s.m79949m("cameraProvider");
                    c18319g = null;
                }
                if (c18319g.m88937t(c20345uM95983a)) {
                    this.f70013l = i10;
                    m67381X(i10);
                    Toast.makeText(this, getString(R.string.camera_switch_lens), 0).show();
                    return;
                }
            }
            Toast.makeText(this, getString(R.string.camera_switch_no_lens), 0).show();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "切换镜头失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: h0 */
    private final Bitmap m67387h0(InterfaceC0667d interfaceC0667d) {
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

    /* JADX INFO: renamed from: V */
    public final void m67388V(InterfaceC0667d interfaceC0667d) {
        Bitmap bitmapM67382Z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f70017p < 100) {
            return;
        }
        this.f70017p = jCurrentTimeMillis;
        C14661p c14661p = this.f70014m;
        if (!this.f70015n || c14661p == null || !c14661p.m76271E() || (bitmapM67382Z = m67382Z(interfaceC0667d)) == null) {
            return;
        }
        try {
            byte[] bArrM67389Y = m67389Y(bitmapM67382Z);
            if (bArrM67389Y != null) {
                c14661p.m76283Q(bArrM67389Y);
            }
        } finally {
            if (!bitmapM67382Z.isRecycled()) {
                bitmapM67382Z.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final byte[] m67389Y(Bitmap bitmap) {
        C20232n<Integer, Integer> c20232nM67393c0 = m67393c0();
        int iIntValue = c20232nM67393c0.m95606a().intValue();
        int iIntValue2 = c20232nM67393c0.m95607b().intValue();
        Bitmap bitmapCreateScaledBitmap = (bitmap.getWidth() == iIntValue && bitmap.getHeight() == iIntValue2) ? bitmap : Bitmap.createScaledBitmap(bitmap, iIntValue, iIntValue2, true);
        bitmapCreateScaledBitmap.getClass();
        try {
            byte[] bArr = null;
            for (int i10 : f70008s) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream)) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (bArr == null || byteArray.length < bArr.length) {
                        bArr = byteArray;
                    }
                    if (byteArray.length <= 8192) {
                        return byteArray;
                    }
                }
            }
            if (bArr != null && bArr.length > 8192) {
                C15836a.f84054a.m80962q(getTAG()).mo80953a("JPEG 未压到 8KB，发送最小有效帧: " + bArr.length + " bytes", new Object[0]);
            }
            return bArr;
        } finally {
            if (bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
                bitmapCreateScaledBitmap.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67390a0() {
        runOnUiThread(new Runnable() { // from class: jm.n
            @Override // java.lang.Runnable
            public final void run() {
                CameraFastActivity.m67374P(this.f81697a);
            }
        });
    }

    @Override // il.C14661p.c
    /* JADX INFO: renamed from: b */
    public void mo67391b(boolean z10) {
        if (!z10) {
            C15836a.f84054a.m80962q(getTAG()).mo80954b("FD05 订阅失败", new Object[0]);
            m67390a0();
            return;
        }
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86924r3(true);
        long jM86886h4 = aVar.m86958a().m86886h4();
        long j10 = jM86886h4 < 3000 ? 3000 - jM86886h4 : 0L;
        if (j10 > 0) {
            C15836a.f84054a.m80962q(getTAG()).mo80956h("距上次退出 " + jM86886h4 + "ms，延迟 " + j10 + "ms 握手", new Object[0]);
        }
        this.f70016o.postDelayed(new Runnable() { // from class: jm.m
            @Override // java.lang.Runnable
            public final void run() {
                CameraFastActivity.m67370K(this.f81696a);
            }
        }, j10);
    }

    @Override // il.C14661p.c
    /* JADX INFO: renamed from: c */
    public void mo67392c(boolean z10, C14646a c14646a) {
        if (!z10) {
            C15836a.f84054a.m80962q(getTAG()).mo80954b("SWCF 握手失败", new Object[0]);
            m67390a0();
            return;
        }
        C15836a.f84054a.m80962q(getTAG()).mo80956h("SWCF 握手成功，进入设备相机页: " + c14646a, new Object[0]);
        C17762r.f90892k1.m86958a().m86867d1(true);
    }

    /* JADX INFO: renamed from: c0 */
    public final C20232n<Integer, Integer> m67393c0() {
        if (this.f70018q == null) {
            this.f70018q = (PictureSizeModel) C21275b0.f103086a.m99172k().m63907f("device_picture_info", PictureSizeModel.class);
        }
        PictureSizeModel pictureSizeModel = this.f70018q;
        int photoWidth = pictureSizeModel != null ? pictureSizeModel.getPhotoWidth() : 0;
        PictureSizeModel pictureSizeModel2 = this.f70018q;
        int photoHeight = pictureSizeModel2 != null ? pictureSizeModel2.getPhotoHeight() : 0;
        return (photoWidth <= 0 || photoHeight <= 0) ? new C20232n<>(368, 368) : new C20232n<>(Integer.valueOf(photoWidth), Integer.valueOf(photoHeight));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m67394f0() {
        ImageCapture imageCapture = this.f70009h;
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
        imageCapture.m3034y0(outputFileOptionsM3047a, C14715a.m76426g(this), new C12419e());
    }

    @Override // il.C14661p.c
    /* JADX INFO: renamed from: g */
    public void mo67395g(long j10, String str) {
        C15836a.f84054a.m80962q(getTAG()).mo80959n("帧 " + j10 + " 失败: " + str, new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_camera;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.f70012k = executorServiceNewSingleThreadExecutor;
        m67383b0();
        getMBind().f7896B.setOnClickListener(new View.OnClickListener() { // from class: jm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraFastActivity.m67376R(this.f81690a, view);
            }
        });
        try {
            getMBind().f7898D.setOnClickListener(new View.OnClickListener() { // from class: jm.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraFastActivity.m67373O(this.f81691a, view);
                }
            });
        } catch (Throwable unused) {
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12416b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12417c(null), 3, null);
        C14661p c14661p = new C14661p(new C12418d(), this);
        this.f70014m = c14661p;
        C17762r.f90892k1.m86958a().m86827T0(c14661p);
        m67384d0();
    }

    @Override // il.C14661p.c
    /* JADX INFO: renamed from: j */
    public void mo67396j(long j10, int i10, long j11, long j12, double d10) {
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f70015n = false;
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86812O2();
        C14661p c14661p = this.f70014m;
        if (c14661p != null) {
            c14661p.m76298n();
            aVar.m86958a().m86907n1(c14661p);
            c14661p.m76308y();
        }
        ExecutorService executorService = null;
        this.f70014m = null;
        this.f70016o.postDelayed(new Runnable() { // from class: jm.g
            @Override // java.lang.Runnable
            public final void run() {
                CameraFastActivity.m67371M();
            }
        }, 150L);
        C18319g c18319g = this.f70011j;
        if (c18319g != null) {
            if (c18319g == null) {
                C15526s.m79949m("cameraProvider");
                c18319g = null;
            }
            c18319g.m88941x();
        }
        ExecutorService executorService2 = this.f70012k;
        if (executorService2 != null) {
            if (executorService2 == null) {
                C15526s.m79949m("cameraExecutor");
            } else {
                executorService = executorService2;
            }
            executorService.shutdown();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.camera.CameraFastActivity$a */
    public static final class C12415a {
        public /* synthetic */ C12415a(C15509j c15509j) {
            this();
        }

        public C12415a() {
        }
    }
}

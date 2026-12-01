package dm;

import android.graphics.Bitmap;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.LifecycleOwner;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.DialTool;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.zrun.model.PictureSizeModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17732f0;
import p585ql.C17762r;
import p585ql.C17778z;
import p610rk.InterfaceC18152a;
import p610rk.InterfaceC18159h;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21272a0;
import p789zl.C21275b0;
import p789zl.C21321v;
import p789zl.C21328y0;
import tm.C18903a;

/* JADX INFO: renamed from: dm.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13168b implements InterfaceC18152a {

    /* JADX INFO: renamed from: o */
    public static final a f74177o = new a(null);

    /* JADX INFO: renamed from: a */
    public InterfaceC18159h f74178a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20820b2 f74179b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20820b2 f74180c;

    /* JADX INFO: renamed from: d */
    public boolean f74181d;

    /* JADX INFO: renamed from: e */
    public String f74182e;

    /* JADX INFO: renamed from: l */
    public InterfaceC20820b2 f74189l;

    /* JADX INFO: renamed from: f */
    public final C13169c f74183f = new C13169c();

    /* JADX INFO: renamed from: g */
    public final C17732f0 f74184g = C17732f0.m86447h();

    /* JADX INFO: renamed from: h */
    public final BTCommandManager f74185h = BTCommandManager.getInstance();

    /* JADX INFO: renamed from: i */
    public final C18903a f74186i = C18903a.m91866a();

    /* JADX INFO: renamed from: j */
    public final UpdateManager f74187j = UpdateManager.getInstance();

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f74188k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m */
    public final InterfaceC20877n0 f74190m = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97803a()));

    /* JADX INFO: renamed from: n */
    public final f f74191n = new f();

    /* JADX INFO: renamed from: dm.b$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f74192a;

        static {
            int[] iArr = new int[C13169c.a.values().length];
            try {
                iArr[C13169c.a.REQUEST_PICTURE_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C13169c.a.CAPTURE_SNAPSHOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C13169c.a.SEND_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C13169c.a.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f74192a = iArr;
        }
    }

    /* JADX INFO: renamed from: dm.b$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.DeviceNavigationControllerImpl$armDialTransferTimeout$1", m71961f = "DeviceNavigationControllerImpl.kt", m71962l = {311}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74193h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13168b.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74193h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f74193h = 1;
                if (C20917x0.m98062a(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (C13168b.this.f74188k.get()) {
                C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80954b("DialTransfer 传输超时(%dms)，强制失败并释放通道", C13431b.m71959f(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS));
                C13168b.this.m70771w(false);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dm.b$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.DeviceNavigationControllerImpl$bindDeviceSync$1", m71961f = "DeviceNavigationControllerImpl.kt", m71962l = {112}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74195h;

        /* JADX INFO: renamed from: dm.b$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13168b f74197a;

            public a(C13168b c13168b) {
                this.f74197a = c13168b;
            }

            /* JADX INFO: renamed from: a */
            public final Object m70775a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f74197a.m70774z(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m70775a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13168b.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74195h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Integer> interfaceC2021a0M86888i2 = C17762r.f90892k1.m86958a().m86888i2();
                a aVar = new a(C13168b.this);
                this.f74195h = 1;
                if (interfaceC2021a0M86888i2.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dm.b$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.DeviceNavigationControllerImpl$bindDeviceSync$2", m71961f = "DeviceNavigationControllerImpl.kt", m71962l = {117}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74198h;

        /* JADX INFO: renamed from: dm.b$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13168b f74200a;

            public a(C13168b c13168b) {
                this.f74200a = c13168b;
            }

            /* JADX INFO: renamed from: a */
            public final Object m70776a(byte b10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f74200a.m70773y(b10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m70776a(((Number) obj).byteValue(), interfaceC2014e);
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13168b.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74198h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Byte> interfaceC2021a0M86793I1 = C17762r.f90892k1.m86958a().m86793I1();
                a aVar = new a(C13168b.this);
                this.f74198h = 1;
                if (interfaceC2021a0M86793I1.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dm.b$f */
    public static final class f implements UpdateListener {
        public f() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("DialTransfer: 传输进度 %.1f%%", Float.valueOf(f10));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("DialTransfer: 设备响应更新请求, state=%d", Integer.valueOf(i10));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80956h("DialTransfer: 传输完成", new Object[0]);
            C13168b.this.m70771w(true);
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80954b("DialTransfer: 传输失败", new Object[0]);
            C13168b.this.m70771w(false);
        }
    }

    /* JADX INFO: renamed from: dm.b$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.DeviceNavigationControllerImpl$sendMapFileViaDialMethod$1", m71961f = "DeviceNavigationControllerImpl.kt", m71962l = {283}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74202h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f74204j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(byte[] bArr, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74204j = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13168b.this.new g(this.f74204j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            g gVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74202h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17778z c17778z = C17778z.f91519a;
                this.f74202h = 1;
                gVar = this;
                obj = C17778z.m86989b(c17778z, "device_navigation", 0, 0L, gVar, 6, null);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                gVar = this;
            }
            if (!((Boolean) obj).booleanValue()) {
                C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80959n("升级通道被占用超时，DialTransfer 传输失败", new Object[0]);
                C13168b.this.m70771w(false);
                return C20221e0.f100007a;
            }
            try {
                C13168b.this.f74187j.init(C13168b.this.f74191n, false);
                C13168b.this.f74187j.startUpdate(gVar.f74204j);
                C13168b.this.m70769u();
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80955c(e10, "DialTransfer 启动失败", new Object[0]);
                C13168b.this.m70771w(false);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dm.b$h */
    public static final class h implements TaskListener {
        public h() {
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("startSendFile begin", new Object[0]);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80959n("发送取消: $i", new Object[0]);
            C13168b.this.f74183f.m70781e(false);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80954b("发送失败: $i, $s", new Object[0]);
            C13168b.this.f74183f.m70781e(false);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("startSendFile finish", new Object[0]);
            C13168b.this.f74183f.m70781e(true);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("发送进度: " + i10 + "%", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m70744l(C13168b c13168b, Bitmap bitmap) {
        PictureSizeModel pictureSizeModelM70772x = c13168b.m70772x();
        if (pictureSizeModelM70772x != null) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("DeviceNavControllerImpl").mo80953a("图片尺寸: ${size.mapWidth}x${size.mapHeight}", new Object[0]);
            if (bitmap != null) {
                Bitmap bitmapM99136e = C21272a0.m99136e(C21272a0.f103067a, bitmap, pictureSizeModelM70772x.getMapWidth(), pictureSizeModelM70772x.getMapHeight(), null, 8, null);
                String path = C21321v.m99375e(C21328y0.f103277a.m99414j()).getPath();
                if (bitmapM99136e != null) {
                    path.getClass();
                    c13168b.f74182e = C21321v.m99378h(bitmapM99136e, path, "navigation", 70);
                }
                aVar.m80962q("DeviceNavControllerImpl").mo80953a("snapshot saved path=%s", c13168b.f74182e);
                c13168b.m70770v(c13168b.f74183f.m70782f(c13168b.f74182e));
            } else {
                c13168b.f74182e = null;
                c13168b.m70770v(c13168b.f74183f.m70782f(null));
            }
        } else {
            c13168b.f74182e = null;
            c13168b.m70770v(c13168b.f74183f.m70782f(null));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final void m70753A() {
        boolean zM99167a = C21275b0.f103086a.m99167a("kv_navigation_use_dial_transfer", false);
        C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("sendMapFile useDialTransfer=%s", Boolean.valueOf(zM99167a));
        if (zM99167a) {
            m70754B();
        } else {
            m70755C();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m70754B() {
        if (!this.f74188k.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80959n("DialTransfer 正在进行中，跳过", new Object[0]);
            return;
        }
        String str = this.f74182e;
        if (str == null || str.length() == 0) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80954b("DialTransfer: 文件路径为空", new Object[0]);
            m70771w(false);
            return;
        }
        PictureSizeModel pictureSizeModelM70772x = m70772x();
        if (pictureSizeModelM70772x == null) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80954b("DialTransfer: 无法获取图片尺寸", new Object[0]);
            m70771w(false);
            return;
        }
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("DeviceNavControllerImpl").mo80953a("开始 DialTransfer 传输: %s", this.f74182e);
            aVar.m80962q("DeviceNavControllerImpl").mo80953a("图片尺寸: %dx%d", Integer.valueOf(pictureSizeModelM70772x.getMapWidth()), Integer.valueOf(pictureSizeModelM70772x.getMapHeight()));
            byte[] bArrSendMapImage = DialTool.sendMapImage(this.f74182e, pictureSizeModelM70772x.getMapWidth(), pictureSizeModelM70772x.getMapHeight());
            aVar.m80962q("DeviceNavControllerImpl").mo80953a("DialTool 打包完成，数据大小: %d bytes", Integer.valueOf(bArrSendMapImage.length));
            C20852i.m97865d(this.f74190m, null, null, new g(bArrSendMapImage, null), 3, null);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80955c(e10, "DialTool 打包失败", new Object[0]);
            m70771w(false);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m70755C() {
        String str = this.f74182e;
        if (str == null || str.length() == 0) {
            this.f74183f.m70781e(false);
        } else {
            this.f74184g.m86461q(this.f74182e, new h());
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m70756D() {
        InterfaceC18159h interfaceC18159h = this.f74178a;
        if (interfaceC18159h != null) {
            interfaceC18159h.takeSnapshot(new InterfaceC16567l() { // from class: dm.a
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C13168b.m70744l(this.f74176a, (Bitmap) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: E */
    public final C13169c.a m70757E() {
        return m70772x() != null ? this.f74183f.m70780d() : C13169c.a.NONE;
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: a */
    public void mo70758a(int i10) {
        this.f74186i.m91872g(i10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: b */
    public void mo70759b(int i10) {
        this.f74186i.m91870e(i10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: c */
    public void mo70760c(int i10) {
        this.f74186i.m91868c(i10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: d */
    public void mo70761d() {
        this.f74178a = null;
        InterfaceC20820b2 interfaceC20820b2 = this.f74179b;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f74180c;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        this.f74179b = null;
        this.f74180c = null;
        this.f74182e = null;
        this.f74181d = false;
        this.f74183f.m70783g();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q("DeviceNavControllerImpl").mo80953a("unbindDeviceSync stopSendFile + cleanCache", new Object[0]);
        this.f74184g.m86463s();
        this.f74184g.m86450e();
        if (this.f74188k.get()) {
            m70771w(false);
            aVar.m80962q("DeviceNavControllerImpl").mo80953a("unbindDeviceSync 中止在飞 DialTransfer 并释放通道", new Object[0]);
        }
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: e */
    public void mo70762e(int i10) {
        this.f74186i.m91869d(i10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: f */
    public void mo70763f(byte b10) {
        this.f74185h.command_a2d_setSendFileSt(b10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: g */
    public void mo70764g(LifecycleOwner lifecycleOwner, InterfaceC18159h interfaceC18159h) {
        lifecycleOwner.getClass();
        interfaceC18159h.getClass();
        this.f74178a = interfaceC18159h;
        InterfaceC20820b2 interfaceC20820b2 = this.f74179b;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f74180c;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        this.f74183f.m70783g();
        this.f74184g.m86463s();
        this.f74184g.m86450e();
        this.f74179b = C20852i.m97865d(C1049q.m5330a(lifecycleOwner), null, null, new d(null), 3, null);
        this.f74180c = C20852i.m97865d(C1049q.m5330a(lifecycleOwner), null, null, new e(null), 3, null);
        if (this.f74181d) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("bindDeviceSync bootstrap map request for map mode", new Object[0]);
            m70774z(1);
        }
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: h */
    public void mo70765h(int i10) {
        this.f74186i.m91874i(i10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: i */
    public void mo70766i(int i10) {
        this.f74186i.m91873h(i10);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: j */
    public void mo70767j(String str) {
        str.getClass();
        this.f74186i.m91871f(str);
    }

    @Override // p610rk.InterfaceC18152a
    /* JADX INFO: renamed from: k */
    public void mo70768k(int i10) {
        mo70760c(i10);
        boolean z10 = i10 == 1;
        this.f74181d = z10;
        if (!z10) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("prepareMapTransfer naviMode=%d, skip map transfer", Integer.valueOf(i10));
            return;
        }
        C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("prepareMapTransfer naviMode=%d, request picture size", Integer.valueOf(i10));
        this.f74185h.command_a2d_getPictureSize();
        m70770v(m70757E());
    }

    /* JADX INFO: renamed from: u */
    public final void m70769u() {
        InterfaceC20820b2 interfaceC20820b2 = this.f74189l;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f74189l = C20852i.m97865d(this.f74190m, null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: v */
    public final void m70770v(C13169c.a aVar) {
        int i10 = b.f74192a[aVar.ordinal()];
        if (i10 == 1) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("request picture size log", new Object[0]);
            this.f74185h.command_a2d_getPictureSize();
            m70770v(m70757E());
        } else if (i10 == 2) {
            C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("snapshot start", new Object[0]);
            m70756D();
        } else if (i10 == 3) {
            m70753A();
        } else {
            if (i10 == 4) {
                return;
            }
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m70771w(boolean z10) {
        if (this.f74188k.compareAndSet(true, false)) {
            InterfaceC20820b2 interfaceC20820b2 = this.f74189l;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            this.f74189l = null;
            try {
                C20233o.a aVar = C20233o.f100018b;
                this.f74187j.close();
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
            this.f74183f.m70781e(z10);
            C17778z.f91519a.m86991c("device_navigation");
        }
    }

    /* JADX INFO: renamed from: x */
    public final PictureSizeModel m70772x() {
        PictureSizeModel pictureSizeModel = (PictureSizeModel) C21275b0.f103086a.m99172k().m63907f("device_picture_info", PictureSizeModel.class);
        if (pictureSizeModel == null || pictureSizeModel.getMapWidth() <= 0 || pictureSizeModel.getMapHeight() <= 0) {
            return null;
        }
        return pictureSizeModel;
    }

    /* JADX INFO: renamed from: y */
    public final void m70773y(byte b10) {
        C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("cmdResponse=0x%02X stage=%s", Integer.valueOf(b10 & 255), this.f74183f.m70777a());
        if (this.f74181d) {
            if (b10 == -37) {
                m70770v(m70757E());
            }
            m70770v(this.f74183f.m70778b(b10));
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m70774z(int i10) {
        C15836a.f84054a.m80962q("DeviceNavControllerImpl").mo80953a("mapRequest=%d stage=%s", Integer.valueOf(i10), this.f74183f.m70777a());
        if (this.f74181d) {
            this.f74185h.command_a2d_setSendFileType((byte) 7);
            m70770v(this.f74183f.m70779c(i10));
        }
    }

    /* JADX INFO: renamed from: dm.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

package dm;

import android.graphics.Bitmap;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.LifecycleOwner;
import bo.InterfaceC2014e;
import cm.EnumC2240a0;
import co.C2524c;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.DialTool;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.model.PictureSizeModel;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17732f0;
import p585ql.C17762r;
import p585ql.C17778z;
import p610rk.InterfaceC18156e;
import p610rk.InterfaceC18161j;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21272a0;
import p789zl.C21275b0;
import p789zl.C21321v;
import p789zl.C21328y0;
import tm.C18903a;
import to.C18912h;

/* JADX INFO: renamed from: dm.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13171e implements InterfaceC18156e {

    /* JADX INFO: renamed from: s */
    public static final a f74225s = new a(null);

    /* JADX INFO: renamed from: a */
    public InterfaceC18161j f74226a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20820b2 f74227b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20820b2 f74228c;

    /* JADX INFO: renamed from: e */
    public InterfaceC20820b2 f74230e;

    /* JADX INFO: renamed from: f */
    public boolean f74231f;

    /* JADX INFO: renamed from: g */
    public String f74232g;

    /* JADX INFO: renamed from: h */
    public int f74233h;

    /* JADX INFO: renamed from: j */
    public float f74235j;

    /* JADX INFO: renamed from: q */
    public boolean f74242q;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20877n0 f74229d = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97803a()));

    /* JADX INFO: renamed from: i */
    public float f74234i = 0.2f;

    /* JADX INFO: renamed from: k */
    public float f74236k = 1.0f;

    /* JADX INFO: renamed from: l */
    public final C13169c f74237l = new C13169c();

    /* JADX INFO: renamed from: m */
    public final C17732f0 f74238m = C17732f0.m86447h();

    /* JADX INFO: renamed from: n */
    public final BTCommandManager f74239n = BTCommandManager.getInstance();

    /* JADX INFO: renamed from: o */
    public final C18903a f74240o = C18903a.m91866a();

    /* JADX INFO: renamed from: p */
    public final UpdateManager f74241p = UpdateManager.getInstance();

    /* JADX INFO: renamed from: r */
    public final c f74243r = new c();

    /* JADX INFO: renamed from: dm.e$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f74244a;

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
            f74244a = iArr;
        }
    }

    /* JADX INFO: renamed from: dm.e$c */
    public static final class c implements UpdateListener {
        public c() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("DialTransfer: 传输进度 %.1f%%", Float.valueOf(f10));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("DialTransfer: 设备响应更新请求, state=%d", Integer.valueOf(i10));
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80956h("DialTransfer: 传输完成", new Object[0]);
            C13171e.this.f74242q = false;
            C13171e.this.f74237l.m70781e(true);
            C13171e.this.f74241p.close();
            C17778z.f91519a.m86991c("sport_screen_cast");
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80954b("DialTransfer: 传输失败", new Object[0]);
            C13171e.this.f74242q = false;
            C13171e.this.f74237l.m70781e(false);
            C13171e.this.f74241p.close();
            C17778z.f91519a.m86991c("sport_screen_cast");
        }
    }

    /* JADX INFO: renamed from: dm.e$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.SportScreenCastControllerImpl$sendScreenFileViaDialMethod$1", m71961f = "SportScreenCastControllerImpl.kt", m71962l = {359}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74246h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f74248j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(byte[] bArr, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74248j = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13171e.this.new d(this.f74248j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74246h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17778z c17778z = C17778z.f91519a;
                this.f74246h = 1;
                dVar = this;
                obj = C17778z.m86989b(c17778z, "sport_screen_cast", 0, 0L, dVar, 6, null);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                dVar = this;
            }
            if (((Boolean) obj).booleanValue()) {
                C13171e.this.f74241p.init(C13171e.this.f74243r, false);
                C13171e.this.f74241p.startUpdate(dVar.f74248j);
                return C20221e0.f100007a;
            }
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80959n("升级通道被占用超时，DialTransfer 传输失败", new Object[0]);
            C13171e.this.f74242q = false;
            C13171e.this.f74237l.m70781e(false);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dm.e$e */
    public static final class e implements TaskListener {
        public e() {
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("startSendFile begin", new Object[0]);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80959n("发送取消: " + i10, new Object[0]);
            C13171e.this.f74237l.m70781e(false);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80954b("发送失败: " + i10 + ", " + str, new Object[0]);
            C13171e.this.f74237l.m70781e(false);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("startSendFile finish", new Object[0]);
            C13171e.this.f74237l.m70781e(true);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("发送进度: " + i10 + "%", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: dm.e$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.SportScreenCastControllerImpl$snapshotScreen$1$1", m71961f = "SportScreenCastControllerImpl.kt", m71962l = {271}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f74250h;

        /* JADX INFO: renamed from: i */
        public Object f74251i;

        /* JADX INFO: renamed from: j */
        public Object f74252j;

        /* JADX INFO: renamed from: k */
        public int f74253k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Bitmap f74254l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ PictureSizeModel f74255m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ float f74256n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ float f74257o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ float f74258p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ C13171e f74259q;

        /* JADX INFO: renamed from: dm.e$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.service.SportScreenCastControllerImpl$snapshotScreen$1$1$1", m71961f = "SportScreenCastControllerImpl.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f74260h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13171e f74261i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f74262j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13171e c13171e, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f74261i = c13171e;
                this.f74262j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f74261i, this.f74262j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f74260h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f74261i.f74232g = this.f74262j;
                C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("snapshot saved path=%s", this.f74261i.f74232g);
                C13171e c13171e = this.f74261i;
                c13171e.m70802q(c13171e.f74237l.m70782f(this.f74261i.f74232g));
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bitmap bitmap, PictureSizeModel pictureSizeModel, float f10, float f11, float f12, C13171e c13171e, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74254l = bitmap;
            this.f74255m = pictureSizeModel;
            this.f74256n = f10;
            this.f74257o = f11;
            this.f74258p = f12;
            this.f74259q = c13171e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new f(this.f74254l, this.f74255m, this.f74256n, this.f74257o, this.f74258p, this.f74259q, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strM99378h;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74253k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Bitmap bitmapM99142f = C21272a0.f103067a.m99142f(this.f74254l, this.f74255m.getMapWidth(), this.f74255m.getMapHeight(), 1.0f, (288 & 16) != 0 ? 0.5f : this.f74256n, (288 & 32) != 0 ? C21272a0.c.STANDARD : null, (288 & 64) != 0 ? 1.0f : this.f74257o, (288 & 128) != 0 ? 0.0f : this.f74258p, (288 & 256) != 0 ? -16777216 : 0);
                String path = C21321v.m99375e(C21328y0.f103277a.m99414j()).getPath();
                if (bitmapM99142f != null) {
                    path.getClass();
                    strM99378h = C21321v.m99378h(bitmapM99142f, path, "sport_cast", 50);
                } else {
                    strM99378h = null;
                }
                if (bitmapM99142f != null) {
                    bitmapM99142f.recycle();
                }
                this.f74254l.recycle();
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar = new a(this.f74259q, strM99378h, null);
                this.f74250h = C13441l.m71974a(bitmapM99142f);
                this.f74251i = C13441l.m71974a(path);
                this.f74252j = C13441l.m71974a(strM99378h);
                this.f74253k = 1;
                if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dm.e$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.SportScreenCastControllerImpl$startCast$1", m71961f = "SportScreenCastControllerImpl.kt", m71962l = {174}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74263h;

        /* JADX INFO: renamed from: dm.e$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13171e f74265a;

            public a(C13171e c13171e) {
                this.f74265a = c13171e;
            }

            /* JADX INFO: renamed from: a */
            public final Object m70811a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f74265a.m70805t(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m70811a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13171e.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74263h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Integer> interfaceC2021a0M86888i2 = C17762r.f90892k1.m86958a().m86888i2();
                a aVar = new a(C13171e.this);
                this.f74263h = 1;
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

    /* JADX INFO: renamed from: dm.e$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.service.SportScreenCastControllerImpl$startCast$2", m71961f = "SportScreenCastControllerImpl.kt", m71962l = {179}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74266h;

        /* JADX INFO: renamed from: dm.e$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13171e f74268a;

            public a(C13171e c13171e) {
                this.f74268a = c13171e;
            }

            /* JADX INFO: renamed from: a */
            public final Object m70812a(byte b10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f74268a.m70804s(b10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m70812a(((Number) obj).byteValue(), interfaceC2014e);
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13171e.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74266h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Byte> interfaceC2021a0M86793I1 = C17762r.f90892k1.m86958a().m86793I1();
                a aVar = new a(C13171e.this);
                this.f74266h = 1;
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

    /* JADX INFO: renamed from: g */
    public static C20221e0 m70786g(C13171e c13171e, Bitmap bitmap) {
        PictureSizeModel pictureSizeModelM70803r = c13171e.m70803r();
        if (bitmap == null || pictureSizeModelM70803r == null) {
            c13171e.f74232g = null;
            c13171e.m70802q(c13171e.f74237l.m70782f(null));
            return C20221e0.f100007a;
        }
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("图片尺寸: " + pictureSizeModelM70803r.getMapWidth() + "x" + pictureSizeModelM70803r.getMapHeight(), new Object[0]);
        float f10 = c13171e.f74234i;
        float f11 = c13171e.f74235j;
        float f12 = c13171e.f74236k;
        InterfaceC20820b2 interfaceC20820b2 = c13171e.f74230e;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        c13171e.f74230e = C20852i.m97865d(c13171e.f74229d, null, null, new f(bitmap, pictureSizeModelM70803r, f10, f12, f11, c13171e, null), 3, null);
        return C20221e0.f100007a;
    }

    @Override // p610rk.InterfaceC18156e
    /* JADX INFO: renamed from: a */
    public void mo70796a(int i10) {
        this.f74233h = i10;
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("setNavigationType=%d", Integer.valueOf(i10));
        if (this.f74231f) {
            this.f74240o.m91872g(i10);
        }
    }

    @Override // p610rk.InterfaceC18156e
    /* JADX INFO: renamed from: b */
    public void mo70797b(LifecycleOwner lifecycleOwner, InterfaceC18161j interfaceC18161j) {
        lifecycleOwner.getClass();
        interfaceC18161j.getClass();
        this.f74226a = interfaceC18161j;
        InterfaceC20820b2 interfaceC20820b2 = this.f74227b;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f74228c;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        this.f74237l.m70783g();
        this.f74238m.m86463s();
        this.f74238m.m86450e();
        this.f74231f = true;
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q("SportScreenCastCtrl").mo80953a("startCast: type(%d) + mode(1) + state(1) + sendFileSt(0x01) + state(2) + getPictureSize", Integer.valueOf(this.f74233h));
        this.f74240o.m91872g(this.f74233h);
        this.f74240o.m91868c(1);
        this.f74240o.m91870e(1);
        this.f74239n.command_a2d_setSendFileSt((byte) 1);
        this.f74240o.m91870e(2);
        this.f74239n.command_a2d_getPictureSize();
        m70802q(m70810y());
        this.f74227b = C20852i.m97865d(C1049q.m5330a(lifecycleOwner), null, null, new g(null), 3, null);
        this.f74228c = C20852i.m97865d(C1049q.m5330a(lifecycleOwner), null, null, new h(null), 3, null);
        aVar.m80962q("SportScreenCastCtrl").mo80953a("startCast bootstrap map request", new Object[0]);
        m70805t(1);
    }

    @Override // p610rk.InterfaceC18156e
    /* JADX INFO: renamed from: c */
    public void mo70798c(float f10) {
        this.f74236k = C18912h.m91899k(f10, 0.1f, 1.0f);
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("setCaptureContentScale=%.4f", Float.valueOf(this.f74236k));
    }

    @Override // p610rk.InterfaceC18156e
    /* JADX INFO: renamed from: d */
    public void mo70799d() {
        this.f74226a = null;
        InterfaceC20820b2 interfaceC20820b2 = this.f74227b;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f74228c;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b4 = this.f74230e;
        if (interfaceC20820b4 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b4, null, 1, null);
        }
        this.f74230e = null;
        this.f74227b = null;
        this.f74228c = null;
        this.f74232g = null;
        this.f74231f = false;
        this.f74237l.m70783g();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q("SportScreenCastCtrl").mo80953a("stopCast: setSendFileSt(0x00) + setNavigationState(3) + stopSendFile + cleanCache", new Object[0]);
        this.f74239n.command_a2d_setSendFileSt((byte) 0);
        this.f74240o.m91870e(3);
        this.f74238m.m86463s();
        this.f74238m.m86450e();
        if (this.f74242q) {
            try {
                this.f74241p.close();
                aVar.m80962q("SportScreenCastCtrl").mo80953a("stopCast close UpdateManager", new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80955c(e10, "关闭 UpdateManager 出错", new Object[0]);
            }
            this.f74242q = false;
        }
    }

    @Override // p610rk.InterfaceC18156e
    /* JADX INFO: renamed from: e */
    public void mo70800e(float f10) {
        this.f74234i = C18912h.m91899k(f10, LlmConfig.TEMPERATURE_MIN, 1.0f);
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("setCaptureAnchor=%.2f", Float.valueOf(this.f74234i));
    }

    @Override // p610rk.InterfaceC18156e
    /* JADX INFO: renamed from: f */
    public void mo70801f(float f10) {
        this.f74235j = C18912h.m91899k(f10, -1.0f, 1.0f);
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("setCaptureHorizontalOffset=%.4f", Float.valueOf(this.f74235j));
    }

    /* JADX INFO: renamed from: q */
    public final void m70802q(C13169c.a aVar) {
        int i10 = b.f74244a[aVar.ordinal()];
        if (i10 == 1) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("request picture size log", new Object[0]);
            this.f74239n.command_a2d_getPictureSize();
            m70802q(m70810y());
        } else if (i10 == 2) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("snapshot start", new Object[0]);
            m70809x();
        } else if (i10 == 3) {
            m70806u();
        } else {
            if (i10 == 4) {
                return;
            }
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: r */
    public final PictureSizeModel m70803r() {
        PictureSizeModel pictureSizeModel = (PictureSizeModel) C21275b0.f103086a.m99172k().m63907f("device_picture_info", PictureSizeModel.class);
        if (pictureSizeModel == null || pictureSizeModel.getMapWidth() <= 0 || pictureSizeModel.getMapHeight() <= 0) {
            return null;
        }
        return pictureSizeModel;
    }

    /* JADX INFO: renamed from: s */
    public final void m70804s(byte b10) {
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("cmdResponse=0x%02X stage=%s", Integer.valueOf(b10 & 255), this.f74237l.m70777a());
        if (this.f74231f) {
            if (b10 == -37) {
                m70802q(m70810y());
            }
            m70802q(this.f74237l.m70778b(b10));
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m70805t(int i10) {
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("mapRequest=%d stage=%s", Integer.valueOf(i10), this.f74237l.m70777a());
        if (this.f74231f) {
            this.f74239n.command_a2d_setSendFileType(EnumC2240a0.MAP_IMAGE.m9360b());
            m70802q(this.f74237l.m70779c(i10));
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m70806u() {
        boolean zM99167a = C21275b0.f103086a.m99167a("kv_navigation_use_dial_transfer", false);
        C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80953a("sendScreenFile useDialTransfer=%s", Boolean.valueOf(zM99167a));
        if (zM99167a) {
            m70807v();
        } else {
            m70808w();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m70807v() {
        if (this.f74242q) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80959n("DialTransfer 正在进行中，跳过", new Object[0]);
            return;
        }
        String str = this.f74232g;
        if (str == null || str.length() == 0) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80954b("DialTransfer: 文件路径为空", new Object[0]);
            this.f74237l.m70781e(false);
            return;
        }
        PictureSizeModel pictureSizeModelM70803r = m70803r();
        if (pictureSizeModelM70803r == null) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80954b("DialTransfer: 无法获取图片尺寸", new Object[0]);
            this.f74237l.m70781e(false);
            return;
        }
        try {
            this.f74242q = true;
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("SportScreenCastCtrl").mo80953a("开始 DialTransfer 传输: %s", this.f74232g);
            aVar.m80962q("SportScreenCastCtrl").mo80953a("图片尺寸: %dx%d", Integer.valueOf(pictureSizeModelM70803r.getMapWidth()), Integer.valueOf(pictureSizeModelM70803r.getMapHeight()));
            byte[] bArrSendMapImage = DialTool.sendMapImage(this.f74232g, pictureSizeModelM70803r.getMapWidth(), pictureSizeModelM70803r.getMapHeight());
            aVar.m80962q("SportScreenCastCtrl").mo80953a("DialTool 打包完成，数据大小: %d bytes", Integer.valueOf(bArrSendMapImage.length));
            C20852i.m97865d(this.f74229d, null, null, new d(bArrSendMapImage, null), 3, null);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportScreenCastCtrl").mo80955c(e10, "DialTool 打包失败", new Object[0]);
            this.f74242q = false;
            this.f74237l.m70781e(false);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m70808w() {
        String str = this.f74232g;
        if (str == null || str.length() == 0) {
            this.f74237l.m70781e(false);
        } else {
            this.f74238m.m86461q(this.f74232g, new e());
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m70809x() {
        InterfaceC18161j interfaceC18161j = this.f74226a;
        if (interfaceC18161j == null) {
            return;
        }
        interfaceC18161j.takeSnapshot(new InterfaceC16567l() { // from class: dm.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C13171e.m70786g(this.f74224a, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public final C13169c.a m70810y() {
        return m70803r() != null ? this.f74237l.m70780d() : C13169c.a.NONE;
    }

    /* JADX INFO: renamed from: dm.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

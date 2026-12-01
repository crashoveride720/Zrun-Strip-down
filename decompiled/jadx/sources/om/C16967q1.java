package om;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import ca.C2159b;
import co.C2524c;
import com.drake.net.exception.NetException;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15938e;
import ma.C15939f;
import ma.C15940g;
import ma.EnumC15937d;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.Response;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p278d8.C13028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14786h;
import p411ja.C14805a;
import p467lq.C15836a;
import p512oa.C16731a;
import p585ql.C17762r;
import p585ql.C17778z;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20852i;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: om.q1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16967q1 extends C1637f {

    /* JADX INFO: renamed from: C */
    public static final a f87426C = new a(null);

    /* JADX INFO: renamed from: A */
    public String f87427A;

    /* JADX INFO: renamed from: B */
    public final f f87428B;

    /* JADX INFO: renamed from: s */
    public InterfaceC20820b2 f87429s;

    /* JADX INFO: renamed from: t */
    public long f87430t;

    /* JADX INFO: renamed from: u */
    public boolean f87431u;

    /* JADX INFO: renamed from: v */
    public InterfaceC20820b2 f87432v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Integer> f87433w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Integer> f87434x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f87435y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f87436z;

    /* JADX INFO: renamed from: om.q1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreViewModel$downloadBin$1", m71961f = "MassiveDialMoreViewModel.kt", m71962l = {50, 52}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f87437h;

        /* JADX INFO: renamed from: i */
        public int f87438i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f87439j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f87440k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C16967q1 f87441l;

        /* JADX INFO: renamed from: om.q1$b$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Get$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

            /* JADX INFO: renamed from: h */
            public int f87442h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f87443i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f87444j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f87445k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f87446l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f87444j = str;
                this.f87445k = obj;
                this.f87446l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f87444j, this.f87445k, this.f87446l, interfaceC2014e);
                aVar.f87443i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f87442h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f87443i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15940g c15940g = new C15940g();
                String str = this.f87444j;
                Object obj2 = this.f87445k;
                InterfaceC16567l interfaceC16567l = this.f87446l;
                c15940g.m81405u(str);
                c15940g.mo81404t(EnumC15937d.GET);
                c15940g.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15940g.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15940g);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15940g.m81395k(), C15512k0.m79901j(File.class));
                Response responseExecute = c15940g.m81394j().newCall(c15940g.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(File.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (File) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.io.File");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, C16967q1 c16967q1, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f87440k = str;
            this.f87441l = c16967q1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f87440k, this.f87441l, interfaceC2014e);
            bVar.f87439j = obj;
            return bVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0092, code lost:
        
            if (r2.m84382m0(r11, r10) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f87439j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87438i;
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
            C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a(this.f87440k, null, null, null), 2, null));
            this.f87439j = C13441l.m71974a(interfaceC20877n0);
            this.f87438i = 1;
            obj = c14805a.mo76751o0(this);
            if (obj != objM10689f) {
            }
            return objM10689f;
            File file = (File) obj;
            C15836a.f84054a.m80962q(this.f87441l.m8338O()).mo80953a("表盘文件下载成功：" + file.getPath(), new Object[0]);
            C16967q1 c16967q1 = this.f87441l;
            this.f87439j = C13441l.m71974a(interfaceC20877n0);
            this.f87437h = C13441l.m71974a(file);
            this.f87438i = 2;
        }
    }

    /* JADX INFO: renamed from: om.q1$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreViewModel", m71961f = "MassiveDialMoreViewModel.kt", m71962l = {66}, m71963m = "starPush")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f87447h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f87448i;

        /* JADX INFO: renamed from: k */
        public int f87450k;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f87448i = obj;
            this.f87450k |= Integer.MIN_VALUE;
            return C16967q1.this.m84382m0(null, this);
        }
    }

    /* JADX INFO: renamed from: om.q1$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreViewModel$startConnectionMonitor$1", m71961f = "MassiveDialMoreViewModel.kt", m71962l = {UMErrorCode.E_UM_BE_EMPTY_URL_PATH}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87451h;

        /* JADX INFO: renamed from: om.q1$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16967q1 f87453a;

            public a(C16967q1 c16967q1) {
                this.f87453a = c16967q1;
            }

            /* JADX INFO: renamed from: a */
            public final Object m84391a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f87453a.f87431u && i10 != C17762r.f90892k1.m86960c()) {
                    C15836a.f84054a.m80962q(this.f87453a.m8338O()).mo80959n("推送过程中蓝牙断开，状态: " + i10, new Object[0]);
                    this.f87453a.m84379i0();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m84391a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16967q1.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87451h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C16967q1.this);
                this.f87451h = 1;
                if (interfaceC2041k0M86799K1.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: om.q1$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreViewModel$startProgressTimeout$1", m71961f = "MassiveDialMoreViewModel.kt", m71962l = {89}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87454h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16967q1.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x002b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0034  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:14:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r7.f87454h
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Lf
                p739xn.C20234p.m95621b(r8)
                goto L2c
            Lf:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r8)
                r8 = 0
                return r8
            L16:
                p739xn.C20234p.m95621b(r8)
            L19:
                om.q1 r8 = om.C16967q1.this
                boolean r8 = om.C16967q1.m84371W(r8)
                if (r8 == 0) goto L4b
                r7.f87454h = r2
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r8 = p766yo.C20917x0.m98062a(r3, r7)
                if (r8 != r0) goto L2c
                return r0
            L2c:
                om.q1 r8 = om.C16967q1.this
                boolean r8 = om.C16967q1.m84371W(r8)
                if (r8 == 0) goto L19
                long r3 = java.lang.System.currentTimeMillis()
                om.q1 r8 = om.C16967q1.this
                long r5 = om.C16967q1.m84368T(r8)
                long r3 = r3 - r5
                r5 = 60000(0xea60, double:2.9644E-319)
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L19
                om.q1 r8 = om.C16967q1.this
                om.C16967q1.m84373Y(r8)
            L4b:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: om.C16967q1.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: om.q1$f */
    public static final class f implements UpdateListener {
        public f() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C16967q1.this.m8338O()).mo80956h("推送表盘进度：" + f10, new Object[0]);
            C16967q1.this.f87435y.setValue(1);
            C16967q1.this.f87433w.setValue(Integer.valueOf((int) f10));
            C16967q1.this.m84381k0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C16967q1.this.f87435y.setValue(2);
            C15836a.f84054a.m80962q(C16967q1.this.m8338O()).mo80956h("推送表盘成功", new Object[0]);
            C16967q1.this.f87431u = false;
            C16967q1.this.m84378d0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C16967q1.this.f87435y.setValue(3);
            C15836a.f84054a.m80962q(C16967q1.this.m8338O()).mo80954b("推送表盘失败", new Object[0]);
            C16967q1.this.f87431u = false;
            C16967q1.this.m84378d0();
        }
    }

    public C16967q1() {
        InterfaceC2058w<Integer> interfaceC2058wM8759a = C2045m0.m8759a(0);
        this.f87433w = interfaceC2058wM8759a;
        this.f87434x = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(-1);
        this.f87435y = interfaceC2058wM8759a2;
        this.f87436z = C2030f.m8696b(interfaceC2058wM8759a2);
        this.f87428B = new f();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m84366R(C16967q1 c16967q1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c16967q1.m8338O()).mo80954b("下载表盘失败：" + th2, new Object[0]);
        c16967q1.f87435y.setValue(3);
        c16967q1.m84378d0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c0 */
    private final void m84377c0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87429s;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87429s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final void m84378d0() {
        m84377c0();
        m84385p0();
        try {
            UpdateManager.getInstance().close();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "关闭UpdateManager出错", new Object[0]);
        }
        C17778z.f91519a.m86991c("massive_dial_more");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m84379i0() {
        this.f87431u = false;
        this.f87435y.setValue(5);
        m84378d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final void m84380j0() {
        C15836a.f84054a.m80962q(m8338O()).mo80959n("推送超时 - 60秒无进度响应", new Object[0]);
        this.f87431u = false;
        this.f87435y.setValue(4);
        m84378d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public final void m84381k0() {
        this.f87430t = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: m0 */
    public final Object m84382m0(File file, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        c cVar;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f87450k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f87450k = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        c cVar2 = cVar;
        Object objM86989b = cVar2.f87448i;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar2.f87450k;
        if (i11 == 0) {
            C20234p.m95621b(objM86989b);
            C15836a.f84054a.m80962q(m8338O()).mo80956h("开始推送表盘！", new Object[0]);
            this.f87435y.setValue(C13431b.m71958e(0));
            C17778z c17778z = C17778z.f91519a;
            cVar2.f87447h = file;
            cVar2.f87450k = 1;
            objM86989b = C17778z.m86989b(c17778z, "massive_dial_more", 0, 0L, cVar2, 6, null);
            if (objM86989b == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file = (File) cVar2.f87447h;
            C20234p.m95621b(objM86989b);
        }
        if (!((Boolean) objM86989b).booleanValue()) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
            this.f87435y.setValue(C13431b.m71958e(3));
            m84378d0();
            return C20221e0.f100007a;
        }
        m84384o0();
        m84383n0();
        byte[] bArrM76632a = C14786h.m76632a(file);
        UpdateManager.getInstance().init(this.f87428B, false);
        UpdateManager.getInstance().startUpdate(bArrM76632a);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n0 */
    private final void m84383n0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87432v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87432v = C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: o0 */
    private final void m84384o0() {
        m84377c0();
        this.f87430t = System.currentTimeMillis();
        this.f87431u = true;
        this.f87429s = C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(null), 3, null);
    }

    /* JADX INFO: renamed from: p0 */
    private final void m84385p0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87432v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87432v = null;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m84386e0(String str) {
        str.getClass();
        this.f87433w.setValue(0);
        this.f87435y.setValue(0);
        C1054s0.m5352b(this, null, new b(str, this, null), 1, null).m83781e(new InterfaceC16571p() { // from class: om.p1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16967q1.m84366R(this.f87420a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: f0 */
    public final String m84387f0() {
        return this.f87427A;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2041k0<Integer> m84388g0() {
        return this.f87434x;
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2041k0<Integer> m84389h0() {
        return this.f87436z;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m84390l0(String str) {
        this.f87427A = str;
    }

    /* JADX INFO: renamed from: om.q1$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

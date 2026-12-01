package om;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.EnumC2301x;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.qix.library.sdk.DialTool;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.model.ThemeConfig;
import java.io.File;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16036c2;
import nl.C16513l;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.C17778z;
import p614rp.C18248r0;
import p687vo.C19601a;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: om.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16910c0 extends C1637f {

    /* JADX INFO: renamed from: F */
    public static final a f87315F = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Integer> f87316A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Integer> f87317B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<EnumC2301x> f87318C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<EnumC2301x> f87319D;

    /* JADX INFO: renamed from: E */
    public final g f87320E;

    /* JADX INFO: renamed from: s */
    public InterfaceC20820b2 f87321s;

    /* JADX INFO: renamed from: t */
    public long f87322t;

    /* JADX INFO: renamed from: u */
    public boolean f87323u;

    /* JADX INFO: renamed from: v */
    public InterfaceC20820b2 f87324v;

    /* JADX INFO: renamed from: w */
    public String f87325w;

    /* JADX INFO: renamed from: x */
    public int f87326x = -1;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f87327y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f87328z;

    /* JADX INFO: renamed from: om.c0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialViewModel$queryDeviceShape$1", m71961f = "CustomDialViewModel.kt", m71962l = {178}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f87329h;

        /* JADX INFO: renamed from: i */
        public int f87330i;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16910c0.this.new b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87330i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String strM99166o = C21275b0.m99166o(C21275b0.f103086a, "device_mac", null, 2, null);
                    if (strM99166o == null) {
                        strM99166o = "";
                    }
                    if (strM99166o.length() == 0) {
                        C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80959n("MAC地址为空，使用默认形状(矩形)", new Object[0]);
                        C16910c0.this.f87318C.setValue(EnumC2301x.RECTANGLE);
                        return C20221e0.f100007a;
                    }
                    InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                    this.f87329h = strM99166o;
                    this.f87330i = 1;
                    Object objMo81755a = interfaceC16036c2Mo66942p.mo81755a(strM99166o, this);
                    if (objMo81755a == objM10689f) {
                        return objM10689f;
                    }
                    str = strM99166o;
                    obj = objMo81755a;
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) this.f87329h;
                    C20234p.m95621b(obj);
                }
                C16513l c16513l = (C16513l) obj;
                if (c16513l != null) {
                    EnumC2301x enumC2301xM9630a = EnumC2301x.f10362b.m9630a(c16513l.m83017d());
                    if (enumC2301xM9630a == null) {
                        enumC2301xM9630a = EnumC2301x.RECTANGLE;
                    }
                    C16910c0.this.f87318C.setValue(enumC2301xM9630a);
                    C15836a.b bVarM80962q = C15836a.f84054a.m80962q(C16910c0.this.m8338O());
                    String string = Integer.toString(c16513l.m83017d(), C19601a.m93794a(16));
                    string.getClass();
                    String upperCase = string.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    bVarM80962q.mo80953a("自定义表盘形状: MAC=" + str + ", shapeType=0x" + upperCase + ", dialShape=" + enumC2301xM9630a, new Object[0]);
                } else {
                    C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80959n("未在数据库中找到设备: MAC=" + str + "，使用默认形状(矩形)", new Object[0]);
                    C16910c0.this.f87318C.setValue(EnumC2301x.RECTANGLE);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80955c(e10, "查询设备形状失败", new Object[0]);
                C16910c0.this.f87318C.setValue(EnumC2301x.RECTANGLE);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: om.c0$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialViewModel$setDefaultDial$1", m71961f = "CustomDialViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87332h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16910c0.this.new c(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f87332h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            String strM99174n = c21275b0.m99174n("custom_dial_image_path", "");
            if (strM99174n != null) {
                if (strM99174n.length() <= 0) {
                    strM99174n = null;
                }
                if (strM99174n != null) {
                    File file = new File(strM99174n);
                    File file2 = file.exists() ? file : null;
                    if (file2 != null) {
                        C13431b.m71954a(file2.delete());
                    }
                }
            }
            c21275b0.m99175p("custom_dial_image_path", "");
            C17762r.f90892k1.m86958a().m86819Q3(C16910c0.this.m84321h0());
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: om.c0$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialViewModel$startConnectionMonitor$1", m71961f = "CustomDialViewModel.kt", m71962l = {UMErrorCode.E_UM_BE_NOT_MAINPROCESS}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87334h;

        /* JADX INFO: renamed from: om.c0$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16910c0 f87336a;

            public a(C16910c0 c16910c0) {
                this.f87336a = c16910c0;
            }

            /* JADX INFO: renamed from: a */
            public final Object m84332a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f87336a.f87323u && i10 != C17762r.f90892k1.m86960c()) {
                    C15836a.f84054a.m80962q(this.f87336a.m8338O()).mo80959n("推送过程中蓝牙断开，状态: " + i10, new Object[0]);
                    this.f87336a.m84314l0();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m84332a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16910c0.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87334h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C16910c0.this);
                this.f87334h = 1;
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

    /* JADX INFO: renamed from: om.c0$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialViewModel$startProgressTimeout$1", m71961f = "CustomDialViewModel.kt", m71962l = {PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87337h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16910c0.this.new e(interfaceC2014e);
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
                int r1 = r7.f87337h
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
                om.c0 r8 = om.C16910c0.this
                boolean r8 = om.C16910c0.m84305X(r8)
                if (r8 == 0) goto L4b
                r7.f87337h = r2
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r8 = p766yo.C20917x0.m98062a(r3, r7)
                if (r8 != r0) goto L2c
                return r0
            L2c:
                om.c0 r8 = om.C16910c0.this
                boolean r8 = om.C16910c0.m84305X(r8)
                if (r8 == 0) goto L19
                long r3 = java.lang.System.currentTimeMillis()
                om.c0 r8 = om.C16910c0.this
                long r5 = om.C16910c0.m84300S(r8)
                long r3 = r3 - r5
                r5 = 60000(0xea60, double:2.9644E-319)
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L19
                om.c0 r8 = om.C16910c0.this
                om.C16910c0.m84307Z(r8)
            L4b:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: om.C16910c0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: om.c0$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialViewModel$startPushDial$1", m71961f = "CustomDialViewModel.kt", m71962l = {63}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87339h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f87341j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(byte[] bArr, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f87341j = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16910c0.this.new f(this.f87341j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87339h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17778z c17778z = C17778z.f91519a;
                this.f87339h = 1;
                fVar = this;
                obj = C17778z.m86989b(c17778z, "custom_dial", 0, 0L, fVar, 6, null);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                fVar = this;
            }
            if (!((Boolean) obj).booleanValue()) {
                C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
                C16910c0.this.f87327y.setValue(C13431b.m71958e(3));
                return C20221e0.f100007a;
            }
            C16910c0.this.m84318t0();
            C16910c0.this.m84317s0();
            UpdateManager.getInstance().init(C16910c0.this.f87320E, false);
            UpdateManager.getInstance().startUpdate(fVar.f87341j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: om.c0$g */
    public static final class g implements UpdateListener {
        public g() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80956h("推送表盘进度：" + f10, new Object[0]);
            C16910c0.this.f87327y.setValue(1);
            C16910c0.this.f87316A.setValue(Integer.valueOf((int) f10));
            C16910c0.this.m84316o0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C16910c0.this.f87327y.setValue(2);
            C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80956h("推送表盘成功", new Object[0]);
            C16910c0.this.f87323u = false;
            C16910c0.this.m84313f0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C16910c0.this.f87327y.setValue(3);
            C15836a.f84054a.m80962q(C16910c0.this.m8338O()).mo80954b("推送表盘失败", new Object[0]);
            C16910c0.this.f87323u = false;
            C16910c0.this.m84313f0();
        }
    }

    public C16910c0() {
        InterfaceC2058w<Integer> interfaceC2058wM8759a = C2045m0.m8759a(-1);
        this.f87327y = interfaceC2058wM8759a;
        this.f87328z = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(0);
        this.f87316A = interfaceC2058wM8759a2;
        this.f87317B = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<EnumC2301x> interfaceC2058wM8759a3 = C2045m0.m8759a(EnumC2301x.RECTANGLE);
        this.f87318C = interfaceC2058wM8759a3;
        this.f87319D = C2030f.m8696b(interfaceC2058wM8759a3);
        this.f87320E = new g();
    }

    /* JADX INFO: renamed from: e0 */
    private final void m84312e0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87321s;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87321s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final void m84313f0() {
        m84312e0();
        m84319v0();
        try {
            UpdateManager.getInstance().close();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "关闭UpdateManager出错", new Object[0]);
        }
        C17778z.f91519a.m86991c("custom_dial");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final void m84314l0() {
        this.f87323u = false;
        this.f87327y.setValue(5);
        m84313f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final void m84315m0() {
        C15836a.f84054a.m80962q(m8338O()).mo80959n("推送超时 - 60秒无进度响应", new Object[0]);
        this.f87323u = false;
        this.f87327y.setValue(4);
        m84313f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final void m84316o0() {
        this.f87322t = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final void m84317s0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87324v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87324v = C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public final void m84318t0() {
        m84312e0();
        this.f87322t = System.currentTimeMillis();
        this.f87323u = true;
        this.f87321s = C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(null), 3, null);
    }

    /* JADX INFO: renamed from: v0 */
    private final void m84319v0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87324v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87324v = null;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2041k0<EnumC2301x> m84320g0() {
        return this.f87319D;
    }

    /* JADX INFO: renamed from: h0 */
    public final int m84321h0() {
        return this.f87326x;
    }

    /* JADX INFO: renamed from: i0 */
    public final String m84322i0() {
        return this.f87325w;
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2041k0<Integer> m84323j0() {
        return this.f87317B;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2041k0<Integer> m84324k0() {
        return this.f87328z;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m84325n0() {
        m8339P(new b(null));
    }

    /* JADX INFO: renamed from: p0 */
    public final void m84326p0() {
        m8339P(new c(null));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m84327q0(int i10) {
        this.f87326x = i10;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m84328r0(String str) {
        this.f87325w = str;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m84329u0() {
        this.f87327y.setValue(-1);
        this.f87316A.setValue(0);
        ThemeConfig themeConfig = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
        if (themeConfig == null || this.f87326x == -1) {
            this.f87327y.setValue(3);
            return;
        }
        byte[] bArrSendDialFile = DialTool.sendDialFile(this.f87325w, themeConfig.getWidth(), themeConfig.getHeight(), this.f87326x);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("表盘头数据大小：" + bArrSendDialFile.length, new Object[0]);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new f(bArrSendDialFile, null), 3, null);
    }

    /* JADX INFO: renamed from: om.c0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

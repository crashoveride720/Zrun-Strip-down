package om;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.sdk.DialTool;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.zrun.model.ThemeConfig;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16015a;
import nl.C16497a;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p288dl.AbstractC13154h;
import p288dl.C13157k;
import p288dl.EnumC13158l;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17719b;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.C17778z;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21272a0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: om.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C16961p extends C1637f {

    /* JADX INFO: renamed from: H */
    public static final a f87389H = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Integer> f87390A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Integer> f87391B;

    /* JADX INFO: renamed from: C */
    public InterfaceC20820b2 f87392C;

    /* JADX INFO: renamed from: D */
    public long f87393D;

    /* JADX INFO: renamed from: E */
    public boolean f87394E;

    /* JADX INFO: renamed from: F */
    public InterfaceC20820b2 f87395F;

    /* JADX INFO: renamed from: G */
    public final e f87396G;

    /* JADX INFO: renamed from: s */
    public final C17719b f87397s;

    /* JADX INFO: renamed from: t */
    public final C13157k f87398t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC16015a f87399u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<EnumC13158l> f87400v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2021a0<AbstractC13154h> f87401w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Boolean> f87402x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f87403y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f87404z;

    /* JADX INFO: renamed from: om.p$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationViewModel$pushDialToWatch$1", m71961f = "AiCreationViewModel.kt", m71962l = {154}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f87405h;

        /* JADX INFO: renamed from: i */
        public Object f87406i;

        /* JADX INFO: renamed from: j */
        public int f87407j;

        /* JADX INFO: renamed from: k */
        public int f87408k;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f87410m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ThemeConfig f87411n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, ThemeConfig themeConfig, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f87410m = str;
            this.f87411n = themeConfig;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16961p.this.new b(this.f87410m, this.f87411n, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte[] bArrSendDialFile;
            Object objM86989b;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87408k;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(C16961p.this.m8338O()).mo80953a("开始裁剪图片: " + this.f87410m + " -> " + this.f87411n.getWidth() + "x" + this.f87411n.getHeight(), new Object[0]);
                    String strM99135b = C21272a0.m99135b(C21272a0.f103067a, this.f87410m, this.f87411n.getWidth(), this.f87411n.getHeight(), null, null, null, 56, null);
                    if (strM99135b == null) {
                        aVar.m80962q(C16961p.this.m8338O()).mo80954b("图片裁剪失败", new Object[0]);
                        C16961p.this.f87403y.setValue(C13431b.m71958e(3));
                        return C20221e0.f100007a;
                    }
                    aVar.m80962q(C16961p.this.m8338O()).mo80953a("图片裁剪完成: ".concat(strM99135b), new Object[0]);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 32) {
                            i11 = -1;
                            break;
                        }
                        if (C21328y0.f103277a.m99411g(this.f87411n.getSupportBgValue(), i11) == 1) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 == -1) {
                        C15836a.f84054a.m80962q(C16961p.this.m8338O()).mo80954b("supportBgValue 无可用槽位: " + this.f87411n.getSupportBgValue(), new Object[0]);
                        C16961p.this.f87403y.setValue(C13431b.m71958e(3));
                        return C20221e0.f100007a;
                    }
                    C15836a.a aVar2 = C15836a.f84054a;
                    aVar2.m80962q(C16961p.this.m8338O()).mo80953a("找到可用表盘槽位 dialIndex=" + i11 + ", supportBgValue=" + this.f87411n.getSupportBgValue(), new Object[0]);
                    bArrSendDialFile = DialTool.sendDialFile(strM99135b, this.f87411n.getWidth(), this.f87411n.getHeight(), i11);
                    aVar2.m80962q(C16961p.this.m8338O()).mo80953a("表盘数据大小：" + bArrSendDialFile.length, new Object[0]);
                    C17778z c17778z = C17778z.f91519a;
                    this.f87405h = C13441l.m71974a(strM99135b);
                    this.f87406i = bArrSendDialFile;
                    this.f87407j = i11;
                    this.f87408k = 1;
                    objM86989b = C17778z.m86989b(c17778z, "ai_creation_dial", 0, 0L, this, 6, null);
                    if (objM86989b == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    byte[] bArr = (byte[]) this.f87406i;
                    C20234p.m95621b(obj);
                    bArrSendDialFile = bArr;
                    objM86989b = obj;
                }
                if (!((Boolean) objM86989b).booleanValue()) {
                    C15836a.f84054a.m80962q(C16961p.this.m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
                    C16961p.this.f87403y.setValue(C13431b.m71958e(3));
                    C16961p.this.m84350e0();
                    return C20221e0.f100007a;
                }
                C16961p.this.m84362q0();
                C16961p.this.m84361p0();
                UpdateManager.getInstance().init(C16961p.this.f87396G, false);
                UpdateManager.getInstance().startUpdate(bArrSendDialFile);
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C16961p.this.m8338O()).mo80955c(e10, "推送表盘失败", new Object[0]);
                C16961p.this.f87403y.setValue(C13431b.m71958e(3));
                C16961p.this.m84350e0();
            }
        }
    }

    /* JADX INFO: renamed from: om.p$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationViewModel$startConnectionMonitor$1", m71961f = "AiCreationViewModel.kt", m71962l = {Command.CMD_SET_DEVICE_STORAGE}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87412h;

        /* JADX INFO: renamed from: om.p$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16961p f87414a;

            public a(C16961p c16961p) {
                this.f87414a = c16961p;
            }

            /* JADX INFO: renamed from: a */
            public final Object m84365a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f87414a.f87394E && i10 != C17762r.f90892k1.m86960c()) {
                    C15836a.f84054a.m80962q(this.f87414a.m8338O()).mo80959n("推送过程中蓝牙断开，状态: " + i10, new Object[0]);
                    this.f87414a.m84357l0();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m84365a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16961p.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87412h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C16961p.this);
                this.f87412h = 1;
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

    /* JADX INFO: renamed from: om.p$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiCreationViewModel$startProgressTimeout$1", m71961f = "AiCreationViewModel.kt", m71962l = {184}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87415h;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16961p.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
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
                int r1 = r7.f87415h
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
                om.p r8 = om.C16961p.this
                boolean r8 = om.C16961p.m84342W(r8)
                if (r8 == 0) goto L4b
                r7.f87415h = r2
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r8 = p766yo.C20917x0.m98062a(r3, r7)
                if (r8 != r0) goto L2c
                return r0
            L2c:
                om.p r8 = om.C16961p.this
                boolean r8 = om.C16961p.m84342W(r8)
                if (r8 == 0) goto L19
                long r3 = java.lang.System.currentTimeMillis()
                om.p r8 = om.C16961p.this
                long r5 = om.C16961p.m84338S(r8)
                long r3 = r3 - r5
                r5 = 60000(0xea60, double:2.9644E-319)
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L19
                om.p r8 = om.C16961p.this
                om.C16961p.m84344Y(r8)
            L4b:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: om.C16961p.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: om.p$e */
    public static final class e implements UpdateListener {
        public e() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C16961p.this.m8338O()).mo80956h("推送表盘进度：" + f10, new Object[0]);
            C16961p.this.f87403y.setValue(1);
            C16961p.this.f87390A.setValue(Integer.valueOf((int) f10));
            C16961p.this.m84360o0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C16961p.this.f87403y.setValue(2);
            C15836a.f84054a.m80962q(C16961p.this.m8338O()).mo80956h("推送表盘成功", new Object[0]);
            C16961p.this.f87394E = false;
            C16961p.this.m84350e0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C16961p.this.f87403y.setValue(3);
            C15836a.f84054a.m80962q(C16961p.this.m8338O()).mo80954b("推送表盘失败", new Object[0]);
            C16961p.this.f87394E = false;
            C16961p.this.m84350e0();
        }
    }

    public C16961p() {
        C17719b c17719bM86435a = C17719b.f90458u.m86435a();
        this.f87397s = c17719bM86435a;
        this.f87398t = C13157k.f73978s.m70695a();
        this.f87399u = C17726d0.f90531a.m86442b().mo66931e();
        this.f87400v = c17719bM86435a.m86428t();
        this.f87401w = c17719bM86435a.m86427s();
        this.f87402x = c17719bM86435a.m86400D();
        InterfaceC2058w<Integer> interfaceC2058wM8759a = C2045m0.m8759a(-1);
        this.f87403y = interfaceC2058wM8759a;
        this.f87404z = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(0);
        this.f87390A = interfaceC2058wM8759a2;
        this.f87391B = C2030f.m8696b(interfaceC2058wM8759a2);
        c17719bM86435a.m86414R(EnumC17729e0.AI_IMAGE);
        c17719bM86435a.m86415S(512, 512);
        this.f87396G = new e();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m84349d0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87392C;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87392C = null;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m84350e0() {
        m84349d0();
        m84364s0();
        try {
            UpdateManager.getInstance().close();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "关闭UpdateManager出错", new Object[0]);
        }
        C17778z.f91519a.m86991c("ai_creation_dial");
    }

    /* JADX INFO: renamed from: f0 */
    public final void m84351f0(String str) {
        str.getClass();
        if (C19614g0.m93923o0(str)) {
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("Request generating image with prompt: " + str, new Object[0]);
        if (C17719b.f90458u.m86435a().m86428t().getValue() == EnumC13158l.IDLE) {
            this.f87397s.m86414R(EnumC17729e0.AI_IMAGE);
        }
        C17719b.m86396p(this.f87397s, str, 0, 0, 6, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2026d<List<C16497a>> m84352g0() {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        return this.f87399u.mo81685a(strM99174n != null ? strM99174n : "", 4);
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2021a0<AbstractC13154h> m84353h0() {
        return this.f87401w;
    }

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC2041k0<Integer> m84354i0() {
        return this.f87391B;
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2041k0<Integer> m84355j0() {
        return this.f87404z;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2041k0<Boolean> m84356k0() {
        return this.f87402x;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m84357l0() {
        this.f87394E = false;
        this.f87403y.setValue(5);
        m84350e0();
    }

    /* JADX INFO: renamed from: m0 */
    public final void m84358m0() {
        C15836a.f84054a.m80962q(m8338O()).mo80959n("推送超时 - 60秒无进度响应", new Object[0]);
        this.f87394E = false;
        this.f87403y.setValue(4);
        m84350e0();
    }

    /* JADX INFO: renamed from: n0 */
    public final void m84359n0(String str) {
        str.getClass();
        ThemeConfig themeConfig = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
        if (themeConfig == null) {
            C15836a.f84054a.m80962q(m8338O()).mo80954b("ThemeConfig 为空，无法推送表盘", new Object[0]);
            this.f87403y.setValue(3);
        } else {
            this.f87403y.setValue(0);
            this.f87390A.setValue(0);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(str, themeConfig, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m84360o0() {
        this.f87393D = System.currentTimeMillis();
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        m84350e0();
        this.f87397s.m86414R(EnumC17729e0.CHAT);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m84361p0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87395F;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87395F = C20852i.m97865d(C1064x0.m5375a(this), null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m84362q0() {
        m84349d0();
        this.f87393D = System.currentTimeMillis();
        this.f87394E = true;
        this.f87392C = C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m84363r0() {
        C15836a.f84054a.m80962q(m8338O()).mo80953a("Start voice input", new Object[0]);
        this.f87397s.m86414R(EnumC17729e0.AI_IMAGE);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m84364s0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87395F;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87395F = null;
    }

    /* JADX INFO: renamed from: om.p$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

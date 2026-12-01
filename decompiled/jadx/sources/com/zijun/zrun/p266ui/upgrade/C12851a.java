package com.zijun.zrun.p266ui.upgrade;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import ca.C2159b;
import cm.C2271k1;
import co.C2524c;
import com.drake.net.exception.NetException;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.otasdk.model.ota.OTAEnd;
import com.jieli.otasdk.model.ota.OTAState;
import com.jieli.otasdk.model.ota.OTAWorking;
import com.qix.library.ota.BleManager;
import com.qix.library.ota.OTAManager;
import com.qix.library.ota.bluetooth.BluetoothHelper;
import com.qix.library.ota.bluetooth.OnBTEventCallback;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.qix.library.utils.FileUtils;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.upgrade.C12851a;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import jo.C15110n;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15552r;
import ma.C15935b;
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
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p278d8.C13028e;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p328fa.C13634a;
import p391ia.AbstractC14578c;
import p411ja.C14805a;
import p467lq.C15836a;
import p512oa.C16731a;
import p585ql.C17735g0;
import p585ql.C17738h0;
import p585ql.C17755n0;
import p585ql.C17762r;
import p585ql.C17765s0;
import p585ql.C17778z;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21304m0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12851a extends C1637f {

    /* JADX INFO: renamed from: Y */
    public static final a f72488Y = new a(null);

    /* JADX INFO: renamed from: A */
    public String f72489A;

    /* JADX INFO: renamed from: B */
    public Context f72490B;

    /* JADX INFO: renamed from: C */
    public UpdateManager f72491C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2058w<Float> f72492D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2041k0<Float> f72493E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2058w<String> f72494F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2041k0<String> f72495G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2058w<Integer> f72496H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2041k0<Integer> f72497I;

    /* JADX INFO: renamed from: J */
    public InterfaceC20820b2 f72498J;

    /* JADX INFO: renamed from: K */
    public boolean f72499K;

    /* JADX INFO: renamed from: L */
    public boolean f72500L;

    /* JADX INFO: renamed from: M */
    public boolean f72501M;

    /* JADX INFO: renamed from: N */
    public int f72502N;

    /* JADX INFO: renamed from: O */
    public InterfaceC20820b2 f72503O;

    /* JADX INFO: renamed from: P */
    public InterfaceC20820b2 f72504P;

    /* JADX INFO: renamed from: Q */
    public InterfaceC20820b2 f72505Q;

    /* JADX INFO: renamed from: R */
    public InterfaceC20820b2 f72506R;

    /* JADX INFO: renamed from: S */
    public InterfaceC20820b2 f72507S;

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<Integer> f72508T;

    /* JADX INFO: renamed from: U */
    public final InterfaceC2058w<c> f72509U;

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<c> f72510V;

    /* JADX INFO: renamed from: W */
    public final OnBTEventCallback f72511W;

    /* JADX INFO: renamed from: X */
    public final n f72512X;

    /* JADX INFO: renamed from: s */
    public final C1014a0<Integer> f72513s = new C1014a0<>();

    /* JADX INFO: renamed from: t */
    public final C1014a0<OTAState> f72514t = new C1014a0<>();

    /* JADX INFO: renamed from: u */
    public OTAManager f72515u;

    /* JADX INFO: renamed from: v */
    public BluetoothHelper f72516v;

    /* JADX INFO: renamed from: w */
    public boolean f72517w;

    /* JADX INFO: renamed from: x */
    public boolean f72518x;

    /* JADX INFO: renamed from: y */
    public boolean f72519y;

    /* JADX INFO: renamed from: z */
    public boolean f72520z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$b */
    public final class b implements IUpgradeCallback {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public static void m69495a(C12851a c12851a) {
            c12851a.m69464K0();
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onCancelOTA() {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("升级关闭！", new Object[0]);
            C12851a.this.f72517w = false;
            if (C12851a.this.f72518x) {
                C12851a.this.m69482c1(false, -1);
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onError(BaseError baseError) {
            baseError.getClass();
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80954b("升级错误：" + baseError, new Object[0]);
            C12851a.this.f72517w = false;
            C1014a0<OTAState> c1014a0M69470Q0 = C12851a.this.m69470Q0();
            OTAManager oTAManager = C12851a.this.f72515u;
            c1014a0M69470Q0.setValue(new OTAEnd(oTAManager != null ? oTAManager.getConnectedDevice() : null, baseError.getSubCode(), baseError.getMessage()));
            BluetoothHelper bluetoothHelper = C12851a.this.f72516v;
            if (bluetoothHelper != null) {
                OTAManager oTAManager2 = C12851a.this.f72515u;
                bluetoothHelper.disconnectDevice(oTAManager2 != null ? oTAManager2.getConnectedDevice() : null);
            }
            C12851a.this.m69488i1("升级错误 subCode=" + baseError.getSubCode());
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onNeedReconnect(String str, boolean z10) {
            BluetoothOTAConfigure bluetoothOption;
            boolean zIsUseReconnect = false;
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80956h("设备开始重连！置断点续刷标记", new Object[0]);
            C21275b0.f103086a.m99175p("forced_upgrade_flag", Boolean.TRUE);
            C17738h0.f90567a.m86475f(C12851a.this.m69487h1(), C12851a.this.f72489A);
            C12851a.this.m69474U0().setValue(1);
            C12851a.this.f72494F.setValue(C12851a.this.m69475V0(R.string.upgrade_jl_reconnecting));
            C12851a.this.m69485f1();
            OTAManager oTAManager = C12851a.this.f72515u;
            if (oTAManager != null && (bluetoothOption = oTAManager.getBluetoothOption()) != null) {
                zIsUseReconnect = bluetoothOption.isUseReconnect();
            }
            if (zIsUseReconnect) {
                C12851a.this.m69483d1(str, z10);
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onProgress(int i10, float f10) {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("升级进度：" + f10 + " 类型： " + i10, new Object[0]);
            C12851a.this.f72496H.setValue(1);
            C12851a.this.f72494F.setValue("");
            C12851a.this.f72492D.setValue(Float.valueOf(f10));
            C12851a.this.m69485f1();
            C1014a0<OTAState> c1014a0M69470Q0 = C12851a.this.m69470Q0();
            OTAManager oTAManager = C12851a.this.f72515u;
            c1014a0M69470Q0.setValue(new OTAWorking(oTAManager != null ? oTAManager.getConnectedDevice() : null, i10, f10));
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onStartOTA() {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("开始OTA升级", new Object[0]);
            C12851a.this.m69419B0();
            C12851a.this.f72502N = 0;
            C12851a.this.f72494F.setValue("");
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onStopOTA() {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("升级停止！", new Object[0]);
            C12851a.this.f72517w = false;
            C12851a.this.f72501M = true;
            BluetoothHelper bluetoothHelper = C12851a.this.f72516v;
            if (bluetoothHelper != null && bluetoothHelper.isConnected()) {
                Handler handler = new Handler(Looper.getMainLooper());
                final C12851a c12851a = C12851a.this;
                handler.postDelayed(new Runnable() { // from class: ln.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C12851a.b.m69495a(c12851a);
                    }
                }, 500L);
            }
            C21304m0 c21304m0 = C21304m0.f103168a;
            String str = C12851a.this.f72489A;
            c21304m0.m99246a(str != null ? new File(str) : null);
            C21275b0.f103086a.m99175p("forced_upgrade_flag", Boolean.FALSE);
            C17738h0.f90567a.m86473c();
            C17738h0.m86471d();
            C17755n0.f90816a.m86632q();
            C1014a0<OTAState> c1014a0M69470Q0 = C12851a.this.m69470Q0();
            OTAManager oTAManager = C12851a.this.f72515u;
            c1014a0M69470Q0.setValue(new OTAEnd(oTAManager != null ? oTAManager.getConnectedDevice() : null, 0, "升级完成"));
            C12851a.this.m69482c1(true, 2);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$downloadBin$1", m71961f = "UpgradeViewModel.kt", m71962l = {1050}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72534h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f72535i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f72536j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12851a f72537k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f72538l;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$d$a */
        public static final class a extends AbstractC14578c {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C12851a f72539d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12851a c12851a) {
                super(0L, 1, null);
                this.f72539d = c12851a;
            }

            @Override // p391ia.AbstractC14578c
            /* JADX INFO: renamed from: d */
            public void mo67912d(C13634a c13634a) {
                c13634a.getClass();
                C15836a.f84054a.m80962q(this.f72539d.m8338O()).mo80953a("升级文件下载进度：" + c13634a.m72708b(), new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$d$b */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Get$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72540h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f72541i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f72542j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f72543k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f72544l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72542j = str;
                this.f72543k = obj;
                this.f72544l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                b bVar = new b(this.f72542j, this.f72543k, this.f72544l, interfaceC2014e);
                bVar.f72541i = obj;
                return bVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72540h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f72541i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15940g c15940g = new C15940g();
                String str = this.f72542j;
                Object obj2 = this.f72543k;
                InterfaceC16567l interfaceC16567l = this.f72544l;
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
        public d(String str, C12851a c12851a, String str2, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72536j = str;
            this.f72537k = c12851a;
            this.f72538l = str2;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m69504j(C12851a c12851a, C15940g c15940g) {
            c15940g.m81386a(new a(c12851a));
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            d dVar = new d(this.f72536j, this.f72537k, this.f72538l, interfaceC2014e);
            dVar.f72535i = obj;
            return dVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f72535i;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72534h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String str = this.f72536j;
                final C12851a c12851a = this.f72537k;
                C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new b(str, null, new InterfaceC16567l() { // from class: ln.l
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C12851a.d.m69504j(c12851a, (C15940g) obj2);
                    }
                }, null), 2, null));
                this.f72535i = C13441l.m71974a(interfaceC20877n0);
                this.f72534h = 1;
                obj = c14805a.mo76751o0(this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            File file = (File) obj;
            C15836a.f84054a.m80962q(this.f72537k.m8338O()).mo80953a("升级文件下载成功：" + file.getPath(), new Object[0]);
            this.f72537k.m69492n1(file, this.f72538l);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$fetchOTAInfo$1", m71961f = "UpgradeViewModel.kt", m71962l = {333, 347}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f72545h;

        /* JADX INFO: renamed from: i */
        public Object f72546i;

        /* JADX INFO: renamed from: j */
        public Object f72547j;

        /* JADX INFO: renamed from: k */
        public int f72548k;

        /* JADX INFO: renamed from: l */
        public int f72549l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f72550m;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f72552o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ String f72553p;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$e$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C2271k1>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72554h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f72555i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f72556j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f72557k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f72558l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72556j = str;
                this.f72557k = obj;
                this.f72558l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f72556j, this.f72557k, this.f72558l, interfaceC2014e);
                aVar.f72555i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C2271k1> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72554h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f72555i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f72556j;
                Object obj2 = this.f72557k;
                InterfaceC16567l interfaceC16567l = this.f72558l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(C2271k1.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(C2271k1.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (C2271k1) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.UpgradeInfoModel");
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
        public e(String str, String str2, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72552o = str;
            this.f72553p = str2;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m69505j(List list, C15935b c15935b) {
            c15935b.m81402r("Content-type", "application/json");
            C20232n[] c20232nArr = (C20232n[]) list.toArray(new C20232n[0]);
            c15935b.m81409C((C20232n[]) Arrays.copyOf(c20232nArr, c20232nArr.length));
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            e eVar = C12851a.this.new e(this.f72552o, this.f72553p, interfaceC2014e);
            eVar.f72550m = obj;
            return eVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x01fc, code lost:
        
            if (r2 == r1) goto L56;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            List listM97725l;
            String str2;
            Object objM86982h;
            String str3;
            int i10;
            Object objMo76751o0;
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f72550m;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.f72549l;
            if (i11 != 0) {
                if (i11 == 1) {
                    int i12 = this.f72548k;
                    String str4 = (String) this.f72545h;
                    C20234p.m95621b(obj);
                    objM86982h = obj;
                    i10 = i12;
                    str3 = str4;
                } else {
                    if (i11 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    objMo76751o0 = obj;
                }
                C2271k1 c2271k1 = (C2271k1) objMo76751o0;
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C12851a.this.m8338O()).mo80953a("获取升级信息成功（type=" + this.f72552o + "）：" + c2271k1, new Object[0]);
                String strM9493a = c2271k1.m9489a().m9493a();
                String strM9497e = c2271k1.m9489a().m9497e();
                C17755n0.f90816a.m86639x(strM9493a, strM9497e, this.f72552o, c2271k1.m9489a().m9494b(), c2271k1.m9489a().m9495c(), c2271k1.m9489a().m9496d());
                int length = strM9493a.length();
                C12851a c12851a = C12851a.this;
                if (length > 0) {
                    c12851a.f72509U.setValue(new c.C21685c(strM9493a, strM9497e, c2271k1.m9489a().m9494b(), this.f72552o, c2271k1.m9489a().m9495c(), c2271k1.m9489a().m9496d(), 0L, 64, null));
                    aVar.m80962q(C12851a.this.m8338O()).mo80956h("发现新版本（type=" + this.f72552o + "）：" + strM9497e + ", 下载地址：" + strM9493a, new Object[0]);
                } else {
                    c12851a.f72509U.setValue(c.e.f72532a);
                    aVar.m80962q(C12851a.this.m8338O()).mo80956h("当前已是最新版本（type=" + this.f72552o + "）", new Object[0]);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            C21275b0 c21275b0 = C21275b0.f103086a;
            int iM99171i = c21275b0.m99171i("device_serial_num", -1);
            if (iM99171i == -1) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80954b("固件信息获取失败！适配号缺失", new Object[0]);
                C12851a.this.f72509U.setValue(new c.a("设备信息不完整"));
                return C20221e0.f100007a;
            }
            if (C15526s.m79938b(this.f72552o, "UI")) {
                String strM99174n = c21275b0.m99174n("device_ui_version", "");
                str = strM99174n != null ? strM99174n : "";
                if (str.length() == 0) {
                    C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80954b("UI 版本为空，无法检查 UI 升级", new Object[0]);
                    C12851a.this.f72509U.setValue(new c.a("UI 版本为空"));
                    return C20221e0.f100007a;
                }
                str2 = str;
            } else {
                String strM99174n2 = c21275b0.m99174n("device_firmware_version", "");
                str = strM99174n2 != null ? strM99174n2 : "";
                List<String> listM93977i = new C19626o("\\.").m93977i(str, 0);
                if (!listM93977i.isEmpty()) {
                    ListIterator<String> listIterator = listM93977i.listIterator(listM93977i.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listM97725l = C20803r.m97725l();
                            break;
                        }
                        if (listIterator.previous().length() != 0) {
                            listM97725l = C20771a0.m97557w0(listM93977i, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listM97725l = C20803r.m97725l();
                    break;
                }
                String[] strArr = (String[]) listM97725l.toArray(new String[0]);
                if (str.length() == 0 || strArr.length <= 3) {
                    C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80954b("固件信息获取失败！参数不完整: ".concat(str), new Object[0]);
                    C12851a.this.f72509U.setValue(new c.a("设备信息不完整"));
                    return C20221e0.f100007a;
                }
                str2 = strArr[1] + "." + strArr[2] + "." + strArr[3];
            }
            C17765s0 c17765s0 = C17765s0.f91478a;
            this.f72550m = interfaceC20877n0;
            this.f72545h = str2;
            this.f72548k = iM99171i;
            this.f72549l = 1;
            objM86982h = c17765s0.m86982h(iM99171i, str2, this);
            if (objM86982h != objM10689f) {
                str3 = str2;
                i10 = iM99171i;
            }
            return objM10689f;
            String str5 = (String) objM86982h;
            final List listM97730q = C20803r.m97730q(C20238t.m95628a("model", str5), C20238t.m95628a("type", this.f72552o), C20238t.m95628a("version", str3));
            if (C15526s.m79938b(this.f72552o, "OTA")) {
                listM97730q.add(C20238t.m95628a("appversion", "2.9.9"));
            }
            C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://www.zgntec.com/hy-cloud/app/" + this.f72553p + "/upgrade", null, new InterfaceC16567l() { // from class: ln.m
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return C12851a.e.m69505j(listM97730q, (C15935b) obj2);
                }
            }, null), 2, null));
            this.f72550m = C13441l.m71974a(interfaceC20877n0);
            this.f72545h = C13441l.m71974a(str3);
            this.f72546i = C13441l.m71974a(str5);
            this.f72547j = C13441l.m71974a(listM97730q);
            this.f72548k = i10;
            this.f72549l = 2;
            objMo76751o0 = c14805a.mo76751o0(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$f */
    public static final class f extends OnBTEventCallback {
        public f() {
        }

        /* JADX INFO: renamed from: a */
        public static void m69506a(C12851a c12851a) {
            String str = c12851a.f72489A;
            if (str != null && new File(str).exists()) {
                c12851a.m69491m1(str);
                return;
            }
            C15836a.f84054a.m80962q(c12851a.m8338O()).mo80954b("ufw 文件不存在，无法刷写：" + str, new Object[0]);
            if (c12851a.f72518x) {
                c12851a.m69482c1(false, 3);
            }
        }

        @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
        public void onBleMtuChange(BluetoothDevice bluetoothDevice, int i10, int i11) {
            super.onBleMtuChange(bluetoothDevice, i10, i11);
        }

        @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
        public void onDeviceConnection(BluetoothDevice bluetoothDevice, int i10, int i11) {
            super.onDeviceConnection(bluetoothDevice, i10, i11);
            if (i11 == 2 && C12851a.this.f72517w) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("OTA 设备连接成功，8s 后开始刷写", new Object[0]);
                C12851a.this.f72519y = true;
                C12851a.this.f72494F.setValue(C12851a.this.m69475V0(R.string.upgrade_jl_preparing));
                Handler handler = new Handler(Looper.getMainLooper());
                final C12851a c12851a = C12851a.this;
                handler.postDelayed(new Runnable() { // from class: ln.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        C12851a.f.m69506a(c12851a);
                    }
                }, 8000L);
                return;
            }
            if (i11 == 0) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("OTA 设备已断开！", new Object[0]);
                if (C12851a.this.f72518x && !C12851a.this.f72501M && C12851a.this.f72519y) {
                    C12851a.this.m69488i1("OTA 设备断开");
                }
            }
        }

        @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
        public void onReceiveData(BluetoothDevice bluetoothDevice, int i10, UUID uuid, byte[] bArr) {
            super.onReceiveData(bluetoothDevice, i10, uuid, bArr);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$resetUpgradeTimeoutTimer$1", m71961f = "UpgradeViewModel.kt", m71962l = {680}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72560h;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72560h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f72560h = 1;
                if (C20917x0.m98062a(60000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (((Number) C12851a.this.f72496H.getValue()).intValue() == 0 || ((Number) C12851a.this.f72496H.getValue()).intValue() == 1) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80959n("升级进度超时！60秒内无进度更新", new Object[0]);
                InterfaceC20820b2 interfaceC20820b2 = C12851a.this.f72505Q;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                C17778z.f91519a.m86991c("ota");
                C12851a.this.f72496H.setValue(C13431b.m71958e(4));
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$scheduleAutoReconnect$1", m71961f = "UpgradeViewModel.kt", m71962l = {519}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72562h;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72562h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f72562h = 1;
                    if (C20917x0.m98062a(2000L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C12851a.this.f72500L = false;
                C12851a.this.f72519y = false;
                C12851a.this.f72499K = false;
                C12851a c12851a = C12851a.this;
                c12851a.m69461G0(c12851a.m69487h1(), true);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("自动重连协程被取消: " + e10.getMessage(), new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$startConnectionTimeout$1", m71961f = "UpgradeViewModel.kt", m71962l = {560}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72564h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72564h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f72564h = 1;
                    if (C20917x0.m98062a(70000L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                if (C12851a.this.f72499K) {
                    C12851a.this.m69481b1();
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("连接超时监测协程被取消或发生异常: " + e10.getMessage(), new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$startEnterModeTimeout$1", m71961f = "UpgradeViewModel.kt", m71962l = {444}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72566h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72566h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f72566h = 1;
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
            if (C12851a.this.f72518x && !C12851a.this.f72519y && !C12851a.this.f72520z) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80959n("0x84 进升级模式 15s 未响应，引导手动进升级模式", new Object[0]);
                C12851a.this.f72494F.setValue(C12851a.this.m69475V0(R.string.upgrade_jl_manual_enter));
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$startJlProgressTimeout$1", m71961f = "UpgradeViewModel.kt", m71962l = {486}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72568h;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72568h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f72568h = 1;
                if (C20917x0.m98062a(60000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (C12851a.this.f72518x && (((Number) C12851a.this.f72496H.getValue()).intValue() == 0 || ((Number) C12851a.this.f72496H.getValue()).intValue() == 1)) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80959n("JL 升级进度超时！60秒内无进度更新", new Object[0]);
                C12851a.this.m69482c1(false, 4);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$startUpgradeMonitors$1", m71961f = "UpgradeViewModel.kt", m71962l = {649}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72570h;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72570h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f72570h = 1;
                if (C20917x0.m98062a(60000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (((Number) C12851a.this.f72496H.getValue()).intValue() == 0 || ((Number) C12851a.this.f72496H.getValue()).intValue() == 1) {
                C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80959n("升级进度超时！60秒内无进度更新", new Object[0]);
                InterfaceC20820b2 interfaceC20820b2 = C12851a.this.f72505Q;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                C17778z.f91519a.m86991c("ota");
                C12851a.this.f72496H.setValue(C13431b.m71958e(4));
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$startUpgradeMonitors$2", m71961f = "UpgradeViewModel.kt", m71962l = {659}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72572h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12851a f72574a;

            public a(C12851a c12851a) {
                this.f72574a = c12851a;
            }

            /* JADX INFO: renamed from: a */
            public final Object m69507a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (i10 == C17762r.f90892k1.m86963f() && (((Number) this.f72574a.f72496H.getValue()).intValue() == 0 || ((Number) this.f72574a.f72496H.getValue()).intValue() == 1)) {
                    C15836a.f84054a.m80962q(this.f72574a.m8338O()).mo80959n("升级过程中设备蓝牙断开连接", new Object[0]);
                    InterfaceC20820b2 interfaceC20820b2 = this.f72574a.f72504P;
                    if (interfaceC20820b2 != null) {
                        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                    }
                    C17778z.f91519a.m86991c("ota");
                    this.f72574a.f72496H.setValue(C13431b.m71958e(5));
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m69507a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72572h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C12851a.this);
                this.f72572h = 1;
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$n */
    public static final class n implements UpdateListener {
        public n() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("固件升级进度：" + f10, new Object[0]);
            C12851a.this.f72496H.setValue(1);
            C12851a.this.f72492D.setValue(Float.valueOf(f10));
            C12851a.this.m69486g1();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("onResponseUpdateRequest: state = " + i10, new Object[0]);
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("updateType = " + i10 + ", version = " + str + ", size = " + i11, new Object[0]);
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80953a("固件升级完成!", new Object[0]);
            C17755n0.f90816a.m86633r();
            C12851a.this.m69459D0();
            C17778z.f91519a.m86991c("ota");
            C12851a.this.f72496H.setValue(2);
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C15836a.f84054a.m80962q(C12851a.this.m8338O()).mo80954b("固件升级错误!", new Object[0]);
            C12851a.this.m69459D0();
            C17778z.f91519a.m86991c("ota");
            C12851a.this.f72496H.setValue(3);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeViewModel$watchMainBleDisconnect$1", m71961f = "UpgradeViewModel.kt", m71962l = {465}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72576h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$o$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12851a f72578a;

            public a(C12851a c12851a) {
                this.f72578a = c12851a;
            }

            /* JADX INFO: renamed from: a */
            public final Object m69508a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C17762r.a aVar = C17762r.f90892k1;
                if (i10 == aVar.m86963f() && this.f72578a.f72518x && !this.f72578a.f72519y && !this.f72578a.f72520z) {
                    this.f72578a.f72520z = true;
                    this.f72578a.m69458C0();
                    C15836a.f84054a.m80962q(this.f72578a.m8338O()).mo80956h("设备已断开主 BLE（进入升级模式），准备连接 OTA 设备", new Object[0]);
                    this.f72578a.f72494F.setValue(this.f72578a.m69475V0(R.string.upgrade_jl_connecting));
                    aVar.m86958a().m86945w4();
                    C12851a c12851a = this.f72578a;
                    C12851a.m69421H0(c12851a, c12851a.m69487h1(), false, 2, null);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m69508a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12851a.this.new o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72576h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C12851a.this);
                this.f72576h = 1;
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

    public C12851a() {
        InterfaceC2058w<Float> interfaceC2058wM8759a = C2045m0.m8759a(Float.valueOf(LlmConfig.TEMPERATURE_MIN));
        this.f72492D = interfaceC2058wM8759a;
        this.f72493E = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<String> interfaceC2058wM8759a2 = C2045m0.m8759a("");
        this.f72494F = interfaceC2058wM8759a2;
        this.f72495G = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Integer> interfaceC2058wM8759a3 = C2045m0.m8759a(-1);
        this.f72496H = interfaceC2058wM8759a3;
        this.f72497I = C2030f.m8696b(interfaceC2058wM8759a3);
        this.f72508T = C2030f.m8692F(C17762r.f90892k1.m86958a().m86775D1(), C1064x0.m5375a(this), InterfaceC2033g0.f9327a.m8727d(), 0);
        InterfaceC2058w<c> interfaceC2058wM8759a4 = C2045m0.m8759a(c.d.f72531a);
        this.f72509U = interfaceC2058wM8759a4;
        this.f72510V = C2030f.m8696b(interfaceC2058wM8759a4);
        this.f72511W = new f();
        this.f72512X = new n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public final void m69419B0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72498J;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72498J = null;
        if (this.f72499K) {
            this.f72499K = false;
            C15836a.f84054a.m80962q(m8338O()).mo80953a("连接超时监测器已取消", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ void m69420F0(C12851a c12851a, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "OTA";
        }
        c12851a.m69460E0(str, str2);
    }

    /* JADX INFO: renamed from: H0 */
    public static /* synthetic */ void m69421H0(C12851a c12851a, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        c12851a.m69461G0(str, z10);
    }

    /* JADX INFO: renamed from: R */
    public static void m69422R(C12851a c12851a, String str, boolean z10) {
        try {
            BluetoothHelper bluetoothHelper = c12851a.f72516v;
            if (bluetoothHelper != null) {
                bluetoothHelper.reconnectDevice(str, z10);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c12851a.m8338O()).mo80955c(e10, "连接 OTA 设备异常", new Object[0]);
            if (c12851a.f72518x) {
                c12851a.m69482c1(false, 3);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m69423S(C12851a c12851a, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        c12851a.f72496H.setValue(3);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m69424T(C12851a c12851a, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c12851a.m8338O()).mo80955c(th2, "检查更新失败", new Object[0]);
        InterfaceC2058w<c> interfaceC2058w = c12851a.f72509U;
        String message = th2.getMessage();
        if (message == null) {
            message = "网络请求失败";
        }
        interfaceC2058w.setValue(new c.a(message));
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static C20221e0 m69425U(C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j1 */
    private final void m69441j1() {
        m69419B0();
        this.f72499K = true;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("连接超时监测器已启动，70秒后超时", new Object[0]);
        this.f72498J = C20852i.m97865d(C1064x0.m5375a(this), null, null, new i(null), 3, null);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m69458C0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72506R;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72506R = null;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m69459D0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72504P;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72504P = null;
        InterfaceC20820b2 interfaceC20820b3 = this.f72505Q;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        this.f72505Q = null;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("升级保护监测器已取消", new Object[0]);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m69460E0(String str, String str2) {
        String string;
        String string2;
        str.getClass();
        str2.getClass();
        if (!m69479Z0()) {
            InterfaceC2058w<c> interfaceC2058w = this.f72509U;
            Context context = this.f72490B;
            if (context == null || (string2 = context.getString(R.string.upgrade_network_unavailable)) == null) {
                string2 = "Network unavailable";
            }
            interfaceC2058w.setValue(new c.f(string2));
            C15836a.f84054a.m80962q(m8338O()).mo80959n("前置校验失败：网络不可用", new Object[0]);
            return;
        }
        int iM86805M1 = C17762r.f90892k1.m86958a().m86805M1();
        if (iM86805M1 >= 30) {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("前置校验通过：网络可用，电量 " + iM86805M1 + "%", new Object[0]);
            m69468O0(str, str2);
            return;
        }
        InterfaceC2058w<c> interfaceC2058w2 = this.f72509U;
        Context context2 = this.f72490B;
        if (context2 == null || (string = context2.getString(R.string.upgrade_battery_low)) == null) {
            string = "Battery too low";
        }
        interfaceC2058w2.setValue(new c.f(string));
        C15836a.f84054a.m80962q(m8338O()).mo80959n("前置校验失败：设备电量不足 (" + iM86805M1 + "% < 30%)", new Object[0]);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m69461G0(final String str, final boolean z10) {
        if (str == null || str.length() == 0) {
            C15836a.f84054a.m80962q(m8338O()).mo80954b("连接 OTA 设备失败：MAC 为空", new Object[0]);
            if (this.f72518x) {
                m69482c1(false, 3);
                return;
            }
            return;
        }
        if (m69466M0()) {
            this.f72517w = true;
            this.f72513s.setValue(0);
            m69441j1();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ln.i
                @Override // java.lang.Runnable
                public final void run() {
                    C12851a.m69422R(this.f84044a, str, z10);
                }
            }, 5000L);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m69462I0(String str) {
        C17735g0.a aVarM86465a = C17735g0.f90564a.m86465a(str);
        if (aVarM86465a == null) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("MAC+1 兜底失败：主 MAC 非法（" + str + "）", new Object[0]);
            if (this.f72518x) {
                m69482c1(false, 3);
                return;
            }
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80956h("MAC+1 兜底回连 OTA 设备：" + str + " → " + aVarM86465a.m86467a(), new Object[0]);
        m69461G0(aVarM86465a.m86467a(), aVarM86465a.m86468b());
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m69463J0() {
        Context context = this.f72490B;
        if (context == null) {
            return false;
        }
        File fileM99247b = C21304m0.f103168a.m99247b(context);
        if (fileM99247b == null) {
            C15836a.f84054a.m80962q(m8338O()).mo80954b("断点续刷失败：ufw 文件不存在", new Object[0]);
            return false;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80956h("发起断点续刷：" + fileM99247b.getAbsolutePath(), new Object[0]);
        C17738h0.m86471d();
        this.f72489A = fileM99247b.getAbsolutePath();
        this.f72518x = true;
        this.f72519y = false;
        this.f72520z = false;
        this.f72500L = false;
        this.f72501M = false;
        this.f72502N = 0;
        if (!m69466M0()) {
            return false;
        }
        this.f72496H.setValue(0);
        this.f72494F.setValue(m69475V0(R.string.upgrade_jl_reconnecting));
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86934u1(false);
        aVar.m86958a().m86945w4();
        m69421H0(this, m69487h1(), false, 2, null);
        return true;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m69464K0() {
        BluetoothDevice connectedDevice;
        BluetoothHelper bluetoothHelper;
        m69419B0();
        BluetoothHelper bluetoothHelper2 = this.f72516v;
        if (bluetoothHelper2 == null || (connectedDevice = bluetoothHelper2.getConnectedDevice()) == null || (bluetoothHelper = this.f72516v) == null) {
            return;
        }
        bluetoothHelper.disconnectDevice(connectedDevice);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m69465L0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f72492D.setValue(Float.valueOf(LlmConfig.TEMPERATURE_MIN));
        this.f72494F.setValue("");
        C1054s0.m5352b(this, null, new d(str, this, str2, null), 1, null).m83781e(new InterfaceC16571p() { // from class: ln.g
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12851a.m69423S(this.f84043a, (C16731a) obj, (Throwable) obj2);
            }
        }).m83783j(new InterfaceC16571p() { // from class: ln.h
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12851a.m69425U((C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m69466M0() {
        if (this.f72515u != null) {
            return true;
        }
        Context context = this.f72490B;
        if (context == null) {
            return false;
        }
        BleManager.getInstance().init(context);
        this.f72515u = new OTAManager(context);
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m69467N0(String str) {
        C15836a.f84054a.m80962q(m8338O()).mo80956h("进入新杰理 OTA 流程：" + str, new Object[0]);
        this.f72489A = str;
        this.f72518x = true;
        this.f72519y = false;
        this.f72520z = false;
        this.f72500L = false;
        this.f72501M = false;
        this.f72502N = 0;
        C17738h0.f90567a.m86475f(m69487h1(), str);
        boolean zM69466M0 = m69466M0();
        InterfaceC2058w<Integer> interfaceC2058w = this.f72496H;
        if (!zM69466M0) {
            interfaceC2058w.setValue(3);
            return;
        }
        interfaceC2058w.setValue(0);
        this.f72492D.setValue(Float.valueOf(LlmConfig.TEMPERATURE_MIN));
        m69494p1();
        if (m69478Y0()) {
            C17762r.f90892k1.m86958a().m86934u1(false);
            this.f72494F.setValue(m69475V0(R.string.upgrade_jl_manual_enter));
        } else {
            C17762r.f90892k1.m86958a().m86934u1(true);
            this.f72494F.setValue(m69475V0(R.string.upgrade_jl_waiting_mode));
            m69489k1();
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final void m69468O0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f72509U.setValue(c.b.f72523a);
        C1054s0.m5352b(this, null, new e(str2, str, null), 1, null).m83781e(new InterfaceC16571p() { // from class: ln.j
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12851a.m69424T(this.f84047a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: P0 */
    public final InterfaceC2041k0<c> m69469P0() {
        return this.f72510V;
    }

    /* JADX INFO: renamed from: Q0 */
    public final C1014a0<OTAState> m69470Q0() {
        return this.f72514t;
    }

    /* JADX INFO: renamed from: R0 */
    public final InterfaceC2041k0<String> m69471R0() {
        return this.f72495G;
    }

    /* JADX INFO: renamed from: S0 */
    public final InterfaceC2041k0<Float> m69472S0() {
        return this.f72493E;
    }

    /* JADX INFO: renamed from: T0 */
    public final InterfaceC2041k0<Integer> m69473T0() {
        return this.f72497I;
    }

    /* JADX INFO: renamed from: U0 */
    public final C1014a0<Integer> m69474U0() {
        return this.f72513s;
    }

    /* JADX INFO: renamed from: V0 */
    public final String m69475V0(int i10) {
        String string;
        Context context = this.f72490B;
        return (context == null || (string = context.getString(i10)) == null) ? "" : string;
    }

    /* JADX INFO: renamed from: W0 */
    public final boolean m69476W0() {
        Context context = this.f72490B;
        return (context == null || !C21275b0.f103086a.m99167a("forced_upgrade_flag", false) || C21304m0.f103168a.m99247b(context) == null) ? false : true;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m69477X0(Context context) {
        context.getClass();
        this.f72490B = context.getApplicationContext();
        BluetoothHelper companion = BluetoothHelper.Companion.getInstance();
        this.f72516v = companion;
        companion.getClass();
        companion.registerCallback(this.f72511W);
        this.f72491C = UpdateManager.getInstance();
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m69478Y0() {
        List listM97725l;
        int i10;
        C21275b0 c21275b0 = C21275b0.f103086a;
        int iM99171i = c21275b0.m99171i("device_serial_num", -1);
        String strM99174n = c21275b0.m99174n("device_firmware_version", "");
        List<String> listM93977i = new C19626o("\\.").m93977i(strM99174n != null ? strM99174n : "", 0);
        if (!listM93977i.isEmpty()) {
            ListIterator<String> listIterator = listM93977i.listIterator(listM93977i.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listM97725l = C20803r.m97725l();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listM97725l = C20771a0.m97557w0(listM93977i, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listM97725l = C20803r.m97725l();
            break;
        }
        if (listM97725l.size() == 4) {
            try {
                Object obj = listM97725l.get(1);
                Object obj2 = listM97725l.get(2);
                Object obj3 = listM97725l.get(3);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(obj);
                sb2.append(obj2);
                sb2.append(obj3);
                i10 = Integer.parseInt(sb2.toString());
            } catch (NumberFormatException unused) {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("老设备判定：serial=" + iM99171i + ", versionCode=" + i10, new Object[0]);
        return iM99171i == 196 && i10 <= 124;
    }

    /* JADX INFO: renamed from: Z0 */
    public final boolean m69479Z0() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            Context context = this.f72490B;
            Object systemService = context != null ? context.getSystemService("connectivity") : null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m69480a1() {
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        return bArrM99168c.length >= 5 && C21328y0.f103277a.m99412h(bArrM99168c, 37) == 1;
    }

    /* JADX INFO: renamed from: b1 */
    public final void m69481b1() {
        if (this.f72499K) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80959n("连接超时！70秒内未收到OTA开始回调", new Object[0]);
            if (this.f72518x && !this.f72500L) {
                this.f72500L = true;
                String strM69487h1 = m69487h1();
                if (strM69487h1 != null && strM69487h1.length() != 0) {
                    aVar.m80962q(m8338O()).mo80959n("官方回连超时，降级 MAC+1 兜底重连（基准 " + strM69487h1 + "）", new Object[0]);
                    m69462I0(strM69487h1);
                    return;
                }
            }
            this.f72499K = false;
            this.f72517w = false;
            try {
                BluetoothHelper bluetoothHelper = this.f72516v;
                BluetoothDevice connectedDevice = bluetoothHelper != null ? bluetoothHelper.getConnectedDevice() : null;
                if (connectedDevice != null) {
                    BluetoothHelper bluetoothHelper2 = this.f72516v;
                    if (bluetoothHelper2 != null) {
                        bluetoothHelper2.disconnectDevice(connectedDevice);
                    }
                    aVar.m80962q(m8338O()).mo80953a("超时后已断开设备连接", new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "断开设备连接时发生异常", new Object[0]);
            }
            if (this.f72518x) {
                m69488i1("连接超时");
            } else {
                this.f72513s.postValue(-1);
            }
            C15836a.f84054a.m80962q(m8338O()).mo80956h("连接超时处理完成", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final void m69482c1(boolean z10, int i10) {
        this.f72518x = false;
        InterfaceC20820b2 interfaceC20820b2 = this.f72503O;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        m69458C0();
        InterfaceC20820b2 interfaceC20820b3 = this.f72507S;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b4 = this.f72504P;
        if (interfaceC20820b4 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b4, null, 1, null);
        }
        C17762r.f90892k1.m86958a().m86938v1();
        this.f72496H.setValue(Integer.valueOf(i10));
        if (z10) {
            this.f72494F.setValue("");
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m69483d1(String str, boolean z10) {
        m69462I0(str);
    }

    /* JADX INFO: renamed from: e1 */
    public final void m69484e1() {
        m69419B0();
        m69458C0();
        InterfaceC20820b2 interfaceC20820b2 = this.f72507S;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72507S = null;
        BluetoothHelper bluetoothHelper = this.f72516v;
        if (bluetoothHelper != null) {
            bluetoothHelper.unregisterCallback(this.f72511W);
        }
        m69464K0();
        OTAManager oTAManager = this.f72515u;
        if (oTAManager != null) {
            oTAManager.release();
        }
        this.f72515u = null;
        if (this.f72518x) {
            C15836a.f84054a.m80962q(m8338O()).mo80956h("页面销毁，退出 JL OTA 流程并恢复主链路回连", new Object[0]);
            m69482c1(false, -1);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m69485f1() {
        m69490l1();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m69486g1() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72504P;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72504P = C20852i.m97865d(C1064x0.m5375a(this), null, null, new g(null), 3, null);
    }

    /* JADX INFO: renamed from: h1 */
    public final String m69487h1() {
        C17738h0 c17738h0 = C17738h0.f90567a;
        Context context = this.f72490B;
        if (context == null) {
            return null;
        }
        C17738h0.a aVarM86474e = c17738h0.m86474e(context);
        if (aVarM86474e != null) {
            return aVarM86474e.m86476a();
        }
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("device_adv_mac", null);
        return (strM99174n == null || strM99174n.length() == 0) ? c21275b0.m99174n("device_mac", null) : strM99174n;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m69488i1(String str) {
        if (!this.f72518x || this.f72501M) {
            return;
        }
        int i10 = this.f72502N + 1;
        this.f72502N = i10;
        if (i10 > 10) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("自动重连已达上限（10 轮），按失败收尾：" + str, new Object[0]);
            m69482c1(false, 3);
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80959n("刷写中断（" + str + "），2s 后自动重连（第 " + this.f72502N + "/10 轮）", new Object[0]);
        this.f72494F.setValue(m69475V0(R.string.upgrade_jl_reconnecting));
        InterfaceC20820b2 interfaceC20820b2 = this.f72503O;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72503O = C20852i.m97865d(C1064x0.m5375a(this), null, null, new h(null), 3, null);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m69489k1() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72506R;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72506R = C20852i.m97865d(C1064x0.m5375a(this), null, null, new j(null), 3, null);
    }

    /* JADX INFO: renamed from: l1 */
    public final void m69490l1() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72504P;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72504P = C20852i.m97865d(C1064x0.m5375a(this), null, null, new k(null), 3, null);
    }

    /* JADX INFO: renamed from: m1 */
    public final void m69491m1(String str) {
        OTAManager oTAManager = this.f72515u;
        if (oTAManager == null || oTAManager.isOTA()) {
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("开始升级：" + str, new Object[0]);
        m69490l1();
        BluetoothOTAConfigure bluetoothOption = oTAManager.getBluetoothOption();
        if (bluetoothOption != null) {
            bluetoothOption.setFirmwareFilePath(str);
        }
        oTAManager.startOTA(new b());
    }

    /* JADX INFO: renamed from: n1 */
    public final void m69492n1(File file, String str) {
        file.getClass();
        str.getClass();
        if (!m69480a1()) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80956h("Bit37=0，走旧链路 UpdateManager 推送", new Object[0]);
            if (!C17778z.f91519a.m86992d("ota")) {
                aVar.m80962q(m8338O()).mo80959n("固件升级放弃：升级通道被占用（表盘/语音传输中），请稍后重试", new Object[0]);
                this.f72496H.setValue(3);
                return;
            }
            byte[] file2 = FileUtils.readFile(file);
            UpdateManager updateManager = this.f72491C;
            if (updateManager != null) {
                updateManager.init(this.f72512X, true);
            }
            UpdateManager updateManager2 = this.f72491C;
            if (updateManager2 != null) {
                updateManager2.startUpdate(file2);
            }
            this.f72496H.setValue(0);
            m69493o1();
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80956h("Bit37=1，走新杰理 OTA 链路（type=" + str + "）", new Object[0]);
        Context context = this.f72490B;
        if (context == null) {
            this.f72496H.setValue(3);
            return;
        }
        File fileM99248c = C21304m0.f103168a.m99248c(context, str);
        try {
            C15110n.m78131v(file, fileM99248c, true, 0, 4, null);
            String absolutePath = fileM99248c.getAbsolutePath();
            absolutePath.getClass();
            m69467N0(absolutePath);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "拷贝 ufw 到固定路径失败", new Object[0]);
            this.f72496H.setValue(3);
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m69493o1() {
        m69459D0();
        this.f72504P = C20852i.m97865d(C1064x0.m5375a(this), null, null, new l(null), 3, null);
        this.f72505Q = C20852i.m97865d(C1064x0.m5375a(this), null, null, new m(null), 3, null);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("升级保护监测器已启动", new Object[0]);
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        m69459D0();
        m69458C0();
        InterfaceC20820b2 interfaceC20820b2 = this.f72507S;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        if (this.f72518x) {
            this.f72518x = false;
            C17762r.f90892k1.m86958a().m86938v1();
        }
        OTAManager oTAManager = this.f72515u;
        if (oTAManager != null) {
            oTAManager.release();
        }
        this.f72515u = null;
        super.onCleared();
        UpdateManager updateManager = this.f72491C;
        if (updateManager != null) {
            updateManager.close();
        }
        C17778z.f91519a.m86991c("ota");
    }

    /* JADX INFO: renamed from: p1 */
    public final void m69494p1() {
        InterfaceC20820b2 interfaceC20820b2 = this.f72507S;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f72507S = C20852i.m97865d(C1064x0.m5375a(this), null, null, new o(null), 3, null);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c$a */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            public final String f72522a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(null);
                str.getClass();
                this.f72522a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m69496a() {
                return this.f72522a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && C15526s.m79938b(this.f72522a, ((a) obj).f72522a);
            }

            public int hashCode() {
                return this.f72522a.hashCode();
            }

            public String toString() {
                return "CheckFailed(errorMsg=" + this.f72522a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c$b */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f72523a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c$d */
        public static final class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f72531a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c$e */
        public static final class e extends c {

            /* JADX INFO: renamed from: a */
            public static final e f72532a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c$f */
        public static final class f extends c {

            /* JADX INFO: renamed from: a */
            public final String f72533a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(null);
                str.getClass();
                this.f72533a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m69503a() {
                return this.f72533a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && C15526s.m79938b(this.f72533a, ((f) obj).f72533a);
            }

            public int hashCode() {
                return this.f72533a.hashCode();
            }

            public String toString() {
                return "PreconditionFailed(message=" + this.f72533a + ")";
            }
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.a$c$c, reason: collision with other inner class name */
        public static final class C21685c extends c {

            /* JADX INFO: renamed from: a */
            public final String f72524a;

            /* JADX INFO: renamed from: b */
            public final String f72525b;

            /* JADX INFO: renamed from: c */
            public final int f72526c;

            /* JADX INFO: renamed from: d */
            public final String f72527d;

            /* JADX INFO: renamed from: e */
            public final String f72528e;

            /* JADX INFO: renamed from: f */
            public final String f72529f;

            /* JADX INFO: renamed from: g */
            public final long f72530g;

            public /* synthetic */ C21685c(String str, String str2, int i10, String str3, String str4, String str5, long j10, int i11, C15509j c15509j) {
                this(str, str2, (i11 & 4) != 0 ? 1 : i10, (i11 & 8) != 0 ? "OTA" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "1" : str5, (i11 & 64) != 0 ? System.nanoTime() : j10);
            }

            /* JADX INFO: renamed from: a */
            public final String m69497a() {
                return this.f72524a;
            }

            /* JADX INFO: renamed from: b */
            public final int m69498b() {
                return this.f72526c;
            }

            /* JADX INFO: renamed from: c */
            public final String m69499c() {
                return this.f72527d;
            }

            /* JADX INFO: renamed from: d */
            public final String m69500d() {
                return this.f72528e;
            }

            /* JADX INFO: renamed from: e */
            public final String m69501e() {
                return this.f72529f;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C21685c)) {
                    return false;
                }
                C21685c c21685c = (C21685c) obj;
                return C15526s.m79938b(this.f72524a, c21685c.f72524a) && C15526s.m79938b(this.f72525b, c21685c.f72525b) && this.f72526c == c21685c.f72526c && C15526s.m79938b(this.f72527d, c21685c.f72527d) && C15526s.m79938b(this.f72528e, c21685c.f72528e) && C15526s.m79938b(this.f72529f, c21685c.f72529f) && this.f72530g == c21685c.f72530g;
            }

            /* JADX INFO: renamed from: f */
            public final String m69502f() {
                return this.f72525b;
            }

            public int hashCode() {
                return (((((((((((this.f72524a.hashCode() * 31) + this.f72525b.hashCode()) * 31) + Integer.hashCode(this.f72526c)) * 31) + this.f72527d.hashCode()) * 31) + this.f72528e.hashCode()) * 31) + this.f72529f.hashCode()) * 31) + Long.hashCode(this.f72530g);
            }

            public String toString() {
                return "HasNewVersion(downloadUrl=" + this.f72524a + ", versionInfo=" + this.f72525b + ", homePopStyle=" + this.f72526c + ", otaType=" + this.f72527d + ", upgradeContent=" + this.f72528e + ", upgradeTitle=" + this.f72529f + ", popupNonce=" + this.f72530g + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21685c(String str, String str2, int i10, String str3, String str4, String str5, long j10) {
                super(null);
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                str5.getClass();
                this.f72524a = str;
                this.f72525b = str2;
                this.f72526c = i10;
                this.f72527d = str3;
                this.f72528e = str4;
                this.f72529f = str5;
                this.f72530g = j10;
            }
        }
    }
}

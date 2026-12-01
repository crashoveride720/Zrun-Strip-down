package p585ql;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.qix.library.ota.BleManager;
import com.qix.library.ota.OTAManager;
import com.qix.library.ota.bluetooth.BluetoothHelper;
import com.qix.library.ota.bluetooth.OnBTEventCallback;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p467lq.C15836a;
import p739xn.C20221e0;
import p789zl.C21275b0;
import p789zl.C21304m0;

/* JADX INFO: renamed from: ql.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17738h0 {

    /* JADX INFO: renamed from: a */
    public static final C17738h0 f90567a = new C17738h0();

    /* JADX INFO: renamed from: b */
    public static final Handler f90568b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static b f90569c;

    /* JADX INFO: renamed from: d */
    public static OTAManager f90570d;

    /* JADX INFO: renamed from: e */
    public static BluetoothHelper f90571e;

    /* JADX INFO: renamed from: ql.h0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f90572a;

        /* JADX INFO: renamed from: b */
        public final String f90573b;

        /* JADX INFO: renamed from: c */
        public final long f90574c;

        public a(String str, String str2, long j10) {
            str.getClass();
            str2.getClass();
            this.f90572a = str;
            this.f90573b = str2;
            this.f90574c = j10;
        }

        /* JADX INFO: renamed from: a */
        public final String m86476a() {
            return this.f90572a;
        }

        /* JADX INFO: renamed from: b */
        public final String m86477b() {
            return this.f90573b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f90572a, aVar.f90572a) && C15526s.m79938b(this.f90573b, aVar.f90573b) && this.f90574c == aVar.f90574c;
        }

        public int hashCode() {
            return (((this.f90572a.hashCode() * 31) + this.f90573b.hashCode()) * 31) + Long.hashCode(this.f90574c);
        }

        public String toString() {
            return "RescueContext(oldMac=" + this.f90572a + ", ufwPath=" + this.f90573b + ", startedAt=" + this.f90574c + ")";
        }
    }

    /* JADX INFO: renamed from: ql.h0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final a f90575a;

        /* JADX INFO: renamed from: b */
        public final boolean f90576b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC16567l<c, C20221e0> f90577c;

        /* JADX INFO: renamed from: d */
        public OTAManager f90578d;

        /* JADX INFO: renamed from: e */
        public BluetoothHelper f90579e;

        /* JADX INFO: renamed from: f */
        public OnBTEventCallback f90580f;

        /* JADX INFO: renamed from: g */
        public boolean f90581g;

        /* JADX INFO: renamed from: h */
        public boolean f90582h;

        /* JADX INFO: renamed from: ql.h0$b$a */
        public static final class a implements IUpgradeCallback {
            public a() {
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
            public void onCancelOTA() {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("救援续刷被取消，保留救援上下文以便下次再试", new Object[0]);
                C17738h0.m86471d();
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
            public void onError(BaseError baseError) {
                baseError.getClass();
                C15836a.f84054a.m80962q("JlOtaRescue").mo80954b("救援续刷失败，保留救援上下文：" + baseError.getMessage(), new Object[0]);
                b.this.f90577c.invoke(c.Failed);
                C17738h0.m86471d();
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
            public void onNeedReconnect(String str, boolean z10) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("救援续刷中设备要求回连，交 SDK 内部处理", new Object[0]);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
            public void onProgress(int i10, float f10) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80953a("救援续刷进度：" + f10, new Object[0]);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
            public void onStartOTA() {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("救援续刷已开始", new Object[0]);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
            public void onStopOTA() {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("救援续刷完成，清救援上下文", new Object[0]);
                C17738h0.f90567a.m86473c();
                b.this.f90577c.invoke(c.Recovered);
                C17738h0.m86471d();
            }
        }

        /* JADX INFO: renamed from: ql.h0$b$b, reason: collision with other inner class name */
        public static final class C21760b extends OnBTEventCallback {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ OTAManager f90585b;

            public C21760b(OTAManager oTAManager) {
                this.f90585b = oTAManager;
            }

            /* JADX INFO: renamed from: a */
            public static void m86489a(b bVar, OTAManager oTAManager) {
                bVar.m86485h(oTAManager);
            }

            @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
            public void onDeviceConnection(BluetoothDevice bluetoothDevice, int i10, int i11) {
                if (i11 == 0) {
                    if (!b.this.f90581g) {
                        C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("救援连接尝试中断，等待 SDK 内部重试", new Object[0]);
                        return;
                    } else {
                        if (b.this.m86486i() || b.this.f90582h) {
                            return;
                        }
                        C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("预连接断开，收尾恢复主链路回连", new Object[0]);
                        b.this.f90577c.invoke(c.Failed);
                        C17738h0.m86471d();
                        return;
                    }
                }
                if (i11 == 2 && !b.this.f90581g) {
                    b.this.f90581g = true;
                    C17738h0.f90568b.removeCallbacksAndMessages(null);
                    if (!b.this.m86486i()) {
                        C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("预连接已连上 OTA 设备（不自动刷写）", new Object[0]);
                        b.this.f90577c.invoke(c.Connected);
                        return;
                    }
                    C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("救援已连上 OTA 设备，8s 后续刷", new Object[0]);
                    b.this.f90577c.invoke(c.Connected);
                    Handler handler = C17738h0.f90568b;
                    final b bVar = b.this;
                    final OTAManager oTAManager = this.f90585b;
                    handler.postDelayed(new Runnable() { // from class: ql.j0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C17738h0.b.C21760b.m86489a(bVar, oTAManager);
                        }
                    }, 8000L);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(a aVar, boolean z10, InterfaceC16567l<? super c, C20221e0> interfaceC16567l) {
            aVar.getClass();
            interfaceC16567l.getClass();
            this.f90575a = aVar;
            this.f90576b = z10;
            this.f90577c = interfaceC16567l;
        }

        /* JADX INFO: renamed from: a */
        public static void m86478a(b bVar) {
            if (bVar.f90581g) {
                return;
            }
            C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("官方回连超时（70s）仍未连上 OTA 设备", new Object[0]);
            bVar.f90577c.invoke(c.Failed);
            C17738h0.m86471d();
        }

        /* JADX INFO: renamed from: g */
        public final void m86484g() {
            C17738h0.f90568b.postDelayed(new Runnable() { // from class: ql.i0
                @Override // java.lang.Runnable
                public final void run() {
                    C17738h0.b.m86478a(this.f90594a);
                }
            }, 70000L);
        }

        /* JADX INFO: renamed from: h */
        public final void m86485h(OTAManager oTAManager) {
            if (this.f90582h) {
                return;
            }
            this.f90582h = true;
            File file = new File(this.f90575a.m86477b());
            if (!file.exists()) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80954b("救援失败：ufw 文件不存在：" + this.f90575a.m86477b(), new Object[0]);
                this.f90577c.invoke(c.Failed);
                C17738h0.m86471d();
                return;
            }
            try {
                BluetoothOTAConfigure bluetoothOption = oTAManager.getBluetoothOption();
                if (bluetoothOption != null) {
                    bluetoothOption.setFirmwareFilePath(file.getAbsolutePath());
                }
                oTAManager.startOTA(new a());
            } catch (Throwable th2) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80955c(th2, "救援 startOTA 调用异常", new Object[0]);
                this.f90577c.invoke(c.Failed);
                C17738h0.m86471d();
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m86486i() {
            return this.f90576b;
        }

        /* JADX INFO: renamed from: j */
        public final void m86487j(OTAManager oTAManager) {
            oTAManager.getClass();
            this.f90578d = oTAManager;
            this.f90579e = C17738h0.f90571e;
            C21760b c21760b = new C21760b(oTAManager);
            this.f90580f = c21760b;
            BluetoothHelper bluetoothHelper = this.f90579e;
            if (bluetoothHelper != null) {
                bluetoothHelper.registerCallback(c21760b);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m86488k() {
            OnBTEventCallback onBTEventCallback = this.f90580f;
            if (onBTEventCallback != null) {
                try {
                    BluetoothHelper bluetoothHelper = this.f90579e;
                    if (bluetoothHelper != null) {
                        bluetoothHelper.unregisterCallback(onBTEventCallback);
                    }
                } catch (Throwable th2) {
                    C15836a.f84054a.m80962q("JlOtaRescue").mo80960o(th2, "注销救援回调异常", new Object[0]);
                }
                C15836a.f84054a.m80962q("JlOtaRescue").mo80953a("释放救援 BLE 回调", new Object[0]);
            }
            this.f90580f = null;
        }
    }

    /* JADX INFO: renamed from: ql.h0$c */
    public enum c {
        None,
        AlreadyRunning,
        Scanning,
        Connected,
        Recovered,
        Failed;


        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ InterfaceC13781a f90593h = C13782b.m73170a(m86490a());
    }

    /* JADX INFO: renamed from: d */
    public static final void m86471d() {
        C17779z0.f91531a.m87004l().setValue(Boolean.FALSE);
        b bVar = f90569c;
        if (bVar != null) {
            bVar.m86488k();
        }
        f90568b.removeCallbacksAndMessages(null);
        f90569c = null;
        try {
            OTAManager oTAManager = f90570d;
            if (oTAManager != null) {
                oTAManager.release();
            }
        } catch (Throwable th2) {
            C15836a.f84054a.m80962q("JlOtaRescue").mo80960o(th2, "释放 OTA 管理器异常", new Object[0]);
        }
        f90570d = null;
        try {
            C17762r.f90892k1.m86958a().m86938v1();
        } catch (Throwable th3) {
            C15836a.f84054a.m80962q("JlOtaRescue").mo80960o(th3, "退出 OTA 模式门控异常", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m86472g(Context context, boolean z10, InterfaceC16567l<? super c, C20221e0> interfaceC16567l) {
        context.getClass();
        interfaceC16567l.getClass();
        a aVarM86474e = f90567a.m86474e(context);
        if (aVarM86474e == null) {
            interfaceC16567l.invoke(c.None);
            return false;
        }
        if (f90569c != null) {
            interfaceC16567l.invoke(c.AlreadyRunning);
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            BleManager.getInstance().init(applicationContext);
            if (f90570d == null) {
                f90571e = BluetoothHelper.Companion.getInstance();
                applicationContext.getClass();
                f90570d = new OTAManager(applicationContext);
            }
            OTAManager oTAManager = f90570d;
            if (oTAManager == null) {
                return false;
            }
            b bVar = new b(aVarM86474e, z10, interfaceC16567l);
            f90569c = bVar;
            try {
                C17762r.a aVar = C17762r.f90892k1;
                aVar.m86958a().m86934u1(false);
                aVar.m86958a().m86945w4();
            } catch (Throwable th2) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80960o(th2, "主链路门控失败，继续尝试救援", new Object[0]);
            }
            interfaceC16567l.invoke(c.Scanning);
            C15836a.a aVar2 = C15836a.f84054a;
            aVar2.m80962q("JlOtaRescue").mo80956h("冷启动发起 OTA 断连救援：oldMac=" + aVarM86474e.m86476a() + ", ufw=" + aVarM86474e.m86477b(), new Object[0]);
            C17735g0.a aVarM86466b = C17735g0.f90564a.m86466b(aVarM86474e.m86476a());
            if (aVarM86466b == null) {
                aVar2.m80962q("JlOtaRescue").mo80954b("救援失败：主 MAC 非法，无法按广播匹配（" + aVarM86474e.m86476a() + "）", new Object[0]);
                m86471d();
                interfaceC16567l.invoke(c.Failed);
                return false;
            }
            bVar.m86487j(oTAManager);
            bVar.m86484g();
            try {
                BluetoothHelper bluetoothHelper = f90571e;
                if (bluetoothHelper == null) {
                    return true;
                }
                bluetoothHelper.reconnectDevice(aVarM86466b.m86467a(), aVarM86466b.m86468b());
                return true;
            } catch (Throwable th3) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80955c(th3, "调用官方 reconnectDevice 失败", new Object[0]);
                m86471d();
                interfaceC16567l.invoke(c.Failed);
                return false;
            }
        } catch (Throwable th4) {
            C15836a.f84054a.m80962q("JlOtaRescue").mo80955c(th4, "初始化 OTA 管理器失败，无法救援", new Object[0]);
            interfaceC16567l.invoke(c.Failed);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m86473c() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        Boolean bool = Boolean.FALSE;
        c21275b0.m99175p("ota_in_progress", bool);
        c21275b0.m99178s("ota_old_mac");
        c21275b0.m99178s("ota_ufw_path");
        c21275b0.m99178s("ota_started_at");
        c21275b0.m99175p("forced_upgrade_flag", bool);
        C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("已清理救援上下文", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX INFO: renamed from: e */
    public final a m86474e(Context context) {
        String strM99174n;
        File fileM99247b;
        context.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        if (c21275b0.m99167a("ota_in_progress", false) && (strM99174n = c21275b0.m99174n("ota_old_mac", null)) != null && strM99174n.length() != 0) {
            long jM99173l = c21275b0.m99173l("ota_started_at", 0L);
            if (jM99173l <= 0) {
                return null;
            }
            if (System.currentTimeMillis() - jM99173l > 604800000) {
                C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("救援上下文已超过 7 天，视为失效，不再自动续刷", new Object[0]);
                return null;
            }
            String strM99174n2 = c21275b0.m99174n("ota_ufw_path", null);
            if (strM99174n2 != null) {
                fileM99247b = new File(strM99174n2);
                if (!fileM99247b.exists()) {
                    fileM99247b = null;
                }
                if (fileM99247b == null) {
                    fileM99247b = C21304m0.f103168a.m99247b(context);
                }
            } else {
                fileM99247b = C21304m0.f103168a.m99247b(context);
            }
            if (fileM99247b != null && fileM99247b.exists()) {
                String absolutePath = fileM99247b.getAbsolutePath();
                absolutePath.getClass();
                return new a(strM99174n, absolutePath, jM99173l);
            }
            C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("救援上下文无有效 ufw 文件，无法续刷", new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m86475f(String str, String str2) {
        if (str == null || str.length() == 0) {
            C15836a.f84054a.m80962q("JlOtaRescue").mo80959n("markUpgradeStarted 忽略：主 MAC 为空，无法建立救援上下文", new Object[0]);
            return;
        }
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("ota_in_progress", Boolean.TRUE);
        c21275b0.m99175p("ota_old_mac", str);
        c21275b0.m99175p("ota_started_at", Long.valueOf(System.currentTimeMillis()));
        if (str2 != null && str2.length() != 0) {
            c21275b0.m99175p("ota_ufw_path", str2);
        }
        C15836a.f84054a.m80962q("JlOtaRescue").mo80956h("已落盘救援上下文：oldMac=" + str + ", ufw=" + str2, new Object[0]);
    }
}

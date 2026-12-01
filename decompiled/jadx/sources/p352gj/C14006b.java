package p352gj;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import p490n6.C16412h0;

/* JADX INFO: renamed from: gj.b */
/* JADX INFO: loaded from: classes2.dex */
public class C14006b {

    /* JADX INFO: renamed from: a */
    public final f f77510a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14008c f77511b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14004a f77512c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14007b0 f77513d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC14009d f77514e;

    /* JADX INFO: renamed from: f */
    public final BroadcastReceiver f77515f = new a();

    /* JADX INFO: renamed from: g */
    public volatile boolean f77516g;

    /* JADX INFO: renamed from: h */
    public d f77517h;

    /* JADX INFO: renamed from: i */
    public InterfaceC14007b0.a f77518i;

    /* JADX INFO: renamed from: j */
    public InterfaceC14007b0.a f77519j;

    /* JADX INFO: renamed from: gj.b$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            byte b10;
            if (intent == null || (action = intent.getAction()) == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    b10 = 0;
                    break;
                case "android.bluetooth.device.action.ACL_CONNECTED":
                    b10 = 1;
                    break;
                case "android.bluetooth.device.action.ACL_DISCONNECTED":
                    b10 = 2;
                    break;
                case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                    b10 = 3;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    C14006b.this.m73930h(intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE));
                    break;
                case 1:
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    C14006b.this.m73928f(bluetoothDevice != null ? bluetoothDevice.getAddress() : null);
                    break;
                case 2:
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    C14006b.this.m73929g(bluetoothDevice2 != null ? bluetoothDevice2.getAddress() : null);
                    break;
                case 3:
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    C14006b.this.m73931i(bluetoothDevice3 != null ? bluetoothDevice3.getAddress() : null, bluetoothDevice3 != null ? bluetoothDevice3.getBondState() : -1);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: gj.b$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C14006b.this) {
                C14006b.this.f77518i = null;
                C14006b.this.f77510a.onBluetoothOn();
            }
        }
    }

    /* JADX INFO: renamed from: gj.b$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C14006b.this) {
                try {
                    C14006b.this.f77519j = null;
                    if (C14006b.this.f77512c.isConnected()) {
                        C14010e.m73944a("[BluetoothStateMonitor]", "确认窗到点 BLE 仍在连：仅为经典通道省电断开（三模形态），保留 BLE 不拆");
                    } else {
                        C14010e.m73944a("[BluetoothStateMonitor]", "确认窗到点 BLE 已断：整机断开 → onAclDisconnected（编排器收敛托底）");
                        C14006b.this.f77510a.onAclDisconnected();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: gj.b$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo73935a(BroadcastReceiver broadcastReceiver);

        /* JADX INFO: renamed from: b */
        void mo73936b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);
    }

    /* JADX INFO: renamed from: gj.b$e */
    public static final class e implements d {

        /* JADX INFO: renamed from: a */
        public final Context f77523a;

        public e(Context context) {
            this.f77523a = context;
        }

        @Override // p352gj.C14006b.d
        /* JADX INFO: renamed from: a */
        public void mo73935a(BroadcastReceiver broadcastReceiver) {
            this.f77523a.unregisterReceiver(broadcastReceiver);
        }

        @Override // p352gj.C14006b.d
        /* JADX INFO: renamed from: b */
        public void mo73936b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            int i10 = Build.VERSION.SDK_INT;
            Context context = this.f77523a;
            if (i10 >= 33) {
                context.registerReceiver(broadcastReceiver, intentFilter, 2);
            } else {
                context.registerReceiver(broadcastReceiver, intentFilter);
            }
        }
    }

    /* JADX INFO: renamed from: gj.b$f */
    public interface f {
        void onAclConnected();

        void onAclDisconnected();

        void onBluetoothOn();

        void onBondBonded();

        void onBondRemoved();
    }

    public C14006b(f fVar, InterfaceC14008c interfaceC14008c, InterfaceC14004a interfaceC14004a, InterfaceC14007b0 interfaceC14007b0, InterfaceC14009d interfaceC14009d) {
        if (fVar == null || interfaceC14008c == null || interfaceC14004a == null || interfaceC14007b0 == null || interfaceC14009d == null) {
            C16412h0.m82600a("callbacks/bondReader/linkState/scheduler/store 均不得为 null");
            throw null;
        }
        this.f77510a = fVar;
        this.f77511b = interfaceC14008c;
        this.f77512c = interfaceC14004a;
        this.f77513d = interfaceC14007b0;
        this.f77514e = interfaceC14009d;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m73927e(String str) {
        if (str == null) {
            return false;
        }
        String strMo73943c = this.f77514e.mo73943c();
        if (strMo73943c != null && !strMo73943c.isEmpty() && strMo73943c.equalsIgnoreCase(str.trim())) {
            return true;
        }
        String strCurrentConnectedMac = this.f77512c.currentConnectedMac();
        return (strCurrentConnectedMac == null || strCurrentConnectedMac.isEmpty() || !strCurrentConnectedMac.equalsIgnoreCase(str.trim())) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m73928f(String str) {
        try {
            if (m73927e(str)) {
                if (this.f77511b.mo73940b()) {
                    if (this.f77512c.isConnected()) {
                        C14010e.m73944a("[BluetoothStateMonitor]", "ACL_CONNECTED: 链路在连 → onBondBonded（A L103-104 接力 runBindOperat）");
                        this.f77510a.onBondBonded();
                    } else {
                        C14010e.m73944a("[BluetoothStateMonitor]", "ACL_CONNECTED: 链路未连 → onAclConnected（A L105-107 触发重连）");
                        this.f77510a.onAclConnected();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m73929g(String str) {
        try {
            if (m73927e(str)) {
                if (this.f77512c.isConnected() && this.f77511b.mo73940b()) {
                    C14010e.m73944a("[BluetoothStateMonitor]", "ACL_DISCONNECTED: 链路在连且 HID，8000ms 确认窗后裁决（A L114-117 延迟确认版）");
                    InterfaceC14007b0.a aVar = this.f77519j;
                    if (aVar != null) {
                        aVar.cancel();
                    }
                    this.f77519j = this.f77513d.mo73937a(new c(), 8000L);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m73930h(int i10) {
        if (i10 != 12) {
            return;
        }
        if (this.f77518i != null) {
            C14010e.m73944a("[BluetoothStateMonitor]", "STATE_ON: 已有挂起 btOn 任务，幂等忽略");
        } else {
            C14010e.m73944a("[BluetoothStateMonitor]", "STATE_ON: 2000ms 后回调 onBluetoothOn（A L49-57）");
            this.f77518i = this.f77513d.mo73937a(new b(), 2000L);
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m73931i(String str, int i10) {
        try {
            if (m73927e(str)) {
                switch (i10) {
                    case 10:
                        if (this.f77512c.isConnected() && this.f77511b.mo73940b()) {
                            C14010e.m73944a("[BluetoothStateMonitor]", "取消配对: 链路在连且 HID → onBondRemoved（A L73-80）");
                            this.f77510a.onBondRemoved();
                        }
                        break;
                    case 11:
                        C14010e.m73944a("[BluetoothStateMonitor]", "正在配对......（A L71）");
                        break;
                    case 12:
                        C14010e.m73944a("[BluetoothStateMonitor]", "完成配对 → onBondBonded（A L81-93，协议差异归编排器）");
                        this.f77510a.onBondBonded();
                        break;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m73932j(Context context) {
        if (context != null) {
            m73933k(new e(context.getApplicationContext()));
        } else {
            C16412h0.m82600a("context 不得为 null");
        }
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m73933k(d dVar) {
        if (this.f77516g) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            dVar.mo73936b(this.f77515f, intentFilter);
            this.f77517h = dVar;
            this.f77516g = true;
            C14010e.m73944a("[BluetoothStateMonitor]", "register: 四事件监听已注册（EXPORTED）");
        } catch (Exception e10) {
            C14010e.m73945b("[BluetoothStateMonitor]", "register failed: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m73934l() {
        if (this.f77516g) {
            try {
                this.f77517h.mo73935a(this.f77515f);
            } catch (Exception e10) {
                C14010e.m73945b("[BluetoothStateMonitor]", "unregister failed: " + e10.getMessage());
            }
            this.f77516g = false;
            this.f77517h = null;
            InterfaceC14007b0.a aVar = this.f77518i;
            if (aVar != null) {
                aVar.cancel();
                this.f77518i = null;
            }
            InterfaceC14007b0.a aVar2 = this.f77519j;
            if (aVar2 != null) {
                aVar2.cancel();
                this.f77519j = null;
            }
        }
    }
}

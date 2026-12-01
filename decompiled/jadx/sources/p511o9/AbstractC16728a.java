package p511o9;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.clj.fastble.data.BleDevice;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p455l9.InterfaceC15668j;
import p556p9.C17429a;
import p556p9.C17431c;

/* JADX INFO: renamed from: o9.a */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
public abstract class AbstractC16728a implements BluetoothAdapter.LeScanCallback {

    /* JADX INFO: renamed from: a */
    public String[] f86913a;

    /* JADX INFO: renamed from: b */
    public String f86914b;

    /* JADX INFO: renamed from: c */
    public boolean f86915c;

    /* JADX INFO: renamed from: d */
    public boolean f86916d;

    /* JADX INFO: renamed from: e */
    public long f86917e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15668j f86918f;

    /* JADX INFO: renamed from: g */
    public final List<BleDevice> f86919g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final Handler f86920h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i */
    public HandlerThread f86921i;

    /* JADX INFO: renamed from: j */
    public Handler f86922j;

    /* JADX INFO: renamed from: k */
    public boolean f86923k;

    /* JADX INFO: renamed from: o9.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BleDevice f86924a;

        public a(BleDevice bleDevice) {
            this.f86924a = bleDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC16728a.this.mo83750j(this.f86924a);
        }
    }

    /* JADX INFO: renamed from: o9.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C16730c.m83773b().m83776e();
        }
    }

    /* JADX INFO: renamed from: o9.a$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BleDevice f86927a;

        public c(BleDevice bleDevice) {
            this.f86927a = bleDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC16728a.this.mo83753m(this.f86927a);
        }
    }

    /* JADX INFO: renamed from: o9.a$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C16730c.m83773b().m83776e();
        }
    }

    /* JADX INFO: renamed from: o9.a$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f86930a;

        public e(boolean z10) {
            this.f86930a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC16728a.this.mo83752l(this.f86930a);
        }
    }

    /* JADX INFO: renamed from: o9.a$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC16728a abstractC16728a = AbstractC16728a.this;
            abstractC16728a.mo83751k(abstractC16728a.f86919g);
        }
    }

    /* JADX INFO: renamed from: o9.a$g */
    public static final class g extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<AbstractC16728a> f86933a;

        public g(Looper looper, AbstractC16728a abstractC16728a) {
            super(looper);
            this.f86933a = new WeakReference<>(abstractC16728a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BleDevice bleDevice;
            AbstractC16728a abstractC16728a = this.f86933a.get();
            if (abstractC16728a == null || message.what != 0 || (bleDevice = (BleDevice) message.obj) == null) {
                return;
            }
            abstractC16728a.m83746f(bleDevice);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX INFO: renamed from: c */
    public final void m83743c(BleDevice bleDevice) {
        String[] strArr;
        if (TextUtils.isEmpty(this.f86914b) && ((strArr = this.f86913a) == null || strArr.length < 1)) {
            m83744d(bleDevice);
            return;
        }
        if (TextUtils.isEmpty(this.f86914b) || this.f86914b.equalsIgnoreCase(bleDevice.getMac())) {
            String[] strArr2 = this.f86913a;
            if (strArr2 != null && strArr2.length > 0) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                for (String str : this.f86913a) {
                    String name = bleDevice.getName();
                    if (name == null) {
                        name = "";
                    }
                    if (this.f86915c) {
                        if (name.contains(str)) {
                            atomicBoolean.set(true);
                        }
                    } else if (name.equals(str)) {
                        atomicBoolean.set(true);
                    }
                }
                if (!atomicBoolean.get()) {
                    return;
                }
            }
            m83744d(bleDevice);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m83744d(BleDevice bleDevice) {
        if (this.f86916d) {
            C17429a.m85242b("devices detected  ------  name:" + bleDevice.getName() + "  mac:" + bleDevice.getMac() + "  Rssi:" + bleDevice.getRssi() + "  scanRecord:" + C17431c.m85248e(bleDevice.getScanRecord()));
            this.f86919g.add(bleDevice);
            this.f86920h.post(new b());
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<BleDevice> it = this.f86919g.iterator();
        while (it.hasNext()) {
            if (it.next().getDevice().equals(bleDevice.getDevice())) {
                atomicBoolean.set(true);
            }
        }
        if (atomicBoolean.get()) {
            return;
        }
        C17429a.m85242b("device detected  ------  name: " + bleDevice.getName() + "  mac: " + bleDevice.getMac() + "  Rssi: " + bleDevice.getRssi() + "  scanRecord: " + C17431c.m85249f(bleDevice.getScanRecord(), true));
        this.f86919g.add(bleDevice);
        this.f86920h.post(new c(bleDevice));
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC15668j m83745e() {
        return this.f86918f;
    }

    /* JADX INFO: renamed from: f */
    public final void m83746f(BleDevice bleDevice) {
        this.f86920h.post(new a(bleDevice));
        m83743c(bleDevice);
    }

    /* JADX INFO: renamed from: g */
    public boolean m83747g() {
        return this.f86916d;
    }

    /* JADX INFO: renamed from: h */
    public final void m83748h(boolean z10) {
        this.f86919g.clear();
        m83755o();
        if (z10 && this.f86917e > 0) {
            this.f86920h.postDelayed(new d(), this.f86917e);
        }
        this.f86920h.post(new e(z10));
    }

    /* JADX INFO: renamed from: i */
    public final void m83749i() {
        this.f86923k = false;
        this.f86921i.quit();
        m83755o();
        this.f86920h.post(new f());
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo83750j(BleDevice bleDevice);

    /* JADX INFO: renamed from: k */
    public abstract void mo83751k(List<BleDevice> list);

    /* JADX INFO: renamed from: l */
    public abstract void mo83752l(boolean z10);

    /* JADX INFO: renamed from: m */
    public abstract void mo83753m(BleDevice bleDevice);

    /* JADX INFO: renamed from: n */
    public void m83754n(String[] strArr, String str, boolean z10, boolean z11, long j10, InterfaceC15668j interfaceC15668j) {
        this.f86913a = strArr;
        this.f86914b = str;
        this.f86915c = z10;
        this.f86916d = z11;
        this.f86917e = j10;
        this.f86918f = interfaceC15668j;
        HandlerThread handlerThread = new HandlerThread(AbstractC16728a.class.getSimpleName());
        this.f86921i = handlerThread;
        handlerThread.start();
        this.f86922j = new g(this.f86921i.getLooper(), this);
        this.f86923k = true;
    }

    /* JADX INFO: renamed from: o */
    public final void m83755o() {
        this.f86920h.removeCallbacksAndMessages(null);
        this.f86922j.removeCallbacksAndMessages(null);
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        if (bluetoothDevice != null && this.f86923k) {
            Message messageObtainMessage = this.f86922j.obtainMessage();
            messageObtainMessage.what = 0;
            messageObtainMessage.obj = new BleDevice(bluetoothDevice, i10, bArr, System.currentTimeMillis());
            this.f86922j.sendMessage(messageObtainMessage);
        }
    }
}

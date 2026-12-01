package p685vl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.HIDBondUtils;
import kotlin.jvm.internal.C15509j;
import p352gj.InterfaceC14018m;
import p467lq.C15836a;
import p585ql.C17762r;

/* JADX INFO: renamed from: vl.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C19546f implements InterfaceC14018m {

    /* JADX INFO: renamed from: b */
    public static final a f98054b = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f98055a;

    public C19546f(Context context) {
        context.getClass();
        this.f98055a = context;
    }

    @Override // p352gj.InterfaceC14018m
    public boolean createBond(int i10) {
        if (C17762r.f90892k1.m86958a().m86921q4()) {
            BluetoothDevice device = BTBluetoothManager.getInstance().getDevice();
            if (device == null) {
                return false;
            }
            return HIDBondUtils.createBond(this.f98055a, device, i10);
        }
        C15836a.f84054a.m80962q("[ZrHidBondExecutor]").mo80959n("createBond 被门控拦截: 设备不支持经典蓝牙(bit31=0且无HID), transport=" + i10, new Object[0]);
        return false;
    }

    @Override // p352gj.InterfaceC14018m
    public int pairConnectedState() {
        String strMo73943c = new C19545e().mo73943c();
        Context context = this.f98055a;
        if (strMo73943c.length() == 0) {
            strMo73943c = null;
        }
        return HIDBondUtils.pairConnectedState(context, strMo73943c);
    }

    /* JADX INFO: renamed from: vl.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}

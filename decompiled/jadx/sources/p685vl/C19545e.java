package p685vl;

import android.bluetooth.BluetoothDevice;
import com.qix.library.sdk.BTBluetoothManager;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import p352gj.InterfaceC14009d;
import p687vo.C19614g0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: vl.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C19545e implements InterfaceC14009d {

    /* JADX INFO: renamed from: a */
    public static final a f98052a = new a(null);

    /* JADX INFO: renamed from: b */
    public static volatile boolean f98053b;

    @Override // p352gj.InterfaceC14009d
    /* JADX INFO: renamed from: a */
    public boolean mo73941a() {
        try {
            return C21275b0.f103086a.m99167a("device_bind_state", false);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p352gj.InterfaceC14009d
    /* JADX INFO: renamed from: b */
    public boolean mo73942b() {
        return f98053b;
    }

    @Override // p352gj.InterfaceC14009d
    /* JADX INFO: renamed from: c */
    public String mo73943c() {
        try {
            BluetoothDevice device = BTBluetoothManager.getInstance().getDevice();
            String address = device != null ? device.getAddress() : null;
            if ((address == null || address.length() == 0) && (address = C21275b0.f103086a.m99174n("device_mac", "")) == null) {
                address = "";
            }
            String upperCase = C19614g0.m93920m1(address).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            return upperCase;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: vl.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m93779a() {
            return C19545e.f98053b;
        }

        /* JADX INFO: renamed from: b */
        public final void m93780b(boolean z10) {
            C19545e.f98053b = z10;
        }

        public a() {
        }
    }
}

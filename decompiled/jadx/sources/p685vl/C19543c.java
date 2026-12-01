package p685vl;

import android.bluetooth.BluetoothDevice;
import com.qix.library.sdk.BTBluetoothManager;
import p352gj.InterfaceC14004a;

/* JADX INFO: renamed from: vl.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C19543c implements InterfaceC14004a {
    @Override // p352gj.InterfaceC14004a
    public String currentConnectedMac() {
        BluetoothDevice device = BTBluetoothManager.getInstance().getDevice();
        if (device != null) {
            return device.getAddress();
        }
        return null;
    }

    @Override // p352gj.InterfaceC14004a
    public boolean isConnected() {
        return BTBluetoothManager.getInstance().getConnectionState() == 2;
    }
}

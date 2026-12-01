package p493n9;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: renamed from: n9.b */
/* JADX INFO: loaded from: classes3.dex */
public class C16441b extends AbstractC16440a {

    /* JADX INFO: renamed from: c */
    public BluetoothGatt f85846c;

    /* JADX INFO: renamed from: d */
    public int f85847d;

    public C16441b(BluetoothGatt bluetoothGatt, int i10) {
        super(101, "Gatt Exception Occurred! ");
        this.f85846c = bluetoothGatt;
        this.f85847d = i10;
    }

    @Override // p493n9.AbstractC16440a
    public String toString() {
        return "ConnectException{gattStatus=" + this.f85847d + ", bluetoothGatt=" + this.f85846c + "} " + super.toString();
    }
}

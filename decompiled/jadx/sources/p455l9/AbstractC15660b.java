package p455l9;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import com.clj.fastble.data.BleDevice;
import p493n9.AbstractC16440a;

/* JADX INFO: renamed from: l9.b */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
public abstract class AbstractC15660b extends BluetoothGattCallback {
    /* JADX INFO: renamed from: c */
    public abstract void m80366c(BleDevice bleDevice, AbstractC16440a abstractC16440a);

    /* JADX INFO: renamed from: d */
    public abstract void m80367d(BleDevice bleDevice, BluetoothGatt bluetoothGatt, int i10);

    /* JADX INFO: renamed from: e */
    public abstract void m80368e(boolean z10, BleDevice bleDevice, BluetoothGatt bluetoothGatt, int i10);

    /* JADX INFO: renamed from: f */
    public abstract void m80369f();
}

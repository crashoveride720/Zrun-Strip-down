package com.qix.library.ota.bluetooth;

import android.bluetooth.BluetoothDevice;
import com.qix.library.ota.model.BleScanInfo;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class OnBTEventCallback {
    public void onAdapterChange(boolean z10) {
    }

    public void onBleMtuChange(BluetoothDevice bluetoothDevice, int i10, int i11) {
    }

    public void onDeviceConnection(BluetoothDevice bluetoothDevice, int i10, int i11) {
    }

    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
    }

    public void onDiscoveryChange(boolean z10, int i10) {
    }

    public void onReceiveData(BluetoothDevice bluetoothDevice, int i10, UUID uuid, byte[] bArr) {
    }
}

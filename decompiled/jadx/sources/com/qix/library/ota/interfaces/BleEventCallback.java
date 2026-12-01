package com.qix.library.ota.interfaces;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattService;
import com.qix.library.ota.model.BleScanInfo;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BleEventCallback implements IBleEventCallback {
    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onAdapterChange(boolean z10) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleConnection(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i10, int i11) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i10) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i10, List<BluetoothGattService> list) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i10) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onConnectionUpdated(BluetoothDevice bluetoothDevice, int i10, int i11, int i12, int i13) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
    }

    @Override // com.qix.library.ota.interfaces.IBleEventCallback
    public void onDiscoveryBleChange(boolean z10) {
    }
}

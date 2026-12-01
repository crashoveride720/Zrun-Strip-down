package com.qix.library.ota.interfaces;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattService;
import com.qix.library.ota.model.BleScanInfo;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface IBleEventCallback {
    void onAdapterChange(boolean z10);

    void onBleConnection(BluetoothDevice bluetoothDevice, int i10);

    void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i10, int i11);

    void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);

    void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i10);

    void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i10, List<BluetoothGattService> list);

    void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i10);

    void onConnectionUpdated(BluetoothDevice bluetoothDevice, int i10, int i11, int i12, int i13);

    void onDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo);

    void onDiscoveryBleChange(boolean z10);
}

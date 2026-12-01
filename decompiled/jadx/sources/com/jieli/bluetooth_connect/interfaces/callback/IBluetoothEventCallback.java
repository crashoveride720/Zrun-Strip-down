package com.jieli.bluetooth_connect.interfaces.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothEventCallback {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10);

    void onAdapterStatus(boolean z10, boolean z11);

    void onBleConnection(BluetoothDevice bluetoothDevice, int i10);

    void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i10, int i11);

    void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);

    void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10);

    void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i10, List<BluetoothGattService> list);

    void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i10);

    void onBondStatus(BluetoothDevice bluetoothDevice, int i10);

    void onBtDeviceConnectStatus(BluetoothDevice bluetoothDevice, int i10);

    void onConnection(BluetoothDevice bluetoothDevice, int i10);

    void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13);

    void onDeviceUuidsDiscovery(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr);

    void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryStatus(boolean z10, boolean z11);

    void onError(ErrorInfo errorInfo);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i10);

    void onHistoryRecordChange(int i10, HistoryRecord historyRecord);

    void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onSppDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr);

    void onSppStatus(BluetoothDevice bluetoothDevice, int i10);

    void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice);
}

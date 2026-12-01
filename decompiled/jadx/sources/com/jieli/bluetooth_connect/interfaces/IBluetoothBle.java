package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth_connect.bean.ble.BleCharacteristic;
import com.jieli.bluetooth_connect.bean.ble.BleConnectParam;
import com.jieli.bluetooth_connect.bean.ble.BleSendParam;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothBle extends IBluetoothBase {
    void addOnBtBleListener(OnBtBleListener onBtBleListener);

    boolean connectBLEDevice(BluetoothDevice bluetoothDevice);

    boolean connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam);

    boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice);

    int getBleMtu(BluetoothDevice bluetoothDevice);

    BluetoothDevice getConnectedBleDevice();

    List<BluetoothDevice> getConnectedBleDevices();

    BluetoothGatt getConnectedBluetoothGatt();

    BluetoothDevice getConnectingBleDevice();

    BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice);

    boolean isBleConnecting();

    boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedGattDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedGattOverBrEdrDevice(BluetoothDevice bluetoothDevice);

    boolean readData(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2);

    void removeOnBtBleListener(OnBtBleListener onBtBleListener);

    boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i10);

    void setConnectedBleDevice(BluetoothDevice bluetoothDevice);

    boolean switchBleCharacteristic(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic);

    void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback);

    void writeDataByBleAsync(BleSendParam bleSendParam);

    boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);

    boolean writeDataByBleSync(BleSendParam bleSendParam);
}

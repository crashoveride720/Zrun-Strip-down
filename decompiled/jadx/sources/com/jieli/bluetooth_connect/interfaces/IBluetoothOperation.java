package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.base.ConnectParam;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothOperation {
    boolean connectBtDevice(BluetoothDevice bluetoothDevice, int i10);

    boolean connectBtDevice(BluetoothDevice bluetoothDevice, ConnectParam connectParam);

    boolean connectBtDeviceWithoutRecord(BluetoothDevice bluetoothDevice, int i10);

    void disconnectBtDevice(BluetoothDevice bluetoothDevice);

    BluetoothOption getBluetoothOption();

    BluetoothDevice getConnectedDevice();

    List<BluetoothDevice> getConnectedDeviceList();

    BluetoothDevice getConnectingDevice();

    boolean isConnectedDevice(BluetoothDevice bluetoothDevice);

    boolean isConnecting();

    boolean isUsingDevice(BluetoothDevice bluetoothDevice);

    boolean registerBluetoothCallback(BluetoothEventCallback bluetoothEventCallback);

    boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);

    void setBluetoothOption(BluetoothOption bluetoothOption);

    void setConnectedDevice(BluetoothDevice bluetoothDevice);

    boolean startConnectByBreProfiles(BluetoothDevice bluetoothDevice);

    boolean unregisterBluetoothCallback(BluetoothEventCallback bluetoothEventCallback);
}

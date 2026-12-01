package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.spp.SppConnectParam;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothSpp extends IBluetoothBase {
    void addOnBtSppListener(OnBtSppListener onBtSppListener);

    boolean connectSPPDevice(BluetoothDevice bluetoothDevice);

    boolean connectSPPDevice(BluetoothDevice bluetoothDevice, SppConnectParam sppConnectParam);

    boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice);

    boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice, UUID uuid);

    BluetoothDevice getConnectedSPPDevice();

    List<BluetoothDevice> getConnectedSppList();

    BluetoothDevice getSppConnectingDevice();

    boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice, UUID uuid);

    boolean isSppConnecting();

    void removeOnBtSppListener(OnBtSppListener onBtSppListener);

    void setConnectedSppDevice(BluetoothDevice bluetoothDevice);

    boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr);

    boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, byte[] bArr);
}

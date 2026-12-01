package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothPair extends IBluetoothBase {
    void addOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener);

    List<BluetoothDevice> getPairedDevices();

    boolean isPaired(BluetoothDevice bluetoothDevice);

    boolean isPairing(BluetoothDevice bluetoothDevice);

    boolean pair(BluetoothDevice bluetoothDevice);

    boolean pair(BluetoothDevice bluetoothDevice, int i10);

    void removeOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener);

    boolean tryToPair(BluetoothDevice bluetoothDevice);

    boolean tryToPair(BluetoothDevice bluetoothDevice, int i10);

    boolean tryToUnPair(BluetoothDevice bluetoothDevice);

    boolean unPair(BluetoothDevice bluetoothDevice);
}

package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import com.jieli.bluetooth_connect.bean.spp.BrEdrConnectParam;
import com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothBrEdr extends IBluetoothBase {
    void addOnBrEdrListener(OnBrEdrListener onBrEdrListener);

    boolean connectBrEdrDevice(BluetoothDevice bluetoothDevice);

    boolean connectBrEdrDevice(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam);

    boolean connectByA2dp(BluetoothDevice bluetoothDevice);

    boolean connectByA2dp(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam);

    boolean connectByHfp(BluetoothDevice bluetoothDevice);

    boolean connectByHfp(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam);

    boolean connectByProfiles(BluetoothDevice bluetoothDevice);

    boolean connectByProfiles(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam);

    boolean disconnectByProfiles(BluetoothDevice bluetoothDevice);

    boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice);

    boolean disconnectFromHfp(BluetoothDevice bluetoothDevice);

    BluetoothDevice getActivityBluetoothDevice();

    BluetoothA2dp getBluetoothA2dp();

    BluetoothHeadset getBluetoothHfp();

    BluetoothDevice getConnectingBrEdrDevice();

    boolean isBrEdrConnecting();

    int isConnectedByA2dp(BluetoothDevice bluetoothDevice);

    int isConnectedByHfp(BluetoothDevice bluetoothDevice);

    int isConnectedByProfile(BluetoothDevice bluetoothDevice);

    void removeOnBrEdrListener(OnBrEdrListener onBrEdrListener);

    boolean setActivityBluetoothDevice(BluetoothDevice bluetoothDevice);
}

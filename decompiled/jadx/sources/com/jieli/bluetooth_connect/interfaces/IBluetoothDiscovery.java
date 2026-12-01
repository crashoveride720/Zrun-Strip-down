package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.scan.ScanParam;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothDiscovery extends IBluetoothBase {
    void addOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener);

    ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices();

    ArrayList<BleScanMessage> getDiscoveredDevices();

    int getScanType();

    boolean isBleScanning();

    boolean isDeviceScanning();

    boolean isScanning();

    void removeOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener);

    boolean startBLEScan(long j10);

    boolean startDeviceScan(int i10, long j10);

    boolean startDeviceScan(long j10);

    boolean startScan(ScanParam scanParam);

    boolean stopBLEScan();

    boolean stopDeviceScan();

    boolean stopScan();
}

package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public class NoneScanStrategy extends ScanStrategy {
    public NoneScanStrategy() {
        super(0);
    }

    @Override // com.jieli.bluetooth_connect.impl.scan.ScanStrategy
    public BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10) {
        if (bluetoothDevice == null) {
            return null;
        }
        return new BleScanMessage(bluetoothDevice.getAddress(), bArr).setRssi(i10).setEnableConnect(z10);
    }
}

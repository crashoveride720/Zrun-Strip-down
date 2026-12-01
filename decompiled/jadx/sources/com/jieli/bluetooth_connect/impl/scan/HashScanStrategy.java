package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public class HashScanStrategy extends ScanStrategy {
    public HashScanStrategy() {
        super(2);
    }

    @Override // com.jieli.bluetooth_connect.impl.scan.ScanStrategy
    public BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10) {
        byte[] bArrFindManufacturerSpecificData = findManufacturerSpecificData(bArr);
        if (bluetoothDevice != null && bArrFindManufacturerSpecificData.length >= 7) {
            BleScanMessage showDialog = new BleScanMessage(bluetoothDevice.getAddress(), bArr).setRssi(i10).setEnableConnect(z10).setShowDialog(true);
            if (showDialog.getAdvMessage().parse(bArrFindManufacturerSpecificData, 0) > 0) {
                return showDialog;
            }
        }
        return null;
    }
}

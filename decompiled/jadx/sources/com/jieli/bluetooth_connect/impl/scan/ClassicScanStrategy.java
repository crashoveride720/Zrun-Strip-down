package com.jieli.bluetooth_connect.impl.scan;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public class ClassicScanStrategy extends ScanStrategy {
    private final ScanStrategy.Param param;

    public ClassicScanStrategy() {
        this(new ScanStrategy.Param());
    }

    public ScanStrategy.Param getParam() {
        return this.param;
    }

    @Override // com.jieli.bluetooth_connect.impl.scan.ScanStrategy
    @SuppressLint({"MissingPermission"})
    public BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10) {
        if (bluetoothDevice == null) {
            return null;
        }
        if (TextUtils.isEmpty(this.param.getAddress()) && TextUtils.isEmpty(this.param.getNamePrefix())) {
            return new NoneScanStrategy().parseData(bluetoothDevice, bArr, i10, z10);
        }
        if (!TextUtils.isEmpty(this.param.getAddress()) && bluetoothDevice.getAddress().equals(this.param.getAddress())) {
            return new BleScanMessage(bluetoothDevice.getAddress(), bArr).setRssi(i10).setEnableConnect(z10);
        }
        if (!TextUtils.isEmpty(this.param.getNamePrefix())) {
            String name = bluetoothDevice.getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(this.param.getNamePrefix())) {
                return new BleScanMessage(bluetoothDevice.getAddress(), bArr).setRssi(i10).setEnableConnect(z10);
            }
        }
        return null;
    }

    public ClassicScanStrategy(ScanStrategy.Param param) {
        super(8);
        this.param = param;
    }
}

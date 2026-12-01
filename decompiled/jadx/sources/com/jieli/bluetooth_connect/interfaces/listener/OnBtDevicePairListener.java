package com.jieli.bluetooth_connect.interfaces.listener;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.jieli.bluetooth_connect.bean.ErrorInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface OnBtDevicePairListener {
    void onAdapterStatus(boolean z10, boolean z11);

    void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i10);

    void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr);

    void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo);
}

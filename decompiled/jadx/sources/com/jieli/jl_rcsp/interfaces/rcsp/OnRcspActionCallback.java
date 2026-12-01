package com.jieli.jl_rcsp.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;

/* JADX INFO: loaded from: classes4.dex */
public interface OnRcspActionCallback<T> {
    void onError(BluetoothDevice bluetoothDevice, BaseError baseError);

    void onSuccess(BluetoothDevice bluetoothDevice, T t10);
}

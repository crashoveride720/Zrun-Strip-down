package com.jieli.jl_rcsp.tool.datahandles;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: loaded from: classes4.dex */
public interface OnRcspHandlerListener {
    void onError(BluetoothDevice bluetoothDevice, BaseError baseError);

    void onReceivedCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase);
}

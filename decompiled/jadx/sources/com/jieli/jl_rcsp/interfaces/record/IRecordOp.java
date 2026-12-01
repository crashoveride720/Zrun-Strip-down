package com.jieli.jl_rcsp.interfaces.record;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.RecordParam;
import com.jieli.jl_rcsp.model.RecordState;

/* JADX INFO: loaded from: classes4.dex */
public interface IRecordOp {
    void addOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback);

    RecordState getRecordState();

    void release();

    void removeOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback);

    void setSupportPlayTTS(boolean z10);

    void setSupportSyncIatText(boolean z10);

    void setSupportSyncNlpText(boolean z10);

    void startRecord(BluetoothDevice bluetoothDevice, RecordParam recordParam, OnOperationCallback<Boolean> onOperationCallback);

    void stopRecord(BluetoothDevice bluetoothDevice, int i10, OnOperationCallback<Boolean> onOperationCallback);

    void stopRecord(BluetoothDevice bluetoothDevice, int i10, boolean z10, boolean z11, boolean z12, OnOperationCallback<Boolean> onOperationCallback);
}

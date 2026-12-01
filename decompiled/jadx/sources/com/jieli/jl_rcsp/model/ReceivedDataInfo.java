package com.jieli.jl_rcsp.model;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class ReceivedDataInfo extends DataInfo {
    private final byte[] data;

    public ReceivedDataInfo(BluetoothDevice bluetoothDevice, byte[] bArr) {
        super(1, bluetoothDevice);
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    @Override // com.jieli.jl_rcsp.model.DataInfo
    public String toString() {
        return "ReceivedDataInfo{device=" + this.device + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
    }
}

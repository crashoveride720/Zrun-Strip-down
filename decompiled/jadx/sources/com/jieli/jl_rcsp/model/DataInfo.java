package com.jieli.jl_rcsp.model;

import android.bluetooth.BluetoothDevice;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes4.dex */
public class DataInfo {
    public static final int DATA_TYPE_RECEIVE = 1;
    public static final int DATA_TYPE_SEND = 0;
    protected final BluetoothDevice device;
    private final int type;

    public DataInfo(int i10, BluetoothDevice bluetoothDevice) throws NullPointerException {
        if (bluetoothDevice == null) {
            C3582i.m15514a("Device can not be null.");
            throw null;
        }
        this.type = i10;
        this.device = bluetoothDevice;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return "DataInfo{type=" + this.type + ", device=" + this.device + '}';
    }
}

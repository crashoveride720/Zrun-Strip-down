package com.jieli.bluetooth_connect.tool.bound;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.ResultCallback;

/* JADX INFO: loaded from: classes4.dex */
public class BoundTask {
    public static final int OP_CANCEL_PAIR = 1;
    public static final int OP_PAIR = 0;
    private ResultCallback<BluetoothDevice> callback;
    private final BluetoothDevice device;

    /* JADX INFO: renamed from: op */
    private final int f64224op;
    private int pairWay = 0;
    private int timeout = 30000;

    public BoundTask(BluetoothDevice bluetoothDevice, int i10) {
        this.f64224op = i10;
        this.device = bluetoothDevice;
    }

    public ResultCallback<BluetoothDevice> getCallback() {
        return this.callback;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getOp() {
        return this.f64224op;
    }

    public int getPairWay() {
        return this.pairWay;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public BoundTask setCallback(ResultCallback<BluetoothDevice> resultCallback) {
        this.callback = resultCallback;
        return this;
    }

    public BoundTask setPairWay(int i10) {
        this.pairWay = i10;
        return this;
    }

    public BoundTask setTimeout(int i10) {
        this.timeout = i10;
        return this;
    }

    public String toString() {
        return "BoundTask{device=" + this.device + ", op=" + this.f64224op + ", pairWay=" + this.pairWay + ", timeout=" + this.timeout + ", callback=" + this.callback + '}';
    }
}

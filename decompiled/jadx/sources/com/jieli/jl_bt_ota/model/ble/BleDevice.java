package com.jieli.jl_bt_ota.model.ble;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.jieli.jl_bt_ota.util.BluetoothUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BleDevice {
    private static final int RETRY_LIMIT = 2;
    private int bleMtu;
    private BluetoothGatt bluetoothGatt;
    private final BleConnectParam connectParam;
    private int connection;
    private final BluetoothDevice device;
    private boolean isUsing;
    private int retryCount;
    private final int retryLimit;

    public BleDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam, int i10) {
        this.bleMtu = 20;
        this.connection = 0;
        this.device = bluetoothDevice;
        this.connectParam = bleConnectParam;
        this.retryLimit = i10;
        bleConnectParam.resetRetryCount();
    }

    public boolean equals(Object obj) {
        if (obj instanceof BleDevice) {
            return this.device.equals(((BleDevice) obj).device);
        }
        return false;
    }

    public int getBleMtu() {
        return this.bleMtu;
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }

    public BleConnectParam getConnectParam() {
        return this.connectParam;
    }

    public int getConnection() {
        return this.connection;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public int getRetryLimit() {
        return this.retryLimit;
    }

    public int hashCode() {
        return this.device.hashCode();
    }

    public boolean isConnectATT() {
        return this.connectParam.getTransport() == 1;
    }

    public boolean isConnected() {
        return this.connection == 2 && this.bluetoothGatt != null;
    }

    public boolean isOverRetryLimit() {
        int i10 = this.retryCount + 1;
        this.retryCount = i10;
        return i10 >= this.retryLimit;
    }

    public boolean isUsing() {
        return this.isUsing;
    }

    @SuppressLint({JNISearchConst.JNI_RANGE})
    public BleDevice setBleMtu(int i10) {
        if (i10 >= 128) {
            i10 -= 6;
        }
        this.bleMtu = i10;
        return this;
    }

    public BleDevice setBluetoothGatt(BluetoothGatt bluetoothGatt) {
        this.bluetoothGatt = bluetoothGatt;
        return this;
    }

    public BleDevice setConnection(int i10) {
        this.connection = i10;
        if (i10 != 2) {
            setUsing(false);
            return this;
        }
        this.retryCount = 0;
        this.connectParam.resetRetryCount();
        return this;
    }

    public BleDevice setUsing(boolean z10) {
        this.isUsing = z10;
        return this;
    }

    public String toString() {
        return "BleDevice{device=" + this.device + ", \nconnectParam=" + this.connectParam + ", \nbluetoothGatt=" + this.bluetoothGatt + ", bleMtu=" + this.bleMtu + ", connection=" + BluetoothUtil.printBtConnectionState(this.connection) + ", isUsing=" + this.isUsing + '}';
    }

    public BleDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        this(bluetoothDevice, bleConnectParam, 2);
    }
}

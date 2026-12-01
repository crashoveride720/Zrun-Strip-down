package com.jieli.bluetooth_connect.bean.spp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.util.BluetoothUtil;

/* JADX INFO: loaded from: classes4.dex */
public class ClassicDevice {
    private int connection = 0;
    private final BluetoothDevice device;
    private boolean isWaitingBoundState;
    private boolean isWaitingUUID;
    private final BrEdrConnectParam param;
    private int profile;

    public ClassicDevice(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        this.device = bluetoothDevice;
        this.param = brEdrConnectParam;
    }

    public int getConnection() {
        return this.connection;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public BrEdrConnectParam getParam() {
        return this.param;
    }

    public int getProfile() {
        return this.profile;
    }

    public boolean isWaitingBoundState() {
        return this.isWaitingBoundState;
    }

    public boolean isWaitingUUID() {
        return this.isWaitingUUID;
    }

    public ClassicDevice setConnection(int i10) {
        this.connection = i10;
        return this;
    }

    public ClassicDevice setProfile(int i10) {
        this.profile = i10;
        return this;
    }

    public ClassicDevice setWaitingBoundState(boolean z10) {
        this.isWaitingBoundState = z10;
        return this;
    }

    public ClassicDevice setWaitingUUID(boolean z10) {
        this.isWaitingUUID = z10;
        return this;
    }

    public String toString() {
        return "ClassicDevice{device=" + this.device + ", param=" + this.param + ", connection=" + BluetoothUtil.printConnectionState(this.connection) + ", profile=" + this.profile + ", isWaitingBoundState=" + this.isWaitingBoundState + ", isWaitingUUID=" + this.isWaitingUUID + '}';
    }
}

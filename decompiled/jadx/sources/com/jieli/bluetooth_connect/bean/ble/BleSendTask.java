package com.jieli.bluetooth_connect.bean.ble;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BleSendTask {
    private final int mtu;
    private int retryCount;
    private final BleSendParam sendParam;
    private int status;

    public BleSendTask(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i10, int i11, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        this(new BleSendParam(bluetoothDevice, uuid, uuid2, i11, bArr, 3, onWriteDataCallback), i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.sendParam.equals(((BleSendTask) obj).sendParam);
    }

    public OnWriteDataCallback getCallback() {
        return this.sendParam.getCallback();
    }

    public UUID getCharacteristicUUID() {
        return this.sendParam.getCharacteristicUUID();
    }

    public byte[] getData() {
        return this.sendParam.getData();
    }

    public BluetoothDevice getDevice() {
        return this.sendParam.getDevice();
    }

    public int getMtu() {
        return this.mtu;
    }

    public BleSendParam getSendParam() {
        return this.sendParam;
    }

    public UUID getServiceUUID() {
        return this.sendParam.getServiceUUID();
    }

    public int getStatus() {
        return this.status;
    }

    public int getWriteType() {
        return this.sendParam.getWriteType();
    }

    public int hashCode() {
        return Objects.hash(this.sendParam);
    }

    public boolean isSendFailedOverLimit() {
        int i10 = this.retryCount + 1;
        this.retryCount = i10;
        if (i10 >= this.sendParam.getRetryLimit()) {
            return true;
        }
        this.status = -1;
        return false;
    }

    public BleSendTask setCallback(OnWriteDataCallback onWriteDataCallback) {
        this.sendParam.setCallback(onWriteDataCallback);
        return this;
    }

    public BleSendTask setStatus(int i10) {
        this.status = i10;
        return this;
    }

    public String toString() {
        return "BleSendTask{sendParam=" + this.sendParam + ", mtu=" + this.mtu + ", retryCount=" + this.retryCount + ", status=" + this.status + '}';
    }

    public BleSendTask(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i10, byte[] bArr) {
        this(bluetoothDevice, uuid, uuid2, i10, 0, bArr, null);
    }

    public BleSendTask(BleSendParam bleSendParam, int i10) {
        this.sendParam = bleSendParam;
        this.retryCount = 0;
        this.mtu = i10;
        this.status = -1;
    }
}

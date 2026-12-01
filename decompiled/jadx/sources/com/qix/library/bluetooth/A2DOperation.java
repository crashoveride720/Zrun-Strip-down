package com.qix.library.bluetooth;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class A2DOperation {
    protected static final int BLE_ACTION_DATA = 1;
    protected static final int BLE_ACTION_DATA_CONTROL = 2;
    protected static final int BLE_ACTION_DATA_OTA = 3;
    protected static final int BLE_ACTION_DATA_PAY = 4;
    protected static final int BLE_ACTION_ENABLE_NOTIFY = 0;
    private byte[] buffer;
    private boolean enableNotify;
    private UUID notifyUUID;
    private int operationType;
    private UUID serviceUUID;

    public A2DOperation(boolean z10, UUID uuid, UUID uuid2) {
        this.operationType = 0;
        this.enableNotify = z10;
        this.serviceUUID = uuid;
        this.notifyUUID = uuid2;
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    public UUID getNotifyUUID() {
        return this.notifyUUID;
    }

    public int getOperationType() {
        return this.operationType;
    }

    public UUID getServiceUUID() {
        return this.serviceUUID;
    }

    public boolean isEnableNotify() {
        return this.enableNotify;
    }

    public A2DOperation(byte[] bArr) {
        this.operationType = 1;
        this.buffer = bArr;
    }

    public A2DOperation(byte[] bArr, int i10) {
        this.operationType = i10;
        this.buffer = bArr;
    }
}

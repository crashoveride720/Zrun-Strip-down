package com.jieli.bluetooth_connect.bean.ble;

import com.jieli.bluetooth_connect.util.UuidUtil;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BleCharacteristic {
    private static final int RETRY_LIMIT = 2;
    private final UUID characteristicUUID;
    private boolean enable;
    private final int requiredProperty;
    private int retryCount;
    private final int retryLimit;
    private final UUID serviceUUID;

    public BleCharacteristic(UUID uuid, UUID uuid2, int i10, int i11) {
        this.enable = true;
        this.serviceUUID = uuid;
        this.characteristicUUID = uuid2;
        this.requiredProperty = i10;
        this.retryLimit = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BleCharacteristic)) {
            return false;
        }
        BleCharacteristic bleCharacteristic = (BleCharacteristic) obj;
        return this.serviceUUID.equals(bleCharacteristic.getServiceUUID()) && this.characteristicUUID.equals(bleCharacteristic.getCharacteristicUUID());
    }

    public UUID getCharacteristicUUID() {
        return this.characteristicUUID;
    }

    public int getRequiredProperty() {
        return this.requiredProperty;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public int getRetryLimit() {
        return this.retryLimit;
    }

    public UUID getServiceUUID() {
        return this.serviceUUID;
    }

    public boolean hasProperty(int i10) {
        return (this.requiredProperty & i10) == i10;
    }

    public int hashCode() {
        return this.serviceUUID.hashCode() + this.characteristicUUID.hashCode();
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isOverLimit() {
        int i10 = this.retryCount + 1;
        this.retryCount = i10;
        return i10 > this.retryLimit;
    }

    public BleCharacteristic setEnable(boolean z10) {
        this.enable = z10;
        return this;
    }

    public BleCharacteristic setRetryCount(int i10) {
        this.retryCount = i10;
        return this;
    }

    public String toString() {
        return "BleCharacteristic{serviceUUID=" + UuidUtil.read16BitUUID(this.serviceUUID) + ", characteristicUUID=" + UuidUtil.read16BitUUID(this.characteristicUUID) + ", requiredProperty=" + this.requiredProperty + ", retryLimit=" + this.retryLimit + ", retryCount=" + this.retryCount + ", enable=" + this.enable + '}';
    }

    public BleCharacteristic(UUID uuid, UUID uuid2, int i10) {
        this(uuid, uuid2, i10, 2);
    }
}

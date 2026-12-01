package com.qix.library.legacysdk.internal.connection.adv;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class BleAdvertisementData {
    private final DeviceShape deviceShape;
    private final DeviceType deviceType;
    private final String errorMessage;
    private final String macAddress;
    private final int prefix;
    private final int projectNumber;
    private final byte[] rawData;
    private final int shapeTag;
    private final int typeTag;
    private final boolean valid;

    public BleAdvertisementData(boolean z10, int i10, int i11, DeviceShape deviceShape, DeviceType deviceType, int i12, String str, int i13, byte[] bArr, String str2) {
        this.valid = z10;
        this.shapeTag = i10;
        this.typeTag = i11;
        this.deviceShape = deviceShape;
        this.deviceType = deviceType;
        this.prefix = i12;
        this.macAddress = str;
        this.projectNumber = i13;
        this.rawData = bArr == null ? new byte[0] : bArr;
        this.errorMessage = str2;
    }

    public static BleAdvertisementData invalid(String str) {
        return new BleAdvertisementData(false, 0, 0, DeviceShape.SQUARE, DeviceType.WATCH, 0, "", 0, new byte[0], str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BleAdvertisementData bleAdvertisementData = (BleAdvertisementData) obj;
            if (this.valid == bleAdvertisementData.valid && this.shapeTag == bleAdvertisementData.shapeTag && this.typeTag == bleAdvertisementData.typeTag && this.prefix == bleAdvertisementData.prefix && this.projectNumber == bleAdvertisementData.projectNumber && this.deviceShape == bleAdvertisementData.deviceShape && this.deviceType == bleAdvertisementData.deviceType && this.macAddress.equals(bleAdvertisementData.macAddress) && Arrays.equals(this.rawData, bleAdvertisementData.rawData) && this.errorMessage.equals(bleAdvertisementData.errorMessage)) {
                return true;
            }
        }
        return false;
    }

    public DeviceShape getDeviceShape() {
        return this.deviceShape;
    }

    public DeviceType getDeviceType() {
        return this.deviceType;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public int getPrefix() {
        return this.prefix;
    }

    public int getProjectNumber() {
        return this.projectNumber;
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public int getShapeTag() {
        return this.shapeTag;
    }

    public int getTypeTag() {
        return this.typeTag;
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.valid) * 31) + this.shapeTag) * 31) + this.typeTag) * 31) + this.deviceShape.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.prefix) * 31) + this.macAddress.hashCode()) * 31) + this.projectNumber) * 31) + Arrays.hashCode(this.rawData)) * 31) + this.errorMessage.hashCode();
    }

    public boolean isValid() {
        return this.valid;
    }

    public String toString() {
        if (!this.valid) {
            return "BleAdvertisementData{isValid=false, errorMessage='" + this.errorMessage + "'}";
        }
        return "BleAdvertisementData{shapeTag=0x" + Integer.toHexString(this.shapeTag).toUpperCase() + ", typeTag=0x" + Integer.toHexString(this.typeTag).toUpperCase() + ", deviceShape=" + this.deviceShape + ", deviceType=" + this.deviceType + ", prefix=0x" + Integer.toHexString(this.prefix).toUpperCase() + ", macAddress='" + this.macAddress + "', projectNumber=" + this.projectNumber + '}';
    }
}

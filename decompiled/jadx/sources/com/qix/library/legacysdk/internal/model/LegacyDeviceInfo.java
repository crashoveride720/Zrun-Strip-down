package com.qix.library.legacysdk.internal.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyDeviceInfo {
    public final String firmwareVersion;
    public final byte[] functionBytes;
    public final int memoryKb;
    public final int pictureHeight;
    public final int pictureWidth;

    public LegacyDeviceInfo(int i10, int i11, int i12, String str, byte[] bArr) {
        this.memoryKb = i10;
        this.pictureWidth = i11;
        this.pictureHeight = i12;
        this.firmwareVersion = str;
        this.functionBytes = bArr == null ? new byte[0] : bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LegacyDeviceInfo legacyDeviceInfo = (LegacyDeviceInfo) obj;
            if (this.memoryKb == legacyDeviceInfo.memoryKb && this.pictureWidth == legacyDeviceInfo.pictureWidth && this.pictureHeight == legacyDeviceInfo.pictureHeight && this.firmwareVersion.equals(legacyDeviceInfo.firmwareVersion) && Arrays.equals(this.functionBytes, legacyDeviceInfo.functionBytes)) {
                return true;
            }
        }
        return false;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public byte[] getFunctionBytes() {
        return this.functionBytes;
    }

    public int getMemoryKb() {
        return this.memoryKb;
    }

    public int getPictureHeight() {
        return this.pictureHeight;
    }

    public int getPictureWidth() {
        return this.pictureWidth;
    }

    public int hashCode() {
        return (((((((this.memoryKb * 31) + this.pictureWidth) * 31) + this.pictureHeight) * 31) + this.firmwareVersion.hashCode()) * 31) + Arrays.hashCode(this.functionBytes);
    }
}

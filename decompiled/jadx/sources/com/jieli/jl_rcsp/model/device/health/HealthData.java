package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class HealthData {
    public byte[] data;
    public byte subMask;
    public int type;
    public int version;

    public HealthData(int i10, byte b10, byte[] bArr, int i11) {
        this.type = i10;
        this.subMask = b10;
        this.data = bArr;
        this.version = i11;
    }

    public String toString() {
        return "healthData : type=" + this.type + ", subMask=" + ((int) this.subMask) + ",version=" + this.version + ", data=" + CHexConver.byte2HexStr(this.data);
    }
}

package com.jieli.jl_bt_ota.model.response.device;

import com.jieli.jl_bt_ota.interfaces.command.IDataOp;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class ProtocolVersion implements IDataOp {
    private int versionCode;
    private String versionName;

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        byte b10 = bArr[0];
        this.versionCode = CHexConver.byteToInt(b10);
        this.versionName = CommonUtil.formatString("%d.%d", Integer.valueOf((b10 >> 4) & 15), Integer.valueOf(b10 & 15));
        return 1;
    }

    public ProtocolVersion setVersionCode(int i10) {
        this.versionCode = i10;
        return this;
    }

    public ProtocolVersion setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public byte[] toData() {
        return new byte[]{CHexConver.intToByte(this.versionCode)};
    }

    public String toString() {
        return "ProtocolVersion{versionCode=" + this.versionCode + ", versionName='" + this.versionName + "'}";
    }
}

package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class SetADVInfoParam extends BaseParameter {
    private byte[] payload;

    public SetADVInfoParam(byte[] bArr) {
        this.payload = bArr;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = this.payload;
        return bArr == null ? new byte[0] : bArr;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public byte[] getPayload() {
        return this.payload;
    }

    public SetADVInfoParam setPayload(byte[] bArr) {
        this.payload = bArr;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "SetADVInfoParam{payload=" + CHexConver.byte2HexStr(this.payload) + '}';
    }
}

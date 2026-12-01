package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class InquireUpdateParam extends BaseParameter {
    private byte[] updateFileFlagData;

    public InquireUpdateParam() {
        this(new byte[0]);
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = this.updateFileFlagData;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getUpdateFileFlagData() {
        return this.updateFileFlagData;
    }

    public InquireUpdateParam setUpdateFileFlagData(byte[] bArr) {
        this.updateFileFlagData = bArr;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "InquireUpdateParam{updateFileFlagData=" + CHexConver.byte2HexStr(this.updateFileFlagData) + '}';
    }

    public InquireUpdateParam(byte[] bArr) {
        this.updateFileFlagData = bArr;
    }
}

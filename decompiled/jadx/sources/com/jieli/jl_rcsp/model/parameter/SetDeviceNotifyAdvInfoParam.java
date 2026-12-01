package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;

/* JADX INFO: loaded from: classes4.dex */
public class SetDeviceNotifyAdvInfoParam extends BaseParameter {

    /* JADX INFO: renamed from: op */
    private int f65115op;

    public SetDeviceNotifyAdvInfoParam(int i10) {
        this.f65115op = i10;
    }

    public int getOp() {
        return this.f65115op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.f65115op};
    }

    public SetDeviceNotifyAdvInfoParam setOp(int i10) {
        this.f65115op = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "SetDeviceNotifyAdvInfoParam{op=" + this.f65115op + "} ";
    }
}

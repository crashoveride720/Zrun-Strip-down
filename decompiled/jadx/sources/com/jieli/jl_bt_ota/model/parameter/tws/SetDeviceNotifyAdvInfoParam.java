package com.jieli.jl_bt_ota.model.parameter.tws;

import com.jieli.jl_bt_ota.model.base.BaseParameter;

/* JADX INFO: loaded from: classes4.dex */
public class SetDeviceNotifyAdvInfoParam extends BaseParameter {

    /* JADX INFO: renamed from: op */
    private int f64597op;

    public SetDeviceNotifyAdvInfoParam(int i10) {
        this.f64597op = i10;
    }

    public int getOp() {
        return this.f64597op;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.f64597op};
    }

    public SetDeviceNotifyAdvInfoParam setOp(int i10) {
        this.f64597op = i10;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        return "SetDeviceNotifyAdvInfoParam{op=" + this.f64597op + "} ";
    }
}

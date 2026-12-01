package com.jieli.jl_bt_ota.model.parameter.tws;

import com.jieli.jl_bt_ota.model.base.BaseParameter;
import com.jieli.jl_bt_ota.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class RequestAdvOpParam extends BaseParameter {

    /* JADX INFO: renamed from: op */
    private int f64596op;

    public RequestAdvOpParam(int i10) {
        this.f64596op = i10;
    }

    public int getOp() {
        return this.f64596op;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[CHexConver.intToByte(this.f64596op)];
    }

    public RequestAdvOpParam setOp(int i10) {
        this.f64596op = i10;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        return "RequestAdvOpParam{op=" + this.f64596op + "} ";
    }
}

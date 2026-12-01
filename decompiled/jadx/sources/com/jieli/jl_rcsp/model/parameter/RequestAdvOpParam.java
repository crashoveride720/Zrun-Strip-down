package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class RequestAdvOpParam extends BaseParameter {

    /* JADX INFO: renamed from: op */
    private int f65113op;

    public RequestAdvOpParam(int i10) {
        this.f65113op = i10;
    }

    public int getOp() {
        return this.f65113op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[CHexConver.intToByte(this.f65113op)];
    }

    public RequestAdvOpParam setOp(int i10) {
        this.f65113op = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "RequestAdvOpParam{op=" + this.f65113op + "} ";
    }
}

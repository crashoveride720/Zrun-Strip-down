package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyFileTransferParam extends BaseParameter {

    /* JADX INFO: renamed from: op */
    private int f65112op;

    public NotifyFileTransferParam(int i10) {
        setOp(i10);
    }

    public int getOp() {
        return this.f65112op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{CHexConver.intToByte(this.f65112op)};
    }

    public NotifyFileTransferParam setOp(int i10) {
        this.f65112op = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "NotifyFileTransferParam{op=" + this.f65112op + "} ";
    }

    public NotifyFileTransferParam() {
        this(0);
    }
}

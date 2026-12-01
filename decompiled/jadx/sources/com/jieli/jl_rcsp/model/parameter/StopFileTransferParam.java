package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class StopFileTransferParam extends BaseParameter {
    private int reason;

    public StopFileTransferParam(int i10) {
        this.reason = i10;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{CHexConver.intToByte(this.reason)};
    }

    public int getReason() {
        return this.reason;
    }

    public void setReason(int i10) {
        this.reason = i10;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "StopFileTransferParam{reason=" + this.reason + '}';
    }
}

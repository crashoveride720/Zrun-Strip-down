package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyPhoneNumberPlayModeParam extends BaseParameter {
    private int mode;

    public NotifyPhoneNumberPlayModeParam(int i10) {
        setMode(i10);
    }

    public int getMode() {
        return this.mode;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{CHexConver.intToByte(this.mode)};
    }

    public NotifyPhoneNumberPlayModeParam setMode(int i10) {
        this.mode = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "NotifyPhoneNumberPlayModeParam{mode=" + this.mode + "} ";
    }

    public NotifyPhoneNumberPlayModeParam() {
        this(0);
    }
}

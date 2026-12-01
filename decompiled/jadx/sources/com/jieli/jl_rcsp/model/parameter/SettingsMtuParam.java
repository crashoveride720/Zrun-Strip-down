package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class SettingsMtuParam extends BaseParameter {
    private final int mtu;

    public SettingsMtuParam(int i10) {
        this.mtu = i10;
    }

    public int getMtu() {
        return this.mtu;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return CHexConver.int2byte2(this.mtu);
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "SettingsMtuParam{mtu=" + this.mtu + '}';
    }
}

package com.jieli.jl_bt_ota.model.command;

import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.parameter.CustomParam;
import com.jieli.jl_bt_ota.model.response.CustomResponse;

/* JADX INFO: loaded from: classes4.dex */
public class CustomCmd extends CommandBase<CustomParam, CustomResponse> {
    public CustomCmd(int i10, CustomParam customParam) {
        super(255, CustomCmd.class.getSimpleName(), i10);
        setParam(customParam);
    }

    public CustomCmd(CustomParam customParam) {
        this(2, customParam);
    }
}

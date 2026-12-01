package com.jieli.jl_bt_ota.model.command;

import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.base.CommonResponse;
import com.jieli.jl_bt_ota.model.parameter.DataParam;

/* JADX INFO: loaded from: classes4.dex */
public class DataCmd extends CommandBase<DataParam, CommonResponse> {
    public DataCmd(int i10, DataParam dataParam) {
        super(1, DataCmd.class.getSimpleName(), i10);
        setParam(dataParam);
    }

    public DataCmd(DataParam dataParam) {
        this(1, dataParam);
    }
}

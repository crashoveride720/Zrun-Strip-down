package com.jieli.jl_rcsp.model.command.data;

import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.model.parameter.DataParam;

/* JADX INFO: loaded from: classes4.dex */
public class DataCmd extends CommandBase<DataParam, CommonResponse> {
    public DataCmd(DataParam dataParam, int i10) {
        super(1, DataCmd.class.getSimpleName(), i10);
        setParam(dataParam);
    }

    public DataCmd(DataParam dataParam) {
        this(dataParam, 1);
    }
}

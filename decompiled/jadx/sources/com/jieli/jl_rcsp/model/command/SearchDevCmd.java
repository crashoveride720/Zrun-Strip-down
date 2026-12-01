package com.jieli.jl_rcsp.model.command;

import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.parameter.SearchDevParam;
import com.jieli.jl_rcsp.model.response.SearchDevResponse;

/* JADX INFO: loaded from: classes4.dex */
public class SearchDevCmd extends CommandBase<SearchDevParam, SearchDevResponse> {
    public SearchDevCmd(int i10, SearchDevParam searchDevParam) {
        super(25, SearchDevCmd.class.getSimpleName(), i10);
        setParam(searchDevParam);
    }

    public SearchDevCmd(SearchDevParam searchDevParam) {
        this(2, searchDevParam);
    }
}

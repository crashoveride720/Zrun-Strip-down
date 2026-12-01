package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.CommandWithResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
public class CancelLargeFileTransferCmd extends CommandWithResponse<CommonResponse> {
    public CancelLargeFileTransferCmd() {
        super(30, CancelLargeFileTransferCmd.class.getSimpleName());
    }
}

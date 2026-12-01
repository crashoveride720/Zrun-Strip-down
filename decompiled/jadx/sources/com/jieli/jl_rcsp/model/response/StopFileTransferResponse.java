package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class StopFileTransferResponse extends CommonResponse {
    private int reason = 0;

    public int getReason() {
        return this.reason;
    }

    public StopFileTransferResponse setReason(int i10) {
        this.reason = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "StopFileTransferResponse{reason=" + this.reason + '}';
    }
}

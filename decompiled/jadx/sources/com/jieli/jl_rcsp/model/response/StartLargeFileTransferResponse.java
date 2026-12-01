package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
public class StartLargeFileTransferResponse extends CommonResponse {
    private short transferMtu;

    public StartLargeFileTransferResponse() {
        this.transferMtu = (short) 265;
    }

    public short getTransferMtu() {
        return this.transferMtu;
    }

    public void setTransferMtu(short s10) {
        this.transferMtu = s10;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "StartLargeFileTransferResponse{transferMtu=" + ((int) this.transferMtu) + '}';
    }

    public StartLargeFileTransferResponse(short s10) {
        this.transferMtu = s10;
    }
}

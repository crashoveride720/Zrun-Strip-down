package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
public class SetADVResponse extends CommonResponse {
    private int result;

    public SetADVResponse(int i10) {
        setResult(i10);
    }

    public int getResult() {
        return this.result;
    }

    public SetADVResponse setResult(int i10) {
        this.result = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "SetADVResponse{result=" + this.result + "} ";
    }

    public SetADVResponse() {
    }
}

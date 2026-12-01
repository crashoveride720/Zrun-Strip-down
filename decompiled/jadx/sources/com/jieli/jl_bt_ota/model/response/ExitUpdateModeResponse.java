package com.jieli.jl_bt_ota.model.response;

import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
public class ExitUpdateModeResponse extends CommonResponse {
    private int result;

    public ExitUpdateModeResponse(int i10) {
        this.result = i10;
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        return "ExitUpdateModeResponse{result=" + this.result + '}';
    }
}

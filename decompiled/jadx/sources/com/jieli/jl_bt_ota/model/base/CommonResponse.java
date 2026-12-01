package com.jieli.jl_bt_ota.model.base;

/* JADX INFO: loaded from: classes4.dex */
public class CommonResponse extends BaseResponse {
    private int xmOpCode = -1;

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public CommonResponse setXmOpCode(int i10) {
        this.xmOpCode = i10;
        return this;
    }

    public String toString() {
        return "CommonResponse{xmOpCode=" + this.xmOpCode + '}';
    }
}

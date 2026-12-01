package com.jieli.jl_rcsp.model.base;

/* JADX INFO: loaded from: classes4.dex */
public class CommonResponse extends BaseResponse {
    private int xmOpCode = -1;

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public void setXmOpCode(int i10) {
        this.xmOpCode = i10;
    }

    public String toString() {
        return "CommonResponse{xmOpCode=" + this.xmOpCode + '}';
    }
}

package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class AIOperateResponse extends CommonResponse {
    private byte[] data;
    private int result;

    public AIOperateResponse(int i10) {
        setResult(i10);
    }

    public byte[] getData() {
        return this.data;
    }

    public int getResult() {
        return this.result;
    }

    public AIOperateResponse setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public AIOperateResponse setResult(int i10) {
        this.result = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "AIOperateResponse{result=" + this.result + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
    }
}

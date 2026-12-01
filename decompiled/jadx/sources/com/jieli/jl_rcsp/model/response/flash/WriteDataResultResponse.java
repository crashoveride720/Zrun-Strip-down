package com.jieli.jl_rcsp.model.response.flash;

import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class WriteDataResultResponse extends ExternalFlashIOCtrlResponse {
    private int leftSize;

    public WriteDataResultResponse(int i10, int i11) {
        super(i10, CHexConver.int2byte2(i11));
        this.leftSize = i11;
    }

    public int getLeftSize() {
        return this.leftSize;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length < 2) {
            return 0;
        }
        this.leftSize = ByteBuffer.wrap(responseData).getShort();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "WriteDataResultResponse{result=" + getResult() + ", leftSize=" + this.leftSize + '}';
    }

    public WriteDataResultResponse() {
        this(-1, 0);
    }
}

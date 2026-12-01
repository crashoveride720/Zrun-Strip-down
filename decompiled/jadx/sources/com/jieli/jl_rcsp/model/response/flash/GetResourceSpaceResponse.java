package com.jieli.jl_rcsp.model.response.flash;

import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class GetResourceSpaceResponse extends ExternalFlashIOCtrlResponse {
    private int resourceSpace;

    public GetResourceSpaceResponse(int i10, int i11) {
        super(i10, CHexConver.intToBigBytes(i11));
        this.resourceSpace = i11;
    }

    public long getRealResourceSpace() {
        return ((long) this.resourceSpace) * 1024;
    }

    public int getResourceSpace() {
        return this.resourceSpace;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length < 4) {
            return 0;
        }
        this.resourceSpace = ByteBuffer.wrap(responseData).getInt();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "GetResourceSpaceResponse{result=" + getResult() + ", resourceSpace=" + this.resourceSpace + '}';
    }

    public GetResourceSpaceResponse() {
        this(-1, 0);
    }
}

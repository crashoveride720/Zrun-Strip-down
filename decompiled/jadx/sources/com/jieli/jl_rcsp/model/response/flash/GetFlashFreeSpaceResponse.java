package com.jieli.jl_rcsp.model.response.flash;

import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class GetFlashFreeSpaceResponse extends ExternalFlashIOCtrlResponse {
    private int freeSpace;

    public GetFlashFreeSpaceResponse(int i10, int i11) {
        super(i10, CHexConver.intToBigBytes(i11));
        this.freeSpace = i11;
    }

    public int getFreeSpace() {
        return this.freeSpace;
    }

    public long getRealFreeSpace() {
        return ((long) this.freeSpace) * 1024;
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
        this.freeSpace = ByteBuffer.wrap(responseData).getInt();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "GetFlashFreeSpaceResponse{result=" + getResult() + ", freeSpace=" + this.freeSpace + '}';
    }

    public GetFlashFreeSpaceResponse() {
        this(-1, 0);
    }
}

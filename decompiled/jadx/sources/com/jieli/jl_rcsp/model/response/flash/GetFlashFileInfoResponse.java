package com.jieli.jl_rcsp.model.response.flash;

import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class GetFlashFileInfoResponse extends ExternalFlashIOCtrlResponse {
    private short crc;
    private int fileSize;

    public GetFlashFileInfoResponse(int i10, int i11, short s10) {
        super(i10, buildResponseData(i11, s10));
        this.fileSize = i11;
        this.crc = s10;
    }

    private static byte[] buildResponseData(int i10, int i11) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
            byteArrayOutputStream.write(CHexConver.int2byte2(i11));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public short getCrc() {
        return this.crc;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length < 6) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
        this.fileSize = byteBufferWrap.getInt();
        this.crc = byteBufferWrap.getShort();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "GetFlashFileInfoResponse{result=" + getResult() + ", fileSize=" + this.fileSize + ", crc=" + ((int) this.crc) + '}';
    }

    public GetFlashFileInfoResponse() {
        this(-1, 0, (short) 0);
    }
}

package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalFlashIOCtrlResponse extends CommonResponse implements IDataOp {
    private byte[] responseData;
    private int result;

    public ExternalFlashIOCtrlResponse() {
        this(-1, new byte[0]);
    }

    public byte[] getResponseData() {
        return this.responseData;
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.result = CHexConver.byteToInt(byteBufferWrap.get());
        this.responseData = new byte[byteBufferWrap.remaining()];
        if (byteBufferWrap.hasRemaining()) {
            byteBufferWrap.get(this.responseData);
        }
        return bArr.length;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.result);
            byteArrayOutputStream.write(this.responseData);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "ExternalFlashIOCtrlResponse{result=" + this.result + ", responseData=" + CHexConver.byte2HexStr(this.responseData) + '}';
    }

    public ExternalFlashIOCtrlResponse(int i10) {
        this(i10, new byte[0]);
    }

    public ExternalFlashIOCtrlResponse(int i10, byte[] bArr) {
        this.result = i10;
        this.responseData = bArr;
    }
}

package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class WriteDataParam extends ExternalFlashIOCtrlParam {
    private byte[] data;
    private int offset;

    public WriteDataParam(int i10, int i11, byte[] bArr) {
        super(0, i10, buildPayload(i11, bArr));
        this.offset = i11;
        this.data = bArr;
    }

    private static byte[] buildPayload(int i10, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
            byteArrayOutputStream.write(bArr);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] getData() {
        return this.data;
    }

    public int getOffset() {
        return this.offset;
    }

    public boolean isFinalData() {
        return getFlag() == 0;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 > 0) {
            if (getOp() != 0) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length < 4) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
            this.offset = byteBufferWrap.getInt();
            this.data = new byte[byteBufferWrap.remaining()];
            if (byteBufferWrap.remaining() > 0) {
                byteBufferWrap.get(this.data);
            }
        }
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "WriteDataParam{flag=" + getFlag() + ", offset=" + this.offset + ", data=" + this.data.length + '}';
    }

    public WriteDataParam(int i10, byte[] bArr) {
        this(1, i10, bArr);
    }

    public WriteDataParam() {
        this(0, 0, new byte[0]);
    }
}

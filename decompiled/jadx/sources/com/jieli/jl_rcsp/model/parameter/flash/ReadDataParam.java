package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ReadDataParam extends ExternalFlashIOCtrlParam {
    private int offset;
    private int size;

    public ReadDataParam(int i10, int i11, int i12) {
        super(1, i10, buildPayload(i11, i12));
        this.offset = i11;
        this.size = i12;
    }

    private static byte[] buildPayload(int i10, int i11) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
            byteArrayOutputStream.write(CHexConver.int2byte2(i11));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getOffset() {
        return this.offset;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isFinalData() {
        return getFlag() == 0;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0 || getOp() != 1) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length < 6) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        this.offset = byteBufferWrap.getInt();
        this.size = byteBufferWrap.getShort();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "ReadDataParam{flag=" + getFlag() + ", offset=" + this.offset + ", size=" + this.size + '}';
    }

    public ReadDataParam(int i10, int i11) {
        this(1, i10, i11);
    }

    public ReadDataParam() {
        this(0, 0, 0);
    }
}

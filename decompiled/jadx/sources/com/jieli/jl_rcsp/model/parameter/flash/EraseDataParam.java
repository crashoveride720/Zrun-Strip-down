package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class EraseDataParam extends ExternalFlashIOCtrlParam {
    private int clusterSize;
    private int offset;

    public EraseDataParam(int i10, int i11) {
        super(4, 0, buildPayload(i10, i11));
        this.offset = i10;
        this.clusterSize = i11;
    }

    private static byte[] buildPayload(int i10, int i11) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
            byteArrayOutputStream.write(CHexConver.int2byte2(i11));
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getClusterSize() {
        return this.clusterSize;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (getOp() != 4) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length < 6) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        this.offset = byteBufferWrap.getInt();
        this.clusterSize = byteBufferWrap.getShort();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "EraseDataParam{offset=" + this.offset + ", clusterSize=" + this.clusterSize + '}';
    }

    public EraseDataParam() {
        this(0, 0);
    }
}

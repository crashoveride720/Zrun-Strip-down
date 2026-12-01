package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class QueryWriteResultParam extends ExternalFlashIOCtrlParam {
    private short crc;

    public QueryWriteResultParam(int i10, short s10) {
        super(8, i10, CHexConver.shortToBigBytes(s10));
        this.crc = s10;
    }

    public short getCrc() {
        return this.crc;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0 || getOp() != 8) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length < 2) {
            return i10;
        }
        this.crc = ByteBuffer.wrap(payload).getShort();
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "QueryWriteResultParam{flag=" + getFlag() + ", crc=" + ((int) this.crc) + '}';
    }

    public QueryWriteResultParam() {
        this(0, (short) 0);
    }
}

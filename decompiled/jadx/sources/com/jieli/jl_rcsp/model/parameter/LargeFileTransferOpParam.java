package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class LargeFileTransferOpParam extends BaseParameter {
    private short buffer;
    private int offset;

    /* JADX INFO: renamed from: op */
    private byte f65111op;

    public LargeFileTransferOpParam(byte b10, short s10, int i10) {
        this.buffer = s10;
        this.offset = i10;
        this.f65111op = b10;
    }

    public short getBuffer() {
        return this.buffer;
    }

    public int getOffset() {
        return this.offset;
    }

    public byte getOp() {
        return this.f65111op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = new byte[7];
        bArr[0] = this.f65111op;
        System.arraycopy(CHexConver.shortToBigBytes(this.buffer), 0, bArr, 1, 2);
        System.arraycopy(CHexConver.intToBigBytes(this.offset), 0, bArr, 3, 4);
        return bArr;
    }

    public void setBuffer(short s10) {
        this.buffer = s10;
    }

    public void setOffset(int i10) {
        this.offset = i10;
    }

    public void setOp(byte b10) {
        this.f65111op = b10;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "LargeFileTransferOpParam{buffer=" + ((int) this.buffer) + ", offset=" + this.offset + ", op=" + ((int) this.f65111op) + '}';
    }
}

package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalFlashIOCtrlParam extends BaseParameter implements IDataOp {
    private int flag;

    /* JADX INFO: renamed from: op */
    private int f65110op;
    private byte[] payload;

    public ExternalFlashIOCtrlParam(int i10, int i11, byte[] bArr) {
        this.f65110op = i10;
        this.flag = i11;
        this.payload = bArr;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOp() {
        return this.f65110op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return toData();
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public byte[] getPayload() {
        return this.payload;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f65110op = CHexConver.byteToInt(byteBufferWrap.get());
        this.flag = CHexConver.byteToInt(byteBufferWrap.get());
        this.payload = new byte[byteBufferWrap.remaining()];
        if (byteBufferWrap.remaining() > 0) {
            byteBufferWrap.get(this.payload);
        }
        return bArr.length;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.f65110op);
            byteArrayOutputStream.write(this.flag);
            byteArrayOutputStream.write(this.payload);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "ExternalFlashIOCtrlParam{op=" + ExternalFlashIOCtrlCmd.printFlashOpString(this.f65110op) + ", flag=" + this.flag + ", payload=" + CHexConver.byte2HexStr(this.payload) + '}';
    }

    public ExternalFlashIOCtrlParam() {
        this(0, 0, new byte[0]);
    }
}

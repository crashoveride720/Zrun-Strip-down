package com.jieli.jl_rcsp.model.device;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class IrkMessage implements IDataOp {
    private byte[] irkValue;
    private boolean isPaired;

    public IrkMessage(boolean z10, byte[] bArr) {
        this.isPaired = z10;
        this.irkValue = bArr;
    }

    public byte[] getIrkValue() {
        return this.irkValue;
    }

    public boolean isPaired() {
        return this.isPaired;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        boolean z10 = CHexConver.byteToInt(byteBufferWrap.get()) == 1;
        int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
        if (iByteToInt > byteBufferWrap.remaining()) {
            return 0;
        }
        setPaired(z10);
        byte[] bArr2 = new byte[iByteToInt];
        this.irkValue = bArr2;
        byteBufferWrap.get(bArr2);
        return byteBufferWrap.position();
    }

    public IrkMessage setIrkValue(byte[] bArr) {
        this.irkValue = bArr;
        return this;
    }

    public IrkMessage setPaired(boolean z10) {
        this.isPaired = z10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.isPaired ? 1 : 0);
        byte[] bArr = this.irkValue;
        int length = bArr == null ? 0 : bArr.length;
        byteArrayOutputStream.write(length);
        if (length > 0) {
            try {
                byteArrayOutputStream.write(this.irkValue);
            } catch (IOException unused) {
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "IrkMessage{isPaired=" + this.isPaired + ", irkValue=" + CHexConver.byte2HexStr(this.irkValue) + '}';
    }

    public IrkMessage() {
        this(false, new byte[0]);
    }
}

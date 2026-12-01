package com.jieli.jl_rcsp.model.device;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class AttrBean implements IDataOp {
    private byte[] attrData;
    private byte type;

    public byte[] getAttrData() {
        return this.attrData;
    }

    public byte[] getData() {
        return toData();
    }

    public byte getType() {
        return this.type;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr != null && bArr.length >= 1) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
            if (iByteToInt >= 1 && iByteToInt <= byteBufferWrap.remaining()) {
                setType(byteBufferWrap.get());
                byte[] bArr2 = new byte[iByteToInt - 1];
                byteBufferWrap.get(bArr2);
                setAttrData(bArr2);
                return byteBufferWrap.position();
            }
        }
        return 0;
    }

    public AttrBean setAttrData(byte[] bArr) {
        this.attrData = bArr;
        return this;
    }

    public AttrBean setType(byte b10) {
        this.type = b10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = this.attrData;
            int length = bArr == null ? 0 : bArr.length;
            byteArrayOutputStream.write(length + 1);
            byteArrayOutputStream.write(this.type);
            if (length > 0) {
                byteArrayOutputStream.write(this.attrData);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "AttrBean{type=" + ((int) this.type) + ", attrData=" + CHexConver.byte2HexStr(this.attrData) + '}';
    }
}

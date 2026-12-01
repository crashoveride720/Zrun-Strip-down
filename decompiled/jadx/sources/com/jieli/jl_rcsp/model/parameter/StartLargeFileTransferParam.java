package com.jieli.jl_rcsp.model.parameter;

import com.baidu.p057b.p065d.C3573d;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class StartLargeFileTransferParam extends BaseParameter implements IDataOp {
    private short crc16;
    private byte[] filePath;
    private int fileSize;

    public StartLargeFileTransferParam(byte[] bArr) {
        this.filePath = new byte[0];
        parse(bArr);
    }

    public short getCrc16() {
        return this.crc16;
    }

    public byte[] getFilePath() {
        return this.filePath;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return toData();
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 6) {
            return 0;
        }
        this.fileSize = CHexConver.bytesToInt(bArr, 0, 4);
        this.crc16 = (short) CHexConver.bytesToInt(bArr, 4, 2);
        if (6 >= bArr.length) {
            return 6;
        }
        int length = bArr.length - 6;
        byte[] bArr2 = new byte[length];
        this.filePath = bArr2;
        System.arraycopy(bArr, 6, bArr2, 0, length);
        return this.filePath.length + 6;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.fileSize));
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc16));
            byteArrayOutputStream.write(this.filePath);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "StartLargeFileTransferParam{filePath=" + CHexConver.byte2HexStr(this.filePath) + ", fileSize=" + this.fileSize + ", crc16=" + ((int) this.crc16) + '}';
    }

    public StartLargeFileTransferParam(byte[] bArr, int i10, short s10) {
        this.filePath = bArr;
        this.fileSize = i10;
        this.crc16 = s10;
    }
}

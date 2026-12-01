package com.jieli.jl_rcsp.model.response.device;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class FileConfiguration implements IDataOp {
    private boolean getFileByNameWithDev;
    private boolean isSupportSmallFileTransfer;
    private boolean supportPackageCrc16;

    public boolean isGetFileByNameWithDev() {
        return this.getFileByNameWithDev;
    }

    public boolean isSupportPackageCrc16() {
        return this.supportPackageCrc16;
    }

    public boolean isSupportSmallFileTransfer() {
        return this.isSupportSmallFileTransfer;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        int i10 = ByteBuffer.wrap(bArr).getInt();
        setSupportPackageCrc16(CHexConver.readBitValue(i10, 0)).setGetFileByNameWithDev(CHexConver.readBitValue(i10, 1)).setSupportSmallFileTransfer(CHexConver.readBitValue(i10, 2));
        return 4;
    }

    public FileConfiguration setGetFileByNameWithDev(boolean z10) {
        this.getFileByNameWithDev = z10;
        return this;
    }

    public FileConfiguration setSupportPackageCrc16(boolean z10) {
        this.supportPackageCrc16 = z10;
        return this;
    }

    public FileConfiguration setSupportSmallFileTransfer(boolean z10) {
        this.isSupportSmallFileTransfer = z10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(CHexConver.writeBitValue(CHexConver.writeBitValue(CHexConver.writeBitValue(0, 0, this.supportPackageCrc16), 1, this.getFileByNameWithDev), 2, this.isSupportSmallFileTransfer)));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "FileConfiguration{supportPackageCrc16=" + this.supportPackageCrc16 + ", getFileByNameWithDev=" + this.getFileByNameWithDev + ", isSupportSmallFileTransfer=" + this.isSupportSmallFileTransfer + '}';
    }
}

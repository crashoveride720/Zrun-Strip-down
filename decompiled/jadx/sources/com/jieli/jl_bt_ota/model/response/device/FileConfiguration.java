package com.jieli.jl_bt_ota.model.response.device;

import com.jieli.jl_bt_ota.interfaces.command.IDataOp;
import com.jieli.jl_bt_ota.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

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

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        byte b10 = bArr[0];
        setSupportPackageCrc16(CHexConver.checkBitValue(b10, 0)).setGetFileByNameWithDev(CHexConver.checkBitValue(b10, 1)).setSupportSmallFileTransfer(CHexConver.checkBitValue(b10, 2));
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

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[4];
            bArr[0] = CHexConver.setBitValue(CHexConver.setBitValue(CHexConver.setBitValue((byte) 0, 0, this.supportPackageCrc16), 1, this.getFileByNameWithDev), 2, this.isSupportSmallFileTransfer);
            byteArrayOutputStream.write(bArr);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "FileConfiguration{supportPackageCrc16=" + this.supportPackageCrc16 + ", getFileByNameWithDev=" + this.getFileByNameWithDev + ", isSupportSmallFileTransfer=" + this.isSupportSmallFileTransfer + '}';
    }
}

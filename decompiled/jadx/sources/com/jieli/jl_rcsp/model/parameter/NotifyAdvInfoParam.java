package com.jieli.jl_rcsp.model.parameter;

import com.baidu.p057b.p065d.C3573d;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyAdvInfoParam extends BaseParameter implements IDataOp {
    private int action;
    private int chargingBinQuantity;
    private int connectWay;
    private int deviceType;
    private String edrAddr;
    private boolean isDeviceCharging;
    private boolean isLeftCharging;
    private boolean isRightCharging;
    private int leftDeviceQuantity;
    private int pid;
    private int rightDeviceQuantity;
    private int seq;
    private boolean showDialog = true;
    private int uid;
    private int version;
    private int vid;

    public int getAction() {
        return this.action;
    }

    public int getChargingBinQuantity() {
        return this.chargingBinQuantity;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getLeftDeviceQuantity() {
        return this.leftDeviceQuantity;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return toData();
    }

    public int getPid() {
        return this.pid;
    }

    public int getRightDeviceQuantity() {
        return this.rightDeviceQuantity;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVersion() {
        return this.version;
    }

    public int getVid() {
        return this.vid;
    }

    public boolean isDeviceCharging() {
        return this.isDeviceCharging;
    }

    public boolean isLeftCharging() {
        return this.isLeftCharging;
    }

    public boolean isRightCharging() {
        return this.isRightCharging;
    }

    public boolean isShowDialog() {
        return this.showDialog;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 18) {
            return 0;
        }
        this.vid = CHexConver.bytesToInt(bArr, 0, 2);
        this.uid = CHexConver.bytesToInt(bArr, 2, 2);
        this.pid = CHexConver.bytesToInt(bArr, 4, 2);
        this.deviceType = bArr[6] >> 4;
        this.version &= 15;
        byte[] bArr2 = new byte[6];
        System.arraycopy(bArr, 7, bArr2, 0, 6);
        this.edrAddr = CHexConver.hexDataCovetToAddress(bArr2);
        this.action = CHexConver.byteToInt(bArr[13]);
        byte b10 = bArr[14];
        this.isLeftCharging = CHexConver.checkBitValue(b10, 7);
        this.leftDeviceQuantity = b10 & 127;
        byte b11 = bArr[15];
        this.isRightCharging = CHexConver.checkBitValue(b11, 7);
        this.rightDeviceQuantity = b11 & 127;
        byte b12 = bArr[16];
        this.isDeviceCharging = CHexConver.checkBitValue(b12, 7);
        this.chargingBinQuantity = b12 & 127;
        this.seq = CHexConver.byteToInt(bArr[17]);
        if (18 >= bArr.length) {
            return 18;
        }
        this.connectWay = CHexConver.checkBitValue(bArr[18], 0) ? 1 : 0;
        return 19;
    }

    public NotifyAdvInfoParam setAction(int i10) {
        this.action = i10;
        return this;
    }

    public NotifyAdvInfoParam setChargingBinQuantity(int i10) {
        this.chargingBinQuantity = i10;
        return this;
    }

    public NotifyAdvInfoParam setDeviceCharging(boolean z10) {
        this.isDeviceCharging = z10;
        return this;
    }

    public NotifyAdvInfoParam setDeviceType(int i10) {
        this.deviceType = i10;
        return this;
    }

    public NotifyAdvInfoParam setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public NotifyAdvInfoParam setLeftCharging(boolean z10) {
        this.isLeftCharging = z10;
        return this;
    }

    public NotifyAdvInfoParam setLeftDeviceQuantity(int i10) {
        this.leftDeviceQuantity = i10;
        return this;
    }

    public NotifyAdvInfoParam setPid(int i10) {
        this.pid = i10;
        return this;
    }

    public NotifyAdvInfoParam setRightCharging(boolean z10) {
        this.isRightCharging = z10;
        return this;
    }

    public NotifyAdvInfoParam setRightDeviceQuantity(int i10) {
        this.rightDeviceQuantity = i10;
        return this;
    }

    public NotifyAdvInfoParam setSeq(int i10) {
        this.seq = i10;
        return this;
    }

    public NotifyAdvInfoParam setShowDialog(boolean z10) {
        this.showDialog = z10;
        return this;
    }

    public NotifyAdvInfoParam setUid(int i10) {
        this.uid = i10;
        return this;
    }

    public NotifyAdvInfoParam setVersion(int i10) {
        this.version = i10;
        return this;
    }

    public NotifyAdvInfoParam setVid(int i10) {
        this.vid = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.vid));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.uid));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.pid));
            byteArrayOutputStream.write((byte) ((this.deviceType << 4) | (this.version & 15)));
            byte[] bArrAddressCovertToByteArray = CHexConver.addressCovertToByteArray(this.edrAddr);
            if (bArrAddressCovertToByteArray.length != 6) {
                bArrAddressCovertToByteArray = new byte[6];
            }
            byteArrayOutputStream.write(bArrAddressCovertToByteArray);
            byteArrayOutputStream.write(this.action);
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.leftDeviceQuantity), 7, this.isLeftCharging));
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.rightDeviceQuantity), 7, this.isRightCharging));
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.chargingBinQuantity), 7, this.isDeviceCharging));
            byteArrayOutputStream.write(this.seq);
            boolean z10 = true;
            if (this.connectWay != 1) {
                z10 = false;
            }
            byteArrayOutputStream.write(CHexConver.setBitValue((byte) 0, 0, z10));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "NotifyAdvInfoParam{pid=" + this.pid + ", vid=" + this.vid + ", uid=" + this.uid + ", chipType=" + this.deviceType + ", version=" + this.version + ", showDialog=" + this.showDialog + ", edrAddr='" + this.edrAddr + "', seq=" + this.seq + ", action=" + this.action + ", leftDeviceQuantity=" + this.leftDeviceQuantity + ", isLeftCharging=" + this.isLeftCharging + ", rightDeviceQuantity=" + this.rightDeviceQuantity + ", isRightCharging=" + this.isRightCharging + ", chargingBinQuantity=" + this.chargingBinQuantity + ", isDeviceCharging=" + this.isDeviceCharging + "} ";
    }
}

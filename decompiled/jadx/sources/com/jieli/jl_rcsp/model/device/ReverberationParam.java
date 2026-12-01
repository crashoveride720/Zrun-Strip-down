package com.jieli.jl_rcsp.model.device;

import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ReverberationParam {
    public static final int MASK = 1;
    private int depthValue;
    private boolean isOn;
    private int strengthValue;

    public ReverberationParam(boolean z10, int i10, int i11) {
        setOn(z10);
        setDepthValue(i10);
        setStrengthValue(i11);
    }

    public static ReverberationParam parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            return null;
        }
        return new ReverberationParam(bArr[0] == 1, CHexConver.bytesToInt(bArr, 1, 2), CHexConver.bytesToInt(bArr, 3, 2));
    }

    public int getDepthValue() {
        return this.depthValue;
    }

    public int getStrengthValue() {
        return this.strengthValue;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setDepthValue(int i10) {
        this.depthValue = i10;
    }

    public void setOn(boolean z10) {
        this.isOn = z10;
    }

    public void setStrengthValue(int i10) {
        this.strengthValue = i10;
    }

    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(CHexConver.intToByte(this.isOn ? 1 : 0));
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.depthValue));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.strengthValue));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "ReverberationParam{isOn=" + this.isOn + ", depthValue=" + this.depthValue + ", strengthValue=" + this.strengthValue + '}';
    }

    public ReverberationParam() {
    }
}

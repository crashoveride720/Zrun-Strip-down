package com.jieli.jl_rcsp.model.response;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalFlashMsgResponse extends CommonResponse implements IDataOp {
    private int blockSize;
    private int cluster;
    private int fatSize;
    private int flashSize;
    private String[] matchVersions = new String[0];
    private int receiveMtu;
    private int screenHeight;
    private int screenWidth;
    private int sysStatus;
    private int system;
    private int watchVersionCode;

    public int getBlockSize() {
        return this.blockSize;
    }

    public int getCluster() {
        return this.cluster;
    }

    public int getFatSize() {
        return this.fatSize;
    }

    public int getFlashSize() {
        return this.flashSize;
    }

    public String[] getMatchVersions() {
        return this.matchVersions;
    }

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public int getSysStatus() {
        return this.sysStatus;
    }

    public int getSystem() {
        return this.system;
    }

    public int getWatchVersionCode() {
        return this.watchVersionCode;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 18) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.flashSize = byteBufferWrap.getInt();
        this.fatSize = byteBufferWrap.getInt();
        this.system = CHexConver.byteToInt(byteBufferWrap.get());
        this.sysStatus = CHexConver.byteToInt(byteBufferWrap.get());
        this.watchVersionCode = byteBufferWrap.getShort();
        this.blockSize = byteBufferWrap.getShort();
        this.cluster = byteBufferWrap.getShort();
        int i10 = byteBufferWrap.getShort();
        if (i10 > byteBufferWrap.remaining()) {
            return 0;
        }
        byte[] bArr2 = new byte[i10];
        byteBufferWrap.get(bArr2);
        try {
            this.matchVersions = new String(bArr2).split(SystemInfoUtil.COMMA);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (byteBufferWrap.remaining() >= 2) {
            this.receiveMtu = byteBufferWrap.getShort();
        }
        if (byteBufferWrap.remaining() >= 2) {
            this.screenWidth = byteBufferWrap.getShort();
        }
        if (byteBufferWrap.remaining() >= 2) {
            this.screenHeight = byteBufferWrap.getShort();
        }
        return byteBufferWrap.position();
    }

    public ExternalFlashMsgResponse setBlockSize(int i10) {
        this.blockSize = i10;
        return this;
    }

    public ExternalFlashMsgResponse setCluster(int i10) {
        this.cluster = i10;
        return this;
    }

    public ExternalFlashMsgResponse setFatSize(int i10) {
        this.fatSize = i10;
        return this;
    }

    public ExternalFlashMsgResponse setFlashSize(int i10) {
        this.flashSize = i10;
        return this;
    }

    public ExternalFlashMsgResponse setMatchVersions(String[] strArr) {
        this.matchVersions = strArr;
        return this;
    }

    public ExternalFlashMsgResponse setReceiveMtu(int i10) {
        this.receiveMtu = i10;
        return this;
    }

    public ExternalFlashMsgResponse setScreenHeight(int i10) {
        this.screenHeight = i10;
        return this;
    }

    public ExternalFlashMsgResponse setScreenWidth(int i10) {
        this.screenWidth = i10;
        return this;
    }

    public ExternalFlashMsgResponse setSysStatus(int i10) {
        this.sysStatus = i10;
        return this;
    }

    public ExternalFlashMsgResponse setSystem(int i10) {
        this.system = i10;
        return this;
    }

    public ExternalFlashMsgResponse setWatchVersionCode(int i10) {
        this.watchVersionCode = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.flashSize));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.fatSize));
            byteArrayOutputStream.write(this.system);
            byteArrayOutputStream.write(this.sysStatus);
            byteArrayOutputStream.write(CHexConver.int2byte2(this.watchVersionCode));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.blockSize));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.cluster));
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            while (true) {
                String[] strArr = this.matchVersions;
                if (i10 >= strArr.length) {
                    break;
                }
                sb2.append(strArr[i10]);
                if (i10 != this.matchVersions.length - 1) {
                    sb2.append(SystemInfoUtil.COMMA);
                }
                i10++;
            }
            byte[] bytes = sb2.toString().getBytes();
            byteArrayOutputStream.write(CHexConver.int2byte2(bytes.length));
            byteArrayOutputStream.write(bytes);
            byteArrayOutputStream.write(CHexConver.int2byte2(this.receiveMtu));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.screenWidth));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.screenHeight));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "ExternalFlashMsgResponse{flashSize=" + this.flashSize + ", fatSize=" + this.fatSize + ", system=" + this.system + ", sysStatus=" + this.sysStatus + ", watchVersionCode=" + this.watchVersionCode + ", blockSize=" + this.blockSize + ", cluster=" + this.cluster + ", matchVersions=" + Arrays.toString(this.matchVersions) + ", receiveMtu=" + this.receiveMtu + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + '}';
    }
}

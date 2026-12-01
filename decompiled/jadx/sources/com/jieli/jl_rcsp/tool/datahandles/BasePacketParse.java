package com.jieli.jl_rcsp.tool.datahandles;

import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class BasePacketParse {

    /* JADX INFO: renamed from: a */
    public final String f65503a = BasePacketParse.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final ByteArrayOutputStream f65504b = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: c */
    public final byte[] f65505c = {-2, -36, -70};

    /* JADX INFO: renamed from: a */
    public final int m62892a(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        while (i10 < length) {
            if (bArr[i10] == -2) {
                int i12 = length - i10;
                byte[] bArr2 = this.f65505c;
                if (i12 < bArr2.length) {
                    m62895b(bArr, i10, i12);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i10, bArr3, 0, length2);
                if (Arrays.equals(bArr3, this.f65505c)) {
                    byte[] bArr4 = this.f65505c;
                    if (i12 <= bArr4.length + 4) {
                        m62895b(bArr, i10, i12);
                        return -1;
                    }
                    int length3 = bArr4.length + i10;
                    byte[] bArr5 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr5, 0, 2);
                    int iBytesToInt = CHexConver.bytesToInt(bArr5[0], bArr5[1]);
                    if (iBytesToInt > i11 - 8) {
                        JL_Log.m62994w(this.f65503a, "findValidRcspHeadIndex", RcspUtil.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i11)));
                    } else {
                        if (i12 <= this.f65505c.length + 4 + iBytesToInt) {
                            m62895b(bArr, i10, i12);
                            return -1;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i10 = length3 - 1;
                } else {
                    continue;
                }
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final BasePacket m62894b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i10 = 4;
        if (bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = CHexConver.byteToInt(bArr[1]);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 2, 2);
        BasePacket basePacket = new BasePacket();
        int iByteToInt2 = CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                basePacket.setStatus(CHexConver.byteToInt(bArr[4]));
                i10 = 5;
            }
            basePacket.setOpCodeSn(CHexConver.byteToInt(bArr[i10]));
            int i11 = i10 + 1;
            if (iByteToInt == 1) {
                basePacket.setXmOpCode(CHexConver.byteToInt(bArr[i11]));
                i11 = i10 + 2;
            }
            int i12 = iBytesToInt - (i11 - 4);
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            basePacket.setParamData(bArr2);
            JL_Log.m62984d(this.f65503a, "parsePacketData", RcspUtil.formatString("packet type : %d, opCode : %d(0x%X), sn :%d", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn())));
        }
        return basePacket;
    }

    public ArrayList<BasePacket> findPacketData(int i10, byte[] bArr) {
        if (i10 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<BasePacket> arrayList = new ArrayList<>();
        byte[] bArrM62893a = m62893a(bArr);
        int length = bArrM62893a.length;
        int i11 = 0;
        while (i11 < length) {
            int iM62892a = m62892a(bArrM62893a, i11, i10);
            if (iM62892a < this.f65505c.length) {
                JL_Log.m62990i(this.f65503a, "findPacketData", "No header data found. data : " + CHexConver.byte2HexStr(bArr));
                return arrayList;
            }
            int iBytesToInt = CHexConver.bytesToInt(bArrM62893a, iM62892a + 2, 2);
            int i12 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArrM62893a, iM62892a, bArr2, 0, i12);
            BasePacket basePacketM62894b = m62894b(bArr2);
            if (basePacketM62894b != null) {
                arrayList.add(basePacketM62894b);
            }
            i11 = iM62892a + 4 + iBytesToInt + 1;
        }
        return arrayList;
    }

    public void release() {
        this.f65504b.reset();
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m62893a(byte[] bArr) {
        int length = bArr.length;
        byte[] byteArray = this.f65504b.toByteArray();
        int length2 = byteArray.length;
        if (length2 > 0) {
            byte[] bArr2 = new byte[length2 + length];
            System.arraycopy(byteArray, 0, bArr2, 0, length2);
            System.arraycopy(bArr, 0, bArr2, length2, length);
            this.f65504b.reset();
            return bArr2;
        }
        return (byte[]) bArr.clone();
    }

    /* JADX INFO: renamed from: b */
    public final void m62895b(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null || bArr.length <= 0 || i10 < 0 || i11 <= 0 || (i12 = i11 + i10) > bArr.length) {
            return;
        }
        try {
            this.f65504b.write(Arrays.copyOfRange(bArr, i10, i12));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}

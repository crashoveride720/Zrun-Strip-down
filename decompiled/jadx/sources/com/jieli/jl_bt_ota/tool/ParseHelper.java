package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_bt_ota.constant.Command;
import com.jieli.jl_bt_ota.interfaces.command.ICmdHandler;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.cmdHandler.RcspCmdHandler;
import com.jieli.jl_bt_ota.model.parameter.tws.NotifyAdvInfoParam;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_rcsp.util.CHexConver;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11807bt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ParseHelper {

    /* JADX INFO: renamed from: a */
    private static final String f64639a = "ParseHelper";

    /* JADX INFO: renamed from: b */
    private static final byte f64640b = -2;

    /* JADX INFO: renamed from: c */
    private static final byte f64641c = -36;

    /* JADX INFO: renamed from: d */
    private static final byte f64642d = -70;

    /* JADX INFO: renamed from: e */
    private static final byte f64643e = -17;

    /* JADX INFO: renamed from: g */
    private static byte[] f64645g;

    /* JADX INFO: renamed from: f */
    private static final byte[] f64644f = {-2, -36, -70};

    /* JADX INFO: renamed from: h */
    private static int f64646h = 0;

    /* JADX INFO: renamed from: i */
    private static final char[] f64647i = CHexConver.f65630a.toCharArray();

    /* JADX INFO: renamed from: a */
    private static int m62158a(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        while (i10 < length) {
            if (bArr[i10] == -2) {
                int i12 = length - i10;
                byte[] bArr2 = f64644f;
                if (i12 < bArr2.length) {
                    m62160b(bArr, i10, i12);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i10, bArr3, 0, length2);
                if (!Arrays.equals(bArr3, bArr2)) {
                    continue;
                } else {
                    if (i12 <= bArr2.length + 4) {
                        m62160b(bArr, i10, i12);
                        return -1;
                    }
                    int length3 = bArr2.length + i10;
                    byte[] bArr4 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr4, 0, 2);
                    int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr4[0], bArr4[1]);
                    if (iBytesToInt > i11 - 8) {
                        JL_Log.m62336e(f64639a, "findPacketData", CommonUtil.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i11)));
                    } else {
                        if (i12 <= bArr2.length + 4 + iBytesToInt) {
                            int i13 = length - length3;
                            byte[] bArr5 = new byte[i13];
                            System.arraycopy(bArr, length3, bArr5, 0, i13);
                            int iM62158a = m62158a(bArr5, 0, i11);
                            String str = f64639a;
                            JL_Log.m62338i(str, "findPacketData", "check left data, index = " + iM62158a);
                            if (iM62158a < bArr2.length) {
                                m62160b(bArr, i10, i12);
                                return -1;
                            }
                            int i14 = length3 + iM62158a;
                            JL_Log.m62342w(str, "findPacketData", "found headIndex = " + i14);
                            return i14;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i10 = length3 - 1;
                }
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m62161b(byte[] bArr) {
        int length = bArr.length;
        int i10 = f64646h;
        if (i10 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[i10 + length];
        System.arraycopy(f64645g, 0, bArr2, 0, i10);
        System.arraycopy(bArr, 0, bArr2, f64646h, length);
        f64646h = 0;
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    private static BasePacket m62162c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i10 = 4;
        if (bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[1]);
        int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr, 2, 2);
        BasePacket basePacket = new BasePacket();
        int iByteToInt2 = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                basePacket.setStatus(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[4]));
                i10 = 5;
            }
            basePacket.setOpCodeSn(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i10]));
            int i11 = i10 + 1;
            if (iByteToInt == 1) {
                basePacket.setXmOpCode(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i11]));
                i11 = i10 + 2;
            }
            int i12 = iBytesToInt - (i11 - 4);
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            basePacket.setParamData(bArr2);
            JL_Log.m62334d(f64639a, "parsePacketData", CommonUtil.formatString("packet type : %d, opCode : %d, sn :%d", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn())));
        }
        return basePacket;
    }

    public static BasePacket convert2BasePacket(CommandBase commandBase, int i10) {
        if (commandBase == null) {
            return null;
        }
        int i11 = 0;
        boolean z10 = i10 == 1;
        int type = commandBase.getType();
        if (z10 && (type == 2 || type == 3)) {
            i11 = 1;
        }
        BasePacket status = new BasePacket().setType(i10).setHasResponse(i11).setOpCode(commandBase.getId()).setOpCodeSn(commandBase.getOpCodeSn()).setStatus(commandBase.getStatus());
        int length = z10 ? 1 : 2;
        if (commandBase.getParam() != null) {
            if (status.getOpCode() == 1) {
                status.setXmOpCode(commandBase.getParam().getXmOpCode());
                length++;
            }
            byte[] paramData = commandBase.getParam().getParamData();
            if (paramData != null && paramData.length > 0) {
                status.setParamData(paramData);
                length += paramData.length;
            }
        }
        status.setParamLen(length);
        return status;
    }

    public static CommandBase convert2Command(BasePacket basePacket, CommandBase commandBase) {
        if (basePacket == null) {
            return null;
        }
        CommandBase commandBaseM62159a = m62159a(basePacket, commandBase);
        return commandBaseM62159a != null ? commandBaseM62159a : new RcspCmdHandler().parseDataToCmd(basePacket, commandBase);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            JL_Log.m62338i(f64639a, "convertVersionByString", "version = " + str);
            String[] strArrSplit = str.replace("V", "").replace(C11807bt.f67027aK, "").split("\\.");
            int length = strArrSplit.length;
            int[] iArr = new int[length];
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                String str2 = strArrSplit[i10];
                if (TextUtils.isDigitsOnly(str2)) {
                    iArr[i10] = Integer.parseInt(str2);
                }
            }
            if (length == 4) {
                byte[] booleanArray = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[0]);
                byte[] booleanArray2 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[1]);
                byte[] bArr = new byte[8];
                System.arraycopy(booleanArray, 4, bArr, 0, 4);
                System.arraycopy(booleanArray2, 4, bArr, 4, 4);
                byte bM62157a = (byte) m62157a(bArr);
                byte[] booleanArray3 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[2]);
                byte[] booleanArray4 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[3]);
                byte[] bArr2 = new byte[8];
                System.arraycopy(booleanArray3, 4, bArr2, 0, 4);
                System.arraycopy(booleanArray4, 4, bArr2, 4, 4);
                byte bM62157a2 = (byte) m62157a(bArr2);
                JL_Log.m62338i(f64639a, "convertVersionByString", "versionCode : 0, heightValue : " + com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArr) + ", lowValue : " + com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArr2));
                return com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bM62157a, bM62157a2);
            }
        }
        return 0;
    }

    public static ArrayList<BasePacket> findPacketData(int i10, byte[] bArr) {
        if (i10 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<BasePacket> arrayList = new ArrayList<>();
        byte[] bArrM62161b = m62161b(bArr);
        int length = bArrM62161b.length;
        JL_Log.m62334d(f64639a, "findPacketData", "data : " + com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArrM62161b));
        int i11 = 0;
        while (i11 < length) {
            int iM62158a = m62158a(bArrM62161b, i11, i10);
            if (iM62158a < f64644f.length) {
                JL_Log.m62342w(f64639a, "findPacketData", "not find head data : ");
                return arrayList;
            }
            JL_Log.m62338i(f64639a, "findPacketData", "prefixIndex = " + iM62158a);
            int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArrM62161b, iM62158a + 2, 2);
            int i12 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArrM62161b, iM62158a, bArr2, 0, i12);
            BasePacket basePacketM62162c = m62162c(bArr2);
            if (basePacketM62162c != null) {
                arrayList.add(basePacketM62162c);
            }
            i11 = iM62158a + 4 + iBytesToInt + 1;
        }
        return arrayList;
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                char[] cArr = f64647i;
                sb2.append(cArr[(bArr[i10] & 255) >> 4]);
                sb2.append(cArr[bArr[i10] & 15]);
                if (i10 != bArr.length - 1) {
                    sb2.append(SystemInfoUtil.COLON);
                }
            }
        }
        return sb2.toString();
    }

    public static byte[] packSendBasePacket(BasePacket basePacket) {
        int i10;
        int i11;
        if (basePacket == null) {
            return null;
        }
        int paramLen = basePacket.getParamLen();
        int i12 = paramLen + 4;
        byte[] bArr = new byte[paramLen + 8];
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[2];
        if (basePacket.getType() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 128);
        }
        if (basePacket.getHasResponse() == 1) {
            bArr3[0] = (byte) (bArr3[0] | CommandCode.COMMAND_SET_NOTIFY);
        }
        bArr3[1] = (byte) basePacket.getOpCode();
        byte[] bArrInt2byte2 = com.jieli.jl_bt_ota.util.CHexConver.int2byte2(paramLen);
        byte[] bArr4 = new byte[paramLen];
        byte[] bArr5 = {(byte) basePacket.getStatus()};
        byte[] bArr6 = {(byte) basePacket.getOpCodeSn()};
        if (basePacket.getType() == 1) {
            System.arraycopy(bArr6, 0, bArr4, 0, 1);
            if (basePacket.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) basePacket.getXmOpCode()}, 0, bArr4, 1, 1);
                i10 = 2;
            } else {
                i10 = 1;
            }
            if (basePacket.getParamData() != null && basePacket.getParamData().length >= (i11 = paramLen - i10)) {
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i10, i11);
                i10 += i11;
            }
        } else {
            System.arraycopy(bArr5, 0, bArr4, 0, 1);
            System.arraycopy(bArr6, 0, bArr4, 1, 1);
            if (basePacket.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) basePacket.getXmOpCode()}, 0, bArr4, 2, 1);
                i10 = 3;
            } else {
                i10 = 2;
            }
            if (basePacket.getParamData() != null) {
                int i13 = paramLen - i10;
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i10, i13);
                i10 += i13;
            }
        }
        if (i10 != paramLen) {
            JL_Log.m62336e(f64639a, "packSendBasePacket", "param data is error. index : " + i10 + ", paramLen : " + paramLen);
            return null;
        }
        System.arraycopy(bArr3, 0, bArr2, 0, 2);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 2, 2);
        System.arraycopy(bArr4, 0, bArr2, 4, paramLen);
        System.arraycopy(new byte[]{-2, -36, -70}, 0, bArr, 0, 3);
        System.arraycopy(bArr2, 0, bArr, 3, i12);
        System.arraycopy(new byte[]{-17}, 0, bArr, paramLen + 7, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.array();
    }

    public static void parseNotifyADVInfo(NotifyAdvInfoParam notifyAdvInfoParam, BasePacket basePacket) {
        byte[] paramData;
        if (basePacket == null || (paramData = basePacket.getParamData()) == null || paramData.length < 18) {
            return;
        }
        byte[] bArr = new byte[2];
        System.arraycopy(paramData, 0, bArr, 0, 2);
        int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 2, bArr, 0, 2);
        int iBytesToInt2 = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 4, bArr, 0, 2);
        int iBytesToInt3 = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[0], bArr[1]);
        byte b10 = paramData[6];
        byte[] bArr2 = new byte[6];
        System.arraycopy(paramData, 7, bArr2, 0, 6);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        int iByteToInt = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(paramData[13]);
        byte b11 = paramData[14];
        int i10 = (b11 >> 7) & 1;
        int i11 = b11 & 127;
        byte b12 = paramData[15];
        int i12 = (b12 >> 7) & 1;
        int i13 = b12 & 127;
        byte b13 = paramData[16];
        int i14 = (b13 >> 7) & 1;
        notifyAdvInfoParam.setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setEdrAddr(strHexDataCovetToAddress).setAction(iByteToInt).setLeftCharging(i10 == 1).setLeftDeviceQuantity(i11).setRightCharging(i12 == 1).setRightDeviceQuantity(i13).setDeviceCharging(i14 == 1).setChargingBinQuantity(b13 & 127).setSeq(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(paramData[17]));
    }

    public static void parseTargetInfo(TargetInfoResponse targetInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length == 0) {
            return;
        }
        targetInfoResponse.parse(paramData);
    }

    /* JADX INFO: renamed from: b */
    private static void m62160b(byte[] bArr, int i10, int i11) {
        if (bArr == null || bArr.length <= 0 || i10 < 0 || i11 <= 0 || i10 + i11 > bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[i11];
        f64645g = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        f64646h = i11;
    }

    public static ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        return findPacketData(i10, bArr);
    }

    /* JADX INFO: renamed from: a */
    private static CommandBase m62159a(BasePacket basePacket, CommandBase commandBase) {
        Map<Integer, ICmdHandler> validCommandList;
        ICmdHandler iCmdHandler;
        if (basePacket == null || (validCommandList = Command.getValidCommandList()) == null || (iCmdHandler = validCommandList.get(Integer.valueOf(basePacket.getOpCode()))) == null) {
            return null;
        }
        return iCmdHandler.parseDataToCmd(basePacket, commandBase);
    }

    /* JADX INFO: renamed from: a */
    private static int m62157a(byte[] bArr) {
        if (bArr != null && bArr.length == 8) {
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArr) {
                sb2.append(b10 & 255);
            }
            try {
                return Integer.valueOf(sb2.toString(), 2).intValue();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return 0;
    }
}

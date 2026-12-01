package com.jieli.jl_rcsp.tool.datahandles;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.cmdHandler.RcspCmdHandler;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.parameter.NotifyAdvInfoParam;
import com.jieli.jl_rcsp.model.response.ADVInfoResponse;
import com.jieli.jl_rcsp.model.response.SysInfoResponse;
import com.jieli.jl_rcsp.model.response.TargetInfoResponse;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11807bt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ParseHelper {

    /* JADX INFO: renamed from: a */
    public static final String f65531a = "ParseHelper";

    /* JADX INFO: renamed from: b */
    public static final char[] f65532b = CHexConver.f65630a.toCharArray();

    /* JADX INFO: renamed from: a */
    public static int m62937a(byte[] bArr) {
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

    /* JADX INFO: renamed from: b */
    public static List<ADVInfoResponse.KeySettings> m62938b(byte[] bArr) {
        int i10;
        if (bArr == null || bArr.length < 3) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[3];
        int i11 = 0;
        while (i11 < bArr.length && (i10 = i11 + 3) <= bArr.length) {
            System.arraycopy(bArr, i11, bArr2, 0, 3);
            ADVInfoResponse.KeySettings keySettings = new ADVInfoResponse.KeySettings();
            keySettings.setKeyNum(CHexConver.byteToInt(bArr2[0]));
            keySettings.setAction(CHexConver.byteToInt(bArr2[1]));
            keySettings.setFunction(CHexConver.byteToInt(bArr2[2]));
            arrayList.add(keySettings);
            i11 = i10;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static List<ADVInfoResponse.LedSettings> m62939c(byte[] bArr) {
        int i10;
        ArrayList arrayList = null;
        if (bArr != null && bArr.length >= 2) {
            byte[] bArr2 = new byte[2];
            int i11 = 0;
            while (i11 < bArr.length && (i10 = i11 + 2) <= bArr.length) {
                System.arraycopy(bArr, i11, bArr2, 0, 2);
                ADVInfoResponse.LedSettings ledSettings = new ADVInfoResponse.LedSettings();
                ledSettings.setScene(CHexConver.byteToInt(bArr2[0]));
                ledSettings.setEffect(CHexConver.byteToInt(bArr2[1]));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(ledSettings);
                i11 = i10;
            }
        }
        return arrayList;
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

    public static CommandBase convert2Command(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        ICmdHandler iCmdHandler;
        if (basePacket == null) {
            return null;
        }
        Map<Integer, ICmdHandler> validCommandList = Command.getValidCommandList();
        return (validCommandList == null || (iCmdHandler = validCommandList.get(Integer.valueOf(basePacket.getOpCode()))) == null) ? new RcspCmdHandler().parseDataToCmd(bluetoothDevice, basePacket) : iCmdHandler.parseDataToCmd(bluetoothDevice, basePacket);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            JL_Log.m62984d(f65531a, "convertVersionByString", "version = " + str);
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
                byte[] booleanArray = CHexConver.getBooleanArray((byte) iArr[0]);
                byte[] booleanArray2 = CHexConver.getBooleanArray((byte) iArr[1]);
                byte[] bArr = new byte[8];
                System.arraycopy(booleanArray, 4, bArr, 0, 4);
                System.arraycopy(booleanArray2, 4, bArr, 4, 4);
                byte bM62937a = (byte) m62937a(bArr);
                byte[] booleanArray3 = CHexConver.getBooleanArray((byte) iArr[2]);
                byte[] booleanArray4 = CHexConver.getBooleanArray((byte) iArr[3]);
                byte[] bArr2 = new byte[8];
                System.arraycopy(booleanArray3, 4, bArr2, 0, 4);
                System.arraycopy(booleanArray4, 4, bArr2, 4, 4);
                byte bM62937a2 = (byte) m62937a(bArr2);
                JL_Log.m62984d(f65531a, "convertVersionByString", "versionCode : 0, heightValue : " + CHexConver.byte2HexStr(bArr, 8) + ", lowValue : " + CHexConver.byte2HexStr(bArr2, 8));
                return CHexConver.bytesToInt(bM62937a, bM62937a2);
            }
        }
        return 0;
    }

    public static List<AttrBean> coverParamDataToAttrBeans(byte[] bArr) {
        AttrBean attrBean;
        int i10;
        if (bArr == null || bArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < bArr.length && (i10 = (attrBean = new AttrBean()).parse(Arrays.copyOfRange(bArr, i11, bArr.length))) > 0) {
            arrayList.add(attrBean);
            i11 += i10;
        }
        return arrayList;
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                char[] cArr = f65532b;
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
            return new byte[0];
        }
        int paramLen = basePacket.getParamLen();
        int i12 = paramLen + 4;
        byte[] bArr = new byte[paramLen + 8];
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[2];
        bArr3[0] = 0;
        if (basePacket.getType() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 128);
        }
        if (basePacket.getHasResponse() == 1) {
            bArr3[0] = (byte) (bArr3[0] | CommandCode.COMMAND_SET_NOTIFY);
        }
        bArr3[1] = (byte) basePacket.getOpCode();
        byte[] bArrInt2byte2 = CHexConver.int2byte2(paramLen);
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
                i11 = paramLen - i10;
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i10, i11);
                i10 += i11;
            }
        }
        if (i10 != paramLen) {
            JL_Log.m62987e(f65531a, "packSendBasePacket", "param data is error. index : " + i10 + ", paramLen : " + paramLen);
            return new byte[0];
        }
        System.arraycopy(bArr3, 0, bArr2, 0, 2);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 2, 2);
        System.arraycopy(bArr4, 0, bArr2, 4, paramLen);
        System.arraycopy(new byte[]{-2, -36, -70}, 0, bArr, 0, 3);
        System.arraycopy(bArr2, 0, bArr, 3, i12);
        System.arraycopy(new byte[]{-17}, 0, bArr, paramLen + 7, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        byte[] bArrArray = byteBufferWrap.array();
        JL_Log.m62984d(f65531a, "packSendBasePacket", RcspUtil.formatString("opCode : %s, sn : %s", RcspUtil.formatInt(basePacket.getOpCode()), RcspUtil.formatInt(basePacket.getOpCodeSn())));
        return bArrArray;
    }

    public static void parseADVInfo(BluetoothDevice bluetoothDevice, ADVInfoResponse aDVInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length <= 0) {
            return;
        }
        int length = paramData.length;
        int iM62936a = m62936a(bluetoothDevice);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 2;
            if (i11 > length) {
                return;
            }
            int iByteToInt = CHexConver.byteToInt(paramData[i10]);
            if (iByteToInt <= 0 || iByteToInt >= iM62936a) {
                JL_Log.m62987e(f65531a, "parseADVInfo", RcspUtil.formatString("data length[%d] over MAX_COMMUNICATION_MTU[%d], cast away", Integer.valueOf(iByteToInt), Integer.valueOf(iM62936a)));
                return;
            }
            int iByteToInt2 = CHexConver.byteToInt(paramData[i10 + 1]);
            int i12 = iByteToInt - 1;
            byte[] bArr = new byte[i12];
            if (i12 > 0 && i12 + i10 + 2 <= length) {
                System.arraycopy(paramData, i11, bArr, 0, i12);
                i10 += iByteToInt + 1;
                String str = f65531a;
                JL_Log.m62984d(str, "parseADVInfo", "data : " + CHexConver.byte2HexStr(bArr));
                if (aDVInfoResponse == null) {
                    aDVInfoResponse = new ADVInfoResponse();
                }
                switch (iByteToInt2) {
                    case 0:
                        byte b10 = bArr[0];
                        int i13 = (b10 >> 7) & 1;
                        int i14 = b10 & 127;
                        aDVInfoResponse.setLeftCharging(i13 == 1);
                        aDVInfoResponse.setLeftDeviceQuantity(i14);
                        if (i12 >= 2) {
                            byte b11 = bArr[1];
                            int i15 = (b11 >> 7) & 1;
                            int i16 = b11 & 127;
                            aDVInfoResponse.setRightCharging(i15 == 1);
                            aDVInfoResponse.setRightDeviceQuantity(i16);
                            if (i12 >= 3) {
                                byte b12 = bArr[2];
                                int i17 = (b12 >> 7) & 1;
                                int i18 = b12 & 127;
                                aDVInfoResponse.setDeviceCharging(i17 == 1);
                                aDVInfoResponse.setChargingBinQuantity(i18);
                            }
                        }
                        break;
                    case 1:
                        try {
                            aDVInfoResponse.setDeviceName(new String(bArr));
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        break;
                    case 2:
                        aDVInfoResponse.setKeySettingsList(m62938b(bArr));
                        break;
                    case 3:
                        aDVInfoResponse.setLedSettingsList(m62939c(bArr));
                        break;
                    case 4:
                        aDVInfoResponse.setMicChannel(CHexConver.byteToInt(bArr[0]));
                        break;
                    case 5:
                        aDVInfoResponse.setWorkModel(CHexConver.byteToInt(bArr[0]));
                        break;
                    case 6:
                        if (i12 >= 6) {
                            int iBytesToInt = CHexConver.bytesToInt(bArr[0], bArr[1]);
                            int iBytesToInt2 = CHexConver.bytesToInt(bArr[2], bArr[3]);
                            int iBytesToInt3 = CHexConver.bytesToInt(bArr[4], bArr[5]);
                            aDVInfoResponse.setVid(iBytesToInt);
                            aDVInfoResponse.setUid(iBytesToInt2);
                            aDVInfoResponse.setPid(iBytesToInt3);
                        }
                        break;
                    case 7:
                    default:
                        JL_Log.m62994w(str, "parseADVInfo", "unknown type : " + iByteToInt2);
                        break;
                    case 8:
                        aDVInfoResponse.setInEarSettings(CHexConver.byteToInt(paramData[0]));
                        break;
                    case 9:
                        try {
                            aDVInfoResponse.setLanguage(new String(bArr));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        break;
                    case 10:
                        if (i12 >= 4) {
                            int iBytesToInt4 = CHexConver.bytesToInt(bArr, 0, 4);
                            ArrayList arrayList = new ArrayList();
                            for (int i19 = 0; i19 < 32; i19++) {
                                if (((iBytesToInt4 >> i19) & 1) == 1) {
                                    arrayList.add(Integer.valueOf(i19));
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                byte[] bArr2 = new byte[arrayList.size()];
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    Integer num = (Integer) arrayList.get(i20);
                                    if (num != null) {
                                        bArr2[i20] = num.byteValue();
                                    }
                                }
                                aDVInfoResponse.setModes(bArr2);
                            }
                        }
                        break;
                }
            } else if (i12 != 0) {
                JL_Log.m62994w(f65531a, "parseADVInfo", "data over limit.");
                return;
            } else {
                JL_Log.m62994w(f65531a, "parseADVInfo", "data is empty.");
                i10 = i11;
            }
        }
    }

    public static void parseNotifyADVInfo(NotifyAdvInfoParam notifyAdvInfoParam, BasePacket basePacket) {
        byte[] paramData;
        if (basePacket == null || (paramData = basePacket.getParamData()) == null || paramData.length < 18) {
            return;
        }
        byte[] bArr = new byte[2];
        System.arraycopy(paramData, 0, bArr, 0, 2);
        int iBytesToInt = CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 2, bArr, 0, 2);
        int iBytesToInt2 = CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 4, bArr, 0, 2);
        int iBytesToInt3 = CHexConver.bytesToInt(bArr[0], bArr[1]);
        byte b10 = paramData[6];
        byte[] bArr2 = new byte[6];
        System.arraycopy(paramData, 7, bArr2, 0, 6);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        int iByteToInt = CHexConver.byteToInt(paramData[13]);
        byte b11 = paramData[14];
        int i10 = (b11 >> 7) & 1;
        int i11 = b11 & 127;
        byte b12 = paramData[15];
        int i12 = (b12 >> 7) & 1;
        int i13 = b12 & 127;
        byte b13 = paramData[16];
        int i14 = (b13 >> 7) & 1;
        notifyAdvInfoParam.setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setEdrAddr(strHexDataCovetToAddress).setAction(iByteToInt).setLeftCharging(i10 == 1).setLeftDeviceQuantity(i11).setRightCharging(i12 == 1).setRightDeviceQuantity(i13).setDeviceCharging(i14 == 1).setChargingBinQuantity(b13 & 127).setSeq(CHexConver.byteToInt(paramData[17]));
    }

    public static void parseSysInfo(SysInfoResponse sysInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || sysInfoResponse == null || paramData.length <= 0) {
            return;
        }
        byte b10 = paramData[0];
        if (paramData.length > 1) {
            int length = paramData.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(paramData, 1, bArr, 0, length);
            List<AttrBean> listCoverParamDataToAttrBeans = coverParamDataToAttrBeans(bArr);
            sysInfoResponse.setFunction(b10);
            sysInfoResponse.setAttrs(listCoverParamDataToAttrBeans);
        }
    }

    public static void parseTargetInfo(BluetoothDevice bluetoothDevice, TargetInfoResponse targetInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length == 0) {
            return;
        }
        targetInfoResponse.parse(paramData);
        DeviceStatusManager.getInstance().updateDeviceMaxCommunicationMtu(bluetoothDevice, targetInfoResponse.getSendMtu());
        DeviceStatusManager.getInstance().updateDeviceMaxReceiveMtu(bluetoothDevice, targetInfoResponse.getReceiveMtu());
    }

    /* JADX INFO: renamed from: a */
    public static int m62936a(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxCommunicationMtu(bluetoothDevice);
    }
}

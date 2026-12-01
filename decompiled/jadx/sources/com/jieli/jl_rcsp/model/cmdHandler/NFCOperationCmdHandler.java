package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd;
import com.jieli.jl_rcsp.tool.CommandHelper;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class NFCOperationCmdHandler implements ICmdHandler {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        NFCOperationCmd nFCOperationCmd;
        int iBytesToInt;
        int i10;
        int iByteToInt;
        short sBytesToShort;
        int iBytesToInt2;
        int iByteToInt2;
        byte[] paramData = basePacket.getParamData();
        NFCOperationCmd.Response response = null;
        str = null;
        String str = null;
        str = null;
        String str2 = null;
        byte[] bArr = null;
        response = null;
        if (paramData == null || paramData.length == 0) {
            return null;
        }
        int iBytesToInt3 = 0;
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
            if (command != null) {
                nFCOperationCmd = (NFCOperationCmd) command;
                if (((NFCOperationCmd.Param) nFCOperationCmd.getParam()).getOp() == 5) {
                    response = new NFCOperationCmd.GetDefaultNfcResponse(CHexConver.byteToInt(paramData[0]), paramData.length >= 3 ? CHexConver.bytesToShort(paramData[1], paramData[2]) : (short) 0);
                }
            } else {
                nFCOperationCmd = new NFCOperationCmd(new NFCOperationCmd.Param(0, 0));
            }
            if (response == null) {
                response = new NFCOperationCmd.Response(CHexConver.byteToInt(paramData[0]));
                response.setRawData(paramData);
            }
            nFCOperationCmd.setOpCodeSn(basePacket.getOpCodeSn());
            nFCOperationCmd.setStatus(basePacket.getStatus());
            nFCOperationCmd.setResponse(response);
            return nFCOperationCmd;
        }
        int opCodeSn = basePacket.getOpCodeSn();
        if (paramData.length >= 4) {
            iBytesToInt = CHexConver.bytesToInt(paramData, 0, 4);
            i10 = 4;
        } else {
            iBytesToInt = 0;
            i10 = 0;
        }
        if (paramData.length > i10) {
            iByteToInt = CHexConver.byteToInt(paramData[i10]);
            i10++;
        } else {
            iByteToInt = 0;
        }
        switch (iByteToInt) {
            case 0:
                return new NFCOperationCmd(new NFCOperationCmd.StartSyncParam(iBytesToInt)).setOpCodeSn(opCodeSn);
            case 1:
                return new NFCOperationNoResponseCmd(new NFCOperationNoResponseCmd.StopSyncParam(iBytesToInt, paramData.length > i10 ? CHexConver.byteToInt(paramData[i10]) : 0)).setOpCodeSn(opCodeSn);
            case 2:
                int i11 = i10 + 2;
                if (paramData.length >= i11) {
                    sBytesToShort = CHexConver.bytesToShort(paramData[i10], paramData[i10 + 1]);
                    i10 = i11;
                } else {
                    sBytesToShort = 0;
                }
                int i12 = i10 + 4;
                if (paramData.length >= i12) {
                    iBytesToInt2 = CHexConver.bytesToInt(paramData, i10, 4);
                    i10 = i12;
                } else {
                    iBytesToInt2 = 0;
                }
                if (paramData.length > i10) {
                    int length = paramData.length - i10;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(paramData, i10, bArr2, 0, length);
                    bArr = bArr2;
                }
                return new NFCOperationCmd(new NFCOperationCmd.ModifyMsgParam(iBytesToInt, sBytesToShort, iBytesToInt2, bArr)).setOpCodeSn(opCodeSn);
            case 3:
                return new NFCOperationCmd(new NFCOperationCmd.DeleteMsgParam(iBytesToInt, paramData.length >= i10 + 2 ? CHexConver.bytesToShort(paramData[i10], paramData[i10 + 1]) : (short) 0)).setOpCodeSn(opCodeSn);
            case 4:
                return new NFCOperationCmd(new NFCOperationCmd.NotifyNfcParam(iBytesToInt)).setOpCodeSn(opCodeSn);
            case 5:
                if (paramData.length > i10) {
                    iByteToInt2 = CHexConver.byteToInt(paramData[i10]);
                    i10++;
                } else {
                    iByteToInt2 = 0;
                }
                if (iByteToInt2 == 1) {
                    return new NFCOperationCmd(new NFCOperationCmd.SetDefaultNfcParam(iBytesToInt, paramData.length >= i10 + 2 ? CHexConver.bytesToShort(paramData[i10], paramData[i10 + 1]) : (short) 0)).setOpCodeSn(opCodeSn);
                }
                if (iByteToInt2 != 2) {
                    return new NFCOperationCmd(new NFCOperationCmd.GetDefaultNfcParam(iBytesToInt)).setOpCodeSn(opCodeSn);
                }
                return new NFCOperationNoResponseCmd(new NFCOperationNoResponseCmd.NotifyDefaultNfcParam(iBytesToInt, paramData.length >= i10 + 2 ? CHexConver.bytesToShort(paramData[i10], paramData[i10 + 1]) : (short) 0)).setOpCodeSn(opCodeSn);
            case 6:
                int i13 = i10 + 4;
                if (paramData.length >= i13) {
                    iBytesToInt3 = CHexConver.bytesToInt(paramData, i10, 4);
                    i10 = i13;
                }
                if (paramData.length > i10) {
                    try {
                        str2 = new String(paramData, i10, paramData.length - i10);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                return new NFCOperationCmd(new NFCOperationCmd.InsertFileParam(iBytesToInt, iBytesToInt3, str2)).setOpCodeSn(opCodeSn);
            case 7:
                if (paramData.length > i10) {
                    try {
                        str = new String(paramData, i10, paramData.length - i10);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                return new NFCOperationCmd(new NFCOperationCmd.InsertFileEndParam(iBytesToInt, str)).setOpCodeSn(opCodeSn);
            default:
                JL_Log.m62987e("NFCOperationCmdHandler", "parseDataToCmd", "未定义命令: " + iByteToInt);
                return null;
        }
    }
}

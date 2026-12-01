package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.command.external_flash.GetExternalFlashMsgCmd;
import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.model.parameter.flash.CreateFlashFileParam;
import com.jieli.jl_rcsp.model.parameter.flash.DeleteFlashFileParam;
import com.jieli.jl_rcsp.model.parameter.flash.EraseDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.GetFlashFileInfoParam;
import com.jieli.jl_rcsp.model.parameter.flash.GetFlashFreeSpaceParam;
import com.jieli.jl_rcsp.model.parameter.flash.GetResourceSpaceParam;
import com.jieli.jl_rcsp.model.parameter.flash.QueryWriteResultParam;
import com.jieli.jl_rcsp.model.parameter.flash.ReadDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.RestoreSystemParam;
import com.jieli.jl_rcsp.model.parameter.flash.SetUpdateDialFlagParam;
import com.jieli.jl_rcsp.model.parameter.flash.SetUpdateResourceFlagParam;
import com.jieli.jl_rcsp.model.parameter.flash.WriteDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.WriteProtectionParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.DialActionParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.EnableCustomDialBgParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.GetDialBgParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.GetDialExternalInfoParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.GetUsingDialParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.NotifyDialParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.SetUsingDialParam;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.model.response.flash.FlashFileResponse;
import com.jieli.jl_rcsp.model.response.flash.GetDialExternalInfoResponse;
import com.jieli.jl_rcsp.model.response.flash.GetFlashFileInfoResponse;
import com.jieli.jl_rcsp.model.response.flash.GetFlashFreeSpaceResponse;
import com.jieli.jl_rcsp.model.response.flash.GetResourceSpaceResponse;
import com.jieli.jl_rcsp.model.response.flash.WriteDataResultResponse;
import com.jieli.jl_rcsp.tool.CommandHelper;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalFlashCmdHandler implements ICmdHandler {
    /* JADX WARN: Code duplicated, block: B:99:0x018d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam] */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.jieli.jl_rcsp.model.base.BaseResponse, com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.jieli.jl_rcsp.model.base.CommonResponse] */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd;
        ExternalFlashIOCtrlParam param;
        IDataOp flashFileResponse = null;
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        if (opCode != 214 && opCode != 26) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
            if (opCode != 26) {
                if (opCode != 214) {
                    return null;
                }
                ExternalFlashMsgResponse externalFlashMsgResponse = new ExternalFlashMsgResponse();
                if (externalFlashMsgResponse.parse(paramData) <= 0) {
                    return null;
                }
                externalFlashMsgResponse.setRawData(paramData);
                GetExternalFlashMsgCmd getExternalFlashMsgCmd = command != null ? (GetExternalFlashMsgCmd) command : new GetExternalFlashMsgCmd();
                getExternalFlashMsgCmd.setResponse(externalFlashMsgResponse).setStatus(basePacket.getStatus()).setOpCodeSn(basePacket.getOpCodeSn());
                return getExternalFlashMsgCmd;
            }
            if (!(command instanceof ExternalFlashIOCtrlCmd) || (param = (externalFlashIOCtrlCmd = (ExternalFlashIOCtrlCmd) command).getParam()) == null) {
                return null;
            }
            ?? externalFlashIOCtrlResponse = new ExternalFlashIOCtrlResponse();
            if (externalFlashIOCtrlResponse.parse(paramData) <= 0) {
                return null;
            }
            externalFlashIOCtrlResponse.setRawData(paramData);
            int op2 = param.getOp();
            if (op2 == 3) {
                int flag = param.getFlag();
                if (flag == 0) {
                    flashFileResponse = new FlashFileResponse();
                } else if (flag == 3) {
                    flashFileResponse = new GetDialExternalInfoResponse();
                } else if (flag == 5) {
                    flashFileResponse = new FlashFileResponse();
                }
            } else if (op2 != 8) {
                switch (op2) {
                    case 11:
                        flashFileResponse = new GetFlashFileInfoResponse();
                        break;
                    case 12:
                        flashFileResponse = new GetFlashFreeSpaceResponse();
                        break;
                    case 13:
                        flashFileResponse = new GetResourceSpaceResponse();
                        break;
                }
            } else if (param.getFlag() == 1) {
                flashFileResponse = new WriteDataResultResponse();
            }
            if (flashFileResponse != null && flashFileResponse.parse(paramData) > 0) {
                externalFlashIOCtrlResponse = flashFileResponse;
            }
            externalFlashIOCtrlCmd.setResponse(externalFlashIOCtrlResponse).setStatus(basePacket.getStatus()).setOpCodeSn(basePacket.getOpCodeSn());
            return externalFlashIOCtrlCmd;
        }
        if (opCode != 26) {
            if (opCode != 214) {
                return null;
            }
            return new GetExternalFlashMsgCmd().setOpCodeSn(basePacket.getOpCodeSn());
        }
        ?? externalFlashIOCtrlParam = new ExternalFlashIOCtrlParam();
        if (externalFlashIOCtrlParam.parse(paramData) <= 0) {
            return null;
        }
        switch (externalFlashIOCtrlParam.getOp()) {
            case 0:
                flashFileResponse = new WriteDataParam();
                break;
            case 1:
                flashFileResponse = new ReadDataParam();
                break;
            case 2:
                flashFileResponse = new CreateFlashFileParam();
                break;
            case 3:
                flashFileResponse = new DialActionParam();
                int flag2 = externalFlashIOCtrlParam.getFlag();
                if (flag2 == 0) {
                    flashFileResponse = new GetUsingDialParam();
                } else if (flag2 == 1) {
                    flashFileResponse = new SetUsingDialParam();
                } else if (flag2 == 2) {
                    flashFileResponse = new NotifyDialParam();
                } else if (flag2 == 3) {
                    flashFileResponse = new GetDialExternalInfoParam();
                } else if (flag2 == 4) {
                    flashFileResponse = new EnableCustomDialBgParam();
                } else if (flag2 == 5) {
                    flashFileResponse = new GetDialBgParam();
                }
                break;
            case 4:
                flashFileResponse = new EraseDataParam();
                break;
            case 5:
                flashFileResponse = new DeleteFlashFileParam();
                break;
            case 6:
                flashFileResponse = new WriteProtectionParam();
                break;
            case 7:
                flashFileResponse = new SetUpdateDialFlagParam();
                break;
            case 8:
                flashFileResponse = new QueryWriteResultParam();
                break;
            case 9:
                flashFileResponse = new SetUpdateResourceFlagParam();
                break;
            case 10:
                flashFileResponse = new RestoreSystemParam();
                break;
            case 11:
                flashFileResponse = new GetFlashFileInfoParam();
                break;
            case 12:
                flashFileResponse = new GetFlashFreeSpaceParam();
                break;
            case 13:
                flashFileResponse = new GetResourceSpaceParam();
                break;
        }
        if (flashFileResponse != null && flashFileResponse.parse(paramData) > 0) {
            externalFlashIOCtrlParam = flashFileResponse;
        }
        return new ExternalFlashIOCtrlCmd(basePacket.getHasResponse() == 1 ? 2 : 1, externalFlashIOCtrlParam).setOpCodeSn(basePacket.getOpCodeSn());
    }
}

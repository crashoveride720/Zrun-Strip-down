package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.tool.CommandHelper;

/* JADX INFO: loaded from: classes4.dex */
public class DataCmdHandler implements ICmdHandler {
    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 1) {
            return null;
        }
        int i10 = basePacket.getHasResponse() == 1 ? 2 : 1;
        if (basePacket.getType() == 1) {
            DataParam dataParam = new DataParam(basePacket.getParamData());
            dataParam.setXmOpCode(basePacket.getXmOpCode());
            return new DataCmd(dataParam, i10).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setRawData(basePacket.getParamData());
        commonResponse.setXmOpCode(basePacket.getXmOpCode());
        DataCmd dataCmd = command != null ? (DataCmd) command : new DataCmd(new DataParam(new byte[0]), i10);
        dataCmd.setResponse(commonResponse).setOpCodeSn(basePacket.getOpCodeSn()).setStatus(basePacket.getStatus());
        return dataCmd;
    }
}

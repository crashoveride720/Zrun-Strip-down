package com.jieli.jl_rcsp.tool.filebrowse;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_filebrowse.interfaces.OperatCallback;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadOperator;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.file_op.StartLrcGetCmd;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class LrcReadOperatorImpl implements LrcReadOperator {

    /* JADX INFO: renamed from: b */
    public static final String f65581b = "LrcReadOperatorImpl";

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f65582a;

    public static class CustomRcspCallback<C extends CommandBase> implements RcspCommandCallback<C> {

        /* JADX INFO: renamed from: a */
        public final String f65583a;

        /* JADX INFO: renamed from: b */
        public final OperatCallback f65584b;

        public CustomRcspCallback(String str, OperatCallback operatCallback) {
            this.f65583a = str;
            this.f65584b = operatCallback;
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onCommandResponse(BluetoothDevice bluetoothDevice, C c10) {
            int status = c10.getStatus();
            if (status == 0) {
                OperatCallback operatCallback = this.f65584b;
                if (operatCallback != null) {
                    operatCallback.onSuccess();
                    return;
                }
                return;
            }
            if (status == 2) {
                onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(c10.getId()).setSn(c10.getOpCodeSn()));
            } else {
                onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12292, status, StateCode.printResponseStatus(status)));
            }
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            JL_Log.m62987e(LrcReadOperatorImpl.f65581b, this.f65583a, RcspUtil.formatString("device: %s, %s", bluetoothDevice, baseError));
            OperatCallback operatCallback = this.f65584b;
            if (operatCallback != null) {
                operatCallback.onError(baseError.getSubCode());
            }
        }
    }

    public LrcReadOperatorImpl(RcspOpImpl rcspOpImpl) {
        this.f65582a = rcspOpImpl;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.LrcReadOperator
    public void startLrcRead(OperatCallback operatCallback) {
        RcspOpImpl rcspOpImpl = this.f65582a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), new StartLrcGetCmd(), new CustomRcspCallback("startLrcRead", operatCallback));
    }
}

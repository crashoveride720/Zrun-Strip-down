package com.jieli.jl_rcsp.tool.filebrowse;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_filebrowse.bean.PathData;
import com.jieli.jl_filebrowse.interfaces.FileBrowseOperator;
import com.jieli.jl_filebrowse.interfaces.OperatCallback;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.file_op.DelDevFileCmd;
import com.jieli.jl_rcsp.model.command.file_op.DeviceFormatCmd;
import com.jieli.jl_rcsp.model.parameter.DelDevFileParam;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class FileBrowseOperatorImpl implements FileBrowseOperator {

    /* JADX INFO: renamed from: b */
    public static final String f65568b = "FileBrowseOperatorImpl";

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f65569a;

    public static class CustomRcspCallback<C extends CommandBase> implements RcspCommandCallback<C> {

        /* JADX INFO: renamed from: a */
        public final String f65579a;

        /* JADX INFO: renamed from: b */
        public final OperatCallback f65580b;

        public CustomRcspCallback(String str, OperatCallback operatCallback) {
            this.f65579a = str;
            this.f65580b = operatCallback;
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onCommandResponse(BluetoothDevice bluetoothDevice, C c10) {
            int status = c10.getStatus();
            if (status == 0) {
                OperatCallback operatCallback = this.f65580b;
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
            JL_Log.m62987e(FileBrowseOperatorImpl.f65568b, this.f65579a, RcspUtil.formatString("device: %s, %s", bluetoothDevice, baseError));
            OperatCallback operatCallback = this.f65580b;
            if (operatCallback != null) {
                operatCallback.onError(baseError.getSubCode());
            }
        }
    }

    public FileBrowseOperatorImpl(RcspOpImpl rcspOpImpl) {
        this.f65569a = rcspOpImpl;
    }

    /* JADX INFO: renamed from: a */
    public final void m62962a(int i10, byte b10, int i11, boolean z10, OperatCallback operatCallback) {
        DelDevFileCmd delDevFileCmd = new DelDevFileCmd(new DelDevFileParam(i10, b10, i11, z10));
        RcspOpImpl rcspOpImpl = this.f65569a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), delDevFileCmd, 6000, new CustomRcspCallback("deleteFileActual", operatCallback));
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileBrowseOperator
    public boolean dataHasPacket() {
        return false;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileBrowseOperator
    public void deleteFile(final int i10, final byte b10, final int i11, final boolean z10, boolean z11, final OperatCallback operatCallback) {
        if (z11) {
            m62961a((byte) 1, new OperatCallback() { // from class: com.jieli.jl_rcsp.tool.filebrowse.FileBrowseOperatorImpl.1
                @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
                public void onError(int i12) {
                    operatCallback.onError(i12);
                }

                @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
                public void onSuccess() {
                    FileBrowseOperatorImpl.this.m62962a(i10, b10, i11, z10, operatCallback);
                }
            });
        } else {
            m62962a(i10, b10, i11, z10, operatCallback);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileBrowseOperator
    public void formatDevice(final int i10, final OperatCallback operatCallback) {
        m62961a((byte) 2, new OperatCallback() { // from class: com.jieli.jl_rcsp.tool.filebrowse.FileBrowseOperatorImpl.2
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i11) {
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(i11);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                JL_Log.m62990i(FileBrowseOperatorImpl.f65568b, "formatDevice", "Start formatting");
                FileBrowseOperatorImpl.this.f65569a.sendRcspCommand(FileBrowseOperatorImpl.this.f65569a.getTargetDevice(), new DeviceFormatCmd(new DeviceFormatCmd.Param(i10)), 30000, new CustomRcspCallback("formatDevice", operatCallback));
            }
        });
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileBrowseOperator
    public void sendPathDataCmd(PathData pathData, byte[] bArr, OperatCallback operatCallback) {
        RcspOpImpl rcspOpImpl = this.f65569a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildSendPathDataCmd(pathData), new CustomRcspCallback("sendPathDataCmd", operatCallback));
    }

    /* JADX INFO: renamed from: a */
    public final void m62961a(byte b10, OperatCallback operatCallback) {
        RcspOpImpl rcspOpImpl = this.f65569a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildNotifyPrepareEnvCmd(b10), new CustomRcspCallback("prepareDelEnv", operatCallback));
    }
}

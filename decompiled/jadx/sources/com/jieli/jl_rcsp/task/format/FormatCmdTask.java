package com.jieli.jl_rcsp.task.format;

import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.NotifyPrepareEnvCmd;
import com.jieli.jl_rcsp.model.command.file_op.DeviceFormatCmd;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;

/* JADX INFO: loaded from: classes4.dex */
class FormatCmdTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final byte f65210b;

    /* JADX INFO: renamed from: c */
    public final int f65211c;

    public FormatCmdTask(RcspOpImpl rcspOpImpl, byte b10, int i10) {
        super(rcspOpImpl);
        this.f65210b = b10;
        this.f65211c = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m62642c() {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DeviceFormatCmd(new DeviceFormatCmd.Param(this.f65211c)), 30000, new BooleanRcspActionCallback("formatDevice", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.format.FormatCmdTask.2
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                FormatCmdTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                FormatCmdTask.this.callbackFinish();
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
    }

    /* JADX INFO: renamed from: d */
    public final void m62643d() {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new NotifyPrepareEnvCmd(new NotifyPrepareEnvCmd.Param((byte) 2)), new BooleanRcspActionCallback("prepareDelEnv", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.format.FormatCmdTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                FormatCmdTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                FormatCmdTask.this.m62642c();
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        callbackBegin();
        m62643d();
    }
}

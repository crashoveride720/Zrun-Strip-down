package com.jieli.jl_rcsp.task.logcat;

import android.bluetooth.BluetoothDevice;
import android.os.Message;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.ReadErrorMsgCmd;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ReadLogcatTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public BluetoothDevice f65231b;

    /* JADX INFO: renamed from: c */
    public final ByteArrayOutputStream f65232c;

    /* JADX INFO: renamed from: d */
    public ReadErrorMsgCmd.ReadErrorMsgResponse f65233d;

    /* JADX INFO: renamed from: e */
    public final OnRcspCallback f65234e;

    public ReadLogcatTask(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.f65232c = new ByteArrayOutputStream();
        this.f65234e = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                super.onRcspCommand(bluetoothDevice, commandBase);
                if (commandBase != null && commandBase.getId() == 41 && ReadLogcatTask.this.m62664a(bluetoothDevice)) {
                    ReadErrorMsgCmd readErrorMsgCmd = (ReadErrorMsgCmd) commandBase;
                    if (((ReadErrorMsgCmd.ReadErrorMsgParam) readErrorMsgCmd.getParam()).getOp() == 1) {
                        ReadLogcatTask.this.m62662a(readErrorMsgCmd);
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                DataParam param;
                super.onRcspDataCmd(bluetoothDevice, commandBase);
                if (ReadLogcatTask.this.m62664a(bluetoothDevice) && (param = ((DataCmd) commandBase).getParam()) != null && param.getXmOpCode() == 41) {
                    ReadLogcatTask.this.m62663a(param.getData());
                }
            }
        };
    }

    private void release() {
        this.f65231b = null;
        this.mRcspOp.unregisterOnRcspCallback(this.f65234e);
    }

    /* JADX INFO: renamed from: a */
    public final void m62663a(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || !isRun()) {
            JL_Log.m62994w(this.tag, "handleLogcat", "invalid param.");
            return;
        }
        try {
            removeTimeoutTask(4386);
            this.f65232c.write(bArr);
            int size = this.f65232c.size();
            if (this.f65233d.getSize() > 0) {
                int size2 = (size * 100) / this.f65233d.getSize();
                if (size2 >= 100) {
                    size2 = 99;
                }
                callbackProgress(size2);
            }
            startTimeoutTask(4386, TaskBase.TIMEOUT);
        } catch (IOException e10) {
            e10.printStackTrace();
            callbackError(16389, "IO Exception = " + e10.getMessage());
        } finally {
            try {
                this.f65232c.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62665b(int i10, String str) {
        JL_Log.m62994w(this.tag, "postError", "code : " + i10 + ", " + str);
        release();
        if (str == null) {
            callbackError(i10);
        } else {
            callbackError(i10, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62666c(int i10) {
        m62665b(i10, null);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
    }

    /* JADX INFO: renamed from: d */
    public final void m62667d() {
        callbackProgress(100);
        callbackFinish();
        release();
    }

    /* JADX INFO: renamed from: e */
    public final void m62668e() {
        this.f65231b = getConnectedDevice();
        this.f65232c.reset();
        this.mRcspOp.registerOnRcspCallback(this.f65234e);
        callbackBegin();
    }

    /* JADX INFO: renamed from: f */
    public final void m62669f() {
        m62668e();
        this.mRcspOp.sendRcspCommand(this.f65231b, CommandBuilder.buildStartReadErrorMsgCmd(), new CustomRcspActionCallback("startReadLogcat", new OnOperationCallback<ReadErrorMsgCmd.ReadErrorMsgResponse>() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                ReadLogcatTask.this.m62665b(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(ReadErrorMsgCmd.ReadErrorMsgResponse readErrorMsgResponse) {
                if (readErrorMsgResponse == null) {
                    onFailed(new BaseError(12289, WatchError.getErrorDesc(12289)));
                    return;
                }
                ReadLogcatTask.this.m62661a(readErrorMsgResponse);
                int size = ReadLogcatTask.this.f65233d.getSize();
                ReadLogcatTask readLogcatTask = ReadLogcatTask.this;
                if (size > 0) {
                    readLogcatTask.startTimeoutTask(4386, TaskBase.TIMEOUT);
                    return;
                }
                JL_Log.m62994w(((TaskBase) readLogcatTask).tag, "startReadLogcat", "Device has no abnormal information. file size = " + ReadLogcatTask.this.f65233d.getSize());
                ReadLogcatTask.this.m62667d();
            }
        }, new IHandleResult<ReadErrorMsgCmd.ReadErrorMsgResponse, ReadErrorMsgCmd>() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public ReadErrorMsgCmd.ReadErrorMsgResponse handleResult(BluetoothDevice bluetoothDevice, ReadErrorMsgCmd readErrorMsgCmd) {
                if (readErrorMsgCmd == null || readErrorMsgCmd.getStatus() != 0) {
                    return null;
                }
                return (ReadErrorMsgCmd.ReadErrorMsgResponse) readErrorMsgCmd.getResponse();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ReadErrorMsgCmd readErrorMsgCmd) {
                return 0;
            }
        }));
    }

    public byte[] getResult() {
        return this.f65232c.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 4386) {
            JL_Log.m62994w(this.tag, "MSG_WAIT_COMMAND_TIMEOUT", "");
            m62665b(12290, "Waiting for data timeout.");
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
            return;
        }
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo(getConnectedDevice());
        if (deviceInfo == null) {
            m62666c(8192);
        } else if (!deviceInfo.isSupportReadErrorMSg()) {
            m62666c(4353);
        } else {
            JL_Log.m62984d(this.tag, "start", "device support reading error message.");
            m62669f();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62661a(ReadErrorMsgCmd.ReadErrorMsgResponse readErrorMsgResponse) {
        this.f65233d = readErrorMsgResponse;
    }

    /* JADX INFO: renamed from: a */
    public final void m62662a(ReadErrorMsgCmd readErrorMsgCmd) {
        if (readErrorMsgCmd != null && isRun()) {
            byte[] byteArray = this.f65232c.toByteArray();
            final short sCRC16 = CryptoUtil.CRC16(byteArray, (short) 0);
            final short crc = this.f65233d.getCrc();
            final int i10 = crc != sCRC16 ? 6 : 0;
            JL_Log.m62984d(this.tag, "handleStopRead", RcspUtil.formatString("sdk read logcat crc = %d(0x%X), firmware crc = %d(0x%X), status = %d", Short.valueOf(sCRC16), Short.valueOf(sCRC16), Short.valueOf(crc), Short.valueOf(crc), Integer.valueOf(i10)));
            readErrorMsgCmd.setStatus(i10);
            ReadErrorMsgCmd.ResponseReadResult responseReadResult = new ReadErrorMsgCmd.ResponseReadResult();
            responseReadResult.setSize(byteArray.length);
            responseReadResult.setCrc(sCRC16);
            readErrorMsgCmd.setParam(responseReadResult);
            this.mRcspOp.sendCommandResponse(this.f65231b, readErrorMsgCmd, new RcspCommandCallback<ReadErrorMsgCmd>() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.3
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, ReadErrorMsgCmd readErrorMsgCmd2) {
                    int i11 = i10;
                    ReadLogcatTask readLogcatTask = ReadLogcatTask.this;
                    if (i11 == 0) {
                        readLogcatTask.m62667d();
                        return;
                    }
                    readLogcatTask.m62665b(12544, "Check data crc error. firmware crc = " + ((int) crc) + ", data crc = " + ((int) sCRC16));
                }

                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    ReadLogcatTask.this.m62665b(baseError.getSubCode(), baseError.getMessage());
                }
            });
            return;
        }
        JL_Log.m62994w(this.tag, "handleStopRead", "Reading logcat did not start.");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62664a(BluetoothDevice bluetoothDevice) {
        return (bluetoothDevice == null || this.f65231b == null || !bluetoothDevice.getAddress().equals(this.f65231b.getAddress())) ? false : true;
    }
}

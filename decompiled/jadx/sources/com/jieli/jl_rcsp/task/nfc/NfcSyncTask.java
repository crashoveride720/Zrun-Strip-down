package com.jieli.jl_rcsp.task.nfc;

import android.bluetooth.BluetoothDevice;
import android.os.Message;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd;
import com.jieli.jl_rcsp.model.device.NfcMsg;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.BooleanNfcActionCallback;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NfcSyncTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final BluetoothDevice f65242b;

    /* JADX INFO: renamed from: c */
    public final int f65243c;

    /* JADX INFO: renamed from: d */
    public final ByteArrayOutputStream f65244d;

    /* JADX INFO: renamed from: e */
    public List<NfcMsg> f65245e;

    /* JADX INFO: renamed from: f */
    public final OnRcspCallback f65246f;

    public NfcSyncTask(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice, int i10) throws RuntimeException {
        super(rcspOpImpl);
        this.f65244d = new ByteArrayOutputStream();
        this.f65245e = new ArrayList();
        this.f65246f = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.nfc.NfcSyncTask.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (NfcSyncTask.this.isRun() && commandBase.getId() == 164 && (commandBase instanceof NFCOperationNoResponseCmd) && ((NFCOperationNoResponseCmd.Param) ((NFCOperationNoResponseCmd) commandBase).getParam()).getOp() == 1) {
                    NfcSyncTask.this.m62676d();
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (NfcSyncTask.this.isRun() && commandBase.getId() == 1) {
                    DataCmd dataCmd = (DataCmd) commandBase;
                    if (dataCmd.getParam().getXmOpCode() != 164) {
                        return;
                    }
                    NfcSyncTask.this.m62674a(dataCmd.getParam().getData());
                }
            }
        };
        this.f65242b = bluetoothDevice;
        this.f65243c = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62674a(byte[] bArr) {
        if (!isRun() || bArr == null || bArr.length == 0) {
            return;
        }
        removeTimeoutTask(4386);
        try {
            JL_Log.m62984d(this.tag, "onData", "outputStream size =  " + this.f65244d.size() + ", data = " + CHexConver.byte2HexStr(bArr));
            this.f65244d.write(bArr);
            startTimeoutTask(4386, (long) TaskBase.TIMEOUT);
        } catch (IOException e10) {
            callbackError(16389, "IO Exception = " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m62676d() {
        byte[] byteArray = this.f65244d.toByteArray();
        this.f65245e = m62678b(byteArray);
        JL_Log.m62987e(this.tag, "onFinish", "data len : " + byteArray.length);
        release();
        callbackFinish();
    }

    /* JADX INFO: renamed from: e */
    private void m62677e() {
        this.mRcspOp.registerOnRcspCallback(this.f65246f);
        this.f65244d.reset();
        callbackBegin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i10, String str) {
        JL_Log.m62987e(this.tag, "onError", "code : " + i10 + ", " + str);
        release();
        if (str == null) {
            callbackError(i10);
        } else {
            callbackError(i10, str);
        }
    }

    private void release() {
        this.f65244d.reset();
        this.mRcspOp.unregisterOnRcspCallback(this.f65246f);
    }

    /* JADX INFO: renamed from: b */
    public final List<NfcMsg> m62678b(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        JL_Log.m62984d(this.tag, "parseNfcMsgList", "data = " + CHexConver.byte2HexStr(bArr));
        if (bArr.length > 44) {
            int i10 = 0;
            while (i10 < bArr.length) {
                int i11 = i10 + 42;
                int i12 = i10 + 44;
                if (bArr.length <= i12) {
                    break;
                }
                int iBytesToInt = CHexConver.bytesToInt(bArr, i11, 2);
                JL_Log.m62984d(this.tag, "parseNfcMsgList", "nfcHeadLen = " + iBytesToInt + ", start = " + i11);
                if (bArr.length < i12 + iBytesToInt) {
                    break;
                }
                int i13 = iBytesToInt + 44;
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bArr, i10, bArr2, 0, i13);
                i10 += i13;
                NfcMsg nfcMsg = NfcMsg.parseNfcMsg(bArr2);
                JL_Log.m62984d(this.tag, "parseNfcMsgList", "nfcMsg = " + nfcMsg);
                if (nfcMsg != null) {
                    arrayList.add(nfcMsg);
                }
            }
        }
        return arrayList;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        isRun();
    }

    public List<NfcMsg> getNfcMsgs() {
        return this.f65245e;
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 4386) {
            JL_Log.m62987e(this.tag, "MSG_WAITING_FOR_DATA_TIMEOUT", "");
            callbackError(12290);
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        boolean zIsRun = isRun();
        String str = this.tag;
        if (!zIsRun) {
            JL_Log.m62987e(str, "start", "Task is in progress.");
            return;
        }
        JL_Log.m62984d(str, "start", "");
        m62677e();
        this.mRcspOp.sendRcspCommand(this.f65242b, CommandBuilder.buildStartNFCInfoSyncCmd(this.f65243c), new BooleanNfcActionCallback("StartNFCInfoSync", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.nfc.NfcSyncTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                NfcSyncTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcSyncTask.this.startTimeoutTask(4386, TaskBase.TIMEOUT);
            }
        }));
    }
}

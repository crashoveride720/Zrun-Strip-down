package com.jieli.jl_rcsp.task.contacts;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.SimpleTaskListener;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.smallfile.ReadFileTask;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class ReadContactsBySmallFileTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public ReadFileTask f65185b;

    /* JADX INFO: renamed from: c */
    public List<DeviceContacts> f65186c;

    public ReadContactsBySmallFileTask(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.f65186c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m62618a(short s10, byte[] bArr) {
        this.f65186c = DeviceContacts.fromData(s10, bArr);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            ReadFileTask readFileTask = this.f65185b;
            if (readFileTask != null) {
                readFileTask.cancel(b10);
            } else {
                callbackCancel(b10);
            }
        }
    }

    public List<DeviceContacts> getContacts() {
        return this.f65186c;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
            return;
        }
        callbackBegin();
        SmallFileTransferCmd smallFileTransferCmd = new SmallFileTransferCmd(new SmallFileTransferCmd.QueryParam((byte) 1));
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), smallFileTransferCmd, new CustomRcspActionCallback(this.tag + "#SmallFileTransfer", new OnOperationCallback<SmallFileTransferCmd.QueryResponse>() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsBySmallFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                ReadContactsBySmallFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(SmallFileTransferCmd.QueryResponse queryResponse) {
                List<SmallFileTransferCmd.QueryResponse.File> files = queryResponse.getFiles();
                if (files.isEmpty()) {
                    ReadContactsBySmallFileTask.this.m62618a((short) 0, new byte[0]);
                    ReadContactsBySmallFileTask.this.callbackFinish();
                } else {
                    final SmallFileTransferCmd.QueryResponse.File file = files.get(0);
                    ReadFileTask.Param param = new ReadFileTask.Param((byte) 1, file.f65093id, file.size, 0);
                    ReadContactsBySmallFileTask.this.f65185b = new ReadFileTask(((TaskBase) ReadContactsBySmallFileTask.this).mRcspOp, param);
                    ReadContactsBySmallFileTask.this.f65185b.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsBySmallFileTask.1.1
                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onCancel(int i10) {
                            ReadContactsBySmallFileTask.this.callbackCancel(i10);
                        }

                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onError(int i10, String str) {
                            ReadContactsBySmallFileTask.this.callbackError(i10, str);
                        }

                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onFinish() {
                            ReadContactsBySmallFileTask.this.m62618a(file.f65093id, ReadContactsBySmallFileTask.this.f65185b.getReadData());
                            ReadContactsBySmallFileTask.this.callbackFinish();
                        }

                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onProgress(int i10) {
                            ReadContactsBySmallFileTask.this.callbackProgress(i10);
                        }
                    });
                    ReadContactsBySmallFileTask.this.f65185b.start();
                }
            }
        }, new IHandleResult<SmallFileTransferCmd.QueryResponse, SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsBySmallFileTask.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public SmallFileTransferCmd.QueryResponse handleResult(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd2) {
                if (smallFileTransferCmd2 != null && smallFileTransferCmd2.getStatus() == 0 && (smallFileTransferCmd2.getResponse() instanceof SmallFileTransferCmd.QueryResponse)) {
                    return (SmallFileTransferCmd.QueryResponse) smallFileTransferCmd2.getResponse();
                }
                return null;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd2) {
                return 0;
            }
        }));
    }
}

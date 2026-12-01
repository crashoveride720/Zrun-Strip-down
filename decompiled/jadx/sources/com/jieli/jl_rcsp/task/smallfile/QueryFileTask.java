package com.jieli.jl_rcsp.task.smallfile;

import android.bluetooth.BluetoothDevice;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QueryFileTask extends TaskBase {
    public static final byte TYPE_BLOOD_OXYGEN = 4;
    public static final byte TYPE_CALL_LOG = 8;
    public static final byte TYPE_CONTACTS = 1;
    public static final byte TYPE_HEART_RATE = 3;
    public static final byte TYPE_MESSAGE_SYNC = 6;
    public static final byte TYPE_SLEEP = 5;
    public static final byte TYPE_SPORTS_RECORD = 2;
    public static final byte TYPE_STEP = 9;
    public static final byte TYPE_WEATHER = 7;

    /* JADX INFO: renamed from: b */
    public final Param f65263b;

    /* JADX INFO: renamed from: c */
    public List<File> f65264c;

    public static class File {

        /* JADX INFO: renamed from: id */
        public short f65266id;
        public int size;
        public byte type;

        public File(byte b10, short s10, int i10) {
            this.f65266id = s10;
            this.size = i10;
            this.type = b10;
        }

        public String toString() {
            return "File{id=" + ((int) this.f65266id) + ", size=" + this.size + ", type=" + ((int) this.type) + '}';
        }
    }

    public static class Param {
        public byte type;

        public Param(byte b10) {
            this.type = b10;
        }
    }

    public QueryFileTask(RcspOpImpl rcspOpImpl, Param param) {
        super(rcspOpImpl);
        if (param != null) {
            this.f65263b = param;
        } else {
            C3552j.m15396a("QueryFileTask.Param can not be null.");
            throw null;
        }
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
    }

    public List<File> getFiles() {
        return this.f65264c;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
        } else {
            callbackBegin();
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(new SmallFileTransferCmd.QueryParam(this.f65263b.type)), new RcspCommandCallback<SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.QueryFileTask.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                    int status = smallFileTransferCmd.getStatus();
                    if (status != 0) {
                        if (status == 2) {
                            onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(smallFileTransferCmd.getId()).setSn(smallFileTransferCmd.getOpCodeSn()));
                            return;
                        } else {
                            onErrCode(bluetoothDevice, QueryFileTask.this.buildResponseBadState(smallFileTransferCmd.getId(), smallFileTransferCmd.getOpCodeSn(), status));
                            return;
                        }
                    }
                    SmallFileTransferCmd.Response response = (SmallFileTransferCmd.Response) smallFileTransferCmd.getResponse();
                    if (!(response instanceof SmallFileTransferCmd.QueryResponse)) {
                        onErrCode(bluetoothDevice, new BaseError(12289));
                        return;
                    }
                    List<SmallFileTransferCmd.QueryResponse.File> files = ((SmallFileTransferCmd.QueryResponse) response).getFiles();
                    QueryFileTask.this.f65264c = new ArrayList();
                    if (files != null) {
                        for (SmallFileTransferCmd.QueryResponse.File file : files) {
                            QueryFileTask.this.f65264c.add(new File(file.type, file.f65093id, file.size));
                        }
                    }
                    QueryFileTask.this.callbackFinish();
                }

                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    QueryFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
                }
            });
        }
    }
}

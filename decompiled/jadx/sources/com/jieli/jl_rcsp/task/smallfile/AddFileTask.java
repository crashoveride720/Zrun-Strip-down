package com.jieli.jl_rcsp.task.smallfile;

import android.bluetooth.BluetoothDevice;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class AddFileTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final Param f65249b;

    /* JADX INFO: renamed from: c */
    public QueryFileTask.File f65250c;

    public AddFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl);
        if (param == null) {
            C3552j.m15396a("AddFileTask.Param can not be null.");
            throw null;
        }
        this.f65249b = param;
        if (param.f65256b == 0) {
            param.f65256b = DeviceStatusManager.getInstance().getMaxReceiveMtu(getConnectedDevice()) - 20;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62689a(int i10, int i11, short s10) {
        int iMin = Math.min(this.f65249b.size - i10, i11);
        byte[] bArr = new byte[iMin];
        System.arraycopy(this.f65249b.f65257c, i10, bArr, 0, iMin);
        final int i12 = iMin + i10;
        final short sCRC16 = CryptoUtil.CRC16(bArr, s10);
        final SmallFileTransferCmd.Param paramMo62688a = mo62688a((short) i10, (short) this.f65249b.size, bArr, sCRC16);
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(paramMo62688a), new RcspCommandCallback<SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.AddFileTask.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                int status = smallFileTransferCmd.getStatus();
                if (status != 0) {
                    if (status == 2) {
                        onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(smallFileTransferCmd.getId()).setSn(smallFileTransferCmd.getOpCodeSn()));
                        return;
                    } else {
                        onErrCode(bluetoothDevice, AddFileTask.this.buildResponseBadState(smallFileTransferCmd.getId(), smallFileTransferCmd.getOpCodeSn(), status));
                        return;
                    }
                }
                SmallFileTransferCmd.ResultResponse resultResponse = (SmallFileTransferCmd.ResultResponse) smallFileTransferCmd.getResponse();
                byte b10 = resultResponse.ret;
                if (b10 != 0) {
                    onErrCode(bluetoothDevice, AddFileTask.this.buildResponseBadResult(smallFileTransferCmd.getId(), smallFileTransferCmd.getOpCodeSn(), b10));
                    return;
                }
                AddFileTask.this.callbackProgress((int) ((((double) i12) * 100.0d) / ((double) AddFileTask.this.f65249b.size)));
                if (i12 < AddFileTask.this.f65249b.size) {
                    AddFileTask addFileTask = AddFileTask.this;
                    addFileTask.m62689a(i12, addFileTask.f65249b.f65256b, sCRC16);
                    return;
                }
                boolean z10 = paramMo62688a instanceof SmallFileTransferCmd.AddFileParam;
                AddFileTask addFileTask2 = AddFileTask.this;
                if (z10) {
                    addFileTask2.f65250c = new QueryFileTask.File(addFileTask2.f65249b.type, ((SmallFileTransferCmd.AddFileResponse) resultResponse).f65091id, AddFileTask.this.f65249b.size);
                    JL_Log.m62984d(((TaskBase) AddFileTask.this).tag, "write", "add small file finished id = " + ((int) AddFileTask.this.f65250c.f65266id));
                } else {
                    JL_Log.m62984d(((TaskBase) addFileTask2).tag, "write", "update small file finished id = " + ((int) AddFileTask.this.f65250c.f65266id));
                }
                AddFileTask.this.callbackFinish();
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                AddFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }
        });
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        throw new RuntimeException("can not invoke cancel method");
    }

    public QueryFileTask.File getFile() {
        return this.f65250c;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
        } else {
            callbackBegin();
            m62689a(this.f65249b.f65255a, Math.min(this.f65249b.f65256b, this.f65249b.size), (short) 0);
        }
    }

    public static class Param {

        /* JADX INFO: renamed from: a */
        public int f65255a = 0;

        /* JADX INFO: renamed from: b */
        public int f65256b;

        /* JADX INFO: renamed from: c */
        public byte[] f65257c;
        protected int size;
        protected byte type;

        public Param(byte b10, byte[] bArr) {
            this.type = b10;
            this.size = bArr.length;
            this.f65257c = bArr;
        }

        public byte[] getData() {
            return this.f65257c;
        }

        public int getOffset() {
            return this.f65255a;
        }

        public int getPacketSize() {
            return this.f65256b;
        }

        public int getSize() {
            return this.size;
        }

        public byte getType() {
            return this.type;
        }

        public void setData(byte[] bArr) {
            this.f65257c = bArr;
        }

        public void setOffset(int i10) {
            this.f65255a = i10;
        }

        public void setPacketSize(int i10) {
            this.f65256b = i10;
        }

        public void setSize(int i10) {
            this.size = i10;
        }

        public void setType(byte b10) {
            this.type = b10;
        }
    }

    /* JADX INFO: renamed from: a */
    public SmallFileTransferCmd.Param mo62688a(short s10, short s11, byte[] bArr, short s12) {
        return new SmallFileTransferCmd.AddFileParam(this.f65249b.type, s10, s11, bArr, s12);
    }
}

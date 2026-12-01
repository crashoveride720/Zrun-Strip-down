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
import com.jieli.jl_rcsp.util.RcspUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ReadFileTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public final Param f65267b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f65268c;

    public ReadFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl);
        if (param == null) {
            C3552j.m15396a("ReadFileTask.Param can not be null.");
            throw null;
        }
        if (param.f65275c <= 0) {
            C3552j.m15396a("The size must be greater than 0");
            throw null;
        }
        this.f65267b = param;
        if (param.f65277e == 0) {
            param.f65277e = DeviceStatusManager.getInstance().getMaxCommunicationMtu(getConnectedDevice()) - 20;
        }
        this.f65268c = ByteBuffer.allocate(param.f65275c - param.f65276d);
    }

    /* JADX INFO: renamed from: a */
    public final void m62711a(final int i10, final int i11, final short s10) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(new SmallFileTransferCmd.ReadFileParam(this.f65267b.f65273a, this.f65267b.f65274b, (short) i10, (short) i11, i10 == this.f65267b.f65276d ? (byte) 1 : (byte) 0)), new RcspCommandCallback<SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.ReadFileTask.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                int status = smallFileTransferCmd.getStatus();
                if (status != 0) {
                    if (status == 2) {
                        onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(smallFileTransferCmd.getId()).setSn(smallFileTransferCmd.getOpCodeSn()));
                        return;
                    } else {
                        onErrCode(bluetoothDevice, ReadFileTask.this.buildResponseBadState(smallFileTransferCmd.getId(), smallFileTransferCmd.getOpCodeSn(), status));
                        return;
                    }
                }
                SmallFileTransferCmd.Response response = (SmallFileTransferCmd.Response) smallFileTransferCmd.getResponse();
                if (!(response instanceof SmallFileTransferCmd.ReadFileResponse)) {
                    onErrCode(bluetoothDevice, new BaseError(12289));
                    return;
                }
                SmallFileTransferCmd.ReadFileResponse readFileResponse = (SmallFileTransferCmd.ReadFileResponse) response;
                byte b10 = readFileResponse.ret;
                if (b10 != 0) {
                    onErrCode(bluetoothDevice, ReadFileTask.this.buildResponseBadResult(smallFileTransferCmd.getId(), smallFileTransferCmd.getOpCodeSn(), b10));
                    return;
                }
                short sCRC16 = CryptoUtil.CRC16(readFileResponse.fileData, s10);
                if (sCRC16 != readFileResponse.crc) {
                    onErrCode(bluetoothDevice, new BaseError(12544, RcspUtil.formatString("app last crc = %x, app crc = %x, device crc = %x.", Short.valueOf(s10), Short.valueOf(sCRC16), Short.valueOf(readFileResponse.crc))));
                    return;
                }
                ReadFileTask.this.f65268c.put(readFileResponse.fileData);
                int i12 = i10 + i11;
                ReadFileTask.this.callbackProgress((int) ((((double) i12) * 100.0d) / ((double) ReadFileTask.this.f65267b.f65275c)));
                int iCapacity = ReadFileTask.this.f65268c.capacity();
                ReadFileTask readFileTask = ReadFileTask.this;
                if (i12 >= iCapacity) {
                    readFileTask.callbackFinish();
                } else {
                    readFileTask.m62711a(i12, Math.min(i11, readFileTask.f65267b.f65275c - i12), sCRC16);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                ReadFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }
        });
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        throw new RuntimeException("can not invoke cancel method");
    }

    public byte[] getReadData() {
        return this.f65268c.array();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
        } else {
            callbackBegin();
            m62711a(this.f65267b.f65276d, Math.min(this.f65267b.f65275c, this.f65267b.f65277e), (short) 0);
        }
    }

    public static class Param {

        /* JADX INFO: renamed from: a */
        public final byte f65273a;

        /* JADX INFO: renamed from: b */
        public final short f65274b;

        /* JADX INFO: renamed from: c */
        public final int f65275c;

        /* JADX INFO: renamed from: d */
        public final int f65276d;

        /* JADX INFO: renamed from: e */
        public int f65277e;

        public Param(byte b10, short s10, int i10, int i11) {
            this.f65273a = b10;
            this.f65274b = s10;
            this.f65275c = i10;
            this.f65276d = i11;
        }

        public short getId() {
            return this.f65274b;
        }

        public int getOffset() {
            return this.f65276d;
        }

        public int getPacketSize() {
            return this.f65277e;
        }

        public int getSize() {
            return this.f65275c;
        }

        public byte getType() {
            return this.f65273a;
        }

        public void setPacketSize(int i10) {
            this.f65277e = i10;
        }
    }
}

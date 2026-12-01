package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GetFileTask extends TaskBase {
    public static final String BYTE_ARRAY_STREAM = "byte_array_stream";
    public static final int REASON_CANCEL_TASK = 0;
    public static final int REASON_CRC_ERROR = 2;
    public static final int REASON_LOST_DATA = 1;

    /* JADX INFO: renamed from: k */
    public static final int f65123k = 8705;

    /* JADX INFO: renamed from: l */
    public static final int f65124l = 8706;

    /* JADX INFO: renamed from: b */
    public final String f65125b;

    /* JADX INFO: renamed from: c */
    public OutputStream f65126c;

    /* JADX INFO: renamed from: d */
    public byte[] f65127d;

    /* JADX INFO: renamed from: e */
    public final Param f65128e;

    /* JADX INFO: renamed from: f */
    public boolean f65129f;

    /* JADX INFO: renamed from: g */
    public HandlerThread f65130g;

    /* JADX INFO: renamed from: h */
    public Handler f65131h;

    /* JADX INFO: renamed from: i */
    public final Handler.Callback f65132i;

    /* JADX INFO: renamed from: j */
    public final OnRcspCallback f65133j;
    protected boolean useCrc;

    public static class Param {
        public short lastCrc;
        public int lastOffset;
        public int lastProgress;
        public int totalSize;

        public Param() {
            this.lastOffset = 0;
            this.lastCrc = (short) 0;
            this.lastProgress = -1;
        }

        public void reset() {
            this.totalSize = 0;
            this.lastOffset = 0;
            this.lastCrc = (short) 0;
            this.lastProgress = -1;
        }
    }

    public GetFileTask(RcspOpImpl rcspOpImpl, String str) throws RuntimeException {
        super(rcspOpImpl);
        this.f65126c = null;
        this.f65127d = new byte[0];
        this.useCrc = true;
        this.f65129f = false;
        this.f65132i = new Handler.Callback() { // from class: com.jieli.jl_rcsp.task.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f65176a.m62560a(message);
            }
        };
        this.f65133j = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.GetFileTask.4
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
                if (GetFileTask.this.isRun() && i10 != 1) {
                    GetFileTask.this.onError(8192);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (GetFileTask.this.isRun() && commandBase.getId() == 36) {
                    ReadFileFromDeviceCmd readFileFromDeviceCmd = (ReadFileFromDeviceCmd) commandBase;
                    ReadFileFromDeviceCmd.Param param = (ReadFileFromDeviceCmd.Param) readFileFromDeviceCmd.getParam();
                    if (param == null) {
                        return;
                    }
                    byte b10 = param.f65090op;
                    if (b10 == -128) {
                        byte b11 = ((ReadFileFromDeviceCmd.StopParam) param).ret;
                        GetFileTask getFileTask = GetFileTask.this;
                        if (b11 != 0) {
                            BaseError baseErrorBuildResponseBadResult = getFileTask.buildResponseBadResult(readFileFromDeviceCmd.getId(), readFileFromDeviceCmd.getOpCodeSn(), b11);
                            GetFileTask.this.onError(baseErrorBuildResponseBadResult.getSubCode(), baseErrorBuildResponseBadResult.getMessage());
                        } else if (getFileTask.f65131h != null && !GetFileTask.this.f65131h.sendEmptyMessage(GetFileTask.f65124l)) {
                            JL_Log.m62994w(GetFileTask.this.tag, "MSG_READ_FINISH", "lost message.");
                        }
                    } else if (b10 == -127) {
                        GetFileTask.this.m62563c(((ReadFileFromDeviceCmd.CancelParam) param).reason);
                    }
                    readFileFromDeviceCmd.setOpCodeSn(commandBase.getOpCodeSn());
                    readFileFromDeviceCmd.setStatus(0);
                    readFileFromDeviceCmd.setParam(new ReadFileFromDeviceCmd.Param(((ReadFileFromDeviceCmd.Param) readFileFromDeviceCmd.getParam()).f65090op));
                    GetFileTask.this.mRcspOp.sendCommandResponse(bluetoothDevice, readFileFromDeviceCmd, null);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (GetFileTask.this.isRun() && commandBase.getId() == 1) {
                    DataCmd dataCmd = (DataCmd) commandBase;
                    if (dataCmd.getParam().getXmOpCode() != 36) {
                        return;
                    }
                    byte[] data = dataCmd.getParam().getData();
                    if (GetFileTask.this.f65131h == null || GetFileTask.this.f65131h.sendMessage(GetFileTask.this.f65131h.obtainMessage(GetFileTask.f65123k, data))) {
                        return;
                    }
                    JL_Log.m62994w(GetFileTask.this.tag, "MSG_RECEIVE_DATA", "lost message.");
                }
            }
        };
        this.f65125b = str;
        this.f65128e = new Param();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i10, String str) {
        JL_Log.m62987e(this.tag, "onError ", "code = " + i10 + ", " + str);
        release();
        if (str == null) {
            callbackError(i10);
        } else {
            callbackError(i10, str);
        }
    }

    private void release() {
        setFileTransferState(false);
        this.f65128e.reset();
        this.f65129f = false;
        this.mRcspOp.unregisterOnRcspCallback(this.f65133j);
        Handler handler = this.f65131h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f65131h = null;
        }
        HandlerThread handlerThread = this.f65130g;
        if (handlerThread != null && !handlerThread.isInterrupted()) {
            this.f65130g.quit();
        }
        this.f65130g = null;
        OutputStream outputStream = this.f65126c;
        try {
            if (outputStream != null) {
                outputStream.flush();
                this.f65126c.close();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } finally {
            this.f65126c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62559a(byte[] bArr) {
        byte[] bArr2;
        ByteBuffer byteBuffer;
        if (!isRun() || bArr == null || bArr.length < 4) {
            return;
        }
        removeTimeoutTask(4386);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int i10 = byteBufferWrap.getInt();
        JL_Log.m62984d(this.tag, "onData", "offset = " + i10 + ", lastOffset = " + this.f65128e.lastOffset + ", data size = " + bArr.length);
        Param param = this.f65128e;
        if (param.lastOffset == 0) {
            param.lastOffset = i10;
        }
        int i11 = param.lastOffset;
        if (i11 != i10) {
            m62561b(1, RcspUtil.formatString("Offset does not match. sdk count offset = %d, firmware return offset = %d.", Integer.valueOf(i11), Integer.valueOf(i10)));
            return;
        }
        int i12 = (int) (((i11 * 1.0f) / param.totalSize) * 100.0f);
        if (param.lastProgress != i12) {
            param.lastProgress = i12;
            callbackProgress(i12);
        }
        if (this.useCrc) {
            short s10 = byteBufferWrap.getShort();
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBuffer = byteBufferWrap.get(bArr2);
            Param param2 = this.f65128e;
            param2.lastCrc = CryptoUtil.CRC16(bArr2, param2.lastCrc);
            JL_Log.m62984d(this.tag, "onData", RcspUtil.formatString("crc = %d(0x%X), lastCrc = %d(0x%X)", Short.valueOf(s10), Short.valueOf(s10), Short.valueOf(this.f65128e.lastCrc), Short.valueOf(this.f65128e.lastCrc)));
            short s11 = this.f65128e.lastCrc;
            if (s10 != s11) {
                m62561b(2, RcspUtil.formatString("CRC error. data crc = 0x%X, firmware return crc = 0x%X", Short.valueOf(s11), Short.valueOf(s10)));
                return;
            }
        } else {
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBuffer = byteBufferWrap.get(bArr2);
        }
        try {
            this.f65126c.write(bArr2);
            this.f65128e.lastOffset = i10 + bArr2.length;
            JL_Log.m62984d(this.tag, "onData", "buf size = " + bArr2.length + ", lastOffset = " + this.f65128e.lastOffset);
            startTimeoutTask(4386, (long) TaskBase.TIMEOUT);
            byteBuffer.rewind();
        } catch (IOException e10) {
            e10.printStackTrace();
            m62561b(1, "IO exception : " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62561b(final int i10, final String str) {
        if (isRun() && this.f65129f) {
            JL_Log.m62994w(this.tag, "cancelBigFileTransfer", "reason : " + i10 + ", " + str);
            this.f65129f = true;
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new ReadFileFromDeviceCmd(new ReadFileFromDeviceCmd.CancelParam(CHexConver.intToByte(i10))), new BooleanRcspActionCallback("cancelBigFileTransfer", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.GetFileTask.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    GetFileTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    int i11 = i10;
                    GetFileTask getFileTask = GetFileTask.this;
                    if (i11 != 0) {
                        getFileTask.onError(i11, str);
                    } else {
                        getFileTask.m62563c(0);
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62562c() {
        long length;
        if (isRun()) {
            OutputStream outputStream = this.f65126c;
            if (outputStream instanceof ByteArrayOutputStream) {
                byte[] byteArray = ((ByteArrayOutputStream) outputStream).toByteArray();
                this.f65127d = byteArray;
                length = byteArray.length;
            } else {
                length = outputStream instanceof FileOutputStream ? new File(this.f65125b).length() : 0L;
            }
            if (length != this.f65128e.totalSize) {
                onError(16387, "Data loss. Firmware return data size = " + this.f65128e.totalSize + ", Actual received data size = " + length);
                return;
            }
            JL_Log.m62990i(this.tag, "onFinish", "Reading file completed. " + this.f65125b);
            release();
            callbackProgress(100);
            callbackFinish();
        }
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        m62561b(b10, (String) null);
    }

    public abstract ReadFileFromDeviceCmd.Param createParam(BluetoothDevice bluetoothDevice);

    /* JADX INFO: renamed from: d */
    public final void m62564d() {
        this.f65128e.reset();
        this.f65127d = new byte[0];
        this.f65129f = false;
        this.mRcspOp.registerOnRcspCallback(this.f65133j);
        setFileTransferState(true);
        callbackBegin();
    }

    /* JADX INFO: renamed from: e */
    public final void m62565e() {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new ReadFileFromDeviceCmd(createParam(getConnectedDevice())), new CustomRcspActionCallback("ReadFileFromDevice", new OnOperationCallback<ReadFileFromDeviceCmd.StartResponse>() { // from class: com.jieli.jl_rcsp.task.GetFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                GetFileTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(ReadFileFromDeviceCmd.StartResponse startResponse) {
                GetFileTask.this.f65128e.totalSize = startResponse.size;
                GetFileTask.this.f65128e.lastCrc = (short) 0;
                GetFileTask.this.startTimeoutTask(4386, TaskBase.TIMEOUT);
            }
        }, new IHandleResult<ReadFileFromDeviceCmd.StartResponse, ReadFileFromDeviceCmd>() { // from class: com.jieli.jl_rcsp.task.GetFileTask.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public ReadFileFromDeviceCmd.StartResponse handleResult(BluetoothDevice bluetoothDevice, ReadFileFromDeviceCmd readFileFromDeviceCmd) {
                if (readFileFromDeviceCmd != null && readFileFromDeviceCmd.getStatus() == 0 && (readFileFromDeviceCmd.getResponse() instanceof ReadFileFromDeviceCmd.StartResponse)) {
                    return (ReadFileFromDeviceCmd.StartResponse) readFileFromDeviceCmd.getResponse();
                }
                return null;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ReadFileFromDeviceCmd readFileFromDeviceCmd) {
                return 0;
            }
        }));
    }

    public byte[] getCacheData() {
        return this.f65127d;
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 4386) {
            JL_Log.m62994w(this.tag, "MSG_WAITING_FOR_DATA_TIMEOUT", "");
            onError(12290, "Waiting for data timeout.");
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.m62994w(this.tag, "start", "Task is in progress.");
            return;
        }
        if (isFileTransfer()) {
            JL_Log.m62994w(this.tag, "start", "SDK in file transfer.");
            onError(4352);
            return;
        }
        if (isDeviceInCalling()) {
            onError(12545);
            return;
        }
        m62564d();
        HandlerThread handlerThread = new HandlerThread("ReadFileThread");
        this.f65130g = handlerThread;
        handlerThread.start();
        this.f65131h = new Handler(this.f65130g.getLooper(), this.f65132i);
        if (BYTE_ARRAY_STREAM.equals(this.f65125b)) {
            this.f65126c = new ByteArrayOutputStream();
        } else {
            try {
                this.f65126c = new FileOutputStream(this.f65125b);
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                onError(4097, RcspUtil.formatString("%s File not found.", WatchError.getErrorDesc(4097)));
                return;
            }
        }
        m62565e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i10) {
        onError(i10, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m62563c(int i10) {
        release();
        callbackCancel(i10);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean m62560a(Message message) {
        if (message == null) {
            return false;
        }
        int i10 = message.what;
        if (i10 != 8705) {
            if (i10 != 8706) {
                return true;
            }
            m62562c();
            return true;
        }
        Object obj = message.obj;
        if (!(obj instanceof byte[])) {
            return true;
        }
        m62559a((byte[]) obj);
        return true;
    }
}

package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import android.os.Message;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.NotifyPrepareEnvCmd;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.file_op.CancelLargeFileTransferCmd;
import com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd;
import com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferGetNameCmd;
import com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferOpCmd;
import com.jieli.jl_rcsp.model.command.file_op.StartLargeFileTransferCmd;
import com.jieli.jl_rcsp.model.command.file_op.StopLargeFileTransferCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.model.parameter.StartLargeFileTransferParam;
import com.jieli.jl_rcsp.model.response.StartLargeFileTransferResponse;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class TransferTask extends TaskBase {

    /* JADX INFO: renamed from: b */
    public String f65141b;

    /* JADX INFO: renamed from: c */
    public final CacheVar f65142c;

    /* JADX INFO: renamed from: d */
    public final Param f65143d;

    /* JADX INFO: renamed from: e */
    public ExecutorService f65144e;

    /* JADX INFO: renamed from: f */
    public final OnRcspCallback f65145f;
    public int maxRenameCount;

    public static class CacheVar {

        /* JADX INFO: renamed from: a */
        public RandomAccessFile f65158a;

        /* JADX INFO: renamed from: b */
        public short f65159b;

        /* JADX INFO: renamed from: c */
        public int f65160c;

        /* JADX INFO: renamed from: d */
        public long f65161d;

        /* JADX INFO: renamed from: e */
        public int f65162e;

        /* JADX INFO: renamed from: f */
        public int f65163f;

        /* JADX INFO: renamed from: g */
        public final LinkedBlockingQueue<SendData> f65164g;

        /* JADX INFO: renamed from: h */
        public boolean f65165h;

        /* JADX INFO: renamed from: i */
        public long f65166i;

        /* JADX INFO: renamed from: j */
        public long f65167j;

        /* JADX INFO: renamed from: k */
        public int f65168k;

        /* JADX INFO: renamed from: l */
        public boolean f65169l;

        public CacheVar() {
            this.f65163f = 0;
            this.f65164g = new LinkedBlockingQueue<>();
            this.f65167j = -1L;
            this.f65168k = -1;
        }

        /* JADX INFO: renamed from: a */
        public void m62603a() {
            RandomAccessFile randomAccessFile = this.f65158a;
            if (randomAccessFile != null) {
                try {
                    try {
                        randomAccessFile.close();
                        this.f65158a = null;
                    } catch (IOException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th2) {
                    this.f65158a = null;
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m62604b() {
            this.f65160c = 0;
            this.f65161d = 0L;
            this.f65162e = 0;
            this.f65163f = 0;
            this.f65165h = false;
            this.f65166i = 0L;
            this.f65167j = -1L;
            this.f65168k = -1;
            this.f65169l = false;
            this.f65164g.clear();
            m62603a();
        }
    }

    public static class SendData {

        /* JADX INFO: renamed from: a */
        public int f65171a;

        /* JADX INFO: renamed from: b */
        public byte[] f65172b;

        public SendData(int i10, byte[] bArr) {
            this.f65171a = i10;
            this.f65172b = bArr;
        }
    }

    public TransferTask(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice, String str, Param param) throws RuntimeException {
        super(rcspOpImpl, bluetoothDevice);
        this.maxRenameCount = 9;
        this.f65145f = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.TransferTask.9
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice2, int i10) {
                if (TransferTask.this.isRun() && i10 != 1) {
                    TransferTask.this.f65142c.f65169l = false;
                    TransferTask.this.onError(8192);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (!TransferTask.this.isRun() || commandBase == null) {
                    return;
                }
                switch (commandBase.getId()) {
                    case 28:
                        StopLargeFileTransferCmd stopLargeFileTransferCmd = (StopLargeFileTransferCmd) commandBase;
                        StopLargeFileTransferCmd.Param param2 = (StopLargeFileTransferCmd.Param) stopLargeFileTransferCmd.getParam();
                        if (param2 != null) {
                            int reason = param2.getReason();
                            stopLargeFileTransferCmd.setParam(null);
                            stopLargeFileTransferCmd.setStatus(0);
                            TransferTask.this.mRcspOp.sendCommandResponse(bluetoothDevice2, stopLargeFileTransferCmd, null);
                            TransferTask.this.m62593c(reason);
                            break;
                        }
                        break;
                    case 29:
                        LargeFileTransferOpCmd largeFileTransferOpCmd = (LargeFileTransferOpCmd) commandBase;
                        int i10 = TransferTask.this.f65142c.f65160c;
                        TransferTask transferTask = TransferTask.this;
                        if (i10 != 0) {
                            transferTask.m62589a(largeFileTransferOpCmd);
                        } else {
                            JL_Log.m62987e(transferTask.tag, "onRcspCommand", "mtu is 0");
                        }
                        break;
                    case 30:
                        CancelLargeFileTransferCmd cancelLargeFileTransferCmd = (CancelLargeFileTransferCmd) commandBase;
                        cancelLargeFileTransferCmd.setParam(null);
                        cancelLargeFileTransferCmd.setStatus(0);
                        TransferTask.this.mRcspOp.sendCommandResponse(bluetoothDevice2, cancelLargeFileTransferCmd, null);
                        TransferTask.this.m62598h();
                        break;
                    case 32:
                        TransferTask.this.m62588a((LargeFileTransferGetNameCmd) commandBase);
                        break;
                }
            }
        };
        if (param == null) {
            C3552j.m15396a("TransferTask.Param can not be null.");
            throw null;
        }
        this.f65143d = param;
        JL_Log.m62984d(this.tag, "init", param + ", class = " + this);
        this.f65142c = new CacheVar();
        setPath(str);
    }

    /* JADX INFO: renamed from: i */
    private void m62582i() {
        this.f65142c.m62604b();
        this.mRcspOp.registerOnRcspCallback(this.f65145f);
        setFileTransferState(true);
        callbackBegin();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m62589a(final LargeFileTransferOpCmd largeFileTransferOpCmd) {
        final int i10 = this.f65142c.f65160c;
        if (isRun() && i10 > 0 && this.f65142c.f65158a != null) {
            LargeFileTransferOpCmd.Param param = (LargeFileTransferOpCmd.Param) largeFileTransferOpCmd.getParam();
            if (param instanceof LargeFileTransferOpCmd.ReadDataParam) {
                LargeFileTransferOpCmd.ReadDataParam readDataParam = (LargeFileTransferOpCmd.ReadDataParam) param;
                final int offset = readDataParam.getOffset();
                final int bufSize = readDataParam.getBufSize();
                long jM62583a = m62583a(this.f65142c.f65166i);
                final int opCodeSn = largeFileTransferOpCmd.getOpCodeSn();
                CacheVar cacheVar = this.f65142c;
                if (cacheVar.f65167j == offset || cacheVar.f65168k == opCodeSn) {
                    JL_Log.m62994w(this.tag, "pullData", RcspUtil.formatString("Received same packet.Skip! sn : %s, offset : %s, buffer size : %s, take time = %d", RcspUtil.formatInt(opCodeSn), RcspUtil.formatInt(offset), RcspUtil.formatInt(bufSize), Long.valueOf(jM62583a)));
                    return;
                }
                JL_Log.m62984d(this.tag, "pullData", "offset : " + RcspUtil.formatInt(offset) + ", size : " + RcspUtil.formatInt(bufSize));
                removeTimeoutTask(4386);
                if (offset > 512) {
                    int i11 = this.f65142c.f65163f;
                    float f10 = i11 == 0 ? LlmConfig.TEMPERATURE_MIN : (offset * 100.0f) / i11;
                    callbackProgress((int) (f10 <= 100.0f ? f10 : 100.0f));
                }
                try {
                    try {
                        this.f65144e.execute(new Runnable() { // from class: com.jieli.jl_rcsp.task.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f65223a.m62585a(opCodeSn, offset, bufSize, i10, largeFileTransferOpCmd);
                            }
                        });
                    } catch (Exception e10) {
                        e = e10;
                        onError(16389, "Exception = " + e.getMessage());
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62593c(int i10) {
        Folder currentReadFile;
        CacheVar cacheVar = this.f65142c;
        cacheVar.f65169l = false;
        long jM62583a = m62583a(cacheVar.f65161d);
        JL_Log.m62990i(this.tag, "onStop", "Transfer file take time -->" + jM62583a + ", reason = " + i10);
        if (i10 != 0) {
            BaseError baseErrorM62584a = m62584a(i10, 28);
            onError(baseErrorM62584a.getSubCode(), baseErrorM62584a.getMessage());
            return;
        }
        JL_Log.m62990i(this.tag, "onStop", "Transfer of large file is complete.");
        SDCardBean sDCardBeanM62595e = m62595e();
        if (sDCardBeanM62595e != null && (currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanM62595e)) != null) {
            currentReadFile.setLoadFinished(false);
        }
        release();
        callbackProgress(100);
        callbackFinish();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            JL_Log.m62984d(this.tag, "cancel", "reason : " + ((int) b10));
            m62587a(new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.m62598h();
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m62594d() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: e */
    public final SDCardBean m62595e() {
        List<SDCardBean> onlineDev = FileBrowseManager.getInstance().getOnlineDev();
        if (onlineDev != null && !onlineDev.isEmpty()) {
            for (SDCardBean sDCardBean : onlineDev) {
                if (sDCardBean.getDevHandler() == this.f65143d.devHandler) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m62596f() throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(this.f65141b);
        if (file.exists() && !file.isDirectory()) {
            long j10 = 0;
            if (file.length() != 0) {
                long jM62594d = m62594d();
                FileInputStream fileInputStream2 = null;
                try {
                    try {
                        try {
                            this.f65142c.f65158a = new RandomAccessFile(file, "r");
                            this.f65142c.f65163f = (int) file.length();
                            fileInputStream = new FileInputStream(file);
                            try {
                                long jAvailable = fileInputStream.available();
                                byte[] bArr = new byte[2048];
                                short sCRC16 = 0;
                                while (true) {
                                    int i10 = fileInputStream.read(bArr);
                                    if (i10 == -1) {
                                        break;
                                    }
                                    byte[] bArr2 = new byte[i10];
                                    System.arraycopy(bArr, 0, bArr2, 0, i10);
                                    sCRC16 = CryptoUtil.CRC16(bArr2, sCRC16);
                                    j10 += (long) i10;
                                }
                                long jM62583a = m62583a(jM62594d);
                                this.f65142c.f65159b = sCRC16;
                                JL_Log.m62984d(this.tag, "countFileCrc", RcspUtil.formatString("Take data time = %d, file len = %d, file size = %d, data size = %d, crc = %s", Long.valueOf(jM62583a), Integer.valueOf(this.f65142c.f65163f), Long.valueOf(jAvailable), Long.valueOf(j10), RcspUtil.formatInt(sCRC16)));
                                CacheVar cacheVar = this.f65142c;
                                if (cacheVar.f65163f != j10) {
                                    cacheVar.f65163f = (int) j10;
                                }
                                m62601l();
                                fileInputStream.close();
                                return;
                            } catch (Exception e10) {
                                e = e10;
                                fileInputStream2 = fileInputStream;
                                e.printStackTrace();
                                onError(16389, "IO Exception : " + e.getMessage());
                                if (fileInputStream2 != null) {
                                    fileInputStream2.close();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = fileInputStream2;
                        }
                    } catch (Exception e12) {
                        e = e12;
                    }
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
        }
        onError(4097, RcspUtil.formatString("Path is invalid. path = " + this.f65141b, new Object[0]));
    }

    /* JADX INFO: renamed from: g */
    public final void m62597g() {
        boolean zIsEmpty = this.f65142c.f65164g.isEmpty();
        CacheVar cacheVar = this.f65142c;
        if (zIsEmpty) {
            cacheVar.f65165h = false;
            if (isRun()) {
                startTimeoutTask(4386, TaskBase.TIMEOUT);
                return;
            }
            return;
        }
        SendData sendDataPoll = cacheVar.f65164g.poll();
        if (sendDataPoll == null) {
            return;
        }
        m62586a(sendDataPoll.f65171a, sendDataPoll.f65172b, new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.8
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                TransferTask.this.m62597g();
            }
        });
    }

    public String getPath() {
        return this.f65141b;
    }

    /* JADX INFO: renamed from: h */
    public final void m62598h() {
        this.f65142c.f65169l = false;
        release();
        callbackCancel(0);
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 4386) {
            onError(12290);
        }
        return super.handleTaskMessage(message);
    }

    /* JADX INFO: renamed from: j */
    public final void m62599j() {
        if (isRun()) {
            final BluetoothDevice connectedDevice = getConnectedDevice();
            this.mRcspOp.sendRcspCommand(connectedDevice, new NotifyPrepareEnvCmd(new NotifyPrepareEnvCmd.NotifyPrepareTransferLargeFileParam()), new BooleanRcspActionCallback("prepareBigFileTransferEnv", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.4
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.f65142c.f65169l = true;
                    DeviceInfo deviceInfo = TransferTask.this.mRcspOp.getDeviceInfo(connectedDevice);
                    if (deviceInfo == null || deviceInfo.isSupportPackageCrc16()) {
                        TransferTask.this.m62600k();
                    } else {
                        TransferTask.this.m62602m();
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m62600k() {
        if (isRun()) {
            Param param = this.f65143d;
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DeviceExtendParamCmd(new DeviceExtendParamCmd.FileTransferParam(param.devHandler, param.appHasCrc16)), new CustomRcspActionCallback("readExternParam", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.5
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.f65143d.f65170a = bool.booleanValue();
                    TransferTask.this.m62602m();
                }
            }, new IHandleResult<Boolean, DeviceExtendParamCmd>() { // from class: com.jieli.jl_rcsp.task.TransferTask.6
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public Boolean handleResult(BluetoothDevice bluetoothDevice, DeviceExtendParamCmd deviceExtendParamCmd) {
                    return (deviceExtendParamCmd == null || !(deviceExtendParamCmd.getResponse() instanceof DeviceExtendParamCmd.FileTransferResponse)) ? Boolean.FALSE : Boolean.valueOf(((DeviceExtendParamCmd.FileTransferResponse) deviceExtendParamCmd.getResponse()).hasCrc16);
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DeviceExtendParamCmd deviceExtendParamCmd) {
                    return 0;
                }
            }));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m62601l() {
        if (isRun()) {
            JL_Log.m62984d(this.tag, "startFileTransferFlow", "" + this.f65143d);
            if (!this.f65143d.useFlash) {
                m62599j();
                return;
            }
            File file = new File(this.f65141b);
            m62590a(WatchConstant.FAT_FS_ROOT + file.getName(), (int) file.length());
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0090  */
    /* JADX INFO: renamed from: m */
    public final void m62602m() {
        int iIndexOf;
        if (isRun()) {
            JL_Log.m62984d(this.tag, "startTransferActual", "path = " + this.f65141b);
            File file = new File(this.f65141b);
            if (!file.exists() || file.isDirectory() || file.length() == 0) {
                onError(4097, RcspUtil.formatString("Path is invalid. path = " + this.f65141b, new Object[0]));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(RcspUtil.formatString("%08x", Integer.valueOf((file.getName() + file.lastModified()).hashCode())));
            sb2.append(".tmp\u0000");
            String string = sb2.toString();
            String str = this.f65143d.outputDirPath;
            if (str == null) {
                iIndexOf = -1;
            } else {
                String str2 = File.separator;
                if (str.startsWith(str2)) {
                    iIndexOf = this.f65143d.outputDirPath.indexOf(str2);
                } else {
                    iIndexOf = -1;
                }
            }
            Param param = this.f65143d;
            String strSubstring = iIndexOf == -1 ? param.outputDirPath : param.outputDirPath.substring(iIndexOf);
            if (strSubstring != null && !strSubstring.isEmpty()) {
                String str3 = File.separator;
                if (strSubstring.endsWith(str3)) {
                    string = strSubstring.concat(string);
                } else {
                    string = strSubstring + str3 + string;
                }
            }
            JL_Log.m62984d(this.tag, "startTransferActual", "tempPath --->".concat(string));
            byte[] bytes = string.getBytes();
            CacheVar cacheVar = this.f65142c;
            m62591a(bytes, cacheVar.f65163f, cacheVar.f65159b);
        }
    }

    public void onError(final int i10, final String str) {
        if (isFileTransfer() && this.f65142c.f65169l) {
            JL_Log.m62994w(this.tag, "onError", "app exit transfer task.");
            m62587a(new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.f65142c.f65169l = false;
                    TransferTask.this.onError(i10, str);
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    onFailed(new BaseError(0));
                }
            });
            return;
        }
        release();
        if (str == null) {
            callbackError(i10);
        } else {
            callbackError(i10, str);
        }
    }

    public void release() {
        setFileTransferState(false);
        this.f65142c.m62604b();
        this.mRcspOp.unregisterOnRcspCallback(this.f65145f);
        if (this.f65144e.isShutdown()) {
            return;
        }
        this.f65144e.shutdownNow();
    }

    public void setPath(String str) {
        this.f65141b = str;
        int iLastIndexOf = str.lastIndexOf(File.separator);
        if (iLastIndexOf != -1) {
            if (str.length() - (iLastIndexOf + 1) > 9) {
                this.maxRenameCount = 32;
            } else {
                this.maxRenameCount = 9;
            }
        }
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
        } else {
            if (isDeviceInCalling()) {
                JL_Log.m62994w(this.tag, "start", "Device in calling.");
                onError(12545);
                return;
            }
            ExecutorService executorService = this.f65144e;
            if (executorService == null || executorService.isShutdown()) {
                this.f65144e = Executors.newSingleThreadExecutor();
            }
            m62582i();
            m62592c();
        }
    }

    public static class Param {
        public int devHandler;
        public String outputDirPath;
        public boolean appHasCrc16 = true;
        public boolean useFlash = false;
        public boolean isOtherEncode = false;
        public String encodeType = StandardCharsets.UTF_16LE.name();

        /* JADX INFO: renamed from: a */
        public boolean f65170a = false;

        public String toString() {
            return "Param{devHandler=" + this.devHandler + ", appHasCrc16=" + this.appHasCrc16 + ", useFlash=" + this.useFlash + ", firmwareHasCrc16=" + this.f65170a + ", isOtherEncode=" + this.isOtherEncode + ", encodeType=" + this.encodeType + ", outputDirPath=" + this.outputDirPath + '}';
        }
    }

    public void onError(int i10) {
        onError(i10, null);
    }

    public TransferTask(RcspOpImpl rcspOpImpl, String str, Param param) throws RuntimeException {
        this(rcspOpImpl, null, str, param);
    }

    /* JADX INFO: renamed from: c */
    public final void m62592c() {
        try {
            this.f65144e.execute(new Runnable() { // from class: com.jieli.jl_rcsp.task.i
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f65229a.m62596f();
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
            onError(16389, "Exception : " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m62583a(long j10) {
        return m62594d() - j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m62588a(LargeFileTransferGetNameCmd largeFileTransferGetNameCmd) {
        if (isRun()) {
            startTimeoutTask(4386, TaskBase.TIMEOUT);
            String name = new File(this.f65141b).getName();
            JL_Log.m62984d(this.tag, "onGetName", "File name = " + name + ", retryName = " + this.f65142c.f65162e);
            largeFileTransferGetNameCmd.setParam(new LargeFileTransferGetNameCmd.Param(name, this.f65142c.f65162e).setOtherEncode(this.f65143d.isOtherEncode).setEncodeType(this.f65143d.encodeType));
            largeFileTransferGetNameCmd.setStatus(this.f65142c.f65162e >= this.maxRenameCount ? 1 : 0);
            largeFileTransferGetNameCmd.setOpCodeSn(largeFileTransferGetNameCmd.getOpCodeSn());
            this.mRcspOp.sendCommandResponse(getConnectedDevice(), largeFileTransferGetNameCmd, null);
            if (this.f65143d.useFlash) {
                return;
            }
            CacheVar cacheVar = this.f65142c;
            int i10 = cacheVar.f65162e;
            if (i10 >= this.maxRenameCount) {
                onError(16898);
            } else {
                cacheVar.f65162e = i10 + 1;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final BaseError m62584a(int i10, int i11) {
        int i12;
        if (i10 == 1) {
            i12 = WatchError.ERR_FAT_WRITE;
        } else if (i10 == 2) {
            i12 = WatchError.ERR_DATA_OVER_LIMIT;
        } else if (i10 != 3) {
            i12 = i10 != 4 ? 12293 : 16897;
        } else {
            i12 = 12544;
        }
        return i12 == 12293 ? buildResponseBadResult(i11, 0, i10) : new BaseError(i12);
    }

    /* JADX INFO: renamed from: a */
    public final void m62590a(String str, int i10) {
        if (isRun()) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashInsertNewFileStartCmd(str, i10), new BooleanRcspActionCallback("startCreateFlashFile", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.m62599j();
                }
            }));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62591a(byte[] bArr, int i10, short s10) {
        JL_Log.m62984d(this.tag, "startBigFileTransfer", RcspUtil.formatString("size = %d, crc16 = %d(0x%X)", Integer.valueOf(i10), Short.valueOf(s10), Short.valueOf(s10)));
        long jM62594d = m62594d();
        CacheVar cacheVar = this.f65142c;
        cacheVar.f65161d = jM62594d;
        cacheVar.f65166i = jM62594d;
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new StartLargeFileTransferCmd(new StartLargeFileTransferParam(bArr, i10, s10)), new RcspCommandCallback<StartLargeFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.TransferTask.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, StartLargeFileTransferCmd startLargeFileTransferCmd) {
                BaseError sn2;
                if (startLargeFileTransferCmd.getStatus() != 0) {
                    short transferMtu = ((StartLargeFileTransferResponse) startLargeFileTransferCmd.getResponse()).getTransferMtu();
                    if (transferMtu != 0) {
                        sn2 = TransferTask.this.m62584a(transferMtu, startLargeFileTransferCmd.getId());
                    } else {
                        sn2 = startLargeFileTransferCmd.getStatus() == 2 ? new BaseError(4353).setOpCode(startLargeFileTransferCmd.getId()).setSn(startLargeFileTransferCmd.getOpCodeSn()) : TransferTask.this.buildResponseBadState(startLargeFileTransferCmd.getId(), startLargeFileTransferCmd.getOpCodeSn(), startLargeFileTransferCmd.getStatus());
                    }
                    onErrCode(bluetoothDevice, sn2);
                    return;
                }
                TransferTask.this.f65142c.f65160c = ((StartLargeFileTransferResponse) startLargeFileTransferCmd.getResponse()).getTransferMtu();
                JL_Log.m62984d(TransferTask.this.tag, "startBigFileTransfer", "transferMtu = " + TransferTask.this.f65142c.f65160c);
                int i11 = TransferTask.this.f65142c.f65160c;
                TransferTask transferTask = TransferTask.this;
                if (i11 <= 0) {
                    onErrCode(bluetoothDevice, new BaseError(4097, RcspUtil.formatString("Device[%s] return an invalid mtu : %d.", bluetoothDevice, Integer.valueOf(transferTask.f65142c.f65160c))));
                } else {
                    transferTask.startTimeoutTask(4386, TaskBase.TIMEOUT);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                JL_Log.m62987e(TransferTask.this.tag, "startBigFileTransfer", "onErrCode ---> " + baseError);
                TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m62586a(int i10, byte[] bArr, OnOperationCallback<Boolean> onOperationCallback) {
        DataParam dataParam = new DataParam(bArr);
        dataParam.setXmOpCode(i10);
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DataCmd(dataParam), new BooleanRcspActionCallback("sendData", onOperationCallback));
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62585a(int i10, int i11, int i12, int i13, LargeFileTransferOpCmd largeFileTransferOpCmd) {
        int i14;
        byte[] bArr;
        try {
            CacheVar cacheVar = this.f65142c;
            cacheVar.f65168k = i10;
            long j10 = i11;
            cacheVar.f65167j = j10;
            cacheVar.f65166i = m62594d();
            this.f65142c.f65158a.seek(j10);
            byte[] bArr2 = new byte[0];
            int iMin = Math.min(i12, this.f65142c.f65163f - i11);
            if (iMin >= 0) {
                bArr2 = new byte[iMin];
                i14 = this.f65142c.f65158a.read(bArr2);
            } else {
                i14 = -1;
            }
            if (i14 == -1) {
                onError(16389, "Failed to read data. offset = " + i11 + ", packetSize = " + iMin + ", buffer : " + i12);
                return;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 0, i14);
            int i15 = 0;
            int i16 = 0;
            while (i15 < i14) {
                int iMin2 = Math.min(i13, i14 - i15);
                int i17 = i15 + iMin2;
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrCopyOfRange, i15, i17);
                Param param = this.f65143d;
                if (param.appHasCrc16 && param.f65170a) {
                    bArr = new byte[iMin2 + 3];
                    short sCRC16 = CryptoUtil.CRC16(bArrCopyOfRange2, (short) 0);
                    bArr[1] = (byte) ((sCRC16 >> 8) & 255);
                    bArr[2] = (byte) (sCRC16 & 255);
                    System.arraycopy(bArrCopyOfRange2, 0, bArr, 3, iMin2);
                } else {
                    bArr = new byte[iMin2 + 1];
                    System.arraycopy(bArrCopyOfRange2, 0, bArr, 1, iMin2);
                }
                bArr[0] = CHexConver.intToByte(i16);
                this.f65142c.f65164g.add(new SendData(largeFileTransferOpCmd.getId(), bArr));
                i16++;
                i15 = i17;
            }
            if (this.f65142c.f65165h) {
                return;
            }
            m62597g();
        } catch (IOException e10) {
            onError(16389, "IO Exception = " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62587a(OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new CancelLargeFileTransferCmd(), new BooleanRcspActionCallback("cancel", onOperationCallback));
    }
}

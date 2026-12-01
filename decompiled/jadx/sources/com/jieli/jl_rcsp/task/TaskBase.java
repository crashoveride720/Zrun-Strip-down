package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TaskBase implements ITask {
    public static final int ERR_BUSY = 4352;
    public static final int ERR_COMMAND_RESPONSE = 12292;
    public static final int ERR_CRC_CHECK = 12544;
    public static final int ERR_DEVICE_IN_CALL = 12545;
    public static final int ERR_DEVICE_NOT_CONNECT = 8192;
    public static final int ERR_FUNC_NOT_SUPPORT = 4353;
    public static final int ERR_IO_EXCEPTION = 16389;
    public static final int ERR_MISSING_DATA = 16387;
    public static final int ERR_NO_TARGET_STORAGE = 16384;
    public static final int ERR_PARAM = 4097;
    public static final int ERR_RENAME = 16898;
    public static final int ERR_WAIT_DATA_TIMEOUT = 12290;
    protected static final int MSG_WAITING_FOR_DATA_TIMEOUT = 4386;
    protected static int TIMEOUT = 20000;

    /* JADX INFO: renamed from: a */
    public volatile boolean f65140a;
    protected TaskListener listener;
    protected final BluetoothDevice mDevice;
    protected final DeviceStatusManager mDeviceStatusManager;
    protected final RcspOpImpl mRcspOp;
    protected final String tag;
    protected final Handler uiHandler;

    public TaskBase(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice) throws RuntimeException {
        this.tag = getClass().getSimpleName();
        this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.task.d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f65203a.handleTaskMessage(message);
            }
        });
        if (rcspOpImpl == null) {
            C3552j.m15396a("RcspOpImpl can not be null.");
            throw null;
        }
        this.mRcspOp = rcspOpImpl;
        this.mDevice = bluetoothDevice == null ? rcspOpImpl.getTargetDevice() : bluetoothDevice;
        this.mDeviceStatusManager = DeviceStatusManager.getInstance();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62567a(int i10) {
        JL_Log.m62994w(this.tag, "callbackCancel", "reason : " + i10);
        this.uiHandler.removeCallbacksAndMessages(null);
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onCancel(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m62569b() {
        JL_Log.m62984d(this.tag, "callbackFinish", "Success");
        this.uiHandler.removeCallbacksAndMessages(null);
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onFinish();
        }
    }

    public BaseError buildResponseBadResult(int i10, int i11, int i12) {
        return RcspErrorCode.buildJsonError(i10, i11, 12293, i12, RcspUtil.formatInt(i12));
    }

    public BaseError buildResponseBadState(int i10, int i11, int i12) {
        return RcspErrorCode.buildJsonError(i10, i11, 12292, i12, StateCode.printResponseStatus(i12));
    }

    public void callbackBegin() {
        this.f65140a = true;
        runInMainThread(new Runnable() { // from class: com.jieli.jl_rcsp.task.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f65222a.m62566a();
            }
        });
    }

    public void callbackCancel(final int i10) {
        if (this.f65140a) {
            this.f65140a = false;
            runInMainThread(new Runnable() { // from class: com.jieli.jl_rcsp.task.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65180a.m62567a(i10);
                }
            });
        }
    }

    public void callbackError(final int i10, final String str) {
        this.f65140a = false;
        runInMainThread(new Runnable() { // from class: com.jieli.jl_rcsp.task.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f65177a.m62568a(i10, str);
            }
        });
    }

    public void callbackFinish() {
        if (this.f65140a) {
            this.f65140a = false;
            runInMainThread(new Runnable() { // from class: com.jieli.jl_rcsp.task.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65204a.m62569b();
                }
            });
        }
    }

    public void callbackProgress(final int i10) {
        if (this.f65140a) {
            runInMainThread(new Runnable() { // from class: com.jieli.jl_rcsp.task.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65205a.m62570b(i10);
                }
            });
        }
    }

    public BluetoothDevice getConnectedDevice() {
        return this.mDevice;
    }

    public boolean handleTaskMessage(Message message) {
        return true;
    }

    public boolean isDeviceInCalling() {
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo(getConnectedDevice());
        return deviceInfo != null && deviceInfo.getPhoneStatus() == 1;
    }

    public boolean isFileTransfer() {
        return isFunctionWorking(1);
    }

    public boolean isFunctionWorking(int i10) {
        return this.mDeviceStatusManager.isFunctionWorking(getConnectedDevice(), i10);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public boolean isRun() {
        return this.f65140a;
    }

    public void removeTimeoutTask(int i10) {
        this.uiHandler.removeMessages(i10);
    }

    public void runInMainThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.uiHandler.post(runnable);
        }
    }

    public void setFileTransferState(boolean z10) {
        setFunctionState(1, z10);
    }

    public void setFunctionState(int i10, boolean z10) {
        this.mDeviceStatusManager.updateFunctionState(getConnectedDevice(), i10, z10);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void setListener(TaskListener taskListener) {
        this.listener = taskListener;
    }

    public void startTimeoutTask(int i10, long j10) {
        removeTimeoutTask(i10);
        this.uiHandler.sendEmptyMessageDelayed(i10, j10);
    }

    public void callbackError(int i10) {
        callbackError(i10, WatchError.getErrorDesc(i10));
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m62570b(int i10) {
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onProgress(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62566a() {
        JL_Log.m62984d(this.tag, "callbackBegin", "start");
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onBegin();
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62568a(int i10, String str) {
        JL_Log.m62987e(this.tag, "callbackError", RcspUtil.formatString("code : %s, %s", RcspUtil.formatInt(i10), str));
        this.uiHandler.removeCallbacksAndMessages(null);
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onError(i10, str);
        }
    }

    public TaskBase(RcspOpImpl rcspOpImpl) throws RuntimeException {
        this(rcspOpImpl, null);
    }
}

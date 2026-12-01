package com.jieli.jl_rcsp.watch;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;

/* JADX INFO: loaded from: classes4.dex */
public class WatchProgressHandler implements OnFatFileProgressListener {
    public static final int OP_CREATE_FILE = 1;
    public static final int OP_DELETE_FILE = 2;
    public static final int OP_REPLACE_FILE = 3;
    public static final int OP_RESTORE_SYS = 4;

    /* JADX INFO: renamed from: i */
    public static final String f65679i = "WatchProgressHandler";

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f65680a;

    /* JADX INFO: renamed from: b */
    public final IWatchManager f65681b;

    /* JADX INFO: renamed from: c */
    public final int f65682c;

    /* JADX INFO: renamed from: d */
    public final OnFatFileProgressListener f65683d;

    /* JADX INFO: renamed from: e */
    public final Handler f65684e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    public int f65685f = -1;

    /* JADX INFO: renamed from: g */
    public final CustomRcspActionCallback<Boolean, ExternalFlashIOCtrlCmd> f65686g = new CustomRcspActionCallback<>("handleStopEvent", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.3
        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onFailed(BaseError baseError) {
            WatchProgressHandler.this.m63019a(baseError.getSubCode());
        }

        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onSuccess(Boolean bool) {
            if (!(WatchProgressHandler.this.f65681b instanceof RcspWatch) || WatchProgressHandler.this.f65682c != 1) {
                WatchProgressHandler.this.f65681b.jumpToUpdateResource(true, WatchProgressHandler.this.f65687h);
            } else {
                WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
                watchProgressHandler.m63019a(watchProgressHandler.f65685f);
            }
        }
    }, new IHandleResult<Boolean, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.4
        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
            ExternalFlashIOCtrlResponse response;
            if (externalFlashIOCtrlCmd == null || (response = externalFlashIOCtrlCmd.getResponse()) == null) {
                return -1;
            }
            return response.getResult();
        }

        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
            return Boolean.TRUE;
        }
    });

    /* JADX INFO: renamed from: h */
    public final OnWatchOpCallback<Boolean> f65687h = new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.5
        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onFailed(BaseError baseError) {
            WatchProgressHandler.this.m63019a(baseError.getSubCode());
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onSuccess(Boolean bool) {
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            watchProgressHandler.m63019a(watchProgressHandler.f65685f);
        }
    };

    /* JADX INFO: renamed from: com.jieli.jl_rcsp.watch.WatchProgressHandler$2 */
    public class C113102 implements OnOperationCallback<ExternalFlashMsgResponse> {
        public C113102() {
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void m63023a(int i10) {
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            watchProgressHandler.m63019a(watchProgressHandler.f65685f);
            WatchProgressHandler.this.f65681b.getCallback().onWatchSystemException(WatchProgressHandler.this.f65680a.getTargetDevice(), i10);
        }

        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onFailed(BaseError baseError) {
            JL_Log.m62994w(WatchProgressHandler.f65679i, "handleWatchSysException", "onFailed = " + baseError);
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            watchProgressHandler.m63019a(watchProgressHandler.f65685f);
        }

        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onSuccess(ExternalFlashMsgResponse externalFlashMsgResponse) {
            final int sysStatus = externalFlashMsgResponse.getSysStatus();
            JL_Log.m62994w(WatchProgressHandler.f65679i, "handleWatchSysException", "SysStatus = " + sysStatus);
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            if (sysStatus == 0) {
                watchProgressHandler.m63021b();
                return;
            }
            if (watchProgressHandler.f65681b instanceof FatFsWatch) {
                ((FatFsWatch) WatchProgressHandler.this.f65681b).destroyFatFileSystem();
            }
            WatchProgressHandler.this.f65684e.postDelayed(new Runnable() { // from class: com.jieli.jl_rcsp.watch.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65693a.m63023a(sysStatus);
                }
            }, 1000L);
        }
    }

    public WatchProgressHandler(IWatchManager iWatchManager, int i10, OnFatFileProgressListener onFatFileProgressListener) {
        this.f65681b = iWatchManager;
        this.f65680a = (RcspOpImpl) iWatchManager.getRcspOp();
        this.f65682c = i10;
        this.f65683d = onFatFileProgressListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m63020a(int i10, boolean z10) {
        String str = f65679i;
        JL_Log.m62990i(str, "handleStopEventBySysException", "result = " + i10 + ", isSysException : " + z10);
        DeviceInfo deviceInfo = this.f65680a.getDeviceInfo();
        if (this.f65682c == 4 || !z10 || deviceInfo == null) {
            m63019a(i10);
            return;
        }
        JL_Log.m62984d(str, "handleStopEventBySysException", "Obtain the current phone Status : " + deviceInfo.getPhoneStatus());
        if (deviceInfo.getPhoneStatus() != 1) {
            m63022c();
        } else {
            JL_Log.m62984d(str, "handleStopEventBySysException", "add OnRcspEventListener, waiting for phone status.");
            this.f65680a.registerOnRcspEventListener(new OnRcspEventListener() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.1
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener
                public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i11) {
                    JL_Log.m62990i(WatchProgressHandler.f65679i, "handleStopEventBySysException", "onPhoneCallStatusChange : " + i11);
                    if (i11 == 0) {
                        WatchProgressHandler.this.f65680a.unregisterOnRcspEventListener(this);
                        WatchProgressHandler.this.m63022c();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m63021b() {
        int i10 = this.f65682c;
        if (i10 == 1) {
            RcspOpImpl rcspOpImpl = this.f65680a;
            rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashInsertNewFileEndCmd(), this.f65686g);
        } else if (i10 != 2) {
            this.f65681b.jumpToUpdateResource(true, this.f65687h);
        } else {
            RcspOpImpl rcspOpImpl2 = this.f65680a;
            rcspOpImpl2.sendRcspCommand(rcspOpImpl2.getTargetDevice(), CommandBuilder.buildExternalFlashDeleteFileEndCmd(), this.f65686g);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m63022c() {
        JL_Log.m62984d(f65679i, "handleWatchSysException", "query system status by device.");
        WatchBase.queryExtFlashMsgForDevice(this.f65680a, new C113102());
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onProgress(float f10) {
        OnFatFileProgressListener onFatFileProgressListener = this.f65683d;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onProgress(f10);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onStart(String str) {
        OnFatFileProgressListener onFatFileProgressListener = this.f65683d;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStart(str);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onStop(int i10) {
        this.f65685f = i10;
        if (i10 != 0 && this.f65681b.isSysException()) {
            m63020a(i10, this.f65681b.isSysException());
        } else if (this.f65681b instanceof RcspWatch) {
            m63019a(this.f65685f);
        } else {
            m63021b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m63019a(int i10) {
        int iFatfsToWatchErr = WatchError.fatfsToWatchErr(i10);
        JL_Log.m62994w(f65679i, "callbackOpStop", RcspUtil.formatString("result : %d(0x%X), code = %d(0x%X)", Integer.valueOf(i10), Integer.valueOf(i10), Integer.valueOf(iFatfsToWatchErr), Integer.valueOf(iFatfsToWatchErr)));
        OnFatFileProgressListener onFatFileProgressListener = this.f65683d;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(iFatfsToWatchErr);
        }
    }
}

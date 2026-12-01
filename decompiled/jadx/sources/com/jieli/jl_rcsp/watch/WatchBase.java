package com.jieli.jl_rcsp.watch;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.NotificationMsg;
import com.jieli.jl_rcsp.model.WatchConfigure;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.GetDevConfigureCmd;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.command.external_flash.GetExternalFlashMsgCmd;
import com.jieli.jl_rcsp.model.command.sys.GetSysInfoCmd;
import com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.IrkMessage;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.model.response.SysInfoResponse;
import com.jieli.jl_rcsp.model.response.flash.FlashFileResponse;
import com.jieli.jl_rcsp.model.response.flash.GetDialExternalInfoResponse;
import com.jieli.jl_rcsp.model.response.flash.GetResourceSpaceResponse;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.tool.SyncMessageTask;
import com.jieli.jl_rcsp.tool.WatchCallbackManager;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.qix.library.sdk.BTConstants;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class WatchBase implements IWatchManager {

    /* JADX INFO: renamed from: d */
    public static final int f65655d = 0;

    /* JADX INFO: renamed from: e */
    public static final byte[] f65656e = {BTConstants.NOTIFY_TYPE_OTHER, 0, BTConstants.NOTIFY_TYPE_OTHER, 0, 127, 0, 2, 0, 3, 2, 1, 3, 2, 2, 0, 2, -2, BTConstants.NOTIFY_TYPE_OTHER, 2, -1, -1};

    /* JADX INFO: renamed from: a */
    public volatile int f65657a;

    /* JADX INFO: renamed from: b */
    public SyncMessageTask f65658b;

    /* JADX INFO: renamed from: c */
    public final OnRcspCallback f65659c;
    protected final RcspOpImpl mRcspOp;
    protected final WatchCallbackManager mWatchCallbackManager;
    protected String TAG = getClass().getSimpleName();
    protected final DeviceStatusManager mStatusManager = DeviceStatusManager.getInstance();
    protected boolean isSysException = false;

    public static abstract class ExternalFlashIOCtrlHandleResult<T> implements IHandleResult<T, ExternalFlashIOCtrlCmd> {
        public ExternalFlashIOCtrlHandleResult() {
        }

        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
            if (externalFlashIOCtrlCmd == null) {
                return 1;
            }
            if (externalFlashIOCtrlCmd.getStatus() != 0) {
                return externalFlashIOCtrlCmd.getStatus();
            }
            if (externalFlashIOCtrlCmd.getResponse() == null) {
                return 1;
            }
            return externalFlashIOCtrlCmd.getResponse().getResult();
        }
    }

    public static class HandleRcspCallback<T, C extends CommandBase> implements RcspCommandCallback<C> {
        protected final OnWatchOpCallback<T> callback;
        protected final String funcName;
        protected final IHandleResult<T, C> handler;

        public HandleRcspCallback(String str, OnWatchOpCallback<T> onWatchOpCallback, IHandleResult<T, C> iHandleResult) {
            this.funcName = str;
            this.handler = iHandleResult;
            this.callback = onWatchOpCallback;
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onCommandResponse(BluetoothDevice bluetoothDevice, C c10) {
            if (c10 == null) {
                return;
            }
            int status = c10.getStatus();
            IHandleResult<T, C> iHandleResult = this.handler;
            int iHasResult = iHandleResult == null ? 0 : iHandleResult.hasResult(bluetoothDevice, c10);
            if (status == 0 && iHasResult == 0) {
                IHandleResult<T, C> iHandleResult2 = this.handler;
                T tHandleResult = iHandleResult2 == null ? null : iHandleResult2.handleResult(bluetoothDevice, c10);
                OnWatchOpCallback<T> onWatchOpCallback = this.callback;
                if (onWatchOpCallback != null) {
                    onWatchOpCallback.onSuccess(tHandleResult);
                    return;
                }
                return;
            }
            if (status == 0) {
                onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12293, iHasResult, RcspUtil.formatInt(iHasResult)));
            } else if (status == 2) {
                onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(c10.getId()).setSn(c10.getOpCodeSn()));
            } else {
                onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(c10.getId(), c10.getOpCodeSn(), 12292, status, StateCode.printResponseStatus(status)));
            }
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            JL_Log.m62987e("HandleRcspCallback", this.funcName, RcspUtil.formatString("onErrCode ---> device(%s) : %s", bluetoothDevice, baseError));
            OnWatchOpCallback<T> onWatchOpCallback = this.callback;
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(baseError);
            }
        }
    }

    public WatchBase(RcspOpImpl rcspOpImpl, WatchCallbackManager watchCallbackManager) {
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.watch.WatchBase.14
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
                if (i10 != 1) {
                    WatchBase.this.setUpdateResourceFlag(0);
                    WatchBase watchBase = WatchBase.this;
                    watchBase.isSysException = false;
                    watchBase.m63007a();
                }
            }
        };
        this.f65659c = onRcspCallback;
        this.mRcspOp = rcspOpImpl;
        this.mWatchCallbackManager = watchCallbackManager;
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public static void queryExtFlashMsgForDevice(RcspOpImpl rcspOpImpl, OnOperationCallback<ExternalFlashMsgResponse> onOperationCallback) {
        if (rcspOpImpl == null) {
            return;
        }
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildGetExternalFlashMsgCmd(), new CustomRcspActionCallback("queryExtFlashMsgForDevice", onOperationCallback, new IHandleResult<ExternalFlashMsgResponse, GetExternalFlashMsgCmd>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public ExternalFlashMsgResponse handleResult(BluetoothDevice bluetoothDevice, GetExternalFlashMsgCmd getExternalFlashMsgCmd) {
                if (getExternalFlashMsgCmd == null || getExternalFlashMsgCmd.getStatus() != 0) {
                    return null;
                }
                return (ExternalFlashMsgResponse) getExternalFlashMsgCmd.getResponse();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, GetExternalFlashMsgCmd getExternalFlashMsgCmd) {
                return 0;
            }
        }));
    }

    /* JADX INFO: renamed from: a */
    public final void m63007a() {
        SyncMessageTask syncMessageTask = this.f65658b;
        if (syncMessageTask != null) {
            syncMessageTask.exit();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m63008b() {
        if (this.f65658b == null) {
            SyncMessageTask syncMessageTask = new SyncMessageTask(this.mRcspOp, new ThreadStateListener() { // from class: com.jieli.jl_rcsp.watch.WatchBase.13
                @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                public void onFinish(long j10) {
                    if (WatchBase.this.f65658b == null || WatchBase.this.f65658b.getId() != j10) {
                        return;
                    }
                    WatchBase.this.f65658b = null;
                }

                @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                public void onStart(long j10) {
                }
            });
            this.f65658b = syncMessageTask;
            syncMessageTask.start();
        }
    }

    public <T> void callbackError(OnWatchOpCallback<T> onWatchOpCallback, int i10, String str) {
        if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(i10, str));
        }
    }

    public void createFileStart(String str, int i10, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashInsertNewFileStartCmd(str, i10), new HandleRcspCallback("createFileStart", onWatchOpCallback, new ExternalFlashIOCtrlBooleanResult()));
    }

    public void deleteFileStart(String str, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashDeleteFileStartCmd(str), new HandleRcspCallback("deleteFileStart", onWatchOpCallback, new ExternalFlashIOCtrlBooleanResult()));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void destroy() {
        this.mRcspOp.unregisterOnRcspCallback(this.f65659c);
        m63007a();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void enableCustomWatchBg(final String str, OnWatchOpCallback<FatFile> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashEnableCustomWatchCmd(str), new HandleRcspCallback("enableCustomWatchBg", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<FatFile>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public FatFile handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                return WatchBase.this.getWatchFileByPath(str);
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public OnWatchCallback getCallback() {
        return this.mWatchCallbackManager;
    }

    public BluetoothDevice getConnectedDevice() {
        return this.mRcspOp.getTargetDevice();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getCurrentWatchInfo(OnWatchOpCallback<FatFile> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashGetCurrentWatchMsgCmd(), new HandleRcspCallback("getCurrentWatchInfo", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<FatFile>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.1
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public FatFile handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                ExternalFlashIOCtrlResponse response = externalFlashIOCtrlCmd.getResponse();
                if (response instanceof FlashFileResponse) {
                    return WatchBase.this.getWatchFileByPath(((FlashFileResponse) response).getFilePath());
                }
                return null;
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getCustomWatchBgInfo(String str, OnWatchOpCallback<String> onWatchOpCallback) {
        if (str != null) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashGetCustomBgInfoCmd(str), new HandleRcspCallback("getCustomWatchBgInfo", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<String>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.5
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public String handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    ExternalFlashIOCtrlResponse response = externalFlashIOCtrlCmd.getResponse();
                    if (response instanceof FlashFileResponse) {
                        return ((FlashFileResponse) response).getFilePath();
                    }
                    return null;
                }
            }));
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(4097, "fat file path is null."));
        }
    }

    public ExternalFlashMsgResponse getExternalFlashMsg(BluetoothDevice bluetoothDevice) {
        return this.mStatusManager.getExtFlashMsg(bluetoothDevice);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public int getOTAResourceFlag() {
        return this.f65657a;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getResourceSpace(OnWatchOpCallback<Long> onWatchOpCallback) {
        RcspOpImpl rcspOpImpl = this.mRcspOp;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashGetResourceSpaceCmd(), new HandleRcspCallback("getResourceSpace", onWatchOpCallback, new IHandleResult<Long, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.10
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Long handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd.getResponse() instanceof GetResourceSpaceResponse) {
                    return Long.valueOf(((GetResourceSpaceResponse) externalFlashIOCtrlCmd.getResponse()).getRealResourceSpace());
                }
                return 0L;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd == null) {
                    return 1;
                }
                if (externalFlashIOCtrlCmd.getStatus() != 0) {
                    return externalFlashIOCtrlCmd.getStatus();
                }
                if (externalFlashIOCtrlCmd.getResponse() == null) {
                    return 1;
                }
                return externalFlashIOCtrlCmd.getResponse().getResult();
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public WatchConfigure getWatchConfigure(BluetoothDevice bluetoothDevice) {
        WatchConfigure watchConfigure;
        DeviceConfiguration deviceConfigure = this.mStatusManager.getDeviceConfigure(bluetoothDevice);
        if (deviceConfigure == null || deviceConfigure.getType() != 0) {
            watchConfigure = null;
        } else if (deviceConfigure instanceof WatchConfigure) {
            watchConfigure = (WatchConfigure) deviceConfigure;
        } else {
            try {
                watchConfigure = new WatchConfigure(deviceConfigure.getVersion(), deviceConfigure.getData());
            } catch (RuntimeException e10) {
                e10.printStackTrace();
                watchConfigure = null;
            }
        }
        return watchConfigure == null ? new WatchConfigure(0, f65656e) : watchConfigure;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchMessage(String str, OnWatchOpCallback<String> onWatchOpCallback) {
        if (str != null) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashGetWatchVersionCmd(str), new HandleRcspCallback("getWatchMessage", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<String>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.6
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public String handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    ExternalFlashIOCtrlResponse response = externalFlashIOCtrlCmd.getResponse();
                    if (response instanceof GetDialExternalInfoResponse) {
                        return ((GetDialExternalInfoResponse) response).getMessage();
                    }
                    return null;
                }
            }));
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(4097, "fat file path is null."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public boolean isOTAResource() {
        return this.f65657a != 0;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public boolean isSysException() {
        return this.isSysException;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void jumpToUpdateResource(boolean z10, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        RcspOpImpl rcspOpImpl = this.mRcspOp;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashUpdateResourceCmd(z10), new HandleRcspCallback("jumpToUpdateResource", onWatchOpCallback, new ExternalFlashIOCtrlBooleanResult()));
    }

    public <T> void onCallbackError(OnWatchOpCallback<T> onWatchOpCallback, int i10) {
        if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(i10, WatchError.getErrorDesc(i10)));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void pushMessageInfo(NotificationMsg notificationMsg, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (!this.mRcspOp.isRcspInit()) {
            callbackError(onWatchOpCallback, 8192);
            return;
        }
        m63008b();
        this.f65658b.putNotification(new SyncMessageTask.SyncTask(0, notificationMsg, onWatchOpCallback));
    }

    public void queryExtFlashMsg(OnOperationCallback<ExternalFlashMsgResponse> onOperationCallback) {
        queryExtFlashMsgForDevice(this.mRcspOp, onOperationCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void registerOnWatchCallback(OnWatchCallback onWatchCallback) {
        this.mWatchCallbackManager.registerWatchCallback(onWatchCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void removeMessageInfo(NotificationMsg notificationMsg, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (!this.mRcspOp.isRcspInit()) {
            callbackError(onWatchOpCallback, 8192);
            return;
        }
        m63008b();
        this.f65658b.putNotification(new SyncMessageTask.SyncTask(1, notificationMsg, onWatchOpCallback));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void requestDeviceConfigure(final OnWatchOpCallback<WatchConfigure> onWatchOpCallback) {
        final BluetoothDevice connectedDevice = getConnectedDevice();
        if (this.mStatusManager.getDeviceConfigure(connectedDevice) == null) {
            this.mRcspOp.sendRcspCommand(connectedDevice, CommandBuilder.buildGetDevConfigureCmd(), new CustomRcspActionCallback("requestDeviceConfigure", new OnOperationCallback<GetDevConfigureCmd.Response>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.8
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62994w(WatchBase.this.TAG, "requestDeviceConfigure", "onFailed. " + baseError);
                    OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                    if (onWatchOpCallback2 != null) {
                        onWatchOpCallback2.onFailed(baseError);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(GetDevConfigureCmd.Response response) {
                    JL_Log.m62990i(WatchBase.this.TAG, "requestDeviceConfigure", "onSuccess. " + response);
                    WatchBase.this.mStatusManager.updateDeviceConfigure(connectedDevice, response.getDeviceConfiguration());
                    OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                    if (onWatchOpCallback2 != null) {
                        onWatchOpCallback2.onSuccess(WatchBase.this.getWatchConfigure(connectedDevice));
                    }
                }
            }, new IHandleResult<GetDevConfigureCmd.Response, GetDevConfigureCmd>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.9
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public GetDevConfigureCmd.Response handleResult(BluetoothDevice bluetoothDevice, GetDevConfigureCmd getDevConfigureCmd) {
                    if (getDevConfigureCmd == null || getDevConfigureCmd.getStatus() != 0) {
                        return null;
                    }
                    return (GetDevConfigureCmd.Response) getDevConfigureCmd.getResponse();
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, GetDevConfigureCmd getDevConfigureCmd) {
                    return 0;
                }
            }));
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(getWatchConfigure(connectedDevice));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void requestDevicePower(OnWatchOpCallback<Boolean> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildGetPublicSysInfoCmd(1), new HandleRcspCallback("requestDevicePower", onWatchOpCallback, new RcspBooleanResult()));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void sendWriteProtectFlag(final boolean z10, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashWriteProtectCmd(z10), new HandleRcspCallback("sendWriteProtectFlag", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<Boolean>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                JL_Log.m62990i(WatchBase.this.TAG, "sendWriteProtectFlag", "send OK, writeFlag = " + z10);
                WatchBase.this.setSysException(z10 ^ true);
                WatchBase.this.mWatchCallbackManager.onExternalFlashWriteFlag(bluetoothDevice, z10);
                return Boolean.TRUE;
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void setCurrentWatchInfo(final String str, OnWatchOpCallback<FatFile> onWatchOpCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashSetWatchCmd(str), new HandleRcspCallback("setCurrentWatchInfo", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<FatFile>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public FatFile handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                FatFile watchFileByPath = WatchBase.this.getWatchFileByPath(str);
                if (watchFileByPath != null) {
                    WatchBase.this.mWatchCallbackManager.onCurrentWatchInfo(bluetoothDevice, watchFileByPath.getPath());
                }
                return watchFileByPath;
            }
        }));
    }

    public void setSysException(boolean z10) {
        this.isSysException = z10;
    }

    public void setUpdateResourceFlag(int i10) {
        this.f65657a = i10;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void syncIrkMessage(OnWatchOpCallback<IrkMessage> onWatchOpCallback) {
        JL_Log.m62984d(this.TAG, "syncIrkMessage", "");
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildGetBtSysInfoCmd(1024), new HandleRcspCallback("syncIrkMessage", onWatchOpCallback, new IHandleResult<IrkMessage, GetSysInfoCmd>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.11
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public IrkMessage handleResult(BluetoothDevice bluetoothDevice, GetSysInfoCmd getSysInfoCmd) {
                SysInfoResponse sysInfoResponse;
                List<AttrBean> attrs;
                if (getSysInfoCmd != null && getSysInfoCmd.getStatus() == 0 && (sysInfoResponse = (SysInfoResponse) getSysInfoCmd.getResponse()) != null && sysInfoResponse.getFunction() == 0 && (attrs = sysInfoResponse.getAttrs()) != null && !attrs.isEmpty()) {
                    for (AttrBean attrBean : attrs) {
                        if (attrBean.getType() == 10) {
                            IrkMessage irkMessage = new IrkMessage();
                            if (irkMessage.parse(attrBean.getAttrData()) <= 0) {
                                break;
                            }
                            DeviceInfo deviceInfo = WatchBase.this.mRcspOp.getDeviceInfo(bluetoothDevice);
                            if (deviceInfo != null) {
                                deviceInfo.setIrkMessage(irkMessage);
                            }
                            return irkMessage;
                        }
                    }
                }
                return null;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, GetSysInfoCmd getSysInfoCmd) {
                return 0;
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void syncWeatherInfo(PushInfoDataToDeviceCmd.Weather weather, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (weather != null) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new PushInfoDataToDeviceCmd(new PushInfoDataToDeviceCmd.Param(weather)), new HandleRcspCallback("syncWeatherInfo", onWatchOpCallback, new RcspBooleanResult()));
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(4097, "Weather is null."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void unregisterOnWatchCallback(OnWatchCallback onWatchCallback) {
        this.mWatchCallbackManager.unregisterWatchCallback(onWatchCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void writeResourceOTAFlag(final int i10, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        JL_Log.m62984d(this.TAG, "writeResourceOTAFlag", "flag : " + i10);
        RcspOpImpl rcspOpImpl = this.mRcspOp;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashOTAResourceCmd(i10), new HandleRcspCallback("writeResourceOTAFlag", onWatchOpCallback, new ExternalFlashIOCtrlHandleResult<Boolean>() { // from class: com.jieli.jl_rcsp.watch.WatchBase.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                WatchBase.this.setUpdateResourceFlag(i10);
                return Boolean.TRUE;
            }
        }));
    }

    public static class RcspBooleanResult implements IHandleResult<Boolean, CommandBase> {
        public RcspBooleanResult() {
        }

        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            return 0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public Boolean handleResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            return Boolean.TRUE;
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public RcspOpImpl getRcspOp() {
        return this.mRcspOp;
    }

    public static class ExternalFlashIOCtrlBooleanResult extends ExternalFlashIOCtrlHandleResult<Boolean> {
        public ExternalFlashIOCtrlBooleanResult() {
            super();
        }

        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
            return Boolean.TRUE;
        }
    }

    public <T> void callbackError(OnWatchOpCallback<T> onWatchOpCallback, int i10) {
        callbackError(onWatchOpCallback, i10, FatUtil.getFatFsErrorCodeMsg(i10));
    }
}

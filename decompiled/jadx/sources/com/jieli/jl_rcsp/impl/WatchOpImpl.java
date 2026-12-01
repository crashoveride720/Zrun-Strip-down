package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;
import com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.IWatchOp;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.NotificationMsg;
import com.jieli.jl_rcsp.model.WatchConfigure;
import com.jieli.jl_rcsp.model.WatchFileContent;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.command.external_flash.GetExternalFlashMsgCmd;
import com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd;
import com.jieli.jl_rcsp.model.data.DataParams;
import com.jieli.jl_rcsp.model.data.SendParams;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.IrkMessage;
import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.NotifyDialParam;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.tool.WatchCallbackManager;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.DataUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.watch.WatchBase;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class WatchOpImpl extends RcspOpImpl implements IWatchOp {
    public static final int FUNC_FILE_BROWSE = 2;
    public static final int FUNC_RCSP = 0;
    public static final int FUNC_WATCH = 1;
    public static int[] WATCH_STORAGE_INDEX_LIST = {3, 6};

    /* JADX INFO: renamed from: g */
    public static final String f65022g = "WatchOpImpl";

    /* JADX INFO: renamed from: a */
    public final WatchCallbackManager f65023a;

    /* JADX INFO: renamed from: b */
    public final int f65024b;

    /* JADX INFO: renamed from: c */
    public IWatchManager f65025c;

    /* JADX INFO: renamed from: d */
    public final DataTransferOpImpl f65026d;

    /* JADX INFO: renamed from: e */
    public final OnRcspCallback f65027e;

    /* JADX INFO: renamed from: f */
    public final OnRcspEventListener f65028f;

    public final class RcspProgressListener implements OnFatFileProgressListener {

        /* JADX INFO: renamed from: a */
        public final OnFatFileProgressListener f65034a;

        public RcspProgressListener(OnFatFileProgressListener onFatFileProgressListener) {
            this.f65034a = onFatFileProgressListener;
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onProgress(float f10) {
            OnFatFileProgressListener onFatFileProgressListener = this.f65034a;
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onProgress(f10);
            }
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStart(String str) {
            OnFatFileProgressListener onFatFileProgressListener = this.f65034a;
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStart(str);
            }
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStop(int i10) {
            if (!(WatchOpImpl.this.f65025c instanceof RcspWatch)) {
                OnFatFileProgressListener onFatFileProgressListener = this.f65034a;
                if (onFatFileProgressListener != null) {
                    onFatFileProgressListener.onStop(i10);
                    return;
                }
                return;
            }
            if (i10 == 0) {
                ((RcspWatch) WatchOpImpl.this.f65025c).reLoadFolder(new OnWatchOpCallback<ArrayList<FatFile>>() { // from class: com.jieli.jl_rcsp.impl.WatchOpImpl.RcspProgressListener.1
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        if (RcspProgressListener.this.f65034a != null) {
                            RcspProgressListener.this.f65034a.onStop(baseError.getSubCode());
                        }
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(ArrayList<FatFile> arrayList) {
                        if (RcspProgressListener.this.f65034a != null) {
                            RcspProgressListener.this.f65034a.onStop(0);
                        }
                    }
                });
                JL_Log.m62994w(WatchOpImpl.f65022g, "RcspHandProgressListener", "reLoadFolder >>>> ");
            } else {
                OnFatFileProgressListener onFatFileProgressListener2 = this.f65034a;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onStop(i10);
                }
            }
        }
    }

    public WatchOpImpl(int i10) {
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.WatchOpImpl.3
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i11) {
                BluetoothDevice targetDevice = WatchOpImpl.this.getTargetDevice();
                JL_Log.m62994w(WatchOpImpl.f65022g, "onConnectStateChange", "device = " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", connectedDevice = " + RcspUtil.printBtDeviceInfo(targetDevice) + ", status = " + i11);
                if (RcspUtil.deviceEquals(bluetoothDevice, targetDevice) && (i11 == 2 || i11 == 0)) {
                    WatchOpImpl.this.m62543b();
                }
                WatchOpImpl.this.f65023a.onConnectStateChange(bluetoothDevice, i11);
                super.onConnectStateChange(bluetoothDevice, i11);
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
                WatchOpImpl.this.f65023a.onMandatoryUpgrade(bluetoothDevice);
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                WatchOpImpl.this.f65023a.onRcspCommand(bluetoothDevice, commandBase);
                if (commandBase.getId() == 26 && (commandBase instanceof ExternalFlashIOCtrlCmd)) {
                    ExternalFlashIOCtrlParam param = ((ExternalFlashIOCtrlCmd) commandBase).getParam();
                    if (param instanceof NotifyDialParam) {
                        WatchOpImpl.this.f65023a.onCurrentWatchInfo(bluetoothDevice, ((NotifyDialParam) param).getFilePath());
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                WatchOpImpl.this.f65023a.onRcspDataCmd(bluetoothDevice, commandBase);
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                WatchOpImpl.this.f65023a.onRcspError(bluetoothDevice, baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
                JL_Log.m62990i(WatchOpImpl.f65022g, "onRcspInit", "device = " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", isInit = " + z10);
                WatchOpImpl.this.f65023a.onRcspInit(bluetoothDevice, z10);
                if (z10) {
                    WatchOpImpl.this.m62543b();
                    WatchOpImpl.this.m62536a(bluetoothDevice);
                }
            }
        };
        this.f65027e = onRcspCallback;
        this.f65028f = new OnRcspEventListener() { // from class: com.jieli.jl_rcsp.impl.WatchOpImpl.4
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener
            public void onBatteryChange(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
                WatchOpImpl.this.f65023a.onDevicePower(bluetoothDevice, batteryInfo);
            }
        };
        this.f65023a = new WatchCallbackManager();
        this.f65024b = i10;
        JL_Log.m62990i(f65022g, "init", RcspUtil.formatString("Lib name = %s(%d), func =  %d. clazz : %s", WatchConstant.getLibVersionName(), Integer.valueOf(WatchConstant.getLibVersionCode()), Integer.valueOf(i10), this));
        if (i10 == 1) {
            registerOnRcspCallback(onRcspCallback);
            if (!FileBrowseManager.getInstance().isInit()) {
                FileBrowseManager.getInstance().init(this);
            }
        } else if (i10 == 2 && !FileBrowseManager.getInstance().isInit()) {
            FileBrowseManager.getInstance().init(this);
        }
        DataTransferOpImpl dataTransferOpImplInstance = DataTransferOpImpl.instance(this);
        this.f65026d = dataTransferOpImplInstance;
        dataTransferOpImplInstance.addListener(new OnDataTransferListener() { // from class: com.jieli.jl_rcsp.impl.WatchOpImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                WatchOpImpl.this.f65023a.onBigDataError(bluetoothDevice, baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
            public void onReceiveData(BluetoothDevice bluetoothDevice, int i11, byte[] bArr) {
                WatchOpImpl.this.f65023a.onReceiveBigData(bluetoothDevice, i11, bArr);
                if (i11 == 2) {
                    WatchOpImpl watchOpImpl = WatchOpImpl.this;
                    RTCOpImpl.parseRTCBigData(watchOpImpl, watchOpImpl.mRcspEventListenerManager, bArr);
                } else if (i11 == 5) {
                    WatchOpImpl.this.m62539a(bArr);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m62536a(final BluetoothDevice bluetoothDevice) {
        if (this.f65024b != 1) {
            return;
        }
        DeviceInfo deviceInfo = this.mStatusManager.getDeviceInfo(bluetoothDevice);
        String str = f65022g;
        JL_Log.m62984d(str, "handleRcspInit", "device : " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", " + deviceInfo);
        if (deviceInfo == null) {
            return;
        }
        if (!deviceInfo.isSupportExternalFlashTransfer()) {
            JL_Log.m62994w(str, "handleRcspInit", "Device does not support initializing the watch system.");
            return;
        }
        if (deviceInfo.isMandatoryUpgrade()) {
            JL_Log.m62994w(str, "handleRcspInit", "Device must be forcibly upgraded.");
            return;
        }
        ExternalFlashMsgResponse extFlashMsg = this.mStatusManager.getExtFlashMsg(bluetoothDevice);
        JL_Log.m62984d(str, "handleRcspInit", "" + extFlashMsg);
        if (extFlashMsg == null) {
            m62533a(new OnOperationCallback<ExternalFlashMsgResponse>() { // from class: com.jieli.jl_rcsp.impl.WatchOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62994w(WatchOpImpl.f65022g, "handleRcspInit", "queryExtFlashMsg#onFailed ---> " + baseError);
                    WatchOpImpl.this.f65023a.onWatchSystemInit(baseError.getSubCode());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(ExternalFlashMsgResponse externalFlashMsgResponse) {
                    if (WatchOpImpl.this.mStatusManager.getExtFlashMsg(bluetoothDevice) == null) {
                        WatchOpImpl.this.mStatusManager.updateExtFlashMsg(bluetoothDevice, externalFlashMsgResponse);
                    }
                    WatchOpImpl.this.m62536a(bluetoothDevice);
                }
            });
            return;
        }
        if (extFlashMsg.getSystem() == 0) {
            this.f65025c = new FatFsWatch(this, this.f65023a);
        } else {
            this.f65025c = new RcspWatch(this, this.f65023a);
        }
        registerOnRcspEventListener(this.f65028f);
        this.f65025c.init();
        JL_Log.m62994w(str, "handleRcspInit", "init WatchManager....SysStatus = " + extFlashMsg.getSysStatus());
    }

    /* JADX INFO: renamed from: b */
    public final void m62544b(byte[] bArr) {
        List<LtvBean> lTVData2 = DataUtil.parseLTVData2(bArr);
        HashMap map = new HashMap();
        for (LtvBean ltvBean : lTVData2) {
            byte[] data = ltvBean.getData();
            int type = ltvBean.getType();
            if (type == 0 || type == 1 || type == 2 || type == 3) {
                if (data[0] == 0) {
                    int length = data.length - 1;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(data, 1, bArr2, 0, length);
                    map.put(Integer.valueOf(ltvBean.getType()), RcspUtil.parseLTVData(bArr2));
                }
            }
        }
        RcspEventListenerManager rcspEventListenerManager = this.mRcspEventListenerManager;
        if (rcspEventListenerManager != null) {
            rcspEventListenerManager.onPlatformInterfaceInfoChange(getConnectedDevice(), map);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m62545c() {
        DeviceInfo deviceInfo = getDeviceInfo();
        return deviceInfo != null && deviceInfo.getPhoneStatus() == 1;
    }

    public void cancelDataTransfer(OnOperationCallback<Boolean> onOperationCallback) {
        this.f65026d.cancelDataTransfer(onOperationCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public boolean cancelTransfer() {
        IWatchManager iWatchManager = this.f65025c;
        if (iWatchManager == null) {
            return false;
        }
        return iWatchManager.cancelTransfer();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void createWatchFile(String str, boolean z10, OnFatFileProgressListener onFatFileProgressListener) {
        if (!m62540a(onFatFileProgressListener) || m62542a("createWatchFile", onFatFileProgressListener)) {
            return;
        }
        this.f65025c.createWatchFile(str, z10, new RcspProgressListener(onFatFileProgressListener));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void deleteWatchFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!m62540a(onFatFileProgressListener) || m62542a("deleteWatchFile", onFatFileProgressListener)) {
            return;
        }
        this.f65025c.deleteWatchFile(str, onFatFileProgressListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void enableCustomWatchBg(String str, OnWatchOpCallback<FatFile> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.enableCustomWatchBg(str, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public String getCurrentBrowsePath() {
        IWatchManager iWatchManager = this.f65025c;
        if (iWatchManager == null) {
            return null;
        }
        return iWatchManager.getCurrentBrowsePath();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getCurrentWatchInfo(OnWatchOpCallback<FatFile> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.getCurrentWatchInfo(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getCustomWatchBgInfo(String str, OnWatchOpCallback<String> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.getCustomWatchBgInfo(str, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public int getOTAResourceFlag() {
        IWatchManager iWatchManager = this.f65025c;
        if (iWatchManager == null) {
            return -1;
        }
        return iWatchManager.getOTAResourceFlag();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getResourceSpace(OnWatchOpCallback<Long> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.getResourceSpace(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public WatchConfigure getWatchConfigure(BluetoothDevice bluetoothDevice) {
        IWatchManager iWatchManager = this.f65025c;
        if (iWatchManager == null) {
            return null;
        }
        return iWatchManager.getWatchConfigure(bluetoothDevice);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchFileSize(String str, OnWatchOpCallback<WatchFileContent> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.getWatchFileSize(str, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchMessage(String str, OnWatchOpCallback<String> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.getWatchMessage(str, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchSysLeftSize(OnWatchOpCallback<Long> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.getWatchSysLeftSize(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.impl.RcspOpImpl
    public void handleRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.handleRcspResponse(bluetoothDevice, commandBase);
        m62537a(bluetoothDevice, commandBase);
    }

    public boolean isDataTransfer() {
        return this.f65026d.isDataTransfer();
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public boolean isDeviceConnected(BluetoothDevice bluetoothDevice) {
        return RcspUtil.deviceEquals(bluetoothDevice, getConnectedDevice());
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public boolean isOTAResource() {
        IWatchManager iWatchManager = this.f65025c;
        return iWatchManager != null && iWatchManager.isOTAResource();
    }

    public boolean isWatchSystemOk() {
        IWatchManager iWatchManager = this.f65025c;
        return iWatchManager != null && iWatchManager.isInit();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void jumpToUpdateResource(boolean z10, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.jumpToUpdateResource(z10, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void listWatchList(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.listWatchList(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void openWatchFile(String str, OnWatchOpCallback<byte[]> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            if (!m62545c()) {
                this.f65025c.openWatchFile(str, onWatchOpCallback);
                return;
            }
            JL_Log.m62994w(f65022g, "openWatchFile", "The device is busy.");
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(new BaseError(12545, WatchError.getErrorDesc(12545)));
            }
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void pushMessageInfo(NotificationMsg notificationMsg, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.pushMessageInfo(notificationMsg, onWatchOpCallback);
        }
    }

    public void readLargeData(DataParams dataParams, OnDataEventCallback onDataEventCallback) {
        this.f65026d.readLargeData(dataParams, onDataEventCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void registerOnWatchCallback(OnWatchCallback onWatchCallback) {
        DeviceInfo deviceInfo;
        this.f65023a.registerWatchCallback(onWatchCallback);
        BluetoothDevice targetDevice = getTargetDevice();
        if (targetDevice == null || (deviceInfo = this.mStatusManager.getDeviceInfo(targetDevice)) == null) {
            return;
        }
        ExternalFlashMsgResponse extFlashMsg = this.mStatusManager.getExtFlashMsg(targetDevice);
        if (deviceInfo.isMandatoryUpgrade()) {
            onWatchCallback.onRcspInit(targetDevice, true);
            onWatchCallback.onMandatoryUpgrade(targetDevice);
        } else if (extFlashMsg != null && extFlashMsg.getSysStatus() != 0) {
            onWatchCallback.onWatchSystemException(targetDevice, extFlashMsg.getSysStatus());
        } else if (deviceInfo.getExpandMode() == 1) {
            JL_Log.m62994w(f65022g, "registerOnWatchCallback", "onResourceUpdateUnfinished >>> ");
            onWatchCallback.onResourceUpdateUnfinished(targetDevice);
        }
    }

    @Override // com.jieli.jl_rcsp.impl.RcspOpImpl, com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void release() {
        JL_Log.m62990i(f65022g, "release", "clazz : " + this);
        FileBrowseManager.getInstance().release();
        unregisterOnRcspCallback(this.f65027e);
        super.release();
        m62543b();
        this.f65026d.destroy();
        this.f65023a.release();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void removeMessageInfo(NotificationMsg notificationMsg, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.removeMessageInfo(notificationMsg, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void replaceWatchFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!m62540a(onFatFileProgressListener) || m62542a("replaceWatchFile", onFatFileProgressListener)) {
            return;
        }
        this.f65025c.replaceWatchFile(str, new RcspProgressListener(onFatFileProgressListener));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void requestDeviceConfigure(OnWatchOpCallback<WatchConfigure> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.requestDeviceConfigure(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void requestDevicePower(OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.requestDevicePower(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void restoreWatchSystem(OnFatFileProgressListener onFatFileProgressListener) {
        if (m62540a(onFatFileProgressListener)) {
            this.f65025c.restoreWatchSystem(onFatFileProgressListener);
        }
    }

    public void sendLargeData(SendParams sendParams, OnDataEventCallback onDataEventCallback) {
        this.f65026d.sendLargeData(sendParams, onDataEventCallback);
    }

    public void sendRcspCommand(CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        sendRcspCommand(getConnectedDevice(), commandBase, rcspCommandCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void setCurrentWatchInfo(String str, OnWatchOpCallback<FatFile> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.setCurrentWatchInfo(str, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void syncIrkMessage(OnWatchOpCallback<IrkMessage> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.syncIrkMessage(onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void syncWeatherInfo(PushInfoDataToDeviceCmd.Weather weather, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.syncWeatherInfo(weather, onWatchOpCallback);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void unregisterOnWatchCallback(OnWatchCallback onWatchCallback) {
        this.f65023a.unregisterWatchCallback(onWatchCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void updateWatchResource(String str, OnUpdateResourceCallback onUpdateResourceCallback) {
        IWatchManager iWatchManager = this.f65025c;
        if (iWatchManager != null) {
            iWatchManager.updateWatchResource(str, onUpdateResourceCallback);
        } else if (onUpdateResourceCallback != null) {
            onUpdateResourceCallback.onError(WatchError.ERR_FAT_JNI_INIT, WatchError.getErrorDesc(WatchError.ERR_FAT_JNI_INIT));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void writeResourceOTAFlag(int i10, OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (m62541a(onWatchOpCallback)) {
            this.f65025c.writeResourceOTAFlag(i10, onWatchOpCallback);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62543b() {
        if (this.f65025c != null) {
            unregisterOnRcspEventListener(this.f65028f);
            this.f65025c.destroy();
            this.f65025c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62533a(OnOperationCallback<ExternalFlashMsgResponse> onOperationCallback) {
        WatchBase.queryExtFlashMsgForDevice(this, onOperationCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m62537a(final BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        final ExternalFlashMsgResponse externalFlashMsgResponse;
        if (bluetoothDevice == null || commandBase == null || commandBase.getStatus() != 0 || commandBase.getId() != 214 || (externalFlashMsgResponse = (ExternalFlashMsgResponse) ((GetExternalFlashMsgCmd) commandBase).getResponse()) == null) {
            return;
        }
        JL_Log.m62990i(f65022g, "handleWatchCmd", "getDevExtFlashMsg ok, response : " + externalFlashMsgResponse);
        this.mStatusManager.updateExtFlashMsg(bluetoothDevice, externalFlashMsgResponse);
        this.f65023a.onExternalFlashMsg(bluetoothDevice, externalFlashMsgResponse);
        if (externalFlashMsgResponse.getSysStatus() != 0) {
            if (this.f65025c == null) {
                this.mHandler.postDelayed(new Runnable() { // from class: com.jieli.jl_rcsp.impl.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f65074a.m62538a(bluetoothDevice, externalFlashMsgResponse);
                    }
                }, 100L);
            } else {
                this.f65023a.onWatchSystemException(bluetoothDevice, externalFlashMsgResponse.getSysStatus());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62538a(BluetoothDevice bluetoothDevice, ExternalFlashMsgResponse externalFlashMsgResponse) {
        this.f65023a.onWatchSystemException(bluetoothDevice, externalFlashMsgResponse.getSysStatus());
    }

    /* JADX INFO: renamed from: a */
    public final void m62539a(byte[] bArr) {
        JL_Log.m62984d(f65022g, "parsePlatformInterfaceBigData", "data : " + CHexConver.byte2HexStr(bArr));
        if ((bArr[0] & 15) != 0 || bArr.length < 5) {
            return;
        }
        int iBytesToInt = CHexConver.bytesToInt(bArr, 1, 4);
        if (bArr.length >= iBytesToInt + 5) {
            byte[] bArr2 = new byte[iBytesToInt];
            System.arraycopy(bArr, 5, bArr2, 0, iBytesToInt);
            m62544b(bArr2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62540a(OnFatFileProgressListener onFatFileProgressListener) {
        if (this.f65025c != null) {
            return true;
        }
        JL_Log.m62987e(f65022g, "checkWatchManagerIsInit", "Watch system has not been initialized.");
        if (onFatFileProgressListener == null) {
            return false;
        }
        onFatFileProgressListener.onStop(WatchError.ERR_FAT_JNI_INIT);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62542a(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!m62545c()) {
            return false;
        }
        JL_Log.m62994w(f65022g, str, WatchError.getErrorDesc(12545));
        if (onFatFileProgressListener == null) {
            return true;
        }
        onFatFileProgressListener.onStop(12545);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final <T> boolean m62541a(OnWatchOpCallback<T> onWatchOpCallback) {
        if (this.f65025c != null) {
            return true;
        }
        if (onWatchOpCallback == null) {
            return false;
        }
        onWatchOpCallback.onFailed(new BaseError(WatchError.ERR_FAT_JNI_INIT, WatchError.getErrorDesc(WatchError.ERR_FAT_JNI_INIT)));
        return false;
    }
}

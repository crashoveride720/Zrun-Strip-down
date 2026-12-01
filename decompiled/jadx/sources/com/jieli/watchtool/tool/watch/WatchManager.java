package com.jieli.watchtool.tool.watch;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_rcsp.impl.WatchOpImpl;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.watchtool.data.bean.WatchInfo;
import com.jieli.watchtool.tool.bluetooth.BluetoothEventListener;
import com.jieli.watchtool.tool.bluetooth.BluetoothHelper;
import com.jieli.watchtool.util.AppUtil;
import com.jieli.watchtool.util.WatchTestConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class WatchManager extends WatchOpImpl {
    private static final String TAG = "WatchManager";
    private static volatile WatchManager instance;
    private ArrayList<FatFile> devFatFileList;
    private final BluetoothHelper mBluetoothHelper;
    private final BluetoothEventListener mEventListener;
    private GetWatchMsgTask mGetWatchMsgTask;
    private final OnWatchCallback mOnWatchCallback;
    private BluetoothDevice mTargetDevice;
    private final ArrayList<WatchInfo> watchInfoList;

    /* JADX INFO: renamed from: com.jieli.watchtool.tool.watch.WatchManager$4 */
    public class C113894 implements OnFatFileProgressListener {
        final /* synthetic */ WatchInfo val$info;
        final /* synthetic */ OnFatFileProgressListener val$listener;

        public C113894(OnFatFileProgressListener onFatFileProgressListener, WatchInfo watchInfo) {
            this.val$listener = onFatFileProgressListener;
            this.val$info = watchInfo;
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onProgress(float f10) {
            float f11 = (f10 * 100.0f) / 200.0f;
            JL_Log.m62983d(WatchManager.TAG, "-deleteWatch- onProgress = " + f11);
            OnFatFileProgressListener onFatFileProgressListener = this.val$listener;
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onProgress(f11);
            }
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStart(String str) {
            JL_Log.m62989i(WatchManager.TAG, "-deleteWatch- onStart = " + str);
            OnFatFileProgressListener onFatFileProgressListener = this.val$listener;
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStart(this.val$info.getFatFile().getPath());
            }
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStop(int i10) {
            JL_Log.m62989i(WatchManager.TAG, "-deleteWatch- onStop = " + i10);
            if (i10 != 0) {
                OnFatFileProgressListener onFatFileProgressListener = this.val$listener;
                if (onFatFileProgressListener != null) {
                    onFatFileProgressListener.onStop(i10);
                    return;
                }
                return;
            }
            JL_Log.m62983d(WatchManager.TAG, "-deleteWatch- deleteWatchFile = " + this.val$info.getFatFile().getPath());
            WatchManager.this.deleteWatchFile(this.val$info.getFatFile().getPath(), new OnFatFileProgressListener() { // from class: com.jieli.watchtool.tool.watch.WatchManager.4.1
                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                public void onProgress(float f10) {
                    float f11 = ((f10 + 100.0f) * 100.0f) / 200.0f;
                    JL_Log.m62983d(WatchManager.TAG, "-deleteWatch- onProgress = " + f11);
                    OnFatFileProgressListener onFatFileProgressListener2 = C113894.this.val$listener;
                    if (onFatFileProgressListener2 != null) {
                        onFatFileProgressListener2.onProgress(f11);
                    }
                }

                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                public void onStart(String str) {
                    JL_Log.m62989i(WatchManager.TAG, "-deleteWatch- onStart = " + str);
                }

                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                public void onStop(final int i11) {
                    JL_Log.m62993w(WatchManager.TAG, "-deleteWatch- onStop = " + i11);
                    WatchManager.this.updateWatchFileListByDevice(new OnWatchOpCallback<ArrayList<WatchInfo>>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.4.1.1
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            OnFatFileProgressListener onFatFileProgressListener2 = C113894.this.val$listener;
                            if (onFatFileProgressListener2 != null) {
                                onFatFileProgressListener2.onStop(12288);
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(ArrayList<WatchInfo> arrayList) {
                            OnFatFileProgressListener onFatFileProgressListener2 = C113894.this.val$listener;
                            if (onFatFileProgressListener2 != null) {
                                onFatFileProgressListener2.onStop(i11);
                            }
                        }
                    });
                }
            });
        }
    }

    public final class CustomListWatchFileListCallback implements OnWatchOpCallback<ArrayList<WatchInfo>> {
        private final OnWatchOpCallback<ArrayList<WatchInfo>> mCallback;

        public CustomListWatchFileListCallback(OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback) {
            this.mCallback = onWatchOpCallback;
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onFailed(BaseError baseError) {
            WatchManager.this.watchInfoList.clear();
            OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback = this.mCallback;
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(baseError);
            }
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onSuccess(ArrayList<WatchInfo> arrayList) {
            WatchManager.this.watchInfoList.clear();
            WatchManager.this.watchInfoList.addAll(arrayList);
            OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback = this.mCallback;
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onSuccess(arrayList);
            }
        }
    }

    private WatchManager(int i10) {
        super(i10);
        BluetoothHelper bluetoothHelper = BluetoothHelper.getInstance();
        this.mBluetoothHelper = bluetoothHelper;
        this.watchInfoList = new ArrayList<>();
        BluetoothEventListener bluetoothEventListener = new BluetoothEventListener() { // from class: com.jieli.watchtool.tool.watch.WatchManager.6
            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i11) {
                int iConvertWatchConnectStatus = AppUtil.convertWatchConnectStatus(i11);
                WatchManager watchManager = WatchManager.this;
                if (iConvertWatchConnectStatus == 1) {
                    watchManager.updateHistoryRecordMsg(bluetoothDevice);
                    if (WatchManager.this.mBluetoothHelper.isUsedBtDevice(bluetoothDevice)) {
                        WatchManager.this.setTargetDevice(bluetoothDevice);
                        return;
                    }
                    return;
                }
                if (BluetoothUtil.deviceEquals(watchManager.mTargetDevice, bluetoothDevice)) {
                    WatchManager.this.notifyBtDeviceConnection(bluetoothDevice, iConvertWatchConnectStatus);
                    if (iConvertWatchConnectStatus == 2 || iConvertWatchConnectStatus == 0) {
                        WatchManager.this.setTargetDevice(null);
                    }
                }
            }

            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onReceiveData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                if (BluetoothUtil.deviceEquals(bluetoothDevice, WatchManager.this.getConnectedDevice())) {
                    WatchManager.this.notifyReceiveDeviceData(bluetoothDevice, bArr);
                }
            }

            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
                if (bluetoothDevice != null) {
                    WatchManager.this.setTargetDevice(bluetoothDevice);
                }
            }
        };
        this.mEventListener = bluetoothEventListener;
        OnWatchCallback onWatchCallback = new OnWatchCallback() { // from class: com.jieli.watchtool.tool.watch.WatchManager.7
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
                super.onMandatoryUpgrade(bluetoothDevice);
                WatchManager.this.updateHistoryRecordMsg(bluetoothDevice);
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
            public void onWatchSystemInit(int i11) {
                super.onWatchSystemInit(i11);
                if (i11 == 0) {
                    WatchManager watchManager = WatchManager.this;
                    watchManager.updateHistoryRecordMsg(watchManager.getConnectedDevice());
                }
            }
        };
        this.mOnWatchCallback = onWatchCallback;
        bluetoothHelper.addBluetoothEventListener(bluetoothEventListener);
        if (bluetoothHelper.isConnectedDevice()) {
            setTargetDevice(bluetoothHelper.getConnectedBtDevice());
        }
        registerOnWatchCallback(onWatchCallback);
    }

    public static WatchManager getInstance() {
        if (instance == null) {
            synchronized (WatchManager.class) {
                try {
                    if (instance == null) {
                        instance = new WatchManager(1);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<FatFile> getWatchList(ArrayList<FatFile> arrayList) {
        if (arrayList == null) {
            return new ArrayList<>();
        }
        ArrayList<FatFile> arrayList2 = new ArrayList<>();
        for (FatFile fatFile : arrayList) {
            if (fatFile.getName().startsWith("WATCH") || fatFile.getName().startsWith(WatchTestConstant.DIR_WATCH)) {
                arrayList2.add(fatFile);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetDevice(BluetoothDevice bluetoothDevice) {
        if (BluetoothUtil.deviceEquals(bluetoothDevice, this.mTargetDevice)) {
            return;
        }
        this.mTargetDevice = bluetoothDevice;
        JL_Log.m62989i("jl_rcsp", "-setTargetDevice- device = " + AppUtil.printBtDeviceInfo(bluetoothDevice) + ", connectedDevice = " + AppUtil.printBtDeviceInfo(getTargetDevice()));
        if (bluetoothDevice != null) {
            notifyBtDeviceConnection(bluetoothDevice, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHistoryRecordMsg(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo;
        if (this.mBluetoothHelper.isConnectedBtDevice(bluetoothDevice) && (deviceInfo = this.mStatusManager.getDeviceInfo(bluetoothDevice)) != null) {
            boolean zIsConnectedSppDevice = this.mBluetoothHelper.getBluetoothOp().isConnectedSppDevice(bluetoothDevice);
            String bleAddr = zIsConnectedSppDevice ? deviceInfo.getBleAddr() : deviceInfo.getEdrAddr();
            JL_Log.m62983d(TAG, "[updateHistoryRecordMsg] >>> " + bluetoothDevice + ", mappedAddress = " + bleAddr + ", connectWay = " + (zIsConnectedSppDevice ? 1 : 0));
            BluetoothAdapter.checkBluetoothAddress(bleAddr);
            if (deviceInfo.getVid() == 0) {
                deviceInfo.getPid();
            }
        }
    }

    public void deleteWatch(final WatchInfo watchInfo, final OnFatFileProgressListener onFatFileProgressListener) {
        if (watchInfo == null || watchInfo.getFatFile() == null) {
            return;
        }
        String str = TAG;
        JL_Log.m62983d(str, "-deleteWatch- info = " + watchInfo.toString());
        if (watchInfo.hasCustomBgFatPath()) {
            JL_Log.m62993w(str, "-deleteWatch- CustomBgFatPath = " + watchInfo.getCustomBgFatPath());
            deleteWatchFile(watchInfo.getCustomBgFatPath(), new C113894(onFatFileProgressListener, watchInfo));
            return;
        }
        JL_Log.m62983d(str, "-deleteWatch- 111 deleteWatchFile = " + watchInfo.getFatFile().getPath());
        deleteWatchFile(watchInfo.getFatFile().getPath(), new OnFatFileProgressListener() { // from class: com.jieli.watchtool.tool.watch.WatchManager.5
            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
            public void onProgress(float f10) {
                JL_Log.m62983d(WatchManager.TAG, "-deleteWatch-111  onProgress = " + f10);
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onProgress(f10);
                }
            }

            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
            public void onStart(String str2) {
                JL_Log.m62989i(WatchManager.TAG, "-deleteWatch- 111 onStart = " + str2);
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onStart(str2);
                }
            }

            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
            public void onStop(int i10) {
                JL_Log.m62993w(WatchManager.TAG, "-deleteWatch- 111 onStop = " + i10);
                if (i10 == 0 && (watchInfo.getFatFile().getName().startsWith("WATCH") || watchInfo.getFatFile().getName().startsWith("BGP"))) {
                    WatchManager.this.updateWatchFileListByDevice(new OnWatchOpCallback<ArrayList<WatchInfo>>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.5.1
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                            if (onFatFileProgressListener2 != null) {
                                onFatFileProgressListener2.onStop(12288);
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(ArrayList<WatchInfo> arrayList) {
                            OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                            if (onFatFileProgressListener2 != null) {
                                onFatFileProgressListener2.onStop(0);
                            }
                        }
                    });
                    return;
                }
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onStop(i10);
                }
            }
        });
    }

    public void enableWatchCustomBg(final String str, final OnWatchOpCallback<FatFile> onWatchOpCallback) {
        enableCustomWatchBg(str, new OnWatchOpCallback<FatFile>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.3
            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onFailed(BaseError baseError) {
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onSuccess(final FatFile fatFile) {
                WatchManager.this.getCurrentWatchMsg(new OnWatchOpCallback<WatchInfo>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.3.1
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                        if (onWatchOpCallback2 != null) {
                            onWatchOpCallback2.onFailed(baseError);
                        }
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(WatchInfo watchInfo) {
                        watchInfo.setCustomBgFatPath(str);
                        JL_Log.m62983d(WatchManager.TAG, "-enableWatchCustomBg- result = " + watchInfo);
                        OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                        if (onWatchOpCallback2 != null) {
                            onWatchOpCallback2.onSuccess(fatFile);
                        }
                    }
                });
            }
        });
    }

    public BluetoothHelper getBluetoothHelper() {
        return this.mBluetoothHelper;
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public BluetoothDevice getConnectedDevice() {
        return this.mTargetDevice;
    }

    public void getCurrentWatchMsg(final OnWatchOpCallback<WatchInfo> onWatchOpCallback) {
        listWatchFileList(new OnWatchOpCallback<ArrayList<WatchInfo>>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.2
            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onFailed(BaseError baseError) {
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onSuccess(ArrayList<WatchInfo> arrayList) {
                if (!arrayList.isEmpty()) {
                    WatchManager.this.getCurrentWatchInfo(new OnWatchOpCallback<FatFile>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.2.1
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                            if (onWatchOpCallback2 != null) {
                                onWatchOpCallback2.onFailed(baseError);
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(FatFile fatFile) {
                            JL_Log.m62983d(WatchManager.TAG, "-getCurrentWatchMsg- result = " + fatFile);
                            WatchInfo watchInfoByFatFile = WatchManager.this.getWatchInfoByFatFile(fatFile);
                            C113872 c113872 = C113872.this;
                            if (watchInfoByFatFile != null) {
                                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                                if (onWatchOpCallback2 != null) {
                                    onWatchOpCallback2.onSuccess(watchInfoByFatFile);
                                    return;
                                }
                                return;
                            }
                            OnWatchOpCallback onWatchOpCallback3 = onWatchOpCallback;
                            if (onWatchOpCallback3 != null) {
                                onWatchOpCallback3.onFailed(new BaseError(4097, "not found watch info."));
                            }
                        }
                    });
                    return;
                }
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(4097, "not found watch info."));
                }
            }
        });
    }

    public ArrayList<FatFile> getDevFatFileList() {
        return this.devFatFileList;
    }

    @Override // com.jieli.jl_rcsp.impl.RcspOpImpl
    public DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.mStatusManager.getDeviceInfo(bluetoothDevice);
    }

    public ExternalFlashMsgResponse getExternalFlashMsg(BluetoothDevice bluetoothDevice) {
        return this.mStatusManager.getExtFlashMsg(bluetoothDevice);
    }

    public WatchInfo getWatchInfoByFatFile(FatFile fatFile) {
        if (fatFile != null && !this.watchInfoList.isEmpty()) {
            for (WatchInfo watchInfo : this.watchInfoList) {
                JL_Log.m62983d(TAG, "-getWatchInfoByList- watchInfo = " + watchInfo + ", target = " + fatFile);
                if (fatFile.getPath() != null && fatFile.getPath().equals(watchInfo.getFatFile().getPath())) {
                    return watchInfo;
                }
            }
        }
        return null;
    }

    public WatchInfo getWatchInfoByPath(String str) {
        ArrayList<FatFile> arrayList;
        FatFile fatFile = null;
        if (str == null || (arrayList = this.devFatFileList) == null || arrayList.isEmpty()) {
            return null;
        }
        for (FatFile fatFile2 : this.devFatFileList) {
            if (str.toUpperCase().equals(fatFile2.getPath())) {
                fatFile = fatFile2;
                break;
            }
        }
        return getWatchInfoByFatFile(fatFile);
    }

    public ArrayList<WatchInfo> getWatchInfoList() {
        return this.watchInfoList;
    }

    public boolean isExistSDCard() {
        DeviceInfo deviceInfo = getDeviceInfo(getConnectedDevice());
        if (deviceInfo == null) {
            return false;
        }
        boolean zIsSupportSd1 = deviceInfo.isSupportSd1();
        JL_Log.m62983d("jl_rcsp", "-isExistSDCard- ret = " + zIsSupportSd1);
        return zIsSupportSd1;
    }

    public boolean isWatchSystemInit(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && BluetoothUtil.deviceEquals(getConnectedDevice(), bluetoothDevice) && isWatchSystemOk();
    }

    public void listWatchFileList(final OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback) {
        if (this.watchInfoList.isEmpty()) {
            listWatchList(new OnWatchOpCallback<ArrayList<FatFile>>() { // from class: com.jieli.watchtool.tool.watch.WatchManager.1
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    WatchManager.this.watchInfoList.clear();
                    OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                    if (onWatchOpCallback2 != null) {
                        onWatchOpCallback2.onFailed(baseError);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(ArrayList<FatFile> arrayList) {
                    WatchManager.this.devFatFileList = arrayList;
                    if (WatchManager.this.devFatFileList == null) {
                        WatchManager.this.devFatFileList = new ArrayList();
                    }
                    ArrayList watchList = WatchManager.this.getWatchList(arrayList);
                    boolean zIsEmpty = watchList.isEmpty();
                    WatchManager watchManager = WatchManager.this;
                    if (zIsEmpty) {
                        watchManager.watchInfoList.clear();
                        OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                        if (onWatchOpCallback2 != null) {
                            onWatchOpCallback2.onSuccess(new ArrayList());
                            return;
                        }
                        return;
                    }
                    if (watchManager.mGetWatchMsgTask == null) {
                        WatchManager watchManager2 = WatchManager.this;
                        WatchManager watchManager3 = WatchManager.this;
                        watchManager2.mGetWatchMsgTask = new GetWatchMsgTask(watchManager3, watchList, watchManager3.new CustomListWatchFileListCallback(onWatchOpCallback), new ThreadStateListener() { // from class: com.jieli.watchtool.tool.watch.WatchManager.1.1
                            @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                            public void onFinish(long j10) {
                                if (WatchManager.this.mGetWatchMsgTask == null || WatchManager.this.mGetWatchMsgTask.getId() != j10) {
                                    return;
                                }
                                WatchManager.this.mGetWatchMsgTask = null;
                            }

                            @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                            public void onStart(long j10) {
                            }
                        });
                        WatchManager.this.mGetWatchMsgTask.start();
                    }
                }
            });
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(this.watchInfoList);
        }
    }

    @Override // com.jieli.jl_rcsp.impl.WatchOpImpl, com.jieli.jl_rcsp.impl.RcspOpImpl, com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void release() {
        super.release();
        GetWatchMsgTask getWatchMsgTask = this.mGetWatchMsgTask;
        if (getWatchMsgTask != null) {
            getWatchMsgTask.interrupt();
            this.mGetWatchMsgTask = null;
        }
        unregisterOnWatchCallback(this.mOnWatchCallback);
        this.mBluetoothHelper.removeBluetoothEventListener(this.mEventListener);
        instance = null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.m62983d("WatchManager write data to device", CHexConver.byte2HexStr(bArr));
        return this.mBluetoothHelper.sendDataToDevice(bluetoothDevice, bArr);
    }

    public void updateWatchFileListByDevice(OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback) {
        this.watchInfoList.clear();
        listWatchFileList(onWatchOpCallback);
    }
}

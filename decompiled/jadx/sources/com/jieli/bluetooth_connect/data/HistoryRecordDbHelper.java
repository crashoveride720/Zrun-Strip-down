package com.jieli.bluetooth_connect.data;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.bean.reconnect.ReconnectTask;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao;
import com.jieli.bluetooth_connect.impl.BluetoothCore;
import com.jieli.bluetooth_connect.impl.BluetoothPair;
import com.jieli.bluetooth_connect.interfaces.IBluetoothPair;
import com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.tool.callback.HistoryRecordCbManager;
import com.jieli.bluetooth_connect.tool.task.ReconnectDeviceTask;
import com.jieli.bluetooth_connect.tool.task.RemoveHistoryTask;
import com.jieli.bluetooth_connect.tool.task.TaskObserver;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class HistoryRecordDbHelper implements IHistoryRecordOp {
    private static final int REMOVE_HISTORY_TASK_ID = 515;
    private static final String TAG = "HistoryRecordDbHelper";
    private static volatile HistoryRecordDbHelper instance;
    private final IBluetoothPair btPair;
    private final BtConnectDatabase mBtConnectDatabase;
    private final HistoryRecordCbManager mCallbackManager;
    private final OnBtDevicePairListener mDevicePairListener;
    private ReconnectDeviceTask mReconnectDeviceTask;
    private RemoveHistoryTask mRemoveHistoryTask;
    private final ExecutorService mThreadPool;

    private HistoryRecordDbHelper() {
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth_connect.data.HistoryRecordDbHelper.4
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onAdapterStatus(boolean z10, boolean z11) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i10) {
                HistoryRecord historyRecordByDevice = HistoryRecordDbHelper.this.getHistoryRecordByDevice(bluetoothDevice);
                if (historyRecordByDevice == null || HistoryRecordDbHelper.this.isRemoveHistoryTarget(historyRecordByDevice) || i10 != 10) {
                    return;
                }
                if (HistoryRecordDbHelper.this.getOption().isNotAssociatedEDR()) {
                    JL_Log.m61886d(HistoryRecordDbHelper.TAG, "onBondStatus", ConnectUtil.formatString("Device[%s] is un-bonded.Skipping the progress of delete history record.", bluetoothDevice));
                } else {
                    HistoryRecordDbHelper.this.removeHistoryRecord(historyRecordByDevice.getAddress(), null);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo) {
            }
        };
        this.mDevicePairListener = onBtDevicePairListener;
        if (!BluetoothCore.isInit()) {
            C3552j.m15396a("Not initialized. Please call BluetoothCore#init method at first.");
            throw null;
        }
        this.mBtConnectDatabase = BtConnectDatabase.buildDatabase(getContext());
        this.mThreadPool = Executors.newSingleThreadExecutor();
        this.mCallbackManager = new HistoryRecordCbManager();
        BluetoothPair bluetoothPair = BluetoothPair.getInstance();
        this.btPair = bluetoothPair;
        bluetoothPair.addOnBtDevicePairListener(onBtDevicePairListener);
        syncHistoryRecord();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m61801b(HistoryRecordDbHelper historyRecordDbHelper, BluetoothDevice bluetoothDevice, int i10) {
        HistoryRecord historyRecordByDevice = historyRecordDbHelper.getHistoryRecordByDevice(bluetoothDevice);
        String address = bluetoothDevice.getAddress();
        boolean z10 = historyRecordByDevice == null;
        if (z10) {
            historyRecordByDevice = new HistoryRecord();
        } else if (TextUtils.equals(address, historyRecordByDevice.getUpdateAddress()) && !TextUtils.equals(address, historyRecordByDevice.getAddress())) {
            JL_Log.m61886d(TAG, "saveHistoryRecord", "loader address : " + address + ", Skip record.");
            return;
        }
        historyRecordByDevice.setName(bluetoothDevice.getName());
        if (ConnectUtil.isHasConnectPermission(historyRecordDbHelper.getContext())) {
            historyRecordByDevice.setDevType(bluetoothDevice.getType());
        }
        if (historyRecordByDevice.getConnectType() != i10) {
            String address2 = historyRecordByDevice.getAddress();
            String mappedAddress = historyRecordByDevice.getMappedAddress();
            historyRecordByDevice.setConnectType(i10);
            historyRecordByDevice.setAddress(address);
            if (TextUtils.equals(address, mappedAddress) && CHexConverter.checkBluetoothAddress(address2)) {
                historyRecordByDevice.setMappedAddress(address2);
            }
        } else if (!TextUtils.equals(address, historyRecordByDevice.getAddress())) {
            historyRecordByDevice.setAddress(address);
        }
        historyRecordByDevice.setOnlineTime(System.currentTimeMillis());
        JL_Log.m61886d(TAG, "saveHistoryRecord", ConnectUtil.formatString("device : %s, connectWay : %d, isAddRecord = %s", BluetoothUtil.printBtDeviceInfo(historyRecordDbHelper.getContext(), bluetoothDevice), Integer.valueOf(i10), Boolean.valueOf(z10)));
        if (z10) {
            historyRecordDbHelper.saveHistoryRecord(historyRecordByDevice);
        } else {
            historyRecordDbHelper.updateHistoryRecord(historyRecordByDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHistoryRecords(List<HistoryRecord> list) {
        if (list == null) {
            return;
        }
        getHistoryRecordDao().removeHistoryRecords(list);
        Iterator<HistoryRecord> it = list.iterator();
        while (it.hasNext()) {
            this.mCallbackManager.onDelete(it.next());
        }
    }

    private Context getContext() {
        return BluetoothCore.getContext();
    }

    private HistoryRecordDao getHistoryRecordDao() {
        return this.mBtConnectDatabase.historyRecordDao();
    }

    public static HistoryRecordDbHelper getInstance() {
        if (instance == null) {
            synchronized (HistoryRecordCbManager.class) {
                try {
                    if (instance == null) {
                        instance = new HistoryRecordDbHelper();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BluetoothOption getOption() {
        return BluetoothCore.getOption();
    }

    private ReconnectTask getReconnectTask(HistoryRecord historyRecord) {
        int i10 = 0;
        int connectType = (historyRecord.getDevType() == 5 || historyRecord.getSdkFlag() == 8 || historyRecord.getSdkFlag() == 9 || historyRecord.getSdkFlag() == 13) ? 0 : historyRecord.getConnectType();
        String bleAddress = connectType == 0 ? historyRecord.getBleAddress() : historyRecord.getClassicAddress();
        if (!CHexConverter.checkBluetoothAddress(bleAddress)) {
            bleAddress = historyRecord.getAddress();
            connectType = historyRecord.getConnectType();
        }
        if (connectType != 1 || !CHexConverter.checkBluetoothAddress(historyRecord.getUpdateAddress())) {
            i10 = connectType;
        } else if (!historyRecord.getUpdateAddress().equals(bleAddress)) {
            bleAddress = historyRecord.getUpdateAddress();
        }
        return new ReconnectTask(bleAddress).setConnectWay(i10);
    }

    private boolean isNotUseHistoryRecord() {
        return !getOption().isUseHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRemoveHistoryTarget(HistoryRecord historyRecord) {
        RemoveHistoryTask removeHistoryTask;
        if (historyRecord == null || (removeHistoryTask = this.mRemoveHistoryTask) == null) {
            return false;
        }
        return removeHistoryTask.getHistoryRecord().getAddress().equals(historyRecord.getAddress());
    }

    private void stopRemoveHistoryTask() {
        RemoveHistoryTask removeHistoryTask = this.mRemoveHistoryTask;
        if (removeHistoryTask != null) {
            this.mRemoveHistoryTask = null;
            removeHistoryTask.abort();
        }
    }

    private void syncHistoryRecord() {
        List<HistoryRecord> historyRecordList;
        if (isNotUseHistoryRecord() || !BluetoothUtil.isBluetoothEnable() || (historyRecordList = getHistoryRecordList()) == null || historyRecordList.isEmpty()) {
            return;
        }
        List<BluetoothDevice> pairedDevices = BluetoothUtil.getPairedDevices(getContext());
        ArrayList arrayList = new ArrayList();
        for (HistoryRecord historyRecord : historyRecordList) {
            if (historyRecord.getConnectType() != 0 && historyRecord.getMappedAddress() != null && TextUtils.isEmpty(historyRecord.getUpdateAddress())) {
                Iterator<BluetoothDevice> it = pairedDevices.iterator();
                while (it.hasNext()) {
                    if (isMatchDevice(historyRecord.getAddress(), it.next().getAddress())) {
                        historyRecord = null;
                        break;
                    }
                }
                if (historyRecord != null) {
                    arrayList.add(historyRecord);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        clearHistoryRecords(arrayList);
    }

    public static void updateDeviceIDs(IHistoryRecordOp iHistoryRecordOp, BluetoothDevice bluetoothDevice, int i10, int i11, int i12) {
        HistoryRecord historyRecordByDevice;
        if (iHistoryRecordOp == null || (historyRecordByDevice = iHistoryRecordOp.getHistoryRecordByDevice(bluetoothDevice)) == null) {
            return;
        }
        historyRecordByDevice.setVid(i10);
        historyRecordByDevice.setUid(i11);
        historyRecordByDevice.setPid(i12);
        iHistoryRecordOp.updateHistoryRecord(historyRecordByDevice);
    }

    public static void updateDeviceInfo(IHistoryRecordOp iHistoryRecordOp, BluetoothDevice bluetoothDevice, int i10, String str) {
        HistoryRecord historyRecordByDevice;
        if (iHistoryRecordOp == null || (historyRecordByDevice = iHistoryRecordOp.getHistoryRecordByDevice(bluetoothDevice)) == null) {
            return;
        }
        historyRecordByDevice.setSdkFlag(i10);
        historyRecordByDevice.setMappedAddress(str);
        iHistoryRecordOp.updateHistoryRecord(historyRecordByDevice);
    }

    public static void updateGpsInfo(IHistoryRecordOp iHistoryRecordOp, BluetoothDevice bluetoothDevice, int i10, double d10, double d11, long j10) {
        HistoryRecord historyRecordByDevice;
        if (iHistoryRecordOp == null || (historyRecordByDevice = iHistoryRecordOp.getHistoryRecordByDevice(bluetoothDevice)) == null) {
            return;
        }
        if (d10 == 0.0d && d11 == 0.0d) {
            return;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            if (d10 == historyRecordByDevice.getRightDevLatitude() && d11 == historyRecordByDevice.getRightDevLongitude() && j10 <= historyRecordByDevice.getRightDevUpdateTime()) {
                return;
            } else {
                historyRecordByDevice.updateRightDevGpsInfo(d10, d11, j10);
            }
        } else if (d10 == historyRecordByDevice.getLeftDevLatitude() && d11 == historyRecordByDevice.getLeftDevLongitude() && j10 <= historyRecordByDevice.getLeftDevUpdateTime()) {
            return;
        } else {
            historyRecordByDevice.updateLeftDevGpsInfo(d10, d11, j10);
        }
        iHistoryRecordOp.updateHistoryRecord(historyRecordByDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void addOnHistoryRecordObserver(OnHistoryRecordObserver onHistoryRecordObserver) {
        this.mCallbackManager.addListener(onHistoryRecordObserver);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void connectHistoryRecord(HistoryRecord historyRecord, OnHistoryRecordCallback onHistoryRecordCallback) {
        if (historyRecord == null) {
            if (onHistoryRecordCallback != null) {
                onHistoryRecordCallback.onFailed(1, ErrorInfo.getErrDesc(1));
                return;
            }
            return;
        }
        ReconnectDeviceTask reconnectDeviceTask = this.mReconnectDeviceTask;
        if (reconnectDeviceTask != null) {
            if (reconnectDeviceTask.getId() != 1024) {
                if (onHistoryRecordCallback != null) {
                    onHistoryRecordCallback.onFailed(7, ErrorInfo.getErrDesc(7));
                    return;
                }
                return;
            }
            stopReconnect();
        }
        ReconnectTask reconnectTask = getReconnectTask(historyRecord);
        reconnectTask.setTaskTimeout(40000L).setCallback(onHistoryRecordCallback);
        JL_Log.m61886d(TAG, "connectHistoryRecord", historyRecord + ",\n task : " + reconnectTask);
        final ReconnectDeviceTask reconnectDeviceTask2 = new ReconnectDeviceTask(512, reconnectTask);
        this.mReconnectDeviceTask = reconnectDeviceTask2;
        reconnectDeviceTask2.execute(new TaskObserver() { // from class: com.jieli.bluetooth_connect.data.HistoryRecordDbHelper.2
            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onCancel(int i10) {
                onStop(13, ErrorInfo.getErrDesc(13));
            }

            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onProgress(int i10) {
            }

            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onStart() {
            }

            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onStop(int i10, String str) {
                if (reconnectDeviceTask2.equals(HistoryRecordDbHelper.this.mReconnectDeviceTask)) {
                    HistoryRecordDbHelper.this.mReconnectDeviceTask = null;
                }
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void deleteHistoryRecord(HistoryRecord historyRecord) {
        if (historyRecord == null) {
            return;
        }
        getHistoryRecordDao().removeHistoryRecord(historyRecord);
        this.mCallbackManager.onDelete(historyRecord);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        stopReconnect();
        stopRemoveHistoryTask();
        this.btPair.removeOnBtDevicePairListener(this.mDevicePairListener);
        if (!this.mThreadPool.isShutdown()) {
            this.mThreadPool.shutdownNow();
        }
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void fastConnect() {
        List<HistoryRecord> historyRecordList;
        if (isNotUseHistoryRecord() || (historyRecordList = getHistoryRecordList()) == null || historyRecordList.isEmpty() || this.mReconnectDeviceTask != null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (HistoryRecord historyRecord : historyRecordList) {
            if (historyRecord != null) {
                ReconnectTask reconnectTask = getReconnectTask(historyRecord);
                reconnectTask.setTaskTimeout(30000L);
                arrayList.add(reconnectTask);
            }
        }
        final ReconnectDeviceTask reconnectDeviceTask = new ReconnectDeviceTask(1024, (ReconnectTask[]) arrayList.toArray(new ReconnectTask[0]));
        this.mReconnectDeviceTask = reconnectDeviceTask;
        reconnectDeviceTask.execute(new TaskObserver() { // from class: com.jieli.bluetooth_connect.data.HistoryRecordDbHelper.1
            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onCancel(int i10) {
                onStop(13, ErrorInfo.getErrDesc(13));
            }

            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onProgress(int i10) {
            }

            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onStart() {
            }

            @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
            public void onStop(int i10, String str) {
                if (reconnectDeviceTask.equals(HistoryRecordDbHelper.this.mReconnectDeviceTask)) {
                    HistoryRecordDbHelper.this.mReconnectDeviceTask = null;
                }
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.HISTORY_FUNCTION;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public HistoryRecord getHistoryRecord(String str) {
        if (!CHexConverter.checkBluetoothAddress(str) || isNotUseHistoryRecord()) {
            return null;
        }
        return getHistoryRecordDao().getHistoryRecord(str);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public HistoryRecord getHistoryRecordByDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return getHistoryRecord(bluetoothDevice.getAddress());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public List<HistoryRecord> getHistoryRecordList() {
        return isNotUseHistoryRecord() ? new ArrayList() : getHistoryRecordDao().getHistoryRecordList();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public String getMappedDeviceAddress(String str) {
        HistoryRecord historyRecord = getHistoryRecord(str);
        if (historyRecord == null) {
            return null;
        }
        return str.equals(historyRecord.getAddress()) ? historyRecord.getMappedAddress() : historyRecord.getAddress();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public boolean isMatchDevice(String str, String str2) {
        if (!CHexConverter.checkBluetoothAddress(str) || !CHexConverter.checkBluetoothAddress(str2)) {
            return false;
        }
        boolean zEquals = str.equals(str2);
        if (!zEquals) {
            String mappedDeviceAddress = getMappedDeviceAddress(str);
            if (CHexConverter.checkBluetoothAddress(mappedDeviceAddress)) {
                zEquals = mappedDeviceAddress.equals(str2);
            }
            if (!zEquals) {
                String mappedDeviceAddress2 = getMappedDeviceAddress(str2);
                if (CHexConverter.checkBluetoothAddress(mappedDeviceAddress2)) {
                    return mappedDeviceAddress2.equals(str);
                }
            }
        }
        return zEquals;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public boolean isReconnectDevice() {
        ReconnectDeviceTask reconnectDeviceTask = this.mReconnectDeviceTask;
        return reconnectDeviceTask != null && reconnectDeviceTask.isTaskRunning();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void removeHistoryRecord(String str, OnHistoryRecordCallback onHistoryRecordCallback) {
        HistoryRecord historyRecord = getHistoryRecord(str);
        if (historyRecord == null) {
            if (onHistoryRecordCallback != null) {
                onHistoryRecordCallback.onFailed(1, "No history record. address = " + str);
                return;
            }
            return;
        }
        if (this.mRemoveHistoryTask != null) {
            if (onHistoryRecordCallback != null) {
                onHistoryRecordCallback.onFailed(7, ErrorInfo.getErrDesc(7));
            }
        } else {
            final RemoveHistoryTask removeHistoryTask = new RemoveHistoryTask(515, historyRecord, onHistoryRecordCallback);
            this.mRemoveHistoryTask = removeHistoryTask;
            removeHistoryTask.execute(new TaskObserver() { // from class: com.jieli.bluetooth_connect.data.HistoryRecordDbHelper.3
                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                public void onCancel(int i10) {
                    onStop(13, ErrorInfo.getErrDesc(13));
                }

                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                public void onProgress(int i10) {
                }

                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                public void onStart() {
                }

                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                public void onStop(int i10, String str2) {
                    if (removeHistoryTask.equals(HistoryRecordDbHelper.this.mRemoveHistoryTask)) {
                        HistoryRecordDbHelper.this.mRemoveHistoryTask = null;
                    }
                }
            });
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void removeOnHistoryRecordObserver(OnHistoryRecordObserver onHistoryRecordObserver) {
        this.mCallbackManager.removeListener(onHistoryRecordObserver);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void saveHistoryRecord(HistoryRecord historyRecord) {
        if (historyRecord == null || isNotUseHistoryRecord()) {
            return;
        }
        JL_Log.m61886d(TAG, "saveHistoryRecord", "" + historyRecord);
        getHistoryRecordDao().addHistoryRecord(historyRecord);
        this.mCallbackManager.onInsert(historyRecord);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void stopReconnect() {
        ReconnectDeviceTask reconnectDeviceTask = this.mReconnectDeviceTask;
        if (reconnectDeviceTask != null) {
            this.mReconnectDeviceTask = null;
            reconnectDeviceTask.abort();
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void updateHistoryRecord(HistoryRecord historyRecord) {
        if (historyRecord == null || isNotUseHistoryRecord()) {
            return;
        }
        JL_Log.m61886d(TAG, "updateHistoryRecord", "" + historyRecord);
        getHistoryRecordDao().updateHistoryRecord(historyRecord);
        this.mCallbackManager.onModify(historyRecord);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void clearHistoryRecords() {
        if (this.mThreadPool.isShutdown()) {
            return;
        }
        this.mThreadPool.submit(new Runnable() { // from class: com.jieli.bluetooth_connect.data.a
            @Override // java.lang.Runnable
            public final void run() {
                HistoryRecordDbHelper historyRecordDbHelper = this.f64202a;
                historyRecordDbHelper.clearHistoryRecords(historyRecordDbHelper.getHistoryRecordDao().getHistoryRecordList());
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    @SuppressLint({"MissingPermission"})
    public void saveHistoryRecord(final BluetoothDevice bluetoothDevice, final int i10) {
        if (bluetoothDevice == null || this.mThreadPool.isShutdown()) {
            return;
        }
        this.mThreadPool.submit(new Runnable() { // from class: com.jieli.bluetooth_connect.data.b
            @Override // java.lang.Runnable
            public final void run() {
                HistoryRecordDbHelper.m61801b(this.f64203a, bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public boolean isMatchDevice(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        if (bluetoothDevice == null || bluetoothDevice2 == null) {
            return false;
        }
        return isMatchDevice(bluetoothDevice.getAddress(), bluetoothDevice2.getAddress());
    }
}

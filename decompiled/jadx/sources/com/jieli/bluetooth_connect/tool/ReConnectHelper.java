package com.jieli.bluetooth_connect.tool;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ReConnectHelper {
    private static final long DEFAULT_TASK_TIMEOUT = 50000;
    private static final long DELAY = 2000;
    private static final int FAIL_CONNECT_MAX = 2;
    private static final int MSG_RECONNECT = 39271;
    private static final int MSG_RECONNECT_TIMEOUT = 39270;
    private static final long RECONNECT_TIMEOUT = 52000;
    private static final long SCAN_LIMIT = 16000;
    private static final int STATE_CONNECTING = 2;
    private static final int STATE_IDLE = 0;
    private static final int STATE_SCANNING = 1;
    private static final String TAG = "ReConnectHelper";
    private static int sTaskID = 1;
    private final BluetoothEventCallback mBluetoothEventCallback;
    private final BluetoothManager mBtOp;
    private final Context mContext;
    private long startTime;
    private final List<ReconnectTask> mTaskList = new CopyOnWriteArrayList();
    private int taskState = 0;
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.tool.a
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return ReConnectHelper.m61813a(this.f64223a, message);
        }
    });

    public static class ReconnectTask {
        public static final int TASK_TYPE_DEVICE = 1;
        public static final int TASK_TYPE_HISTORY = 2;
        private String address;
        private OnHistoryRecordCallback callback;
        private int connectFailCount;
        private int connectWay;
        private int taskId;
        private int taskTimeout;
        private int taskType;

        public ReconnectTask(String str) {
            setAddress(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                ReconnectTask reconnectTask = (ReconnectTask) obj;
                if (this.taskType == reconnectTask.taskType && Objects.equals(this.address, reconnectTask.address)) {
                    return true;
                }
            }
            return false;
        }

        public String getAddress() {
            return this.address;
        }

        public OnHistoryRecordCallback getCallback() {
            return this.callback;
        }

        public int getConnectFailCount() {
            return this.connectFailCount;
        }

        public int getConnectWay() {
            return this.connectWay;
        }

        public int getTaskId() {
            return this.taskId;
        }

        public int getTaskTimeout() {
            return this.taskTimeout;
        }

        public int getTaskType() {
            return this.taskType;
        }

        public int hashCode() {
            return Objects.hash(this.address, Integer.valueOf(this.taskType));
        }

        public ReconnectTask setAddress(String str) {
            this.address = str;
            return this;
        }

        public ReconnectTask setCallback(OnHistoryRecordCallback onHistoryRecordCallback) {
            this.callback = onHistoryRecordCallback;
            return this;
        }

        public ReconnectTask setConnectFailCount(int i10) {
            this.connectFailCount = i10;
            return this;
        }

        public ReconnectTask setConnectWay(int i10) {
            this.connectWay = i10;
            return this;
        }

        public ReconnectTask setTaskId(int i10) {
            this.taskId = i10;
            return this;
        }

        public ReconnectTask setTaskTimeout(int i10) {
            this.taskTimeout = i10;
            return this;
        }

        public ReconnectTask setTaskType(int i10) {
            this.taskType = i10;
            return this;
        }

        public String toString() {
            return "ReconnectTask{taskId=" + this.taskId + ", address='" + this.address + "', connectWay=" + this.connectWay + ", taskType=" + this.taskType + ", taskTimeout=" + this.taskTimeout + ", connectFailCount=" + this.connectFailCount + '}';
        }
    }

    public ReConnectHelper(Context context) {
        BluetoothEventCallback bluetoothEventCallback = new BluetoothEventCallback() { // from class: com.jieli.bluetooth_connect.tool.ReConnectHelper.1
            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (ReConnectHelper.this.isReconnecting()) {
                    ReConnectHelper reConnectHelper = ReConnectHelper.this;
                    if (z10) {
                        reConnectHelper.postReconnectTaskMsg(0L);
                    } else {
                        reConnectHelper.setTaskState(0);
                    }
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
                if (ReConnectHelper.this.isReconnecting()) {
                    if (i10 == 1) {
                        return;
                    }
                    boolean zIsReconnectDev = ReConnectHelper.this.isReconnectDev(bluetoothDevice);
                    JL_Log.m61889i(ReConnectHelper.TAG, "-onConnection- device ： " + ReConnectHelper.this.printBtDeviceInfo(bluetoothDevice) + ", status : " + i10 + ", isReconnectDevice = " + zIsReconnectDev);
                    if (zIsReconnectDev) {
                        ReConnectHelper.this.setTaskState(0);
                        ReConnectHelper.this.removeTask(bluetoothDevice.getAddress(), i10 == 2);
                    }
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                ReconnectTask reconnectTaskFindReconnectTask;
                if (bluetoothDevice == null || bleScanMessage == null || !ReConnectHelper.this.isReconnecting()) {
                    return;
                }
                String address = bluetoothDevice.getAddress();
                JL_Log.m61885d(ReConnectHelper.TAG, "-onDiscovery- device ： " + ReConnectHelper.this.printBtDeviceInfo(bluetoothDevice) + ", " + bleScanMessage);
                boolean zIsOTA = bleScanMessage.isOTA();
                ReConnectHelper reConnectHelper = ReConnectHelper.this;
                if (zIsOTA) {
                    reconnectTaskFindReconnectTask = reConnectHelper.findReconnectTask(bleScanMessage.getOtaBleAddress());
                    if (reconnectTaskFindReconnectTask == null) {
                        reconnectTaskFindReconnectTask = ReConnectHelper.this.findReconnectTask(address);
                    }
                    if (reconnectTaskFindReconnectTask != null) {
                        if (reconnectTaskFindReconnectTask.getConnectWay() != 0) {
                            reconnectTaskFindReconnectTask.setConnectWay(0);
                        }
                        HistoryRecord historyRecord = ReConnectHelper.this.mBtOp.getHistoryRecord(address);
                        if (historyRecord != null && !bluetoothDevice.getAddress().equals(historyRecord.getUpdateAddress())) {
                            historyRecord.setUpdateAddress(bluetoothDevice.getAddress());
                            ReConnectHelper.this.mBtOp.updateHistoryRecord(historyRecord);
                        }
                    } else {
                        bluetoothDevice = null;
                    }
                } else {
                    ReconnectTask reconnectTaskFindReconnectTask2 = reConnectHelper.findReconnectTask(address);
                    if (reconnectTaskFindReconnectTask2 != null) {
                        bluetoothDevice = ReConnectHelper.this.findTargetDevice(bluetoothDevice, bleScanMessage, reconnectTaskFindReconnectTask2.getConnectWay());
                        reconnectTaskFindReconnectTask = reconnectTaskFindReconnectTask2;
                    } else {
                        reconnectTaskFindReconnectTask = reconnectTaskFindReconnectTask2;
                        bluetoothDevice = null;
                    }
                }
                JL_Log.m61889i(ReConnectHelper.TAG, "-onDiscovery- connectDev = " + ReConnectHelper.this.printBtDeviceInfo(bluetoothDevice) + ", " + reconnectTaskFindReconnectTask);
                if (bluetoothDevice != null) {
                    ReConnectHelper.this.connectBtDevice(bluetoothDevice, reconnectTaskFindReconnectTask);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onDiscoveryStatus(boolean z10, boolean z11) {
                if (ReConnectHelper.this.isReconnecting()) {
                    JL_Log.m61889i(ReConnectHelper.TAG, "-onDiscoveryStatus- bStart ： " + z11);
                    if (z11 || ReConnectHelper.this.taskState > 1) {
                        return;
                    }
                    ReConnectHelper.this.setTaskState(0);
                    ReConnectHelper.this.postReconnectTaskMsg(ReConnectHelper.DELAY);
                }
            }
        };
        this.mBluetoothEventCallback = bluetoothEventCallback;
        this.mContext = (Context) ConnectUtil.checkNotNull(context);
        BluetoothManager bluetoothManager = BluetoothManager.getInstance();
        this.mBtOp = bluetoothManager;
        bluetoothManager.registerBluetoothCallback(bluetoothEventCallback);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61813a(ReConnectHelper reConnectHelper, Message message) {
        reConnectHelper.getClass();
        switch (message.what) {
            case MSG_RECONNECT_TIMEOUT /* 39270 */:
                JL_Log.m61893w(TAG, "-MSG_RECONNECT_TIMEOUT-");
                reConnectHelper.stopReconnect();
                break;
            case MSG_RECONNECT /* 39271 */:
                JL_Log.m61889i(TAG, "-MSG_RECONNECT-");
                reConnectHelper.startReconnectTask();
                break;
            default:
                Object obj = message.obj;
                if (obj instanceof String) {
                    String str = (String) obj;
                    JL_Log.m61893w(TAG, "-Task timeout- address ： ".concat(str));
                    reConnectHelper.removeTask(str, false);
                }
                break;
        }
        return true;
    }

    private void addTask(ReconnectTask reconnectTask) {
        boolean zAdd = false;
        i = 0;
        int i10 = 0;
        zAdd = false;
        if (reconnectTask != null && !this.mTaskList.contains(reconnectTask)) {
            int taskType = reconnectTask.getTaskType();
            List<ReconnectTask> list = this.mTaskList;
            if (taskType == 1) {
                if (!list.isEmpty()) {
                    Iterator it = new ArrayList(this.mTaskList).iterator();
                    while (it.hasNext()) {
                        if (1 == ((ReconnectTask) it.next()).getTaskType()) {
                            i10++;
                        }
                    }
                }
                this.mTaskList.add(i10, reconnectTask);
                zAdd = true;
            } else {
                zAdd = list.add(reconnectTask);
            }
        }
        if (zAdd) {
            reconnectTask.setTaskId(autoIncTaskId());
            if (reconnectTask.getTaskTimeout() == 0) {
                reconnectTask.setTaskTimeout(50000);
            }
            JL_Log.m61885d(TAG, "addTask :: " + reconnectTask);
            this.mHandler.removeMessages(reconnectTask.getTaskId());
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(reconnectTask.getTaskId(), reconnectTask.getAddress()), reconnectTask.getTaskTimeout());
            setStartTime(getCurrentTime());
            this.mHandler.removeMessages(MSG_RECONNECT_TIMEOUT);
            this.mHandler.sendEmptyMessageDelayed(MSG_RECONNECT_TIMEOUT, RECONNECT_TIMEOUT);
            postReconnectTaskMsg(0L);
        }
    }

    private static int autoIncTaskId() {
        int i10 = sTaskID;
        int i11 = i10 + 1;
        sTaskID = i11;
        if (i11 >= 256) {
            sTaskID = 1;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectBtDevice(BluetoothDevice bluetoothDevice, ReconnectTask reconnectTask) {
        String str = TAG;
        JL_Log.m61885d(str, "Ready to connect device. " + bluetoothDevice + ", " + reconnectTask);
        setTaskState(2);
        stopScan();
        if (this.mBtOp.connectBtDevice(bluetoothDevice, reconnectTask.getConnectWay())) {
            return;
        }
        int connectFailCount = reconnectTask.getConnectFailCount() + 1;
        setTaskState(0);
        JL_Log.m61893w(str, "Connect device failed. Failure count = " + connectFailCount + ", limit = 2");
        if (connectFailCount >= 2) {
            removeTask(reconnectTask, false);
        } else {
            reconnectTask.setConnectFailCount(connectFailCount);
            postReconnectTaskMsg(DELAY);
        }
    }

    private void doReconnectEvent(ReconnectTask reconnectTask) {
        boolean zStartDeviceScan;
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.m61893w(TAG, "-doReconnectEvent- bluetooth is close.");
            return;
        }
        if (isTaskRunning()) {
            JL_Log.m61893w(TAG, "-doReconnectEvent- task is running.");
            return;
        }
        if (reconnectTask.getTaskType() == 2 && this.mBtOp.getConnectedDevice() != null && !this.mBtOp.getBluetoothOption().isUseMultiDevice()) {
            JL_Log.m61893w(TAG, "-doReconnectEvent- single device manager ");
            stopReconnect();
            return;
        }
        BluetoothDevice bluetoothDeviceFindSysConnectedDevice = findSysConnectedDevice(reconnectTask.address);
        String str = TAG;
        JL_Log.m61889i(str, "-doReconnectEvent- device ： " + printBtDeviceInfo(bluetoothDeviceFindSysConnectedDevice) + ", reconnectTask = " + reconnectTask);
        if (bluetoothDeviceFindSysConnectedDevice != null) {
            connectBtDevice(bluetoothDeviceFindSysConnectedDevice, reconnectTask);
            return;
        }
        if (this.mBtOp.isScanning()) {
            boolean z10 = this.mBtOp.getScanType() == 2;
            if (!z10) {
                z10 = (reconnectTask.getConnectWay() == 1 && this.mBtOp.getScanType() == 1) || (reconnectTask.getConnectWay() == 0 && this.mBtOp.getScanType() == 0);
            }
            JL_Log.m61889i(str, "-doReconnectEvent- isScanOk : " + z10);
            if (z10) {
                return;
            }
            stopScan();
            SystemClock.sleep(50L);
        }
        long nowLeftTime = getNowLeftTime();
        JL_Log.m61885d(str, "-doReconnectEvent- leftTime ： " + nowLeftTime + ", startTime : " + this.startTime);
        if (nowLeftTime >= 20000) {
            int connectWay = reconnectTask.getConnectWay();
            BluetoothManager bluetoothManager = this.mBtOp;
            if (connectWay == 1) {
                zStartDeviceScan = bluetoothManager.startDeviceScan(16000L);
                JL_Log.m61889i(str, "-doReconnectEvent- startDeviceScan ： " + zStartDeviceScan);
            } else {
                zStartDeviceScan = bluetoothManager.startBLEScan(16000L);
                JL_Log.m61889i(str, "-doReconnectEvent- startBLEScan ： " + zStartDeviceScan);
            }
        } else {
            int i10 = reconnectTask.getConnectWay() == 1 ? 0 : 2;
            zStartDeviceScan = this.mBtOp.startDeviceScan(i10, nowLeftTime);
            JL_Log.m61889i(str, "-doReconnectEvent- startDeviceScan ： " + zStartDeviceScan + ", way = " + i10);
        }
        if (zStartDeviceScan) {
            setTaskState(1);
        } else {
            postReconnectTaskMsg(DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ReconnectTask findReconnectTask(String str) {
        if (CHexConverter.checkBluetoothAddress(str) && !this.mTaskList.isEmpty()) {
            for (ReconnectTask reconnectTask : new ArrayList(this.mTaskList)) {
                if (isMatchAddress(reconnectTask.getAddress(), str)) {
                    return reconnectTask;
                }
            }
        }
        return null;
    }

    private BluetoothDevice findSysConnectedDevice(String str) {
        List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.mContext);
        if (systemConnectedBtDeviceList == null) {
            return null;
        }
        for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
            if (bluetoothDevice.getAddress().equals(str)) {
                return bluetoothDevice;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public BluetoothDevice findTargetDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage, int i10) {
        HistoryRecord historyRecord;
        BluetoothDevice remoteDevice;
        if (i10 != 0) {
            BluetoothDevice remoteDevice2 = getRemoteDevice(bleScanMessage.getEdrAddr());
            if (remoteDevice2 == null && (historyRecord = this.mBtOp.getHistoryRecord(bluetoothDevice.getAddress())) != null) {
                remoteDevice2 = getRemoteDevice(historyRecord.getConnectType() == 1 ? historyRecord.getAddress() : historyRecord.getMappedAddress());
            }
            if (remoteDevice2 != null) {
                return remoteDevice2;
            }
        } else if (ConnectUtil.isHasConnectPermission(this.mContext) && bluetoothDevice.getType() == 1) {
            HistoryRecord historyRecord2 = this.mBtOp.getHistoryRecord(bluetoothDevice.getAddress());
            if (historyRecord2 != null) {
                remoteDevice = getRemoteDevice(historyRecord2.getConnectType() == 0 ? historyRecord2.getAddress() : historyRecord2.getMappedAddress());
            } else {
                remoteDevice = null;
            }
            if (remoteDevice != null && !BluetoothUtil.deviceEquals(bluetoothDevice, remoteDevice)) {
                return remoteDevice;
            }
        }
        return bluetoothDevice;
    }

    private long getCurrentTime() {
        return System.currentTimeMillis();
    }

    private long getNowLeftTime() {
        return RECONNECT_TIMEOUT - (getCurrentTime() - this.startTime);
    }

    private BluetoothDevice getRemoteDevice(String str) {
        return BluetoothUtil.getRemoteDevice(this.mContext, str);
    }

    private boolean isMatchAddress(String str, String str2) {
        if (!CHexConverter.checkBluetoothAddress(str) || !CHexConverter.checkBluetoothAddress(str2)) {
            return false;
        }
        HistoryRecord historyRecord = this.mBtOp.getHistoryRecord(str);
        if (historyRecord == null) {
            return str.equals(str2);
        }
        return str2.equals(historyRecord.getAddress()) || str2.equals(historyRecord.getMappedAddress()) || str2.equals(historyRecord.getUpdateAddress());
    }

    private boolean isTaskRunning() {
        return this.mBtOp.isConnecting() || this.mBtOp.isScanning() || this.taskState != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postReconnectTaskMsg(long j10) {
        this.mHandler.removeMessages(MSG_RECONNECT);
        Handler handler = this.mHandler;
        if (j10 > 0) {
            handler.sendEmptyMessageDelayed(MSG_RECONNECT, j10);
        } else {
            handler.sendEmptyMessage(MSG_RECONNECT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.mContext, bluetoothDevice);
    }

    private void release() {
        setTaskState(0);
        setStartTime(0L);
        this.mHandler.removeMessages(MSG_RECONNECT_TIMEOUT);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    private void removeTask(ReconnectTask reconnectTask, boolean z10) {
        boolean zRemove = this.mTaskList.remove(reconnectTask);
        JL_Log.m61893w(TAG, "removeTask >>> " + reconnectTask + ", ret = " + zRemove + ", result = " + z10);
        if (zRemove) {
            if (reconnectTask.getCallback() != null) {
                if (z10) {
                    reconnectTask.getCallback().onSuccess(this.mBtOp.getHistoryRecord(reconnectTask.getAddress()));
                } else {
                    reconnectTask.getCallback().onFailed(9, ConnectUtil.formatString("Connect device[%s] timeout.", reconnectTask.getAddress()));
                }
            }
            this.mHandler.removeMessages(reconnectTask.getTaskId());
            if (this.mTaskList.isEmpty()) {
                stopReconnect();
            } else {
                postReconnectTaskMsg(0L);
            }
        }
    }

    private void setStartTime(long j10) {
        this.startTime = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTaskState(int i10) {
        this.taskState = i10;
    }

    private void startReconnectTask() {
        if (this.mTaskList.isEmpty() || !isReconnecting() || isTaskRunning()) {
            return;
        }
        ReconnectTask reconnectTask = this.mTaskList.get(0);
        long nowLeftTime = getNowLeftTime();
        JL_Log.m61889i(TAG, "startReconnectTask :: left = " + nowLeftTime + ", start reconnect task.");
        doReconnectEvent(reconnectTask);
    }

    private void stopScan() {
        if (this.mBtOp.isScanning()) {
            int scanType = this.mBtOp.getScanType();
            BluetoothManager bluetoothManager = this.mBtOp;
            if (scanType == 0) {
                bluetoothManager.stopBLEScan();
            } else {
                bluetoothManager.stopDeviceScan();
            }
        }
    }

    public void destroy() {
        stopReconnect();
        this.mBtOp.unregisterBluetoothCallback(this.mBluetoothEventCallback);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public boolean isReconnectDev(BluetoothDevice bluetoothDevice) {
        return (bluetoothDevice == null || findReconnectTask(bluetoothDevice.getAddress()) == null) ? false : true;
    }

    public boolean isReconnecting() {
        return this.mHandler.hasMessages(MSG_RECONNECT_TIMEOUT);
    }

    public void reconnectDevice(String str, int i10, int i11, OnHistoryRecordCallback onHistoryRecordCallback) {
        if (!CHexConverter.checkBluetoothAddress(str)) {
            if (onHistoryRecordCallback != null) {
                onHistoryRecordCallback.onFailed(1, "Address is error.");
            }
        } else {
            ReconnectTask reconnectTask = new ReconnectTask(str);
            reconnectTask.setTaskType(1);
            reconnectTask.setConnectWay(i10);
            reconnectTask.setTaskTimeout(i11);
            reconnectTask.setCallback(onHistoryRecordCallback);
            addTask(reconnectTask);
        }
    }

    public void reconnectHistory(HistoryRecord historyRecord) {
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
        addTask(new ReconnectTask(bleAddress).setConnectWay(i10).setTaskType(2));
    }

    public void stopReconnect() {
        if (!this.mTaskList.isEmpty()) {
            for (ReconnectTask reconnectTask : new ArrayList(this.mTaskList)) {
                if (reconnectTask.getCallback() != null) {
                    reconnectTask.getCallback().onFailed(0, "Reconnect task is stop.");
                }
                this.mHandler.removeMessages(reconnectTask.getTaskId());
            }
            this.mTaskList.clear();
        }
        release();
    }

    public void reconnectDevice(String str, int i10, OnHistoryRecordCallback onHistoryRecordCallback) {
        reconnectDevice(str, i10, 0, onHistoryRecordCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTask(String str, boolean z10) {
        ReconnectTask reconnectTaskFindReconnectTask = findReconnectTask(str);
        if (reconnectTaskFindReconnectTask != null) {
            removeTask(reconnectTaskFindReconnectTask, z10);
        }
    }
}

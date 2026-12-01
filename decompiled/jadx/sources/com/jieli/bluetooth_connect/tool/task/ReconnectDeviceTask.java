package com.jieli.bluetooth_connect.tool.task;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.bean.reconnect.ReconnectTask;
import com.jieli.bluetooth_connect.data.HistoryRecordDbHelper;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ReconnectDeviceTask extends TaskBase {
    private static final long DELAY = 2000;
    public static final int FAST_CONNECT_TASK_ID = 1024;
    private static final int MSG_RECONNECT_DEVICE = 41217;
    private static final int MSG_RECONNECT_DEVICE_TIMEOUT = 41216;
    public static final int RECONNECT_HISTORY_TASK_ID = 512;
    private static final int STATE_CONNECT_DEVICE = 2;
    private static final int STATE_NONE = 0;
    private static final int STATE_SCAN_DEVICE = 1;
    private final BluetoothManager btOp;
    private final BluetoothEventCallback mEventCallback;
    private final Handler uiHandler;
    private final Wrapper wrapper;

    public ReconnectDeviceTask(int i10, ReconnectTask... reconnectTaskArr) {
        super(i10, TaskBase.TASK_RECONNECT_DEVICE);
        this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.tool.task.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ReconnectDeviceTask.m61879e(this.f64379a, message);
            }
        });
        this.mEventCallback = new BluetoothEventCallback() { // from class: com.jieli.bluetooth_connect.tool.task.ReconnectDeviceTask.1
            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (ReconnectDeviceTask.this.isTaskRunning() && !z10) {
                    ReconnectDeviceTask.this.stopTask(2);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i11) {
                if (ReconnectDeviceTask.this.isTaskRunning() && bluetoothDevice != null && i11 != 1 && ReconnectDeviceTask.this.wrapper.state == 2 && BluetoothUtil.deviceEquals(ReconnectDeviceTask.this.wrapper.bluetoothDevice, bluetoothDevice)) {
                    ReconnectDeviceTask.this.wrapper.setState(0).setBluetoothDevice(null);
                    ReconnectTask reconnectTaskFindReconnectTask = ReconnectDeviceTask.this.findReconnectTask(bluetoothDevice.getAddress());
                    long currentTime = ConnectUtil.getCurrentTime();
                    if (reconnectTaskFindReconnectTask != null) {
                        long taskTimeout = reconnectTaskFindReconnectTask.getTaskTimeout() - (currentTime - reconnectTaskFindReconnectTask.getStartTime());
                        if (taskTimeout > 0) {
                            reconnectTaskFindReconnectTask.setStartTime(currentTime);
                            reconnectTaskFindReconnectTask.setTaskTimeout(taskTimeout);
                            ReconnectDeviceTask.this.uiHandler.sendMessageDelayed(ReconnectDeviceTask.this.uiHandler.obtainMessage(reconnectTaskFindReconnectTask.hashCode(), reconnectTaskFindReconnectTask.getAddress()), taskTimeout);
                        }
                    }
                    long j10 = ReconnectDeviceTask.this.wrapper.leftTime;
                    if (j10 > 0) {
                        ReconnectDeviceTask.this.wrapper.setStartTime(currentTime);
                        ReconnectDeviceTask.this.uiHandler.removeMessages(41216);
                        ReconnectDeviceTask.this.uiHandler.sendEmptyMessageDelayed(41216, j10);
                    }
                    if (i11 == 2) {
                        ReconnectDeviceTask.this.removeTask(bluetoothDevice.getAddress(), 0);
                    }
                    if (ReconnectDeviceTask.this.wrapper.taskList.isEmpty()) {
                        return;
                    }
                    ReconnectDeviceTask.this.retryReconnectDevice();
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                ReconnectTask reconnectTaskFindReconnectTask;
                if (!ReconnectDeviceTask.this.isTaskRunning() || bluetoothDevice == null || bleScanMessage == null || ReconnectDeviceTask.this.wrapper.state != 1 || (reconnectTaskFindReconnectTask = ReconnectDeviceTask.this.findReconnectTask(bluetoothDevice, bleScanMessage)) == null) {
                    return;
                }
                JL_Log.m61886d(ReconnectDeviceTask.this.tag, "onDiscovery", "device : " + ReconnectDeviceTask.this.printBtDeviceInfo(bluetoothDevice) + ", " + bleScanMessage + "\n task = " + reconnectTaskFindReconnectTask);
                ReconnectDeviceTask.this.executeConnectTask(reconnectTaskFindReconnectTask);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onDiscoveryStatus(boolean z10, boolean z11) {
                if (ReconnectDeviceTask.this.isTaskRunning() && ReconnectDeviceTask.this.wrapper.state == 1 && !z11) {
                    JL_Log.m61886d(ReconnectDeviceTask.this.tag, "onDiscoveryStatus", "ready to scan device");
                    ReconnectDeviceTask.this.uiHandler.removeMessages(ReconnectDeviceTask.MSG_RECONNECT_DEVICE);
                    ReconnectDeviceTask.this.uiHandler.sendEmptyMessageDelayed(ReconnectDeviceTask.MSG_RECONNECT_DEVICE, 500L);
                }
            }
        };
        this.btOp = BluetoothManager.getInstance();
        this.wrapper = new Wrapper(reconnectTaskArr);
    }

    private boolean checkReconnectEnv() {
        if (!BluetoothUtil.isBluetoothEnable()) {
            stopTask(2);
            return false;
        }
        List<BluetoothDevice> connectedDeviceList = this.btOp.getConnectedDeviceList();
        if (connectedDeviceList == null) {
            return true;
        }
        Iterator<BluetoothDevice> it = connectedDeviceList.iterator();
        while (it.hasNext()) {
            ReconnectTask reconnectTaskFindReconnectTask = findReconnectTask(it.next().getAddress());
            if (reconnectTaskFindReconnectTask != null) {
                removeTask(reconnectTaskFindReconnectTask.getAddress(), 0);
            }
        }
        if (this.wrapper.taskList.isEmpty()) {
            stopTask(0);
            return false;
        }
        if (getId() != 1024 || connectedDeviceList.isEmpty() || this.btOp.getBluetoothOption().isUseMultiDevice()) {
            return true;
        }
        stopTask(14);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m61879e(ReconnectDeviceTask reconnectDeviceTask, Message message) {
        reconnectDeviceTask.getClass();
        switch (message.what) {
            case 41216:
                JL_Log.m61886d(reconnectDeviceTask.tag, "MSG_RECONNECT_DEVICE_TIMEOUT", "");
                reconnectDeviceTask.stopTask(9);
                break;
            case MSG_RECONNECT_DEVICE /* 41217 */:
                JL_Log.m61886d(reconnectDeviceTask.tag, "MSG_RECONNECT_DEVICE", "");
                reconnectDeviceTask.tryToReconnectDevice();
                break;
            default:
                Object obj = message.obj;
                if (obj instanceof String) {
                    String str = (String) obj;
                    JL_Log.m61886d(reconnectDeviceTask.tag, "Task_TIMEOUT", "address : ".concat(str));
                    reconnectDeviceTask.removeTask(str, 9);
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeConnectTask(ReconnectTask reconnectTask) {
        if (!isTaskRunning() || this.wrapper.state == 2) {
            return;
        }
        long currentTime = ConnectUtil.getCurrentTime();
        BluetoothDevice remoteDevice = getRemoteDevice(reconnectTask.getAddress());
        long j10 = this.wrapper.taskTimeout - (currentTime - this.wrapper.startTime);
        this.wrapper.setState(2).setBluetoothDevice(remoteDevice).setLeftTime(j10);
        this.uiHandler.removeMessages(reconnectTask.hashCode());
        this.uiHandler.removeMessages(41216);
        this.btOp.stopScan();
        JL_Log.m61886d(this.tag, "executeConnectTask", "try to connect device. " + remoteDevice + ", way : " + BluetoothUtil.printConnectWay(reconnectTask.getConnectWay()));
        if (this.btOp.connectBtDevice(remoteDevice, reconnectTask.getConnectWay())) {
            return;
        }
        JL_Log.m61886d(this.tag, "executeConnectTask", "Failed to connect device.");
        this.wrapper.setState(0).setBluetoothDevice(null);
        long taskTimeout = reconnectTask.getTaskTimeout() - (currentTime - reconnectTask.getStartTime());
        if (taskTimeout > 0) {
            reconnectTask.setStartTime(currentTime);
            reconnectTask.setTaskTimeout(taskTimeout);
            Handler handler = this.uiHandler;
            handler.sendMessageDelayed(handler.obtainMessage(reconnectTask.hashCode(), reconnectTask.getAddress()), taskTimeout);
        }
        if (j10 > 0) {
            this.wrapper.setStartTime(currentTime);
            this.uiHandler.removeMessages(41216);
            this.uiHandler.sendEmptyMessageDelayed(41216, j10);
        }
        this.uiHandler.removeMessages(MSG_RECONNECT_DEVICE);
        this.uiHandler.sendEmptyMessage(MSG_RECONNECT_DEVICE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ReconnectTask findReconnectTask(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        if (bluetoothDevice == null) {
            return null;
        }
        String address = bluetoothDevice.getAddress();
        if (bleScanMessage == null) {
            return findReconnectTask(address);
        }
        if (!bleScanMessage.isOTA()) {
            ReconnectTask reconnectTaskFindReconnectTask = findReconnectTask(address);
            JL_Log.m61886d(this.tag, "findReconnectTask", "task : " + reconnectTaskFindReconnectTask);
            return reconnectTaskFindReconnectTask == null ? findRpaReconnectTask(bluetoothDevice, bleScanMessage) : reconnectTaskFindReconnectTask;
        }
        ReconnectTask reconnectTaskFindReconnectTask2 = findReconnectTask(bleScanMessage.getOtaBleAddress());
        if (reconnectTaskFindReconnectTask2 == null) {
            reconnectTaskFindReconnectTask2 = findReconnectTask(address);
        }
        if (reconnectTaskFindReconnectTask2 != null) {
            reconnectTaskFindReconnectTask2.setConnectWay(0);
            if (!address.equals(reconnectTaskFindReconnectTask2.getAddress())) {
                updateTaskMessage(reconnectTaskFindReconnectTask2, address, reconnectTaskFindReconnectTask2.getConnectWay());
            }
            HistoryRecord historyRecord = this.btOp.getHistoryRecord(address);
            if (historyRecord != null && !address.equals(historyRecord.getUpdateAddress())) {
                historyRecord.setUpdateAddress(address);
                this.btOp.updateHistoryRecord(historyRecord);
            }
        }
        return reconnectTaskFindReconnectTask2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004b  */
    private ReconnectTask findRpaReconnectTask(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        HistoryRecord historyRecord;
        if (bluetoothDevice == null) {
            return null;
        }
        String address = bluetoothDevice.getAddress();
        JL_Log.m61886d(this.tag, "findRpaReconnectTask", "address : " + address);
        if (bleScanMessage != null) {
            String edrAddr = bleScanMessage.getEdrAddr();
            if (CHexConverter.checkBluetoothAddress(edrAddr)) {
                historyRecord = this.btOp.getHistoryRecord(edrAddr);
                JL_Log.m61886d(this.tag, "findRpaReconnectTask", "by edr address : " + edrAddr + ", " + historyRecord);
            } else {
                historyRecord = null;
            }
        } else {
            historyRecord = null;
        }
        if (historyRecord == null) {
            List<HistoryRecord> historyRecordList = this.btOp.getHistoryRecordList();
            if (historyRecordList != null && !historyRecordList.isEmpty()) {
                for (HistoryRecord historyRecord2 : historyRecordList) {
                    if (historyRecord2.isMatchRPA(address)) {
                        historyRecord = historyRecord2;
                        break;
                    }
                }
            }
            JL_Log.m61886d(this.tag, "findRpaReconnectTask", "by irk, " + historyRecord);
        }
        if (historyRecord != null) {
            ReconnectTask reconnectTaskFindReconnectTask = findReconnectTask(historyRecord.getClassicAddress());
            JL_Log.m61886d(this.tag, "findRpaReconnectTask", "task : " + reconnectTaskFindReconnectTask);
            if (reconnectTaskFindReconnectTask != null) {
                if (historyRecord.setBleAddress(address)) {
                    HistoryRecordDbHelper.getInstance().updateHistoryRecord(historyRecord);
                }
                if (reconnectTaskFindReconnectTask.getConnectWay() == 0 && !reconnectTaskFindReconnectTask.getAddress().equals(address)) {
                    updateTaskMessage(reconnectTaskFindReconnectTask, address, reconnectTaskFindReconnectTask.getConnectWay());
                }
                return reconnectTaskFindReconnectTask;
            }
        }
        return null;
    }

    private boolean reconnectDeviceBySystem() {
        List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(getContext());
        if (systemConnectedBtDeviceList.isEmpty()) {
            return false;
        }
        ReconnectTask reconnectTask = null;
        for (ReconnectTask reconnectTask2 : this.wrapper.taskList) {
            String address = reconnectTask2.getAddress();
            HistoryRecord historyRecord = this.btOp.getHistoryRecord(address);
            String classicAddress = historyRecord == null ? null : reconnectTask2.getConnectWay() == 0 ? historyRecord.getClassicAddress() : historyRecord.getBleAddress();
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (bluetoothDevice != null) {
                    String address2 = bluetoothDevice.getAddress();
                    if (CHexConverter.checkBluetoothAddress(address2)) {
                        if (!address2.equals(address)) {
                            if (address2.equals(classicAddress)) {
                                int connectType = historyRecord.getConnectType();
                                if (!classicAddress.equals(historyRecord.getAddress())) {
                                    connectType = connectType == 0 ? 1 : 0;
                                }
                                updateTaskMessage(reconnectTask2, classicAddress, connectType);
                            }
                        }
                        reconnectTask = reconnectTask2;
                        break;
                    }
                    continue;
                }
            }
            if (reconnectTask != null) {
                break;
            }
        }
        if (reconnectTask == null) {
            return false;
        }
        JL_Log.m61886d(this.tag, "reconnectDeviceBySystem", reconnectTask.toString());
        executeConnectTask(reconnectTask);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTask(String str, int i10) {
        ReconnectTask reconnectTaskFindReconnectTask = findReconnectTask(str);
        if (reconnectTaskFindReconnectTask == null) {
            return;
        }
        JL_Log.m61886d(this.tag, "removeTask", "address : " + str + ", code = " + i10);
        if (this.wrapper.taskList.remove(reconnectTaskFindReconnectTask)) {
            OnHistoryRecordCallback callback = reconnectTaskFindReconnectTask.getCallback();
            if (callback != null) {
                if (i10 == 0) {
                    callback.onSuccess(this.btOp.getHistoryRecord(reconnectTaskFindReconnectTask.getAddress()));
                } else {
                    callback.onFailed(i10, ErrorInfo.getErrDesc(i10));
                }
            }
            this.uiHandler.removeMessages(reconnectTaskFindReconnectTask.hashCode());
        }
        if (this.wrapper.taskList.isEmpty()) {
            stopTask(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retryReconnectDevice() {
        JL_Log.m61886d(this.tag, "retryReconnectDevice", "DELAY : 2000");
        this.uiHandler.removeMessages(MSG_RECONNECT_DEVICE);
        this.uiHandler.sendEmptyMessageDelayed(MSG_RECONNECT_DEVICE, DELAY);
    }

    private boolean scanTargetDevice() {
        if (this.btOp.isScanning()) {
            JL_Log.m61886d(this.tag, "scanTargetDevice", "Searching for devices, try stopping the search.");
            return this.btOp.stopScan();
        }
        Iterator it = this.wrapper.taskList.iterator();
        byte bitValue = 0;
        while (it.hasNext()) {
            bitValue = CHexConverter.setBitValue(bitValue, ((ReconnectTask) it.next()).getConnectWay(), true);
        }
        JL_Log.m61886d(this.tag, "scanTargetDevice", ConnectUtil.formatString("scanFlag : %d(0x%X)", Byte.valueOf(bitValue), Byte.valueOf(bitValue)));
        if (bitValue == 0) {
            return false;
        }
        if (this.btOp.getBluetoothOption().getBleScanStrategy() != 0) {
            boolean zStartBLEScan = this.btOp.startBLEScan(16000);
            JL_Log.m61886d(this.tag, "scanTargetDevice", "startBLEScan : " + zStartBLEScan);
            return zStartBLEScan;
        }
        if (bitValue == 2 || bitValue == 4 || bitValue == 8 || bitValue == 6 || bitValue == 10 || bitValue == 12 || bitValue == 14) {
            boolean zStartDeviceScan = this.btOp.startDeviceScan(16000);
            JL_Log.m61886d(this.tag, "scanTargetDevice", "startDeviceScan : " + zStartDeviceScan);
            return zStartDeviceScan;
        }
        BluetoothManager bluetoothManager = this.btOp;
        if (bitValue == 1) {
            boolean zStartBLEScan2 = bluetoothManager.startBLEScan(16000);
            JL_Log.m61886d(this.tag, "scanTargetDevice", "startBLEScan : " + zStartBLEScan2);
            return zStartBLEScan2;
        }
        boolean zStartDeviceScan2 = bluetoothManager.startDeviceScan(2, 16000);
        JL_Log.m61886d(this.tag, "scanTargetDevice", "startAllDeviceScan : " + zStartDeviceScan2);
        return zStartDeviceScan2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopTask(int i10) {
        String errDesc = ErrorInfo.getErrDesc(i10);
        JL_Log.m61886d(this.tag, "stopTask", "reason : " + i10 + ", " + errDesc);
        this.btOp.stopScan();
        Iterator it = this.wrapper.taskList.iterator();
        while (it.hasNext()) {
            OnHistoryRecordCallback callback = ((ReconnectTask) it.next()).getCallback();
            if (callback != null) {
                callback.onFailed(i10, errDesc);
            }
        }
        this.wrapper.reset();
        this.uiHandler.removeCallbacksAndMessages(null);
        this.btOp.unregisterBluetoothCallback(this.mEventCallback);
        onStop(this.uiHandler, i10, errDesc);
    }

    private void tryToReconnectDevice() {
        if (isTaskRunning() && checkReconnectEnv() && this.wrapper.state != 2) {
            if (this.btOp.isConnecting()) {
                JL_Log.m61890i(this.tag, "tryToReconnectDevice", ConnectUtil.formatString("Device(%s) is connecting. Delay Reconnect task.", this.btOp.getConnectingDevice()));
                retryReconnectDevice();
                return;
            }
            this.wrapper.setState(1);
            if (reconnectDeviceBySystem() || scanTargetDevice()) {
                return;
            }
            if (!this.wrapper.isOverLimit()) {
                retryReconnectDevice();
            } else {
                JL_Log.m61894w(this.tag, "tryToReconnectDevice", "over times.");
                stopTask(14);
            }
        }
    }

    private void updateTaskMessage(ReconnectTask reconnectTask, String str, int i10) {
        if (reconnectTask == null) {
            return;
        }
        this.uiHandler.removeMessages(reconnectTask.hashCode());
        long currentTime = ConnectUtil.getCurrentTime();
        long taskTimeout = reconnectTask.getTaskTimeout() - (currentTime - reconnectTask.getStartTime());
        reconnectTask.setAddress(str).setConnectWay(i10).setStartTime(currentTime).setTaskTimeout(taskTimeout);
        if (taskTimeout > 0) {
            Handler handler = this.uiHandler;
            handler.sendMessageDelayed(handler.obtainMessage(reconnectTask.hashCode(), reconnectTask.getAddress()), taskTimeout);
        }
    }

    @Override // com.jieli.bluetooth_connect.tool.task.TaskBase
    public boolean abort() {
        if (!isTaskRunning()) {
            return false;
        }
        stopTask(13);
        return true;
    }

    @Override // com.jieli.bluetooth_connect.tool.task.TaskBase
    public void execute(TaskObserver taskObserver) {
        if (isTaskRunning()) {
            JL_Log.m61886d(this.tag, "execute", "Task in progress.");
            if (taskObserver != null) {
                taskObserver.onStop(7, ErrorInfo.getErrDesc(7));
                return;
            }
            return;
        }
        if (this.wrapper.taskList.isEmpty()) {
            JL_Log.m61886d(this.tag, "execute", "No task.");
            if (taskObserver != null) {
                taskObserver.onStop(1, ErrorInfo.getErrDesc(1));
                return;
            }
            return;
        }
        this.observer = taskObserver;
        this.btOp.registerBluetoothCallback(this.mEventCallback);
        long jMax = 30000;
        for (ReconnectTask reconnectTask : this.wrapper.taskList) {
            if (reconnectTask.getTaskTimeout() <= 0) {
                reconnectTask.setTaskTimeout(30000L);
            }
            reconnectTask.setStartTime(ConnectUtil.getCurrentTime());
            this.uiHandler.removeMessages(reconnectTask.hashCode());
            Handler handler = this.uiHandler;
            handler.sendMessageDelayed(handler.obtainMessage(reconnectTask.hashCode(), reconnectTask.getAddress()), reconnectTask.getTaskTimeout());
            jMax = Math.max(jMax, reconnectTask.getTaskTimeout());
        }
        this.wrapper.setTaskTimeout(jMax).setStartTime(ConnectUtil.getCurrentTime());
        this.uiHandler.sendEmptyMessageDelayed(41216, jMax);
        onStart(this.uiHandler);
        this.uiHandler.sendEmptyMessage(MSG_RECONNECT_DEVICE);
        JL_Log.m61886d(this.tag, "execute", "Task start.");
    }

    @Override // com.jieli.bluetooth_connect.tool.task.TaskBase
    public /* bridge */ /* synthetic */ int getId() {
        return super.getId();
    }

    @Override // com.jieli.bluetooth_connect.tool.task.TaskBase
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // com.jieli.bluetooth_connect.tool.task.TaskBase
    public boolean isTaskRunning() {
        return this.isRunning;
    }

    public static class Wrapper {
        private static final int RETRY_LIMIT = 2;
        private BluetoothDevice bluetoothDevice;
        private long leftTime;
        private int retryCount;
        private final int retryLimit;
        private long startTime;
        private int state;
        private final List<ReconnectTask> taskList;
        private long taskTimeout;

        public Wrapper(int i10, ReconnectTask[] reconnectTaskArr) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.taskList = copyOnWriteArrayList;
            this.state = 0;
            this.retryLimit = i10;
            Collections.addAll(copyOnWriteArrayList, reconnectTaskArr);
        }

        public boolean isOverLimit() {
            int i10 = this.retryCount + 1;
            this.retryCount = i10;
            return i10 > this.retryLimit;
        }

        public void reset() {
            this.taskList.clear();
            this.state = 0;
            this.startTime = 0L;
            this.taskTimeout = 0L;
            this.bluetoothDevice = null;
        }

        public Wrapper setBluetoothDevice(BluetoothDevice bluetoothDevice) {
            this.bluetoothDevice = bluetoothDevice;
            return this;
        }

        public Wrapper setLeftTime(long j10) {
            this.leftTime = j10;
            return this;
        }

        public Wrapper setStartTime(long j10) {
            this.startTime = j10;
            return this;
        }

        public Wrapper setState(int i10) {
            this.state = i10;
            return this;
        }

        public Wrapper setTaskTimeout(long j10) {
            this.taskTimeout = j10;
            return this;
        }

        public Wrapper(ReconnectTask[] reconnectTaskArr) {
            this(2, reconnectTaskArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ReconnectTask findReconnectTask(String str) {
        for (ReconnectTask reconnectTask : this.wrapper.taskList) {
            if (this.btOp.isMatchDevice(reconnectTask.getAddress(), str)) {
                return reconnectTask;
            }
        }
        return null;
    }
}

package com.jieli.bluetooth_connect.tool.task;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.data.HistoryRecordDbHelper;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class RemoveHistoryTask extends TaskBase {
    private static final long DELETE_DEVICE_TIMEOUT = 10000;
    private static final int MSG_DELETE_DEVICE_TIMEOUT = 40962;
    private static final int MSG_REMOVE_HISTORY_TIMEOUT = 40961;
    private static final int STATE_IDLE = 0;
    private static final int STATE_REMOVE_DEVICE = 1;
    private static final int STATE_REMOVE_HISTORY = 3;
    private static final int STATE_REMOVE_MAPPED_DEVICE = 2;
    private static final int STATUS_DISCONNECT_CLASSIC = 2;
    private static final int STATUS_DISCONNECT_TRANSFER = 1;
    private static final int STATUS_NONE = 0;
    private static final int STATUS_UNBOUND_DEVICE = 3;
    private final BluetoothManager btOp;
    private final BluetoothEventCallback mEventCallback;
    private final Handler uiHandler;
    private final Wrapper wrapper;

    public static class Wrapper {
        private final OnHistoryRecordCallback callback;
        private BluetoothDevice device;
        private final HistoryRecord historyRecord;
        private int removeStatus;
        private int state = 0;

        public Wrapper(HistoryRecord historyRecord, OnHistoryRecordCallback onHistoryRecordCallback) {
            this.historyRecord = historyRecord;
            this.callback = onHistoryRecordCallback;
        }

        public OnHistoryRecordCallback getCallback() {
            return this.callback;
        }

        public BluetoothDevice getDevice() {
            return this.device;
        }

        public HistoryRecord getHistoryRecord() {
            return this.historyRecord;
        }

        public int getRemoveStatus() {
            return this.removeStatus;
        }

        public int getState() {
            return this.state;
        }

        public void reset() {
            this.state = 0;
            this.removeStatus = 0;
            this.device = null;
        }

        public Wrapper setDevice(BluetoothDevice bluetoothDevice) {
            this.device = bluetoothDevice;
            return this;
        }

        public Wrapper setRemoveStatus(int i10) {
            this.removeStatus = i10;
            return this;
        }

        public Wrapper setState(int i10) {
            this.state = i10;
            return this;
        }

        public String toString() {
            return "Wrapper{historyRecord=" + this.historyRecord + ", callback=" + this.callback + ", state=" + this.state + ", removeStatus=" + this.removeStatus + ", device=" + this.device + '}';
        }
    }

    public RemoveHistoryTask(int i10, HistoryRecord historyRecord, OnHistoryRecordCallback onHistoryRecordCallback) {
        super(i10, TaskBase.TASK_REMOVE_HISTORY);
        this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.tool.task.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return RemoveHistoryTask.m61880e(this.f64380a, message);
            }
        });
        this.mEventCallback = new BluetoothEventCallback() { // from class: com.jieli.bluetooth_connect.tool.task.RemoveHistoryTask.1
            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (RemoveHistoryTask.this.isTaskRunning() && !z10) {
                    RemoveHistoryTask.this.wrapper.setState(3);
                    RemoveHistoryTask.this.removeHistory(2);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onBondStatus(BluetoothDevice bluetoothDevice, int i11) {
                if (RemoveHistoryTask.this.isTaskRunning() && BluetoothUtil.deviceEquals(bluetoothDevice, RemoveHistoryTask.this.wrapper.getDevice()) && i11 != 11) {
                    RemoveHistoryTask.this.nextRemoveStatus(bluetoothDevice);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onBtDeviceConnectStatus(BluetoothDevice bluetoothDevice, int i11) {
                if (RemoveHistoryTask.this.isTaskRunning() && BluetoothUtil.deviceEquals(bluetoothDevice, RemoveHistoryTask.this.wrapper.getDevice()) && i11 != 1) {
                    RemoveHistoryTask.this.nextRemoveStatus(bluetoothDevice);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i11) {
                if (RemoveHistoryTask.this.isTaskRunning() && BluetoothUtil.deviceEquals(bluetoothDevice, RemoveHistoryTask.this.wrapper.getDevice()) && i11 != 1) {
                    RemoveHistoryTask.this.nextRemoveStatus(bluetoothDevice);
                }
            }
        };
        this.wrapper = new Wrapper(historyRecord, onHistoryRecordCallback);
        this.btOp = BluetoothManager.getInstance();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m61880e(RemoveHistoryTask removeHistoryTask, Message message) {
        removeHistoryTask.getClass();
        int i10 = message.what;
        if (MSG_REMOVE_HISTORY_TIMEOUT == i10) {
            JL_Log.m61894w(removeHistoryTask.tag, "MSG_REMOVE_HISTORY_TIMEOUT", "");
            removeHistoryTask.stopTask(9);
            return true;
        }
        if (MSG_DELETE_DEVICE_TIMEOUT != i10) {
            return true;
        }
        Object obj = message.obj;
        if (!(obj instanceof BluetoothDevice)) {
            return true;
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
        JL_Log.m61886d(removeHistoryTask.tag, "MSG_DELETE_DEVICE_TIMEOUT", "device : " + bluetoothDevice);
        removeHistoryTask.nextRemoveStatus(bluetoothDevice);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nextRemoveStatus(BluetoothDevice bluetoothDevice) {
        this.wrapper.setRemoveStatus((this.wrapper.getRemoveStatus() + 1) % 4).setDevice(null);
        int removeStatus = this.wrapper.getRemoveStatus();
        JL_Log.m61886d(this.tag, "nextRemoveStatus", "removeStatus : " + printState(removeStatus));
        this.uiHandler.removeMessages(MSG_DELETE_DEVICE_TIMEOUT);
        if (removeStatus == 1) {
            if (!this.btOp.isConnectedDevice(bluetoothDevice)) {
                nextRemoveStatus(bluetoothDevice);
                return;
            }
            Handler handler = this.uiHandler;
            handler.sendMessageDelayed(handler.obtainMessage(MSG_DELETE_DEVICE_TIMEOUT, bluetoothDevice), DELETE_DEVICE_TIMEOUT);
            this.wrapper.setDevice(bluetoothDevice);
            this.btOp.disconnectBtDevice(bluetoothDevice);
            return;
        }
        if (removeStatus == 2) {
            if (this.btOp.isConnectedByProfile(bluetoothDevice) == 2) {
                Handler handler2 = this.uiHandler;
                handler2.sendMessageDelayed(handler2.obtainMessage(MSG_DELETE_DEVICE_TIMEOUT, bluetoothDevice), DELETE_DEVICE_TIMEOUT);
                this.wrapper.setDevice(bluetoothDevice);
                if (this.btOp.disconnectByProfiles(bluetoothDevice)) {
                    return;
                }
            }
            nextRemoveStatus(bluetoothDevice);
            return;
        }
        if (removeStatus != 3) {
            nextState(0);
            return;
        }
        if (this.btOp.isPaired(bluetoothDevice)) {
            Handler handler3 = this.uiHandler;
            handler3.sendMessageDelayed(handler3.obtainMessage(MSG_DELETE_DEVICE_TIMEOUT, bluetoothDevice), DELETE_DEVICE_TIMEOUT);
            this.wrapper.setDevice(bluetoothDevice);
            if (this.btOp.tryToUnPair(bluetoothDevice)) {
                return;
            }
        }
        nextRemoveStatus(bluetoothDevice);
    }

    private void nextState(int i10) {
        HistoryRecord historyRecord = this.wrapper.getHistoryRecord();
        this.wrapper.setState((this.wrapper.getState() + 1) % 4);
        int state = this.wrapper.getState();
        JL_Log.m61886d(this.tag, "nextState", "state : " + printRemoveState(state) + ", reason : " + i10);
        if (state == 1) {
            BluetoothDevice remoteDevice = getRemoteDevice(historyRecord.getAddress());
            if (remoteDevice == null) {
                nextState(i10);
                return;
            } else {
                this.wrapper.setRemoveStatus(0);
                nextRemoveStatus(remoteDevice);
                return;
            }
        }
        if (state != 2) {
            if (state != 3) {
                stopTask(i10);
                return;
            } else {
                removeHistory(0);
                return;
            }
        }
        if (historyRecord.getAddress().equals(historyRecord.getMappedAddress())) {
            JL_Log.m61886d(this.tag, "nextState", "Same address, skip processing");
            nextState(i10);
            return;
        }
        BluetoothDevice remoteDevice2 = getRemoteDevice(historyRecord.getMappedAddress());
        if (remoteDevice2 == null) {
            nextState(i10);
        } else {
            this.wrapper.setRemoveStatus(0);
            nextRemoveStatus(remoteDevice2);
        }
    }

    private static String printRemoveState(int i10) {
        if (i10 == 0) {
            return "STATE_IDLE(0)";
        }
        if (i10 == 1) {
            return "STATE_REMOVE_DEVICE(1)";
        }
        if (i10 != 2) {
            return i10 != 3 ? ConnectUtil.formatString("Unknown State(%d)", Integer.valueOf(i10)) : "STATE_REMOVE_HISTORY(3)";
        }
        return "STATE_REMOVE_MAPPED_DEVICE(2)";
    }

    private static String printState(int i10) {
        if (i10 == 0) {
            return "STATUS_NONE(0)";
        }
        if (i10 == 1) {
            return "STATUS_DISCONNECT_TRANSFER(1)";
        }
        if (i10 != 2) {
            return i10 != 3 ? ConnectUtil.formatString("Unknown State(%d)", Integer.valueOf(i10)) : "STATUS_UNBOUND_DEVICE(3)";
        }
        return "STATUS_DISCONNECT_CLASSIC(2)";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeHistory(int i10) {
        if (this.wrapper.state != 3) {
            return;
        }
        HistoryRecord historyRecord = this.wrapper.getHistoryRecord();
        HistoryRecordDbHelper.getInstance().deleteHistoryRecord(historyRecord);
        OnHistoryRecordCallback onHistoryRecordCallback = this.wrapper.callback;
        if (onHistoryRecordCallback != null) {
            onHistoryRecordCallback.onSuccess(historyRecord);
        }
        nextState(i10);
    }

    private void stopTask(int i10) {
        String errDesc = ErrorInfo.getErrDesc(i10);
        JL_Log.m61886d(this.tag, "stopTask", "reason : " + i10 + ", " + errDesc);
        OnHistoryRecordCallback onHistoryRecordCallback = this.wrapper.callback;
        if (onHistoryRecordCallback != null && i10 != 0) {
            onHistoryRecordCallback.onFailed(i10, errDesc);
        }
        this.wrapper.reset();
        this.btOp.unregisterBluetoothCallback(this.mEventCallback);
        Handler handler = this.uiHandler;
        if (i10 == 13) {
            onCancel(handler, 0);
        } else {
            onStop(handler, i10, errDesc);
        }
        this.uiHandler.removeMessages(MSG_DELETE_DEVICE_TIMEOUT);
        this.uiHandler.removeMessages(MSG_REMOVE_HISTORY_TIMEOUT);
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
        if (!isTaskRunning()) {
            this.observer = taskObserver;
            this.btOp.registerBluetoothCallback(this.mEventCallback);
            this.uiHandler.sendEmptyMessageDelayed(MSG_REMOVE_HISTORY_TIMEOUT, 30000L);
            onStart(this.uiHandler);
            nextState(0);
            return;
        }
        JL_Log.m61886d(this.tag, "execute", "Task in progress.");
        if (taskObserver != null) {
            taskObserver.onStop(7, ErrorInfo.getErrDesc(7));
        }
        OnHistoryRecordCallback onHistoryRecordCallback = this.wrapper.callback;
        if (onHistoryRecordCallback != null) {
            onHistoryRecordCallback.onFailed(7, ErrorInfo.getErrDesc(7));
        }
        this.wrapper.reset();
    }

    public HistoryRecord getHistoryRecord() {
        return this.wrapper.getHistoryRecord();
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
}

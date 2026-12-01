package com.jieli.bluetooth_connect.tool.ble;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.jieli.bluetooth_connect.bean.ble.BleSendTask;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBle;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import com.jieli.bluetooth_connect.tool.ble.SendBleDataThread;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class SendBleDataThread extends Thread {
    private static final long CHECK_INTERVAL = 50;
    private static final int MSG_CHECK_QUEUE = 26433;
    private static final String TAG = "SendBleDataThread";
    private final IBluetoothBle bleOp;
    private volatile boolean isLocked;
    private volatile boolean isQueueEmpty;
    private volatile boolean isRunning;
    private volatile boolean isWaitingForResult;
    private final OnThreadStateListener listener;
    private volatile BleSendTask mCurrentTask;
    private final LinkedBlockingQueue<BleSendTask> taskQueue;
    private final Handler uiHandler;

    public SendBleDataThread(IBluetoothBle iBluetoothBle, OnThreadStateListener onThreadStateListener) {
        super(TAG);
        this.taskQueue = new LinkedBlockingQueue<>();
        this.isRunning = false;
        this.isLocked = false;
        this.isQueueEmpty = true;
        this.isWaitingForResult = false;
        this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: uh.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return SendBleDataThread.m61815b(this.f96759a, message);
            }
        });
        this.bleOp = iBluetoothBle;
        this.listener = onThreadStateListener;
    }

    private boolean addTask(BleSendTask bleSendTask) {
        boolean z10;
        if (!this.isRunning) {
            return false;
        }
        synchronized (this.taskQueue) {
            try {
                this.taskQueue.put(bleSendTask);
                z10 = true;
            } catch (InterruptedException e10) {
                e10.printStackTrace();
                z10 = false;
            }
            logMsg("addTask", "result : " + z10 + ", " + bleSendTask + "\n size : " + this.taskQueue.size() + ", isQueueEmpty : " + this.isQueueEmpty + ", isWaitingForResult : " + this.isWaitingForResult);
            if (z10 && this.isQueueEmpty && !this.isWaitingForResult) {
                this.isQueueEmpty = false;
                tryToUnlock();
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m61815b(SendBleDataThread sendBleDataThread, Message message) {
        sendBleDataThread.getClass();
        if (MSG_CHECK_QUEUE != message.what || !sendBleDataThread.isLocked || sendBleDataThread.taskQueue.isEmpty()) {
            return true;
        }
        JL_Log.m61886d(TAG, "MSG_CHECK_QUEUE", "size ---> " + sendBleDataThread.taskQueue.size());
        sendBleDataThread.tryToUnlock();
        return true;
    }

    private void callbackResult(final BleSendTask bleSendTask, final boolean z10) {
        final OnWriteDataCallback callback;
        if (bleSendTask == null || bleSendTask.getCallback() == null || (callback = bleSendTask.getCallback()) == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: uh.a
            @Override // java.lang.Runnable
            public final void run() {
                OnWriteDataCallback onWriteDataCallback = callback;
                BleSendTask bleSendTask2 = bleSendTask;
                onWriteDataCallback.onBleResult(bleSendTask2.getDevice(), bleSendTask2.getServiceUUID(), bleSendTask2.getCharacteristicUUID(), z10, bleSendTask2.getData());
            }
        };
        if (BluetoothConstant.IS_CALLBACK_IN_MAIN) {
            this.uiHandler.post(runnable);
        } else {
            runnable.run();
        }
    }

    private boolean handleTask(BleSendTask bleSendTask) throws InterruptedException {
        if (bleSendTask == null) {
            return true;
        }
        this.mCurrentTask = bleSendTask;
        logMsg("handleTask", "" + bleSendTask);
        this.mCurrentTask.setStatus(BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED);
        this.isWaitingForResult = this.bleOp.writeDataByBleSync(this.mCurrentTask.getSendParam());
        logMsg("handleTask", "writeDataByBleSync : " + this.isWaitingForResult);
        if (this.isWaitingForResult && this.mCurrentTask.getStatus() == 257) {
            lock(6000L);
        }
        int status = this.mCurrentTask.getStatus();
        StringBuilder sb2 = new StringBuilder("send data status : ");
        sb2.append(status);
        sb2.append(", ");
        sb2.append(status == 0 ? "success" : "fail");
        logMsg("handleTask", sb2.toString());
        BleSendTask bleSendTask2 = this.mCurrentTask;
        if (status == 0) {
            callbackResult(bleSendTask2, true);
        } else {
            if (!bleSendTask2.isSendFailedOverLimit()) {
                Thread.sleep(10L);
                return false;
            }
            callbackResult(this.mCurrentTask, false);
        }
        return true;
    }

    private void lock(long j10) {
        synchronized (this.taskQueue) {
            if (this.isLocked) {
                return;
            }
            try {
                logMsg("lock", "try to lock, timeout = " + j10);
                if (j10 > 0) {
                    this.isLocked = true;
                    this.taskQueue.wait(j10);
                } else if (!this.taskQueue.isEmpty()) {
                    JL_Log.m61886d(TAG, "lock", "Continue working because the task queue is not empty");
                    return;
                } else {
                    this.isLocked = true;
                    this.taskQueue.wait();
                }
            } catch (InterruptedException e10) {
                JL_Log.m61894w(TAG, "lock", "occurred exception : " + e10.getMessage());
            }
            this.isLocked = false;
            logMsg("lock", "release lock.");
        }
    }

    private void logMsg(String str, String str2) {
        if (BluetoothConstant.IS_LOG_BLE_SEND) {
            JL_Log.m61886d(TAG, str, str2);
        }
    }

    private void tryToUnlock() {
        boolean zUnlock = unlock();
        logMsg("tryToUnlock", "unlock : " + zUnlock);
        if (zUnlock) {
            return;
        }
        this.uiHandler.removeMessages(MSG_CHECK_QUEUE);
        this.uiHandler.sendEmptyMessageDelayed(MSG_CHECK_QUEUE, CHECK_INTERVAL);
    }

    private boolean unlock() {
        synchronized (this.taskQueue) {
            logMsg("unlock", "isLocked : " + this.isLocked);
            if (!this.isLocked) {
                return false;
            }
            try {
                logMsg("unlock", "try to unlock");
                this.taskQueue.notifyAll();
                this.uiHandler.removeMessages(MSG_CHECK_QUEUE);
                return true;
            } catch (Exception e10) {
                JL_Log.m61894w(TAG, "unlock", "occurred exception : " + e10.getMessage());
                return false;
            }
        }
    }

    public boolean addSendTask(BleSendTask bleSendTask) {
        int mtu;
        if (!this.isRunning) {
            return false;
        }
        byte[] data = bleSendTask.getData();
        if (data.length == 0 || (mtu = bleSendTask.getMtu()) <= 0) {
            return false;
        }
        int i10 = 0;
        while (i10 < data.length) {
            int iMin = Math.min(data.length - i10, mtu);
            byte[] bArr = new byte[iMin];
            System.arraycopy(data, i10, bArr, 0, iMin);
            if (!addTask(new BleSendTask(bleSendTask.getDevice(), bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), mtu, bleSendTask.getWriteType(), bArr, bleSendTask.getCallback()))) {
                JL_Log.m61890i(TAG, "addSendTask", ConnectUtil.formatString("loss data, data = [ %s ]", CHexConverter.byte2HexStr(bArr)));
                return false;
            }
            i10 += iMin;
        }
        return true;
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JL_Log.m61886d(TAG, "run", "start");
        this.listener.onStart(getId(), getName());
        while (this.isRunning) {
            this.mCurrentTask = null;
            this.isWaitingForResult = false;
            this.isQueueEmpty = this.taskQueue.isEmpty();
            if (this.isQueueEmpty) {
                JL_Log.m61886d(TAG, "run", "queue is empty, so waiting for data");
                lock(0L);
            } else {
                try {
                    if (handleTask(this.taskQueue.peek())) {
                        this.taskQueue.poll();
                    }
                } catch (InterruptedException e10) {
                    JL_Log.m61894w(TAG, "run", "exception : " + e10.getMessage());
                }
            }
        }
        this.isRunning = false;
        this.isLocked = false;
        this.isWaitingForResult = false;
        this.taskQueue.clear();
        this.isQueueEmpty = true;
        this.uiHandler.removeCallbacksAndMessages(null);
        this.listener.onEnd(getId(), getName());
        JL_Log.m61886d(TAG, "run", "exit");
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.isRunning = true;
        super.start();
    }

    public synchronized void stopThread() {
        JL_Log.m61886d(TAG, "stopThread", "");
        this.isRunning = false;
        tryToUnlock();
    }

    public void wakeupSendThread(BleSendTask bleSendTask) {
        BleSendTask bleSendTask2;
        if (!this.isRunning || bleSendTask == null || (bleSendTask2 = this.mCurrentTask) == null || !bleSendTask2.equals(bleSendTask)) {
            return;
        }
        bleSendTask.setCallback(bleSendTask2.getCallback());
        this.mCurrentTask = bleSendTask;
        logMsg("wakeupSendThread", "status = " + bleSendTask.getStatus());
        tryToUnlock();
    }
}

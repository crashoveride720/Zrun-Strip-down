package com.jieli.bluetooth_connect.tool.bound;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.interfaces.IBluetoothPair;
import com.jieli.bluetooth_connect.interfaces.callback.ResultCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceBoundThread extends Thread {
    private static final int MSG_BOUND_TASK_TIMEOUT = 8193;
    private static final String TAG = "DeviceBoundThread";
    private final IBluetoothPair btPair;
    private volatile boolean isLock;
    private volatile boolean isRunning;
    private final OnThreadStateListener listener;
    private volatile BoundTask task;
    private final LinkedBlockingQueue<BoundTask> taskQueue;
    private final Handler uiHandler;

    public DeviceBoundThread(IBluetoothPair iBluetoothPair, OnThreadStateListener onThreadStateListener) {
        super(TAG);
        this.taskQueue = new LinkedBlockingQueue<>();
        this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.tool.bound.DeviceBoundThread.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (8193 != message.what) {
                    return true;
                }
                Object obj = message.obj;
                if (!(obj instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                if (DeviceBoundThread.this.task == null || !BluetoothUtil.deviceEquals(bluetoothDevice, DeviceBoundThread.this.task.getDevice())) {
                    return true;
                }
                ResultCallback<BluetoothDevice> callback = DeviceBoundThread.this.task.getCallback();
                if (callback != null) {
                    callback.onFail(4, ErrorInfo.getErrDesc(4));
                }
                DeviceBoundThread.this.unlock();
                return true;
            }
        });
        this.btPair = iBluetoothPair;
        this.listener = onThreadStateListener;
    }

    private void lock(long j10) {
        synchronized (this.taskQueue) {
            if (this.isLock) {
                return;
            }
            try {
                this.isLock = true;
                LinkedBlockingQueue<BoundTask> linkedBlockingQueue = this.taskQueue;
                if (j10 > 0) {
                    linkedBlockingQueue.wait(j10);
                } else {
                    linkedBlockingQueue.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.isLock = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlock() {
        synchronized (this.taskQueue) {
            if (this.isLock) {
                try {
                    this.taskQueue.notifyAll();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.isLock = false;
                }
            }
        }
    }

    public boolean addTask(BoundTask boundTask) {
        boolean z10 = false;
        if (boundTask == null) {
            return false;
        }
        try {
            this.taskQueue.put(boundTask);
            z10 = true;
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        if (z10 && this.task == null) {
            unlock();
        }
        return z10;
    }

    public BluetoothDevice getTaskDevice() {
        if (this.task == null) {
            return null;
        }
        return this.task.getDevice();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.isRunning = true;
        JL_Log.m61886d(TAG, TAG, "start.");
        OnThreadStateListener onThreadStateListener = this.listener;
        if (onThreadStateListener != null) {
            onThreadStateListener.onStart(getId(), TAG);
        }
        synchronized (this.taskQueue) {
            while (this.isRunning) {
                try {
                    this.task = null;
                    if (this.taskQueue.isEmpty()) {
                        lock(0L);
                    } else {
                        this.task = this.taskQueue.poll();
                        if (this.task != null) {
                            BluetoothDevice device = this.task.getDevice();
                            int op2 = this.task.getOp();
                            IBluetoothPair iBluetoothPair = this.btPair;
                            boolean zPair = op2 == 0 ? iBluetoothPair.pair(device, this.task.getPairWay()) : iBluetoothPair.unPair(device);
                            JL_Log.m61886d(TAG, TAG, this.task + ",\n result : " + zPair);
                            BoundTask boundTask = this.task;
                            if (zPair) {
                                long timeout = boundTask.getTimeout();
                                if (timeout > 0) {
                                    this.uiHandler.removeMessages(8193);
                                    Handler handler = this.uiHandler;
                                    handler.sendMessageDelayed(handler.obtainMessage(8193, device), timeout);
                                    lock(timeout);
                                }
                            } else {
                                ResultCallback<BluetoothDevice> callback = boundTask.getCallback();
                                if (callback != null) {
                                    callback.onFail(6, device.getAddress());
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.taskQueue.clear();
        this.uiHandler.removeCallbacksAndMessages(null);
        OnThreadStateListener onThreadStateListener2 = this.listener;
        if (onThreadStateListener2 != null) {
            onThreadStateListener2.onEnd(getId(), TAG);
        }
        JL_Log.m61886d(TAG, TAG, "end.");
    }

    public synchronized void stopThread() {
        JL_Log.m61886d(TAG, "stopThread", "");
        this.isRunning = false;
        unlock();
    }

    public void wakeup(BluetoothDevice bluetoothDevice, int i10) {
        if (this.task != null && BluetoothUtil.deviceEquals(bluetoothDevice, this.task.getDevice())) {
            this.uiHandler.removeMessages(8193);
            ResultCallback<BluetoothDevice> callback = this.task.getCallback();
            if (callback != null) {
                int i11 = 3;
                if (this.task.getOp() != 0 ? i10 == 10 : i10 == 12) {
                    i11 = 0;
                }
                if (i11 == 0) {
                    callback.onSuccess(bluetoothDevice);
                } else {
                    callback.onFail(i11, ErrorInfo.getErrDesc(i11));
                }
            }
            unlock();
        }
    }
}

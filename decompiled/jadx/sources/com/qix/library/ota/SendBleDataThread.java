package com.qix.library.ota;

import android.bluetooth.BluetoothGatt;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.qix.library.ota.interfaces.IBleOp;
import com.qix.library.ota.interfaces.OnThreadStateListener;
import com.qix.library.ota.interfaces.OnWriteDataCallback;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public class SendBleDataThread extends Thread {
    private static final String TAG = "SendBleDataThread";
    private volatile boolean isDataSend;
    private volatile boolean isThreadWaiting;
    private volatile boolean isWaitingForCallback;
    private final IBleOp mBleManager;
    private BleSendTask mCurrentTask;
    private final OnThreadStateListener mListener;
    private final LinkedBlockingQueue<BleSendTask> mQueue;
    private volatile int retryNum;

    public static class BleSendTask {
        private UUID characteristicUUID;
        private byte[] data;
        private OnWriteDataCallback mCallback;
        private BluetoothGatt mGatt;
        private UUID serviceUUID;
        private int status = -1;

        public BleSendTask(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
            this.mGatt = bluetoothGatt;
            this.serviceUUID = uuid;
            this.characteristicUUID = uuid2;
            this.data = bArr;
            this.mCallback = onWriteDataCallback;
        }

        public boolean equals(Object obj) {
            if (obj instanceof BleSendTask) {
                BleSendTask bleSendTask = (BleSendTask) obj;
                BluetoothGatt bluetoothGatt = this.mGatt;
                if (bluetoothGatt != null && this.serviceUUID != null && this.characteristicUUID != null && bluetoothGatt.equals(bleSendTask.getBleGatt()) && this.serviceUUID.equals(bleSendTask.getServiceUUID()) && this.characteristicUUID.equals(bleSendTask.getCharacteristicUUID())) {
                    return true;
                }
            }
            return false;
        }

        public BluetoothGatt getBleGatt() {
            return this.mGatt;
        }

        public OnWriteDataCallback getCallback() {
            return this.mCallback;
        }

        public UUID getCharacteristicUUID() {
            return this.characteristicUUID;
        }

        public byte[] getData() {
            return this.data;
        }

        public UUID getServiceUUID() {
            return this.serviceUUID;
        }

        public int getStatus() {
            return this.status;
        }

        public int hashCode() {
            BluetoothGatt bluetoothGatt = this.mGatt;
            return (bluetoothGatt == null || this.serviceUUID == null || this.characteristicUUID == null) ? super.hashCode() : bluetoothGatt.hashCode() + this.serviceUUID.hashCode() + this.characteristicUUID.hashCode();
        }

        public void setCallback(OnWriteDataCallback onWriteDataCallback) {
            this.mCallback = onWriteDataCallback;
        }

        public void setCharacteristicUUID(UUID uuid) {
            this.characteristicUUID = uuid;
        }

        public void setData(byte[] bArr) {
            this.data = bArr;
        }

        public void setDevice(BluetoothGatt bluetoothGatt) {
            this.mGatt = bluetoothGatt;
        }

        public void setServiceUUID(UUID uuid) {
            this.serviceUUID = uuid;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public String toString() {
            return "BleSendTask{mGatt=" + this.mGatt + ", serviceUUID=" + this.serviceUUID + ", characteristicUUID=" + this.characteristicUUID + ", data=" + Arrays.toString(this.data) + ", status=" + this.status + ", mCallback=" + this.mCallback + '}';
        }
    }

    public SendBleDataThread(IBleOp iBleOp, OnThreadStateListener onThreadStateListener) {
        super(TAG);
        this.mQueue = new LinkedBlockingQueue<>();
        this.isDataSend = false;
        this.isThreadWaiting = false;
        this.isWaitingForCallback = false;
        this.retryNum = 0;
        this.mBleManager = iBleOp;
        this.mListener = onThreadStateListener;
    }

    private boolean addSendData(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        boolean z10;
        if (!this.isDataSend) {
            return false;
        }
        try {
            this.mQueue.put(new BleSendTask(bluetoothGatt, uuid, uuid2, bArr, onWriteDataCallback));
            z10 = true;
        } catch (InterruptedException e10) {
            e10.printStackTrace();
            z10 = false;
        }
        if (z10 && this.isThreadWaiting && !this.isWaitingForCallback) {
            this.isThreadWaiting = false;
            synchronized (this.mQueue) {
                this.mQueue.notify();
            }
        }
        return z10;
    }

    private void callbackResult(BleSendTask bleSendTask, boolean z10) {
        if (bleSendTask == null || bleSendTask.getCallback() == null) {
            JL_Log.m62337i(TAG, "getCallback is null.");
        } else {
            if (bleSendTask.getBleGatt() == null) {
                return;
            }
            bleSendTask.getCallback().onBleResult(bleSendTask.getBleGatt().getDevice(), bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), z10, bleSendTask.getData());
        }
    }

    public boolean addSendTask(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        IBleOp iBleOp = this.mBleManager;
        if (iBleOp == null || bluetoothGatt == null || uuid == null || uuid2 == null || bArr == null || bArr.length == 0) {
            return false;
        }
        int bleMtu = iBleOp.getBleMtu();
        JL_Log.m62333d(TAG, "addSendTask : " + bleMtu);
        int length = bArr.length;
        int i10 = length / bleMtu;
        boolean zAddSendData = false;
        int i11 = 0;
        while (i11 < i10) {
            byte[] bArr2 = new byte[bleMtu];
            System.arraycopy(bArr, i11 * bleMtu, bArr2, 0, bleMtu);
            i11++;
            zAddSendData = addSendData(bluetoothGatt, uuid, uuid2, bArr2, onWriteDataCallback);
        }
        int i12 = length % bleMtu;
        if (i12 == 0) {
            return zAddSendData;
        }
        byte[] bArr3 = new byte[i12];
        System.arraycopy(bArr, length - i12, bArr3, 0, i12);
        return addSendData(bluetoothGatt, uuid, uuid2, bArr3, onWriteDataCallback);
    }

    public boolean isRunning() {
        return this.isDataSend;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JL_Log.m62333d(TAG, "send ble data thread is started.");
        OnThreadStateListener onThreadStateListener = this.mListener;
        if (onThreadStateListener != null) {
            onThreadStateListener.onStart(getId(), getName());
        }
        if (this.mBleManager != null) {
            synchronized (this.mQueue) {
                while (this.isDataSend) {
                    this.mCurrentTask = null;
                    this.isThreadWaiting = false;
                    this.isWaitingForCallback = false;
                    if (this.mQueue.isEmpty()) {
                        this.isThreadWaiting = true;
                        JL_Log.m62333d(TAG, "queue is empty, so waiting for data");
                        try {
                            this.mQueue.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        BleSendTask bleSendTaskPeek = this.mQueue.peek();
                        this.mCurrentTask = bleSendTaskPeek;
                        if (bleSendTaskPeek != null) {
                            this.isWaitingForCallback = this.mBleManager.writeDataByBle(bleSendTaskPeek.mGatt, this.mCurrentTask.getServiceUUID(), this.mCurrentTask.getCharacteristicUUID(), this.mCurrentTask.getData());
                            if (this.isWaitingForCallback) {
                                try {
                                    this.mQueue.wait(8000L);
                                } catch (InterruptedException e11) {
                                    e11.printStackTrace();
                                }
                            } else {
                                this.mCurrentTask.setStatus(-1);
                            }
                            JL_Log.m62333d(TAG, "data send ret :" + this.mCurrentTask.getStatus());
                            if (this.mCurrentTask.getStatus() != 0) {
                                this.retryNum++;
                                int i10 = this.retryNum;
                                BleSendTask bleSendTask = this.mCurrentTask;
                                if (i10 >= 3) {
                                    callbackResult(bleSendTask, false);
                                    this.mQueue.clear();
                                } else if (bleSendTask.getStatus() != -1) {
                                    this.mCurrentTask.setStatus(-1);
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            } else {
                                callbackResult(this.mCurrentTask, true);
                            }
                        }
                        this.retryNum = 0;
                        if (!this.mQueue.isEmpty()) {
                            this.mQueue.poll();
                        }
                    }
                }
            }
            this.isWaitingForCallback = false;
            this.isThreadWaiting = false;
            this.mQueue.clear();
            OnThreadStateListener onThreadStateListener2 = this.mListener;
            if (onThreadStateListener2 != null) {
                onThreadStateListener2.onEnd(getId(), getName());
            }
            JL_Log.m62333d(TAG, "send ble data thread exit.");
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.isDataSend = true;
        super.start();
    }

    public synchronized void stopThread() {
        this.isDataSend = false;
        wakeupSendThread(null);
    }

    public void wakeupSendThread(BleSendTask bleSendTask) {
        BleSendTask bleSendTask2;
        if (bleSendTask == null || ((bleSendTask2 = this.mCurrentTask) != null && bleSendTask2.equals(bleSendTask))) {
            if (bleSendTask != null) {
                bleSendTask.setCallback(this.mCurrentTask.getCallback());
                this.mCurrentTask = bleSendTask;
            }
            synchronized (this.mQueue) {
                try {
                    boolean z10 = this.isThreadWaiting;
                    boolean z11 = this.isWaitingForCallback;
                    if (z10) {
                        LinkedBlockingQueue<BleSendTask> linkedBlockingQueue = this.mQueue;
                        if (z11) {
                            linkedBlockingQueue.notifyAll();
                        } else {
                            linkedBlockingQueue.notify();
                        }
                    } else if (z11) {
                        this.mQueue.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}

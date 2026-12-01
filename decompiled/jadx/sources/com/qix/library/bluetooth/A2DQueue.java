package com.qix.library.bluetooth;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.qix.library.utils.ALog;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public class A2DQueue {
    private static final String TAG = "[SendCommandQueue]";
    private static final int WRITE_REFUSED_RECONNECT_THRESHOLD = 6;
    private static final long WRITE_REFUSED_RETRY_MS = 300;
    private static final long WRITE_WATCHDOG_MS = 2000;
    private BLEBluetooth bleBluetooth;
    private boolean isWriteing;
    private A2DOperation pendingRetry;
    private final Runnable refusedRetry;
    private final WatchdogScheduler watchdogScheduler;
    private final Queue<A2DOperation> writeQueue;
    private int writeRefusedCount;
    private final Runnable writeWatchdog;

    public static final class HandlerWatchdogScheduler implements WatchdogScheduler {
        private final Handler handler = new Handler(Looper.getMainLooper());

        @Override // com.qix.library.bluetooth.A2DQueue.WatchdogScheduler
        public void postDelayed(Runnable runnable, long j10) {
            this.handler.postDelayed(runnable, j10);
        }

        @Override // com.qix.library.bluetooth.A2DQueue.WatchdogScheduler
        public void removeCallbacks(Runnable runnable) {
            this.handler.removeCallbacks(runnable);
        }
    }

    public interface WatchdogScheduler {
        void postDelayed(Runnable runnable, long j10);

        void removeCallbacks(Runnable runnable);
    }

    public A2DQueue(BLEBluetooth bLEBluetooth, WatchdogScheduler watchdogScheduler) {
        this.bleBluetooth = null;
        this.isWriteing = false;
        this.writeQueue = new ConcurrentLinkedQueue();
        this.writeWatchdog = new Runnable() { // from class: com.qix.library.bluetooth.A2DQueue.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (A2DQueue.this) {
                    try {
                        if (A2DQueue.this.isWriteing) {
                            ALog.m63854w(A2DQueue.TAG, "写完成回调丢失（2000ms 无进展），复位在途标记并继续下一包");
                            A2DQueue.this.isWriteing = false;
                            if (!A2DQueue.this.writeQueue.isEmpty()) {
                                A2DQueue a2DQueue = A2DQueue.this;
                                a2DQueue.doSendCommand((A2DOperation) a2DQueue.writeQueue.poll());
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.writeRefusedCount = 0;
        this.pendingRetry = null;
        this.refusedRetry = new Runnable() { // from class: com.qix.library.bluetooth.A2DQueue.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (A2DQueue.this) {
                    try {
                        if (!A2DQueue.this.isWriteing && A2DQueue.this.pendingRetry != null) {
                            A2DQueue a2DQueue = A2DQueue.this;
                            a2DQueue.doSendCommand(a2DQueue.pendingRetry);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.bleBluetooth = bLEBluetooth;
        bLEBluetooth.setQueue(this);
        this.watchdogScheduler = watchdogScheduler;
    }

    private synchronized void addCommand(A2DOperation a2DOperation) {
        try {
            if (this.bleBluetooth == null) {
                Log.d(TAG, "addCommand: BleBluetooth is null");
            } else if (this.writeQueue.isEmpty() && !this.isWriteing && this.pendingRetry == null) {
                doSendCommand(a2DOperation);
            } else {
                Log.d(TAG, "addCommand: 添加队列");
                this.writeQueue.offer(a2DOperation);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void armRefusedRetryLocked() {
        this.watchdogScheduler.removeCallbacks(this.refusedRetry);
        this.watchdogScheduler.postDelayed(this.refusedRetry, WRITE_REFUSED_RETRY_MS);
    }

    private void armWatchdogLocked() {
        this.watchdogScheduler.removeCallbacks(this.writeWatchdog);
        this.watchdogScheduler.postDelayed(this.writeWatchdog, WRITE_WATCHDOG_MS);
    }

    private void cancelRefusedRetryLocked() {
        this.watchdogScheduler.removeCallbacks(this.refusedRetry);
    }

    private void cancelWatchdogLocked() {
        this.watchdogScheduler.removeCallbacks(this.writeWatchdog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doSendCommand(A2DOperation a2DOperation) {
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BleBluetooth is null");
            this.pendingRetry = null;
            return;
        }
        int operationType = a2DOperation.getOperationType();
        if (operationType == 0) {
            this.isWriteing = this.bleBluetooth.enableTXNotification(a2DOperation.isEnableNotify(), a2DOperation.getServiceUUID(), a2DOperation.getNotifyUUID());
        } else if (operationType == 1) {
            this.isWriteing = this.bleBluetooth.writeRXCharacteristic(a2DOperation.getBuffer());
        } else if (operationType == 2) {
            this.isWriteing = this.bleBluetooth.writeRXCharacteristicRequest(a2DOperation.getBuffer());
        } else if (operationType == 3) {
            this.isWriteing = this.bleBluetooth.writeRXCharacteristicOTA(a2DOperation.getBuffer());
        } else if (operationType == 4) {
            this.isWriteing = this.bleBluetooth.writeRXCharacteristicRequestPay(a2DOperation.getBuffer());
        }
        if (this.isWriteing) {
            this.writeRefusedCount = 0;
            this.pendingRetry = null;
            cancelRefusedRetryLocked();
            armWatchdogLocked();
        } else if (this.bleBluetooth.getConnectionState() == 2) {
            this.pendingRetry = a2DOperation;
            this.writeRefusedCount++;
            ALog.m63854w(TAG, "写被协议栈拒绝（连接正常，GATT busy）" + this.writeRefusedCount + "/6，300ms 后重试");
            if (this.writeRefusedCount >= 6) {
                ALog.m63851e(TAG, "写通道持续被拒，判定 GATT 卡死，强制重连");
                this.writeRefusedCount = 0;
                this.pendingRetry = null;
                cancelRefusedRetryLocked();
                this.bleBluetooth.forceReconnect();
            } else {
                armRefusedRetryLocked();
            }
        } else {
            this.pendingRetry = null;
        }
    }

    public void clear() {
        cancelWatchdogLocked();
        cancelRefusedRetryLocked();
        this.writeQueue.clear();
        this.isWriteing = false;
        this.pendingRetry = null;
        this.writeRefusedCount = 0;
    }

    public void enableTXNotification(boolean z10, UUID uuid, UUID uuid2) {
        addCommand(new A2DOperation(z10, uuid, uuid2));
    }

    public synchronized void nextCommand() {
        try {
            cancelWatchdogLocked();
            this.isWriteing = false;
            A2DOperation a2DOperation = this.pendingRetry;
            if (a2DOperation != null) {
                doSendCommand(a2DOperation);
            } else if (!this.writeQueue.isEmpty()) {
                doSendCommand(this.writeQueue.poll());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void notifyWriteProgress() {
        if (this.isWriteing) {
            armWatchdogLocked();
        }
    }

    public synchronized void synchronizedCommand(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                addCommand(new A2DOperation(bArr));
                return;
            }
        }
        Log.d(TAG, "byte[] is null");
    }

    public synchronized void synchronizedCommandOPay(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                addCommand(new A2DOperation(bArr, 4));
                return;
            }
        }
        Log.d(TAG, "byte[] is null");
    }

    public synchronized void synchronizedCommandOTA(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                addCommand(new A2DOperation(bArr, 3));
                return;
            }
        }
        Log.d(TAG, "byte[] is null");
    }

    public synchronized void synchronizedCommandRequest(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                addCommand(new A2DOperation(bArr, 2));
                return;
            }
        }
        Log.d(TAG, "byte[] is null");
    }

    public A2DQueue(BLEBluetooth bLEBluetooth) {
        this(bLEBluetooth, new HandlerWatchdogScheduler());
    }
}

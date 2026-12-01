package com.qix.library.sdk;

import com.qix.library.bean.ResponseState;
import com.qix.library.utils.ALog;
import com.qix.library.utils.TypeConversion;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public class SendCommandManager {
    private static final String TAG = "[SendCommandManager]";
    private static SendCommandManager instance;
    private BTBluetoothManager mBluetoothManager;
    private boolean isWriting = false;
    private final Queue<byte[]> writeQueue = new ConcurrentLinkedQueue();

    private SendCommandManager() {
        this.mBluetoothManager = null;
        this.mBluetoothManager = BTBluetoothManager.getInstance();
    }

    private synchronized void addCommand(byte[] bArr) {
        try {
            if (!this.writeQueue.isEmpty() || this.isWriting) {
                ALog.m63850d(TAG, "addCommand: 添加队列");
                this.writeQueue.offer(bArr);
            } else {
                ALog.m63850d(TAG, "addCommand: 写入");
                doSendCommand(bArr);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void doSendCommand(byte[] bArr) {
        this.mBluetoothManager.sendCommand_a2d(bArr);
    }

    public static SendCommandManager getInstance() {
        if (instance == null) {
            synchronized (SendCommandManager.class) {
                try {
                    if (instance == null) {
                        instance = new SendCommandManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void nextCommand() {
        this.isWriting = false;
        if (this.writeQueue.isEmpty()) {
            return;
        }
        ALog.m63850d(TAG, "nextCommand: 队列下一个 ");
        doSendCommand(this.writeQueue.poll());
    }

    public void commandSend_a2d(byte[] bArr) {
        if (BTBluetoothManager.getInstance().getConnectionState() != 2) {
            ALog.m63850d(TAG, "commandSend_a2d: 蓝牙未连接 ");
        } else {
            if (bArr == null || bArr.length < 1) {
                return;
            }
            addCommand(bArr);
        }
    }

    public void commandSend_a2d1(byte[] bArr) {
        if (BTBluetoothManager.getInstance().getConnectionState() != 2) {
            ALog.m63850d(TAG, "commandSend_a2d: 蓝牙未连接 ");
        } else {
            if (bArr == null || bArr.length < 1) {
                return;
            }
            this.mBluetoothManager.sendCommand_a2d(bArr);
        }
    }

    public void receiveData_a2d(byte b10, Object obj) {
        ALog.m63850d(TAG, "receiveData_a2d: 接收到指令 = " + TypeConversion.bin2HexStr(new byte[]{b10}));
        if (b10 != -33 && (obj instanceof ResponseState) && ((ResponseState) obj).getType() == -33) {
            ALog.m63850d(TAG, "receiveData_a2d: 接收到DF响应 ");
            nextCommand();
        }
    }
}

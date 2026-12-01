package com.jieli.bluetooth_connect.tool.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class ReceiveSppDataThread extends Thread {
    public static final int EXIT_REASON_IO_EXCEPTION = 1;
    public static final int EXIT_REASON_SUCCESS = 0;
    private static final String TAG = "ReceiveSppDataThread";
    private final int blockSize;
    private final BluetoothDevice device;
    private volatile boolean isRunning;
    private final OnRecvSppDataListener listener;
    private final BluetoothSocket socket;
    private final UUID uuid;

    public interface OnRecvSppDataListener {
        void onRecvSppData(long j10, BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr);

        void onThreadStart(long j10, UUID uuid);

        void onThreadStop(long j10, int i10, BluetoothDevice bluetoothDevice, UUID uuid);
    }

    public ReceiveSppDataThread(BluetoothDevice bluetoothDevice, UUID uuid, BluetoothSocket bluetoothSocket, int i10, OnRecvSppDataListener onRecvSppDataListener) {
        super(ConnectUtil.formatString("%s-%s-%s", TAG, bluetoothDevice, uuid));
        this.device = bluetoothDevice;
        this.uuid = uuid;
        this.socket = bluetoothSocket;
        this.blockSize = i10;
        this.listener = onRecvSppDataListener;
    }

    public BluetoothSocket getSocket() {
        return this.socket;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int i10;
        int i11;
        String str = TAG;
        JL_Log.m61886d(str, str, "start");
        this.isRunning = true;
        OnRecvSppDataListener onRecvSppDataListener = this.listener;
        if (onRecvSppDataListener != null) {
            onRecvSppDataListener.onThreadStart(getId(), this.uuid);
        }
        byte[] bArr = new byte[this.blockSize];
        try {
            InputStream inputStream = this.socket.getInputStream();
            while (true) {
                try {
                    if (!this.isRunning || inputStream == null) {
                        i11 = 0;
                    } else {
                        try {
                            int i12 = inputStream.read(bArr);
                            if (i12 < 0) {
                                i11 = 1;
                            } else if (i12 == 0) {
                                Thread.sleep(30L);
                            } else {
                                byte[] bArr2 = new byte[i12];
                                System.arraycopy(bArr, 0, bArr2, 0, i12);
                                OnRecvSppDataListener onRecvSppDataListener2 = this.listener;
                                if (onRecvSppDataListener2 != null) {
                                    onRecvSppDataListener2.onRecvSppData(getId(), this.device, this.uuid, bArr2);
                                }
                            }
                        } catch (Exception e10) {
                            String str2 = TAG;
                            JL_Log.m61890i(str2, str2, "exception : " + e10.getMessage());
                            this.isRunning = false;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    i10 = i11;
                    this.isRunning = false;
                    OnRecvSppDataListener onRecvSppDataListener3 = this.listener;
                    if (onRecvSppDataListener3 != null) {
                        onRecvSppDataListener3.onThreadStop(getId(), i10, this.device, this.uuid);
                    }
                    String str3 = TAG;
                    JL_Log.m61886d(str3, str3, "exit");
                    return;
                } catch (Throwable th2) {
                    if (inputStream == null) {
                        throw th2;
                    }
                    try {
                        inputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
        } catch (IOException e11) {
            String str4 = TAG;
            JL_Log.m61890i(str4, str4, "IOException : " + e11.getMessage());
            i10 = 1;
        }
    }

    public synchronized void stopThread() {
        this.isRunning = false;
    }

    public ReceiveSppDataThread(BluetoothDevice bluetoothDevice, UUID uuid, BluetoothSocket bluetoothSocket, OnRecvSppDataListener onRecvSppDataListener) {
        this(bluetoothDevice, uuid, bluetoothSocket, 4096, onRecvSppDataListener);
    }
}

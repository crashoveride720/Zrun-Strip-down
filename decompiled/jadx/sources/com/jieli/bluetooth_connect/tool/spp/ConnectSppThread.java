package com.jieli.bluetooth_connect.tool.spp;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import com.jieli.bluetooth_connect.util.UuidUtil;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectSppThread extends Thread {
    private static final String TAG = "ConnectSppThread";
    private final Context context;
    private final BluetoothDevice device;
    private final OnThreadStateListener listener;
    private BluetoothSocket socket;
    private final OnSppConnectionListener sppListener;
    private final UUID uuid;

    public interface OnSppConnectionListener {
        void onConnection(BluetoothDevice bluetoothDevice, UUID uuid, int i10, BluetoothSocket bluetoothSocket);
    }

    public ConnectSppThread(Context context, BluetoothDevice bluetoothDevice, UUID uuid, OnThreadStateListener onThreadStateListener, OnSppConnectionListener onSppConnectionListener) {
        super(TAG);
        this.context = context;
        this.device = bluetoothDevice;
        this.uuid = uuid;
        this.listener = onThreadStateListener;
        this.sppListener = onSppConnectionListener;
    }

    private void onError(int i10, String str) {
        String str2 = TAG;
        JL_Log.m61886d(str2, "onError", ConnectUtil.formatString("code : %d, message = %s", Integer.valueOf(i10), str));
        OnThreadStateListener onThreadStateListener = this.listener;
        if (onThreadStateListener != null) {
            onThreadStateListener.onEnd(getId(), str2);
        }
        OnSppConnectionListener onSppConnectionListener = this.sppListener;
        if (onSppConnectionListener != null) {
            onSppConnectionListener.onConnection(this.device, this.uuid, 0, null);
        }
    }

    private void onStart() {
        OnThreadStateListener onThreadStateListener = this.listener;
        if (onThreadStateListener != null) {
            onThreadStateListener.onStart(getId(), TAG);
        }
        OnSppConnectionListener onSppConnectionListener = this.sppListener;
        if (onSppConnectionListener != null) {
            onSppConnectionListener.onConnection(this.device, this.uuid, 1, null);
        }
    }

    private void onStop(BluetoothSocket bluetoothSocket) {
        String str = TAG;
        JL_Log.m61886d(str, "onStop", "spp is connected.");
        OnThreadStateListener onThreadStateListener = this.listener;
        if (onThreadStateListener != null) {
            onThreadStateListener.onEnd(getId(), str);
        }
        OnSppConnectionListener onSppConnectionListener = this.sppListener;
        if (onSppConnectionListener != null) {
            onSppConnectionListener.onConnection(this.device, this.uuid, 2, bluetoothSocket);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    @SuppressLint({"MissingPermission"})
    public void run() {
        String str = TAG;
        JL_Log.m61886d(str, str, ConnectUtil.formatString("start. Ready to connect spp[%s] from device[%s].", UuidUtil.read16BitUUID(this.uuid), BluetoothUtil.printBtDeviceInfo(this.context, this.device)));
        onStart();
        if (!ConnectUtil.isHasConnectPermission(this.context)) {
            onError(11, ErrorInfo.getErrDesc(11));
            return;
        }
        if (!BluetoothUtil.deviceHasProfile(this.context, this.device, this.uuid)) {
            JL_Log.m61890i(str, str, ConnectUtil.formatString("Device missing SPP UUID[%s].", UuidUtil.read16BitUUID(this.uuid)));
        }
        try {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = this.device.createRfcommSocketToServiceRecord(this.uuid);
            this.socket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
            if (this.socket.isConnected()) {
                onStop(this.socket);
            } else {
                onError(12, ConnectUtil.formatString("Failed to connect spp[%s(%s)].", BluetoothUtil.printBtDeviceInfo(this.context, this.device), UuidUtil.read16BitUUID(this.uuid)));
            }
            JL_Log.m61886d(str, str, "end.");
        } catch (IOException e10) {
            e10.printStackTrace();
            onError(12, ConnectUtil.formatString("%s%s", ErrorInfo.getErrDesc(12), e10.getMessage()));
        }
    }

    public synchronized void stopThread() {
        BluetoothSocket bluetoothSocket = this.socket;
        if (bluetoothSocket != null) {
            try {
                bluetoothSocket.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        interrupt();
    }
}

package com.jieli.bluetooth_connect.impl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
class BluetoothBase {
    protected static final int OPERATION_TIMEOUT = 6000;
    protected final String TAG;

    public BluetoothBase() {
        String simpleName = getClass().getSimpleName();
        this.TAG = simpleName;
        if (!BluetoothCore.isInit()) {
            C3552j.m15396a("Not initialized. Please call BluetoothCore#init method at first.");
            throw null;
        }
        JL_Log.m61886d(simpleName, "init", "clazz : " + this);
    }

    public boolean checkBtEnvIsInvalid(String str, boolean z10) {
        if (isBtConnectPermissionDenied()) {
            JL_Log.m61894w(this.TAG, str, "Missing Bluetooth Connect Permission.");
            return true;
        }
        if (z10 || BluetoothUtil.isBluetoothEnable()) {
            return false;
        }
        JL_Log.m61894w(this.TAG, str, "Bluetooth is off.");
        return true;
    }

    public void executeTimeoutTask(Handler handler, int i10, BluetoothDevice bluetoothDevice, long j10) {
        handler.removeMessages(i10);
        Message messageObtainMessage = handler.obtainMessage(i10, bluetoothDevice);
        if (j10 > 0) {
            handler.sendMessageDelayed(messageObtainMessage, j10);
        } else {
            handler.sendMessage(messageObtainMessage);
        }
    }

    public BluetoothOption getBluetoothOption() {
        return BluetoothCore.getOption();
    }

    public Context getContext() {
        return BluetoothCore.getContext();
    }

    public BluetoothDevice getRemoteDevice(String str) {
        return BluetoothUtil.getRemoteDevice(getContext(), str);
    }

    public boolean isBtConnectPermissionDenied() {
        return !ConnectUtil.isHasConnectPermission(getContext());
    }

    public boolean isBtScanPermissionDenied() {
        return !ConnectUtil.isHasScanPermission(getContext());
    }

    public String printDeviceInfo(BluetoothDevice bluetoothDevice, boolean z10) {
        return BluetoothUtil.printBtDeviceInfo(getContext(), bluetoothDevice, z10);
    }

    public void removeTimeoutTask(Handler handler, int i10) {
        handler.removeMessages(i10);
    }

    public boolean runOnMainThread(Handler handler, Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return printDeviceInfo(bluetoothDevice, true);
    }

    public boolean checkBtEnvIsInvalid(String str, boolean z10, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            JL_Log.m61894w(this.TAG, str, "Invalid device.");
            return true;
        }
        return checkBtEnvIsInvalid(str, z10);
    }

    public boolean checkBtEnvIsInvalid(String str) {
        return checkBtEnvIsInvalid(str, false);
    }

    public boolean checkBtEnvIsInvalid(String str, BluetoothDevice bluetoothDevice) {
        return checkBtEnvIsInvalid(str, false, bluetoothDevice);
    }
}

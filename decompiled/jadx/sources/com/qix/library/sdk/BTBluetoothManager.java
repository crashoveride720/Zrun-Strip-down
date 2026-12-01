package com.qix.library.sdk;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.qix.library.bluetooth.A2DQueue;
import com.qix.library.bluetooth.BLEBluetooth;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class BTBluetoothManager {
    public static final int CAMERA_FAST_WRITE_BUSY = 1;
    public static final int CAMERA_FAST_WRITE_FATAL = 2;
    public static final int CAMERA_FAST_WRITE_OK = 0;
    private static final String SDK_VERSION = "V1.1.0";
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_DISCONNECTED = 3;
    public static final int STATE_NONE = 0;
    private static final String TAG = "[BTBluetoothManager]";
    private static BTBluetoothManager instance;
    private ArrayList<BTConnectListener> arrList;
    private BLEBluetooth bleBluetooth = null;
    private A2DQueue a2dQueue = null;

    private BTBluetoothManager() {
        this.arrList = null;
        this.arrList = new ArrayList<>();
    }

    public static BTBluetoothManager getInstance() {
        if (instance == null) {
            synchronized (BTBluetoothManager.class) {
                try {
                    if (instance == null) {
                        instance = new BTBluetoothManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public synchronized void connect(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                Log.d(TAG, "address is null!");
            } else {
                BLEBluetooth bLEBluetooth = this.bleBluetooth;
                if (bLEBluetooth == null) {
                    Log.d(TAG, "BLEBluetooth is null");
                } else {
                    bLEBluetooth.connect(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void disconnect() {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
        } else {
            bLEBluetooth.disconnect();
        }
    }

    public boolean enableCameraFastNotification(boolean z10) {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth != null) {
            return bLEBluetooth.enableCameraFastNotification(z10);
        }
        Log.d(TAG, "BLEBluetooth is null");
        return false;
    }

    public BluetoothGatt getBluetoothGatt() {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth != null) {
            return bLEBluetooth.getBluetoothGatt();
        }
        Log.d(TAG, "BLEBluetooth is null");
        return null;
    }

    public int getConnectionState() {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth == null) {
            return 0;
        }
        return bLEBluetooth.getConnectionState();
    }

    public BluetoothDevice getDevice() {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth != null) {
            return bLEBluetooth.getBluetoothDevice();
        }
        Log.d(TAG, "BLEBluetooth is null");
        return null;
    }

    public int getNegotiatedMtu() {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth == null) {
            return 23;
        }
        return bLEBluetooth.getNegotiatedMtu();
    }

    public void init(Context context) {
        if (this.bleBluetooth == null) {
            this.bleBluetooth = new BLEBluetooth(context);
            Log.d(TAG, "init BTBluetoothManager SDK Version: V1.1.0");
            this.a2dQueue = new A2DQueue(this.bleBluetooth);
        }
        if (this.bleBluetooth.initialize()) {
            return;
        }
        Log.e(TAG, "Local Bluetooth adapter initialize fail.");
    }

    public void registerListener(BTConnectListener bTConnectListener) {
        if (bTConnectListener == null) {
            Log.d(TAG, "BTConnectListener is null");
            return;
        }
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
        } else {
            if (this.arrList.contains(bTConnectListener)) {
                return;
            }
            this.arrList.add(bTConnectListener);
            this.bleBluetooth.setConnectListenerArr(this.arrList);
        }
    }

    public void requestCameraFastConnectionPriority(boolean z10) {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth != null) {
            bLEBluetooth.requestCameraFastConnectionPriority(z10);
        }
    }

    public void scanDevice(boolean z10) {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
        } else {
            bLEBluetooth.scanDevice(z10);
        }
    }

    public void sendCommand_a2d(byte[] bArr) {
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
            return;
        }
        A2DQueue a2DQueue = this.a2dQueue;
        if (a2DQueue == null) {
            Log.d(TAG, "A2DQueue is null");
        } else {
            a2DQueue.synchronizedCommand(bArr);
        }
    }

    public void sendCommand_a2d_OTA(byte[] bArr) {
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
            return;
        }
        A2DQueue a2DQueue = this.a2dQueue;
        if (a2DQueue == null) {
            Log.d(TAG, "A2DQueue is null");
        } else {
            a2DQueue.synchronizedCommandOTA(bArr);
        }
    }

    public void sendCommand_a2d_Request(byte[] bArr) {
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
            return;
        }
        A2DQueue a2DQueue = this.a2dQueue;
        if (a2DQueue == null) {
            Log.d(TAG, "A2DQueue is null");
        } else {
            a2DQueue.synchronizedCommandRequest(bArr);
        }
    }

    public void sendCommand_a2d_pay(byte[] bArr) {
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
            return;
        }
        A2DQueue a2DQueue = this.a2dQueue;
        if (a2DQueue == null) {
            Log.d(TAG, "A2DQueue is null");
        } else {
            a2DQueue.synchronizedCommandOPay(bArr);
        }
    }

    public void setCameraFastListener(CameraFastListener cameraFastListener) {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth != null) {
            bLEBluetooth.setCameraFastListener(cameraFastListener);
        }
    }

    public void setUpgradeState(boolean z10) {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
        } else {
            bLEBluetooth.setUpgradeState(z10);
        }
    }

    public void unregisterListener(BTConnectListener bTConnectListener) {
        if (bTConnectListener == null) {
            Log.d(TAG, "BTConnectListener is null");
            return;
        }
        if (this.bleBluetooth == null) {
            Log.d(TAG, "BLEBluetooth is null");
        } else if (this.arrList.contains(bTConnectListener)) {
            this.arrList.remove(bTConnectListener);
            this.bleBluetooth.setConnectListenerArr(this.arrList);
        }
    }

    public int writeCameraFastData(byte[] bArr) {
        BLEBluetooth bLEBluetooth = this.bleBluetooth;
        if (bLEBluetooth != null) {
            return bLEBluetooth.writeCameraFastCharacteristic(bArr);
        }
        Log.d(TAG, "BLEBluetooth is null");
        return 2;
    }
}

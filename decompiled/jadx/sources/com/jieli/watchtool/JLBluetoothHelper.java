package com.jieli.watchtool;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.os.SystemClock;
import android.util.Log;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.component.ActivityManager;
import com.jieli.component.utils.ToastUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.watchtool.tool.bluetooth.BluetoothEventListener;
import com.jieli.watchtool.tool.bluetooth.BluetoothHelper;
import com.jieli.watchtool.tool.watch.WatchManager;
import com.jieli.watchtool.util.AppUtil;
import com.jieli.watchtool.util.WLog;

/* JADX INFO: loaded from: classes4.dex */
public class JLBluetoothHelper {
    private static JLBluetoothHelper instance;
    private final String TAG = JLBluetoothHelper.class.getSimpleName();
    private Application application;
    private BluetoothHelper mBluetoothHelper;
    private WatchManager mWatchManager;

    private JLBluetoothHelper() {
    }

    public static JLBluetoothHelper getInstance() {
        if (instance == null) {
            synchronized (JLBluetoothHelper.class) {
                try {
                    if (instance == null) {
                        instance = new JLBluetoothHelper();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public void connectDevice(BluetoothDevice bluetoothDevice, BluetoothEventListener bluetoothEventListener) {
        Log.d(this.TAG, "connectDevice: 连接杰里蓝牙 Address = " + bluetoothDevice.getAddress() + ",name = " + bluetoothDevice.getName());
        BluetoothHelper.getInstance().addBluetoothEventListener(bluetoothEventListener);
        this.mBluetoothHelper.connectDevice(bluetoothDevice, new BleScanMessage(bluetoothDevice.getAddress()));
    }

    public void destroy() {
        this.mWatchManager.release();
        this.mBluetoothHelper.destroy();
        WatchManager watchManager = WatchManager.getInstance();
        this.mWatchManager = watchManager;
        this.mBluetoothHelper = watchManager.getBluetoothHelper();
    }

    public void disconnectDevice(BluetoothDevice bluetoothDevice) {
        this.mBluetoothHelper.disconnectDevice(bluetoothDevice);
    }

    public BluetoothDevice getConnectDevice() {
        return this.mBluetoothHelper.getConnectedBtDevice();
    }

    public String getLogFileDir() {
        return AppUtil.createFilePath(this.application, "logcat");
    }

    public Application getWatchApplication() {
        return this.application;
    }

    public void init(Application application) {
        this.application = application;
        ActivityManager.init(application);
        ToastUtil.init(application);
        WLog.configureLog(application, false, false);
        WatchManager watchManager = WatchManager.getInstance();
        this.mWatchManager = watchManager;
        this.mBluetoothHelper = watchManager.getBluetoothHelper();
    }

    public boolean isConnectedDevice() {
        return this.mBluetoothHelper.isConnectedDevice();
    }

    public boolean isScanning() {
        return this.mBluetoothHelper.getBluetoothOp().isScanning();
    }

    public void removeHistoryRecord(String str) {
        if (AppUtil.getRemoteDevice(str) != null) {
            this.mBluetoothHelper.removeHistoryRecord(str, new OnHistoryRecordCallback() { // from class: com.jieli.watchtool.JLBluetoothHelper.1
                @Override // com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback
                public void onFailed(int i10, String str2) {
                    JL_Log.m62986e(JLBluetoothHelper.this.TAG, "-removeHistoryRecord-  = 缓存清除失败");
                }

                @Override // com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback
                public void onSuccess(HistoryRecord historyRecord) {
                    JL_Log.m62986e(JLBluetoothHelper.this.TAG, "-removeHistoryRecord-  = 缓存清除成功");
                    JLBluetoothHelper.this.destroy();
                }
            });
        }
    }

    public void startScan() {
        if (isScanning()) {
            stopScan();
            SystemClock.sleep(100L);
        }
        this.mBluetoothHelper.getBluetoothOp().startBLEScan(30000L);
    }

    public void stopScan() {
        this.mBluetoothHelper.getBluetoothOp().stopBLEScan();
    }
}

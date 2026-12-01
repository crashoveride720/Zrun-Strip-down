package com.qix.library.ota.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.qix.library.ota.BleManager;
import com.qix.library.ota.interfaces.BleEventCallback;
import com.qix.library.ota.interfaces.OnWriteDataCallback;
import com.qix.library.ota.model.BleScanInfo;
import java.util.UUID;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class BluetoothHelper {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "BluetoothHelper";
    private static volatile BluetoothHelper instance;
    private final BluetoothHelper$bleEventCallback$1 bleEventCallback;
    private final BleManager bleManager;
    private final BTEventCbHelper btEventCbHelper;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.qix.library.ota.bluetooth.BluetoothHelper$bleEventCallback$1, com.qix.library.ota.interfaces.BleEventCallback] */
    public BluetoothHelper() {
        BleManager bleManager = BleManager.getInstance();
        bleManager.getClass();
        this.bleManager = bleManager;
        this.btEventCbHelper = new BTEventCbHelper();
        ?? r10 = new BleEventCallback() { // from class: com.qix.library.ota.bluetooth.BluetoothHelper$bleEventCallback$1
            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onAdapterChange(boolean z10) {
                this.this$0.btEventCbHelper.onAdapterChange(z10);
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i10) {
                this.this$0.btEventCbHelper.onDeviceConnection(bluetoothDevice, 0, i10);
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i10, int i11) {
                this.this$0.btEventCbHelper.onBleMtuChange(bluetoothDevice, i10, i11);
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                this.this$0.btEventCbHelper.onReceiveData(bluetoothDevice, 0, uuid2, bArr);
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
                this.this$0.btEventCbHelper.onDiscovery(bluetoothDevice, bleScanInfo);
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onDiscoveryBleChange(boolean z10) {
                this.this$0.btEventCbHelper.onDiscoveryChange(z10, 0);
            }
        };
        this.bleEventCallback = r10;
        bleManager.registerBleEventCallback(r10);
    }

    /* JADX INFO: renamed from: a */
    public static void m63846a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10, byte[] bArr) {
        JL_Log.m62337i(TAG, "-writeDataByBleAsync- device:" + bluetoothDevice.getAddress() + ", result = " + z10 + ",\ndata:[" + CHexConver.byte2HexStr(bArr) + "]");
    }

    public final boolean connectBleDevice(BluetoothDevice bluetoothDevice) {
        return this.bleManager.connectBleDevice(bluetoothDevice);
    }

    public final void destroy() {
        this.bleManager.unregisterBleEventCallback(this.bleEventCallback);
        this.bleManager.destroy();
        this.btEventCbHelper.release();
        instance = null;
    }

    public final void disconnectDevice(BluetoothDevice bluetoothDevice) {
        this.bleManager.disconnectBleDevice(bluetoothDevice);
    }

    public final int getBleMtu() {
        return this.bleManager.getBleMtu(getConnectedDevice());
    }

    public final BluetoothDevice getConnectedDevice() {
        return this.bleManager.getConnectedBtDevice();
    }

    public final BluetoothGatt getConnectedGatt() {
        return this.bleManager.getConnectedBtGatt(getConnectedDevice());
    }

    public final boolean isConnected() {
        return getConnectedDevice() != null;
    }

    public final boolean isConnecting() {
        return this.bleManager.isBleScanning();
    }

    public final boolean isDeviceConnected(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(getConnectedDevice(), bluetoothDevice);
    }

    public final boolean isScanning() {
        return this.bleManager.isBleScanning();
    }

    public final void reconnectDevice(String str, boolean z10) {
        this.bleManager.reconnectDevice(str, z10);
    }

    public final void registerCallback(OnBTEventCallback onBTEventCallback) {
        onBTEventCallback.getClass();
        this.btEventCbHelper.registerCallback(onBTEventCallback);
    }

    public final boolean startScan(long j10) {
        return this.bleManager.startLeScan(j10);
    }

    public final void stopScan() {
        this.bleManager.stopLeScan();
    }

    public final void unregisterCallback(OnBTEventCallback onBTEventCallback) {
        onBTEventCallback.getClass();
        this.btEventCbHelper.unregisterCallback(onBTEventCallback);
    }

    public final boolean writeDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bluetoothDevice == null || bArr == null || bArr.length == 0) {
            return false;
        }
        if (this.bleManager.getConnectedBtDevice() == null) {
            return true;
        }
        this.bleManager.writeDataByBleAsync(bluetoothDevice, BleManager.BLE_UUID_SERVICE, BleManager.BLE_UUID_WRITE, bArr, new OnWriteDataCallback() { // from class: com.qix.library.ota.bluetooth.a
            @Override // com.qix.library.ota.interfaces.OnWriteDataCallback
            public final void onBleResult(BluetoothDevice bluetoothDevice2, UUID uuid, UUID uuid2, boolean z10, byte[] bArr2) {
                BluetoothHelper.m63846a(bluetoothDevice2, uuid, uuid2, z10, bArr2);
            }
        });
        return true;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final BluetoothHelper getInstance() {
            BluetoothHelper bluetoothHelper;
            BluetoothHelper bluetoothHelper2 = BluetoothHelper.instance;
            if (bluetoothHelper2 != null) {
                return bluetoothHelper2;
            }
            synchronized (this) {
                bluetoothHelper = BluetoothHelper.instance;
                if (bluetoothHelper == null) {
                    bluetoothHelper = new BluetoothHelper();
                    BluetoothHelper.instance = bluetoothHelper;
                }
            }
            return bluetoothHelper;
        }

        private Companion() {
        }
    }
}

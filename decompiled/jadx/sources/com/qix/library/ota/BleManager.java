package com.qix.library.ota;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.qix.library.ota.interfaces.BleEventCallback;
import com.qix.library.ota.interfaces.OnWriteDataCallback;
import com.qix.library.ota.model.BleDevice;
import com.qix.library.ota.model.BleScanInfo;
import com.qix.library.utils.AppUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class BleManager {
    private static final int CALLBACK_TIMEOUT = 10000;
    private static final int CONNECT_BLE_TIMEOUT = 40000;
    private static final int MAX_RETRY_CONNECT_COUNT = 1;
    private static final int MIN_CONNECT_TIME = 5000;
    private static final int MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT = 4117;
    private static final int MSG_CHANGE_BLE_MTU_TIMEOUT = 4116;
    private static final int MSG_CONNECT_BLE_TIMEOUT = 4113;
    private static final int MSG_NOTIFY_BLE_TIMEOUT = 4115;
    private static final int MSG_SCAN_BLE_TIMEOUT = 4112;
    private static final int MSG_SCAN_HID_DEVICE = 4114;
    private static final int RECONNECT_BLE_DELAY = 2000;
    private static final int SCAN_BLE_TIMEOUT = 12000;
    public static final int SEND_DATA_MAX_TIMEOUT = 8000;
    private static final String TAG = "BleManager";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile BleManager instance;
    private volatile boolean isBleScanning;
    private BaseBtAdapterReceiver mAdapterReceiver;
    private final BluetoothAdapter mBluetoothAdapter;
    private BluetoothLeScanner mBluetoothLeScanner;
    private volatile BluetoothDevice mConnectingBtDevice;
    private Context mContext;
    private NotifyCharacteristicRunnable mNotifyCharacteristicRunnable;
    private ReConnectHelper mReConnectHelper;
    private volatile BluetoothDevice mUsingDevice;
    public static final UUID BLE_UUID_SERVICE = BluetoothConstant.UUID_SERVICE;
    public static final UUID BLE_UUID_WRITE = BluetoothConstant.UUID_WRITE;
    public static final UUID BLE_UUID_NOTIFICATION = BluetoothConstant.UUID_NOTIFICATION;
    public static final UUID BLE_UUID_NOTIFICATION_DESCRIPTOR = UUID.fromString("00002902-0000-1000-8000-00805F9B34FB");
    private final Map<String, BleDevice> mConnectedGattMap = new HashMap();
    private final List<BluetoothDevice> mDiscoveredBleDevices = new ArrayList();
    private final BleEventCallbackManager mCallbackManager = new BleEventCallbackManager();
    private int mRetryConnectCount = 0;
    private long startConnectTime = 0;
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.qix.library.ota.BleManager.1
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            List<BluetoothGattService> services;
            switch (message.what) {
                case 4112:
                    if (BleManager.this.isBleScanning) {
                        BleManager.this.stopLeScan();
                    }
                    return false;
                case 4113:
                    Object obj = message.obj;
                    if (obj instanceof BluetoothDevice) {
                        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                        if (BleManager.this.getConnectedBle(bluetoothDevice) == null) {
                            BleManager.this.handleBleConnection(bluetoothDevice, 0);
                        }
                        BleManager.this.setConnectingBtDevice(null);
                    }
                    return false;
                case 4114:
                    List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(BleManager.this.mContext);
                    if (systemConnectedBtDeviceList != null && AppUtil.checkHasConnectPermission(BleManager.this.mContext)) {
                        for (BluetoothDevice bluetoothDevice2 : systemConnectedBtDeviceList) {
                            if (bluetoothDevice2.getType() != 1 && bluetoothDevice2.getBondState() == 12) {
                                BleManager.this.handleDiscoveryBle(bluetoothDevice2, null);
                            }
                        }
                    }
                    BleManager.this.mHandler.sendEmptyMessageDelayed(4114, 1000L);
                    return false;
                case 4115:
                    Object obj2 = message.obj;
                    if (obj2 instanceof BluetoothDevice) {
                        BleManager.this.disconnectBleDevice((BluetoothDevice) obj2);
                    }
                    return false;
                case 4116:
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) message.obj;
                    BleDevice connectedBle = BleManager.this.getConnectedBle(bluetoothDevice3);
                    JL_Log.m62337i(BleManager.TAG, "-MSG_CHANGE_BLE_MTU_TIMEOUT- request mtu timeout, device : " + BleManager.this.printDeviceInfo(bluetoothDevice3) + ", " + connectedBle);
                    BleManager bleManager = BleManager.this;
                    if (connectedBle != null) {
                        bleManager.handleBleConnectedEvent(bluetoothDevice3);
                    } else {
                        bleManager.handleBleConnection(bluetoothDevice3, 0);
                    }
                    return false;
                case 4117:
                    Object obj3 = message.obj;
                    if (obj3 instanceof BluetoothDevice) {
                        BluetoothDevice bluetoothDevice4 = (BluetoothDevice) obj3;
                        if (BluetoothUtil.deviceEquals(bluetoothDevice4, BleManager.this.mUsingDevice)) {
                            BleDevice connectedBle2 = BleManager.this.getConnectedBle(bluetoothDevice4);
                            if (connectedBle2 == null || (services = connectedBle2.getGatt().getServices()) == null || services.size() <= 0) {
                                JL_Log.m62333d(BleManager.TAG, "discover services timeout.");
                                BleManager.this.disconnectBleDevice(bluetoothDevice4);
                            } else {
                                BleManager.this.mBluetoothGattCallback.onServicesDiscovered(connectedBle2.getGatt(), 0);
                            }
                        }
                    }
                    return false;
                default:
                    return false;
            }
        }
    });
    private final BluetoothAdapter.LeScanCallback mLeScanCallback = new BluetoothAdapter.LeScanCallback() { // from class: com.qix.library.ota.b
        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public final void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
            this.f66281a.lambda$new$1(bluetoothDevice, i10, bArr);
        }
    };
    private final ScanCallback mScanCallback = new ScanCallback() { // from class: com.qix.library.ota.BleManager.2
        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i10) {
            JL_Log.m62333d(BleManager.TAG, "onScanFailed : " + i10);
            BleManager.this.stopLeScan();
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i10, ScanResult scanResult) {
            if (scanResult == null || scanResult.getScanRecord() == null) {
                return;
            }
            BleManager.this.filterDevice(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), scanResult.isConnectable());
        }
    };
    private final BluetoothGattCallback mBluetoothGattCallback = new BluetoothGattCallback() { // from class: com.qix.library.ota.BleManager.3
        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            BluetoothDevice device;
            if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext) || (device = bluetoothGatt.getDevice()) == null || bluetoothGattCharacteristic == null) {
                return;
            }
            UUID uuid = bluetoothGattCharacteristic.getUuid();
            byte[] value = bluetoothGattCharacteristic.getValue();
            BluetoothGattService service = bluetoothGattCharacteristic.getService();
            UUID uuid2 = service != null ? service.getUuid() : null;
            JL_Log.m62333d(BleManager.TAG, String.format(Locale.getDefault(), "onCharacteristicChanged : deice : %s, serviceUuid = %s, characteristicUuid = %s, \ndata : [%s]", BleManager.this.printDeviceInfo(device), uuid2, uuid, CHexConver.byte2HexStr(value)));
            BleManager.this.mCallbackManager.onBleDataNotification(device, uuid2, uuid, value);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext)) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            UUID uuid = bluetoothGattCharacteristic.getUuid();
            BluetoothGattService service = bluetoothGattCharacteristic.getService();
            UUID uuid2 = service != null ? service.getUuid() : null;
            byte[] value = bluetoothGattCharacteristic.getValue();
            JL_Log.m62333d(BleManager.TAG, String.format(Locale.getDefault(), "onCharacteristicWrite : device : %s, serviceUuid = %s, characteristicUuid = %s, status = %d, \ndata : [%s]", BleManager.this.printDeviceInfo(device), uuid2, uuid, Integer.valueOf(i10), CHexConver.byte2HexStr(value)));
            BleManager.this.wakeupSendThread(bluetoothGatt, uuid2, uuid, i10, value);
            BleManager.this.mCallbackManager.onBleWriteStatus(device, uuid2, uuid, value, i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            BluetoothDevice device;
            if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext) || (device = bluetoothGatt.getDevice()) == null) {
                return;
            }
            JL_Log.m62337i(BleManager.TAG, String.format(Locale.getDefault(), "onConnectionStateChange : device : %s, status = %d, newState = %d.", BleManager.this.printDeviceInfo(device), Integer.valueOf(i10), Integer.valueOf(i11)));
            if (i11 == 0 || i11 == 3 || i11 == 2) {
                BleManager.this.stopConnectTimeout();
                BleManager.this.setConnectingBtDevice(null);
                BleManager bleManager = BleManager.this;
                if (i11 == 2) {
                    bleManager.mRetryConnectCount = 0;
                    boolean zDiscoverServices = bluetoothGatt.discoverServices();
                    JL_Log.m62333d(BleManager.TAG, "onConnectionStateChange >> discoverServices : " + zDiscoverServices);
                    BleManager.this.putConnectedGattInMap(device.getAddress(), bluetoothGatt);
                    BleManager bleManager2 = BleManager.this;
                    if (!zDiscoverServices) {
                        bleManager2.disconnectBleDevice(device);
                        return;
                    } else {
                        bleManager2.mHandler.removeMessages(4117);
                        BleManager.this.mHandler.sendMessageDelayed(BleManager.this.mHandler.obtainMessage(4117, device), 10000L);
                        return;
                    }
                }
                bleManager.removeConnectedBle(device);
                AppUtil.refreshBleDeviceCache(BleManager.this.mContext, bluetoothGatt);
                bluetoothGatt.close();
                long jCurrentTimeMillis = System.currentTimeMillis() - BleManager.this.startConnectTime;
                JL_Log.m62333d(BleManager.TAG, "onConnectionStateChange >> usedConnectTime = " + jCurrentTimeMillis + ", limit time = 5000");
                if (i10 == 133 && jCurrentTimeMillis < 5000) {
                    int i12 = BleManager.this.mRetryConnectCount;
                    BleManager bleManager3 = BleManager.this;
                    if (i12 < 1) {
                        bleManager3.mRetryConnectCount++;
                        BleManager.this.connectBleDevice(device);
                        return;
                    }
                    bleManager3.mRetryConnectCount = 0;
                }
            }
            BleManager.this.handleBleConnection(device, i11);
        }

        public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13) {
            BluetoothDevice device;
            if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext) || (device = bluetoothGatt.getDevice()) == null) {
                return;
            }
            JL_Log.m62335e(BleManager.TAG, "onConnectionUpdated >> device : " + BleManager.this.printDeviceInfo(device) + ", interval : " + i10 + ", latency : " + i11 + ", timeout : " + i12 + ", status : " + i13);
            BleManager.this.mCallbackManager.onConnectionUpdated(device, i10, i11, i12, i13);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            BluetoothDevice device;
            UUID uuid;
            UUID uuid2;
            if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext) || (device = bluetoothGatt.getDevice()) == null || bluetoothGattDescriptor == null) {
                return;
            }
            BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
            if (characteristic != null) {
                uuid2 = characteristic.getUuid();
                BluetoothGattService service = characteristic.getService();
                uuid = service != null ? service.getUuid() : null;
            } else {
                uuid = null;
                uuid2 = null;
            }
            JL_Log.m62337i(BleManager.TAG, String.format(Locale.getDefault(), "onDescriptorWrite : device : %s, serviceUuid = %s, characteristicUuid = %s, descriptor = %s, status = %d", BleManager.this.printDeviceInfo(device), uuid, uuid2, bluetoothGattDescriptor.getUuid(), Integer.valueOf(i10)));
            BleManager.this.mCallbackManager.onBleNotificationStatus(device, uuid, uuid2, i10);
            if (BleManager.this.mNotifyCharacteristicRunnable == null || !BluetoothUtil.deviceEquals(device, BleManager.this.mNotifyCharacteristicRunnable.getBleDevice()) || uuid == null || !uuid.equals(BleManager.this.mNotifyCharacteristicRunnable.getServiceUUID()) || uuid2 == null || !uuid2.equals(BleManager.this.mNotifyCharacteristicRunnable.getCharacteristicUUID()) || bluetoothGattDescriptor.getUuid() == null || !bluetoothGattDescriptor.getUuid().equals(BleManager.this.mNotifyCharacteristicRunnable.mDescriptorUUID)) {
                return;
            }
            BleManager bleManager = BleManager.this;
            if (i10 == 0) {
                bleManager.mNotifyCharacteristicRunnable = null;
                BleManager.this.startChangeMtu(bluetoothGatt, 509);
                return;
            }
            int retryNum = bleManager.mNotifyCharacteristicRunnable.getRetryNum();
            BleManager bleManager2 = BleManager.this;
            if (retryNum >= 3) {
                bleManager2.disconnectBleDevice(device);
            } else {
                bleManager2.mNotifyCharacteristicRunnable.setRetryNum(retryNum + 1);
                BleManager.this.mHandler.postDelayed(BleManager.this.mNotifyCharacteristicRunnable, 100L);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
            BluetoothDevice device;
            if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext) || (device = bluetoothGatt.getDevice()) == null) {
                return;
            }
            JL_Log.m62333d(BleManager.TAG, String.format(Locale.getDefault(), "onMtuChanged : device : %s, mtu = %d, status = %d", BleManager.this.printDeviceInfo(device), Integer.valueOf(i10), Integer.valueOf(i11)));
            BleManager.this.mCallbackManager.onBleDataBlockChanged(device, i10, i11);
            BleDevice connectedBle = BleManager.this.getConnectedBle(device);
            if (i11 == 0) {
                int i12 = i10 - 3;
                if (connectedBle == null || !BleManager.this.mHandler.hasMessages(4116)) {
                    return;
                }
                BleManager.this.stopChangeMtu();
                connectedBle.setMtu(i12);
                JL_Log.m62337i(BleManager.TAG, "-onMtuChanged- handleBleConnectedEvent");
                BleManager.this.handleBleConnectedEvent(device);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            BluetoothDevice device;
            boolean z10;
            if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(BleManager.this.mContext) || (device = bluetoothGatt.getDevice()) == null) {
                return;
            }
            BleManager.this.mHandler.removeMessages(4117);
            BleManager.this.mCallbackManager.onBleServiceDiscovery(device, i10, bluetoothGatt.getServices());
            if (i10 != 0) {
                z10 = false;
                break;
            }
            AppUtil.printBleGattServices(BleManager.this.mContext, device, bluetoothGatt, i10);
            Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                BluetoothGattService next = it.next();
                UUID uuid = BleManager.BLE_UUID_SERVICE;
                if (uuid.equals(next.getUuid()) && next.getCharacteristic(BleManager.BLE_UUID_WRITE) != null) {
                    UUID uuid2 = BleManager.BLE_UUID_NOTIFICATION;
                    if (next.getCharacteristic(uuid2) != null) {
                        JL_Log.m62337i(BleManager.TAG, "start NotifyCharacteristicRunnable...");
                        BleManager bleManager = BleManager.this;
                        bleManager.mNotifyCharacteristicRunnable = new NotifyCharacteristicRunnable(bluetoothGatt, uuid, uuid2);
                        BleManager.this.mHandler.post(BleManager.this.mNotifyCharacteristicRunnable);
                        z10 = true;
                        break;
                    }
                }
                bluetoothGatt = bluetoothGatt;
            }
            JL_Log.m62337i(BleManager.TAG, "onServicesDiscovered : " + z10);
            if (z10) {
                return;
            }
            BleManager.this.disconnectBleDevice(device);
        }
    };

    public class BaseBtAdapterReceiver extends BroadcastReceiver {
        private BaseBtAdapterReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            if (intent == null || (action = intent.getAction()) == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", -1);
                    if (BleManager.this.mBluetoothAdapter != null && intExtra == -1) {
                        intExtra = BleManager.this.mBluetoothAdapter.getState();
                    }
                    if (intExtra == 10) {
                        BleManager.this.mDiscoveredBleDevices.clear();
                        BleManager.this.mCallbackManager.onDiscoveryBleChange(false);
                        BleManager bleManager = BleManager.this;
                        bleManager.disconnectBleDevice(bleManager.getConnectedBtDevice());
                        BleManager.this.mCallbackManager.onAdapterChange(false);
                        break;
                    } else {
                        if (intExtra == 12) {
                            BleManager.this.mCallbackManager.onAdapterChange(true);
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.ACL_CONNECTED":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    JL_Log.m62337i(BleManager.TAG, "BaseBtAdapterReceiver: ACTION_ACL_CONNECTED, device : " + BleManager.this.printDeviceInfo(bluetoothDevice));
                    break;
                case "android.bluetooth.device.action.ACL_DISCONNECTED":
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    JL_Log.m62337i(BleManager.TAG, "BaseBtAdapterReceiver: ACTION_ACL_DISCONNECTED, device : " + BleManager.this.printDeviceInfo(bluetoothDevice2));
                    break;
            }
        }
    }

    public class NotifyCharacteristicRunnable implements Runnable {
        private final UUID mCharacteristicUUID;
        public final UUID mDescriptorUUID;
        private final BluetoothGatt mGatt;
        private final UUID mServiceUUID;
        private int retryNum;

        private NotifyCharacteristicRunnable(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2) {
            this.mDescriptorUUID = BleManager.BLE_UUID_NOTIFICATION_DESCRIPTOR;
            this.retryNum = 0;
            this.mGatt = bluetoothGatt;
            this.mServiceUUID = uuid;
            this.mCharacteristicUUID = uuid2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BluetoothDevice getBleDevice() {
            BluetoothGatt bluetoothGatt = this.mGatt;
            if (bluetoothGatt == null) {
                return null;
            }
            return bluetoothGatt.getDevice();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public UUID getCharacteristicUUID() {
            return this.mCharacteristicUUID;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getRetryNum() {
            return this.retryNum;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public UUID getServiceUUID() {
            return this.mServiceUUID;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRetryNum(int i10) {
            this.retryNum = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zEnableBLEDeviceNotification = BleManager.this.enableBLEDeviceNotification(this.mGatt, this.mServiceUUID, this.mCharacteristicUUID);
            JL_Log.m62341w(BleManager.TAG, String.format(Locale.getDefault(), "enableBLEDeviceNotification ===> %s, service uuid = %s, characteristic uuid = %s", Boolean.valueOf(zEnableBLEDeviceNotification), this.mServiceUUID, this.mCharacteristicUUID));
            if (zEnableBLEDeviceNotification) {
                BleManager.this.mHandler.removeMessages(4115);
                BleManager.this.mHandler.sendMessageDelayed(BleManager.this.mHandler.obtainMessage(4115, this.mGatt.getDevice()), 10000L);
            } else {
                BluetoothGatt bluetoothGatt = this.mGatt;
                if (bluetoothGatt != null) {
                    BleManager.this.disconnectBleDevice(bluetoothGatt.getDevice());
                }
            }
        }
    }

    private BleManager() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mBluetoothAdapter = defaultAdapter;
        if (defaultAdapter != null) {
            this.mBluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m63813a(BleDevice bleDevice, BleDevice bleDevice2) {
        if (bleDevice == null && bleDevice2 == null) {
            return 0;
        }
        if (bleDevice == null) {
            return 1;
        }
        if (bleDevice2 == null) {
            return -1;
        }
        return Long.compare(bleDevice2.getConnectedTime(), bleDevice.getConnectedTime());
    }

    private void addSendTask(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        BleDevice connectedBle = getConnectedBle(bluetoothDevice);
        if ((connectedBle != null ? connectedBle.addSendTask(uuid, uuid2, bArr, onWriteDataCallback) : false) || onWriteDataCallback == null) {
            return;
        }
        onWriteDataCallback.onBleResult(bluetoothDevice, uuid, uuid2, false, bArr);
    }

    private void clearConnectedBleDevices() {
        if (AppUtil.checkHasConnectPermission(this.mContext) && !this.mConnectedGattMap.isEmpty()) {
            HashMap map = new HashMap(this.mConnectedGattMap);
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                BleDevice bleDevice = (BleDevice) map.get((String) it.next());
                if (bleDevice != null) {
                    bleDevice.getGatt().disconnect();
                    bleDevice.getGatt().close();
                }
            }
            this.mConnectedGattMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public boolean enableBLEDeviceNotification(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2) {
        if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(this.mContext)) {
            JL_Log.m62341w(TAG, "Bluetooth gatt is null.");
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(uuid);
        if (service == null) {
            JL_Log.m62341w(TAG, "BluetoothGattService is null. uuid = " + uuid);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
        if (characteristic == null) {
            JL_Log.m62341w(TAG, "BluetoothGattCharacteristic is null. uuid = " + uuid2);
            return false;
        }
        boolean characteristicNotification = bluetoothGatt.setCharacteristicNotification(characteristic, true);
        if (characteristicNotification) {
            characteristicNotification = false;
            for (BluetoothGattDescriptor bluetoothGattDescriptor : characteristic.getDescriptors()) {
                if (BLE_UUID_NOTIFICATION_DESCRIPTOR.equals(bluetoothGattDescriptor.getUuid())) {
                    characteristicNotification = tryToWriteDescriptor(bluetoothGatt, bluetoothGattDescriptor, 0, false);
                    if (characteristicNotification) {
                        break;
                    }
                    JL_Log.m62341w(TAG, "tryToWriteDescriptor failed....");
                }
            }
        } else {
            JL_Log.m62341w(TAG, "setCharacteristicNotification is failed....");
        }
        JL_Log.m62341w(TAG, "enableBLEDeviceNotification ret : " + characteristicNotification + ", serviceUUID : " + uuid + ", characteristicUUID : " + uuid2);
        return characteristicNotification;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void filterDevice(BluetoothDevice bluetoothDevice, int i10, byte[] bArr, boolean z10) {
        if (!AppUtil.checkHasConnectPermission(this.mContext) || !isBluetoothEnable() || TextUtils.isEmpty(bluetoothDevice.getName()) || this.mDiscoveredBleDevices.contains(bluetoothDevice)) {
            return;
        }
        JL_Log.m62333d(TAG, "notify device : " + printDeviceInfo(bluetoothDevice));
        this.mDiscoveredBleDevices.add(bluetoothDevice);
        handleDiscoveryBle(bluetoothDevice, new BleScanInfo().setRawData(bArr).setRssi(i10).setEnableConnect(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BleDevice getConnectedBle(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.mConnectedGattMap.get(bluetoothDevice.getAddress());
    }

    @SuppressLint({"MissingPermission"})
    public static List<BluetoothDevice> getConnectedBleDeviceList(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || !AppUtil.checkHasConnectPermission(context) || (bluetoothManager = (BluetoothManager) context.getSystemService(com.jieli.bluetooth_connect.constant.BluetoothConstant.BLUETOOTH_MANAGER)) == null) {
            return null;
        }
        return bluetoothManager.getConnectedDevices(7);
    }

    public static BleManager getInstance() {
        if (instance == null) {
            synchronized (BleManager.class) {
                try {
                    if (instance == null) {
                        instance = new BleManager();
                        JL_Log.m62341w(TAG, "init BleManager.. " + instance);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private List<BleDevice> getSortList() {
        if (this.mConnectedGattMap.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.mConnectedGattMap.values());
        Collections.sort(arrayList, new Comparator() { // from class: com.qix.library.ota.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BleManager.m63813a((BleDevice) obj, (BleDevice) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBleConnectedEvent(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            JL_Log.m62335e(TAG, "-handleBleConnectedEvent- device is null.");
            return;
        }
        stopChangeMtu();
        getConnectedBle(bluetoothDevice).startSendDataThread();
        handleBleConnection(bluetoothDevice, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBleConnection(BluetoothDevice bluetoothDevice, int i10) {
        if (i10 == 0 || i10 == 2) {
            this.mHandler.removeMessages(4115);
            this.startConnectTime = 0L;
        } else if (i10 == 1) {
            this.startConnectTime = System.currentTimeMillis();
        }
        JL_Log.m62337i(TAG, "handleBleConnection >> device : " + printDeviceInfo(bluetoothDevice) + ", status : " + i10);
        this.mCallbackManager.onBleConnection(bluetoothDevice, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
        this.mCallbackManager.onDiscoveryBle(bluetoothDevice, bleScanInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        filterDevice(bluetoothDevice, i10, bArr, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.mContext, bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putConnectedGattInMap(String str, BluetoothGatt bluetoothGatt) {
        if (!BluetoothAdapter.checkBluetoothAddress(str) || bluetoothGatt == null) {
            return;
        }
        BleDevice bleDevice = new BleDevice(this.mContext, bluetoothGatt);
        bleDevice.setConnectedTime(System.currentTimeMillis());
        this.mConnectedGattMap.put(str, bleDevice);
        if (this.mUsingDevice == null) {
            this.mUsingDevice = bluetoothGatt.getDevice();
        }
        JL_Log.m62337i(TAG, "putConnectedGattInMap >>>>>>>>>>>>> start");
        for (String str2 : this.mConnectedGattMap.keySet()) {
            JL_Log.m62333d(TAG, "putConnectedGattInMap >>>>>>>>>>>>> " + str2);
        }
        JL_Log.m62337i(TAG, "putConnectedGattInMap >>>>>>>>>>>>> end");
    }

    private void registerReceiver() {
        if (this.mAdapterReceiver == null) {
            this.mAdapterReceiver = new BaseBtAdapterReceiver();
            IntentFilter intentFilter = new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            this.mContext.registerReceiver(this.mAdapterReceiver, intentFilter);
        }
    }

    private BleDevice removeConnectedBle(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            return null;
        }
        BleDevice bleDeviceRemove = this.mConnectedGattMap.remove(str);
        if (bleDeviceRemove != null) {
            bleDeviceRemove.stopSendDataThread();
            if (this.mConnectedGattMap.isEmpty()) {
                setConnectedBtDevice(null);
                return bleDeviceRemove;
            }
            if (bleDeviceRemove.getGatt().getDevice() != null && BluetoothUtil.deviceEquals(bleDeviceRemove.getGatt().getDevice(), getConnectedBtDevice())) {
                setConnectedBtDevice(getSortList().get(0).getGatt().getDevice());
            }
        }
        return bleDeviceRemove;
    }

    private void setConnectedBtDevice(BluetoothDevice bluetoothDevice) {
        this.mUsingDevice = bluetoothDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectingBtDevice(BluetoothDevice bluetoothDevice) {
        this.mConnectingBtDevice = bluetoothDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void startChangeMtu(BluetoothGatt bluetoothGatt, int i10) {
        if (bluetoothGatt == null || !AppUtil.checkHasConnectPermission(this.mContext)) {
            JL_Log.m62341w(TAG, "-startChangeMtu- param is error.");
            return;
        }
        BluetoothDevice device = bluetoothGatt.getDevice();
        if (device == null) {
            JL_Log.m62341w(TAG, "-startChangeMtu- device is null.");
            return;
        }
        if (this.mHandler.hasMessages(4116)) {
            JL_Log.m62341w(TAG, "-startChangeMtu- Adjusting the MTU for BLE");
            return;
        }
        boolean zRequestMtu = i10 > 20 ? bluetoothGatt.requestMtu(i10 + 3) : false;
        JL_Log.m62333d(TAG, "-startChangeMtu- ret = " + zRequestMtu);
        if (!zRequestMtu) {
            handleBleConnectedEvent(device);
        } else {
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(4116, device), 10000L);
        }
    }

    private void startConnectTimeout(BluetoothDevice bluetoothDevice) {
        if (this.mHandler.hasMessages(4113)) {
            return;
        }
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(4113, bluetoothDevice), 40000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopChangeMtu() {
        this.mHandler.removeMessages(4116);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopConnectTimeout() {
        if (this.mHandler.hasMessages(4113)) {
            this.mHandler.removeMessages(4113);
        }
    }

    private void syncSystemBleDevice() {
        List<BluetoothDevice> connectedBleDeviceList = getConnectedBleDeviceList(this.mContext);
        if (connectedBleDeviceList == null || connectedBleDeviceList.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : connectedBleDeviceList) {
            if (!BluetoothUtil.deviceEquals(bluetoothDevice, this.mUsingDevice) && !this.mDiscoveredBleDevices.contains(bluetoothDevice)) {
                this.mDiscoveredBleDevices.add(bluetoothDevice);
                handleDiscoveryBle(bluetoothDevice, new BleScanInfo().setEnableConnect(true));
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToWriteDescriptor(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10, boolean z10) {
        if (!AppUtil.checkHasConnectPermission(this.mContext)) {
            return false;
        }
        if (!z10) {
            z10 = bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            String str = TAG;
            JL_Log.m62337i(str, "..descriptor : .setValue  ret : " + z10);
            if (z10) {
                i10 = 0;
            } else {
                i10++;
                if (i10 >= 3) {
                    return false;
                }
                JL_Log.m62337i(str, "-tryToWriteDescriptor- : retryCount : " + i10 + ", isSkipSetValue :  false");
                SystemClock.sleep(50L);
                tryToWriteDescriptor(bluetoothGatt, bluetoothGattDescriptor, i10, false);
            }
        }
        if (z10) {
            z10 = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
            String str2 = TAG;
            JL_Log.m62337i(str2, "..bluetoothGatt : .writeDescriptor  ret : " + z10);
            if (!z10) {
                int i11 = i10 + 1;
                if (i11 >= 3) {
                    return false;
                }
                JL_Log.m62337i(str2, "-tryToWriteDescriptor- 2222 : retryCount : " + i11 + ", isSkipSetValue :  true");
                SystemClock.sleep(50L);
                tryToWriteDescriptor(bluetoothGatt, bluetoothGattDescriptor, i11, true);
            }
        }
        return z10;
    }

    private void unregisterReceiver() {
        BaseBtAdapterReceiver baseBtAdapterReceiver = this.mAdapterReceiver;
        if (baseBtAdapterReceiver != null) {
            this.mContext.unregisterReceiver(baseBtAdapterReceiver);
            this.mAdapterReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wakeupSendThread(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, int i10, byte[] bArr) {
        BleDevice connectedBle = getConnectedBle(bluetoothGatt.getDevice());
        if (connectedBle != null) {
            SendBleDataThread.BleSendTask bleSendTask = new SendBleDataThread.BleSendTask(bluetoothGatt, uuid, uuid2, bArr, null);
            bleSendTask.setStatus(i10);
            connectedBle.wakeupSendThread(bleSendTask);
        }
    }

    @SuppressLint({"MissingPermission"})
    public boolean connectBleDevice(BluetoothDevice bluetoothDevice) {
        BluetoothGatt bluetoothGattConnectGatt;
        boolean z10 = false;
        if (bluetoothDevice != null && AppUtil.checkHasConnectPermission(this.mContext)) {
            if (this.mConnectingBtDevice != null) {
                JL_Log.m62335e(TAG, "BleDevice is connecting, please wait.");
                return isConnectingDevice(bluetoothDevice);
            }
            if (isBleScanning()) {
                stopLeScan();
            }
            try {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.mContext, false, this.mBluetoothGattCallback, 2);
            } catch (Exception e10) {
                e10.printStackTrace();
                bluetoothGattConnectGatt = null;
            }
            z10 = bluetoothGattConnectGatt != null;
            if (z10) {
                setConnectingBtDevice(bluetoothDevice);
                handleBleConnection(bluetoothDevice, 1);
                startConnectTimeout(bluetoothDevice);
                JL_Log.m62333d(TAG, "connect start...." + printDeviceInfo(bluetoothDevice));
            }
        }
        return z10;
    }

    public void destroy() {
        JL_Log.m62341w(TAG, ">>>>>>>>>>>>>>destroy >>>>>>>>>>>>>>> ");
        unregisterReceiver();
        stopConnectTimeout();
        clearConnectedBleDevices();
        if (isBleScanning()) {
            stopLeScan();
        }
        this.mDiscoveredBleDevices.clear();
        this.mCallbackManager.release();
        this.mHandler.removeCallbacksAndMessages(null);
        instance = null;
    }

    @SuppressLint({"MissingPermission"})
    public void disconnectBleDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !AppUtil.checkHasConnectPermission(this.mContext)) {
            return;
        }
        BleDevice bleDeviceRemoveConnectedBle = removeConnectedBle(bluetoothDevice);
        String str = TAG;
        JL_Log.m62337i(str, "disconnectBleDevice : " + printDeviceInfo(bluetoothDevice) + ", " + bleDeviceRemoveConnectedBle);
        if (bleDeviceRemoveConnectedBle == null) {
            JL_Log.m62337i(str, "disconnectBleDevice : It is not a connected device.");
        } else if (BluetoothUtil.isBluetoothEnable()) {
            bleDeviceRemoveConnectedBle.getGatt().disconnect();
        }
    }

    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        BleDevice connectedBle = getConnectedBle(bluetoothDevice);
        if (connectedBle == null) {
            return 0;
        }
        return connectedBle.getMtu();
    }

    public BluetoothDevice getConnectedBLEDevice(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            return null;
        }
        List<BluetoothDevice> connectedDeviceList = getConnectedDeviceList();
        if (connectedDeviceList.isEmpty()) {
            return null;
        }
        for (BluetoothDevice bluetoothDevice : connectedDeviceList) {
            if (bluetoothDevice.getAddress().equals(str)) {
                return bluetoothDevice;
            }
        }
        return null;
    }

    public BluetoothDevice getConnectedBtDevice() {
        return this.mUsingDevice;
    }

    public BluetoothGatt getConnectedBtGatt(BluetoothDevice bluetoothDevice) {
        BleDevice connectedBle = getConnectedBle(bluetoothDevice);
        if (connectedBle == null) {
            return null;
        }
        return connectedBle.getGatt();
    }

    public List<BluetoothDevice> getConnectedDeviceList() {
        if (this.mConnectedGattMap.isEmpty()) {
            return new ArrayList();
        }
        List<BleDevice> sortList = getSortList();
        ArrayList arrayList = new ArrayList();
        for (BleDevice bleDevice : sortList) {
            if (bleDevice != null && bleDevice.getGatt().getDevice() != null) {
                arrayList.add(bleDevice.getGatt().getDevice());
            }
        }
        return arrayList;
    }

    public void init(Context context) {
        this.mContext = (Context) CommonUtil.checkNotNull(context);
        this.mReConnectHelper = new ReConnectHelper(context, this);
        registerReceiver();
    }

    public boolean isBleScanning() {
        return this.isBleScanning;
    }

    public boolean isBluetoothEnable() {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public boolean isConnectedDevice(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            return false;
        }
        List<BluetoothDevice> connectedDeviceList = getConnectedDeviceList();
        if (connectedDeviceList.isEmpty()) {
            return false;
        }
        Iterator<BluetoothDevice> it = connectedDeviceList.iterator();
        while (it.hasNext()) {
            if (it.next().getAddress().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isConnecting() {
        return this.mConnectingBtDevice != null;
    }

    public boolean isConnectingDevice(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(this.mConnectingBtDevice, bluetoothDevice);
    }

    public boolean isMatchReConnectDevice(String str, String str2) {
        return this.mReConnectHelper.isMatchAddress(str, str2);
    }

    public void reconnectDevice(String str, boolean z10) {
        String str2 = TAG;
        JL_Log.m62333d(str2, "reconnectDevice : address = " + str + ", isUseAdv = " + z10);
        boolean zPutParam = this.mReConnectHelper.putParam(new ReConnectHelper.ReconnectParam(str, z10));
        StringBuilder sb2 = new StringBuilder("reconnectDevice : ret = ");
        sb2.append(zPutParam);
        JL_Log.m62333d(str2, sb2.toString());
    }

    public void registerBleEventCallback(BleEventCallback bleEventCallback) {
        this.mCallbackManager.registerBleEventCallback(bleEventCallback);
    }

    @SuppressLint({"MissingPermission"})
    public boolean startLeScan(long j10) {
        boolean zStartLeScan = false;
        if (this.mBluetoothAdapter != null && AppUtil.checkHasScanPermission(this.mContext) && isBluetoothEnable() && AppUtil.isHasLocationPermission(this.mContext)) {
            if (j10 <= 0) {
                j10 = 12000;
            }
            zStartLeScan = true;
            if (this.isBleScanning) {
                JL_Log.m62337i(TAG, "scanning ble .....");
                BluetoothLeScanner bluetoothLeScanner = this.mBluetoothLeScanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.flushPendingScanResults(this.mScanCallback);
                }
                this.mDiscoveredBleDevices.clear();
                this.mHandler.removeMessages(4112);
                this.mHandler.sendEmptyMessageDelayed(4112, j10);
                syncSystemBleDevice();
                return true;
            }
            if (this.mBluetoothLeScanner != null) {
                this.mBluetoothLeScanner.startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(1).setMatchMode(1).build(), this.mScanCallback);
            } else {
                zStartLeScan = this.mBluetoothAdapter.startLeScan(this.mLeScanCallback);
            }
            JL_Log.m62337i(TAG, "startLeScan : " + zStartLeScan + ", timeout = " + j10);
            if (zStartLeScan) {
                this.mDiscoveredBleDevices.clear();
                this.mHandler.removeMessages(4112);
                this.mHandler.sendEmptyMessageDelayed(4112, j10);
                syncSystemBleDevice();
            }
        }
        return zStartLeScan;
    }

    @SuppressLint({"MissingPermission"})
    public void stopLeScan() {
        if (this.mBluetoothAdapter != null && isBluetoothEnable() && AppUtil.checkHasScanPermission(this.mContext) && isBleScanning()) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.mBluetoothLeScanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(this.mScanCallback);
                } else {
                    this.mBluetoothAdapter.stopLeScan(this.mLeScanCallback);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.mHandler.removeMessages(4112);
            this.mHandler.removeMessages(4114);
        }
    }

    public void unregisterBleEventCallback(BleEventCallback bleEventCallback) {
        this.mCallbackManager.unregisterBleEventCallback(bleEventCallback);
    }

    public void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        addSendTask(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
    }

    public boolean isConnectedDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return isConnectedDevice(bluetoothDevice.getAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BleDevice removeConnectedBle(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return removeConnectedBle(bluetoothDevice.getAddress());
    }
}

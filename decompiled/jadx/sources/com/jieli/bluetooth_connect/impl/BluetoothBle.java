package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.os.SystemClock;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleCharacteristic;
import com.jieli.bluetooth_connect.bean.ble.BleConnectParam;
import com.jieli.bluetooth_connect.bean.ble.BleDevice;
import com.jieli.bluetooth_connect.bean.ble.BleSendParam;
import com.jieli.bluetooth_connect.bean.ble.BleSendTask;
import com.jieli.bluetooth_connect.bean.ble.BoundDeviceParam;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBle;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import com.jieli.bluetooth_connect.tool.ble.SendBleDataThread;
import com.jieli.bluetooth_connect.tool.callback.BleEventCbManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import com.jieli.bluetooth_connect.util.UuidUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothBle extends BluetoothBase implements IBluetoothBle {
    private static final long CONNECTION_TIMEOUT_THRESHOLD = 25000;
    private static final int FAST_BOND_LIMIT_TIME = 3000;
    private static final int MSG_ADJUST_BLE_MTU_TIMEOUT = 12291;
    private static final int MSG_CONNECT_BLE_TIMEOUT = 12289;
    private static final int MSG_DISCONNECT_BLE_TIMEOUT = 12292;
    private static final int MSG_DISCOVERY_SERVICE_TIMEOUT = 12290;
    private static final int MSG_RECONNECT_BLE = 12293;
    private static final int RECONNECT_BLE_DELAY = 2000;
    private static volatile BluetoothBle instance;
    private volatile BluetoothDevice bluetoothDevice;
    private volatile BoundDeviceParam boundDeviceParam;
    private BluetoothBleReceiver mBluetoothBleReceiver;
    private SendBleDataThread mSendBleDataThread;
    private final Map<String, BleDevice> bleDeviceMap = Collections.synchronizedMap(new HashMap());
    private final BleEventCbManager mBleEventCbManager = new BleEventCbManager();
    private final Queue<BleCharacteristic> characteristicsTaskQueue = new LinkedList();
    private long connectTime = 0;
    private final Handler uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.impl.c
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return BluetoothBle.m61804c(this.f64213a, message);
        }
    });
    private final OnBtDevicePairListener mOnBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.2
        @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
        public void onAdapterStatus(boolean z10, boolean z11) {
        }

        @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
        public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i10) {
            if (BluetoothBle.this.boundDeviceParam == null || !BluetoothBle.this.boundDeviceParam.isSameDevice(bluetoothDevice)) {
                return;
            }
            JL_Log.m61886d(BluetoothBle.this.TAG, "onBondStatus", "device : " + bluetoothDevice + ", status : " + BluetoothUtil.printBoundState(i10));
            BluetoothBle bluetoothBle = BluetoothBle.this;
            if (i10 != 10) {
                bluetoothBle.onBleBond(bluetoothDevice, i10);
                return;
            }
            long startTime = bluetoothBle.boundDeviceParam.getStartTime();
            boolean z10 = startTime > 0;
            long currentTime = z10 ? ConnectUtil.getCurrentTime() - startTime : 0L;
            if (z10 && currentTime < 3000 && !BluetoothBle.this.boundDeviceParam.isOverLimit()) {
                SystemClock.sleep(300L);
                if (BluetoothBle.this.startBleBond(bluetoothDevice)) {
                    JL_Log.m61886d(BluetoothBle.this.TAG, "onBondStatus", "restart bond device. failedCount ： " + BluetoothBle.this.boundDeviceParam.getRetryCount());
                    return;
                }
            }
            BluetoothBle.this.onBleBond(bluetoothDevice, 10);
        }

        @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
        public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        }

        @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
        public void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo) {
            if (BluetoothBle.this.boundDeviceParam == null || !BluetoothBle.this.boundDeviceParam.isSameDevice(bluetoothDevice)) {
                return;
            }
            BluetoothBle.this.onBleBond(bluetoothDevice, 10);
        }
    };
    private final BluetoothGattCallback mBluetoothGattCallback = new BluetoothGattCallback() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.3
        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                return;
            }
            BluetoothBle.this.onCharacteristicChangedCb(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                return;
            }
            BluetoothBle.this.onCharacteristicReadCb(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue(), i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            UUID uuid = bluetoothGattCharacteristic.getService().getUuid();
            UUID uuid2 = bluetoothGattCharacteristic.getUuid();
            byte[] value = bluetoothGattCharacteristic.getValue();
            BluetoothBle bluetoothBle = BluetoothBle.this;
            JL_Log.m61890i(bluetoothBle.TAG, "onCharacteristicWrite", ConnectUtil.formatString(">>> device = %s, service = %s, characteristic = %s, status = %d,\n data : [%s].", bluetoothBle.printDeviceInfo(bluetoothGatt.getDevice(), false), UuidUtil.read16BitUUID(uuid), UuidUtil.read16BitUUID(uuid2), Integer.valueOf(i10), CHexConverter.byte2HexStr(value)));
            BluetoothBle.this.wakeUpSendDataThread(device, uuid, uuid2, i10, value);
            BluetoothBle.this.mBleEventCbManager.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i10);
            BluetoothBle.this.mBleEventCbManager.onBleWriteStatus(bluetoothGatt.getDevice(), uuid, uuid2, value, i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            BluetoothBle bluetoothBle = BluetoothBle.this;
            JL_Log.m61890i(bluetoothBle.TAG, "onConnectionStateChange", ConnectUtil.formatString("device: %s, status = %d, newState = %d.", bluetoothBle.printDeviceInfo(device), Integer.valueOf(i10), Integer.valueOf(i11)));
            BluetoothBle.this.handleBleConnection(bluetoothGatt, i10, i11);
        }

        public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            BluetoothBle bluetoothBle = BluetoothBle.this;
            JL_Log.m61894w(bluetoothBle.TAG, "onConnectionUpdated", ConnectUtil.formatString("device: %s, interval = %d, latency = %d, timeout = %d, status = %d.", bluetoothBle.printDeviceInfo(device), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)));
            BluetoothBle.this.mBleEventCbManager.onConnectionUpdatedCallback(bluetoothGatt, i10, i11, i12, i13);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            BluetoothBle.this.mBleEventCbManager.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            UUID uuid;
            UUID uuid2;
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattDescriptor == null || bluetoothGattDescriptor.getCharacteristic() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            BluetoothBle.this.mBleEventCbManager.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i10);
            BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
            if (characteristic != null) {
                uuid = characteristic.getUuid();
                uuid2 = characteristic.getService().getUuid();
            } else {
                uuid = null;
                uuid2 = null;
            }
            JL_Log.m61886d(BluetoothBle.this.TAG, "onDescriptorWrite", ConnectUtil.formatString("device: %s, serviceUUID: %s, characteristicUuid: %s, status = %d.", device, uuid2 != null ? UuidUtil.read16BitUUID(uuid2) : "", uuid != null ? UuidUtil.read16BitUUID(uuid) : "", Integer.valueOf(i10)));
            BluetoothBle.this.onBleNotificationStatus(device, uuid2, uuid, i10 == 0);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            int i12 = i10 - 3;
            JL_Log.m61890i(BluetoothBle.this.TAG, "onMtuChanged", "device : " + BluetoothBle.this.printDeviceInfo(device) + ", real mtu = " + i12 + ", status = " + i11);
            BluetoothBle.this.mBleEventCbManager.onMtuChanged(bluetoothGatt, i10, i11);
            BluetoothBle bluetoothBle = BluetoothBle.this;
            bluetoothBle.changeBleMtu(device, i12, i11, bluetoothBle.uiHandler.hasMessages(12291));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onPhyRead(BluetoothGatt bluetoothGatt, int i10, int i11, int i12) {
            JL_Log.m61886d(BluetoothBle.this.TAG, "onPhyRead", ConnectUtil.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
            BluetoothBle.this.mBleEventCbManager.onPhyRead(bluetoothGatt, i10, i11, i12);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i10, int i11, int i12) {
            JL_Log.m61886d(BluetoothBle.this.TAG, "onPhyUpdate", ConnectUtil.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
            BluetoothBle.this.mBleEventCbManager.onPhyUpdate(bluetoothGatt, i10, i11, i12);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i10, int i11) {
            BluetoothBle.this.mBleEventCbManager.onReadRemoteRssi(bluetoothGatt, i10, i11);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i10) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            JL_Log.m61886d(BluetoothBle.this.TAG, "onReliableWriteCompleted", "device : " + BluetoothBle.this.printDeviceInfo(device, false));
            BluetoothBle.this.mBleEventCbManager.onReliableWriteCompleted(bluetoothGatt, i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServiceChanged(BluetoothGatt bluetoothGatt) {
            BluetoothBle.this.mBleEventCbManager.onServiceChanged(bluetoothGatt);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            BluetoothBle bluetoothBle = BluetoothBle.this;
            bluetoothBle.removeTimeoutTask(bluetoothBle.uiHandler, 12290);
            BluetoothUtil.printBleGattServices(BluetoothBle.this.getContext(), device, bluetoothGatt, i10);
            BluetoothBle.this.onBleServiceDiscovery(bluetoothGatt, i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10, byte[] bArr) {
            BluetoothBle.this.mBleEventCbManager.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i10);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
            BluetoothBle.this.onCharacteristicChangedCb(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i10) {
            BluetoothBle.this.onCharacteristicReadCb(bluetoothGatt, bluetoothGattCharacteristic, bArr, i10);
        }
    };

    public class BluetoothBleReceiver extends BroadcastReceiver {
        private BluetoothBleReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.getClass();
            switch (action) {
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    if (intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1) != intExtra && intExtra == 10) {
                        BluetoothBle.this.clearDevices();
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.ACL_CONNECTED":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    JL_Log.m61886d(BluetoothBle.this.TAG, "ACTION_ACL_CONNECTED", "device : " + BluetoothBle.this.printDeviceInfo(bluetoothDevice));
                    break;
                case "android.bluetooth.device.action.ACL_DISCONNECTED":
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    JL_Log.m61886d(BluetoothBle.this.TAG, "ACTION_ACL_DISCONNECTED", "device : " + BluetoothBle.this.printDeviceInfo(bluetoothDevice2));
                    break;
            }
        }
    }

    private BluetoothBle() {
        registerReceiver();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m61802a(BluetoothBle bluetoothBle, BluetoothDevice bluetoothDevice, BleCharacteristic bleCharacteristic) {
        if (bluetoothBle.switchBleCharacteristic(bluetoothBle.getDeviceGatt(bluetoothDevice), bleCharacteristic)) {
            return;
        }
        JL_Log.m61886d(bluetoothBle.TAG, "enableBleCharacteristic", "Failed to enable characteristic.");
        bluetoothBle.tryToDisconnectDevice(bluetoothDevice);
    }

    private BleDevice addBleDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice != null) {
            return bleDevice;
        }
        BleDevice bleDevice2 = new BleDevice(bluetoothDevice, bleConnectParam);
        this.bleDeviceMap.put(bluetoothDevice.getAddress(), bleDevice2);
        return bleDevice2;
    }

    private void addSendTask(BleSendTask bleSendTask) {
        OnWriteDataCallback callback;
        if (((this.mSendBleDataThread == null || !isConnectedGattDevice(bleSendTask.getDevice())) ? false : this.mSendBleDataThread.addSendTask(bleSendTask)) || (callback = bleSendTask.getCallback()) == null) {
            return;
        }
        callback.onBleResult(bleSendTask.getDevice(), bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), false, bleSendTask.getData());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m61803b(BluetoothBle bluetoothBle, BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i10) {
        bluetoothBle.executeTimeoutTask(bluetoothBle.uiHandler, 12291, bluetoothDevice, 6000L);
        boolean zRequestMtu = bluetoothGatt.requestMtu(i10 + 3);
        JL_Log.m61886d(bluetoothBle.TAG, "requestBleMtu", ConnectUtil.formatString("Request MTU operation result: %s", Boolean.valueOf(zRequestMtu)));
        if (zRequestMtu) {
            return;
        }
        bluetoothBle.changeBleMtu(bluetoothDevice, 20, 0);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m61804c(BluetoothBle bluetoothBle, Message message) {
        BluetoothDevice bluetoothDevice;
        BleDevice bleDevice;
        BluetoothGatt bluetoothGatt;
        BluetoothDevice bluetoothDevice2;
        BluetoothGatt deviceGatt;
        bluetoothBle.getClass();
        switch (message.what) {
            case 12289:
                Object obj = message.obj;
                if (obj instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj;
                    JL_Log.m61886d(bluetoothBle.TAG, "MSG_CONNECT_BLE_TIMEOUT", "device : " + bluetoothBle.printDeviceInfo(bluetoothDevice3));
                    bluetoothBle.tryToDisconnectDevice(bluetoothDevice3);
                    return true;
                }
                return false;
            case 12290:
                Object obj2 = message.obj;
                if ((obj2 instanceof BluetoothDevice) && (bleDevice = bluetoothBle.getBleDevice((bluetoothDevice = (BluetoothDevice) obj2))) != null && (bluetoothGatt = bleDevice.getBluetoothGatt()) != null) {
                    JL_Log.m61886d(bluetoothBle.TAG, "MSG_DISCOVERY_SERVICE_TIMEOUT", "device : " + bluetoothBle.printDeviceInfo(bluetoothDevice));
                    List<BluetoothGattService> services = bluetoothGatt.getServices();
                    if (services != null && !services.isEmpty()) {
                        bluetoothBle.onBleServiceDiscovery(bluetoothGatt, 0);
                        return true;
                    }
                    if (bleDevice.isOverRetryLimit()) {
                        bluetoothBle.tryToDisconnectDevice(bluetoothDevice);
                        return true;
                    }
                    bluetoothBle.reconnectBleDevice(bluetoothDevice);
                    return true;
                }
                return false;
            case 12291:
                Object obj3 = message.obj;
                if (obj3 instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice4 = (BluetoothDevice) obj3;
                    JL_Log.m61886d(bluetoothBle.TAG, "MSG_ADJUST_BLE_MTU_TIMEOUT", "device: " + bluetoothBle.printDeviceInfo(bluetoothDevice4));
                    bluetoothBle.changeBleMtu(bluetoothDevice4, 20, 0);
                    return true;
                }
                return false;
            case 12292:
                Object obj4 = message.obj;
                if ((obj4 instanceof BluetoothDevice) && (deviceGatt = bluetoothBle.getDeviceGatt((bluetoothDevice2 = (BluetoothDevice) obj4))) != null) {
                    JL_Log.m61886d(bluetoothBle.TAG, "MSG_DISCONNECT_BLE_TIMEOUT", "device: " + bluetoothBle.printDeviceInfo(bluetoothDevice2));
                    bluetoothBle.closeGatt(deviceGatt);
                    bluetoothBle.notifyBleConnectStatus(bluetoothDevice2, 0);
                    return true;
                }
                return false;
            case 12293:
                Object obj5 = message.obj;
                if (obj5 instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice5 = (BluetoothDevice) obj5;
                    BleDevice bleDevice2 = bluetoothBle.getBleDevice(bluetoothDevice5);
                    BleConnectParam bleConnectParam = bleDevice2 == null ? bluetoothBle.getBluetoothOption().getBleConnectParam() : bleDevice2.getConnectParam();
                    JL_Log.m61886d(bluetoothBle.TAG, "MSG_RECONNECT_BLE", "device: " + bluetoothBle.printDeviceInfo(bluetoothDevice5));
                    if (bluetoothBle.connectBLEDevice(bluetoothDevice5, bleConnectParam)) {
                        return true;
                    }
                    bluetoothBle.notifyBleConnectStatus(bluetoothDevice5, 0);
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeBleMtu(BluetoothDevice bluetoothDevice, int i10, int i11, boolean z10) {
        removeTimeoutTask(this.uiHandler, 12291);
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice != null && i11 == 0) {
            bleDevice.setBleMtu(i10);
        }
        this.mBleEventCbManager.onBleMtuChanged(bluetoothDevice, i10, i11);
        if (bleDevice != null && bleDevice.getConnection() == 1 && z10) {
            dealWithBleConnected(bluetoothDevice, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void clearDevices() {
        for (BluetoothDevice bluetoothDevice : getConnectedBleDevices()) {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (deviceGatt != null) {
                if (BluetoothUtil.isBluetoothEnable()) {
                    deviceGatt.disconnect();
                    closeGatt(deviceGatt);
                }
                this.mBleEventCbManager.onBleConnection(bluetoothDevice, 0);
            }
        }
        this.bleDeviceMap.clear();
        stopSendDataThread();
    }

    @SuppressLint({"MissingPermission"})
    private void closeGatt(BluetoothGatt bluetoothGatt) {
        if (isBtConnectPermissionDenied()) {
            return;
        }
        BluetoothUtil.refreshBleDeviceCache(getContext(), bluetoothGatt);
        bluetoothGatt.close();
    }

    @SuppressLint({"MissingPermission"})
    private BluetoothGatt connectBluetoothGatt(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        BluetoothGatt bluetoothGattConnectGatt;
        Context context = getContext();
        int transport = bleConnectParam.getTransport();
        int preferredPhy = bleConnectParam.getPreferredPhy();
        JL_Log.m61886d(this.TAG, "connectBluetoothGatt", "device : " + bluetoothDevice + ", transport : " + BluetoothUtil.printTransport(transport) + ", preferredPhy : " + preferredPhy);
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 > 26) {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(context, false, this.mBluetoothGattCallback, transport, preferredPhy, this.uiHandler);
            } else {
                BluetoothGattCallback bluetoothGattCallback = this.mBluetoothGattCallback;
                bluetoothGattConnectGatt = i10 == 26 ? bluetoothDevice.connectGatt(context, false, bluetoothGattCallback, transport, preferredPhy) : bluetoothDevice.connectGatt(context, false, bluetoothGattCallback, transport);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            bluetoothGattConnectGatt = null;
        }
        if (bluetoothGattConnectGatt == null) {
            JL_Log.m61890i(this.TAG, "connectBluetoothGatt", "Failed to connect ble.");
            return null;
        }
        if (!bleConnectParam.isAutoConnectBle() || bluetoothGattConnectGatt.connect()) {
            return bluetoothGattConnectGatt;
        }
        JL_Log.m61890i(this.TAG, "connectBluetoothGatt", "Automatic connection failed.");
        return null;
    }

    private void dealWithBleConnected(BluetoothDevice bluetoothDevice, boolean z10) {
        JL_Log.m61886d(this.TAG, "dealWithBleConnected", "device = " + printDeviceInfo(bluetoothDevice) + ", isNeedChangeMtu = " + z10);
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice == null) {
            return;
        }
        if (z10 && requestBleMtu(bluetoothDevice, bleDevice.getConnectParam().getRequestMtu())) {
            return;
        }
        if (bleDevice.getConnectParam().isUseBleBondWay()) {
            startBleBond(bluetoothDevice);
        }
        notifyBleConnectStatus(bluetoothDevice, 2);
    }

    private void enableBleCharacteristic(final BluetoothDevice bluetoothDevice) {
        if (this.characteristicsTaskQueue.isEmpty()) {
            JL_Log.m61886d(this.TAG, "enableBleCharacteristic", "characteristicsTaskQueue is empty.");
            dealWithBleConnected(bluetoothDevice);
            return;
        }
        final BleCharacteristic bleCharacteristicPeek = this.characteristicsTaskQueue.peek();
        JL_Log.m61886d(this.TAG, "enableBleCharacteristic", "next task. " + bleCharacteristicPeek);
        runOnMainThread(this.uiHandler, new Runnable() { // from class: com.jieli.bluetooth_connect.impl.b
            @Override // java.lang.Runnable
            public final void run() {
                BluetoothBle.m61802a(this.f64210a, bluetoothDevice, bleCharacteristicPeek);
            }
        });
    }

    private BleDevice getBleDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.bleDeviceMap.get(bluetoothDevice.getAddress());
    }

    private BluetoothGattDescriptor getCccd(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
        if (bluetoothGattCharacteristic == null || (i10 & bluetoothGattCharacteristic.getProperties()) == 0) {
            return null;
        }
        return bluetoothGattCharacteristic.getDescriptor(BluetoothConstant.UUID_CLIENT_CHARACTERISTIC_CONFIG);
    }

    public static BluetoothBle getInstance() {
        if (instance == null) {
            synchronized (BluetoothBle.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothBle();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void handleACLDisconnect(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !isConnectedGattDevice(bluetoothDevice)) {
            return;
        }
        JL_Log.m61886d(this.TAG, "handleACLDisconnect", ConnectUtil.formatString("Ready to disconnect device[%s].", bluetoothDevice));
        disconnectBLEDevice(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void handleBleConnection(BluetoothGatt bluetoothGatt, int i10, int i11) {
        BleDevice bleDevice;
        this.mBleEventCbManager.onConnectionStateChange(bluetoothGatt, i10, i11);
        BluetoothDevice device = bluetoothGatt.getDevice();
        boolean z10 = true;
        if (checkBtEnvIsInvalid("handleBleConnection", true, device) || (bleDevice = getBleDevice(device)) == null) {
            return;
        }
        if (i10 == 0 && i11 == 2) {
            bleDevice.setBluetoothGatt(bluetoothGatt);
            executeTimeoutTask(this.uiHandler, 12290, device, 6000L);
            boolean zDiscoverServices = bluetoothGatt.discoverServices();
            JL_Log.m61886d(this.TAG, "handleBleConnection", "discoverServices : " + zDiscoverServices);
            if (zDiscoverServices) {
                return;
            }
            removeTimeoutTask(this.uiHandler, 12290);
            tryToDisconnectDevice(device);
            return;
        }
        if (i11 == 1) {
            notifyBleConnectStatus(device, 1);
            return;
        }
        if (i11 == 0) {
            removeTimeoutTask(this.uiHandler, 12292);
            boolean zHasMessages = this.uiHandler.hasMessages(12293);
            if (zHasMessages) {
                removeTimeoutTask(this.uiHandler, 12293);
            }
            closeGatt(bluetoothGatt);
            bleDevice.setBluetoothGatt(null).setBleMtu(20);
            long currentTime = ConnectUtil.getCurrentTime();
            long j10 = this.connectTime;
            boolean z11 = j10 > 0;
            boolean z12 = z11 && currentTime > j10 + CONNECTION_TIMEOUT_THRESHOLD;
            if (i10 != 0) {
                JL_Log.m61890i(this.TAG, "handleBleConnection", "Error :(0x" + Integer.toHexString(i10) + "): " + GattError.parseConnectionError(i10));
            }
            if (!bleDevice.isConnected()) {
                if (!zHasMessages && (i10 != 133 || !bleDevice.getConnectParam().isReconnect() || !bleDevice.getConnectParam().canRetry() || !z11 || z12)) {
                    z10 = false;
                }
                JL_Log.m61886d(this.TAG, "handleBleConnection", "mac : " + device + ", needReconnect : " + zHasMessages + ", canTimeout : " + z11 + ", timeout : " + z12 + ", isAllowReconnect = " + z10);
                if (z10) {
                    JL_Log.m61886d(this.TAG, "handleBleConnection", "retry connect ble.");
                    this.characteristicsTaskQueue.clear();
                    if (this.bluetoothDevice == null || BluetoothUtil.deviceEquals(this.bluetoothDevice, device)) {
                        bleDevice.setConnection(0);
                    } else {
                        JL_Log.m61886d(this.TAG, "handleBleConnection", "Successfully disconnected the previous device.");
                        notifyBleConnectStatus(device, 0);
                    }
                    BluetoothDevice bluetoothDevice = this.bluetoothDevice;
                    executeTimeoutTask(this.uiHandler, 12293, bluetoothDevice == null ? device : bluetoothDevice, 2000L);
                    return;
                }
            }
            JL_Log.m61886d(this.TAG, "handleBleConnection", "callback device is disconnected.");
            notifyBleConnectStatus(device, 0);
        }
    }

    private void notifyBleConnectStatus(BluetoothDevice bluetoothDevice, int i10) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice == null) {
            return;
        }
        int connection = bleDevice.getConnection();
        JL_Log.m61886d(this.TAG, "notifyBleConnectStatus", "previousState = " + BluetoothUtil.printConnectionState(connection) + ", state = " + BluetoothUtil.printConnectionState(i10) + ",\n " + bleDevice);
        if (connection == i10) {
            return;
        }
        if (i10 != 1) {
            if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBleDevice())) {
                removeTimeoutTask(this.uiHandler, 12289);
            }
            if (BluetoothUtil.deviceEquals(bluetoothDevice, this.bluetoothDevice)) {
                removeTimeoutTask(this.uiHandler, 12293);
                this.bluetoothDevice = null;
            }
            this.connectTime = 0L;
            this.characteristicsTaskQueue.clear();
        }
        bleDevice.setConnection(i10);
        BluetoothDevice connectedBleDevice = getConnectedBleDevice();
        if (i10 == 0) {
            removeDeviceFromRecord(bluetoothDevice);
            this.boundDeviceParam = null;
            List<BluetoothDevice> connectedBleDevices = getConnectedBleDevices();
            if (connectedBleDevices.isEmpty()) {
                stopSendDataThread();
            } else if (BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
                setConnectedBleDevice(connectedBleDevices.get(connectedBleDevices.size() - 1));
            }
        } else if (i10 == 2) {
            if (connectedBleDevice == null) {
                setConnectedBleDevice(bluetoothDevice);
            }
            startSendDataThread();
        }
        postBleConnection(bluetoothDevice, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBleBond(BluetoothDevice bluetoothDevice, int i10) {
        boolean zConnectBLEDevice;
        JL_Log.m61886d(this.TAG, "onBleBond", "device : " + printDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printBoundState(i10));
        if (i10 != 11) {
            if (this.boundDeviceParam != null && this.boundDeviceParam.isSameDevice(bluetoothDevice)) {
                this.boundDeviceParam.reset();
                BluetoothPair.getInstance().removeOnBtDevicePairListener(this.mOnBtDevicePairListener);
                this.boundDeviceParam = null;
            }
            BleDevice bleDevice = getBleDevice(bluetoothDevice);
            if (bleDevice != null && bleDevice.isWaitingForBoundResult()) {
                bleDevice.setWaitingForBoundResult(false);
                if (i10 == 12) {
                    bleDevice.setConnection(0);
                    zConnectBLEDevice = connectBLEDevice(bluetoothDevice, bleDevice.getConnectParam());
                } else {
                    zConnectBLEDevice = false;
                }
                if (!zConnectBLEDevice) {
                    notifyBleConnectStatus(bluetoothDevice, 0);
                }
            }
        }
        this.mBleEventCbManager.onBleBond(bluetoothDevice, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10) {
        BleCharacteristic bleCharacteristicPeek;
        this.mBleEventCbManager.onBleNotificationStatus(bluetoothDevice, uuid, uuid2, z10);
        if (!this.characteristicsTaskQueue.isEmpty() && (bleCharacteristicPeek = this.characteristicsTaskQueue.peek()) != null && bleCharacteristicPeek.getServiceUUID().equals(uuid) && bleCharacteristicPeek.getCharacteristicUUID().equals(uuid2)) {
            if (z10) {
                this.characteristicsTaskQueue.poll();
            } else if (bleCharacteristicPeek.isOverLimit()) {
                JL_Log.m61890i(this.TAG, "onBleNotificationStatus", "Failed to enable characteristic.");
                tryToDisconnectDevice(bluetoothDevice);
                return;
            }
            enableBleCharacteristic(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBleServiceDiscovery(BluetoothGatt bluetoothGatt, int i10) {
        BluetoothDevice device;
        BleDevice bleDevice;
        BluetoothGattCharacteristic characteristic;
        this.mBleEventCbManager.onServicesDiscovered(bluetoothGatt, i10);
        if (bluetoothGatt == null || bluetoothGatt.getServices() == null || bluetoothGatt.getDevice() == null || (bleDevice = getBleDevice((device = bluetoothGatt.getDevice()))) == null) {
            return;
        }
        this.characteristicsTaskQueue.clear();
        List<BleCharacteristic> bleCharacteristicList = bleDevice.getConnectParam().getBleCharacteristicList();
        if (bleCharacteristicList.isEmpty()) {
            JL_Log.m61886d(this.TAG, "onBleServiceDiscovery", "none character list. Callback connection successful.");
            dealWithBleConnected(device);
            return;
        }
        boolean z10 = false;
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            for (BleCharacteristic bleCharacteristic : bleCharacteristicList) {
                if (UuidUtil.equalUUID(bluetoothGattService.getUuid(), bleCharacteristic.getServiceUUID()) && (characteristic = bluetoothGattService.getCharacteristic(bleCharacteristic.getCharacteristicUUID())) != null && (characteristic.getProperties() & bleCharacteristic.getRequiredProperty()) != 0) {
                    boolean zHasProperty = bleCharacteristic.hasProperty(16);
                    boolean zHasProperty2 = bleCharacteristic.hasProperty(32);
                    if (zHasProperty || zHasProperty2) {
                        this.characteristicsTaskQueue.add(bleCharacteristic);
                    }
                    z10 = true;
                }
            }
        }
        JL_Log.m61886d(this.TAG, "onBleServiceDiscovery", "isServiceFound : " + z10);
        if (z10) {
            enableBleCharacteristic(device);
        } else {
            tryToDisconnectDevice(device);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCharacteristicChangedCb(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        BluetoothDevice device = bluetoothGatt.getDevice();
        UUID uuid = bluetoothGattCharacteristic.getService().getUuid();
        UUID uuid2 = bluetoothGattCharacteristic.getUuid();
        JL_Log.m61890i(this.TAG, "onCharacteristicChanged", ConnectUtil.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", printDeviceInfo(device, false), UuidUtil.read16BitUUID(uuid), UuidUtil.read16BitUUID(uuid2), CHexConverter.byte2HexStr(bArr)));
        this.mBleEventCbManager.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
        this.mBleEventCbManager.onBleDataNotify(device, uuid, uuid2, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCharacteristicReadCb(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i10) {
        JL_Log.m61890i(this.TAG, "onCharacteristicRead", ConnectUtil.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", printDeviceInfo(bluetoothGatt.getDevice(), false), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getService().getUuid()), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getUuid()), CHexConverter.byte2HexStr(bArr)));
        this.mBleEventCbManager.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i10);
    }

    private void postBleConnection(BluetoothDevice bluetoothDevice, int i10) {
        this.mBleEventCbManager.onBleConnection(bluetoothDevice, i10);
    }

    private void reconnectBleDevice(BluetoothDevice bluetoothDevice) {
        JL_Log.m61886d(this.TAG, "reconnectBleDevice", ConnectUtil.formatString("Prepare to reconnect the device[%s].", printDeviceInfo(bluetoothDevice)));
        this.bluetoothDevice = bluetoothDevice;
        executeTimeoutTask(this.uiHandler, 12293, bluetoothDevice, 6000L);
        tryToDisconnectDevice(bluetoothDevice);
    }

    private void registerReceiver() {
        if (this.mBluetoothBleReceiver == null) {
            this.mBluetoothBleReceiver = new BluetoothBleReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            getContext().registerReceiver(this.mBluetoothBleReceiver, intentFilter);
        }
    }

    private void removeDeviceFromRecord(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceRemove;
        if (bluetoothDevice == null || (bleDeviceRemove = this.bleDeviceMap.remove(bluetoothDevice.getAddress())) == null) {
            return;
        }
        BluetoothGatt bluetoothGatt = bleDeviceRemove.getBluetoothGatt();
        if (bluetoothGatt != null) {
            closeGatt(bluetoothGatt);
        }
        bleDeviceRemove.setBluetoothGatt(null).setBleMtu(20).setConnection(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean startBleBond(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        BluetoothPair bluetoothPair = BluetoothPair.getInstance();
        boolean zIsPaired = bluetoothPair.isPaired(bluetoothDevice);
        JL_Log.m61886d(this.TAG, "startBleBond", "isPaired : " + zIsPaired);
        if (zIsPaired) {
            onBleBond(bluetoothDevice, 12);
            return true;
        }
        this.boundDeviceParam = new BoundDeviceParam(bluetoothDevice).setStartTime(ConnectUtil.getCurrentTime());
        bluetoothPair.addOnBtDevicePairListener(this.mOnBtDevicePairListener);
        boolean zIsPairing = bluetoothPair.isPairing(bluetoothDevice);
        JL_Log.m61886d(this.TAG, "startBleBond", "isPairing : " + zIsPairing);
        if (!zIsPairing) {
            zIsPairing = bluetoothPair.tryToPair(bluetoothDevice);
            JL_Log.m61886d(this.TAG, "startBleBond", "tryToPair : " + zIsPairing);
        }
        if (!zIsPairing) {
            onBleBond(bluetoothDevice, 10);
        }
        return zIsPairing;
    }

    private void startSendDataThread() {
        if (this.mSendBleDataThread == null) {
            SendBleDataThread sendBleDataThread = new SendBleDataThread(this, new OnThreadStateListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.1
                @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
                public void onEnd(long j10, String str) {
                    if (BluetoothBle.this.mSendBleDataThread == null || BluetoothBle.this.mSendBleDataThread.getId() != j10) {
                        return;
                    }
                    BluetoothBle.this.mSendBleDataThread = null;
                }

                @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
                public void onStart(long j10, String str) {
                }
            });
            this.mSendBleDataThread = sendBleDataThread;
            sendBleDataThread.start();
        }
    }

    private void stopSendDataThread() {
        SendBleDataThread sendBleDataThread = this.mSendBleDataThread;
        if (sendBleDataThread != null) {
            sendBleDataThread.stopThread();
        }
    }

    private void tryToDisconnectDevice(BluetoothDevice bluetoothDevice) {
        if (disconnectBLEDevice(bluetoothDevice)) {
            return;
        }
        notifyBleConnectStatus(bluetoothDevice, 0);
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToWriteDescriptor(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i10, boolean z10) {
        if (!z10) {
            z10 = bluetoothGattDescriptor.setValue(bArr);
        }
        if (z10) {
            z10 = writeDescriptorWorkaround(bluetoothGatt, bluetoothGattDescriptor);
            JL_Log.m61886d(this.TAG, "tryToWriteDescriptor", "writeDescriptorWorkaround : " + z10);
            if (!z10) {
                int i11 = i10 + 1;
                String str = this.TAG;
                if (i11 >= 3) {
                    JL_Log.m61886d(str, "tryToWriteDescriptor", "Exceeded the number of failed retries.");
                    return false;
                }
                JL_Log.m61886d(str, "tryToWriteDescriptor", "retryCount : " + i11);
                SystemClock.sleep(100L);
                tryToWriteDescriptor(bluetoothGatt, bluetoothGattDescriptor, bArr, i11, true);
            }
        }
        return z10;
    }

    private void unregisterReceiver() {
        if (this.mBluetoothBleReceiver != null) {
            getContext().unregisterReceiver(this.mBluetoothBleReceiver);
            this.mBluetoothBleReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wakeUpSendDataThread(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i10, byte[] bArr) {
        SendBleDataThread sendBleDataThread = this.mSendBleDataThread;
        if (sendBleDataThread == null || !sendBleDataThread.isRunning()) {
            return;
        }
        this.mSendBleDataThread.wakeupSendThread(new BleSendTask(bluetoothDevice, uuid, uuid2, getBleMtu(bluetoothDevice), bArr).setStatus(i10));
    }

    @SuppressLint({"MissingPermission"})
    private boolean writeDescriptorWorkaround(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor) {
        if (bluetoothGatt == null || bluetoothGattDescriptor == null || isBtConnectPermissionDenied()) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(2);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void addOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.mBleEventCbManager.addListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        int bondState;
        BluetoothDevice connectedBleDevice;
        if (checkBtEnvIsInvalid("connectBLEDevice", bluetoothDevice) || bleConnectParam == null) {
            return false;
        }
        JL_Log.m61886d(this.TAG, "connectBLEDevice", ConnectUtil.formatString("device: %s, %s.", printDeviceInfo(bluetoothDevice), bleConnectParam));
        boolean zStartBleBond = true;
        if (isConnectedGattDevice(bluetoothDevice)) {
            JL_Log.m61890i(this.TAG, "connectBLEDevice", "Device is connected.");
            postBleConnection(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice connectingBleDevice = getConnectingBleDevice();
        if (connectingBleDevice != null) {
            JL_Log.m61890i(this.TAG, "connectBLEDevice", ConnectUtil.formatString("Connecting BLE[%s].", printDeviceInfo(connectingBleDevice)));
            if (BluetoothUtil.deviceEquals(connectingBleDevice, bluetoothDevice)) {
                return true;
            }
            JL_Log.m61890i(this.TAG, "connectBLEDevice", ConnectUtil.formatString("Disconnect the currently connected device(%s) and connect the new device(%s).", connectingBleDevice, bluetoothDevice));
            this.bluetoothDevice = bluetoothDevice;
            executeTimeoutTask(this.uiHandler, 12293, bluetoothDevice, 6000L);
            if (disconnectBLEDevice(connectingBleDevice)) {
                return true;
            }
            removeTimeoutTask(this.uiHandler, 12293);
        }
        this.connectTime = ConnectUtil.getCurrentTime();
        BleDevice bleDeviceAddBleDevice = addBleDevice(bluetoothDevice, bleConnectParam);
        if (!getBluetoothOption().isUseMultiDevice() && (connectedBleDevice = getConnectedBleDevice()) != null && !BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
            JL_Log.m61890i(this.TAG, "connectBLEDevice", ConnectUtil.formatString("The device is different from the currently connected device, so disconnect the currently connected device[%s].", printDeviceInfo(connectedBleDevice)));
            this.bluetoothDevice = bluetoothDevice;
            executeTimeoutTask(this.uiHandler, 12293, bluetoothDevice, 6000L);
            if (disconnectBLEDevice(connectedBleDevice)) {
                return true;
            }
            removeTimeoutTask(this.uiHandler, 12293);
        }
        executeTimeoutTask(this.uiHandler, 12289, bluetoothDevice, bleConnectParam.getTimeout());
        notifyBleConnectStatus(bluetoothDevice, 1);
        if (bleDeviceAddBleDevice.isConnectGattOverBrEdr() && (bondState = bluetoothDevice.getBondState()) != 12) {
            bleDeviceAddBleDevice.setWaitingForBoundResult(true);
            if (bondState == 10) {
                zStartBleBond = startBleBond(bluetoothDevice);
                JL_Log.m61886d(this.TAG, "connectBLEDevice", zStartBleBond ? ConnectUtil.formatString("Preparing to start the device(%s) pairing process.", printDeviceInfo(bluetoothDevice)) : ConnectUtil.formatString("Device(%s) pairing process failed to start.", printDeviceInfo(bluetoothDevice)));
            }
            if (!zStartBleBond) {
                notifyBleConnectStatus(bluetoothDevice, 0);
            }
            return zStartBleBond;
        }
        BluetoothGatt bluetoothGattConnectBluetoothGatt = connectBluetoothGatt(bluetoothDevice, bleConnectParam);
        if (bluetoothGattConnectBluetoothGatt == null) {
            notifyBleConnectStatus(bluetoothDevice, 0);
            return false;
        }
        JL_Log.m61886d(this.TAG, "connectBLEDevice", "start connect ble. startTime : " + this.connectTime);
        bleDeviceAddBleDevice.setBluetoothGatt(bluetoothGattConnectBluetoothGatt);
        return true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.m61890i(this.TAG, "destroy", "");
        disconnectBLEDevice(getConnectingBleDevice());
        clearDevices();
        unregisterReceiver();
        this.mBleEventCbManager.destroy();
        this.uiHandler.removeCallbacksAndMessages(null);
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        BluetoothBle bluetoothBle;
        Exception exc;
        if (checkBtEnvIsInvalid("disconnectBLEDevice", bluetoothDevice)) {
            return false;
        }
        JL_Log.m61886d(this.TAG, "disconnectBLEDevice", "device : " + printDeviceInfo(bluetoothDevice));
        try {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (BluetoothUtil.deviceEquals(getConnectingBleDevice(), bluetoothDevice)) {
                try {
                    JL_Log.m61890i(this.TAG, "disconnectBLEDevice", "Stop connecting deice. gatt = " + deviceGatt);
                    if (deviceGatt != null) {
                        deviceGatt.disconnect();
                        closeGatt(deviceGatt);
                    }
                    notifyBleConnectStatus(bluetoothDevice, 0);
                    return true;
                } catch (Exception e10) {
                    exc = e10;
                    bluetoothBle = this;
                }
            } else {
                if (deviceGatt == null) {
                    return false;
                }
                bluetoothBle = this;
                try {
                    bluetoothBle.executeTimeoutTask(this.uiHandler, 12292, bluetoothDevice, 6000L);
                    deviceGatt.disconnect();
                    return true;
                } catch (Exception e11) {
                    e = e11;
                }
            }
        } catch (Exception e12) {
            e = e12;
            bluetoothBle = this;
        }
        exc = e;
        JL_Log.m61894w(bluetoothBle.TAG, "disconnectBLEDevice", "IO Exception : " + exc);
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice == null) {
            return 0;
        }
        return bleDevice.getBleMtu();
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothDevice getConnectedBleDevice() {
        for (BleDevice bleDevice : this.bleDeviceMap.values()) {
            if (bleDevice.isConnected() && bleDevice.isUsing()) {
                return bleDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public List<BluetoothDevice> getConnectedBleDevices() {
        ArrayList arrayList = new ArrayList();
        for (BleDevice bleDevice : this.bleDeviceMap.values()) {
            if (bleDevice.isConnected()) {
                arrayList.add(bleDevice.getDevice());
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothGatt getConnectedBluetoothGatt() {
        return getDeviceGatt(getConnectedBleDevice());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothDevice getConnectingBleDevice() {
        for (BleDevice bleDevice : this.bleDeviceMap.values()) {
            if (bleDevice.getConnection() == 1) {
                return bleDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice == null) {
            return null;
        }
        return bleDevice.getBluetoothGatt();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.BLE_FUNCTION;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isBleConnecting() {
        return getConnectingBleDevice() != null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        return (bleDevice == null || bleDevice.isConnectGattOverBrEdr() || !bleDevice.isConnected()) ? false : true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedGattDevice(BluetoothDevice bluetoothDevice) {
        return isConnectedBLEDevice(bluetoothDevice) || isConnectedGattOverBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedGattOverBrEdrDevice(BluetoothDevice bluetoothDevice) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        return bleDevice != null && bleDevice.isConnectGattOverBrEdr() && bleDevice.isConnected();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean readData(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2) {
        BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        if (deviceGatt == null) {
            JL_Log.m61894w(this.TAG, "readData", "Bluetooth gatt is null.");
            return false;
        }
        if (uuid == null || uuid2 == null) {
            JL_Log.m61894w(this.TAG, "readData", "Invalid Parameter.");
            return false;
        }
        BluetoothGattService service = deviceGatt.getService(uuid);
        if (service == null) {
            JL_Log.m61894w(this.TAG, "readData", "Unable to find service.");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
        if (characteristic != null) {
            return deviceGatt.readCharacteristic(characteristic);
        }
        JL_Log.m61894w(this.TAG, "readData", "Characteristic value not found.");
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void removeOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.mBleEventCbManager.removeListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean requestBleMtu(final BluetoothDevice bluetoothDevice, final int i10) {
        if (checkBtEnvIsInvalid("requestBleMtu", bluetoothDevice)) {
            return false;
        }
        final BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        String str = this.TAG;
        if (deviceGatt == null) {
            JL_Log.m61894w(str, "requestBleMtu", "BluetoothGatt is null.");
            return false;
        }
        JL_Log.m61886d(str, "requestBleMtu", ConnectUtil.formatString("Start requesting MTU[%d].", Integer.valueOf(i10 + 3)));
        if (!isConnectedGattOverBrEdrDevice(bluetoothDevice)) {
            return runOnMainThread(this.uiHandler, new Runnable() { // from class: com.jieli.bluetooth_connect.impl.a
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothBle.m61803b(this.f64206a, bluetoothDevice, deviceGatt, i10);
                }
            });
        }
        JL_Log.m61886d(this.TAG, "requestBleMtu", "isConnectedGattOverBrEdrDevice");
        changeBleMtu(bluetoothDevice, i10, 0);
        return true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void setConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedBleDevice = getConnectedBleDevice();
        if (BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice) || bluetoothDevice == null) {
            return;
        }
        BleDevice bleDevice = getBleDevice(connectedBleDevice);
        if (bleDevice != null) {
            bleDevice.setUsing(false);
        }
        BleDevice bleDevice2 = getBleDevice(bluetoothDevice);
        if (bleDevice2 != null) {
            bleDevice2.setUsing(true);
            this.mBleEventCbManager.onSwitchBleDevice(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean switchBleCharacteristic(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic) {
        BluetoothBle bluetoothBle;
        byte[] bArr;
        boolean zTryToWriteDescriptor = false;
        if (checkBtEnvIsInvalid("switchBleCharacteristic")) {
            return false;
        }
        if (bleCharacteristic == null) {
            JL_Log.m61894w(this.TAG, "switchBleCharacteristic", "Invalid parameter.");
            return false;
        }
        String str = this.TAG;
        if (bluetoothGatt == null) {
            JL_Log.m61894w(str, "switchBleCharacteristic", "BluetoothGatt is null.");
            return false;
        }
        JL_Log.m61886d(str, "switchBleCharacteristic", bleCharacteristic.toString());
        BluetoothGattService service = bluetoothGatt.getService(bleCharacteristic.getServiceUUID());
        if (service == null) {
            JL_Log.m61894w(this.TAG, "switchBleCharacteristic", "GattService is null.");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(bleCharacteristic.getCharacteristicUUID());
        if (characteristic == null) {
            JL_Log.m61894w(this.TAG, "switchBleCharacteristic", "GattCharacteristic is null.");
            return false;
        }
        BluetoothGattDescriptor cccd = getCccd(characteristic, bleCharacteristic.getRequiredProperty());
        if (cccd == null) {
            JL_Log.m61894w(this.TAG, "switchBleCharacteristic", "GattDescriptor is null.");
            return false;
        }
        try {
            zTryToWriteDescriptor = bluetoothGatt.setCharacteristicNotification(characteristic, bleCharacteristic.isEnable());
        } catch (RuntimeException e10) {
            JL_Log.m61894w(this.TAG, "switchBleCharacteristic", "Exception : " + e10.getMessage());
        }
        if (zTryToWriteDescriptor) {
            if (bleCharacteristic.isEnable()) {
                bArr = bleCharacteristic.getRequiredProperty() == 32 ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
            } else {
                bArr = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
            }
            bluetoothBle = this;
            zTryToWriteDescriptor = bluetoothBle.tryToWriteDescriptor(bluetoothGatt, cccd, bArr, 0, false);
        } else {
            bluetoothBle = this;
            JL_Log.m61886d(bluetoothBle.TAG, "switchBleCharacteristic", "BluetoothGatt#setCharacteristicNotification is failed.");
        }
        JL_Log.m61886d(bluetoothBle.TAG, "switchBleCharacteristic", "result : " + zTryToWriteDescriptor);
        return zTryToWriteDescriptor;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        if (bluetoothDevice == null || uuid == null || uuid2 == null) {
            if (onWriteDataCallback != null) {
                onWriteDataCallback.onBleResult(bluetoothDevice, uuid, uuid2, false, bArr);
            }
        } else {
            if (bArr == null) {
                bArr = new byte[0];
            }
            addSendTask(new BleSendTask(bluetoothDevice, uuid, uuid2, getBleMtu(bluetoothDevice), bArr).setCallback(onWriteDataCallback));
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission", "WrongConstant"})
    public synchronized boolean writeDataByBleSync(BleSendParam bleSendParam) {
        BluetoothGatt deviceGatt = getDeviceGatt(bleSendParam.getDevice());
        boolean zWriteCharacteristic = false;
        if (deviceGatt == null) {
            JL_Log.m61894w(this.TAG, "writeDataByBleSync", "Bluetooth gatt is close.");
            return false;
        }
        BluetoothGattService service = deviceGatt.getService(bleSendParam.getServiceUUID());
        if (service == null) {
            JL_Log.m61894w(this.TAG, "writeDataByBleSync", "Unable to find service");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(bleSendParam.getCharacteristicUUID());
        if (characteristic == null) {
            JL_Log.m61894w(this.TAG, "writeDataByBleSync", "Characteristic value not found.");
            return false;
        }
        if ((characteristic.getProperties() & 76) == 0) {
            JL_Log.m61894w(this.TAG, "writeDataByBleSync", "No available feature values.");
            return false;
        }
        byte[] data = bleSendParam.getData();
        if (data.length == 0) {
            JL_Log.m61894w(this.TAG, "writeDataByBleSync", "Data is null.");
            return false;
        }
        try {
            characteristic.setValue(data);
            int writeType = bleSendParam.getWriteType();
            if (writeType != 0 && writeType != characteristic.getWriteType()) {
                characteristic.setWriteType(writeType);
            }
            zWriteCharacteristic = deviceGatt.writeCharacteristic(characteristic);
        } catch (Exception e10) {
            JL_Log.m61894w(this.TAG, "writeDataByBleSync", "IO Exception : " + e10);
        }
        JL_Log.m61886d(this.TAG, "writeDataByBleSync", "Send data : " + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    private void changeBleMtu(BluetoothDevice bluetoothDevice, int i10, int i11) {
        changeBleMtu(bluetoothDevice, i10, i11, true);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void writeDataByBleAsync(BleSendParam bleSendParam) {
        addSendTask(new BleSendTask(bleSendParam, getBleMtu(bleSendParam.getDevice())));
    }

    private void dealWithBleConnected(BluetoothDevice bluetoothDevice) {
        BleDevice bleDevice = getBleDevice(bluetoothDevice);
        if (bleDevice == null) {
            return;
        }
        dealWithBleConnected(bluetoothDevice, bleDevice.getConnectParam().isNeedChangeBleMtu() && bleDevice.getConnectParam().getRequestMtu() > 20);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public synchronized boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        if (bluetoothDevice != null && uuid != null && uuid2 != null && bArr != null) {
            if (bArr.length != 0) {
                return writeDataByBleSync(new BleSendParam(bluetoothDevice, uuid, uuid2, bArr));
            }
        }
        JL_Log.m61894w(this.TAG, "writeDataByBleSync", "Invalid Parameter.");
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice) {
        return connectBLEDevice(bluetoothDevice, getBluetoothOption().getBleConnectParam().cloneObj());
    }
}

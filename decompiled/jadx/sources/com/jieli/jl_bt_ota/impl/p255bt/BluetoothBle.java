package com.jieli.jl_bt_ota.impl.p255bt;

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
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.constant.GattError;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBleSendDataCallback;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtBleListener;
import com.jieli.jl_bt_ota.model.base.ThreadState;
import com.jieli.jl_bt_ota.model.ble.BleCharacteristic;
import com.jieli.jl_bt_ota.model.ble.BleConnectParam;
import com.jieli.jl_bt_ota.model.ble.BleDevice;
import com.jieli.jl_bt_ota.model.ble.BleSendParam;
import com.jieli.jl_bt_ota.model.ble.BleSendTask;
import com.jieli.jl_bt_ota.tool.ble.BtBleCallbackManager;
import com.jieli.jl_bt_ota.tool.ble.SendBleDataThread;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.UuidUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import p630t1.InterfaceC18587a;

/* JADX INFO: loaded from: classes4.dex */
class BluetoothBle extends BluetoothBreProfiles {

    /* JADX INFO: renamed from: A */
    private static final int f64524A = 12289;

    /* JADX INFO: renamed from: B */
    private static final int f64525B = 12290;

    /* JADX INFO: renamed from: C */
    private static final int f64526C = 12291;

    /* JADX INFO: renamed from: D */
    private static final int f64527D = 12292;

    /* JADX INFO: renamed from: E */
    private static final int f64528E = 12293;

    /* JADX INFO: renamed from: F */
    private static final int f64529F = 2000;

    /* JADX INFO: renamed from: G */
    private static final long f64530G = 25000;

    /* JADX INFO: renamed from: s */
    private final Map<String, BleDevice> f64531s;

    /* JADX INFO: renamed from: t */
    private final BtBleCallbackManager f64532t;

    /* JADX INFO: renamed from: u */
    private final Queue<BleCharacteristic> f64533u;

    /* JADX INFO: renamed from: v */
    private BluetoothBleReceiver f64534v;

    /* JADX INFO: renamed from: w */
    private SendBleDataThread f64535w;

    /* JADX INFO: renamed from: x */
    private long f64536x;

    /* JADX INFO: renamed from: y */
    private volatile BluetoothDevice f64537y;

    /* JADX INFO: renamed from: z */
    private final BluetoothGattCallback f64538z;

    public class BluetoothBleReceiver extends BroadcastReceiver {
        private BluetoothBleReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.getClass();
            if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (bluetoothDevice2 == null) {
                    return;
                }
                JL_Log.m62334d(BluetoothBle.this.TAG, "ACTION_ACL_CONNECTED", "device : " + BluetoothBle.this.printBtDeviceInfo(bluetoothDevice2));
                return;
            }
            if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED") && (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null) {
                JL_Log.m62334d(BluetoothBle.this.TAG, "ACTION_ACL_DISCONNECTED", "device : " + BluetoothBle.this.printBtDeviceInfo(bluetoothDevice));
                if (BluetoothBle.this.m62083f(bluetoothDevice)) {
                    JL_Log.m62334d(BluetoothBle.this.TAG, "ACTION_ACL_DISCONNECTED", CommonUtil.formatString("Ready to disconnect device[%s].", bluetoothDevice));
                    BluetoothBle.this.disconnectBLEDevice(bluetoothDevice);
                }
            }
        }
    }

    public BluetoothBle(Context context) {
        super(context);
        this.f64538z = new BluetoothGattCallback() { // from class: com.jieli.jl_bt_ota.impl.bt.BluetoothBle.2
            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                    return;
                }
                BluetoothBle.this.m62057a(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue());
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                    return;
                }
                BluetoothBle.this.m62058a(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue(), i10);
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
                JL_Log.m62338i(bluetoothBle.TAG, "onCharacteristicWrite", CommonUtil.formatString(">>> device = %s, service = %s, characteristic = %s, status = %d,\n data : [%s].", bluetoothBle.printBtDeviceInfo(bluetoothGatt.getDevice(), false), UuidUtil.read16BitUUID(uuid), UuidUtil.read16BitUUID(uuid2), Integer.valueOf(i10), CHexConver.byte2HexStr(value)));
                BluetoothBle.this.m62051a(device, uuid, uuid2, i10, value);
                BluetoothBle.this.f64532t.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i10);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothBle bluetoothBle = BluetoothBle.this;
                JL_Log.m62338i(bluetoothBle.TAG, "onConnectionStateChange", CommonUtil.formatString("device: %s, status = %d, newState = %d.", bluetoothBle.printBtDeviceInfo(device), Integer.valueOf(i10), Integer.valueOf(i11)));
                BluetoothBle.this.m62056a(bluetoothGatt, i10, i11);
            }

            public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13) {
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothBle bluetoothBle = BluetoothBle.this;
                JL_Log.m62342w(bluetoothBle.TAG, "onConnectionUpdated", CommonUtil.formatString("device: %s, interval = %d, latency = %d, timeout = %d, status = %d.", bluetoothBle.printBtDeviceInfo(device), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)));
                BluetoothBle.this.f64532t.onConnectionUpdated(bluetoothGatt, i10, i11, i12, i13);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
                BluetoothBle.this.f64532t.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i10);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
                UUID uuid;
                UUID uuid2;
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattDescriptor == null || bluetoothGattDescriptor.getCharacteristic() == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothBle.this.f64532t.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i10);
                BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
                if (characteristic != null) {
                    uuid = characteristic.getUuid();
                    uuid2 = characteristic.getService().getUuid();
                } else {
                    uuid = null;
                    uuid2 = null;
                }
                JL_Log.m62334d(BluetoothBle.this.TAG, "onDescriptorWrite", CommonUtil.formatString("device: %s, serviceUUID: %s, characteristicUuid: %s, status = %d.", device, UuidUtil.read16BitUUID(uuid2), UuidUtil.read16BitUUID(uuid), Integer.valueOf(i10)));
                BluetoothBle.this.m62052a(device, uuid2, uuid, i10 == 0);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                int i12 = i10 - 3;
                JL_Log.m62338i(BluetoothBle.this.TAG, "onMtuChanged", "device : " + BluetoothBle.this.printBtDeviceInfo(device) + ", real mtu = " + i12 + ", status = " + i11);
                BluetoothBle.this.f64532t.onMtuChanged(bluetoothGatt, i10, i11);
                BluetoothBle bluetoothBle = BluetoothBle.this;
                bluetoothBle.m62048a(device, i12, i11, bluetoothBle.mUIHandler.hasMessages(12291));
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onPhyRead(BluetoothGatt bluetoothGatt, int i10, int i11, int i12) {
                JL_Log.m62334d(BluetoothBle.this.TAG, "onPhyRead", CommonUtil.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
                BluetoothBle.this.f64532t.onPhyRead(bluetoothGatt, i10, i11, i12);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i10, int i11, int i12) {
                JL_Log.m62334d(BluetoothBle.this.TAG, "onPhyUpdate", CommonUtil.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
                BluetoothBle.this.f64532t.onPhyUpdate(bluetoothGatt, i10, i11, i12);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
                if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothBle.this.removeTimeoutTask(12290);
                BluetoothUtil.printBleGattServices(BluetoothBle.this.mContext, device, bluetoothGatt, i10);
                BluetoothBle.this.m62055a(bluetoothGatt, i10);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10, byte[] bArr) {
                BluetoothBle.this.f64532t.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i10, bArr);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
                BluetoothBle.this.f64532t.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
                BluetoothBle.this.m62057a(bluetoothGatt, bluetoothGattCharacteristic, bArr);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i10) {
                BluetoothBle.this.f64532t.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i10);
                BluetoothBle.this.m62058a(bluetoothGatt, bluetoothGattCharacteristic, bArr, i10);
            }
        };
        this.f64531s = Collections.synchronizedMap(new HashMap());
        this.f64533u = new LinkedList();
        this.f64532t = new BtBleCallbackManager();
        m62046a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public void m62056a(BluetoothGatt bluetoothGatt, int i10, int i11) {
        BleDevice bleDeviceM62079e;
        this.f64532t.onConnectionStateChange(bluetoothGatt, i10, i11);
        BluetoothDevice device = bluetoothGatt.getDevice();
        if (isInvalidEnv("handleBleConnection", device) || (bleDeviceM62079e = m62079e(device)) == null) {
            return;
        }
        if (i10 == 0 && i11 == 2) {
            bleDeviceM62079e.setBluetoothGatt(bluetoothGatt);
            executeTimeoutTask(12290, device, 6000L);
            boolean zDiscoverServices = bluetoothGatt.discoverServices();
            JL_Log.m62334d(this.TAG, "handleBleConnection", "discoverServices : " + zDiscoverServices);
            if (zDiscoverServices) {
                return;
            }
            removeTimeoutTask(12290);
            m62087i(device);
            return;
        }
        boolean z10 = true;
        if (i11 == 1) {
            m62047a(device, 1);
            return;
        }
        if (i11 == 0) {
            removeTimeoutTask(12292);
            boolean zIsHasTimeoutTask = isHasTimeoutTask(12293);
            if (zIsHasTimeoutTask) {
                removeTimeoutTask(12293);
            }
            m62054a(bluetoothGatt);
            bleDeviceM62079e.setBluetoothGatt(null).setBleMtu(20);
            long jM62078e = m62078e();
            long j10 = this.f64536x;
            boolean z11 = j10 > 0;
            boolean z12 = z11 && jM62078e > j10 + f64530G;
            if (i10 != 0) {
                JL_Log.m62338i(this.TAG, "handleBleConnection", "Error :(0x" + Integer.toHexString(i10) + "): " + GattError.parseConnectionError(i10));
            }
            if (!bleDeviceM62079e.isConnected()) {
                if (!zIsHasTimeoutTask && (i10 != 133 || !bleDeviceM62079e.getConnectParam().isReconnect() || !bleDeviceM62079e.getConnectParam().canRetry() || !z11 || z12)) {
                    z10 = false;
                }
                JL_Log.m62334d(this.TAG, "handleBleConnection", "mac : " + device + ", needReconnect : " + zIsHasTimeoutTask + ", canTimeout : " + z11 + ", timeout : " + z12 + ", isAllowReconnect = " + z10);
                if (z10) {
                    JL_Log.m62334d(this.TAG, "handleBleConnection", "retry connect ble.");
                    this.f64533u.clear();
                    if (this.f64537y == null || BluetoothUtil.deviceEquals(this.f64537y, device)) {
                        bleDeviceM62079e.setConnection(0);
                    } else {
                        JL_Log.m62334d(this.TAG, "handleBleConnection", "Successfully disconnected the previous device.");
                        m62047a(device, 0);
                    }
                    BluetoothDevice bluetoothDevice = this.f64537y;
                    if (bluetoothDevice != null) {
                        device = bluetoothDevice;
                    }
                    executeTimeoutTask(12293, device, 2000L);
                    return;
                }
            }
            JL_Log.m62334d(this.TAG, "handleBleConnection", "callback device is disconnected.");
            m62047a(device, 0);
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    private BluetoothGatt m62071b(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        BluetoothGatt bluetoothGattConnectGatt;
        Context context = this.mContext;
        int transport = bleConnectParam.getTransport();
        int preferredPhy = bleConnectParam.getPreferredPhy();
        JL_Log.m62334d(this.TAG, "connectBluetoothGatt", "transport : " + BluetoothUtil.printTransport(transport) + ", preferredPhy : " + preferredPhy);
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 > 26) {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(context, false, this.f64538z, transport, preferredPhy, this.mUIHandler);
            } else {
                BluetoothGattCallback bluetoothGattCallback = this.f64538z;
                bluetoothGattConnectGatt = i10 == 26 ? bluetoothDevice.connectGatt(context, false, bluetoothGattCallback, transport, preferredPhy) : bluetoothDevice.connectGatt(context, false, bluetoothGattCallback, transport);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            bluetoothGattConnectGatt = null;
        }
        if (bluetoothGattConnectGatt != null) {
            return bluetoothGattConnectGatt;
        }
        JL_Log.m62338i(this.TAG, "connectBluetoothGatt", "Failed to connect ble.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    private void m62074c(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e == null) {
            return;
        }
        m62053a(bluetoothDevice, bleDeviceM62079e.getConnectParam().isNeedChangeBleMtu() && bleDeviceM62079e.getConnectParam().getRequestMtu() > 20);
    }

    /* JADX INFO: renamed from: d */
    private void m62076d(final BluetoothDevice bluetoothDevice) {
        if (this.f64533u.isEmpty()) {
            JL_Log.m62334d(this.TAG, "enableBleCharacteristic", "characteristicsTaskQueue is empty.");
            m62074c(bluetoothDevice);
            return;
        }
        final BleCharacteristic bleCharacteristicPeek = this.f64533u.peek();
        JL_Log.m62334d(this.TAG, "enableBleCharacteristic", "next task. " + bleCharacteristicPeek);
        runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.bt.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f64568a.m62050a(bluetoothDevice, bleCharacteristicPeek);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private BleDevice m62079e(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f64531s.get(bluetoothDevice.getAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m62083f(BluetoothDevice bluetoothDevice) {
        Iterator<BluetoothDevice> it = getConnectedBleDevices().iterator();
        while (it.hasNext()) {
            if (BluetoothUtil.deviceEquals(it.next(), bluetoothDevice)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private void m62085g(BluetoothDevice bluetoothDevice) {
        JL_Log.m62334d(this.TAG, "reconnectBleDevice", CommonUtil.formatString("Prepare to reconnect the device[%s].", printBtDeviceInfo(bluetoothDevice)));
        this.f64537y = bluetoothDevice;
        executeTimeoutTask(12293, bluetoothDevice, 6000L);
        m62087i(bluetoothDevice);
    }

    /* JADX INFO: renamed from: h */
    private void m62086h(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceRemove;
        if (bluetoothDevice == null || (bleDeviceRemove = this.f64531s.remove(bluetoothDevice.getAddress())) == null) {
            return;
        }
        BluetoothGatt bluetoothGatt = bleDeviceRemove.getBluetoothGatt();
        if (bluetoothGatt != null) {
            m62054a(bluetoothGatt);
        }
        bleDeviceRemove.setBluetoothGatt(null).setUsing(false).setBleMtu(20).setConnection(0);
    }

    /* JADX INFO: renamed from: i */
    private void m62087i(BluetoothDevice bluetoothDevice) {
        if (disconnectBLEDevice(bluetoothDevice)) {
            return;
        }
        m62047a(bluetoothDevice, 0);
    }

    public void addOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.f64532t.addCallback(onBtBleListener);
    }

    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        if (isInvalidEnv("connectBLEDevice", bluetoothDevice) || bleConnectParam == null) {
            return false;
        }
        JL_Log.m62334d(this.TAG, "connectBLEDevice", CommonUtil.formatString("device: %s, %s.", printBtDeviceInfo(bluetoothDevice), bleConnectParam));
        if (isConnectedBLEDevice(bluetoothDevice)) {
            JL_Log.m62338i(this.TAG, "connectBLEDevice", "Device is connected.");
            this.f64532t.onBleConnection(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice connectingBleDevice = getConnectingBleDevice();
        if (connectingBleDevice != null) {
            JL_Log.m62338i(this.TAG, "connectBLEDevice", CommonUtil.formatString("Connecting BLE[%s].", printBtDeviceInfo(connectingBleDevice)));
            if (BluetoothUtil.deviceEquals(connectingBleDevice, bluetoothDevice)) {
                return true;
            }
            JL_Log.m62338i(this.TAG, "connectBLEDevice", CommonUtil.formatString("Disconnect the currently connected device(%s) and connect the new device(%s).", connectingBleDevice, bluetoothDevice));
            this.f64537y = bluetoothDevice;
            executeTimeoutTask(12293, bluetoothDevice, 6000L);
            if (disconnectBLEDevice(connectingBleDevice)) {
                return true;
            }
        }
        this.f64536x = m62078e();
        BleDevice bleDeviceM62044a = m62044a(bluetoothDevice, bleConnectParam);
        BluetoothDevice usingBleDevice = getUsingBleDevice();
        if (usingBleDevice != null && !BluetoothUtil.deviceEquals(usingBleDevice, bluetoothDevice)) {
            JL_Log.m62338i(this.TAG, "connectBLEDevice", CommonUtil.formatString("The device is different from the currently connected device, so disconnect the currently connected device[%s].", printBtDeviceInfo(usingBleDevice)));
            this.f64537y = bluetoothDevice;
            executeTimeoutTask(12293, bluetoothDevice, 6000L);
            if (disconnectBLEDevice(usingBleDevice)) {
                return true;
            }
        }
        executeTimeoutTask(12289, bluetoothDevice, bleConnectParam.getTimeout());
        m62047a(bluetoothDevice, 1);
        BluetoothGatt bluetoothGattM62071b = m62071b(bluetoothDevice, bleConnectParam);
        if (bluetoothGattM62071b == null) {
            m62047a(bluetoothDevice, 0);
            return false;
        }
        JL_Log.m62334d(this.TAG, "connectBLEDevice", "start connect ble. startTime : " + this.f64536x);
        bleDeviceM62044a.setBluetoothGatt(bluetoothGattM62071b);
        return true;
    }

    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        if (isInvalidEnv("disconnectBLEDevice", bluetoothDevice)) {
            return false;
        }
        JL_Log.m62334d(this.TAG, "disconnectBLEDevice", "device : " + printBtDeviceInfo(bluetoothDevice));
        try {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (!BluetoothUtil.deviceEquals(getConnectingBleDevice(), bluetoothDevice)) {
                if (deviceGatt == null) {
                    return false;
                }
                executeTimeoutTask(12292, bluetoothDevice, 6000L);
                deviceGatt.disconnect();
                return true;
            }
            JL_Log.m62338i(this.TAG, "disconnectBLEDevice", "Stop connecting deice. gatt = " + deviceGatt);
            if (deviceGatt != null) {
                deviceGatt.disconnect();
                m62054a(deviceGatt);
            }
            m62047a(bluetoothDevice, 0);
            return true;
        } catch (Exception e10) {
            JL_Log.m62342w(this.TAG, "disconnectBLEDevice", "IO Exception : " + e10);
            return false;
        }
    }

    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e == null || !bleDeviceM62079e.isConnected()) {
            return 0;
        }
        return bleDeviceM62079e.getBleMtu();
    }

    public List<BluetoothDevice> getConnectedBleDevices() {
        ArrayList arrayList = new ArrayList();
        for (BleDevice bleDevice : this.f64531s.values()) {
            if (bleDevice.isConnected()) {
                arrayList.add(bleDevice.getDevice());
            }
        }
        return arrayList;
    }

    public BluetoothDevice getConnectingBleDevice() {
        for (BleDevice bleDevice : this.f64531s.values()) {
            if (bleDevice.getConnection() == 1) {
                return bleDevice.getDevice();
            }
        }
        return null;
    }

    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e == null) {
            return null;
        }
        return bleDeviceM62079e.getBluetoothGatt();
    }

    public BluetoothDevice getUsingBleDevice() {
        for (BleDevice bleDevice : this.f64531s.values()) {
            if (bleDevice.isConnected() && bleDevice.isUsing()) {
                return bleDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.jl_bt_ota.impl.p255bt.BluetoothDiscovery, com.jieli.jl_bt_ota.impl.p255bt.BluetoothBase
    public boolean handleMessageEvent(Message message) {
        BluetoothDevice bluetoothDevice;
        BleDevice bleDeviceM62079e;
        BluetoothGatt bluetoothGatt;
        BluetoothDevice bluetoothDevice2;
        BluetoothGatt deviceGatt;
        BluetoothDevice bluetoothDevice3;
        BleDevice bleDeviceM62079e2;
        switch (message.what) {
            case 12289:
                Object obj = message.obj;
                if (!(obj instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice4 = (BluetoothDevice) obj;
                JL_Log.m62334d(this.TAG, "MSG_CONNECT_BLE_TIMEOUT", "device : " + printBtDeviceInfo(bluetoothDevice4));
                m62087i(bluetoothDevice4);
                break;
                break;
            case 12290:
                Object obj2 = message.obj;
                if (!(obj2 instanceof BluetoothDevice) || (bleDeviceM62079e = m62079e((bluetoothDevice = (BluetoothDevice) obj2))) == null || (bluetoothGatt = bleDeviceM62079e.getBluetoothGatt()) == null) {
                    return false;
                }
                JL_Log.m62334d(this.TAG, "MSG_DISCOVERY_SERVICE_TIMEOUT", "device : " + printBtDeviceInfo(bluetoothDevice));
                List<BluetoothGattService> services = bluetoothGatt.getServices();
                if (services != null && !services.isEmpty()) {
                    m62055a(bluetoothGatt, 0);
                } else if (!bleDeviceM62079e.isOverRetryLimit()) {
                    m62085g(bluetoothDevice);
                } else {
                    m62087i(bluetoothDevice);
                }
                break;
            case 12291:
                Object obj3 = message.obj;
                if (!(obj3 instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice5 = (BluetoothDevice) obj3;
                JL_Log.m62334d(this.TAG, "MSG_ADJUST_BLE_MTU_TIMEOUT", "device: " + printBtDeviceInfo(bluetoothDevice5));
                m62073b(bluetoothDevice5);
                break;
                break;
            case 12292:
                Object obj4 = message.obj;
                if (!(obj4 instanceof BluetoothDevice) || (deviceGatt = getDeviceGatt((bluetoothDevice2 = (BluetoothDevice) obj4))) == null) {
                    return false;
                }
                JL_Log.m62334d(this.TAG, "MSG_DISCONNECT_BLE_TIMEOUT", "device: " + printBtDeviceInfo(bluetoothDevice2));
                m62054a(deviceGatt);
                m62047a(bluetoothDevice2, 0);
                break;
                break;
            case 12293:
                Object obj5 = message.obj;
                if (!(obj5 instanceof BluetoothDevice) || (bleDeviceM62079e2 = m62079e((bluetoothDevice3 = (BluetoothDevice) obj5))) == null) {
                    return false;
                }
                BleConnectParam connectParam = bleDeviceM62079e2.getConnectParam();
                JL_Log.m62334d(this.TAG, "MSG_RECONNECT_BLE", "device: " + printBtDeviceInfo(bluetoothDevice3));
                if (!connectBLEDevice(bluetoothDevice3, connectParam)) {
                    m62047a(bluetoothDevice3, 0);
                }
                break;
                break;
        }
        return super.handleMessageEvent(message);
    }

    public boolean isBleConnecting() {
        return getConnectingBleDevice() != null;
    }

    public boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return m62083f(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.impl.p255bt.BluetoothBase
    public void onAdapterStatus(boolean z10) {
        super.onAdapterStatus(z10);
        if (z10) {
            return;
        }
        JL_Log.m62338i(this.TAG, "ACTION_STATE_CHANGED", "Bluetooth is off.");
        m62075d();
    }

    @Override // com.jieli.jl_bt_ota.impl.p255bt.BluetoothBreProfiles, com.jieli.jl_bt_ota.impl.p255bt.BluetoothDiscovery, com.jieli.jl_bt_ota.impl.p255bt.BluetoothBase
    public void release() {
        disconnectBLEDevice(getConnectingBleDevice());
        m62075d();
        m62072b();
        this.f64533u.clear();
        this.f64532t.release();
        super.release();
    }

    public void removeOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.f64532t.removeCallback(onBtBleListener);
    }

    public boolean requestBleMtu(final BluetoothDevice bluetoothDevice, final int i10) {
        if (isInvalidEnv("requestBleMtu", bluetoothDevice)) {
            return false;
        }
        final BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        String str = this.TAG;
        if (deviceGatt == null) {
            JL_Log.m62342w(str, "requestBleMtu", "BluetoothGatt is null.");
            return false;
        }
        JL_Log.m62334d(str, "requestBleMtu", CommonUtil.formatString("Start requesting MTU[%d].", Integer.valueOf(i10 + 3)));
        runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.bt.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f64564a.m62049a(bluetoothDevice, deviceGatt, i10);
            }
        });
        return true;
    }

    public void sendBleData(BleSendParam bleSendParam) {
        m62067a(new BleSendTask(bleSendParam));
    }

    public boolean switchBleCharacteristic(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic) {
        BluetoothBle bluetoothBle;
        byte[] bArr;
        boolean zM62069a = false;
        if (bleCharacteristic == null) {
            JL_Log.m62342w(this.TAG, "switchBleCharacteristic", "Invalid parameter.");
            return false;
        }
        if (bluetoothGatt == null) {
            JL_Log.m62342w(this.TAG, "switchBleCharacteristic", "BluetoothGatt is null.");
            return false;
        }
        if (isInvalidEnv("switchBleCharacteristic", bluetoothGatt.getDevice())) {
            return false;
        }
        JL_Log.m62334d(this.TAG, "switchBleCharacteristic", "" + bleCharacteristic);
        BluetoothGattService service = bluetoothGatt.getService(bleCharacteristic.getServiceUUID());
        if (service == null) {
            JL_Log.m62342w(this.TAG, "switchBleCharacteristic", "GattService is null.");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(bleCharacteristic.getCharacteristicUUID());
        if (characteristic == null) {
            JL_Log.m62342w(this.TAG, "switchBleCharacteristic", "GattCharacteristic is null.");
            return false;
        }
        BluetoothGattDescriptor bluetoothGattDescriptorM62043a = m62043a(characteristic, bleCharacteristic.getRequiredProperty());
        if (bluetoothGattDescriptorM62043a == null) {
            JL_Log.m62342w(this.TAG, "switchBleCharacteristic", "GattDescriptor is null.");
            return false;
        }
        try {
            zM62069a = bluetoothGatt.setCharacteristicNotification(characteristic, bleCharacteristic.isEnable());
        } catch (RuntimeException e10) {
            JL_Log.m62342w(this.TAG, "switchBleCharacteristic", "Exception : " + e10.getMessage());
        }
        if (zM62069a) {
            if (bleCharacteristic.isEnable()) {
                bArr = bleCharacteristic.getRequiredProperty() == 32 ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
            } else {
                bArr = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
            }
            bluetoothBle = this;
            zM62069a = bluetoothBle.m62069a(bluetoothGatt, bluetoothGattDescriptorM62043a, bArr, 0, bleCharacteristic.getRetryLimit(), false);
        } else {
            bluetoothBle = this;
            JL_Log.m62334d(bluetoothBle.TAG, "switchBleCharacteristic", "BluetoothGatt#setCharacteristicNotification is failed.");
        }
        JL_Log.m62334d(bluetoothBle.TAG, "switchBleCharacteristic", "result : " + zM62069a);
        return zM62069a;
    }

    public void switchConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice usingBleDevice = getUsingBleDevice();
        if (BluetoothUtil.deviceEquals(usingBleDevice, bluetoothDevice) || bluetoothDevice == null) {
            return;
        }
        BleDevice bleDeviceM62079e = m62079e(usingBleDevice);
        if (bleDeviceM62079e != null) {
            bleDeviceM62079e.setUsing(false);
        }
        BleDevice bleDeviceM62079e2 = m62079e(bluetoothDevice);
        if (bleDeviceM62079e2 != null) {
            bleDeviceM62079e2.setUsing(true);
            this.f64532t.onSwitchBleDevice(bluetoothDevice);
        }
    }

    @SuppressLint({"MissingPermission", "WrongConstant"})
    public synchronized boolean writeBleData(BleSendParam bleSendParam) {
        boolean zWriteCharacteristic = false;
        if (bleSendParam == null) {
            JL_Log.m62342w(this.TAG, "writeBleData", "BleSendParam is null.");
            return false;
        }
        BluetoothGatt deviceGatt = getDeviceGatt(bleSendParam.getDevice());
        if (deviceGatt == null) {
            JL_Log.m62342w(this.TAG, "writeBleData", "Bluetooth gatt is close.");
            return false;
        }
        BluetoothGattService service = deviceGatt.getService(bleSendParam.getServiceUUID());
        if (service == null) {
            JL_Log.m62342w(this.TAG, "writeBleData", "Unable to find service");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(bleSendParam.getCharacteristicUUID());
        if (characteristic == null) {
            JL_Log.m62342w(this.TAG, "writeBleData", "Characteristic value not found.");
            return false;
        }
        if ((characteristic.getProperties() & 76) == 0) {
            JL_Log.m62342w(this.TAG, "writeBleData", "No available feature values.");
            return false;
        }
        byte[] data = bleSendParam.getData();
        if (data.length == 0) {
            JL_Log.m62342w(this.TAG, "writeBleData", "Data is null.");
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
            JL_Log.m62342w(this.TAG, "writeBleData", "IO Exception : " + e10);
        }
        JL_Log.m62334d(this.TAG, "writeBleData", "Send data : " + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    /* JADX INFO: renamed from: e */
    private long m62078e() {
        return Calendar.getInstance().getTimeInMillis();
    }

    /* JADX INFO: renamed from: f */
    private void m62081f() {
        if (this.f64535w == null) {
            SendBleDataThread sendBleDataThread = new SendBleDataThread(new SendBleDataThread.IBleOperation() { // from class: com.jieli.jl_bt_ota.impl.bt.BluetoothBle.1
                @Override // com.jieli.jl_bt_ota.tool.ble.SendBleDataThread.IBleOperation
                public int getBleMtu(BluetoothDevice bluetoothDevice) {
                    return BluetoothBle.this.getBleMtu(bluetoothDevice);
                }

                @Override // com.jieli.jl_bt_ota.tool.ble.SendBleDataThread.IBleOperation
                public boolean writeBleData(BleSendParam bleSendParam) {
                    return BluetoothBle.this.writeBleData(bleSendParam);
                }
            }, new InterfaceC18587a() { // from class: com.jieli.jl_bt_ota.impl.bt.d
                @Override // p630t1.InterfaceC18587a
                public final void accept(Object obj) {
                    this.f64571a.m62066a((ThreadState) obj);
                }
            });
            this.f64535w = sendBleDataThread;
            sendBleDataThread.start();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m62084g() {
        SendBleDataThread sendBleDataThread = this.f64535w;
        if (sendBleDataThread != null) {
            sendBleDataThread.stopThread();
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: d */
    private void m62075d() {
        for (BluetoothDevice bluetoothDevice : getConnectedBleDevices()) {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (deviceGatt != null) {
                if (BluetoothUtil.isBluetoothEnable()) {
                    deviceGatt.disconnect();
                    m62054a(deviceGatt);
                }
                this.f64532t.onBleConnection(bluetoothDevice, 0);
            }
        }
        this.f64531s.clear();
        m62084g();
    }

    /* JADX INFO: renamed from: b */
    private void m62073b(BluetoothDevice bluetoothDevice) {
        m62048a(bluetoothDevice, 20, 0, true);
    }

    /* JADX INFO: renamed from: b */
    private void m62072b() {
        Context context;
        BluetoothBleReceiver bluetoothBleReceiver = this.f64534v;
        if (bluetoothBleReceiver == null || (context = this.mContext) == null) {
            return;
        }
        context.unregisterReceiver(bluetoothBleReceiver);
        this.f64534v = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62049a(BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i10) {
        executeTimeoutTask(12291, bluetoothDevice, 6000L);
        boolean zRequestMtu = bluetoothGatt.requestMtu(i10 + 3);
        JL_Log.m62334d(this.TAG, "requestBleMtu", CommonUtil.formatString("Request MTU operation result: %s", Boolean.valueOf(zRequestMtu)));
        if (zRequestMtu) {
            return;
        }
        m62073b(bluetoothDevice);
    }

    /* JADX INFO: renamed from: a */
    private BleDevice m62044a(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e != null) {
            return bleDeviceM62079e;
        }
        BleDevice bleDevice = new BleDevice(bluetoothDevice, bleConnectParam);
        this.f64531s.put(bluetoothDevice.getAddress(), bleDevice);
        return bleDevice;
    }

    /* JADX INFO: renamed from: a */
    private void m62054a(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || !CommonUtil.checkHasConnectPermission(this.mContext)) {
            return;
        }
        BluetoothUtil.refreshBleDeviceCache(this.mContext, bluetoothGatt);
        bluetoothGatt.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62048a(BluetoothDevice bluetoothDevice, int i10, int i11, boolean z10) {
        removeTimeoutTask(12291);
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e != null && i11 == 0) {
            bleDeviceM62079e.setBleMtu(i10);
        }
        this.f64532t.onMtuChanged(getDeviceGatt(bluetoothDevice), i10, i11);
        if (bleDeviceM62079e != null && bleDeviceM62079e.getConnection() == 1 && z10) {
            m62053a(bluetoothDevice, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62053a(BluetoothDevice bluetoothDevice, boolean z10) {
        JL_Log.m62334d(this.TAG, "dealWithBleConnected", "device : " + bluetoothDevice + ", isNeedChangeMtu = " + z10);
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e == null) {
            return;
        }
        if (z10) {
            int requestMtu = bleDeviceM62079e.getConnectParam().getRequestMtu();
            if (bleDeviceM62079e.isConnectATT()) {
                bleDeviceM62079e.setBleMtu(requestMtu);
                this.f64532t.onMtuChanged(bleDeviceM62079e.getBluetoothGatt(), requestMtu, 0);
                m62053a(bluetoothDevice, false);
                return;
            } else if (requestBleMtu(bluetoothDevice, requestMtu)) {
                return;
            }
        }
        m62047a(bluetoothDevice, 2);
    }

    /* JADX INFO: renamed from: a */
    private BluetoothGattDescriptor m62043a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
        if (bluetoothGattCharacteristic == null || (i10 & bluetoothGattCharacteristic.getProperties()) == 0) {
            return null;
        }
        return bluetoothGattCharacteristic.getDescriptor(BluetoothConstant.UUID_CLIENT_CHARACTERISTIC_CONFIG);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private boolean m62068a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor) {
        if (bluetoothGatt == null || bluetoothGattDescriptor == null) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(2);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private boolean m62069a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i10, int i11, boolean z10) {
        boolean value = !z10 ? bluetoothGattDescriptor.setValue(bArr) : z10;
        if (!value) {
            return value;
        }
        boolean zM62068a = m62068a(bluetoothGatt, bluetoothGattDescriptor);
        JL_Log.m62334d(this.TAG, "tryToWriteDescriptor", "writeDescriptorWorkaround : " + zM62068a);
        if (!zM62068a) {
            int i12 = i10 + 1;
            String str = this.TAG;
            if (i12 > i11) {
                JL_Log.m62334d(str, "tryToWriteDescriptor", CommonUtil.formatString("The number of failures exceeded the limit(%d).", Integer.valueOf(i11)));
                return false;
            }
            JL_Log.m62334d(str, "tryToWriteDescriptor", "retryCount : " + i12);
            SystemClock.sleep(100L);
            m62069a(bluetoothGatt, bluetoothGattDescriptor, bArr, i12, i11, true);
        }
        return zM62068a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62066a(ThreadState threadState) {
        SendBleDataThread sendBleDataThread;
        if (threadState.getState() == 0 && (sendBleDataThread = this.f64535w) != null && sendBleDataThread.getId() == threadState.getId()) {
            this.f64535w = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62067a(BleSendTask bleSendTask) {
        OnBleSendDataCallback callback;
        if (((this.f64535w == null || !m62083f(bleSendTask.getDevice())) ? false : this.f64535w.addSendTask(bleSendTask)) || (callback = bleSendTask.getCallback()) == null) {
            return;
        }
        callback.onResult(bleSendTask.getDevice(), bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), false, bleSendTask.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62051a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i10, byte[] bArr) {
        SendBleDataThread sendBleDataThread = this.f64535w;
        if (sendBleDataThread == null || !sendBleDataThread.isRunning()) {
            return;
        }
        this.f64535w.wakeupSendThread(new BleSendTask(bluetoothDevice, uuid, uuid2, bArr).setStatus(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62050a(BluetoothDevice bluetoothDevice, BleCharacteristic bleCharacteristic) {
        if (switchBleCharacteristic(getDeviceGatt(bluetoothDevice), bleCharacteristic)) {
            return;
        }
        JL_Log.m62334d(this.TAG, "enableBleCharacteristic", "Failed to enable characteristic.");
        m62087i(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62055a(BluetoothGatt bluetoothGatt, int i10) {
        BluetoothDevice device;
        BleDevice bleDeviceM62079e;
        BluetoothGattCharacteristic characteristic;
        this.f64532t.onServicesDiscovered(bluetoothGatt, i10);
        if (bluetoothGatt == null || bluetoothGatt.getServices() == null || bluetoothGatt.getDevice() == null || (bleDeviceM62079e = m62079e((device = bluetoothGatt.getDevice()))) == null) {
            return;
        }
        this.f64533u.clear();
        List<BleCharacteristic> bleCharacteristicList = bleDeviceM62079e.getConnectParam().getBleCharacteristicList();
        if (bleCharacteristicList.isEmpty()) {
            JL_Log.m62334d(this.TAG, "onBleServiceDiscovery", "none character list. Callback connection successful.");
            m62074c(device);
            return;
        }
        boolean z10 = false;
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            for (BleCharacteristic bleCharacteristic : bleCharacteristicList) {
                if (UuidUtil.equalUUID(bluetoothGattService.getUuid(), bleCharacteristic.getServiceUUID()) && (characteristic = bluetoothGattService.getCharacteristic(bleCharacteristic.getCharacteristicUUID())) != null && (characteristic.getProperties() & bleCharacteristic.getRequiredProperty()) != 0) {
                    boolean zHasProperty = bleCharacteristic.hasProperty(16);
                    boolean zHasProperty2 = bleCharacteristic.hasProperty(32);
                    if (zHasProperty || zHasProperty2) {
                        this.f64533u.add(bleCharacteristic);
                    }
                    z10 = true;
                }
            }
        }
        JL_Log.m62334d(this.TAG, "onBleServiceDiscovery", "isServiceFound : " + z10);
        if (!z10) {
            m62087i(device);
        } else {
            m62076d(device);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62047a(BluetoothDevice bluetoothDevice, int i10) {
        BleDevice bleDeviceM62079e = m62079e(bluetoothDevice);
        if (bleDeviceM62079e == null) {
            return;
        }
        int connection = bleDeviceM62079e.getConnection();
        JL_Log.m62334d(this.TAG, "notifyBleConnectStatus", "previousState = " + BluetoothUtil.printBtConnectionState(connection) + ", state = " + BluetoothUtil.printBtConnectionState(i10) + ",\n " + bleDeviceM62079e);
        if (connection == i10) {
            return;
        }
        if (i10 != 1) {
            if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBleDevice())) {
                removeTimeoutTask(12289);
            }
            if (BluetoothUtil.deviceEquals(bluetoothDevice, this.f64537y)) {
                removeTimeoutTask(12293);
                this.f64537y = null;
            }
            this.f64536x = 0L;
            this.f64533u.clear();
        }
        bleDeviceM62079e.setConnection(i10);
        BluetoothDevice usingBleDevice = getUsingBleDevice();
        if (i10 == 0) {
            m62086h(bluetoothDevice);
            List<BluetoothDevice> connectedBleDevices = getConnectedBleDevices();
            if (connectedBleDevices.isEmpty()) {
                m62084g();
            } else if (BluetoothUtil.deviceEquals(usingBleDevice, bluetoothDevice)) {
                switchConnectedBleDevice(connectedBleDevices.get(connectedBleDevices.size() - 1));
            }
        } else if (i10 == 2) {
            if (usingBleDevice == null) {
                switchConnectedBleDevice(bluetoothDevice);
            }
            m62081f();
        }
        this.f64532t.onBleConnection(bluetoothDevice, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62052a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10) {
        BleCharacteristic bleCharacteristicPeek;
        if (!this.f64533u.isEmpty() && (bleCharacteristicPeek = this.f64533u.peek()) != null && bleCharacteristicPeek.getServiceUUID().equals(uuid) && bleCharacteristicPeek.getCharacteristicUUID().equals(uuid2)) {
            if (!z10) {
                if (bleCharacteristicPeek.isOverLimit()) {
                    JL_Log.m62338i(this.TAG, "onBleNotificationStatus", "Failed to enable characteristic.");
                    m62087i(bluetoothDevice);
                    return;
                }
            } else {
                this.f64533u.poll();
            }
            m62076d(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62057a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        JL_Log.m62338i(this.TAG, "onCharacteristicChanged", CommonUtil.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", printBtDeviceInfo(bluetoothGatt.getDevice(), false), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getService().getUuid()), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getUuid()), CHexConver.byte2HexStr(bArr)));
        this.f64532t.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62058a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i10) {
        JL_Log.m62338i(this.TAG, "onCharacteristicRead", CommonUtil.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", printBtDeviceInfo(bluetoothGatt.getDevice(), false), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getService().getUuid()), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getUuid()), CHexConver.byte2HexStr(bArr)));
        this.f64532t.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m62046a() {
        if (this.f64534v != null || this.mContext == null) {
            return;
        }
        this.f64534v = new BluetoothBleReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        this.mContext.registerReceiver(this.f64534v, intentFilter);
    }
}

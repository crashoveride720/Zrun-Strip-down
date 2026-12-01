package com.qix.library.bluetooth;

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
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.android.mltcode.paycertification.call.VerificationListener;
import com.android.mltcode.paycertificationapi.PayCertificationApi;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.qix.library.sdk.BTConnectListener;
import com.qix.library.sdk.CameraFastListener;
import com.qix.library.utils.ALog;
import com.qix.library.utils.AppUtil;
import com.qix.library.utils.CachedThreadProxy;
import com.qix.library.utils.TypeConversion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class BLEBluetooth {
    private static final int ACTION_DATA_AVAILABLE = 1003;
    private static final int ACTION_GATT_CONNECTED = 1000;
    private static final int ACTION_GATT_DISCONNECTED = 1001;
    private static final int ACTION_GATT_SERVICES_DISCOVERED = 1002;
    public static final int CAMERA_FAST_WRITE_BUSY = 1;
    public static final int CAMERA_FAST_WRITE_FATAL = 2;
    public static final int CAMERA_FAST_WRITE_OK = 0;
    private static final long CAMERA_FAST_WRITE_WATCHDOG_MS = 500;
    private static final UUID CCCD = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    private static final int DEVICE_DOES_NOT_SUPPORT_UART = 1004;
    private static final String TAG = "[Bluetooth]";
    private final DelayScheduler delayScheduler;
    private Context mContext;
    private byte[] remainValue;
    private byte[] sendValue;
    private DeviceLeScanCallback scanCallback = null;
    private ArrayList<BTConnectListener> btStateList = null;
    private DeviceLeScanCallback21 scanCallback21 = null;
    private BluetoothManager mBluetoothManager = null;
    private BluetoothAdapter mBluetoothAdapter = null;
    private BluetoothGatt mBluetoothGatt = null;
    private int mtuValue = 20;
    private volatile int currentMtu = 23;
    private int mConnectionState = 0;
    private BluetoothDevice connectDevice = null;
    private String lastConnectAddress = null;
    private A2DQueue a2DQueue = null;
    private ConnectOvertime connectOvertime = null;
    private boolean upgradeState = false;
    private int upgradeIndex = 0;
    private BluetoothCleanReceiver bluetoothCleanReceiver = null;
    private ArrayList<EnableNotifyUUID> notifyUUIDList = new ArrayList<>();
    private volatile CameraFastListener cameraFastListener = null;
    private volatile boolean cameraFastWriteInFlight = false;
    private int cameraFastBusyCount = 0;
    private final Runnable cameraFastWriteWatchdog = new Runnable() { // from class: com.qix.library.bluetooth.BLEBluetooth.1
        @Override // java.lang.Runnable
        public void run() {
            if (BLEBluetooth.this.cameraFastWriteInFlight) {
                BLEBluetooth.this.cameraFastWriteInFlight = false;
                ALog.m63854w(BLEBluetooth.TAG, "FD04 写完成回调丢失（500ms），复位在途标记并补发 WriteReady");
                CameraFastListener cameraFastListener = BLEBluetooth.this.cameraFastListener;
                if (cameraFastListener != null) {
                    cameraFastListener.onCameraFastWriteReady();
                }
            }
        }
    };
    private BluetoothLeScanner bluetoothLeScanner = null;
    private Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.qix.library.bluetooth.BLEBluetooth.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            switch (message.what) {
                case 1000:
                    ALog.m63852i(BLEBluetooth.TAG, "Handler: 蓝牙已连接");
                    break;
                case 1001:
                    ALog.m63854w(BLEBluetooth.TAG, "Handler: 蓝牙断开连接");
                    BLEBluetooth.this.deviceDisconnect();
                    break;
                case 1002:
                    ALog.m63852i(BLEBluetooth.TAG, "Handler: 服务发现完成，开始初始化通信");
                    BLEBluetooth bLEBluetooth = BLEBluetooth.this;
                    bLEBluetooth.getSupportedGattServices(bLEBluetooth.mBluetoothGatt);
                    BLEBluetooth.this.discoveredService();
                    break;
                case 1003:
                    Object obj = message.obj;
                    if (!(obj instanceof byte[])) {
                        ALog.m63851e(BLEBluetooth.TAG, "Handler收到非byte[]数据: ".concat(obj != null ? obj.getClass().getName() : "null"));
                    } else {
                        byte[] bArr = (byte[]) obj;
                        ALog.m63850d(BLEBluetooth.TAG, "Handler处理数据: " + TypeConversion.bin2HexStr(bArr) + " 长度=" + bArr.length + " 时间=" + jCurrentTimeMillis);
                        BLEBluetooth.this.sendCallbackReturnData(bArr);
                    }
                    break;
                case 1004:
                    BLEBluetooth.this.deviceDisconnect();
                    ALog.m63854w(BLEBluetooth.TAG, "Device doesn't support UART. Disconnecting");
                    break;
                default:
                    ALog.m63854w(BLEBluetooth.TAG, "Handler收到未知消息: what=" + message.what);
                    break;
            }
            super.handleMessage(message);
        }
    };
    private final BluetoothGattCallback mGattCallback = new BluetoothGattCallback() { // from class: com.qix.library.bluetooth.BLEBluetooth.5
        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            UUID uuid = bluetoothGattCharacteristic.getUuid();
            byte[] value = bluetoothGattCharacteristic.getValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder("onCharacteristicChanged UUID -> ");
            sb2.append(uuid.toString());
            sb2.append("  数据：");
            sb2.append(TypeConversion.bin2HexStr(value));
            sb2.append("  长度：");
            sb2.append(value != null ? value.length : 0);
            sb2.append("  时间戳：");
            sb2.append(jCurrentTimeMillis);
            ALog.m63850d(BLEBluetooth.TAG, sb2.toString());
            boolean zEquals = ConstantsUUID.CAMERA_FAST_NOTIFY_UUID.equals(uuid);
            BLEBluetooth bLEBluetooth = BLEBluetooth.this;
            if (!zEquals) {
                bLEBluetooth.sendHandleMessage(1003, bluetoothGattCharacteristic);
                if (uuid.toString().equals(ConstantsUUID.BASIC_WRITE_NOTIFY_UUID.toString())) {
                    PayCertificationApi.distributionData(bluetoothGattCharacteristic.getValue(), new VerificationListener() { // from class: com.qix.library.bluetooth.BLEBluetooth.5.1
                        @Override // com.android.mltcode.paycertification.call.VerificationListener
                        public void onError(int i10) {
                            ALog.m63851e(BLEBluetooth.TAG, "支付授权错误，错误码：" + i10);
                        }

                        @Override // com.android.mltcode.paycertification.call.VerificationListener
                        public void onSuccess() {
                            ALog.m63850d(BLEBluetooth.TAG, "支付授权成功！");
                        }

                        @Override // com.android.mltcode.paycertification.call.VerificationListener
                        public void onUnknown(int i10) {
                            ALog.m63851e(BLEBluetooth.TAG, "支付授权错误，错误码：" + i10);
                        }
                    });
                    return;
                }
                return;
            }
            CameraFastListener cameraFastListener = bLEBluetooth.cameraFastListener;
            if (cameraFastListener == null || value == null || value.length <= 0) {
                return;
            }
            cameraFastListener.onCameraFastNotify(Arrays.copyOf(value, value.length));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            if (i10 == 0) {
                BLEBluetooth.this.sendHandleMessage(1003, bluetoothGattCharacteristic);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i10);
            ALog.m63850d(BLEBluetooth.TAG, "onCharacteristicWrite UUID -> " + bluetoothGattCharacteristic.getUuid().toString());
            if (ConstantsUUID.CAMERA_FAST_WRITE_UUID.equals(bluetoothGattCharacteristic.getUuid())) {
                BLEBluetooth.this.delayScheduler.removeCallbacks(BLEBluetooth.this.cameraFastWriteWatchdog);
                BLEBluetooth.this.cameraFastWriteInFlight = false;
                CameraFastListener cameraFastListener = BLEBluetooth.this.cameraFastListener;
                if (cameraFastListener != null) {
                    cameraFastListener.onCameraFastWriteReady();
                    return;
                }
                return;
            }
            UUID uuid = ConstantsUUID.WRITE_CHAR_UUID;
            if ((uuid.equals(bluetoothGattCharacteristic.getUuid()) || ConstantsUUID.CONTROL_POINT_UUID.equals(bluetoothGattCharacteristic.getUuid()) || ConstantsUUID.BASIC_WRITE_NOTIFY_UUID.equals(bluetoothGattCharacteristic.getUuid())) && BLEBluetooth.this.a2DQueue != null) {
                BLEBluetooth.this.a2DQueue.notifyWriteProgress();
            }
            if (uuid.equals(bluetoothGattCharacteristic.getUuid())) {
                BLEBluetooth bLEBluetooth = BLEBluetooth.this;
                if (i10 != 0) {
                    if (bLEBluetooth.sendValue != null && BLEBluetooth.this.sendValue.length > 0) {
                        BLEBluetooth bLEBluetooth2 = BLEBluetooth.this;
                        bLEBluetooth2.writeRXCharacteristic(bLEBluetooth2.sendValue);
                        return;
                    } else {
                        if (BLEBluetooth.this.a2DQueue != null) {
                            BLEBluetooth.this.a2DQueue.nextCommand();
                            return;
                        }
                        return;
                    }
                }
                bLEBluetooth.remainValue = null;
                int length = BLEBluetooth.this.sendValue.length - BLEBluetooth.this.mtuValue;
                BLEBluetooth bLEBluetooth3 = BLEBluetooth.this;
                if (length <= 0) {
                    if (bLEBluetooth3.a2DQueue != null) {
                        BLEBluetooth.this.a2DQueue.nextCommand();
                        return;
                    }
                    return;
                }
                if (bLEBluetooth3.upgradeState) {
                    BLEBluetooth.this.upgradeIndex++;
                    if (BLEBluetooth.this.upgradeIndex % 10 == 0) {
                        try {
                            Thread.sleep(5L);
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    }
                } else {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                BLEBluetooth bLEBluetooth4 = BLEBluetooth.this;
                bLEBluetooth4.remainValue = new byte[bLEBluetooth4.sendValue.length - BLEBluetooth.this.mtuValue];
                System.arraycopy(BLEBluetooth.this.sendValue, BLEBluetooth.this.mtuValue, BLEBluetooth.this.remainValue, 0, BLEBluetooth.this.sendValue.length - BLEBluetooth.this.mtuValue);
                BLEBluetooth bLEBluetooth5 = BLEBluetooth.this;
                bLEBluetooth5.writeRXCharacteristic(bLEBluetooth5.remainValue);
                return;
            }
            if (ConstantsUUID.CONTROL_POINT_UUID.equals(bluetoothGattCharacteristic.getUuid())) {
                BLEBluetooth bLEBluetooth6 = BLEBluetooth.this;
                if (i10 != 0) {
                    if (bLEBluetooth6.sendValue != null && BLEBluetooth.this.sendValue.length > 0) {
                        BLEBluetooth bLEBluetooth7 = BLEBluetooth.this;
                        bLEBluetooth7.writeRXCharacteristicRequest(bLEBluetooth7.sendValue);
                        return;
                    } else {
                        if (BLEBluetooth.this.a2DQueue != null) {
                            BLEBluetooth.this.a2DQueue.nextCommand();
                            return;
                        }
                        return;
                    }
                }
                bLEBluetooth6.remainValue = null;
                if (BLEBluetooth.this.sendValue.length - BLEBluetooth.this.mtuValue <= 0) {
                    if (BLEBluetooth.this.a2DQueue != null) {
                        BLEBluetooth.this.a2DQueue.nextCommand();
                        return;
                    }
                    return;
                }
                try {
                    Thread.sleep(5L);
                } catch (InterruptedException e12) {
                    e12.printStackTrace();
                }
                BLEBluetooth bLEBluetooth8 = BLEBluetooth.this;
                bLEBluetooth8.remainValue = new byte[bLEBluetooth8.sendValue.length - BLEBluetooth.this.mtuValue];
                System.arraycopy(BLEBluetooth.this.sendValue, BLEBluetooth.this.mtuValue, BLEBluetooth.this.remainValue, 0, BLEBluetooth.this.sendValue.length - BLEBluetooth.this.mtuValue);
                BLEBluetooth bLEBluetooth9 = BLEBluetooth.this;
                bLEBluetooth9.writeRXCharacteristicRequest(bLEBluetooth9.remainValue);
                return;
            }
            if (ConstantsUUID.BASIC_WRITE_NOTIFY_UUID.equals(bluetoothGattCharacteristic.getUuid())) {
                BLEBluetooth bLEBluetooth10 = BLEBluetooth.this;
                if (i10 != 0) {
                    if (bLEBluetooth10.sendValue != null && BLEBluetooth.this.sendValue.length > 0) {
                        BLEBluetooth bLEBluetooth11 = BLEBluetooth.this;
                        bLEBluetooth11.writeRXCharacteristicRequestPay(bLEBluetooth11.sendValue);
                        return;
                    } else {
                        if (BLEBluetooth.this.a2DQueue != null) {
                            BLEBluetooth.this.a2DQueue.nextCommand();
                            return;
                        }
                        return;
                    }
                }
                bLEBluetooth10.remainValue = null;
                if (BLEBluetooth.this.sendValue.length - BLEBluetooth.this.mtuValue <= 0) {
                    if (BLEBluetooth.this.a2DQueue != null) {
                        BLEBluetooth.this.a2DQueue.nextCommand();
                        return;
                    }
                    return;
                }
                try {
                    Thread.sleep(5L);
                } catch (InterruptedException e13) {
                    e13.printStackTrace();
                }
                BLEBluetooth bLEBluetooth12 = BLEBluetooth.this;
                bLEBluetooth12.remainValue = new byte[bLEBluetooth12.sendValue.length - BLEBluetooth.this.mtuValue];
                System.arraycopy(BLEBluetooth.this.sendValue, BLEBluetooth.this.mtuValue, BLEBluetooth.this.remainValue, 0, BLEBluetooth.this.sendValue.length - BLEBluetooth.this.mtuValue);
                BLEBluetooth bLEBluetooth13 = BLEBluetooth.this;
                bLEBluetooth13.writeRXCharacteristicRequestPay(bLEBluetooth13.remainValue);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            if (i11 != 2) {
                if (i11 == 0) {
                    ALog.m63852i(BLEBluetooth.TAG, "Disconnected from GATT server.");
                    BLEBluetooth.this.sendHandleMessage(1001);
                    return;
                }
                return;
            }
            BLEBluetooth.this.sendHandleMessage(1000);
            ALog.m63852i(BLEBluetooth.TAG, "Connected to GATT server.");
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            ALog.m63852i(BLEBluetooth.TAG, "Attempting to start service discovery:" + BLEBluetooth.this.mBluetoothGatt.discoverServices());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i10);
            if (ConstantsUUID.CAMERA_FAST_NOTIFY_UUID.equals(bluetoothGattDescriptor.getCharacteristic().getUuid())) {
                ALog.m63850d(BLEBluetooth.TAG, "FD05 CCCD 写完成, status=" + i10);
                if (BLEBluetooth.this.a2DQueue != null) {
                    BLEBluetooth.this.a2DQueue.nextCommand();
                }
                CameraFastListener cameraFastListener = BLEBluetooth.this.cameraFastListener;
                if (cameraFastListener != null) {
                    cameraFastListener.onCameraFastNotifySubscribed(i10 == 0);
                    return;
                }
                return;
            }
            if (i10 == 0) {
                for (int i11 = 0; i11 < BLEBluetooth.this.notifyUUIDList.size(); i11++) {
                    EnableNotifyUUID enableNotifyUUID = (EnableNotifyUUID) BLEBluetooth.this.notifyUUIDList.get(i11);
                    if (enableNotifyUUID.getNotifyUUID().equals(bluetoothGattDescriptor.getCharacteristic().getUuid())) {
                        enableNotifyUUID.setEnable(true);
                        BLEBluetooth.this.notifyUUIDList.set(i11, enableNotifyUUID);
                        if (BLEBluetooth.this.a2DQueue != null) {
                            BLEBluetooth.this.a2DQueue.nextCommand();
                        }
                    }
                    if (!enableNotifyUUID.isEnable()) {
                        return;
                    }
                }
                bluetoothGatt.requestMtu(512);
                BLEBluetooth.this.updateConnectionState(2);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
            ALog.m63851e(BLEBluetooth.TAG, "onMtuChanged: mtu = " + i10);
            BLEBluetooth.this.currentMtu = i10;
            BLEBluetooth.this.mtuValue = i10 + (-6);
            BLEBluetooth.this.sendCallbackGattMtuChanged(bluetoothGatt, i10, i11);
            super.onMtuChanged(bluetoothGatt, i10, i11);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            if (i10 == 0) {
                BLEBluetooth.this.sendHandleMessage(1002);
                return;
            }
            ALog.m63854w(BLEBluetooth.TAG, "onServicesDiscovered received: " + i10);
        }
    };
    private ReceiveCommandCheck receiveCommandCheck = null;

    /* JADX INFO: renamed from: com.qix.library.bluetooth.BLEBluetooth$3 */
    public class RunnableC116273 implements Runnable {
        public RunnableC116273() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BLEBluetooth.this.mBluetoothAdapter.startLeScan(BLEBluetooth.this.scanCallback);
        }
    }

    public interface DelayScheduler {
        void postDelayed(Runnable runnable, long j10);

        void removeCallbacks(Runnable runnable);
    }

    public static final class HandlerDelayScheduler implements DelayScheduler {
        private final Handler handler = new Handler(Looper.getMainLooper());

        @Override // com.qix.library.bluetooth.BLEBluetooth.DelayScheduler
        public void postDelayed(Runnable runnable, long j10) {
            this.handler.postDelayed(runnable, j10);
        }

        @Override // com.qix.library.bluetooth.BLEBluetooth.DelayScheduler
        public void removeCallbacks(Runnable runnable) {
            this.handler.removeCallbacks(runnable);
        }
    }

    public BLEBluetooth(Context context) {
        ALog.m63850d(TAG, "Bluetooth version is ___");
        this.mContext = context;
        this.delayScheduler = new HandlerDelayScheduler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deviceDisconnect() {
        ConnectOvertime connectOvertime = this.connectOvertime;
        if (connectOvertime != null) {
            this.handler.removeCallbacks(connectOvertime);
            this.connectOvertime = null;
        }
        close();
        A2DQueue a2DQueue = this.a2DQueue;
        if (a2DQueue != null) {
            a2DQueue.clear();
        }
        this.delayScheduler.removeCallbacks(this.cameraFastWriteWatchdog);
        this.cameraFastWriteInFlight = false;
        updateConnectionState(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void discoveredService() {
        ConnectOvertime connectOvertime = this.connectOvertime;
        if (connectOvertime != null) {
            this.handler.removeCallbacks(connectOvertime);
            this.connectOvertime = null;
        }
        A2DQueue a2DQueue = this.a2DQueue;
        if (a2DQueue != null) {
            a2DQueue.clear();
            for (EnableNotifyUUID enableNotifyUUID : this.notifyUUIDList) {
                this.a2DQueue.enableTXNotification(true, enableNotifyUUID.getServiceUUID(), enableNotifyUUID.getNotifyUUID());
            }
        }
        sendCallbackConnectDeivce(this.connectDevice);
    }

    private BluetoothDevice getDevicePrepareConnect(String str) {
        BluetoothManager bluetoothManager = this.mBluetoothManager;
        if (bluetoothManager != null) {
            for (BluetoothDevice bluetoothDevice : bluetoothManager.getConnectedDevices(7)) {
                if (bluetoothDevice.getAddress().equalsIgnoreCase(str)) {
                    return bluetoothDevice;
                }
            }
        }
        return this.mBluetoothAdapter.getRemoteDevice(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public ScanSettings getScanSettings(BluetoothAdapter bluetoothAdapter) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(2);
        builder.setCallbackType(1);
        builder.setMatchMode(2);
        if (bluetoothAdapter.isOffloadedScanBatchingSupported()) {
            builder.setReportDelay(0L);
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSupportedGattServices(BluetoothGatt bluetoothGatt) {
        this.notifyUUIDList.clear();
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            UUID uuid = bluetoothGattService.getUuid();
            if (uuid.equals(ConstantsUUID.RX_SERVICE_UUID)) {
                Iterator<BluetoothGattCharacteristic> it = bluetoothGattService.getCharacteristics().iterator();
                while (it.hasNext()) {
                    UUID uuid2 = it.next().getUuid();
                    if (uuid2.equals(ConstantsUUID.NOTIFY_CHAR_UUID) || uuid2.equals(ConstantsUUID.CONTROL_POINT_UUID)) {
                        this.notifyUUIDList.add(new EnableNotifyUUID(uuid, uuid2, false));
                    }
                }
            } else if (uuid.equals(ConstantsUUID.MAIN_SERVICE_UUID)) {
                Iterator<BluetoothGattCharacteristic> it2 = bluetoothGattService.getCharacteristics().iterator();
                while (it2.hasNext()) {
                    UUID uuid3 = it2.next().getUuid();
                    if (uuid3.equals(ConstantsUUID.BASIC_WRITE_NOTIFY_UUID)) {
                        this.notifyUUIDList.add(new EnableNotifyUUID(uuid, uuid3, false));
                    }
                }
            }
        }
    }

    public static boolean isBusyLogThrottled(int i10) {
        return i10 == 1 || i10 % 100 == 0;
    }

    public static boolean isEmptyAddress(String str) {
        return str == null || str.length() == 0;
    }

    public static String resolveReconnectAddress(String str, BluetoothDevice bluetoothDevice) {
        if (str != null && str.length() != 0) {
            return str;
        }
        if (bluetoothDevice != null) {
            return bluetoothDevice.getAddress();
        }
        return null;
    }

    private void sendCallbackConnectDeivce(BluetoothDevice bluetoothDevice) {
        ArrayList<BTConnectListener> arrayList = this.btStateList;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.btStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.btStateList.get(i10).onConnectDevice(bluetoothDevice);
        }
    }

    private void sendCallbackDeivceConnectState(int i10) {
        ArrayList<BTConnectListener> arrayList = this.btStateList;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.btStateList.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.btStateList.get(i11).onConnectState(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCallbackGattMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
        ArrayList<BTConnectListener> arrayList = this.btStateList;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.btStateList.size();
        for (int i12 = 0; i12 < size; i12++) {
            this.btStateList.get(i12).onBleDataBlockChanged(bluetoothGatt, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCallbackReturnData(byte[] bArr) {
        if (this.receiveCommandCheck == null) {
            this.receiveCommandCheck = new ReceiveCommandCheck();
        }
        StringBuilder sb2 = new StringBuilder("开始校验数据: ");
        sb2.append(TypeConversion.bin2HexStr(bArr));
        sb2.append(" 长度=");
        sb2.append(bArr != null ? bArr.length : 0);
        ALog.m63850d(TAG, sb2.toString());
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrCommandCheck = this.receiveCommandCheck.commandCheck(bArr);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (bArrCommandCheck == null) {
            ALog.m63854w(TAG, "数据被过滤（可能是分包拼接中、校验失败或格式错误） 耗时=" + jCurrentTimeMillis2 + "ms");
            return;
        }
        ALog.m63852i(TAG, "数据校验通过，准备回调 长度=" + bArrCommandCheck.length + " 耗时=" + jCurrentTimeMillis2 + "ms");
        ArrayList<BTConnectListener> arrayList = this.btStateList;
        if (arrayList == null || arrayList.isEmpty()) {
            ALog.m63854w(TAG, " 没有注册监听器，数据无法传递");
            return;
        }
        int size = this.btStateList.size();
        ALog.m63850d(TAG, "回调 " + size + " 个监听器");
        for (int i10 = 0; i10 < size; i10++) {
            try {
                this.btStateList.get(i10).onCommand_d2a(bArrCommandCheck);
            } catch (Exception e10) {
                ALog.m63851e(TAG, "回调监听器异常 index=" + i10 + " error=" + e10.getMessage());
                e10.printStackTrace();
            }
        }
    }

    private void sendCallbackReturnRawData(byte[] bArr) {
        ArrayList<BTConnectListener> arrayList = this.btStateList;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.btStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.btStateList.get(i10).onCommand_d2a_raw(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHandleMessage(int i10, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        byte[] bArr;
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null || value.length <= 0) {
            bArr = null;
        } else {
            bArr = new byte[value.length];
            System.arraycopy(value, 0, bArr, 0, value.length);
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i10;
        messageObtain.obj = bArr;
        this.handler.sendMessage(messageObtain);
    }

    private void showMessage(String str) {
        ALog.m63851e(TAG, "Error:" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConnectionState(int i10) {
        if (this.mConnectionState != i10) {
            this.mConnectionState = i10;
            sendCallbackDeivceConnectState(i10);
        }
    }

    public void close() {
        if (this.mBluetoothGatt == null) {
            return;
        }
        ALog.m63854w(TAG, "mBluetoothGatt closed");
        try {
            this.mBluetoothGatt.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        } finally {
            this.mBluetoothGatt = null;
        }
    }

    public synchronized boolean connect(String str) {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            ALog.m63850d(TAG, "connect: BluetoothAdapter not initialized.");
            return false;
        }
        if (!bluetoothAdapter.isEnabled()) {
            ALog.m63850d(TAG, "connect: BluetoothAdapter is not enable.");
            return false;
        }
        int i10 = this.mConnectionState;
        if (i10 != 1 && i10 != 2) {
            if (TextUtils.isEmpty(str)) {
                ALog.m63850d(TAG, "connect: Unspecified address.");
                return false;
            }
            String upperCase = str.trim().toUpperCase(Locale.US);
            if (!BluetoothAdapter.checkBluetoothAddress(upperCase)) {
                ALog.m63850d(TAG, "connect: invalid BT address");
                return false;
            }
            close();
            BluetoothDevice devicePrepareConnect = getDevicePrepareConnect(upperCase);
            if (devicePrepareConnect == null) {
                ALog.m63854w(TAG, "connect: Device not found.  Unable to connect.");
                return false;
            }
            this.mBluetoothGatt = devicePrepareConnect.connectGatt(this.mContext, false, this.mGattCallback, 2);
            ALog.m63850d(TAG, "Trying to create a new connection. mBluetoothGatt = " + this.mBluetoothGatt.getDevice().getAddress());
            this.connectDevice = devicePrepareConnect;
            this.lastConnectAddress = upperCase;
            updateConnectionState(1);
            if (this.connectOvertime == null) {
                this.connectOvertime = new ConnectOvertime(this);
            }
            this.handler.postDelayed(this.connectOvertime, 30000L);
            return true;
        }
        ALog.m63850d(TAG, "connect: Bluetooth device not disconnect.mConnectionState = " + this.mConnectionState);
        return false;
    }

    public void disconnect() {
        if (this.mBluetoothAdapter == null || this.mBluetoothGatt == null) {
            ALog.m63854w(TAG, "BluetoothAdapter not initialized");
            return;
        }
        this.connectDevice = null;
        if (Build.VERSION.SDK_INT >= 31 && !AppUtil.checkHasConnectPermission(this.mContext)) {
            ALog.m63854w(TAG, "disconnect: missing BLUETOOTH_CONNECT permission, force close");
            deviceDisconnect();
            return;
        }
        try {
            this.mBluetoothGatt.disconnect();
        } catch (SecurityException e10) {
            ALog.m63851e(TAG, "disconnect: SecurityException " + e10);
            deviceDisconnect();
        }
    }

    public boolean enableCameraFastNotification(boolean z10) {
        boolean z11 = false;
        if (this.mBluetoothGatt == null) {
            ALog.m63850d(TAG, "enableCameraFastNotification: mBluetoothGatt is null");
            return false;
        }
        StringBuilder sb2 = new StringBuilder("enableCameraFastNotification: enable=");
        sb2.append(z10);
        sb2.append(", hasFD04=");
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        UUID uuid = ConstantsUUID.RX_SERVICE_UUID;
        sb2.append((bluetoothGatt.getService(uuid) == null || this.mBluetoothGatt.getService(uuid).getCharacteristic(ConstantsUUID.CAMERA_FAST_WRITE_UUID) == null) ? false : true);
        sb2.append(", hasFD05=");
        if (this.mBluetoothGatt.getService(uuid) != null && this.mBluetoothGatt.getService(uuid).getCharacteristic(ConstantsUUID.CAMERA_FAST_NOTIFY_UUID) != null) {
            z11 = true;
        }
        sb2.append(z11);
        ALog.m63850d(TAG, sb2.toString());
        A2DQueue a2DQueue = this.a2DQueue;
        if (a2DQueue != null) {
            a2DQueue.enableTXNotification(z10, uuid, ConstantsUUID.CAMERA_FAST_NOTIFY_UUID);
            return true;
        }
        boolean zEnableTXNotification = enableTXNotification(z10, uuid, ConstantsUUID.CAMERA_FAST_NOTIFY_UUID);
        ALog.m63850d(TAG, "enableCameraFastNotification direct result=" + zEnableTXNotification);
        return zEnableTXNotification;
    }

    public boolean enableTXNotification(boolean z10, UUID uuid, UUID uuid2) {
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mBluetoothGatt = null");
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(uuid);
        if (service == null) {
            showMessage(">>>enableRXNotification  Rx service not found!<<<<<<<<<");
            sendHandleMessage(1004);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
        if (characteristic == null) {
            showMessage(">>>>enableRXNotification  Tx characteristic not found!<<<<<<<<");
            sendHandleMessage(1004);
            return false;
        }
        if ((characteristic.getProperties() & 16) != 0) {
            this.mBluetoothGatt.setCharacteristicNotification(characteristic, z10);
            BluetoothGattDescriptor descriptor = characteristic.getDescriptor(CCCD);
            if (descriptor != null) {
                if (!z10) {
                    descriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
                } else if (ConstantsUUID.CAMERA_FAST_NOTIFY_UUID.equals(uuid2)) {
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                    ALog.m63850d(TAG, "FD05 CCCD 使用 ENABLE_NOTIFICATION_VALUE(0x0001)");
                } else {
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                }
                return this.mBluetoothGatt.writeDescriptor(descriptor);
            }
        }
        return false;
    }

    public void forceReconnect() {
        final String strResolveReconnectAddress = resolveReconnectAddress(this.lastConnectAddress, this.connectDevice);
        ALog.m63851e(TAG, "forceReconnect: 写通道卡死，强制 GATT 重连, address=" + strResolveReconnectAddress);
        A2DQueue a2DQueue = this.a2DQueue;
        if (a2DQueue != null) {
            a2DQueue.clear();
        }
        disconnect();
        close();
        updateConnectionState(3);
        if (isEmptyAddress(strResolveReconnectAddress)) {
            return;
        }
        this.delayScheduler.postDelayed(new Runnable() { // from class: com.qix.library.bluetooth.BLEBluetooth.6
            @Override // java.lang.Runnable
            public void run() {
                BLEBluetooth.this.connect(strResolveReconnectAddress);
            }
        }, CAMERA_FAST_WRITE_WATCHDOG_MS);
    }

    public BluetoothDevice getBluetoothDevice() {
        if (this.mBluetoothGatt == null) {
            ALog.m63850d(TAG, "mBluetoothGatt is null");
        }
        if (this.mConnectionState == 2) {
            return this.connectDevice;
        }
        ALog.m63850d(TAG, "Bluetooth not connected");
        return null;
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.mBluetoothGatt;
    }

    public int getConnectionState() {
        return this.mConnectionState;
    }

    public int getNegotiatedMtu() {
        return this.currentMtu;
    }

    public boolean initialize() {
        if (this.mBluetoothManager == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) this.mContext.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
            this.mBluetoothManager = bluetoothManager;
            if (bluetoothManager == null) {
                showMessage("Unable to initialize BluetoothManager.");
                return false;
            }
        }
        BluetoothAdapter adapter = this.mBluetoothManager.getAdapter();
        this.mBluetoothAdapter = adapter;
        if (adapter == null) {
            showMessage("Unable to obtain a BluetoothAdapter.");
            return false;
        }
        if (this.bluetoothCleanReceiver != null) {
            return true;
        }
        ALog.m63850d(TAG, "registerReceiver");
        this.bluetoothCleanReceiver = new BluetoothCleanReceiver(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.mContext.registerReceiver(this.bluetoothCleanReceiver, intentFilter);
        return true;
    }

    public void overtimeDisconnect() {
        if (this.mBluetoothAdapter == null) {
            ALog.m63850d(TAG, "overtimeDisconnect: BluetoothAdapter is null");
            return;
        }
        A2DQueue a2DQueue = this.a2DQueue;
        if (a2DQueue != null) {
            a2DQueue.clear();
        }
        if (Build.VERSION.SDK_INT >= 31 && !AppUtil.checkHasConnectPermission(this.mContext)) {
            ALog.m63854w(TAG, "overtimeDisconnect: missing BLUETOOTH_CONNECT permission, force close");
            deviceDisconnect();
        } else {
            disconnect();
            close();
            updateConnectionState(3);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void requestCameraFastConnectionPriority(boolean z10) {
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            return;
        }
        try {
            bluetoothGatt.requestConnectionPriority(z10 ? 1 : 0);
        } catch (SecurityException e10) {
            ALog.m63851e(TAG, "requestCameraFastConnectionPriority SecurityException: " + e10);
        }
    }

    public void resetBluetoothConfigure() {
        A2DQueue a2DQueue = this.a2DQueue;
        if (a2DQueue != null) {
            a2DQueue.clear();
        }
        if (this.mBluetoothAdapter != null) {
            this.mBluetoothAdapter = null;
        }
        if (this.mBluetoothManager != null) {
            this.mBluetoothManager = null;
        }
        deviceDisconnect();
    }

    public void scanDevice(boolean z10) {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            ALog.m63850d(TAG, "scanDevice: BluetoothAdapter is null");
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            ALog.m63850d(TAG, "scanDevice: BluetoothAdapter is not enable");
            return;
        }
        if (this.scanCallback21 == null) {
            this.scanCallback21 = new DeviceLeScanCallback21(this.btStateList);
        }
        if (this.bluetoothLeScanner == null) {
            this.bluetoothLeScanner = this.mBluetoothAdapter.getBluetoothLeScanner();
        }
        if (z10) {
            CachedThreadProxy.getInstance().executeTask(new Runnable() { // from class: com.qix.library.bluetooth.BLEBluetooth.2
                @Override // java.lang.Runnable
                public void run() {
                    BLEBluetooth bLEBluetooth = BLEBluetooth.this;
                    BLEBluetooth.this.bluetoothLeScanner.startScan((List<ScanFilter>) null, bLEBluetooth.getScanSettings(bLEBluetooth.mBluetoothAdapter), BLEBluetooth.this.scanCallback21);
                }
            });
        } else {
            this.bluetoothLeScanner.stopScan(this.scanCallback21);
        }
    }

    public void setCameraFastListener(CameraFastListener cameraFastListener) {
        this.cameraFastListener = cameraFastListener;
    }

    public void setConnectListenerArr(ArrayList<BTConnectListener> arrayList) {
        this.btStateList = arrayList;
    }

    public void setQueue(A2DQueue a2DQueue) {
        this.a2DQueue = a2DQueue;
    }

    public void setUpgradeState(boolean z10) {
        if (this.mBluetoothGatt == null) {
            ALog.m63850d(TAG, "setUpgradeState Bluetooth device not connected. mBluetoothGatt = null");
            return;
        }
        if (this.mConnectionState != 2) {
            ALog.m63850d(TAG, "setUpgradeState Bluetooth device not connected. mConnectionState = " + this.mConnectionState);
        } else {
            this.upgradeState = z10;
            if (z10) {
                this.upgradeIndex = 0;
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public int writeCameraFastCharacteristic(byte[] bArr) {
        int i10;
        if (bArr == null || bArr.length == 0) {
            return 2;
        }
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null || this.mConnectionState != 2) {
            ALog.m63850d(TAG, "writeCameraFastCharacteristic: not connected");
            return 2;
        }
        BluetoothGattService service = bluetoothGatt.getService(ConstantsUUID.RX_SERVICE_UUID);
        if (service == null) {
            ALog.m63851e(TAG, "writeCameraFastCharacteristic: FD00 service not found");
            return 2;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(ConstantsUUID.CAMERA_FAST_WRITE_UUID);
        if (characteristic == null) {
            ALog.m63851e(TAG, "writeCameraFastCharacteristic: FD04 characteristic not found");
            return 2;
        }
        if ((characteristic.getProperties() & 4) == 0) {
            ALog.m63851e(TAG, "writeCameraFastCharacteristic: FD04 has no WRITE_NO_RESPONSE property");
            return 2;
        }
        try {
            i10 = 2;
            try {
                if (Build.VERSION.SDK_INT < 33) {
                    if (this.cameraFastWriteInFlight) {
                        int i11 = this.cameraFastBusyCount + 1;
                        this.cameraFastBusyCount = i11;
                        if (isBusyLogThrottled(i11)) {
                            ALog.m63854w(TAG, "writeCameraFastCharacteristic: inFlight BUSY x" + this.cameraFastBusyCount + " len=" + bArr.length);
                        }
                        return 1;
                    }
                    characteristic.setWriteType(1);
                    characteristic.setValue(bArr);
                    if (!this.mBluetoothGatt.writeCharacteristic(characteristic)) {
                        return 1;
                    }
                    ALog.m63850d(TAG, "FD04 写入: " + TypeConversion.bin2HexStr(bArr) + " 长度=" + bArr.length);
                    this.cameraFastWriteInFlight = true;
                    this.cameraFastBusyCount = 0;
                    this.delayScheduler.removeCallbacks(this.cameraFastWriteWatchdog);
                    this.delayScheduler.postDelayed(this.cameraFastWriteWatchdog, CAMERA_FAST_WRITE_WATCHDOG_MS);
                    return 0;
                }
                int iWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic, bArr, 1);
                if (iWriteCharacteristic == 0) {
                    ALog.m63850d(TAG, "FD04 写入: " + TypeConversion.bin2HexStr(bArr) + " 长度=" + bArr.length);
                    this.cameraFastWriteInFlight = true;
                    this.cameraFastBusyCount = 0;
                    this.delayScheduler.removeCallbacks(this.cameraFastWriteWatchdog);
                    this.delayScheduler.postDelayed(this.cameraFastWriteWatchdog, CAMERA_FAST_WRITE_WATCHDOG_MS);
                    return 0;
                }
                if (iWriteCharacteristic != 201) {
                    ALog.m63851e(TAG, "writeCameraFastCharacteristic: write failed, result=" + iWriteCharacteristic);
                    return 2;
                }
                int i12 = this.cameraFastBusyCount + 1;
                this.cameraFastBusyCount = i12;
                if (isBusyLogThrottled(i12)) {
                    ALog.m63854w(TAG, "writeCameraFastCharacteristic: BUSY x" + this.cameraFastBusyCount + " len=" + bArr.length);
                }
                return 1;
            } catch (SecurityException e10) {
                e = e10;
                ALog.m63851e(TAG, "writeCameraFastCharacteristic SecurityException: " + e);
                return i10;
            }
        } catch (SecurityException e11) {
            e = e11;
            i10 = 2;
        }
    }

    public boolean writeRXCharacteristic(byte[] bArr) {
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mBluetoothGatt = null");
            return false;
        }
        if (this.mConnectionState != 2) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mConnectionState = " + this.mConnectionState);
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(ConstantsUUID.RX_SERVICE_UUID);
        if (service == null) {
            showMessage("writeRXCharacteristic Rx service not found!");
            sendHandleMessage(1004);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(ConstantsUUID.WRITE_CHAR_UUID);
        if (characteristic == null) {
            showMessage("writeRXCharacteristic Rx characteristic not found!");
            sendHandleMessage(1004);
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        this.sendValue = bArr;
        int length = bArr.length;
        int i10 = this.mtuValue;
        if (length > i10) {
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr, 0, bArr3, 0, i10);
            characteristic.setValue(bArr3);
            return this.mBluetoothGatt.writeCharacteristic(characteristic);
        }
        characteristic.setValue(bArr);
        boolean zWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic);
        ALog.m63850d(TAG, "write TXchar - status=" + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    public boolean writeRXCharacteristicOTA(byte[] bArr) {
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mBluetoothGatt = null");
            return false;
        }
        if (this.mConnectionState != 2) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mConnectionState = " + this.mConnectionState);
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(ConstantsUUID.RX_SERVICE_UUID);
        if (service == null) {
            showMessage("writeRXCharacteristic Rx service not found!");
            sendHandleMessage(1004);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(ConstantsUUID.CONTROL_POINT_UUID);
        if (characteristic == null) {
            showMessage("writeRXCharacteristic Rx characteristic not found!");
            sendHandleMessage(1004);
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        this.sendValue = bArr;
        int length = bArr.length;
        int i10 = this.mtuValue;
        if (length > i10) {
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr, 0, bArr3, 0, i10);
            characteristic.setValue(bArr3);
            return this.mBluetoothGatt.writeCharacteristic(characteristic);
        }
        characteristic.setValue(bArr);
        boolean zWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic);
        ALog.m63850d(TAG, "write TXchar - status=" + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    public boolean writeRXCharacteristicRequest(byte[] bArr) {
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mBluetoothGatt = null");
            return false;
        }
        if (this.mConnectionState != 2) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mConnectionState = " + this.mConnectionState);
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(ConstantsUUID.RX_SERVICE_UUID);
        if (service == null) {
            showMessage("writeRXCharacteristic Rx service not found!");
            sendHandleMessage(1004);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(ConstantsUUID.CONTROL_POINT_UUID);
        if (characteristic == null) {
            showMessage("writeRXCharacteristic Rx characteristic not found!");
            sendHandleMessage(1004);
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        this.sendValue = bArr;
        int length = bArr.length;
        int i10 = this.mtuValue;
        if (length > i10) {
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr, 0, bArr3, 0, i10);
            characteristic.setValue(bArr3);
            return this.mBluetoothGatt.writeCharacteristic(characteristic);
        }
        characteristic.setValue(bArr);
        boolean zWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic);
        ALog.m63850d(TAG, "write TXchar - status=" + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    public boolean writeRXCharacteristicRequestPay(byte[] bArr) {
        boolean zWriteCharacteristic;
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            return false;
        }
        if (this.mConnectionState != 2) {
            ALog.m63850d(TAG, "Bluetooth device not connected. mConnectionState = " + this.mConnectionState);
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(ConstantsUUID.MAIN_SERVICE_UUID);
        if (service == null) {
            showMessage("writeRXCharacteristic Rx service not found!");
            sendHandleMessage(1004);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(ConstantsUUID.BASIC_WRITE_NOTIFY_UUID);
        if (characteristic == null) {
            showMessage("writeRXCharacteristic Rx characteristic not found!");
            sendHandleMessage(1004);
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        this.sendValue = bArr;
        int length = bArr.length;
        int i10 = this.mtuValue;
        if (length <= i10) {
            characteristic.setValue(bArr);
            zWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic);
            ALog.m63850d(TAG, "write TXchar - status=" + zWriteCharacteristic);
        } else {
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr, 0, bArr3, 0, i10);
            characteristic.setValue(bArr3);
            zWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic);
        }
        ALog.m63850d(TAG, "支付 writeRXCharacteristicRequestPay -> status= " + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHandleMessage(int i10) {
        this.handler.sendEmptyMessage(i10);
    }

    public BLEBluetooth(Context context, DelayScheduler delayScheduler) {
        ALog.m63850d(TAG, "Bluetooth version is ___");
        this.mContext = context;
        this.delayScheduler = delayScheduler;
    }
}

package com.qix.library.legacysdk.internal.connection;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.watchtool.JLBluetoothHelper;
import com.jieli.watchtool.tool.bluetooth.BluetoothEventListener;
import com.jieli.watchtool.tool.bluetooth.BluetoothHelper;
import com.qix.library.bean.BadgeInfoReturn;
import com.qix.library.bean.BindResponse;
import com.qix.library.bean.BluetoothLeDevice;
import com.qix.library.bean.ResponseState;
import com.qix.library.legacysdk.internal.DeviceIdFactory;
import com.qix.library.legacysdk.internal.LegacyLog;
import com.qix.library.legacysdk.internal.callback.LegacyConnectionListener;
import com.qix.library.legacysdk.internal.callback.LegacyDeviceInfoListener;
import com.qix.library.legacysdk.internal.callback.LegacyScanListener;
import com.qix.library.legacysdk.internal.connection.adv.BleAdvertisementData;
import com.qix.library.legacysdk.internal.connection.adv.BleAdvertisementParser;
import com.qix.library.legacysdk.internal.connection.adv.DeviceShape;
import com.qix.library.legacysdk.internal.connection.adv.DeviceType;
import com.qix.library.legacysdk.internal.model.ConnectionState;
import com.qix.library.legacysdk.internal.model.LegacyDevice;
import com.qix.library.legacysdk.internal.model.LegacyDeviceInfo;
import com.qix.library.legacysdk.internal.model.LegacyShape;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.BTConnectListener;
import com.qix.library.sdk.IReceiveListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyConnection implements BTConnectListener, IReceiveListener {
    private static final long BADGE_INFO_TIMEOUT_MS = 5000;
    private static final long BIND_DELAY_MS = 1550;
    private static final long SCAN_NOTIFY_INTERVAL_MS = 2000;
    private final Context appContext;
    private Runnable badgeInfoTimeout;
    private volatile BadgeInfoWaiter badgeInfoWaiter;
    private Runnable bindRunnable;
    private volatile LegacyConnectionListener connListener;
    private volatile LegacyDeviceInfo deviceInfo;
    private volatile LegacyDeviceInfoListener deviceInfoListener;
    private volatile BindResponse lastBind;
    private volatile LegacyScanListener scanListener;
    private BluetoothLeScanner scanner;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final BTBluetoothManager btManager = BTBluetoothManager.getInstance();
    private final BTCommandManager cmd = BTCommandManager.getInstance();
    private final Map<String, Long> lastScanNotifyTime = new HashMap();
    private volatile ConnectionState state = ConnectionState.DISCONNECTED;
    private volatile boolean jlReady = false;
    private final CopyOnWriteArrayList<AckListener> ackListeners = new CopyOnWriteArrayList<>();
    private final AtomicBoolean refreshResolved = new AtomicBoolean(false);
    private volatile boolean scanning = false;
    private final BluetoothEventListener jlCallback = new BluetoothEventListener() { // from class: com.qix.library.legacysdk.internal.connection.LegacyConnection.1
        @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
        public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
            super.onConnection(bluetoothDevice, i10);
            LegacyConnection.this.jlReady = i10 == 2;
        }
    };
    private final ScanCallback scanCallback = new C116362();

    /* JADX INFO: renamed from: com.qix.library.legacysdk.internal.connection.LegacyConnection$2 */
    public class C116362 extends ScanCallback {
        public C116362() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScanFailed$1(int i10) {
            if (LegacyConnection.this.scanListener != null) {
                LegacyConnection.this.scanListener.onScanFailed(1001, "scan failed: " + i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScanResult$0(LegacyDevice legacyDevice) {
            if (LegacyConnection.this.scanListener != null) {
                LegacyConnection.this.scanListener.onDeviceFound(legacyDevice);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(final int i10) {
            LegacyConnection.this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66241a.lambda$onScanFailed$1(i10);
                }
            });
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i10, ScanResult scanResult) {
            String str = "";
            ScanRecord scanRecord = scanResult.getScanRecord();
            if (scanRecord == null) {
                return;
            }
            BleAdvertisementData fromScanRecord = BleAdvertisementParser.parseFromScanRecord(scanRecord);
            if (fromScanRecord.isValid() && fromScanRecord.getDeviceType() == DeviceType.BAJI) {
                String address = scanResult.getDevice().getAddress();
                long jUptimeMillis = SystemClock.uptimeMillis();
                Long l10 = (Long) LegacyConnection.this.lastScanNotifyTime.get(address);
                if (l10 == null || jUptimeMillis - l10.longValue() >= LegacyConnection.SCAN_NOTIFY_INTERVAL_MS) {
                    LegacyConnection.this.lastScanNotifyTime.put(address, Long.valueOf(jUptimeMillis));
                    LegacyShape legacyShape = fromScanRecord.getDeviceShape() == DeviceShape.CIRCLE ? LegacyShape.CIRCLE : LegacyShape.SQUARE;
                    try {
                        String name = scanResult.getDevice().getName();
                        if (name != null) {
                            str = name;
                        }
                    } catch (Exception unused) {
                    }
                    final LegacyDevice legacyDevice = new LegacyDevice(address, str, legacyShape, scanResult.getRssi());
                    LegacyConnection.this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f66243a.lambda$onScanResult$0(legacyDevice);
                        }
                    });
                }
            }
        }
    }

    public interface AckListener {
        void onAck(byte b10);
    }

    public interface BadgeInfoWaiter {
        void onInfo(BadgeInfoReturn badgeInfoReturn);
    }

    public interface MemoryInfoCallback {
        void onResult(Integer num);
    }

    public LegacyConnection(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        BluetoothManager bluetoothManager = (BluetoothManager) applicationContext.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        if (bluetoothManager == null || bluetoothManager.getAdapter() == null) {
            return;
        }
        this.scanner = bluetoothManager.getAdapter().getBluetoothLeScanner();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m63737a(LegacyScanListener legacyScanListener) {
        if (legacyScanListener != null) {
            legacyScanListener.onScanFinished();
        }
    }

    private void clearBadgeInfoWaiter() {
        this.badgeInfoWaiter = null;
        Runnable runnable = this.badgeInfoTimeout;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
            this.badgeInfoTimeout = null;
        }
    }

    private void handleBadgeInfo(final BadgeInfoReturn badgeInfoReturn) {
        BindResponse bindResponse = this.lastBind;
        if (bindResponse == null) {
            return;
        }
        if (this.state != ConnectionState.BIND_SUCCESS) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66236a.lambda$handleBadgeInfo$14(badgeInfoReturn);
                }
            });
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66238a.lambda$handleBadgeInfo$15();
                }
            });
            return;
        }
        final LegacyDeviceInfo legacyDeviceInfo = new LegacyDeviceInfo(badgeInfoReturn.getMemory(), badgeInfoReturn.getPictureWidth(), badgeInfoReturn.getPictureHeigh(), bindResponse.getFirmwaVersion() != null ? bindResponse.getFirmwaVersion() : "", bindResponse.getFunctionBytes() != null ? bindResponse.getFunctionBytes() : new byte[0]);
        this.deviceInfo = legacyDeviceInfo;
        LegacyLog.m63734d("bind success: memory=" + legacyDeviceInfo.memoryKb + "KB, " + legacyDeviceInfo.pictureWidth + "x" + legacyDeviceInfo.pictureHeight + ", fw=" + legacyDeviceInfo.firmwareVersion);
        this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f66239a.lambda$handleBadgeInfo$16(legacyDeviceInfo);
            }
        });
    }

    private void handleBind(final BindResponse bindResponse) {
        if (bindResponse.getState() == 0) {
            this.lastBind = bindResponse;
            startJlConnection();
            updateState(ConnectionState.BIND_SUCCESS);
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66230a.lambda$handleBind$13();
                }
            });
            return;
        }
        LegacyLog.m63736w("bind failed, state=" + bindResponse.getState());
        updateState(ConnectionState.BIND_FAIL);
        this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f66228a.lambda$handleBind$12(bindResponse);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$disconnect$10(LegacyConnectionListener legacyConnectionListener) {
        if (this.connListener == legacyConnectionListener) {
            this.connListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleBadgeInfo$14(BadgeInfoReturn badgeInfoReturn) {
        updateMemoryKb(badgeInfoReturn.getMemory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleBadgeInfo$15() {
        if (this.deviceInfoListener != null) {
            this.deviceInfoListener.onError(1003, "device not bound");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleBadgeInfo$16(LegacyDeviceInfo legacyDeviceInfo) {
        if (this.deviceInfoListener != null) {
            this.deviceInfoListener.onSuccess(legacyDeviceInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleBind$12(BindResponse bindResponse) {
        if (this.connListener != null) {
            this.connListener.onError(1003, "bind state=" + bindResponse.getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleBind$13() {
        if (this.connListener != null) {
            this.connListener.onBindSuccess("bind success");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectState$11() {
        this.cmd.command_a2d_bindRequest(this.appContext, DeviceIdFactory.current());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshMemoryInfo$0(BadgeInfoReturn badgeInfoReturn, MemoryInfoCallback memoryInfoCallback) {
        clearBadgeInfoWaiter();
        updateMemoryKb(badgeInfoReturn.getMemory());
        memoryInfoCallback.onResult(Integer.valueOf(badgeInfoReturn.getMemory()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshMemoryInfo$1(final MemoryInfoCallback memoryInfoCallback, final BadgeInfoReturn badgeInfoReturn) {
        if (this.refreshResolved.compareAndSet(false, true)) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66224a.lambda$refreshMemoryInfo$0(badgeInfoReturn, memoryInfoCallback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshMemoryInfo$3(long j10, final MemoryInfoCallback memoryInfoCallback) {
        if (this.refreshResolved.compareAndSet(false, true)) {
            LegacyLog.m63736w("refreshMemoryInfo timeout after " + j10 + "ms");
            clearBadgeInfoWaiter();
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.b
                @Override // java.lang.Runnable
                public final void run() {
                    memoryInfoCallback.onResult(null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateState$4(ConnectionState connectionState) {
        if (this.connListener != null) {
            this.connListener.onStateChanged(connectionState);
        }
    }

    private void startJlConnection() {
        try {
            BluetoothDevice device = this.btManager.getDevice();
            if (device == null) {
                return;
            }
            if (JLBluetoothHelper.getInstance().getConnectDevice() != null) {
                this.jlReady = true;
                BluetoothHelper.getInstance().addBluetoothEventListener(this.jlCallback);
                return;
            }
            BluetoothManager bluetoothManager = (BluetoothManager) this.appContext.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
            if (bluetoothManager != null && bluetoothManager.getAdapter() != null) {
                JLBluetoothHelper.getInstance().connectDevice(bluetoothManager.getAdapter().getRemoteDevice(device.getAddress()), this.jlCallback);
            }
        } catch (Exception e10) {
            LegacyLog.m63736w("startJlConnection error: " + e10.getMessage());
        }
    }

    private void updateMemoryKb(int i10) {
        LegacyDeviceInfo legacyDeviceInfo = this.deviceInfo;
        if (legacyDeviceInfo == null) {
            return;
        }
        this.deviceInfo = new LegacyDeviceInfo(i10, legacyDeviceInfo.pictureWidth, legacyDeviceInfo.pictureHeight, legacyDeviceInfo.firmwareVersion, legacyDeviceInfo.functionBytes);
    }

    private void updateState(final ConnectionState connectionState) {
        LegacyLog.m63734d("connection state -> " + connectionState);
        this.state = connectionState;
        this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f66220a.lambda$updateState$4(connectionState);
            }
        });
    }

    public void addAckListener(AckListener ackListener) {
        this.ackListeners.add(ackListener);
    }

    public void cancelPendingRefresh() {
        clearBadgeInfoWaiter();
    }

    public void connect(String str, LegacyConnectionListener legacyConnectionListener) {
        LegacyLog.m63734d("connect " + str);
        if (this.scanning) {
            this.scanning = false;
            try {
                BluetoothLeScanner bluetoothLeScanner = this.scanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(this.scanCallback);
                }
            } catch (IllegalStateException | SecurityException unused) {
            }
        }
        Runnable runnable = this.bindRunnable;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
        }
        this.bindRunnable = null;
        this.connListener = legacyConnectionListener;
        this.lastBind = null;
        this.deviceInfo = null;
        this.jlReady = false;
        try {
            JLBluetoothHelper.getInstance().destroy();
        } catch (Exception unused2) {
        }
        this.btManager.connect(str);
    }

    public String connectedDeviceMac() {
        try {
            BluetoothDevice device = this.btManager.getDevice();
            if (device != null) {
                return device.getAddress();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public LegacyDeviceInfo currentInfo() {
        return this.deviceInfo;
    }

    public ConnectionState currentState() {
        return this.state;
    }

    public void disconnect() {
        LegacyLog.m63734d("disconnect");
        if (this.scanning) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.scanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(this.scanCallback);
                }
            } catch (Exception unused) {
            }
            this.scanning = false;
        }
        Runnable runnable = this.bindRunnable;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
            this.bindRunnable = null;
        }
        try {
            BluetoothDevice connectDevice = JLBluetoothHelper.getInstance().getConnectDevice();
            if (connectDevice != null) {
                JLBluetoothHelper.getInstance().disconnectDevice(connectDevice);
            }
        } catch (Exception unused2) {
        }
        try {
            this.btManager.disconnect();
        } catch (Exception unused3) {
        }
        this.jlReady = false;
        updateState(ConnectionState.DISCONNECTED);
        clearBadgeInfoWaiter();
        final LegacyConnectionListener legacyConnectionListener = this.connListener;
        this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f66222a.lambda$disconnect$10(legacyConnectionListener);
            }
        });
    }

    public void getDeviceInfo(LegacyDeviceInfoListener legacyDeviceInfoListener) {
        this.deviceInfoListener = legacyDeviceInfoListener;
        this.cmd.command_a2d_req_badge_info();
    }

    public void init() {
        this.btManager.init(this.appContext);
        this.btManager.registerListener(this);
    }

    public boolean isTransferReady() {
        return this.state == ConnectionState.BIND_SUCCESS && this.jlReady;
    }

    @Override // com.qix.library.sdk.BTConnectListener
    public void onBleDataBlockChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
    }

    @Override // com.qix.library.sdk.BTConnectListener
    public void onCommand_d2a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            this.cmd.command_d2a_parse(this.appContext, bArr, this);
        } catch (Exception e10) {
            LegacyLog.m63736w("command_d2a_parse error: " + e10.getMessage());
        }
    }

    @Override // com.qix.library.sdk.BTConnectListener
    public void onCommand_d2a_raw(byte[] bArr) {
    }

    @Override // com.qix.library.sdk.BTConnectListener
    public void onConnectDevice(BluetoothDevice bluetoothDevice) {
    }

    @Override // com.qix.library.sdk.BTConnectListener
    public void onConnectState(int i10) {
        if (i10 == 1) {
            updateState(ConnectionState.CONNECTING);
            return;
        }
        if (i10 == 2) {
            updateState(ConnectionState.CONNECTED);
            Runnable runnable = this.bindRunnable;
            if (runnable != null) {
                this.main.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66214a.lambda$onConnectState$11();
                }
            };
            this.bindRunnable = runnable2;
            this.main.postDelayed(runnable2, BIND_DELAY_MS);
            return;
        }
        if (i10 != 3) {
            return;
        }
        Runnable runnable3 = this.bindRunnable;
        if (runnable3 != null) {
            this.main.removeCallbacks(runnable3);
            this.bindRunnable = null;
        }
        this.jlReady = false;
        updateState(ConnectionState.DISCONNECTED);
    }

    @Override // com.qix.library.sdk.IReceiveListener
    public void onReceiveData(byte b10, Object obj) {
        if (b10 == 97 && (obj instanceof BindResponse)) {
            handleBind((BindResponse) obj);
            return;
        }
        if (b10 == -57 && (obj instanceof BadgeInfoReturn)) {
            BadgeInfoWaiter badgeInfoWaiter = this.badgeInfoWaiter;
            if (badgeInfoWaiter != null) {
                badgeInfoWaiter.onInfo((BadgeInfoReturn) obj);
                return;
            } else {
                handleBadgeInfo((BadgeInfoReturn) obj);
                return;
            }
        }
        if (b10 == -1 && (obj instanceof ResponseState)) {
            byte type = ((ResponseState) obj).getType();
            Iterator<AckListener> it = this.ackListeners.iterator();
            while (it.hasNext()) {
                it.next().onAck(type);
            }
        }
    }

    @Override // com.qix.library.sdk.BTConnectListener
    public void onScanDevice(BluetoothLeDevice bluetoothLeDevice) {
    }

    public void refreshMemoryInfo(final long j10, final MemoryInfoCallback memoryInfoCallback) {
        clearBadgeInfoWaiter();
        this.refreshResolved.set(false);
        BadgeInfoWaiter badgeInfoWaiter = new BadgeInfoWaiter() { // from class: com.qix.library.legacysdk.internal.connection.m
            @Override // com.qix.library.legacysdk.internal.connection.LegacyConnection.BadgeInfoWaiter
            public final void onInfo(BadgeInfoReturn badgeInfoReturn) {
                this.f66231a.lambda$refreshMemoryInfo$1(memoryInfoCallback, badgeInfoReturn);
            }
        };
        Runnable runnable = new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f66233a.lambda$refreshMemoryInfo$3(j10, memoryInfoCallback);
            }
        };
        this.badgeInfoWaiter = badgeInfoWaiter;
        this.badgeInfoTimeout = runnable;
        this.main.postDelayed(runnable, j10);
        this.cmd.command_a2d_req_badge_info();
    }

    public void removeAckListener(AckListener ackListener) {
        this.ackListeners.remove(ackListener);
    }

    public void sendFileType(byte b10) {
        this.cmd.command_a2d_setSendFileType(b10);
    }

    public boolean sendLanguage(int i10) {
        if (this.state != ConnectionState.BIND_SUCCESS) {
            LegacyLog.m63736w("sendLanguage skip: not bound (state=" + this.state + ")");
            return false;
        }
        try {
            this.cmd.command_a2d_setLanguage(i10);
            return true;
        } catch (Exception e10) {
            LegacyLog.m63736w("sendLanguage failed: " + e10.getMessage());
            return false;
        }
    }

    public boolean sendTime() {
        if (this.state != ConnectionState.BIND_SUCCESS) {
            LegacyLog.m63736w("sendTime skip: not bound (state=" + this.state + ")");
            return false;
        }
        try {
            this.cmd.command_a2d_setTime();
            return true;
        } catch (Exception e10) {
            LegacyLog.m63736w("sendTime failed: " + e10.getMessage());
            return false;
        }
    }

    public void startScan(final LegacyScanListener legacyScanListener) {
        this.scanListener = legacyScanListener;
        BluetoothManager bluetoothManager = (BluetoothManager) this.appContext.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        if (bluetoothManager == null || bluetoothManager.getAdapter() == null || !bluetoothManager.getAdapter().isEnabled()) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.c
                @Override // java.lang.Runnable
                public final void run() {
                    legacyScanListener.onScanFailed(1001, "bluetooth is off or unavailable");
                }
            });
            return;
        }
        BluetoothLeScanner bluetoothLeScanner = this.scanner;
        if (bluetoothLeScanner == null) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.d
                @Override // java.lang.Runnable
                public final void run() {
                    legacyScanListener.onScanFailed(1001, "BLE scanner unavailable");
                }
            });
            return;
        }
        if (this.scanning) {
            return;
        }
        this.lastScanNotifyTime.clear();
        try {
            bluetoothLeScanner.startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), this.scanCallback);
            this.scanning = true;
        } catch (IllegalStateException unused) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.f
                @Override // java.lang.Runnable
                public final void run() {
                    legacyScanListener.onScanFailed(1001, "bluetooth turned off");
                }
            });
        } catch (SecurityException unused2) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.e
                @Override // java.lang.Runnable
                public final void run() {
                    legacyScanListener.onScanFailed(1001, "missing scan permission");
                }
            });
        }
    }

    public void stopScan() {
        final LegacyScanListener legacyScanListener = this.scanListener;
        this.scanListener = null;
        if (this.scanning) {
            this.scanning = false;
            try {
                BluetoothLeScanner bluetoothLeScanner = this.scanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(this.scanCallback);
                }
                this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.connection.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        LegacyConnection.m63737a(legacyScanListener);
                    }
                });
            } catch (IllegalStateException | SecurityException unused) {
            }
        }
    }

    public void refreshMemoryInfo(MemoryInfoCallback memoryInfoCallback) {
        refreshMemoryInfo(BADGE_INFO_TIMEOUT_MS, memoryInfoCallback);
    }
}

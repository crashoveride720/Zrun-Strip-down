package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.scan.AllScanParam;
import com.jieli.bluetooth_connect.bean.scan.BleScanParam;
import com.jieli.bluetooth_connect.bean.scan.ScanParam;
import com.jieli.bluetooth_connect.bean.scan.SppScanParam;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener;
import com.jieli.bluetooth_connect.tool.callback.BtDiscoveryCbManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothDiscovery extends BluetoothBase implements IBluetoothDiscovery {
    private static final int MSG_DISCOVERY_TIMEOUT = 4096;
    private static volatile BluetoothDiscovery instance;
    private volatile boolean isBleScanning;
    private final BluetoothAdapter mBluetoothAdapter;
    private BluetoothDiscoveryReceiver mBluetoothDiscoveryReceiver;
    private BluetoothLeScanner mBluetoothLeScanner;
    private BluetoothReceiver mBluetoothReceiver;
    private long mStartTime;
    private final CopyOnWriteArrayList<BleScanMessage> mDiscoveredDevices = new CopyOnWriteArrayList<>();
    private final BtDiscoveryCbManager mBtDiscoveryCbManager = new BtDiscoveryCbManager();
    private ScanParam mScanParam = new BleScanParam();
    private volatile ScanState mScanState = ScanState.STATE_IDLE;
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.impl.e
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return BluetoothDiscovery.m61809d(this.f64215a, message);
        }
    });
    private final BluetoothAdapter.LeScanCallback leScanCallback = new BluetoothAdapter.LeScanCallback() { // from class: com.jieli.bluetooth_connect.impl.f
        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public final void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
            this.f64216a.filterDevice(bluetoothDevice, i10, bArr, true);
        }
    };
    private final ScanCallback mScanCallback = new ScanCallback() { // from class: com.jieli.bluetooth_connect.impl.BluetoothDiscovery.1
        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i10) {
            super.onScanFailed(i10);
            JL_Log.m61894w(BluetoothDiscovery.this.TAG, "onScanFailed", "Failed to scan ble. errorCode = " + i10);
            BluetoothDiscovery bluetoothDiscovery = BluetoothDiscovery.this;
            if (i10 == 1) {
                bluetoothDiscovery.mBtDiscoveryCbManager.onDiscoveryError(ErrorInfo.buildError(7, i10, "Repeated calls to the interface."));
            } else {
                bluetoothDiscovery.mBtDiscoveryCbManager.onDiscoveryError(ErrorInfo.buildError(8, i10, null));
                BluetoothDiscovery.this.notifyDiscoveryStatus(true, false);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i10, ScanResult scanResult) {
            BluetoothDevice device;
            super.onScanResult(i10, scanResult);
            if (scanResult == null || scanResult.getScanRecord() == null || (device = scanResult.getDevice()) == null) {
                return;
            }
            BluetoothDiscovery.this.filterDevice(device, scanResult.getRssi(), scanResult.getScanRecord().getBytes(), scanResult.isConnectable());
        }
    };

    public class BluetoothDiscoveryReceiver extends BroadcastReceiver {
        private BluetoothDiscoveryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if (intent == null || context == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            Objects.requireNonNull(action);
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    JL_Log.m61886d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_FINISHED", "stop.");
                    BluetoothDiscovery bluetoothDiscovery = BluetoothDiscovery.this;
                    bluetoothDiscovery.notifyDiscoveryStatus(bluetoothDiscovery.isBleScanWay(), false);
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    JL_Log.m61886d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_STARTED", "start.");
                    BluetoothDiscovery bluetoothDiscovery2 = BluetoothDiscovery.this;
                    bluetoothDiscovery2.notifyDiscoveryStatus(bluetoothDiscovery2.isBleScanWay(), true);
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
                    if (bluetoothDevice != null && BluetoothDiscovery.this.mScanState == ScanState.STATE_SCANNING) {
                        int scanType = BluetoothDiscovery.this.getScanType();
                        BleScanMessage enableConnect = new BleScanMessage(bluetoothDevice.getAddress()).setRssi(shortExtra).setEnableConnect(true);
                        int type = bluetoothDevice.getType();
                        if (scanType != 0) {
                            if (scanType != 1) {
                                if (scanType != 2) {
                                }
                            } else if (2 == type) {
                            }
                        } else if (1 == type) {
                        }
                        BluetoothDiscovery.this.callbackFoundDevice(bluetoothDevice, enableConnect);
                        break;
                    }
                    break;
            }
        }
    }

    public class BluetoothReceiver extends BroadcastReceiver {
        private BluetoothReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && "android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", 0);
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0);
                if (intExtra == 0 || intExtra != intExtra2) {
                    JL_Log.m61886d(BluetoothDiscovery.this.TAG, "ACTION_STATE_CHANGED", "prevState = " + intExtra + ", state = " + intExtra2);
                    if (intExtra2 == 10) {
                        BluetoothDiscovery.this.mDiscoveredDevices.clear();
                        if (BluetoothDiscovery.this.isScanning()) {
                            BluetoothDiscovery bluetoothDiscovery = BluetoothDiscovery.this;
                            bluetoothDiscovery.notifyDiscoveryStatus(bluetoothDiscovery.isBleScanWay(), false);
                        }
                    }
                }
            }
        }
    }

    public enum ScanState {
        STATE_IDLE,
        STATE_SCANNING,
        STATE_WAITING_SCAN
    }

    private BluetoothDiscovery() {
        android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) getContext().getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        this.mBluetoothAdapter = adapter == null ? BluetoothAdapter.getDefaultAdapter() : adapter;
        getBluetoothLeScanner();
        registerBtReceiver();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m61808c(BleScanMessage bleScanMessage, BleScanMessage bleScanMessage2) {
        if (bleScanMessage == null || bleScanMessage2 == null) {
            return 0;
        }
        return Integer.compare(bleScanMessage2.getRssi(), bleScanMessage.getRssi());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackFoundDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        if (this.mScanParam.isAllowRepeatCallback()) {
            this.mBtDiscoveryCbManager.onDiscoveryDevice(bluetoothDevice, bleScanMessage);
            return;
        }
        if (bleScanMessage == null) {
            return;
        }
        int iHasBleScanMessage = hasBleScanMessage(bleScanMessage);
        CopyOnWriteArrayList<BleScanMessage> copyOnWriteArrayList = this.mDiscoveredDevices;
        if (iHasBleScanMessage == -1) {
            copyOnWriteArrayList.add(bleScanMessage);
        } else {
            copyOnWriteArrayList.remove(iHasBleScanMessage);
            this.mDiscoveredDevices.add(iHasBleScanMessage, bleScanMessage);
        }
        Collections.sort(this.mDiscoveredDevices, new Comparator() { // from class: com.jieli.bluetooth_connect.impl.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BluetoothDiscovery.m61808c((BleScanMessage) obj, (BleScanMessage) obj2);
            }
        });
        if (iHasBleScanMessage == -1) {
            this.mBtDiscoveryCbManager.onDiscoveryDevice(bluetoothDevice, bleScanMessage);
        }
    }

    private boolean checkScanInvalidEnv(String str, boolean z10) {
        if (isBtScanPermissionDenied()) {
            JL_Log.m61894w(this.TAG, str, "Missing Bluetooth Scan Permission.");
            return true;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.m61894w(this.TAG, str, "Bluetooth is off.");
            return true;
        }
        if (!z10 && !hasLocationPermission()) {
            JL_Log.m61894w(this.TAG, str, "Missing location permission.");
            return true;
        }
        if (this.mBluetoothAdapter != null) {
            return false;
        }
        JL_Log.m61894w(this.TAG, str, "The device is not supported bluetooth.");
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m61809d(BluetoothDiscovery bluetoothDiscovery, Message message) {
        bluetoothDiscovery.getClass();
        if (4096 != message.what) {
            return true;
        }
        if (!bluetoothDiscovery.isScanning()) {
            return false;
        }
        bluetoothDiscovery.stopScan();
        return true;
    }

    private void executeTimeoutTask(long j10) {
        this.mHandler.removeMessages(4096);
        if (j10 <= 0) {
            return;
        }
        this.mHandler.sendEmptyMessageDelayed(4096, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void filterDevice(BluetoothDevice bluetoothDevice, int i10, byte[] bArr, boolean z10) {
        BleScanMessage data;
        if (bluetoothDevice == null || checkScanInvalidEnv("filterDevice", true)) {
            return;
        }
        if ((this.mScanParam.isSkipNoneNameDevice() && TextUtils.isEmpty(bluetoothDevice.getName())) || (data = this.mScanParam.getScanDeviceStrategy().parseData(bluetoothDevice, bArr, i10, z10)) == null) {
            return;
        }
        if (data.isShowDialog()) {
            this.mBtDiscoveryCbManager.onShowProductDialog(bluetoothDevice, data);
        }
        callbackFoundDevice(bluetoothDevice, data);
    }

    private BluetoothLeScanner getBluetoothLeScanner() {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null && this.mBluetoothLeScanner == null) {
            this.mBluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
        }
        return this.mBluetoothLeScanner;
    }

    public static BluetoothDiscovery getInstance() {
        if (instance == null) {
            synchronized (BluetoothDiscovery.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothDiscovery();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private int hasBleScanMessage(BleScanMessage bleScanMessage) {
        if (bleScanMessage == null) {
            return -1;
        }
        for (int i10 = 0; i10 < this.mDiscoveredDevices.size(); i10++) {
            if (bleScanMessage.getDeviceAddress().equals(this.mDiscoveredDevices.get(i10).getDeviceAddress())) {
                return i10;
            }
        }
        return -1;
    }

    private boolean hasLocationPermission() {
        return ConnectUtil.isHasLocationPermission(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBleScanWay() {
        return getScanType() != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDiscoveryStatus(final boolean z10, final boolean z11) {
        int scanType = getScanType();
        ScanState scanState = this.mScanState;
        ScanState scanState2 = z11 ? ScanState.STATE_SCANNING : ScanState.STATE_IDLE;
        JL_Log.m61886d(this.TAG, "notifyDiscoveryStatus", ConnectUtil.formatString("isBle = %s, isStart = %s, scanType = %d, prevState = %s, state = %s.", Boolean.valueOf(z10), Boolean.valueOf(z11), Integer.valueOf(scanType), scanState, scanState2));
        setScanState(scanState2);
        int iOrdinal = scanState2.ordinal();
        if (iOrdinal == 0) {
            this.mStartTime = 0L;
            setScanParam(getBluetoothOption().getBleScanParam());
            this.mHandler.removeMessages(4096);
            if (scanType != 0) {
                unregisterReceiver();
            } else {
                this.isBleScanning = false;
            }
        } else if (iOrdinal == 1) {
            this.mStartTime = ConnectUtil.getCurrentTime();
            this.mDiscoveredDevices.clear();
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.jieli.bluetooth_connect.impl.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f64217a.mBtDiscoveryCbManager.onDiscoveryStatusChange(z10, z11);
            }
        }, 50L);
        if (scanState == ScanState.STATE_WAITING_SCAN && scanState2 == ScanState.STATE_IDLE) {
            startScan(this.mScanParam);
        }
    }

    private void registerBtReceiver() {
        if (this.mBluetoothReceiver == null) {
            this.mBluetoothReceiver = new BluetoothReceiver();
            getContext().registerReceiver(this.mBluetoothReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        }
    }

    private void registerReceiver() {
        if (this.mBluetoothDiscoveryReceiver == null) {
            this.mBluetoothDiscoveryReceiver = new BluetoothDiscoveryReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            getContext().registerReceiver(this.mBluetoothDiscoveryReceiver, intentFilter);
        }
    }

    private void setScanParam(ScanParam scanParam) {
        this.mScanParam = scanParam;
    }

    private void setScanState(ScanState scanState) {
        this.mScanState = scanState;
    }

    private boolean startScanBleDevice(BleScanParam bleScanParam) {
        if (checkScanInvalidEnv("startScanBleDevice")) {
            return false;
        }
        if (isBleScanning()) {
            JL_Log.m61894w(this.TAG, "startScanBleDevice", "Repeated calls to the interface.");
            this.mBtDiscoveryCbManager.onDiscoveryError(ErrorInfo.buildError(7, 1, "Repeated calls to the interface."));
            return false;
        }
        setScanParam(bleScanParam);
        if (isDeviceScanning()) {
            setScanState(ScanState.STATE_WAITING_SCAN);
            stopDeviceScan(true);
            return true;
        }
        notifyDiscoveryStatus(true, true);
        boolean zTryToScanBle = tryToScanBle(bleScanParam);
        if (zTryToScanBle) {
            executeTimeoutTask(bleScanParam.getScanTimeout());
            return zTryToScanBle;
        }
        notifyDiscoveryStatus(true, false);
        return zTryToScanBle;
    }

    private boolean startScanBtDevice(AllScanParam allScanParam) {
        if (checkScanInvalidEnv("startScanBtDevice")) {
            return false;
        }
        if (isScanning()) {
            JL_Log.m61894w(this.TAG, "startScanBtDevice", "Repeated calls to the interface.");
            this.mBtDiscoveryCbManager.onDiscoveryError(ErrorInfo.buildError(7, 1, "Repeated calls to the interface."));
            return false;
        }
        setScanParam(allScanParam);
        notifyDiscoveryStatus(true, true);
        boolean zTryToScanBle = tryToScanBle(allScanParam);
        boolean zTryToScanClassic = tryToScanClassic();
        JL_Log.m61886d(this.TAG, "startScanBtDevice", "tryToScanBle : " + zTryToScanBle + ", tryToScanClassic : " + zTryToScanClassic);
        boolean z10 = zTryToScanBle || zTryToScanClassic;
        if (z10) {
            executeTimeoutTask(allScanParam.getScanTimeout());
            return z10;
        }
        notifyDiscoveryStatus(true, false);
        return z10;
    }

    private boolean startScanClassicDevice(SppScanParam sppScanParam) {
        if (checkScanInvalidEnv("startScanClassicDevice")) {
            return false;
        }
        if (isDeviceScanning()) {
            JL_Log.m61894w(this.TAG, "startScanClassicDevice", "Repeated calls to the interface.");
            this.mBtDiscoveryCbManager.onDiscoveryError(ErrorInfo.buildError(7, 1, "Repeated calls to the interface."));
            return false;
        }
        setScanParam(sppScanParam);
        if (isBleScanning()) {
            setScanState(ScanState.STATE_WAITING_SCAN);
            stopBleScan(true);
            return true;
        }
        notifyDiscoveryStatus(false, true);
        boolean zTryToScanClassic = tryToScanClassic();
        if (zTryToScanClassic) {
            executeTimeoutTask(sppScanParam.getScanTimeout());
            return zTryToScanClassic;
        }
        notifyDiscoveryStatus(false, false);
        return zTryToScanClassic;
    }

    @SuppressLint({"MissingPermission"})
    private boolean stopBleScan(boolean z10) {
        if (checkScanInvalidEnv("stopBleScan", true)) {
            return false;
        }
        if (!isBleScanning()) {
            JL_Log.m61886d(this.TAG, "stopBleScan", "Not in search device state");
            notifyDiscoveryStatus(true, false);
            return true;
        }
        long currentTime = ConnectUtil.getCurrentTime() - this.mStartTime;
        long j10 = ((long) ScanParam.SCAN_MIN_TIMEOUT) - currentTime;
        if (!z10 && j10 > 0) {
            JL_Log.m61886d(this.TAG, "stopBleScan", "The search time is too short to close immediately. usedTime = " + currentTime + ", leftTime = " + j10);
            executeTimeoutTask(j10);
            return true;
        }
        BluetoothLeScanner bluetoothLeScanner = getBluetoothLeScanner();
        try {
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.mScanCallback);
                JL_Log.m61886d(this.TAG, "stopBLEScan", "stopScan success.");
            } else {
                this.mBluetoothAdapter.stopLeScan(this.leScanCallback);
                JL_Log.m61886d(this.TAG, "stopBLEScan", "stopLeScan success.");
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        notifyDiscoveryStatus(true, false);
        return true;
    }

    @SuppressLint({"MissingPermission"})
    private boolean stopDeviceScan(boolean z10) {
        boolean zCancelDiscovery;
        if (checkScanInvalidEnv("stopDeviceScan", true)) {
            return false;
        }
        if (!isDeviceScanning()) {
            JL_Log.m61886d(this.TAG, "stopDeviceScan", "Not in search device state");
            notifyDiscoveryStatus(false, false);
            return true;
        }
        long currentTime = ConnectUtil.getCurrentTime() - this.mStartTime;
        long j10 = ((long) ScanParam.SCAN_MIN_TIMEOUT) - currentTime;
        if (!z10 && j10 > 0) {
            JL_Log.m61886d(this.TAG, "stopDeviceScan", "The search time is too short to close immediately. usedTime = " + currentTime + ", leftTime = " + j10);
            executeTimeoutTask(j10);
            return true;
        }
        try {
            zCancelDiscovery = this.mBluetoothAdapter.cancelDiscovery();
        } catch (Exception e10) {
            e10.printStackTrace();
            zCancelDiscovery = false;
        }
        JL_Log.m61886d(this.TAG, "stopDeviceScan", "cancelDiscovery : " + zCancelDiscovery);
        if (zCancelDiscovery) {
            notifyDiscoveryStatus(false, false);
        }
        return zCancelDiscovery;
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToScanBle(BleScanParam bleScanParam) {
        boolean zStartLeScan = true;
        if (isBleScanning()) {
            return true;
        }
        StringBuilder sb2 = null;
        try {
            try {
                if (getBluetoothLeScanner() != null) {
                    ScanSettings.Builder numOfMatches = new ScanSettings.Builder().setScanMode(bleScanParam.getBleScanMode()).setMatchMode(1).setNumOfMatches(3);
                    numOfMatches.setPhy(255);
                    this.mBluetoothLeScanner.startScan(new ArrayList(), numOfMatches.build(), this.mScanCallback);
                    JL_Log.m61886d(this.TAG, "tryToScanBle", "startScan success.");
                } else {
                    zStartLeScan = this.mBluetoothAdapter.startLeScan(this.leScanCallback);
                    String str = this.TAG;
                    sb2 = new StringBuilder("startLeScan : ");
                    sb2.append(zStartLeScan);
                    JL_Log.m61886d(str, "tryToScanBle", sb2.toString());
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                JL_Log.m61894w(this.TAG, "tryToScanBle", "exception occurred. " + e);
            }
        } catch (Exception e11) {
            e = e11;
            zStartLeScan = sb2;
        }
        this.isBleScanning = zStartLeScan;
        return zStartLeScan;
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToScanClassic() {
        if (this.mBluetoothAdapter == null) {
            return false;
        }
        registerReceiver();
        boolean zStartDiscovery = this.mBluetoothAdapter.startDiscovery();
        JL_Log.m61886d(this.TAG, "tryToScanClassic", String.valueOf(zStartDiscovery));
        if (!zStartDiscovery) {
            unregisterReceiver();
        }
        return zStartDiscovery;
    }

    private void unregisterBtReceiver() {
        if (this.mBluetoothReceiver != null) {
            getContext().unregisterReceiver(this.mBluetoothReceiver);
            this.mBluetoothReceiver = null;
        }
    }

    private void unregisterReceiver() {
        if (this.mBluetoothDiscoveryReceiver != null) {
            getContext().unregisterReceiver(this.mBluetoothDiscoveryReceiver);
            this.mBluetoothDiscoveryReceiver = null;
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public void addOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.mBtDiscoveryCbManager.addListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.m61890i(this.TAG, "destroy", "");
        this.mDiscoveredDevices.clear();
        this.mBtDiscoveryCbManager.destroy();
        stopBleScan(true);
        stopDeviceScan(true);
        unregisterReceiver();
        unregisterBtReceiver();
        this.mHandler.removeCallbacksAndMessages(null);
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        ArrayList<BluetoothDevice> arrayList = new ArrayList<>();
        Iterator<BleScanMessage> it = this.mDiscoveredDevices.iterator();
        while (it.hasNext()) {
            arrayList.add(getRemoteDevice(it.next().getDeviceAddress()));
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public ArrayList<BleScanMessage> getDiscoveredDevices() {
        return new ArrayList<>(this.mDiscoveredDevices);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.DISCOVERY_FUNCTION;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public int getScanType() {
        return this.mScanParam.getScanType();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean isBleScanning() {
        return this.isBleScanning;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public boolean isDeviceScanning() {
        BluetoothAdapter bluetoothAdapter;
        return (checkScanInvalidEnv("isDeviceScanning") || (bluetoothAdapter = this.mBluetoothAdapter) == null || !bluetoothAdapter.isDiscovering()) ? false : true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public boolean isScanning() {
        return isBleScanning() || isDeviceScanning();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public void removeOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.mBtDiscoveryCbManager.removeListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public boolean startBLEScan(long j10) {
        return startDeviceScan(0, j10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startDeviceScan(int i10, long j10) {
        ScanParam bleScanParam;
        if (i10 == 0) {
            bleScanParam = getBluetoothOption().getBleScanParam();
        } else if (i10 == 1) {
            bleScanParam = getBluetoothOption().getSppScanParam();
        } else {
            if (i10 != 2) {
                JL_Log.m61890i(this.TAG, "startDeviceScan", "Unknown scan type : " + i10);
                return false;
            }
            bleScanParam = AllScanParam.createByBleScanParam(getBluetoothOption().getBleScanParam());
        }
        bleScanParam.setScanTimeout(j10);
        return startScan(bleScanParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startScan(ScanParam scanParam) {
        if (checkScanInvalidEnv("startScan")) {
            return false;
        }
        JL_Log.m61886d(this.TAG, "startScan", scanParam.toString());
        int scanType = scanParam.getScanType();
        if (scanType == 0) {
            return startScanBleDevice((BleScanParam) scanParam);
        }
        if (scanType == 1) {
            return startScanClassicDevice((SppScanParam) scanParam);
        }
        if (scanType != 2) {
            return false;
        }
        return startScanBtDevice((AllScanParam) scanParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean stopBLEScan() {
        return stopBleScan(false);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean stopScan() {
        if (!isScanning()) {
            notifyDiscoveryStatus(true, false);
            return true;
        }
        if (isBleScanning() && !stopBLEScan()) {
            return false;
        }
        if (isDeviceScanning()) {
            return stopDeviceScan();
        }
        return true;
    }

    private boolean checkScanInvalidEnv(String str) {
        return checkScanInvalidEnv(str, false);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startDeviceScan(long j10) {
        return startDeviceScan(1, j10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean stopDeviceScan() {
        return stopDeviceScan(false);
    }
}

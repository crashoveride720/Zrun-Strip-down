package com.jieli.jl_bt_ota.impl.p255bt;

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
import android.os.Message;
import android.os.SystemClock;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class BluetoothDiscovery extends BluetoothBase {

    /* JADX INFO: renamed from: m */
    private static final int f64548m = 4660;

    /* JADX INFO: renamed from: n */
    private static final int f64549n = 4661;

    /* JADX INFO: renamed from: c */
    private final List<BluetoothDevice> f64550c;

    /* JADX INFO: renamed from: d */
    private final List<BluetoothDevice> f64551d;

    /* JADX INFO: renamed from: e */
    private BluetoothDiscoveryReceiver f64552e;

    /* JADX INFO: renamed from: f */
    private BluetoothLeScanner f64553f;

    /* JADX INFO: renamed from: g */
    private volatile int f64554g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f64555h;

    /* JADX INFO: renamed from: i */
    private volatile boolean f64556i;

    /* JADX INFO: renamed from: j */
    private final OnBtAssistantCallback f64557j;

    /* JADX INFO: renamed from: k */
    private final BluetoothAdapter.LeScanCallback f64558k;

    /* JADX INFO: renamed from: l */
    private final ScanCallback f64559l;

    public class BluetoothDiscoveryReceiver extends BroadcastReceiver {
        private BluetoothDiscoveryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    JL_Log.m62334d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_FINISHED", "---->");
                    BluetoothDiscovery.this.m62103a(false);
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    JL_Log.m62334d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_STARTED", "---->");
                    if (!BluetoothDiscovery.this.isDeviceScanning()) {
                        BluetoothDiscovery.this.m62103a(true);
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice != null && !BluetoothDiscovery.this.m62107a("ACTION_FOUND", true)) {
                        boolean z10 = (BluetoothDiscovery.this.f64554g == 1 && bluetoothDevice.getType() != 2) || (BluetoothDiscovery.this.f64554g == 0 && bluetoothDevice.getType() != 1) || BluetoothDiscovery.this.f64554g == 2;
                        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
                        if (z10 && !BluetoothDiscovery.this.f64551d.contains(bluetoothDevice)) {
                            JL_Log.m62334d(BluetoothDiscovery.this.TAG, "ACTION_FOUND", "device : " + BluetoothDiscovery.this.printBtDeviceInfo(bluetoothDevice) + ", RSSI : " + ((int) shortExtra));
                            BluetoothDiscovery.this.f64551d.add(bluetoothDevice);
                            BluetoothDiscovery.this.mCallbackManager.onDiscovery(bluetoothDevice, new BleScanMessage().setRssi(shortExtra).setEnableConnect(true));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public BluetoothDiscovery(Context context) {
        super(context);
        this.f64550c = new ArrayList();
        this.f64551d = new ArrayList();
        this.f64555h = false;
        this.f64556i = false;
        OnBtAssistantCallback onBtAssistantCallback = new OnBtAssistantCallback() { // from class: com.jieli.jl_bt_ota.impl.bt.BluetoothDiscovery.1
            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (z10) {
                    return;
                }
                if (BluetoothDiscovery.this.isScanning()) {
                    BluetoothDiscovery.this.m62103a(false);
                }
                BluetoothDiscovery.this.m62112c();
            }
        };
        this.f64557j = onBtAssistantCallback;
        this.f64558k = new BluetoothAdapter.LeScanCallback() { // from class: com.jieli.jl_bt_ota.impl.bt.e
            @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
            public final void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
                this.f64572a.m62098a(bluetoothDevice, i10, bArr);
            }
        };
        this.f64559l = new ScanCallback() { // from class: com.jieli.jl_bt_ota.impl.bt.BluetoothDiscovery.2
            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> list) {
                super.onBatchScanResults(list);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i10) {
                super.onScanFailed(i10);
                JL_Log.m62342w(BluetoothDiscovery.this.TAG, "onScanFailed", "Failed to scan ble. errorCode = " + i10);
                BluetoothDiscovery bluetoothDiscovery = BluetoothDiscovery.this;
                if (i10 != 1) {
                    bluetoothDiscovery.m62103a(false);
                } else {
                    JL_Log.m62338i(bluetoothDiscovery.TAG, "onScanFailed", "Repeatedly turn on Bluetooth scanning.");
                }
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i10, ScanResult scanResult) {
                super.onScanResult(i10, scanResult);
                if (scanResult == null || scanResult.getScanRecord() == null) {
                    return;
                }
                BluetoothDiscovery.this.m62099a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), scanResult.isConnectable());
            }
        };
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null) {
            this.f64553f = bluetoothAdapter.getBluetoothLeScanner();
        }
        addOnBtAssistantCallback(onBtAssistantCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62103a(boolean z10) {
        boolean z11 = this.f64554g == 0;
        JL_Log.m62338i(this.TAG, "notifyDiscoveryStatus", "scanType : " + this.f64554g + ", bStart : " + z10);
        if (z10) {
            if (z11) {
                this.f64555h = true;
                this.f64550c.clear();
            } else {
                this.f64556i = true;
                this.f64551d.clear();
            }
        } else if (z11) {
            this.f64555h = false;
            removeTimeoutTask(f64549n);
        } else {
            this.f64556i = false;
            removeTimeoutTask(f64548m);
            m62109b();
        }
        this.mCallbackManager.onDiscoveryStatus(z11, z10);
        if (z10) {
            m62110b(z11);
        } else {
            m62097a(0);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m62110b(boolean z10) {
        List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.mContext);
        if (systemConnectedBtDeviceList == null || systemConnectedBtDeviceList.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
            if (z10 && m62104a(bluetoothDevice)) {
                if (!this.f64550c.contains(bluetoothDevice)) {
                    this.f64550c.add(bluetoothDevice);
                    this.mCallbackManager.onDiscovery(bluetoothDevice, new BleScanMessage());
                }
            } else if (!z10 && !m62104a(bluetoothDevice) && !this.f64551d.contains(bluetoothDevice)) {
                this.f64551d.add(bluetoothDevice);
                this.mCallbackManager.onDiscovery(bluetoothDevice, new BleScanMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m62112c() {
        m62097a(0);
        this.f64555h = false;
        this.f64556i = false;
        this.f64550c.clear();
        this.f64551d.clear();
    }

    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.f64554g == 0 ? new ArrayList<>(this.f64550c) : new ArrayList<>(this.f64551d);
    }

    public int getScanType() {
        return this.f64554g;
    }

    @Override // com.jieli.jl_bt_ota.impl.p255bt.BluetoothBase
    public boolean handleMessageEvent(Message message) {
        int i10 = message.what;
        if (i10 == f64548m) {
            JL_Log.m62338i(this.TAG, "MSG_STOP_EDR", "stopDeviceScan");
            stopDeviceScan();
        } else if (i10 == f64549n) {
            JL_Log.m62338i(this.TAG, "MSG_STOP_BLE", "stopBLEScan");
            stopBLEScan();
        }
        return super.handleMessageEvent(message);
    }

    public boolean isBleScanning() {
        return this.f64555h;
    }

    public boolean isDeviceScanning() {
        return this.f64556i;
    }

    public boolean isScanning() {
        return this.f64556i || this.f64555h;
    }

    @Override // com.jieli.jl_bt_ota.impl.p255bt.BluetoothBase
    public void release() {
        removeOnBtAssistantCallback(this.f64557j);
        m62109b();
        stopDeviceScan();
        stopBLEScan();
        m62112c();
        super.release();
    }

    @SuppressLint({"MissingPermission"})
    public int startBLEScan(long j10) {
        if (m62106a("startBLEScan")) {
            return 4113;
        }
        if (isDeviceScanning()) {
            JL_Log.m62334d(this.TAG, "startBLEScan", "stopDeviceScan");
            if (stopDeviceScan() == 0) {
                int i10 = 0;
                do {
                    SystemClock.sleep(50L);
                    i10 += 50;
                    if (i10 > 1000) {
                        break;
                    }
                } while (this.mBluetoothAdapter.isDiscovering());
            }
        }
        m62097a(0);
        if (j10 <= 0) {
            j10 = 8000;
        }
        if (isBleScanning()) {
            JL_Log.m62338i(this.TAG, "startBLEScan", "scanning ble ..... timeout = " + j10);
            BluetoothLeScanner bluetoothLeScanner = this.f64553f;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.flushPendingScanResults(this.f64559l);
            }
            executeTimeoutTask(f64549n, null, j10);
            m62103a(true);
            return 0;
        }
        if (this.f64553f != null) {
            this.f64553f.startScan(new ArrayList(), new ScanSettings.Builder().setScanMode(getBluetoothOption().getBleScanMode()).setMatchMode(1).setNumOfMatches(3).build(), this.f64559l);
            JL_Log.m62334d(this.TAG, "startBLEScan", "startScan : true");
        } else {
            boolean zStartLeScan = this.mBluetoothAdapter.startLeScan(this.f64558k);
            JL_Log.m62334d(this.TAG, "startBLEScan", "startLeScan : " + zStartLeScan);
            if (!zStartLeScan) {
                return 8194;
            }
        }
        JL_Log.m62338i(this.TAG, "startBLEScan", "Ready to scan, timeout : " + j10);
        executeTimeoutTask(f64549n, null, j10);
        m62103a(true);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int startDeviceScan(long j10, int i10) {
        if (i10 == 0) {
            return startBLEScan(j10);
        }
        if (m62106a("startDeviceScan")) {
            return 4113;
        }
        if (isBleScanning()) {
            stopBLEScan();
            JL_Log.m62338i(this.TAG, "startDeviceScan", "stopBLEScan.");
            SystemClock.sleep(100L);
        }
        m62097a(i10);
        long j11 = j10 <= 0 ? 8000L : j10;
        if (isDeviceScanning()) {
            JL_Log.m62334d(this.TAG, "startDeviceScan", "scanning br/edr ..... timeout = " + j10);
            executeTimeoutTask(f64548m, null, j11);
            m62103a(true);
            return 0;
        }
        m62096a();
        boolean zStartDiscovery = this.mBluetoothAdapter.startDiscovery();
        JL_Log.m62334d(this.TAG, "startDeviceScan", "startDiscovery : " + zStartDiscovery);
        if (!zStartDiscovery) {
            m62109b();
            return 8194;
        }
        executeTimeoutTask(f64548m, null, j11);
        m62103a(true);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int stopBLEScan() {
        if (m62107a("stopBLEScan", true)) {
            return 4113;
        }
        if (!isBleScanning()) {
            this.mCallbackManager.onDiscoveryStatus(true, false);
            return 0;
        }
        try {
            BluetoothLeScanner bluetoothLeScanner = this.f64553f;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.f64559l);
                JL_Log.m62334d(this.TAG, "stopBLEScan", "stopScan");
            } else {
                this.mBluetoothAdapter.stopLeScan(this.f64558k);
                JL_Log.m62334d(this.TAG, "stopBLEScan", "stopLeScan");
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        removeTimeoutTask(f64549n);
        m62103a(false);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int stopDeviceScan() {
        if (m62107a("stopDeviceScan", true)) {
            return 4113;
        }
        if (!isDeviceScanning()) {
            this.mCallbackManager.onDiscoveryStatus(false, false);
            return 0;
        }
        boolean zCancelDiscovery = this.mBluetoothAdapter.cancelDiscovery();
        JL_Log.m62342w(this.TAG, "stopDeviceScan", "cancelDiscovery = " + zCancelDiscovery);
        if (!zCancelDiscovery) {
            return 8194;
        }
        removeTimeoutTask(f64548m);
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private void m62109b() {
        Context context;
        BluetoothDiscoveryReceiver bluetoothDiscoveryReceiver = this.f64552e;
        if (bluetoothDiscoveryReceiver == null || (context = this.mContext) == null) {
            return;
        }
        context.unregisterReceiver(bluetoothDiscoveryReceiver);
        this.f64552e = null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m62106a(String str) {
        return m62107a(str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m62107a(String str, boolean z10) {
        if (!CommonUtil.checkHasScanPermission(this.mContext)) {
            JL_Log.m62342w(this.TAG, str, "Missing bluetooth scan permissions.");
            return true;
        }
        if (!z10 && !CommonUtil.checkHasLocationPermission(this.mContext)) {
            JL_Log.m62342w(this.TAG, str, "Missing location permissions.");
            return true;
        }
        if (this.mBluetoothAdapter == null) {
            JL_Log.m62342w(this.TAG, str, "The device is not supported bluetooth.");
            return true;
        }
        if (BluetoothUtil.isBluetoothEnable()) {
            return false;
        }
        JL_Log.m62342w(this.TAG, str, "Bluetooth is off.");
        return true;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private boolean m62104a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(this.mContext)) {
            return false;
        }
        return bluetoothDevice.getType() == 2 || bluetoothDevice.getType() == 3;
    }

    /* JADX INFO: renamed from: a */
    private void m62097a(int i10) {
        this.f64554g = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public void m62099a(BluetoothDevice bluetoothDevice, int i10, byte[] bArr, boolean z10) {
        if (bluetoothDevice == null || m62107a("filterDevice", true) || this.f64550c.contains(bluetoothDevice)) {
            return;
        }
        this.f64550c.add(bluetoothDevice);
        this.mCallbackManager.onDiscovery(bluetoothDevice, new BleScanMessage().setRawData(bArr).setRssi(i10).setEnableConnect(z10));
    }

    /* JADX INFO: renamed from: a */
    private void m62096a() {
        if (this.f64552e != null || this.mContext == null) {
            return;
        }
        this.f64552e = new BluetoothDiscoveryReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        this.mContext.registerReceiver(this.f64552e, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62098a(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        m62099a(bluetoothDevice, i10, bArr, true);
    }
}

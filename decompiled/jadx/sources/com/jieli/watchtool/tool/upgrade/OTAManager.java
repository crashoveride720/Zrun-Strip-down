package com.jieli.watchtool.tool.upgrade;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.impl.RcspAuth;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.watchtool.JLBluetoothHelper;
import com.jieli.watchtool.tool.bluetooth.BluetoothEventListener;
import com.jieli.watchtool.tool.bluetooth.BluetoothHelper;
import com.jieli.watchtool.util.AppUtil;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class OTAManager extends BluetoothOTAManager {
    public static final String OTA_FILE_NAME = "update.ufw";
    public static final String OTA_FILE_SUFFIX = ".ufw";
    public static final String OTA_ZIP_SUFFIX = ".zip";
    private final ScanCallback bleScanCb;
    private BluetoothLeScanner bleScanner;
    private boolean isBleScanning;
    private final BluetoothEventListener mBluetoothEventListener;
    private final BluetoothHelper mBluetoothHelper;
    private String mNeedReconnectAddress;
    private String reconnectMac;

    public final class CustomUpgradeCallback implements IUpgradeCallback {
        private final IUpgradeCallback mIUpgradeCallback;

        public CustomUpgradeCallback(IUpgradeCallback iUpgradeCallback) {
            this.mIUpgradeCallback = iUpgradeCallback;
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onCancelOTA() {
            IUpgradeCallback iUpgradeCallback = this.mIUpgradeCallback;
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onCancelOTA();
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onError(BaseError baseError) {
            if (OTAManager.this.getBluetoothOption().isUseReconnect()) {
                OTAManager.this.stopBleScan();
            }
            IUpgradeCallback iUpgradeCallback = this.mIUpgradeCallback;
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onError(baseError);
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onNeedReconnect(String str, boolean z10) {
            HistoryRecord historyRecord = OTAManager.this.mBluetoothHelper.getBluetoothOp().getHistoryRecord(str);
            if (historyRecord != null && historyRecord.getConnectType() != 0) {
                JL_Log.m62333d(((BluetoothOTAManager) OTAManager.this).TAG, "[onNeedReconnect] >> address = " + str + ", " + historyRecord);
                String mappedAddress = historyRecord.getMappedAddress();
                String address = historyRecord.getAddress();
                if (BluetoothAdapter.checkBluetoothAddress(mappedAddress)) {
                    historyRecord.setAddress(mappedAddress);
                }
                historyRecord.setConnectType(0);
                historyRecord.setMappedAddress(address);
                OTAManager.this.mBluetoothHelper.getBluetoothOp().getHistoryRecordHelper().updateHistoryRecord(historyRecord);
            }
            if (OTAManager.this.getBluetoothOption().isUseReconnect()) {
                OTAManager.this.reconnectDevice(str, z10);
            }
            IUpgradeCallback iUpgradeCallback = this.mIUpgradeCallback;
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onNeedReconnect(str, z10);
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onProgress(int i10, float f10) {
            if (i10 == 0 && f10 > 50.0f && OTAManager.this.mNeedReconnectAddress == null && OTAManager.this.isSingleOTA()) {
                OTAManager oTAManager = OTAManager.this;
                oTAManager.mNeedReconnectAddress = oTAManager.getConnectedDevice().getAddress();
            }
            IUpgradeCallback iUpgradeCallback = this.mIUpgradeCallback;
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onProgress(i10, f10);
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onStartOTA() {
            IUpgradeCallback iUpgradeCallback = this.mIUpgradeCallback;
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onStartOTA();
            }
        }

        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
        public void onStopOTA() {
            OTAManager.this.updateHistoryRecord(null);
            OTAManager.this.mNeedReconnectAddress = null;
            IUpgradeCallback iUpgradeCallback = this.mIUpgradeCallback;
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onStopOTA();
            }
        }
    }

    public OTAManager(Context context) {
        super(context);
        BluetoothHelper bluetoothHelper = BluetoothHelper.getInstance();
        this.mBluetoothHelper = bluetoothHelper;
        this.bleScanCb = new ScanCallback() { // from class: com.jieli.watchtool.tool.upgrade.OTAManager.1
            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> list) {
                super.onBatchScanResults(list);
            }

            @Override // android.bluetooth.le.ScanCallback
            @SuppressLint({"MissingPermission"})
            public void onScanFailed(int i10) {
                super.onScanFailed(i10);
                OTAManager.this.stopBleScan();
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i10, ScanResult scanResult) {
                super.onScanResult(i10, scanResult);
                BluetoothDevice device = scanResult.getDevice();
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (device == null || scanRecord == null) {
                    return;
                }
                if (TextUtils.equals(OTAManager.this.reconnectMac, device.getAddress())) {
                    OTAManager.this.stopBleScan();
                    OTAManager.this.connectBluetoothDevice(device);
                    return;
                }
                BleScanMessage oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(scanRecord.getBytes(), JL_Constant.OTA_IDENTIFY);
                if (oTAFlagFilterWithBroad != null && oTAFlagFilterWithBroad.isOTA() && TextUtils.equals(OTAManager.this.reconnectMac, oTAFlagFilterWithBroad.getOldBleAddress())) {
                    OTAManager.this.stopBleScan();
                    OTAManager.this.connectBluetoothDevice(device);
                }
            }
        };
        BluetoothEventListener bluetoothEventListener = new BluetoothEventListener() { // from class: com.jieli.watchtool.tool.upgrade.OTAManager.2
            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onBleMtuChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
                OTAManager.this.onMtuChanged(bluetoothGatt, i10, i11);
            }

            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
                OTAManager.this.onBtDeviceConnection(bluetoothDevice, AppUtil.convertOtaConnectStatus(i10));
            }

            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onReceiveData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                OTAManager.this.onReceiveDeviceData(bluetoothDevice, bArr);
            }
        };
        this.mBluetoothEventListener = bluetoothEventListener;
        bluetoothHelper.addBluetoothEventListener(bluetoothEventListener);
        configureOTA();
    }

    private void checkDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !this.mBluetoothHelper.getBluetoothOp().isConnectedBLEDevice(bluetoothDevice)) {
            return;
        }
        int bleMtu = this.mBluetoothHelper.getBluetoothOp().getBleMtu(bluetoothDevice);
        if (this.mBluetoothHelper.getBluetoothOp().getDeviceGatt(bluetoothDevice) != null) {
            onMtuChanged(this.mBluetoothHelper.getBluetoothOp().getDeviceGatt(bluetoothDevice), bleMtu + 3, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void configureOTA() {
        BluetoothOTAConfigure bluetoothOTAConfigureCreateDefault = BluetoothOTAConfigure.createDefault();
        int priority = this.mBluetoothHelper.getBluetoothOp().getBluetoothOption().getPriority();
        if (this.mBluetoothHelper.isConnectedDevice()) {
            priority = this.mBluetoothHelper.getBluetoothOp().isConnectedSppDevice(this.mBluetoothHelper.getConnectedBtDevice());
        }
        bluetoothOTAConfigureCreateDefault.setPriority(priority).setNeedChangeMtu(false).setMtu(20).setUseAuthDevice(false).setUseReconnect(false);
        String strCreateFilePath = AppUtil.createFilePath(JLBluetoothHelper.getInstance().getWatchApplication(), "upgrade");
        File file = new File(strCreateFilePath);
        boolean zExists = file.exists();
        if (!zExists) {
            zExists = file.mkdir();
        }
        if (zExists) {
            String strObtainUpdateFilePath = AppUtil.obtainUpdateFilePath(strCreateFilePath, ".ufw");
            if (strObtainUpdateFilePath == null) {
                strObtainUpdateFilePath = strCreateFilePath + "/update.ufw";
            }
            bluetoothOTAConfigureCreateDefault.setFirmwareFilePath(strObtainUpdateFilePath);
        }
        configure(bluetoothOTAConfigureCreateDefault);
        RcspAuth.setAuthTimeout(5000L);
        if (this.mBluetoothHelper.isConnectedDevice()) {
            onBtDeviceConnection(getConnectedDevice(), 1);
            checkDevice(getConnectedDevice());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSingleOTA() {
        TargetInfoResponse deviceInfo = getDeviceInfo();
        return (deviceInfo == null || deviceInfo.isSupportDoubleBackup()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void reconnectDevice(String str, boolean z10) {
        if (ConnectUtil.isHasScanPermission(this.context) && ConnectUtil.isHasConnectPermission(this.context)) {
            BluetoothLeScanner bluetoothLeScanner = BluetoothAdapter.getDefaultAdapter().getBluetoothLeScanner();
            this.bleScanner = bluetoothLeScanner;
            if (bluetoothLeScanner == null) {
                return;
            }
            try {
                this.reconnectMac = str;
                bluetoothLeScanner.startScan(this.bleScanCb);
                this.isBleScanning = true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void stopBleScan() {
        if (ConnectUtil.isHasScanPermission(this.context) && ConnectUtil.isHasConnectPermission(this.context)) {
            BluetoothLeScanner bluetoothLeScanner = this.bleScanner;
            if (bluetoothLeScanner != null && this.isBleScanning) {
                this.isBleScanning = false;
                bluetoothLeScanner.stopScan(this.bleScanCb);
            }
            this.reconnectMac = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHistoryRecord(String str) {
        HistoryRecord historyRecord = this.mBluetoothHelper.getBluetoothOp().getHistoryRecord(this.mNeedReconnectAddress);
        if (historyRecord != null) {
            if (historyRecord.getUpdateAddress() == null || !historyRecord.getUpdateAddress().equals(str)) {
                historyRecord.setUpdateAddress(str);
                this.mBluetoothHelper.getBluetoothOp().getHistoryRecordHelper().updateHistoryRecord(historyRecord);
            }
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void connectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        updateHistoryRecord(bluetoothDevice.getAddress());
        this.mBluetoothHelper.connectDeviceWithoutRecord(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void disconnectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        this.mBluetoothHelper.disconnectDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public BluetoothGatt getConnectedBluetoothGatt() {
        return this.mBluetoothHelper.getConnectedBluetoothGatt(getConnectedDevice());
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public BluetoothDevice getConnectedDevice() {
        return this.mBluetoothHelper.getConnectedBtDevice();
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothOTAManager, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        super.release();
        this.mBluetoothHelper.removeBluetoothEventListener(this.mBluetoothEventListener);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        com.jieli.jl_rcsp.util.JL_Log.m62983d("OTAManager write data to device", CHexConver.byte2HexStr(bArr));
        return this.mBluetoothHelper.sendDataToDevice(bluetoothDevice, bArr);
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothOTAManager, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void startOTA(IUpgradeCallback iUpgradeCallback) {
        checkDevice(getConnectedDevice());
        super.startOTA(new CustomUpgradeCallback(iUpgradeCallback));
    }
}

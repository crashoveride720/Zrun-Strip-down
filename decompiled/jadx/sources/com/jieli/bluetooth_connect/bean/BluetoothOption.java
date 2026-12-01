package com.jieli.bluetooth_connect.bean;

import com.jieli.bluetooth_connect.bean.ble.BleCharacteristic;
import com.jieli.bluetooth_connect.bean.ble.BleConnectParam;
import com.jieli.bluetooth_connect.bean.scan.BleScanParam;
import com.jieli.bluetooth_connect.bean.scan.SppScanParam;
import com.jieli.bluetooth_connect.bean.spp.BrEdrConnectParam;
import com.jieli.bluetooth_connect.bean.spp.SppConnectParam;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.impl.scan.ClassicScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.FlagScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.HashScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.JLScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.MixScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.NoneScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.OtaScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.ScanStrategy;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothOption {

    @Deprecated
    private int priority = 0;

    @Deprecated
    private int timeoutMs = 2000;

    @Deprecated
    private boolean enterLowPowerMode = false;

    @Deprecated
    private boolean isUseDeviceAuth = true;
    private boolean isUseMultiDevice = false;
    private boolean isNotAssociatedEDR = false;
    private boolean isSupportCTKD = true;
    private boolean isUseHistory = true;
    private final BleScanParam bleScanParam = new BleScanParam();
    private final BleConnectParam bleConnectParam = new BleConnectParam();
    private final SppScanParam sppScanParam = new SppScanParam();
    private final SppConnectParam sppConnectParam = new SppConnectParam();
    private final BrEdrConnectParam brEdrConnectParam = new BrEdrConnectParam();

    public BluetoothOption() {
        setBleUUID(BluetoothConstant.UUID_SERVICE, BluetoothConstant.UUID_WRITE, BluetoothConstant.UUID_NOTIFICATION);
        setSppUUID(BluetoothConstant.UUID_SPP);
    }

    public static BluetoothOption createDefaultOption() {
        return new BluetoothOption().setReconnect(true).setMtu(20);
    }

    public BleConnectParam getBleConnectParam() {
        return this.bleConnectParam;
    }

    public UUID getBleNotificationUUID() {
        List<BleCharacteristic> bleCharacteristicList = this.bleConnectParam.getBleCharacteristicList(16);
        return bleCharacteristicList.isEmpty() ? BluetoothConstant.UUID_NOTIFICATION : bleCharacteristicList.get(0).getCharacteristicUUID();
    }

    public int getBleScanMode() {
        return this.bleScanParam.getBleScanMode();
    }

    public BleScanParam getBleScanParam() {
        return this.bleScanParam;
    }

    public int getBleScanStrategy() {
        return this.bleScanParam.getScanDeviceStrategy().getScanStrategy();
    }

    public UUID getBleServiceUUID() {
        List<BleCharacteristic> bleCharacteristicList = this.bleConnectParam.getBleCharacteristicList();
        return bleCharacteristicList.isEmpty() ? BluetoothConstant.UUID_SERVICE : bleCharacteristicList.get(0).getServiceUUID();
    }

    public UUID getBleWriteUUID() {
        List<BleCharacteristic> bleWriteCharacteristicList = this.bleConnectParam.getBleWriteCharacteristicList();
        return bleWriteCharacteristicList.isEmpty() ? BluetoothConstant.UUID_WRITE : bleWriteCharacteristicList.get(0).getCharacteristicUUID();
    }

    public BrEdrConnectParam getBrEdrConnectParam() {
        return this.brEdrConnectParam;
    }

    public int getMtu() {
        return this.bleConnectParam.getRequestMtu();
    }

    public String getOtaScanFilterData() {
        ScanStrategy scanDeviceStrategy = this.bleScanParam.getScanDeviceStrategy();
        if (scanDeviceStrategy instanceof OtaScanStrategy) {
            return ((OtaScanStrategy) scanDeviceStrategy).getOtaFlag();
        }
        return scanDeviceStrategy instanceof JLScanStrategy ? ((JLScanStrategy) scanDeviceStrategy).getParam().getOtaFlag() : "";
    }

    @Deprecated
    public int getPriority() {
        return this.priority;
    }

    public String getScanFilterData() {
        ScanStrategy scanDeviceStrategy = this.bleScanParam.getScanDeviceStrategy();
        if (scanDeviceStrategy instanceof FlagScanStrategy) {
            return ((FlagScanStrategy) scanDeviceStrategy).getFilterFlag();
        }
        return scanDeviceStrategy instanceof JLScanStrategy ? ((JLScanStrategy) scanDeviceStrategy).getParam().getFlag() : "";
    }

    public SppConnectParam getSppConnectParam() {
        return this.sppConnectParam;
    }

    public SppScanParam getSppScanParam() {
        return this.sppScanParam;
    }

    public UUID getSppUUID() {
        return this.sppConnectParam.getFirstUUID();
    }

    @Deprecated
    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    @Deprecated
    public boolean isAutoConnectBle() {
        return this.bleConnectParam.isAutoConnectBle();
    }

    @Deprecated
    public boolean isEnterLowPowerMode() {
        return this.enterLowPowerMode;
    }

    public boolean isNeedChangeBleMtu() {
        return this.bleConnectParam.isNeedChangeBleMtu();
    }

    public boolean isNotAssociatedEDR() {
        return this.isNotAssociatedEDR;
    }

    @Deprecated
    public boolean isOnlyConnect() {
        List<BleCharacteristic> bleCharacteristicList = this.bleConnectParam.getBleCharacteristicList(16);
        bleCharacteristicList.addAll(this.bleConnectParam.getBleCharacteristicList(32));
        return bleCharacteristicList.isEmpty();
    }

    public boolean isReconnect() {
        return this.bleConnectParam.isReconnect();
    }

    public boolean isSkipNoneNameDevice() {
        return this.bleScanParam.isSkipNoneNameDevice();
    }

    public boolean isSupportA2DP() {
        return this.brEdrConnectParam.isSupportA2DP();
    }

    public boolean isSupportCTKD() {
        return this.isSupportCTKD;
    }

    public boolean isUseBleBondWay() {
        return this.bleConnectParam.isUseBleBondWay();
    }

    @Deprecated
    public boolean isUseDeviceAuth() {
        return this.isUseDeviceAuth;
    }

    public boolean isUseHistory() {
        return this.isUseHistory;
    }

    public boolean isUseMultiDevice() {
        return this.isUseMultiDevice;
    }

    @Deprecated
    public BluetoothOption setAutoConnectBle(boolean z10) {
        this.bleConnectParam.setAutoConnectBle(z10);
        return this;
    }

    public BluetoothOption setBleScanMode(int i10) {
        this.bleScanParam.setBleScanMode(i10);
        return this;
    }

    public BluetoothOption setBleScanStrategy(int i10) {
        ScanStrategy jLScanStrategy;
        if (i10 == -1) {
            jLScanStrategy = new JLScanStrategy();
        } else if (i10 == 0) {
            jLScanStrategy = new NoneScanStrategy();
        } else if (i10 == 1) {
            jLScanStrategy = new FlagScanStrategy();
        } else if (i10 == 2) {
            jLScanStrategy = new HashScanStrategy();
        } else if (i10 != 4) {
            jLScanStrategy = i10 != 8 ? new MixScanStrategy(i10) : new ClassicScanStrategy();
        } else {
            jLScanStrategy = new OtaScanStrategy();
        }
        setBleScanStrategy(jLScanStrategy);
        return this;
    }

    public BluetoothOption setBleUUID(UUID uuid, UUID uuid2, UUID uuid3) {
        List<BleCharacteristic> bleCharacteristicList = this.bleConnectParam.getBleCharacteristicList();
        bleCharacteristicList.clear();
        if (uuid != null) {
            if (uuid2 != null) {
                bleCharacteristicList.add(new BleCharacteristic(uuid, uuid2, 4));
            }
            if (uuid3 != null) {
                bleCharacteristicList.add(new BleCharacteristic(uuid, uuid3, 16));
            }
        }
        return this;
    }

    @Deprecated
    public BluetoothOption setEnterLowPowerMode(boolean z10) {
        this.enterLowPowerMode = z10;
        return this;
    }

    public BluetoothOption setMtu(int i10) {
        this.bleConnectParam.setRequestMtu(BluetoothUtil.formatBleMtu(i10));
        return this;
    }

    public BluetoothOption setNeedChangeBleMtu(boolean z10) {
        this.bleConnectParam.setNeedChangeBleMtu(z10);
        return this;
    }

    public BluetoothOption setNotAssociatedEDR(boolean z10) {
        this.isNotAssociatedEDR = z10;
        return this;
    }

    @Deprecated
    public BluetoothOption setOnlyConnect(boolean z10) {
        if (z10) {
            this.bleConnectParam.getBleCharacteristicList().clear();
            return this;
        }
        setBleUUID(BluetoothConstant.UUID_SERVICE, BluetoothConstant.UUID_WRITE, BluetoothConstant.UUID_NOTIFICATION);
        return this;
    }

    public BluetoothOption setOtaScanFilterData(String str) {
        ScanStrategy scanDeviceStrategy = this.bleScanParam.getScanDeviceStrategy();
        if (scanDeviceStrategy instanceof OtaScanStrategy) {
            ((OtaScanStrategy) scanDeviceStrategy).setOtaFlag(str);
            return this;
        }
        if (scanDeviceStrategy instanceof JLScanStrategy) {
            ((JLScanStrategy) scanDeviceStrategy).getParam().setOtaFlag(str);
        }
        return this;
    }

    @Deprecated
    public BluetoothOption setPriority(int i10) {
        this.priority = i10;
        return this;
    }

    public BluetoothOption setReconnect(boolean z10) {
        this.bleConnectParam.setReconnect(z10);
        return this;
    }

    public BluetoothOption setScanFilterData(String str) {
        ScanStrategy scanDeviceStrategy = this.bleScanParam.getScanDeviceStrategy();
        if (scanDeviceStrategy instanceof FlagScanStrategy) {
            ((FlagScanStrategy) scanDeviceStrategy).setFilterFlag(str);
            return this;
        }
        if (scanDeviceStrategy instanceof JLScanStrategy) {
            ((JLScanStrategy) scanDeviceStrategy).getParam().setFlag(str);
        }
        return this;
    }

    public BluetoothOption setSkipNoneNameDevice(boolean z10) {
        this.bleScanParam.setSkipNoneNameDevice(z10);
        return this;
    }

    public BluetoothOption setSppUUID(UUID uuid) {
        this.sppConnectParam.setSppUUID(uuid);
        return this;
    }

    public BluetoothOption setSupportA2DP(boolean z10) {
        this.brEdrConnectParam.setSupportA2DP(z10);
        return this;
    }

    public BluetoothOption setSupportCTKD(boolean z10) {
        this.isSupportCTKD = z10;
        return this;
    }

    @Deprecated
    public BluetoothOption setTimeoutMs(int i10) {
        this.timeoutMs = i10;
        return this;
    }

    public BluetoothOption setUseBleBondWay(boolean z10) {
        this.bleConnectParam.setUseBleBondWay(z10);
        return this;
    }

    @Deprecated
    public BluetoothOption setUseDeviceAuth(boolean z10) {
        this.isUseDeviceAuth = z10;
        return this;
    }

    public BluetoothOption setUseHistory(boolean z10) {
        this.isUseHistory = z10;
        return this;
    }

    public BluetoothOption setUseMultiDevice(boolean z10) {
        this.isUseMultiDevice = z10;
        return this;
    }

    public String toString() {
        return "BluetoothOption{isUseMultiDevice=" + this.isUseMultiDevice + ", isNotAssociatedEDR=" + this.isNotAssociatedEDR + ", isSupportCTKD=" + this.isSupportCTKD + ", isUseHistory=" + this.isUseHistory + ",\n bleScanParam=" + this.bleScanParam + ",\n bleConnectParam=" + this.bleConnectParam + ",\n sppScanParam=" + this.sppScanParam + ",\n sppConnectParam=" + this.sppConnectParam + ",\n brEdrConnectParam=" + this.brEdrConnectParam + '}';
    }

    public BluetoothOption setBleScanStrategy(ScanStrategy scanStrategy) {
        this.bleScanParam.setScanDeviceStrategy(scanStrategy);
        return this;
    }
}

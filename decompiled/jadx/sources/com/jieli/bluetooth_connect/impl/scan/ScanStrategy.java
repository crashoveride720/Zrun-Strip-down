package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ScanStrategy {
    public static final int ERR_INSUFFICIENT_DATA = -1;
    public static final int ERR_UNKNOWN_VALUE = -2;
    public static final int ERR_WRONG_DATA = -3;
    private final int scanStrategy;
    protected final String tag = getClass().getSimpleName();

    public ScanStrategy(int i10) {
        this.scanStrategy = i10;
    }

    public byte[] findManufacturerSpecificData(byte[] bArr) {
        return BleScanMessage.findManufacturerSpecificData(bArr);
    }

    public int getScanStrategy() {
        return this.scanStrategy;
    }

    public abstract BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10);

    public static class Param {
        private String address;
        private String flag;
        private String namePrefix;
        private String otaFlag;

        public Param(String str, String str2, String str3, String str4) {
            this.flag = str;
            this.otaFlag = str2;
            this.namePrefix = str3;
            this.address = str4;
        }

        public String getAddress() {
            return this.address;
        }

        public String getFlag() {
            return this.flag;
        }

        public String getNamePrefix() {
            return this.namePrefix;
        }

        public String getOtaFlag() {
            return this.otaFlag;
        }

        public Param setAddress(String str) {
            this.address = str;
            return this;
        }

        public Param setFlag(String str) {
            this.flag = str;
            return this;
        }

        public Param setNamePrefix(String str) {
            this.namePrefix = str;
            return this;
        }

        public Param setOtaFlag(String str) {
            this.otaFlag = str;
            return this;
        }

        public String toString() {
            return "Param{flag='" + this.flag + "', otaFlag='" + this.otaFlag + "', namePrefix='" + this.namePrefix + "', address='" + this.address + "'}";
        }

        public Param(String str, String str2) {
            this(str, str2, "JL_", "");
        }

        public Param() {
            this(BluetoothConstant.FILTER_FLAG, BluetoothConstant.OTA_FILTER_FLAG);
        }
    }
}

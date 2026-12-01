package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.LtvData;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FlagScanStrategy extends ScanStrategy {
    private static final int SCAN_TYPE_FLAG_CONTENT = 0;

    @Deprecated
    private static final int SCAN_TYPE_FLAG_EDR_MESSAGE = 4;

    @Deprecated
    private static final int SCAN_TYPE_FLAG_PAIRED = 1;

    @Deprecated
    private static final int SCAN_TYPE_FLAG_PHONE_VIRTUAL_ADDRESS = 2;

    @Deprecated
    private static final int SCAN_TYPE_FLAG_PID = 3;
    private String filterFlag;

    public FlagScanStrategy(String str) {
        super(1);
        setFilterFlag(str);
    }

    public String getFilterFlag() {
        return this.filterFlag;
    }

    @Override // com.jieli.bluetooth_connect.impl.scan.ScanStrategy
    public BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10) {
        if (TextUtils.isEmpty(this.filterFlag) || bluetoothDevice == null) {
            return null;
        }
        byte[] bArrFindManufacturerSpecificData = findManufacturerSpecificData(bArr);
        if (bArrFindManufacturerSpecificData.length < 2) {
            return null;
        }
        int iBytesToInt = CHexConverter.bytesToInt(bArrFindManufacturerSpecificData, 0, 2);
        int length = bArrFindManufacturerSpecificData.length - 2;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrFindManufacturerSpecificData, 2, bArr2, 0, length);
        if (length < 2) {
            return null;
        }
        List<LtvData> ltvDataList = LtvData.parseLtvDataList(bArr2);
        BleScanMessage vid = new BleScanMessage(bluetoothDevice.getAddress(), bArr).setRssi(i10).setEnableConnect(z10).setVid(iBytesToInt);
        for (LtvData ltvData : ltvDataList) {
            int type = ltvData.getType();
            byte[] data = ltvData.getData();
            if (type == 0) {
                try {
                    vid.setFlagContent(new String(data));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else if (type != 3) {
                if (type == 4 && data.length >= 6) {
                    byte[] bArr3 = new byte[6];
                    System.arraycopy(data, 0, bArr3, 0, 6);
                    vid.setEdrAddr(BluetoothUtil.hexDataCovetToAddress(bArr3));
                    if (data.length >= 7) {
                        vid.setEdrStatus(CHexConverter.byteToInt(data[6]));
                        if (data.length >= 8) {
                            byte b10 = data[7];
                            int i11 = (b10 >> 7) & 1;
                            int i12 = b10 & 127;
                            vid.setLeftCharging(i11 == 1);
                            vid.setLeftDeviceQuantity(i12);
                        }
                    }
                }
            } else if (data.length >= 3) {
                vid.setPid(CHexConverter.bytesToInt(data, 0, 2));
                vid.setShowDialog(CHexConverter.byteToInt(data[2]) == 1);
            }
        }
        if (this.filterFlag.equals(vid.getFlagContent())) {
            return vid;
        }
        return null;
    }

    public FlagScanStrategy setFilterFlag(String str) {
        this.filterFlag = str;
        return this;
    }

    public FlagScanStrategy() {
        this(BluetoothConstant.FILTER_FLAG);
    }
}

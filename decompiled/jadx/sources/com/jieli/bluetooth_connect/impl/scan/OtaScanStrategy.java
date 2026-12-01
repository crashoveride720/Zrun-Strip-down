package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class OtaScanStrategy extends ScanStrategy {
    private static final int VERSION_0 = 0;
    private static final int VERSION_1 = 1;
    private String otaFlag;

    public OtaScanStrategy(String str) {
        super(4);
        setOtaFlag(str);
    }

    private byte[] reverseBuf(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = bArr[(bArr.length - i10) - 1];
        }
        return bArr2;
    }

    public String getOtaFlag() {
        return this.otaFlag;
    }

    @Override // com.jieli.bluetooth_connect.impl.scan.ScanStrategy
    public BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10) {
        if (bluetoothDevice == null) {
            return null;
        }
        if (TextUtils.isEmpty(this.otaFlag)) {
            return new NoneScanStrategy().parseData(bluetoothDevice, bArr, i10, z10);
        }
        byte[] bArrFindManufacturerSpecificData = findManufacturerSpecificData(bArr);
        if (bArrFindManufacturerSpecificData.length < this.otaFlag.getBytes().length + 3) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrFindManufacturerSpecificData);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        short s10 = byteBufferWrap.getShort();
        byte[] bArr2 = new byte[this.otaFlag.getBytes().length];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        if (!Arrays.equals(reverseBuf(bArr2), this.otaFlag.getBytes())) {
            return null;
        }
        int iByteToInt = CHexConverter.byteToInt(byteBuffer.get());
        BleScanMessage version = new BleScanMessage(bluetoothDevice.getAddress(), bArr).setRssi(i10).setEnableConnect(z10).setVid(s10).setVersion(iByteToInt);
        if (iByteToInt == 0) {
            byte[] bArr3 = new byte[6];
            ByteBuffer byteBuffer2 = byteBuffer.get(bArr3);
            String strHexDataCovetToAddress = BluetoothUtil.hexDataCovetToAddress(reverseBuf(bArr3));
            byte[] bArr4 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr4).rewind();
            version.setOTA(true).setOtaADVVersion(iByteToInt).setOtaBleAddress(strHexDataCovetToAddress).setOtaADVReserve(bArr4);
            return version;
        }
        if (iByteToInt != 1) {
            JL_Log.m61890i(this.tag, "parseData", "Unknown Version : " + iByteToInt);
            byteBuffer.rewind();
            return null;
        }
        byte[] bArr5 = new byte[6];
        ByteBuffer byteBuffer3 = byteBuffer.get(bArr5);
        String strHexDataCovetToAddress2 = BluetoothUtil.hexDataCovetToAddress(reverseBuf(bArr5));
        short s11 = byteBuffer3.getShort();
        short s12 = byteBuffer3.getShort();
        byte b10 = byteBuffer3.get();
        int iByteToInt2 = CHexConverter.byteToInt(byteBuffer3.get());
        byte[] bArr6 = new byte[byteBuffer3.remaining()];
        byteBuffer3.get(bArr6).rewind();
        version.setOTA(true).setOtaADVVersion(iByteToInt).setOtaBleAddress(strHexDataCovetToAddress2).setUid(s11).setPid(s12).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setLeftDeviceQuantity(iByteToInt2).setOtaADVReserve(bArr6);
        return version;
    }

    public OtaScanStrategy setOtaFlag(String str) {
        this.otaFlag = str;
        return this;
    }

    public OtaScanStrategy() {
        this(BluetoothConstant.OTA_FILTER_FLAG);
    }
}

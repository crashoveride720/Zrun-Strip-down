package com.qix.library.legacysdk.internal.connection.adv;

import android.bluetooth.le.ScanRecord;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class BleAdvertisementParser {
    private static final byte CUSTOM_AD_TYPE = -1;
    private static final int MIN_DATA_LENGTH = 10;
    private static final String TAG = "BleAdvertisementParser";

    private BleAdvertisementParser() {
    }

    private static byte[] findCustomData(byte[] bArr) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        while (i13 < bArr.length && (i10 = i13 + 1) < bArr.length && (i11 = bArr[i13] & 255) != 0 && (i12 = i10 + i11) <= bArr.length) {
            if (bArr[i10] == -1) {
                int i14 = i13 + 2;
                int i15 = i12 - i14;
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i14, bArr2, 0, i15);
                return bArr2;
            }
            i13 += i11 + 1;
        }
        return null;
    }

    private static String formatMacAddress(byte[] bArr) {
        if (bArr.length != 6) {
            return "Invalid MAC length";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(':');
            }
            sb2.append(String.format("%02X", Byte.valueOf(bArr[i10])));
        }
        return sb2.toString();
    }

    public static boolean isValidMacAddress(String str) {
        return str != null && str.matches("^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$");
    }

    private static BleAdvertisementData parseCustomData(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 10) {
            return BleAdvertisementData.invalid("Custom data too short. Expected at least 10 bytes, got " + bArr.length);
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        DeviceType deviceTypeFromTypeTag = DeviceType.fromTypeTag(i10);
        byte[] bArr3 = new byte[6];
        System.arraycopy(bArr, 2, bArr3, 0, 6);
        return new BleAdvertisementData(true, i11, i10, DeviceShape.fromShapeTag((byte) i11), deviceTypeFromTypeTag, (i10 << 8) | i11, formatMacAddress(bArr3), ByteBuffer.wrap(bArr, 8, 2).order(ByteOrder.LITTLE_ENDIAN).getShort() & 65535, bArr2, "");
    }

    public static BleAdvertisementData parseFromBytes(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return BleAdvertisementData.invalid("Raw bytes is empty");
        }
        try {
            byte[] bArrFindCustomData = findCustomData(bArr);
            return bArrFindCustomData == null ? BleAdvertisementData.invalid("No 0xFF custom advertisement data found") : parseCustomData(bArrFindCustomData, bArr);
        } catch (Exception e10) {
            Log.e(TAG, "Error parsing advertisement data", e10);
            return BleAdvertisementData.invalid("Parse error: " + e10.getMessage());
        }
    }

    public static BleAdvertisementData parseFromHexString(String str) {
        if (str == null || str.isEmpty()) {
            return BleAdvertisementData.invalid("Hex string is empty");
        }
        try {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) Integer.parseInt(str.substring(i11, i11 + 2), 16);
            }
            return parseFromBytes(bArr);
        } catch (Exception e10) {
            return BleAdvertisementData.invalid("Invalid hex string format: " + e10.getMessage());
        }
    }

    public static BleAdvertisementData parseFromScanRecord(ScanRecord scanRecord) {
        if (scanRecord == null) {
            return BleAdvertisementData.invalid("ScanRecord is null");
        }
        byte[] bytes = scanRecord.getBytes();
        return bytes == null ? BleAdvertisementData.invalid("ScanRecord bytes is null") : parseFromBytes(bytes);
    }
}

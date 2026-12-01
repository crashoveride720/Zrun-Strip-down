package com.jieli.bluetooth_connect.util;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.impl.scan.OtaScanStrategy;
import com.qix.library.command.CommandCode;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class ParseDataUtil {
    private static final String ALGORITHM = "AES";
    private static final String TAG = "ParseDataUtil";
    private static final String TRANSFORMATION = "AES/ECB/NoPadding";

    public static byte[] bigToLittleEndian(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = bArr[(bArr.length - 1) - i10];
        }
        return bArr2;
    }

    public static byte[] calculateAES128(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 16 || bArr2 == null) {
            return new byte[0];
        }
        try {
            byte[] bArr3 = new byte[16];
            System.arraycopy(bArr2, 0, bArr3, 0, 3);
            byte[] bArrBigToLittleEndian = bigToLittleEndian(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bigToLittleEndian(bArr), ALGORITHM);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(1, secretKeySpec);
            byte[] bArrBigToLittleEndian2 = bigToLittleEndian(cipher.doFinal(bArrBigToLittleEndian));
            byte[] bArr4 = new byte[3];
            System.arraycopy(bArrBigToLittleEndian2, 0, bArr4, 0, 3);
            return bArr4;
        } catch (Exception e10) {
            e10.printStackTrace();
            return new byte[0];
        }
    }

    public static boolean isResolvablePrivateAddress(String str) {
        if (!CHexConverter.checkBluetoothAddress(str)) {
            return false;
        }
        byte[] bArrAddressCovertToByteArray = CHexConverter.addressCovertToByteArray(str);
        JL_Log.m61886d(TAG, "isResolvablePrivateAddress", String.format(Locale.ENGLISH, "address[0] : 0x%X(%s)", Byte.valueOf(bArrAddressCovertToByteArray[0]), Integer.toBinaryString(bArrAddressCovertToByteArray[0])));
        return (bArrAddressCovertToByteArray[0] & CommandCode.COMMAND_REQ_UPDATE) == 64;
    }

    public static boolean isRightRPA(String str, byte[] bArr) {
        if (!isResolvablePrivateAddress(str) || bArr == null || bArr.length != 16) {
            return false;
        }
        byte[] bArrBigToLittleEndian = bigToLittleEndian(CHexConverter.addressCovertToByteArray(str));
        byte[] bArrBigToLittleEndian2 = bigToLittleEndian(bArr);
        byte[] bArr2 = new byte[3];
        System.arraycopy(bArrBigToLittleEndian, 0, bArr2, 0, 3);
        byte[] bArr3 = new byte[3];
        System.arraycopy(bArrBigToLittleEndian, 3, bArr3, 0, 3);
        byte[] bArrCalculateAES128 = calculateAES128(bArrBigToLittleEndian2, bArr3);
        JL_Log.m61886d(TAG, "isRightRPA", "address : " + str + ", irk : " + CHexConverter.byte2HexStr(bArrBigToLittleEndian2) + "\n hash : " + CHexConverter.byte2HexStr(bArr2) + ", prand : " + CHexConverter.byte2HexStr(bArr3) + "\n calcHash : " + CHexConverter.byte2HexStr(bArrCalculateAES128));
        if (bArrCalculateAES128.length < 3) {
            return false;
        }
        return Arrays.equals(bArrCalculateAES128, bArr2);
    }

    @Deprecated
    public static BleScanMessage parseOTAFlagFilterWithBroad(BluetoothDevice bluetoothDevice, byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 2) {
            return null;
        }
        return new OtaScanStrategy(str).parseData(bluetoothDevice, bArr, 0, true);
    }
}

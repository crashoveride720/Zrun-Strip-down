package com.jieli.bluetooth_connect.util;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class CHexConverter {
    private static final int ADDRESS_LENGTH = 17;
    private static final char[] sHexChars = "0123456789ABCDEF".toCharArray();
    private static final String sHexStr = "0123456789ABCDEF";

    public static byte[] addressCovertToByteArray(String str) {
        if (!checkBluetoothAddress(str)) {
            return new byte[0];
        }
        String strReplace = str.replace(SystemInfoUtil.COLON, "");
        int length = strReplace.length() / 2;
        byte[] bArr = new byte[length];
        if (length != 6) {
            return new byte[0];
        }
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int i12 = i11 + 2;
            if (i12 <= strReplace.length()) {
                try {
                    bArr[i10] = (byte) Integer.valueOf(strReplace.substring(i11, i12), 16).intValue();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return new byte[0];
                }
            }
        }
        return bArr;
    }

    public static String byte2HexStr(byte[] bArr, int i10) {
        if (bArr == null) {
            return "";
        }
        int iMin = Math.min(bArr.length, i10);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iMin; i11++) {
            char[] cArr = sHexChars;
            sb2.append(cArr[(bArr[i11] & 255) >> 4]);
            sb2.append(cArr[bArr[i11] & 15]);
            if (i11 != iMin - 1) {
                sb2.append(" ");
            }
        }
        return sb2.toString().trim().toUpperCase(Locale.US);
    }

    public static String byteToBit(byte b10) {
        return "" + ((int) ((byte) ((b10 >> 7) & 1))) + ((int) ((byte) ((b10 >> 6) & 1))) + ((int) ((byte) ((b10 >> 5) & 1))) + ((int) ((byte) ((b10 >> 4) & 1))) + ((int) ((byte) ((b10 >> 3) & 1))) + ((int) ((byte) ((b10 >> 2) & 1))) + ((int) ((byte) ((b10 >> 1) & 1))) + ((int) ((byte) (b10 & 1)));
    }

    public static String byteToHexString(byte b10) {
        return intToHexString(b10 & 255);
    }

    public static int byteToInt(byte b10) {
        return b10 & 255;
    }

    public static int bytesLittleToInt(byte[] bArr, int i10, int i11) {
        if (bArr == null || i10 + i11 > bArr.length) {
            return -1;
        }
        if (i11 == 1) {
            return byteToInt(bArr[i10]);
        }
        if (i11 == 2) {
            return bytesToInt(bArr[i10 + 1], bArr[i10]);
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bytesLittleToInt(bArr2);
    }

    public static int bytesToInt(byte[] bArr, int i10, int i11) {
        if (bArr == null || i10 + i11 > bArr.length) {
            return -1;
        }
        if (i11 == 1) {
            return byteToInt(bArr[i10]);
        }
        if (i11 == 2) {
            return bytesToInt(bArr[i10], bArr[i10 + 1]);
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bytesToInt(bArr2);
    }

    public static long bytesToLong(byte[] bArr, boolean z10) {
        if (bArr == null || bArr.length < 8) {
            return -1L;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(z10 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.getLong();
    }

    public static short bytesToShort(byte[] bArr, int i10) {
        return (short) bytesToInt(bArr, i10, 2);
    }

    public static String bytesToStr(byte[] bArr) {
        return bArr == null ? "" : hexStr2ASCII(byte2HexStr(bArr));
    }

    public static boolean checkBitValue(byte b10, int i10) {
        return i10 >= 0 && i10 <= 7 && ((b10 >> i10) & 1) == 1;
    }

    public static boolean checkBluetoothAddress(String str) {
        if (str == null || str.length() != 17) {
            return false;
        }
        for (int i10 = 0; i10 < 17; i10++) {
            char cCharAt = str.charAt(i10);
            int i11 = i10 % 3;
            if (i11 == 0 || i11 == 1) {
                if ((cCharAt < '0' || cCharAt > '9') && (cCharAt < 'A' || cCharAt > 'F')) {
                    return false;
                }
            } else if (i11 == 2 && cCharAt != ':') {
                return false;
            }
        }
        return true;
    }

    public static boolean checkHexStr(String str) {
        String upperCase;
        int length;
        if (str == null || str.isEmpty() || (length = (upperCase = str.trim().replaceAll("\\s*|\\r|\\n|\\t", "").toUpperCase(Locale.US)).length()) <= 1 || length % 2 != 0) {
            return false;
        }
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (!"0123456789ABCDEF".contains(upperCase.substring(i10, i11))) {
                return false;
            }
            i10 = i11;
        }
        return true;
    }

    public static byte decodeBinaryString(String str) {
        if (str == null) {
            return (byte) 0;
        }
        int length = str.length();
        if (length != 4 && length != 8) {
            return (byte) 0;
        }
        int i10 = (length != 8 || str.charAt(0) == '0') ? Integer.parseInt(str, 2) : Integer.parseInt(str, 2) - 256;
        return (byte) i10;
    }

    public static byte decodeHexChar(char c10, char c11) {
        String strHexChar2BinaryString = hexChar2BinaryString(c10);
        String strHexChar2BinaryString2 = hexChar2BinaryString(c11);
        if (TextUtils.isEmpty(strHexChar2BinaryString)) {
            strHexChar2BinaryString = "";
        }
        if (!TextUtils.isEmpty(strHexChar2BinaryString2)) {
            strHexChar2BinaryString = strHexChar2BinaryString + strHexChar2BinaryString2;
        }
        if (TextUtils.isEmpty(strHexChar2BinaryString)) {
            return (byte) 0;
        }
        return decodeBinaryString(strHexChar2BinaryString);
    }

    public static int getBitByPosition(int i10, int i11) {
        if (i11 < 0 || i11 >= 32) {
            return 0;
        }
        return (i10 >> i11) & 1;
    }

    public static byte[] getBooleanArray(byte b10) {
        byte[] bArr = new byte[8];
        for (int i10 = 7; i10 >= 0; i10--) {
            bArr[i10] = (byte) (b10 & 1);
            b10 = (byte) (b10 >> 1);
        }
        return bArr;
    }

    public static byte[] getBooleanArrayBig(byte b10) {
        byte[] bArr = new byte[8];
        for (int i10 = 0; i10 < 8; i10++) {
            bArr[i10] = (byte) (b10 & 1);
            b10 = (byte) (b10 >> 1);
        }
        return bArr;
    }

    private static String hexChar2BinaryString(char c10) {
        if (c10 == '0') {
            return "0000";
        }
        if (c10 == '1') {
            return "0001";
        }
        if (c10 == '2') {
            return "0010";
        }
        if (c10 == '3') {
            return "0011";
        }
        if (c10 == '4') {
            return "0100";
        }
        if (c10 == '5') {
            return "0101";
        }
        if (c10 == '6') {
            return "0110";
        }
        if (c10 == '7') {
            return "0111";
        }
        if (c10 == '8') {
            return "1000";
        }
        if (c10 == '9') {
            return "1001";
        }
        if (c10 == 'A' || c10 == 'a') {
            return "1010";
        }
        if (c10 == 'B' || c10 == 'b') {
            return "1011";
        }
        if (c10 == 'C' || c10 == 'c') {
            return "1100";
        }
        if (c10 == 'D' || c10 == 'd') {
            return "1101";
        }
        if (c10 == 'E' || c10 == 'e') {
            return "1110";
        }
        return (c10 == 'F' || c10 == 'f') ? "1111" : "";
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                char[] cArr = sHexChars;
                sb2.append(cArr[(bArr[i10] & 255) >> 4]);
                sb2.append(cArr[bArr[i10] & 15]);
                if (i10 != bArr.length - 1) {
                    sb2.append(SystemInfoUtil.COLON);
                }
            }
        }
        return sb2.toString();
    }

    public static String hexStr2ASCII(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.trim().replaceAll("\\s*|\\r|\\n|\\t", "").toUpperCase(Locale.US);
        char[] charArray = upperCase.toCharArray();
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (("0123456789ABCDEF".indexOf(charArray[i11 + 1]) | ("0123456789ABCDEF".indexOf(charArray[i11]) << 4)) & 255);
        }
        try {
            return new String(bArr, "GBK");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static byte[] hexStr2Bytes(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.trim().replaceAll("\\s*|\\r|\\n|\\t", "").toUpperCase(Locale.US);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            bArr[i10] = (byte) (Integer.decode("0x" + upperCase.substring(i11, i12) + upperCase.substring(i12, i11 + 2)).intValue() & 255);
        }
        return bArr;
    }

    public static String int2HexStr(int i10, int i11) {
        return i11 == 2 ? String.format(Locale.ENGLISH, "%02x", Integer.valueOf(i10)) : byte2HexStr(intToBigBytes(i10));
    }

    public static byte[] int2byte2(int i10) {
        return new byte[]{(byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    public static byte[] intToBigBytes(int i10) {
        return new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    public static byte intToByte(int i10) {
        return (byte) i10;
    }

    public static String intToHexString(int i10) {
        return String.format(Locale.ENGLISH, "%02x", Integer.valueOf(i10));
    }

    public static byte[] intToLittleBytes(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)};
    }

    public static byte[] intToLittleBytes2(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
    }

    public static boolean readBitValue(int i10, int i11) {
        return i11 >= 0 && i11 <= 31 && ((i10 >> i11) & 1) == 1;
    }

    public static byte setBitValue(byte b10, int i10, boolean z10) {
        if (i10 < 0 || i10 > 7) {
            return b10;
        }
        return (byte) (z10 ? b10 | (1 << i10) : b10 & (~(1 << i10)));
    }

    public static byte[] shortToBigBytes(short s10) {
        return int2byte2(s10);
    }

    public static byte[] shortToBytes(short s10) {
        return intToLittleBytes2(s10);
    }

    public static String str2HexStr(String str) {
        byte[] bytes = null;
        if (str == null) {
            return null;
        }
        try {
            bytes = str.getBytes("GBK");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        return (bytes == null || bytes.length == 0) ? "" : byte2HexStr(bytes);
    }

    public static String strToUnicode(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            String hexString = Integer.toHexString(cCharAt);
            if (cCharAt > 128) {
                sb2.append("\\u");
            } else {
                sb2.append("\\u00");
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static String unicodeToString(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length() / 6;
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 * 6;
            i10++;
            String strSubstring = str.substring(i11, i10 * 6);
            sb2.append(new String(Character.toChars(Integer.valueOf(strSubstring.substring(4), 16).intValue() | (Integer.valueOf(strSubstring.substring(2, 4), 16).intValue() << 8))));
        }
        return sb2.toString();
    }

    public static int writeBitValue(int i10, int i11, boolean z10) {
        if (i11 < 0 || i11 > 31) {
            return i10;
        }
        return z10 ? i10 | (1 << i11) : i10 & (~(1 << i11));
    }

    public static short bytesToShort(byte b10, byte b11) {
        return (short) bytesToInt(b10, b11);
    }

    public static long bytesToLong(byte[] bArr) {
        return bytesToLong(bArr, false);
    }

    public static long bytesToLong(byte[] bArr, int i10, int i11) {
        if (bArr == null || i11 < 8 || i11 + i10 > bArr.length) {
            return -1L;
        }
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        return bytesToLong(bArr2);
    }

    public static int bytesToInt(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static int bytesLittleToInt(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[0] & 255) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    public static int bytesToInt(byte b10, byte b11) {
        return ((b10 & 255) << 8) + (b11 & 255);
    }

    public static String byte2HexStr(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return byte2HexStr(bArr, bArr.length);
        }
        return "";
    }
}

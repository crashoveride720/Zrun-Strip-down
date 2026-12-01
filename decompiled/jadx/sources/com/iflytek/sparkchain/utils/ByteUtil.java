package com.iflytek.sparkchain.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ByteUtil {
    private static ByteBuffer buffer = ByteBuffer.allocate(8);

    public static String byteArrToHexString(byte[] bArr) {
        String strConcat = "";
        for (byte b10 : bArr) {
            strConcat = strConcat.concat(Integer.toString((b10 & 255) + 256, 16).substring(1));
        }
        return strConcat;
    }

    public static short byteArrToShort(byte[] bArr, int i10) {
        return (short) ((bArr[i10 + 1] & 255) | (bArr[i10] << 8));
    }

    public static int byteArrayToInt(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static short byteArrayToShort(byte[] bArr, int i10) {
        return (short) ((bArr[i10] & 255) | (bArr[i10 + 1] & 65280));
    }

    public static int byteToInt(byte b10) {
        return b10 & 255;
    }

    public static long bytesToLong(byte[] bArr) {
        buffer.put(bArr, 0, bArr.length);
        buffer.flip();
        return buffer.getLong();
    }

    public static byte[] getByteArr(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11 - i10];
        int i12 = 0;
        while (true) {
            int i13 = i10 + i12;
            if (i13 >= i11) {
                return bArr2;
            }
            bArr2[i12] = bArr[i13];
            i12++;
        }
    }

    public static String getString(byte[] bArr, String str, String str2) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            if (str2 == null) {
                return null;
            }
            return str2;
        }
    }

    public static int hexStringToInt(String str) {
        return Integer.parseInt(str, 16);
    }

    public static String intToBinary(int i10) {
        return Integer.toBinaryString(i10);
    }

    public static byte intToByte(int i10) {
        return (byte) i10;
    }

    public static byte[] intToByteArray(int i10) {
        return new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    public static boolean isEq(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] longToBytes(long j10) {
        buffer.putLong(0, j10);
        return buffer.array();
    }

    public static void main(String[] strArr) {
        System.err.println(isEq(new byte[]{1, 2}, new byte[]{1, 2}));
    }

    public static InputStream readByteArr(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003c A[Catch: IOException -> 0x0040, TRY_LEAVE, TryCatch #6 {IOException -> 0x0040, blocks: (B:26:0x0037, B:28:0x003c), top: B:36:0x0037 }] */
    public static byte[] readInputStream(InputStream inputStream) throws Throwable {
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return byteArray;
                        } catch (IOException unused) {
                            return null;
                        }
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            } catch (IOException unused2) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (IOException unused3) {
                        return null;
                    }
                } else if (inputStream != null) {
                    inputStream.close();
                }
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused4) {
                        return null;
                    }
                }
                if (inputStream == null) {
                    throw th2;
                }
                inputStream.close();
                throw th2;
            }
        } catch (IOException unused5) {
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            byteArrayOutputStream = null;
        }
    }

    public static byte[] shortToByteArr(short s10) {
        byte[] bArr = new byte[2];
        for (int i10 = 0; i10 < 2; i10++) {
            bArr[i10] = (byte) ((s10 >>> ((1 - i10) * 8)) & 255);
        }
        return bArr;
    }

    public static String getString(byte[] bArr, String str) {
        return getString(bArr, str, null);
    }

    public static short byteArrToShort(byte[] bArr) {
        return byteArrToShort(bArr, 0);
    }

    public static void byteArrToShort(byte[] bArr, short s10, int i10) {
        bArr[i10 + 1] = (byte) (s10 >> 8);
        bArr[i10] = (byte) s10;
    }

    public static int byteArrayToShort(byte[] bArr) {
        return byteArrayToShort(bArr, 0);
    }

    public static int byteArrayToInt(byte[] bArr) {
        return byteArrayToInt(bArr, 0);
    }
}

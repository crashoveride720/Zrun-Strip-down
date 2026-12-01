package com.qix.library.sdk;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.qix.library.command.CommandCode;
import com.qix.library.utils.FileUtils;
import com.qix.library.utils.ImageCacheUtils;
import com.qix.library.utils.TypeConversion;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes3.dex */
public class DialTool {
    private static byte[] fileToBytes(String str, int i10, int i11, int i12, int i13) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null) {
            return null;
        }
        byte[] bArrBitmap2RGB = ImageCacheUtils.bitmap2RGB(ImageCacheUtils.zoomBitmap(bitmapDecodeFile, i10, i11));
        byte[] bArrGenerateImageHeader = generateImageHeader(i10, i11);
        int length = bArrBitmap2RGB.length;
        int i14 = length + 8;
        byte[] bArr = new byte[i14];
        System.arraycopy(bArrGenerateImageHeader, 0, bArr, 0, 8);
        System.arraycopy(bArrBitmap2RGB, 0, bArr, 8, bArrBitmap2RGB.length);
        byte[] bArr2 = new byte[length + 35];
        System.arraycopy(generateFileHeader(bArr, i12, i13), 0, bArr2, 0, 27);
        System.arraycopy(bArr, 0, bArr2, 27, i14);
        return bArr2;
    }

    private static byte[] generateFileHeader(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[27];
        int crc16 = getCRC16(bArr);
        bArr2[0] = PSSSigner.TRAILER_IMPLICIT;
        bArr2[1] = CommandCode.COMMAND_TEST_GET_USER_CONFIG;
        bArr2[2] = (byte) (i10 & 255);
        bArr2[3] = (byte) (i11 & 255);
        bArr2[4] = (byte) ((i11 >> 8) & 255);
        byte[] bArrIntToBytes = TypeConversion.intToBytes(bArr.length);
        System.arraycopy(bArrIntToBytes, 0, bArr2, 13, bArrIntToBytes.length);
        bArr2[25] = (byte) (crc16 & 255);
        bArr2[26] = (byte) ((crc16 >> 8) & 255);
        return bArr2;
    }

    private static byte[] generateImageHeader(int i10, int i11) {
        return new byte[]{CommandCode.COMMAND_GET_NOTIFY_TYPE, 77, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) (i11 & 255), (byte) ((i11 >> 8) & 255), 16, -128};
    }

    private static byte[] generateVideoHeader(int i10, int i11, boolean z10) {
        byte[] bArr = new byte[8];
        if (z10) {
            bArr[0] = CommandCode.COMMAND_SEND_NOTIFY;
            bArr[1] = CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH;
        } else {
            bArr[0] = 48;
            bArr[1] = CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH;
        }
        bArr[2] = (byte) (i10 & 255);
        bArr[3] = (byte) ((i10 >> 8) & 255);
        bArr[4] = (byte) (i11 & 255);
        bArr[5] = (byte) ((i11 >> 8) & 255);
        bArr[6] = 16;
        bArr[7] = -128;
        return bArr;
    }

    private static int getCRC16(byte[] bArr) {
        int i10 = 65535;
        for (byte b10 : bArr) {
            int i11 = ((((i10 << 8) & 65535) | ((i10 >> 8) & 65535)) & 65535) ^ (b10 & 255);
            int i12 = i11 ^ (((i11 & 255) >> 4) & 65535);
            int i13 = i12 ^ ((i12 << 12) & 65535);
            i10 = i13 ^ (((i13 & 255) << 5) & 65535);
        }
        return i10 & 65535;
    }

    private static byte[] mapToBytes(String str, int i10, int i11, int i12, int i13) {
        if (BitmapFactory.decodeFile(str) == null) {
            return null;
        }
        byte[] file = FileUtils.readFile(new File(str));
        byte[] bArrGenerateImageHeader = generateImageHeader(i10, i11);
        if (file == null) {
            return null;
        }
        int length = file.length;
        int i14 = length + 8;
        byte[] bArr = new byte[i14];
        System.arraycopy(bArrGenerateImageHeader, 0, bArr, 0, 8);
        System.arraycopy(file, 0, bArr, 8, file.length);
        byte[] bArr2 = new byte[length + 35];
        System.arraycopy(generateFileHeader(bArr, i12, i13), 0, bArr2, 0, 27);
        System.arraycopy(bArr, 0, bArr2, 27, i14);
        return bArr2;
    }

    public static byte[] sendAlipayPayFile(String str, int i10, int i11) {
        return fileToBytes(str, i10, i11, 9, 0);
    }

    public static byte[] sendBootAniFile(String str, int i10, int i11) {
        return fileToBytes(str, i10, i11, 11, 0);
    }

    public static byte[] sendDialFile(String str, int i10, int i11, int i12) {
        return fileToBytes(str, i10, i11, 5, i12);
    }

    public static byte[] sendHealthyFile(String str, int i10, int i11) {
        return fileToBytes(str, i10, i11, 10, 0);
    }

    public static byte[] sendMapImage(String str, int i10, int i11) {
        return mapToBytes(str, i10, i11, 13, 0);
    }

    public static byte[] sendVideoFile(String str, int i10, int i11, int i12, boolean z10) {
        return videoToBytes(str, i10, i11, 12, i12, z10);
    }

    public static byte[] sendWechatCardFile(String str, int i10, int i11) {
        return fileToBytes(str, i10, i11, 7, 0);
    }

    public static byte[] sendWechatPayFile(String str, int i10, int i11) {
        return fileToBytes(str, i10, i11, 8, 0);
    }

    private static byte[] videoToBytes(String str, int i10, int i11, int i12, int i13, boolean z10) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i14 = fileInputStream.read(bArr);
                            if (i14 == -1) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                fileInputStream.close();
                                byte[] bArrGenerateVideoHeader = generateVideoHeader(i10, i11, z10);
                                int length = byteArray.length;
                                int i15 = length + 8;
                                byte[] bArr2 = new byte[i15];
                                System.arraycopy(bArrGenerateVideoHeader, 0, bArr2, 0, 8);
                                System.arraycopy(byteArray, 0, bArr2, 8, byteArray.length);
                                byte[] bArr3 = new byte[length + 35];
                                System.arraycopy(generateFileHeader(bArr2, i12, i13), 0, bArr3, 0, 27);
                                System.arraycopy(bArr2, 0, bArr3, 27, i15);
                                return bArr3;
                            }
                            byteArrayOutputStream.write(bArr, 0, i14);
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    fileInputStream.close();
                    throw th5;
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }
}

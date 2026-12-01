package com.qix.library.legacysdk.internal.transfer;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class FileFormatCheck {
    private static final int HEADER_SIZE = 12;

    public enum Format {
        AVI,
        JPEG
    }

    private FileFormatCheck() {
    }

    public static Format detect(byte[] bArr) {
        if (isJpeg(bArr)) {
            return Format.JPEG;
        }
        if (isAvi(bArr)) {
            return Format.AVI;
        }
        return null;
    }

    private static boolean isAvi(byte[] bArr) {
        return bArr.length >= 12 && bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70 && bArr[8] == 65 && bArr[9] == 86 && bArr[10] == 73 && bArr[11] == 32;
    }

    private static boolean isJpeg(byte[] bArr) {
        return bArr.length >= 3 && (bArr[0] & 255) == 255 && (bArr[1] & 255) == 216 && (bArr[2] & 255) == 255;
    }

    public static boolean isSupported(File file) {
        return detect(file) != null;
    }

    private static byte[] readHeader(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[12];
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    byte[] bArr2 = new byte[0];
                    fileInputStream.close();
                    return bArr2;
                }
                byte[] bArr3 = new byte[i10];
                System.arraycopy(bArr, 0, bArr3, 0, i10);
                fileInputStream.close();
                return bArr3;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static Format detect(File file) {
        byte[] header = readHeader(file);
        if (header == null) {
            return null;
        }
        return detect(header);
    }
}

package com.jieli.component.utils;

import java.io.UnsupportedEncodingException;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes4.dex */
public class Base64Utils {
    private static final String DEFAULT_ENCODING = "UTF-8";
    private static final char LAST2BYTE = (char) Integer.parseInt("00000011", 2);
    private static final char LAST4BYTE = (char) Integer.parseInt("00001111", 2);
    private static final char LAST6BYTE = (char) Integer.parseInt("00111111", 2);
    private static final char LEAD6BYTE = (char) Integer.parseInt("11111100", 2);
    private static final char LEAD4BYTE = (char) Integer.parseInt("11110000", 2);
    private static final char LEAD2BYTE = (char) Integer.parseInt("11000000", 2);
    private static final char[] ENCODE_TABLE = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    public static String base64Encode(byte[] bArr) {
        int i10;
        int i11;
        StringBuilder sb2 = new StringBuilder(((int) (((double) bArr.length) * 1.34d)) + 3);
        int i12 = 0;
        char c10 = 0;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i12 %= 8;
            while (i12 < 8) {
                if (i12 == 0) {
                    i10 = ((char) (bArr[i13] & LEAD6BYTE)) >>> 2;
                } else if (i12 != 2) {
                    if (i12 == 4) {
                        c10 = (char) (((char) (bArr[i13] & LAST4BYTE)) << 2);
                        int i14 = i13 + 1;
                        if (i14 < bArr.length) {
                            i11 = (bArr[i14] & LEAD2BYTE) >>> 6;
                            i10 = c10 | i11;
                        }
                    } else if (i12 == 6) {
                        c10 = (char) (((char) (bArr[i13] & LAST2BYTE)) << 4);
                        int i15 = i13 + 1;
                        if (i15 < bArr.length) {
                            i11 = (bArr[i15] & LEAD4BYTE) >>> 4;
                            i10 = c10 | i11;
                        }
                    }
                    sb2.append(ENCODE_TABLE[c10]);
                    i12 += 6;
                } else {
                    i10 = bArr[i13] & LAST6BYTE;
                }
                c10 = (char) i10;
                sb2.append(ENCODE_TABLE[c10]);
                i12 += 6;
            }
        }
        if (sb2.length() % 4 != 0) {
            for (int length = 4 - (sb2.length() % 4); length > 0; length--) {
                sb2.append("=");
            }
        }
        return sb2.toString();
    }

    public static String base64Encode(String str) throws UnsupportedEncodingException {
        return base64Encode(str.getBytes(DEFAULT_ENCODING));
    }
}

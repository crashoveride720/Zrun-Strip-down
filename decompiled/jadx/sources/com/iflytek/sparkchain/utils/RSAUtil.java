package com.iflytek.sparkchain.utils;

import android.util.Base64;
import com.qix.library.command.CommandCode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public class RSAUtil {
    private static final String ALGORITHM = "RSA";
    private static final String TRANSFORMATION = "RSA/ECB/PKCS1Padding";

    private static byte[] ASCII_To_BCD(byte[] bArr, int i10) {
        byte bAsc_to_bcd;
        byte[] bArr2 = new byte[i10 / 2];
        int i11 = 0;
        for (int i12 = 0; i12 < (i10 + 1) / 2; i12++) {
            int i13 = i11 + 1;
            bArr2[i12] = asc_to_bcd(bArr[i11]);
            if (i13 >= i10) {
                i11 = i13;
                bAsc_to_bcd = 0;
            } else {
                i11 += 2;
                bAsc_to_bcd = asc_to_bcd(bArr[i13]);
            }
            bArr2[i12] = (byte) (bAsc_to_bcd + (bArr2[i12] << 4));
        }
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0020  */
    private static byte asc_to_bcd(byte b10) {
        int i10;
        if (b10 >= 48 && b10 <= 57) {
            i10 = b10 - 48;
        } else if (b10 >= 65 && b10 <= 70) {
            i10 = b10 - 55;
        } else if (b10 < 97 || b10 > 102) {
            i10 = b10 - 48;
        } else {
            i10 = b10 + CommandCode.COMMAND_TEST_GET_MEMORY;
        }
        return (byte) i10;
    }

    private static String bcd2Str(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            char c10 = (char) (((b10 & 240) >> 4) & 15);
            int i11 = i10 * 2;
            cArr[i11] = (char) (c10 > '\t' ? c10 + '7' : c10 + '0');
            char c11 = (char) (b10 & 15);
            cArr[i11 + 1] = (char) (c11 > '\t' ? c11 + '7' : c11 + '0');
        }
        return new String(cArr);
    }

    public static String decryptByPrivateKey(String str, RSAPrivateKey rSAPrivateKey) throws Exception {
        int iBitLength = rSAPrivateKey.getModulus().bitLength() / 8;
        byte[] bytes = str.getBytes();
        String strConcat = "";
        for (byte[] bArr : splitArray(ASCII_To_BCD(bytes, bytes.length), iBitLength)) {
            strConcat = strConcat.concat(new String(decryptByPrivateKey(bArr, rSAPrivateKey)));
        }
        return strConcat;
    }

    public static String decryptByPublicKey(String str, RSAPublicKey rSAPublicKey) throws Exception {
        int iBitLength = rSAPublicKey.getModulus().bitLength() / 8;
        byte[] bytes = str.getBytes();
        String strConcat = "";
        for (byte[] bArr : splitArray(ASCII_To_BCD(bytes, bytes.length), iBitLength)) {
            strConcat = strConcat.concat(new String(decryptByPublicKey(bArr, rSAPublicKey)));
        }
        return strConcat;
    }

    public static String encryptByPrivateKey(String str, RSAPrivateKey rSAPrivateKey) throws Exception {
        String[] strArrSplitString = splitString(str, (rSAPrivateKey.getModulus().bitLength() / 8) - 11);
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrSplitString) {
            sb2.append(bcd2Str(encryptByPrivateKey(str2.getBytes(), rSAPrivateKey)));
        }
        return sb2.toString();
    }

    public static String encryptByPublicKey(String str, RSAPublicKey rSAPublicKey) {
        String[] strArrSplitString = splitString(str, (rSAPublicKey.getModulus().bitLength() / 8) - 11);
        StringBuilder sb2 = new StringBuilder();
        try {
            for (String str2 : strArrSplitString) {
                sb2.append(bcd2Str(encryptByPublicKey(str2.getBytes(), rSAPublicKey)));
            }
        } catch (Exception unused) {
        }
        return sb2.toString();
    }

    public static RSAPrivateKey loadPrivateKey(InputStream inputStream) throws Exception {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return loadPrivateKey(sb2.toString());
                }
                if (line.charAt(0) != '-') {
                    sb2.append(line);
                    sb2.append('\r');
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static RSAPublicKey loadPublicKey(InputStream inputStream) throws Exception {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return loadPublicKey(sb2.toString());
                }
                if (line.charAt(0) != '-') {
                    sb2.append(line);
                    sb2.append('\r');
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[][] splitArray(byte[] bArr, int i10) {
        int length = bArr.length / i10;
        int length2 = bArr.length % i10;
        int i11 = length + (length2 != 0 ? 1 : 0);
        byte[][] bArr2 = new byte[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr3 = new byte[i10];
            if (i12 != i11 - 1 || length2 == 0) {
                System.arraycopy(bArr, i12 * i10, bArr3, 0, i10);
            } else {
                System.arraycopy(bArr, i12 * i10, bArr3, 0, length2);
            }
            bArr2[i12] = bArr3;
        }
        return bArr2;
    }

    private static String[] splitString(String str, int i10) {
        int i11;
        int i12;
        int length = str.length() / i10;
        int length2 = str.length() % i10;
        int i13 = length + (length2 != 0 ? 1 : 0);
        String[] strArr = new String[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            if (i14 != i13 - 1 || length2 == 0) {
                i11 = i14 * i10;
                i12 = i11 + i10;
            } else {
                i11 = i14 * i10;
                i12 = i11 + length2;
            }
            strArr[i14] = str.substring(i11, i12);
        }
        return strArr;
    }

    public static byte[] decryptByPrivateKey(byte[] bArr, RSAPrivateKey rSAPrivateKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, rSAPrivateKey);
        return cipher.doFinal(bArr);
    }

    public static byte[] decryptByPublicKey(byte[] bArr, RSAPublicKey rSAPublicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, rSAPublicKey);
        return cipher.doFinal(bArr);
    }

    public static byte[] encryptByPrivateKey(byte[] bArr, RSAPrivateKey rSAPrivateKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, rSAPrivateKey);
        return cipher.doFinal(bArr);
    }

    public static byte[] encryptByPublicKey(byte[] bArr, RSAPublicKey rSAPublicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, rSAPublicKey);
        return cipher.doFinal(bArr);
    }

    public static RSAPrivateKey loadPrivateKey(String str) throws Exception {
        try {
            return (RSAPrivateKey) KeyFactory.getInstance(ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static RSAPublicKey loadPublicKey(String str) throws Exception {
        try {
            return (RSAPublicKey) KeyFactory.getInstance(ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (Exception unused) {
            return null;
        }
    }
}

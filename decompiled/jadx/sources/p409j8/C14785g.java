package p409j8;

import com.blankj.utilcode.util.C8198j;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import p614rp.C18246q0;

/* JADX INFO: renamed from: j8.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C14785g {

    /* JADX INFO: renamed from: a */
    public static final char[] f80532a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b */
    public static final char[] f80533b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static String m76623a(byte[] bArr) {
        return m76624b(bArr, true);
    }

    /* JADX INFO: renamed from: b */
    public static String m76624b(byte[] bArr, boolean z10) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = z10 ? f80532a : f80533b;
        int length = bArr.length;
        if (length <= 0) {
            return "";
        }
        char[] cArr2 = new char[length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 >> 4) & 15];
            i10 += 2;
            cArr2[i11] = cArr[b10 & 15];
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: c */
    public static String m76625c(byte[] bArr) {
        return m76626d(bArr, "");
    }

    /* JADX INFO: renamed from: d */
    public static String m76626d(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, m76627e(str));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return new String(bArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m76627e(String str) {
        return (C8198j.m43536z(str) || !Charset.isSupported(str)) ? "UTF-8" : str;
    }

    /* JADX INFO: renamed from: f */
    public static int m76628f(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'A' && c10 <= 'F') {
            return c10 - '7';
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m76629g(String str) {
        if (C8198j.m43536z(str)) {
            return new byte[0];
        }
        int length = str.length();
        if (length % 2 != 0) {
            str = "0".concat(str);
            length++;
        }
        char[] charArray = str.toUpperCase().toCharArray();
        byte[] bArr = new byte[length >> 1];
        for (int i10 = 0; i10 < length; i10 += 2) {
            bArr[i10 >> 1] = (byte) ((m76628f(charArray[i10]) << 4) | m76628f(charArray[i10 + 1]));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m76630h(String str) {
        return m76631i(str, "");
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m76631i(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(m76627e(str2));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return str.getBytes();
        }
    }
}

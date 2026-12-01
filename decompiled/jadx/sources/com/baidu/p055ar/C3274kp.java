package com.baidu.p055ar;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.baidu.ar.kp */
/* JADX INFO: loaded from: classes.dex */
public class C3274kp {

    /* JADX INFO: renamed from: Dr */
    private static char[] f15570Dr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: Ds */
    private static MessageDigest f15571Ds;

    static {
        try {
            f15571Ds = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e10) {
            System.err.println(C3274kp.class.getName().concat("初始化失败，MessageDigest不支持MD5Util。"));
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m14502a(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer(i11 * 2);
        int i12 = i11 + i10;
        while (i10 < i12) {
            m14503a(bArr[i10], stringBuffer);
            i10++;
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m14504b(InputStream inputStream) {
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 <= 0) {
                    return m14508n(f15571Ds.digest());
                }
                f15571Ds.update(bArr, 0, i10);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        } finally {
            C3273ko.closeQuietly(inputStream);
        }
    }

    /* JADX INFO: renamed from: co */
    public static synchronized String m14505co(String str) {
        return m14507m(str.getBytes(Charset.forName(DataUtil.UTF8)));
    }

    /* JADX INFO: renamed from: cp */
    public static String m14506cp(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            for (int i10 = 0; i10 < charArray.length; i10++) {
                bArr[i10] = (byte) charArray[i10];
            }
            byte[] bArrDigest = messageDigest.digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                int i11 = b10 & 255;
                if (i11 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i11));
            }
            return stringBuffer.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m14507m(byte[] bArr) {
        f15571Ds.update(bArr);
        return m14508n(f15571Ds.digest());
    }

    /* JADX INFO: renamed from: n */
    private static String m14508n(byte[] bArr) {
        return m14502a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: o */
    public static String m14509o(File file) {
        try {
            return m14504b(new FileInputStream(file));
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14503a(byte b10, StringBuffer stringBuffer) {
        char[] cArr = f15570Dr;
        char c10 = cArr[(b10 & 240) >> 4];
        char c11 = cArr[b10 & 15];
        stringBuffer.append(c10);
        stringBuffer.append(c11);
    }
}

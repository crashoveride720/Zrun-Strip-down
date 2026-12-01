package com.baidu.platform.comapi.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public class MD5 {

    /* JADX INFO: renamed from: a */
    protected static final char[] f37232a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    private static String m40960a(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer(i11 * 2);
        int i12 = i11 + i10;
        while (i10 < i12) {
            m40961a(bArr[i10], stringBuffer);
            i10++;
        }
        return stringBuffer.toString();
    }

    public static boolean checkPassword(String str, String str2) {
        return getMD5String(str).equals(str2);
    }

    public static String getFileMD5String(File file, int i10) throws IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[i10];
        while (true) {
            int i11 = fileInputStream.read(bArr);
            if (i11 <= 0) {
                fileInputStream.close();
                try {
                    return m40959a(messageDigest.digest());
                } catch (Exception e10) {
                    C7697j.m40996a(e10);
                    return null;
                }
            }
            messageDigest.update(bArr, 0, i11);
        }
    }

    public static String getFileMD5StringNIO(File file, int i10) throws IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        FileChannel channel = fileInputStream.getChannel();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        for (int i11 = channel.read(byteBufferAllocate); i11 != -1; i11 = channel.read(byteBufferAllocate)) {
            byteBufferAllocate.flip();
            messageDigest.update(byteBufferAllocate);
            if (!byteBufferAllocate.hasRemaining()) {
                byteBufferAllocate.clear();
            }
        }
        fileInputStream.close();
        try {
            return m40959a(messageDigest.digest());
        } catch (Exception e10) {
            C7697j.m40996a(e10);
            return null;
        }
    }

    public static String getMD5String(byte[] bArr) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        messageDigest.update(bArr);
        try {
            return m40959a(messageDigest.digest());
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String getMD5String16(String str) {
        String mD5String = getMD5String(str.getBytes());
        if (mD5String.length() == 32) {
            return mD5String.substring(8, 24);
        }
        return null;
    }

    public static String getSignMD5String(String str) {
        return URLEncodeUtils.generateSign(1, str);
    }

    public static String getWebSignMD5String(String str) {
        return URLEncodeUtils.generateSign(2, str);
    }

    public static String signOpra(String str) {
        return URLEncodeUtils.generateSign(3, str);
    }

    /* JADX INFO: renamed from: a */
    private static String m40959a(byte[] bArr) {
        return m40960a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    private static void m40961a(byte b10, StringBuffer stringBuffer) {
        char[] cArr = f37232a;
        char c10 = cArr[(b10 & 240) >> 4];
        char c11 = cArr[b10 & 15];
        stringBuffer.append(c10);
        stringBuffer.append(c11);
    }

    public static String getMD5String(String str) {
        return getMD5String(str.getBytes());
    }

    public static String getFileMD5String(File file) throws IOException {
        return getFileMD5String(file, 131072);
    }

    public static String getFileMD5StringNIO(File file) throws IOException {
        return getFileMD5StringNIO(file, 131072);
    }
}

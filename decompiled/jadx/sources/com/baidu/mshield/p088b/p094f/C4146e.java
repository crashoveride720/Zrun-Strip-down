package com.baidu.mshield.p088b.p094f;

import android.text.TextUtils;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.baidu.mshield.b.f.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4146e {

    /* JADX INFO: renamed from: a */
    public static final String[] f20684a = {"0", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", "4", "5", "6", "7", ResultKt.QUERY_DEVICE_TYPE, "9", C11807bt.f67018aB, "b", C11807bt.f67028aL, "d", "e", "f"};

    /* JADX INFO: renamed from: a */
    public static String m18015a(File file) {
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        String strM18018b = m18018b(messageDigest.digest());
                        try {
                            fileInputStream.close();
                            return strM18018b;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return strM18018b;
                        }
                    }
                    messageDigest.update(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18018b(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            cArr2[i11] = cArr[(b10 >>> 4) & 15];
            cArr2[i11 + 1] = cArr[b10 & 15];
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: c */
    public static String m18019c(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return m18017a(MessageDigest.getInstance("MD5").digest(bArr));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m18017a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b10 : bArr) {
            try {
                stringBuffer.append(m18014a(b10));
            } catch (Throwable th2) {
                C4134a.m17966a(th2);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m18016a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str3 = new String(str);
            try {
                return m18017a(MessageDigest.getInstance("MD5").digest(str3.getBytes()));
            } catch (Throwable th2) {
                th = th2;
                str2 = str3;
                th.printStackTrace();
                return str2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18014a(byte b10) {
        int i10 = b10;
        if (b10 < 0) {
            i10 = b10 + 256;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f20684a;
        sb2.append(strArr[i10 / 16]);
        sb2.append(strArr[i10 % 16]);
        return sb2.toString();
    }
}

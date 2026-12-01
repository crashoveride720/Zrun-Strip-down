package com.baidu.mshield.p114x6.p119f;

import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p088b.p094f.C4147f;
import java.util.Random;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4225h {
    /* JADX INFO: renamed from: a */
    public static String m18655a(int i10) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m18657b(byte[] bArr, byte[] bArr2) {
        byte[] bArrM18003b = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM18003b = C4142a.m18003b(bArr, bArr2);
                    if (bArrM18003b == null) {
                        return bArrM18003b;
                    }
                    int length = bArrM18003b.length;
                    return bArrM18003b;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return bArrM18003b;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m18658c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM18021a = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM18021a = C4147f.m18021a(bArr, bArr2);
                    if (bArrM18021a == null) {
                        return bArrM18021a;
                    }
                    int length = bArrM18021a.length;
                    return bArrM18021a;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return bArrM18021a;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m18659d(byte[] bArr, byte[] bArr2) {
        byte[] bArrM18022b = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM18022b = C4147f.m18022b(bArr, bArr2);
                    if (bArrM18022b == null) {
                        return bArrM18022b;
                    }
                    int length = bArrM18022b.length;
                    return bArrM18022b;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return bArrM18022b;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18656a(byte[] bArr, byte[] bArr2) {
        byte[] bArrM18002a = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM18002a = C4142a.m18002a(bArr, bArr2);
                    if (bArrM18002a == null) {
                        return bArrM18002a;
                    }
                    int length = bArrM18002a.length;
                    return bArrM18002a;
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return bArrM18002a;
    }
}

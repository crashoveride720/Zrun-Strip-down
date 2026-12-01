package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.os.Environment;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C7749j {

    /* JADX INFO: renamed from: a */
    private static String f37524a = Environment.getExternalStorageDirectory() + "/AR/Screenshots/";

    /* JADX INFO: renamed from: a */
    public static String m41444a(String str) {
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
        } catch (Exception unused) {
            return "";
        }
    }
}

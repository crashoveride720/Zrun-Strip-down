package com.baidu.sec.privacy.p232f;

import android.util.Base64;
import com.baidu.xclient.gdid.C8158a;
import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7971a {

    /* JADX INFO: renamed from: a */
    public static byte[] f38469a;

    /* JADX INFO: renamed from: a */
    public static synchronized byte[] m42753a() {
        byte[] bArr;
        try {
            byte[] bArr2 = f38469a;
            if (bArr2 == null || bArr2.length != 16) {
                f38469a = Base64.decode(new byte[]{77, 122, CommandCode.COMMAND_SEND_NOTIFY, 121, 77, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 120, 77, 68, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 107, CommandCode.COMMAND_RET_BIND, 87, 78, 49, 90, CommandCode.COMMAND_QUERY_QR_CODE, 108, 104, 89, 103, 61, 61}, 0);
            }
            bArr = f38469a;
        } catch (Throwable th2) {
            bArr = new byte[0];
            C7973c.m42769a(th2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m42755b(byte[] bArr, byte[] bArr2) {
        try {
            return C8158a.m43099a(bArr2, bArr);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42751a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(m42754a(m42753a(), Base64.decode(str, 0)));
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m42754a(byte[] bArr, byte[] bArr2) {
        try {
            return C8158a.m43103b(bArr2, bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42752a(byte[] bArr) {
        byte[] bArrM42755b;
        if (bArr != null) {
            try {
                if (bArr.length != 0 && (bArrM42755b = m42755b(m42753a(), bArr)) != null && bArrM42755b.length > 0) {
                    return Base64.encodeToString(bArrM42755b, 0);
                }
                return null;
            } catch (Throwable th2) {
                C7973c.m42769a(th2);
            }
        }
        return null;
    }
}

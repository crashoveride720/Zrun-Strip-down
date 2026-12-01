package com.baidu.mshield.p088b.p094f;

import android.util.Base64;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.sec.privacy.p232f.C7973c;
import com.baidu.xclient.gdid.C8158a;
import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.baidu.mshield.b.f.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4142a {

    /* JADX INFO: renamed from: a */
    public static byte[] f20681a;

    /* JADX INFO: renamed from: b */
    public static byte[] f20682b;

    /* JADX INFO: renamed from: c */
    public static byte[] f20683c;

    /* JADX INFO: renamed from: a */
    public static synchronized byte[] m18001a(int i10) {
        byte[] bArr;
        try {
            if (i10 == 16) {
                byte[] bArr2 = f20681a;
                if (bArr2 == null || bArr2.length != 16) {
                    f20681a = Base64.decode(new byte[]{77, 122, CommandCode.COMMAND_SEND_NOTIFY, 121, 77, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 120, 77, 68, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 107, CommandCode.COMMAND_RET_BIND, 87, 78, 49, 90, CommandCode.COMMAND_QUERY_QR_CODE, 108, 104, 89, 103, 61, 61}, 0);
                }
                bArr = f20681a;
            } else if (i10 != 24) {
                bArr = new byte[0];
            } else {
                byte[] bArr3 = f20682b;
                if (bArr3 == null || bArr3.length != 24) {
                    f20682b = Base64.decode(new byte[]{CommandCode.COMMAND_SEND_SOS_CONTACTS, 88, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_GET_NOTIFY_TYPE, 101, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 49, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SHAVE_SWITCH, 88, 104, 78, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 89, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 100, 79, 77, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_QUERY_QR_CODE, 104, 90, 90, 122, 48, 57, 10}, 0);
                }
                bArr = f20682b;
            }
        } catch (Throwable th2) {
            byte[] bArr4 = new byte[0];
            C7973c.m42769a(th2);
            bArr = bArr4;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m18003b(byte[] bArr, byte[] bArr2) {
        return m18005d(bArr2, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m18004c(byte[] bArr, byte[] bArr2) {
        try {
            return C8158a.m43103b(bArr2, bArr);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m18005d(byte[] bArr, byte[] bArr2) {
        try {
            return C8158a.m43099a(bArr2, bArr);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18002a(byte[] bArr, byte[] bArr2) {
        return m18004c(bArr2, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized byte[] m18000a() {
        byte[] bArr;
        try {
            byte[] bArr2 = f20683c;
            if (bArr2 == null || bArr2.length != 16) {
                f20683c = Base64.decode(new byte[]{78, 68, CommandCode.COMMAND_SEND_NOTIFY, 121, 77, 122, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 120, 78, 122, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 108, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_QUERY_QR_CODE, 78, 110, 90, 109, 108, 106, 89, 81, 61, 61, 10}, 0);
            }
            bArr = f20683c;
        } catch (Throwable th2) {
            bArr = new byte[0];
            C7973c.m42769a(th2);
        }
        return bArr;
    }
}

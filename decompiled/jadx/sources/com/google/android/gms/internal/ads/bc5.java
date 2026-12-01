package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class bc5 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m46913a(byte b10) {
        return b10 >= 0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m46914b(byte b10, byte b11, char[] cArr, int i10) throws ca5 {
        if (b10 < -62 || m46917e(b11)) {
            q75.m54621a("Protocol message had invalid UTF-8.");
        } else {
            cArr[i10] = (char) (((b10 & BTConstants.NOTIFY_TYPE_OTHER) << 6) | (b11 & 63));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m46915c(byte b10, byte b11, byte b12, char[] cArr, int i10) throws ca5 {
        if (!m46917e(b11)) {
            if (b10 != -32) {
                if (b10 != -19) {
                    if (!m46917e(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!m46917e(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                }
            } else if (b11 >= -96) {
                b10 = -32;
                if (b10 != -19) {
                    if (!m46917e(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!m46917e(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                }
            }
        }
        q75.m54621a("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m46916d(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws ca5 {
        if (m46917e(b11) || (((b10 << CommandCode.COMMAND_SET_PUSH_DIAL) + (b11 + CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO)) >> 30) != 0 || m46917e(b12) || m46917e(b13)) {
            q75.m54621a("Protocol message had invalid UTF-8.");
            return;
        }
        int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
        cArr[i10] = (char) ((i11 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m46917e(byte b10) {
        return b10 > -65;
    }
}

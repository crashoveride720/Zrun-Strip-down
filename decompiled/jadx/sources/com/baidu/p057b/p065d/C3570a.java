package com.baidu.p057b.p065d;

import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.baidu.b.d.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3570a {

    /* JADX INFO: renamed from: a */
    private static final byte[] f16427a = {CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 77, 78, 79, CommandCode.COMMAND_SEND_CONTACTS, 81, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 87, 88, 89, 90, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 117, 118, 119, 120, 121, 122, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_SEND_WEATHER, 47};

    /* JADX INFO: renamed from: a */
    public static byte[] m15452a(byte[] bArr, int i10) {
        byte b10;
        int i11;
        int i12 = (i10 / 4) * 3;
        if (i12 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i12];
        int i13 = i10;
        int i14 = 0;
        while (true) {
            byte b11 = bArr[i13 - 1];
            b10 = 10;
            if (b11 != 10 && b11 != 13 && b11 != 32 && b11 != 9) {
                if (b11 != 61) {
                    break;
                }
                i14++;
            }
            i13--;
        }
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i15 < i13) {
            byte b12 = bArr[i15];
            if (b12 != b10 && b12 != 13 && b12 != 32 && b12 != 9) {
                if (b12 >= 65 && b12 <= 90) {
                    i11 = b12 - 65;
                } else if (b12 >= 97 && b12 <= 122) {
                    i11 = b12 + CommandCode.COMMAND_TEST_RESPONSE;
                } else if (b12 >= 48 && b12 <= 57) {
                    i11 = b12 + 4;
                } else if (b12 == 43) {
                    i11 = 62;
                } else {
                    if (b12 != 47) {
                        return null;
                    }
                    i11 = 63;
                }
                i17 = ((byte) i11) | (i17 << 6);
                if (i18 % 4 == 3) {
                    bArr2[i16] = (byte) ((16711680 & i17) >> 16);
                    int i19 = i16 + 2;
                    bArr2[i16 + 1] = (byte) ((65280 & i17) >> 8);
                    i16 += 3;
                    bArr2[i19] = (byte) (i17 & 255);
                }
                i18++;
            }
            i15++;
            b10 = 10;
        }
        if (i14 > 0) {
            int i20 = i17 << (i14 * 6);
            int i21 = i16 + 1;
            bArr2[i16] = (byte) ((i20 & 16711680) >> 16);
            if (i14 == 1) {
                i16 += 2;
                bArr2[i21] = (byte) ((i20 & 65280) >> 8);
            } else {
                i16 = i21;
            }
        }
        byte[] bArr3 = new byte[i16];
        System.arraycopy(bArr2, 0, bArr3, 0, i16);
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15451a(byte[] bArr) {
        return m15452a(bArr, bArr.length);
    }
}

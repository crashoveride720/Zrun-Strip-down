package com.baidu.mapauto.auth.util;

import com.qix.library.command.CommandCode;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Base64Util {
    private static final byte[] MAP = {CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 77, 78, 79, CommandCode.COMMAND_SEND_CONTACTS, 81, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 87, 88, 89, 90, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 117, 118, 119, 120, 121, 122, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_SEND_WEATHER, 47};

    private Base64Util() {
    }

    public static byte[] decode(byte[] bArr, int i10) {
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

    public static String encode(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[(length / 76) + 3 + length];
        int length2 = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length2; i12 += 3) {
            byte[] bArr3 = MAP;
            bArr2[i10] = bArr3[(bArr[i12] & 255) >> 2];
            int i13 = i12 + 1;
            bArr2[i10 + 1] = bArr3[((bArr[i12] & 3) << 4) | ((bArr[i13] & 255) >> 4)];
            int i14 = i12 + 2;
            bArr2[i10 + 2] = bArr3[((bArr[i13] & 15) << 2) | ((bArr[i14] & 255) >> 6)];
            int i15 = i10 + 4;
            bArr2[i10 + 3] = bArr3[bArr[i14] & 63];
            if ((i15 - i11) % 76 != 0 || i15 == 0) {
                i10 = i15;
            } else {
                i10 += 5;
                bArr2[i15] = 10;
                i11++;
            }
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = MAP;
            bArr2[i10] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i10 + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i16 = i10 + 3;
            bArr2[i10 + 2] = 61;
            i10 += 4;
            bArr2[i16] = 61;
        } else if (length3 == 2) {
            byte[] bArr5 = MAP;
            bArr2[i10] = bArr5[(bArr[length2] & 255) >> 2];
            int i17 = (bArr[length2] & 3) << 4;
            int i18 = length2 + 1;
            bArr2[i10 + 1] = bArr5[((bArr[i18] & 255) >> 4) | i17];
            int i19 = i10 + 3;
            bArr2[i10 + 2] = bArr5[(bArr[i18] & 15) << 2];
            i10 += 4;
            bArr2[i19] = 61;
        }
        return new String(bArr2, 0, i10, str);
    }

    public static String encodeWithoutLineFeed(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[(length / 76) + 3 + length];
        int length2 = bArr.length - (bArr.length % 3);
        int i10 = 0;
        for (int i11 = 0; i11 < length2; i11 += 3) {
            byte[] bArr3 = MAP;
            bArr2[i10] = bArr3[(bArr[i11] & 255) >> 2];
            int i12 = i11 + 1;
            bArr2[i10 + 1] = bArr3[((bArr[i11] & 3) << 4) | ((bArr[i12] & 255) >> 4)];
            int i13 = i10 + 3;
            int i14 = i11 + 2;
            bArr2[i10 + 2] = bArr3[((bArr[i12] & 15) << 2) | ((bArr[i14] & 255) >> 6)];
            i10 += 4;
            bArr2[i13] = bArr3[bArr[i14] & 63];
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = MAP;
            bArr2[i10] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i10 + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i15 = i10 + 3;
            bArr2[i10 + 2] = 61;
            i10 += 4;
            bArr2[i15] = 61;
        } else if (length3 == 2) {
            byte[] bArr5 = MAP;
            bArr2[i10] = bArr5[(bArr[length2] & 255) >> 2];
            int i16 = (bArr[length2] & 3) << 4;
            int i17 = length2 + 1;
            bArr2[i10 + 1] = bArr5[((bArr[i17] & 255) >> 4) | i16];
            int i18 = i10 + 3;
            bArr2[i10 + 2] = bArr5[(bArr[i17] & 15) << 2];
            i10 += 4;
            bArr2[i18] = 61;
        }
        return new String(bArr2, 0, i10, str);
    }

    public static byte[] decode(byte[] bArr) {
        return decode(bArr, bArr.length);
    }
}

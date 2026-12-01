package org.bouncycastle.crypto.digests;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HarakaBase implements Digest {
    protected static final int DIGEST_SIZE = 32;

    /* JADX INFO: renamed from: S */
    private static final byte[][] f87833S = {new byte[]{99, 124, 119, 123, -14, 107, 111, CommandCode.COMMAND_RET_UPDATE_RESULT, 48, 1, 103, CommandCode.COMMAND_SEND_WEATHER, -2, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 118}, new byte[]{-54, CommandCode.COMMAND_CON_MUSIC, -55, 125, -6, 89, CommandCode.COMMAND_QUERY_QR_CODE, -16, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -44, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -100, -92, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_REQ_UPDATE}, new byte[]{CommandCode.COMMAND_TEST_SET_ADDRESS, -3, -109, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BS_DATA, 63, -9, -52, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -15, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_GeoInfo, 49, 21}, new byte[]{4, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_UPDATE_DATA, BTConstants.NOTIFY_TYPE_MEITUAN, -106, 5, -102, 7, 18, -128, -30, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 117}, new byte[]{9, CommandCode.COMMAND_CON_CALL, 44, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 110, 90, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_GET_CONTACTS, 59, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, 47, CommandCode.COMMAND_CON_UPGRADE}, new byte[]{CommandCode.COMMAND_SHAVE_SWITCH, -47, 0, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SET_REAL_SYNCH, -4, -79, 91, 106, -53, -66, 57, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 88, -49}, new byte[]{-48, -17, CommandCode.COMMAND_TEST_GET_FLASH, -5, CommandCode.COMMAND_GET_NOTIFY_STATE, 77, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SEND_STOCK_CONTENT, -7, 2, 127, CommandCode.COMMAND_SEND_CONTACTS, 60, -97, CommandCode.COMMAND_TEST_RESTART}, new byte[]{81, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_CON_AI_SCHEDULE, -110, -99, CommandCode.COMMAND_RET_BF_DATA, -11, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_SYNCH_STATE, 16, -1, -13, -46}, new byte[]{-51, 12, 19, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, -105, 68, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_TEST_UNTIED, 126, 61, 100, 93, 25, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO}, new byte[]{CommandCode.COMMAND_REQ_BIND, -127, 79, -36, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_SEND_NEWS_CONTENT, -18, CommandCode.COMMAND_TEST_REQUEST, 20, -34, 94, 11, -37}, new byte[]{CommandCode.COMMAND_RET_CHATAI, 50, 58, 10, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 6, CommandCode.COMMAND_RET_HR_DATA, 92, -62, -45, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_REQ_UNBIND, -111, -107, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 121}, new byte[]{-25, -56, CommandCode.COMMAND_RET_UA_DATA, 109, CommandCode.COMMAND_CON_INTERPRETATION, -43, 78, CommandCode.COMMAND_TEST_GET_MEMORY, 108, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -12, CommandCode.COMMAND_RET_AI_DIAL_INFO, 101, 122, CommandCode.COMMAND_TEST_GET_RAM, 8}, new byte[]{-70, 120, CommandCode.COMMAND_RET_PRESSURE_DATA, 46, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_RET_AI_DIAL_CMD, -35, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -67, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SET_BOOT_ANI}, new byte[]{CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 62, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 102, CommandCode.COMMAND_BIND_QR_CODE, 3, -10, 14, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SET_PAYMENT_INFO, 87, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_MARK}, new byte[]{CommandCode.COMMAND_RET_CHATAI_VSTREAM, -8, -104, 17, 105, -39, CommandCode.COMMAND_CON_AI_CONFIG, -108, -101, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -50, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_NAVIGATION}, new byte[]{CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_TEST_MOTOR, -119, 13, -65, -26, CommandCode.COMMAND_GET_NOTIFY_TYPE, 104, CommandCode.COMMAND_SEND_NOTIFY, -103, CommandCode.COMMAND_REQ_SPORT_DATA, 15, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_SEND_SOS_CONTACTS, -69, 22}};

    public static byte[] aesEnc(byte[] bArr, byte[] bArr2) {
        byte[] bArrMixColumns = mixColumns(shiftRows(subBytes(bArr)));
        xorReverse(bArrMixColumns, bArr2);
        return bArrMixColumns;
    }

    private static byte[] mixColumns(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i11 * 4;
            int i13 = i12 + 1;
            int i14 = i12 + 2;
            int i15 = i12 + 3;
            bArr2[i10] = (byte) ((((xTime(bArr[i12]) ^ xTime(bArr[i13])) ^ bArr[i13]) ^ bArr[i14]) ^ bArr[i15]);
            bArr2[i10 + 1] = (byte) ((((bArr[i12] ^ xTime(bArr[i13])) ^ xTime(bArr[i14])) ^ bArr[i14]) ^ bArr[i15]);
            int i16 = i10 + 3;
            bArr2[i10 + 2] = (byte) ((((bArr[i12] ^ bArr[i13]) ^ xTime(bArr[i14])) ^ xTime(bArr[i15])) ^ bArr[i15]);
            i10 += 4;
            bArr2[i16] = (byte) ((((xTime(bArr[i12]) ^ bArr[i12]) ^ bArr[i13]) ^ bArr[i14]) ^ xTime(bArr[i15]));
        }
        return bArr2;
    }

    public static byte sBox(byte b10) {
        return f87833S[(b10 & 255) >>> 4][b10 & 15];
    }

    public static byte[] shiftRows(byte[] bArr) {
        return new byte[]{bArr[0], bArr[5], bArr[10], bArr[15], bArr[4], bArr[9], bArr[14], bArr[3], bArr[8], bArr[13], bArr[2], bArr[7], bArr[12], bArr[1], bArr[6], bArr[11]};
    }

    public static byte[] subBytes(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        bArr2[0] = sBox(bArr[0]);
        bArr2[1] = sBox(bArr[1]);
        bArr2[2] = sBox(bArr[2]);
        bArr2[3] = sBox(bArr[3]);
        bArr2[4] = sBox(bArr[4]);
        bArr2[5] = sBox(bArr[5]);
        bArr2[6] = sBox(bArr[6]);
        bArr2[7] = sBox(bArr[7]);
        bArr2[8] = sBox(bArr[8]);
        bArr2[9] = sBox(bArr[9]);
        bArr2[10] = sBox(bArr[10]);
        bArr2[11] = sBox(bArr[11]);
        bArr2[12] = sBox(bArr[12]);
        bArr2[13] = sBox(bArr[13]);
        bArr2[14] = sBox(bArr[14]);
        bArr2[15] = sBox(bArr[15]);
        return bArr2;
    }

    public static byte xTime(byte b10) {
        int i10 = b10 >>> 7;
        int i11 = b10 << 1;
        if (i10 > 0) {
            i11 ^= 27;
        }
        return (byte) (i11 & 255);
    }

    public static byte[] xor(byte[] bArr, byte[] bArr2, int i10) {
        byte[] bArr3 = new byte[16];
        int i11 = 0;
        while (i11 < 16) {
            bArr3[i11] = (byte) (bArr2[i10] ^ bArr[i11]);
            i11++;
            i10++;
        }
        return bArr3;
    }

    public static void xorReverse(byte[] bArr, byte[] bArr2) {
        bArr[0] = (byte) (bArr[0] ^ bArr2[15]);
        bArr[1] = (byte) (bArr[1] ^ bArr2[14]);
        bArr[2] = (byte) (bArr[2] ^ bArr2[13]);
        bArr[3] = (byte) (bArr[3] ^ bArr2[12]);
        bArr[4] = (byte) (bArr[4] ^ bArr2[11]);
        bArr[5] = (byte) (bArr[5] ^ bArr2[10]);
        bArr[6] = (byte) (bArr[6] ^ bArr2[9]);
        bArr[7] = (byte) (bArr[7] ^ bArr2[8]);
        bArr[8] = (byte) (bArr2[7] ^ bArr[8]);
        bArr[9] = (byte) (bArr2[6] ^ bArr[9]);
        bArr[10] = (byte) (bArr2[5] ^ bArr[10]);
        bArr[11] = (byte) (bArr2[4] ^ bArr[11]);
        bArr[12] = (byte) (bArr2[3] ^ bArr[12]);
        bArr[13] = (byte) (bArr2[2] ^ bArr[13]);
        bArr[14] = (byte) (bArr2[1] ^ bArr[14]);
        bArr[15] = (byte) (bArr2[0] ^ bArr[15]);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }
}

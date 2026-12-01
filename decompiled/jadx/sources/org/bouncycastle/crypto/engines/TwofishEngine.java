package org.bouncycastle.crypto.engines;

import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public final class TwofishEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int GF256_FDBK = 361;
    private static final int GF256_FDBK_2 = 180;
    private static final int GF256_FDBK_4 = 90;
    private static final int INPUT_WHITEN = 0;
    private static final int MAX_KEY_BITS = 256;
    private static final int MAX_ROUNDS = 16;
    private static final int OUTPUT_WHITEN = 4;

    /* JADX INFO: renamed from: P */
    private static final byte[][] f88052P = {new byte[]{CommandCode.COMMAND_TEST_GET_MEMORY, 103, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_RET_AI_DIAL_CMD, 4, -3, CommandCode.COMMAND_TEST_GSENSOR, 118, -102, -110, -128, 120, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -35, -47, CommandCode.COMMAND_RET_BF_DATA, 13, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, -104, BTConstants.NOTIFY_TYPE_MEITUAN, -9, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 108, CommandCode.COMMAND_GET_NOTIFY_STATE, 117, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_OXYGEN_DATA, -6, 19, -108, CommandCode.COMMAND_BIND_QR_CODE, -14, -48, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 48, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_RET_SLEEP_DATA, 25, 91, 61, 89, -13, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_CON_MUSIC, 99, 1, CommandCode.COMMAND_CON_CALL, 46, -39, 81, -101, 124, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_TEST_RESTORE, -66, 22, 12, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_CON_AI_RECORD, 58, -11, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 44, CommandCode.COMMAND_RET_PRESSURE_DATA, 11, -69, 78, -119, 107, CommandCode.COMMAND_SHAVE_SWITCH, 106, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -15, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -26, -67, CommandCode.COMMAND_SEND_STOCK_CONTENT, -30, -12, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 102, -52, -107, 3, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -44, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SET_MENS_CYCLE, -5, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -49, -65, -70, CommandCode.COMMAND_RET_AI_DIAL_INFO, 119, 57, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_REQ_TEMP_TEST, -55, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -127, 121, 9, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_RET_HR_DATA, -51, -7, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_TEST_RESPONSE, 77, 68, 8, CommandCode.COMMAND_CONRQ_GeoInfo, -25, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 6, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -46, CommandCode.COMMAND_SEND_NOTIFY, 123, CommandCode.COMMAND_SET_TEST_MODE, 17, 49, -62, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_SET_REAL_SYNCH, -10, CommandCode.COMMAND_REQ_BIND, -1, -106, 92, -79, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_MARK, -100, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 95, -109, 10, -17, -111, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -18, CommandCode.COMMAND_REQ_SPORT_DATA, 79, CommandCode.COMMAND_CON_AI_SCHEDULE, 59, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_CON_SendFileSt, 109, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_REQ_ALARM_RING, 62, 105, 100, CommandCode.COMMAND_SEND_HEALTH_DETECT, -50, -53, 47, -4, -105, 5, 122, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 127, -43, 26, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 14, CommandCode.COMMAND_TEST_UNTIED, 90, CommandCode.COMMAND_RET_FIRMWA_DATA, 20, 63, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_CON_TRANSLATOR, 60, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 2, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_TEST_SET_MOTION_STATE, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_GET_SOS_MAX_COUNT, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_SET_BOOT_ANI, 125, 87, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_REQ_UPDATE_CON, -97, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 126, 21, CommandCode.COMMAND_RET_STEP_DATA, 18, 88, 7, -103, CommandCode.COMMAND_SET_ALIPAY_INFO, 110, CommandCode.COMMAND_SEND_CONTACTS, -34, 104, 101, PSSSigner.TRAILER_IMPLICIT, -37, -8, -56, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_SET_NOTIFY, -36, -2, 50, -92, -54, 16, CommandCode.COMMAND_RET_SYNCH_STATE, -16, -45, 93, 15, 0, 111, -99, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 94, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_RET_CHATAI}, new byte[]{117, -13, CommandCode.COMMAND_REQ_BADGE_INFO, -12, -37, 123, -5, -56, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -45, -26, 107, CommandCode.COMMAND_SEND_STOCK_CONTENT, 125, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_REQ_ALARM_RING, 50, CommandCode.COMMAND_SET_GeoInfo, -3, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -15, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 48, 15, -8, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_CON_SendFileSt, -6, 6, 63, 94, -70, CommandCode.COMMAND_TEST_GET_RAM, 91, CommandCode.COMMAND_SET_BOOT_ANI, 0, PSSSigner.TRAILER_IMPLICIT, -99, 109, CommandCode.COMMAND_RET_UPDATE, -79, 14, -128, 93, -46, -43, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_CON_UPGRADE, 7, 20, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_CON_NEW_AI_RECORD, 44, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_SEND_SOS_CONTACTS, -110, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_RET_BS_DATA, 81, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -67, 90, -4, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_REQ_UNBIND, -106, 108, CommandCode.COMMAND_GET_NOTIFY_TYPE, -9, 16, 124, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_CON_AI_RECORD, 19, -107, -100, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_SEND_NEWS_CONTENT, 59, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, -54, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_CON_MAPS, -53, 17, -48, -109, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SET_REAL_SYNCH, -1, -97, 119, CommandCode.COMMAND_RET_UPDATE_DATA, -52, 3, 111, 8, -65, CommandCode.COMMAND_SET_NOTIFY, -25, CommandCode.COMMAND_SEND_WEATHER, -30, 121, 12, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_SEND_NOTIFY, 58, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -102, -92, -105, 126, CommandCode.COMMAND_REQ_PICTURE_SIZE, 122, BTConstants.NOTIFY_TYPE_XMLY, 102, -108, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_SET_TEMP_DETECT, 61, -16, -34, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, 11, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_SET_PUSH_DIAL, -17, -47, CommandCode.COMMAND_SHAVE_SWITCH, 62, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_OXYGEN_DATA, 95, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 118, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -127, CommandCode.COMMAND_CON_TRANSLATOR, -18, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_REQ_UPDATE_CON, 26, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -39, CommandCode.COMMAND_RET_UPDATE_RESULT, 57, -103, -51, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 49, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 1, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_SLEEP_DATA, -35, BTConstants.NOTIFY_TYPE_OTHER, 78, CommandCode.COMMAND_REQ_SPORT_DATA, -7, CommandCode.COMMAND_BIND_QR_CODE, 79, -14, 101, CommandCode.COMMAND_CON_AI_CONFIG, 120, 92, 88, 25, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -104, 87, 103, 127, 5, 100, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 99, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -2, -11, CommandCode.COMMAND_TEST_SET_ADDRESS, 60, CommandCode.COMMAND_TEST_RESTORE, -50, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 104, 68, CommandCode.COMMAND_RET_CHATAI, 77, CommandCode.COMMAND_GET_NOTIFY_STATE, 105, CommandCode.COMMAND_REQ_DATA, 46, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 21, 89, CommandCode.COMMAND_TEST_RESTART, 10, CommandCode.COMMAND_MARK, 110, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, 106, -49, -36, CommandCode.COMMAND_RET_STEP_DATA, -55, CommandCode.COMMAND_REQ_UPDATE, -101, -119, -44, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 18, CommandCode.COMMAND_TEST_LOED, 13, CommandCode.COMMAND_GET_CONTACTS, -69, 2, 47, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_SEND_CONTACTS, 4, -10, -62, 22, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 9, -66, -111}};
    private static final int P_00 = 1;
    private static final int P_01 = 0;
    private static final int P_02 = 0;
    private static final int P_03 = 1;
    private static final int P_04 = 1;
    private static final int P_10 = 0;
    private static final int P_11 = 0;
    private static final int P_12 = 1;
    private static final int P_13 = 1;
    private static final int P_14 = 0;
    private static final int P_20 = 1;
    private static final int P_21 = 1;
    private static final int P_22 = 0;
    private static final int P_23 = 0;
    private static final int P_24 = 0;
    private static final int P_30 = 0;
    private static final int P_31 = 1;
    private static final int P_32 = 1;
    private static final int P_33 = 0;
    private static final int P_34 = 1;
    private static final int ROUNDS = 16;
    private static final int ROUND_SUBKEYS = 8;
    private static final int RS_GF_FDBK = 333;
    private static final int SK_BUMP = 16843009;
    private static final int SK_ROTL = 9;
    private static final int SK_STEP = 33686018;
    private static final int TOTAL_SUBKEYS = 40;
    private int[] gSBox;
    private int[] gSubKeys;
    private boolean encrypting = false;
    private int[] gMDS0 = new int[256];
    private int[] gMDS1 = new int[256];
    private int[] gMDS2 = new int[256];
    private int[] gMDS3 = new int[256];
    private int k64Cnt = 0;
    private byte[] workingKey = null;

    public TwofishEngine() {
        for (int i10 = 0; i10 < 256; i10++) {
            byte[][] bArr = f88052P;
            int i11 = bArr[0][i10] & 255;
            int iMx_X = Mx_X(i11) & 255;
            int iMx_Y = Mx_Y(i11) & 255;
            int i12 = bArr[1][i10] & 255;
            int[] iArr = {i11, i12};
            int[] iArr2 = {iMx_X, Mx_X(i12) & 255};
            int[] iArr3 = {iMx_Y, Mx_Y(i12) & 255};
            int[] iArr4 = this.gMDS0;
            int i13 = iArr[1] | (iArr2[1] << 8);
            int i14 = iArr3[1];
            iArr4[i10] = i13 | (i14 << 16) | (i14 << 24);
            int[] iArr5 = this.gMDS1;
            int i15 = iArr3[0];
            iArr5[i10] = i15 | (i15 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr6 = this.gMDS2;
            int i16 = iArr2[1];
            int i17 = iArr3[1];
            iArr6[i10] = (iArr[1] << 16) | i16 | (i17 << 8) | (i17 << 24);
            int[] iArr7 = this.gMDS3;
            int i18 = iArr2[0];
            iArr7[i10] = (iArr3[0] << 16) | (iArr[0] << 8) | i18 | (i18 << 24);
        }
    }

    private void Bits32ToBytes(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
    }

    private int BytesTo32Bits(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private int F32(int i10, int[] iArr) {
        int i11;
        int i12;
        int iM84751b0 = m84751b0(i10);
        int iM84752b1 = m84752b1(i10);
        int iM84753b2 = m84753b2(i10);
        int iM84754b3 = m84754b3(i10);
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = this.k64Cnt & 3;
        if (i17 != 0) {
            if (i17 != 1) {
                if (i17 != 2) {
                    if (i17 != 3) {
                        return 0;
                    }
                }
                int[] iArr2 = this.gMDS0;
                byte[][] bArr = f88052P;
                byte[] bArr2 = bArr[0];
                i11 = (iArr2[(bArr2[(bArr2[iM84751b0] & 255) ^ m84751b0(i14)] & 255) ^ m84751b0(i13)] ^ this.gMDS1[(bArr[0][(bArr[1][iM84752b1] & 255) ^ m84752b1(i14)] & 255) ^ m84752b1(i13)]) ^ this.gMDS2[(bArr[1][(bArr[0][iM84753b2] & 255) ^ m84753b2(i14)] & 255) ^ m84753b2(i13)];
                int[] iArr3 = this.gMDS3;
                byte[] bArr3 = bArr[1];
                i12 = iArr3[(bArr3[(bArr3[iM84754b3] & 255) ^ m84754b3(i14)] & 255) ^ m84754b3(i13)];
            } else {
                int[] iArr4 = this.gMDS0;
                byte[][] bArr4 = f88052P;
                i11 = (iArr4[(bArr4[0][iM84751b0] & 255) ^ m84751b0(i13)] ^ this.gMDS1[(bArr4[0][iM84752b1] & 255) ^ m84752b1(i13)]) ^ this.gMDS2[(bArr4[1][iM84753b2] & 255) ^ m84753b2(i13)];
                i12 = this.gMDS3[(bArr4[1][iM84754b3] & 255) ^ m84754b3(i13)];
            }
            return i12 ^ i11;
        }
        byte[][] bArr5 = f88052P;
        iM84751b0 = (bArr5[1][iM84751b0] & 255) ^ m84751b0(i16);
        iM84752b1 = (bArr5[0][iM84752b1] & 255) ^ m84752b1(i16);
        iM84753b2 = (bArr5[0][iM84753b2] & 255) ^ m84753b2(i16);
        iM84754b3 = (bArr5[1][iM84754b3] & 255) ^ m84754b3(i16);
        byte[][] bArr6 = f88052P;
        iM84751b0 = (bArr6[1][iM84751b0] & 255) ^ m84751b0(i15);
        iM84752b1 = (bArr6[1][iM84752b1] & 255) ^ m84752b1(i15);
        iM84753b2 = (bArr6[0][iM84753b2] & 255) ^ m84753b2(i15);
        iM84754b3 = (bArr6[0][iM84754b3] & 255) ^ m84754b3(i15);
        int[] iArr5 = this.gMDS0;
        byte[][] bArr7 = f88052P;
        byte[] bArr8 = bArr7[0];
        i11 = (iArr5[(bArr8[(bArr8[iM84751b0] & 255) ^ m84751b0(i14)] & 255) ^ m84751b0(i13)] ^ this.gMDS1[(bArr7[0][(bArr7[1][iM84752b1] & 255) ^ m84752b1(i14)] & 255) ^ m84752b1(i13)]) ^ this.gMDS2[(bArr7[1][(bArr7[0][iM84753b2] & 255) ^ m84753b2(i14)] & 255) ^ m84753b2(i13)];
        int[] iArr6 = this.gMDS3;
        byte[] bArr9 = bArr7[1];
        i12 = iArr6[(bArr9[(bArr9[iM84754b3] & 255) ^ m84754b3(i14)] & 255) ^ m84754b3(i13)];
        return i12 ^ i11;
    }

    private int Fe32_0(int i10) {
        int[] iArr = this.gSBox;
        return iArr[(((i10 >>> 24) & 255) * 2) + 513] ^ ((iArr[(i10 & 255) * 2] ^ iArr[(((i10 >>> 8) & 255) * 2) + 1]) ^ iArr[(((i10 >>> 16) & 255) * 2) + 512]);
    }

    private int Fe32_3(int i10) {
        int[] iArr = this.gSBox;
        return iArr[(((i10 >>> 16) & 255) * 2) + 513] ^ ((iArr[((i10 >>> 24) & 255) * 2] ^ iArr[((i10 & 255) * 2) + 1]) ^ iArr[(((i10 >>> 8) & 255) * 2) + 512]);
    }

    private int LFSR1(int i10) {
        return ((i10 & 1) != 0 ? GF256_FDBK_2 : 0) ^ (i10 >> 1);
    }

    private int LFSR2(int i10) {
        return ((i10 >> 2) ^ ((i10 & 2) != 0 ? GF256_FDBK_2 : 0)) ^ ((i10 & 1) != 0 ? GF256_FDBK_4 : 0);
    }

    private int Mx_X(int i10) {
        return i10 ^ LFSR2(i10);
    }

    private int Mx_Y(int i10) {
        return LFSR2(i10) ^ (LFSR1(i10) ^ i10);
    }

    private int RS_MDS_Encode(int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = RS_rem(i11);
        }
        int iRS_rem = i10 ^ i11;
        for (int i13 = 0; i13 < 4; i13++) {
            iRS_rem = RS_rem(iRS_rem);
        }
        return iRS_rem;
    }

    private int RS_rem(int i10) {
        int i11 = i10 >>> 24;
        int i12 = i11 & 255;
        int i13 = ((i12 << 1) ^ ((i11 & 128) != 0 ? RS_GF_FDBK : 0)) & 255;
        int i14 = ((i12 >>> 1) ^ ((i11 & 1) != 0 ? Command.CMD_SPORTS_INFO_STATUS_SYNC : 0)) ^ i13;
        return ((((i10 << 8) ^ (i14 << 24)) ^ (i13 << 16)) ^ (i14 << 8)) ^ i12;
    }

    /* JADX INFO: renamed from: b0 */
    private int m84751b0(int i10) {
        return i10 & 255;
    }

    /* JADX INFO: renamed from: b1 */
    private int m84752b1(int i10) {
        return (i10 >>> 8) & 255;
    }

    /* JADX INFO: renamed from: b2 */
    private int m84753b2(int i10) {
        return (i10 >>> 16) & 255;
    }

    /* JADX INFO: renamed from: b3 */
    private int m84754b3(int i10) {
        return (i10 >>> 24) & 255;
    }

    private void decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iBytesTo32Bits = BytesTo32Bits(bArr, i10) ^ this.gSubKeys[4];
        int iBytesTo32Bits2 = BytesTo32Bits(bArr, i10 + 4) ^ this.gSubKeys[5];
        int iBytesTo32Bits3 = BytesTo32Bits(bArr, i10 + 8) ^ this.gSubKeys[6];
        int iBytesTo32Bits4 = BytesTo32Bits(bArr, i10 + 12) ^ this.gSubKeys[7];
        int i12 = 39;
        for (int i13 = 0; i13 < 16; i13 += 2) {
            int iFe32_0 = Fe32_0(iBytesTo32Bits);
            int iFe32_3 = Fe32_3(iBytesTo32Bits2);
            int[] iArr = this.gSubKeys;
            int i14 = iBytesTo32Bits4 ^ (((iFe32_3 * 2) + iFe32_0) + iArr[i12]);
            iBytesTo32Bits3 = ((iBytesTo32Bits3 >>> 31) | (iBytesTo32Bits3 << 1)) ^ ((iFe32_0 + iFe32_3) + iArr[i12 - 1]);
            iBytesTo32Bits4 = (i14 << 31) | (i14 >>> 1);
            int iFe32_1 = Fe32_0(iBytesTo32Bits3);
            int iFe32_4 = Fe32_3(iBytesTo32Bits4);
            int[] iArr2 = this.gSubKeys;
            int i15 = i12 - 3;
            int i16 = iBytesTo32Bits2 ^ (((iFe32_4 * 2) + iFe32_1) + iArr2[i12 - 2]);
            i12 -= 4;
            iBytesTo32Bits = ((iBytesTo32Bits >>> 31) | (iBytesTo32Bits << 1)) ^ ((iFe32_1 + iFe32_4) + iArr2[i15]);
            iBytesTo32Bits2 = (i16 << 31) | (i16 >>> 1);
        }
        Bits32ToBytes(this.gSubKeys[0] ^ iBytesTo32Bits3, bArr2, i11);
        Bits32ToBytes(iBytesTo32Bits4 ^ this.gSubKeys[1], bArr2, i11 + 4);
        Bits32ToBytes(this.gSubKeys[2] ^ iBytesTo32Bits, bArr2, i11 + 8);
        Bits32ToBytes(this.gSubKeys[3] ^ iBytesTo32Bits2, bArr2, i11 + 12);
    }

    private void encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iBytesTo32Bits = BytesTo32Bits(bArr, i10) ^ this.gSubKeys[0];
        int iBytesTo32Bits2 = BytesTo32Bits(bArr, i10 + 4) ^ this.gSubKeys[1];
        int iBytesTo32Bits3 = BytesTo32Bits(bArr, i10 + 8) ^ this.gSubKeys[2];
        int iBytesTo32Bits4 = BytesTo32Bits(bArr, i10 + 12) ^ this.gSubKeys[3];
        int i12 = 8;
        for (int i13 = 0; i13 < 16; i13 += 2) {
            int iFe32_0 = Fe32_0(iBytesTo32Bits);
            int iFe32_3 = Fe32_3(iBytesTo32Bits2);
            int[] iArr = this.gSubKeys;
            int i14 = iBytesTo32Bits3 ^ ((iFe32_0 + iFe32_3) + iArr[i12]);
            iBytesTo32Bits3 = (i14 << 31) | (i14 >>> 1);
            iBytesTo32Bits4 = ((iBytesTo32Bits4 >>> 31) | (iBytesTo32Bits4 << 1)) ^ ((iFe32_0 + (iFe32_3 * 2)) + iArr[i12 + 1]);
            int iFe32_1 = Fe32_0(iBytesTo32Bits3);
            int iFe32_4 = Fe32_3(iBytesTo32Bits4);
            int[] iArr2 = this.gSubKeys;
            int i15 = i12 + 3;
            int i16 = iBytesTo32Bits ^ ((iFe32_1 + iFe32_4) + iArr2[i12 + 2]);
            iBytesTo32Bits = (i16 << 31) | (i16 >>> 1);
            i12 += 4;
            iBytesTo32Bits2 = ((iBytesTo32Bits2 >>> 31) | (iBytesTo32Bits2 << 1)) ^ ((iFe32_1 + (iFe32_4 * 2)) + iArr2[i15]);
        }
        Bits32ToBytes(this.gSubKeys[4] ^ iBytesTo32Bits3, bArr2, i11);
        Bits32ToBytes(iBytesTo32Bits4 ^ this.gSubKeys[5], bArr2, i11 + 4);
        Bits32ToBytes(this.gSubKeys[6] ^ iBytesTo32Bits, bArr2, i11 + 8);
        Bits32ToBytes(this.gSubKeys[7] ^ iBytesTo32Bits2, bArr2, i11 + 12);
    }

    private void setKey(byte[] bArr) {
        String str;
        int iM84751b0;
        int iM84752b1;
        int iM84753b2;
        int iM84754b3;
        int iM84753b3;
        int iM84752b2;
        int iM84751b1;
        int iM84754b4;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.gSubKeys = new int[40];
        int i10 = this.k64Cnt;
        if (i10 < 1) {
            str = "Key size less than 64 bits";
        } else {
            if (i10 <= 4) {
                for (int i11 = 0; i11 < this.k64Cnt; i11++) {
                    int i12 = i11 * 8;
                    iArr[i11] = BytesTo32Bits(bArr, i12);
                    int iBytesTo32Bits = BytesTo32Bits(bArr, i12 + 4);
                    iArr2[i11] = iBytesTo32Bits;
                    iArr3[(this.k64Cnt - 1) - i11] = RS_MDS_Encode(iArr[i11], iBytesTo32Bits);
                }
                for (int i13 = 0; i13 < 20; i13++) {
                    int i14 = SK_STEP * i13;
                    int iF32 = F32(i14, iArr);
                    int iF33 = F32(i14 + 16843009, iArr2);
                    int i15 = (iF33 >>> 24) | (iF33 << 8);
                    int i16 = iF32 + i15;
                    int[] iArr4 = this.gSubKeys;
                    int i17 = i13 * 2;
                    iArr4[i17] = i16;
                    int i18 = i16 + i15;
                    iArr4[i17 + 1] = (i18 << 9) | (i18 >>> 23);
                }
                int i19 = iArr3[0];
                int i20 = iArr3[1];
                int i21 = 2;
                int i22 = iArr3[2];
                int i23 = iArr3[3];
                this.gSBox = new int[1024];
                int i24 = 0;
                while (i24 < 256) {
                    int i25 = this.k64Cnt & 3;
                    if (i25 != 0) {
                        if (i25 == 1) {
                            int[] iArr5 = this.gSBox;
                            int i26 = i24 * 2;
                            int[] iArr6 = this.gMDS0;
                            byte[][] bArr2 = f88052P;
                            iArr5[i26] = iArr6[(bArr2[0][i24] & 255) ^ m84751b0(i19)];
                            this.gSBox[i26 + 1] = this.gMDS1[(bArr2[0][i24] & 255) ^ m84752b1(i19)];
                            this.gSBox[i26 + 512] = this.gMDS2[(bArr2[1][i24] & 255) ^ m84753b2(i19)];
                            this.gSBox[i26 + 513] = this.gMDS3[(bArr2[1][i24] & 255) ^ m84754b3(i19)];
                        } else if (i25 == i21) {
                            iM84754b4 = i24;
                            iM84751b1 = iM84754b4;
                            iM84752b2 = iM84751b1;
                            iM84753b3 = iM84752b2;
                            int[] iArr7 = this.gSBox;
                            int i27 = i24 * 2;
                            int[] iArr8 = this.gMDS0;
                            byte[][] bArr3 = f88052P;
                            byte[] bArr4 = bArr3[0];
                            iArr7[i27] = iArr8[(bArr4[(bArr4[iM84751b1] & 255) ^ m84751b0(i20)] & 255) ^ m84751b0(i19)];
                            this.gSBox[i27 + 1] = this.gMDS1[(bArr3[0][(bArr3[1][iM84752b2] & 255) ^ m84752b1(i20)] & 255) ^ m84752b1(i19)];
                            this.gSBox[i27 + 512] = this.gMDS2[(bArr3[1][(bArr3[0][iM84753b3] & 255) ^ m84753b2(i20)] & 255) ^ m84753b2(i19)];
                            int[] iArr9 = this.gMDS3;
                            byte[] bArr5 = bArr3[1];
                            this.gSBox[i27 + 513] = iArr9[(bArr5[(bArr5[iM84754b4] & 255) ^ m84754b3(i20)] & 255) ^ m84754b3(i19)];
                        } else if (i25 == 3) {
                            iM84754b3 = i24;
                            iM84751b0 = iM84754b3;
                            iM84752b1 = iM84751b0;
                            iM84753b2 = iM84752b1;
                        }
                        i24++;
                        i21 = 2;
                    } else {
                        byte[][] bArr6 = f88052P;
                        iM84751b0 = (bArr6[1][i24] & 255) ^ m84751b0(i23);
                        iM84752b1 = (bArr6[0][i24] & 255) ^ m84752b1(i23);
                        iM84753b2 = (bArr6[0][i24] & 255) ^ m84753b2(i23);
                        iM84754b3 = (bArr6[1][i24] & 255) ^ m84754b3(i23);
                    }
                    byte[][] bArr7 = f88052P;
                    iM84751b1 = (bArr7[1][iM84751b0] & 255) ^ m84751b0(i22);
                    iM84752b2 = (bArr7[1][iM84752b1] & 255) ^ m84752b1(i22);
                    iM84753b3 = (bArr7[0][iM84753b2] & 255) ^ m84753b2(i22);
                    iM84754b4 = (bArr7[0][iM84754b3] & 255) ^ m84754b3(i22);
                    int[] iArr10 = this.gSBox;
                    int i28 = i24 * 2;
                    int[] iArr11 = this.gMDS0;
                    byte[][] bArr8 = f88052P;
                    byte[] bArr9 = bArr8[0];
                    iArr10[i28] = iArr11[(bArr9[(bArr9[iM84751b1] & 255) ^ m84751b0(i20)] & 255) ^ m84751b0(i19)];
                    this.gSBox[i28 + 1] = this.gMDS1[(bArr8[0][(bArr8[1][iM84752b2] & 255) ^ m84752b1(i20)] & 255) ^ m84752b1(i19)];
                    this.gSBox[i28 + 512] = this.gMDS2[(bArr8[1][(bArr8[0][iM84753b3] & 255) ^ m84753b2(i20)] & 255) ^ m84753b2(i19)];
                    int[] iArr12 = this.gMDS3;
                    byte[] bArr10 = bArr8[1];
                    this.gSBox[i28 + 513] = iArr12[(bArr10[(bArr10[iM84754b4] & 255) ^ m84754b3(i20)] & 255) ^ m84754b3(i19)];
                    i24++;
                    i21 = 2;
                }
                return;
            }
            str = "Key size larger than 256 bits";
        }
        C16412h0.m82600a(str);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Twofish";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to Twofish init - ".concat(cipherParameters.getClass().getName()));
            return;
        }
        this.encrypting = z10;
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        this.workingKey = key;
        this.k64Cnt = key.length / 8;
        setKey(key);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.workingKey == null) {
            C18248r0.m88772a("Twofish not initialised");
            return 0;
        }
        if (i10 + 16 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + 16 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        if (this.encrypting) {
            encryptBlock(bArr, i10, bArr2, i11);
            return 16;
        }
        decryptBlock(bArr, i10, bArr2, i11);
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        byte[] bArr = this.workingKey;
        if (bArr != null) {
            setKey(bArr);
        }
    }
}

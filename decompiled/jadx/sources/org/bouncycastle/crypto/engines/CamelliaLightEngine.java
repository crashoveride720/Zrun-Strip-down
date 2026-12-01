package org.bouncycastle.crypto.engines;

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
public class CamelliaLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int MASK8 = 255;
    private boolean _keyis128;
    private boolean initialized;
    private static final int[] SIGMA = {-1600231809, 1003262091, -1233459112, 1286239154, -957401297, -380665154, 1426019237, -237801700, 283453434, -563598051, -1336506174, -1276722691};
    private static final byte[] SBOX1 = {CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_CON_MUSIC, 44, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_CON_MAPS, 87, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_AI_DIAL_INFO, 12, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_RET_SLEEP_DATA, -17, 107, -109, CommandCode.COMMAND_SEND_STOCK_CONTENT, 25, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 14, 79, 78, CommandCode.COMMAND_SET_TEMP_DETECT, 101, -110, -67, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_CON_AI_SCHEDULE, 124, CommandCode.COMMAND_RET_AI_DIAL_VTXT, BTConstants.NOTIFY_TYPE_OTHER, -50, 62, 48, -36, 95, 94, CommandCode.COMMAND_RET_UPDATE_RESULT, 11, 26, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 57, -54, -43, CommandCode.COMMAND_QUERY_QR_CODE, 93, 61, -39, 1, 90, CommandCode.COMMAND_REQ_ALARM_RING, 81, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 108, 77, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 13, -102, 102, -5, -52, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 18, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_SET_REAL_SYNCH, -16, -79, CommandCode.COMMAND_CON_UPGRADE, -103, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -53, -62, CommandCode.COMMAND_SET_ALIPAY_INFO, 126, 118, 5, 109, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_TEST_GET_MEMORY, 49, -47, BTConstants.NOTIFY_TYPE_XMLY, 4, CommandCode.COMMAND_SET_MENS_CYCLE, 20, 88, 58, CommandCode.COMMAND_RET_BIND, -34, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 17, CommandCode.COMMAND_SET_PUSH_DIAL, 50, 15, -100, 22, CommandCode.COMMAND_SHAVE_SWITCH, BTConstants.NOTIFY_TYPE_MEITUAN, -14, CommandCode.COMMAND_RET_STEP_DATA, -2, 68, -49, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 122, -111, CommandCode.COMMAND_RET_HR_DATA, 8, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_REQ_BIND, -4, 105, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_TEST_GET_FLASH, -48, CommandCode.COMMAND_SET_TEST_MODE, 125, CommandCode.COMMAND_TEST_MOTOR, -119, CommandCode.COMMAND_REQ_UNBIND, -105, CommandCode.COMMAND_SEND_SOS_CONTACTS, 91, CommandCode.COMMAND_SET_SPORT_MODE, -107, CommandCode.COMMAND_RET_CHATAI, -1, 100, -46, 16, CommandCode.COMMAND_REQ_UPDATE_CON, 0, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_TEST_GSENSOR, -9, 117, -37, CommandCode.COMMAND_SET_BOOT_ANI, 3, -26, CommandCode.COMMAND_REQ_PICTURE_SIZE, 9, 63, -35, -108, CommandCode.COMMAND_CON_SendFileSt, 92, CommandCode.COMMAND_CON_CALL, 2, -51, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 103, -10, -13, -99, 127, -65, -30, CommandCode.COMMAND_GET_CONTACTS, -101, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_RET_OXYGEN_DATA, -56, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_REQ_BADGE_INFO, 59, -127, -106, 111, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 19, -66, 99, 46, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 121, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_CON_AI_RECORD, -97, 110, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_REQ_DATA, -11, -7, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 47, -3, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 89, 120, -104, 6, 106, -25, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -70, -44, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_CON_INTERPRETATION, -6, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 7, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -8, -18, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 10, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_SEND_HEALTH_DETECT, 104, 60, CommandCode.COMMAND_RET_BF_DATA, -15, -92, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_RET_FIRMWA_DATA, -45, 123, -69, -55, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_RET_UPDATE, 21, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -12, 119, CommandCode.COMMAND_REP_BADGE_INFO, -128, CommandCode.COMMAND_MARK};
    private int[] subkey = new int[96];

    /* JADX INFO: renamed from: kw */
    private int[] f87986kw = new int[8];

    /* JADX INFO: renamed from: ke */
    private int[] f87985ke = new int[12];
    private int[] state = new int[4];

    private int bytes2int(byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = (i11 << 8) + (bArr[i12 + i10] & 255);
        }
        return i11;
    }

    private void camelliaF2(int[] iArr, int[] iArr2, int i10) {
        int i11 = iArr[0] ^ iArr2[i10];
        int iSbox4 = sbox4(i11 & 255) | (sbox3((i11 >>> 8) & 255) << 8) | (sbox2((i11 >>> 16) & 255) << 16);
        byte[] bArr = SBOX1;
        int i12 = ((bArr[(i11 >>> 24) & 255] & 255) << 24) | iSbox4;
        int i13 = iArr[1] ^ iArr2[i10 + 1];
        int iLeftRotate = leftRotate((sbox2((i13 >>> 24) & 255) << 24) | (bArr[i13 & 255] & 255) | (sbox4((i13 >>> 8) & 255) << 8) | (sbox3((i13 >>> 16) & 255) << 16), 8);
        int i14 = i12 ^ iLeftRotate;
        int iLeftRotate2 = leftRotate(iLeftRotate, 8) ^ i14;
        int iRightRotate = rightRotate(i14, 8) ^ iLeftRotate2;
        iArr[2] = (leftRotate(iLeftRotate2, 16) ^ iRightRotate) ^ iArr[2];
        iArr[3] = leftRotate(iRightRotate, 8) ^ iArr[3];
        int i15 = iArr[2] ^ iArr2[i10 + 2];
        int iSbox5 = ((bArr[(i15 >>> 24) & 255] & 255) << 24) | sbox4(i15 & 255) | (sbox3((i15 >>> 8) & 255) << 8) | (sbox2((i15 >>> 16) & 255) << 16);
        int i16 = iArr2[i10 + 3] ^ iArr[3];
        int iLeftRotate3 = leftRotate((sbox2((i16 >>> 24) & 255) << 24) | (bArr[i16 & 255] & 255) | (sbox4((i16 >>> 8) & 255) << 8) | (sbox3((i16 >>> 16) & 255) << 16), 8);
        int i17 = iSbox5 ^ iLeftRotate3;
        int iLeftRotate4 = leftRotate(iLeftRotate3, 8) ^ i17;
        int iRightRotate2 = rightRotate(i17, 8) ^ iLeftRotate4;
        iArr[0] = (leftRotate(iLeftRotate4, 16) ^ iRightRotate2) ^ iArr[0];
        iArr[1] = iArr[1] ^ leftRotate(iRightRotate2, 8);
    }

    private void camelliaFLs(int[] iArr, int[] iArr2, int i10) {
        int iLeftRotate = iArr[1] ^ leftRotate(iArr[0] & iArr2[i10], 1);
        iArr[1] = iLeftRotate;
        iArr[0] = (iLeftRotate | iArr2[i10 + 1]) ^ iArr[0];
        int i11 = iArr[2];
        int i12 = iArr2[i10 + 3];
        int i13 = iArr[3];
        int i14 = i11 ^ (i12 | i13);
        iArr[2] = i14;
        iArr[3] = leftRotate(iArr2[i10 + 2] & i14, 1) ^ i13;
    }

    private static void decroldq(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i12 + 2;
        int i14 = i11 + 1;
        int i15 = 32 - i10;
        iArr2[i13] = (iArr[i11] << i10) | (iArr[i14] >>> i15);
        int i16 = i12 + 3;
        int i17 = i11 + 2;
        iArr2[i16] = (iArr[i14] << i10) | (iArr[i17] >>> i15);
        int i18 = i11 + 3;
        iArr2[i12] = (iArr[i17] << i10) | (iArr[i18] >>> i15);
        int i19 = i12 + 1;
        iArr2[i19] = (iArr[i18] << i10) | (iArr[i11] >>> i15);
        iArr[i11] = iArr2[i13];
        iArr[i14] = iArr2[i16];
        iArr[i17] = iArr2[i12];
        iArr[i18] = iArr2[i19];
    }

    private static void decroldqo32(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i12 + 2;
        int i14 = i11 + 1;
        int i15 = i10 - 32;
        int i16 = i11 + 2;
        int i17 = 64 - i10;
        iArr2[i13] = (iArr[i14] << i15) | (iArr[i16] >>> i17);
        int i18 = i12 + 3;
        int i19 = i11 + 3;
        iArr2[i18] = (iArr[i16] << i15) | (iArr[i19] >>> i17);
        iArr2[i12] = (iArr[i19] << i15) | (iArr[i11] >>> i17);
        int i20 = i12 + 1;
        iArr2[i20] = (iArr[i14] >>> i17) | (iArr[i11] << i15);
        iArr[i11] = iArr2[i13];
        iArr[i14] = iArr2[i18];
        iArr[i16] = iArr2[i12];
        iArr[i19] = iArr2[i20];
    }

    private void int2bytes(int i10, byte[] bArr, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            bArr[(3 - i12) + i11] = (byte) i10;
            i10 >>>= 8;
        }
    }

    private byte lRot8(byte b10, int i10) {
        return (byte) (((b10 & 255) >>> (8 - i10)) | (b10 << i10));
    }

    private static int leftRotate(int i10, int i11) {
        return (i10 << i11) + (i10 >>> (32 - i11));
    }

    private int processBlock128(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.state;
            if (i12 >= 4) {
                camelliaF2(iArr, this.subkey, 0);
                camelliaF2(this.state, this.subkey, 4);
                camelliaF2(this.state, this.subkey, 8);
                camelliaFLs(this.state, this.f87985ke, 0);
                camelliaF2(this.state, this.subkey, 12);
                camelliaF2(this.state, this.subkey, 16);
                camelliaF2(this.state, this.subkey, 20);
                camelliaFLs(this.state, this.f87985ke, 4);
                camelliaF2(this.state, this.subkey, 24);
                camelliaF2(this.state, this.subkey, 28);
                camelliaF2(this.state, this.subkey, 32);
                int[] iArr2 = this.state;
                int i13 = iArr2[2];
                int[] iArr3 = this.f87986kw;
                int i14 = iArr3[4] ^ i13;
                iArr2[2] = i14;
                iArr2[3] = iArr2[3] ^ iArr3[5];
                iArr2[0] = iArr2[0] ^ iArr3[6];
                iArr2[1] = iArr3[7] ^ iArr2[1];
                int2bytes(i14, bArr2, i11);
                int2bytes(this.state[3], bArr2, i11 + 4);
                int2bytes(this.state[0], bArr2, i11 + 8);
                int2bytes(this.state[1], bArr2, i11 + 12);
                return 16;
            }
            iArr[i12] = bytes2int(bArr, (i12 * 4) + i10);
            int[] iArr4 = this.state;
            iArr4[i12] = iArr4[i12] ^ this.f87986kw[i12];
            i12++;
        }
    }

    private int processBlock192or256(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.state;
            if (i12 >= 4) {
                camelliaF2(iArr, this.subkey, 0);
                camelliaF2(this.state, this.subkey, 4);
                camelliaF2(this.state, this.subkey, 8);
                camelliaFLs(this.state, this.f87985ke, 0);
                camelliaF2(this.state, this.subkey, 12);
                camelliaF2(this.state, this.subkey, 16);
                camelliaF2(this.state, this.subkey, 20);
                camelliaFLs(this.state, this.f87985ke, 4);
                camelliaF2(this.state, this.subkey, 24);
                camelliaF2(this.state, this.subkey, 28);
                camelliaF2(this.state, this.subkey, 32);
                camelliaFLs(this.state, this.f87985ke, 8);
                camelliaF2(this.state, this.subkey, 36);
                camelliaF2(this.state, this.subkey, 40);
                camelliaF2(this.state, this.subkey, 44);
                int[] iArr2 = this.state;
                int i13 = iArr2[2];
                int[] iArr3 = this.f87986kw;
                int i14 = i13 ^ iArr3[4];
                iArr2[2] = i14;
                iArr2[3] = iArr2[3] ^ iArr3[5];
                iArr2[0] = iArr2[0] ^ iArr3[6];
                iArr2[1] = iArr3[7] ^ iArr2[1];
                int2bytes(i14, bArr2, i11);
                int2bytes(this.state[3], bArr2, i11 + 4);
                int2bytes(this.state[0], bArr2, i11 + 8);
                int2bytes(this.state[1], bArr2, i11 + 12);
                return 16;
            }
            iArr[i12] = bytes2int(bArr, (i12 * 4) + i10);
            int[] iArr4 = this.state;
            iArr4[i12] = iArr4[i12] ^ this.f87986kw[i12];
            i12++;
        }
    }

    private static int rightRotate(int i10, int i11) {
        return (i10 >>> i11) + (i10 << (32 - i11));
    }

    private static void roldq(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i11 + 1;
        int i14 = 32 - i10;
        iArr2[i12] = (iArr[i11] << i10) | (iArr[i13] >>> i14);
        int i15 = i12 + 1;
        int i16 = i11 + 2;
        iArr2[i15] = (iArr[i13] << i10) | (iArr[i16] >>> i14);
        int i17 = i12 + 2;
        int i18 = i11 + 3;
        iArr2[i17] = (iArr[i16] << i10) | (iArr[i18] >>> i14);
        int i19 = i12 + 3;
        iArr2[i19] = (iArr[i18] << i10) | (iArr[i11] >>> i14);
        iArr[i11] = iArr2[i12];
        iArr[i13] = iArr2[i15];
        iArr[i16] = iArr2[i17];
        iArr[i18] = iArr2[i19];
    }

    private static void roldqo32(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i11 + 1;
        int i14 = i10 - 32;
        int i15 = i11 + 2;
        int i16 = 64 - i10;
        iArr2[i12] = (iArr[i13] << i14) | (iArr[i15] >>> i16);
        int i17 = i12 + 1;
        int i18 = i11 + 3;
        iArr2[i17] = (iArr[i15] << i14) | (iArr[i18] >>> i16);
        int i19 = i12 + 2;
        iArr2[i19] = (iArr[i18] << i14) | (iArr[i11] >>> i16);
        int i20 = i12 + 3;
        iArr2[i20] = (iArr[i13] >>> i16) | (iArr[i11] << i14);
        iArr[i11] = iArr2[i12];
        iArr[i13] = iArr2[i17];
        iArr[i15] = iArr2[i19];
        iArr[i18] = iArr2[i20];
    }

    private int sbox2(int i10) {
        return lRot8(SBOX1[i10], 1) & 255;
    }

    private int sbox3(int i10) {
        return lRot8(SBOX1[i10], 7) & 255;
    }

    private int sbox4(int i10) {
        return SBOX1[lRot8((byte) i10, 1) & 255] & 255;
    }

    private void setKey(boolean z10, byte[] bArr) {
        int[] iArr = new int[8];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        int length = bArr.length;
        if (length != 16) {
            if (length == 24) {
                iArr[0] = bytes2int(bArr, 0);
                iArr[1] = bytes2int(bArr, 4);
                iArr[2] = bytes2int(bArr, 8);
                iArr[3] = bytes2int(bArr, 12);
                iArr[4] = bytes2int(bArr, 16);
                int iBytes2int = bytes2int(bArr, 20);
                iArr[5] = iBytes2int;
                iArr[6] = ~iArr[4];
                iArr[7] = ~iBytes2int;
            } else {
                if (length != 32) {
                    C16412h0.m82600a("key sizes are only 16/24/32 bytes.");
                    return;
                }
                iArr[0] = bytes2int(bArr, 0);
                iArr[1] = bytes2int(bArr, 4);
                iArr[2] = bytes2int(bArr, 8);
                iArr[3] = bytes2int(bArr, 12);
                iArr[4] = bytes2int(bArr, 16);
                iArr[5] = bytes2int(bArr, 20);
                iArr[6] = bytes2int(bArr, 24);
                iArr[7] = bytes2int(bArr, 28);
            }
            this._keyis128 = false;
        } else {
            this._keyis128 = true;
            iArr[0] = bytes2int(bArr, 0);
            iArr[1] = bytes2int(bArr, 4);
            iArr[2] = bytes2int(bArr, 8);
            iArr[3] = bytes2int(bArr, 12);
            iArr[7] = 0;
            iArr[6] = 0;
            iArr[5] = 0;
            iArr[4] = 0;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            iArr2[i10] = iArr[i10] ^ iArr[i10 + 4];
        }
        camelliaF2(iArr2, SIGMA, 0);
        for (int i11 = 0; i11 < 4; i11++) {
            iArr2[i11] = iArr2[i11] ^ iArr[i11];
        }
        camelliaF2(iArr2, SIGMA, 4);
        if (this._keyis128) {
            int[] iArr5 = this.f87986kw;
            if (z10) {
                iArr5[0] = iArr[0];
                iArr5[1] = iArr[1];
                iArr5[2] = iArr[2];
                iArr5[3] = iArr[3];
                roldq(15, iArr, 0, this.subkey, 4);
                roldq(30, iArr, 0, this.subkey, 12);
                roldq(15, iArr, 0, iArr4, 0);
                int[] iArr6 = this.subkey;
                iArr6[18] = iArr4[2];
                iArr6[19] = iArr4[3];
                roldq(17, iArr, 0, this.f87985ke, 4);
                roldq(17, iArr, 0, this.subkey, 24);
                roldq(17, iArr, 0, this.subkey, 32);
                int[] iArr7 = this.subkey;
                iArr7[0] = iArr2[0];
                iArr7[1] = iArr2[1];
                iArr7[2] = iArr2[2];
                iArr7[3] = iArr2[3];
                roldq(15, iArr2, 0, iArr7, 8);
                roldq(15, iArr2, 0, this.f87985ke, 0);
                roldq(15, iArr2, 0, iArr4, 0);
                int[] iArr8 = this.subkey;
                iArr8[16] = iArr4[0];
                iArr8[17] = iArr4[1];
                roldq(15, iArr2, 0, iArr8, 20);
                roldqo32(34, iArr2, 0, this.subkey, 28);
                roldq(17, iArr2, 0, this.f87986kw, 4);
                return;
            }
            iArr5[4] = iArr[0];
            iArr5[5] = iArr[1];
            iArr5[6] = iArr[2];
            iArr5[7] = iArr[3];
            decroldq(15, iArr, 0, this.subkey, 28);
            decroldq(30, iArr, 0, this.subkey, 20);
            decroldq(15, iArr, 0, iArr4, 0);
            int[] iArr9 = this.subkey;
            iArr9[16] = iArr4[0];
            iArr9[17] = iArr4[1];
            decroldq(17, iArr, 0, this.f87985ke, 0);
            decroldq(17, iArr, 0, this.subkey, 8);
            decroldq(17, iArr, 0, this.subkey, 0);
            int[] iArr10 = this.subkey;
            iArr10[34] = iArr2[0];
            iArr10[35] = iArr2[1];
            iArr10[32] = iArr2[2];
            iArr10[33] = iArr2[3];
            decroldq(15, iArr2, 0, iArr10, 24);
            decroldq(15, iArr2, 0, this.f87985ke, 4);
            decroldq(15, iArr2, 0, iArr4, 0);
            int[] iArr11 = this.subkey;
            iArr11[18] = iArr4[2];
            iArr11[19] = iArr4[3];
            decroldq(15, iArr2, 0, iArr11, 12);
            decroldqo32(34, iArr2, 0, this.subkey, 4);
            roldq(17, iArr2, 0, this.f87986kw, 0);
            return;
        }
        for (int i12 = 0; i12 < 4; i12++) {
            iArr3[i12] = iArr2[i12] ^ iArr[i12 + 4];
        }
        camelliaF2(iArr3, SIGMA, 8);
        int[] iArr12 = this.f87986kw;
        if (z10) {
            iArr12[0] = iArr[0];
            iArr12[1] = iArr[1];
            iArr12[2] = iArr[2];
            iArr12[3] = iArr[3];
            roldqo32(45, iArr, 0, this.subkey, 16);
            roldq(15, iArr, 0, this.f87985ke, 4);
            roldq(17, iArr, 0, this.subkey, 32);
            roldqo32(34, iArr, 0, this.subkey, 44);
            roldq(15, iArr, 4, this.subkey, 4);
            roldq(15, iArr, 4, this.f87985ke, 0);
            roldq(30, iArr, 4, this.subkey, 24);
            roldqo32(34, iArr, 4, this.subkey, 36);
            roldq(15, iArr2, 0, this.subkey, 8);
            roldq(30, iArr2, 0, this.subkey, 20);
            int[] iArr13 = this.f87985ke;
            iArr13[8] = iArr2[1];
            iArr13[9] = iArr2[2];
            iArr13[10] = iArr2[3];
            iArr13[11] = iArr2[0];
            roldqo32(49, iArr2, 0, this.subkey, 40);
            int[] iArr14 = this.subkey;
            iArr14[0] = iArr3[0];
            iArr14[1] = iArr3[1];
            iArr14[2] = iArr3[2];
            iArr14[3] = iArr3[3];
            roldq(30, iArr3, 0, iArr14, 12);
            roldq(30, iArr3, 0, this.subkey, 28);
            roldqo32(51, iArr3, 0, this.f87986kw, 4);
            return;
        }
        iArr12[4] = iArr[0];
        iArr12[5] = iArr[1];
        iArr12[6] = iArr[2];
        iArr12[7] = iArr[3];
        decroldqo32(45, iArr, 0, this.subkey, 28);
        decroldq(15, iArr, 0, this.f87985ke, 4);
        decroldq(17, iArr, 0, this.subkey, 12);
        decroldqo32(34, iArr, 0, this.subkey, 0);
        decroldq(15, iArr, 4, this.subkey, 40);
        decroldq(15, iArr, 4, this.f87985ke, 8);
        decroldq(30, iArr, 4, this.subkey, 20);
        decroldqo32(34, iArr, 4, this.subkey, 8);
        decroldq(15, iArr2, 0, this.subkey, 36);
        decroldq(30, iArr2, 0, this.subkey, 24);
        int[] iArr15 = this.f87985ke;
        iArr15[2] = iArr2[1];
        iArr15[3] = iArr2[2];
        iArr15[0] = iArr2[3];
        iArr15[1] = iArr2[0];
        decroldqo32(49, iArr2, 0, this.subkey, 4);
        int[] iArr16 = this.subkey;
        iArr16[46] = iArr3[0];
        iArr16[47] = iArr3[1];
        iArr16[44] = iArr3[2];
        iArr16[45] = iArr3[3];
        decroldq(30, iArr3, 0, iArr16, 32);
        decroldq(30, iArr3, 0, this.subkey, 16);
        roldqo32(51, iArr3, 0, this.f87986kw, 0);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Camellia";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("only simple KeyParameter expected.");
        } else {
            setKey(z10, ((KeyParameter) cipherParameters).getKey());
            this.initialized = true;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException {
        if (!this.initialized) {
            C18248r0.m88772a("Camellia is not initialized");
            return 0;
        }
        if (i10 + 16 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + 16 <= bArr2.length) {
            return this._keyis128 ? processBlock128(bArr, i10, bArr2, i11) : processBlock192or256(bArr, i10, bArr2, i11);
        }
        C17170a.m84760a("output buffer too short");
        return 0;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

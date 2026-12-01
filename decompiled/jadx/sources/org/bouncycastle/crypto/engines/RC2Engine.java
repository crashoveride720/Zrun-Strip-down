package org.bouncycastle.crypto.engines;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.RC2Parameters;
import org.bouncycastle.crypto.signers.PSSSigner;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class RC2Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 8;
    private static byte[] piTable = {-39, 120, -7, CommandCode.COMMAND_REQ_UPDATE_CON, 25, -35, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -3, 121, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_SET_GeoInfo, -99, CommandCode.COMMAND_REQ_BADGE_INFO, 126, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SEND_WEATHER, 118, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 100, CommandCode.COMMAND_CON_TRANSLATOR, 68, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -5, CommandCode.COMMAND_TEST_LOED, BTConstants.NOTIFY_TYPE_XMLY, -102, 89, -11, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, 79, 19, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SEND_STOCK_CONTENT, 109, CommandCode.COMMAND_CON_INTERPRETATION, 9, -127, 125, 50, -67, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_SET_ADDRESS, 123, 11, -16, -107, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, 92, 107, 78, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_REQ_ALARM_RING, 101, -109, -50, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_REQ_UPDATE, 20, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_CON_AI_RECORD, -15, -36, 18, 117, -54, BTConstants.NOTIFY_TYPE_OTHER, 59, -66, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -47, CommandCode.COMMAND_GET_NOTIFY_TYPE, 61, -44, 48, CommandCode.COMMAND_TEST_GSENSOR, 60, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_RET_OXYGEN_DATA, 111, -65, 14, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_SEND_NEWS_CONTENT, 105, 7, 87, CommandCode.COMMAND_RET_BATTERY_DATA, -14, CommandCode.COMMAND_SET_TEMP_DETECT, -101, PSSSigner.TRAILER_IMPLICIT, -108, CommandCode.COMMAND_GET_NOTIFY_STATE, 3, -8, 17, CommandCode.COMMAND_REP_BADGE_INFO, -10, CommandCode.COMMAND_CON_NEW_AI_RECORD, -17, 62, -25, 6, CommandCode.COMMAND_RET_UPDATE_DATA, -43, 47, -56, 102, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SET_MENS_CYCLE, 8, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_AI_DIAL_INFO, -34, -128, CommandCode.COMMAND_GET_CONTACTS, -18, -9, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_SET_PAYMENT_INFO, 77, 106, CommandCode.COMMAND_SEND_HEALTH_DETECT, -106, 26, -46, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 90, 21, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -97, -48, 94, 4, BTConstants.NOTIFY_TYPE_MEITUAN, -92, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -62, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_SEND_NOTIFY, 110, 15, 81, -53, -52, CommandCode.COMMAND_RET_HR_DATA, -111, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_TEST_MOTOR, -12, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 57, -103, 124, 58, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 122, -4, 2, CommandCode.COMMAND_RET_BS_DATA, 91, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -105, 49, CommandCode.COMMAND_REQ_SPORT_DATA, 93, -6, -104, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_SET_BOOT_ANI, -110, CommandCode.COMMAND_TEST_GET_RAM, 5, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_REQ_DATA, 16, 103, 108, -70, -55, -45, 0, -26, -49, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_MARK, CommandCode.COMMAND_TEST_RESTART, 44, 99, 22, 1, 63, 88, -30, -119, CommandCode.COMMAND_TEST_GET_MEMORY, 13, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_REQ_TEMP_TEST, -1, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -69, CommandCode.COMMAND_BIND_QR_CODE, 12, 95, CommandCode.COMMAND_TEST_RESPONSE, -79, -51, 46, CommandCode.COMMAND_RET_UPDATE_RESULT, -13, -37, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_TEST_RESTORE, -100, 119, 10, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_SET_REAL_SYNCH, 104, -2, 127, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3};
    private boolean encrypting;
    private int[] workingKey;

    private void decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iRotateWordLeft = ((bArr[i10 + 7] & 255) << 8) + (bArr[i10 + 6] & 255);
        int iRotateWordLeft2 = ((bArr[i10 + 5] & 255) << 8) + (bArr[i10 + 4] & 255);
        int iRotateWordLeft3 = ((bArr[i10 + 3] & 255) << 8) + (bArr[i10 + 2] & 255);
        int iRotateWordLeft4 = ((bArr[i10 + 1] & 255) << 8) + (bArr[i10] & 255);
        for (int i12 = 60; i12 >= 44; i12 -= 4) {
            iRotateWordLeft = rotateWordLeft(iRotateWordLeft, 11) - ((((~iRotateWordLeft2) & iRotateWordLeft4) + (iRotateWordLeft3 & iRotateWordLeft2)) + this.workingKey[i12 + 3]);
            iRotateWordLeft2 = rotateWordLeft(iRotateWordLeft2, 13) - ((((~iRotateWordLeft3) & iRotateWordLeft) + (iRotateWordLeft4 & iRotateWordLeft3)) + this.workingKey[i12 + 2]);
            iRotateWordLeft3 = rotateWordLeft(iRotateWordLeft3, 14) - ((((~iRotateWordLeft4) & iRotateWordLeft2) + (iRotateWordLeft & iRotateWordLeft4)) + this.workingKey[i12 + 1]);
            iRotateWordLeft4 = rotateWordLeft(iRotateWordLeft4, 15) - ((((~iRotateWordLeft) & iRotateWordLeft3) + (iRotateWordLeft2 & iRotateWordLeft)) + this.workingKey[i12]);
        }
        int[] iArr = this.workingKey;
        int iRotateWordLeft5 = iRotateWordLeft - iArr[iRotateWordLeft2 & 63];
        int iRotateWordLeft6 = iRotateWordLeft2 - iArr[iRotateWordLeft3 & 63];
        int iRotateWordLeft7 = iRotateWordLeft3 - iArr[iRotateWordLeft4 & 63];
        int iRotateWordLeft8 = iRotateWordLeft4 - iArr[iRotateWordLeft5 & 63];
        for (int i13 = 40; i13 >= 20; i13 -= 4) {
            iRotateWordLeft5 = rotateWordLeft(iRotateWordLeft5, 11) - ((((~iRotateWordLeft6) & iRotateWordLeft8) + (iRotateWordLeft7 & iRotateWordLeft6)) + this.workingKey[i13 + 3]);
            iRotateWordLeft6 = rotateWordLeft(iRotateWordLeft6, 13) - ((((~iRotateWordLeft7) & iRotateWordLeft5) + (iRotateWordLeft8 & iRotateWordLeft7)) + this.workingKey[i13 + 2]);
            iRotateWordLeft7 = rotateWordLeft(iRotateWordLeft7, 14) - ((((~iRotateWordLeft8) & iRotateWordLeft6) + (iRotateWordLeft5 & iRotateWordLeft8)) + this.workingKey[i13 + 1]);
            iRotateWordLeft8 = rotateWordLeft(iRotateWordLeft8, 15) - ((((~iRotateWordLeft5) & iRotateWordLeft7) + (iRotateWordLeft6 & iRotateWordLeft5)) + this.workingKey[i13]);
        }
        int[] iArr2 = this.workingKey;
        int iRotateWordLeft9 = iRotateWordLeft5 - iArr2[iRotateWordLeft6 & 63];
        int iRotateWordLeft10 = iRotateWordLeft6 - iArr2[iRotateWordLeft7 & 63];
        int iRotateWordLeft11 = iRotateWordLeft7 - iArr2[iRotateWordLeft8 & 63];
        int iRotateWordLeft12 = iRotateWordLeft8 - iArr2[iRotateWordLeft9 & 63];
        for (int i14 = 16; i14 >= 0; i14 -= 4) {
            iRotateWordLeft9 = rotateWordLeft(iRotateWordLeft9, 11) - ((((~iRotateWordLeft10) & iRotateWordLeft12) + (iRotateWordLeft11 & iRotateWordLeft10)) + this.workingKey[i14 + 3]);
            iRotateWordLeft10 = rotateWordLeft(iRotateWordLeft10, 13) - ((((~iRotateWordLeft11) & iRotateWordLeft9) + (iRotateWordLeft12 & iRotateWordLeft11)) + this.workingKey[i14 + 2]);
            iRotateWordLeft11 = rotateWordLeft(iRotateWordLeft11, 14) - ((((~iRotateWordLeft12) & iRotateWordLeft10) + (iRotateWordLeft9 & iRotateWordLeft12)) + this.workingKey[i14 + 1]);
            iRotateWordLeft12 = rotateWordLeft(iRotateWordLeft12, 15) - ((((~iRotateWordLeft9) & iRotateWordLeft11) + (iRotateWordLeft10 & iRotateWordLeft9)) + this.workingKey[i14]);
        }
        bArr2[i11] = (byte) iRotateWordLeft12;
        bArr2[i11 + 1] = (byte) (iRotateWordLeft12 >> 8);
        bArr2[i11 + 2] = (byte) iRotateWordLeft11;
        bArr2[i11 + 3] = (byte) (iRotateWordLeft11 >> 8);
        bArr2[i11 + 4] = (byte) iRotateWordLeft10;
        bArr2[i11 + 5] = (byte) (iRotateWordLeft10 >> 8);
        bArr2[i11 + 6] = (byte) iRotateWordLeft9;
        bArr2[i11 + 7] = (byte) (iRotateWordLeft9 >> 8);
    }

    private void encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr;
        int[] iArr2;
        int iRotateWordLeft = ((bArr[i10 + 7] & 255) << 8) + (bArr[i10 + 6] & 255);
        int iRotateWordLeft2 = ((bArr[i10 + 5] & 255) << 8) + (bArr[i10 + 4] & 255);
        int iRotateWordLeft3 = ((bArr[i10 + 3] & 255) << 8) + (bArr[i10 + 2] & 255);
        int iRotateWordLeft4 = ((bArr[i10 + 1] & 255) << 8) + (bArr[i10] & 255);
        int i12 = 0;
        while (true) {
            iArr = this.workingKey;
            if (i12 > 16) {
                break;
            }
            iRotateWordLeft4 = rotateWordLeft(iRotateWordLeft4 + ((~iRotateWordLeft) & iRotateWordLeft3) + (iRotateWordLeft2 & iRotateWordLeft) + iArr[i12], 1);
            iRotateWordLeft3 = rotateWordLeft(iRotateWordLeft3 + ((~iRotateWordLeft4) & iRotateWordLeft2) + (iRotateWordLeft & iRotateWordLeft4) + this.workingKey[i12 + 1], 2);
            iRotateWordLeft2 = rotateWordLeft(iRotateWordLeft2 + ((~iRotateWordLeft3) & iRotateWordLeft) + (iRotateWordLeft4 & iRotateWordLeft3) + this.workingKey[i12 + 2], 3);
            iRotateWordLeft = rotateWordLeft(iRotateWordLeft + ((~iRotateWordLeft2) & iRotateWordLeft4) + (iRotateWordLeft3 & iRotateWordLeft2) + this.workingKey[i12 + 3], 5);
            i12 += 4;
        }
        int iRotateWordLeft5 = iRotateWordLeft4 + iArr[iRotateWordLeft & 63];
        int iRotateWordLeft6 = iRotateWordLeft3 + iArr[iRotateWordLeft5 & 63];
        int iRotateWordLeft7 = iRotateWordLeft2 + iArr[iRotateWordLeft6 & 63];
        int iRotateWordLeft8 = iRotateWordLeft + iArr[iRotateWordLeft7 & 63];
        int i13 = 20;
        while (true) {
            iArr2 = this.workingKey;
            if (i13 > 40) {
                break;
            }
            iRotateWordLeft5 = rotateWordLeft(iRotateWordLeft5 + ((~iRotateWordLeft8) & iRotateWordLeft6) + (iRotateWordLeft7 & iRotateWordLeft8) + iArr2[i13], 1);
            iRotateWordLeft6 = rotateWordLeft(iRotateWordLeft6 + ((~iRotateWordLeft5) & iRotateWordLeft7) + (iRotateWordLeft8 & iRotateWordLeft5) + this.workingKey[i13 + 1], 2);
            iRotateWordLeft7 = rotateWordLeft(iRotateWordLeft7 + ((~iRotateWordLeft6) & iRotateWordLeft8) + (iRotateWordLeft5 & iRotateWordLeft6) + this.workingKey[i13 + 2], 3);
            iRotateWordLeft8 = rotateWordLeft(iRotateWordLeft8 + ((~iRotateWordLeft7) & iRotateWordLeft5) + (iRotateWordLeft6 & iRotateWordLeft7) + this.workingKey[i13 + 3], 5);
            i13 += 4;
        }
        int iRotateWordLeft9 = iRotateWordLeft5 + iArr2[iRotateWordLeft8 & 63];
        int iRotateWordLeft10 = iRotateWordLeft6 + iArr2[iRotateWordLeft9 & 63];
        int iRotateWordLeft11 = iRotateWordLeft7 + iArr2[iRotateWordLeft10 & 63];
        int iRotateWordLeft12 = iRotateWordLeft8 + iArr2[iRotateWordLeft11 & 63];
        for (int i14 = 44; i14 < 64; i14 += 4) {
            iRotateWordLeft9 = rotateWordLeft(iRotateWordLeft9 + ((~iRotateWordLeft12) & iRotateWordLeft10) + (iRotateWordLeft11 & iRotateWordLeft12) + this.workingKey[i14], 1);
            iRotateWordLeft10 = rotateWordLeft(iRotateWordLeft10 + ((~iRotateWordLeft9) & iRotateWordLeft11) + (iRotateWordLeft12 & iRotateWordLeft9) + this.workingKey[i14 + 1], 2);
            iRotateWordLeft11 = rotateWordLeft(iRotateWordLeft11 + ((~iRotateWordLeft10) & iRotateWordLeft12) + (iRotateWordLeft9 & iRotateWordLeft10) + this.workingKey[i14 + 2], 3);
            iRotateWordLeft12 = rotateWordLeft(iRotateWordLeft12 + ((~iRotateWordLeft11) & iRotateWordLeft9) + (iRotateWordLeft10 & iRotateWordLeft11) + this.workingKey[i14 + 3], 5);
        }
        bArr2[i11] = (byte) iRotateWordLeft9;
        bArr2[i11 + 1] = (byte) (iRotateWordLeft9 >> 8);
        bArr2[i11 + 2] = (byte) iRotateWordLeft10;
        bArr2[i11 + 3] = (byte) (iRotateWordLeft10 >> 8);
        bArr2[i11 + 4] = (byte) iRotateWordLeft11;
        bArr2[i11 + 5] = (byte) (iRotateWordLeft11 >> 8);
        bArr2[i11 + 6] = (byte) iRotateWordLeft12;
        bArr2[i11 + 7] = (byte) (iRotateWordLeft12 >> 8);
    }

    private int[] generateWorkingKey(byte[] bArr, int i10) {
        int[] iArr = new int[128];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        int length = bArr.length;
        if (length < 128) {
            int i12 = iArr[length - 1];
            int i13 = 0;
            while (true) {
                int i14 = i13 + 1;
                i12 = piTable[(i12 + iArr[i13]) & 255] & 255;
                int i15 = length + 1;
                iArr[length] = i12;
                if (i15 >= 128) {
                    break;
                }
                length = i15;
                i13 = i14;
            }
        }
        int i16 = (i10 + 7) >> 3;
        int i17 = 128 - i16;
        int i18 = piTable[(255 >> ((-i10) & 7)) & iArr[i17]] & 255;
        iArr[i17] = i18;
        for (int i19 = 127 - i16; i19 >= 0; i19--) {
            i18 = piTable[i18 ^ iArr[i19 + i16]] & 255;
            iArr[i19] = i18;
        }
        int[] iArr2 = new int[64];
        for (int i20 = 0; i20 != 64; i20++) {
            int i21 = i20 * 2;
            iArr2[i20] = iArr[i21] + (iArr[i21 + 1] << 8);
        }
        return iArr2;
    }

    private int rotateWordLeft(int i10, int i11) {
        int i12 = i10 & 65535;
        return (i12 >> (16 - i11)) | (i12 << i11);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "RC2";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        this.encrypting = z10;
        if (cipherParameters instanceof RC2Parameters) {
            RC2Parameters rC2Parameters = (RC2Parameters) cipherParameters;
            this.workingKey = generateWorkingKey(rC2Parameters.getKey(), rC2Parameters.getEffectiveKeyBits());
        } else if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to RC2 init - ".concat(cipherParameters.getClass().getName()));
        } else {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            this.workingKey = generateWorkingKey(key, key.length * 8);
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public final int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.workingKey == null) {
            C18248r0.m88772a("RC2 engine not initialised");
            return 0;
        }
        if (i10 + 8 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + 8 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        if (this.encrypting) {
            encryptBlock(bArr, i10, bArr2, i11);
            return 8;
        }
        decryptBlock(bArr, i10, bArr2, i11);
        return 8;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

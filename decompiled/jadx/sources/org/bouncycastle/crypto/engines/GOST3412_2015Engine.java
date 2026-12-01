package org.bouncycastle.crypto.engines;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3412_2015Engine implements BlockCipher {
    protected static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: PI */
    private static final byte[] f88005PI = {-4, -18, -35, 17, -49, 110, 49, 22, -5, CommandCode.COMMAND_REQ_UPDATE_CON, -6, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_UPDATE_RESULT, 4, 77, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 119, -16, -37, -109, 46, -103, -70, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_RET_BS_DATA, -15, -69, 20, -51, 95, CommandCode.COMMAND_RET_UPDATE, -7, BTConstants.NOTIFY_TYPE_MEITUAN, 101, 90, -30, 92, -17, CommandCode.COMMAND_RET_SYNCH_STATE, -127, CommandCode.COMMAND_SET_PUSH_DIAL, 60, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 1, CommandCode.COMMAND_CON_AI_CONFIG, 79, 5, CommandCode.COMMAND_CON_UPGRADE, 2, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_CHATAI_OPST, 106, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_SET_TEST_MODE, 6, 11, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -104, 127, -44, -45, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_SET_ALIPAY_INFO, 44, 81, CommandCode.COMMAND_RET_AI_DIAL_INFO, -56, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -14, CommandCode.COMMAND_SEND_HEALTH_DETECT, 104, CommandCode.COMMAND_TEST_LOED, -3, 58, -50, -52, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 14, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 8, 12, 118, 18, -65, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 19, CommandCode.COMMAND_QUERY_QR_CODE, -100, CommandCode.COMMAND_TEST_SET_ADDRESS, 93, CommandCode.COMMAND_CON_SendFileSt, 21, CommandCode.COMMAND_TEST_MOTOR, -106, CommandCode.COMMAND_REQ_DATA, 16, 123, -102, CommandCode.COMMAND_REP_BADGE_INFO, -13, -111, 120, 111, -99, CommandCode.COMMAND_MARK, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -79, 50, 117, 25, 61, -1, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_SET_BOOT_ANI, 126, 109, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_REQ_BADGE_INFO, -128, CommandCode.COMMAND_RET_UPDATE_DATA, -67, 13, 87, CommandCode.COMMAND_SEND_NAVIGATION, -11, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_GET_MEMORY, 62, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_GET_NOTIFY_STATE, -55, CommandCode.COMMAND_SET_MENS_CYCLE, 121, CommandCode.COMMAND_REQ_ALARM_RING, -10, 124, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_TEST_RESPONSE, 3, CommandCode.COMMAND_RET_CHATAI, 15, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -34, 122, -108, CommandCode.COMMAND_TEST_SET_MOTION_STATE, PSSSigner.TRAILER_IMPLICIT, -36, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_CONTACTS, 78, CommandCode.COMMAND_REQ_TEMP_TEST, 10, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_TEST_UNTIED, -105, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SET_SPORT_MODE, 0, CommandCode.COMMAND_REQ_UNBIND, 68, 26, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_CON_MUSIC, 100, -97, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, -110, CommandCode.COMMAND_RET_BATTERY_DATA, 94, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 47, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_TEST_RESTORE, 125, 105, -43, -107, 59, 7, 88, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_SET_TEMP_DETECT, -9, 48, CommandCode.COMMAND_RET_UA_DATA, 107, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_CON_TRANSLATOR, -39, -25, -119, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 63, -8, -2, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_CON_NEW_AI_RECORD, -54, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 103, -92, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SEND_WEATHER, 9, 91, -53, -101, CommandCode.COMMAND_RET_PRESSURE_DATA, -48, -66, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 108, CommandCode.COMMAND_GET_CONTACTS, 89, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -46, -26, -12, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REQ_UPDATE, -47, 102, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -62, 57, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 99, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA};
    private static final byte[] inversePI = {CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_REQ_SPORT_DATA, 50, CommandCode.COMMAND_CON_AI_SCHEDULE, 14, 48, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_SEND_SOS_CONTACTS, -26, CommandCode.COMMAND_MARK, 57, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 126, CommandCode.COMMAND_GET_CONTACTS, -111, 100, 3, 87, 90, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_REQ_BIND, 7, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_TEST_RESTART, -47, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_REQ_BADGE_INFO, -92, 63, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_CON_INTERPRETATION, 12, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -102, 99, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 21, CommandCode.COMMAND_TEST_SET_ADDRESS, -56, 6, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, -99, CommandCode.COMMAND_SEND_NOTIFY, 117, 25, -55, CommandCode.COMMAND_TEST_GET_FLASH, -4, 77, -65, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_CON_UPGRADE, -43, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_UNTIED, -79, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 91, CommandCode.COMMAND_SEND_NEWS_CONTENT, -45, -97, -3, -44, 15, -100, 47, -101, CommandCode.COMMAND_GET_NOTIFY_STATE, -17, -39, 121, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_SHAVE_SWITCH, 127, CommandCode.COMMAND_RET_UPDATE, -16, CommandCode.COMMAND_RET_SLEEP_DATA, -25, CommandCode.COMMAND_RET_PRESSURE_DATA, 94, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_TEST_CLOSE, -2, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_RET_STEP_DATA, -7, -30, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_SET_PAYMENT_INFO, -54, -18, 120, 5, 107, 81, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 89, CommandCode.COMMAND_TEST_GSENSOR, -14, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 17, 106, -119, -108, 101, CommandCode.COMMAND_CON_AI_RECORD, -69, 119, 60, 123, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -46, 49, -34, CommandCode.COMMAND_REQ_UPDATE_CON, 95, -52, -49, 118, 44, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_SET_GeoInfo, 46, CommandCode.COMMAND_RET_BS_DATA, -37, 105, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, 20, -107, -66, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_TEST_MOTOR, 59, 22, 102, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 92, 108, 109, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_SEND_CHATAI_OPST, -70, -15, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_REQ_TEMP_TEST, -6, -106, 111, 110, -62, -10, CommandCode.COMMAND_SEND_CONTACTS, -1, 93, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_CON_AI_CONFIG, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -105, 125, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 88, -9, BTConstants.NOTIFY_TYPE_OTHER, -5, 124, 9, 13, 122, 103, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_CON_SendFileSt, -36, CommandCode.COMMAND_RET_AI_DIAL_CMD, 79, CommandCode.COMMAND_SET_TEMP_DETECT, 78, 4, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -8, -13, 62, 61, -67, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_CON_TRANSLATOR, -35, -51, 11, 19, -104, 2, -109, -128, CommandCode.COMMAND_CON_NEW_AI_RECORD, -48, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_SET_ALIPAY_INFO, -53, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -12, -50, -103, 16, 68, CommandCode.COMMAND_SET_NOTIFY, -110, 58, 1, CommandCode.COMMAND_RET_OXYGEN_DATA, 18, 26, CommandCode.COMMAND_BIND_QR_CODE, 104, -11, -127, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_SET_REAL_SYNCH, 10, 8, 0, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE};
    private boolean forEncryption;
    private final byte[] lFactors = {-108, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_CON_MAPS, 16, -62, CommandCode.COMMAND_REQ_UPDATE, 1, -5, 1, CommandCode.COMMAND_REQ_UPDATE, -62, 16, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SET_REAL_SYNCH, -108, 1};
    private int KEY_LENGTH = 32;
    private int SUB_LENGTH = 32 / 2;
    private byte[][] subKeys = null;
    private byte[][] _gf_mul = init_gf256_mul_table();

    /* JADX INFO: renamed from: C */
    private void m84727C(byte[] bArr, int i10) {
        Arrays.clear(bArr);
        bArr[15] = (byte) i10;
        m84729L(bArr);
    }

    /* JADX INFO: renamed from: F */
    private void m84728F(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrLSX = LSX(bArr, bArr2);
        m84732X(bArrLSX, bArr3);
        System.arraycopy(bArr2, 0, bArr3, 0, this.SUB_LENGTH);
        System.arraycopy(bArrLSX, 0, bArr2, 0, this.SUB_LENGTH);
    }

    private void GOST3412_2015Func(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[][] bArr3;
        byte[][] bArr4;
        byte[] bArrCopyOf = new byte[16];
        System.arraycopy(bArr, i10, bArrCopyOf, 0, 16);
        int i12 = 9;
        if (this.forEncryption) {
            int i13 = 0;
            while (true) {
                bArr4 = this.subKeys;
                if (i13 >= 9) {
                    break;
                }
                bArrCopyOf = Arrays.copyOf(LSX(bArr4[i13], bArrCopyOf), 16);
                i13++;
            }
            m84732X(bArrCopyOf, bArr4[9]);
        } else {
            while (true) {
                bArr3 = this.subKeys;
                if (i12 <= 0) {
                    break;
                }
                bArrCopyOf = Arrays.copyOf(XSL(bArr3[i12], bArrCopyOf), 16);
                i12--;
            }
            m84732X(bArrCopyOf, bArr3[0]);
        }
        System.arraycopy(bArrCopyOf, 0, bArr2, i11, 16);
    }

    /* JADX INFO: renamed from: L */
    private void m84729L(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            m84730R(bArr);
        }
    }

    private byte[] LSX(byte[] bArr, byte[] bArr2) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        m84732X(bArrCopyOf, bArr2);
        m84731S(bArrCopyOf);
        m84729L(bArrCopyOf);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: R */
    private void m84730R(byte[] bArr) {
        byte bM84733l = m84733l(bArr);
        System.arraycopy(bArr, 0, bArr, 1, 15);
        bArr[0] = bM84733l;
    }

    /* JADX INFO: renamed from: S */
    private void m84731S(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = f88005PI[unsignedByte(bArr[i10])];
        }
    }

    /* JADX INFO: renamed from: X */
    private void m84732X(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    private byte[] XSL(byte[] bArr, byte[] bArr2) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        m84732X(bArrCopyOf, bArr2);
        inverseL(bArrCopyOf);
        inverseS(bArrCopyOf);
        return bArrCopyOf;
    }

    private void generateSubKeys(byte[] bArr) {
        int i10;
        if (bArr.length != this.KEY_LENGTH) {
            C16412h0.m82600a("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
            return;
        }
        this.subKeys = new byte[10][];
        for (int i11 = 0; i11 < 10; i11++) {
            this.subKeys[i11] = new byte[this.SUB_LENGTH];
        }
        int i12 = this.SUB_LENGTH;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[i12];
        int i13 = 0;
        while (true) {
            i10 = this.SUB_LENGTH;
            if (i13 >= i10) {
                break;
            }
            byte[][] bArr4 = this.subKeys;
            byte[] bArr5 = bArr4[0];
            byte b10 = bArr[i13];
            bArr2[i13] = b10;
            bArr5[i13] = b10;
            byte[] bArr6 = bArr4[1];
            byte b11 = bArr[i10 + i13];
            bArr3[i13] = b11;
            bArr6[i13] = b11;
            i13++;
        }
        byte[] bArr7 = new byte[i10];
        for (int i14 = 1; i14 < 5; i14++) {
            for (int i15 = 1; i15 <= 8; i15++) {
                m84727C(bArr7, ((i14 - 1) * 8) + i15);
                m84728F(bArr7, bArr2, bArr3);
            }
            int i16 = i14 * 2;
            System.arraycopy(bArr2, 0, this.subKeys[i16], 0, this.SUB_LENGTH);
            System.arraycopy(bArr3, 0, this.subKeys[i16 + 1], 0, this.SUB_LENGTH);
        }
    }

    private static byte[][] init_gf256_mul_table() {
        byte[][] bArr = new byte[256][];
        for (int i10 = 0; i10 < 256; i10++) {
            bArr[i10] = new byte[256];
            for (int i11 = 0; i11 < 256; i11++) {
                bArr[i10][i11] = kuz_mul_gf256_slow((byte) i10, (byte) i11);
            }
        }
        return bArr;
    }

    private void inverseL(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            inverseR(bArr);
        }
    }

    private void inverseR(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 1, bArr2, 0, 15);
        bArr2[15] = bArr[0];
        byte bM84733l = m84733l(bArr2);
        System.arraycopy(bArr, 1, bArr, 0, 15);
        bArr[15] = bM84733l;
    }

    private void inverseS(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = inversePI[unsignedByte(bArr[i10])];
        }
    }

    private static byte kuz_mul_gf256_slow(byte b10, byte b11) {
        byte b12 = 0;
        for (byte b13 = 0; b13 < 8 && b10 != 0 && b11 != 0; b13 = (byte) (b13 + 1)) {
            if ((b11 & 1) != 0) {
                b12 = (byte) (b12 ^ b10);
            }
            byte b14 = (byte) (b10 & 128);
            b10 = (byte) (b10 << 1);
            if (b14 != 0) {
                b10 = (byte) (b10 ^ CommandCode.COMMAND_RET_UPDATE_DATA);
            }
            b11 = (byte) (b11 >> 1);
        }
        return b12;
    }

    /* JADX INFO: renamed from: l */
    private byte m84733l(byte[] bArr) {
        byte b10 = bArr[15];
        for (int i10 = 14; i10 >= 0; i10--) {
            b10 = (byte) (b10 ^ this._gf_mul[unsignedByte(bArr[i10])][unsignedByte(this.lFactors[i10])]);
        }
        return b10;
    }

    private int unsignedByte(byte b10) {
        return b10 & 255;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "GOST3412_2015";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof KeyParameter) {
            this.forEncryption = z10;
            generateSubKeys(((KeyParameter) cipherParameters).getKey());
        } else {
            if (cipherParameters == null) {
                return;
            }
            C16412h0.m82600a("invalid parameter passed to GOST3412_2015 init - ".concat(cipherParameters.getClass().getName()));
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        if (this.subKeys == null) {
            C18248r0.m88772a("GOST3412_2015 engine not initialised");
            return 0;
        }
        if (i10 + 16 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + 16 <= bArr2.length) {
            GOST3412_2015Func(bArr, i10, bArr2, i11);
            return 16;
        }
        C17170a.m84760a("output buffer too short");
        return 0;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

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
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class SM4Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: X */
    private final int[] f88036X = new int[4];

    /* JADX INFO: renamed from: rk */
    private int[] f88037rk;
    private static final byte[] Sbox = {CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -2, -52, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 61, CommandCode.COMMAND_TEST_SET_ADDRESS, 22, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 20, -62, CommandCode.COMMAND_RET_FIRMWA_DATA, -5, 44, 5, CommandCode.COMMAND_SEND_WEATHER, 103, -102, 118, CommandCode.COMMAND_SEND_HEALTH_DETECT, -66, 4, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_TEST_GET_FLASH, 68, 19, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_CONRQ_GeoInfo, 6, -103, -100, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_CONTACTS, -12, -111, -17, -104, 122, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SEND_SOS_CONTACTS, 11, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -49, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_GET_MEMORY, -55, 8, CommandCode.COMMAND_RET_AI_DIAL_CMD, -107, -128, CommandCode.COMMAND_SEND_NAVIGATION, -108, -6, 117, CommandCode.COMMAND_CON_AI_SCHEDULE, 63, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_QUERY_QR_CODE, 7, CommandCode.COMMAND_TEST_UNTIED, -4, -13, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, BTConstants.NOTIFY_TYPE_XMLY, -70, CommandCode.COMMAND_CON_CALL, 89, 60, 25, -26, CommandCode.COMMAND_CON_MAPS, 79, CommandCode.COMMAND_TEST_RESTART, 104, 107, -127, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 100, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -8, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 15, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -99, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_RET_HR_DATA, 14, 94, 99, 88, -47, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_RET_STEP_DATA, 124, 59, 1, CommandCode.COMMAND_RET_SYNCH_STATE, 120, CommandCode.COMMAND_CON_SendFileSt, -44, 0, CommandCode.COMMAND_SEND_NEWS_CONTENT, 87, -97, -45, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_RET_BS_DATA, 2, -25, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_REQ_UPDATE_CON, -56, CommandCode.COMMAND_MARK, CommandCode.COMMAND_RET_AI_DIAL_INFO, -65, CommandCode.COMMAND_SET_BOOT_ANI, -46, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_TEST_GSENSOR, -9, -14, -50, -7, CommandCode.COMMAND_RET_BIND, 21, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_TEST_GET_RAM, 93, -92, -101, CommandCode.COMMAND_SET_ALIPAY_INFO, 26, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -109, 50, 48, -11, CommandCode.COMMAND_CON_AI_RECORD, -79, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_SET_TEMP_DETECT, -10, -30, 46, CommandCode.COMMAND_CON_MUSIC, 102, -54, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 13, CommandCode.COMMAND_SHAVE_SWITCH, 78, 111, -43, -37, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, -34, -3, CommandCode.COMMAND_CON_AI_CONFIG, 47, 3, -1, 106, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 109, 108, 91, 81, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -110, -69, -35, PSSSigner.TRAILER_IMPLICIT, 127, 17, -39, 92, CommandCode.COMMAND_SEND_NOTIFY, BTConstants.NOTIFY_TYPE_OTHER, 16, 90, CommandCode.COMMAND_SET_GeoInfo, 10, CommandCode.COMMAND_RET_UPDATE, 49, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_TEST_RESTORE, -51, 123, -67, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -48, 18, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -119, 105, -105, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 12, -106, 119, 126, 101, CommandCode.COMMAND_TEST_RESPONSE, -15, 9, CommandCode.COMMAND_RET_UPDATE_RESULT, 110, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_CON_UPGRADE, BTConstants.NOTIFY_TYPE_MEITUAN, -16, 125, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 58, -36, 77, CommandCode.COMMAND_SET_REAL_SYNCH, 121, -18, 95, 62, CommandCode.COMMAND_SET_MENS_CYCLE, -53, 57, CommandCode.COMMAND_BIND_QR_CODE};

    /* JADX INFO: renamed from: CK */
    private static final int[] f88034CK = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* JADX INFO: renamed from: FK */
    private static final int[] f88035FK = {-1548633402, 1453994832, 1736282519, -1301273892};

    /* JADX INFO: renamed from: F0 */
    private int m84742F0(int[] iArr, int i10) {
        return m84747T((iArr[3] ^ (iArr[1] ^ iArr[2])) ^ i10) ^ iArr[0];
    }

    /* JADX INFO: renamed from: F1 */
    private int m84743F1(int[] iArr, int i10) {
        return m84747T((iArr[0] ^ (iArr[2] ^ iArr[3])) ^ i10) ^ iArr[1];
    }

    /* JADX INFO: renamed from: F2 */
    private int m84744F2(int[] iArr, int i10) {
        return m84747T((iArr[1] ^ (iArr[3] ^ iArr[0])) ^ i10) ^ iArr[2];
    }

    /* JADX INFO: renamed from: F3 */
    private int m84745F3(int[] iArr, int i10) {
        return m84747T((iArr[2] ^ (iArr[0] ^ iArr[1])) ^ i10) ^ iArr[3];
    }

    /* JADX INFO: renamed from: L */
    private int m84746L(int i10) {
        return rotateLeft(i10, 24) ^ (((rotateLeft(i10, 2) ^ i10) ^ rotateLeft(i10, 10)) ^ rotateLeft(i10, 18));
    }

    private int L_ap(int i10) {
        return rotateLeft(i10, 23) ^ (rotateLeft(i10, 13) ^ i10);
    }

    /* JADX INFO: renamed from: T */
    private int m84747T(int i10) {
        return m84746L(tau(i10));
    }

    private int T_ap(int i10) {
        return L_ap(tau(i10));
    }

    private int[] expandKey(boolean z10, byte[] bArr) {
        int[] iArr = new int[32];
        int[] iArr2 = {Pack.bigEndianToInt(bArr, 0), Pack.bigEndianToInt(bArr, 4), Pack.bigEndianToInt(bArr, 8), Pack.bigEndianToInt(bArr, 12)};
        int i10 = iArr2[0];
        int[] iArr3 = f88035FK;
        int[] iArr4 = {i10 ^ iArr3[0], iArr2[1] ^ iArr3[1], iArr2[2] ^ iArr3[2], iArr2[3] ^ iArr3[3]};
        if (z10) {
            int i11 = iArr4[0];
            int i12 = (iArr4[1] ^ iArr4[2]) ^ iArr4[3];
            int[] iArr5 = f88034CK;
            int iT_ap = i11 ^ T_ap(i12 ^ iArr5[0]);
            iArr[0] = iT_ap;
            int iT_ap2 = T_ap((iT_ap ^ (iArr4[2] ^ iArr4[3])) ^ iArr5[1]) ^ iArr4[1];
            iArr[1] = iT_ap2;
            int iT_ap3 = T_ap((iT_ap2 ^ (iArr4[3] ^ iArr[0])) ^ iArr5[2]) ^ iArr4[2];
            iArr[2] = iT_ap3;
            iArr[3] = T_ap((iT_ap3 ^ (iArr[0] ^ iArr[1])) ^ iArr5[3]) ^ iArr4[3];
            for (int i13 = 4; i13 < 32; i13++) {
                iArr[i13] = iArr[i13 - 4] ^ T_ap(((iArr[i13 - 3] ^ iArr[i13 - 2]) ^ iArr[i13 - 1]) ^ f88034CK[i13]);
            }
        } else {
            int i14 = iArr4[0];
            int i15 = (iArr4[1] ^ iArr4[2]) ^ iArr4[3];
            int[] iArr6 = f88034CK;
            int iT_ap4 = i14 ^ T_ap(i15 ^ iArr6[0]);
            iArr[31] = iT_ap4;
            int iT_ap5 = T_ap((iT_ap4 ^ (iArr4[2] ^ iArr4[3])) ^ iArr6[1]) ^ iArr4[1];
            iArr[30] = iT_ap5;
            int iT_ap6 = T_ap((iT_ap5 ^ (iArr4[3] ^ iArr[31])) ^ iArr6[2]) ^ iArr4[2];
            iArr[29] = iT_ap6;
            iArr[28] = T_ap((iT_ap6 ^ (iArr[31] ^ iArr[30])) ^ iArr6[3]) ^ iArr4[3];
            for (int i16 = 27; i16 >= 0; i16--) {
                iArr[i16] = iArr[i16 + 4] ^ T_ap(((iArr[i16 + 3] ^ iArr[i16 + 2]) ^ iArr[i16 + 1]) ^ f88034CK[31 - i16]);
            }
        }
        return iArr;
    }

    private int rotateLeft(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private int tau(int i10) {
        byte[] bArr = Sbox;
        return (bArr[i10 & 255] & 255) | ((bArr[(i10 >> 24) & 255] & 255) << 24) | ((bArr[(i10 >> 16) & 255] & 255) << 16) | ((bArr[(i10 >> 8) & 255] & 255) << 8);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "SM4";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to SM4 init - ".concat(cipherParameters.getClass().getName()));
            return;
        }
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        if (key.length == 16) {
            this.f88037rk = expandKey(z10, key);
        } else {
            C16412h0.m82600a("SM4 requires a 128 bit key");
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        if (this.f88037rk == null) {
            C18248r0.m88772a("SM4 not initialised");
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
        this.f88036X[0] = Pack.bigEndianToInt(bArr, i10);
        this.f88036X[1] = Pack.bigEndianToInt(bArr, i10 + 4);
        this.f88036X[2] = Pack.bigEndianToInt(bArr, i10 + 8);
        this.f88036X[3] = Pack.bigEndianToInt(bArr, i10 + 12);
        int i12 = 0;
        while (true) {
            int[] iArr = this.f88036X;
            if (i12 >= 32) {
                Pack.intToBigEndian(iArr[3], bArr2, i11);
                Pack.intToBigEndian(this.f88036X[2], bArr2, i11 + 4);
                Pack.intToBigEndian(this.f88036X[1], bArr2, i11 + 8);
                Pack.intToBigEndian(this.f88036X[0], bArr2, i11 + 12);
                return 16;
            }
            iArr[0] = m84742F0(iArr, this.f88037rk[i12]);
            int[] iArr2 = this.f88036X;
            iArr2[1] = m84743F1(iArr2, this.f88037rk[i12 + 1]);
            int[] iArr3 = this.f88036X;
            iArr3[2] = m84744F2(iArr3, this.f88037rk[i12 + 2]);
            int[] iArr4 = this.f88036X;
            iArr4[3] = m84745F3(iArr4, this.f88037rk[i12 + 3]);
            i12 += 4;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

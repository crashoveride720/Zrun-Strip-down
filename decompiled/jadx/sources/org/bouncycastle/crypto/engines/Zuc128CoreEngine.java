package org.bouncycastle.crypto.engines;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17175a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Memoable;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class Zuc128CoreEngine implements StreamCipher, Memoable {
    private final int[] BRC;

    /* JADX INFO: renamed from: F */
    private final int[] f88059F;
    private final int[] LFSR;
    private final byte[] keyStream;
    private int theIndex;
    private int theIterations;
    private Zuc128CoreEngine theResetState;

    /* JADX INFO: renamed from: S0 */
    private static final byte[] f88057S0 = {62, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 91, CommandCode.COMMAND_QUERY_QR_CODE, -54, CommandCode.COMMAND_RET_CHATAI, 0, CommandCode.COMMAND_REQ_TEMP_TEST, 4, -47, CommandCode.COMMAND_SEND_SOS_CONTACTS, -104, 9, CommandCode.COMMAND_TEST_RESPONSE, 109, -53, 123, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -7, 50, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -99, 106, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_REQ_SPORT_DATA, -4, CommandCode.COMMAND_SET_TEMP_DETECT, 8, CommandCode.COMMAND_SHAVE_SWITCH, 3, CommandCode.COMMAND_CON_NEW_AI_RECORD, 77, 78, CommandCode.COMMAND_CON_UPGRADE, -103, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -50, -39, -111, -35, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_REQ_DATA, 110, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, -51, CommandCode.COMMAND_RET_UPDATE, -8, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_GET_NOTIFY_STATE, 105, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -67, -3, 57, 99, CommandCode.COMMAND_SET_REAL_SYNCH, -44, CommandCode.COMMAND_RET_BF_DATA, 118, 125, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_TEST_UNTIED, -49, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 87, CommandCode.COMMAND_RET_UPDATE_RESULT, -13, 44, -69, 20, CommandCode.COMMAND_RET_SYNCH_STATE, 6, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -101, CommandCode.COMMAND_SEND_CHATAI_OPST, -17, 94, 49, 79, 127, 90, -92, 13, CommandCode.COMMAND_CON_MUSIC, 81, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 95, -70, 88, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 22, -43, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_TEST_RESTART, -110, CommandCode.COMMAND_RET_HR_DATA, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_CON_AI_RECORD, -1, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_TEST_GET_RAM, 46, 1, -45, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 59, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -55, -34, -102, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_SET_MENS_CYCLE, 58, -128, 111, 47, -56, -79, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_RET_UA_DATA, -9, 10, CommandCode.COMMAND_RET_STEP_DATA, 19, CommandCode.COMMAND_RET_FIRMWA_DATA, 124, -52, 60, -119, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_UPDATE_DATA, -106, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 7, -65, 126, -16, 11, CommandCode.COMMAND_SEND_WEATHER, -105, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_SEND_NOTIFY, 121, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 16, -2, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_RET_OXYGEN_DATA, -107, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_TEST_GSENSOR, -5, CommandCode.COMMAND_REQ_UPDATE, BTConstants.NOTIFY_TYPE_MEITUAN, -108, -14, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 93, -48, -36, 17, 102, 100, 92, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 89, CommandCode.COMMAND_GET_NOTIFY_TYPE, 117, 18, -11, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -100, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_RET_SLEEP_DATA, 14, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -66, CommandCode.COMMAND_SEND_HEALTH_DETECT, 2, -25, 103, -26, 68, CommandCode.COMMAND_TEST_LOED, 108, -62, -109, -97, -15, -10, -6, CommandCode.COMMAND_RET_BS_DATA, -46, CommandCode.COMMAND_SEND_CONTACTS, 104, CommandCode.COMMAND_MARK, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 21, 61, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_REQ_UPDATE_CON, -30, 15, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_CON_CALL, 119, 107, CommandCode.COMMAND_RET_PRESSURE_DATA, 5, 63, 12, 48, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_TEST_GET_MEMORY, 101, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_RET_BATTERY_DATA, 26, -37, -127, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SET_TEST_MODE, -12, CommandCode.COMMAND_SEND_STOCK_CONTENT, 122, 25, CommandCode.COMMAND_SEND_NAVIGATION, -18, 120, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_REQ_BIND};

    /* JADX INFO: renamed from: S1 */
    private static final byte[] f88058S1 = {CommandCode.COMMAND_GET_SOS_MAX_COUNT, -62, 99, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 59, -56, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_CONRQ_GeoInfo, -97, 60, CommandCode.COMMAND_REQ_PICTURE_SIZE, 91, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_TEST_GET_FLASH, -3, 119, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_RET_UPDATE_RESULT, -108, 12, CommandCode.COMMAND_TEST_CLOSE, 26, 19, 0, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_TEST_RESTART, 22, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_SET_NOTIFY, -7, -8, CommandCode.COMMAND_GET_NOTIFY_TYPE, 68, CommandCode.COMMAND_RET_OXYGEN_DATA, 104, -106, -127, -39, CommandCode.COMMAND_SEND_STOCK_CONTENT, 62, 16, 118, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 57, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 58, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_REQ_UPDATE, 109, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, 5, CommandCode.COMMAND_RET_STEP_DATA, 102, -65, -36, 11, -6, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_BIND_QR_CODE, -35, CommandCode.COMMAND_SET_REAL_SYNCH, 17, 6, CommandCode.COMMAND_RET_BS_DATA, -55, CommandCode.COMMAND_RET_UPDATE, -49, -10, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_GET_CONTACTS, -69, 105, -11, -44, CommandCode.COMMAND_CON_SendFileSt, 127, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -46, -100, 87, -92, PSSSigner.TRAILER_IMPLICIT, 79, -102, CommandCode.COMMAND_SEND_NAVIGATION, -2, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_CON_INTERPRETATION, 122, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SET_GeoInfo, 92, CommandCode.COMMAND_TEST_MOTOR, 20, BTConstants.NOTIFY_TYPE_XMLY, -5, CommandCode.COMMAND_RET_SLEEP_DATA, -43, 125, 48, 103, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 8, 9, -18, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 63, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 25, CommandCode.COMMAND_CON_AI_CONFIG, 78, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -109, CommandCode.COMMAND_CON_AI_SCHEDULE, 93, -37, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -15, CommandCode.COMMAND_TEST_GET_RAM, 46, -53, 13, -4, -12, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SEND_NEWS_CONTENT, 110, CommandCode.COMMAND_SET_TEMP_DETECT, -105, CommandCode.COMMAND_RET_AI_DIAL_CMD, -47, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 77, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_TEST_RESTORE, 117, 94, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_MARK, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_CON_MUSIC, -99, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_RET_CHATAI, -51, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -119, 1, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -67, 88, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_LOED, 95, CommandCode.COMMAND_RET_BF_DATA, 120, -103, 21, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_TEST_REQUEST, -107, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -48, -111, CommandCode.COMMAND_REP_BADGE_INFO, -50, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 15, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 111, CommandCode.COMMAND_SET_TEST_MODE, -52, -16, 2, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 121, CommandCode.COMMAND_RET_UPDATE_DATA, -34, CommandCode.COMMAND_TEST_GSENSOR, -17, CommandCode.COMMAND_RET_AI_DIAL_INFO, 81, -26, 107, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 44, -128, -9, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -25, -1, CommandCode.COMMAND_RET_SYNCH_STATE, 90, 106, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SEND_NOTIFY, 49, -110, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_REQ_TEMP_TEST, 7, 10, -70, 126, 14, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_CON_TRANSLATOR, -79, -104, 124, -13, 61, CommandCode.COMMAND_REQ_BIND, 108, 123, -54, -45, BTConstants.NOTIFY_TYPE_OTHER, 50, 101, 4, CommandCode.COMMAND_RET_FIRMWA_DATA, 100, -66, CommandCode.COMMAND_CON_MAPS, -101, 47, 89, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 18, 3, -30, -14};
    private static final short[] EK_d = {17623, 9916, 25195, 4958, 22409, 13794, 28981, 2479, 19832, 12051, 27588, 6897, 24102, 15437, 30874, 18348};

    public Zuc128CoreEngine(Zuc128CoreEngine zuc128CoreEngine) {
        this.LFSR = new int[16];
        this.f88059F = new int[2];
        this.BRC = new int[4];
        this.keyStream = new byte[4];
        reset(zuc128CoreEngine);
    }

    private int AddM(int i10, int i11) {
        int i12 = i10 + i11;
        return (Integer.MAX_VALUE & i12) + (i12 >>> 31);
    }

    private void BitReorganization() {
        int[] iArr = this.BRC;
        int[] iArr2 = this.LFSR;
        iArr[0] = ((iArr2[15] & 2147450880) << 1) | (iArr2[14] & 65535);
        iArr[1] = ((iArr2[11] & 65535) << 16) | (iArr2[9] >>> 15);
        iArr[2] = ((iArr2[7] & 65535) << 16) | (iArr2[5] >>> 15);
        iArr[3] = (iArr2[0] >>> 15) | ((iArr2[2] & 65535) << 16);
    }

    /* JADX INFO: renamed from: L1 */
    private static int m84755L1(int i10) {
        return ROT(i10, 24) ^ (((ROT(i10, 2) ^ i10) ^ ROT(i10, 10)) ^ ROT(i10, 18));
    }

    /* JADX INFO: renamed from: L2 */
    private static int m84756L2(int i10) {
        return ROT(i10, 30) ^ (((ROT(i10, 8) ^ i10) ^ ROT(i10, 14)) ^ ROT(i10, 22));
    }

    private void LFSRWithInitialisationMode(int i10) {
        int i11 = this.LFSR[0];
        int iAddM = AddM(AddM(AddM(AddM(AddM(AddM(i11, MulByPow2(i11, 8)), MulByPow2(this.LFSR[4], 20)), MulByPow2(this.LFSR[10], 21)), MulByPow2(this.LFSR[13], 17)), MulByPow2(this.LFSR[15], 15)), i10);
        int[] iArr = this.LFSR;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = iAddM;
    }

    private void LFSRWithWorkMode() {
        int i10 = this.LFSR[0];
        int iAddM = AddM(AddM(AddM(AddM(AddM(i10, MulByPow2(i10, 8)), MulByPow2(this.LFSR[4], 20)), MulByPow2(this.LFSR[10], 21)), MulByPow2(this.LFSR[13], 17)), MulByPow2(this.LFSR[15], 15));
        int[] iArr = this.LFSR;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = iAddM;
    }

    private static int MAKEU31(byte b10, short s10, byte b11) {
        return ((b10 & 255) << 23) | ((s10 & 65535) << 8) | (b11 & 255);
    }

    private static int MAKEU32(byte b10, byte b11, byte b12, byte b13) {
        return ((b10 & 255) << 24) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    private static int MulByPow2(int i10, int i11) {
        return ((i10 >>> (31 - i11)) | (i10 << i11)) & Integer.MAX_VALUE;
    }

    public static int ROT(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public static void encode32be(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    private void makeKeyStream() {
        encode32be(makeKeyStreamWord(), this.keyStream, 0);
    }

    /* JADX INFO: renamed from: F */
    public int m84757F() {
        int[] iArr = this.BRC;
        int i10 = iArr[0];
        int[] iArr2 = this.f88059F;
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        int i13 = (i10 ^ i11) + i12;
        int i14 = i11 + iArr[1];
        int i15 = iArr[2] ^ i12;
        int iM84755L1 = m84755L1((i14 << 16) | (i15 >>> 16));
        int iM84756L2 = m84756L2((i15 << 16) | (i14 >>> 16));
        int[] iArr3 = this.f88059F;
        byte[] bArr = f88057S0;
        byte b10 = bArr[iM84755L1 >>> 24];
        byte[] bArr2 = f88058S1;
        iArr3[0] = MAKEU32(b10, bArr2[(iM84755L1 >>> 16) & 255], bArr[(iM84755L1 >>> 8) & 255], bArr2[iM84755L1 & 255]);
        this.f88059F[1] = MAKEU32(bArr[iM84756L2 >>> 24], bArr2[(iM84756L2 >>> 16) & 255], bArr[(iM84756L2 >>> 8) & 255], bArr2[iM84756L2 & 255]);
        return i13;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new Zuc128CoreEngine(this);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "Zuc-128";
    }

    public int getMaxIterations() {
        return 2047;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        byte[] iv;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            iv = parametersWithIV.getIV();
            cipherParameters = parametersWithIV.getParameters();
        } else {
            iv = null;
        }
        byte[] key = cipherParameters instanceof KeyParameter ? ((KeyParameter) cipherParameters).getKey() : null;
        this.theIndex = 0;
        this.theIterations = 0;
        setKeyAndIV(key, iv);
        this.theResetState = (Zuc128CoreEngine) copy();
    }

    public int makeKeyStreamWord() {
        int i10 = this.theIterations;
        this.theIterations = i10 + 1;
        if (i10 >= getMaxIterations()) {
            C18248r0.m88772a("Too much data processed by singleKey/IV");
            return 0;
        }
        BitReorganization();
        int iM84757F = m84757F() ^ this.BRC[3];
        LFSRWithWorkMode();
        return iM84757F;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (this.theResetState == null) {
            C17175a.m84766a(getAlgorithmName(), " not initialised");
            return 0;
        }
        if (i10 + i11 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i12 + i11 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13 + i12] = returnByte(bArr[i13 + i10]);
        }
        return i11;
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        Zuc128CoreEngine zuc128CoreEngine = (Zuc128CoreEngine) memoable;
        int[] iArr = zuc128CoreEngine.LFSR;
        int[] iArr2 = this.LFSR;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = zuc128CoreEngine.f88059F;
        int[] iArr4 = this.f88059F;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        int[] iArr5 = zuc128CoreEngine.BRC;
        int[] iArr6 = this.BRC;
        System.arraycopy(iArr5, 0, iArr6, 0, iArr6.length);
        byte[] bArr = zuc128CoreEngine.keyStream;
        byte[] bArr2 = this.keyStream;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.theIndex = zuc128CoreEngine.theIndex;
        this.theIterations = zuc128CoreEngine.theIterations;
        this.theResetState = zuc128CoreEngine;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b10) {
        if (this.theIndex == 0) {
            makeKeyStream();
        }
        byte[] bArr = this.keyStream;
        int i10 = this.theIndex;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        this.theIndex = (i10 + 1) % 4;
        return b11;
    }

    public void setKeyAndIV(int[] iArr, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 16) {
            C16412h0.m82600a("A key of 16 bytes is needed");
            return;
        }
        if (bArr2 == null || bArr2.length != 16) {
            C16412h0.m82600a("An IV of 16 bytes is needed");
            return;
        }
        int[] iArr2 = this.LFSR;
        byte b10 = bArr[0];
        short[] sArr = EK_d;
        iArr2[0] = MAKEU31(b10, sArr[0], bArr2[0]);
        this.LFSR[1] = MAKEU31(bArr[1], sArr[1], bArr2[1]);
        this.LFSR[2] = MAKEU31(bArr[2], sArr[2], bArr2[2]);
        this.LFSR[3] = MAKEU31(bArr[3], sArr[3], bArr2[3]);
        this.LFSR[4] = MAKEU31(bArr[4], sArr[4], bArr2[4]);
        this.LFSR[5] = MAKEU31(bArr[5], sArr[5], bArr2[5]);
        this.LFSR[6] = MAKEU31(bArr[6], sArr[6], bArr2[6]);
        this.LFSR[7] = MAKEU31(bArr[7], sArr[7], bArr2[7]);
        this.LFSR[8] = MAKEU31(bArr[8], sArr[8], bArr2[8]);
        this.LFSR[9] = MAKEU31(bArr[9], sArr[9], bArr2[9]);
        this.LFSR[10] = MAKEU31(bArr[10], sArr[10], bArr2[10]);
        this.LFSR[11] = MAKEU31(bArr[11], sArr[11], bArr2[11]);
        this.LFSR[12] = MAKEU31(bArr[12], sArr[12], bArr2[12]);
        this.LFSR[13] = MAKEU31(bArr[13], sArr[13], bArr2[13]);
        this.LFSR[14] = MAKEU31(bArr[14], sArr[14], bArr2[14]);
        this.LFSR[15] = MAKEU31(bArr[15], sArr[15], bArr2[15]);
    }

    public Zuc128CoreEngine() {
        this.LFSR = new int[16];
        this.f88059F = new int[2];
        this.BRC = new int[4];
        this.keyStream = new byte[4];
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        Zuc128CoreEngine zuc128CoreEngine = this.theResetState;
        if (zuc128CoreEngine != null) {
            reset(zuc128CoreEngine);
        }
    }

    private void setKeyAndIV(byte[] bArr, byte[] bArr2) {
        setKeyAndIV(this.LFSR, bArr, bArr2);
        int[] iArr = this.f88059F;
        iArr[0] = 0;
        iArr[1] = 0;
        int i10 = 32;
        while (true) {
            BitReorganization();
            if (i10 <= 0) {
                m84757F();
                LFSRWithWorkMode();
                return;
            } else {
                LFSRWithInitialisationMode(m84757F() >>> 1);
                i10--;
            }
        }
    }
}

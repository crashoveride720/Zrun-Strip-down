package org.bouncycastle.crypto.digests;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes5.dex */
public class MD2Digest implements ExtendedDigest, Memoable {
    private static final int DIGEST_LENGTH = 16;

    /* JADX INFO: renamed from: S */
    private static final byte[] f87844S = {CommandCode.COMMAND_REQ_DATA, 46, CommandCode.COMMAND_GET_NOTIFY_STATE, -55, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_SET_GeoInfo, 124, 1, 61, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -16, 6, 19, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_TEST_UNTIED, 5, -13, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_CON_AI_RECORD, -104, -109, CommandCode.COMMAND_SEND_WEATHER, -39, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_CON_MUSIC, -54, CommandCode.COMMAND_SET_SPORT_MODE, -101, 87, 60, -3, -44, CommandCode.COMMAND_RET_CHATAI, 22, 103, CommandCode.COMMAND_GET_NOTIFY_TYPE, 111, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SET_BOOT_ANI, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 18, -66, 78, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_MARK, -34, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_SET_TEST_MODE, -5, -11, CommandCode.COMMAND_CON_AI_CONFIG, -69, 47, -18, 122, CommandCode.COMMAND_TEST_GET_MEMORY, 104, 121, -111, 21, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 7, 63, -108, -62, 16, -119, 11, CommandCode.COMMAND_RET_STEP_DATA, 95, CommandCode.COMMAND_RET_SYNCH_STATE, -128, 127, 93, -102, 90, CommandCode.COMMAND_CON_NEW_AI_RECORD, 50, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_SET_PAYMENT_INFO, 62, -52, -25, -65, -9, -105, 3, -1, 25, 48, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -47, CommandCode.COMMAND_SET_MENS_CYCLE, 94, -110, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_REQ_BADGE_INFO, 79, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_RET_BF_DATA, -46, -106, -92, 125, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 118, -4, 107, -30, -100, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 4, -15, CommandCode.COMMAND_SEND_STOCK_CONTENT, -99, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 89, 100, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_CONRQ_GeoInfo, 91, -49, 101, -26, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_TEST_RESTART, 2, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_TEST_RESPONSE, -10, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_RET_BIND, 105, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_NOTIFY, 126, 15, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_RET_SLEEP_DATA, -35, 81, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 58, CommandCode.COMMAND_RET_UPDATE_DATA, 92, -7, -50, -70, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_RET_OXYGEN_DATA, 44, CommandCode.COMMAND_SHAVE_SWITCH, 13, 110, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_CON_UPGRADE, 9, -45, CommandCode.COMMAND_SEND_NAVIGATION, -51, -12, CommandCode.COMMAND_SEND_NOTIFY, -127, 77, CommandCode.COMMAND_GET_CONTACTS, 106, -36, CommandCode.COMMAND_RET_UA_DATA, -56, 108, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -6, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 123, 8, 12, -67, -79, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 120, CommandCode.COMMAND_CON_TRANSLATOR, -107, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SEND_CHATAI_OPST, 99, CommandCode.COMMAND_RET_AI_DIAL_CMD, 109, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -53, -43, -2, 59, 0, CommandCode.COMMAND_SET_TEMP_DETECT, 57, -14, -17, CommandCode.COMMAND_TEST_SET_ADDRESS, 14, 102, 88, -48, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_TEST_CLOSE, 119, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -8, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 117, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 10, 49, 68, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, BTConstants.NOTIFY_TYPE_OTHER, 26, -37, -103, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_REQ_TEMP_TEST, -97, 17, CommandCode.COMMAND_CON_CALL, 20};

    /* JADX INFO: renamed from: C */
    private byte[] f87845C;
    private int COff;

    /* JADX INFO: renamed from: M */
    private byte[] f87846M;

    /* JADX INFO: renamed from: X */
    private byte[] f87847X;
    private int mOff;
    private int xOff;

    public MD2Digest() {
        this.f87847X = new byte[48];
        this.f87846M = new byte[16];
        this.f87845C = new byte[16];
        reset();
    }

    private void copyIn(MD2Digest mD2Digest) {
        byte[] bArr = mD2Digest.f87847X;
        System.arraycopy(bArr, 0, this.f87847X, 0, bArr.length);
        this.xOff = mD2Digest.xOff;
        byte[] bArr2 = mD2Digest.f87846M;
        System.arraycopy(bArr2, 0, this.f87846M, 0, bArr2.length);
        this.mOff = mD2Digest.mOff;
        byte[] bArr3 = mD2Digest.f87845C;
        System.arraycopy(bArr3, 0, this.f87845C, 0, bArr3.length);
        this.COff = mD2Digest.COff;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new MD2Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        int length = this.f87846M.length;
        int i11 = this.mOff;
        byte b10 = (byte) (length - i11);
        while (true) {
            byte[] bArr2 = this.f87846M;
            if (i11 >= bArr2.length) {
                processCheckSum(bArr2);
                processBlock(this.f87846M);
                processBlock(this.f87845C);
                System.arraycopy(this.f87847X, this.xOff, bArr, i10, 16);
                reset();
                return 16;
            }
            bArr2[i11] = b10;
            i11++;
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "MD2";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 16;
    }

    public void processBlock(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            byte[] bArr2 = this.f87847X;
            bArr2[i10 + 16] = bArr[i10];
            bArr2[i10 + 32] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 18; i12++) {
            for (int i13 = 0; i13 < 48; i13++) {
                byte[] bArr3 = this.f87847X;
                byte b10 = (byte) (f87844S[i11] ^ bArr3[i13]);
                bArr3[i13] = b10;
                i11 = b10 & 255;
            }
            i11 = (i11 + i12) % 256;
        }
    }

    public void processCheckSum(byte[] bArr) {
        byte b10 = this.f87845C[15];
        for (int i10 = 0; i10 < 16; i10++) {
            byte[] bArr2 = this.f87845C;
            b10 = (byte) (f87844S[(b10 ^ bArr[i10]) & 255] ^ bArr2[i10]);
            bArr2[i10] = b10;
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.xOff = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f87847X;
            if (i10 == bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        this.mOff = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f87846M;
            if (i11 == bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        this.COff = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.f87845C;
            if (i12 == bArr3.length) {
                return;
            }
            bArr3[i12] = 0;
            i12++;
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        while (this.mOff != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > 16) {
            System.arraycopy(bArr, i10, this.f87846M, 0, 16);
            processCheckSum(this.f87846M);
            processBlock(this.f87846M);
            i11 -= 16;
            i10 += 16;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public MD2Digest(MD2Digest mD2Digest) {
        this.f87847X = new byte[48];
        this.f87846M = new byte[16];
        this.f87845C = new byte[16];
        copyIn(mD2Digest);
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((MD2Digest) memoable);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        byte[] bArr = this.f87846M;
        int i10 = this.mOff;
        int i11 = i10 + 1;
        this.mOff = i11;
        bArr[i10] = b10;
        if (i11 == 16) {
            processCheckSum(bArr);
            processBlock(this.f87846M);
            this.mOff = 0;
        }
    }
}

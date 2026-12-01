package org.bouncycastle.crypto.prng;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class VMPCRandomGenerator implements RandomGenerator {

    /* JADX INFO: renamed from: n */
    private byte f88234n = 0;

    /* JADX INFO: renamed from: P */
    private byte[] f88233P = {-69, 44, CommandCode.COMMAND_REQ_UNBIND, 127, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_TEST_GET_FLASH, -44, 13, -127, -2, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_CON_MUSIC, -53, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_TEST_MOTOR, 8, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 2, 16, CommandCode.COMMAND_REQ_UPDATE_CON, -34, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -128, 18, CommandCode.COMMAND_TEST_REQUEST, 105, CommandCode.COMMAND_REQ_PICTURE_SIZE, 47, 117, -52, CommandCode.COMMAND_TEST_LOED, 9, CommandCode.COMMAND_RET_BS_DATA, 3, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_SPORT_DATA, -3, CommandCode.COMMAND_RET_CHATAI, -35, 5, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -56, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 87, -101, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_SET_GeoInfo, 81, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_CON_MAPS, 60, 10, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -13, -100, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_SHAVE_SWITCH, -55, CommandCode.COMMAND_CON_CALL, -105, CommandCode.COMMAND_SEND_NEWS_CONTENT, -79, -103, 100, 49, 119, -43, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_REQ_ALARM_RING, 120, -67, 94, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_BF_DATA, -8, 104, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_RET_UPDATE_RESULT, -45, -9, PSSSigner.TRAILER_IMPLICIT, 111, CommandCode.COMMAND_SEND_NAVIGATION, 4, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -107, 62, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_CLOSE, 11, CommandCode.COMMAND_CON_AI_SCHEDULE, -15, CommandCode.COMMAND_RET_HR_DATA, 14, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -49, 126, 6, 21, -102, 77, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_GSENSOR, -37, 50, -110, 88, 17, CommandCode.COMMAND_RET_BATTERY_DATA, -12, 89, -48, 78, 106, BTConstants.NOTIFY_TYPE_XMLY, 91, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, -1, 7, CommandCode.COMMAND_REQ_UPDATE, 101, 121, -4, CommandCode.COMMAND_REP_BADGE_INFO, -51, 118, CommandCode.COMMAND_GET_NOTIFY_TYPE, 93, -25, 58, CommandCode.COMMAND_SET_ALIPAY_INFO, 122, 48, CommandCode.COMMAND_RET_FIRMWA_DATA, 15, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 1, -7, -47, -46, 25, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -111, CommandCode.COMMAND_TEST_RESPONSE, 90, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SEND_NOTIFY, 109, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_MARK, -65, 99, -6, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_QUERY_QR_CODE, -119, -16, -106, 26, 95, -109, 61, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -39, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -10, 57, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_TEST_SET_ADDRESS, 12, CommandCode.COMMAND_SET_REAL_SYNCH, -50, CommandCode.COMMAND_CON_TRANSLATOR, 110, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_CON_INTERPRETATION, 22, CommandCode.COMMAND_REQ_DATA, -14, CommandCode.COMMAND_CON_SendFileSt, -11, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_SEND_CHATAI_OPST, -5, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -97, CommandCode.COMMAND_REQ_BADGE_INFO, 68, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_SEND_STOCK_CONTENT, 125, -30, 107, 92, 108, 102, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_CON_AI_RECORD, -18, CommandCode.COMMAND_CON_UPGRADE, 19, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_SET_SPORT_MODE, -99, -36, 103, CommandCode.COMMAND_BIND_QR_CODE, -70, 46, -26, -92, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 124, -108, 0, CommandCode.COMMAND_RET_SYNCH_STATE, -17, CommandCode.COMMAND_RET_AI_DIAL_INFO, -66, -54, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 79, CommandCode.COMMAND_GET_CONTACTS, -104, 63, -62, 20, 123, 59, CommandCode.COMMAND_SEND_SOS_CONTACTS};

    /* JADX INFO: renamed from: s */
    private byte f88235s = -66;

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] bArr) {
        for (byte b10 : bArr) {
            byte[] bArr2 = this.f88233P;
            byte b11 = this.f88235s;
            byte b12 = this.f88234n;
            byte b13 = bArr2[(b11 + bArr2[b12 & 255] + b10) & 255];
            this.f88235s = b13;
            byte b14 = bArr2[b12 & 255];
            bArr2[b12 & 255] = bArr2[b13 & 255];
            bArr2[b13 & 255] = b14;
            this.f88234n = (byte) ((b12 + 1) & 255);
        }
    }

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr, int i10, int i11) {
        synchronized (this.f88233P) {
            int i12 = i11 + i10;
            while (i10 != i12) {
                try {
                    byte[] bArr2 = this.f88233P;
                    byte b10 = this.f88235s;
                    byte b11 = this.f88234n;
                    byte b12 = bArr2[(b10 + bArr2[b11 & 255]) & 255];
                    this.f88235s = b12;
                    bArr[i10] = bArr2[(bArr2[bArr2[b12 & 255] & 255] + 1) & 255];
                    byte b13 = bArr2[b11 & 255];
                    bArr2[b11 & 255] = bArr2[b12 & 255];
                    bArr2[b12 & 255] = b13;
                    this.f88234n = (byte) ((b11 + 1) & 255);
                    i10++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long j10) {
        addSeedMaterial(Pack.longToBigEndian(j10));
    }

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr) {
        nextBytes(bArr, 0, bArr.length);
    }
}

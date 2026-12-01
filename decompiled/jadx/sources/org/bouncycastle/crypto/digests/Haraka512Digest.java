package org.bouncycastle.crypto.digests;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class Haraka512Digest extends HarakaBase {

    /* JADX INFO: renamed from: RC */
    private static byte[][] f87832RC = {new byte[]{6, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -26, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_UPDATE, 10, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_RET_UPDATE_RESULT, -2, -16, 117, -127, 123, -99}, new byte[]{CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 102, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_CON_TRANSLATOR, -13, CommandCode.COMMAND_SET_TEST_MODE, 107, 100, 15, 107, -92, 47, 8, -9, BTConstants.NOTIFY_TYPE_XMLY}, new byte[]{CommandCode.COMMAND_SET_ALIPAY_INFO, 2, -34, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SHAVE_SWITCH, -14, CommandCode.COMMAND_CON_UPGRADE, -104, -49, 2, -99, CommandCode.COMMAND_REQ_BIND, -97, 2, -111, 20}, new byte[]{14, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_AI_DIAL_INFO, -26, 46, 123, 79, 8, -69, -13, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -3, 91, 79, 121}, new byte[]{-53, -49, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -53, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 68, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 121, -18, -51, CommandCode.COMMAND_SET_PUSH_DIAL, -66, 57, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 68}, new byte[]{126, CommandCode.COMMAND_RET_AI_DIAL_INFO, -51, -18, 110, CommandCode.COMMAND_CON_NEW_AI_RECORD, 50, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_SET_BOOT_ANI, 5, 123}, new byte[]{103, -62, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_GET_NOTIFY_STATE, 94, 46, 124, -48, -30, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_PICTURE_SIZE, 79, -17, CommandCode.COMMAND_SET_BRIGHT_SCREEN}, new byte[]{CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_HR_DATA, -39, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -54, -52, 7, 103, 95, -3, -30, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_REP_BADGE_INFO, 11, 59}, new byte[]{CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 77, 99, -15, -26, CommandCode.COMMAND_CONRQ_GeoInfo, 127, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -37, CommandCode.COMMAND_CON_AI_SCHEDULE, -54, CommandCode.COMMAND_TEST_RESPONSE, -44, 101, -18}, new byte[]{CommandCode.COMMAND_SET_PUSH_DIAL, 48, -65, CommandCode.COMMAND_CON_UPGRADE, -44, CommandCode.COMMAND_TEST_SET_ADDRESS, -51, 100, 91, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_SET_NOTIFY, 79, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 3, 126, CommandCode.COMMAND_REQ_TEMP_TEST}, new byte[]{CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -52, 11, CommandCode.COMMAND_TEST_RESPONSE, -108, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_RET_SLEEP_DATA, -65, 105, 2, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 46, CommandCode.COMMAND_CON_INTERPRETATION, -10, -104, 0}, new byte[]{-6, 4, 120, CommandCode.COMMAND_TEST_CLOSE, -34, 111, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_MARK, -56, 92, -99, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SET_BOOT_ANI}, new byte[]{CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -97, CommandCode.COMMAND_SEND_WEATHER, 107, 119, CommandCode.COMMAND_SEND_HEALTH_DETECT, 18, 14, -6, 79, 46, CommandCode.COMMAND_REQ_DATA, 18, -97, -44}, new byte[]{CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_TEST_MOTOR, 3, 68, -12, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_RET_BS_DATA, 50, CommandCode.COMMAND_REQ_ALARM_RING, 17, CommandCode.COMMAND_TEST_GET_RAM, -69, 106, 18, -18}, new byte[]{CommandCode.COMMAND_TEST_GET_USER_CONFIG, 4, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 5, 0, CommandCode.COMMAND_CON_UPGRADE, 95, -106, 0, -55, -100, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_TEST_CLOSE}, new byte[]{CommandCode.COMMAND_RET_SYNCH_STATE, 2, 94, CommandCode.COMMAND_SET_GeoInfo, -99, 25, -100, 79, 120, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -109, CommandCode.COMMAND_RET_AI_DIAL_MAKE}, new byte[]{-65, 58, CommandCode.COMMAND_TEST_GET_FLASH, -8, CommandCode.COMMAND_TEST_UNTIED, 89, -55, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_RET_FIRMWA_DATA, 46, -51, CommandCode.COMMAND_CON_MUSIC, -44, 1, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO}, new byte[]{CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 13, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_SET_MOTION_STATE, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_RET_UA_DATA, -14, -17, -39, 16, 48, 125, 107}, new byte[]{90, -54, CommandCode.COMMAND_SEND_STOCK_CONTENT, -62, CommandCode.COMMAND_RET_SYNCH_STATE, 48, 4, CommandCode.COMMAND_GET_NOTIFY_STATE, -127, -62, -111, CommandCode.COMMAND_SHAVE_SWITCH, -10, -4, -102, CommandCode.COMMAND_REQ_BADGE_INFO}, new byte[]{-110, CommandCode.COMMAND_RET_SLEEP_DATA, -105, 60, CommandCode.COMMAND_RET_STEP_DATA, 107, 104, -69, 44, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -110, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_BS_DATA, -47, -108, 58}, new byte[]{-45, -65, -110, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_RET_STEP_DATA, 88, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 108, -70, CommandCode.COMMAND_TEST_RESPONSE, 88, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 16, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE}, new byte[]{-37, CommandCode.COMMAND_CONRQ_GeoInfo, 60, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_TEST_GET_RAM, -16, CommandCode.COMMAND_REQ_BADGE_INFO, 119, -109, 61, -3, -35, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 18, CommandCode.COMMAND_CON_INTERPRETATION}, new byte[]{-69, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_REQ_UNBIND, 104, -1, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_SET_TEST_MODE, -100, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_SEND_CHATAI_OPST, -53, CommandCode.COMMAND_RET_STEP_DATA, 18, -79}, new byte[]{CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -45, -36, -30, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -47, -100, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_TEST_RESPONSE, 26, 78, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_SEND_WEATHER, -9, 125}, new byte[]{CommandCode.COMMAND_GET_NOTIFY_STATE, -69, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_RET_BIND, 48, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 20, 21, CommandCode.COMMAND_REQ_UPDATE_CON, 44, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -110, 78}, new byte[]{-37, CommandCode.COMMAND_TEST_UNTIED, 117, CommandCode.COMMAND_TEST_RESTART, -25, 7, -17, -10, 3, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 49, -35, 22, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 104, -103}, new byte[]{109, -13, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 60, 117, 89, 119, CommandCode.COMMAND_CON_AI_CONFIG, 94, CommandCode.COMMAND_RET_SLEEP_DATA, 2, 126, -54, CommandCode.COMMAND_QUERY_QR_CODE, 44}, new byte[]{-51, CommandCode.COMMAND_TEST_UNTIED, 90, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_REQ_ALARM_RING, -34, 125, 119, 109, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_CONRQ_GeoInfo, BTConstants.NOTIFY_TYPE_XMLY, -7}, new byte[]{CommandCode.COMMAND_RET_AI_DIAL_MAKE, 107, CommandCode.COMMAND_GET_NOTIFY_STATE, -16, 107, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_TEST_GET_FLASH, -99, 108, 6, -99, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_SEND_NEWS_CONTENT, -18, 93}, new byte[]{-53, CommandCode.COMMAND_SET_SPORT_MODE, 105, CommandCode.COMMAND_SEND_CONTACTS, -7, 87, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_SHAVE_SWITCH, 17, 89, 59, -13, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_UPDATE}, new byte[]{44, -18, 12, 117, 0, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_BIND, -100, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 3, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_REQ_BIND, 14, -48, -39}, new byte[]{-16, -79, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_TEST_MOTOR, -106, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 12, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -128, -69, -70, PSSSigner.TRAILER_IMPLICIT, 99, -92, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SEND_CONTACTS}, new byte[]{CommandCode.COMMAND_TEST_GET_RAM, 61, -79, 2, 94, -106, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 13, -34, 48, -109, CommandCode.COMMAND_CON_INTERPRETATION, -54, 57}, new byte[]{BTConstants.NOTIFY_TYPE_XMLY, -69, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_RET_BF_DATA, -43, CommandCode.COMMAND_SEND_SOS_CONTACTS, -92, 11, CommandCode.COMMAND_CON_TRANSLATOR, 20, -13, CommandCode.COMMAND_TEST_RESTART, 46, 117, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_GET_NOTIFY_TYPE}, new byte[]{CommandCode.COMMAND_SET_ALIPAY_INFO, -69, CommandCode.COMMAND_SET_BOOT_ANI, 91, 95, CommandCode.COMMAND_GET_NOTIFY_TYPE, 127, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_TEST_SET_ADDRESS, 121, CommandCode.COMMAND_RET_BS_DATA, 10, 22, -10}, new byte[]{CommandCode.COMMAND_RET_OXYGEN_DATA, -10, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SEND_NOTIFY, -53, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_GET_NOTIFY_STATE, -50, 89, BTConstants.NOTIFY_TYPE_MEITUAN, -1, -70, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -34}, new byte[]{CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -102, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_TEST_RESPONSE, -13, 2, 106, CommandCode.COMMAND_TEST_LOED, -54, -100, -9, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_MARK, -55, 120}, new byte[]{CommandCode.COMMAND_TEST_GET_RAM, 81, CommandCode.COMMAND_TEST_RESTORE, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SEND_NAVIGATION, -9, -66, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_REQ_UPDATE, 110, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_CON_NEW_AI_RECORD, 18, CommandCode.COMMAND_SET_PAYMENT_INFO}, new byte[]{CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_RET_BIND, 60, -70, 126, -46, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, PSSSigner.TRAILER_IMPLICIT, 15, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_TEST_CLOSE, 89, -49}, new byte[]{117, 106, -52, 3, 2, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_REQ_ALARM_RING, -67, -3, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_RET_UPDATE_RESULT, -99, CommandCode.COMMAND_TEST_MOTOR}};
    private final byte[] buffer;
    private int off;

    public Haraka512Digest(Haraka512Digest haraka512Digest) {
        this.buffer = Arrays.clone(haraka512Digest.buffer);
        this.off = haraka512Digest.off;
    }

    private int haraka512256(byte[] bArr, byte[] bArr2, int i10) {
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 16);
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 16);
        System.arraycopy(bArr, 0, bArr3[0], 0, 16);
        System.arraycopy(bArr, 16, bArr3[1], 0, 16);
        System.arraycopy(bArr, 32, bArr3[2], 0, 16);
        System.arraycopy(bArr, 48, bArr3[3], 0, 16);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], f87832RC[0]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], f87832RC[1]);
        bArr3[2] = HarakaBase.aesEnc(bArr3[2], f87832RC[2]);
        bArr3[3] = HarakaBase.aesEnc(bArr3[3], f87832RC[3]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], f87832RC[4]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], f87832RC[5]);
        bArr3[2] = HarakaBase.aesEnc(bArr3[2], f87832RC[6]);
        bArr3[3] = HarakaBase.aesEnc(bArr3[3], f87832RC[7]);
        mix512(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], f87832RC[8]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], f87832RC[9]);
        bArr3[2] = HarakaBase.aesEnc(bArr4[2], f87832RC[10]);
        bArr3[3] = HarakaBase.aesEnc(bArr4[3], f87832RC[11]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], f87832RC[12]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], f87832RC[13]);
        bArr3[2] = HarakaBase.aesEnc(bArr3[2], f87832RC[14]);
        bArr3[3] = HarakaBase.aesEnc(bArr3[3], f87832RC[15]);
        mix512(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], f87832RC[16]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], f87832RC[17]);
        bArr3[2] = HarakaBase.aesEnc(bArr4[2], f87832RC[18]);
        bArr3[3] = HarakaBase.aesEnc(bArr4[3], f87832RC[19]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], f87832RC[20]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], f87832RC[21]);
        bArr3[2] = HarakaBase.aesEnc(bArr3[2], f87832RC[22]);
        bArr3[3] = HarakaBase.aesEnc(bArr3[3], f87832RC[23]);
        mix512(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], f87832RC[24]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], f87832RC[25]);
        bArr3[2] = HarakaBase.aesEnc(bArr4[2], f87832RC[26]);
        bArr3[3] = HarakaBase.aesEnc(bArr4[3], f87832RC[27]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], f87832RC[28]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], f87832RC[29]);
        bArr3[2] = HarakaBase.aesEnc(bArr3[2], f87832RC[30]);
        bArr3[3] = HarakaBase.aesEnc(bArr3[3], f87832RC[31]);
        mix512(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], f87832RC[32]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], f87832RC[33]);
        bArr3[2] = HarakaBase.aesEnc(bArr4[2], f87832RC[34]);
        bArr3[3] = HarakaBase.aesEnc(bArr4[3], f87832RC[35]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], f87832RC[36]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], f87832RC[37]);
        bArr3[2] = HarakaBase.aesEnc(bArr3[2], f87832RC[38]);
        bArr3[3] = HarakaBase.aesEnc(bArr3[3], f87832RC[39]);
        mix512(bArr3, bArr4);
        bArr3[0] = HarakaBase.xor(bArr4[0], bArr, 0);
        bArr3[1] = HarakaBase.xor(bArr4[1], bArr, 16);
        bArr3[2] = HarakaBase.xor(bArr4[2], bArr, 32);
        bArr3[3] = HarakaBase.xor(bArr4[3], bArr, 48);
        System.arraycopy(bArr3[0], 8, bArr2, i10, 8);
        System.arraycopy(bArr3[1], 8, bArr2, i10 + 8, 8);
        System.arraycopy(bArr3[2], 0, bArr2, i10 + 16, 8);
        System.arraycopy(bArr3[3], 0, bArr2, i10 + 24, 8);
        return 32;
    }

    private void mix512(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 12, bArr2[0], 0, 4);
        System.arraycopy(bArr[2], 12, bArr2[0], 4, 4);
        System.arraycopy(bArr[1], 12, bArr2[0], 8, 4);
        System.arraycopy(bArr[3], 12, bArr2[0], 12, 4);
        System.arraycopy(bArr[2], 0, bArr2[1], 0, 4);
        System.arraycopy(bArr[0], 0, bArr2[1], 4, 4);
        System.arraycopy(bArr[3], 0, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 0, bArr2[1], 12, 4);
        System.arraycopy(bArr[2], 4, bArr2[2], 0, 4);
        System.arraycopy(bArr[0], 4, bArr2[2], 4, 4);
        System.arraycopy(bArr[3], 4, bArr2[2], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[2], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[3], 0, 4);
        System.arraycopy(bArr[2], 8, bArr2[3], 4, 4);
        System.arraycopy(bArr[1], 8, bArr2[3], 8, 4);
        System.arraycopy(bArr[3], 8, bArr2[3], 12, 4);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        if (this.off != 64) {
            C18248r0.m88772a("input must be exactly 64 bytes");
            return 0;
        }
        if (bArr.length - i10 < 32) {
            C16412h0.m82600a("output too short to receive digest");
            return 0;
        }
        int iHaraka512256 = haraka512256(this.buffer, bArr, i10);
        reset();
        return iHaraka512256;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Haraka-512";
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.off = 0;
        Arrays.clear(this.buffer);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = this.off;
        if (i12 + i11 > 64) {
            C16412h0.m82600a("total input cannot be more than 64 bytes");
        } else {
            System.arraycopy(bArr, i10, this.buffer, i12, i11);
            this.off += i11;
        }
    }

    public Haraka512Digest() {
        this.buffer = new byte[64];
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        int i10 = this.off;
        if (i10 + 1 > 64) {
            C16412h0.m82600a("total input cannot be more than 64 bytes");
            return;
        }
        byte[] bArr = this.buffer;
        this.off = i10 + 1;
        bArr[i10] = b10;
    }
}

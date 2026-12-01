package org.bouncycastle.crypto.engines;

import androidx.recyclerview.widget.C1167l;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: m1 */
    private static final int f87963m1 = -2139062144;

    /* JADX INFO: renamed from: m2 */
    private static final int f87964m2 = 2139062143;

    /* JADX INFO: renamed from: m3 */
    private static final int f87965m3 = 27;

    /* JADX INFO: renamed from: m4 */
    private static final int f87966m4 = -1061109568;

    /* JADX INFO: renamed from: m5 */
    private static final int f87967m5 = 1061109567;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;

    /* JADX INFO: renamed from: S */
    private static final byte[] f87961S = {99, 124, 119, 123, -14, 107, 111, CommandCode.COMMAND_RET_UPDATE_RESULT, 48, 1, 103, CommandCode.COMMAND_SEND_WEATHER, -2, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 118, -54, CommandCode.COMMAND_CON_MUSIC, -55, 125, -6, 89, CommandCode.COMMAND_QUERY_QR_CODE, -16, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -44, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -100, -92, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_TEST_SET_ADDRESS, -3, -109, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BS_DATA, 63, -9, -52, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -15, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_GeoInfo, 49, 21, 4, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_UPDATE_DATA, BTConstants.NOTIFY_TYPE_MEITUAN, -106, 5, -102, 7, 18, -128, -30, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 117, 9, CommandCode.COMMAND_CON_CALL, 44, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 110, 90, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_GET_CONTACTS, 59, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, 47, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_SHAVE_SWITCH, -47, 0, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SET_REAL_SYNCH, -4, -79, 91, 106, -53, -66, 57, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 88, -49, -48, -17, CommandCode.COMMAND_TEST_GET_FLASH, -5, CommandCode.COMMAND_GET_NOTIFY_STATE, 77, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SEND_STOCK_CONTENT, -7, 2, 127, CommandCode.COMMAND_SEND_CONTACTS, 60, -97, CommandCode.COMMAND_TEST_RESTART, 81, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_CON_AI_SCHEDULE, -110, -99, CommandCode.COMMAND_RET_BF_DATA, -11, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_SYNCH_STATE, 16, -1, -13, -46, -51, 12, 19, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, -105, 68, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_TEST_UNTIED, 126, 61, 100, 93, 25, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_REQ_BIND, -127, 79, -36, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_SEND_NEWS_CONTENT, -18, CommandCode.COMMAND_TEST_REQUEST, 20, -34, 94, 11, -37, CommandCode.COMMAND_RET_CHATAI, 50, 58, 10, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 6, CommandCode.COMMAND_RET_HR_DATA, 92, -62, -45, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_REQ_UNBIND, -111, -107, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 121, -25, -56, CommandCode.COMMAND_RET_UA_DATA, 109, CommandCode.COMMAND_CON_INTERPRETATION, -43, 78, CommandCode.COMMAND_TEST_GET_MEMORY, 108, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -12, CommandCode.COMMAND_RET_AI_DIAL_INFO, 101, 122, CommandCode.COMMAND_TEST_GET_RAM, 8, -70, 120, CommandCode.COMMAND_RET_PRESSURE_DATA, 46, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_RET_AI_DIAL_CMD, -35, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -67, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 62, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 102, CommandCode.COMMAND_BIND_QR_CODE, 3, -10, 14, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SET_PAYMENT_INFO, 87, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_MARK, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -8, -104, 17, 105, -39, CommandCode.COMMAND_CON_AI_CONFIG, -108, -101, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -50, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_TEST_MOTOR, -119, 13, -65, -26, CommandCode.COMMAND_GET_NOTIFY_TYPE, 104, CommandCode.COMMAND_SEND_NOTIFY, -103, CommandCode.COMMAND_REQ_SPORT_DATA, 15, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_SEND_SOS_CONTACTS, -69, 22};

    /* JADX INFO: renamed from: Si */
    private static final byte[] f87962Si = {CommandCode.COMMAND_GET_CONTACTS, 9, 106, -43, 48, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_BF_DATA, -65, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_MARK, -127, -13, CommandCode.COMMAND_SET_MENS_CYCLE, -5, 124, CommandCode.COMMAND_SEND_CHATAI_OPST, 57, CommandCode.COMMAND_CON_MUSIC, -101, 47, -1, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_REQ_UPDATE_CON, -34, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -53, CommandCode.COMMAND_SEND_SOS_CONTACTS, 123, -108, 50, CommandCode.COMMAND_TEST_CLOSE, -62, CommandCode.COMMAND_RET_SLEEP_DATA, 61, -18, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -107, 11, CommandCode.COMMAND_GET_NOTIFY_TYPE, -6, CommandCode.COMMAND_RET_UPDATE_DATA, 78, 8, 46, CommandCode.COMMAND_TEST_MOTOR, 102, CommandCode.COMMAND_RET_FIRMWA_DATA, -39, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 118, 91, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 109, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -47, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -8, -10, 100, CommandCode.COMMAND_CONRQ_GeoInfo, 104, -104, 22, -44, -92, 92, -52, 93, 101, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -110, 108, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_SEND_CONTACTS, -3, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_REQ_PICTURE_SIZE, 94, 21, CommandCode.COMMAND_SEND_NEWS_CONTENT, 87, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_CON_INTERPRETATION, -99, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 0, CommandCode.COMMAND_CON_AI_RECORD, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 88, 5, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, 6, -48, 44, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_AI_SCHEDULE, -54, 63, 15, 2, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -67, 3, 1, 19, CommandCode.COMMAND_SET_BOOT_ANI, 107, 58, -111, 17, CommandCode.COMMAND_SEND_NOTIFY, 79, 103, -36, CommandCode.COMMAND_RET_AI_DIAL_INFO, -105, -14, -49, -50, -16, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -26, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -106, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_RET_STEP_DATA, -25, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_CON_MAPS, -30, -7, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_SET_PUSH_DIAL, 117, CommandCode.COMMAND_SEND_NAVIGATION, 110, CommandCode.COMMAND_QUERY_QR_CODE, -15, 26, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_UPDATE_RESULT, -119, 111, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_REQ_UNBIND, 14, CommandCode.COMMAND_TEST_GET_FLASH, BTConstants.NOTIFY_TYPE_MEITUAN, -66, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -4, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 62, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_REQ_BADGE_INFO, -46, 121, CommandCode.COMMAND_SET_REAL_SYNCH, -102, -37, CommandCode.COMMAND_REQ_UPDATE, -2, 120, -51, 90, -12, BTConstants.NOTIFY_TYPE_OTHER, -35, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_TRANSLATOR, 7, CommandCode.COMMAND_REP_BADGE_INFO, 49, -79, 18, 16, 89, CommandCode.COMMAND_RET_BATTERY_DATA, -128, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, CommandCode.COMMAND_REQ_BIND, 81, 127, CommandCode.COMMAND_TEST_GET_MEMORY, 25, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 13, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 122, -97, -109, -55, -100, -17, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_RET_CHATAI, 59, 77, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_HEALTH_DETECT, -11, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -56, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -69, 60, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SHAVE_SWITCH, -103, CommandCode.COMMAND_RET_BIND, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SEND_WEATHER, 4, 126, -70, 119, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 105, 20, 99, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_SYNCH_STATE, 12, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, Command.CMD_SET_DEVICE_STORAGE, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 239, 197, 145};

    private static int FFmulX(int i10) {
        return (((i10 & f87963m1) >>> 7) * 27) ^ ((f87964m2 & i10) << 1);
    }

    private static int FFmulX2(int i10) {
        int i11 = (f87967m5 & i10) << 2;
        int i12 = i10 & f87966m4;
        int i13 = i12 ^ (i12 >>> 1);
        return (i13 >>> 5) ^ (i11 ^ (i13 >>> 2));
    }

    private void decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int iLittleEndianToInt = Pack.littleEndianToInt(bArr, i10);
        int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, i10 + 4);
        int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, i10 + 8);
        int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, i10 + 12);
        int i12 = this.ROUNDS;
        int[] iArr2 = iArr[i12];
        char c10 = 0;
        int i13 = iLittleEndianToInt ^ iArr2[0];
        int i14 = 1;
        int i15 = iLittleEndianToInt2 ^ iArr2[1];
        int i16 = iLittleEndianToInt3 ^ iArr2[2];
        int i17 = i12 - 1;
        int iInv_mcol = iLittleEndianToInt4 ^ iArr2[3];
        while (i17 > i14) {
            byte[] bArr3 = f87962Si;
            int iInv_mcol2 = inv_mcol((((bArr3[i13 & 255] & 255) ^ ((bArr3[(iInv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i16 >> 16) & 255] & 255) << 16)) ^ (bArr3[(i15 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][c10];
            int iInv_mcol3 = inv_mcol((((bArr3[i15 & 255] & 255) ^ ((bArr3[(i13 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iInv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr3[(i16 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][i14];
            char c11 = c10;
            int iInv_mcol4 = inv_mcol(((((bArr3[(i15 >> 8) & 255] & 255) << 8) ^ (bArr3[i16 & 255] & 255)) ^ ((bArr3[(i13 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iInv_mcol >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][2];
            int iInv_mcol5 = inv_mcol((((bArr3[iInv_mcol & 255] & 255) ^ ((bArr3[(i16 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr3[(i13 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN));
            int i18 = i17 - 1;
            int i19 = iInv_mcol5 ^ iArr[i17][3];
            int iInv_mcol6 = inv_mcol((((bArr3[iInv_mcol2 & 255] & 255) ^ ((bArr3[(i19 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iInv_mcol4 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iInv_mcol3 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i18][c11];
            int iInv_mcol7 = inv_mcol((((bArr3[iInv_mcol3 & 255] & 255) ^ ((bArr3[(iInv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i19 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iInv_mcol4 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i18][i14];
            int i20 = i14;
            int iInv_mcol8 = inv_mcol(((((bArr3[(iInv_mcol3 >> 8) & 255] & 255) << 8) ^ (bArr3[iInv_mcol4 & 255] & 255)) ^ ((bArr3[(iInv_mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr3[(i19 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i18][2];
            i17 -= 2;
            iInv_mcol = inv_mcol((((bArr3[i19 & 255] & 255) ^ ((bArr3[(iInv_mcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iInv_mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iInv_mcol2 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i18][3];
            c10 = c11;
            i13 = iInv_mcol6;
            i15 = iInv_mcol7;
            i16 = iInv_mcol8;
            i14 = i20;
        }
        char c12 = c10;
        int i21 = i14;
        byte[] bArr4 = f87962Si;
        int iInv_mcol9 = inv_mcol((((bArr4[i13 & 255] & 255) ^ ((bArr4[(iInv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i16 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i15 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][c12];
        int iInv_mcol10 = inv_mcol((((bArr4[i15 & 255] & 255) ^ ((bArr4[(i13 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iInv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr4[(i16 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][i21];
        int iInv_mcol11 = inv_mcol((((bArr4[i16 & 255] & 255) ^ ((bArr4[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i13 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iInv_mcol >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][2];
        int iInv_mcol12 = inv_mcol((((bArr4[iInv_mcol & 255] & 255) ^ ((bArr4[(i16 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i13 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][3];
        int i22 = (((bArr4[iInv_mcol9 & 255] & 255) ^ ((bArr4[(iInv_mcol12 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iInv_mcol11 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iInv_mcol10 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN);
        int[] iArr3 = iArr[c12];
        int i23 = i22 ^ iArr3[c12];
        int i24 = ((((bArr4[iInv_mcol10 & 255] & 255) ^ ((bArr4[(iInv_mcol9 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iInv_mcol12 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iInv_mcol11 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr3[i21];
        int i25 = ((((bArr4[iInv_mcol11 & 255] & 255) ^ ((bArr4[(iInv_mcol10 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iInv_mcol9 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iInv_mcol12 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr3[2];
        int i26 = ((((bArr4[iInv_mcol12 & 255] & 255) ^ ((bArr4[(iInv_mcol11 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iInv_mcol10 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iInv_mcol9 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr3[3];
        Pack.intToLittleEndian(i23, bArr2, i11);
        Pack.intToLittleEndian(i24, bArr2, i11 + 4);
        Pack.intToLittleEndian(i25, bArr2, i11 + 8);
        Pack.intToLittleEndian(i26, bArr2, i11 + 12);
    }

    private void encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int iLittleEndianToInt = Pack.littleEndianToInt(bArr, i10);
        int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, i10 + 4);
        int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, i10 + 8);
        int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, i10 + 12);
        char c10 = 0;
        int[] iArr2 = iArr[0];
        int i12 = iLittleEndianToInt ^ iArr2[0];
        int i13 = 1;
        int i14 = iLittleEndianToInt2 ^ iArr2[1];
        int i15 = iLittleEndianToInt3 ^ iArr2[2];
        int iMcol = iLittleEndianToInt4 ^ iArr2[3];
        int i16 = 1;
        while (i16 < this.ROUNDS - i13) {
            byte[] bArr3 = f87961S;
            int iMcol2 = mcol((((bArr3[i12 & 255] & 255) ^ ((bArr3[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iMcol >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][c10];
            int iMcol3 = mcol((((bArr3[i14 & 255] & 255) ^ ((bArr3[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iMcol >> 16) & 255] & 255) << 16)) ^ (bArr3[(i12 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][i13];
            char c11 = c10;
            int iMcol4 = mcol(((((bArr3[(iMcol >> 8) & 255] & 255) << 8) ^ (bArr3[i15 & 255] & 255)) ^ ((bArr3[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr3[(i14 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][2];
            int iMcol5 = mcol((((bArr3[iMcol & 255] & 255) ^ ((bArr3[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr3[(i15 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN));
            int i17 = i16 + 1;
            int i18 = iMcol5 ^ iArr[i16][3];
            int iMcol6 = mcol((((bArr3[iMcol2 & 255] & 255) ^ ((bArr3[(iMcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iMcol4 >> 16) & 255] & 255) << 16)) ^ (bArr3[(i18 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][c11];
            int iMcol7 = mcol((((bArr3[iMcol3 & 255] & 255) ^ ((bArr3[(iMcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i18 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iMcol2 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][i13];
            int i19 = i13;
            int iMcol8 = mcol(((((bArr3[(i18 >> 8) & 255] & 255) << 8) ^ (bArr3[iMcol4 & 255] & 255)) ^ ((bArr3[(iMcol2 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iMcol3 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][2];
            i16 += 2;
            iMcol = mcol((((bArr3[i18 & 255] & 255) ^ ((bArr3[(iMcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iMcol3 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iMcol4 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i17][3];
            c10 = c11;
            i12 = iMcol6;
            i14 = iMcol7;
            i15 = iMcol8;
            i13 = i19;
        }
        char c12 = c10;
        int i20 = i13;
        byte[] bArr4 = f87961S;
        int iMcol9 = mcol((((bArr4[i12 & 255] & 255) ^ ((bArr4[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iMcol >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][c12];
        int iMcol10 = mcol((((bArr4[i14 & 255] & 255) ^ ((bArr4[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iMcol >> 16) & 255] & 255) << 16)) ^ (bArr4[(i12 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][i20];
        int iMcol11 = mcol((((bArr4[i15 & 255] & 255) ^ ((bArr4[(iMcol >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i14 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][2];
        int iMcol12 = mcol((((bArr4[iMcol & 255] & 255) ^ ((bArr4[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i15 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr[i16][3];
        int i21 = (((bArr4[iMcol9 & 255] & 255) ^ ((bArr4[(iMcol10 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iMcol11 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iMcol12 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN);
        int[] iArr3 = iArr[i16 + 1];
        int i22 = i21 ^ iArr3[c12];
        int i23 = ((((bArr4[iMcol10 & 255] & 255) ^ ((bArr4[(iMcol11 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iMcol12 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iMcol9 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr3[i20];
        int i24 = iArr3[2] ^ ((((bArr4[iMcol11 & 255] & 255) ^ ((bArr4[(iMcol12 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iMcol9 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iMcol10 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN));
        int i25 = ((((bArr4[iMcol12 & 255] & 255) ^ ((bArr4[(iMcol9 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(iMcol10 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iMcol11 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ iArr3[3];
        Pack.intToLittleEndian(i22, bArr2, i11);
        Pack.intToLittleEndian(i23, bArr2, i11 + 4);
        Pack.intToLittleEndian(i24, bArr2, i11 + 8);
        Pack.intToLittleEndian(i25, bArr2, i11 + 12);
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z10) {
        int i10;
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            C16412h0.m82600a("Key length not 128/192/256 bits.");
            return null;
        }
        int i11 = length >>> 2;
        this.ROUNDS = i11 + 6;
        int i12 = 1;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11 + 7, 4);
        char c10 = 3;
        if (i11 == 4) {
            i10 = 1;
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt;
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt2;
            int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt3;
            int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt4;
            for (int i13 = 1; i13 <= 10; i13++) {
                iLittleEndianToInt ^= subWord(shift(iLittleEndianToInt4, 8)) ^ rcon[i13 - 1];
                int[] iArr2 = iArr[i13];
                iArr2[0] = iLittleEndianToInt;
                iLittleEndianToInt2 ^= iLittleEndianToInt;
                iArr2[1] = iLittleEndianToInt2;
                iLittleEndianToInt3 ^= iLittleEndianToInt2;
                iArr2[2] = iLittleEndianToInt3;
                iLittleEndianToInt4 ^= iLittleEndianToInt3;
                iArr2[3] = iLittleEndianToInt4;
            }
        } else if (i11 == 6) {
            i10 = 1;
            int iLittleEndianToInt5 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt5;
            int iLittleEndianToInt6 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt6;
            int iLittleEndianToInt7 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt7;
            int iLittleEndianToInt8 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt8;
            int iLittleEndianToInt9 = Pack.littleEndianToInt(bArr, 16);
            int iLittleEndianToInt10 = Pack.littleEndianToInt(bArr, 20);
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int[] iArr3 = iArr[i14];
                iArr3[0] = iLittleEndianToInt9;
                iArr3[1] = iLittleEndianToInt10;
                int iSubWord = iLittleEndianToInt5 ^ (subWord(shift(iLittleEndianToInt10, 8)) ^ i15);
                int[] iArr4 = iArr[i14];
                iArr4[2] = iSubWord;
                int i16 = iLittleEndianToInt6 ^ iSubWord;
                iArr4[3] = i16;
                int i17 = iLittleEndianToInt7 ^ i16;
                int[] iArr5 = iArr[i14 + 1];
                iArr5[0] = i17;
                int i18 = iLittleEndianToInt8 ^ i17;
                iArr5[1] = i18;
                int i19 = iLittleEndianToInt9 ^ i18;
                iArr5[2] = i19;
                int i20 = iLittleEndianToInt10 ^ i19;
                iArr5[3] = i20;
                int iSubWord2 = subWord(shift(i20, 8)) ^ (i15 << 1);
                i15 <<= 2;
                iLittleEndianToInt5 = iSubWord ^ iSubWord2;
                int[] iArr6 = iArr[i14 + 2];
                iArr6[0] = iLittleEndianToInt5;
                iLittleEndianToInt6 = i16 ^ iLittleEndianToInt5;
                iArr6[1] = iLittleEndianToInt6;
                iLittleEndianToInt7 = i17 ^ iLittleEndianToInt6;
                iArr6[2] = iLittleEndianToInt7;
                iLittleEndianToInt8 = i18 ^ iLittleEndianToInt7;
                iArr6[3] = iLittleEndianToInt8;
                i14 += 3;
                if (i14 >= 13) {
                    break;
                }
                iLittleEndianToInt9 = i19 ^ iLittleEndianToInt8;
                iLittleEndianToInt10 = i20 ^ iLittleEndianToInt9;
            }
        } else {
            if (i11 != 8) {
                C18248r0.m88772a("Should never get here");
                return null;
            }
            int iLittleEndianToInt11 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt11;
            int iLittleEndianToInt12 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt12;
            int iLittleEndianToInt13 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt13;
            int iLittleEndianToInt14 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt14;
            int iLittleEndianToInt15 = Pack.littleEndianToInt(bArr, 16);
            iArr[1][0] = iLittleEndianToInt15;
            int iLittleEndianToInt16 = Pack.littleEndianToInt(bArr, 20);
            iArr[1][1] = iLittleEndianToInt16;
            int iLittleEndianToInt17 = Pack.littleEndianToInt(bArr, 24);
            iArr[1][2] = iLittleEndianToInt17;
            int iLittleEndianToInt18 = Pack.littleEndianToInt(bArr, 28);
            iArr[1][3] = iLittleEndianToInt18;
            int i21 = 1;
            int i22 = 2;
            while (true) {
                int iSubWord3 = subWord(shift(iLittleEndianToInt18, 8)) ^ i21;
                i21 <<= i12;
                iLittleEndianToInt11 ^= iSubWord3;
                int[] iArr7 = iArr[i22];
                iArr7[0] = iLittleEndianToInt11;
                iLittleEndianToInt12 ^= iLittleEndianToInt11;
                iArr7[i12] = iLittleEndianToInt12;
                iLittleEndianToInt13 ^= iLittleEndianToInt12;
                iArr7[2] = iLittleEndianToInt13;
                iLittleEndianToInt14 ^= iLittleEndianToInt13;
                iArr7[c10] = iLittleEndianToInt14;
                i10 = i12;
                int i23 = i22 + 1;
                char c11 = c10;
                if (i23 >= 15) {
                    break;
                }
                iLittleEndianToInt15 ^= subWord(iLittleEndianToInt14);
                int[] iArr8 = iArr[i23];
                iArr8[0] = iLittleEndianToInt15;
                iLittleEndianToInt16 ^= iLittleEndianToInt15;
                iArr8[i10] = iLittleEndianToInt16;
                iLittleEndianToInt17 ^= iLittleEndianToInt16;
                iArr8[2] = iLittleEndianToInt17;
                iLittleEndianToInt18 ^= iLittleEndianToInt17;
                iArr8[c11] = iLittleEndianToInt18;
                i22 += 2;
                i12 = i10;
                c10 = c11;
            }
        }
        if (!z10) {
            for (int i24 = i10; i24 < this.ROUNDS; i24++) {
                for (int i25 = 0; i25 < 4; i25++) {
                    int[] iArr9 = iArr[i24];
                    iArr9[i25] = inv_mcol(iArr9[i25]);
                }
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i10) {
        int iShift = shift(i10, 8) ^ i10;
        int iFFmulX = i10 ^ FFmulX(iShift);
        int iFFmulX2 = iShift ^ FFmulX2(iFFmulX);
        return iFFmulX ^ (iFFmulX2 ^ shift(iFFmulX2, 16));
    }

    private static int mcol(int i10) {
        int iShift = shift(i10, 8);
        int i11 = i10 ^ iShift;
        return FFmulX(i11) ^ (iShift ^ shift(i11, 16));
    }

    private static int shift(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private static int subWord(int i10) {
        byte[] bArr = f87961S;
        return (bArr[(i10 >> 24) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN) | (bArr[i10 & 255] & 255) | ((bArr[(i10 >> 8) & 255] & 255) << 8) | ((bArr[(i10 >> 16) & 255] & 255) << 16);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "AES";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to AES init - ".concat(cipherParameters.getClass().getName()));
        } else {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z10);
            this.forEncryption = z10;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[][] iArr = this.WorkingKey;
        if (iArr == null) {
            C18248r0.m88772a("AES engine not initialised");
            return 0;
        }
        if (i10 > bArr.length - 16) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 > bArr2.length - 16) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        if (this.forEncryption) {
            encryptBlock(bArr, i10, bArr2, i11, iArr);
        } else {
            decryptBlock(bArr, i10, bArr2, i11, iArr);
        }
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

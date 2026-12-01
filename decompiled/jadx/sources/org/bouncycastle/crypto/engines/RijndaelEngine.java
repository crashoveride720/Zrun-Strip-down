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
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class RijndaelEngine implements BlockCipher {
    private static final int MAXKC = 64;
    private static final int MAXROUNDS = 14;

    /* JADX INFO: renamed from: A0 */
    private long f88028A0;

    /* JADX INFO: renamed from: A1 */
    private long f88029A1;

    /* JADX INFO: renamed from: A2 */
    private long f88030A2;

    /* JADX INFO: renamed from: A3 */
    private long f88031A3;

    /* JADX INFO: renamed from: BC */
    private int f88032BC;
    private long BC_MASK;
    private int ROUNDS;
    private int blockBits;
    private boolean forEncryption;
    private byte[] shifts0SC;
    private byte[] shifts1SC;
    private long[][] workingKey;
    private static final byte[] logtable = {0, 0, 25, 1, 50, 2, 26, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 104, CommandCode.COMMAND_REQ_TEMP_TEST, -18, CommandCode.COMMAND_SEND_NAVIGATION, 3, 100, 4, CommandCode.COMMAND_RET_CHATAI, 14, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_CON_INTERPRETATION, -127, -17, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 8, -56, -8, 105, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_RET_UPDATE, 125, -62, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -7, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_RET_BATTERY_DATA, 106, 77, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -102, -55, 9, 120, 101, 47, CommandCode.COMMAND_SET_BOOT_ANI, 5, CommandCode.COMMAND_RET_SYNCH_STATE, 15, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_RET_HR_DATA, 18, -16, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SET_PAYMENT_INFO, -109, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_CON_AI_CONFIG, -106, CommandCode.COMMAND_CON_AI_SCHEDULE, -37, -67, CommandCode.COMMAND_RET_BS_DATA, -48, -50, -108, 19, 92, -46, -15, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_RET_BF_DATA, 102, -35, -3, 48, -65, 6, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_RET_PRESSURE_DATA, -30, -104, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_CON_TRANSLATOR, -111, 16, 126, 110, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_GET_NOTIFY_TYPE, 58, 107, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_SOS_CONTACTS, -6, CommandCode.COMMAND_CON_MAPS, 61, -70, CommandCode.COMMAND_SEND_WEATHER, 121, 10, 21, -101, -97, 94, -54, 78, -44, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -13, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_TEST_UNTIED, 87, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 88, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_SEND_CONTACTS, -12, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 79, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -43, -25, -26, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_RET_AI_DIAL_CMD, 44, CommandCode.COMMAND_SET_MENS_CYCLE, 117, 122, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 22, 11, -11, 89, -53, 95, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -100, CommandCode.COMMAND_TEST_GET_MEMORY, 81, CommandCode.COMMAND_SET_TEST_MODE, 127, 12, -10, 111, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_GET_NOTIFY_STATE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_REQ_SPORT_DATA, -92, 118, 123, CommandCode.COMMAND_TEST_SET_ADDRESS, -52, -69, 62, 90, -5, CommandCode.COMMAND_REQ_BIND, -79, CommandCode.COMMAND_CONRQ_GeoInfo, 59, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_TEST_MOTOR, 108, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_REQ_DATA, -99, -105, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_RET_BIND, -66, -36, -4, PSSSigner.TRAILER_IMPLICIT, -107, -49, -51, CommandCode.COMMAND_RET_UA_DATA, 63, 91, -47, CommandCode.COMMAND_SHAVE_SWITCH, 57, CommandCode.COMMAND_CON_UPGRADE, 60, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_TEST_LOED, 109, CommandCode.COMMAND_QUERY_QR_CODE, 20, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_MARK, 93, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -14, -45, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 68, 17, -110, -39, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_SET_REAL_SYNCH, 46, -119, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 124, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_RET_OXYGEN_DATA, 119, -103, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_TEST_RESTORE, 103, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -34, CommandCode.COMMAND_RET_UPDATE_RESULT, 49, -2, BTConstants.NOTIFY_TYPE_MEITUAN, 13, 99, CommandCode.COMMAND_CON_AI_RECORD, -128, CommandCode.COMMAND_REQ_UPDATE, -9, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 7};
    private static final byte[] aLogtable = {0, 3, 5, 15, 17, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -1, 26, 46, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -106, CommandCode.COMMAND_TEST_MOTOR, -8, 19, CommandCode.COMMAND_SET_PAYMENT_INFO, 95, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -107, -92, -9, 2, 6, 10, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_RET_STEP_DATA, 102, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_SET_ALIPAY_INFO, 92, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_RET_UA_DATA, 89, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_RET_OXYGEN_DATA, 106, -66, -39, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -26, 49, CommandCode.COMMAND_SHAVE_SWITCH, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, CommandCode.COMMAND_TEST_REQUEST, -45, 110, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -51, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -44, 103, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_RET_CHATAI, 59, 77, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_TEST_CLOSE, -15, 8, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_FIRMWA_DATA, 120, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_MARK, CommandCode.COMMAND_TEST_RESPONSE, -48, 107, -67, -36, 127, -127, -104, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -50, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -37, 118, -102, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_REQ_UPDATE_CON, 87, -7, 16, 48, CommandCode.COMMAND_SEND_CONTACTS, -16, 11, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_RET_BATTERY_DATA, 105, -69, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_TEST_GSENSOR, -2, 25, CommandCode.COMMAND_SEND_WEATHER, 125, CommandCode.COMMAND_CON_SendFileSt, -110, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 47, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -109, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_SET_TEST_MODE, -5, 22, 58, 78, -46, 109, CommandCode.COMMAND_TEST_SET_ADDRESS, -62, 93, -25, 50, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -6, 21, 63, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_RET_UPDATE_DATA, 94, -30, 61, CommandCode.COMMAND_QUERY_QR_CODE, -55, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_REQ_UPDATE, 91, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 44, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -100, -65, CommandCode.COMMAND_REQ_PICTURE_SIZE, 117, -97, -70, -43, 100, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, -17, CommandCode.COMMAND_SEND_HEALTH_DETECT, 126, CommandCode.COMMAND_CON_MUSIC, -99, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_SEND_NAVIGATION, 122, CommandCode.COMMAND_CON_AI_CONFIG, -119, -128, -101, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_RET_UPDATE, 88, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_SLEEP_DATA, 101, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_RET_PRESSURE_DATA, 111, -79, -56, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_SEND_SOS_CONTACTS, -4, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_SYNCH_STATE, 99, CommandCode.COMMAND_TEST_RESTORE, -12, 7, 9, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_REQ_SPORT_DATA, 119, -103, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -53, CommandCode.COMMAND_SEND_NEWS_CONTENT, -54, CommandCode.COMMAND_SEND_STOCK_CONTENT, -49, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -34, 121, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_CONRQ_GeoInfo, -111, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_SEND_CHATAI_OPST, 62, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REQ_BADGE_INFO, 81, -13, 14, 18, CommandCode.COMMAND_RET_BS_DATA, 90, -18, CommandCode.COMMAND_REQ_DATA, 123, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_CON_MAPS, -108, CommandCode.COMMAND_TEST_UNTIED, -14, 13, BTConstants.NOTIFY_TYPE_XMLY, 57, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -35, 124, CommandCode.COMMAND_CON_UPGRADE, -105, CommandCode.COMMAND_TEST_LOED, -3, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_RET_HR_DATA, 108, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_GET_CONTACTS, -10, 1, 3, 5, 15, 17, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -1, 26, 46, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -106, CommandCode.COMMAND_TEST_MOTOR, -8, 19, CommandCode.COMMAND_SET_PAYMENT_INFO, 95, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -107, -92, -9, 2, 6, 10, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_RET_STEP_DATA, 102, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_SET_ALIPAY_INFO, 92, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_RET_UA_DATA, 89, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_RET_OXYGEN_DATA, 106, -66, -39, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -26, 49, CommandCode.COMMAND_SHAVE_SWITCH, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, CommandCode.COMMAND_TEST_REQUEST, -45, 110, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -51, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -44, 103, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_RET_CHATAI, 59, 77, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_TEST_CLOSE, -15, 8, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_FIRMWA_DATA, 120, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_MARK, CommandCode.COMMAND_TEST_RESPONSE, -48, 107, -67, -36, 127, -127, -104, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -50, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -37, 118, -102, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_REQ_UPDATE_CON, 87, -7, 16, 48, CommandCode.COMMAND_SEND_CONTACTS, -16, 11, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_RET_BATTERY_DATA, 105, -69, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_TEST_GSENSOR, -2, 25, CommandCode.COMMAND_SEND_WEATHER, 125, CommandCode.COMMAND_CON_SendFileSt, -110, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 47, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -109, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_SET_TEST_MODE, -5, 22, 58, 78, -46, 109, CommandCode.COMMAND_TEST_SET_ADDRESS, -62, 93, -25, 50, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -6, 21, 63, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_RET_UPDATE_DATA, 94, -30, 61, CommandCode.COMMAND_QUERY_QR_CODE, -55, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_REQ_UPDATE, 91, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 44, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -100, -65, CommandCode.COMMAND_REQ_PICTURE_SIZE, 117, -97, -70, -43, 100, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, -17, CommandCode.COMMAND_SEND_HEALTH_DETECT, 126, CommandCode.COMMAND_CON_MUSIC, -99, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_SEND_NAVIGATION, 122, CommandCode.COMMAND_CON_AI_CONFIG, -119, -128, -101, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_RET_UPDATE, 88, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_SLEEP_DATA, 101, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_RET_PRESSURE_DATA, 111, -79, -56, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_SEND_SOS_CONTACTS, -4, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_SYNCH_STATE, 99, CommandCode.COMMAND_TEST_RESTORE, -12, 7, 9, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_REQ_SPORT_DATA, 119, -103, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -53, CommandCode.COMMAND_SEND_NEWS_CONTENT, -54, CommandCode.COMMAND_SEND_STOCK_CONTENT, -49, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -34, 121, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_CONRQ_GeoInfo, -111, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_SEND_CHATAI_OPST, 62, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REQ_BADGE_INFO, 81, -13, 14, 18, CommandCode.COMMAND_RET_BS_DATA, 90, -18, CommandCode.COMMAND_REQ_DATA, 123, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_CON_MAPS, -108, CommandCode.COMMAND_TEST_UNTIED, -14, 13, BTConstants.NOTIFY_TYPE_XMLY, 57, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -35, 124, CommandCode.COMMAND_CON_UPGRADE, -105, CommandCode.COMMAND_TEST_LOED, -3, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_RET_HR_DATA, 108, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_GET_CONTACTS, -10, 1};

    /* JADX INFO: renamed from: S */
    private static final byte[] f88026S = {99, 124, 119, 123, -14, 107, 111, CommandCode.COMMAND_RET_UPDATE_RESULT, 48, 1, 103, CommandCode.COMMAND_SEND_WEATHER, -2, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 118, -54, CommandCode.COMMAND_CON_MUSIC, -55, 125, -6, 89, CommandCode.COMMAND_QUERY_QR_CODE, -16, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -44, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -100, -92, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_TEST_SET_ADDRESS, -3, -109, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BS_DATA, 63, -9, -52, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -15, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_GeoInfo, 49, 21, 4, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_UPDATE_DATA, BTConstants.NOTIFY_TYPE_MEITUAN, -106, 5, -102, 7, 18, -128, -30, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 117, 9, CommandCode.COMMAND_CON_CALL, 44, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 110, 90, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_GET_CONTACTS, 59, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, 47, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_SHAVE_SWITCH, -47, 0, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SET_REAL_SYNCH, -4, -79, 91, 106, -53, -66, 57, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 88, -49, -48, -17, CommandCode.COMMAND_TEST_GET_FLASH, -5, CommandCode.COMMAND_GET_NOTIFY_STATE, 77, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SEND_STOCK_CONTENT, -7, 2, 127, CommandCode.COMMAND_SEND_CONTACTS, 60, -97, CommandCode.COMMAND_TEST_RESTART, 81, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_CON_AI_SCHEDULE, -110, -99, CommandCode.COMMAND_RET_BF_DATA, -11, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_SYNCH_STATE, 16, -1, -13, -46, -51, 12, 19, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, -105, 68, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_TEST_UNTIED, 126, 61, 100, 93, 25, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_REQ_BIND, -127, 79, -36, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_SEND_NEWS_CONTENT, -18, CommandCode.COMMAND_TEST_REQUEST, 20, -34, 94, 11, -37, CommandCode.COMMAND_RET_CHATAI, 50, 58, 10, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 6, CommandCode.COMMAND_RET_HR_DATA, 92, -62, -45, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_REQ_UNBIND, -111, -107, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 121, -25, -56, CommandCode.COMMAND_RET_UA_DATA, 109, CommandCode.COMMAND_CON_INTERPRETATION, -43, 78, CommandCode.COMMAND_TEST_GET_MEMORY, 108, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -12, CommandCode.COMMAND_RET_AI_DIAL_INFO, 101, 122, CommandCode.COMMAND_TEST_GET_RAM, 8, -70, 120, CommandCode.COMMAND_RET_PRESSURE_DATA, 46, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_RET_AI_DIAL_CMD, -35, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -67, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 62, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 102, CommandCode.COMMAND_BIND_QR_CODE, 3, -10, 14, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SET_PAYMENT_INFO, 87, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_MARK, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -8, -104, 17, 105, -39, CommandCode.COMMAND_CON_AI_CONFIG, -108, -101, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -50, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_TEST_MOTOR, -119, 13, -65, -26, CommandCode.COMMAND_GET_NOTIFY_TYPE, 104, CommandCode.COMMAND_SEND_NOTIFY, -103, CommandCode.COMMAND_REQ_SPORT_DATA, 15, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_SEND_SOS_CONTACTS, -69, 22};

    /* JADX INFO: renamed from: Si */
    private static final byte[] f88027Si = {CommandCode.COMMAND_GET_CONTACTS, 9, 106, -43, 48, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_BF_DATA, -65, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_MARK, -127, -13, CommandCode.COMMAND_SET_MENS_CYCLE, -5, 124, CommandCode.COMMAND_SEND_CHATAI_OPST, 57, CommandCode.COMMAND_CON_MUSIC, -101, 47, -1, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_REQ_UPDATE_CON, -34, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -53, CommandCode.COMMAND_SEND_SOS_CONTACTS, 123, -108, 50, CommandCode.COMMAND_TEST_CLOSE, -62, CommandCode.COMMAND_RET_SLEEP_DATA, 61, -18, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -107, 11, CommandCode.COMMAND_GET_NOTIFY_TYPE, -6, CommandCode.COMMAND_RET_UPDATE_DATA, 78, 8, 46, CommandCode.COMMAND_TEST_MOTOR, 102, CommandCode.COMMAND_RET_FIRMWA_DATA, -39, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 118, 91, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 109, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -47, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -8, -10, 100, CommandCode.COMMAND_CONRQ_GeoInfo, 104, -104, 22, -44, -92, 92, -52, 93, 101, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -110, 108, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_SEND_CONTACTS, -3, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_REQ_PICTURE_SIZE, 94, 21, CommandCode.COMMAND_SEND_NEWS_CONTENT, 87, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_CON_INTERPRETATION, -99, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 0, CommandCode.COMMAND_CON_AI_RECORD, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 88, 5, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, 6, -48, 44, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_AI_SCHEDULE, -54, 63, 15, 2, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -67, 3, 1, 19, CommandCode.COMMAND_SET_BOOT_ANI, 107, 58, -111, 17, CommandCode.COMMAND_SEND_NOTIFY, 79, 103, -36, CommandCode.COMMAND_RET_AI_DIAL_INFO, -105, -14, -49, -50, -16, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -26, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -106, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_RET_STEP_DATA, -25, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_CON_MAPS, -30, -7, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_SET_PUSH_DIAL, 117, CommandCode.COMMAND_SEND_NAVIGATION, 110, CommandCode.COMMAND_QUERY_QR_CODE, -15, 26, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_UPDATE_RESULT, -119, 111, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_REQ_UNBIND, 14, CommandCode.COMMAND_TEST_GET_FLASH, BTConstants.NOTIFY_TYPE_MEITUAN, -66, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -4, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 62, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_REQ_BADGE_INFO, -46, 121, CommandCode.COMMAND_SET_REAL_SYNCH, -102, -37, CommandCode.COMMAND_REQ_UPDATE, -2, 120, -51, 90, -12, BTConstants.NOTIFY_TYPE_OTHER, -35, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_TRANSLATOR, 7, CommandCode.COMMAND_REP_BADGE_INFO, 49, -79, 18, 16, 89, CommandCode.COMMAND_RET_BATTERY_DATA, -128, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, CommandCode.COMMAND_REQ_BIND, 81, 127, CommandCode.COMMAND_TEST_GET_MEMORY, 25, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 13, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 122, -97, -109, -55, -100, -17, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_RET_CHATAI, 59, 77, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_HEALTH_DETECT, -11, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -56, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -69, 60, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SHAVE_SWITCH, -103, CommandCode.COMMAND_RET_BIND, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SEND_WEATHER, 4, 126, -70, 119, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 105, 20, 99, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_SYNCH_STATE, 12, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, Command.CMD_SET_DEVICE_STORAGE, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 239, 197, 145};
    static byte[][] shifts0 = {new byte[]{0, 8, 16, BTConstants.NOTIFY_TYPE_MEITUAN}, new byte[]{0, 8, 16, BTConstants.NOTIFY_TYPE_MEITUAN}, new byte[]{0, 8, 16, BTConstants.NOTIFY_TYPE_MEITUAN}, new byte[]{0, 8, 16, CommandCode.COMMAND_SET_REAL_SYNCH}, new byte[]{0, 8, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SET_REAL_SYNCH}};
    static byte[][] shifts1 = {new byte[]{0, BTConstants.NOTIFY_TYPE_MEITUAN, 16, 8}, new byte[]{0, CommandCode.COMMAND_SET_REAL_SYNCH, BTConstants.NOTIFY_TYPE_MEITUAN, 16}, new byte[]{0, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SET_REAL_SYNCH, BTConstants.NOTIFY_TYPE_MEITUAN}, new byte[]{0, 48, CommandCode.COMMAND_RET_FIRMWA_DATA, BTConstants.NOTIFY_TYPE_MEITUAN}, new byte[]{0, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SET_REAL_SYNCH}};

    public RijndaelEngine(int i10) {
        if (i10 == 128) {
            this.f88032BC = 32;
            this.BC_MASK = 4294967295L;
            this.shifts0SC = shifts0[0];
            this.shifts1SC = shifts1[0];
        } else if (i10 == 160) {
            this.f88032BC = 40;
            this.BC_MASK = 1099511627775L;
            this.shifts0SC = shifts0[1];
            this.shifts1SC = shifts1[1];
        } else if (i10 == 192) {
            this.f88032BC = 48;
            this.BC_MASK = 281474976710655L;
            this.shifts0SC = shifts0[2];
            this.shifts1SC = shifts1[2];
        } else if (i10 == 224) {
            this.f88032BC = 56;
            this.BC_MASK = 72057594037927935L;
            this.shifts0SC = shifts0[3];
            this.shifts1SC = shifts1[3];
        } else {
            if (i10 != 256) {
                C16412h0.m82600a("unknown blocksize to Rijndael");
                throw null;
            }
            this.f88032BC = 64;
            this.BC_MASK = -1L;
            this.shifts0SC = shifts0[4];
            this.shifts1SC = shifts1[4];
        }
        this.blockBits = i10;
    }

    private void InvMixColumn() {
        long jMul0xe = 0;
        long jMul0xe2 = 0;
        long jMul0xe3 = 0;
        long jMul0xe4 = 0;
        for (int i10 = 0; i10 < this.f88032BC; i10 += 8) {
            int i11 = (int) ((this.f88028A0 >> i10) & 255);
            int i12 = (int) ((this.f88029A1 >> i10) & 255);
            int i13 = (int) ((this.f88030A2 >> i10) & 255);
            int i14 = (int) ((this.f88031A3 >> i10) & 255);
            int i15 = -1;
            int i16 = i11 != 0 ? logtable[i11 & 255] & 255 : -1;
            int i17 = i12 != 0 ? logtable[i12 & 255] & 255 : -1;
            int i18 = i13 != 0 ? logtable[i13 & 255] & 255 : -1;
            if (i14 != 0) {
                i15 = logtable[i14 & 255] & 255;
            }
            jMul0xe |= ((long) ((((mul0xe(i16) ^ mul0xb(i17)) ^ mul0xd(i18)) ^ mul0x9(i15)) & 255)) << i10;
            jMul0xe4 |= ((long) ((((mul0xe(i17) ^ mul0xb(i18)) ^ mul0xd(i15)) ^ mul0x9(i16)) & 255)) << i10;
            jMul0xe2 |= ((long) ((((mul0xe(i18) ^ mul0xb(i15)) ^ mul0xd(i16)) ^ mul0x9(i17)) & 255)) << i10;
            jMul0xe3 = (((long) ((((mul0xe(i15) ^ mul0xb(i16)) ^ mul0xd(i17)) ^ mul0x9(i18)) & 255)) << i10) | jMul0xe3;
        }
        this.f88028A0 = jMul0xe;
        this.f88029A1 = jMul0xe4;
        this.f88030A2 = jMul0xe2;
        this.f88031A3 = jMul0xe3;
    }

    private void KeyAddition(long[] jArr) {
        this.f88028A0 ^= jArr[0];
        this.f88029A1 ^= jArr[1];
        this.f88030A2 ^= jArr[2];
        this.f88031A3 ^= jArr[3];
    }

    private void MixColumn() {
        long jMul0x2 = 0;
        long jMul0x3 = 0;
        long jMul0x4 = 0;
        long jMul0x5 = 0;
        for (int i10 = 0; i10 < this.f88032BC; i10 += 8) {
            int i11 = (int) ((this.f88028A0 >> i10) & 255);
            int i12 = (int) ((this.f88029A1 >> i10) & 255);
            int i13 = (int) ((this.f88030A2 >> i10) & 255);
            int i14 = (int) ((this.f88031A3 >> i10) & 255);
            jMul0x2 |= ((long) ((((mul0x2(i11) ^ mul0x3(i12)) ^ i13) ^ i14) & 255)) << i10;
            jMul0x5 |= ((long) ((((mul0x2(i12) ^ mul0x3(i13)) ^ i14) ^ i11) & 255)) << i10;
            jMul0x3 |= ((long) ((((mul0x2(i13) ^ mul0x3(i14)) ^ i11) ^ i12) & 255)) << i10;
            jMul0x4 = (((long) ((((mul0x2(i14) ^ mul0x3(i11)) ^ i12) ^ i13) & 255)) << i10) | jMul0x4;
        }
        this.f88028A0 = jMul0x2;
        this.f88029A1 = jMul0x5;
        this.f88030A2 = jMul0x3;
        this.f88031A3 = jMul0x4;
    }

    private void ShiftRow(byte[] bArr) {
        this.f88029A1 = shift(this.f88029A1, bArr[1]);
        this.f88030A2 = shift(this.f88030A2, bArr[2]);
        this.f88031A3 = shift(this.f88031A3, bArr[3]);
    }

    private void Substitution(byte[] bArr) {
        this.f88028A0 = applyS(this.f88028A0, bArr);
        this.f88029A1 = applyS(this.f88029A1, bArr);
        this.f88030A2 = applyS(this.f88030A2, bArr);
        this.f88031A3 = applyS(this.f88031A3, bArr);
    }

    private long applyS(long j10, byte[] bArr) {
        long j11 = 0;
        for (int i10 = 0; i10 < this.f88032BC; i10 += 8) {
            j11 |= ((long) (bArr[(int) ((j10 >> i10) & 255)] & 255)) << i10;
        }
        return j11;
    }

    private void decryptBlock(long[][] jArr) {
        KeyAddition(jArr[this.ROUNDS]);
        Substitution(f88027Si);
        ShiftRow(this.shifts1SC);
        for (int i10 = this.ROUNDS - 1; i10 > 0; i10--) {
            KeyAddition(jArr[i10]);
            InvMixColumn();
            Substitution(f88027Si);
            ShiftRow(this.shifts1SC);
        }
        KeyAddition(jArr[0]);
    }

    private void encryptBlock(long[][] jArr) {
        KeyAddition(jArr[0]);
        for (int i10 = 1; i10 < this.ROUNDS; i10++) {
            Substitution(f88026S);
            ShiftRow(this.shifts0SC);
            MixColumn();
            KeyAddition(jArr[i10]);
        }
        Substitution(f88026S);
        ShiftRow(this.shifts0SC);
        KeyAddition(jArr[this.ROUNDS]);
    }

    private long[][] generateWorkingKey(byte[] bArr) {
        int i10;
        int i11 = 8;
        int length = bArr.length * 8;
        int i12 = 1;
        int i13 = 0;
        int i14 = 4;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 64);
        long[][] jArr = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 15, 4);
        if (length == 128) {
            i10 = 4;
        } else if (length == 160) {
            i10 = 5;
        } else if (length == 192) {
            i10 = 6;
        } else if (length == 224) {
            i10 = 7;
        } else {
            if (length != 256) {
                C16412h0.m82600a("Key length not 128/160/192/224/256 bits.");
                return null;
            }
            i10 = 8;
        }
        this.ROUNDS = length >= this.blockBits ? i10 + 6 : (this.f88032BC / 8) + 6;
        int i15 = 0;
        int i16 = 0;
        while (i15 < bArr.length) {
            bArr2[i15 % 4][i15 / 4] = bArr[i16];
            i15++;
            i16++;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i10 && i18 < (this.ROUNDS + i12) * (this.f88032BC / i11)) {
            int i19 = i13;
            while (i19 < 4) {
                int i20 = this.f88032BC;
                long[] jArr2 = jArr[i18 / (i20 / 8)];
                jArr2[i19] = (((long) (bArr2[i19][i17] & 255)) << ((i18 * 8) % i20)) | jArr2[i19];
                i19++;
                i12 = i12;
                i11 = i11;
                i13 = i13;
            }
            i17++;
            i18++;
        }
        int i21 = i12;
        int i22 = i13;
        int i23 = i22;
        while (i18 < (this.ROUNDS + 1) * (this.f88032BC / 8)) {
            int i24 = i22;
            while (i24 < i14) {
                byte[] bArr3 = bArr2[i24];
                i24++;
                bArr3[i22] = (byte) (bArr3[i22] ^ f88026S[bArr2[i24 % 4][i10 - 1] & 255]);
            }
            byte[] bArr4 = bArr2[i22];
            int i25 = i23 + 1;
            bArr4[i22] = (byte) (rcon[i23] ^ bArr4[i22]);
            int i26 = i21;
            if (i10 <= 6) {
                while (i26 < i10) {
                    for (int i27 = i22; i27 < i14; i27++) {
                        byte[] bArr5 = bArr2[i27];
                        bArr5[i26] = (byte) (bArr5[i26] ^ bArr5[i26 - 1]);
                    }
                    i26++;
                }
            } else {
                while (i26 < i14) {
                    for (int i28 = i22; i28 < i14; i28++) {
                        byte[] bArr6 = bArr2[i28];
                        bArr6[i26] = (byte) (bArr6[i26] ^ bArr6[i26 - 1]);
                    }
                    i26++;
                }
                for (int i29 = i22; i29 < i14; i29++) {
                    byte[] bArr7 = bArr2[i29];
                    bArr7[i14] = (byte) (bArr7[i14] ^ f88026S[bArr7[3] & 255]);
                }
                for (int i30 = 5; i30 < i10; i30++) {
                    for (int i31 = i22; i31 < i14; i31++) {
                        byte[] bArr8 = bArr2[i31];
                        bArr8[i30] = (byte) (bArr8[i30] ^ bArr8[i30 - 1]);
                    }
                }
            }
            int i32 = i22;
            while (i32 < i10 && i18 < (this.ROUNDS + 1) * (this.f88032BC / 8)) {
                int i33 = i22;
                while (i33 < i14) {
                    int i34 = this.f88032BC;
                    long[] jArr3 = jArr[i18 / (i34 / 8)];
                    jArr3[i33] = (((long) (bArr2[i33][i32] & 255)) << ((i18 * 8) % i34)) | jArr3[i33];
                    i33++;
                    i10 = i10;
                    i14 = 4;
                }
                i32++;
                i18++;
                i14 = 4;
            }
            i23 = i25;
            i10 = i10;
            i14 = 4;
        }
        return jArr;
    }

    private byte mul0x2(int i10) {
        if (i10 != 0) {
            return aLogtable[(logtable[i10] & 255) + 25];
        }
        return (byte) 0;
    }

    private byte mul0x3(int i10) {
        if (i10 != 0) {
            return aLogtable[(logtable[i10] & 255) + 1];
        }
        return (byte) 0;
    }

    private byte mul0x9(int i10) {
        if (i10 >= 0) {
            return aLogtable[i10 + 199];
        }
        return (byte) 0;
    }

    private byte mul0xb(int i10) {
        if (i10 >= 0) {
            return aLogtable[i10 + 104];
        }
        return (byte) 0;
    }

    private byte mul0xd(int i10) {
        if (i10 >= 0) {
            return aLogtable[i10 + 238];
        }
        return (byte) 0;
    }

    private byte mul0xe(int i10) {
        if (i10 >= 0) {
            return aLogtable[i10 + 223];
        }
        return (byte) 0;
    }

    private void packBlock(byte[] bArr, int i10) {
        for (int i11 = 0; i11 != this.f88032BC; i11 += 8) {
            bArr[i10] = (byte) (this.f88028A0 >> i11);
            bArr[i10 + 1] = (byte) (this.f88029A1 >> i11);
            int i12 = i10 + 3;
            bArr[i10 + 2] = (byte) (this.f88030A2 >> i11);
            i10 += 4;
            bArr[i12] = (byte) (this.f88031A3 >> i11);
        }
    }

    private long shift(long j10, int i10) {
        return ((j10 << (this.f88032BC - i10)) | (j10 >>> i10)) & this.BC_MASK;
    }

    private void unpackBlock(byte[] bArr, int i10) {
        this.f88028A0 = bArr[i10] & 255;
        this.f88029A1 = bArr[i10 + 1] & 255;
        int i11 = i10 + 3;
        this.f88030A2 = bArr[i10 + 2] & 255;
        int i12 = i10 + 4;
        this.f88031A3 = bArr[i11] & 255;
        for (int i13 = 8; i13 != this.f88032BC; i13 += 8) {
            this.f88028A0 |= ((long) (bArr[i12] & 255)) << i13;
            this.f88029A1 |= ((long) (bArr[i12 + 1] & 255)) << i13;
            int i14 = i12 + 3;
            this.f88030A2 |= ((long) (bArr[i12 + 2] & 255)) << i13;
            i12 += 4;
            this.f88031A3 |= ((long) (bArr[i14] & 255)) << i13;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Rijndael";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.f88032BC / 2;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to Rijndael init - ".concat(cipherParameters.getClass().getName()));
        } else {
            this.workingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey());
            this.forEncryption = z10;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.workingKey == null) {
            C18248r0.m88772a("Rijndael engine not initialised");
            return 0;
        }
        int i12 = this.f88032BC;
        if ((i12 / 2) + i10 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if ((i12 / 2) + i11 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        boolean z10 = this.forEncryption;
        unpackBlock(bArr, i10);
        long[][] jArr = this.workingKey;
        if (z10) {
            encryptBlock(jArr);
        } else {
            decryptBlock(jArr);
        }
        packBlock(bArr2, i11);
        return this.f88032BC / 2;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    public RijndaelEngine() {
        this(128);
    }
}

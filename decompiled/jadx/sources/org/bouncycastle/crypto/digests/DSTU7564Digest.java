package org.bouncycastle.crypto.digests;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU7564Digest implements ExtendedDigest, Memoable {
    private static final int NB_1024 = 16;
    private static final int NB_512 = 8;
    private static final int NR_1024 = 14;
    private static final int NR_512 = 10;

    /* JADX INFO: renamed from: S0 */
    private static final byte[] f87806S0 = {CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_GET_NOTIFY_STATE, 95, 6, 107, 117, 108, 89, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_CON_SendFileSt, -107, BTConstants.NOTIFY_TYPE_XMLY, -16, CommandCode.COMMAND_SET_GeoInfo, 9, 109, -13, CommandCode.COMMAND_SET_TEMP_DETECT, -53, -55, 77, 44, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 121, CommandCode.COMMAND_RET_CHATAI, -105, -3, 111, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_SEND_STOCK_CONTENT, 57, 62, -35, CommandCode.COMMAND_TEST_GSENSOR, 79, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -102, 14, BTConstants.NOTIFY_TYPE_OTHER, -65, 21, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -46, -109, CommandCode.COMMAND_REQ_BADGE_INFO, -110, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_MARK, CommandCode.COMMAND_RET_BIND, -47, 99, -6, -18, -12, 25, -43, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 88, -92, -69, CommandCode.COMMAND_TEST_MOTOR, -36, -14, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 122, 50, -100, -52, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_CON_AI_SCHEDULE, 110, 4, CommandCode.COMMAND_RET_BATTERY_DATA, 46, -25, -30, 90, -106, 22, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_SEND_WEATHER, -62, 101, 102, 15, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_BIND_QR_CODE, -4, CommandCode.COMMAND_TEST_SET_ADDRESS, 106, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_CONRQ_GeoInfo, -7, 91, -37, CommandCode.COMMAND_RET_BF_DATA, 123, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 59, CommandCode.COMMAND_CON_AI_CONFIG, 119, -70, -11, 20, -97, 8, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -101, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -2, CommandCode.COMMAND_REQ_BIND, 92, CommandCode.COMMAND_REQ_PICTURE_SIZE, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SEND_NEWS_CONTENT, -51, 125, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_TEST_SET_MOTION_STATE, 63, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -119, -1, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_CON_UPGRADE, 105, 58, -99, CommandCode.COMMAND_SET_MENS_CYCLE, -45, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 103, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -34, 93, 48, -111, -79, 120, 17, 1, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 0, 104, -104, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_RET_UPDATE_RESULT, 2, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_REQ_SPORT_DATA, 11, CommandCode.COMMAND_TEST_LOED, 118, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -66, -50, -67, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_SET_BOOT_ANI, 49, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -15, -103, -108, CommandCode.COMMAND_TEST_GET_FLASH, -10, CommandCode.COMMAND_RET_OXYGEN_DATA, 47, -17, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_SET_PAYMENT_INFO, 3, -44, 127, -5, 5, CommandCode.COMMAND_RET_UPDATE, 94, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_SET_REAL_SYNCH, 61, CommandCode.COMMAND_CON_MUSIC, -9, CommandCode.COMMAND_RET_AI_DIAL_INFO, 10, 13, 126, -8, CommandCode.COMMAND_SEND_CONTACTS, 26, CommandCode.COMMAND_REQ_UPDATE_CON, 7, 87, CommandCode.COMMAND_TEST_REQUEST, 60, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_SEND_CHATAI_OPST, -56, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_GET_CONTACTS, 100, 16, -48, -39, 19, 12, 18, CommandCode.COMMAND_REQ_DATA, 81, CommandCode.COMMAND_TEST_RESPONSE, -49, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_CON_INTERPRETATION, -127, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 78, 68, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_RET_PRESSURE_DATA, -26, -54, 124, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -128};

    /* JADX INFO: renamed from: S1 */
    private static final byte[] f87807S1 = {-50, -69, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -110, CommandCode.COMMAND_RET_AI_DIAL_INFO, -53, 19, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 58, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -46, CommandCode.COMMAND_CON_NEW_AI_RECORD, BTConstants.NOTIFY_TYPE_XMLY, -8, CommandCode.COMMAND_GET_NOTIFY_TYPE, 21, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 101, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_RET_UPDATE_RESULT, 92, CommandCode.COMMAND_RET_BS_DATA, -70, -11, 87, 103, CommandCode.COMMAND_CON_INTERPRETATION, 49, -10, 100, 88, CommandCode.COMMAND_MARK, -12, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_TEST_GET_FLASH, 117, 15, 2, -79, CommandCode.COMMAND_SEND_NAVIGATION, 109, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 77, 124, CommandCode.COMMAND_RET_OXYGEN_DATA, 46, -9, 8, 93, 68, 62, -97, 20, -56, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_SOS_CONTACTS, 16, CommandCode.COMMAND_SET_GeoInfo, PSSSigner.TRAILER_IMPLICIT, 26, 107, 105, -13, -67, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -6, -47, -101, 104, 78, 22, -107, -111, -18, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 99, CommandCode.COMMAND_CON_AI_CONFIG, 91, -52, 60, 25, CommandCode.COMMAND_TEST_MOTOR, -127, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 123, -39, 111, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_REQ_BIND, -54, -25, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_BIND_QR_CODE, -3, -106, CommandCode.COMMAND_SEND_STOCK_CONTENT, -4, CommandCode.COMMAND_SEND_NOTIFY, 18, 13, 121, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -119, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_SET_REAL_SYNCH, 48, -36, CommandCode.COMMAND_TEST_SET_ADDRESS, 108, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 63, -105, -44, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_REQ_SPORT_DATA, 6, -92, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_CON_CALL, 95, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_REQ_PICTURE_SIZE, -55, 0, 126, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -65, 17, -43, -100, -49, 14, 10, 61, 81, 125, -109, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -2, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_QUERY_QR_CODE, 9, CommandCode.COMMAND_CONRQ_GeoInfo, 11, CommandCode.COMMAND_CON_AI_SCHEDULE, -99, 106, 7, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -104, BTConstants.NOTIFY_TYPE_MEITUAN, 50, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -17, 59, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_SET_NOTIFY, -1, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_TEST_GET_MEMORY, -26, 120, -7, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SEND_NEWS_CONTENT, -128, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_RET_CHATAI, 12, CommandCode.COMMAND_RET_SLEEP_DATA, 118, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_RET_HR_DATA, 5, -15, 110, -108, CommandCode.COMMAND_RET_FIRMWA_DATA, -102, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_TEST_GSENSOR, 79, 119, -45, CommandCode.COMMAND_CON_MAPS, -30, CommandCode.COMMAND_GET_CONTACTS, -14, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_SEND_CONTACTS, 122, 47, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 57, CommandCode.COMMAND_SET_PAYMENT_INFO, -34, -51, BTConstants.NOTIFY_TYPE_OTHER, -103, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 44, -35, -48, CommandCode.COMMAND_CON_SendFileSt, -66, 94, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 4, CommandCode.COMMAND_REQ_BADGE_INFO, 3, CommandCode.COMMAND_SET_ALIPAY_INFO, -5, -37, 89, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -62, 1, -16, 90, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_TEST_UNTIED, 102, CommandCode.COMMAND_RET_SYNCH_STATE, 127, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SET_MENS_CYCLE};

    /* JADX INFO: renamed from: S2 */
    private static final byte[] f87808S2 = {-109, -39, -102, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -104, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, -4, -70, 106, CommandCode.COMMAND_SEND_NAVIGATION, 2, -97, -36, 81, 89, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SEND_WEATHER, -62, -108, -12, -69, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -44, -51, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 22, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 60, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_SET_GeoInfo, 92, -101, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_TEST_MOTOR, 122, -56, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_RET_CHATAI, -47, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_TEST_CLOSE, 44, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_SEND_CHATAI_OPST, 118, 120, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 9, 59, 14, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -34, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_SET_MENS_CYCLE, 3, 17, 0, CommandCode.COMMAND_RET_UPDATE_DATA, 46, -110, -17, 78, 18, -99, 125, -53, CommandCode.COMMAND_SET_PAYMENT_INFO, 16, -43, 79, CommandCode.COMMAND_MARK, 77, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_REQ_BADGE_INFO, -48, 123, BTConstants.NOTIFY_TYPE_MEITUAN, -105, -45, CommandCode.COMMAND_RET_BS_DATA, -26, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -127, CommandCode.COMMAND_CON_AI_SCHEDULE, 119, -52, -100, CommandCode.COMMAND_TEST_RESPONSE, -30, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_TEST_REQUEST, 47, 21, -92, 124, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_SET_SPORT_MODE, 11, 5, CommandCode.COMMAND_REQ_ALARM_RING, 20, 110, 108, 126, 102, -3, -79, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 94, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_SendFileSt, -55, -16, 93, 109, 63, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_REP_BADGE_INFO, -9, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -128, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, -49, -103, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_SEND_CONTACTS, 15, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, 48, -107, -46, 62, 91, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, 105, 87, BTConstants.NOTIFY_TYPE_OTHER, 7, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_BOOT_ANI, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -50, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -18, 49, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -7, -54, 58, 26, -5, 13, CommandCode.COMMAND_RET_UPDATE, -2, -6, -14, 111, -67, -106, -35, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 8, -13, CommandCode.COMMAND_TEST_GET_RAM, -66, 25, -119, 50, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 100, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_CON_MUSIC, 107, -11, 121, -65, 1, 95, 117, 99, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_RET_SLEEP_DATA, 61, 104, CommandCode.COMMAND_SEND_HEALTH_DETECT, 101, CommandCode.COMMAND_RET_AI_DIAL_CMD, -111, -10, -1, 19, 88, -15, CommandCode.COMMAND_QUERY_QR_CODE, 10, 127, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_TEST_UNTIED, -25, CommandCode.COMMAND_RET_BIND, 90, 6, CommandCode.COMMAND_SEND_NEWS_CONTENT, 68, CommandCode.COMMAND_GET_NOTIFY_TYPE, 4, CommandCode.COMMAND_SET_TEST_MODE, -37, 57, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -8, 12, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 103};

    /* JADX INFO: renamed from: S3 */
    private static final byte[] f87809S3 = {104, CommandCode.COMMAND_CON_INTERPRETATION, -54, 77, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 78, CommandCode.COMMAND_SEND_HEALTH_DETECT, -44, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SET_SPORT_MODE, 25, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_STEP_DATA, 3, CommandCode.COMMAND_SEND_NEWS_CONTENT, 61, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_CON_CALL, 19, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_TEST_SET_ADDRESS, -43, CommandCode.COMMAND_RET_PRESSURE_DATA, 121, -11, -67, 88, 47, 13, 2, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 81, CommandCode.COMMAND_MARK, 17, -14, 62, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 94, -47, 22, 60, 102, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 93, -13, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SET_NOTIFY, -52, CommandCode.COMMAND_RET_AI_DIAL_CMD, -108, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 8, -50, 26, 58, -46, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_RET_BF_DATA, 110, 14, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -12, -7, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 79, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_RET_SLEEP_DATA, -49, 50, -103, 49, 20, CommandCode.COMMAND_TEST_GET_RAM, -18, -56, CommandCode.COMMAND_BIND_QR_CODE, -45, 48, CommandCode.COMMAND_TEST_MOTOR, -110, CommandCode.COMMAND_SEND_NOTIFY, -79, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_REQ_UPDATE_CON, 44, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 68, 21, -3, CommandCode.COMMAND_RET_UA_DATA, -66, 95, CommandCode.COMMAND_TEST_GET_FLASH, -101, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -119, -100, -6, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_RET_AI_DIAL_INFO, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_REQ_UNBIND, 12, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 103, CommandCode.COMMAND_SET_REAL_SYNCH, -37, 124, CommandCode.COMMAND_RET_FIRMWA_DATA, -35, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 91, CommandCode.COMMAND_SET_ALIPAY_INFO, 126, 16, -15, 123, CommandCode.COMMAND_CON_AI_SCHEDULE, 99, CommandCode.COMMAND_SET_TEST_MODE, 5, -102, CommandCode.COMMAND_GET_NOTIFY_STATE, 119, CommandCode.COMMAND_RET_SYNCH_STATE, -65, CommandCode.COMMAND_RET_BATTERY_DATA, 9, CommandCode.COMMAND_RET_UPDATE_DATA, -97, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_REQ_DATA, -62, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_REQ_UPDATE, -92, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_SET_TEMP_DETECT, -5, -1, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -105, 46, -8, 101, -10, 117, 7, 4, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -39, CommandCode.COMMAND_TEST_RESPONSE, -48, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REP_BADGE_INFO, 108, CommandCode.COMMAND_CON_NEW_AI_RECORD, 0, CommandCode.COMMAND_CON_AI_CONFIG, 111, CommandCode.COMMAND_SEND_CONTACTS, 1, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_QUERY_QR_CODE, 63, -51, 105, CommandCode.COMMAND_TEST_LOED, -30, 122, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_REQ_BADGE_INFO, -109, 15, 10, 6, -26, CommandCode.COMMAND_SEND_WEATHER, -106, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 106, 18, CommandCode.COMMAND_CON_UPGRADE, 57, -25, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_CON_MUSIC, -9, -2, -99, CommandCode.COMMAND_CON_SendFileSt, 92, -127, CommandCode.COMMAND_SET_PAYMENT_INFO, -34, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_TEST_RESTORE, -4, -128, -17, -53, -69, 107, 118, -70, 90, 125, 120, 11, -107, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -104, 59, CommandCode.COMMAND_RET_BS_DATA, 100, 109, -36, -16, 89, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, BTConstants.NOTIFY_TYPE_XMLY, 127, -111, CommandCode.COMMAND_TEST_REQUEST, -55, 87, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_RET_BIND};
    private int blockSize;
    private byte[] buf;
    private int bufOff;
    private int columns;
    private int hashSize;
    private long inputBlocks;
    private int rounds;
    private long[] state;
    private long[] tempState1;
    private long[] tempState2;

    public DSTU7564Digest(int i10) {
        int i11;
        if (i10 != 256 && i10 != 384 && i10 != 512) {
            C16412h0.m82600a("Hash size is not recommended. Use 256/384/512 instead");
            throw null;
        }
        this.hashSize = i10 >>> 3;
        if (i10 > 256) {
            this.columns = 16;
            i11 = 14;
        } else {
            this.columns = 8;
            i11 = 10;
        }
        this.rounds = i11;
        int i12 = this.columns;
        int i13 = i12 << 3;
        this.blockSize = i13;
        long[] jArr = new long[i12];
        this.state = jArr;
        jArr[0] = i13;
        this.tempState1 = new long[i12];
        this.tempState2 = new long[i12];
        this.buf = new byte[i13];
    }

    /* JADX INFO: renamed from: P */
    private void m84667P(long[] jArr) {
        for (int i10 = 0; i10 < this.rounds; i10++) {
            long j10 = i10;
            for (int i11 = 0; i11 < this.columns; i11++) {
                jArr[i11] = jArr[i11] ^ j10;
                j10 += 16;
            }
            shiftRows(jArr);
            subBytes(jArr);
            mixColumns(jArr);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m84668Q(long[] jArr) {
        for (int i10 = 0; i10 < this.rounds; i10++) {
            long j10 = (((long) (((this.columns - 1) << 4) ^ i10)) << 56) | 67818912035696883L;
            for (int i11 = 0; i11 < this.columns; i11++) {
                jArr[i11] = jArr[i11] + j10;
                j10 -= 1152921504606846976L;
            }
            shiftRows(jArr);
            subBytes(jArr);
            mixColumns(jArr);
        }
    }

    private void copyIn(DSTU7564Digest dSTU7564Digest) {
        this.hashSize = dSTU7564Digest.hashSize;
        this.blockSize = dSTU7564Digest.blockSize;
        this.rounds = dSTU7564Digest.rounds;
        int i10 = this.columns;
        if (i10 <= 0 || i10 != dSTU7564Digest.columns) {
            this.columns = dSTU7564Digest.columns;
            this.state = Arrays.clone(dSTU7564Digest.state);
            int i11 = this.columns;
            this.tempState1 = new long[i11];
            this.tempState2 = new long[i11];
            this.buf = Arrays.clone(dSTU7564Digest.buf);
        } else {
            System.arraycopy(dSTU7564Digest.state, 0, this.state, 0, i10);
            System.arraycopy(dSTU7564Digest.buf, 0, this.buf, 0, this.blockSize);
        }
        this.inputBlocks = dSTU7564Digest.inputBlocks;
        this.bufOff = dSTU7564Digest.bufOff;
    }

    private static long mixColumn(long j10) {
        long j11 = ((9187201950435737471L & j10) << 1) ^ (((j10 & (-9187201950435737472L)) >>> 7) * 29);
        long jRotate = rotate(8, j10) ^ j10;
        long jRotate2 = (jRotate ^ rotate(16, jRotate)) ^ rotate(48, j10);
        long j12 = (j10 ^ jRotate2) ^ j11;
        return ((rotate(32, (((j12 & 4629771061636907072L) >>> 6) * 29) ^ (((((-9187201950435737472L) & j12) >>> 6) * 29) ^ ((4557430888798830399L & j12) << 2))) ^ jRotate2) ^ rotate(40, j11)) ^ rotate(48, j11);
    }

    private void mixColumns(long[] jArr) {
        for (int i10 = 0; i10 < this.columns; i10++) {
            jArr[i10] = mixColumn(jArr[i10]);
        }
    }

    private void processBlock(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < this.columns; i11++) {
            long jLittleEndianToLong = Pack.littleEndianToLong(bArr, i10);
            i10 += 8;
            this.tempState1[i11] = this.state[i11] ^ jLittleEndianToLong;
            this.tempState2[i11] = jLittleEndianToLong;
        }
        m84667P(this.tempState1);
        m84668Q(this.tempState2);
        for (int i12 = 0; i12 < this.columns; i12++) {
            long[] jArr = this.state;
            jArr[i12] = jArr[i12] ^ (this.tempState1[i12] ^ this.tempState2[i12]);
        }
    }

    private static long rotate(int i10, long j10) {
        return (j10 << (-i10)) | (j10 >>> i10);
    }

    private void shiftRows(long[] jArr) {
        int i10 = this.columns;
        if (i10 == 8) {
            long j10 = jArr[0];
            long j11 = jArr[1];
            long j12 = jArr[2];
            long j13 = jArr[3];
            long j14 = jArr[4];
            long j15 = jArr[5];
            long j16 = jArr[6];
            long j17 = jArr[7];
            long j18 = (j10 ^ j14) & (-4294967296L);
            long j19 = j10 ^ j18;
            long j20 = j14 ^ j18;
            long j21 = (j11 ^ j15) & 72057594021150720L;
            long j22 = j11 ^ j21;
            long j23 = j15 ^ j21;
            long j24 = (j12 ^ j16) & 281474976645120L;
            long j25 = j12 ^ j24;
            long j26 = j16 ^ j24;
            long j27 = (j13 ^ j17) & 1099511627520L;
            long j28 = j13 ^ j27;
            long j29 = j17 ^ j27;
            long j30 = (j19 ^ j25) & (-281470681808896L);
            long j31 = j19 ^ j30;
            long j32 = j25 ^ j30;
            long j33 = (j22 ^ j28) & 72056494543077120L;
            long j34 = j22 ^ j33;
            long j35 = j28 ^ j33;
            long j36 = (j20 ^ j26) & (-281470681808896L);
            long j37 = j20 ^ j36;
            long j38 = j26 ^ j36;
            long j39 = (j23 ^ j29) & 72056494543077120L;
            long j40 = j23 ^ j39;
            long j41 = j29 ^ j39;
            long j42 = (j31 ^ j34) & (-71777214294589696L);
            long j43 = j31 ^ j42;
            long j44 = j34 ^ j42;
            long j45 = (j32 ^ j35) & (-71777214294589696L);
            long j46 = j32 ^ j45;
            long j47 = j35 ^ j45;
            long j48 = (j37 ^ j40) & (-71777214294589696L);
            long j49 = (j38 ^ j41) & (-71777214294589696L);
            jArr[0] = j43;
            jArr[1] = j44;
            jArr[2] = j46;
            jArr[3] = j47;
            jArr[4] = j37 ^ j48;
            jArr[5] = j40 ^ j48;
            jArr[6] = j38 ^ j49;
            jArr[7] = j41 ^ j49;
            return;
        }
        if (i10 != 16) {
            C18248r0.m88772a("unsupported state size: only 512/1024 are allowed");
            return;
        }
        long j50 = jArr[0];
        long j51 = jArr[1];
        long j52 = jArr[2];
        long j53 = jArr[3];
        long j54 = jArr[4];
        long j55 = jArr[5];
        long j56 = jArr[6];
        long j57 = jArr[7];
        long j58 = jArr[8];
        long j59 = jArr[9];
        long j60 = jArr[10];
        long j61 = jArr[11];
        long j62 = jArr[12];
        long j63 = jArr[13];
        long j64 = jArr[14];
        long j65 = jArr[15];
        long j66 = (j50 ^ j58) & (-72057594037927936L);
        long j67 = j50 ^ j66;
        long j68 = j58 ^ j66;
        long j69 = (j51 ^ j59) & (-72057594037927936L);
        long j70 = j51 ^ j69;
        long j71 = j59 ^ j69;
        long j72 = (j52 ^ j60) & (-281474976710656L);
        long j73 = j52 ^ j72;
        long j74 = j60 ^ j72;
        long j75 = (j53 ^ j61) & (-1099511627776L);
        long j76 = j53 ^ j75;
        long j77 = j61 ^ j75;
        long j78 = (j54 ^ j62) & (-4294967296L);
        long j79 = j54 ^ j78;
        long j80 = j62 ^ j78;
        long j81 = (j55 ^ j63) & 72057594021150720L;
        long j82 = j55 ^ j81;
        long j83 = j63 ^ j81;
        long j84 = (j56 ^ j64) & 72057594037862400L;
        long j85 = j56 ^ j84;
        long j86 = j64 ^ j84;
        long j87 = (j57 ^ j65) & 72057594037927680L;
        long j88 = j57 ^ j87;
        long j89 = j65 ^ j87;
        long j90 = (j67 ^ j79) & 72057589742960640L;
        long j91 = j67 ^ j90;
        long j92 = j79 ^ j90;
        long j93 = (j70 ^ j82) & (-16777216);
        long j94 = j70 ^ j93;
        long j95 = j82 ^ j93;
        long j96 = (j73 ^ j85) & (-71776119061282816L);
        long j97 = j73 ^ j96;
        long j98 = j85 ^ j96;
        long j99 = (j76 ^ j88) & (-72056494526300416L);
        long j100 = j76 ^ j99;
        long j101 = j88 ^ j99;
        long j102 = (j68 ^ j80) & 72057589742960640L;
        long j103 = j68 ^ j102;
        long j104 = j80 ^ j102;
        long j105 = (j71 ^ j83) & (-16777216);
        long j106 = j71 ^ j105;
        long j107 = j83 ^ j105;
        long j108 = (j74 ^ j86) & (-71776119061282816L);
        long j109 = j74 ^ j108;
        long j110 = j86 ^ j108;
        long j111 = (j77 ^ j89) & (-72056494526300416L);
        long j112 = j77 ^ j111;
        long j113 = j89 ^ j111;
        long j114 = (j91 ^ j97) & (-281470681808896L);
        long j115 = j91 ^ j114;
        long j116 = j97 ^ j114;
        long j117 = (j94 ^ j100) & 72056494543077120L;
        long j118 = j94 ^ j117;
        long j119 = j100 ^ j117;
        long j120 = (j92 ^ j98) & (-281470681808896L);
        long j121 = j92 ^ j120;
        long j122 = j98 ^ j120;
        long j123 = (j95 ^ j101) & 72056494543077120L;
        long j124 = j95 ^ j123;
        long j125 = j101 ^ j123;
        long j126 = (j103 ^ j109) & (-281470681808896L);
        long j127 = j103 ^ j126;
        long j128 = j109 ^ j126;
        long j129 = (j106 ^ j112) & 72056494543077120L;
        long j130 = j106 ^ j129;
        long j131 = j112 ^ j129;
        long j132 = (j104 ^ j110) & (-281470681808896L);
        long j133 = j104 ^ j132;
        long j134 = j110 ^ j132;
        long j135 = (j107 ^ j113) & 72056494543077120L;
        long j136 = j107 ^ j135;
        long j137 = j113 ^ j135;
        long j138 = (j115 ^ j118) & (-71777214294589696L);
        long j139 = j115 ^ j138;
        long j140 = j118 ^ j138;
        long j141 = (j116 ^ j119) & (-71777214294589696L);
        long j142 = j116 ^ j141;
        long j143 = j119 ^ j141;
        long j144 = (j121 ^ j124) & (-71777214294589696L);
        long j145 = j121 ^ j144;
        long j146 = j124 ^ j144;
        long j147 = (j122 ^ j125) & (-71777214294589696L);
        long j148 = j122 ^ j147;
        long j149 = j125 ^ j147;
        long j150 = (j127 ^ j130) & (-71777214294589696L);
        long j151 = j127 ^ j150;
        long j152 = j130 ^ j150;
        long j153 = (j128 ^ j131) & (-71777214294589696L);
        long j154 = j128 ^ j153;
        long j155 = j131 ^ j153;
        long j156 = (j133 ^ j136) & (-71777214294589696L);
        long j157 = (j134 ^ j137) & (-71777214294589696L);
        jArr[0] = j139;
        jArr[1] = j140;
        jArr[2] = j142;
        jArr[3] = j143;
        jArr[4] = j145;
        jArr[5] = j146;
        jArr[6] = j148;
        jArr[7] = j149;
        jArr[8] = j151;
        jArr[9] = j152;
        jArr[10] = j154;
        jArr[11] = j155;
        jArr[12] = j133 ^ j156;
        jArr[13] = j136 ^ j156;
        jArr[14] = j134 ^ j157;
        jArr[15] = j137 ^ j157;
    }

    private void subBytes(long[] jArr) {
        for (int i10 = 0; i10 < this.columns; i10++) {
            long j10 = jArr[i10];
            int i11 = (int) j10;
            int i12 = (int) (j10 >>> 32);
            byte[] bArr = f87806S0;
            byte b10 = bArr[i11 & 255];
            byte[] bArr2 = f87807S1;
            byte b11 = bArr2[(i11 >>> 8) & 255];
            byte[] bArr3 = f87808S2;
            byte b12 = bArr3[(i11 >>> 16) & 255];
            byte[] bArr4 = f87809S3;
            int i13 = (bArr4[i11 >>> 24] << BTConstants.NOTIFY_TYPE_MEITUAN) | (b10 & 255) | ((b11 & 255) << 8) | ((b12 & 255) << 16);
            byte b13 = bArr[i12 & 255];
            byte b14 = bArr2[(i12 >>> 8) & 255];
            byte b15 = bArr3[(i12 >>> 16) & 255];
            jArr[i10] = (((long) i13) & 4294967295L) | (((long) ((bArr4[i12 >>> 24] << BTConstants.NOTIFY_TYPE_MEITUAN) | (((b13 & 255) | ((b14 & 255) << 8)) | ((b15 & 255) << 16)))) << 32);
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new DSTU7564Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        int i11;
        int i12;
        int i13 = this.bufOff;
        byte[] bArr2 = this.buf;
        int i14 = i13 + 1;
        this.bufOff = i14;
        bArr2[i13] = -128;
        int i15 = this.blockSize - 12;
        int i16 = 0;
        if (i14 > i15) {
            while (true) {
                int i17 = this.bufOff;
                if (i17 >= this.blockSize) {
                    break;
                }
                byte[] bArr3 = this.buf;
                this.bufOff = i17 + 1;
                bArr3[i17] = 0;
            }
            this.bufOff = 0;
            processBlock(this.buf, 0);
        }
        while (true) {
            i11 = this.bufOff;
            if (i11 >= i15) {
                break;
            }
            byte[] bArr4 = this.buf;
            this.bufOff = i11 + 1;
            bArr4[i11] = 0;
        }
        long j10 = (((this.inputBlocks & 4294967295L) * ((long) this.blockSize)) + ((long) i13)) << 3;
        Pack.intToLittleEndian((int) j10, this.buf, i11);
        int i18 = this.bufOff + 4;
        this.bufOff = i18;
        Pack.longToLittleEndian((j10 >>> 32) + (((this.inputBlocks >>> 32) * ((long) this.blockSize)) << 3), this.buf, i18);
        processBlock(this.buf, 0);
        System.arraycopy(this.state, 0, this.tempState1, 0, this.columns);
        m84667P(this.tempState1);
        while (true) {
            i12 = this.columns;
            if (i16 >= i12) {
                break;
            }
            long[] jArr = this.state;
            jArr[i16] = jArr[i16] ^ this.tempState1[i16];
            i16++;
        }
        for (int i19 = i12 - (this.hashSize >>> 3); i19 < this.columns; i19++) {
            Pack.longToLittleEndian(this.state[i19], bArr, i10);
            i10 += 8;
        }
        reset();
        return this.hashSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "DSTU7564";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.blockSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.hashSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        Arrays.fill(this.state, 0L);
        this.state[0] = this.blockSize;
        this.inputBlocks = 0L;
        this.bufOff = 0;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        while (this.bufOff != 0 && i11 > 0) {
            update(bArr[i10]);
            i11--;
            i10++;
        }
        if (i11 > 0) {
            while (i11 >= this.blockSize) {
                processBlock(bArr, i10);
                int i12 = this.blockSize;
                i10 += i12;
                i11 -= i12;
                this.inputBlocks++;
            }
            while (i11 > 0) {
                update(bArr[i10]);
                i11--;
                i10++;
            }
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((DSTU7564Digest) memoable);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        byte[] bArr = this.buf;
        int i10 = this.bufOff;
        int i11 = i10 + 1;
        this.bufOff = i11;
        bArr[i10] = b10;
        if (i11 == this.blockSize) {
            processBlock(bArr, 0);
            this.bufOff = 0;
            this.inputBlocks++;
        }
    }

    public DSTU7564Digest(DSTU7564Digest dSTU7564Digest) {
        copyIn(dSTU7564Digest);
    }
}

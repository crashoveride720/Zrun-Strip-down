package org.bouncycastle.crypto.engines;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.encoders.Hex;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class ARIAEngine implements BlockCipher {
    protected static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: C */
    private static final byte[][] f87968C = {Hex.decodeStrict("517cc1b727220a94fe13abe8fa9a6ee0"), Hex.decodeStrict("6db14acc9e21c820ff28b1d5ef5de2b0"), Hex.decodeStrict("db92371d2126e9700324977504e8c90e")};
    private static final byte[] SB1_sbox = {99, 124, 119, 123, -14, 107, 111, CommandCode.COMMAND_RET_UPDATE_RESULT, 48, 1, 103, CommandCode.COMMAND_SEND_WEATHER, -2, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 118, -54, CommandCode.COMMAND_CON_MUSIC, -55, 125, -6, 89, CommandCode.COMMAND_QUERY_QR_CODE, -16, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -44, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -100, -92, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_TEST_SET_ADDRESS, -3, -109, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BS_DATA, 63, -9, -52, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -15, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_GeoInfo, 49, 21, 4, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_UPDATE_DATA, BTConstants.NOTIFY_TYPE_MEITUAN, -106, 5, -102, 7, 18, -128, -30, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 117, 9, CommandCode.COMMAND_CON_CALL, 44, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 110, 90, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_GET_CONTACTS, 59, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, 47, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_SHAVE_SWITCH, -47, 0, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SET_REAL_SYNCH, -4, -79, 91, 106, -53, -66, 57, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 88, -49, -48, -17, CommandCode.COMMAND_TEST_GET_FLASH, -5, CommandCode.COMMAND_GET_NOTIFY_STATE, 77, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SEND_STOCK_CONTENT, -7, 2, 127, CommandCode.COMMAND_SEND_CONTACTS, 60, -97, CommandCode.COMMAND_TEST_RESTART, 81, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_CON_AI_SCHEDULE, -110, -99, CommandCode.COMMAND_RET_BF_DATA, -11, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_RET_SYNCH_STATE, 16, -1, -13, -46, -51, 12, 19, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, -105, 68, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_TEST_UNTIED, 126, 61, 100, 93, 25, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_REQ_BIND, -127, 79, -36, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_SEND_NEWS_CONTENT, -18, CommandCode.COMMAND_TEST_REQUEST, 20, -34, 94, 11, -37, CommandCode.COMMAND_RET_CHATAI, 50, 58, 10, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 6, CommandCode.COMMAND_RET_HR_DATA, 92, -62, -45, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_REQ_UNBIND, -111, -107, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 121, -25, -56, CommandCode.COMMAND_RET_UA_DATA, 109, CommandCode.COMMAND_CON_INTERPRETATION, -43, 78, CommandCode.COMMAND_TEST_GET_MEMORY, 108, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -12, CommandCode.COMMAND_RET_AI_DIAL_INFO, 101, 122, CommandCode.COMMAND_TEST_GET_RAM, 8, -70, 120, CommandCode.COMMAND_RET_PRESSURE_DATA, 46, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_RET_AI_DIAL_CMD, -35, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -67, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 62, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 102, CommandCode.COMMAND_BIND_QR_CODE, 3, -10, 14, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_SET_PAYMENT_INFO, 87, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_MARK, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -8, -104, 17, 105, -39, CommandCode.COMMAND_CON_AI_CONFIG, -108, -101, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -50, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_TEST_MOTOR, -119, 13, -65, -26, CommandCode.COMMAND_GET_NOTIFY_TYPE, 104, CommandCode.COMMAND_SEND_NOTIFY, -103, CommandCode.COMMAND_REQ_SPORT_DATA, 15, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_SEND_SOS_CONTACTS, -69, 22};
    private static final byte[] SB2_sbox = {-30, 78, CommandCode.COMMAND_SEND_SOS_CONTACTS, -4, -108, -62, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -52, CommandCode.COMMAND_REQ_UNBIND, 13, 106, CommandCode.COMMAND_SEND_NEWS_CONTENT, 60, 77, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -47, 94, -6, 100, -53, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -105, -66, CommandCode.COMMAND_SEND_WEATHER, PSSSigner.TRAILER_IMPLICIT, 119, 46, 3, -45, 25, 89, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_SET_TEMP_DETECT, 6, CommandCode.COMMAND_SEND_NOTIFY, 107, CommandCode.COMMAND_GET_SOS_MAX_COUNT, -16, -103, 105, CommandCode.COMMAND_RET_AI_DIAL_INFO, -100, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_TEST_GET_RAM, 99, CommandCode.COMMAND_SEND_NAVIGATION, -25, -69, 0, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 102, -5, -106, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_CON_MAPS, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 58, 9, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_TEST_GET_FLASH, 15, -18, 16, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_REQ_SPORT_DATA, 127, -12, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, -49, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -111, CommandCode.COMMAND_CON_INTERPRETATION, 120, -56, -107, -7, 47, -50, -51, 8, 122, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_RET_BF_DATA, 92, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_QUERY_QR_CODE, -37, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_REP_BADGE_INFO, -109, -92, 18, CommandCode.COMMAND_SHAVE_SWITCH, -1, CommandCode.COMMAND_CON_SendFileSt, 14, 49, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_SYNCH_STATE, 88, CommandCode.COMMAND_BIND_QR_CODE, 1, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 50, -54, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -79, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 12, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_RET_OXYGEN_DATA, 7, -104, CommandCode.COMMAND_REQ_BIND, -39, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_TEST_RESPONSE, 17, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_CON_AI_RECORD, -67, CommandCode.COMMAND_SET_TEST_MODE, -55, CommandCode.COMMAND_CON_UPGRADE, 4, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_RET_SLEEP_DATA, -15, 79, CommandCode.COMMAND_SEND_CONTACTS, BTConstants.NOTIFY_TYPE_OTHER, 19, -36, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_MARK, 87, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_RET_UPDATE_DATA, 123, 101, 59, 2, CommandCode.COMMAND_CON_AI_SCHEDULE, 62, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_PRESSURE_DATA, -110, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 21, -35, -3, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_TEST_GET_MEMORY, -65, -44, -102, 126, CommandCode.COMMAND_RET_UPDATE_RESULT, 57, 103, -2, 118, -99, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -48, -11, 104, -14, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 5, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SET_BOOT_ANI, -43, 121, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_RESTART, 48, CommandCode.COMMAND_REQ_BADGE_INFO, 81, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_RET_BATTERY_DATA, -10, CommandCode.COMMAND_SET_PAYMENT_INFO, -46, 110, CommandCode.COMMAND_RET_HR_DATA, 22, CommandCode.COMMAND_CON_MUSIC, 95, CommandCode.COMMAND_REQ_PICTURE_SIZE, -26, 117, CommandCode.COMMAND_TEST_LOED, -17, 44, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_SET_PUSH_DIAL, -97, 93, 111, -128, 10, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 68, -101, 108, CommandCode.COMMAND_CON_NEW_AI_RECORD, 11, 91, CommandCode.COMMAND_REQ_TEMP_TEST, 125, 90, CommandCode.COMMAND_GET_CONTACTS, -13, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_TEST_MOTOR, -9, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_REQ_ALARM_RING, 63, 124, 109, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 20, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_TEST_RESTORE, 61, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -8, -119, -34, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 26, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -70, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -127};
    private static final byte[] SB3_sbox = {CommandCode.COMMAND_GET_CONTACTS, 9, 106, -43, 48, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_BF_DATA, -65, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_MARK, -127, -13, CommandCode.COMMAND_SET_MENS_CYCLE, -5, 124, CommandCode.COMMAND_SEND_CHATAI_OPST, 57, CommandCode.COMMAND_CON_MUSIC, -101, 47, -1, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_REQ_UPDATE_CON, -34, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -53, CommandCode.COMMAND_SEND_SOS_CONTACTS, 123, -108, 50, CommandCode.COMMAND_TEST_CLOSE, -62, CommandCode.COMMAND_RET_SLEEP_DATA, 61, -18, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -107, 11, CommandCode.COMMAND_GET_NOTIFY_TYPE, -6, CommandCode.COMMAND_RET_UPDATE_DATA, 78, 8, 46, CommandCode.COMMAND_TEST_MOTOR, 102, CommandCode.COMMAND_RET_FIRMWA_DATA, -39, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 118, 91, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 109, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -47, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -8, -10, 100, CommandCode.COMMAND_CONRQ_GeoInfo, 104, -104, 22, -44, -92, 92, -52, 93, 101, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -110, 108, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_SEND_CONTACTS, -3, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_REQ_PICTURE_SIZE, 94, 21, CommandCode.COMMAND_SEND_NEWS_CONTENT, 87, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_CON_INTERPRETATION, -99, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 0, CommandCode.COMMAND_CON_AI_RECORD, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, CommandCode.COMMAND_SEND_CHATAI_REQTXT, 88, 5, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, 6, -48, 44, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_CON_AI_SCHEDULE, -54, 63, 15, 2, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -67, 3, 1, 19, CommandCode.COMMAND_SET_BOOT_ANI, 107, 58, -111, 17, CommandCode.COMMAND_SEND_NOTIFY, 79, 103, -36, CommandCode.COMMAND_RET_AI_DIAL_INFO, -105, -14, -49, -50, -16, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -26, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -106, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_RET_STEP_DATA, -25, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_CON_MAPS, -30, -7, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_SET_PUSH_DIAL, 117, CommandCode.COMMAND_SEND_NAVIGATION, 110, CommandCode.COMMAND_QUERY_QR_CODE, -15, 26, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_UPDATE_RESULT, -119, 111, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_REQ_UNBIND, 14, CommandCode.COMMAND_TEST_GET_FLASH, BTConstants.NOTIFY_TYPE_MEITUAN, -66, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -4, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 62, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_REQ_BADGE_INFO, -46, 121, CommandCode.COMMAND_SET_REAL_SYNCH, -102, -37, CommandCode.COMMAND_REQ_UPDATE, -2, 120, -51, 90, -12, BTConstants.NOTIFY_TYPE_OTHER, -35, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_TRANSLATOR, 7, CommandCode.COMMAND_REP_BADGE_INFO, 49, -79, 18, 16, 89, CommandCode.COMMAND_RET_BATTERY_DATA, -128, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 95, CommandCode.COMMAND_REQ_BIND, 81, 127, CommandCode.COMMAND_TEST_GET_MEMORY, 25, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 13, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 122, -97, -109, -55, -100, -17, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_RET_CHATAI, 59, 77, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SEND_HEALTH_DETECT, -11, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -56, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -69, 60, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SHAVE_SWITCH, -103, CommandCode.COMMAND_RET_BIND, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SEND_WEATHER, 4, 126, -70, 119, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 105, 20, 99, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_RET_SYNCH_STATE, 12, 125};
    private static final byte[] SB4_sbox = {48, 104, -103, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_RET_SYNCH_STATE, 120, CommandCode.COMMAND_SEND_CONTACTS, 57, -37, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 9, CommandCode.COMMAND_REQ_UNBIND, 60, 62, 126, 94, CommandCode.COMMAND_CON_AI_CONFIG, -15, CommandCode.COMMAND_SET_TEST_MODE, -52, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_SET_TEMP_DETECT, -5, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_CON_INTERPRETATION, -127, 101, -11, -119, -53, -99, 119, CommandCode.COMMAND_REQ_BADGE_INFO, 87, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, BTConstants.NOTIFY_TYPE_XMLY, -44, CommandCode.COMMAND_SET_NOTIFY, 26, 77, CommandCode.COMMAND_REQ_UPDATE, 99, 108, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_TEST_SET_ADDRESS, -56, 100, 106, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_RET_BF_DATA, -104, 12, -12, -101, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, 127, CommandCode.COMMAND_RET_STEP_DATA, 118, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -35, 58, 11, 88, 103, CommandCode.COMMAND_CON_TRANSLATOR, 6, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_SET_PAYMENT_INFO, 13, 1, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_CON_AI_RECORD, -62, -26, 95, 2, CommandCode.COMMAND_RET_HR_DATA, 117, -109, 102, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SEND_CHATAI_RESTXT, -30, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SET_GeoInfo, 16, -50, 122, CommandCode.COMMAND_RET_AI_DIAL_CMD, 8, 44, 18, -105, 50, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_RET_BATTERY_DATA, 10, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_SEND_NAVIGATION, -17, -54, -39, CommandCode.COMMAND_TEST_REQUEST, -6, -36, 49, 107, -47, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 25, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -67, 81, -106, -18, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_REQ_PICTURE_SIZE, -1, -51, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_RET_BS_DATA, -66, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_GET_CONTACTS, -8, -69, 14, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_BIND_QR_CODE, 105, -102, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_MARK, 92, 4, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_SET_ALIPAY_INFO, 21, 121, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_TEST_UNTIED, -34, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_TEST_GET_RAM, -110, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -46, -70, 93, -13, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -65, -92, 59, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 68, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_SEND_WEATHER, -4, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 111, -43, -10, 20, -2, 124, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 90, 125, -3, 47, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_CON_CALL, 22, CommandCode.COMMAND_TEST_RESTORE, -111, BTConstants.NOTIFY_TYPE_OTHER, 5, -107, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_RET_UPDATE, 91, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_CON_MAPS, 109, 19, 7, 79, 78, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 15, -55, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_CLOSE, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_RET_AI_DIAL_MAKE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_CON_NEW_AI_RECORD, 123, -49, 89, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_TEST_MOTOR, -7, CommandCode.COMMAND_REQ_SPORT_DATA, -14, -79, 0, -108, CommandCode.COMMAND_RET_UA_DATA, -97, -48, 46, -100, 110, CommandCode.COMMAND_RET_FIRMWA_DATA, 63, -128, -16, 61, -45, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_SET_BOOT_ANI, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -25, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_RET_AI_DIAL_INFO, -9, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 17, CommandCode.COMMAND_REQ_TEMP_TEST, 3, CommandCode.COMMAND_TEST_LOED, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, CommandCode.COMMAND_REQ_BIND};
    private byte[][] roundKeys;

    /* JADX INFO: renamed from: A */
    public static void m84720A(byte[] bArr) {
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        byte b14 = bArr[4];
        byte b15 = bArr[5];
        byte b16 = bArr[6];
        byte b17 = bArr[7];
        byte b18 = bArr[8];
        byte b19 = bArr[9];
        byte b20 = bArr[10];
        byte b21 = bArr[11];
        byte b22 = bArr[12];
        byte b23 = bArr[13];
        byte b24 = bArr[14];
        byte b25 = bArr[15];
        bArr[0] = (byte) ((((((b13 ^ b14) ^ b16) ^ b18) ^ b19) ^ b23) ^ b24);
        bArr[1] = (byte) ((((((b12 ^ b15) ^ b17) ^ b18) ^ b19) ^ b22) ^ b25);
        bArr[2] = (byte) ((((((b11 ^ b14) ^ b16) ^ b20) ^ b21) ^ b22) ^ b25);
        bArr[3] = (byte) ((((((b10 ^ b15) ^ b17) ^ b20) ^ b21) ^ b23) ^ b24);
        int i10 = b10 ^ b12;
        bArr[4] = (byte) (((((i10 ^ b15) ^ b18) ^ b21) ^ b24) ^ b25);
        int i11 = b11 ^ b13;
        bArr[5] = (byte) (((((i11 ^ b14) ^ b19) ^ b20) ^ b24) ^ b25);
        bArr[6] = (byte) (((((i10 ^ b17) ^ b19) ^ b20) ^ b22) ^ b23);
        bArr[7] = (byte) (((((i11 ^ b16) ^ b18) ^ b21) ^ b22) ^ b23);
        int i12 = b10 ^ b11;
        bArr[8] = (byte) (((((i12 ^ b14) ^ b17) ^ b20) ^ b23) ^ b25);
        bArr[9] = (byte) (((((i12 ^ b15) ^ b16) ^ b21) ^ b22) ^ b24);
        int i13 = b12 ^ b13;
        bArr[10] = (byte) (((((i13 ^ b15) ^ b16) ^ b18) ^ b23) ^ b25);
        bArr[11] = (byte) (((((i13 ^ b14) ^ b17) ^ b19) ^ b22) ^ b24);
        int i14 = b11 ^ b12;
        bArr[12] = (byte) (((((i14 ^ b16) ^ b17) ^ b19) ^ b21) ^ b22);
        int i15 = b10 ^ b13;
        bArr[13] = (byte) (((((i15 ^ b16) ^ b17) ^ b18) ^ b20) ^ b23);
        bArr[14] = (byte) (((((i15 ^ b14) ^ b15) ^ b19) ^ b21) ^ b24);
        bArr[15] = (byte) (((((i14 ^ b14) ^ b15) ^ b18) ^ b20) ^ b25);
    }

    /* JADX INFO: renamed from: FE */
    public static void m84721FE(byte[] bArr, byte[] bArr2) {
        xor(bArr, bArr2);
        SL2(bArr);
        m84720A(bArr);
    }

    /* JADX INFO: renamed from: FO */
    public static void m84722FO(byte[] bArr, byte[] bArr2) {
        xor(bArr, bArr2);
        SL1(bArr);
        m84720A(bArr);
    }

    public static byte SB1(byte b10) {
        return SB1_sbox[b10 & 255];
    }

    public static byte SB2(byte b10) {
        return SB2_sbox[b10 & 255];
    }

    public static byte SB3(byte b10) {
        return SB3_sbox[b10 & 255];
    }

    public static byte SB4(byte b10) {
        return SB4_sbox[b10 & 255];
    }

    public static void SL1(byte[] bArr) {
        bArr[0] = SB1(bArr[0]);
        bArr[1] = SB2(bArr[1]);
        bArr[2] = SB3(bArr[2]);
        bArr[3] = SB4(bArr[3]);
        bArr[4] = SB1(bArr[4]);
        bArr[5] = SB2(bArr[5]);
        bArr[6] = SB3(bArr[6]);
        bArr[7] = SB4(bArr[7]);
        bArr[8] = SB1(bArr[8]);
        bArr[9] = SB2(bArr[9]);
        bArr[10] = SB3(bArr[10]);
        bArr[11] = SB4(bArr[11]);
        bArr[12] = SB1(bArr[12]);
        bArr[13] = SB2(bArr[13]);
        bArr[14] = SB3(bArr[14]);
        bArr[15] = SB4(bArr[15]);
    }

    public static void SL2(byte[] bArr) {
        bArr[0] = SB3(bArr[0]);
        bArr[1] = SB4(bArr[1]);
        bArr[2] = SB1(bArr[2]);
        bArr[3] = SB2(bArr[3]);
        bArr[4] = SB3(bArr[4]);
        bArr[5] = SB4(bArr[5]);
        bArr[6] = SB1(bArr[6]);
        bArr[7] = SB2(bArr[7]);
        bArr[8] = SB3(bArr[8]);
        bArr[9] = SB4(bArr[9]);
        bArr[10] = SB1(bArr[10]);
        bArr[11] = SB2(bArr[11]);
        bArr[12] = SB3(bArr[12]);
        bArr[13] = SB4(bArr[13]);
        bArr[14] = SB1(bArr[14]);
        bArr[15] = SB2(bArr[15]);
    }

    public static byte[][] keySchedule(boolean z10, byte[] bArr) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            C16412h0.m82600a("Key length not 128/192/256 bits.");
            return null;
        }
        int i10 = length >>> 3;
        int i11 = i10 - 2;
        byte[][] bArr2 = f87968C;
        byte[] bArr3 = bArr2[i11];
        byte[] bArr4 = bArr2[(i10 - 1) % 3];
        byte[] bArr5 = bArr2[i10 % 3];
        byte[] bArr6 = new byte[16];
        byte[] bArr7 = new byte[16];
        System.arraycopy(bArr, 0, bArr6, 0, 16);
        System.arraycopy(bArr, 16, bArr7, 0, length - 16);
        byte[] bArr8 = new byte[16];
        byte[] bArr9 = new byte[16];
        byte[] bArr10 = new byte[16];
        byte[] bArr11 = new byte[16];
        System.arraycopy(bArr6, 0, bArr8, 0, 16);
        System.arraycopy(bArr8, 0, bArr9, 0, 16);
        m84722FO(bArr9, bArr3);
        xor(bArr9, bArr7);
        System.arraycopy(bArr9, 0, bArr10, 0, 16);
        m84721FE(bArr10, bArr4);
        xor(bArr10, bArr8);
        System.arraycopy(bArr10, 0, bArr11, 0, 16);
        m84722FO(bArr11, bArr5);
        xor(bArr11, bArr9);
        int i12 = i11 * 2;
        int i13 = i12 + 12;
        byte[][] bArr12 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i12 + 13, 16);
        keyScheduleRound(bArr12[0], bArr8, bArr9, 19);
        keyScheduleRound(bArr12[1], bArr9, bArr10, 19);
        keyScheduleRound(bArr12[2], bArr10, bArr11, 19);
        keyScheduleRound(bArr12[3], bArr11, bArr8, 19);
        keyScheduleRound(bArr12[4], bArr8, bArr9, 31);
        keyScheduleRound(bArr12[5], bArr9, bArr10, 31);
        keyScheduleRound(bArr12[6], bArr10, bArr11, 31);
        keyScheduleRound(bArr12[7], bArr11, bArr8, 31);
        keyScheduleRound(bArr12[8], bArr8, bArr9, 67);
        keyScheduleRound(bArr12[9], bArr9, bArr10, 67);
        keyScheduleRound(bArr12[10], bArr10, bArr11, 67);
        keyScheduleRound(bArr12[11], bArr11, bArr8, 67);
        keyScheduleRound(bArr12[12], bArr8, bArr9, 97);
        if (i13 > 12) {
            keyScheduleRound(bArr12[13], bArr9, bArr10, 97);
            keyScheduleRound(bArr12[14], bArr10, bArr11, 97);
            if (i13 > 14) {
                keyScheduleRound(bArr12[15], bArr11, bArr8, 97);
                keyScheduleRound(bArr12[16], bArr8, bArr9, 109);
            }
        }
        if (!z10) {
            reverseKeys(bArr12);
            for (int i14 = 1; i14 < i13; i14++) {
                m84720A(bArr12[i14]);
            }
        }
        return bArr12;
    }

    public static void keyScheduleRound(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        int i13 = 8 - i12;
        int i14 = bArr3[15 - i11] & 255;
        int i15 = 0;
        while (i15 < 16) {
            int i16 = bArr3[(i15 - i11) & 15] & 255;
            bArr[i15] = (byte) (((i14 << i13) | (i16 >>> i12)) ^ (bArr2[i15] & 255));
            i15++;
            i14 = i16;
        }
    }

    public static void reverseKeys(byte[][] bArr) {
        int length = bArr.length;
        int i10 = length / 2;
        int i11 = length - 1;
        for (int i12 = 0; i12 < i10; i12++) {
            byte[] bArr2 = bArr[i12];
            int i13 = i11 - i12;
            bArr[i12] = bArr[i13];
            bArr[i13] = bArr2;
        }
    }

    public static void xor(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "ARIA";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof KeyParameter) {
            this.roundKeys = keySchedule(z10, ((KeyParameter) cipherParameters).getKey());
        } else {
            C16412h0.m82600a("invalid parameter passed to ARIA init - ".concat(cipherParameters.getClass().getName()));
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        if (this.roundKeys == null) {
            C18248r0.m88772a("ARIA engine not initialised");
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
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, i10, bArr3, 0, 16);
        int length = this.roundKeys.length - 3;
        int i12 = 0;
        while (true) {
            byte[][] bArr4 = this.roundKeys;
            if (i12 >= length) {
                m84722FO(bArr3, bArr4[i12]);
                xor(bArr3, this.roundKeys[i12 + 1]);
                SL2(bArr3);
                xor(bArr3, this.roundKeys[i12 + 2]);
                System.arraycopy(bArr3, 0, bArr2, i11, 16);
                return 16;
            }
            int i13 = i12 + 1;
            m84722FO(bArr3, bArr4[i12]);
            i12 += 2;
            m84721FE(bArr3, this.roundKeys[i13]);
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

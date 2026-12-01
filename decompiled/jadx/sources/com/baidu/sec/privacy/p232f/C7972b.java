package com.baidu.sec.privacy.p232f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p062b.C3558d;
import com.baidu.sec.privacy.p228b.C7963b;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7972b {

    /* JADX INFO: renamed from: a */
    public static final int[] f38470a = m42766a(new byte[]{101, 120, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_RET_BIND, 110, 100, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_TEMP_TEST, 50, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_UNBIND, 121, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 101, CommandCode.COMMAND_SET_REAL_SYNCH, 107});

    /* JADX INFO: renamed from: b */
    public static final byte[] f38471b = {CommandCode.COMMAND_RET_STEP_DATA, 120, 93, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 125, 58, CommandCode.COMMAND_TEST_REQUEST, 104, -79, CommandCode.COMMAND_RET_FIRMWA_DATA, 125, CommandCode.COMMAND_GET_CONTACTS, -26, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 124, -100, -25, 25, 17, 88, -127, CommandCode.COMMAND_CON_AI_RECORD, -8, 0, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_SEND_NEWS_CONTENT, -4, -1, -110, -69, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 5, 81, -70, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_MARK, -7, CommandCode.COMMAND_SEND_HEALTH_DETECT, 124, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 47, CommandCode.COMMAND_CON_TRANSLATOR, 124, 20, -14, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -107, -69, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, -101, -8, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_TEST_RESPONSE, 99, CommandCode.COMMAND_CON_UPGRADE, 9, CommandCode.COMMAND_RET_UA_DATA, 107, -18, CommandCode.COMMAND_CON_AI_CONFIG, 5, -79, 58, CommandCode.COMMAND_SET_NOTIFY, -110, -51, 78, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_SEND_STOCK_CONTENT, -51, 63, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_TEST_SET_ADDRESS, 106, CommandCode.COMMAND_SEND_WEATHER, 10, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_MARK, CommandCode.COMMAND_CON_NEW_AI_RECORD, -50, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_MARK, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_UPDATE_DATA, -39, 57, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_SEND_CONTACTS, 89, CommandCode.COMMAND_SEND_HEALTH_DETECT, -25, CommandCode.COMMAND_REQ_SPORT_DATA, -119, -18, CommandCode.COMMAND_TEST_CLOSE, -56, -101, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 59, CommandCode.COMMAND_TEST_RESTORE, -52, 124, CommandCode.COMMAND_SHAVE_SWITCH, 61, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 119, -105, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 102, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 17, -15, -110, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_RET_UPDATE_RESULT, 123, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_SEND_HEALTH_DETECT, 117, 48, 11, 11, -127, 9, 12, CommandCode.COMMAND_REP_BADGE_INFO, 93, -92, -30, -47, -4, 109, -67, 101, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -25, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SET_MENS_CYCLE, -43, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, -50, CommandCode.COMMAND_RET_SYNCH_STATE, -65, 10, CommandCode.COMMAND_TEST_LOED, 5, -49, -36, CommandCode.COMMAND_SET_NOTIFY, -101, 87, -12, 78, CommandCode.COMMAND_RET_SLEEP_DATA, -44, 94, -53, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 107, 117, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -6, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_RET_FIRMWA_DATA, -108, CommandCode.COMMAND_TEST_SET_MOTION_STATE, 110, CommandCode.COMMAND_TEST_RESPONSE, -30, -9, 49, -49, 100, 50, CommandCode.COMMAND_SET_MENS_CYCLE, 20, -97, CommandCode.COMMAND_SET_REAL_SYNCH, -34, -14, 60, -25, CommandCode.COMMAND_SET_PAYMENT_INFO, -97, CommandCode.COMMAND_RET_SLEEP_DATA, -37, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_RET_BS_DATA, 0, -9, -111, CommandCode.COMMAND_RET_UA_DATA, 90, 17, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_GET_CONTACTS, -49, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_REQ_TEMP_TEST, 9, CommandCode.COMMAND_RET_BF_DATA, 92, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_CON_MUSIC, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, CommandCode.COMMAND_CON_AI_CONFIG, -48, 109, CommandCode.COMMAND_REP_BADGE_INFO, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -102, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, -52, 58, 107, CommandCode.COMMAND_GET_NOTIFY_TYPE, -103, CommandCode.COMMAND_RET_SLEEP_DATA, 5, 47, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_REQ_BADGE_INFO, 101, 77, CommandCode.COMMAND_RET_AI_DIAL_VTXT, 4, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_REQ_DATA, -3, CommandCode.COMMAND_RET_SLEEP_DATA, -36, 44, 109, CommandCode.COMMAND_RET_FIRMWA_DATA, -111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, BTConstants.NOTIFY_TYPE_XMLY};

    /* JADX INFO: renamed from: c */
    public static final byte[] f38472c = {0, -70, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -46, -12, -1, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -47, 126, CommandCode.COMMAND_TEST_CLOSE, BTConstants.NOTIFY_TYPE_XMLY, -7, -79, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_GET_CONTACTS, 94, 22, -56, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_SET_ALIPAY_INFO, 103, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_REQ_BADGE_INFO, -3, 60, -16, 92, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_RET_AI_DIAL_CMD, 47, CommandCode.COMMAND_CON_CALL, 16, 17, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_REQ_BIND, 93, 61, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_TEST_REQUEST, -47, 68, 59, -106, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_GET_NOTIFY_STATE, 103, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_TEST_RESTART, -92, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -15, CommandCode.COMMAND_CON_NEW_AI_RECORD, 58, 17, 94, CommandCode.COMMAND_RET_OXYGEN_DATA, -48, CommandCode.COMMAND_RET_SLEEP_DATA, -62, BTConstants.NOTIFY_TYPE_XMLY, -56, -65, -2, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_SEND_NOTIFY, -119, -50, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_TEST_CLOSE, -119, 17, -66, -99, 90, CommandCode.COMMAND_TEST_RESPONSE, -111, CommandCode.COMMAND_REQ_UPDATE, 10, -30, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, -15, 63, CommandCode.COMMAND_QUERY_QR_CODE, -54, -54, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -6, 79, -53, BTConstants.NOTIFY_TYPE_MEITUAN, 79, CommandCode.COMMAND_TEST_GET_USER_CONFIG, BTConstants.NOTIFY_TYPE_MEITUAN, -48, 1, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_RET_UPDATE, 89, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_CON_SendFileSt, -1, CommandCode.COMMAND_SEND_HEALTH_DETECT, 127, -46, 93, 3, 77, -39, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 123, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 20, 89};

    /* JADX INFO: renamed from: d */
    public static final byte[] f38473d = {0, CommandCode.COMMAND_CON_AI_SCHEDULE, 121, CommandCode.COMMAND_SET_PAYMENT_INFO, -39, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -65, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_CON_TRANSLATOR, 122, -49, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 81, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, -13, 46, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_MARK, 59, CommandCode.COMMAND_TEST_GET_USER_CONFIG, CommandCode.COMMAND_RET_UA_DATA, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_REQ_UPDATE_CON, -106, BTConstants.NOTIFY_TYPE_OTHER, 62, -3, CommandCode.COMMAND_RET_BS_DATA, 6, -25, CommandCode.COMMAND_GET_NOTIFY_STATE, 81, CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_REQ_UPDATE_CON, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_REQ_TEMP_TEST, 57, CommandCode.COMMAND_TEST_REQUEST, 9, -25, -62, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SHAVE_SWITCH, -101, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_QUERY_QR_CODE, 91, CommandCode.COMMAND_CON_MAPS, -48, 17, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 121, CommandCode.COMMAND_CON_SendFileSt, 117, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_CON_UPGRADE, 105, 92, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 14, CommandCode.COMMAND_CON_AI_SCHEDULE, 20, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_RET_BS_DATA, 8, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_TEST_LOED, 47, -6, CommandCode.COMMAND_RET_BATTERY_DATA, 17, 10, 61, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_TEST_GET_MEMORY, -109, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SET_ALIPAY_INFO, 9, CommandCode.COMMAND_SET_TEST_MODE, -2, 105, 108, CommandCode.COMMAND_SEND_NEWS_CONTENT, 88, -8, CommandCode.COMMAND_MASSIVE_DIAL_INFO, -35, CommandCode.COMMAND_SET_REAL_SYNCH, -127, -100, CommandCode.COMMAND_RET_UA_DATA, 9, CommandCode.COMMAND_SET_TEST_MODE, 16, 87, -79, -107, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -51, 0, CommandCode.COMMAND_RET_SLEEP_DATA, 61, -70, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REQ_DATA, BTConstants.NOTIFY_TYPE_OTHER, -99, 100, CommandCode.COMMAND_CON_AI_CONFIG, -8, CommandCode.COMMAND_CON_CALL, 68, CommandCode.COMMAND_CONRQ_GeoInfo, 119, -105, -100, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 4, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 46, 117, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -104, 93, -30, 61, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_REQ_DATA, 47, CommandCode.COMMAND_RET_UPDATE, 17, CommandCode.COMMAND_CON_AI_RECORD, -97, -6, -99, -127, -127, -25, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_CON_INTERPRETATION, CommandCode.COMMAND_TEST_SET_ADDRESS, -110, CommandCode.COMMAND_TEST_SET_ADDRESS, 48, CommandCode.COMMAND_SET_MENS_CYCLE, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 89, 47, 104, 9, -104, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 21, 57, 21, CommandCode.COMMAND_RET_AI_DIAL_INFO, 61, 107, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_REQ_BADGE_INFO, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_CON_AI_SCHEDULE, -128, 59, 50, -92, -62, CommandCode.COMMAND_RET_CHATAI, -14, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_CON_NEW_AI_RECORD, CommandCode.COMMAND_RET_PRESSURE_DATA, 110, 78, 63, CommandCode.COMMAND_SET_BOOT_ANI, 59, 8, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_RET_CHATAI_VSTREAM, CommandCode.COMMAND_CON_AI_RECORD, 26, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_TEST_GSENSOR, 125, CommandCode.COMMAND_SEND_NAVIGATION, 94, CommandCode.COMMAND_TEST_MOTOR, CommandCode.COMMAND_GET_NOTIFY_STATE, -34, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 102, -1, 4, CommandCode.COMMAND_CON_NEW_AI_RECORD, 62, -43, -49, 22, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 88, -44, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_REQ_BADGE_INFO, 8, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 127, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_SET_TEMP_DETECT, -54, CommandCode.COMMAND_RET_SLEEP_DATA, -53, 110, CommandCode.COMMAND_RET_BF_DATA, 7, 101, -8, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_GET_NOTIFY_TYPE, -66, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 5, 118, 57, 57, CommandCode.COMMAND_REQ_BIND, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_REQ_ALARM_RING, 103};

    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: all -> 0x007e, FINALLY_INSNS, TRY_LEAVE, TryCatch #5 {all -> 0x007e, blocks: (B:35:0x007a, B:39:0x0082), top: B:53:0x007a }] */
    /* JADX INFO: renamed from: a */
    public static String m42757a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream = null;
        try {
            File fileMo42677a = C7963b.m42681a(context).mo42677a(context.getFilesDir().getParent() + "/.helios/ids/aid/aid.dat");
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileMo42677a);
                try {
                    byte[] bArr = new byte[32];
                    while (true) {
                        int i10 = fileInputStream2.read(bArr);
                        if (i10 <= 0) {
                            String str = new String(m42765a(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())), "UTF-8");
                            try {
                                fileInputStream2.close();
                                byteArrayOutputStream.close();
                                return str;
                            } catch (Throwable th2) {
                                C7973c.m42769a(th2);
                                return str;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    try {
                        C7973c.m42769a(th);
                        if (fileInputStream != null) {
                            try {
                            } catch (Throwable th4) {
                                return "";
                            }
                        }
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (Throwable th5) {
                                C7973c.m42769a(th5);
                            }
                        } else if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public static String m42768b(Context context) {
        try {
            IBinder binder = context.getContentResolver().call(Uri.parse("content://" + context.getPackageName() + ".helios.ipc.default"), "_method_get_bridge", "", new Bundle()).getBinder("bridge_binder");
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.baidu.helios.bridge.multiprocess.IMultiProcessBridge");
            parcelObtain.writeString("aid");
            binder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                return ((Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2)).getString("id");
            }
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static int m42756a(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m42765a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() >= 12) {
            byte[] bArr = new byte[12];
            byteBuffer.get(bArr);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            m42760a(bArr, m42764a(), byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        }
        C3558d.m15416a("data too short");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m42759a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        if (i10 < 0 || byteBuffer2.remaining() < i10 || byteBuffer3.remaining() < i10 || byteBuffer.remaining() < i10) {
            C16412h0.m82600a("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42760a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferM42758a = m42758a(bArr, bArr2, i12 + 32);
            if (i12 == i10) {
                m42759a(byteBuffer, byteBuffer2, byteBufferM42758a, iRemaining % 64);
            } else {
                m42759a(byteBuffer, byteBuffer2, byteBufferM42758a, 64);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m42758a(byte[] bArr, byte[] bArr2, int i10) {
        int[] iArrM42767a = m42767a(m42766a(bArr), m42766a(bArr2), i10);
        int[] iArr = (int[]) iArrM42767a.clone();
        m42761a(iArr);
        for (int i11 = 0; i11 < iArrM42767a.length; i11++) {
            iArrM42767a[i11] = iArrM42767a[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM42767a, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: a */
    public static void m42761a(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            m42762a(iArr, 0, 4, 8, 12);
            m42762a(iArr, 1, 5, 9, 13);
            m42762a(iArr, 2, 6, 10, 14);
            m42762a(iArr, 3, 7, 11, 15);
            m42762a(iArr, 0, 5, 10, 15);
            m42762a(iArr, 1, 6, 11, 12);
            m42762a(iArr, 2, 7, 8, 13);
            m42762a(iArr, 3, 4, 9, 14);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42762a(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int iM42756a = m42756a(i14 ^ iArr[i13], 16);
        iArr[i13] = iM42756a;
        int i15 = iArr[i12] + iM42756a;
        iArr[i12] = i15;
        int iM42756a2 = m42756a(iArr[i11] ^ i15, 12);
        iArr[i11] = iM42756a2;
        int i16 = iArr[i10] + iM42756a2;
        iArr[i10] = i16;
        int iM42756a3 = m42756a(iArr[i13] ^ i16, 8);
        iArr[i13] = iM42756a3;
        int i17 = iArr[i12] + iM42756a3;
        iArr[i12] = i17;
        iArr[i11] = m42756a(iArr[i11] ^ i17, 7);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m42764a() {
        return new BigInteger(f38471b).modPow(new BigInteger(f38472c), new BigInteger(f38473d)).toByteArray();
    }

    /* JADX INFO: renamed from: a */
    public static int[] m42767a(int[] iArr, int[] iArr2, int i10) {
        if (iArr.length == 3) {
            int[] iArr3 = new int[16];
            m42763a(iArr3, iArr2);
            iArr3[12] = i10;
            System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
            return iArr3;
        }
        C3050d0.m13405a("need 96-bit param, but got a %d-bit param", new Object[]{Integer.valueOf(iArr.length * 32)});
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static int[] m42766a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m42763a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f38470a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }
}

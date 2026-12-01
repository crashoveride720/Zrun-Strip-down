package com.baidu.sec.privacy.p232f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.android.common.util.DeviceId;
import com.hjq.permissions.Permission;
import com.iflytek.sparkchain.utils.DataUtil;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.json.JSONArray;
import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C7974d {

    /* JADX INFO: renamed from: a */
    public static int f38478a;

    /* JADX INFO: renamed from: b */
    public final Context f38479b;

    /* JADX INFO: renamed from: c */
    public PublicKey f38480c;

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$a */
    public class a implements Comparator<c> {
        public a(C7974d c7974d) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            int i10 = cVar2.f38483c - cVar.f38483c;
            if (i10 == 0) {
                boolean z10 = cVar.f38482b;
                if (z10 && cVar2.f38482b) {
                    return 0;
                }
                if (z10) {
                    return -1;
                }
                if (cVar2.f38482b) {
                    return 1;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$e */
    public static final class e {
        /* JADX INFO: renamed from: a */
        public static byte[] m42806a() {
            return new byte[]{48, CommandCode.COMMAND_CON_MUSIC, 3, 99, 48, CommandCode.COMMAND_CON_MUSIC, 2, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_SET_TEST_MODE, 3, 2, 1, 2, 2, 4, 106, CommandCode.COMMAND_TEST_GSENSOR, 120, 122, 48, 13, 6, 9, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_CONRQ_GeoInfo, -9, 13, 1, 1, 11, 5, 0, 48, CommandCode.COMMAND_RET_BIND, 49, 11, 48, 9, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 6, 19, 2, 99, 110, 49, 16, 48, 14, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 8, 19, 7, CommandCode.COMMAND_REQ_UNBIND, 101, 105, 106, 105, 110, 103, 49, 16, 48, 14, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 7, 19, 7, 104, CommandCode.COMMAND_RET_BIND, 105, 100, 105, CommandCode.COMMAND_RET_BIND, 110, 49, 14, 48, 12, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 10, 19, 5, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BIND, 105, 100, 117, 49, 14, 48, 12, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 11, 19, 5, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BIND, 105, 100, 117, 49, 14, 48, 12, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 3, 19, 5, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BIND, 105, 100, 117, 48, CommandCode.COMMAND_SET_REAL_SYNCH, BTConstants.NOTIFY_TYPE_XMLY, 13, 49, CommandCode.COMMAND_SET_PAYMENT_INFO, 49, 48, 50, 49, 48, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_UA_DATA, 90, BTConstants.NOTIFY_TYPE_MEITUAN, 15, 50, 48, CommandCode.COMMAND_RET_UA_DATA, 48, 48, CommandCode.COMMAND_RET_UA_DATA, 50, CommandCode.COMMAND_SET_ALIPAY_INFO, 48, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_UA_DATA, 90, 48, CommandCode.COMMAND_RET_BIND, 49, 11, 48, 9, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 6, 19, 2, 99, 110, 49, 16, 48, 14, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 8, 19, 7, CommandCode.COMMAND_REQ_UNBIND, 101, 105, 106, 105, 110, 103, 49, 16, 48, 14, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 7, 19, 7, 104, CommandCode.COMMAND_RET_BIND, 105, 100, 105, CommandCode.COMMAND_RET_BIND, 110, 49, 14, 48, 12, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 10, 19, 5, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BIND, 105, 100, 117, 49, 14, 48, 12, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 11, 19, 5, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BIND, 105, 100, 117, 49, 14, 48, 12, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 4, 3, 19, 5, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BIND, 105, 100, 117, 48, CommandCode.COMMAND_CON_MUSIC, 1, CommandCode.COMMAND_RET_STEP_DATA, 48, 13, 6, 9, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_CONRQ_GeoInfo, -9, 13, 1, 1, 1, 5, 0, 3, CommandCode.COMMAND_CON_MUSIC, 1, 15, 0, 48, CommandCode.COMMAND_CON_MUSIC, 1, 10, 2, CommandCode.COMMAND_CON_MUSIC, 1, 1, 0, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_TEST_RESTORE, -2, CommandCode.COMMAND_SET_MENS_CYCLE, 127, CommandCode.COMMAND_RET_PRESSURE_DATA, -25, CommandCode.COMMAND_SEND_NAVIGATION, 93, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_TEST_SET_ADDRESS, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 61, 108, CommandCode.COMMAND_RET_PRESSURE_DATA, 126, 14, CommandCode.COMMAND_CON_CALL, 125, -55, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_SEND_SOS_CONTACTS, -67, -46, 125, CommandCode.COMMAND_TEST_GSENSOR, -67, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, 0, -6, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_RET_AI_DIAL_CMD, 26, 88, -5, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -105, 49, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -70, CommandCode.COMMAND_RET_CHATAI, 105, -48, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_SEND_STOCK_CONTENT, 102, -111, CommandCode.COMMAND_TEST_GET_USER_CONFIG, 93, -103, -18, 17, CommandCode.COMMAND_RET_UA_DATA, 81, -34, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -13, CommandCode.COMMAND_TEST_GET_FLASH_RECORD2, 6, 91, 10, 48, -56, -1, CommandCode.COMMAND_REQ_SPORT_DATA, 9, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_RET_STEP_DATA, 6, 103, CommandCode.COMMAND_RET_SLEEP_DATA, -51, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -51, 20, -39, -43, -97, CommandCode.COMMAND_MASSIVE_DIAL_INFO, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_CON_UPGRADE, -101, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, -107, CommandCode.COMMAND_TEST_RESTART, -13, CommandCode.COMMAND_TEST_RESPONSE, CommandCode.COMMAND_SEND_CONTACTS, 90, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -119, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_TEST_SET_MOTION_STATE, 118, -128, -12, -108, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 60, -119, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, 110, 61, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_GET_NOTIFY_TYPE, -99, -45, -25, 111, CommandCode.COMMAND_CON_SendFileSt, 25, CommandCode.COMMAND_TEST_REQUEST, 127, 3, CommandCode.COMMAND_REQ_TEMP_TEST, -100, 57, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_TEST_RESPONSE, 121, 59, 19, -8, -109, CommandCode.COMMAND_RET_SYNCH_STATE, -14, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, -105, -127, CommandCode.COMMAND_RET_AI_DIAL_STYLE, 5, 99, CommandCode.COMMAND_TEST_GET_RAM, 22, -99, CommandCode.COMMAND_REQ_TEMP_TEST, 78, -26, 77, -52, CommandCode.COMMAND_SEND_CHATAI_OPST, 121, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 20, 2, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 111, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 2, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, CommandCode.COMMAND_TEST_CLOSE, -54, 81, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_GET_CONTACTS, 50, 124, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, CommandCode.COMMAND_REQ_BIND, 20, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_SET_BOOT_ANI, 105, 90, -70, 120, CommandCode.COMMAND_SEND_NAVIGATION, -110, 12, -15, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_CON_AI_RECORD, CommandCode.COMMAND_SEND_STOCK_CONTENT, -54, -103, -109, CommandCode.COMMAND_CON_UPGRADE, 26, 94, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_MARK, -11, -66, 89, 48, PSSSigner.TRAILER_IMPLICIT, -51, 107, CommandCode.COMMAND_REQ_UPDATE_CON, 12, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_TEST_RESPONSE, 119, 49, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -65, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, -99, 3, CommandCode.COMMAND_TEST_CLOSE, 79, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_TEST_GET_MEMORY, -25, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_REQ_DATA, 110, -25, CommandCode.COMMAND_SET_TEMP_DETECT, 49, 124, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, CommandCode.COMMAND_TEST_RESTORE, 77, -11, CommandCode.COMMAND_TEST_CLOSE, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_RET_UPDATE, 118, CommandCode.COMMAND_RET_AI_DIAL_INFO, -5, CommandCode.COMMAND_CON_UPGRADE, 19, 22, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 78, CommandCode.COMMAND_SET_PUSH_DIAL, 47, -69, 2, 3, 1, 0, 1, CommandCode.COMMAND_TEST_GSENSOR, CommandCode.COMMAND_RET_SYNCH_STATE, 48, BTConstants.NOTIFY_TYPE_OTHER, 48, CommandCode.COMMAND_SET_TEMP_DETECT, 6, 3, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SET_TEMP_DETECT, 14, 4, 22, 4, 20, CommandCode.COMMAND_SET_MENS_CYCLE, -108, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_CON_MUSIC, -103, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 99, 110, -39, 110, CommandCode.COMMAND_CON_CALL, CommandCode.COMMAND_SET_BOOT_ANI, -69, 87, -103, CommandCode.COMMAND_SET_SPORT_MODE, 12, -53, 48, 13, 6, 9, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_CONRQ_GeoInfo, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_CONRQ_GeoInfo, -9, 13, 1, 1, 11, 5, 0, 3, CommandCode.COMMAND_CON_MUSIC, 1, 1, 0, 0, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 0, CommandCode.COMMAND_SEND_CHATAI_REQTXT, CommandCode.COMMAND_REQ_TEMP_TEST, 26, -4, -15, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 127, 14, -101, -48, 121, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, -53, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_RET_AI_DIAL_INFO, 4, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, 49, 106, -15, -44, CommandCode.COMMAND_CON_AI_RECORD, -105, 19, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_SEND_NOTIFY, 92, 21, CommandCode.COMMAND_REQ_TEMP_TEST, 61, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_QUERY_QR_CODE, 91, CommandCode.COMMAND_SET_NOTIFY, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_TEST_REQUEST, -48, 102, 17, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_RET_AI_DIAL_STYLE, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_REQ_TEMP_TEST, BTConstants.NOTIFY_TYPE_XMLY, -104, 107, CommandCode.COMMAND_SEND_NOTIFY, -30, 109, -6, 46, -44, -46, CommandCode.COMMAND_TEST_SET_ADDRESS, -54, -55, 63, 77, -54, -11, -51, CommandCode.COMMAND_SET_BRIGHT_SCREEN, -1, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_TEST_UNTIED, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_RET_AI_DIAL_MAKE, 49, -8, 57, -7, -30, 61, -108, -6, CommandCode.COMMAND_REQ_UPDATE_CON, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_TEST_GSENSOR, 19, -62, CommandCode.COMMAND_TEST_UNTIED, 106, 91, CommandCode.COMMAND_REQ_BIND, -48, 90, CommandCode.COMMAND_RET_UPDATE_RESULT, 46, 104, 111, CommandCode.COMMAND_TEST_RESTART, CommandCode.COMMAND_REQ_TEMP_TEST, -39, CommandCode.COMMAND_RET_FIRMWA_DATA, -36, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, -92, 25, CommandCode.COMMAND_SET_SPORT_MODE, 94, -13, -15, CommandCode.COMMAND_REP_BADGE_INFO, 59, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -111, 104, -50, -3, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_TEST_CLOSE, -43, 61, 105, -3, 57, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_REQ_TEMP_TEST, -3, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 105, -12, 19, 77, CommandCode.COMMAND_TEST_GET_RAM, CommandCode.COMMAND_CON_TRANSLATOR, 121, 108, CommandCode.COMMAND_RET_UPDATE, CommandCode.COMMAND_CON_MUSIC, 46, -43, 14, -56, 21, 47, 63, -104, -7, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, 57, 100, -9, -12, -101, 107, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_REQ_UPDATE, 91, -104, CommandCode.COMMAND_RET_UPDATE_DATA, 0, -7, CommandCode.COMMAND_TEST_REQUEST, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 12, 111, 127, CommandCode.COMMAND_CON_INTERPRETATION, -46, -99, -111, CommandCode.COMMAND_TEST_GSENSOR, -67, CommandCode.COMMAND_REQ_ALARM_RING, -66, CommandCode.COMMAND_SET_REAL_SYNCH, 81, CommandCode.COMMAND_SEND_NEWS_CONTENT, 109, CommandCode.COMMAND_REP_BADGE_INFO, 10, 19, -49, -44, 59, 21, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_SHAVE_SWITCH, -14, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_TEST_RESTART, 120, CommandCode.COMMAND_REQ_BADGE_INFO, -46, 46, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_REQ_DATA, -2, -70, -6, CommandCode.COMMAND_REQ_ALARM_RING, 103, 8, 4, 89, 110, CommandCode.COMMAND_CONRQ_GeoInfo, 68, CommandCode.COMMAND_TEST_GET_FLASH, 62, PSSSigner.TRAILER_IMPLICIT, 13, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_RET_SLEEP_DATA, -52, -6, 106, CommandCode.COMMAND_TEST_RESTORE, 91, -62, -56, -26, CommandCode.COMMAND_SET_MENS_CYCLE, -109, 68, -102, -43, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_CON_MUSIC, -127, 122, -47, -30, CommandCode.COMMAND_SET_TEST_MODE, -2, 78, 44, -92, CommandCode.COMMAND_REQ_PICTURE_SIZE, CommandCode.COMMAND_CON_UPGRADE, -102, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -105, -66, 5, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, -7, CommandCode.COMMAND_RET_BF_DATA};
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$f */
    public static final class f {
        /* JADX INFO: renamed from: a */
        public static byte[] m42807a(byte[] bArr) {
            try {
                return MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1).digest(bArr);
            } catch (Exception e10) {
                C7974d.m42782b(e10);
                return new byte[0];
            }
        }
    }

    static {
        new String(b.m42796a(new byte[]{77, 122, CommandCode.COMMAND_SEND_NOTIFY, 121, 77, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 120, 77, 68, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 61}));
        new String(b.m42796a(new byte[]{90, CommandCode.COMMAND_QUERY_QR_CODE, 108, 106, 100, 87, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 89, 87, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 61}));
    }

    public C7974d(Context context) throws Throwable {
        this.f38479b = context.getApplicationContext();
        m42792c();
    }

    /* JADX INFO: renamed from: d */
    public static String m42784d(String str) {
        return new String(b.m42796a(str.getBytes()));
    }

    /* JADX INFO: renamed from: a */
    public final List<c> m42786a(Intent intent, boolean z10) {
        byte[] bArrM42780a;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.f38479b.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrM42796a = b.m42796a(string.getBytes(DataUtil.UTF8));
                                JSONObject jSONObject = new JSONObject(new String(bArrM42796a));
                                c cVar = new c(null);
                                cVar.f38483c = jSONObject.getInt("priority");
                                cVar.f38481a = resolveInfo.activityInfo.applicationInfo;
                                if (this.f38479b.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.f38482b = true;
                                }
                                if (z10) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i10 = 0; i10 < length; i10++) {
                                            strArr[i10] = jSONArray.getString(i10);
                                        }
                                        if (m42788a(strArr, m42789a(packageInfo.signatures)) && (bArrM42780a = m42780a(b.m42796a(string2.getBytes()), this.f38480c)) != null && Arrays.equals(bArrM42780a, f.m42807a(bArrM42796a))) {
                                            cVar.f38484d = true;
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception e10) {
                        m42782b(e10);
                    }
                }
            }
        }
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m42791b(String str) {
        return this.f38479b.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m42792c() throws Throwable {
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(e.m42806a());
                try {
                    this.f38480c = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream2).getPublicKey();
                    byteArrayInputStream2.close();
                } catch (Exception e10) {
                    e = e10;
                    byteArrayInputStream = byteArrayInputStream2;
                    try {
                        m42782b(e);
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    } catch (Throwable th3) {
                        byteArrayInputStream2 = byteArrayInputStream;
                        th2 = th3;
                        ByteArrayInputStream byteArrayInputStream3 = byteArrayInputStream2;
                        th = th2;
                        byteArrayInputStream = byteArrayInputStream3;
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception e11) {
                                m42782b(e11);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    ByteArrayInputStream byteArrayInputStream4 = byteArrayInputStream2;
                    th = th2;
                    byteArrayInputStream = byteArrayInputStream4;
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e12) {
                m42782b(e12);
            }
        } catch (Exception e13) {
            e = e13;
        } catch (Throwable th5) {
            th = th5;
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m42793e(String str) {
        return "0";
    }

    /* JADX INFO: renamed from: f */
    public final String m42794f(String str) {
        try {
            return Settings.System.getString(this.f38479b.getContentResolver(), str);
        } catch (Exception e10) {
            m42782b(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public ApplicationInfo f38481a;

        /* JADX INFO: renamed from: b */
        public boolean f38482b;

        /* JADX INFO: renamed from: c */
        public int f38483c;

        /* JADX INFO: renamed from: d */
        public boolean f38484d;

        public c() {
            this.f38483c = 0;
            this.f38484d = false;
            this.f38482b = false;
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m42781b(Context context) {
        d dVarM42775a = m42775a(context);
        return dVarM42775a != null ? dVarM42775a.m42803a() : "";
    }

    /* JADX INFO: renamed from: b */
    public static void m42782b(Throwable th2) {
    }

    /* JADX INFO: renamed from: b */
    public final d m42790b() {
        return d.m42801b(m42794f("com.baidu.deviceid"), m42794f("bd_setting_i"));
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public String f38485a;

        /* JADX INFO: renamed from: b */
        public String f38486b;

        /* JADX INFO: renamed from: c */
        public int f38487c = 0;

        /* JADX INFO: renamed from: a */
        public static d m42798a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!C7974d.m42784d("ZGV2aWNlaWQ=").equals(next) && !C7974d.m42784d("dmVy").equals(next)) {
                        strOptString = jSONObject.optString(next, "0");
                    }
                }
                String string = jSONObject.getString(C7974d.m42784d("ZGV2aWNlaWQ="));
                jSONObject.getInt(C7974d.m42784d("dmVy"));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    d dVar = new d();
                    dVar.f38485a = string;
                    dVar.f38487c = length;
                    if (length >= 14) {
                        return dVar;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    dVar.f38486b = str2;
                    return dVar;
                }
            } catch (Exception e10) {
                C7973c.m42769a(e10);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static d m42801b(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            d dVar = new d();
            dVar.f38485a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            dVar.f38487c = length;
            if (length >= 14) {
                return dVar;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            dVar.f38486b = str2;
            return dVar;
        }

        /* JADX INFO: renamed from: c */
        public boolean m42805c() {
            return m42802b(this.f38486b);
        }

        /* JADX INFO: renamed from: b */
        public boolean m42804b() {
            return m42800a(this.f38487c);
        }

        /* JADX INFO: renamed from: b */
        public static boolean m42802b(String str) {
            return TextUtils.isEmpty(str);
        }

        /* JADX INFO: renamed from: a */
        public static boolean m42800a(int i10) {
            return i10 >= 14;
        }

        /* JADX INFO: renamed from: a */
        public String m42803a() {
            String str = this.f38486b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.f38485a + "|" + str;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m42783c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "";
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static byte[] m42797a(byte[] bArr, int i10) {
            byte b10;
            int i11;
            int i12 = (i10 / 4) * 3;
            if (i12 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i12];
            int i13 = i10;
            int i14 = 0;
            while (true) {
                byte b11 = bArr[i13 - 1];
                b10 = 10;
                if (b11 != 10 && b11 != 13 && b11 != 32 && b11 != 9) {
                    if (b11 != 61) {
                        break;
                    }
                    i14++;
                }
                i13--;
            }
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i15 < i13) {
                byte b12 = bArr[i15];
                if (b12 != b10 && b12 != 13 && b12 != 32 && b12 != 9) {
                    if (b12 >= 65 && b12 <= 90) {
                        i11 = b12 - 65;
                    } else if (b12 >= 97 && b12 <= 122) {
                        i11 = b12 + CommandCode.COMMAND_TEST_RESPONSE;
                    } else if (b12 >= 48 && b12 <= 57) {
                        i11 = b12 + 4;
                    } else if (b12 == 43) {
                        i11 = 62;
                    } else {
                        if (b12 != 47) {
                            return null;
                        }
                        i11 = 63;
                    }
                    i17 = ((byte) i11) | (i17 << 6);
                    if (i18 % 4 == 3) {
                        bArr2[i16] = (byte) ((16711680 & i17) >> 16);
                        int i19 = i16 + 2;
                        bArr2[i16 + 1] = (byte) ((65280 & i17) >> 8);
                        i16 += 3;
                        bArr2[i19] = (byte) (i17 & 255);
                    }
                    i18++;
                }
                i15++;
                b10 = 10;
            }
            if (i14 > 0) {
                int i20 = i17 << (i14 * 6);
                int i21 = i16 + 1;
                bArr2[i16] = (byte) ((i20 & 16711680) >> 16);
                if (i14 == 1) {
                    i16 += 2;
                    bArr2[i21] = (byte) ((i20 & 65280) >> 8);
                } else {
                    i16 = i21;
                }
            }
            byte[] bArr3 = new byte[i16];
            System.arraycopy(bArr2, 0, bArr3, 0, i16);
            return bArr3;
        }

        /* JADX INFO: renamed from: a */
        public static byte[] m42796a(byte[] bArr) {
            return m42797a(bArr, bArr.length);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42778a(byte[] bArr) {
        if (bArr != null) {
            String strConcat = "";
            for (byte b10 : bArr) {
                String hexString = Integer.toHexString(b10 & 255);
                strConcat = hexString.length() == 1 ? strConcat + "0" + hexString : strConcat.concat(hexString);
            }
            return strConcat.toLowerCase();
        }
        C16412h0.m82600a("Argument b ( byte array ) is null! ");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final String[] m42789a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = m42778a(f.m42807a(signatureArr[i10].toByteArray()));
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m42780a(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m42788a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    /* JADX INFO: renamed from: a */
    public static String m42776a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i10 = fileReader.read(cArr);
                        if (i10 > 0) {
                            charArrayWriter.write(cArr, 0, i10);
                        } else {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e10) {
                                m42782b(e10);
                                return string;
                            }
                        }
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (Exception e11) {
                                m42782b(e11);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    m42782b(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            m42782b(e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader2 = fileReader;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static d m42775a(Context context) {
        return new C7974d(context).m42785a();
    }

    /* JADX INFO: renamed from: a */
    public final d m42785a() {
        List<c> listM42786a = m42786a(new Intent("com.baidu.intent.action.GALAXY").setPackage(this.f38479b.getPackageName()), true);
        boolean z10 = false;
        if (listM42786a == null || listM42786a.size() == 0) {
            for (int i10 = 0; i10 < 3; i10++) {
            }
        } else {
            boolean z11 = listM42786a.get(0).f38484d;
            if (!z11) {
                for (int i11 = 0; i11 < 3; i11++) {
                }
            }
            z10 = z11;
        }
        File file = new File(this.f38479b.getFilesDir(), "libcuid.so");
        d dVarM42798a = file.exists() ? d.m42798a(m42783c(m42776a(file))) : null;
        if (dVarM42798a == null) {
            f38478a |= 16;
            List<c> listM42786a2 = m42786a(new Intent("com.baidu.intent.action.GALAXY"), z10);
            if (listM42786a2 != null) {
                File filesDir = this.f38479b.getFilesDir();
                String name = "files".equals(filesDir.getName()) ? "files" : filesDir.getName();
                for (c cVar : listM42786a2) {
                    if (!cVar.f38482b) {
                        File file2 = new File(new File(cVar.f38481a.dataDir, name), "libcuid.so");
                        if (file2.exists() && (dVarM42798a = d.m42798a(m42783c(m42776a(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (dVarM42798a == null) {
            dVarM42798a = d.m42798a(m42783c(m42794f("com.baidu.deviceid.v2")));
        }
        boolean zM42791b = m42791b(Permission.READ_EXTERNAL_STORAGE);
        if (dVarM42798a == null && zM42791b) {
            f38478a |= 2;
        }
        if (dVarM42798a == null) {
            f38478a |= 8;
            dVarM42798a = m42790b();
        }
        if (dVarM42798a == null && zM42791b) {
            f38478a |= 1;
            m42793e("");
        }
        m42787a(dVarM42798a);
        return dVarM42798a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m42787a(d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.m42804b()) {
            dVar.f38486b = DeviceId.CUIDInfo.I_FIXED;
            return true;
        }
        if (!dVar.m42805c()) {
            return false;
        }
        dVar.f38486b = "0";
        return true;
    }
}

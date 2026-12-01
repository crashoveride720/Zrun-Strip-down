package com.umeng.commonsdk.framework;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11809bv;
import com.umeng.analytics.pro.C11811bx;
import com.umeng.analytics.pro.C11874k;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.internal.C11935b;
import com.umeng.commonsdk.statistics.C11958b;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class UMEnvelopeBuild {
    public static boolean transmissionSendFlag = false;

    private static JSONObject add2CacheTable(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        if (jSONObject == null || jSONObject2 == null) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]构建信封传入 header 或 body 字段为空，直接返回");
            return null;
        }
        C11874k c11874kM65073a = C11874k.m65073a(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        UUID uuidRandomUUID = UUID.randomUUID();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C11811bx.f67179e, str2);
        contentValues.put(C11811bx.f67180f, c11874kM65073a.m65097c(jSONObject.toString()));
        contentValues.put(C11811bx.f67181g, c11874kM65073a.m65097c(jSONObject2.toString()));
        contentValues.put(C11811bx.f67182h, String.valueOf(jCurrentTimeMillis));
        contentValues.put(C11811bx.f67183i, uuidRandomUUID.toString());
        contentValues.put(C11811bx.f67184j, str);
        contentValues.put(C11811bx.f67185k, str3);
        C11809bv.m64793a(context).m64799a(C11811bx.f67177c, contentValues);
        if (C11807bt.f67025aI.equalsIgnoreCase(str2)) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]inner业务，返回空 JSONObject。");
        } else if ("s".equalsIgnoreCase(str2)) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]分享业务 返回body。");
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("header", new JSONObject());
                jSONObject3.put("share", jSONObject2.getJSONObject("share"));
                return jSONObject3;
            } catch (JSONException unused) {
            }
        } else if (!"p".equalsIgnoreCase(str2)) {
            try {
                if (C11807bt.f67031aO.equalsIgnoreCase(str2)) {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]统计业务 半开报文，返回body。");
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(C11958b.m65546a("header"), new JSONObject());
                    jSONObject4.put(C11958b.m65546a("analytics"), jSONObject2.getJSONObject("analytics"));
                    return jSONObject4;
                }
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]统计业务 闭合报文，返回body。");
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(C11958b.m65546a("header"), new JSONObject());
                jSONObject5.put(C11958b.m65546a("analytics"), jSONObject2.getJSONObject("analytics"));
                return jSONObject5;
            } catch (JSONException unused2) {
                return jSONObject2;
            }
        }
        return new JSONObject();
    }

    public static JSONObject buildEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]业务发起构建普通有状态信封请求。");
        if (TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("exception", UMErrorCode.E_UM_BE_EMPTY_URL_PATH);
                    return jSONObject3;
                } catch (JSONException unused) {
                    return jSONObject3;
                }
            } catch (JSONException unused2) {
                return null;
            }
        }
        if (!UMUtils.isMainProgress(context)) {
            try {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("exception", UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
                    return jSONObject4;
                } catch (JSONException unused3) {
                    return jSONObject4;
                }
            } catch (JSONException unused4) {
                return null;
            }
        }
        if (UMConfigure.needSendZcfgEnv(context)) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]零号报文应答数据 未获取到，写入二级缓存");
            return add2CacheTable(context, jSONObject, jSONObject2, str, str2, str3);
        }
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]零号报文应答数据 已获取到，判断二级缓存是否为空");
        if (C11809bv.m64793a(context).m64804c()) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存为空，直接打信封");
            return new C11958b().m65555a(context.getApplicationContext(), jSONObject, jSONObject2, str, str2, str3);
        }
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存不为空，写入二级缓存");
        JSONObject jSONObjectAdd2CacheTable = add2CacheTable(context, jSONObject, jSONObject2, str, str2, str3);
        if (!UMWorkDispatch.eventHasExist(C11934a.f68118t)) {
            UMWorkDispatch.sendEvent(context, C11934a.f68118t, C11935b.m65413a(context).m65414a(), null);
        }
        return jSONObjectAdd2CacheTable;
    }

    public static JSONObject buildSilentEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (UMUtils.isMainProgress(context)) {
            return new C11958b().m65554a(context.getApplicationContext(), jSONObject, jSONObject2, str);
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("exception", UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
                return jSONObject3;
            } catch (JSONException unused) {
                return jSONObject3;
            }
        } catch (JSONException unused2) {
            return null;
        }
    }

    public static JSONObject buildZeroEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (UMUtils.isMainProgress(context)) {
            return new C11958b().m65556b(context.getApplicationContext(), jSONObject, jSONObject2, str);
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("exception", UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
                return jSONObject3;
            } catch (JSONException unused) {
                return jSONObject3;
            }
        } catch (JSONException unused2) {
            return null;
        }
    }

    public static long getLastInstantBuildTime(Context context) {
        if (context == null) {
            return 0L;
        }
        return UMFrUtils.getLastInstantBuildTime(context.getApplicationContext());
    }

    public static long getLastSuccessfulBuildTime(Context context) {
        if (context == null) {
            return 0L;
        }
        return UMFrUtils.getLastSuccessfulBuildTime(context.getApplicationContext());
    }

    public static synchronized boolean getTransmissionSendFlag() {
        return transmissionSendFlag;
    }

    public static String imprintProperty(Context context, String str, String str2) {
        return context == null ? str2 : ImprintHandler.getImprintService(context.getApplicationContext()).m65662c().m65665a(str, str2);
    }

    public static boolean isOnline(Context context) {
        return UMFrUtils.isOnline(context) && !UMConfigure.needSendZcfgEnv(context);
    }

    public static boolean isReadyBuild(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        C11933a.m65393a(context);
        return isRet(context, uMBusinessType, false);
    }

    public static boolean isReadyBuildNew(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        if (getTransmissionSendFlag()) {
            return isRet(context, uMBusinessType, false);
        }
        return false;
    }

    public static boolean isReadyBuildStateless() {
        return getTransmissionSendFlag();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    private static boolean isRet(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType, boolean z10) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            boolean zIsOnline = UMFrUtils.isOnline(applicationContext);
            int iEnvelopeFileNumber = UMFrUtils.envelopeFileNumber(applicationContext);
            if (zIsOnline) {
                if (uMBusinessType != UMLogDataProtocol.UMBusinessType.U_INTERNAL) {
                    if (C11933a.m65396a()) {
                        UMWorkDispatch.sendDelayProcessMsg(C11933a.m65397b());
                    } else if (!UMFrUtils.hasEnvelopeFile(applicationContext, uMBusinessType) && !UMConfigure.needSendZcfgEnv(context)) {
                        z10 = true;
                    }
                    z10 = false;
                } else if (UMFrUtils.hasEnvelopeFile(applicationContext, uMBusinessType)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if (zIsOnline && iEnvelopeFileNumber > 0) {
                C11933a.m65402d();
            }
        }
        return z10;
    }

    public static long maxDataSpace(Context context) {
        if (context == null) {
            return 0L;
        }
        return C11958b.m65544a(context.getApplicationContext());
    }

    public static void registerNetReceiver(Context context) {
        C11933a.m65399b(context);
    }

    public static void sendProcessNextMsgOnce() {
        C11933a.m65402d();
    }

    public static synchronized void setTransmissionSendFlag(boolean z10) {
        transmissionSendFlag = z10;
    }

    public static JSONObject buildEnvelopeWithExtHeader(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        if (jSONObject.has("st")) {
            str = C11807bt.f67031aO;
        } else if (jSONObject2.has(C11807bt.f67017aA)) {
            str = C11807bt.f67025aI;
        } else {
            str = C11807bt.f67018aB;
        }
        return buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2, UMServerURL.PATH_ANALYTICS, str, "9.8.0");
    }
}

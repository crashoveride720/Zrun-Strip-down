package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.constants.HttpConstants;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.ccg.C11902a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ao */
/* JADX INFO: loaded from: classes3.dex */
public class C11774ao {

    /* JADX INFO: renamed from: a */
    private static JSONObject f66839a;

    /* JADX INFO: renamed from: a */
    public static JSONObject m64591a(Context context, String str) {
        JSONObject jSONObject = null;
        try {
            C11773an c11773an = new C11773an();
            String uMId = UMUtils.getUMId(context);
            if (TextUtils.isEmpty(uMId)) {
                return null;
            }
            c11773an.m64566a(uMId);
            String appkey = UMUtils.getAppkey(context);
            if (TextUtils.isEmpty(appkey)) {
                return null;
            }
            c11773an.m64569b(appkey);
            c11773an.m64571c(UMUtils.getAppVersionName(context));
            c11773an.m64573d("9.8.0");
            c11773an.m64575e(UMUtils.getChannel(context));
            c11773an.m64577f(Build.VERSION.SDK_INT + "");
            c11773an.m64579g(Build.BRAND);
            c11773an.m64581h(Build.MODEL);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            c11773an.m64583i(localeInfo[1]);
            c11773an.m64585j(localeInfo[0]);
            int[] resolutionArray = DeviceConfig.getResolutionArray(context);
            c11773an.m64568b(Integer.valueOf(resolutionArray[1]));
            c11773an.m64565a(Integer.valueOf(resolutionArray[0]));
            c11773an.m64587k(C11778as.m64601a(context, "install_datetime", ""));
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(C11773an.f66811a, c11773an.m64564a());
                    jSONObject2.put(C11773an.f66813c, c11773an.m64570c());
                    jSONObject2.put(C11773an.f66812b, c11773an.m64567b());
                    jSONObject2.put(C11773an.f66814d, c11773an.m64572d());
                    jSONObject2.put(C11773an.f66815e, c11773an.m64574e());
                    jSONObject2.put(C11773an.f66816f, c11773an.m64576f());
                    jSONObject2.put(C11773an.f66817g, c11773an.m64578g());
                    jSONObject2.put(C11773an.f66818h, c11773an.m64580h());
                    jSONObject2.put(C11773an.f66821k, c11773an.m64586k());
                    jSONObject2.put(C11773an.f66820j, c11773an.m64584j());
                    jSONObject2.put(C11773an.f66822l, c11773an.m64588l());
                    jSONObject2.put(C11773an.f66819i, c11773an.m64582i());
                    jSONObject2.put(C11773an.f66823m, c11773an.m64589m());
                    jSONObject2.put(C11807bt.f67054al, UMUtils.getZid(context));
                    jSONObject2.put("platform", HttpConstants.OS_TYPE_VALUE);
                    jSONObject2.put("optional", new JSONObject(C11778as.m64602a()));
                    String[] strArrSplit = str.split("@");
                    if (strArrSplit.length == 4) {
                        try {
                            long j10 = Long.parseLong(strArrSplit[0]);
                            String str2 = strArrSplit[1];
                            jSONObject2.put(UAPMCustomMapping.STRING_PARAM_1, j10);
                            jSONObject2.put(UAPMCustomMapping.STRING_PARAM_2, str2);
                        } catch (Throwable unused) {
                        }
                    }
                    try {
                        String str3 = Build.BRAND;
                        String strM64606a = C11779at.m64606a(str3);
                        String strM64608b = C11779at.m64608b(str3);
                        if (TextUtils.isEmpty(strM64606a) || TextUtils.isEmpty(strM64608b)) {
                            jSONObject2.put(C11773an.f66824n, AnalyticsConstants.SDK_TYPE);
                            jSONObject2.put(C11773an.f66825o, Build.VERSION.RELEASE);
                        } else {
                            jSONObject2.put(C11773an.f66824n, strM64606a);
                            jSONObject2.put(C11773an.f66825o, strM64608b);
                        }
                    } catch (Throwable unused2) {
                    }
                    return jSONObject2;
                } catch (JSONException e10) {
                    e = e10;
                    jSONObject = jSONObject2;
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "[getCloudConfigParam] error " + e.getMessage());
                    return jSONObject;
                } catch (Throwable th2) {
                    th = th2;
                    jSONObject = jSONObject2;
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "[getCloudConfigParam] error " + th.getMessage());
                    return jSONObject;
                }
            } catch (JSONException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m64593a(Context context, JSONObject jSONObject) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ekv", jSONArray);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m64594a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("header", jSONObject);
            jSONObject3.put("analytics", jSONObject2);
        } catch (Throwable unused) {
        }
        return jSONObject3;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m64592a(Context context, JSONArray jSONArray, String str) {
        JSONObject jSONObject = f66839a;
        if (jSONObject != null && jSONObject.length() > 0) {
            return f66839a;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C11807bt.f67116x, AnalyticsConstants.SDK_TYPE);
            jSONObject2.put("dm", Build.MODEL);
            jSONObject2.put("av", DeviceConfig.getAppVersionName(context));
            jSONObject2.put(C11807bt.f67099g, UMUtils.getUMId(context));
            jSONObject2.put("ov", Build.VERSION.RELEASE);
            jSONObject2.put("chn", UMUtils.getChannel(context));
            jSONObject2.put(C11807bt.f67054al, UMUtils.getZid(context));
            jSONObject2.put("sv", "9.8.0");
            jSONObject2.put("ak", UMUtils.getAppkey(context));
            String idfa = DeviceConfig.getIdfa(context);
            if (!TextUtils.isEmpty(idfa)) {
                jSONObject2.put("tk_idfa", idfa);
            }
            jSONObject2.put("db", Build.BRAND);
            jSONObject2.put("tk_aid", DeviceConfig.getAndroidId(context));
            String oaid = DeviceConfig.getOaid(context);
            if (!TextUtils.isEmpty(oaid)) {
                jSONObject2.put("tk_oaid", oaid);
            }
            String imeiNew = DeviceConfig.getImeiNew(context);
            if (!TextUtils.isEmpty(imeiNew)) {
                jSONObject2.put("tk_imei", imeiNew);
            }
            jSONObject2.put("boa", Build.BOARD);
            jSONObject2.put("mant", Build.TIME);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            jSONObject2.put("ct", localeInfo[0]);
            jSONObject2.put("lang", localeInfo[1]);
            jSONObject2.put("tz", DeviceConfig.getTimeZone(context));
            jSONObject2.put("pkg", DeviceConfig.getPackageName(context));
            jSONObject2.put("disn", DeviceConfig.getAppName(context));
            String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
            if (!"Wi-Fi".equals(networkAccessMode[0])) {
                if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject2.put("ac", "2G/3G");
                } else {
                    jSONObject2.put("ac", NetworkUtil.NETWORK_CLASS_UNKNOWN);
                }
            } else {
                jSONObject2.put("ac", NetworkUtil.NETWORK_TYPE_WIFI);
            }
            if (!"".equals(networkAccessMode[1])) {
                jSONObject2.put("ast", networkAccessMode[1]);
            }
            jSONObject2.put("nt", DeviceConfig.getNetworkType(context));
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject2.put(C11807bt.f67016a, deviceToken);
            }
            int[] resolutionArray = DeviceConfig.getResolutionArray(context);
            if (resolutionArray != null) {
                jSONObject2.put("rl", resolutionArray[1] + "*" + resolutionArray[0]);
            }
            jSONObject2.put("car", DeviceConfig.getNetworkOperatorName(context));
            jSONObject2.put(C11807bt.f67069b, "9.8.0");
            if (DeviceConfig.isHarmony(context)) {
                jSONObject2.put("oos", "harmony");
            } else {
                jSONObject2.put("oos", AnalyticsConstants.SDK_TYPE);
            }
            jSONObject2.put(C11902a.f67833r, str);
            jSONObject2.put(C11902a.f67836u, jSONArray);
            f66839a = jSONObject2;
        } catch (Throwable unused) {
        }
        return f66839a;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m64590a(Context context, int i10, JSONArray jSONArray, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                String zid = UMUtils.getZid(context);
                if (!TextUtils.isEmpty(zid)) {
                    jSONObject.put("atoken", zid);
                    String deviceToken = UMUtils.getDeviceToken(context);
                    if (!TextUtils.isEmpty(deviceToken)) {
                        jSONObject.put("device_token", deviceToken);
                    }
                    jSONObject.put("model", Build.MODEL);
                    jSONObject.put(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
                    jSONObject.put("os_version", Build.VERSION.RELEASE);
                    jSONObject.put(C11902a.f67833r, str);
                    jSONObject.put(C11902a.f67836u, jSONArray);
                    jSONObject.put("e", i10);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}

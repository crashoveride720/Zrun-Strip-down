package com.baidu.p055ar;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11807bt;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ks */
/* JADX INFO: loaded from: classes.dex */
public class C3277ks {

    /* JADX INFO: renamed from: Dt */
    private static String f15572Dt;

    /* JADX INFO: renamed from: a */
    public static void m14523a(Context context, JSONObject jSONObject) throws JSONException {
        if (context == null || jSONObject == null) {
            C3264kf.m14463cl("bdar: addSystemInfo context/httpParams is null!!!");
            return;
        }
        jSONObject.put(HttpConstants.HTTP_OS_TYPE_OLD, HttpConstants.OS_TYPE_VALUE);
        jSONObject.put(HttpConstants.HTTP_OS_TYPE, HttpConstants.OS_TYPE_VALUE);
        jSONObject.put(HttpConstants.HTTP_ENGINE_VERSION, C3265kg.getVersionCode());
        jSONObject.put(HttpConstants.HTTP_APP_ID, C3265kg.m14468n(context));
        String str = Build.MODEL;
        jSONObject.put("device_id", str);
        int i10 = Build.VERSION.SDK_INT;
        jSONObject.put(HttpConstants.HTTP_SYSTEM_VERSION, i10);
        jSONObject.put(HttpConstants.OS_BRAND, Build.BRAND.toLowerCase());
        jSONObject.put(HttpConstants.OS_MODEL, str.toLowerCase());
        jSONObject.put(HttpConstants.OS_VERSION_SDK, i10);
        jSONObject.put(HttpConstants.OS_VERSION_RELESE, Build.VERSION.RELEASE);
        jSONObject.put(HttpConstants.OS_WIDTH_PIXELS, context.getResources().getDisplayMetrics().widthPixels);
        jSONObject.put(HttpConstants.OS_HEIGHT_PIXELS, context.getResources().getDisplayMetrics().heightPixels);
        jSONObject.put(HttpConstants.OS_SCALE_PDI, context.getResources().getDisplayMetrics().densityDpi);
        long[] romMemroy = C3279ku.getRomMemroy();
        jSONObject.put(HttpConstants.OS_ROM_MEMORY, romMemroy[0]);
        jSONObject.put(HttpConstants.OS_ROM_AVAIL_MEMORY, romMemroy[1]);
        jSONObject.put(HttpConstants.OS_SDCARD_MEMORY, C3279ku.getSDCardTotalSize());
        jSONObject.put(HttpConstants.OS_ROM_SDCARD_AVAIL_MEMORY, C3279ku.getSDAvailableSizeByM());
        jSONObject.put(HttpConstants.OS_RAM_MEMEORY, C3279ku.getRamMemory(context));
        jSONObject.put(HttpConstants.OS_RAM_AVAIL_MEMORY, C3279ku.getAvailMemory(context));
        if (C3279ku.isHasGyroscope(context)) {
            jSONObject.put(HttpConstants.OS_HAS_GYROSCOPE, 1);
        } else {
            jSONObject.put(HttpConstants.OS_HAS_GYROSCOPE, 0);
        }
        jSONObject.put(HttpConstants.OS_CPU_NAME, C3279ku.getCpuName());
        jSONObject.put(HttpConstants.OS_CPU_NUM_CORES, C3279ku.getNumCores());
        jSONObject.put(HttpConstants.OS_CPU_MIN_FREQ, C3279ku.getMinCpuFreq());
        jSONObject.put(HttpConstants.OS_CPU_MAX_FREQ, C3279ku.getMaxCpuFreq());
        jSONObject.put(HttpConstants.OS_CPU_ABI, Build.CPU_ABI);
        jSONObject.put(HttpConstants.OS_CPU_CUR_FREQ, C3279ku.getCurCpuFreq());
        jSONObject.put(HttpConstants.OS_NATIVE_HEAPSIZE, (int) (Runtime.getRuntime().maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
        jSONObject.put(HttpConstants.OS_NATIVE_SENSOR, ((SensorManager) context.getSystemService(C11807bt.f67045ac)).getDefaultSensor(4) != null);
        jSONObject.put("network_type", C3275kq.m14515u(context));
        jSONObject.put(HttpConstants.OS_CPU_SUPPORTED_ABIS, Arrays.asList(Build.SUPPORTED_ABIS));
        try {
            jSONObject.put(HttpConstants.HTTP_GLES_VERSION, ((ActivityManager) context.getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion >> 16);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        jSONObject.put(HttpConstants.HTTP_BOARD, Build.BOARD);
        jSONObject.put(HttpConstants.HTTP_HARDWARE, Build.HARDWARE);
        jSONObject.put(HttpConstants.HTTP_MANUFACTURER, Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: b */
    public static void m14527b(Context context, JSONObject jSONObject) throws JSONException {
        if (context == null || jSONObject == null) {
            return;
        }
        jSONObject.put(HttpConstants.HTTP_USER_ID, m14529v(context));
        jSONObject.put("cuid", ARConfig.getCUID());
    }

    /* JADX INFO: renamed from: k */
    public static void m14528k(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        String aipAppId = DuMixARConfig.getAipAppId();
        m14525a(jSONObject, TextUtils.isEmpty(aipAppId) ? 0 : Integer.parseInt(aipAppId), ARConfig.getSignatureAndTime());
    }

    /* JADX INFO: renamed from: v */
    public static String m14529v(Context context) {
        if (f15572Dt == null && context != null) {
            UUID uuidM14471hg = new C3269kk(context).m14471hg();
            f15572Dt = uuidM14471hg != null ? uuidM14471hg.toString() : "";
        }
        return f15572Dt;
    }

    /* JADX INFO: renamed from: a */
    public static void m14522a(Context context, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        String aipAppId = DuMixARConfig.getAipAppId();
        map.put(HttpConstants.AIP_APP_ID, Integer.valueOf(TextUtils.isEmpty(aipAppId) ? 0 : Integer.parseInt(aipAppId)));
        map.put(HttpConstants.IS_AIP, "3");
        Object[] signatureAndTime = ARConfig.getSignatureAndTime();
        map.put(HttpConstants.SIGN, signatureAndTime[0]);
        map.put("timestamp", signatureAndTime[1]);
        map.put(HttpConstants.HTTP_USER_ID, m14529v(context));
        map.put("cuid", ARConfig.getCUID());
    }

    /* JADX INFO: renamed from: a */
    public static void m14524a(Context context, JSONObject jSONObject, String str, String str2) throws JSONException {
        if (context == null || jSONObject == null) {
            return;
        }
        String arValue = ARConfig.getArValue();
        jSONObject.put(HttpConstants.HTTP_AR_VALUE, (arValue != null ? new JSONObject(arValue) : new JSONObject()).toString());
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("ar_key", str);
        }
        if (TextUtils.isEmpty(str2)) {
            jSONObject.put(ARConfigKey.AR_ID, "");
        } else {
            jSONObject.put(ARConfigKey.AR_ID, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14525a(JSONObject jSONObject, int i10, Object[] objArr) throws JSONException {
        jSONObject.put(HttpConstants.AIP_APP_ID, i10);
        jSONObject.put(HttpConstants.IS_AIP, "3");
        jSONObject.put(HttpConstants.SIGN, objArr[0]);
        jSONObject.put("timestamp", objArr[1]);
    }

    /* JADX INFO: renamed from: a */
    public static void m14526a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        m14525a(jSONObject, TextUtils.isEmpty(str) ? 0 : Integer.parseInt(str), ARConfig.getSignatureAndTime(str, str2));
    }
}

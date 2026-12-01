package com.baidu.p055ar;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.is */
/* JADX INFO: loaded from: classes.dex */
public class C3223is implements InterfaceC3218in {
    /* JADX INFO: renamed from: a */
    public void m14207a(Context context, JSONObject jSONObject) throws JSONException {
        if (context == null || jSONObject == null) {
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
    }

    /* JADX INFO: renamed from: i */
    public Map<String, Object> mo14209i(List<C3213ij> list) {
        Object objM14153bC;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        C3213ij c3213ij = list.get(0);
        ArrayList<String> arrayList = new ArrayList();
        Iterator<String> itKeys = c3213ij.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!"event_id".equals(next) && (objM14153bC = c3213ij.m14153bC(next)) != null) {
                map.put(next, objM14153bC);
                map2.put(next, objM14153bC);
                arrayList.add(next);
            }
        }
        int size = list.size();
        for (int i10 = 1; i10 < size; i10++) {
            C3213ij c3213ij2 = list.get(i10);
            for (String str : arrayList) {
                if (map2.containsKey(str) && !map.get(str).equals(c3213ij2.m14153bC(str))) {
                    map2.remove(str);
                }
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: k */
    public void mo14210k(JSONObject jSONObject) throws JSONException {
        jSONObject.put(HttpConstants.AIP_APP_ID, DuMixARConfig.getAipAppId());
        jSONObject.put(HttpConstants.IS_AIP, "3");
        Object[] signatureAndTime = ARConfig.getSignatureAndTime();
        jSONObject.put(HttpConstants.SIGN, signatureAndTime[0]);
        jSONObject.put("timestamp", signatureAndTime[1]);
    }

    /* JADX INFO: renamed from: l */
    public void mo14211l(JSONObject jSONObject) throws IOException {
        int code;
        String content;
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return;
        }
        iHttpRequestNewRequest.setUrl(C3281kw.m14541ho()).setMethod("POST").setBody(jSONObject);
        IHttpResponse iHttpResponseExecute = iHttpRequestNewRequest.execute();
        if (iHttpResponseExecute.isSuccess()) {
            code = iHttpResponseExecute.getCode();
            content = iHttpResponseExecute.getContent();
        } else {
            code = 0;
            content = "";
        }
        if (code != 200 || !content.equals("success")) {
            throw new IOException(String.format("stats response is error. code: %d response: %s", Integer.valueOf(code), content));
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3218in
    /* JADX INFO: renamed from: a */
    public void mo14200a(Context context, C3213ij c3213ij) throws IOException {
        if (context == null) {
            throw new SecurityException("context is cleared");
        }
        try {
            JSONObject jSONObjectM14158cZ = c3213ij.m14158cZ();
            mo14206a(jSONObjectM14158cZ, c3213ij);
            m14208a(jSONObjectM14158cZ, context);
            mo14211l(jSONObjectM14158cZ);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // com.baidu.p055ar.InterfaceC3218in
    /* JADX INFO: renamed from: a */
    public void mo14201a(Context context, List<C3213ij> list) throws IOException {
        JSONObject jSONObject;
        if (context == null) {
            throw new SecurityException("context is cleared");
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = null;
        try {
            Map<String, Object> mapMo14209i = mo14209i(list);
            Set<String> setKeySet = mapMo14209i != null ? mapMo14209i.keySet() : null;
            for (C3213ij c3213ij : list) {
                if (jSONObject2 == null) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("event_id", "[multi]");
                        jSONObject2 = jSONObject;
                    } catch (JSONException e10) {
                        e = e10;
                        jSONObject2 = jSONObject;
                        e.printStackTrace();
                        if (jSONObject2 != null) {
                            mo14211l(jSONObject2);
                        }
                    }
                }
                try {
                    JSONObject jSONObjectM14148a = c3213ij.m14148a(setKeySet);
                    mo14206a(jSONObjectM14148a, c3213ij);
                    jSONArray.put(jSONObjectM14148a);
                } catch (JSONException e11) {
                    e = e11;
                    jSONObject = jSONObject2;
                    jSONObject2 = jSONObject;
                    e.printStackTrace();
                    if (jSONObject2 != null) {
                        mo14211l(jSONObject2);
                    }
                }
            }
            if (jSONObject2 != null) {
                if (mapMo14209i != null) {
                    for (Map.Entry<String, Object> entry : mapMo14209i.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                m14208a(jSONObject2, context);
                jSONObject2.put("data", jSONArray);
            }
        } catch (JSONException e12) {
            e = e12;
        }
        if (jSONObject2 != null) {
            mo14211l(jSONObject2);
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject mo14206a(JSONObject jSONObject, C3213ij c3213ij) throws JSONException {
        String strM14160fT = c3213ij.m14160fT();
        if (strM14160fT != null) {
            jSONObject.put("_uniq", strM14160fT);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m14208a(JSONObject jSONObject, Context context) throws JSONException {
        UUID uuidM14471hg = new C3269kk(context).m14471hg();
        String string = uuidM14471hg != null ? uuidM14471hg.toString() : "";
        mo14210k(jSONObject);
        jSONObject.put(HttpConstants.AIP_APP_ID, DuMixARConfig.getAipAppId());
        jSONObject.put("cuid", ARConfig.getCUID());
        m14207a(context, jSONObject);
        jSONObject.put(HttpConstants.HTTP_OS_TYPE, HttpConstants.OS_TYPE_VALUE);
        jSONObject.put("os_version", Build.MODEL);
        jSONObject.put("device_type", Build.BRAND);
        jSONObject.put(HttpConstants.HTTP_USER_ID, string);
        jSONObject.put("device_id", string);
        int i10 = Build.VERSION.SDK_INT;
        jSONObject.put("os_version", i10);
        jSONObject.put("app_version", C3265kg.getVersionCode());
        jSONObject.put(HttpConstants.HTTP_ENGINE_VERSION, C3265kg.getVersionCode());
        if (!TextUtils.isEmpty(C3265kg.m14468n(context))) {
            jSONObject.put(HttpConstants.HTTP_APP_ID, C3265kg.m14468n(context));
        }
        jSONObject.put(HttpConstants.HTTP_SYSTEM_VERSION, i10);
        jSONObject.put(HttpConstants.HTTP_HARDWARE, Build.HARDWARE);
        jSONObject.put("manufacture", Build.MANUFACTURER);
        jSONObject.put(HttpConstants.HTTP_BOARD, Build.BOARD);
    }
}

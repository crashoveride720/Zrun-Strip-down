package com.baidu.platform.comapi.walknavi.p186g.p187i.p194j;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.platform.comapi.walknavi.p186g.p187i.C7718b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p188e.C7721a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7741b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7743d;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7744e;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7747h;
import com.umeng.analytics.pro.C11807bt;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.j.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C7738e {
    /* JADX INFO: renamed from: a */
    public static void m41414a(Context context, JSONObject jSONObject) {
        try {
            if (context == null) {
                C7740a.m41416a("bdar: postSystemInfo context is null!!!");
                return;
            }
            long[] jArrM41441f = C7747h.m41441f();
            long[] jArrM41442g = C7747h.m41442g();
            Sensor defaultSensor = ((SensorManager) context.getSystemService(C11807bt.f67045ac)).getDefaultSensor(4);
            if (jSONObject != null) {
                jSONObject.put(HttpConstants.OS_BRAND, Build.BRAND.toLowerCase());
                jSONObject.put(HttpConstants.OS_MODEL, Build.MODEL.toLowerCase());
                jSONObject.put(HttpConstants.OS_VERSION_SDK, Build.VERSION.SDK_INT);
                jSONObject.put(HttpConstants.OS_VERSION_RELESE, Build.VERSION.RELEASE);
                jSONObject.put(HttpConstants.OS_WIDTH_PIXELS, context.getResources().getDisplayMetrics().widthPixels);
                jSONObject.put(HttpConstants.OS_HEIGHT_PIXELS, context.getResources().getDisplayMetrics().heightPixels);
                jSONObject.put(HttpConstants.OS_SCALE_PDI, context.getResources().getDisplayMetrics().densityDpi);
                jSONObject.put(HttpConstants.OS_RAM_AVAIL_MEMORY, C7747h.m41434a(context));
                jSONObject.put(HttpConstants.OS_RAM_MEMEORY, C7747h.m41436b(context));
                jSONObject.put(HttpConstants.OS_ROM_AVAIL_MEMORY, jArrM41441f[1]);
                jSONObject.put(HttpConstants.OS_ROM_MEMORY, jArrM41441f[0]);
                jSONObject.put(HttpConstants.OS_ROM_SDCARD_AVAIL_MEMORY, jArrM41442g[1]);
                jSONObject.put(HttpConstants.OS_SDCARD_MEMORY, jArrM41442g[0]);
                jSONObject.put(HttpConstants.OS_CPU_NAME, C7747h.m41435a());
                jSONObject.put(HttpConstants.OS_CPU_NUM_CORES, C7747h.m41440e());
                jSONObject.put(HttpConstants.OS_CPU_MIN_FREQ, C7747h.m41439d());
                jSONObject.put(HttpConstants.OS_CPU_MAX_FREQ, C7747h.m41438c());
                jSONObject.put(HttpConstants.OS_CPU_CUR_FREQ, C7747h.m41437b());
                jSONObject.put(HttpConstants.OS_CPU_ABI, Build.CPU_ABI);
                jSONObject.put(HttpConstants.OS_NATIVE_HEAPSIZE, (int) (Runtime.getRuntime().maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
                jSONObject.put(HttpConstants.OS_NATIVE_SENSOR, defaultSensor != null);
                jSONObject.put(HttpConstants.OS_CPU_SUPPORTED_ABIS, Arrays.asList(Build.SUPPORTED_ABIS));
            }
        } catch (Exception unused) {
            C7740a.m41416a("postSystemInfo catch Exception");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m41413a(Context context, C7721a c7721a) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (c7721a == null) {
                return jSONObject2.toString();
            }
            String strM41324d = c7721a.m41324d();
            if (strM41324d != null) {
                jSONObject = new JSONObject(strM41324d);
            } else {
                jSONObject = new JSONObject();
            }
            UUID uuidM41421a = new C7744e(context).m41421a();
            if (uuidM41421a != null) {
                jSONObject.put(HttpConstants.HTTP_USER_ID, uuidM41421a.toString());
            }
            jSONObject2.put(HttpConstants.HTTP_AR_VALUE, jSONObject.toString());
            String strM41322b = c7721a.m41322b();
            if (!TextUtils.isEmpty(strM41322b)) {
                jSONObject2.put("ar_key", strM41322b);
            }
            String strM41319a = c7721a.m41319a();
            if (!TextUtils.isEmpty(strM41319a)) {
                jSONObject2.put(ARConfigKey.AR_ID, strM41319a);
            } else {
                jSONObject2.put(ARConfigKey.AR_ID, "");
            }
            jSONObject2.put(HttpConstants.HTTP_GLES_VERSION, ((ActivityManager) context.getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion >> 16);
            jSONObject2.put(HttpConstants.HTTP_OS_TYPE_OLD, HttpConstants.OS_TYPE_VALUE);
            jSONObject2.put(HttpConstants.HTTP_ENGINE_VERSION, C7741b.m41417a());
            jSONObject2.put(HttpConstants.HTTP_APP_ID, C7741b.m41418a(context));
            jSONObject2.put("device_id", Build.MODEL);
            jSONObject2.put(HttpConstants.HTTP_SYSTEM_VERSION, Build.VERSION.SDK_INT);
            jSONObject2.put(HttpConstants.HTTP_USER_ID, uuidM41421a.toString());
            jSONObject2.put("publish_id", "6");
            if (!C7718b.f37437a) {
                jSONObject2.put("update_check", 1);
            }
            m41414a(context, jSONObject2);
            C7740a.m41416a("doQueryArResource = " + jSONObject2.toString());
            return jSONObject2.toString();
        } catch (Exception unused) {
            C7740a.m41416a("doQueryArResource catch Exception");
        }
    }

    /* JADX INFO: renamed from: a */
    public static AsyncTaskC7735b m41411a(String str, int i10, String str2, boolean z10, InterfaceC7734a<String> interfaceC7734a) {
        AsyncTaskC7735b asyncTaskC7735b = new AsyncTaskC7735b(str, i10, z10, interfaceC7734a);
        asyncTaskC7735b.execute(str2);
        return asyncTaskC7735b;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7736c m41412a(Context context, C7721a c7721a, InterfaceC7739f<JSONObject> interfaceC7739f) {
        String strM41413a = m41413a(context, c7721a);
        if (TextUtils.isEmpty(strM41413a)) {
            return null;
        }
        String str = C7743d.f37517a + C7743d.f37518b + "/queryARResource";
        C7740a.m41416a("doQueryArResource: ".concat(str));
        AsyncTaskC7737d asyncTaskC7737d = new AsyncTaskC7737d(str, interfaceC7739f);
        asyncTaskC7737d.execute(strM41413a);
        return asyncTaskC7737d;
    }
}

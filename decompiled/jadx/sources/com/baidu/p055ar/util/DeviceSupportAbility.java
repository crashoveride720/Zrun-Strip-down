package com.baidu.p055ar.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.C3277ks;
import com.baidu.p055ar.C3281kw;
import com.baidu.p055ar.C3354ni;
import com.baidu.p055ar.InterfaceC3120fa;
import com.baidu.p055ar.NavigationType;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.google.ar.core.ArCoreApk;
import com.huawei.hiar.AREnginesApk;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceSupportAbility {

    /* JADX INFO: renamed from: CS */
    private static boolean f16152CS;

    /* JADX INFO: renamed from: dr */
    private static NavigationType f16153dr;

    /* JADX INFO: renamed from: du */
    private static boolean f16154du;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m15175a(String str, File file, File file2) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("errorNum")) {
            int i10 = jSONObject.getInt("errorNum");
            if (i10 != 1 && i10 != 3) {
                if (i10 == 0 && file2.exists()) {
                    file2.delete();
                    return;
                }
                return;
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            if (file2.exists()) {
                return;
            }
            file2.createNewFile();
        }
    }

    public static boolean checkARCoreSupportVersionCode(Context context) {
        return ((long) context.getPackageManager().getPackageInfo("com.google.ar.core", 0).versionCode) >= 210260663;
    }

    public static String getBlacklistParams(Context context, String str) {
        return m15174a(context, str, ARConfig.getARId()).toString();
    }

    public static NavigationType getNavigationAbilityType(Context context, boolean z10) {
        NavigationType navigationType;
        try {
            NavigationType navigationType2 = f16153dr;
            if (navigationType2 != null) {
                return navigationType2;
            }
            if (((SensorManager) context.getSystemService(C11807bt.f67045ac)).getDefaultSensor(4) == null || m15177l(context)) {
                navigationType = NavigationType.None;
            } else {
                f16154du = z10;
                if (AREnginesApk.isAREngineApkReady(context) && m15178m(context)) {
                    navigationType = NavigationType.AREngine;
                } else {
                    if (ArCoreApk.getInstance().checkAvailability(context).isSupported() && checkARCoreSupportVersionCode(context)) {
                        f16153dr = NavigationType.ARCore;
                        if (!z10) {
                            f16153dr = NavigationType.ARPedometer;
                        }
                        return f16153dr;
                    }
                    navigationType = !z10 ? NavigationType.ARPedometer : NavigationType.ARIMU;
                }
            }
            f16153dr = navigationType;
            return navigationType;
        } catch (PackageManager.NameNotFoundException | RuntimeException e10) {
            e10.printStackTrace();
            NavigationType navigationType3 = NavigationType.ARIMU;
            f16153dr = navigationType3;
            return navigationType3;
        }
    }

    public static NavigationType getSelectedNavigationType() {
        return f16153dr;
    }

    public static boolean isOutDoor() {
        return f16154du;
    }

    public static void jumpMarket(Context context) {
        StringBuilder sb2;
        if (f16152CS) {
            try {
                Intent intent = new Intent("com.huawei.appmarket.intent.action.AppDetail");
                intent.putExtra("APP_PACKAGENAME", "com.huawei.arengine.service");
                intent.setPackage("com.huawei.appmarket");
                intent.setFlags(268435456);
                context.startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                e = e10;
                sb2 = new StringBuilder("the target activity is not found: ");
                sb2.append(e.getMessage());
                Log.w("DeviceSupportAbility", sb2.toString());
            } catch (SecurityException e11) {
                e = e11;
                sb2 = new StringBuilder("the target app has no permission of media");
                sb2.append(e.getMessage());
                Log.w("DeviceSupportAbility", sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private static boolean m15177l(Context context) {
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder();
        String str = File.separator;
        sb2.append(str);
        sb2.append("ar");
        sb2.append(str);
        sb2.append("devices/");
        final File file = new File(filesDir, sb2.toString());
        final File file2 = new File(file.getAbsolutePath(), "ar-devices");
        C3354ni.m14788a(C3281kw.m14540hn(), m15174a(context, (String) null, (String) null), new InterfaceC3120fa() { // from class: com.baidu.ar.util.DeviceSupportAbility.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    DeviceSupportAbility.m15175a(iHttpResponse.getContent(), file, file2);
                } catch (IOException | JSONException e10) {
                    e10.printStackTrace();
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                httpException.printStackTrace();
            }
        });
        return file2.exists();
    }

    /* JADX INFO: renamed from: m */
    private static boolean m15178m(Context context) {
        return ((long) context.getPackageManager().getPackageInfo("com.huawei.arengine.service", 0).versionCode) >= 100000105;
    }

    public static void setNavigationType(NavigationType navigationType) {
        f16153dr = navigationType;
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m15174a(Context context, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            C3277ks.m14528k(jSONObject2);
            C3277ks.m14527b(context, jSONObject2);
            if (!TextUtils.isEmpty(str)) {
                C3277ks.m14524a(context, jSONObject2, str, str2);
            }
            C3277ks.m14523a(context, jSONObject2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        try {
            jSONObject.put("info", jSONObject2.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject;
    }
}

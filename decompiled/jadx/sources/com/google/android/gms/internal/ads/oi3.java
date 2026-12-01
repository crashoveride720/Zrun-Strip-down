package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.view.WindowManager;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class oi3 {

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f53913a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    public static WindowManager f53914b = null;

    /* JADX INFO: renamed from: c */
    public static volatile Point f53915c = null;

    /* JADX INFO: renamed from: d */
    public static DisplayManager.DisplayListener f53916d = null;

    /* JADX INFO: renamed from: e */
    public static final String[] f53917e = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: f */
    public static float f53918f = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: a */
    public static void m53891a(Context context) {
        if (context != null) {
            f53918f = context.getResources().getDisplayMetrics().density;
            f53914b = (WindowManager) context.getSystemService("window");
            f53915c = null;
            m53902l();
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                DisplayManager.DisplayListener displayListener = f53916d;
                if (displayListener != null) {
                    displayManager.unregisterDisplayListener(displayListener);
                    f53916d = null;
                }
                ni3 ni3Var = new ni3();
                f53916d = ni3Var;
                displayManager.registerDisplayListener(ni3Var, null);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m53892b(int i10, int i11, int i12, int i13) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i10 / f53918f);
            jSONObject.put("y", i11 / f53918f);
            jSONObject.put("width", i12 / f53918f);
            jSONObject.put("height", i13 / f53918f);
            return jSONObject;
        } catch (JSONException e10) {
            pi3.m54286a("Error with creating viewStateObject", e10);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m53893c(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e10) {
            StringBuilder sb2 = new StringBuilder(str.length() + 47);
            sb2.append("JSONException during JSONObject.put for name [");
            sb2.append(str);
            sb2.append("]");
            pi3.m54286a(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m53894d(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e10) {
            pi3.m54286a("Error with setting ad session id", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m53895e(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX INFO: renamed from: f */
    public static void m53896f(JSONObject jSONObject) {
        float f10;
        WindowManager windowManager = f53914b;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (windowManager == null) {
            f10 = 0.0f;
        } else {
            Point pointM53901k = f53915c;
            if (pointM53901k == null) {
                pointM53901k = m53901k();
                f53915c = pointM53901k;
            }
            if (pointM53901k != null) {
                float f12 = pointM53901k.x;
                float f13 = f53918f;
                f11 = f12 / f13;
                f10 = pointM53901k.y / f13;
            } else {
                f10 = 0.0f;
            }
        }
        try {
            jSONObject.put("width", f11);
            jSONObject.put("height", f10);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0 A[LOOP:1: B:42:0x00ac->B:46:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static boolean m53897g(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int i10;
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject != null && jSONObject2 != null) {
            String[] strArr = f53917e;
            int length = strArr.length;
            for (int i11 = 0; i11 < 4; i11++) {
                String str = strArr[i11];
                if (jSONObject.optDouble(str) == jSONObject2.optDouble(str)) {
                }
            }
            if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("isFriendlyObstructionFor");
                JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                if (jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                    if (jSONArrayOptJSONArray == null) {
                    }
                    if (m53903m(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
                        for (i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            if (m53897g(jSONArrayOptJSONArray.optJSONObject(i10), jSONArrayOptJSONArray2.optJSONObject(i10))) {
                            }
                        }
                        return true;
                    }
                } else if (m53903m(jSONArrayOptJSONArray3, jSONArrayOptJSONArray4)) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                        if (jSONArrayOptJSONArray3.optString(i12, "").equals(jSONArrayOptJSONArray4.optString(i12, ""))) {
                        }
                    }
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 != null) {
                        if (m53903m(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
                            while (i10 < jSONArrayOptJSONArray.length()) {
                                if (m53897g(jSONArrayOptJSONArray.optJSONObject(i10), jSONArrayOptJSONArray2.optJSONObject(i10))) {
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static Point m53901k() {
        if (f53914b == null) {
            return null;
        }
        Point point = new Point(0, 0);
        f53914b.getDefaultDisplay().getRealSize(point);
        return point;
    }

    /* JADX INFO: renamed from: l */
    public static void m53902l() {
        f53913a.submit(new mi3());
    }

    /* JADX INFO: renamed from: m */
    public static boolean m53903m(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }
}

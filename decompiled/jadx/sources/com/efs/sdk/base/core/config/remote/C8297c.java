package com.efs.sdk.base.core.config.remote;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.constants.HttpConstants;
import com.efs.sdk.base.core.util.Log;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.base.core.config.remote.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8297c {

    /* JADX INFO: renamed from: a */
    private static final SimpleDateFormat f40172a = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.CHINA);

    /* JADX INFO: renamed from: a */
    public static boolean m43999a(String str, RemoteConfig remoteConfig) {
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
            int i10 = jSONObject.getInt("cver");
            String strOptString = "";
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("common");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject2.optString(next, ""));
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("app_configs");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                        if (jSONObject2 != null && jSONObject2.length() == 2) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("conditions");
                            JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("actions");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                                m43998a(map, jSONArrayOptJSONArray3);
                            }
                        }
                    }
                }
                strOptString = jSONObjectOptJSONObject.optString(HttpConstants.SIGN);
            }
            remoteConfig.m43973a(map);
            remoteConfig.mConfigVersion = i10;
            remoteConfig.m43972a(strOptString);
            return true;
        } catch (Throwable th2) {
            Log.m44026e("efs.config", "parseConfig error, data is ".concat(String.valueOf(str)), th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m43998a(Map<String, String> map, JSONArray jSONArray) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
                if (jSONObject != null && jSONObject.length() >= 2) {
                    String strOptString = jSONObject.optString("opt");
                    Object objOpt = jSONObject.opt("set");
                    if (strOptString != null && objOpt != null) {
                        String strOptString2 = jSONObject.optString("lt", null);
                        String strOptString3 = jSONObject.optString("net", null);
                        if (strOptString2 != null) {
                            strOptString = strOptString + JNISearchConst.LAYER_ID_DIVIDER + strOptString2;
                        }
                        if (strOptString3 != null) {
                            strOptString = strOptString + JNISearchConst.LAYER_ID_DIVIDER + strOptString3;
                        }
                        map.put(strOptString, String.valueOf(objOpt));
                    }
                }
            } catch (Throwable th2) {
                Log.m44026e("efs.config", "updateConfigCond error", th2);
                return;
            }
        }
    }
}

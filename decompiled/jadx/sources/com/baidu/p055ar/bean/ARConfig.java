package com.baidu.p055ar.bean;

import android.text.TextUtils;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.C3274kp;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ARConfig {
    private static final String AR_SDK_SALT_FIGURE = "777078ec21930de508131ba36035de6b";
    public static final int LAUNCH_AR_TAB = 2;
    public static final int LAUNCH_AR_TAB_CASE = 3;
    public static final int LAUNCH_MODE_H5 = 1;
    public static final int LAUNCH_MODE_TAKE_PICTURE = 0;
    public static int TYPE_VPS = 11;
    public static boolean isQAMockOpen = false;
    private static String mARExtraInfo = "";
    private static String mARId = null;
    private static int mARInitialType = -1;
    private static String mARKey = null;
    private static int mARLaunchMode = 0;
    private static String mARPath = null;
    private static int mARType = -1;
    private static String mArFrom = null;
    private static String mArValue = null;
    private static boolean mIsNeedLastPreview = false;
    private static String mNavigation3DofARKey = "10327252";
    private static String mNavigation6DofARKey = "10327251";
    private static String sCUID = "";
    public static String sFeaPointsDir;

    public static String getARExtraInfo() {
        return mARExtraInfo;
    }

    public static String getARId() {
        return mARId;
    }

    public static int getARInitialType() {
        return mARInitialType;
    }

    public static String getARKey() {
        return mARKey;
    }

    public static int getARLaunchMode() {
        return mARLaunchMode;
    }

    public static String getARPath() {
        return mARPath;
    }

    public static int getARType() {
        return mARType;
    }

    public static String getArFrom() {
        return mArFrom;
    }

    public static String getArValue() {
        return mArValue;
    }

    public static String getCUID() {
        return sCUID;
    }

    public static String getNavigation3DofARKey() {
        return mNavigation3DofARKey;
    }

    public static String getNavigation6DofARKey() {
        return mNavigation6DofARKey;
    }

    public static Object[] getSignatureAndTime(String str, String str2) {
        Object[] objArr = new Object[2];
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isOpen(str)) {
            objArr[0] = C3274kp.m14506cp(str + AR_SDK_SALT_FIGURE + jCurrentTimeMillis);
        } else {
            objArr[0] = C3274kp.m14506cp(str + str2 + AR_SDK_SALT_FIGURE + jCurrentTimeMillis);
        }
        objArr[1] = Long.valueOf(jCurrentTimeMillis);
        return objArr;
    }

    public static void initARConfig(String str) {
        String string;
        String string2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            mArValue = str;
            if (jSONObject.has("ar_key")) {
                string = jSONObject.getString("ar_key");
            } else {
                string = jSONObject.has(ARConfigKey.OLD_AR_KEY) ? jSONObject.getString(ARConfigKey.OLD_AR_KEY) : null;
            }
            setARKey(string);
            setARPath(jSONObject.has(ARConfigKey.AR_PATH) ? jSONObject.getString(ARConfigKey.AR_PATH) : null);
            if (jSONObject.has("ar_type")) {
                string2 = jSONObject.getString("ar_type");
            } else {
                string2 = jSONObject.has("arType") ? jSONObject.getString("arType") : null;
            }
            if (TextUtils.isEmpty(string2)) {
                setARType(ARType.TRACK_2D.getTypeValue());
            } else {
                setARType(Integer.parseInt(string2));
                setARInitialType(Integer.parseInt(string2));
            }
            String string3 = jSONObject.has(ARConfigKey.AR_LAUNCH_MODE) ? jSONObject.getString(ARConfigKey.AR_LAUNCH_MODE) : null;
            if (TextUtils.isEmpty(string3)) {
                setARLaunchMode(0);
            } else {
                setARLaunchMode(Integer.parseInt(string3));
            }
            String string4 = jSONObject.has(ARConfigKey.AR_ID) ? jSONObject.getString(ARConfigKey.AR_ID) : null;
            setARId(string4);
            if (TextUtils.isEmpty(getARKey()) && string4 != null) {
                try {
                    setARKey(new JSONObject(string4).optString("content_id"));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
            if (jSONObject.has(ARConfigKey.AR_FROM)) {
                setArFrom(jSONObject.getString(ARConfigKey.AR_FROM));
            }
            if (jSONObject.has(ARConfigKey.AR_NEED_LAST_PREVIEW)) {
                setIsNeedLastPreview(jSONObject.getBoolean(ARConfigKey.AR_NEED_LAST_PREVIEW));
            }
            if (jSONObject.has(ARConfigKey.EXTRA_INFO)) {
                setARExtraInfo(jSONObject.getString(ARConfigKey.EXTRA_INFO));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static boolean isBox() {
        return SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(DuMixARConfig.getAipAppId()) && !"com.baidu.ar.boxdemo".equals(DuMixARConfig.getPackageName());
    }

    public static boolean isNeedLastPreview() {
        return mIsNeedLastPreview;
    }

    public static boolean isOpen(String str) {
        try {
            return !TextUtils.isEmpty(str) && Long.parseLong(str) > 10000;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static void setARExtraInfo(String str) {
        mARExtraInfo = str;
    }

    public static void setARId(String str) {
        mARId = str;
    }

    public static void setARInitialType(int i10) {
        mARInitialType = i10;
    }

    public static void setARKey(String str) {
        mARKey = str;
    }

    public static void setARLaunchMode(int i10) {
        mARLaunchMode = i10;
    }

    public static void setARPath(String str) {
        mARPath = str;
    }

    public static void setARType(int i10) {
        mARType = i10;
    }

    public static void setArFrom(String str) {
        mArFrom = str;
    }

    public static void setCUID(String str) {
        sCUID = str;
    }

    public static void setIsNeedLastPreview(boolean z10) {
        mIsNeedLastPreview = z10;
    }

    public static boolean isOpen() {
        return isOpen(DuMixARConfig.getAipAppId());
    }

    public static Object[] getSignatureAndTime() {
        return getSignatureAndTime(DuMixARConfig.getAipAppId(), DuMixARConfig.getAPIKey());
    }
}

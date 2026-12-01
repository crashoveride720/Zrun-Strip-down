package com.umeng.commonsdk.utils;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.C11753c;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.C11935b;
import com.umeng.commonsdk.internal.C11936c;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C11958b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.C11973i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"NewApi"})
public class UMUtils {
    public static final int DEFAULT_TIMEZONE = 8;
    private static final String KEY_APP_KEY = "appkey";
    private static final String KEY_CHANNEL = "channel";
    private static final String KEY_LAST_APP_KEY = "last_appkey";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static final String KEY_SESSION_ID = "session_id";
    public static final String MOBILE_NETWORK = "2G/3G";
    private static final String SD_PERMISSION = "android.permission.WRITE_EXTERNAL_STORAGE";
    private static final String TAG = "UMUtils";
    public static final String UNKNOW = "";
    public static final String WIFI = "Wi-Fi";
    private static final String KEY_SHARED_PREFERENCES_NAME = C11791bd.m64668b().m64671b(C11791bd.f66936i);
    private static final Pattern pattern = Pattern.compile("UTDID\">([^<]+)");
    private static final String SP_FILE_NAME = C11791bd.m64668b().m64671b(C11791bd.f66938k);
    private static Object spLock = new Object();
    public static String VALUE_ANALYTICS_VERSION = "";
    public static String VALUE_GAME_VERSION = "";
    public static String VALUE_PUSH_VERSION = "";
    public static String VALUE_SHARE_VERSION = "";
    public static String VALUE_APM_VERSION = "";
    public static String VALUE_VERIFY_VERSION = "";
    public static String VALUE_SMS_VERSION = "";
    public static String VALUE_REC_VERSION_NAME = "";
    public static String VALUE_VISUAL_VERSION = "";
    public static String VALUE_ASMS_VERSION = "";
    public static String VALUE_LINK_VERSION = "";
    public static String VALUE_ABTEST_VERSION = "";
    public static String VALUE_ANTI_VERSION = "";
    private static volatile String sAppVersionName = "";
    private static volatile String sAppVersionCode = "";

    public static String MD5(String str) {
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    byte[] bytes = str.getBytes();
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.reset();
                    messageDigest.update(bytes);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (byte b10 : bArrDigest) {
                        stringBuffer.append(String.format("%02X", Byte.valueOf(b10)));
                    }
                    return stringBuffer.toString();
                } catch (Exception e10) {
                    if (AnalyticsConstants.UM_DEBUG) {
                        Log.e(TAG, "MD5 e is " + e10);
                    }
                    return null;
                }
            } catch (Exception unused) {
                return str.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
            }
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "MD5 e is " + th2);
            }
            return null;
        }
    }

    @SuppressLint({"DefaultLocale"})
    private static String byte2HexFormatted(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            String hexString = Integer.toHexString(bArr[i10]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb2.append(hexString.toUpperCase());
            if (i10 < bArr.length - 1) {
                sb2.append(':');
            }
        }
        return sb2.toString();
    }

    private static String bytes2Hex(byte[] bArr) {
        String strConcat = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                strConcat = strConcat.concat("0");
            }
            strConcat = strConcat.concat(hexString);
        }
        return strConcat;
    }

    public static boolean checkAndroidManifest(Context context, String str) {
        try {
            context.getApplicationContext().getPackageManager().getActivityInfo(new ComponentName(context.getApplicationContext().getPackageName(), str), 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean checkIntentFilterData(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse("tencent" + str + SystemInfoUtil.COLON));
            List<ResolveInfo> listQueryIntentActivities = context.getApplicationContext().getPackageManager().queryIntentActivities(intent, 64);
            if (listQueryIntentActivities.size() > 0) {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    if (activityInfo != null && activityInfo.packageName.equals(context.getApplicationContext().getPackageName())) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean checkMetaData(Context context, String str) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getPackageManager().getApplicationInfo(context.getApplicationContext().getPackageName(), 128);
            return (applicationInfo == null || applicationInfo.metaData.get(str) == null) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean checkPath(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean checkPermission(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return ((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() == 0;
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return false;
        }
    }

    public static boolean checkResource(Context context, String str, String str2) {
        try {
            return context.getApplicationContext().getResources().getIdentifier(str, str2, context.getApplicationContext().getPackageName()) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String encryptBySHA1(String str) {
        try {
            try {
                byte[] bytes = str.getBytes();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    messageDigest.update(bytes);
                    return bytes2Hex(messageDigest.digest());
                } catch (Exception unused) {
                    return null;
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "encrypt by SHA1 e is " + th2);
                }
                return null;
            }
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "encrypt by SHA1 e is " + e10);
            }
            return null;
        }
    }

    public static String genId() {
        return "1234567890";
    }

    public static byte[] genIv() {
        byte[] miniArray = getMiniArray();
        return new byte[]{10, 1, (byte) (10 + 1), 5, 4, (byte) (10 + 5), 7, 9, BTConstants.NOTIFY_TYPE_XMLY, 3, miniArray[0], miniArray[1], miniArray[2], miniArray[3], miniArray[4], (byte) (100 - 9)};
    }

    public static byte[] genSin() {
        byte[] miniArray = getMiniArray();
        return new byte[]{CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_SEND_STOCK_CONTENT, (byte) (miniArray[4] + CommandCode.COMMAND_RET_BS_DATA), 50, (byte) (55 + 57), CommandCode.COMMAND_RET_BIND, (byte) (69 + 43), CommandCode.COMMAND_SHAVE_SWITCH, 57, CommandCode.COMMAND_RET_BIND, (byte) (97 + 2), 90, 120, (byte) (97 + miniArray[1]), (byte) (miniArray[0] + CommandCode.COMMAND_BIND_QR_CODE), (byte) (90 + miniArray[2])};
    }

    public static byte[] genUmc() {
        return new byte[]{BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 8, 0, 0, 0, 0, 0, 0, 0, 1, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 0, 26, -1, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 102, CommandCode.COMMAND_RET_STEP_DATA, 19, 78, CommandCode.COMMAND_SEND_NEWS_CONTENT, BTConstants.NOTIFY_TYPE_XMLY, 58, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 26, 6, CommandCode.COMMAND_RET_BF_DATA, 16, 68, CommandCode.COMMAND_RET_HR_DATA, 2, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_SET_ALIPAY_INFO, 79, 16, 90, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_SEND_WEATHER, 79, 12, CommandCode.COMMAND_SET_PUSH_DIAL, 57, 16, 88, 123, 95, 100, CommandCode.COMMAND_SEND_NEWS_CONTENT, 91, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, 104, 59, 61, 20, 57, 25, 2, 63, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_SET_TEMP_DETECT, 18, 100, 102, 120, 100, 5, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_REQ_UNBIND, 123, 0, CommandCode.COMMAND_RET_BATTERY_DATA, 57, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_RET_FIRMWA_DATA, 25, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_RET_SLEEP_DATA, 93, 22, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 20, 46, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_QUERY_QR_CODE, 117, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_SEND_STOCK_CONTENT, 110, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 2, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 18, 22, 120, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_RET_SLEEP_DATA, 105, CommandCode.COMMAND_SET_NOTIFY, 63, 117, 99, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_RET_BS_DATA, 48, 5, 108, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_RET_STEP_DATA, 103, 123, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_SET_PAYMENT_INFO, 58, CommandCode.COMMAND_SET_PAYMENT_INFO, 3, CommandCode.COMMAND_REQ_UNBIND, CommandCode.COMMAND_RET_BF_DATA, 13, 63, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_TEST_GET_FLASH, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_RET_UPDATE_DATA, -101, CommandCode.COMMAND_CON_INTERPRETATION, -110, -6, -48, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, CommandCode.COMMAND_SET_BOOT_ANI, -66, -127, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_MARK, -119, -107, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, -62, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, -127, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_TEST_SET_MOTION_STATE, CommandCode.COMMAND_RET_AI_DIAL_MAKE, -103, -105, CommandCode.COMMAND_SET_TEST_MODE, CommandCode.COMMAND_CON_CALL, -97, CommandCode.COMMAND_TEST_RESTORE, -69, -30, CommandCode.COMMAND_CON_NEW_AI_RECORD, -108, CommandCode.COMMAND_SEND_CHATAI_OPST, -79, -26, -6, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_RET_AI_DIAL_INFO, -13, -45, CommandCode.COMMAND_TEST_SYNCH_SLEEP_DATA, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -109, -97, -30, CommandCode.COMMAND_CON_SendFileSt, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_TEST_SET_MOTION_STATE, -10, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_REQ_BADGE_INFO, -5, -6, CommandCode.COMMAND_SEND_CHATAI_OPST, CommandCode.COMMAND_RET_UPDATE_DATA, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, -109, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -104, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_SEND_NAVIGATION, -43, CommandCode.COMMAND_REP_BADGE_INFO, -43, -5, CommandCode.COMMAND_CON_UPGRADE, CommandCode.COMMAND_REQ_BADGE_INFO, -35, -30, -102, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_SEND_CHATAI_REQTXT, -50, CommandCode.COMMAND_CON_TRANSLATOR, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -1, -107, CommandCode.COMMAND_RET_AI_DIAL_STYLE, -43, -56, CommandCode.COMMAND_SEND_CHATAI_RESTXT, CommandCode.COMMAND_CONRQ_GeoInfo, -35, -53, -62, CommandCode.COMMAND_RET_UPDATE_RESULT, CommandCode.COMMAND_REQ_ALARM_RING, -5, CommandCode.COMMAND_SEND_NAVIGATION, CommandCode.COMMAND_TEST_SET_BROADCAST_DATA, CommandCode.COMMAND_REP_BADGE_INFO, -54, -13, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_TEST_RESTART, -43, 111, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_SEND_CHATAI_RESTXT, 0, 0, 0};
    }

    public static String[] getActiveUser(Context context) {
        return C11753c.m64490a(context);
    }

    public static String getApmFlag() {
        Method declaredMethod;
        try {
            Class<?> cls = getClass("com.umeng.umcrash.UMCrash");
            if (cls == null || (declaredMethod = cls.getDeclaredMethod("getUMAPMFlag", null)) == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(cls, null);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getAppHashKey(Context context) {
        return DeviceConfig.getAppHashKey(context);
    }

    public static String getAppMD5Signature(Context context) {
        String strReplace = "";
        try {
            String appMD5Signature = DeviceConfig.getAppMD5Signature(context);
            try {
                if (TextUtils.isEmpty(appMD5Signature)) {
                    return appMD5Signature;
                }
                strReplace = appMD5Signature.replace(SystemInfoUtil.COLON, "");
                return strReplace.toLowerCase();
            } catch (Throwable unused) {
                return appMD5Signature;
            }
        } catch (Throwable unused2) {
            return strReplace;
        }
    }

    public static String getAppName(Context context) {
        return DeviceConfig.getAppName(context);
    }

    public static String getAppSHA1Key(Context context) {
        return DeviceConfig.getAppSHA1Key(context);
    }

    public static String getAppVersinoCode(Context context, String str) {
        if (context != null && str != null) {
            try {
                PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, str, 64);
                if (packageInfoM65919a != null) {
                    return String.valueOf(packageInfoM65919a.versionCode);
                }
            } catch (Exception e10) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get app version code e is " + e10);
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get app version code e is " + th2);
                }
            }
        }
        return "";
    }

    public static String getAppVersionCode(Context context) {
        if (!TextUtils.isEmpty(sAppVersionCode)) {
            return sAppVersionCode;
        }
        if (context != null) {
            try {
                PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, context.getPackageName(), 64);
                if (packageInfoM65919a != null) {
                    String strValueOf = String.valueOf(packageInfoM65919a.versionCode);
                    sAppVersionCode = strValueOf;
                    return strValueOf;
                }
            } catch (Exception e10) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get app version code e is " + e10);
                }
                return "";
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get app version code e is " + th2);
                }
                return "";
            }
        }
        return "";
    }

    public static String getAppVersionName(Context context) {
        if (!TextUtils.isEmpty(sAppVersionName)) {
            return sAppVersionName;
        }
        if (context != null) {
            try {
                PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, context.getPackageName(), 64);
                if (packageInfoM65919a != null) {
                    String str = packageInfoM65919a.versionName;
                    sAppVersionName = str;
                    return str;
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get app version name e is " + th2);
                }
                return "";
            }
        }
        return "";
    }

    public static String getAppkey(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return !TextUtils.isEmpty(UMConfigure.sAppkey) ? UMConfigure.sAppkey : getMultiProcessSP(context, "appkey");
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get app key e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get app key e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
            return null;
        }
    }

    public static String getAppkeyByXML(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null) {
                return null;
            }
            String string = applicationInfo.metaData.getString("UMENG_APPKEY");
            if (string != null) {
                return string.trim();
            }
            if (!AnalyticsConstants.UM_DEBUG) {
                return null;
            }
            MLog.m65576i(AnalyticsConstants.LOG_TAG, "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Properties getBuildProp() throws Throwable {
        Properties properties = new Properties();
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
                try {
                    properties.load(fileInputStream2);
                    fileInputStream2.close();
                    return properties;
                } catch (IOException unused) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return properties;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                return properties;
            }
        } catch (IOException unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String getCPU() {
        String line = null;
        try {
            try {
                FileReader fileReader = new FileReader("/proc/cpuinfo");
                try {
                    BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
                    line = bufferedReader.readLine();
                    bufferedReader.close();
                    fileReader.close();
                } catch (IOException e10) {
                    if (AnalyticsConstants.UM_DEBUG) {
                        Log.e(TAG, "Could not read from file /proc/cpuinfo, e is " + e10);
                    }
                }
            } catch (FileNotFoundException e11) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "Could not read from file /proc/cpuinfo, e is " + e11);
                }
            }
            return line != null ? line.substring(line.indexOf(58) + 1).trim() : "";
        } catch (Exception e12) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get cpu e is " + e12);
            }
            return "";
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get cpu e is " + th2);
            }
            return "";
        }
    }

    public static String getChannel(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return !TextUtils.isEmpty(UMConfigure.sChannel) ? UMConfigure.sChannel : getMultiProcessSP(context, "channel");
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get channel e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get channel e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
            return null;
        }
    }

    public static String getChannelByXML(Context context) {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("UMENG_CHANNEL")) == null) {
                return null;
            }
            String string = obj.toString();
            if (string != null) {
                return string.trim();
            }
            if (!AnalyticsConstants.UM_DEBUG) {
                return null;
            }
            MLog.m65576i(AnalyticsConstants.LOG_TAG, "Could not read UMENG_CHANNEL meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> getClass(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getDeviceToken(Context context) {
        Object objInvoke;
        Method method;
        Object objInvoke2;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                Class<?> cls = Class.forName("com.umeng.message.PushAgent");
                Method method2 = cls.getMethod("getInstance", Context.class);
                if (method2 != null && (objInvoke = method2.invoke(cls, applicationContext)) != null && (method = cls.getMethod("getRegistrationId", null)) != null && (objInvoke2 = method.invoke(objInvoke, null)) != null && (objInvoke2 instanceof String)) {
                    return (String) objInvoke2;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String getDeviceType(Context context) {
        if (context == null) {
            return JNISearchConst.JNI_PHONE;
        }
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? "Tablet" : JNISearchConst.JNI_PHONE;
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get device type e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get device type e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
            return null;
        }
    }

    public static String getDisplayResolution(Context context) {
        if (context == null) {
            return "";
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return "";
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            int i10 = displayMetrics.widthPixels;
            return String.valueOf(displayMetrics.heightPixels) + "*" + String.valueOf(i10);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get display resolution e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return "";
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get display resolution e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
            return "";
        }
    }

    public static String getFileMD5(File file) {
        try {
            try {
                byte[] bArr = new byte[1024];
                try {
                    if (!file.isFile()) {
                        return "";
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    while (true) {
                        int i10 = fileInputStream.read(bArr, 0, 1024);
                        if (i10 == -1) {
                            fileInputStream.close();
                            return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
                        }
                        messageDigest.update(bArr, 0, i10);
                    }
                } catch (Exception unused) {
                    return null;
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get file MD5 e is " + th2);
                }
                return null;
            }
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get file MD5 e is " + e10);
            }
            return null;
        }
    }

    private static String getFlymeVersion(Properties properties) {
        try {
            String lowerCase = properties.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
            if (lowerCase.contains("flyme os")) {
                return lowerCase.split(" ")[2];
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String[] getGPU(GL10 gl10) {
        try {
            return new String[]{gl10.glGetString(7936), gl10.glGetString(7937)};
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "Could not read gpu infor, e is " + e10);
            }
            return new String[0];
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "Could not read gpu infor, e is " + th2);
            }
            return new String[0];
        }
    }

    public static String getLastAppkey(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return getMultiProcessSP(context, KEY_LAST_APP_KEY);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get last app key e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get last app key e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
            return null;
        }
    }

    public static Locale getLocale(Context context) {
        Locale locale;
        if (context == null) {
            return null;
        }
        try {
            try {
                Configuration configuration = new Configuration();
                configuration.setToDefaults();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                locale = configuration.locale;
            } catch (Exception e10) {
                try {
                    if (AnalyticsConstants.UM_DEBUG) {
                        Log.e(TAG, "fail to read user config locale, e is " + e10);
                    }
                    locale = null;
                } catch (Exception e11) {
                    if (AnalyticsConstants.UM_DEBUG) {
                        Log.e(TAG, "get locale e is " + e11);
                    }
                    UMCrashManager.reportCrash(context, e11);
                    return null;
                }
            }
            return locale == null ? Locale.getDefault() : locale;
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get locale e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
            return null;
        }
    }

    public static String getMac(Context context) {
        return null;
    }

    private static byte[] getMiniArray() {
        return new byte[]{1, 6, 8, 12, 13};
    }

    public static JSONObject getModuleVer() {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C11807bt.f67078bi, "1.2.0");
                if (!TextUtils.isEmpty(VALUE_ANALYTICS_VERSION)) {
                    jSONObject.put(C11807bt.f67079bj, VALUE_ANALYTICS_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_GAME_VERSION)) {
                    jSONObject.put(C11807bt.f67080bk, VALUE_GAME_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_PUSH_VERSION)) {
                    jSONObject.put(C11807bt.f67081bl, VALUE_PUSH_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_SHARE_VERSION)) {
                    jSONObject.put(C11807bt.f67082bm, VALUE_SHARE_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_APM_VERSION)) {
                    jSONObject.put(C11807bt.f67083bn, VALUE_APM_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_VERIFY_VERSION)) {
                    jSONObject.put(C11807bt.f67084bo, VALUE_VERIFY_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_SMS_VERSION)) {
                    jSONObject.put(C11807bt.f67085bp, VALUE_SMS_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_REC_VERSION_NAME)) {
                    jSONObject.put(C11807bt.f67086bq, VALUE_REC_VERSION_NAME);
                }
                if (!TextUtils.isEmpty(VALUE_VISUAL_VERSION)) {
                    jSONObject.put(C11807bt.f67087br, VALUE_VISUAL_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_ASMS_VERSION)) {
                    jSONObject.put(C11807bt.f67088bs, VALUE_ASMS_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_LINK_VERSION)) {
                    jSONObject.put(C11807bt.f67089bt, VALUE_LINK_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_ABTEST_VERSION)) {
                    jSONObject.put(C11807bt.f67090bu, VALUE_ABTEST_VERSION);
                }
                if (!TextUtils.isEmpty(VALUE_ANTI_VERSION)) {
                    jSONObject.put(C11807bt.f67091bv, VALUE_ANTI_VERSION);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String getMultiProcessSP(Context context, String str) {
        SharedPreferences sharedPreferences;
        try {
            synchronized (spLock) {
                if (context != null) {
                    try {
                        if (!TextUtils.isEmpty(str)) {
                            if (isMainProgress(context)) {
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(KEY_SHARED_PREFERENCES_NAME, 0);
                            } else {
                                String subProcessName = UMFrUtils.getSubProcessName(context);
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(subProcessName + JNISearchConst.LAYER_ID_DIVIDER + KEY_SHARED_PREFERENCES_NAME, 0);
                            }
                            if (sharedPreferences == null) {
                                return null;
                            }
                            return sharedPreferences.getString(str, null);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String[] getNetworkAccessMode(Context context) {
        String[] strArr = {"", ""};
        if (context != null) {
            try {
                if (!checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                    strArr[0] = "";
                    return strArr;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    strArr[0] = "";
                    return strArr;
                }
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    strArr[0] = "Wi-Fi";
                    return strArr;
                }
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                if (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) {
                    strArr[0] = "2G/3G";
                    strArr[1] = networkInfo2.getSubtypeName();
                    return strArr;
                }
            } catch (Exception e10) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get network access mode e is " + e10);
                }
                UMCrashManager.reportCrash(context, e10);
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get network access mode e is " + th2);
                }
                UMCrashManager.reportCrash(context, th2);
            }
        }
        return strArr;
    }

    public static String getNetworkOperatorName(Context context) {
        return DeviceConfig.getNetworkOperatorName(context);
    }

    public static String getOaidRequiredTime(Context context) {
        if (!FieldManager.allow(C11996d.f68474G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(C11973i.f68315a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(C11973i.f68317c, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getOperator(Context context) {
        String registeredOperator = DeviceConfig.getRegisteredOperator(context);
        return TextUtils.isEmpty(registeredOperator) ? "Unknown" : registeredOperator;
    }

    public static String getRegisteredOperator(Context context) {
        return DeviceConfig.getRegisteredOperator(context);
    }

    public static String getSubOSName(Context context) {
        if (context == null) {
            return null;
        }
        try {
            try {
                Properties buildProp = getBuildProp();
                try {
                    String property = buildProp.getProperty(KEY_MIUI_VERSION_NAME);
                    if (!TextUtils.isEmpty(property)) {
                        return "MIUI";
                    }
                    if (isFlyMe()) {
                        return "Flyme";
                    }
                    return !TextUtils.isEmpty(getYunOSVersion(buildProp)) ? "YunOS" : property;
                } catch (Exception e10) {
                    UMCrashManager.reportCrash(context, e10);
                    return null;
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get sub os name e is " + th2);
                }
                UMCrashManager.reportCrash(context, th2);
                return null;
            }
        } catch (Exception e11) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get sub os name e is " + e11);
            }
            UMCrashManager.reportCrash(context, e11);
            return null;
        }
    }

    public static String getSubOSVersion(Context context) {
        if (context == null) {
            return null;
        }
        try {
            try {
                Properties buildProp = getBuildProp();
                try {
                    String property = buildProp.getProperty(KEY_MIUI_VERSION_NAME);
                    if (TextUtils.isEmpty(property)) {
                        try {
                            return isFlyMe() ? getFlymeVersion(buildProp) : getYunOSVersion(buildProp);
                        } catch (Exception unused) {
                        }
                    }
                    return property;
                } catch (Exception e10) {
                    UMCrashManager.reportCrash(context, e10);
                    return null;
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get sub os version e is " + th2);
                }
                UMCrashManager.reportCrash(context, th2);
                return null;
            }
        } catch (Exception e11) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "get sub os version e is " + e11);
            }
            UMCrashManager.reportCrash(context, e11);
            return null;
        }
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static int getTargetSdkVersion(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String getUMId(Context context) {
        if (context != null) {
            try {
                return UMEnvelopeBuild.imprintProperty(context.getApplicationContext(), C11807bt.f67099g, null);
            } catch (Exception e10) {
                UMCrashManager.reportCrash(context, e10);
            }
        }
        return null;
    }

    public static String getUUIDForZid(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SP_FILE_NAME, 0);
        return sharedPreferences != null ? sharedPreferences.getString("session_id", "") : "";
    }

    public static String getUmengToken(Context context) {
        if (context != null) {
            try {
                return UMEnvelopeBuild.imprintProperty(context.getApplicationContext(), "ztoken", null);
            } catch (Exception e10) {
                UMCrashManager.reportCrash(context, e10);
            }
        }
        return null;
    }

    private static String getYunOSVersion(Properties properties) {
        try {
            String property = properties.getProperty("ro.yunos.version");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return property;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getZid(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (UMConfigure.needSendZcfgEnv(applicationContext)) {
            return null;
        }
        return C11935b.m65413a(applicationContext).m65414a().m65432a();
    }

    public static boolean isAppInstalled(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return C11994b.m65918a().m65919a(context, str, 0) != null;
        } catch (Throwable unused) {
        }
    }

    public static boolean isApplication(Context context) {
        try {
            String name = context.getApplicationContext().getClass().getSuperclass().getName();
            return !TextUtils.isEmpty(name) && name.equals("android.app.Application");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isDebug(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return false;
        }
    }

    private static boolean isFlyMe() {
        try {
            Build.class.getMethod("hasSmartBar", null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isMainProgress(Context context) {
        try {
            String currentProcessName = UMFrUtils.getCurrentProcessName(context);
            String packageName = context.getApplicationContext().getPackageName();
            return (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isSdCardWrittenable() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String parseId(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String readStreamToString(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[1024];
        StringWriter stringWriter = new StringWriter();
        while (true) {
            int i10 = inputStreamReader.read(cArr);
            if (-1 == i10) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, i10);
        }
    }

    private static void safeClose(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void saveSDKComponent() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(C11807bt.f67018aB);
        if (UMConfigure.isDebugLog()) {
            UMLog.mutlInfo(2, "统计SDK版本号: 9.8.0");
        }
        VALUE_ANALYTICS_VERSION = "9.8.0";
        String strM65420b = C11936c.m65420b();
        if (!TextUtils.isEmpty(strM65420b)) {
            VALUE_ASMS_VERSION = strM65420b;
            if (UMConfigure.isDebugLog()) {
                UMLog.mutlInfo(2, "ZID SDK版本号: " + strM65420b);
            }
        }
        Class<?> cls = getClass("com.umeng.analytics.game.GameSdkVersion");
        if (cls != null) {
            stringBuffer.append("g");
            try {
                String str = (String) cls.getDeclaredField("SDK_VERSION").get(cls);
                if (!TextUtils.isEmpty(str)) {
                    VALUE_GAME_VERSION = str;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "游戏统计SDK版本号: " + str);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        Class<?> cls2 = getClass("com.umeng.vt.V");
        if (cls2 != null) {
            stringBuffer.append(C11807bt.f67027aK);
            try {
                String str2 = (String) cls2.getDeclaredField("VERSION").get(cls2);
                if (!TextUtils.isEmpty(str2)) {
                    VALUE_VISUAL_VERSION = str2;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "可视化埋点SDK版本号: " + str2);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (getClass("com.umeng.message.PushAgent") != null) {
            stringBuffer.append("p");
            Class<?> cls3 = getClass("com.umeng.message.MsgConstant");
            if (cls3 != null) {
                try {
                    String str3 = (String) cls3.getDeclaredField("SDK_VERSION").get(cls3);
                    if (!TextUtils.isEmpty(str3)) {
                        VALUE_PUSH_VERSION = str3;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "推送SDK版本号: " + str3);
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
        }
        Class<?> cls4 = getClass("com.umeng.socialize.UMShareAPI");
        if (cls4 != null) {
            stringBuffer.append("s");
            Class<?> cls5 = getClass("com.umeng.a");
            if (cls5 != null) {
                try {
                    String str4 = (String) cls5.getDeclaredField("g").get(cls5);
                    if (!TextUtils.isEmpty(str4)) {
                        VALUE_SHARE_VERSION = str4;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "分享SDK版本号: " + str4);
                        }
                    }
                } catch (Throwable unused4) {
                }
            }
            if (TextUtils.isEmpty(VALUE_SHARE_VERSION)) {
                try {
                    Method declaredMethod = cls4.getDeclaredMethod("getSdkVersion", null);
                    declaredMethod.setAccessible(true);
                    VALUE_SHARE_VERSION = (String) declaredMethod.invoke(cls4, null);
                } catch (Throwable unused5) {
                }
            }
        }
        if (getClass("com.umeng.error.UMError") != null) {
            stringBuffer.append("e");
        }
        if (getClass("com.umeng.umzid.ZIDManager") != null) {
            stringBuffer.append("z");
        }
        stringBuffer.append(C11807bt.f67025aI);
        if (SdkVersion.SDK_TYPE != 1 && getClass("com.umeng.commonsdk.internal.UMOplus") != null) {
            stringBuffer.append("o");
        }
        if (getClass("com.umeng.airec.RecAgent") != null) {
            stringBuffer.append(C11807bt.f67030aN);
            Class<?> cls6 = getClass("com.umeng.airec.BuildConfig");
            if (cls6 != null) {
                try {
                    String str5 = (String) cls6.getDeclaredField("VERSION_NAME").get(cls6);
                    if (!TextUtils.isEmpty(str5)) {
                        VALUE_REC_VERSION_NAME = str5;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "智能推荐SDK版本号: " + str5);
                        }
                    }
                } catch (Throwable unused6) {
                }
            }
        }
        Class<?> cls7 = getClass("com.umeng.umverify.UMVerifyHelper");
        if (cls7 != null) {
            stringBuffer.append("n");
            try {
                Method declaredMethod2 = cls7.getDeclaredMethod("getUVerifyVersion", null);
                if (declaredMethod2 != null) {
                    String str6 = (String) declaredMethod2.invoke(cls7, null);
                    if (!TextUtils.isEmpty(str6)) {
                        VALUE_VERIFY_VERSION = str6;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "号码认证SDK版本号: " + str6);
                        }
                    }
                }
            } catch (Throwable unused7) {
            }
        }
        Class<?> cls8 = getClass("com.umeng.sms.UMSMS");
        if (cls8 != null) {
            stringBuffer.append("m");
            try {
                Method declaredMethod3 = cls8.getDeclaredMethod("getVersion", null);
                if (declaredMethod3 != null) {
                    String str7 = (String) declaredMethod3.invoke(cls8, null);
                    if (!TextUtils.isEmpty(str7)) {
                        VALUE_SMS_VERSION = str7;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "短信验证码SDK版本号: " + str7);
                        }
                    }
                }
            } catch (Throwable unused8) {
            }
        }
        try {
            Class<?> cls9 = getClass("com.umeng.umcrash.UMCrash");
            if (cls9 != null) {
                stringBuffer.append(C11807bt.f67028aL);
                Field declaredField = cls9.getDeclaredField("crashSdkVersion");
                declaredField.setAccessible(true);
                String str8 = (String) declaredField.get(cls9);
                if (!TextUtils.isEmpty(str8)) {
                    VALUE_APM_VERSION = str8;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "APM SDK版本号: " + str8);
                    }
                }
            }
        } catch (Throwable unused9) {
        }
        Class<?> cls10 = getClass("com.umeng.umlink.MobclickLink");
        if (cls10 != null) {
            stringBuffer.append("l");
            try {
                Method declaredMethod4 = cls10.getDeclaredMethod("getVersion", null);
                if (declaredMethod4 != null) {
                    String str9 = (String) declaredMethod4.invoke(cls10, null);
                    if (!TextUtils.isEmpty(str9)) {
                        VALUE_LINK_VERSION = str9;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "ULink SDK版本号: " + str9);
                        }
                    }
                }
            } catch (Throwable unused10) {
            }
        }
        Class<?> cls11 = getClass("com.umeng.cconfig.UMRemoteConfig");
        if (cls11 != null) {
            try {
                Method declaredMethod5 = cls11.getDeclaredMethod("getVersion", null);
                if (declaredMethod5 != null) {
                    stringBuffer.append(C11807bt.f67031aO);
                    String str10 = (String) declaredMethod5.invoke(cls11, null);
                    if (!TextUtils.isEmpty(str10)) {
                        VALUE_ABTEST_VERSION = str10;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "UABTEST SDK版本号: " + str10);
                        }
                    }
                }
            } catch (Throwable unused11) {
            }
        }
        Class<?> cls12 = getClass("com.uyumao.sdk.UYMManager");
        if (cls12 != null) {
            try {
                Method declaredMethod6 = cls12.getDeclaredMethod("getSdkVersion", null);
                if (declaredMethod6 != null) {
                    stringBuffer.append("r");
                    String str11 = (String) declaredMethod6.invoke(cls12, null);
                    if (!TextUtils.isEmpty(str11)) {
                        VALUE_ANTI_VERSION = str11;
                        if (UMConfigure.isDebugLog()) {
                            UMLog.mutlInfo(2, "ANTI SDK版本号: " + str11);
                        }
                    }
                }
            } catch (Throwable unused12) {
            }
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return;
        }
        C11958b.f68226a = stringBuffer.toString();
        Log.i(AnalyticsConstants.LOG_TAG, "module init:" + C11958b.f68226a);
    }

    public static void setAppkey(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, "appkey", str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "set app key e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "set app key e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
        }
    }

    public static void setChannel(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, "channel", str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "set channel e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "set channel e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
        }
    }

    public static void setLastAppkey(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, KEY_LAST_APP_KEY, str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "set last app key e is " + e10);
            }
            UMCrashManager.reportCrash(context, e10);
        } catch (Throwable th2) {
            if (AnalyticsConstants.UM_DEBUG) {
                Log.e(TAG, "set last app key e is " + th2);
            }
            UMCrashManager.reportCrash(context, th2);
        }
    }

    public static void setMultiProcessSP(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        try {
            synchronized (spLock) {
                if (context != null) {
                    try {
                        if (!TextUtils.isEmpty(str) && str2 != null) {
                            if (isMainProgress(context)) {
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(KEY_SHARED_PREFERENCES_NAME, 0);
                            } else {
                                String subProcessName = UMFrUtils.getSubProcessName(context);
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(subProcessName + JNISearchConst.LAYER_ID_DIVIDER + KEY_SHARED_PREFERENCES_NAME, 0);
                            }
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().putString(str, str2).commit();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void setUUIDForZid(Context context) {
        String string;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SP_FILE_NAME, 0);
        try {
            string = UUID.randomUUID().toString();
        } catch (Throwable unused) {
            string = "";
        }
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("session_id", string).commit();
        }
    }

    public static String getAppVersionName(Context context, String str) {
        if (context != null && str != null) {
            try {
                PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, str, 64);
                if (packageInfoM65919a != null) {
                    return packageInfoM65919a.versionName;
                }
            } catch (Throwable th2) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "get app version name e is " + th2);
                }
                UMCrashManager.reportCrash(context, th2);
            }
        }
        return "";
    }
}

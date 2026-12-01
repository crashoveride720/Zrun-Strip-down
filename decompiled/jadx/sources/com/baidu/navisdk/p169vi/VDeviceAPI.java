package com.baidu.navisdk.p169vi;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.PhoneNumberUtils;
import android.webkit.MimeTypeMap;
import com.baidu.navisdk.C6462u;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VDeviceAPI {
    public static final String APP_NAME_BAIDU_MAP = "BaiduMap";
    public static final String APP_PRODUCT_KIND = "baiduNavi_SDK_FOR_Map";
    private static final int ERROR_INVALID_ADDRESS = 1;
    private static final int ERROR_INVALID_FILE_FORMAT = 2;
    private static final String TAG = "VDeviceAPI in java";
    private static PowerManager.WakeLock mWakeLock;
    private static Context sContext;
    private static String sSDCardCachePath;
    private static String sSDCardPath;

    /* JADX INFO: renamed from: com.baidu.navisdk.vi.VDeviceAPI$a */
    public class C7434a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f35622a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7434a(String str, String str2, String str3) {
            super(str, str2);
            this.f35622a = str3;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            TipTool.onCreateJNIToast(VDeviceAPI.sContext, this.f35622a);
            return null;
        }
    }

    public static String add(String str, String str2) {
        return new BigInteger(str).add(new BigInteger(str2)).toString();
    }

    public static String divide(String str, String str2) {
        return new BigInteger(str).divide(new BigInteger(str2)).toString();
    }

    public static boolean equals(String str, String str2) {
        return new BigInteger(str).compareTo(new BigInteger(str2)) == 0;
    }

    public static String getAppPackageName() {
        return C7261e0.m38058g();
    }

    public static String getAppPackageVersion() {
        return C7261e0.m38065k();
    }

    public static String getAppProductKind() {
        LogUtil.m37974e("VDeviceAPI", "getAppProductKind");
        return APP_PRODUCT_KIND;
    }

    public static int getAppVersionCode() {
        return C7261e0.m38064j();
    }

    public static long getAvailableMemory() {
        Context context = sContext;
        if (context == null) {
            return 0L;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / 1024;
    }

    public static String getCachePath() {
        return sSDCardCachePath;
    }

    public static String getChannelID() {
        String strM38216a = "baidu";
        if (sContext == null) {
            return "baidu";
        }
        String str = "/data/data/" + sContext.getPackageName() + "/channel";
        File file = new File(str);
        if (file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                strM38216a = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8)).readLine();
                fileInputStream.close();
            } catch (Exception e10) {
                LogUtil.m37974e("", e10.toString());
            }
        } else {
            try {
                InputStream inputStreamOpen = sContext.getAssets().open("channel");
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
                fileOutputStream.write(bArr);
                strM38216a = C7283p0.m38216a(bArr, "UTF-8");
                fileOutputStream.close();
                inputStreamOpen.close();
            } catch (IOException e11) {
                LogUtil.m37974e("", e11.toString());
            }
        }
        return strM38216a.trim();
    }

    public static String getCuid() {
        LogUtil.m37974e("VDeviceAPI", "getCuid");
        return C7261e0.m38054e();
    }

    public static int getCurrentNetworkType() {
        return C7257c0.m38016c(sContext);
    }

    public static String getDataVersion() {
        return C6462u.m31493b();
    }

    public static long getFreeSpace() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getPath());
        return (((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks())) / 1024;
    }

    public static String getImei() {
        return "000000000000000";
    }

    public static String getMacAddress() {
        return "";
    }

    public static String getModuleFileName() {
        Context context = sContext;
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getAbsolutePath();
    }

    public static VNetworkInfo getNetworkInfo(int i10) {
        return new VNetworkInfo(C7257c0.m38013a(sContext, i10));
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getPhoneType() {
        String str = Build.MODEL;
        return (str == null || str.length() == 0) ? NetworkUtil.NETWORK_CLASS_UNKNOWN : str;
    }

    public static String getSDKVersion() {
        return C6462u.m31492a();
    }

    public static int getScreenBrightness() {
        int i10;
        Context context = sContext;
        if (context == null) {
            return -1;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            i10 = Settings.System.getInt(contentResolver, "screen_brightness_mode");
        } catch (Settings.SettingNotFoundException e10) {
            LogUtil.m37974e("", e10.toString());
            i10 = 0;
        }
        if (i10 == 1) {
            return -1;
        }
        try {
            return Settings.System.getInt(contentResolver, "screen_brightness");
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public static float getScreenDensity() {
        return ScreenUtil.getInstance().getDensity();
    }

    public static int getScreenDensityDpi() {
        return ScreenUtil.getInstance().getDPI();
    }

    public static long getSdcardFreeSpace() {
        long blockSize;
        long availableBlocks = 0;
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            blockSize = statFs.getBlockSize();
            try {
                availableBlocks = statFs.getAvailableBlocks();
            } catch (Exception unused) {
                LogUtil.m37974e(TAG, "getSdcardFreeSpace fail");
            }
        } catch (Exception unused2) {
            blockSize = 0;
        }
        return (blockSize * availableBlocks) / 1024;
    }

    public static String getSdcardPath() {
        return sSDCardPath;
    }

    public static long getSdcardTotalSpace() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount())) / 1024;
    }

    public static float getSystemMetricsX() {
        return ScreenUtil.getInstance().getWidthPixels();
    }

    public static float getSystemMetricsY() {
        return ScreenUtil.getInstance().getHeightPixels();
    }

    public static long getTotalMemory() {
        try {
            FileReader fileReader = new FileReader("/proc/meminfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 8192);
            long jIntValue = Integer.valueOf(bufferedReader.readLine().split("\\s+")[1]).intValue();
            try {
                bufferedReader.close();
                fileReader.close();
                return jIntValue;
            } catch (IOException unused) {
                return jIntValue;
            }
        } catch (IOException unused2) {
            return 0L;
        }
    }

    public static long getTotalSpace() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getPath());
        return (((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount())) / 1024;
    }

    public static ScanResult[] getWifiHotpot() {
        Context context = sContext;
        if (context == null) {
            return null;
        }
        List<ScanResult> scanResults = ((WifiManager) context.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getScanResults();
        return (ScanResult[]) scanResults.toArray(new ScanResult[scanResults.size()]);
    }

    public static int getWindowHeight() {
        return ScreenUtil.getInstance().getHeightPixels();
    }

    public static int getWindowWidth() {
        return ScreenUtil.getInstance().getWidthPixels();
    }

    /* JADX INFO: renamed from: gt */
    public static boolean m39147gt(String str, String str2) {
        return new BigInteger(str).compareTo(new BigInteger(str2)) > 0;
    }

    public static void init(Context context, String str, String str2) {
        sContext = context;
        sSDCardPath = str;
        sSDCardCachePath = str2;
    }

    public static int isWifiConnected() {
        return C7257c0.m38018e(sContext) ? 1 : 0;
    }

    /* JADX INFO: renamed from: lt */
    public static boolean m39148lt(String str, String str2) {
        return new BigInteger(str).compareTo(new BigInteger(str2)) < 0;
    }

    public static void makeCall(String str) {
        if (sContext == null) {
            return;
        }
        sContext.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str)));
    }

    public static String mod(String str, String str2) {
        return new BigInteger(str).mod(new BigInteger(str2)).toString();
    }

    public static String multiply(String str, String str2) {
        return new BigInteger(str).multiply(new BigInteger(str2)).toString();
    }

    public static boolean nlt(String str, String str2) {
        return new BigInteger(str).compareTo(new BigInteger(str2)) >= 0;
    }

    public static native void onNetworkStateChanged();

    public static void openUrl(String str) {
        if (sContext == null) {
            return;
        }
        sContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public static String powerMod(String str, int i10, String str2) {
        BigInteger bigInteger = new BigInteger(str);
        BigInteger bigInteger2 = new BigInteger(str2);
        BigInteger bigInteger3 = new BigInteger("1");
        while (i10 > 0) {
            if (i10 % 2 != 0) {
                bigInteger3 = bigInteger3.multiply(bigInteger).mod(bigInteger2);
                i10--;
            } else {
                bigInteger = bigInteger.multiply(bigInteger).mod(bigInteger2);
                i10 /= 2;
            }
        }
        return bigInteger3.mod(bigInteger2).toString();
    }

    public static int sendMMS(String str, String str2, String str3, String str4) {
        if (sContext == null) {
            return 0;
        }
        if (!PhoneNumberUtils.isWellFormedSmsAddress(str)) {
            LogUtil.m37974e(TAG, "invalid address: " + str);
            return 1;
        }
        try {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(str4)).toString()));
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("address", str);
            intent.putExtra("subject", str2);
            intent.putExtra("sms_body", str3);
            intent.putExtra("android.intent.extra.STREAM", Uri.parse("file://" + str4));
            intent.setType(mimeTypeFromExtension);
            sContext.startActivity(intent);
            return 0;
        } catch (Exception unused) {
            LogUtil.m37974e(TAG, "can't get the mimetype of this file: " + str4);
            return 2;
        }
    }

    public static void sendSMS(String str, String str2) {
        if (sContext == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
        intent.putExtra("sms_body", str2);
        sContext.startActivity(intent);
    }

    public static boolean setNetworkChangedCallback() {
        return false;
    }

    @SuppressLint({"Wakelock"})
    public static void setScreenAlwaysOn(boolean z10) {
        try {
            if (z10) {
                if (mWakeLock == null) {
                    try {
                        PowerManager powerManager = (PowerManager) sContext.getSystemService("power");
                        if (powerManager != null) {
                            mWakeLock = powerManager.newWakeLock(536870922, "VDeviceAPI");
                        }
                    } catch (Exception unused) {
                    }
                }
                PowerManager.WakeLock wakeLock = mWakeLock;
                if (wakeLock != null) {
                    wakeLock.acquire();
                }
            } else {
                PowerManager.WakeLock wakeLock2 = mWakeLock;
                if (wakeLock2 != null && wakeLock2.isHeld()) {
                    mWakeLock.release();
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static void setupSoftware(String str) {
        if (sContext == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.fromFile(new File(str)), "application/vnd.android.package-archive");
        sContext.startActivity(intent);
    }

    public static void showJniToast(String str) {
        InterfaceC4692h interfaceC4692hM21153c = C4678c.m21147p().m21153c();
        if (interfaceC4692hM21153c == null || !interfaceC4692hM21153c.mo21181O()) {
            return;
        }
        String str2 = "ENG:" + str;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("showJniToast", " showJniToast toast: ".concat(str2));
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new C7434a("ShowJniToast-".concat(VDeviceAPI.class.getSimpleName()), null, str2), new C7420e(99, 0));
    }

    public static String subtract(String str, String str2) {
        return new BigInteger(str).subtract(new BigInteger(str2)).toString();
    }

    public static boolean unsetNetworkChangedCallback() {
        return false;
    }
}

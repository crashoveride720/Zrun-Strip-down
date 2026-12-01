package com.baidu.navisdk.util.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.android.common.util.CommonParam;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.jieli.component.audio.AudioConfig;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.e0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7261e0 {

    /* JADX INFO: renamed from: a */
    public static String f34691a;

    /* JADX INFO: renamed from: b */
    public static String f34692b;

    /* JADX INFO: renamed from: c */
    public static String f34693c;

    /* JADX INFO: renamed from: d */
    private static String f34694d;

    /* JADX INFO: renamed from: e */
    private static byte[] f34695e;

    /* JADX INFO: renamed from: f */
    public static int f34696f;

    /* JADX INFO: renamed from: g */
    public static String f34697g;

    /* JADX INFO: renamed from: h */
    public static int f34698h;

    /* JADX INFO: renamed from: i */
    private static String f34699i;

    /* JADX INFO: renamed from: j */
    static String f34700j;

    /* JADX INFO: renamed from: k */
    static String f34701k;

    /* JADX INFO: renamed from: l */
    private static long f34702l;

    static {
        System.getProperty("file.separator");
        f34698h = 0;
        f34699i = "0";
        f34702l = 0L;
    }

    /* JADX INFO: renamed from: a */
    private static void m38043a(Context context, String str, AssetManager assetManager) {
        try {
            File file = new File(str + "/channel");
            InputStream inputStreamOpen = assetManager.open("channel");
            long jAvailable = (long) inputStreamOpen.available();
            if (file.exists() && jAvailable == file.length() && file.lastModified() > m38040a()) {
                inputStreamOpen.close();
                f34697g = C7269i0.m38129a(context).m38134a("SysOSAPI.channel", f34697g);
                return;
            }
            byte[] bArr = new byte[(int) jAvailable];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            f34697g = new String(bArr).trim();
            C7269i0.m38129a(context).m38143b("SysOSAPI.channel", f34697g);
            byte[] bytes = f34697g.getBytes(StandardCharsets.UTF_8);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static long m38048b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    private static long m38050c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m38052d() {
        String str = f34697g;
        return (str == null || str.length() <= 0) ? "baidu" : f34697g;
    }

    /* JADX INFO: renamed from: e */
    private static void m38055e(Context context) {
        try {
            File file = new File(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).sourceDir);
            boolean zExists = file.exists();
            LogUtil.m37974e("PackageUtil", "initApkUpdateTime: apkFileExists " + zExists);
            f34702l = zExists ? file.lastModified() : System.currentTimeMillis();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m38057f(Context context) {
        AudioManager audioManager;
        int mode;
        if (context == null || (audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO)) == null) {
            return false;
        }
        try {
            mode = audioManager.getMode();
        } catch (Throwable th2) {
            if (EnumC7268i.TTS.m38120d()) {
                EnumC7268i.TTS.m38122e("PackageUtil", "isCalling --> t = " + th2);
            }
            mode = -2;
        }
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("PackageUtil", "isCalling --> mode = " + mode);
        }
        return (mode == -2 || mode == -1 || mode == 0 || mode == 3) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m38059g(Context context) {
        return m38048b(context) == m38050c(context);
    }

    /* JADX INFO: renamed from: h */
    private static void m38060h(Context context) {
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open("build");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            f34699i = new String(bArr).trim();
            inputStreamOpen.close();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m38063i(Context context) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("build");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            f34699i = new String(bArr).trim();
            inputStreamOpen.close();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m38064j() {
        return f34696f;
    }

    /* JADX INFO: renamed from: k */
    public static String m38065k() {
        return f34693c;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m38066l() {
        return Build.MANUFACTURER.equals("smartisan");
    }

    /* JADX INFO: renamed from: d */
    private static void m38053d(Context context) {
        try {
            Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m38058g() {
        return f34694d;
    }

    /* JADX INFO: renamed from: b */
    public static String m38049b() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: c */
    public static String m38051c() {
        return f34699i;
    }

    /* JADX INFO: renamed from: i */
    public static int m38062i() {
        return f34698h;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m38061h() {
        return f34695e;
    }

    /* JADX INFO: renamed from: e */
    public static String m38054e() {
        String str = f34701k;
        return (str == null || str.length() <= 0) ? "00000000000000000000000000000000|000000000000000" : f34701k;
    }

    /* JADX INFO: renamed from: f */
    public static String m38056f() {
        return f34700j;
    }

    /* JADX INFO: renamed from: a */
    private static void m38046a(Context context, boolean z10, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            String packageName = context.getPackageName();
            f34694d = packageName;
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            if (z10) {
                f34693c = packageInfo.versionName;
            } else {
                f34693c = str;
            }
            f34696f = packageInfo.versionCode;
            f34695e = context.getPackageManager().getPackageInfo(f34694d, 64).signatures[0].toByteArray();
        } catch (Exception unused) {
            f34693c = "1.0.0";
            f34696f = 1;
        }
        try {
            f34698h = Integer.parseInt(Build.VERSION.SDK);
        } catch (Exception unused2) {
        }
        f34691a = Build.MODEL;
        f34692b = AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK;
    }

    /* JADX INFO: renamed from: a */
    private static void m38045a(Context context, boolean z10) {
        f34700j = m38041a(context);
        String str = f34701k;
        if (str == null || TextUtils.isEmpty(str)) {
            if (z10) {
                try {
                    int i10 = CommonParam.f13676a;
                    f34701k = (String) CommonParam.class.getMethod("getCUID", Context.class).invoke(CommonParam.class, context);
                    return;
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            try {
                f34701k = LBSAuthManager.getInstance(context).getCUID();
            } catch (Throwable th2) {
                if (LogUtil.LOGGABLE) {
                    th2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38047a(String str) {
        f34701k = str;
    }

    /* JADX INFO: renamed from: a */
    private static String m38041a(Context context) {
        Exception e10;
        String str = null;
        if (context != null) {
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("imei.dat");
                byte[] bArr = new byte[fileInputStreamOpenFileInput.available()];
                fileInputStreamOpenFileInput.read(bArr);
                fileInputStreamOpenFileInput.close();
                String str2 = new String(bArr, StandardCharsets.UTF_8);
                try {
                    return str2.substring(str2.indexOf(124) + 1);
                } catch (Exception e11) {
                    e10 = e11;
                    str = str2;
                    LogUtil.m37974e("", e10.toString());
                    return str;
                }
            } catch (Exception e12) {
                e10 = e12;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m38044a(Context context, String str, boolean z10, String str2) {
        m38046a(context, z10, str2);
        m38053d(context);
        m38045a(context, z10);
        m38055e(context);
        m38043a(context, str, context.getAssets());
        m38060h(context);
    }

    /* JADX INFO: renamed from: a */
    public static long m38040a() {
        return f34702l;
    }

    /* JADX INFO: renamed from: a */
    public static String m38042a(Context context, String str) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(str, 0).versionCode);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}

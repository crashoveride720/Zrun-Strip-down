package com.umeng.crash;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.system.Os;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11869f;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.umeng.crash.m */
/* JADX INFO: loaded from: classes5.dex */
final class C12014m {

    /* JADX INFO: renamed from: a */
    private static final String[] f68629a = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    /* JADX INFO: renamed from: a */
    public static String m65987a(String str, long j10, String str2) {
        C12004c c12004cM65944a = C12004c.m65944a();
        C12006e c12006eM65948a = C12006e.m65948a();
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        StringBuilder sb2 = new StringBuilder("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
        sb2.append(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), simpleDateFormat.format(Long.valueOf(j10))));
        sb2.append(String.format(locale, "Cpu Information: 'abi: %s/%s'\n", TextUtils.join(SystemInfoUtil.COMMA, Build.SUPPORTED_ABIS), m66011p()));
        sb2.append(String.format(locale, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", m66010o(), Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)));
        sb2.append(String.format(locale, "Build fingerprint: '%s'\n", Build.FINGERPRINT));
        sb2.append(String.format(locale, "Runtime Information: 'start: %s/maxheap: %d/primaryabi: %s/ground: %s'\n", simpleDateFormat.format(Long.valueOf(c12004cM65944a.f68585k)), Long.valueOf(Runtime.getRuntime().maxMemory()), c12004cM65944a.f68583i, c12006eM65948a.f68598a ? "fg" : "bg"));
        sb2.append(String.format(locale, "Application Information: 'version: %s/versioncode: %s'\n", c12004cM65944a.f68581g, c12004cM65944a.f68582h));
        sb2.append(String.format(locale, "CrashSDK Information: 'version: %s'\n", "1.0.0"));
        sb2.append(String.format(locale, "Report Name: %s\n", str2));
        sb2.append(String.format(locale, "UUID: %s\n", m66012q()));
        sb2.append(String.format(locale, "Log Type: %s\n", str));
        if ("anr".equals(str) || "jni".equals(str)) {
            sb2.append(String.format(locale, "Build time: %s\n", Long.valueOf(Build.TIME)));
            sb2.append(String.format(locale, "Build version incremental: %s\n", Build.VERSION.INCREMENTAL));
        }
        sb2.append(String.format(locale, "Activity: %s\n", TextUtils.isEmpty(c12006eM65948a.f68599b) ? "null" : c12006eM65948a.f68599b));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m65993b(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!TextUtils.equals(str, key.getName()) && value != null && value.length != 0) {
                sb2.append("--- --- --- ---\ntid: ");
                sb2.append(key.getId());
                sb2.append(", name: ");
                sb2.append(key.getName());
                sb2.append("\njava stacktrace:\n");
                for (StackTraceElement stackTraceElement : value) {
                    sb2.append("\tat ");
                    sb2.append(stackTraceElement.toString());
                    sb2.append("\n");
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    private static String m65996c(String str) {
        try {
            StatFs statFs = new StatFs(str);
            long blockSizeLong = statFs.getBlockSizeLong();
            return "disk info:\n" + str + ":\n  total:      " + ((statFs.getBlockCountLong() * blockSizeLong) / 1024) + " kB\n  available:  " + ((statFs.getAvailableBlocksLong() * blockSizeLong) / 1024) + " kB\n  free:       " + ((statFs.getFreeBlocksLong() * blockSizeLong) / 1024) + " kB\n  block size: " + blockSizeLong + " B\n";
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Utils", "getDiskInfoImpl", th2);
            return "\n";
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m65998d() {
        return "1".equals(m65988a("debug.umeng.apm", "0"));
    }

    /* JADX INFO: renamed from: e */
    public static String m65999e() {
        try {
            StringBuilder sb2 = new StringBuilder("memory info:\nJavaMax:    ");
            sb2.append(Runtime.getRuntime().maxMemory() / 1024);
            sb2.append(" kB\nJavaTotal:  ");
            sb2.append(Runtime.getRuntime().totalMemory() / 1024);
            sb2.append(" kB\nJavaFree:   ");
            sb2.append(Runtime.getRuntime().freeMemory() / 1024);
            sb2.append(" kB\nNativeHeap: ");
            sb2.append(Debug.getNativeHeapSize() / 1024);
            sb2.append(" kB\nNativeAllocated: ");
            sb2.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb2.append(" kB\nNativeFree: ");
            sb2.append(Debug.getNativeHeapFreeSize() / 1024);
            sb2.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb2.append("availMem:   ");
                    sb2.append(memoryInfo.availMem / 1024);
                    sb2.append(" kB\n");
                    sb2.append("threshold:  ");
                    sb2.append(memoryInfo.threshold / 1024);
                    sb2.append(" kB\n");
                    sb2.append("lowMemory:  ");
                    sb2.append(memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            sb2.append("\n");
            return sb2.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m66001f() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder("meminfo:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 1024);
            int i10 = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i10++;
                } catch (Throwable unused) {
                }
            } while (i10 < 500);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        C12012k.m65968a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static String m66002g() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder("limits:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/limits", Integer.valueOf(Process.myPid()))), 1024);
            int i10 = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i10++;
                } catch (Throwable unused) {
                }
            } while (i10 < 100);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        C12012k.m65968a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m66003h() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder("status:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()))), 1024);
            int i10 = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i10++;
                } catch (Throwable unused) {
                }
            } while (i10 < 200);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        C12012k.m65968a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static String m66004i() {
        StringBuilder sb2 = new StringBuilder("um_app_key: ");
        Map<String, String> mapM65946b = C12004c.m65944a().m65946b();
        String strRemove = mapM65946b.remove(UMCrash.KEY_HEADER_APPKEY);
        if (TextUtils.isEmpty(strRemove)) {
            strRemove = UMUtils.getAppkey(UMGlobalContext.getAppContext());
        }
        sb2.append(strRemove);
        sb2.append("\n");
        for (Map.Entry<String, String> entry : mapM65946b.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                sb2.append(key);
                sb2.append(": ");
                sb2.append(value);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m66005j() {
        int i10;
        try {
            Intent intentRegisterReceiver = UMGlobalContext.getAppContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "null\n";
            }
            int intExtra = intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", -1);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", -1);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", -1);
            int i11 = 0;
            if (intExtra4 == 1) {
                i10 = -1;
            } else if (intExtra4 == 2) {
                i10 = 1;
            } else {
                i10 = intExtra4 == 5 ? 2 : 0;
            }
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", -1);
            if (intExtra5 == 1) {
                i11 = 1;
            } else if (intExtra5 == 2) {
                i11 = 2;
            }
            return "battery info:\nlevel: " + intExtra + "\nscale: " + intentRegisterReceiver.getIntExtra("scale", -1) + "\nhealth: " + intentRegisterReceiver.getIntExtra("health", -1) + "\npluged: " + i11 + "\nstatus: " + i10 + "\nvoltage: " + intExtra2 + "\ntemperature: " + intExtra3 + "\ntechnology: " + intentRegisterReceiver.getStringExtra("technology") + "\n";
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Utils", "getBatteryInfo", th2);
            return "null\n";
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m66006k() {
        try {
            return m65996c(UMGlobalContext.getAppContext().getFilesDir().getParent());
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Utils", "getDiskInfo", th2);
            return "\n";
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m66007l() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return mainLooper.getThread().getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static String m66008m() {
        return String.format(Locale.US, "device status:\nhas root: %s\nbuild tags: %s\n", Boolean.valueOf(m66009n()), Build.TAGS);
    }

    /* JADX INFO: renamed from: n */
    private static boolean m66009n() {
        try {
            for (String str : f68629a) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    private static String m66010o() {
        String strM65988a;
        if (TextUtils.isEmpty(m65988a("ro.miui.ui.version.name", ""))) {
            strM65988a = null;
        } else {
            try {
                strM65988a = m65988a("ro.product.marketname", "");
                try {
                    if (TextUtils.isEmpty(strM65988a)) {
                        strM65988a = m65988a("ro.product.model", "");
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                strM65988a = "";
            }
        }
        if (TextUtils.isEmpty(strM65988a)) {
            strM65988a = Build.MODEL;
        }
        return strM65988a == null ? "" : strM65988a;
    }

    /* JADX INFO: renamed from: p */
    private static String m66011p() {
        String str;
        String str2;
        BufferedReader bufferedReader = null;
        String str3 = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/cpuinfo"), 512);
            int i10 = 0;
            str2 = null;
            do {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    String strTrim = line.substring(line.indexOf(SystemInfoUtil.COLON) + 1).trim();
                    if (line.startsWith("Hardware")) {
                        i10++;
                        str3 = strTrim;
                    } else if (line.startsWith("Processor")) {
                        i10++;
                        str2 = strTrim;
                    }
                } catch (Throwable unused) {
                    str = str3;
                    bufferedReader = bufferedReader2;
                    C12012k.m65968a(bufferedReader);
                    str3 = str;
                }
            } while (i10 < 2);
            C12012k.m65968a(bufferedReader2);
        } catch (Throwable unused2) {
            str = null;
            str2 = null;
        }
        if (TextUtils.isEmpty(str3)) {
            try {
                str3 = Build.HARDWARE;
            } catch (Throwable unused3) {
            }
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "-";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "-";
        }
        return "processor: " + str2 + "/hardware: " + str3;
    }

    /* JADX INFO: renamed from: q */
    private static String m66012q() {
        FileInputStream fileInputStream;
        String str;
        String str2 = null;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(UMGlobalContext.getAppContext().getFilesDir().getParent(), "crashsdk/tags");
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "unique");
            if (file2.exists()) {
                try {
                    fileInputStream = new FileInputStream(file2);
                    try {
                        byte[] bArr = new byte[48];
                        int i10 = fileInputStream.read(bArr);
                        if (i10 <= 0) {
                            C12012k.m65968a(fileInputStream);
                            return null;
                        }
                        str = new String(bArr, 0, i10);
                        try {
                            C12012k.m65968a(fileInputStream);
                        } catch (Throwable unused) {
                            str2 = str;
                            return str2;
                        }
                    } catch (Throwable unused2) {
                        C12012k.m65968a(fileInputStream);
                        str = null;
                    }
                } catch (Throwable unused3) {
                    fileInputStream = null;
                }
            } else {
                str = null;
            }
            if (str != null) {
                str = str.length() != 36 ? null : str.replaceAll("[^0-9a-zA-Z-]", "-");
            }
            if (str != null && !str.trim().isEmpty()) {
                return str;
            }
            String string = UUID.randomUUID().toString();
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream2.write(string.getBytes());
                    fileOutputStream2.flush();
                    C12012k.m65968a((Closeable) fileOutputStream2);
                    return string;
                } catch (Throwable unused4) {
                    fileOutputStream = fileOutputStream2;
                    C12012k.m65968a((Closeable) fileOutputStream);
                    return string;
                }
            } catch (Throwable unused5) {
            }
        } catch (Throwable unused6) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m65997d(Context context) {
        return DeviceConfig.getAppVersionName(context);
    }

    /* JADX INFO: renamed from: c */
    public static String m65994c() throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("logcat:\n");
        C12004c c12004cM65944a = C12004c.m65944a();
        int i10 = c12004cM65944a.f68586l;
        if (i10 > 0) {
            m65990a(iMyPid, sb2, "main", i10, 'D');
        }
        int i11 = c12004cM65944a.f68587m;
        if (i11 > 0) {
            m65990a(iMyPid, sb2, BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM, i11, 'W');
        }
        int i12 = c12004cM65944a.f68588n;
        if (i12 > 0) {
            m65990a(iMyPid, sb2, C11869f.f67438ax, i12, 'I');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m65995c(Context context) {
        return UMUtils.getAppkey(context);
    }

    /* JADX INFO: renamed from: b */
    public static String m65991b() {
        String canonicalPath;
        StringBuilder sb2 = new StringBuilder();
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new FilenameFilter() { // from class: com.umeng.crash.m.1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return TextUtils.isDigitsOnly(str);
                }
            });
            if (fileArrListFiles != null) {
                sb2.append("opened file count: ");
                sb2.append(fileArrListFiles.length);
                sb2.append(", write limit: 0\n");
                sb2.append("opened files:\n");
                for (File file : fileArrListFiles) {
                    try {
                        canonicalPath = Os.readlink(file.getAbsolutePath());
                    } catch (Throwable unused) {
                        canonicalPath = null;
                    }
                    try {
                        if (TextUtils.isEmpty(canonicalPath)) {
                            canonicalPath = file.getCanonicalPath();
                        }
                    } catch (Exception unused2) {
                    }
                    sb2.append(file.getName());
                    sb2.append(" -> ");
                    sb2.append(TextUtils.isEmpty(canonicalPath) ? "" : canonicalPath.trim());
                    sb2.append('\n');
                }
            }
        } catch (Throwable unused3) {
        }
        sb2.append('\n');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m65992b(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj instanceof String) {
                return (String) obj;
            }
            return "";
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Utils", "get primary cpu abi failed", th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m66000e(Context context) {
        return DeviceConfig.getAppVersionCode(context);
    }

    /* JADX INFO: renamed from: a */
    public static ActivityManager.ProcessErrorStateInfo m65984a() {
        ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        for (int i10 = 0; i10 < 50; i10++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                if (i10 % 2 == 0) {
                    UCrash.m65937a().mo65951a("UCrash.Utils", "state not null. times:" + (i10 / 2));
                }
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        UCrash.m65937a().mo65953b("UCrash.Utils", "anr info.pid:" + processErrorStateInfo.pid + ", info.condition:" + processErrorStateInfo.condition);
                        return processErrorStateInfo;
                    }
                }
            } else if (i10 % 2 == 0) {
                UCrash.m65937a().mo65951a("UCrash.Utils", "state empty. total:25, times:" + (i10 / 2));
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m65985a(Context context) {
        return UMFrUtils.getCurrentProcessName(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: a */
    private static void m65990a(int i10, StringBuilder sb2, String str, int i11, char c10) throws Throwable {
        Throwable th2;
        BufferedReader bufferedReader;
        Exception e10;
        String string = Integer.toString(i10);
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        arrayList.add(Integer.toString(i11));
        arrayList.add("--pid");
        arrayList.add(string);
        arrayList.add("*:".concat(String.valueOf(c10)));
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb2.append(line);
                            sb2.append("\n");
                        } else {
                            C12012k.m65968a(bufferedReader);
                            return;
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        UCrash.m65937a().mo65952a("UCrash.Utils", "get logcat failed", e10);
                        C12012k.m65968a(bufferedReader);
                        return;
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                C12012k.m65968a((Closeable) i11);
                throw th2;
            }
        } catch (Exception e12) {
            bufferedReader = null;
            e10 = e12;
        } catch (Throwable th4) {
            i11 = 0;
            th2 = th4;
            C12012k.m65968a((Closeable) i11);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m65988a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65989a(boolean z10) {
        return String.format(Locale.US, "recent status:\nlast version: '%s'\ndumping all threads: %s\n", C12004c.m65944a().f68578d, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: a */
    public static String m65986a(String str) {
        StringBuilder sb2 = new StringBuilder("java stacktrace:\n");
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            if (TextUtils.equals(str, entry.getKey().getName())) {
                StackTraceElement[] value = entry.getValue();
                for (StackTraceElement stackTraceElement : value) {
                    sb2.append("\tat ");
                    sb2.append(stackTraceElement.toString());
                    sb2.append("\n");
                }
                break;
            }
        }
        return sb2.toString();
    }
}

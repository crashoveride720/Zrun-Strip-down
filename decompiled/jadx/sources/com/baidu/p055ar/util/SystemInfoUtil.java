package com.baidu.p055ar.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.baidu.p055ar.C3264kf;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;
import org.bouncycastle.util.p541io.pem.PemReader;

/* JADX INFO: loaded from: classes.dex */
public class SystemInfoUtil {
    public static final String COLON = ":";
    public static final String COMMA = ",";

    /* JADX INFO: renamed from: Dc */
    private static StringBuilder f16164Dc = null;

    /* JADX INFO: renamed from: Dd */
    private static StringBuilder f16165Dd = null;
    public static final String LINE_END = "\r\n";

    /* JADX INFO: renamed from: NA */
    public static final String f16166NA = "N/A";
    public static StringBuilder sValueBuilder;

    /* JADX INFO: renamed from: com.baidu.ar.util.SystemInfoUtil$a */
    public class C3490a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    public static boolean checkFlashFeature(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public static List<String> getAllInfos(Context context, GL10 gl10) {
        f16164Dc = new StringBuilder();
        f16165Dd = new StringBuilder();
        sValueBuilder = new StringBuilder();
        long[] romMemroy = getRomMemroy();
        long sDCardTotalSize = getSDCardTotalSize();
        long sDAvailableSizeByM = getSDAvailableSizeByM();
        f16164Dc.append("基本信息：\n");
        getBaseInfo(context);
        f16164Dc.append("\n存储：\n");
        getLogStr("可用/内存大小", getAvailMemory(context) + WatchConstant.FAT_FS_ROOT + getRamMemory(context) + "MB");
        getLogStr("可用/ROM存储", romMemroy[1] + WatchConstant.FAT_FS_ROOT + romMemroy[0] + "MB");
        getLogStr("可用/SDCard存储", sDAvailableSizeByM + WatchConstant.FAT_FS_ROOT + sDCardTotalSize + "MB");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) (Runtime.getRuntime().maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
        sb2.append("MB");
        getLogStr("Heap Size", sb2.toString());
        f16164Dc.append("\nCPU信息：\n");
        getLogStr("CPU名称", getCpuName());
        getLogStr("核心数", String.valueOf(getNumCores()));
        getLogStr("最低频率", getMinCpuFreq() + "MHz");
        getLogStr("最高频率", getMaxCpuFreq() + "MHz");
        getLogStr("当前频率", getCurCpuFreq() + "MHz");
        f16164Dc.append("\nGPU信息：\n");
        getGPUInfo(gl10);
        ArrayList arrayList = new ArrayList();
        arrayList.add(f16164Dc.toString());
        arrayList.add(f16165Dd.toString());
        arrayList.add(sValueBuilder.toString());
        return arrayList;
    }

    public static String getAppName(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static long getAvailMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    public static void getBaseInfo(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f10 = context.getResources().getDisplayMetrics().densityDpi;
        getLogStr("手机厂商", Build.BRAND);
        getLogStr("手机型号", Build.MODEL);
        getLogStr("SDK版本", Build.VERSION.SDK);
        getLogStr("系统版本", Build.VERSION.RELEASE);
        getLogStr("屏幕分辨率", displayMetrics.widthPixels + "*" + displayMetrics.heightPixels);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f10);
        sb2.append("dpi");
        getLogStr("屏幕密度", sb2.toString());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005f: MOVE (r6 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:41:0x005f */
    public static String getCpuName() throws Throwable {
        Throwable th2;
        InputStreamReader inputStreamReader;
        Exception e10;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream("/proc/cpuinfo"), StandardCharsets.UTF_8);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String str = bufferedReader.readLine().split(":\\s+", 2)[1];
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        try {
                            inputStreamReader.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                        return str;
                    } catch (Exception e13) {
                        e10 = e13;
                        e10.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Exception e16) {
                    e10 = e16;
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    if (inputStreamReader == null) {
                        throw th2;
                    }
                    try {
                        inputStreamReader.close();
                        throw th2;
                    } catch (IOException e18) {
                        e18.printStackTrace();
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                bufferedReader3 = bufferedReader2;
            }
        } catch (Exception e19) {
            e10 = e19;
            inputStreamReader = null;
            bufferedReader = null;
        } catch (Throwable th5) {
            th2 = th5;
            inputStreamReader = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[SYNTHETIC] */
    public static String getCurCpuFreq() throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Exception e10;
        String strValueOf = f16166NA;
        BufferedReader bufferedReader2 = null;
        try {
            inputStreamReader = new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"), StandardCharsets.UTF_8);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    try {
                        strValueOf = String.valueOf(Integer.parseInt(bufferedReader.readLine().trim().trim()) / 1000);
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        e10.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (inputStreamReader != null) {
                        }
                        return strValueOf;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (inputStreamReader != null) {
                        throw th;
                    }
                    try {
                        inputStreamReader.close();
                        throw th;
                    } catch (IOException e15) {
                        e15.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e16) {
                bufferedReader = null;
                e10 = e16;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                if (inputStreamReader != null) {
                    throw th;
                }
                inputStreamReader.close();
                throw th;
            }
        } catch (Exception e17) {
            bufferedReader = null;
            e10 = e17;
            inputStreamReader = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
        try {
            inputStreamReader.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
        return strValueOf;
    }

    public static void getGPUInfo(GL10 gl10) {
        getLogStr("GL_VENDOR", gl10.glGetString(7936));
        getLogStr("GL_RENDERER", gl10.glGetString(7937));
        getLogStr("GL_VERSION", gl10.glGetString(7938));
    }

    public static void getLogStr(String str, String str2) {
        if (!TextUtils.isEmpty(f16165Dd.toString())) {
            f16165Dd.append(COMMA);
        }
        f16165Dd.append(TextUtils.isEmpty(str) ? f16166NA : str);
        if (!TextUtils.isEmpty(sValueBuilder.toString())) {
            sValueBuilder.append(COMMA);
        }
        sValueBuilder.append(TextUtils.isEmpty(str2) ? f16166NA : str2);
        StringBuilder sb2 = f16164Dc;
        if (TextUtils.isEmpty(str)) {
            str = f16166NA;
        }
        sb2.append(str);
        sb2.append(": ");
        if (TextUtils.isEmpty(str2)) {
            str2 = f16166NA;
        }
        sb2.append(str2);
        sb2.append("\n");
    }

    public static String getMaxCpuFreq() {
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            while (inputStream.read(bArr) != -1) {
                sb3.append(new String(bArr, StandardCharsets.UTF_8));
            }
            inputStream.close();
            sb2 = new StringBuilder(String.valueOf(Integer.parseInt(sb3.toString().trim()) / 1000));
        } catch (Exception e10) {
            e10.printStackTrace();
            sb2 = new StringBuilder(f16166NA);
        }
        return sb2.toString();
    }

    public static String getMinCpuFreq() {
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            while (inputStream.read(bArr) != -1) {
                sb3.append(new String(bArr, StandardCharsets.UTF_8));
            }
            inputStream.close();
            sb2 = new StringBuilder(Integer.parseInt(sb3.toString().trim()) / 1000);
        } catch (Exception unused) {
            sb2 = new StringBuilder(f16166NA);
        }
        return sb2.toString().trim();
    }

    public static int getNumCores() {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new C3490a());
            C3264kf.m14461cj("CPU Count: " + fileArrListFiles.length);
            return fileArrListFiles.length;
        } catch (Exception e10) {
            C3264kf.m14461cj("CPU Count: Failed.");
            e10.printStackTrace();
            return 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long getRamMemory(Context context) throws Throwable {
        InputStreamReader inputStreamReader;
        Exception e10;
        BufferedReader bufferedReader;
        long j10;
        PemReader pemReader = 0;
        pemReader = 0;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream("/proc/meminfo"), StandardCharsets.UTF_8);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                    try {
                        String line = bufferedReader.readLine();
                        String[] strArrSplit = line.split("\\s+");
                        for (String str : strArrSplit) {
                            C3264kf.m14462ck(line + ", " + str + "\t");
                        }
                        j10 = Integer.parseInt(strArrSplit[1]);
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        e10.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        j10 = 0;
                        if (inputStreamReader != null) {
                        }
                        return j10 / 1024;
                    }
                } catch (Exception e14) {
                    e10 = e14;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (pemReader != 0) {
                        try {
                            pemReader.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    if (inputStreamReader == null) {
                        throw th;
                    }
                    try {
                        inputStreamReader.close();
                        throw th;
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                pemReader = "/proc/meminfo";
                th = th3;
            }
        } catch (Exception e17) {
            inputStreamReader = null;
            e10 = e17;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
        try {
            inputStreamReader.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
        return j10 / 1024;
    }

    public static long[] getRomMemroy() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        return new long[]{(((long) statFs.getBlockCount()) * blockSize) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, (blockSize * ((long) statFs.getAvailableBlocks())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED};
    }

    public static long getSDAvailableSizeByM() {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return (((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    public static long getSDCardTotalSize() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return (((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return 0L;
        }
    }

    public static boolean isHasGyroscope(Context context) {
        return ((SensorManager) context.getSystemService(C11807bt.f67045ac)).getDefaultSensor(4) != null;
    }

    public static boolean isNexus6P() {
        String str = Build.MODEL;
        return "Nexus 6P".equals(str) || "AOSP on angler".equals(str);
    }

    public static boolean isScreenOrientationLandscape(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }
}

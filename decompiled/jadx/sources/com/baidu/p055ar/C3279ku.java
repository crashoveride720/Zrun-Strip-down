package com.baidu.p055ar;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.ar.ku */
/* JADX INFO: loaded from: classes.dex */
public class C3279ku {

    /* JADX INFO: renamed from: Dw */
    public static String f15575Dw = "";
    public static String name = "";
    public static String value = "";

    /* JADX INFO: renamed from: com.baidu.ar.ku$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    public static long getAvailMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0046: MOVE (r6 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:23:0x0046 */
    public static String getCpuName() throws Throwable {
        Throwable th2;
        InputStreamReader inputStreamReader;
        Exception e10;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream("/proc/cpuinfo"), Charset.forName(DataUtil.UTF8));
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                        }
                        String str = strArrSplit[1];
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            e11.printStackTrace(System.out);
                        }
                        try {
                            inputStreamReader.close();
                        } catch (IOException e12) {
                            e12.printStackTrace(System.out);
                        }
                        return str;
                    } catch (Exception e13) {
                        e10 = e13;
                        e10.printStackTrace(System.out);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace(System.out);
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e15) {
                                e15.printStackTrace(System.out);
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
                            e17.printStackTrace(System.out);
                        }
                    }
                    if (inputStreamReader == null) {
                        throw th2;
                    }
                    try {
                        inputStreamReader.close();
                        throw th2;
                    } catch (IOException e18) {
                        e18.printStackTrace(System.out);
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

    /* JADX WARN: Code duplicated, block: B:54:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    public static String getCurCpuFreq() throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        String strValueOf = SystemInfoUtil.f16166NA;
        BufferedReader bufferedReader = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"), Charset.forName(DataUtil.UTF8));
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    try {
                        strValueOf = String.valueOf(Integer.parseInt(bufferedReader2.readLine().trim().trim()) / 1000);
                        try {
                            bufferedReader2.close();
                        } catch (IOException e10) {
                            e10.printStackTrace(System.out);
                        }
                        inputStreamReader.close();
                    } catch (Exception e11) {
                        e = e11;
                        bufferedReader = bufferedReader2;
                        inputStreamReader2 = inputStreamReader;
                        try {
                            e.printStackTrace(System.out);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace(System.out);
                                }
                            }
                            if (inputStreamReader2 != null) {
                                inputStreamReader2.close();
                            }
                            return strValueOf;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStreamReader = inputStreamReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace(System.out);
                                }
                            }
                            if (inputStreamReader != null) {
                                throw th;
                            }
                            try {
                                inputStreamReader.close();
                                throw th;
                            } catch (IOException e14) {
                                e14.printStackTrace(System.out);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            throw th;
                        }
                        inputStreamReader.close();
                        throw th;
                    }
                } catch (Exception e15) {
                    inputStreamReader2 = inputStreamReader;
                    e = e15;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (IOException e16) {
                e16.printStackTrace(System.out);
            }
        } catch (Exception e17) {
            e = e17;
            inputStreamReader2 = null;
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
        }
        return strValueOf;
    }

    public static String getMaxCpuFreq() {
        String strValueOf;
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            String str = "";
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr, DataUtil.UTF8);
            }
            inputStream.close();
            strValueOf = String.valueOf(Integer.parseInt(str.trim()) / 1000);
        } catch (Exception e10) {
            e10.printStackTrace(System.out);
            strValueOf = SystemInfoUtil.f16166NA;
        }
        return String.valueOf(strValueOf);
    }

    public static String getMinCpuFreq() {
        String strValueOf;
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            String str = "";
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr, DataUtil.UTF8);
            }
            inputStream.close();
            strValueOf = String.valueOf(Integer.parseInt(str.trim()) / 1000);
        } catch (Exception unused) {
            strValueOf = SystemInfoUtil.f16166NA;
        }
        return strValueOf.trim();
    }

    public static int getNumCores() {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new a());
            Log.d("bdar", "CPU Count: " + fileArrListFiles.length);
            return fileArrListFiles.length;
        } catch (Exception e10) {
            Log.d("bdar", "CPU Count: Failed.");
            e10.printStackTrace(System.out);
            return 1;
        }
    }

    public static long getRamMemory(Context context) throws Throwable {
        InputStreamReader inputStreamReader;
        long j10;
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(new FileInputStream("/proc/meminfo"), Charset.forName(DataUtil.UTF8));
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader, 8192);
                    try {
                        String line = bufferedReader2.readLine();
                        String[] strArrSplit = line.split("\\s+");
                        for (String str : strArrSplit) {
                            Log.i("bdar:", line + ", " + str + "\t");
                        }
                        j10 = Integer.parseInt(strArrSplit[1]);
                        try {
                            bufferedReader2.close();
                        } catch (IOException e10) {
                            e10.printStackTrace(System.out);
                        }
                    } catch (Exception e11) {
                        bufferedReader = bufferedReader2;
                        e = e11;
                        e.printStackTrace(System.out);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace(System.out);
                            }
                        }
                        j10 = 0;
                        if (inputStreamReader != null) {
                        }
                        return j10 / 1024;
                    } catch (Throwable th2) {
                        bufferedReader = bufferedReader2;
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace(System.out);
                            }
                        }
                        if (inputStreamReader == null) {
                            throw th;
                        }
                        try {
                            inputStreamReader.close();
                            throw th;
                        } catch (IOException e14) {
                            e14.printStackTrace(System.out);
                            throw th;
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e16) {
            e = e16;
            inputStreamReader = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
        try {
            inputStreamReader.close();
        } catch (IOException e17) {
            e17.printStackTrace(System.out);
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
            e10.printStackTrace(System.out);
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
            th2.printStackTrace(System.out);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: hj */
    public static boolean m14532hj() {
        return true;
    }

    /* JADX INFO: renamed from: hk */
    public static boolean m14533hk() {
        return "Nexus 5X".equals(Build.MODEL);
    }

    public static boolean isHasGyroscope(Context context) {
        return ((SensorManager) context.getSystemService(C11807bt.f67045ac)).getDefaultSensor(4) != null;
    }

    public static boolean isNexus6P() {
        String str = Build.MODEL;
        return "Nexus 6P".equals(str) || "AOSP on angler".equals(str);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m14534x(Context context) {
        String str = Build.MODEL;
        return "RLIAN00".equalsIgnoreCase(str) || "RLIN29".equalsIgnoreCase(str) || "TAH-AN00".equalsIgnoreCase(str) || "TAHN29".equalsIgnoreCase(str) || "TAH-AN00m".equalsIgnoreCase(str) || "RLI-N29".equalsIgnoreCase(str) || "TAH-N29".equalsIgnoreCase(str) || "RHA-AN00m".equalsIgnoreCase(str);
    }
}

package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7747h {

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.h$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m41435a() throws Throwable {
        Throwable th2;
        FileReader fileReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            fileReader = new FileReader("/proc/cpuinfo");
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
                    for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    }
                    String str = strArrSplit[1];
                    try {
                        bufferedReader.close();
                    } catch (IOException unused) {
                    }
                    try {
                        fileReader.close();
                    } catch (IOException unused2) {
                    }
                    return str;
                } catch (Exception unused3) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException unused5) {
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused6) {
                        }
                    }
                    if (fileReader == null) {
                        throw th2;
                    }
                    try {
                        fileReader.close();
                        throw th2;
                    } catch (IOException unused7) {
                        throw th2;
                    }
                }
            } catch (Exception unused8) {
                bufferedReader = null;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception unused9) {
            fileReader = null;
            bufferedReader = null;
        } catch (Throwable th5) {
            th2 = th5;
            fileReader = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m41436b(Context context) throws Throwable {
        FileReader fileReader;
        long j10;
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                try {
                    String line = bufferedReader2.readLine();
                    String[] strArrSplit = line.split("\\s+");
                    for (String str : strArrSplit) {
                        C7740a.m41416a(line + ", " + str + "\t");
                    }
                    j10 = Integer.parseInt(strArrSplit[1]);
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused) {
                    }
                } catch (Exception unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    j10 = 0;
                    if (fileReader != null) {
                    }
                    return j10 / 1024;
                } catch (Throwable th2) {
                    bufferedReader = bufferedReader2;
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (fileReader == null) {
                        throw th;
                    }
                    try {
                        fileReader.close();
                        throw th;
                    } catch (IOException unused5) {
                        throw th;
                    }
                }
            } catch (Exception unused6) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused7) {
            fileReader = null;
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
        }
        try {
            fileReader.close();
        } catch (IOException unused8) {
        }
        return j10 / 1024;
    }

    /* JADX INFO: renamed from: c */
    public static String m41438c() {
        String strValueOf;
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            String str = "";
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
            strValueOf = String.valueOf(Integer.parseInt(str.trim()) / 1000);
        } catch (Exception unused) {
            strValueOf = SystemInfoUtil.f16166NA;
        }
        return String.valueOf(strValueOf);
    }

    /* JADX INFO: renamed from: d */
    public static String m41439d() {
        String strValueOf;
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            String str = "";
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
            strValueOf = String.valueOf(Integer.parseInt(str.trim()) / 1000);
        } catch (Exception unused) {
            strValueOf = SystemInfoUtil.f16166NA;
        }
        return strValueOf.trim();
    }

    /* JADX INFO: renamed from: e */
    public static int m41440e() {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new a());
            C7740a.m41416a("CPU Count: " + fileArrListFiles.length);
            return fileArrListFiles.length;
        } catch (Exception unused) {
            C7740a.m41416a("CPU Count: Failed.");
            return 1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static long[] m41441f() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        return new long[]{(((long) statFs.getBlockCount()) * blockSize) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, (blockSize * ((long) statFs.getAvailableBlocks())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED};
    }

    /* JADX INFO: renamed from: g */
    public static long[] m41442g() {
        long[] jArr = new long[2];
        if ("mounted".equals(Environment.getExternalStorageState())) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            long blockCount = statFs.getBlockCount();
            long availableBlocks = statFs.getAvailableBlocks();
            jArr[0] = (blockCount * blockSize) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            jArr[1] = (blockSize * availableBlocks) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: a */
    public static long m41434a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* JADX INFO: renamed from: b */
    public static String m41437b() throws Throwable {
        FileReader fileReader;
        String strValueOf = SystemInfoUtil.f16166NA;
        BufferedReader bufferedReader = null;
        try {
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                    try {
                        strValueOf = String.valueOf(Integer.parseInt(bufferedReader2.readLine().trim().trim()) / 1000);
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused) {
                        }
                    } catch (Exception unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (fileReader != null) {
                        }
                        return strValueOf;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                                throw th;
                            } catch (IOException unused5) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused6) {
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception unused7) {
                fileReader = null;
            } catch (Throwable th4) {
                th = th4;
                fileReader = null;
            }
            fileReader.close();
        } catch (IOException unused8) {
        }
        return strValueOf;
    }
}

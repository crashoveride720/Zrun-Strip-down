package com.baidu.xclient.gdid.p237i;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.xclient.gdid.C8161d;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.p259uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.i.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8169a {

    /* JADX INFO: renamed from: a */
    public static long f39573a;

    /* JADX INFO: renamed from: b */
    public static long f39574b;

    /* JADX INFO: renamed from: c */
    public static long f39575c;

    /* JADX INFO: renamed from: d */
    public static long f39576d;

    /* JADX INFO: renamed from: a */
    public static int m43235a(long j10) {
        try {
            if (m43251g()) {
                String upperCase = Build.BOARD.trim().toUpperCase();
                if (upperCase.startsWith("SQW100-")) {
                    return FileBrowseManager.f64829y;
                }
                if (!upperCase.startsWith("SQC100-") && !upperCase.startsWith("SQK100-") && !upperCase.startsWith("SQN100-") && !upperCase.startsWith("SQR100-") && !upperCase.startsWith("STA100-") && !upperCase.startsWith("STK100-") && !upperCase.startsWith("STL100-") && !upperCase.startsWith("STR100-")) {
                    if (upperCase.startsWith("STJ100-")) {
                        return 1536;
                    }
                }
                return 2048;
            }
            float f10 = j10 / 1024.0f;
            if (f10 > 10.0f) {
                return 12288;
            }
            if (f10 > 8.0f) {
                return BmLocated.HALF_RIGHT_BOTTOM;
            }
            if (f10 > 7.0f) {
                return 8192;
            }
            if (f10 > 5.0f) {
                return BmLocated.HALF_LEFT_BOTTOM;
            }
            if (f10 > 4.0f) {
                return BmLocated.HALF_LEFT_TOP;
            }
            if (f10 > 3.0f) {
                return 4096;
            }
            if (f10 > 2.0f) {
                return FileBrowseManager.f64829y;
            }
            if (f10 > 1.0f) {
                return 2048;
            }
            if (f10 > 0.75f) {
                return 1024;
            }
            if (f10 > 0.5f) {
                return LogType.UNEXP_OTHER;
            }
            return f10 > 0.25f ? 512 : 0;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m43241b(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            int i10 = (int) (memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            if (i10 % 1024 == 0) {
                return String.format("%d %s", Integer.valueOf(i10 / 1024), "GB");
            }
            return (i10 < 1024 || i10 % 512 != 0) ? m43239a(Long.valueOf(i10)) : String.format("%.1f %s", Float.valueOf(i10 / 1024.0f), "GB");
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m43243c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int i10 = point.x;
        return point.y + "X" + i10;
    }

    /* JADX INFO: renamed from: d */
    public static long m43245d() {
        try {
            if (f39574b == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f39574b = ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
            }
            return f39574b;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return -1L;
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: e */
    public static long m43247e() {
        BufferedReader bufferedReader;
        String line;
        File fileM17986a = C4139a.m17986a(C8161d.f39544b, "/proc/meminfo");
        long j10 = 0;
        if (fileM17986a != null && fileM17986a.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(fileM17986a));
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            C8173d.m43262a(th);
                            return j10;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    C8173d.m43262a(th3);
                                }
                            }
                        }
                    }
                } while (!line.startsWith("MemTotal:"));
                String upperCase = line.substring(9).trim().toUpperCase();
                int iIndexOf = upperCase.indexOf(" KB");
                if (iIndexOf > 0) {
                    long jM43237a = m43237a(upperCase.substring(0, iIndexOf));
                    if (jM43237a > 0) {
                        j10 = jM43237a / 1024;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m43249f(Context context) {
        try {
            int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
            return intExtra == 2 || intExtra == 5;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m43251g() {
        try {
            return m43248f().toUpperCase().equals("BLACKBERRY") || m43248f().equals("RIM");
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: h */
    public static long m43252h(Context context) {
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager == null) {
                    return 0L;
                }
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public static String m43248f() {
        try {
            return Build.MANUFACTURER.trim();
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static long m43250g(Context context) {
        try {
            long jM43252h = m43252h(context);
            return jM43252h <= 0 ? m43247e() : jM43252h;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m43244d(Context context) {
        try {
            return context.getResources().getConfiguration().orientation == 2 ? 0 : 1;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m43242c() {
        try {
            if (f39573a == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f39573a = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
            }
            return f39573a;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m43240b() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f39576d == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f39576d = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            return f39576d;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m43246e(Context context) {
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager == null) {
                return 0;
            }
            return batteryManager.getIntProperty(4);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m43236a() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f39575c == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f39575c = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
            }
            return f39575c;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m43237a(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException e10) {
            C8173d.m43262a(e10);
            return Long.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m43238a(Context context) {
        try {
            int iM43235a = m43235a(m43250g(context));
            if (iM43235a <= 0) {
                return null;
            }
            if (iM43235a % 1024 == 0) {
                return String.format("%d %s", Integer.valueOf(iM43235a / 1024), "GB");
            }
            return (iM43235a < 1024 || iM43235a % 512 != 0) ? m43239a(Long.valueOf(iM43235a)) : String.format("%.1f %s", Float.valueOf(iM43235a / 1024.0f), "GB");
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m43239a(Long l10) {
        try {
            return l10.longValue() >= 10240 ? String.format("%.2f %s", Float.valueOf(l10.longValue() / 1024.0f), "GB") : String.format("%d %s", l10, "MB");
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }
}

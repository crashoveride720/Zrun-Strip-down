package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Debug;
import android.os.StatFs;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.df */
/* JADX INFO: loaded from: classes3.dex */
public class C8435df {
    /* JADX INFO: renamed from: a */
    public static String m44615a() {
        try {
            StringBuilder sb2 = new StringBuilder("JavaMax:    ");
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

    /* JADX INFO: renamed from: b */
    public static String m44620b(Context context) {
        try {
            StatFs statFs = new StatFs(context.getFilesDir().getParent());
            long jM44618b = m44618b(statFs);
            return "total:      " + ((m44614a(statFs) * jM44618b) / 1024) + " kB\navailable:  " + ((m44621c(statFs) * jM44618b) / 1024) + " kB\nfree:       " + ((m44622d(statFs) * jM44618b) / 1024) + " kB\nblock size: " + jM44618b + " B\n";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    private static long m44621c(StatFs statFs) {
        return statFs.getAvailableBlocksLong();
    }

    /* JADX INFO: renamed from: d */
    private static long m44622d(StatFs statFs) {
        return statFs.getFreeBlocksLong();
    }

    /* JADX INFO: renamed from: b */
    public static String m44619b() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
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
        m44617a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    private static long m44618b(StatFs statFs) {
        return statFs.getBlockSizeLong();
    }

    /* JADX INFO: renamed from: a */
    private static void m44617a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m44616a(Context context) {
        int i10;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "";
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
            return "level: " + intExtra + "\nscale: " + intentRegisterReceiver.getIntExtra("scale", -1) + "\nhealth: " + intentRegisterReceiver.getIntExtra("health", -1) + "\npluged: " + i11 + "\nstatus: " + i10 + "\nvoltage: " + intExtra2 + "\ntemperature: " + intExtra3 + "\ntechnology: " + intentRegisterReceiver.getStringExtra("technology") + "\n";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m44614a(StatFs statFs) {
        return statFs.getBlockCountLong();
    }
}

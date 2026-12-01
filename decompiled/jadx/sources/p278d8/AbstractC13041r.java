package p278d8;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: d8.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13041r {
    /* JADX INFO: renamed from: a */
    public static String m70210a() {
        String strM70212c = m70212c();
        if (!TextUtils.isEmpty(strM70212c)) {
            return strM70212c;
        }
        String strM70211b = m70211b();
        return !TextUtils.isEmpty(strM70211b) ? strM70211b : m70213d();
    }

    /* JADX INFO: renamed from: b */
    public static String m70211b() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str;
        try {
            ActivityManager activityManager = (ActivityManager) AbstractC13032i.m70189a().getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() != 0) {
                int iMyPid = Process.myPid();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid && (str = runningAppProcessInfo.processName) != null) {
                        return str;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static String m70212c() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            String strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return strTrim;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m70213d() {
        try {
            Application applicationM70189a = AbstractC13032i.m70189a();
            Field field = applicationM70189a.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(applicationM70189a);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            return (String) obj2.getClass().getDeclaredMethod("getProcessName", null).invoke(obj2, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }
}

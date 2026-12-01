package p409j8;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import com.blankj.utilcode.util.C8196h;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: j8.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C14794p {
    /* JADX INFO: renamed from: a */
    public static String m76673a() {
        String strM76675c = m76675c();
        if (!TextUtils.isEmpty(strM76675c)) {
            return strM76675c;
        }
        String strM76674b = m76674b();
        return !TextUtils.isEmpty(strM76674b) ? strM76674b : m76676d();
    }

    /* JADX INFO: renamed from: b */
    public static String m76674b() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str;
        try {
            ActivityManager activityManager = (ActivityManager) C8196h.m43469a().getSystemService("activity");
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
    public static String m76675c() {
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
    public static String m76676d() {
        try {
            Application applicationM43469a = C8196h.m43469a();
            Field field = applicationM43469a.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(applicationM43469a);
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

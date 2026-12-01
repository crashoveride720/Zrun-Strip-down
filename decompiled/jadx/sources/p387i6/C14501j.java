package p387i6;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.work.C1284a;
import java.lang.reflect.Method;
import java.util.List;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: i6.j */
/* JADX INFO: loaded from: classes.dex */
public class C14501j {

    /* JADX INFO: renamed from: a */
    public static final String f79653a = AbstractC20542j.m96938f("ProcessUtils");

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    /* JADX INFO: renamed from: a */
    public static String m75844a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, C14501j.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable th2) {
            AbstractC20542j.m96936c().mo96939a(f79653a, "Unable to check ActivityThread for processName", th2);
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m75845b(Context context, C1284a c1284a) {
        String strM75844a = m75844a(context);
        return !TextUtils.isEmpty(c1284a.m6820c()) ? TextUtils.equals(strM75844a, c1284a.m6820c()) : TextUtils.equals(strM75844a, context.getApplicationInfo().processName);
    }
}

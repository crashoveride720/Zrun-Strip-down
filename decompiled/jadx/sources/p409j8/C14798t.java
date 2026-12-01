package p409j8;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.ServiceConnection;
import com.blankj.utilcode.util.C8196h;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: j8.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C14798t {
    /* JADX INFO: renamed from: a */
    public static void m76691a(Intent intent, ServiceConnection serviceConnection, int i10) {
        try {
            C8196h.m43469a().bindService(intent, serviceConnection, i10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m76692b(Class<?> cls, ServiceConnection serviceConnection, int i10) {
        m76691a(new Intent(C8196h.m43469a(), cls), serviceConnection, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m76693c(Class<?> cls) {
        return m76694d(cls.getName());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76694d(String str) {
        try {
            List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) C8196h.m43469a().getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
            if (runningServices != null && runningServices.size() != 0) {
                Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().service.getClassName())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static void m76695e(Intent intent) {
        try {
            intent.setFlags(32);
            C8196h.m43469a().startForegroundService(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m76696f(Class<?> cls) {
        m76695e(new Intent(C8196h.m43469a(), cls));
    }
}

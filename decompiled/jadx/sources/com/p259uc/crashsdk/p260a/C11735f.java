package com.p259uc.crashsdk.p260a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.baidu.p057b.p058a.C3531m;
import java.util.HashMap;

/* JADX INFO: renamed from: com.uc.crashsdk.a.f */
/* JADX INFO: loaded from: classes3.dex */
public class C11735f {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66495a = true;

    /* JADX INFO: renamed from: b */
    private static volatile HandlerThread f66496b;

    /* JADX INFO: renamed from: c */
    private static volatile HandlerThread f66497c;

    /* JADX INFO: renamed from: d */
    private static volatile HandlerThread f66498d;

    /* JADX INFO: renamed from: e */
    private static Handler f66499e;

    /* JADX INFO: renamed from: f */
    private static Handler f66500f;

    /* JADX INFO: renamed from: g */
    private static Handler f66501g;

    /* JADX INFO: renamed from: h */
    private static Handler f66502h;

    /* JADX INFO: renamed from: i */
    private static final HashMap<Object, Object[]> f66503i = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static void m64003a(Runnable runnable) {
        Object[] objArr;
        Handler handler;
        if (runnable == null) {
            return;
        }
        HashMap<Object, Object[]> map = f66503i;
        synchronized (map) {
            objArr = map.get(runnable);
        }
        if (objArr == null) {
            return;
        }
        int iIntValue = ((Integer) objArr[1]).intValue();
        if (iIntValue == 0) {
            handler = f66499e;
        } else if (iIntValue != 1) {
            handler = iIntValue != 2 ? null : f66501g;
        } else {
            handler = f66500f;
        }
        if (handler != null) {
            handler.removeCallbacks((Runnable) objArr[0]);
        }
        synchronized (map) {
            try {
                if (map.get(runnable) != null) {
                    map.remove(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static synchronized void m64006b() {
        if (f66497c == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
            f66497c = handlerThread;
            handlerThread.start();
            f66500f = new Handler(f66497c.getLooper());
        }
    }

    /* JADX INFO: renamed from: c */
    private static synchronized void m64008c() {
        if (f66498d == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
            f66498d = handlerThread;
            handlerThread.start();
            f66502h = new Handler(f66498d.getLooper());
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64007b(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return false;
        }
        HashMap<Object, Object[]> map = f66503i;
        synchronized (map) {
            objArr = map.get(runnable);
        }
        return objArr != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64005a(int i10, Runnable runnable, long j10) {
        Handler handlerM64000a;
        if (runnable == null || (handlerM64000a = m64000a(i10)) == null) {
            return false;
        }
        RunnableC11734e runnableC11734e = new RunnableC11734e(10, new Object[]{runnable});
        HashMap<Object, Object[]> map = f66503i;
        synchronized (map) {
            map.put(runnable, new Object[]{runnableC11734e, Integer.valueOf(i10)});
        }
        return handlerM64000a.postDelayed(runnableC11734e, j10);
    }

    /* JADX INFO: renamed from: a */
    public static void m64002a(int i10, Object[] objArr) {
        if (i10 != 10) {
            if (f66495a) {
                return;
            }
            C3531m.m15300a();
        } else {
            if (!f66495a && objArr == null) {
                C3531m.m15300a();
                return;
            }
            Runnable runnable = (Runnable) objArr[0];
            HashMap<Object, Object[]> map = f66503i;
            synchronized (map) {
                try {
                    if (map.get(runnable) != null) {
                        map.remove(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64004a(int i10, Runnable runnable) {
        return m64005a(i10, runnable, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static Handler m64000a(int i10) {
        if (i10 == 0) {
            if (f66496b == null) {
                m64001a();
            }
            return f66499e;
        }
        if (i10 == 1) {
            if (f66497c == null) {
                m64006b();
            }
            return f66500f;
        }
        if (i10 == 2) {
            if (f66501g == null) {
                f66501g = new Handler(Looper.getMainLooper());
            }
            return f66501g;
        }
        if (i10 == 3) {
            if (f66502h == null) {
                m64008c();
            }
            return f66502h;
        }
        C11738i.m64094a("unknown thread type: ", i10);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m64001a() {
        if (f66496b == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
            f66496b = handlerThread;
            handlerThread.start();
            f66499e = new Handler(f66496b.getLooper());
        }
    }
}

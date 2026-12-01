package p382i1;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: i1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14440f {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f79262a;

    /* JADX INFO: renamed from: b */
    public static final Field f79263b;

    /* JADX INFO: renamed from: c */
    public static final Field f79264c;

    /* JADX INFO: renamed from: d */
    public static final Method f79265d;

    /* JADX INFO: renamed from: e */
    public static final Method f79266e;

    /* JADX INFO: renamed from: f */
    public static final Method f79267f;

    /* JADX INFO: renamed from: g */
    public static final Handler f79268g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i1.f$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f79269a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f79270b;

        public a(d dVar, Object obj) {
            this.f79269a = dVar;
            this.f79270b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79269a.f79275a = this.f79270b;
        }
    }

    /* JADX INFO: renamed from: i1.f$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Application f79271a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ d f79272b;

        public b(Application application, d dVar) {
            this.f79271a = application;
            this.f79272b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79271a.unregisterActivityLifecycleCallbacks(this.f79272b);
        }
    }

    /* JADX INFO: renamed from: i1.f$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f79273a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f79274b;

        public c(Object obj, Object obj2) {
            this.f79273a = obj;
            this.f79274b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = C14440f.f79265d;
                if (method != null) {
                    method.invoke(this.f79273a, this.f79274b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    C14440f.f79266e.invoke(this.f79273a, this.f79274b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    /* JADX INFO: renamed from: i1.f$d */
    public static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a */
        public Object f79275a;

        /* JADX INFO: renamed from: b */
        public Activity f79276b;

        /* JADX INFO: renamed from: c */
        public final int f79277c;

        /* JADX INFO: renamed from: d */
        public boolean f79278d = false;

        /* JADX INFO: renamed from: e */
        public boolean f79279e = false;

        /* JADX INFO: renamed from: f */
        public boolean f79280f = false;

        public d(Activity activity) {
            this.f79276b = activity;
            this.f79277c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f79276b == activity) {
                this.f79276b = null;
                this.f79279e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f79279e || this.f79280f || this.f79278d || !C14440f.m75403h(this.f79275a, this.f79277c, activity)) {
                return;
            }
            this.f79280f = true;
            this.f79275a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f79276b == activity) {
                this.f79278d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsM75396a = m75396a();
        f79262a = clsM75396a;
        f79263b = m75397b();
        f79264c = m75401f();
        f79265d = m75399d(clsM75396a);
        f79266e = m75398c(clsM75396a);
        f79267f = m75400e(clsM75396a);
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m75396a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Field m75397b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Method m75398c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Method m75399d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Method m75400e(Class<?> cls) {
        if (m75402g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static Field m75401f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m75402g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m75403h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f79264c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f79268g.postAtFrontOfQueue(new c(f79263b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m75404i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m75402g() && f79267f == null) {
            return false;
        }
        if (f79266e == null && f79265d == null) {
            return false;
        }
        try {
            Object obj2 = f79264c.get(activity);
            if (obj2 == null || (obj = f79263b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            f79268g.post(new a(dVar, obj2));
            try {
                if (m75402g()) {
                    Method method = f79267f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f79268g.post(new b(application, dVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}

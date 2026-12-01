package p516oe;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import se.C18479r;

/* JADX INFO: renamed from: oe.c */
/* JADX INFO: loaded from: classes3.dex */
public final class ComponentCallbacks2C16780c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public static final ComponentCallbacks2C16780c f87092e = new ComponentCallbacks2C16780c();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f87093a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f87094b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    public final ArrayList f87095c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f87096d = false;

    /* JADX INFO: renamed from: oe.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo84012a(boolean z10);
    }

    /* JADX INFO: renamed from: b */
    public static ComponentCallbacks2C16780c m84006b() {
        return f87092e;
    }

    /* JADX INFO: renamed from: c */
    public static void m84007c(Application application) {
        ComponentCallbacks2C16780c componentCallbacks2C16780c = f87092e;
        synchronized (componentCallbacks2C16780c) {
            try {
                if (!componentCallbacks2C16780c.f87096d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C16780c);
                    application.registerComponentCallbacks(componentCallbacks2C16780c);
                    componentCallbacks2C16780c.f87096d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84008a(a aVar) {
        synchronized (f87092e) {
            this.f87095c.add(aVar);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m84009d() {
        return this.f87093a.get();
    }

    /* JADX INFO: renamed from: e */
    public boolean m84010e(boolean z10) {
        AtomicBoolean atomicBoolean = this.f87094b;
        if (!atomicBoolean.get()) {
            if (C18479r.m89665a()) {
                return z10;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f87093a.set(true);
            }
        }
        return m84009d();
    }

    /* JADX INFO: renamed from: f */
    public final void m84011f(boolean z10) {
        synchronized (f87092e) {
            try {
                Iterator it = this.f87095c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo84012a(z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f87094b;
        boolean zCompareAndSet = this.f87093a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m84011f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f87094b;
        boolean zCompareAndSet = this.f87093a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m84011f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f87093a.compareAndSet(false, true)) {
            this.f87094b.set(true);
            m84011f(true);
        }
    }
}

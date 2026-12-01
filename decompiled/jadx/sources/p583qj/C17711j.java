package p583qj;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import sj.C18505i;

/* JADX INFO: renamed from: qj.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C17711j implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static final C17711j f90440a = new C17711j();

    /* JADX INFO: renamed from: b */
    public static HashMap<String, WeakReference<InterfaceC16567l<Activity, C20221e0>>> f90441b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static boolean f90442c;

    /* JADX INFO: renamed from: a */
    public final void m86358a(String str, InterfaceC16567l<? super Activity, C20221e0> interfaceC16567l) {
        str.getClass();
        f90441b.put(str, new WeakReference<>(interfaceC16567l));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        InterfaceC16567l<Activity, C20221e0> interfaceC16567l;
        activity.getClass();
        if (!f90442c) {
            f90442c = true;
            C18505i.m89785b();
        }
        WeakReference<InterfaceC16567l<Activity, C20221e0>> weakReference = f90441b.get(activity.getClass().getName());
        if (weakReference == null || (interfaceC16567l = weakReference.get()) == null) {
            return;
        }
        interfaceC16567l.invoke(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        activity.getClass();
        f90441b.remove(activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}

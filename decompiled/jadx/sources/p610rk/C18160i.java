package p610rk;

import android.app.Activity;
import java.lang.ref.WeakReference;
import p467lq.C15836a;

/* JADX INFO: renamed from: rk.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C18160i {

    /* JADX INFO: renamed from: a */
    public static final C18160i f93260a = new C18160i();

    /* JADX INFO: renamed from: b */
    public static WeakReference<Activity> f93261b;

    /* JADX INFO: renamed from: a */
    public final void m88473a() {
        Activity activity;
        WeakReference<Activity> weakReference = f93261b;
        if (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        C15836a.f84054a.m80962q("NavigationSessionMgr").mo80953a("Auto-finishing Guide Activity: %s (TheRouter navigation detected)", activity.getClass().getSimpleName());
        activity.finish();
        f93261b = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m88474b(Activity activity) {
        activity.getClass();
        f93261b = new WeakReference<>(activity);
        C15836a.f84054a.m80962q("NavigationSessionMgr").mo80953a("Guide Activity registered: %s", activity.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: c */
    public final void m88475c(Activity activity) {
        activity.getClass();
        WeakReference<Activity> weakReference = f93261b;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            f93261b = null;
            C15836a.f84054a.m80962q("NavigationSessionMgr").mo80953a("Guide Activity unregistered: %s", activity.getClass().getSimpleName());
        }
    }
}

package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zs */
/* JADX INFO: loaded from: classes4.dex */
public final class C9724zs implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final Application f61252a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f61253b;

    /* JADX INFO: renamed from: c */
    public boolean f61254c = false;

    public C9724zs(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.f61253b = new WeakReference(activityLifecycleCallbacks);
        this.f61252a = application;
    }

    /* JADX INFO: renamed from: a */
    public final void m58789a(InterfaceC9687ys interfaceC9687ys) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f61253b.get();
            if (activityLifecycleCallbacks != null) {
                interfaceC9687ys.mo54824a(activityLifecycleCallbacks);
            } else {
                if (this.f61254c) {
                    return;
                }
                this.f61252a.unregisterActivityLifecycleCallbacks(this);
                this.f61254c = true;
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m58789a(new C9389qs(this, activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m58789a(new C9650xs(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m58789a(new C9538us(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m58789a(new C9501ts(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m58789a(new C9613ws(this, activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m58789a(new C9426rs(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m58789a(new C9575vs(this, activity));
    }
}

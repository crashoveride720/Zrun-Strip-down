package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ex */
/* JADX INFO: loaded from: classes4.dex */
public final class C8946ex implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final Application f47205a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f47206b;

    /* JADX INFO: renamed from: c */
    public boolean f47207c = false;

    public C8946ex(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.f47206b = new WeakReference(activityLifecycleCallbacks);
        this.f47205a = application;
    }

    /* JADX INFO: renamed from: a */
    public final void m48949a(InterfaceC8909dx interfaceC8909dx) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f47206b.get();
            if (activityLifecycleCallbacks != null) {
                interfaceC8909dx.mo46664a(activityLifecycleCallbacks);
            } else {
                if (this.f47207c) {
                    return;
                }
                this.f47205a.unregisterActivityLifecycleCallbacks(this);
                this.f47207c = true;
            }
        } catch (Exception e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error while dispatching lifecycle callback.", e10);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m48949a(new C9579vw(this, activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m48949a(new C8872cx(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m48949a(new C9728zw(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m48949a(new C9654xw(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m48949a(new C8836bx(this, activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m48949a(new C9617ww(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m48949a(new C8798ax(this, activity));
    }
}

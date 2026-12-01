package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.d0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9796d0 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final Activity f61701a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9859g0 f61702b;

    public C9796d0(C9859g0 c9859g0, Activity activity) {
        Objects.requireNonNull(c9859g0);
        this.f61702b = c9859g0;
        this.f61701a = activity;
    }

    /* JADX INFO: renamed from: b */
    public final void m58949b() {
        this.f61702b.f61780a.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C9859g0 c9859g0 = this.f61702b;
        if (c9859g0.f61786g == null || !c9859g0.f61792m) {
            return;
        }
        c9859g0.f61786g.setOwnerActivity(activity);
        if (c9859g0.f61781b != null) {
            c9859g0.f61781b.m59425a(activity);
        }
        C9796d0 c9796d0 = (C9796d0) c9859g0.f61791l.getAndSet(null);
        if (c9796d0 != null) {
            c9796d0.m58949b();
            C9796d0 c9796d1 = new C9796d0(c9859g0, activity);
            c9859g0.f61780a.registerActivityLifecycleCallbacks(c9796d1);
            c9859g0.f61791l.set(c9796d1);
        }
        if (c9859g0.f61786g != null) {
            c9859g0.f61786g.show();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity != this.f61701a) {
            return;
        }
        if (activity.isChangingConfigurations()) {
            C9859g0 c9859g0 = this.f61702b;
            if (c9859g0.f61792m && c9859g0.f61786g != null) {
                c9859g0.f61786g.dismiss();
                return;
            }
        }
        this.f61702b.m59047i(new C9759b5(3, "Activity is destroyed."));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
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
}

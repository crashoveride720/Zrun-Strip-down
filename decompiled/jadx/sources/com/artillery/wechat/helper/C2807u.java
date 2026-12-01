package com.artillery.wechat.helper;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.blankj.utilcode.util.C8196h;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.artillery.wechat.helper.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2807u implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static final C2807u f13475a = new C2807u();

    /* JADX INFO: renamed from: b */
    public static Application f13476b;

    /* JADX INFO: renamed from: a */
    public final void m12439a() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (f13476b == null) {
                    Application applicationM43469a = C8196h.m43469a();
                    applicationM43469a.registerActivityLifecycleCallbacks(f13475a);
                    f13476b = applicationM43469a;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12440b() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                Application application = f13476b;
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(f13475a);
                }
                f13476b = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        activity.getClass();
        C2811w.f13482a.m12473a(true);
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

package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class nh3 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public boolean f53343a;

    /* JADX INFO: renamed from: b */
    public boolean f53344b;

    /* JADX INFO: renamed from: c */
    public mh3 f53345c;

    /* JADX INFO: renamed from: a */
    public final boolean m53475a() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance == 100 || mo51807b();
    }

    /* JADX INFO: renamed from: b */
    public boolean mo51807b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void mo51808c(boolean z10) {
    }

    /* JADX INFO: renamed from: d */
    public final void m53476d(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m53477e() {
        this.f53343a = true;
        boolean zM53475a = m53475a();
        this.f53344b = zM53475a;
        mo51808c(zM53475a);
    }

    /* JADX INFO: renamed from: f */
    public final void m53478f() {
        this.f53343a = false;
        this.f53345c = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m53479g() {
        m53481i(m53475a());
    }

    /* JADX INFO: renamed from: h */
    public final void m53480h(mh3 mh3Var) {
        this.f53345c = mh3Var;
    }

    /* JADX INFO: renamed from: i */
    public final void m53481i(boolean z10) {
        if (this.f53344b != z10) {
            this.f53344b = z10;
            if (this.f53343a) {
                mo51808c(z10);
                mh3 mh3Var = this.f53345c;
                if (mh3Var != null) {
                    mh3Var.mo51360a(z10);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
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
        m53481i(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m53481i(m53475a());
    }
}

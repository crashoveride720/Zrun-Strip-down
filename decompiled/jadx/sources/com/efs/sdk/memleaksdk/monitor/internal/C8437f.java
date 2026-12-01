package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8437f implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private static final C8437f f41120a = new C8437f();

    /* JADX INFO: renamed from: b */
    private boolean f41121b = true;

    /* JADX INFO: renamed from: c */
    private String f41122c = "";

    /* JADX INFO: renamed from: d */
    private int f41123d;

    /* JADX INFO: renamed from: e */
    private boolean f41124e;

    private C8437f() {
    }

    /* JADX INFO: renamed from: a */
    public void m44638a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: renamed from: b */
    public String m44639b() {
        return TextUtils.isEmpty(this.f41122c) ? "null" : this.f41122c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m44640c() {
        return this.f41121b;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f41122c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f41122c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f41122c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i10 = this.f41123d + 1;
        this.f41123d = i10;
        if (i10 == 1 && !this.f41124e) {
            this.f41121b = true;
            C8456y.f41160b.m44726e();
        }
        this.f41122c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f41124e = zIsChangingConfigurations;
        int i10 = this.f41123d - 1;
        this.f41123d = i10;
        if (i10 == 0 && !zIsChangingConfigurations) {
            this.f41121b = false;
            C8456y.f41160b.m44726e();
        }
        this.f41122c = "";
    }

    /* JADX INFO: renamed from: a */
    public static C8437f m44637a() {
        return f41120a;
    }
}

package com.umeng.crash;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.umeng.crash.e */
/* JADX INFO: loaded from: classes5.dex */
final class C12006e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: c */
    private static final C12006e f68597c = new C12006e();

    /* JADX INFO: renamed from: a */
    boolean f68598a;

    /* JADX INFO: renamed from: b */
    String f68599b = "";

    /* JADX INFO: renamed from: d */
    private final LinkedList<Activity> f68600d = new LinkedList<>();

    /* JADX INFO: renamed from: e */
    private int f68601e;

    /* JADX INFO: renamed from: f */
    private boolean f68602f;

    private C12006e() {
    }

    /* JADX INFO: renamed from: a */
    public static C12006e m65948a() {
        return f68597c;
    }

    /* JADX INFO: renamed from: b */
    public final void m65949b() {
        Iterator<Activity> it = this.f68600d.iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
        this.f68600d.clear();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f68600d.addFirst(activity);
        if (this.f68600d.size() > 10) {
            this.f68600d.removeLast();
        }
        this.f68599b = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f68600d.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f68599b = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f68599b = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i10 = this.f68601e + 1;
        this.f68601e = i10;
        if (i10 == 1 && !this.f68602f) {
            this.f68598a = true;
        }
        this.f68599b = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f68602f = zIsChangingConfigurations;
        int i10 = this.f68601e - 1;
        this.f68601e = i10;
        if (i10 == 0 && !zIsChangingConfigurations) {
            this.f68598a = false;
        }
        this.f68599b = "";
    }
}

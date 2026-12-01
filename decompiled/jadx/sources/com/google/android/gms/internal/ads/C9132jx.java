package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9132jx implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public Activity f51012a;

    /* JADX INFO: renamed from: b */
    public Context f51013b;

    /* JADX INFO: renamed from: h */
    public Runnable f51019h;

    /* JADX INFO: renamed from: j */
    public long f51021j;

    /* JADX INFO: renamed from: c */
    public final Object f51014c = new Object();

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f51015d = new AtomicBoolean(true);

    /* JADX INFO: renamed from: e */
    public boolean f51016e = false;

    /* JADX INFO: renamed from: f */
    public final List f51017f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final List f51018g = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f51020i = false;

    /* JADX INFO: renamed from: a */
    public final void m51510a(Application application, Context context) {
        if (this.f51020i) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
        if (context instanceof Activity) {
            m51520k((Activity) context);
        }
        this.f51013b = application;
        this.f51021j = ((Long) C19327a0.m93451c().m58502d(b40.f43573N1)).longValue();
        this.f51020i = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m51511b(InterfaceC9169kx interfaceC9169kx) {
        synchronized (this.f51014c) {
            this.f51017f.add(interfaceC9169kx);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m51512c(InterfaceC9169kx interfaceC9169kx) {
        synchronized (this.f51014c) {
            this.f51017f.remove(interfaceC9169kx);
        }
    }

    /* JADX INFO: renamed from: d */
    public final Activity m51513d() {
        return this.f51012a;
    }

    /* JADX INFO: renamed from: e */
    public final Context m51514e() {
        return this.f51013b;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object m51515f() {
        return this.f51014c;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AtomicBoolean m51516g() {
        return this.f51015d;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean m51517h() {
        return this.f51016e;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List m51518i() {
        return this.f51017f;
    }

    /* JADX INFO: renamed from: j */
    public final void m51519j(oz1 oz1Var) {
        synchronized (this.f51014c) {
            this.f51018g.add(oz1Var);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m51520k(Activity activity) {
        synchronized (this.f51014c) {
            try {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.f51012a = activity;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f51014c) {
            try {
                Activity activity2 = this.f51012a;
                if (activity2 == null) {
                    return;
                }
                if (activity2.equals(activity)) {
                    this.f51012a = null;
                }
                Iterator it = this.f51018g.iterator();
                while (it.hasNext()) {
                    try {
                        ((oz1) it.next()).m54062g(activity);
                    } catch (Exception e10) {
                        C19070s.m92446l().m57511l(e10, "AppActivityTracker.ActivityListener.onActivityDestroyed");
                        int i10 = C21183m1.f102850b;
                        C0195o.m905d("", e10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m51520k(activity);
        synchronized (this.f51014c) {
            Iterator it = this.f51018g.iterator();
            while (it.hasNext()) {
                try {
                    ((oz1) it.next()).m54061f(activity);
                } catch (Exception e10) {
                    C19070s.m92446l().m57511l(e10, "AppActivityTracker.ActivityListener.onActivityPaused");
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("", e10);
                }
            }
        }
        this.f51016e = true;
        Runnable runnable = this.f51019h;
        if (runnable != null) {
            C21148d2.f102776l.removeCallbacks(runnable);
        }
        tm3 tm3Var = C21148d2.f102776l;
        RunnableC9095ix runnableC9095ix = new RunnableC9095ix(this);
        this.f51019h = runnableC9095ix;
        tm3Var.postDelayed(runnableC9095ix, this.f51021j);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m51520k(activity);
        this.f51016e = false;
        boolean andSet = this.f51015d.getAndSet(true);
        Runnable runnable = this.f51019h;
        if (runnable != null) {
            C21148d2.f102776l.removeCallbacks(runnable);
        }
        synchronized (this.f51014c) {
            Iterator it = this.f51018g.iterator();
            while (it.hasNext()) {
                try {
                    ((oz1) it.next()).m54060e(activity);
                } catch (Exception e10) {
                    C19070s.m92446l().m57511l(e10, "AppActivityTracker.ActivityListener.onActivityResumed");
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("", e10);
                }
            }
            if (andSet) {
                int i11 = C21183m1.f102850b;
                C0195o.m902a("App is still foreground.");
            } else {
                Iterator it2 = this.f51017f.iterator();
                while (it2.hasNext()) {
                    try {
                        ((InterfaceC9169kx) it2.next()).mo46843X(true);
                    } catch (Exception e11) {
                        int i12 = C21183m1.f102850b;
                        C0195o.m905d("", e11);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m51520k(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}

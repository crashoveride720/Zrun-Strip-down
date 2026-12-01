package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.umeng.analytics.pro.o */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(14)
public class C11878o implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private static C11878o f67650a = new C11878o();

    /* JADX INFO: renamed from: b */
    private final int f67651b = 3000;

    /* JADX INFO: renamed from: c */
    private boolean f67652c = false;

    /* JADX INFO: renamed from: d */
    private boolean f67653d = true;

    /* JADX INFO: renamed from: e */
    private Handler f67654e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    private ArrayList<InterfaceC11879p> f67655f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private a f67656g = new a();

    /* JADX INFO: renamed from: com.umeng.analytics.pro.o$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C11878o.this.f67652c || !C11878o.this.f67653d) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            C11878o.this.f67652c = false;
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i10 = 0; i10 < C11878o.this.f67655f.size(); i10++) {
                ((InterfaceC11879p) C11878o.this.f67655f.get(i10)).mo64483n();
            }
        }
    }

    private C11878o() {
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m65139a(InterfaceC11879p interfaceC11879p) {
        if (interfaceC11879p != null) {
            this.f67655f.add(interfaceC11879p);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m65140b(InterfaceC11879p interfaceC11879p) {
        if (interfaceC11879p != null) {
            for (int i10 = 0; i10 < this.f67655f.size(); i10++) {
                try {
                    if (this.f67655f.get(i10) == interfaceC11879p) {
                        this.f67655f.remove(i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f67653d = true;
        a aVar = this.f67656g;
        if (aVar != null) {
            this.f67654e.removeCallbacks(aVar);
            this.f67654e.postDelayed(this.f67656g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f67653d = false;
        this.f67652c = true;
        a aVar = this.f67656g;
        if (aVar != null) {
            this.f67654e.removeCallbacks(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: renamed from: a */
    public static void m65134a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f67650a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11878o m65133a() {
        return f67650a;
    }
}

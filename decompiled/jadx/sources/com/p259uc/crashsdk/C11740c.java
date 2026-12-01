package com.p259uc.crashsdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p259uc.crashsdk.p260a.C11730a;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.crashsdk.c */
/* JADX INFO: loaded from: classes3.dex */
final class C11740c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f66595a = false;

    /* JADX INFO: renamed from: b */
    private boolean f66596b = false;

    /* JADX INFO: renamed from: a */
    private void m64168a(int i10) {
        if (C11742e.m64305u()) {
            C11730a.m63966a("crashsdk", "[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z10 = true;
        boolean z11 = 1 == i10;
        if (!z11) {
            Iterator it = C11739b.f66560ab.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = z11;
                    break;
                }
                Object value = ((Map.Entry) it.next()).getValue();
                if (value != null && ((Integer) value).intValue() == 1) {
                    break;
                }
            }
        } else {
            z10 = z11;
            break;
        }
        if (this.f66595a != z10) {
            C11739b.m64138b(z10);
            this.f66595a = z10;
        }
        boolean zIsEmpty = C11739b.f66560ab.isEmpty();
        if (this.f66596b != zIsEmpty) {
            if (zIsEmpty) {
                C11739b.m64164w();
            }
            this.f66596b = zIsEmpty;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m64169a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C11744g.m64366M()) {
            C11739b.m64109O();
            synchronized (C11739b.f66560ab) {
                C11739b.f66560ab.remove(activity);
                m64168a(2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m64169a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m64169a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m64169a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m64169a(activity, 2);
    }

    /* JADX INFO: renamed from: a */
    private void m64169a(Activity activity, int i10) {
        if (1 == i10) {
            String unused = C11739b.f66562ad = activity.getComponentName().flattenToShortString();
        } else {
            String unused2 = C11739b.f66562ad = "";
        }
        C11739b.m64098D();
        if (C11744g.m64366M()) {
            C11739b.m64109O();
            synchronized (C11739b.f66560ab) {
                C11739b.f66560ab.put(activity, Integer.valueOf(i10));
                m64168a(i10);
            }
        }
    }
}

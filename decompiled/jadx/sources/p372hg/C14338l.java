package p372hg;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.play.core.hsdp.service.C10554h;
import java.util.Objects;

/* JADX INFO: renamed from: hg.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C14338l implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f78999a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10554h f79000b;

    public C14338l(C10554h c10554h, Activity activity) {
        this.f78999a = activity;
        Objects.requireNonNull(c10554h);
        this.f79000b = c10554h;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity == this.f78999a) {
            this.f79000b.m61623d();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (activity == this.f78999a) {
            this.f79000b.m61623d();
        }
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

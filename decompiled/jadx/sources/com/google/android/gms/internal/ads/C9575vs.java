package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vs */
/* JADX INFO: loaded from: classes4.dex */
public final class C9575vs implements InterfaceC9687ys {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f58737a;

    public C9575vs(C9724zs c9724zs, Activity activity) {
        this.f58737a = activity;
        Objects.requireNonNull(c9724zs);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9687ys
    /* JADX INFO: renamed from: a */
    public final void mo54824a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStopped(this.f58737a);
    }
}

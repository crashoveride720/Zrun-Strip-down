package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rs */
/* JADX INFO: loaded from: classes4.dex */
public final class C9426rs implements InterfaceC9687ys {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f55778a;

    public C9426rs(C9724zs c9724zs, Activity activity) {
        this.f55778a = activity;
        Objects.requireNonNull(c9724zs);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9687ys
    /* JADX INFO: renamed from: a */
    public final void mo54824a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStarted(this.f55778a);
    }
}

package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.us */
/* JADX INFO: loaded from: classes4.dex */
public final class C9538us implements InterfaceC9687ys {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f58061a;

    public C9538us(C9724zs c9724zs, Activity activity) {
        this.f58061a = activity;
        Objects.requireNonNull(c9724zs);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9687ys
    /* JADX INFO: renamed from: a */
    public final void mo54824a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityPaused(this.f58061a);
    }
}

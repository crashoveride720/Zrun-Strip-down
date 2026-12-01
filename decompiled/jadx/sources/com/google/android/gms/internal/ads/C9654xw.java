package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9654xw implements InterfaceC8909dx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f59936a;

    public C9654xw(C8946ex c8946ex, Activity activity) {
        this.f59936a = activity;
        Objects.requireNonNull(c8946ex);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8909dx
    /* JADX INFO: renamed from: a */
    public final void mo46664a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityResumed(this.f59936a);
    }
}

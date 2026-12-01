package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9728zw implements InterfaceC8909dx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f61325a;

    public C9728zw(C8946ex c8946ex, Activity activity) {
        this.f61325a = activity;
        Objects.requireNonNull(c8946ex);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8909dx
    /* JADX INFO: renamed from: a */
    public final void mo46664a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityPaused(this.f61325a);
    }
}

package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cx */
/* JADX INFO: loaded from: classes4.dex */
public final class C8872cx implements InterfaceC8909dx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f45573a;

    public C8872cx(C8946ex c8946ex, Activity activity) {
        this.f45573a = activity;
        Objects.requireNonNull(c8946ex);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8909dx
    /* JADX INFO: renamed from: a */
    public final void mo46664a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityDestroyed(this.f45573a);
    }
}

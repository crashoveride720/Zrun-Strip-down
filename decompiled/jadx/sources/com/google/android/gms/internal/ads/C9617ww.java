package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ww */
/* JADX INFO: loaded from: classes4.dex */
public final class C9617ww implements InterfaceC8909dx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f59393a;

    public C9617ww(C8946ex c8946ex, Activity activity) {
        this.f59393a = activity;
        Objects.requireNonNull(c8946ex);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8909dx
    /* JADX INFO: renamed from: a */
    public final void mo46664a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStarted(this.f59393a);
    }
}

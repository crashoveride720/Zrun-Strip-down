package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9579vw implements InterfaceC8909dx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f58785a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f58786b;

    public C9579vw(C8946ex c8946ex, Activity activity, Bundle bundle) {
        this.f58785a = activity;
        this.f58786b = bundle;
        Objects.requireNonNull(c8946ex);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8909dx
    /* JADX INFO: renamed from: a */
    public final void mo46664a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityCreated(this.f58785a, this.f58786b);
    }
}

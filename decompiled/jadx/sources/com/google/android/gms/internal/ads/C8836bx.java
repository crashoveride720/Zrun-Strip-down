package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bx */
/* JADX INFO: loaded from: classes4.dex */
public final class C8836bx implements InterfaceC8909dx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f44763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f44764b;

    public C8836bx(C8946ex c8946ex, Activity activity, Bundle bundle) {
        this.f44763a = activity;
        this.f44764b = bundle;
        Objects.requireNonNull(c8946ex);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8909dx
    /* JADX INFO: renamed from: a */
    public final void mo46664a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivitySaveInstanceState(this.f44763a, this.f44764b);
    }
}

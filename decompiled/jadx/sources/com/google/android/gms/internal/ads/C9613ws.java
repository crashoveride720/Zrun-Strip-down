package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ws */
/* JADX INFO: loaded from: classes4.dex */
public final class C9613ws implements InterfaceC9687ys {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f59287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f59288b;

    public C9613ws(C9724zs c9724zs, Activity activity, Bundle bundle) {
        this.f59287a = activity;
        this.f59288b = bundle;
        Objects.requireNonNull(c9724zs);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9687ys
    /* JADX INFO: renamed from: a */
    public final void mo54824a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivitySaveInstanceState(this.f59287a, this.f59288b);
    }
}

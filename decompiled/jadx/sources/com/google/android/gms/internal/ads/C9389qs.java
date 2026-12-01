package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qs */
/* JADX INFO: loaded from: classes4.dex */
public final class C9389qs implements InterfaceC9687ys {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f55134a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f55135b;

    public C9389qs(C9724zs c9724zs, Activity activity, Bundle bundle) {
        this.f55134a = activity;
        this.f55135b = bundle;
        Objects.requireNonNull(c9724zs);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9687ys
    /* JADX INFO: renamed from: a */
    public final void mo54824a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityCreated(this.f55134a, this.f55135b);
    }
}

package com.google.android.gms.internal.ads;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.z1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9697z1 implements Spatializer$OnSpatializerStateChangedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f60651a;

    public C9697z1(C8841c2 c8841c2, Runnable runnable) {
        this.f60651a = runnable;
        Objects.requireNonNull(c8841c2);
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
        this.f60651a.run();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
        this.f60651a.run();
    }
}

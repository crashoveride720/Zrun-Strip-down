package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.lz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9209lz implements AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f52339a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9246mz f52340b;

    public C9209lz(C9246mz c9246mz, qq0 qq0Var) {
        this.f52339a = qq0Var;
        Objects.requireNonNull(c9246mz);
        this.f52340b = c9246mz;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        synchronized (this.f52340b.m53203f()) {
            this.f52339a.m54792d(new RuntimeException("Connection failed."));
        }
    }
}

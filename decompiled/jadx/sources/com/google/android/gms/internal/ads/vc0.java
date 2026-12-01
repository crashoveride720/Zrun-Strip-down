package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vc0 implements AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f58406a;

    public vc0(wc0 wc0Var, qq0 qq0Var) {
        this.f58406a = qq0Var;
        Objects.requireNonNull(wc0Var);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        this.f58406a.m54792d(new RuntimeException("Connection failed."));
    }
}

package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class uc0 implements AbstractC8669c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f57882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wc0 f57883b;

    public uc0(wc0 wc0Var, qq0 qq0Var) {
        this.f57882a = qq0Var;
        Objects.requireNonNull(wc0Var);
        this.f57883b = wc0Var;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        try {
            this.f57882a.m54791c(this.f57883b.m57352c().m52260e0());
        } catch (DeadObjectException e10) {
            this.f57882a.m54792d(e10);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 23);
        sb2.append("onConnectionSuspended: ");
        sb2.append(i10);
        this.f57882a.m54792d(new RuntimeException(sb2.toString()));
    }
}

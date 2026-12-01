package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.f0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8679f0 extends AbstractC8697n0 {

    /* JADX INFO: renamed from: d */
    public final int f42323d;

    /* JADX INFO: renamed from: e */
    public final Bundle f42324e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC8669c f42325f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8679f0(AbstractC8669c abstractC8669c, int i10, Bundle bundle) {
        super(abstractC8669c, Boolean.TRUE);
        Objects.requireNonNull(abstractC8669c);
        this.f42325f = abstractC8669c;
        this.f42323d = i10;
        this.f42324e = bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8697n0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo45775a(Object obj) {
        int i10 = this.f42323d;
        if (i10 != 0) {
            this.f42325f.m45708R(1, null);
            Bundle bundle = this.f42324e;
            mo45777f(new ConnectionResult(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (mo45776e()) {
                return;
            }
            this.f42325f.m45708R(1, null);
            mo45777f(new ConnectionResult(8, null));
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo45776e();

    /* JADX INFO: renamed from: f */
    public abstract void mo45777f(ConnectionResult connectionResult);
}

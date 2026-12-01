package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9656xy implements AbstractC8669c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9730zy f59963a;

    public C9656xy(C9730zy c9730zy) {
        Objects.requireNonNull(c9730zy);
        this.f59963a = c9730zy;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        C9730zy c9730zy = this.f59963a;
        synchronized (c9730zy.m58837h()) {
            try {
                if (c9730zy.m58838i() != null) {
                    c9730zy.m58840k(c9730zy.m58838i().m47988f0());
                }
            } catch (DeadObjectException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Unable to obtain a cache service instance.", e10);
                this.f59963a.m58836g();
            }
            this.f59963a.m58837h().notifyAll();
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
        C9730zy c9730zy = this.f59963a;
        synchronized (c9730zy.m58837h()) {
            c9730zy.m58840k(null);
            c9730zy.m58837h().notifyAll();
        }
    }
}

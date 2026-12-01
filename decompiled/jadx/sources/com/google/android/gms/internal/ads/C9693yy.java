package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9693yy implements AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9730zy f60602a;

    public C9693yy(C9730zy c9730zy) {
        Objects.requireNonNull(c9730zy);
        this.f60602a = c9730zy;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        C9730zy c9730zy = this.f60602a;
        synchronized (c9730zy.m58837h()) {
            try {
                c9730zy.m58840k(null);
                if (c9730zy.m58838i() != null) {
                    c9730zy.m58839j(null);
                }
                c9730zy.m58837h().notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

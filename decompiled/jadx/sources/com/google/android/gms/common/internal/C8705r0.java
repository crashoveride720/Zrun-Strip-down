package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.r0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8705r0 extends AbstractC8679f0 {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC8669c f42351g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8705r0(AbstractC8669c abstractC8669c, int i10, Bundle bundle) {
        super(abstractC8669c, i10, bundle);
        Objects.requireNonNull(abstractC8669c);
        this.f42351g = abstractC8669c;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8679f0
    /* JADX INFO: renamed from: e */
    public final boolean mo45776e() {
        this.f42351g.f42287p.mo45747a(ConnectionResult.RESULT_SUCCESS);
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8679f0
    /* JADX INFO: renamed from: f */
    public final void mo45777f(ConnectionResult connectionResult) {
        AbstractC8669c abstractC8669c = this.f42351g;
        if (abstractC8669c.m45732o() && abstractC8669c.m45711U()) {
            abstractC8669c.m45710T(16);
        } else {
            abstractC8669c.f42287p.mo45747a(connectionResult);
            abstractC8669c.m45697G(connectionResult);
        }
    }
}

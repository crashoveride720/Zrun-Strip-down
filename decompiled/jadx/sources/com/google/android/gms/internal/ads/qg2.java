package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;
import p657ud.C19070s;
import p756yd.C20656y;

/* JADX INFO: loaded from: classes4.dex */
public final class qg2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f54976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z43 f54977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sg2 f54978c;

    public qg2(sg2 sg2Var, qq0 qq0Var, z43 z43Var) {
        this.f54976a = qq0Var;
        this.f54977b = z43Var;
        Objects.requireNonNull(sg2Var);
        this.f54978c = sg2Var;
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) {
        try {
            C19070s.m92440f();
            C20656y.m97256a(context, (AdOverlayInfoParcel) this.f54976a.get(), true, this.f54978c.m55661d());
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f54977b;
    }
}

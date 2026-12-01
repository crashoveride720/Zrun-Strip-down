package com.google.android.gms.internal.ads;

import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ze0 implements uq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ af0 f61037a;

    public ze0(af0 af0Var) {
        Objects.requireNonNull(af0Var);
        this.f61037a = af0Var;
    }

    @Override // com.google.android.gms.internal.ads.uq0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo51783a(Object obj) {
        final vd0 vd0Var = (vd0) obj;
        kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ye0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                C21183m1.m98902k("maybeDestroy > Destroying engine.");
                vd0 vd0Var2 = vd0Var;
                vd0Var2.mo47771k("/result", db0.f45818o);
                vd0Var2.mo48683I0();
            }
        });
    }
}

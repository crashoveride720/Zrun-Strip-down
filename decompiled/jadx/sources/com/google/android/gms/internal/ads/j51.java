package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class j51 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ k51 f50636a;

    public j51(k51 k51Var) {
        Objects.requireNonNull(k51Var);
        this.f50636a = k51Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        k51 k51Var = this.f50636a;
        if (k51Var.m51658e(map)) {
            k51Var.m51659f().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.i51
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49764a.f50636a.m51660g().m54113i();
                }
            });
        }
    }
}

package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class v51 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58336a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58337b;

    public v51(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f58336a = bi5Var;
        this.f58337b = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static v51 m56842a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new v51(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = ((JSONObject) this.f58337b.mo45900p()) == null ? Collections.EMPTY_SET : Collections.singleton(new ym1((p51) this.f58336a.mo45900p(), x83.m57770b()));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

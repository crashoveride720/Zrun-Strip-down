package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class w51 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58922a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58923b;

    public w51(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f58922a = bi5Var;
        this.f58923b = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static w51 m57248a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new w51(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setSingleton = ((JSONObject) this.f58923b.mo45900p()) == null ? Collections.EMPTY_SET : Collections.singleton(new ym1((p51) this.f58922a.mo45900p(), x83.m57770b()));
        ai5.m46273b(setSingleton);
        return setSingleton;
    }
}

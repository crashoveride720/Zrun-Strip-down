package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class dk2 implements gf2 {

    /* JADX INFO: renamed from: a */
    public final jl2 f46002a;

    /* JADX INFO: renamed from: b */
    public final xz1 f46003b;

    public dk2(jl2 jl2Var, xz1 xz1Var) {
        this.f46002a = jl2Var;
        this.f46003b = xz1Var;
    }

    @Override // com.google.android.gms.internal.ads.gf2
    /* JADX INFO: renamed from: a */
    public final hf2 mo48257a(String str, JSONObject jSONObject) throws a63 {
        ji0 ji0VarM58022b;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44208x2)).booleanValue()) {
            try {
                ji0VarM58022b = this.f46003b.m58022b(str);
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Coundn't create RTB adapter: ", e10);
                ji0VarM58022b = null;
            }
        } else {
            ji0VarM58022b = this.f46002a.m51391b(str);
        }
        if (ji0VarM58022b == null) {
            return null;
        }
        return new hf2(ji0VarM58022b, new ug2(), str);
    }
}

package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class nj2 implements gf2 {

    /* JADX INFO: renamed from: a */
    public final Map f53365a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final xz1 f53366b;

    public nj2(xz1 xz1Var) {
        this.f53366b = xz1Var;
    }

    @Override // com.google.android.gms.internal.ads.gf2
    /* JADX INFO: renamed from: a */
    public final hf2 mo48257a(String str, JSONObject jSONObject) throws a63 {
        hf2 hf2Var;
        synchronized (this) {
            try {
                Map map = this.f53365a;
                hf2Var = (hf2) map.get(str);
                if (hf2Var == null) {
                    hf2Var = new hf2(this.f53366b.m58021a(str, jSONObject), new vg2(), str);
                    map.put(str, hf2Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hf2Var;
    }
}

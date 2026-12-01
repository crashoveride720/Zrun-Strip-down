package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ij3 extends ej3 {
    public ij3(xi3 xi3Var, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(xi3Var, hashSet, jSONObject, j10);
    }

    @Override // com.google.android.gms.internal.ads.fj3
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        m50744c(str);
        super.onPostExecute(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m50744c(String str) {
        lh3 lh3VarM52285a = lh3.m52285a();
        if (lh3VarM52285a != null) {
            for (dg3 dg3Var : lh3VarM52285a.m52289e()) {
                if (this.f46972c.contains(dg3Var.m48209h())) {
                    dg3Var.m48208g().m49277i(str, this.f46974e);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.f46973d.toString();
    }

    @Override // com.google.android.gms.internal.ads.fj3, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        m50744c(str);
        super.onPostExecute(str);
    }
}

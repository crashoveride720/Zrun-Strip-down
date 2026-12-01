package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class jj3 extends ej3 {
    public jj3(xi3 xi3Var, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(xi3Var, hashSet, jSONObject, j10);
    }

    @Override // com.google.android.gms.internal.ads.fj3
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        lh3 lh3VarM52285a;
        if (!TextUtils.isEmpty(str) && (lh3VarM52285a = lh3.m52285a()) != null) {
            for (dg3 dg3Var : lh3VarM52285a.m52289e()) {
                if (this.f46972c.contains(dg3Var.m48209h())) {
                    dg3Var.m48208g().m49276h(str, this.f46974e);
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        xi3 xi3Var = this.f47610b;
        JSONObject jSONObject = this.f46973d;
        if (oi3.m53897g(jSONObject, xi3Var.m57866d())) {
            return null;
        }
        xi3Var.m57867e(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.google.android.gms.internal.ads.fj3, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        onPostExecute((String) obj);
    }
}

package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class xi3 {

    /* JADX INFO: renamed from: a */
    public JSONObject f59747a;

    /* JADX INFO: renamed from: b */
    public final gj3 f59748b;

    public xi3(gj3 gj3Var) {
        this.f59748b = gj3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m57863a(JSONObject jSONObject, HashSet hashSet, long j10) {
        this.f59748b.m49744a(new jj3(this, hashSet, jSONObject, j10));
    }

    /* JADX INFO: renamed from: b */
    public final void m57864b(JSONObject jSONObject, HashSet hashSet, long j10) {
        this.f59748b.m49744a(new ij3(this, hashSet, jSONObject, j10));
    }

    /* JADX INFO: renamed from: c */
    public final void m57865c() {
        this.f59748b.m49744a(new hj3(this));
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m57866d() {
        return this.f59747a;
    }

    /* JADX INFO: renamed from: e */
    public final void m57867e(JSONObject jSONObject) {
        this.f59747a = jSONObject;
    }
}

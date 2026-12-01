package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ej3 extends fj3 {

    /* JADX INFO: renamed from: c */
    public final HashSet f46972c;

    /* JADX INFO: renamed from: d */
    public final JSONObject f46973d;

    /* JADX INFO: renamed from: e */
    public final long f46974e;

    public ej3(xi3 xi3Var, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(xi3Var);
        this.f46972c = new HashSet(hashSet);
        this.f46973d = jSONObject;
        this.f46974e = j10;
    }
}

package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class dr1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final br1 f46139a;

    public dr1(br1 br1Var) {
        this.f46139a = br1Var;
    }

    /* JADX INFO: renamed from: b */
    public static dr1 m48332b(br1 br1Var) {
        return new dr1(br1Var);
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m48333c(br1 br1Var) {
        JSONObject jSONObjectM47224c = br1Var.m47224c();
        ai5.m46273b(jSONObjectM47224c);
        return jSONObjectM47224c;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m48334a() {
        return m48333c(this.f46139a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m48333c(this.f46139a);
    }
}

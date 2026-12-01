package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.HashSet;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ef0 implements td0, cf0 {

    /* JADX INFO: renamed from: a */
    public final cf0 f46928a;

    /* JADX INFO: renamed from: b */
    public final HashSet f46929b = new HashSet();

    public ef0(cf0 cf0Var) {
        this.f46928a = cf0Var;
    }

    @Override // com.google.android.gms.internal.ads.td0
    /* JADX INFO: renamed from: h */
    public final void mo48688h(String str) {
        this.f46928a.mo48688h(str);
    }

    @Override // com.google.android.gms.internal.ads.cf0
    /* JADX INFO: renamed from: k */
    public final void mo47771k(String str, eb0 eb0Var) {
        this.f46928a.mo47771k(str, eb0Var);
        this.f46929b.remove(new AbstractMap.SimpleEntry(str, eb0Var));
    }

    /* JADX INFO: renamed from: l */
    public final void m48719l() {
        HashSet<AbstractMap.SimpleEntry> hashSet = this.f46929b;
        for (AbstractMap.SimpleEntry simpleEntry : hashSet) {
            C21183m1.m98902k("Unregistering eventhandler: ".concat(String.valueOf(((eb0) simpleEntry.getValue()).toString())));
            this.f46928a.mo47771k((String) simpleEntry.getKey(), (eb0) simpleEntry.getValue());
        }
        hashSet.clear();
    }

    @Override // com.google.android.gms.internal.ads.cf0
    /* JADX INFO: renamed from: o */
    public final void mo47772o(String str, eb0 eb0Var) {
        this.f46928a.mo47772o(str, eb0Var);
        this.f46929b.add(new AbstractMap.SimpleEntry(str, eb0Var));
    }
}

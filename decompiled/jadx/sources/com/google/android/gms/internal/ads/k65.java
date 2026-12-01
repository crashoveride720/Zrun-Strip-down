package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class k65 extends i65 {

    /* JADX INFO: renamed from: a */
    public final x65 f51198a = new x65(null, false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof k65) && ((k65) obj).f51198a.equals(this.f51198a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f51198a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public final void m51677j(String str, i65 i65Var) {
        this.f51198a.put(str, i65Var);
    }

    /* JADX INFO: renamed from: m */
    public final Set m51678m() {
        return this.f51198a.entrySet();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m51679o(String str) {
        return this.f51198a.containsKey(str);
    }

    /* JADX INFO: renamed from: q */
    public final i65 m51680q(String str) {
        return (i65) this.f51198a.get(str);
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class s85 {

    /* JADX INFO: renamed from: a */
    public final Object f56308a;

    /* JADX INFO: renamed from: b */
    public final int f56309b;

    public s85(Object obj, int i10) {
        this.f56308a = obj;
        this.f56309b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s85)) {
            return false;
        }
        s85 s85Var = (s85) obj;
        return this.f56308a == s85Var.f56308a && this.f56309b == s85Var.f56309b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f56308a) * 65535) + this.f56309b;
    }
}

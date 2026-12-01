package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class rb4 extends hb4 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final hb4 f55538a;

    public rb4(hb4 hb4Var) {
        this.f55538a = hb4Var;
    }

    @Override // com.google.android.gms.internal.ads.hb4, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f55538a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rb4) {
            return this.f55538a.equals(((rb4) obj).f55538a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f55538a.hashCode();
    }

    public final String toString() {
        return this.f55538a.toString().concat(".reverse()");
    }
}

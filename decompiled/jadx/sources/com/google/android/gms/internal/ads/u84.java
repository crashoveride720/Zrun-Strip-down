package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class u84 extends hb4 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator f57830a;

    public u84(Comparator comparator) {
        this.f57830a = comparator;
    }

    @Override // com.google.android.gms.internal.ads.hb4, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f57830a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u84) {
            return this.f57830a.equals(((u84) obj).f57830a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f57830a.hashCode();
    }

    public final String toString() {
        return this.f57830a.toString();
    }
}

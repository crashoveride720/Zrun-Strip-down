package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ga4 extends hb4 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator f48241a;

    public ga4(Comparator comparator) {
        this.f48241a = comparator;
    }

    @Override // com.google.android.gms.internal.ads.hb4, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Iterator it = ((Iterable) obj).iterator();
        Iterator it2 = ((Iterable) obj2).iterator();
        while (it.hasNext()) {
            if (!it2.hasNext()) {
                return 1;
            }
            int iCompare = this.f48241a.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it2.hasNext() ? -1 : 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ga4) {
            return this.f48241a.equals(((ga4) obj).f48241a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f48241a.hashCode() ^ 2075626741;
    }

    public final String toString() {
        return this.f48241a.toString().concat(".lexicographical()");
    }
}

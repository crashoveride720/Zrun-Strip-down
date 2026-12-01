package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j64 implements Serializable, i64 {

    /* JADX INFO: renamed from: a */
    public final List f50660a;

    @Override // com.google.android.gms.internal.ads.i64
    /* JADX INFO: renamed from: a */
    public final boolean mo48098a(Object obj) {
        int i10 = 0;
        while (true) {
            List list = this.f50660a;
            if (i10 >= list.size()) {
                return true;
            }
            if (!((i64) list.get(i10)).mo48098a(obj)) {
                return false;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j64) {
            return this.f50660a.equals(((j64) obj).f50660a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f50660a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        boolean z10 = true;
        for (Object obj : this.f50660a) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}

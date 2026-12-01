package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class f84 extends hb4 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final x54 f47423a;

    /* JADX INFO: renamed from: b */
    public final hb4 f47424b;

    public f84(x54 x54Var, hb4 hb4Var) {
        this.f47423a = x54Var;
        this.f47424b = hb4Var;
    }

    @Override // com.google.android.gms.internal.ads.hb4, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        x54 x54Var = this.f47423a;
        return this.f47424b.compare(x54Var.apply(obj), x54Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f84) {
            f84 f84Var = (f84) obj;
            if (this.f47423a.equals(f84Var.f47423a) && this.f47424b.equals(f84Var.f47424b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f47423a, this.f47424b);
    }

    public final String toString() {
        String string = this.f47424b.toString();
        int length = string.length();
        String string2 = this.f47423a.toString();
        StringBuilder sb2 = new StringBuilder(length + 12 + string2.length() + 1);
        sb2.append(string);
        sb2.append(".onResultOf(");
        sb2.append(string2);
        sb2.append(")");
        return sb2.toString();
    }
}

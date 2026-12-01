package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class oz5 {

    /* JADX INFO: renamed from: a */
    public final int f54144a;

    /* JADX INFO: renamed from: b */
    public final boolean f54145b;

    public oz5(int i10, boolean z10) {
        this.f54144a = i10;
        this.f54145b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oz5.class == obj.getClass()) {
            oz5 oz5Var = (oz5) obj;
            if (this.f54144a == oz5Var.f54144a && this.f54145b == oz5Var.f54145b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f54144a * 31) + (this.f54145b ? 1 : 0);
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class sr2 {

    /* JADX INFO: renamed from: c */
    public static final sr2 f56557c = new sr2(-1, -1);

    /* JADX INFO: renamed from: a */
    public final int f56558a;

    /* JADX INFO: renamed from: b */
    public final int f56559b;

    static {
        new sr2(0, 0);
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public sr2(int i10, int i11) {
        boolean z10 = false;
        if ((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0)) {
            z10 = true;
        }
        g64.m49630a(z10);
        this.f56558a = i10;
        this.f56559b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m55804a() {
        return this.f56558a;
    }

    /* JADX INFO: renamed from: b */
    public final int m55805b() {
        return this.f56559b;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof sr2) {
            sr2 sr2Var = (sr2) obj;
            if (this.f56558a == sr2Var.f56558a && this.f56559b == sr2Var.f56559b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f56558a;
        return ((i10 >>> 16) | (i10 << 16)) ^ this.f56559b;
    }

    public final String toString() {
        int i10 = this.f56558a;
        int length = String.valueOf(i10).length();
        int i11 = this.f56559b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(i11).length());
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        return sb2.toString();
    }
}

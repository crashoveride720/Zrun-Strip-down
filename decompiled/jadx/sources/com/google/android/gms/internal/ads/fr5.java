package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class fr5 {

    /* JADX INFO: renamed from: d */
    public static final fr5 f47713d = new dr5().m48339d();

    /* JADX INFO: renamed from: a */
    public final boolean f47714a;

    /* JADX INFO: renamed from: b */
    public final boolean f47715b;

    /* JADX INFO: renamed from: c */
    public final boolean f47716c;

    public /* synthetic */ fr5(dr5 dr5Var, byte[] bArr) {
        this.f47714a = dr5Var.m48340e();
        this.f47715b = dr5Var.m48341f();
        this.f47716c = dr5Var.m48342g();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fr5.class == obj.getClass()) {
            fr5 fr5Var = (fr5) obj;
            if (this.f47714a == fr5Var.f47714a && this.f47715b == fr5Var.f47715b && this.f47716c == fr5Var.f47716c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z10 = this.f47714a;
        boolean z11 = this.f47715b;
        return ((z10 ? 1 : 0) << 2) + (z11 ? 1 : 0) + (z11 ? 1 : 0) + (this.f47716c ? 1 : 0);
    }
}

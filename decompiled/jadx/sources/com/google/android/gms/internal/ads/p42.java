package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class p42 {

    /* JADX INFO: renamed from: a */
    public final Object f54208a;

    /* JADX INFO: renamed from: b */
    public er5 f54209b = new er5();

    /* JADX INFO: renamed from: c */
    public boolean f54210c;

    /* JADX INFO: renamed from: d */
    public boolean f54211d;

    public p42(Object obj) {
        this.f54208a = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m54107a(int i10, n22 n22Var) {
        if (this.f54211d) {
            return;
        }
        if (i10 != -1) {
            this.f54209b.m48822a(i10);
        }
        this.f54210c = true;
        n22Var.mo46321a(this.f54208a);
    }

    /* JADX INFO: renamed from: b */
    public final void m54108b(o32 o32Var) {
        if (this.f54211d || !this.f54210c) {
            return;
        }
        fs5 fs5VarM48824c = this.f54209b.m48824c();
        this.f54209b = new er5();
        this.f54210c = false;
        o32Var.mo48767a(this.f54208a, fs5VarM48824c);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m54109c(o32 o32Var) {
        this.f54211d = true;
        if (o32Var == null || !this.f54210c) {
            return;
        }
        this.f54210c = false;
        o32Var.mo48767a(this.f54208a, this.f54209b.m48824c());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p42.class != obj.getClass()) {
            return false;
        }
        return this.f54208a.equals(((p42) obj).f54208a);
    }

    public final int hashCode() {
        return this.f54208a.hashCode();
    }
}

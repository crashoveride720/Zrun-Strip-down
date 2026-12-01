package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rh5 implements bi5, lh5 {

    /* JADX INFO: renamed from: c */
    public static final Object f55626c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile bi5 f55627a;

    /* JADX INFO: renamed from: b */
    public volatile Object f55628b = f55626c;

    public rh5(bi5 bi5Var) {
        this.f55627a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static bi5 m55122a(bi5 bi5Var) {
        return bi5Var instanceof rh5 ? bi5Var : new rh5(bi5Var);
    }

    /* JADX INFO: renamed from: b */
    public static lh5 m55123b(bi5 bi5Var) {
        if (bi5Var instanceof lh5) {
            return (lh5) bi5Var;
        }
        bi5Var.getClass();
        return new rh5(bi5Var);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Object m55124c() {
        try {
            Object obj = this.f55628b;
            Object obj2 = f55626c;
            if (obj != obj2) {
                return obj;
            }
            Object objMo45900p = this.f55627a.mo45900p();
            Object obj3 = this.f55628b;
            if (obj3 != obj2 && obj3 != objMo45900p) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo45900p + ". This is likely due to a circular dependency.");
            }
            this.f55628b = objMo45900p;
            this.f55627a = null;
            return objMo45900p;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final Object mo45900p() {
        Object obj = this.f55628b;
        return obj == f55626c ? m55124c() : obj;
    }
}

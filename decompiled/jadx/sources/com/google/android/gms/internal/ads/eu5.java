package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class eu5 {

    /* JADX INFO: renamed from: a */
    public final xy0[] f47142a;

    /* JADX INFO: renamed from: b */
    public final su5 f47143b;

    /* JADX INFO: renamed from: c */
    public final d51 f47144c;

    public eu5(xy0... xy0VarArr) {
        su5 su5Var = new su5(100000L, 0.2f, 2000000L, 10, (short) 1024);
        d51 d51Var = new d51();
        xy0[] xy0VarArr2 = {su5Var, d51Var};
        this.f47142a = xy0VarArr2;
        System.arraycopy(xy0VarArr, 0, xy0VarArr2, 0, 0);
        this.f47143b = su5Var;
        this.f47144c = d51Var;
    }

    /* JADX INFO: renamed from: a */
    public final xy0[] m48872a() {
        return this.f47142a;
    }

    /* JADX INFO: renamed from: b */
    public final C8972fl m48873b(C8972fl c8972fl) {
        d51 d51Var = this.f47144c;
        d51Var.m48076f(c8972fl.f47644a);
        d51Var.m48077g(c8972fl.f47645b);
        return c8972fl;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m48874c(boolean z10) {
        this.f47143b.m55855m(z10);
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public final long m48875d(long j10) {
        d51 d51Var = this.f47144c;
        return d51Var.zzc() ? d51Var.m48078h(j10) : j10;
    }

    /* JADX INFO: renamed from: e */
    public final long m48876e() {
        return this.f47143b.m55856n();
    }
}

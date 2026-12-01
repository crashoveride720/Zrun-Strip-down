package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class xl5 {

    /* JADX INFO: renamed from: a */
    public boolean f59798a;

    /* JADX INFO: renamed from: b */
    public an5 f59799b;

    /* JADX INFO: renamed from: c */
    public int f59800c;

    /* JADX INFO: renamed from: d */
    public boolean f59801d;

    /* JADX INFO: renamed from: e */
    public int f59802e;

    public xl5(an5 an5Var) {
        this.f59799b = an5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m57896a(int i10) {
        this.f59798a = 1 == ((this.f59798a ? 1 : 0) | i10);
        this.f59800c += i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m57897b(an5 an5Var) {
        this.f59798a |= this.f59799b != an5Var;
        this.f59799b = an5Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m57898c(int i10) {
        if (this.f59801d && this.f59802e != 5) {
            g64.m49630a(i10 == 5);
            return;
        }
        this.f59798a = true;
        this.f59801d = true;
        this.f59802e = i10;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m57899d() {
        return this.f59798a;
    }
}

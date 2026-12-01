package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9454sj {

    /* JADX INFO: renamed from: a */
    public int f56475a = 2500;

    /* JADX INFO: renamed from: b */
    public int f56476b;

    public C9454sj(int i10, int i11, float f10) {
    }

    /* JADX INFO: renamed from: a */
    public final int m55726a() {
        return this.f56475a;
    }

    /* JADX INFO: renamed from: b */
    public final int m55727b() {
        return this.f56476b;
    }

    /* JADX INFO: renamed from: c */
    public final void m55728c(C9306ok c9306ok) throws C9306ok {
        int i10 = this.f56476b + 1;
        this.f56476b = i10;
        int i11 = this.f56475a;
        this.f56475a = i11 + i11;
        if (i10 > 1) {
            throw c9306ok;
        }
    }
}

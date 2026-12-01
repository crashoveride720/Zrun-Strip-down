package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class c55 implements tw4 {

    /* JADX INFO: renamed from: b */
    public ni5 f45137b;

    /* JADX INFO: renamed from: c */
    public String f45138c;

    /* JADX INFO: renamed from: f */
    public boolean f45141f;

    /* JADX INFO: renamed from: a */
    public final lg5 f45136a = new lg5();

    /* JADX INFO: renamed from: d */
    public int f45139d = 8000;

    /* JADX INFO: renamed from: e */
    public int f45140e = 8000;

    /* JADX INFO: renamed from: a */
    public final c55 m47636a(String str) {
        this.f45138c = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final c55 m47637b(int i10) {
        this.f45139d = i10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final c55 m47638c(int i10) {
        this.f45140e = i10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final c55 m47639d(boolean z10) {
        this.f45141f = true;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final c55 m47640e(ni5 ni5Var) {
        this.f45137b = ni5Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.tw4
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final i95 mo46011k() {
        i95 i95Var = new i95(this.f45138c, this.f45139d, this.f45140e, this.f45141f, false, this.f45136a, null, false, null);
        ni5 ni5Var = this.f45137b;
        if (ni5Var != null) {
            i95Var.mo46822a(ni5Var);
        }
        return i95Var;
    }
}

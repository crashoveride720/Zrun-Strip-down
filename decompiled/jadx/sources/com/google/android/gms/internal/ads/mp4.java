package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class mp4 implements ux4 {

    /* JADX INFO: renamed from: a */
    public final boolean f52782a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f52783b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    public int f52784c;

    /* JADX INFO: renamed from: d */
    public z15 f52785d;

    public mp4(boolean z10) {
        this.f52782a = z10;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: a */
    public final void mo46822a(ni5 ni5Var) {
        ni5Var.getClass();
        ArrayList arrayList = this.f52783b;
        if (arrayList.contains(ni5Var)) {
            return;
        }
        arrayList.add(ni5Var);
        this.f52784c++;
    }

    /* JADX INFO: renamed from: d */
    public final void m53061d(z15 z15Var) {
        for (int i10 = 0; i10 < this.f52784c; i10++) {
            ((ni5) this.f52783b.get(i10)).mo46627p(this, z15Var, this.f52782a);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m53062e(z15 z15Var) {
        this.f52785d = z15Var;
        for (int i10 = 0; i10 < this.f52784c; i10++) {
            ((ni5) this.f52783b.get(i10)).mo46626o(this, z15Var, this.f52782a);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m53063f(int i10) {
        z15 z15Var = this.f52785d;
        String str = m93.f52494a;
        for (int i11 = 0; i11 < this.f52784c; i11++) {
            ((ni5) this.f52783b.get(i11)).mo46624m(this, z15Var, this.f52782a, i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m53064g() {
        z15 z15Var = this.f52785d;
        String str = m93.f52494a;
        for (int i10 = 0; i10 < this.f52784c; i10++) {
            ((ni5) this.f52783b.get(i10)).mo46621h(this, z15Var, this.f52782a);
        }
        this.f52785d = null;
    }
}

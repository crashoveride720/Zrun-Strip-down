package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;
import p743y0.C20364b;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o84 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f53728a;

    /* JADX INFO: renamed from: b */
    public int f53729b;

    /* JADX INFO: renamed from: c */
    public int f53730c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s84 f53731d;

    public /* synthetic */ o84(s84 s84Var, byte[] bArr) {
        Objects.requireNonNull(s84Var);
        this.f53731d = s84Var;
        this.f53728a = s84Var.m55598y();
        this.f53729b = s84Var.m55586k();
        this.f53730c = -1;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo51710a(int i10);

    /* JADX INFO: renamed from: b */
    public final void m53758b() {
        if (this.f53731d.m55598y() == this.f53728a) {
            return;
        }
        C20364b.m96000a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53729b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        m53758b();
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f53729b;
        this.f53730c = i10;
        Object objMo51710a = mo51710a(i10);
        this.f53729b = this.f53731d.m55587l(this.f53729b);
        return objMo51710a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        m53758b();
        g64.m49638i(this.f53730c >= 0, "no calls to next() since the last call to remove()");
        this.f53728a += 32;
        int i10 = this.f53730c;
        s84 s84Var = this.f53731d;
        s84Var.remove(s84Var.m55595u(i10));
        this.f53729b--;
        this.f53730c = -1;
    }
}

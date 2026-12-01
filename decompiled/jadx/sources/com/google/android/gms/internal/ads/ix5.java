package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ix5 implements ky5 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f50123a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public final HashSet f50124b = new HashSet(1);

    /* JADX INFO: renamed from: c */
    public final ty5 f50125c = new ty5();

    /* JADX INFO: renamed from: d */
    public final dv5 f50126d = new dv5();

    /* JADX INFO: renamed from: e */
    public Looper f50127e;

    /* JADX INFO: renamed from: f */
    public AbstractC9653xv f50128f;

    /* JADX INFO: renamed from: g */
    public oq5 f50129g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8914e1 f50130h;

    /* JADX INFO: renamed from: A */
    public final InterfaceC8914e1 m50948A() {
        InterfaceC8914e1 interfaceC8914e1 = this.f50130h;
        interfaceC8914e1.getClass();
        return interfaceC8914e1;
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: b */
    public final void mo50949b(jy5 jy5Var) {
        ArrayList arrayList = this.f50123a;
        arrayList.remove(jy5Var);
        if (!arrayList.isEmpty()) {
            mo50952f(jy5Var);
            return;
        }
        this.f50127e = null;
        this.f50128f = null;
        this.f50129g = null;
        this.f50124b.clear();
        mo46749s();
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: c */
    public final void mo50950c(Handler handler, uy5 uy5Var) {
        this.f50125c.m56366b(handler, uy5Var);
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: e */
    public final void mo50951e(jy5 jy5Var, oq5 oq5Var, InterfaceC8914e1 interfaceC8914e1) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f50127e;
        boolean z10 = true;
        if (looper != null && looper != looperMyLooper) {
            z10 = false;
        }
        g64.m49630a(z10);
        this.f50129g = oq5Var;
        this.f50130h = interfaceC8914e1;
        AbstractC9653xv abstractC9653xv = this.f50128f;
        this.f50123a.add(jy5Var);
        if (this.f50127e == null) {
            this.f50127e = looperMyLooper;
            this.f50124b.add(jy5Var);
            mo46747p(interfaceC8914e1.mo48471i());
        } else if (abstractC9653xv != null) {
            mo50953h(jy5Var);
            jy5Var.mo51546a(this, abstractC9653xv);
        }
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: f */
    public final void mo50952f(jy5 jy5Var) {
        HashSet hashSet = this.f50124b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(jy5Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        mo50958q();
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: h */
    public final void mo50953h(jy5 jy5Var) {
        this.f50127e.getClass();
        HashSet hashSet = this.f50124b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(jy5Var);
        if (zIsEmpty) {
            mo50957o();
        }
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: i */
    public final void mo50954i(uy5 uy5Var) {
        this.f50125c.m56367c(uy5Var);
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: k */
    public final void mo50955k(ev5 ev5Var) {
        this.f50126d.m48398c(ev5Var);
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: n */
    public final void mo50956n(Handler handler, ev5 ev5Var) {
        this.f50126d.m48397b(handler, ev5Var);
    }

    /* JADX INFO: renamed from: o */
    public void mo50957o() {
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo46747p(ni5 ni5Var);

    /* JADX INFO: renamed from: q */
    public void mo50958q() {
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo46749s();

    /* JADX INFO: renamed from: t */
    public final void m50959t(AbstractC9653xv abstractC9653xv) {
        this.f50128f = abstractC9653xv;
        ArrayList arrayList = this.f50123a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((jy5) arrayList.get(i10)).mo51546a(this, abstractC9653xv);
        }
    }

    /* JADX INFO: renamed from: u */
    public final ty5 m50960u(iy5 iy5Var) {
        return this.f50125c.m56365a(0, iy5Var);
    }

    /* JADX INFO: renamed from: v */
    public final ty5 m50961v(int i10, iy5 iy5Var) {
        return this.f50125c.m56365a(0, iy5Var);
    }

    /* JADX INFO: renamed from: w */
    public final dv5 m50962w(iy5 iy5Var) {
        return this.f50126d.m48396a(0, iy5Var);
    }

    /* JADX INFO: renamed from: x */
    public final dv5 m50963x(int i10, iy5 iy5Var) {
        return this.f50126d.m48396a(0, iy5Var);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m50964y() {
        return !this.f50124b.isEmpty();
    }

    /* JADX INFO: renamed from: z */
    public final oq5 m50965z() {
        oq5 oq5Var = this.f50129g;
        oq5Var.getClass();
        return oq5Var;
    }
}

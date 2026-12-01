package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class px5 extends ix5 {

    /* JADX INFO: renamed from: i */
    public final HashMap f54698i = new HashMap();

    /* JADX INFO: renamed from: j */
    public Handler f54699j;

    /* JADX INFO: renamed from: B */
    public abstract void mo46741B(Object obj, ky5 ky5Var, AbstractC9653xv abstractC9653xv);

    /* JADX INFO: renamed from: C */
    public final void m54479C(final Object obj, ky5 ky5Var) {
        HashMap map = this.f54698i;
        g64.m49630a(!map.containsKey(obj));
        jy5 jy5Var = new jy5() { // from class: com.google.android.gms.internal.ads.lx5
            @Override // com.google.android.gms.internal.ads.jy5
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo51546a(ky5 ky5Var2, AbstractC9653xv abstractC9653xv) {
                this.f52329a.mo46741B(obj, ky5Var2, abstractC9653xv);
            }
        };
        mx5 mx5Var = new mx5(this, obj);
        map.put(obj, new nx5(ky5Var, jy5Var, mx5Var));
        Handler handler = this.f54699j;
        handler.getClass();
        ky5Var.mo50950c(handler, mx5Var);
        Handler handler2 = this.f54699j;
        handler2.getClass();
        ky5Var.mo50956n(handler2, mx5Var);
        ky5Var.mo50951e(jy5Var, m50965z(), m50948A());
        if (m50964y()) {
            return;
        }
        ky5Var.mo50952f(jy5Var);
    }

    /* JADX INFO: renamed from: E */
    public int mo54071E(Object obj, int i10) {
        return 0;
    }

    /* JADX INFO: renamed from: F */
    public abstract iy5 mo46742F(Object obj, iy5 iy5Var);

    /* JADX INFO: renamed from: G */
    public long mo54072G(Object obj, long j10, iy5 iy5Var) {
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: m */
    public void mo46746m() throws IOException {
        Iterator it = this.f54698i.values().iterator();
        while (it.hasNext()) {
            ((nx5) it.next()).f53571a.mo46746m();
        }
    }

    @Override // com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: o */
    public final void mo50957o() {
        for (nx5 nx5Var : this.f54698i.values()) {
            nx5Var.f53571a.mo50953h(nx5Var.f53572b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: p */
    public void mo46747p(ni5 ni5Var) {
        this.f54699j = m93.m52683D(null);
    }

    @Override // com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: q */
    public final void mo50958q() {
        for (nx5 nx5Var : this.f54698i.values()) {
            nx5Var.f53571a.mo50952f(nx5Var.f53572b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: s */
    public void mo46749s() {
        HashMap map = this.f54698i;
        for (nx5 nx5Var : map.values()) {
            ky5 ky5Var = nx5Var.f53571a;
            ky5Var.mo50949b(nx5Var.f53572b);
            mx5 mx5Var = nx5Var.f53573c;
            ky5Var.mo50954i(mx5Var);
            ky5Var.mo50955k(mx5Var);
        }
        map.clear();
    }
}

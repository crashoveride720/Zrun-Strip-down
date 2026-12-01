package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ym5 {

    /* JADX INFO: renamed from: a */
    public final oq5 f60357a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8914e1 f60358b;

    /* JADX INFO: renamed from: f */
    public final xm5 f60362f;

    /* JADX INFO: renamed from: i */
    public final un5 f60365i;

    /* JADX INFO: renamed from: j */
    public final m12 f60366j;

    /* JADX INFO: renamed from: k */
    public boolean f60367k;

    /* JADX INFO: renamed from: l */
    public g06 f60368l = new g06(0);

    /* JADX INFO: renamed from: d */
    public final IdentityHashMap f60360d = new IdentityHashMap();

    /* JADX INFO: renamed from: e */
    public final Map f60361e = new HashMap();

    /* JADX INFO: renamed from: c */
    public final List f60359c = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final HashMap f60363g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final Set f60364h = new HashSet();

    public ym5(xm5 xm5Var, un5 un5Var, m12 m12Var, oq5 oq5Var, InterfaceC8914e1 interfaceC8914e1) {
        this.f60357a = oq5Var;
        this.f60358b = interfaceC8914e1;
        this.f60362f = xm5Var;
        this.f60365i = un5Var;
        this.f60366j = m12Var;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9653xv m58292a(int i10, int i11, List list) {
        g64.m49630a(i10 >= 0 && i10 <= i11 && i11 <= m58294c());
        g64.m49630a(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((vm5) this.f60359c.get(i12)).f58648a.mo46744j((C9332p9) list.get(i12 - i10));
        }
        return m58299h();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m58293b() {
        return this.f60367k;
    }

    /* JADX INFO: renamed from: c */
    public final int m58294c() {
        return this.f60359c.size();
    }

    /* JADX INFO: renamed from: d */
    public final void m58295d() {
        g64.m49637h(!this.f60367k);
        int i10 = 0;
        while (true) {
            List list = this.f60359c;
            if (i10 >= list.size()) {
                this.f60367k = true;
                return;
            }
            vm5 vm5Var = (vm5) list.get(i10);
            m58313v(vm5Var);
            this.f60364h.add(vm5Var);
            i10++;
        }
    }

    /* JADX INFO: renamed from: e */
    public final gy5 m58296e(iy5 iy5Var, InterfaceC9659y0 interfaceC9659y0, long j10) {
        int i10 = gn5.f48426k;
        Pair pair = (Pair) iy5Var.f50140a;
        Object obj = pair.first;
        iy5 iy5VarM50981a = iy5Var.m50981a(pair.second);
        vm5 vm5Var = (vm5) this.f60361e.get(obj);
        vm5Var.getClass();
        this.f60364h.add(vm5Var);
        um5 um5Var = (um5) this.f60363g.get(vm5Var);
        if (um5Var != null) {
            um5Var.f58017a.mo50953h(um5Var.f58018b);
        }
        vm5Var.f58650c.add(iy5VarM50981a);
        ay5 ay5VarM48442L = vm5Var.f58648a.mo46745l(iy5VarM50981a, interfaceC9659y0, j10);
        this.f60360d.put(ay5VarM48442L, vm5Var);
        m58309r();
        return ay5VarM48442L;
    }

    /* JADX INFO: renamed from: f */
    public final void m58297f(gy5 gy5Var) {
        IdentityHashMap identityHashMap = this.f60360d;
        vm5 vm5Var = (vm5) identityHashMap.remove(gy5Var);
        vm5Var.getClass();
        vm5Var.f58648a.mo46743a(gy5Var);
        vm5Var.f58650c.remove(((ay5) gy5Var).f43108a);
        if (!identityHashMap.isEmpty()) {
            m58309r();
        }
        m58314w(vm5Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m58298g() {
        for (um5 um5Var : this.f60363g.values()) {
            try {
                um5Var.f58017a.mo50949b(um5Var.f58018b);
            } catch (RuntimeException e10) {
                t82.m56038f("MediaSourceList", "Failed to release child source.", e10);
            }
            ky5 ky5Var = um5Var.f58017a;
            tm5 tm5Var = um5Var.f58019c;
            ky5Var.mo50954i(tm5Var);
            ky5Var.mo50955k(tm5Var);
        }
        this.f60363g.clear();
        this.f60364h.clear();
        this.f60367k = false;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC9653xv m58299h() {
        List list = this.f60359c;
        if (list.isEmpty()) {
            return AbstractC9653xv.f59903a;
        }
        int iMo47985a = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            vm5 vm5Var = (vm5) list.get(i10);
            vm5Var.f58651d = iMo47985a;
            iMo47985a += vm5Var.f58648a.m48441K().mo47985a();
        }
        return new gn5(list, this.f60368l);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m58300i(ky5 ky5Var, AbstractC9653xv abstractC9653xv) {
        this.f60362f.mo47123g();
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ un5 m58301j() {
        return this.f60365i;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m12 m58302k() {
        return this.f60366j;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC9653xv m58303l(List list, g06 g06Var) {
        List list2 = this.f60359c;
        m58311t(0, list2.size());
        return m58304m(list2.size(), list, g06Var);
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC9653xv m58304m(int i10, List list, g06 g06Var) {
        if (!list.isEmpty()) {
            this.f60368l = g06Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                vm5 vm5Var = (vm5) list.get(i11 - i10);
                if (i11 > 0) {
                    vm5 vm5Var2 = (vm5) this.f60359c.get(i11 - 1);
                    vm5Var.m57024a(vm5Var2.f58651d + vm5Var2.f58648a.m48441K().mo47985a());
                } else {
                    vm5Var.m57024a(0);
                }
                m58312u(i11, vm5Var.f58648a.m48441K().mo47985a());
                this.f60359c.add(i11, vm5Var);
                this.f60361e.put(vm5Var.f58649b, vm5Var);
                if (this.f60367k) {
                    m58313v(vm5Var);
                    if (this.f60360d.isEmpty()) {
                        this.f60364h.add(vm5Var);
                    } else {
                        m58310s(vm5Var);
                    }
                }
            }
        }
        return m58299h();
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC9653xv m58305n(int i10, int i11, g06 g06Var) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11 && i11 <= m58294c()) {
            z10 = true;
        }
        g64.m49630a(z10);
        this.f60368l = g06Var;
        m58311t(i10, i11);
        return m58299h();
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC9653xv m58306o(int i10, int i11, int i12, g06 g06Var) {
        g64.m49630a(m58294c() >= 0);
        this.f60368l = null;
        return m58299h();
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC9653xv m58307p(g06 g06Var) {
        int iM58294c = m58294c();
        if (g06Var.m49531a() != iM58294c) {
            g06Var = g06Var.m49537g().m49536f(0, iM58294c);
        }
        this.f60368l = g06Var;
        return m58299h();
    }

    /* JADX INFO: renamed from: q */
    public final g06 m58308q() {
        return this.f60368l;
    }

    /* JADX INFO: renamed from: r */
    public final void m58309r() {
        Iterator it = this.f60364h.iterator();
        while (it.hasNext()) {
            vm5 vm5Var = (vm5) it.next();
            if (vm5Var.f58650c.isEmpty()) {
                m58310s(vm5Var);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m58310s(vm5 vm5Var) {
        um5 um5Var = (um5) this.f60363g.get(vm5Var);
        if (um5Var != null) {
            um5Var.f58017a.mo50952f(um5Var.f58018b);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m58311t(int i10, int i11) {
        while (true) {
            i11--;
            if (i11 < i10) {
                return;
            }
            vm5 vm5Var = (vm5) this.f60359c.remove(i11);
            this.f60361e.remove(vm5Var.f58649b);
            m58312u(i11, -vm5Var.f58648a.m48441K().mo47985a());
            vm5Var.f58652e = true;
            if (this.f60367k) {
                m58314w(vm5Var);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m58312u(int i10, int i11) {
        while (true) {
            List list = this.f60359c;
            if (i10 >= list.size()) {
                return;
            }
            ((vm5) list.get(i10)).f58651d += i11;
            i10++;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m58313v(vm5 vm5Var) {
        dy5 dy5Var = vm5Var.f58648a;
        jy5 jy5Var = new jy5() { // from class: com.google.android.gms.internal.ads.wm5
            @Override // com.google.android.gms.internal.ads.jy5
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo51546a(ky5 ky5Var, AbstractC9653xv abstractC9653xv) {
                this.f59175a.m58300i(ky5Var, abstractC9653xv);
            }
        };
        tm5 tm5Var = new tm5(this, vm5Var);
        this.f60363g.put(vm5Var, new um5(dy5Var, jy5Var, tm5Var));
        dy5Var.mo50950c(new Handler(m93.m52685F(), null), tm5Var);
        dy5Var.mo50956n(new Handler(m93.m52685F(), null), tm5Var);
        dy5Var.mo50951e(jy5Var, this.f60357a, this.f60358b);
    }

    /* JADX INFO: renamed from: w */
    public final void m58314w(vm5 vm5Var) {
        if (vm5Var.f58652e && vm5Var.f58650c.isEmpty()) {
            um5 um5Var = (um5) this.f60363g.remove(vm5Var);
            um5Var.getClass();
            ky5 ky5Var = um5Var.f58017a;
            ky5Var.mo50949b(um5Var.f58018b);
            tm5 tm5Var = um5Var.f58019c;
            ky5Var.mo50954i(tm5Var);
            ky5Var.mo50955k(tm5Var);
            this.f60364h.remove(vm5Var);
        }
    }
}

package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ci2 {

    /* JADX INFO: renamed from: c */
    public final gg4 f45346c;

    /* JADX INFO: renamed from: f */
    public ti2 f45349f;

    /* JADX INFO: renamed from: h */
    public final String f45351h;

    /* JADX INFO: renamed from: i */
    public final int f45352i;

    /* JADX INFO: renamed from: j */
    public final si2 f45353j;

    /* JADX INFO: renamed from: k */
    public z43 f45354k;

    /* JADX INFO: renamed from: a */
    public final Map f45344a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List f45345b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final List f45347d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final Set f45348e = new HashSet();

    /* JADX INFO: renamed from: g */
    public int f45350g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l */
    public boolean f45355l = false;

    public ci2(l53 l53Var, si2 si2Var, gg4 gg4Var) {
        this.f45352i = l53Var.f51866b.f51171b.f45133r;
        this.f45353j = si2Var;
        this.f45346c = gg4Var;
        this.f45351h = zi2.m58703c(l53Var);
        List list = l53Var.f51866b.f51170a;
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f45344a.put((z43) list.get(i10), Integer.valueOf(i10));
        }
        this.f45345b.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized z43 m47793a() {
        try {
            if (m47797e()) {
                int i10 = 0;
                while (true) {
                    List list = this.f45345b;
                    if (i10 >= list.size()) {
                        break;
                    }
                    z43 z43Var = (z43) list.get(i10);
                    String str = z43Var.f60780t0;
                    Set set = this.f45348e;
                    if (!set.contains(str)) {
                        if (z43Var.f60784v0) {
                            this.f45355l = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            set.add(str);
                        }
                        this.f45347d.add(z43Var);
                        return (z43) list.remove(i10);
                    }
                    i10++;
                }
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m47794b(ti2 ti2Var, z43 z43Var) {
        this.f45355l = false;
        this.f45347d.remove(z43Var);
        if (m47796d()) {
            ti2Var.mo49144M0();
            return;
        }
        Integer num = (Integer) this.f45344a.get(z43Var);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (iIntValue > this.f45350g) {
            this.f45353j.m55706f(z43Var);
            return;
        }
        if (this.f45349f != null) {
            this.f45353j.m55706f(this.f45354k);
        }
        this.f45350g = iIntValue;
        this.f45349f = ti2Var;
        this.f45354k = z43Var;
        if (m47800h()) {
            return;
        }
        m47801i();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m47795c(Throwable th2, z43 z43Var) {
        this.f45355l = false;
        this.f45347d.remove(z43Var);
        this.f45348e.remove(z43Var.f60780t0);
        if (m47796d() || m47800h()) {
            return;
        }
        m47801i();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m47796d() {
        return this.f45346c.isDone();
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m47797e() {
        if (this.f45355l) {
            return false;
        }
        List list = this.f45345b;
        if (!list.isEmpty() && ((z43) list.get(0)).f60784v0 && !this.f45347d.isEmpty()) {
            return false;
        }
        if (!m47796d()) {
            List list2 = this.f45347d;
            if (list2.size() < this.f45352i && m47798f(false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m47798f(boolean z10) {
        try {
            for (z43 z43Var : this.f45345b) {
                Integer num = (Integer) this.f45344a.get(z43Var);
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (z10 || !this.f45348e.contains(z43Var.f60780t0)) {
                    int i10 = this.f45350g;
                    if (iIntValue < i10) {
                        return true;
                    }
                    if (iIntValue > i10) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m47799g() {
        try {
            Iterator it = this.f45347d.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) this.f45344a.get((z43) it.next());
                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.f45350g) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m47800h() {
        return m47798f(true) || m47799g();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m47801i() {
        this.f45353j.m55704d(this.f45354k);
        ti2 ti2Var = this.f45349f;
        gg4 gg4Var = this.f45346c;
        if (ti2Var != null) {
            gg4Var.mo49719k(ti2Var);
        } else {
            gg4Var.mo49720l(new wi2(3, this.f45351h));
        }
    }
}

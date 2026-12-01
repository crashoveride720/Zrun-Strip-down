package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes4.dex */
public abstract class xi5 extends AbstractC9653xv {

    /* JADX INFO: renamed from: b */
    public final int f59750b;

    /* JADX INFO: renamed from: c */
    public final g06 f59751c;

    public xi5(boolean z10, g06 g06Var) {
        this.f59751c = g06Var;
        this.f59750b = g06Var.m49531a();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: b */
    public final C9615wu mo47403b(int i10, C9615wu c9615wu, long j10) {
        int iMo49802q = mo49802q(i10);
        int iMo49806u = mo49806u(iMo49802q);
        int iMo49805t = mo49805t(iMo49802q);
        mo49804s(iMo49802q).mo47403b(i10 - iMo49806u, c9615wu, j10);
        Object objMo49807v = mo49807v(iMo49802q);
        if (!C9615wu.f59351o.equals(c9615wu.f59353a)) {
            objMo49807v = Pair.create(objMo49807v, c9615wu.f59353a);
        }
        c9615wu.f59353a = objMo49807v;
        c9615wu.f59365m += iMo49805t;
        c9615wu.f59366n += iMo49805t;
        return c9615wu;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: d */
    public final C9539ut mo47404d(int i10, C9539ut c9539ut, boolean z10) {
        int iMo49801p = mo49801p(i10);
        int iMo49806u = mo49806u(iMo49801p);
        mo49804s(iMo49801p).mo47404d(i10 - mo49805t(iMo49801p), c9539ut, z10);
        c9539ut.f58076c += iMo49806u;
        if (z10) {
            Object objMo49807v = mo49807v(iMo49801p);
            Object obj = c9539ut.f58075b;
            obj.getClass();
            c9539ut.f58075b = Pair.create(objMo49807v, obj);
        }
        return c9539ut;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: e */
    public final int mo47405e(Object obj) {
        int iMo47405e;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            int iMo49803r = mo49803r(obj2);
            if (iMo49803r != -1 && (iMo47405e = mo49804s(iMo49803r).mo47405e(obj3)) != -1) {
                return mo49805t(iMo49803r) + iMo47405e;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: f */
    public final Object mo47406f(int i10) {
        int iMo49801p = mo49801p(i10);
        return Pair.create(mo49807v(iMo49801p), mo49804s(iMo49801p).mo47406f(i10 - mo49805t(iMo49801p)));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: h */
    public final int mo57190h(int i10, int i11, boolean z10) {
        int iMo49802q = mo49802q(i10);
        int iMo49806u = mo49806u(iMo49802q);
        int iMo57190h = mo49804s(iMo49802q).mo57190h(i10 - iMo49806u, i11 == 2 ? 0 : i11, z10);
        if (iMo57190h != -1) {
            return iMo49806u + iMo57190h;
        }
        int iM57869w = m57869w(iMo49802q, z10);
        while (iM57869w != -1 && mo49804s(iM57869w).m57992g()) {
            iM57869w = m57869w(iM57869w, z10);
        }
        if (iM57869w != -1) {
            return mo49806u(iM57869w) + mo49804s(iM57869w).mo57193k(z10);
        }
        if (i11 == 2) {
            return mo57193k(z10);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: i */
    public final int mo57191i(int i10, int i11, boolean z10) {
        int iMo49802q = mo49802q(i10);
        int iMo49806u = mo49806u(iMo49802q);
        int iMo57191i = mo49804s(iMo49802q).mo57191i(i10 - iMo49806u, 0, false);
        if (iMo57191i != -1) {
            return iMo49806u + iMo57191i;
        }
        int iM57870x = m57870x(iMo49802q, false);
        while (iM57870x != -1 && mo49804s(iM57870x).m57992g()) {
            iM57870x = m57870x(iM57870x, false);
        }
        if (iM57870x != -1) {
            return mo49806u(iM57870x) + mo49804s(iM57870x).mo57192j(false);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: j */
    public final int mo57192j(boolean z10) {
        int i10 = this.f59750b;
        if (i10 != 0) {
            int iM49534d = z10 ? this.f59751c.m49534d() : i10 - 1;
            while (mo49804s(iM49534d).m57992g()) {
                iM49534d = m57870x(iM49534d, z10);
                if (iM49534d == -1) {
                }
            }
            return mo49806u(iM49534d) + mo49804s(iM49534d).mo57192j(z10);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: k */
    public final int mo57193k(boolean z10) {
        if (this.f59750b != 0) {
            int iM49535e = z10 ? this.f59751c.m49535e() : 0;
            while (mo49804s(iM49535e).m57992g()) {
                iM49535e = m57869w(iM49535e, z10);
                if (iM49535e == -1) {
                }
            }
            return mo49806u(iM49535e) + mo49804s(iM49535e).mo57193k(z10);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: o */
    public final C9539ut mo57868o(Object obj, C9539ut c9539ut) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iMo49803r = mo49803r(obj2);
        int iMo49806u = mo49806u(iMo49803r);
        mo49804s(iMo49803r).mo57868o(obj3, c9539ut);
        c9539ut.f58076c += iMo49806u;
        c9539ut.f58075b = obj;
        return c9539ut;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo49801p(int i10);

    /* JADX INFO: renamed from: q */
    public abstract int mo49802q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract int mo49803r(Object obj);

    /* JADX INFO: renamed from: s */
    public abstract AbstractC9653xv mo49804s(int i10);

    /* JADX INFO: renamed from: t */
    public abstract int mo49805t(int i10);

    /* JADX INFO: renamed from: u */
    public abstract int mo49806u(int i10);

    /* JADX INFO: renamed from: v */
    public abstract Object mo49807v(int i10);

    /* JADX INFO: renamed from: w */
    public final int m57869w(int i10, boolean z10) {
        if (z10) {
            return this.f59751c.m49532b(i10);
        }
        if (i10 >= this.f59750b - 1) {
            return -1;
        }
        return i10 + 1;
    }

    /* JADX INFO: renamed from: x */
    public final int m57870x(int i10, boolean z10) {
        if (z10) {
            return this.f59751c.m49533c(i10);
        }
        if (i10 <= 0) {
            return -1;
        }
        return i10 - 1;
    }
}

package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class mm5 {

    /* JADX INFO: renamed from: c */
    public final un5 f52739c;

    /* JADX INFO: renamed from: d */
    public final m12 f52740d;

    /* JADX INFO: renamed from: e */
    public long f52741e;

    /* JADX INFO: renamed from: f */
    public int f52742f;

    /* JADX INFO: renamed from: g */
    public boolean f52743g;

    /* JADX INFO: renamed from: h */
    public wj5 f52744h;

    /* JADX INFO: renamed from: i */
    public jm5 f52745i;

    /* JADX INFO: renamed from: l */
    public jm5 f52748l;

    /* JADX INFO: renamed from: m */
    public jm5 f52749m;

    /* JADX INFO: renamed from: n */
    public int f52750n;

    /* JADX INFO: renamed from: o */
    public Object f52751o;

    /* JADX INFO: renamed from: p */
    public long f52752p;

    /* JADX INFO: renamed from: r */
    public final tl5 f52754r;

    /* JADX INFO: renamed from: a */
    public final C9539ut f52737a = new C9539ut();

    /* JADX INFO: renamed from: b */
    public final C9615wu f52738b = new C9615wu();

    /* JADX INFO: renamed from: q */
    public List f52753q = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final jm5[] f52746j = new jm5[2];

    /* JADX INFO: renamed from: k */
    public final jm5[] f52747k = new jm5[2];

    public mm5(un5 un5Var, m12 m12Var, tl5 tl5Var, wj5 wj5Var, int i10) {
        this.f52739c = un5Var;
        this.f52740d = m12Var;
        this.f52754r = tl5Var;
        this.f52744h = wj5Var;
    }

    /* JADX INFO: renamed from: d */
    public static iy5 m52935d(AbstractC9653xv abstractC9653xv, Object obj, long j10, long j11, C9615wu c9615wu, C9539ut c9539ut) {
        abstractC9653xv.mo57868o(obj, c9539ut);
        abstractC9653xv.mo47403b(c9539ut.f58076c, c9615wu, 0L);
        abstractC9653xv.mo47405e(obj);
        c9539ut.m56694b();
        abstractC9653xv.mo57868o(obj, c9539ut);
        int iM56697e = c9539ut.m56697e(j10);
        return iM56697e == -1 ? new iy5(obj, j11, c9539ut.m56698f(j10)) : new iy5(obj, iM56697e, c9539ut.m56696d(iM56697e), j11);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m52936p(AbstractC9653xv abstractC9653xv, int i10, long j10, C9615wu c9615wu) {
        if (j10 == -9223372036854775807L) {
            abstractC9653xv.mo47403b(i10, c9615wu, 0L);
            if (c9615wu.f59360h && !c9615wu.f59362j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m52937q(jm5[] jm5VarArr, long[] jArr, jm5 jm5Var, long j10) {
        for (int i10 = 0; i10 < 2; i10++) {
            jm5 jm5Var2 = jm5VarArr[i10];
            if (jm5Var2 != null) {
                for (jm5 jm5VarM51426p = jm5Var.m51426p(); jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
                    if (jm5VarM51426p.equals(jm5Var2)) {
                        return true;
                    }
                }
                if (jm5Var2.equals(jm5Var)) {
                    long j11 = jArr[i10];
                    if (j11 == Long.MIN_VALUE || j11 >= j10) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m52938r(iy5 iy5Var) {
        return !iy5Var.m50982b() && iy5Var.f50144e == -1;
    }

    /* JADX INFO: renamed from: A */
    public final jm5 m52939A(km5 km5Var) {
        jm5 jm5VarM56173a;
        jm5 jm5Var = this.f52748l;
        long jM51411a = jm5Var == null ? 1000000000000L : (jm5Var.m51411a() + jm5Var.f50906g.f51488e) - km5Var.f51485b;
        int i10 = 0;
        while (true) {
            if (i10 >= this.f52753q.size()) {
                jm5VarM56173a = null;
                break;
            }
            km5 km5Var2 = ((jm5) this.f52753q.get(i10)).f50906g;
            long j10 = km5Var2.f51488e;
            long j11 = km5Var.f51488e;
            if ((j10 == -9223372036854775807L || j10 == j11) && km5Var2.f51485b == km5Var.f51485b && km5Var2.f51484a.equals(km5Var.f51484a)) {
                jm5VarM56173a = (jm5) this.f52753q.remove(i10);
                break;
            }
            i10++;
        }
        if (jm5VarM56173a == null) {
            jm5VarM56173a = this.f52754r.m56173a(km5Var, jM51411a);
        } else {
            jm5VarM56173a.f50906g = km5Var;
            jm5VarM56173a.m51412b(jM51411a);
        }
        jm5 jm5Var2 = this.f52748l;
        if (jm5Var2 != null) {
            jm5Var2.m51425o(jm5VarM56173a);
        } else {
            this.f52745i = jm5VarM56173a;
            Arrays.fill(this.f52746j, jm5VarM56173a);
            Arrays.fill(this.f52747k, jm5VarM56173a);
        }
        this.f52751o = null;
        this.f52748l = jm5VarM56173a;
        this.f52750n++;
        m52960e();
        return jm5VarM56173a;
    }

    /* JADX INFO: renamed from: B */
    public final void m52940B() {
        if (this.f52753q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f52753q.size(); i10++) {
            ((jm5) this.f52753q.get(i10)).m51424n();
        }
        this.f52753q = arrayList;
        this.f52749m = null;
        m52953O();
    }

    /* JADX INFO: renamed from: C */
    public final jm5 m52941C() {
        return this.f52748l;
    }

    /* JADX INFO: renamed from: D */
    public final jm5 m52942D() {
        return this.f52749m;
    }

    /* JADX INFO: renamed from: E */
    public final jm5 m52943E() {
        return this.f52745i;
    }

    /* JADX INFO: renamed from: F */
    public final jm5 m52944F(int i10) {
        return this.f52746j[i10];
    }

    /* JADX INFO: renamed from: G */
    public final jm5 m52945G() {
        for (jm5 jm5VarM51426p = this.f52745i; jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
            jm5[] jm5VarArr = this.f52746j;
            for (int i10 = 0; i10 < 2; i10++) {
                if (jm5VarM51426p.equals(jm5VarArr[i10])) {
                    return jm5VarM51426p;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public final jm5 m52946H() {
        Object[] objArr = this.f52746j;
        jm5 jm5Var = objArr[0];
        for (jm5 jm5VarM51426p = this.f52745i; jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (jm5VarM51426p.equals(objArr[i10])) {
                    jm5Var = jm5VarM51426p;
                    break;
                }
            }
        }
        return jm5Var;
    }

    /* JADX INFO: renamed from: I */
    public final jm5 m52947I(int i10) {
        return this.f52747k[i10];
    }

    /* JADX INFO: renamed from: J */
    public final jm5 m52948J() {
        for (jm5 jm5VarM51426p = this.f52745i; jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
            jm5[] jm5VarArr = this.f52747k;
            for (int i10 = 0; i10 < 2; i10++) {
                if (jm5VarM51426p.equals(jm5VarArr[i10])) {
                    return jm5VarM51426p;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final jm5 m52949K() {
        int i10 = 0;
        while (true) {
            jm5[] jm5VarArr = this.f52746j;
            if (i10 >= 2) {
                jm5 jm5Var = jm5VarArr[0];
                jm5Var.getClass();
                return jm5Var;
            }
            jm5[] jm5VarArr2 = this.f52747k;
            if (Objects.equals(jm5VarArr2[i10], jm5VarArr[i10])) {
                jm5 jm5Var2 = jm5VarArr[i10];
                jm5Var2.getClass();
                jm5VarArr2[i10] = jm5Var2.m51426p();
            }
            jm5 jm5Var3 = jm5VarArr[i10];
            jm5Var3.getClass();
            jm5VarArr[i10] = jm5Var3.m51426p();
            m52960e();
            jm5VarArr[i10].getClass();
            i10++;
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m52950L() {
        int i10 = 0;
        while (true) {
            jm5[] jm5VarArr = this.f52747k;
            if (i10 >= 2) {
                return;
            }
            jm5 jm5Var = jm5VarArr[i10];
            jm5Var.getClass();
            jm5VarArr[i10] = jm5Var.m51426p();
            m52960e();
            i10++;
        }
    }

    /* JADX INFO: renamed from: M */
    public final jm5 m52951M() {
        jm5 jm5Var;
        jm5 jm5Var2;
        if (this.f52745i == null) {
            return null;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            jm5[] jm5VarArr = this.f52746j;
            jm5Var = this.f52745i;
            if (i11 >= 2) {
                break;
            }
            if (jm5Var.equals(jm5VarArr[i11])) {
                jm5VarArr[i11] = this.f52745i.m51426p();
            }
            i11++;
        }
        jm5Var.getClass();
        while (true) {
            jm5[] jm5VarArr2 = this.f52747k;
            jm5Var2 = this.f52745i;
            if (i10 >= 2) {
                break;
            }
            if (jm5Var2.equals(jm5VarArr2[i10])) {
                jm5VarArr2[i10] = this.f52745i.m51426p();
            }
            i10++;
        }
        jm5Var2.getClass();
        jm5Var2.m51424n();
        int i12 = this.f52750n - 1;
        this.f52750n = i12;
        if (i12 == 0) {
            this.f52748l = null;
            jm5 jm5Var3 = this.f52745i;
            this.f52751o = jm5Var3.f50901b;
            this.f52752p = jm5Var3.f50906g.f51484a.f50143d;
        }
        this.f52745i = this.f52745i.m51426p();
        m52960e();
        return this.f52745i;
    }

    /* JADX INFO: renamed from: N */
    public final int m52952N(jm5 jm5Var) {
        jm5[] jm5VarArr;
        jm5Var.getClass();
        if (jm5Var.equals(this.f52748l)) {
            return 0;
        }
        this.f52748l = jm5Var;
        int i10 = 0;
        while (jm5Var.m51426p() != null) {
            jm5Var = jm5Var.m51426p();
            jm5Var.getClass();
            int i11 = 0;
            while (true) {
                jm5VarArr = this.f52746j;
                if (i11 >= 2) {
                    break;
                }
                if (jm5Var.equals(jm5VarArr[i11])) {
                    jm5 jm5Var2 = this.f52745i;
                    jm5VarArr[i11] = jm5Var2;
                    this.f52747k[i11] = jm5Var2;
                    i10 = 3;
                }
                i11++;
            }
            int i12 = 0;
            while (true) {
                jm5[] jm5VarArr2 = this.f52747k;
                if (i12 < 2) {
                    if (jm5Var.equals(jm5VarArr2[i12])) {
                        jm5VarArr2[i12] = jm5VarArr[i12];
                        i10 |= 2;
                    }
                    i12++;
                }
            }
            jm5Var.m51424n();
            this.f52750n--;
        }
        jm5 jm5Var3 = this.f52748l;
        jm5Var3.getClass();
        jm5Var3.m51425o(null);
        m52960e();
        return i10;
    }

    /* JADX INFO: renamed from: O */
    public final void m52953O() {
        jm5 jm5Var = this.f52749m;
        if (jm5Var == null || jm5Var.m51415e()) {
            this.f52749m = null;
            for (int i10 = 0; i10 < this.f52753q.size(); i10++) {
                jm5 jm5Var2 = (jm5) this.f52753q.get(i10);
                if (!jm5Var2.m51415e()) {
                    this.f52749m = jm5Var2;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final jm5 m52954P(gy5 gy5Var) {
        for (int i10 = 0; i10 < this.f52753q.size(); i10++) {
            jm5 jm5Var = (jm5) this.f52753q.get(i10);
            if (jm5Var.f50900a == gy5Var) {
                return jm5Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public final void m52955Q() {
        if (this.f52750n == 0) {
            return;
        }
        jm5 jm5VarM51426p = this.f52745i;
        jm5VarM51426p.getClass();
        this.f52751o = jm5VarM51426p.f50901b;
        this.f52752p = jm5VarM51426p.f50906g.f51484a.f50143d;
        while (jm5VarM51426p != null) {
            jm5VarM51426p.m51424n();
            jm5VarM51426p = jm5VarM51426p.m51426p();
        }
        this.f52745i = null;
        this.f52748l = null;
        Arrays.fill(this.f52746j, (Object) null);
        Arrays.fill(this.f52747k, (Object) null);
        this.f52750n = 0;
        m52960e();
    }

    /* JADX INFO: renamed from: R */
    public final int m52956R(AbstractC9653xv abstractC9653xv, long j10, long[] jArr, long[] jArr2) {
        km5 km5VarM52963h;
        long j11;
        int i10;
        km5 km5Var;
        jm5 jm5Var = null;
        for (jm5 jm5VarM51426p = this.f52745i; jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
            km5 km5Var2 = jm5VarM51426p.f50906g;
            if (jm5Var != null) {
                km5VarM52963h = m52963h(abstractC9653xv, jm5Var, j10);
                if (km5VarM52963h != null && km5Var2.f51484a.equals(km5VarM52963h.f51484a)) {
                    long j12 = km5Var2.f51485b;
                    long j13 = km5VarM52963h.f51485b;
                    if (j12 == j13) {
                        j11 = -9223372036854775807L;
                        i10 = 0;
                    } else {
                        j11 = -9223372036854775807L;
                        long j14 = km5Var2.f51486c;
                        if (j14 != -9223372036854775807L) {
                            i10 = 0;
                            long j15 = km5VarM52963h.f51486c;
                            if (j15 != -9223372036854775807L) {
                                if (Math.abs((j13 - j15) - (j12 - j14)) >= 5000000) {
                                }
                            }
                        }
                    }
                    if (j12 != j13) {
                        km5Var = km5Var2;
                        km5VarM52963h = km5VarM52963h.m51864a(j12, km5Var.f51486c);
                    } else {
                        km5Var = km5Var2;
                    }
                }
                return m52952N(jm5Var);
            }
            km5VarM52963h = m52957a(abstractC9653xv, km5Var2);
            km5Var = km5Var2;
            j11 = -9223372036854775807L;
            i10 = 0;
            jm5VarM51426p.f50906g = km5VarM52963h.m51865b(km5Var.f51487d);
            long j16 = km5Var.f51488e;
            long j17 = km5VarM52963h.f51488e;
            if (j16 != j17) {
                long jM51411a = j17 == j11 ? Long.MAX_VALUE : j17 + jm5VarM51426p.m51411a();
                boolean z10 = jm5VarM51426p.f50906g.f51489f;
                boolean zM52937q = m52937q(this.f52746j, jArr, jm5VarM51426p, jM51411a);
                boolean zM52937q2 = m52937q(this.f52747k, jArr2, jm5VarM51426p, jM51411a);
                int iM52952N = m52952N(jm5VarM51426p);
                if (iM52952N != 0) {
                    return iM52952N;
                }
                int i11 = (!zM52937q || (j16 == j11 && km5Var.f51484a.f50144e == -1)) ? i10 : 1;
                return zM52937q2 ? i11 | 2 : i11;
            }
            jm5Var = jm5VarM51426p;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final km5 m52957a(AbstractC9653xv abstractC9653xv, km5 km5Var) {
        iy5 iy5Var = km5Var.f51484a;
        boolean zM52938r = m52938r(iy5Var);
        boolean zM52967l = m52967l(abstractC9653xv, iy5Var);
        boolean zM52968m = m52968m(abstractC9653xv, iy5Var, zM52938r);
        long jM52969n = m52969n(abstractC9653xv, iy5Var);
        Object obj = iy5Var.f50140a;
        C9539ut c9539ut = this.f52737a;
        abstractC9653xv.mo57868o(obj, c9539ut);
        if (iy5Var.m50982b()) {
            c9539ut.m56702j(iy5Var.f50141b);
        } else {
            int i10 = iy5Var.f50144e;
            if (i10 != -1) {
                c9539ut.m56702j(i10);
            }
        }
        return new km5(iy5Var, km5Var.f51485b, km5Var.f51486c, km5Var.f51487d, jM52969n, false, zM52938r, zM52967l, zM52968m);
    }

    /* JADX INFO: renamed from: b */
    public final iy5 m52958b(an5 an5Var, AbstractC9653xv abstractC9653xv, Object obj, long j10, boolean z10, boolean z11) {
        long jM52961f;
        int iMo47405e;
        Object obj2 = obj;
        C9539ut c9539ut = this.f52737a;
        int i10 = abstractC9653xv.mo57868o(obj2, c9539ut).f58076c;
        Object obj3 = this.f52751o;
        if (obj3 == null || (iMo47405e = abstractC9653xv.mo47405e(obj3)) == -1 || abstractC9653xv.mo47404d(iMo47405e, c9539ut, false).f58076c != i10) {
            jm5 jm5VarM51426p = this.f52745i;
            while (true) {
                if (jm5VarM51426p == null) {
                    jm5 jm5VarM51426p2 = this.f52745i;
                    while (true) {
                        if (jm5VarM51426p2 == null) {
                            jM52961f = m52961f(obj2);
                            if (jM52961f != -1) {
                                break;
                            }
                            jM52961f = this.f52741e;
                            this.f52741e = 1 + jM52961f;
                            if (this.f52745i != null) {
                                break;
                            }
                            this.f52751o = obj2;
                            this.f52752p = jM52961f;
                            break;
                        }
                        int iMo47405e2 = abstractC9653xv.mo47405e(jm5VarM51426p2.f50901b);
                        if (iMo47405e2 != -1 && abstractC9653xv.mo47404d(iMo47405e2, c9539ut, false).f58076c == i10) {
                            jM52961f = jm5VarM51426p2.f50906g.f51484a.f50143d;
                            break;
                        }
                        jm5VarM51426p2 = jm5VarM51426p2.m51426p();
                    }
                } else {
                    if (jm5VarM51426p.f50901b.equals(obj2)) {
                        jM52961f = jm5VarM51426p.f50906g.f51484a.f50143d;
                        break;
                    }
                    jm5VarM51426p = jm5VarM51426p.m51426p();
                }
            }
        } else {
            jM52961f = this.f52752p;
        }
        long j11 = jM52961f;
        if (!z10 && !z11) {
            iy5 iy5Var = an5Var.f42871b;
            iy5 iy5VarM52935d = m52935d(abstractC9653xv, obj2, j10, j11, this.f52738b, c9539ut);
            if (iy5Var.m50982b() && iy5Var.equals(iy5VarM52935d)) {
                return iy5Var;
            }
            abstractC9653xv.mo57868o(obj2, c9539ut);
            return new iy5(obj2, j11, c9539ut.m56698f(j10));
        }
        abstractC9653xv.mo57868o(obj2, c9539ut);
        int i11 = c9539ut.f58076c;
        C9615wu c9615wu = this.f52738b;
        abstractC9653xv.mo47403b(i11, c9615wu, 0L);
        for (int iMo47405e3 = abstractC9653xv.mo47405e(obj); iMo47405e3 >= c9615wu.f59365m; iMo47405e3--) {
            abstractC9653xv.mo47404d(iMo47405e3, c9539ut, true);
            c9539ut.m56694b();
            if (c9539ut.m56697e(c9539ut.f58077d) != -1) {
                obj2 = c9539ut.f58075b;
                obj2.getClass();
            }
        }
        iy5 iy5VarM52935d2 = m52935d(abstractC9653xv, obj2, j10, j11, c9615wu, c9539ut);
        int i12 = iy5VarM52935d2.f50141b;
        if (i12 == -1 || z10) {
            return iy5VarM52935d2;
        }
        Object obj4 = iy5VarM52935d2.f50140a;
        abstractC9653xv.mo57868o(obj4, c9539ut);
        long j12 = c9539ut.f58080g.m57438a(i12).f42429a;
        return j10 != 0 ? new iy5(obj4, iy5VarM52935d2.f50143d, c9539ut.m56698f(j10)) : iy5VarM52935d2;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m52959c(i94 i94Var, iy5 iy5Var) {
        this.f52739c.mo46465g(i94Var.m50656j(), iy5Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m52960e() {
        dc4 dc4Var = m94.f52503b;
        final i94 i94Var = new i94();
        for (jm5 jm5VarM51426p = this.f52745i; jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
            i94Var.m50653g(jm5VarM51426p.f50906g.f51484a);
        }
        jm5 jm5Var = this.f52746j[0];
        final iy5 iy5Var = jm5Var == null ? null : jm5Var.f50906g.f51484a;
        this.f52740d.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.lm5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f52085a.m52959c(i94Var, iy5Var);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final long m52961f(Object obj) {
        for (int i10 = 0; i10 < this.f52753q.size(); i10++) {
            jm5 jm5Var = (jm5) this.f52753q.get(i10);
            if (jm5Var.f50901b.equals(obj)) {
                return jm5Var.f50906g.f51484a.f50143d;
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: g */
    public final int m52962g(AbstractC9653xv abstractC9653xv) {
        AbstractC9653xv abstractC9653xv2;
        jm5 jm5VarM51426p = this.f52745i;
        if (jm5VarM51426p == null) {
            return 0;
        }
        int iMo47405e = abstractC9653xv.mo47405e(jm5VarM51426p.f50901b);
        while (true) {
            abstractC9653xv2 = abstractC9653xv;
            iMo47405e = abstractC9653xv2.m57993l(iMo47405e, this.f52737a, this.f52738b, this.f52742f, this.f52743g);
            while (true) {
                jm5VarM51426p.getClass();
                if (jm5VarM51426p.m51426p() == null || jm5VarM51426p.f50906g.f51490g) {
                    break;
                }
                jm5VarM51426p = jm5VarM51426p.m51426p();
            }
            jm5 jm5VarM51426p2 = jm5VarM51426p.m51426p();
            if (iMo47405e == -1 || jm5VarM51426p2 == null || abstractC9653xv2.mo47405e(jm5VarM51426p2.f50901b) != iMo47405e) {
                break;
            }
            jm5VarM51426p = jm5VarM51426p2;
            abstractC9653xv = abstractC9653xv2;
        }
        int iM52952N = m52952N(jm5VarM51426p);
        jm5VarM51426p.f50906g = m52957a(abstractC9653xv2, jm5VarM51426p.f50906g);
        return iM52952N;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x017b  */
    /* JADX INFO: renamed from: h */
    public final km5 m52963h(AbstractC9653xv abstractC9653xv, jm5 jm5Var, long j10) {
        int i10;
        AbstractC9653xv abstractC9653xv2;
        long jLongValue;
        long j11;
        long j12;
        C9615wu c9615wu;
        Object obj;
        long j13;
        long j14;
        long j15;
        long j16;
        km5 km5Var = jm5Var.f50906g;
        long jM51411a = jm5Var.m51411a();
        long j17 = km5Var.f51488e;
        boolean z10 = km5Var.f51490g;
        long j18 = (jM51411a + j17) - j10;
        iy5 iy5Var = km5Var.f51484a;
        long j19 = 0;
        if (!z10) {
            Object obj2 = iy5Var.f50140a;
            C9539ut c9539ut = this.f52737a;
            abstractC9653xv.mo57868o(obj2, c9539ut);
            if (!iy5Var.m50982b()) {
                int i11 = iy5Var.f50144e;
                if (i11 != -1) {
                    c9539ut.m56694b();
                    if (i11 == -1) {
                        c9539ut.f58080g.m57438a(-1);
                        i10 = -1;
                    } else {
                        i10 = i11;
                    }
                } else {
                    i10 = i11;
                }
                int iM56696d = c9539ut.m56696d(i10);
                c9539ut.m56702j(i10);
                if (iM56696d != c9539ut.m56699g(i10)) {
                    return m52965j(abstractC9653xv, obj2, i10, iM56696d, j17, iy5Var.f50143d);
                }
                m52970o(abstractC9653xv, obj2, i10);
                return m52966k(abstractC9653xv, obj2, 0L, -9223372036854775807L, j17, iy5Var.f50143d);
            }
            int i12 = iy5Var.f50141b;
            if (c9539ut.m56699g(i12) == -1) {
                return null;
            }
            int iM45879a = c9539ut.f58080g.m57438a(i12).m45879a(iy5Var.f50142c);
            long j20 = km5Var.f51487d;
            if (iM45879a < 0) {
                return m52965j(abstractC9653xv, obj2, i12, iM45879a, j20, iy5Var.f50143d);
            }
            if (j20 == -9223372036854775807L) {
                C9615wu c9615wu2 = this.f52738b;
                long jMax = m52936p(abstractC9653xv, c9539ut.f58076c, c9539ut.f58077d, c9615wu2) ? Math.max(0L, j18) : -9223372036854775807L;
                abstractC9653xv2 = abstractC9653xv;
                Pair pairM57995n = abstractC9653xv2.m57995n(c9615wu2, c9539ut, c9539ut.f58076c, -9223372036854775807L, jMax);
                if (pairM57995n == null) {
                    return null;
                }
                jLongValue = ((Long) pairM57995n.second).longValue();
                j12 = jMax;
                j11 = -9223372036854775807L;
            } else {
                abstractC9653xv2 = abstractC9653xv;
                jLongValue = j20;
                j11 = jLongValue;
                j12 = -9223372036854775807L;
            }
            m52970o(abstractC9653xv2, obj2, i12);
            return m52966k(abstractC9653xv2, obj2, Math.max(0L, jLongValue), j12, j11, iy5Var.f50143d);
        }
        Object obj3 = iy5Var.f50140a;
        int iMo47405e = abstractC9653xv.mo47405e(obj3);
        C9539ut c9539ut2 = this.f52737a;
        C9615wu c9615wu3 = this.f52738b;
        int iM57993l = abstractC9653xv.m57993l(iMo47405e, c9539ut2, c9615wu3, this.f52742f, this.f52743g);
        if (iM57993l == -1) {
            return null;
        }
        int i13 = abstractC9653xv.mo47404d(iM57993l, c9539ut2, true).f58076c;
        Object obj4 = c9539ut2.f58075b;
        obj4.getClass();
        long j21 = iy5Var.f50143d;
        if (abstractC9653xv.mo47403b(i13, c9615wu3, 0L).f59365m == iM57993l) {
            long jMax2 = m52936p(abstractC9653xv, c9539ut2.f58076c, c9539ut2.f58077d, c9615wu3) ? Math.max(0L, j18) : -9223372036854775807L;
            Pair pairM57995n2 = abstractC9653xv.m57995n(c9615wu3, c9539ut2, i13, -9223372036854775807L, jMax2);
            if (pairM57995n2 == null) {
                return null;
            }
            Object obj5 = pairM57995n2.first;
            long jLongValue2 = ((Long) pairM57995n2.second).longValue();
            jm5 jm5VarM51426p = jm5Var.m51426p();
            if (jm5VarM51426p == null || !jm5VarM51426p.f50901b.equals(obj5)) {
                long jM52961f = m52961f(obj5);
                if (jM52961f == -1) {
                    jM52961f = this.f52741e;
                    this.f52741e = 1 + jM52961f;
                }
                j16 = jM52961f;
            } else {
                j16 = jm5VarM51426p.f50906g.f51484a.f50143d;
            }
            long j22 = jMax2;
            c9615wu = c9615wu3;
            obj = obj5;
            j13 = j16;
            j15 = j22;
            j14 = jLongValue2;
            j19 = -9223372036854775807L;
        } else {
            c9615wu = c9615wu3;
            obj = obj4;
            j13 = j21;
            j14 = 0;
            j15 = -9223372036854775807L;
        }
        iy5 iy5VarM52935d = m52935d(abstractC9653xv, obj, j14, j13, c9615wu, c9539ut2);
        long j23 = j14;
        if (j19 != -9223372036854775807L && km5Var.f51487d != -9223372036854775807L) {
            abstractC9653xv.mo57868o(obj3, c9539ut2).m56694b();
            int i14 = c9539ut2.f58080g.f59120c;
        }
        return m52964i(abstractC9653xv, iy5VarM52935d, j19, j23, j15);
    }

    /* JADX INFO: renamed from: i */
    public final km5 m52964i(AbstractC9653xv abstractC9653xv, iy5 iy5Var, long j10, long j11, long j12) {
        Object obj = iy5Var.f50140a;
        abstractC9653xv.mo57868o(obj, this.f52737a);
        return iy5Var.m50982b() ? m52965j(abstractC9653xv, obj, iy5Var.f50141b, iy5Var.f50142c, j10, iy5Var.f50143d) : m52966k(abstractC9653xv, obj, j11, j12, j10, iy5Var.f50143d);
    }

    /* JADX INFO: renamed from: j */
    public final km5 m52965j(AbstractC9653xv abstractC9653xv, Object obj, int i10, int i11, long j10, long j11) {
        iy5 iy5Var = new iy5(obj, i10, i11, j11);
        Object obj2 = iy5Var.f50140a;
        int i12 = iy5Var.f50141b;
        int i13 = iy5Var.f50142c;
        C9539ut c9539ut = this.f52737a;
        long jM56700h = abstractC9653xv.mo57868o(obj2, c9539ut).m56700h(i12, i13);
        if (i11 == c9539ut.m56696d(i10)) {
            c9539ut.m56701i();
        }
        c9539ut.m56702j(i12);
        long jMax = 0;
        if (jM56700h != -9223372036854775807L && jM56700h <= 0) {
            jMax = Math.max(0L, (-1) + jM56700h);
        }
        return new km5(iy5Var, jMax, -9223372036854775807L, j10, jM56700h, false, false, false, false);
    }

    /* JADX INFO: renamed from: k */
    public final km5 m52966k(AbstractC9653xv abstractC9653xv, Object obj, long j10, long j11, long j12, long j13) {
        long jMax = j10;
        C9539ut c9539ut = this.f52737a;
        abstractC9653xv.mo57868o(obj, c9539ut);
        int iM56698f = c9539ut.m56698f(jMax);
        if (iM56698f != -1) {
            c9539ut.m56702j(iM56698f);
        }
        if (iM56698f != -1) {
            c9539ut.m56702j(iM56698f);
        }
        iy5 iy5Var = new iy5(obj, j13, iM56698f);
        boolean zM52938r = m52938r(iy5Var);
        boolean zM52967l = m52967l(abstractC9653xv, iy5Var);
        boolean zM52968m = m52968m(abstractC9653xv, iy5Var, zM52938r);
        long jM52969n = m52969n(abstractC9653xv, iy5Var);
        if (jM52969n != -9223372036854775807L && jMax >= jM52969n) {
            jMax = Math.max(0L, jM52969n - 1);
        }
        return new km5(iy5Var, jMax, j11, j12, jM52969n, false, zM52938r, zM52967l, zM52968m);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m52967l(AbstractC9653xv abstractC9653xv, iy5 iy5Var) {
        if (!m52938r(iy5Var)) {
            return false;
        }
        Object obj = iy5Var.f50140a;
        return abstractC9653xv.mo47403b(abstractC9653xv.mo57868o(obj, this.f52737a).f58076c, this.f52738b, 0L).f59366n == abstractC9653xv.mo47405e(obj);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m52968m(AbstractC9653xv abstractC9653xv, iy5 iy5Var, boolean z10) {
        int iMo47405e = abstractC9653xv.mo47405e(iy5Var.f50140a);
        C9539ut c9539ut = this.f52737a;
        int i10 = abstractC9653xv.mo47404d(iMo47405e, c9539ut, false).f58076c;
        C9615wu c9615wu = this.f52738b;
        return !abstractC9653xv.mo47403b(i10, c9615wu, 0L).f59360h && abstractC9653xv.m57993l(iMo47405e, c9539ut, c9615wu, this.f52742f, this.f52743g) == -1 && z10;
    }

    /* JADX INFO: renamed from: n */
    public final long m52969n(AbstractC9653xv abstractC9653xv, iy5 iy5Var) {
        Object obj = iy5Var.f50140a;
        C9539ut c9539ut = this.f52737a;
        abstractC9653xv.mo57868o(obj, c9539ut);
        if (iy5Var.m50982b()) {
            return c9539ut.m56700h(iy5Var.f50141b, iy5Var.f50142c);
        }
        int i10 = iy5Var.f50144e;
        if (i10 == -1) {
            return c9539ut.f58077d;
        }
        c9539ut.m56695c(i10);
        return 0L;
    }

    /* JADX INFO: renamed from: o */
    public final long m52970o(AbstractC9653xv abstractC9653xv, Object obj, int i10) {
        C9539ut c9539ut = this.f52737a;
        abstractC9653xv.mo57868o(obj, c9539ut);
        c9539ut.m56695c(i10);
        long j10 = c9539ut.f58080g.m57438a(i10).f42437i;
        return 0L;
    }

    /* JADX INFO: renamed from: s */
    public final int m52971s(AbstractC9653xv abstractC9653xv, int i10) {
        this.f52742f = i10;
        return m52962g(abstractC9653xv);
    }

    /* JADX INFO: renamed from: t */
    public final int m52972t(AbstractC9653xv abstractC9653xv, boolean z10) {
        this.f52743g = z10;
        return m52962g(abstractC9653xv);
    }

    /* JADX INFO: renamed from: u */
    public final void m52973u(AbstractC9653xv abstractC9653xv, wj5 wj5Var) {
        this.f52744h = wj5Var;
        long j10 = wj5Var.f59138a;
        m52940B();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m52974v(gy5 gy5Var) {
        jm5 jm5Var = this.f52748l;
        return jm5Var != null && jm5Var.f50900a == gy5Var;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m52975w(gy5 gy5Var) {
        jm5 jm5Var = this.f52749m;
        return jm5Var != null && jm5Var.f50900a == gy5Var;
    }

    /* JADX INFO: renamed from: x */
    public final void m52976x(long j10) {
        jm5 jm5Var = this.f52748l;
        if (jm5Var != null) {
            jm5Var.m51419i(j10);
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m52977y() {
        jm5 jm5Var = this.f52748l;
        if (jm5Var != null) {
            return !jm5Var.f50906g.f51492i && jm5Var.m51414d() && this.f52748l.f50906g.f51488e != -9223372036854775807L && this.f52750n < 100;
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final km5 m52978z(long j10, an5 an5Var) {
        jm5 jm5Var = this.f52748l;
        return jm5Var == null ? m52964i(an5Var.f42870a, an5Var.f42871b, an5Var.f42872c, an5Var.f42889t, -9223372036854775807L) : m52963h(an5Var.f42870a, jm5Var, j10);
    }
}

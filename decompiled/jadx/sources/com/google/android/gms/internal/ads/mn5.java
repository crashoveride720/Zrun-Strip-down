package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class mn5 {

    /* JADX INFO: renamed from: a */
    public final in5 f52761a;

    /* JADX INFO: renamed from: b */
    public final int f52762b;

    /* JADX INFO: renamed from: c */
    public final in5 f52763c;

    /* JADX INFO: renamed from: d */
    public int f52764d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f52765e = false;

    /* JADX INFO: renamed from: f */
    public boolean f52766f = false;

    public mn5(in5 in5Var, in5 in5Var2, int i10) {
        this.f52761a = in5Var;
        this.f52762b = i10;
        this.f52763c = in5Var2;
    }

    /* JADX INFO: renamed from: B */
    public static final void m52982B(in5 in5Var, long j10) {
        in5Var.mo50778K0();
        if (in5Var instanceof C8875d) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static lv5[] m52983w(InterfaceC9248n0 interfaceC9248n0) {
        int iMo50509i = interfaceC9248n0 != null ? interfaceC9248n0.mo50509i() : 0;
        lv5[] lv5VarArr = new lv5[iMo50509i];
        for (int i10 = 0; i10 < iMo50509i; i10++) {
            interfaceC9248n0.getClass();
            lv5VarArr[i10] = interfaceC9248n0.mo50507b(i10);
        }
        return lv5VarArr;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m52984x(in5 in5Var) {
        return in5Var.mo50786i() != 0;
    }

    /* JADX INFO: renamed from: z */
    public static final void m52985z(in5 in5Var) {
        if (in5Var.mo50786i() == 2) {
            in5Var.mo50780N0();
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m52986A() {
        return this.f52763c != null;
    }

    /* JADX INFO: renamed from: C */
    public final void m52987C() {
        int i10;
        g64.m49637h(!m52988D());
        if (m52984x(this.f52761a)) {
            i10 = 4;
        } else {
            in5 in5Var = this.f52763c;
            if (in5Var == null || !m52984x(in5Var)) {
                i10 = this.f52764d == 0 ? 2 : 3;
            } else {
                i10 = 5;
            }
        }
        this.f52764d = i10;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m52988D() {
        return m53026o() || m53027p();
    }

    /* JADX INFO: renamed from: E */
    public final int m52989E() {
        in5 in5Var = this.f52763c;
        boolean zM52984x = m52984x(this.f52761a);
        int i10 = 0;
        if (in5Var != null && m52984x(in5Var)) {
            i10 = 1;
        }
        return (zM52984x ? 1 : 0) + i10;
    }

    /* JADX INFO: renamed from: F */
    public final int m52990F() {
        return this.f52761a.mo50788k();
    }

    /* JADX INFO: renamed from: G */
    public final long m52991G(jm5 jm5Var) {
        in5 in5VarM53034y = m53034y(jm5Var);
        Objects.requireNonNull(in5VarM53034y);
        return in5VarM53034y.mo50777J0();
    }

    /* JADX INFO: renamed from: H */
    public final boolean m52992H(jm5 jm5Var) {
        in5 in5VarM53034y = m53034y(jm5Var);
        in5VarM53034y.getClass();
        return in5VarM53034y.mo50774A();
    }

    /* JADX INFO: renamed from: I */
    public final void m52993I(jm5 jm5Var, long j10) {
        in5 in5VarM53034y = m53034y(jm5Var);
        in5VarM53034y.getClass();
        m52982B(in5VarM53034y, j10);
    }

    /* JADX INFO: renamed from: J */
    public final void m52994J(C9547v0 c9547v0, C9547v0 c9547v1, long j10) {
        int i10;
        int i11 = this.f52762b;
        boolean zM56813a = c9547v0.m56813a(i11);
        boolean zM56813a2 = c9547v1.m56813a(i11);
        in5 in5Var = this.f52763c;
        if (in5Var == null || (i10 = this.f52764d) == 4 || i10 == 3 || (i10 == 0 && m52984x(this.f52761a))) {
            in5Var = this.f52761a;
        }
        if (!zM56813a || in5Var.mo50779M0()) {
            return;
        }
        m52990F();
        ln5 ln5Var = c9547v0.f58261b[i11];
        ln5 ln5Var2 = c9547v1.f58261b[i11];
        if (zM56813a2 && Objects.equals(ln5Var2, ln5Var) && !m52988D()) {
            return;
        }
        m52982B(in5Var, j10);
    }

    /* JADX INFO: renamed from: K */
    public final void m52995K(long j10) {
        int i10;
        int i11;
        in5 in5Var = this.f52761a;
        if (m52984x(in5Var) && (i11 = this.f52764d) != 5 && i11 != 2) {
            m52982B(in5Var, j10);
        }
        in5 in5Var2 = this.f52763c;
        if (in5Var2 == null || !m52984x(in5Var2) || (i10 = this.f52764d) == 4 || i10 == 3) {
            return;
        }
        m52982B(in5Var2, j10);
    }

    /* JADX INFO: renamed from: L */
    public final long m52996L(long j10, long j11) {
        in5 in5Var = this.f52761a;
        long jMo50794v = m52984x(in5Var) ? in5Var.mo50794v(j10, j11) : Long.MAX_VALUE;
        in5 in5Var2 = this.f52763c;
        return (in5Var2 == null || !m52984x(in5Var2)) ? jMo50794v : Math.min(jMo50794v, in5Var2.mo50794v(j10, j11));
    }

    /* JADX INFO: renamed from: M */
    public final void m52997M() {
        in5 in5Var = this.f52761a;
        if (m52984x(in5Var)) {
            in5Var.mo45982g0();
            return;
        }
        in5 in5Var2 = this.f52763c;
        if (in5Var2 == null || !m52984x(in5Var2)) {
            return;
        }
        in5Var2.mo45982g0();
    }

    /* JADX INFO: renamed from: N */
    public final void m52998N(float f10, float f11) throws lj5 {
        this.f52761a.mo45987q(f10, f11);
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            in5Var.mo45987q(f10, f11);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m52999O(AbstractC9653xv abstractC9653xv) {
        this.f52761a.mo50790n(abstractC9653xv);
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            in5Var.mo50790n(abstractC9653xv);
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m53000P() {
        in5 in5Var = this.f52761a;
        boolean zMo45992z = m52984x(in5Var) ? in5Var.mo45992z() : true;
        in5 in5Var2 = this.f52763c;
        return (in5Var2 == null || !m52984x(in5Var2)) ? zMo45992z : zMo45992z & in5Var2.mo45992z();
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m53001Q(jm5 jm5Var) {
        return m53034y(jm5Var) != null;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m53002R(jm5 jm5Var) {
        return (m53026o() && m53034y(jm5Var) == this.f52761a) || (m53027p() && m53034y(jm5Var) == this.f52763c);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m53003S(jm5 jm5Var) {
        return m53028q(jm5Var, this.f52761a) && m53028q(jm5Var, this.f52763c);
    }

    /* JADX INFO: renamed from: T */
    public final void m53004T(long j10, long j11) throws lj5 {
        in5 in5Var = this.f52761a;
        if (m52984x(in5Var)) {
            in5Var.mo45983h(j10, j11);
        }
        in5 in5Var2 = this.f52763c;
        if (in5Var2 == null || !m52984x(in5Var2)) {
            return;
        }
        in5Var2.mo45983h(j10, j11);
    }

    /* JADX INFO: renamed from: U */
    public final boolean m53005U(jm5 jm5Var) {
        in5 in5VarM53034y = m53034y(jm5Var);
        return in5VarM53034y == null || in5VarM53034y.mo50774A() || in5VarM53034y.mo45936C() || in5VarM53034y.mo45992z();
    }

    /* JADX INFO: renamed from: V */
    public final void m53006V(jm5 jm5Var) throws IOException {
        in5 in5VarM53034y = m53034y(jm5Var);
        in5VarM53034y.getClass();
        in5VarM53034y.mo50781O0();
    }

    /* JADX INFO: renamed from: W */
    public final void m53007W() throws lj5 {
        in5 in5Var = this.f52761a;
        if (in5Var.mo50786i() == 1 && this.f52764d != 5) {
            in5Var.mo50793t();
            return;
        }
        in5 in5Var2 = this.f52763c;
        if (in5Var2 == null || in5Var2.mo50786i() != 1 || this.f52764d == 4) {
            return;
        }
        in5Var2.mo50793t();
    }

    /* JADX INFO: renamed from: X */
    public final void m53008X() {
        in5 in5Var = this.f52761a;
        if (m52984x(in5Var)) {
            m52985z(in5Var);
        }
        in5 in5Var2 = this.f52763c;
        if (in5Var2 == null || !m52984x(in5Var2)) {
            return;
        }
        m52985z(in5Var2);
    }

    /* JADX INFO: renamed from: Y */
    public final void m53009Y(ln5 ln5Var, InterfaceC9248n0 interfaceC9248n0, d06 d06Var, long j10, boolean z10, boolean z11, long j11, long j12, iy5 iy5Var, jj5 jj5Var) throws lj5 {
        lv5[] lv5VarArrM52983w = m52983w(interfaceC9248n0);
        int i10 = this.f52764d;
        if (i10 == 0 || i10 == 2 || i10 == 5) {
            this.f52765e = true;
            in5 in5Var = this.f52761a;
            in5Var.mo50775B(ln5Var, lv5VarArrM52983w, d06Var, j10, z10, z11, j11, j12, iy5Var);
            jj5Var.m51382d(in5Var);
            return;
        }
        this.f52766f = true;
        in5 in5Var2 = this.f52763c;
        in5Var2.getClass();
        in5Var2.mo50775B(ln5Var, lv5VarArrM52983w, d06Var, j10, z10, z11, j11, j12, iy5Var);
        jj5Var.m51382d(in5Var2);
    }

    /* JADX INFO: renamed from: Z */
    public final void m53010Z(int i10, Object obj, jm5 jm5Var) throws lj5 {
        in5 in5VarM53034y = m53034y(jm5Var);
        in5VarM53034y.getClass();
        in5VarM53034y.mo45991y(11, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m53011a(jj5 jj5Var) throws lj5 {
        m53031t(this.f52761a, jj5Var);
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            int i10 = this.f52764d;
            boolean z10 = i10 == 5 || i10 == 1 || i10 == 3;
            m53031t(in5Var, jj5Var);
            m53032u(false);
            if (z10) {
                m53029r(true);
            }
        }
        this.f52764d = 0;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m53012a0(pn5 pn5Var) throws lj5 {
        this.f52761a.mo45991y(18, pn5Var);
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            in5Var.mo45991y(18, pn5Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m53013b() throws lj5 {
        int i10 = this.f52764d;
        if (i10 == 4 || i10 == 5) {
            m53029r(i10 == 5);
            this.f52764d = this.f52764d == 5 ? 0 : 1;
        } else if (i10 == 2) {
            this.f52764d = 0;
        } else if (i10 == 3) {
            this.f52764d = 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m53014c(jj5 jj5Var) {
        boolean z10;
        in5 in5Var;
        if (m52988D()) {
            int i10 = this.f52764d;
            if (i10 == 5) {
                z10 = true;
            } else if (i10 == 2) {
                i10 = 2;
                z10 = true;
            } else {
                z10 = false;
            }
            int i11 = (i10 == 5 || i10 == 3) ? 1 : 0;
            try {
                if (z10) {
                    in5Var = this.f52761a;
                } else {
                    in5Var = this.f52763c;
                    if (in5Var == null) {
                        throw null;
                    }
                }
                m53031t(in5Var, jj5Var);
            } catch (RuntimeException e10) {
                t82.m56038f("RendererHolder", "Disable prewarming failed.", e10);
            }
            try {
                m53032u(z10);
            } catch (RuntimeException e11) {
                t82.m56038f("RendererHolder", "Reset prewarming failed.", e11);
            }
            this.f52764d = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m53015d(d06 d06Var, jj5 jj5Var, long j10, boolean z10) throws lj5 {
        m53030s(this.f52761a, d06Var, jj5Var, j10, z10);
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            m53030s(in5Var, d06Var, jj5Var, j10, z10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m53016e(jm5 jm5Var, long j10, boolean z10) throws lj5 {
        in5 in5VarM53034y = m53034y(jm5Var);
        if (in5VarM53034y != null) {
            in5VarM53034y.mo50783b(j10, z10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m53017f(jm5 jm5Var, long j10) {
        in5 in5VarM53034y = m53034y(jm5Var);
        return in5VarM53034y != null && in5VarM53034y.mo45986o(j10);
    }

    /* JADX INFO: renamed from: g */
    public final void m53018g() {
        if (!m52984x(this.f52761a)) {
            m53032u(true);
        }
        in5 in5Var = this.f52763c;
        if (in5Var == null || m52984x(in5Var)) {
            return;
        }
        m53032u(false);
    }

    /* JADX INFO: renamed from: h */
    public final int m53019h(jm5 jm5Var, C9547v0 c9547v0, jj5 jj5Var) throws lj5 {
        int iM53033v = m53033v(this.f52761a, jm5Var, c9547v0, jj5Var);
        return iM53033v == 1 ? m53033v(this.f52763c, jm5Var, c9547v0, jj5Var) : iM53033v;
    }

    /* JADX INFO: renamed from: i */
    public final void m53020i() {
        this.f52761a.mo50782Q0();
        this.f52765e = false;
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            in5Var.mo50782Q0();
            this.f52766f = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m53021j(Object obj) throws lj5 {
        if (m52990F() != 2) {
            return;
        }
        int i10 = this.f52764d;
        if (i10 != 5 && i10 != 3 && i10 != 1) {
            this.f52761a.mo45991y(1, obj);
            return;
        }
        in5 in5Var = this.f52763c;
        in5Var.getClass();
        in5Var.mo45991y(1, obj);
    }

    /* JADX INFO: renamed from: k */
    public final void m53022k(InterfaceC9252n3 interfaceC9252n3) throws lj5 {
        if (m52990F() != 2) {
            m52990F();
            return;
        }
        this.f52761a.mo45991y(7, interfaceC9252n3);
        in5 in5Var = this.f52763c;
        if (in5Var != null) {
            in5Var.mo45991y(7, interfaceC9252n3);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m53023l(float f10) throws lj5 {
        if (m52990F() != 1) {
            return;
        }
        in5 in5Var = this.f52761a;
        Float fValueOf = Float.valueOf(f10);
        in5Var.mo45991y(2, fValueOf);
        in5 in5Var2 = this.f52763c;
        if (in5Var2 != null) {
            in5Var2.mo45991y(2, fValueOf);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m53024m(int i10) throws lj5 {
        if (m52990F() == 1 || m52990F() == 2) {
            in5 in5Var = this.f52761a;
            Integer numValueOf = Integer.valueOf(i10);
            in5Var.mo45991y(10, numValueOf);
            in5 in5Var2 = this.f52763c;
            if (in5Var2 != null) {
                in5Var2.mo45991y(10, numValueOf);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m53025n() {
        int i10 = this.f52764d;
        if (i10 == 0 || i10 == 2 || i10 == 5) {
            return m52984x(this.f52761a);
        }
        in5 in5Var = this.f52763c;
        in5Var.getClass();
        return m52984x(in5Var);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m53026o() {
        int i10 = this.f52764d;
        return i10 == 2 || i10 == 5;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m53027p() {
        int i10 = this.f52764d;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m53028q(jm5 jm5Var, in5 in5Var) {
        if (in5Var == null) {
            return true;
        }
        d06[] d06VarArr = jm5Var.f50902c;
        int i10 = this.f52762b;
        d06 d06Var = d06VarArr[i10];
        if (in5Var.mo50776D() != null) {
            if (in5Var.mo50776D() == d06Var) {
                if (d06Var != null && !in5Var.mo50774A()) {
                    jm5Var.m51426p();
                    boolean z10 = jm5Var.f50906g.f51489f;
                }
            }
            for (jm5 jm5VarM51426p = jm5Var.m51426p(); jm5VarM51426p != null; jm5VarM51426p = jm5VarM51426p.m51426p()) {
                if (Objects.equals(jm5VarM51426p.f50902c[i10], in5Var.mo50776D())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final void m53029r(boolean z10) throws lj5 {
        if (z10) {
            in5 in5Var = this.f52763c;
            in5Var.getClass();
            in5Var.mo45991y(17, this.f52761a);
        } else {
            in5 in5Var2 = this.f52761a;
            in5 in5Var3 = this.f52763c;
            in5Var3.getClass();
            in5Var2.mo45991y(17, in5Var3);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m53030s(in5 in5Var, d06 d06Var, jj5 jj5Var, long j10, boolean z10) throws lj5 {
        if (m52984x(in5Var)) {
            if (d06Var != in5Var.mo50776D()) {
                m53031t(in5Var, jj5Var);
            } else if (z10) {
                in5Var.mo50783b(j10, true);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m53031t(in5 in5Var, jj5 jj5Var) {
        boolean z10 = true;
        if (this.f52761a != in5Var && this.f52763c != in5Var) {
            z10 = false;
        }
        g64.m49637h(z10);
        if (m52984x(in5Var)) {
            jj5Var.m51383f(in5Var);
            m52985z(in5Var);
            in5Var.mo50789l();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m53032u(boolean z10) {
        if (z10) {
            if (this.f52765e) {
                this.f52761a.mo50785f();
                this.f52765e = false;
                return;
            }
            return;
        }
        if (this.f52766f) {
            in5 in5Var = this.f52763c;
            in5Var.getClass();
            in5Var.mo50785f();
            this.f52766f = false;
        }
    }

    /* JADX INFO: renamed from: v */
    public final int m53033v(in5 in5Var, jm5 jm5Var, C9547v0 c9547v0, jj5 jj5Var) throws lj5 {
        if (in5Var != null && m52984x(in5Var)) {
            in5 in5Var2 = this.f52761a;
            boolean z10 = in5Var != in5Var2;
            if ((in5Var != in5Var2 || !m53026o()) && (in5Var != this.f52763c || !m53027p())) {
                d06 d06VarMo50776D = in5Var.mo50776D();
                d06[] d06VarArr = jm5Var.f50902c;
                int i10 = this.f52762b;
                d06 d06Var = d06VarArr[i10];
                boolean zM56813a = c9547v0.m56813a(i10);
                if (zM56813a && d06VarMo50776D == d06Var) {
                    return 1;
                }
                if (!in5Var.mo50779M0()) {
                    lv5[] lv5VarArrM52983w = m52983w(c9547v0.f58262c[i10]);
                    d06 d06Var2 = d06VarArr[i10];
                    d06Var2.getClass();
                    in5Var.mo50792s(lv5VarArrM52983w, d06Var2, jm5Var.m51413c(), jm5Var.m51411a(), jm5Var.f50906g.f51484a);
                    return 3;
                }
                if (!in5Var.mo45992z()) {
                    return 0;
                }
                m53031t(in5Var, jj5Var);
                if (!zM56813a || m52988D()) {
                    m53032u(!z10);
                }
                return 1;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: y */
    public final in5 m53034y(jm5 jm5Var) {
        if (jm5Var != null) {
            int i10 = this.f52762b;
            d06[] d06VarArr = jm5Var.f50902c;
            if (d06VarArr[i10] != null) {
                in5 in5Var = this.f52761a;
                d06 d06VarMo50776D = in5Var.mo50776D();
                d06 d06Var = d06VarArr[i10];
                if (d06VarMo50776D == d06Var) {
                    return in5Var;
                }
                in5 in5Var2 = this.f52763c;
                if (in5Var2 != null && in5Var2.mo50776D() == d06Var) {
                    return in5Var2;
                }
            }
        }
        return null;
    }
}

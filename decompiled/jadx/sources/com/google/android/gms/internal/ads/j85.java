package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class j85 {

    /* JADX INFO: renamed from: a */
    public final i85 f50674a;

    /* JADX INFO: renamed from: b */
    public int f50675b;

    /* JADX INFO: renamed from: c */
    public int f50676c;

    /* JADX INFO: renamed from: d */
    public int f50677d = 0;

    public j85(i85 i85Var) {
        i85Var.getClass();
        this.f50674a = i85Var;
        i85Var.f49791d = this;
    }

    /* JADX INFO: renamed from: w */
    public static final void m51135w(int i10) throws IOException {
        if ((i10 & 3) == 0) {
            return;
        }
        q75.m54621a("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: x */
    public static final void m51136x(int i10) throws IOException {
        if ((i10 & 7) == 0) {
            return;
        }
        q75.m54621a("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: y */
    public static j85 m51137y(i85 i85Var) {
        Object obj = i85Var.f49791d;
        return obj != null ? (j85) obj : new j85(i85Var);
    }

    /* JADX INFO: renamed from: A */
    public final int m51138A() {
        return this.f50675b;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m51139B() throws IOException {
        int i10;
        i85 i85Var = this.f50674a;
        if (i85Var.mo48608d() || (i10 = this.f50675b) == this.f50676c) {
            return false;
        }
        return i85Var.mo48612m(i10);
    }

    /* JADX INFO: renamed from: C */
    public final double m51140C() throws IOException {
        m51178q(1);
        return this.f50674a.mo48613n();
    }

    /* JADX INFO: renamed from: D */
    public final float m51141D() throws IOException {
        m51178q(5);
        return this.f50674a.mo48614o();
    }

    /* JADX INFO: renamed from: E */
    public final long m51142E() throws IOException {
        m51178q(0);
        return this.f50674a.mo48615p();
    }

    /* JADX INFO: renamed from: F */
    public final long m51143F() throws IOException {
        m51178q(0);
        return this.f50674a.mo48616q();
    }

    /* JADX INFO: renamed from: G */
    public final int m51144G() throws IOException {
        m51178q(0);
        return this.f50674a.mo48617r();
    }

    /* JADX INFO: renamed from: H */
    public final long m51145H() throws IOException {
        m51178q(1);
        return this.f50674a.mo48618s();
    }

    /* JADX INFO: renamed from: I */
    public final int m51146I() throws IOException {
        m51178q(5);
        return this.f50674a.mo48619t();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m51147J() throws IOException {
        m51178q(0);
        return this.f50674a.mo48620u();
    }

    /* JADX INFO: renamed from: K */
    public final String m51148K() throws IOException {
        m51178q(2);
        return this.f50674a.mo48621v();
    }

    /* JADX INFO: renamed from: L */
    public final String m51149L() throws IOException {
        m51178q(2);
        return this.f50674a.mo48622w();
    }

    /* JADX INFO: renamed from: M */
    public final void m51150M(Object obj, hb5 hb5Var, t85 t85Var) throws IOException {
        m51178q(2);
        m51179r(obj, hb5Var, t85Var);
    }

    /* JADX INFO: renamed from: N */
    public final void m51151N(Object obj, hb5 hb5Var, t85 t85Var) throws IOException {
        m51178q(3);
        m51181t(obj, hb5Var, t85Var);
    }

    /* JADX INFO: renamed from: O */
    public final c85 m51152O() throws IOException {
        m51178q(2);
        return this.f50674a.mo48623x();
    }

    /* JADX INFO: renamed from: P */
    public final int m51153P() throws IOException {
        m51178q(0);
        return this.f50674a.mo48624y();
    }

    /* JADX INFO: renamed from: Q */
    public final int m51154Q() throws IOException {
        m51178q(0);
        return this.f50674a.mo48625z();
    }

    /* JADX INFO: renamed from: R */
    public final int m51155R() throws IOException {
        m51178q(5);
        return this.f50674a.mo48591A();
    }

    /* JADX INFO: renamed from: S */
    public final long m51156S() throws IOException {
        m51178q(1);
        return this.f50674a.mo48592B();
    }

    /* JADX INFO: renamed from: T */
    public final int m51157T() throws IOException {
        m51178q(0);
        return this.f50674a.mo48593C();
    }

    /* JADX INFO: renamed from: U */
    public final long m51158U() throws IOException {
        m51178q(0);
        return this.f50674a.mo48594D();
    }

    /* JADX INFO: renamed from: V */
    public final void m51159V(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof q85;
        int i10 = this.f50675b;
        if (z10) {
            q85 q85Var = (q85) list;
            int i11 = i10 & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48624y = i85Var.mo48624y();
                m51136x(iMo48624y);
                int iMo48609e = i85Var.mo48609e() + iMo48624y;
                do {
                    q85Var.m54630j(i85Var.mo48613n());
                } while (i85Var.mo48609e() < iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                q85Var.m54630j(i85Var2.mo48613n());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48624y2 = i85Var3.mo48624y();
                m51136x(iMo48624y2);
                int iMo48609e2 = i85Var3.mo48609e() + iMo48624y2;
                do {
                    list.add(Double.valueOf(i85Var3.mo48613n()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Double.valueOf(i85Var4.mo48613n()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: W */
    public final void m51160W(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof a95;
        int i10 = this.f50675b;
        if (z10) {
            a95 a95Var = (a95) list;
            int i11 = i10 & 7;
            if (i11 == 2) {
                i85 i85Var = this.f50674a;
                int iMo48624y = i85Var.mo48624y();
                m51135w(iMo48624y);
                int iMo48609e = i85Var.mo48609e() + iMo48624y;
                do {
                    a95Var.m46121j(i85Var.mo48614o());
                } while (i85Var.mo48609e() < iMo48609e);
                return;
            }
            if (i11 != 5) {
                d85.m48117a();
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                a95Var.m46121j(i85Var2.mo48614o());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 == 2) {
                i85 i85Var3 = this.f50674a;
                int iMo48624y2 = i85Var3.mo48624y();
                m51135w(iMo48624y2);
                int iMo48609e2 = i85Var3.mo48609e() + iMo48624y2;
                do {
                    list.add(Float.valueOf(i85Var3.mo48614o()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                return;
            }
            if (i12 != 5) {
                d85.m48117a();
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Float.valueOf(i85Var4.mo48614o()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: X */
    public final void m51161X(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof ja5;
        int i10 = this.f50675b;
        if (z10) {
            ja5 ja5Var = (ja5) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    ja5Var.mo51211f(i85Var.mo48615p());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                ja5Var.mo51211f(i85Var2.mo48615p());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Long.valueOf(i85Var3.mo48615p()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Long.valueOf(i85Var4.mo48615p()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: a */
    public final void m51162a(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof ja5;
        int i10 = this.f50675b;
        if (z10) {
            ja5 ja5Var = (ja5) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    ja5Var.mo51211f(i85Var.mo48616q());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                ja5Var.mo51211f(i85Var2.mo48616q());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Long.valueOf(i85Var3.mo48616q()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Long.valueOf(i85Var4.mo48616q()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: b */
    public final void m51163b(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof m95;
        int i10 = this.f50675b;
        if (z10) {
            m95 m95Var = (m95) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    m95Var.mo52746B(i85Var.mo48617r());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                m95Var.mo52746B(i85Var2.mo48617r());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Integer.valueOf(i85Var3.mo48617r()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Integer.valueOf(i85Var4.mo48617r()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: c */
    public final void m51164c(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof ja5;
        int i10 = this.f50675b;
        if (z10) {
            ja5 ja5Var = (ja5) list;
            int i11 = i10 & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48624y = i85Var.mo48624y();
                m51136x(iMo48624y);
                int iMo48609e = i85Var.mo48609e() + iMo48624y;
                do {
                    ja5Var.mo51211f(i85Var.mo48618s());
                } while (i85Var.mo48609e() < iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                ja5Var.mo51211f(i85Var2.mo48618s());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48624y2 = i85Var3.mo48624y();
                m51136x(iMo48624y2);
                int iMo48609e2 = i85Var3.mo48609e() + iMo48624y2;
                do {
                    list.add(Long.valueOf(i85Var3.mo48618s()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Long.valueOf(i85Var4.mo48618s()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: d */
    public final void m51165d(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof m95;
        int i10 = this.f50675b;
        if (z10) {
            m95 m95Var = (m95) list;
            int i11 = i10 & 7;
            if (i11 == 2) {
                i85 i85Var = this.f50674a;
                int iMo48624y = i85Var.mo48624y();
                m51135w(iMo48624y);
                int iMo48609e = i85Var.mo48609e() + iMo48624y;
                do {
                    m95Var.mo52746B(i85Var.mo48619t());
                } while (i85Var.mo48609e() < iMo48609e);
                return;
            }
            if (i11 != 5) {
                d85.m48117a();
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                m95Var.mo52746B(i85Var2.mo48619t());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 == 2) {
                i85 i85Var3 = this.f50674a;
                int iMo48624y2 = i85Var3.mo48624y();
                m51135w(iMo48624y2);
                int iMo48609e2 = i85Var3.mo48609e() + iMo48624y2;
                do {
                    list.add(Integer.valueOf(i85Var3.mo48619t()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                return;
            }
            if (i12 != 5) {
                d85.m48117a();
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Integer.valueOf(i85Var4.mo48619t()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: e */
    public final void m51166e(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof s75;
        int i10 = this.f50675b;
        if (z10) {
            s75 s75Var = (s75) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    s75Var.m55567j(i85Var.mo48620u());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                s75Var.m55567j(i85Var2.mo48620u());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Boolean.valueOf(i85Var3.mo48620u()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Boolean.valueOf(i85Var4.mo48620u()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: f */
    public final void m51167f(List list, boolean z10) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        if ((this.f50675b & 7) != 2) {
            d85.m48117a();
            return;
        }
        if ((list instanceof fa5) && !z10) {
            fa5 fa5Var = (fa5) list;
            do {
                m51152O();
                fa5Var.m49163p();
                i85 i85Var = this.f50674a;
                if (i85Var.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            do {
                list.add(z10 ? m51149L() : m51148K());
                i85 i85Var2 = this.f50674a;
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var2.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: g */
    public final void m51168g(List list, hb5 hb5Var, t85 t85Var) throws IOException {
        int iMo48610k;
        int i10 = this.f50675b;
        if ((i10 & 7) != 2) {
            d85.m48117a();
            return;
        }
        do {
            list.add(m51180s(hb5Var, t85Var));
            i85 i85Var = this.f50674a;
            if (i85Var.mo48608d() || this.f50677d != 0) {
                return;
            } else {
                iMo48610k = i85Var.mo48610k();
            }
        } while (iMo48610k == i10);
        this.f50677d = iMo48610k;
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public final void m51169h(List list, hb5 hb5Var, t85 t85Var) throws IOException {
        int iMo48610k;
        int i10 = this.f50675b;
        if ((i10 & 7) != 3) {
            d85.m48117a();
            return;
        }
        do {
            Object objMo50310k = hb5Var.mo50310k();
            m51181t(objMo50310k, hb5Var, t85Var);
            hb5Var.mo50307g(objMo50310k);
            list.add(objMo50310k);
            i85 i85Var = this.f50674a;
            if (i85Var.mo48608d() || this.f50677d != 0) {
                return;
            } else {
                iMo48610k = i85Var.mo48610k();
            }
        } while (iMo48610k == i10);
        this.f50677d = iMo48610k;
    }

    /* JADX INFO: renamed from: i */
    public final void m51170i(List list) throws IOException {
        int iMo48610k;
        if ((this.f50675b & 7) != 2) {
            d85.m48117a();
            return;
        }
        do {
            list.add(m51152O());
            i85 i85Var = this.f50674a;
            if (i85Var.mo48608d()) {
                return;
            } else {
                iMo48610k = i85Var.mo48610k();
            }
        } while (iMo48610k == this.f50675b);
        this.f50677d = iMo48610k;
    }

    /* JADX INFO: renamed from: j */
    public final void m51171j(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof m95;
        int i10 = this.f50675b;
        if (z10) {
            m95 m95Var = (m95) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    m95Var.mo52746B(i85Var.mo48624y());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                m95Var.mo52746B(i85Var2.mo48624y());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Integer.valueOf(i85Var3.mo48624y()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Integer.valueOf(i85Var4.mo48624y()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: k */
    public final void m51172k(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof m95;
        int i10 = this.f50675b;
        if (z10) {
            m95 m95Var = (m95) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    m95Var.mo52746B(i85Var.mo48625z());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                m95Var.mo52746B(i85Var2.mo48625z());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Integer.valueOf(i85Var3.mo48625z()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Integer.valueOf(i85Var4.mo48625z()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: l */
    public final void m51173l(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof m95;
        int i10 = this.f50675b;
        if (z10) {
            m95 m95Var = (m95) list;
            int i11 = i10 & 7;
            if (i11 == 2) {
                i85 i85Var = this.f50674a;
                int iMo48624y = i85Var.mo48624y();
                m51135w(iMo48624y);
                int iMo48609e = i85Var.mo48609e() + iMo48624y;
                do {
                    m95Var.mo52746B(i85Var.mo48591A());
                } while (i85Var.mo48609e() < iMo48609e);
                return;
            }
            if (i11 != 5) {
                d85.m48117a();
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                m95Var.mo52746B(i85Var2.mo48591A());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 == 2) {
                i85 i85Var3 = this.f50674a;
                int iMo48624y2 = i85Var3.mo48624y();
                m51135w(iMo48624y2);
                int iMo48609e2 = i85Var3.mo48609e() + iMo48624y2;
                do {
                    list.add(Integer.valueOf(i85Var3.mo48591A()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                return;
            }
            if (i12 != 5) {
                d85.m48117a();
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Integer.valueOf(i85Var4.mo48591A()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: m */
    public final void m51174m(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof ja5;
        int i10 = this.f50675b;
        if (z10) {
            ja5 ja5Var = (ja5) list;
            int i11 = i10 & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48624y = i85Var.mo48624y();
                m51136x(iMo48624y);
                int iMo48609e = i85Var.mo48609e() + iMo48624y;
                do {
                    ja5Var.mo51211f(i85Var.mo48592B());
                } while (i85Var.mo48609e() < iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                ja5Var.mo51211f(i85Var2.mo48592B());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48624y2 = i85Var3.mo48624y();
                m51136x(iMo48624y2);
                int iMo48609e2 = i85Var3.mo48609e() + iMo48624y2;
                do {
                    list.add(Long.valueOf(i85Var3.mo48592B()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Long.valueOf(i85Var4.mo48592B()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: n */
    public final void m51175n(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof m95;
        int i10 = this.f50675b;
        if (z10) {
            m95 m95Var = (m95) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    m95Var.mo52746B(i85Var.mo48593C());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                m95Var.mo52746B(i85Var2.mo48593C());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Integer.valueOf(i85Var3.mo48593C()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Integer.valueOf(i85Var4.mo48593C()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: o */
    public final void m51176o(List list) throws IOException {
        int iMo48610k;
        int iMo48610k2;
        boolean z10 = list instanceof ja5;
        int i10 = this.f50675b;
        if (z10) {
            ja5 ja5Var = (ja5) list;
            int i11 = i10 & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var = this.f50674a;
                int iMo48609e = i85Var.mo48609e() + i85Var.mo48624y();
                do {
                    ja5Var.mo51211f(i85Var.mo48594D());
                } while (i85Var.mo48609e() < iMo48609e);
                m51183v(iMo48609e);
                return;
            }
            do {
                i85 i85Var2 = this.f50674a;
                ja5Var.mo51211f(i85Var2.mo48594D());
                if (i85Var2.mo48608d()) {
                    return;
                } else {
                    iMo48610k2 = i85Var2.mo48610k();
                }
            } while (iMo48610k2 == this.f50675b);
        } else {
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    d85.m48117a();
                    return;
                }
                i85 i85Var3 = this.f50674a;
                int iMo48609e2 = i85Var3.mo48609e() + i85Var3.mo48624y();
                do {
                    list.add(Long.valueOf(i85Var3.mo48594D()));
                } while (i85Var3.mo48609e() < iMo48609e2);
                m51183v(iMo48609e2);
                return;
            }
            do {
                i85 i85Var4 = this.f50674a;
                list.add(Long.valueOf(i85Var4.mo48594D()));
                if (i85Var4.mo48608d()) {
                    return;
                } else {
                    iMo48610k = i85Var4.mo48610k();
                }
            } while (iMo48610k == this.f50675b);
            iMo48610k2 = iMo48610k;
        }
        this.f50677d = iMo48610k2;
    }

    /* JADX INFO: renamed from: p */
    public final void m51177p(Map map, ka5 ka5Var, t85 t85Var) throws IOException {
        m51178q(2);
        i85 i85Var = this.f50674a;
        int iMo48605a = i85Var.mo48605a(i85Var.mo48624y());
        Object objM51182u = ka5Var.f51276b;
        Object obj = ka5Var.f51278d;
        Object objM51182u2 = obj;
        while (true) {
            try {
                int iM51184z = m51184z();
                if (iM51184z == Integer.MAX_VALUE || i85Var.mo48608d()) {
                    break;
                }
                if (iM51184z == 1) {
                    objM51182u = m51182u(ka5Var.f51275a, null, null);
                } else if (iM51184z != 2) {
                    try {
                        if (!m51139B()) {
                            throw new ca5("Unable to parse map entry.");
                        }
                    } catch (ba5 e10) {
                        if (!m51139B()) {
                            throw new ca5("Unable to parse map entry.", e10);
                        }
                    }
                } else {
                    objM51182u2 = m51182u(ka5Var.f51277c, obj.getClass(), t85Var);
                }
            } catch (Throwable th2) {
                this.f50674a.mo48606b(iMo48605a);
                throw th2;
            }
        }
        map.put(objM51182u, objM51182u2);
        i85 i85Var2 = this.f50674a;
        if (i85Var2.mo48607c() != 0) {
            throw new ca5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        i85Var2.mo48606b(iMo48605a);
    }

    /* JADX INFO: renamed from: q */
    public final void m51178q(int i10) throws IOException {
        if ((this.f50675b & 7) == i10) {
            return;
        }
        d85.m48117a();
    }

    /* JADX INFO: renamed from: r */
    public final void m51179r(Object obj, hb5 hb5Var, t85 t85Var) throws IOException {
        i85 i85Var = this.f50674a;
        int iMo48595E = i85Var.mo48595E();
        i85Var.m50648h();
        int iMo48605a = i85Var.mo48605a(iMo48595E);
        i85Var.f49788a++;
        hb5Var.mo50304d(obj, this, t85Var);
        i85Var.mo48611l(0);
        i85Var.f49788a--;
        if (i85Var.mo48607c() == 0) {
            i85Var.mo48606b(iMo48605a);
        } else {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: s */
    public final Object m51180s(hb5 hb5Var, t85 t85Var) throws IOException {
        Object objMo50310k = hb5Var.mo50310k();
        m51179r(objMo50310k, hb5Var, t85Var);
        hb5Var.mo50307g(objMo50310k);
        return objMo50310k;
    }

    /* JADX INFO: renamed from: t */
    public final void m51181t(Object obj, hb5 hb5Var, t85 t85Var) throws IOException {
        i85 i85Var = this.f50674a;
        i85Var.m50648h();
        int i10 = this.f50676c;
        this.f50676c = ((this.f50675b >>> 3) << 3) | 4;
        i85Var.f49789b++;
        try {
            hb5Var.mo50304d(obj, this, t85Var);
            if (this.f50675b != this.f50676c) {
                throw new ca5("Failed to parse the message.");
            }
            this.f50674a.f49789b--;
            this.f50676c = i10;
        } catch (Throwable th2) {
            this.f50674a.f49789b--;
            this.f50676c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: u */
    public final Object m51182u(fc5 fc5Var, Class cls, t85 t85Var) throws IOException {
        fc5 fc5Var2 = fc5.f47461c;
        switch (fc5Var.ordinal()) {
            case 0:
                return Double.valueOf(m51140C());
            case 1:
                return Float.valueOf(m51141D());
            case 2:
                return Long.valueOf(m51143F());
            case 3:
                return Long.valueOf(m51142E());
            case 4:
                return Integer.valueOf(m51144G());
            case 5:
                return Long.valueOf(m51145H());
            case 6:
                return Integer.valueOf(m51146I());
            case 7:
                return Boolean.valueOf(m51147J());
            case 8:
                return m51149L();
            case 9:
            default:
                C16412h0.m82600a("unsupported field type.");
                return null;
            case 10:
                m51178q(2);
                return m51180s(ab5.m46159a().m46160b(cls), t85Var);
            case 11:
                return m51152O();
            case 12:
                return Integer.valueOf(m51153P());
            case 13:
                return Integer.valueOf(m51154Q());
            case 14:
                return Integer.valueOf(m51155R());
            case 15:
                return Long.valueOf(m51156S());
            case 16:
                return Integer.valueOf(m51157T());
            case 17:
                return Long.valueOf(m51158U());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m51183v(int i10) throws IOException {
        if (this.f50674a.mo48609e() == i10) {
            return;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: z */
    public final int m51184z() throws IOException {
        int iMo48610k = this.f50677d;
        if (iMo48610k != 0) {
            this.f50675b = iMo48610k;
            this.f50677d = 0;
        } else {
            iMo48610k = this.f50674a.mo48610k();
            this.f50675b = iMo48610k;
        }
        if (iMo48610k == 0 || iMo48610k == this.f50676c) {
            return Integer.MAX_VALUE;
        }
        return iMo48610k >>> 3;
    }
}

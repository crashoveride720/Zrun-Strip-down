package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class c06 implements InterfaceC9293o7 {

    /* JADX INFO: renamed from: C */
    public lv5 f44998C;

    /* JADX INFO: renamed from: E */
    public boolean f45000E;

    /* JADX INFO: renamed from: F */
    public boolean f45001F;

    /* JADX INFO: renamed from: G */
    public long f45002G;

    /* JADX INFO: renamed from: H */
    public int f45003H;

    /* JADX INFO: renamed from: a */
    public final xz5 f45004a;

    /* JADX INFO: renamed from: d */
    public final iv5 f45007d;

    /* JADX INFO: renamed from: e */
    public final dv5 f45008e;

    /* JADX INFO: renamed from: f */
    public b06 f45009f;

    /* JADX INFO: renamed from: g */
    public lv5 f45010g;

    /* JADX INFO: renamed from: h */
    public bv5 f45011h;

    /* JADX INFO: renamed from: p */
    public int f45019p;

    /* JADX INFO: renamed from: q */
    public int f45020q;

    /* JADX INFO: renamed from: r */
    public int f45021r;

    /* JADX INFO: renamed from: s */
    public int f45022s;

    /* JADX INFO: renamed from: z */
    public boolean f45029z;

    /* JADX INFO: renamed from: b */
    public final yz5 f45005b = new yz5();

    /* JADX INFO: renamed from: i */
    public int f45012i = 1000;

    /* JADX INFO: renamed from: j */
    public long[] f45013j = new long[1000];

    /* JADX INFO: renamed from: k */
    public long[] f45014k = new long[1000];

    /* JADX INFO: renamed from: n */
    public long[] f45017n = new long[1000];

    /* JADX INFO: renamed from: m */
    public int[] f45016m = new int[1000];

    /* JADX INFO: renamed from: l */
    public int[] f45015l = new int[1000];

    /* JADX INFO: renamed from: o */
    public C9218m7[] f45018o = new C9218m7[1000];

    /* JADX INFO: renamed from: c */
    public final i06 f45006c = new i06(new ev1() { // from class: com.google.android.gms.internal.ads.zz5
        @Override // com.google.android.gms.internal.ads.ev1
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo48188a(Object obj) {
            hv5 hv5Var = ((a06) obj).f42483b;
        }
    });

    /* JADX INFO: renamed from: t */
    public long f45023t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    public long f45025v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w */
    public long f45026w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: B */
    public boolean f44997B = true;

    /* JADX INFO: renamed from: A */
    public boolean f44996A = true;

    /* JADX INFO: renamed from: D */
    public boolean f44999D = true;

    /* JADX INFO: renamed from: u */
    public long f45024u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: x */
    public int f45027x = -1;

    /* JADX INFO: renamed from: y */
    public int f45028y = -1;

    public c06(InterfaceC9659y0 interfaceC9659y0, iv5 iv5Var, dv5 dv5Var) {
        this.f45007d = iv5Var;
        this.f45008e = dv5Var;
        this.f45004a = new xz5(interfaceC9659y0);
    }

    /* JADX INFO: renamed from: A */
    public final void m47457A() {
        m47458B(true);
        m47491q();
    }

    /* JADX INFO: renamed from: B */
    public final void m47458B(boolean z10) {
        this.f45004a.m58031a();
        this.f45019p = 0;
        this.f45020q = 0;
        this.f45021r = 0;
        this.f45022s = 0;
        this.f45027x = -1;
        this.f45028y = -1;
        this.f44996A = true;
        this.f45023t = Long.MIN_VALUE;
        this.f45025v = Long.MIN_VALUE;
        this.f45026w = Long.MIN_VALUE;
        this.f45029z = false;
        this.f45001F = false;
        this.f45006c.m50551f();
        if (z10) {
            this.f44998C = null;
            this.f44997B = true;
            this.f44999D = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m47459C(long j10) {
        this.f45023t = j10;
    }

    /* JADX INFO: renamed from: D */
    public final synchronized void m47460D(long j10) {
        if (this.f45024u == Long.MIN_VALUE) {
            return;
        }
        this.f45024u = Long.MIN_VALUE;
        this.f45027x = -1;
        this.f45028y = -1;
    }

    /* JADX INFO: renamed from: E */
    public final void m47461E() {
        int i10 = this.f45019p;
        int i11 = 0;
        if (i10 <= 0) {
            this.f45001F = false;
            this.f45003H = 0;
            return;
        }
        this.f44996A = false;
        int i12 = i10 - 1;
        this.f45002G = this.f45017n[m47500z(i12)];
        while (i12 >= 0) {
            if (Math.abs(this.f45017n[m47500z(i12)] - this.f45002G) > 1000) {
                break;
            }
            i11++;
            i12--;
        }
        this.f45003H = i11;
        this.f45001F = true;
    }

    /* JADX INFO: renamed from: F */
    public final int m47462F() {
        return this.f45020q + this.f45019p;
    }

    /* JADX INFO: renamed from: G */
    public final void m47463G(long j10) {
        int i10;
        long j11;
        if (this.f45019p == 0) {
            return;
        }
        g64.m49630a(j10 > m47470N());
        int i11 = this.f45019p;
        int iM47500z = m47500z(i11 - 1);
        while (true) {
            i10 = this.f45022s;
            if (i11 <= i10 || this.f45017n[iM47500z] < j10) {
                break;
            }
            i11--;
            iM47500z--;
            if (iM47500z == -1) {
                iM47500z = this.f45012i - 1;
            }
        }
        int i12 = this.f45020q;
        int i13 = i11 + i12;
        xz5 xz5Var = this.f45004a;
        int i14 = this.f45019p;
        int i15 = (i12 + i14) - i13;
        g64.m49630a(i15 >= 0 && i15 <= i14 - i10);
        int i16 = this.f45019p - i15;
        this.f45019p = i16;
        this.f45026w = Math.max(this.f45025v, m47499y(i16));
        this.f45029z = i15 == 0 && this.f45029z;
        int i17 = this.f45027x;
        if (i17 != -1 && i13 < i17) {
            this.f45027x = -1;
        }
        int i18 = this.f45028y;
        if (i18 != -1 && i13 < i18) {
            this.f45028y = -1;
        }
        this.f45006c.m50550e(i13);
        int i19 = this.f45019p;
        if (i19 != 0) {
            int iM47500z2 = m47500z(i19 - 1);
            j11 = this.f45014k[iM47500z2] + ((long) this.f45015l[iM47500z2]);
        } else {
            j11 = 0;
        }
        xz5Var.m58032b(j11);
    }

    /* JADX INFO: renamed from: H */
    public final void m47464H() {
        m47483i();
        m47491q();
    }

    /* JADX INFO: renamed from: I */
    public final void m47465I() throws IOException {
        bv5 bv5Var = this.f45011h;
        if (bv5Var != null) {
            throw bv5Var.mo47376k();
        }
    }

    /* JADX INFO: renamed from: J */
    public final int m47466J() {
        return this.f45020q;
    }

    /* JADX INFO: renamed from: K */
    public final int m47467K() {
        return this.f45020q + this.f45022s;
    }

    /* JADX INFO: renamed from: L */
    public final synchronized lv5 m47468L() {
        if (this.f44997B) {
            return null;
        }
        return this.f44998C;
    }

    /* JADX INFO: renamed from: M */
    public final synchronized long m47469M() {
        return this.f45026w;
    }

    /* JADX INFO: renamed from: N */
    public final synchronized long m47470N() {
        return Math.max(this.f45025v, m47499y(this.f45022s));
    }

    /* JADX INFO: renamed from: O */
    public final synchronized boolean m47471O() {
        return this.f45029z;
    }

    /* JADX INFO: renamed from: P */
    public final synchronized boolean m47472P(boolean z10) {
        int i10 = this.f45020q + this.f45022s;
        int i11 = this.f45027x;
        boolean z11 = true;
        if (i11 != -1 && i10 >= i11) {
            return true;
        }
        if (m47493s() && !m47494t()) {
            if (((a06) this.f45006c.m50546a(i10)).f42482a != this.f45010g) {
                return true;
            }
            return m47496v(m47500z(this.f45022s));
        }
        if (!z10 && !this.f45029z) {
            lv5 lv5Var = this.f44998C;
            if (lv5Var == null) {
                z11 = false;
            } else if (lv5Var == this.f45010g) {
                return false;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: Q */
    public final int m47473Q(dm5 dm5Var, wi5 wi5Var, int i10, boolean z10) {
        boolean z11 = (i10 & 2) != 0;
        yz5 yz5Var = this.f45005b;
        int iM47487m = m47487m(dm5Var, wi5Var, z11, z10, yz5Var);
        if (iM47487m != -4) {
            return iM47487m;
        }
        if (!wi5Var.m54706b()) {
            int i11 = i10 & 1;
            if ((i10 & 4) == 0) {
                xz5 xz5Var = this.f45004a;
                if (i11 != 0) {
                    xz5Var.m58035e(wi5Var, yz5Var);
                    return -4;
                }
                xz5Var.m58034d(wi5Var, yz5Var);
            } else if (i11 != 0) {
                return -4;
            }
            this.f45022s++;
        }
        return -4;
    }

    /* JADX INFO: renamed from: R */
    public final synchronized boolean m47474R(int i10) {
        int i11;
        int i12;
        m47486l();
        int i13 = this.f45020q;
        if (i10 >= i13 && i10 <= this.f45019p + i13 && (((i11 = this.f45027x) == -1 || i10 < i11) && ((i12 = this.f45028y) == -1 || i10 < i12))) {
            this.f45023t = Long.MIN_VALUE;
            this.f45022s = i10 - i13;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX INFO: renamed from: S */
    public final synchronized boolean m47475S(long j10, boolean z10) throws Throwable {
        Throwable th2;
        c06 c06Var;
        long j11;
        int iM47497w;
        try {
            try {
                m47486l();
                int iM47500z = m47500z(this.f45022s);
                long j12 = this.f45024u;
                long jMin = this.f45026w;
                if (j12 != Long.MIN_VALUE) {
                    try {
                        jMin = Math.min(jMin, j12);
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                if (m47493s() && j10 >= this.f45017n[iM47500z]) {
                    if (j10 > jMin) {
                        if (z10) {
                            z10 = true;
                        }
                    }
                    boolean z11 = this.f44999D;
                    int i10 = this.f45019p;
                    if (z11) {
                        int i11 = i10 - this.f45022s;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= i11) {
                                if (!z10) {
                                    c06Var = this;
                                    j11 = j10;
                                    iM47497w = -1;
                                    break;
                                }
                                j11 = j10;
                                iM47497w = i11;
                                c06Var = this;
                                break;
                            }
                            if (this.f45017n[iM47500z] >= j10) {
                                c06Var = this;
                                j11 = j10;
                                iM47497w = i12;
                                break;
                            }
                            iM47500z++;
                            if (iM47500z == this.f45012i) {
                                iM47500z = 0;
                            }
                            i12++;
                        }
                    } else {
                        int i13 = i10 - this.f45022s;
                        c06Var = this;
                        j11 = j10;
                        iM47497w = c06Var.m47497w(iM47500z, i13, j11, true);
                    }
                    if (iM47497w != -1) {
                        c06Var.f45023t = j11;
                        c06Var.f45022s += iM47497w;
                        return true;
                    }
                }
                return false;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: T */
    public final synchronized int m47476T(long j10, boolean z10) {
        Throwable th2;
        try {
            try {
                int i10 = this.f45022s;
                int iM47500z = m47500z(i10);
                if (!m47493s() || j10 < this.f45017n[iM47500z]) {
                    return 0;
                }
                if (j10 <= this.f45026w || !z10) {
                    int iM47497w = m47497w(iM47500z, this.f45019p - i10, j10, true);
                    if (iM47497w == -1) {
                        return 0;
                    }
                    return iM47497w;
                }
                try {
                    return this.f45019p - i10;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: U */
    public final synchronized void m47477U(int i10) {
        boolean z10 = false;
        if (i10 >= 0) {
            try {
                if (this.f45022s + i10 <= this.f45019p) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        g64.m49630a(z10);
        this.f45022s += i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: b */
    public final void mo47478b(lv5 lv5Var) {
        boolean zM47488n = m47488n(lv5Var);
        b06 b06Var = this.f45009f;
        if (b06Var == null || !zM47488n) {
            return;
        }
        b06Var.mo46788q(lv5Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: e */
    public final void mo47479e(long j10, int i10, int i11, int i12, C9218m7 c9218m7) {
        if (this.f45001F) {
            if (Math.abs(j10 - this.f45002G) <= 1000) {
                int i13 = this.f45003H;
                if (i13 > 1) {
                    this.f45003H = i13 - 1;
                } else {
                    this.f45001F = false;
                }
                m47485k(i11, i12);
                return;
            }
            if ((i10 & 1) == 0 || j10 <= this.f45026w + 1000) {
                m47485k(i11, i12);
                return;
            }
            this.f45001F = false;
        }
        int i14 = i10 & 1;
        if (this.f44996A) {
            if (i14 == 0) {
                m47485k(i11, i12);
                return;
            }
            this.f44996A = false;
        }
        if (this.f44999D) {
            if (j10 < this.f45023t) {
                m47485k(i11, i12);
                return;
            } else if (i14 == 0) {
                if (!this.f45000E) {
                    t82.m56035c("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.f44998C)));
                    this.f45000E = true;
                }
                i10 |= 1;
            }
        }
        m47492r(j10, i10, (this.f45004a.m58037g() - ((long) i11)) - ((long) i12), i11, c9218m7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: f */
    public final void mo47480f(rq2 rq2Var, int i10, int i11) {
        this.f45004a.m58039i(rq2Var, i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: g */
    public final int mo47481g(ti5 ti5Var, int i10, boolean z10, int i11) throws IOException {
        return this.f45004a.m58038h(ti5Var, i10, z10);
    }

    /* JADX INFO: renamed from: h */
    public final void m47482h(long j10, boolean z10, boolean z11) {
        this.f45004a.m58036f(m47489o(j10, false, z11));
    }

    /* JADX INFO: renamed from: i */
    public final void m47483i() {
        this.f45004a.m58036f(m47490p());
    }

    /* JADX INFO: renamed from: j */
    public final void m47484j(b06 b06Var) {
        this.f45009f = b06Var;
    }

    /* JADX INFO: renamed from: k */
    public final void m47485k(int i10, int i11) {
        if (i11 == 0) {
            xz5 xz5Var = this.f45004a;
            xz5Var.m58032b(xz5Var.m58037g() - ((long) i10));
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m47486l() {
        this.f45022s = 0;
        this.f45004a.m58033c();
    }

    /* JADX INFO: renamed from: m */
    public final synchronized int m47487m(dm5 dm5Var, wi5 wi5Var, boolean z10, boolean z11, yz5 yz5Var) {
        try {
            int i10 = this.f45020q + this.f45022s;
            int i11 = this.f45027x;
            boolean z12 = false;
            if (i11 != -1 && i10 >= i11) {
                z12 = true;
            }
            if (!m47493s() || m47494t() || z12) {
                if (!z11 && !this.f45029z && !z12) {
                    lv5 lv5Var = this.f44998C;
                    if (lv5Var != null && (z10 || lv5Var != this.f45010g)) {
                        m47495u(lv5Var, dm5Var);
                        return -5;
                    }
                }
                wi5Var.m54711g(4);
                wi5Var.f59111e = Long.MIN_VALUE;
                return -4;
            }
            lv5 lv5Var2 = ((a06) this.f45006c.m50546a(i10)).f42482a;
            if (!z10 && lv5Var2 == this.f45010g) {
                int iM47500z = m47500z(this.f45022s);
                if (m47496v(iM47500z)) {
                    wi5Var.m54711g(this.f45016m[iM47500z]);
                    if (this.f45022s == this.f45019p - 1 && (z11 || this.f45029z)) {
                        wi5Var.m54712h(536870912);
                    }
                    wi5Var.f59111e = this.f45017n[iM47500z];
                    yz5Var.f60630a = this.f45015l[iM47500z];
                    yz5Var.f60631b = this.f45014k[iM47500z];
                    yz5Var.f60632c = this.f45018o[iM47500z];
                    return -4;
                }
            }
            m47495u(lv5Var2, dm5Var);
            return -5;
            return -3;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: n */
    public final synchronized boolean m47488n(lv5 lv5Var) {
        try {
            this.f44997B = false;
            if (Objects.equals(lv5Var, this.f44998C)) {
                return false;
            }
            i06 i06Var = this.f45006c;
            if (i06Var.m50552g() || !((a06) i06Var.m50548c()).f42482a.equals(lv5Var)) {
                this.f44998C = lv5Var;
            } else {
                this.f44998C = ((a06) i06Var.m50548c()).f42482a;
            }
            boolean z10 = this.f44999D;
            lv5 lv5Var2 = this.f44998C;
            String str = lv5Var2.f52281p;
            this.f44999D = z10 & (C9676yh.m58228f(str) == 1 && C9676yh.m58226d(str, lv5Var2.f52276k));
            this.f45000E = false;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    /* JADX INFO: renamed from: o */
    public final synchronized long m47489o(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        try {
            try {
                int i10 = this.f45019p;
                if (i10 != 0) {
                    long[] jArr = this.f45017n;
                    int i11 = this.f45021r;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f45022s;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        int iM47497w = m47497w(i11, i10, j10, false);
                        if (iM47497w != -1) {
                            return m47498x(iM47497w);
                        }
                    }
                }
                return -1L;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized long m47490p() {
        int i10 = this.f45019p;
        if (i10 == 0) {
            return -1L;
        }
        return m47498x(i10);
    }

    /* JADX INFO: renamed from: q */
    public final void m47491q() {
        if (this.f45011h != null) {
            this.f45011h = null;
            this.f45010g = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final synchronized void m47492r(long j10, int i10, long j11, int i11, C9218m7 c9218m7) {
        int i12;
        try {
            int i13 = this.f45019p;
            if (i13 > 0) {
                int iM47500z = m47500z(i13 - 1);
                g64.m49630a(this.f45014k[iM47500z] + ((long) this.f45015l[iM47500z]) <= j11);
            }
            int i14 = 536870912 & i10;
            this.f45029z = i14 != 0;
            this.f45026w = Math.max(this.f45026w, j10);
            int i15 = this.f45020q;
            int i16 = this.f45019p;
            int i17 = i15 + i16;
            long j12 = this.f45024u;
            if (j12 != Long.MIN_VALUE && this.f45027x == -1) {
                if (j10 >= j12) {
                    int i18 = this.f45028y;
                    if (i18 == -1) {
                        this.f45028y = i17;
                        i18 = i17;
                    }
                    int i19 = (i17 - i18) + 1;
                    int i20 = i10 & 1;
                    lv5 lv5Var = this.f44998C;
                    int i21 = 16;
                    if (lv5Var != null && (i12 = lv5Var.f52283r) != -1) {
                        i21 = i12;
                    }
                    if (i19 >= i21 + 1 || i20 != 0 || i14 != 0) {
                        this.f45027x = i18;
                    }
                }
                this.f45028y = -1;
            }
            int iM47500z2 = m47500z(i16);
            this.f45017n[iM47500z2] = j10;
            this.f45014k[iM47500z2] = j11;
            this.f45015l[iM47500z2] = i11;
            this.f45016m[iM47500z2] = i10;
            this.f45018o[iM47500z2] = c9218m7;
            this.f45013j[iM47500z2] = 0;
            i06 i06Var = this.f45006c;
            if (i06Var.m50552g() || !((a06) i06Var.m50548c()).f42482a.equals(this.f44998C)) {
                lv5 lv5Var2 = this.f44998C;
                if (lv5Var2 == null) {
                    throw null;
                }
                i06Var.m50547b(this.f45020q + this.f45019p, new a06(lv5Var2, hv5.f49509a, null));
            }
            int i22 = this.f45019p + 1;
            this.f45019p = i22;
            int i23 = this.f45012i;
            if (i22 == i23) {
                int i24 = i23 + 1000;
                long[] jArr = new long[i24];
                long[] jArr2 = new long[i24];
                long[] jArr3 = new long[i24];
                int[] iArr = new int[i24];
                int[] iArr2 = new int[i24];
                C9218m7[] c9218m7Arr = new C9218m7[i24];
                int i25 = this.f45021r;
                int i26 = i23 - i25;
                System.arraycopy(this.f45014k, i25, jArr2, 0, i26);
                System.arraycopy(this.f45017n, this.f45021r, jArr3, 0, i26);
                System.arraycopy(this.f45016m, this.f45021r, iArr, 0, i26);
                System.arraycopy(this.f45015l, this.f45021r, iArr2, 0, i26);
                System.arraycopy(this.f45018o, this.f45021r, c9218m7Arr, 0, i26);
                System.arraycopy(this.f45013j, this.f45021r, jArr, 0, i26);
                int i27 = this.f45021r;
                System.arraycopy(this.f45014k, 0, jArr2, i26, i27);
                System.arraycopy(this.f45017n, 0, jArr3, i26, i27);
                System.arraycopy(this.f45016m, 0, iArr, i26, i27);
                System.arraycopy(this.f45015l, 0, iArr2, i26, i27);
                System.arraycopy(this.f45018o, 0, c9218m7Arr, i26, i27);
                System.arraycopy(this.f45013j, 0, jArr, i26, i27);
                this.f45014k = jArr2;
                this.f45017n = jArr3;
                this.f45016m = iArr;
                this.f45015l = iArr2;
                this.f45018o = c9218m7Arr;
                this.f45013j = jArr;
                this.f45021r = 0;
                this.f45012i = i24;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m47493s() {
        return this.f45022s != this.f45019p;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m47494t() {
        int i10;
        return this.f45027x == -1 && (i10 = this.f45028y) != -1 && this.f45020q + this.f45022s >= i10;
    }

    /* JADX INFO: renamed from: u */
    public final void m47495u(lv5 lv5Var, dm5 dm5Var) {
        lv5 lv5Var2 = this.f45010g;
        zzq zzqVar = lv5Var2 == null ? null : lv5Var2.f52285t;
        this.f45010g = lv5Var;
        zzq zzqVar2 = lv5Var.f52285t;
        iv5 iv5Var = this.f45007d;
        dm5Var.f46060b = lv5Var.m52486b(iv5Var.mo49461a(lv5Var));
        dm5Var.f46059a = this.f45011h;
        if (lv5Var2 == null || !Objects.equals(zzqVar, zzqVar2)) {
            bv5 bv5VarMo49462b = iv5Var.mo49462b(this.f45008e, lv5Var);
            this.f45011h = bv5VarMo49462b;
            dm5Var.f46059a = bv5VarMo49462b;
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m47496v(int i10) {
        if (this.f45011h == null) {
            return true;
        }
        int i11 = this.f45016m[i10];
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final int m47497w(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f45017n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f45016m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f45012i) {
                i10 = 0;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: x */
    public final long m47498x(int i10) {
        this.f45025v = Math.max(this.f45025v, m47499y(i10));
        this.f45019p -= i10;
        int i11 = this.f45020q + i10;
        this.f45020q = i11;
        int i12 = this.f45021r + i10;
        this.f45021r = i12;
        int i13 = this.f45012i;
        if (i12 >= i13) {
            this.f45021r = i12 - i13;
        }
        int i14 = this.f45022s - i10;
        this.f45022s = i14;
        if (i14 < 0) {
            this.f45022s = 0;
        }
        this.f45006c.m50549d(i11);
        if (this.f45019p != 0) {
            return this.f45014k[this.f45021r];
        }
        int i15 = this.f45021r;
        if (i15 == 0) {
            i15 = this.f45012i;
        }
        int i16 = i15 - 1;
        return this.f45014k[i16] + ((long) this.f45015l[i16]);
    }

    /* JADX INFO: renamed from: y */
    public final long m47499y(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iM47500z = m47500z(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f45017n[iM47500z]);
            if ((this.f45016m[iM47500z] & 1) != 0) {
                return jMax;
            }
            iM47500z--;
            if (iM47500z == -1) {
                iM47500z = this.f45012i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: z */
    public final int m47500z(int i10) {
        int i11 = this.f45021r + i10;
        int i12 = this.f45012i;
        return i11 < i12 ? i11 : i11 - i12;
    }
}

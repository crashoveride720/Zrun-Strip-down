package p603rc;

import id.InterfaceC14603q;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15714w;
import p640tb.C18769d3;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p701wb.C19692g;

/* JADX INFO: renamed from: rc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C18052c implements InterfaceC18078p, InterfaceC18078p.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18078p f92729a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18078p.a f92730b;

    /* JADX INFO: renamed from: c */
    public a[] f92731c = new a[0];

    /* JADX INFO: renamed from: d */
    public long f92732d;

    /* JADX INFO: renamed from: e */
    public long f92733e;

    /* JADX INFO: renamed from: f */
    public long f92734f;

    /* JADX INFO: renamed from: rc.c$a */
    public final class a implements InterfaceC18065i0 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18065i0 f92735a;

        /* JADX INFO: renamed from: b */
        public boolean f92736b;

        public a(InterfaceC18065i0 interfaceC18065i0) {
            this.f92735a = interfaceC18065i0;
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: a */
        public int mo88026a(C18827p1 c18827p1, C19692g c19692g, int i10) {
            if (C18052c.this.m88018l()) {
                return -3;
            }
            if (this.f92736b) {
                c19692g.m94176q(4);
                return -4;
            }
            int iMo88026a = this.f92735a.mo88026a(c18827p1, c19692g, i10);
            if (iMo88026a == -5) {
                C18822o1 c18822o1 = (C18822o1) C15678a.m80393e(c18827p1.f95686b);
                int i11 = c18822o1.f95598B;
                if (i11 != 0 || c18822o1.f95599C != 0) {
                    C18052c c18052c = C18052c.this;
                    if (c18052c.f92733e != 0) {
                        i11 = 0;
                    }
                    c18827p1.f95686b = c18822o1.m91414b().m91457N(i11).m91458O(c18052c.f92734f == Long.MIN_VALUE ? c18822o1.f95599C : 0).m91448E();
                }
                return -5;
            }
            C18052c c18052c2 = C18052c.this;
            long j10 = c18052c2.f92734f;
            if (j10 == Long.MIN_VALUE || ((iMo88026a != -4 || c19692g.f98373e < j10) && !(iMo88026a == -3 && c18052c2.mo88009c() == Long.MIN_VALUE && !c19692g.f98372d))) {
                return iMo88026a;
            }
            c19692g.mo76911f();
            c19692g.m94176q(4);
            this.f92736b = true;
            return -4;
        }

        /* JADX INFO: renamed from: b */
        public void m88027b() {
            this.f92736b = false;
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: c */
        public boolean mo88028c() {
            return !C18052c.this.m88018l() && this.f92735a.mo88028c();
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: d */
        public void mo88029d() throws IOException {
            this.f92735a.mo88029d();
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: e */
        public int mo88030e(long j10) {
            if (C18052c.this.m88018l()) {
                return -3;
            }
            return this.f92735a.mo88030e(j10);
        }
    }

    public C18052c(InterfaceC18078p interfaceC18078p, boolean z10, long j10, long j11) {
        this.f92729a = interfaceC18078p;
        this.f92732d = z10 ? j10 : -9223372036854775807L;
        this.f92733e = j10;
        this.f92734f = j11;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m88006q(long j10, InterfaceC14603q[] interfaceC14603qArr) {
        if (j10 != 0) {
            for (InterfaceC14603q interfaceC14603q : interfaceC14603qArr) {
                if (interfaceC14603q != null) {
                    C18822o1 c18822o1Mo75947k = interfaceC14603q.mo75947k();
                    if (!C15714w.m80728a(c18822o1Mo75947k.f95614l, c18822o1Mo75947k.f95611i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: a */
    public long mo88007a() {
        long jMo88007a = this.f92729a.mo88007a();
        if (jMo88007a != Long.MIN_VALUE) {
            long j10 = this.f92734f;
            if (j10 == Long.MIN_VALUE || jMo88007a < j10) {
                return jMo88007a;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: b */
    public boolean mo88008b() {
        return this.f92729a.mo88008b();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: c */
    public long mo88009c() {
        long jMo88009c = this.f92729a.mo88009c();
        if (jMo88009c != Long.MIN_VALUE) {
            long j10 = this.f92734f;
            if (j10 == Long.MIN_VALUE || jMo88009c < j10) {
                return jMo88009c;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: d */
    public void mo88010d(long j10) {
        this.f92729a.mo88010d(j10);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: e */
    public long mo88011e(long j10) {
        this.f92732d = -9223372036854775807L;
        boolean z10 = false;
        for (a aVar : this.f92731c) {
            if (aVar != null) {
                aVar.m88027b();
            }
        }
        long jMo88011e = this.f92729a.mo88011e(j10);
        if (jMo88011e == j10) {
            z10 = true;
        } else if (jMo88011e >= this.f92733e) {
            long j11 = this.f92734f;
            if (j11 == Long.MIN_VALUE || jMo88011e <= j11) {
                z10 = true;
            }
        }
        C15678a.m80394f(z10);
        return jMo88011e;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: g */
    public long mo88013g() {
        if (m88018l()) {
            long j10 = this.f92732d;
            this.f92732d = -9223372036854775807L;
            long jMo88013g = mo88013g();
            return jMo88013g != -9223372036854775807L ? jMo88013g : j10;
        }
        long jMo88013g2 = this.f92729a.mo88013g();
        if (jMo88013g2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        C15678a.m80394f(jMo88013g2 >= this.f92733e);
        long j11 = this.f92734f;
        C15678a.m80394f(j11 == Long.MIN_VALUE || jMo88013g2 <= j11);
        return jMo88013g2;
    }

    @Override // p603rc.InterfaceC18078p.a
    /* JADX INFO: renamed from: h */
    public void mo88014h(InterfaceC18078p interfaceC18078p) {
        ((InterfaceC18078p.a) C15678a.m80393e(this.f92730b)).mo88014h(this);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: i */
    public void mo88015i() throws IOException {
        this.f92729a.mo88015i();
    }

    /* JADX INFO: renamed from: j */
    public final C18769d3 m88016j(long j10, C18769d3 c18769d3) {
        long jM80648q = C15703m0.m80648q(c18769d3.f95329a, 0L, j10 - this.f92733e);
        long j11 = c18769d3.f95330b;
        long j12 = this.f92734f;
        long jM80648q2 = C15703m0.m80648q(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jM80648q == c18769d3.f95329a && jM80648q2 == c18769d3.f95330b) ? c18769d3 : new C18769d3(jM80648q, jM80648q2);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: k */
    public C18081q0 mo88017k() {
        return this.f92729a.mo88017k();
    }

    /* JADX INFO: renamed from: l */
    public boolean m88018l() {
        return this.f92732d != -9223372036854775807L;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: m */
    public void mo88019m(long j10, boolean z10) {
        this.f92729a.mo88019m(j10, z10);
    }

    @Override // p603rc.InterfaceC18067j0.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo88012f(InterfaceC18078p interfaceC18078p) {
        ((InterfaceC18078p.a) C15678a.m80393e(this.f92730b)).mo88012f(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: o */
    public long mo88021o(InterfaceC14603q[] interfaceC14603qArr, boolean[] zArr, InterfaceC18065i0[] interfaceC18065i0Arr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.f92731c = new a[interfaceC18065i0Arr.length];
        InterfaceC18065i0[] interfaceC18065i0Arr2 = new InterfaceC18065i0[interfaceC18065i0Arr.length];
        int i10 = 0;
        while (true) {
            InterfaceC18065i0 interfaceC18065i0 = null;
            if (i10 >= interfaceC18065i0Arr.length) {
                break;
            }
            a[] aVarArr = this.f92731c;
            a aVar = (a) interfaceC18065i0Arr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                interfaceC18065i0 = aVar.f92735a;
            }
            interfaceC18065i0Arr2[i10] = interfaceC18065i0;
            i10++;
        }
        long jMo88021o = this.f92729a.mo88021o(interfaceC14603qArr, zArr, interfaceC18065i0Arr2, zArr2, j10);
        if (m88018l()) {
            long j12 = this.f92733e;
            if (j10 == j12 && m88006q(j12, interfaceC14603qArr)) {
                j11 = jMo88021o;
            } else {
                j11 = -9223372036854775807L;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.f92732d = j11;
        if (jMo88021o != j10) {
            if (jMo88021o >= this.f92733e) {
                long j13 = this.f92734f;
                z10 = j13 == Long.MIN_VALUE || jMo88021o <= j13;
            }
        }
        C15678a.m80394f(z10);
        for (int i11 = 0; i11 < interfaceC18065i0Arr.length; i11++) {
            InterfaceC18065i0 interfaceC18065i1 = interfaceC18065i0Arr2[i11];
            a[] aVarArr2 = this.f92731c;
            if (interfaceC18065i1 == null) {
                aVarArr2[i11] = null;
            } else {
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f92735a != interfaceC18065i1) {
                    aVarArr2[i11] = new a(interfaceC18065i1);
                }
            }
            interfaceC18065i0Arr[i11] = this.f92731c[i11];
        }
        return jMo88021o;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: p */
    public void mo88022p(InterfaceC18078p.a aVar, long j10) {
        this.f92730b = aVar;
        this.f92729a.mo88022p(this, j10);
    }

    /* JADX INFO: renamed from: r */
    public void m88023r(long j10, long j11) {
        this.f92733e = j10;
        this.f92734f = j11;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: s */
    public boolean mo88024s(long j10) {
        return this.f92729a.mo88024s(j10);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: t */
    public long mo88025t(long j10, C18769d3 c18769d3) {
        long j11 = this.f92733e;
        if (j10 == j11) {
            return j11;
        }
        return this.f92729a.mo88025t(j10, m88016j(j10, c18769d3));
    }
}

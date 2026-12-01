package p603rc;

import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.InterfaceC8538d;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import com.google.android.exoplayer2.drm.InterfaceC8540f;
import java.io.IOException;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15314l;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p456ld.InterfaceC15692h;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p701wb.C19692g;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: rc.h0 */
/* JADX INFO: loaded from: classes3.dex */
public class C18063h0 implements InterfaceC20606y {

    /* JADX INFO: renamed from: A */
    public C18822o1 f92856A;

    /* JADX INFO: renamed from: B */
    public C18822o1 f92857B;

    /* JADX INFO: renamed from: C */
    public int f92858C;

    /* JADX INFO: renamed from: D */
    public boolean f92859D;

    /* JADX INFO: renamed from: E */
    public boolean f92860E;

    /* JADX INFO: renamed from: F */
    public long f92861F;

    /* JADX INFO: renamed from: G */
    public boolean f92862G;

    /* JADX INFO: renamed from: a */
    public final C18059f0 f92863a;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8540f f92866d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8539e.a f92867e;

    /* JADX INFO: renamed from: f */
    public d f92868f;

    /* JADX INFO: renamed from: g */
    public C18822o1 f92869g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8538d f92870h;

    /* JADX INFO: renamed from: p */
    public int f92878p;

    /* JADX INFO: renamed from: q */
    public int f92879q;

    /* JADX INFO: renamed from: r */
    public int f92880r;

    /* JADX INFO: renamed from: s */
    public int f92881s;

    /* JADX INFO: renamed from: w */
    public boolean f92885w;

    /* JADX INFO: renamed from: z */
    public boolean f92888z;

    /* JADX INFO: renamed from: b */
    public final b f92864b = new b();

    /* JADX INFO: renamed from: i */
    public int f92871i = 1000;

    /* JADX INFO: renamed from: j */
    public int[] f92872j = new int[1000];

    /* JADX INFO: renamed from: k */
    public long[] f92873k = new long[1000];

    /* JADX INFO: renamed from: n */
    public long[] f92876n = new long[1000];

    /* JADX INFO: renamed from: m */
    public int[] f92875m = new int[1000];

    /* JADX INFO: renamed from: l */
    public int[] f92874l = new int[1000];

    /* JADX INFO: renamed from: o */
    public InterfaceC20606y.a[] f92877o = new InterfaceC20606y.a[1000];

    /* JADX INFO: renamed from: c */
    public final C18073m0<c> f92865c = new C18073m0<>(new InterfaceC15692h() { // from class: rc.g0
        @Override // p456ld.InterfaceC15692h
        public final void accept(Object obj) {
            ((C18063h0.c) obj).f92893b.release();
        }
    });

    /* JADX INFO: renamed from: t */
    public long f92882t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u */
    public long f92883u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    public long f92884v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y */
    public boolean f92887y = true;

    /* JADX INFO: renamed from: x */
    public boolean f92886x = true;

    /* JADX INFO: renamed from: rc.h0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f92889a;

        /* JADX INFO: renamed from: b */
        public long f92890b;

        /* JADX INFO: renamed from: c */
        public InterfaceC20606y.a f92891c;
    }

    /* JADX INFO: renamed from: rc.h0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C18822o1 f92892a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8540f.b f92893b;

        public c(C18822o1 c18822o1, InterfaceC8540f.b bVar) {
            this.f92892a = c18822o1;
            this.f92893b = bVar;
        }
    }

    /* JADX INFO: renamed from: rc.h0$d */
    public interface d {
        /* JADX INFO: renamed from: q */
        void mo88068q(C18822o1 c18822o1);
    }

    public C18063h0(InterfaceC15294b interfaceC15294b, InterfaceC8540f interfaceC8540f, InterfaceC8539e.a aVar) {
        this.f92866d = interfaceC8540f;
        this.f92867e = aVar;
        this.f92863a = new C18059f0(interfaceC15294b);
    }

    /* JADX INFO: renamed from: k */
    public static C18063h0 m88125k(InterfaceC15294b interfaceC15294b, InterfaceC8540f interfaceC8540f, InterfaceC8539e.a aVar) {
        return new C18063h0(interfaceC15294b, (InterfaceC8540f) C15678a.m80393e(interfaceC8540f), (InterfaceC8539e.a) C15678a.m80393e(aVar));
    }

    /* JADX INFO: renamed from: A */
    public final int m88126A() {
        return this.f92879q + this.f92878p;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m88127B() {
        return this.f92881s != this.f92878p;
    }

    /* JADX INFO: renamed from: C */
    public final synchronized boolean m88128C() {
        return this.f92885w;
    }

    /* JADX INFO: renamed from: D */
    public synchronized boolean m88129D(boolean z10) {
        C18822o1 c18822o1;
        boolean z11 = true;
        if (m88127B()) {
            if (this.f92865c.m88198e(m88164w()).f92892a != this.f92869g) {
                return true;
            }
            return m88130E(m88165x(this.f92881s));
        }
        if (!z10 && !this.f92885w && ((c18822o1 = this.f92857B) == null || c18822o1 == this.f92869g)) {
            z11 = false;
        }
        return z11;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m88130E(int i10) {
        InterfaceC8538d interfaceC8538d = this.f92870h;
        if (interfaceC8538d == null || interfaceC8538d.getState() == 4) {
            return true;
        }
        return (this.f92875m[i10] & MemoryConstants.f12967GB) == 0 && this.f92870h.mo45084b();
    }

    /* JADX INFO: renamed from: F */
    public void m88131F() throws IOException {
        InterfaceC8538d interfaceC8538d = this.f92870h;
        if (interfaceC8538d != null && interfaceC8538d.getState() == 1) {
            throw ((InterfaceC8538d.a) C15678a.m80393e(this.f92870h.getError()));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m88132G(C18822o1 c18822o1, C18827p1 c18827p1) {
        C18822o1 c18822o2 = this.f92869g;
        boolean z10 = c18822o2 == null;
        DrmInitData drmInitData = z10 ? null : c18822o2.f95617o;
        this.f92869g = c18822o1;
        DrmInitData drmInitData2 = c18822o1.f95617o;
        InterfaceC8540f interfaceC8540f = this.f92866d;
        c18827p1.f95686b = interfaceC8540f != null ? c18822o1.m91415c(interfaceC8540f.mo45138e(c18822o1)) : c18822o1;
        c18827p1.f95685a = this.f92870h;
        if (this.f92866d == null) {
            return;
        }
        if (z10 || !C15703m0.m80620c(drmInitData, drmInitData2)) {
            InterfaceC8538d interfaceC8538d = this.f92870h;
            InterfaceC8538d interfaceC8538dMo45137d = this.f92866d.mo45137d(this.f92867e, c18822o1);
            this.f92870h = interfaceC8538dMo45137d;
            c18827p1.f95685a = interfaceC8538dMo45137d;
            if (interfaceC8538d != null) {
                interfaceC8538d.mo45089g(this.f92867e);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final synchronized int m88133H(C18827p1 c18827p1, C19692g c19692g, boolean z10, boolean z11, b bVar) {
        try {
            c19692g.f98372d = false;
            if (!m88127B()) {
                if (!z11 && !this.f92885w) {
                    C18822o1 c18822o1 = this.f92857B;
                    if (c18822o1 == null || (!z10 && c18822o1 == this.f92869g)) {
                        return -3;
                    }
                    m88132G((C18822o1) C15678a.m80393e(c18822o1), c18827p1);
                    return -5;
                }
                c19692g.m94176q(4);
                return -4;
            }
            C18822o1 c18822o2 = this.f92865c.m88198e(m88164w()).f92892a;
            if (!z10 && c18822o2 == this.f92869g) {
                int iM88165x = m88165x(this.f92881s);
                if (!m88130E(iM88165x)) {
                    c19692g.f98372d = true;
                    return -3;
                }
                c19692g.m94176q(this.f92875m[iM88165x]);
                long j10 = this.f92876n[iM88165x];
                c19692g.f98373e = j10;
                if (j10 < this.f92882t) {
                    c19692g.m94169e(Integer.MIN_VALUE);
                }
                bVar.f92889a = this.f92874l[iM88165x];
                bVar.f92890b = this.f92873k[iM88165x];
                bVar.f92891c = this.f92877o[iM88165x];
                return -4;
            }
            m88132G(c18822o2, c18827p1);
            return -5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: I */
    public void m88134I() {
        m88157p();
        m88137L();
    }

    /* JADX INFO: renamed from: J */
    public int m88135J(C18827p1 c18827p1, C19692g c19692g, int i10, boolean z10) {
        int iM88133H = m88133H(c18827p1, c19692g, (i10 & 2) != 0, z10, this.f92864b);
        if (iM88133H == -4 && !c19692g.m94174n()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                C18059f0 c18059f0 = this.f92863a;
                if (z11) {
                    c18059f0.m88112e(c19692g, this.f92864b);
                } else {
                    c18059f0.m88115l(c19692g, this.f92864b);
                }
            }
            if (!z11) {
                this.f92881s++;
            }
        }
        return iM88133H;
    }

    /* JADX INFO: renamed from: K */
    public void m88136K() {
        m88139N(true);
        m88137L();
    }

    /* JADX INFO: renamed from: L */
    public final void m88137L() {
        InterfaceC8538d interfaceC8538d = this.f92870h;
        if (interfaceC8538d != null) {
            interfaceC8538d.mo45089g(this.f92867e);
            this.f92870h = null;
            this.f92869g = null;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m88138M() {
        m88139N(false);
    }

    /* JADX INFO: renamed from: N */
    public void m88139N(boolean z10) {
        this.f92863a.m88116m();
        this.f92878p = 0;
        this.f92879q = 0;
        this.f92880r = 0;
        this.f92881s = 0;
        this.f92886x = true;
        this.f92882t = Long.MIN_VALUE;
        this.f92883u = Long.MIN_VALUE;
        this.f92884v = Long.MIN_VALUE;
        this.f92885w = false;
        this.f92865c.m88195b();
        if (z10) {
            this.f92856A = null;
            this.f92857B = null;
            this.f92887y = true;
        }
    }

    /* JADX INFO: renamed from: O */
    public final synchronized void m88140O() {
        this.f92881s = 0;
        this.f92863a.m88117n();
    }

    /* JADX INFO: renamed from: P */
    public final synchronized boolean m88141P(long j10, boolean z10) throws Throwable {
        try {
            try {
                m88140O();
                int iM88165x = m88165x(this.f92881s);
                if (!m88127B() || j10 < this.f92876n[iM88165x] || (j10 > this.f92884v && !z10)) {
                    return false;
                }
                int iM88159r = m88159r(iM88165x, this.f92878p - this.f92881s, j10, true);
                if (iM88159r == -1) {
                    return false;
                }
                this.f92882t = j10;
                this.f92881s += iM88159r;
                return true;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m88142Q(long j10) {
        this.f92882t = j10;
    }

    /* JADX INFO: renamed from: R */
    public final synchronized boolean m88143R(C18822o1 c18822o1) {
        try {
            this.f92887y = false;
            if (C15703m0.m80620c(c18822o1, this.f92857B)) {
                return false;
            }
            if (this.f92865c.m88200g() || !this.f92865c.m88199f().f92892a.equals(c18822o1)) {
                this.f92857B = c18822o1;
            } else {
                this.f92857B = this.f92865c.m88199f().f92892a;
            }
            C18822o1 c18822o2 = this.f92857B;
            this.f92859D = C15714w.m80728a(c18822o2.f95614l, c18822o2.f95611i);
            this.f92860E = false;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m88144S(d dVar) {
        this.f92868f = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: T */
    public final synchronized void m88145T(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f92881s + i10 <= this.f92878p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z10 = false;
        }
        C15678a.m80389a(z10);
        this.f92881s += i10;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: b */
    public void mo88146b(long j10, int i10, int i11, int i12, InterfaceC20606y.a aVar) {
        int i13;
        if (this.f92888z) {
            mo88149e((C18822o1) C15678a.m80396h(this.f92856A));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.f92886x) {
            if (!z10) {
                return;
            } else {
                this.f92886x = false;
            }
        }
        long j11 = this.f92861F + j10;
        if (!this.f92859D) {
            i13 = i10;
        } else {
            if (j11 < this.f92882t) {
                return;
            }
            if (i14 == 0) {
                if (!this.f92860E) {
                    String strValueOf = String.valueOf(this.f92857B);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50);
                    sb2.append("Overriding unexpected non-sync sample for format: ");
                    sb2.append(strValueOf);
                    C15710s.m80717i("SampleQueue", sb2.toString());
                    this.f92860E = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f92862G) {
            if (!z10 || !m88150h(j11)) {
                return;
            } else {
                this.f92862G = false;
            }
        }
        m88151i(j11, i13, (this.f92863a.m88111d() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: c */
    public final int mo88147c(InterfaceC15314l interfaceC15314l, int i10, boolean z10, int i11) throws IOException {
        return this.f92863a.m88118o(interfaceC15314l, i10, z10);
    }

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: d */
    public final void mo88148d(C15681b0 c15681b0, int i10, int i11) {
        this.f92863a.m88119p(c15681b0, i10);
    }

    @Override // p754yb.InterfaceC20606y
    /* JADX INFO: renamed from: e */
    public final void mo88149e(C18822o1 c18822o1) {
        C18822o1 c18822o1M88160s = m88160s(c18822o1);
        this.f92888z = false;
        this.f92856A = c18822o1;
        boolean zM88143R = m88143R(c18822o1M88160s);
        d dVar = this.f92868f;
        if (dVar == null || !zM88143R) {
            return;
        }
        dVar.mo88068q(c18822o1M88160s);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m88150h(long j10) {
        if (this.f92878p == 0) {
            return j10 > this.f92883u;
        }
        if (m88162u() >= j10) {
            return false;
        }
        m88158q(this.f92879q + m88152j(j10));
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m88151i(long j10, int i10, long j11, int i11, InterfaceC20606y.a aVar) {
        try {
            int i12 = this.f92878p;
            if (i12 > 0) {
                int iM88165x = m88165x(i12 - 1);
                C15678a.m80389a(this.f92873k[iM88165x] + ((long) this.f92874l[iM88165x]) <= j11);
            }
            this.f92885w = (536870912 & i10) != 0;
            this.f92884v = Math.max(this.f92884v, j10);
            int iM88165x2 = m88165x(this.f92878p);
            this.f92876n[iM88165x2] = j10;
            this.f92873k[iM88165x2] = j11;
            this.f92874l[iM88165x2] = i11;
            this.f92875m[iM88165x2] = i10;
            this.f92877o[iM88165x2] = aVar;
            this.f92872j[iM88165x2] = this.f92858C;
            if (this.f92865c.m88200g() || !this.f92865c.m88199f().f92892a.equals(this.f92857B)) {
                InterfaceC8540f interfaceC8540f = this.f92866d;
                this.f92865c.m88194a(m88126A(), new c((C18822o1) C15678a.m80393e(this.f92857B), interfaceC8540f != null ? interfaceC8540f.mo45135b(this.f92867e, this.f92857B) : InterfaceC8540f.b.f41850a));
            }
            int i13 = this.f92878p + 1;
            this.f92878p = i13;
            int i14 = this.f92871i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                int[] iArr = new int[i15];
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                int[] iArr2 = new int[i15];
                int[] iArr3 = new int[i15];
                InterfaceC20606y.a[] aVarArr = new InterfaceC20606y.a[i15];
                int i16 = this.f92880r;
                int i17 = i14 - i16;
                System.arraycopy(this.f92873k, i16, jArr, 0, i17);
                System.arraycopy(this.f92876n, this.f92880r, jArr2, 0, i17);
                System.arraycopy(this.f92875m, this.f92880r, iArr2, 0, i17);
                System.arraycopy(this.f92874l, this.f92880r, iArr3, 0, i17);
                System.arraycopy(this.f92877o, this.f92880r, aVarArr, 0, i17);
                System.arraycopy(this.f92872j, this.f92880r, iArr, 0, i17);
                int i18 = this.f92880r;
                System.arraycopy(this.f92873k, 0, jArr, i17, i18);
                System.arraycopy(this.f92876n, 0, jArr2, i17, i18);
                System.arraycopy(this.f92875m, 0, iArr2, i17, i18);
                System.arraycopy(this.f92874l, 0, iArr3, i17, i18);
                System.arraycopy(this.f92877o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f92872j, 0, iArr, i17, i18);
                this.f92873k = jArr;
                this.f92876n = jArr2;
                this.f92875m = iArr2;
                this.f92874l = iArr3;
                this.f92877o = aVarArr;
                this.f92872j = iArr;
                this.f92880r = 0;
                this.f92871i = i15;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m88152j(long j10) {
        int i10 = this.f92878p;
        int iM88165x = m88165x(i10 - 1);
        while (i10 > this.f92881s && this.f92876n[iM88165x] >= j10) {
            i10--;
            iM88165x--;
            if (iM88165x == -1) {
                iM88165x = this.f92871i - 1;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: l */
    public final synchronized long m88153l(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        try {
            try {
                int i10 = this.f92878p;
                if (i10 != 0) {
                    long[] jArr = this.f92876n;
                    int i11 = this.f92880r;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f92881s;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        int iM88159r = m88159r(i11, i10, j10, z10);
                        if (iM88159r == -1) {
                            return -1L;
                        }
                        return m88155n(iM88159r);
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
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final synchronized long m88154m() {
        int i10 = this.f92878p;
        if (i10 == 0) {
            return -1L;
        }
        return m88155n(i10);
    }

    /* JADX INFO: renamed from: n */
    public final long m88155n(int i10) {
        this.f92883u = Math.max(this.f92883u, m88163v(i10));
        this.f92878p -= i10;
        int i11 = this.f92879q + i10;
        this.f92879q = i11;
        int i12 = this.f92880r + i10;
        this.f92880r = i12;
        int i13 = this.f92871i;
        if (i12 >= i13) {
            this.f92880r = i12 - i13;
        }
        int i14 = this.f92881s - i10;
        this.f92881s = i14;
        if (i14 < 0) {
            this.f92881s = 0;
        }
        this.f92865c.m88197d(i11);
        if (this.f92878p != 0) {
            return this.f92873k[this.f92880r];
        }
        int i15 = this.f92880r;
        if (i15 == 0) {
            i15 = this.f92871i;
        }
        int i16 = i15 - 1;
        return this.f92873k[i16] + ((long) this.f92874l[i16]);
    }

    /* JADX INFO: renamed from: o */
    public final void m88156o(long j10, boolean z10, boolean z11) {
        this.f92863a.m88110b(m88153l(j10, z10, z11));
    }

    /* JADX INFO: renamed from: p */
    public final void m88157p() {
        this.f92863a.m88110b(m88154m());
    }

    /* JADX INFO: renamed from: q */
    public final long m88158q(int i10) {
        int iM88126A = m88126A() - i10;
        boolean z10 = false;
        C15678a.m80389a(iM88126A >= 0 && iM88126A <= this.f92878p - this.f92881s);
        int i11 = this.f92878p - iM88126A;
        this.f92878p = i11;
        this.f92884v = Math.max(this.f92883u, m88163v(i11));
        if (iM88126A == 0 && this.f92885w) {
            z10 = true;
        }
        this.f92885w = z10;
        this.f92865c.m88196c(i10);
        int i12 = this.f92878p;
        if (i12 == 0) {
            return 0L;
        }
        int iM88165x = m88165x(i12 - 1);
        return this.f92873k[iM88165x] + ((long) this.f92874l[iM88165x]);
    }

    /* JADX INFO: renamed from: r */
    public final int m88159r(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f92876n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f92875m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f92871i) {
                i10 = 0;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: s */
    public C18822o1 m88160s(C18822o1 c18822o1) {
        return (this.f92861F == 0 || c18822o1.f95618p == Long.MAX_VALUE) ? c18822o1 : c18822o1.m91414b().m91478i0(c18822o1.f95618p + this.f92861F).m91448E();
    }

    /* JADX INFO: renamed from: t */
    public final synchronized long m88161t() {
        return this.f92884v;
    }

    /* JADX INFO: renamed from: u */
    public final synchronized long m88162u() {
        return Math.max(this.f92883u, m88163v(this.f92881s));
    }

    /* JADX INFO: renamed from: v */
    public final long m88163v(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iM88165x = m88165x(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f92876n[iM88165x]);
            if ((this.f92875m[iM88165x] & 1) != 0) {
                return jMax;
            }
            iM88165x--;
            if (iM88165x == -1) {
                iM88165x = this.f92871i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: w */
    public final int m88164w() {
        return this.f92879q + this.f92881s;
    }

    /* JADX INFO: renamed from: x */
    public final int m88165x(int i10) {
        int i11 = this.f92880r + i10;
        int i12 = this.f92871i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    /* JADX INFO: renamed from: y */
    public final synchronized int m88166y(long j10, boolean z10) throws Throwable {
        Throwable th2;
        try {
            try {
                int iM88165x = m88165x(this.f92881s);
                if (!m88127B() || j10 < this.f92876n[iM88165x]) {
                    return 0;
                }
                if (j10 <= this.f92884v || !z10) {
                    int iM88159r = m88159r(iM88165x, this.f92878p - this.f92881s, j10, true);
                    if (iM88159r == -1) {
                        return 0;
                    }
                    return iM88159r;
                }
                try {
                    return this.f92878p - this.f92881s;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: z */
    public final synchronized C18822o1 m88167z() {
        return this.f92887y ? null : this.f92857B;
    }
}

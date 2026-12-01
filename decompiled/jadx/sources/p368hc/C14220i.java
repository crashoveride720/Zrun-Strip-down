package p368hc;

import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import java.util.Arrays;
import java.util.Collections;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19284a;
import p754yb.C20588g;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C14220i implements InterfaceC14227m {

    /* JADX INFO: renamed from: v */
    public static final byte[] f78456v = {CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 68, CommandCode.COMMAND_REQ_TEMP_TEST};

    /* JADX INFO: renamed from: a */
    public final boolean f78457a;

    /* JADX INFO: renamed from: b */
    public final C15679a0 f78458b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f78459c;

    /* JADX INFO: renamed from: d */
    public final String f78460d;

    /* JADX INFO: renamed from: e */
    public String f78461e;

    /* JADX INFO: renamed from: f */
    public InterfaceC20606y f78462f;

    /* JADX INFO: renamed from: g */
    public InterfaceC20606y f78463g;

    /* JADX INFO: renamed from: h */
    public int f78464h;

    /* JADX INFO: renamed from: i */
    public int f78465i;

    /* JADX INFO: renamed from: j */
    public int f78466j;

    /* JADX INFO: renamed from: k */
    public boolean f78467k;

    /* JADX INFO: renamed from: l */
    public boolean f78468l;

    /* JADX INFO: renamed from: m */
    public int f78469m;

    /* JADX INFO: renamed from: n */
    public int f78470n;

    /* JADX INFO: renamed from: o */
    public int f78471o;

    /* JADX INFO: renamed from: p */
    public boolean f78472p;

    /* JADX INFO: renamed from: q */
    public long f78473q;

    /* JADX INFO: renamed from: r */
    public int f78474r;

    /* JADX INFO: renamed from: s */
    public long f78475s;

    /* JADX INFO: renamed from: t */
    public InterfaceC20606y f78476t;

    /* JADX INFO: renamed from: u */
    public long f78477u;

    public C14220i(boolean z10, String str) {
        this.f78458b = new C15679a0(new byte[7]);
        this.f78459c = new C15681b0(Arrays.copyOf(f78456v, 10));
        m74776s();
        this.f78469m = -1;
        this.f78470n = -1;
        this.f78473q = -9223372036854775807L;
        this.f78475s = -9223372036854775807L;
        this.f78457a = z10;
        this.f78460d = str;
    }

    /* JADX INFO: renamed from: i */
    private boolean m74763i(C15681b0 c15681b0, byte[] bArr, int i10) {
        int iMin = Math.min(c15681b0.m80436a(), i10 - this.f78465i);
        c15681b0.m80445j(bArr, this.f78465i, iMin);
        int i11 = this.f78465i + iMin;
        this.f78465i = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m74764m(int i10) {
        return (i10 & 65526) == 65520;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78475s = -9223372036854775807L;
        m74774q();
    }

    /* JADX INFO: renamed from: b */
    public final void m74765b() {
        C15678a.m80393e(this.f78462f);
        C15703m0.m80634j(this.f78476t);
        C15703m0.m80634j(this.f78463g);
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) throws C18798j2 {
        m74765b();
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78464h;
            if (i10 == 0) {
                m74768j(c15681b0);
            } else if (i10 == 1) {
                m74766g(c15681b0);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (m74763i(c15681b0, this.f78458b.f83766a, this.f78467k ? 7 : 5)) {
                        m74771n();
                    }
                } else {
                    if (i10 != 4) {
                        C11759a0.m64510a();
                        return;
                    }
                    m74773p(c15681b0);
                }
            } else if (m74763i(c15681b0, this.f78459c.m80439d(), 10)) {
                m74772o();
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78475s = j10;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        this.f78461e = dVar.m74784b();
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 1);
        this.f78462f = interfaceC20606yMo9215l;
        this.f78476t = interfaceC20606yMo9215l;
        if (!this.f78457a) {
            this.f78463g = new C20588g();
            return;
        }
        dVar.m74783a();
        InterfaceC20606y interfaceC20606yMo9215l2 = interfaceC20591j.mo9215l(dVar.m74785c(), 5);
        this.f78463g = interfaceC20606yMo9215l2;
        interfaceC20606yMo9215l2.mo88149e(new C18822o1.b().m91462S(dVar.m74784b()).m91474e0("application/id3").m91448E());
    }

    /* JADX INFO: renamed from: g */
    public final void m74766g(C15681b0 c15681b0) {
        if (c15681b0.m80436a() == 0) {
            return;
        }
        this.f78458b.f83766a[0] = c15681b0.m80439d()[c15681b0.m80440e()];
        this.f78458b.m80413p(2);
        int iM80405h = this.f78458b.m80405h(4);
        int i10 = this.f78470n;
        if (i10 != -1 && iM80405h != i10) {
            m74774q();
            return;
        }
        if (!this.f78468l) {
            this.f78468l = true;
            this.f78469m = this.f78471o;
            this.f78470n = iM80405h;
        }
        m74777t();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m74767h(C15681b0 c15681b0, int i10) {
        c15681b0.m80434P(i10 + 1);
        if (!m74780w(c15681b0, this.f78458b.f83766a, 1)) {
            return false;
        }
        this.f78458b.m80413p(4);
        int iM80405h = this.f78458b.m80405h(1);
        int i11 = this.f78469m;
        if (i11 != -1 && iM80405h != i11) {
            return false;
        }
        if (this.f78470n != -1) {
            if (!m74780w(c15681b0, this.f78458b.f83766a, 1)) {
                return true;
            }
            this.f78458b.m80413p(2);
            if (this.f78458b.m80405h(4) != this.f78470n) {
                return false;
            }
            c15681b0.m80434P(i10 + 2);
        }
        if (!m74780w(c15681b0, this.f78458b.f83766a, 4)) {
            return true;
        }
        this.f78458b.m80413p(14);
        int iM80405h2 = this.f78458b.m80405h(13);
        if (iM80405h2 < 7) {
            return false;
        }
        byte[] bArrM80439d = c15681b0.m80439d();
        int iM80441f = c15681b0.m80441f();
        int i12 = i10 + iM80405h2;
        if (i12 >= iM80441f) {
            return true;
        }
        byte b10 = bArrM80439d[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iM80441f) {
                return true;
            }
            return m74770l((byte) -1, bArrM80439d[i13]) && ((bArrM80439d[i13] & 8) >> 3) == iM80405h;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iM80441f) {
            return true;
        }
        if (bArrM80439d[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iM80441f || bArrM80439d[i15] == 51;
    }

    /* JADX INFO: renamed from: j */
    public final void m74768j(C15681b0 c15681b0) {
        byte[] bArrM80439d = c15681b0.m80439d();
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        while (iM80440e < iM80441f) {
            int i10 = iM80440e + 1;
            byte b10 = bArrM80439d[iM80440e];
            int i11 = b10 & 255;
            if (this.f78466j == 512 && m74770l((byte) -1, (byte) i11) && (this.f78468l || m74767h(c15681b0, iM80440e - 1))) {
                this.f78471o = (b10 & 8) >> 3;
                this.f78467k = (b10 & 1) == 0;
                if (this.f78468l) {
                    m74777t();
                } else {
                    m74775r();
                }
                c15681b0.m80434P(i10);
                return;
            }
            int i12 = this.f78466j;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f78466j = LogType.UNEXP_OTHER;
            } else if (i13 == 511) {
                this.f78466j = 512;
            } else if (i13 == 836) {
                this.f78466j = 1024;
            } else if (i13 == 1075) {
                m74778u();
                c15681b0.m80434P(i10);
                return;
            } else if (i12 != 256) {
                this.f78466j = 256;
            }
            iM80440e = i10;
        }
        c15681b0.m80434P(iM80440e);
    }

    /* JADX INFO: renamed from: k */
    public long m74769k() {
        return this.f78473q;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m74770l(byte b10, byte b11) {
        return m74764m(((b10 & 255) << 8) | (b11 & 255));
    }

    /* JADX INFO: renamed from: n */
    public final void m74771n() throws C18798j2 {
        this.f78458b.m80413p(0);
        boolean z10 = this.f78472p;
        C15679a0 c15679a0 = this.f78458b;
        if (z10) {
            c15679a0.m80415r(10);
        } else {
            int i10 = 2;
            int iM80405h = c15679a0.m80405h(2) + 1;
            if (iM80405h != 2) {
                StringBuilder sb2 = new StringBuilder(61);
                sb2.append("Detected audio object type: ");
                sb2.append(iM80405h);
                sb2.append(", but assuming AAC LC.");
                C15710s.m80717i("AdtsReader", sb2.toString());
            } else {
                i10 = iM80405h;
            }
            this.f78458b.m80415r(5);
            byte[] bArrM93138a = C19284a.m93138a(i10, this.f78470n, this.f78458b.m80405h(3));
            C19284a.b bVarM93142e = C19284a.m93142e(bArrM93138a);
            C18822o1 c18822o1M91448E = new C18822o1.b().m91462S(this.f78461e).m91474e0("audio/mp4a-latm").m91452I(bVarM93142e.f97416c).m91451H(bVarM93142e.f97415b).m91475f0(bVarM93142e.f97414a).m91463T(Collections.singletonList(bArrM93138a)).m91465V(this.f78460d).m91448E();
            this.f78473q = 1024000000 / ((long) c18822o1M91448E.f95628z);
            this.f78462f.mo88149e(c18822o1M91448E);
            this.f78472p = true;
        }
        this.f78458b.m80415r(4);
        int iM80405h2 = this.f78458b.m80405h(13);
        int i11 = iM80405h2 - 7;
        if (this.f78467k) {
            i11 = iM80405h2 - 9;
        }
        m74779v(this.f78462f, this.f78473q, 0, i11);
    }

    /* JADX INFO: renamed from: o */
    public final void m74772o() {
        this.f78463g.m97150a(this.f78459c, 10);
        this.f78459c.m80434P(6);
        m74779v(this.f78463g, 0L, 10, this.f78459c.m80421C() + 10);
    }

    /* JADX INFO: renamed from: p */
    public final void m74773p(C15681b0 c15681b0) {
        int iMin = Math.min(c15681b0.m80436a(), this.f78474r - this.f78465i);
        this.f78476t.m97150a(c15681b0, iMin);
        int i10 = this.f78465i + iMin;
        this.f78465i = i10;
        int i11 = this.f78474r;
        if (i10 == i11) {
            long j10 = this.f78475s;
            if (j10 != -9223372036854775807L) {
                this.f78476t.mo88146b(j10, 1, i11, 0, null);
                this.f78475s += this.f78477u;
            }
            m74776s();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m74774q() {
        this.f78468l = false;
        m74776s();
    }

    /* JADX INFO: renamed from: r */
    public final void m74775r() {
        this.f78464h = 1;
        this.f78465i = 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m74776s() {
        this.f78464h = 0;
        this.f78465i = 0;
        this.f78466j = 256;
    }

    /* JADX INFO: renamed from: t */
    public final void m74777t() {
        this.f78464h = 3;
        this.f78465i = 0;
    }

    /* JADX INFO: renamed from: u */
    public final void m74778u() {
        this.f78464h = 2;
        this.f78465i = f78456v.length;
        this.f78474r = 0;
        this.f78459c.m80434P(0);
    }

    /* JADX INFO: renamed from: v */
    public final void m74779v(InterfaceC20606y interfaceC20606y, long j10, int i10, int i11) {
        this.f78464h = 4;
        this.f78465i = i10;
        this.f78476t = interfaceC20606y;
        this.f78477u = j10;
        this.f78474r = i11;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m74780w(C15681b0 c15681b0, byte[] bArr, int i10) {
        if (c15681b0.m80436a() < i10) {
            return false;
        }
        c15681b0.m80445j(bArr, 0, i10);
        return true;
    }

    public C14220i(boolean z10) {
        this(z10, null);
    }
}

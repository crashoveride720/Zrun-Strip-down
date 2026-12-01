package p368hc;

import com.umeng.analytics.pro.C11759a0;
import java.util.Collections;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19284a;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C14233s implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final String f78641a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78642b;

    /* JADX INFO: renamed from: c */
    public final C15679a0 f78643c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20606y f78644d;

    /* JADX INFO: renamed from: e */
    public String f78645e;

    /* JADX INFO: renamed from: f */
    public C18822o1 f78646f;

    /* JADX INFO: renamed from: g */
    public int f78647g;

    /* JADX INFO: renamed from: h */
    public int f78648h;

    /* JADX INFO: renamed from: i */
    public int f78649i;

    /* JADX INFO: renamed from: j */
    public int f78650j;

    /* JADX INFO: renamed from: k */
    public long f78651k;

    /* JADX INFO: renamed from: l */
    public boolean f78652l;

    /* JADX INFO: renamed from: m */
    public int f78653m;

    /* JADX INFO: renamed from: n */
    public int f78654n;

    /* JADX INFO: renamed from: o */
    public int f78655o;

    /* JADX INFO: renamed from: p */
    public boolean f78656p;

    /* JADX INFO: renamed from: q */
    public long f78657q;

    /* JADX INFO: renamed from: r */
    public int f78658r;

    /* JADX INFO: renamed from: s */
    public long f78659s;

    /* JADX INFO: renamed from: t */
    public int f78660t;

    /* JADX INFO: renamed from: u */
    public String f78661u;

    public C14233s(String str) {
        this.f78641a = str;
        C15681b0 c15681b0 = new C15681b0(1024);
        this.f78642b = c15681b0;
        this.f78643c = new C15679a0(c15681b0.m80439d());
        this.f78651k = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public static long m74845b(C15679a0 c15679a0) {
        return c15679a0.m80405h((c15679a0.m80405h(2) + 1) * 8);
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78647g = 0;
        this.f78651k = -9223372036854775807L;
        this.f78652l = false;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) throws C18798j2 {
        C15678a.m80396h(this.f78644d);
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78647g;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iM80422D = c15681b0.m80422D();
                    if ((iM80422D & 224) == 224) {
                        this.f78650j = iM80422D;
                        this.f78647g = 2;
                    } else if (iM80422D != 86) {
                        this.f78647g = 0;
                    }
                } else if (i10 == 2) {
                    int iM80422D2 = ((this.f78650j & (-225)) << 8) | c15681b0.m80422D();
                    this.f78649i = iM80422D2;
                    if (iM80422D2 > this.f78642b.m80439d().length) {
                        m74852m(this.f78649i);
                    }
                    this.f78648h = 0;
                    this.f78647g = 3;
                } else {
                    if (i10 != 3) {
                        C11759a0.m64510a();
                        return;
                    }
                    int iMin = Math.min(c15681b0.m80436a(), this.f78649i - this.f78648h);
                    c15681b0.m80445j(this.f78643c.f83766a, this.f78648h, iMin);
                    int i11 = this.f78648h + iMin;
                    this.f78648h = i11;
                    if (i11 == this.f78649i) {
                        this.f78643c.m80413p(0);
                        m74846g(this.f78643c);
                        this.f78647g = 0;
                    }
                }
            } else if (c15681b0.m80422D() == 86) {
                this.f78647g = 1;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78651k = j10;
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
        this.f78644d = interfaceC20591j.mo9215l(dVar.m74785c(), 1);
        this.f78645e = dVar.m74784b();
    }

    /* JADX INFO: renamed from: g */
    public final void m74846g(C15679a0 c15679a0) throws C18798j2 {
        if (!c15679a0.m80404g()) {
            this.f78652l = true;
            m74851l(c15679a0);
        } else if (!this.f78652l) {
            return;
        }
        if (this.f78653m != 0) {
            throw C18798j2.m91184a(null, null);
        }
        if (this.f78654n != 0) {
            throw C18798j2.m91184a(null, null);
        }
        m74850k(c15679a0, m74849j(c15679a0));
        if (this.f78656p) {
            c15679a0.m80415r((int) this.f78657q);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m74847h(C15679a0 c15679a0) throws C18798j2 {
        int iM80399b = c15679a0.m80399b();
        C19284a.b bVarM93141d = C19284a.m93141d(c15679a0, true);
        this.f78661u = bVarM93141d.f97416c;
        this.f78658r = bVarM93141d.f97414a;
        this.f78660t = bVarM93141d.f97415b;
        return iM80399b - c15679a0.m80399b();
    }

    /* JADX INFO: renamed from: i */
    public final void m74848i(C15679a0 c15679a0) {
        int iM80405h = c15679a0.m80405h(3);
        this.f78655o = iM80405h;
        if (iM80405h == 0) {
            c15679a0.m80415r(8);
            return;
        }
        if (iM80405h == 1) {
            c15679a0.m80415r(9);
            return;
        }
        if (iM80405h == 3 || iM80405h == 4 || iM80405h == 5) {
            c15679a0.m80415r(6);
        } else if (iM80405h == 6 || iM80405h == 7) {
            c15679a0.m80415r(1);
        } else {
            C11759a0.m64510a();
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m74849j(C15679a0 c15679a0) throws C18798j2 {
        int iM80405h;
        if (this.f78655o != 0) {
            throw C18798j2.m91184a(null, null);
        }
        int i10 = 0;
        do {
            iM80405h = c15679a0.m80405h(8);
            i10 += iM80405h;
        } while (iM80405h == 255);
        return i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m74850k(C15679a0 c15679a0, int i10) {
        int iM80402e = c15679a0.m80402e();
        int i11 = iM80402e & 7;
        C15681b0 c15681b0 = this.f78642b;
        if (i11 == 0) {
            c15681b0.m80434P(iM80402e >> 3);
        } else {
            c15679a0.m80406i(c15681b0.m80439d(), 0, i10 * 8);
            this.f78642b.m80434P(0);
        }
        this.f78644d.m97150a(this.f78642b, i10);
        long j10 = this.f78651k;
        if (j10 != -9223372036854775807L) {
            this.f78644d.mo88146b(j10, 1, i10, 0, null);
            this.f78651k += this.f78659s;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m74851l(C15679a0 c15679a0) throws C18798j2 {
        boolean zM80404g;
        int iM80405h = c15679a0.m80405h(1);
        int iM80405h2 = iM80405h == 1 ? c15679a0.m80405h(1) : 0;
        this.f78653m = iM80405h2;
        if (iM80405h2 != 0) {
            throw C18798j2.m91184a(null, null);
        }
        if (iM80405h == 1) {
            m74845b(c15679a0);
        }
        if (!c15679a0.m80404g()) {
            throw C18798j2.m91184a(null, null);
        }
        this.f78654n = c15679a0.m80405h(6);
        int iM80405h3 = c15679a0.m80405h(4);
        int iM80405h4 = c15679a0.m80405h(3);
        if (iM80405h3 != 0 || iM80405h4 != 0) {
            throw C18798j2.m91184a(null, null);
        }
        if (iM80405h == 0) {
            int iM80402e = c15679a0.m80402e();
            int iM74847h = m74847h(c15679a0);
            c15679a0.m80413p(iM80402e);
            byte[] bArr = new byte[(iM74847h + 7) / 8];
            c15679a0.m80406i(bArr, 0, iM74847h);
            C18822o1 c18822o1M91448E = new C18822o1.b().m91462S(this.f78645e).m91474e0("audio/mp4a-latm").m91452I(this.f78661u).m91451H(this.f78660t).m91475f0(this.f78658r).m91463T(Collections.singletonList(bArr)).m91465V(this.f78641a).m91448E();
            if (!c18822o1M91448E.equals(this.f78646f)) {
                this.f78646f = c18822o1M91448E;
                this.f78659s = 1024000000 / ((long) c18822o1M91448E.f95628z);
                this.f78644d.mo88149e(c18822o1M91448E);
            }
        } else {
            c15679a0.m80415r(((int) m74845b(c15679a0)) - m74847h(c15679a0));
        }
        m74848i(c15679a0);
        boolean zM80404g2 = c15679a0.m80404g();
        this.f78656p = zM80404g2;
        this.f78657q = 0L;
        if (zM80404g2) {
            if (iM80405h == 1) {
                this.f78657q = m74845b(c15679a0);
            } else {
                do {
                    zM80404g = c15679a0.m80404g();
                    this.f78657q = (this.f78657q << 8) + ((long) c15679a0.m80405h(8));
                } while (zM80404g);
            }
        }
        if (c15679a0.m80404g()) {
            c15679a0.m80415r(8);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m74852m(int i10) {
        this.f78642b.m80430L(i10);
        this.f78643c.m80411n(this.f78642b.m80439d());
    }
}

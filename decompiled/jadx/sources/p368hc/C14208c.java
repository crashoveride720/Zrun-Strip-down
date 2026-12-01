package p368hc;

import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p640tb.C18822o1;
import p679vb.C19286b;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C14208c implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final C15679a0 f78366a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78367b;

    /* JADX INFO: renamed from: c */
    public final String f78368c;

    /* JADX INFO: renamed from: d */
    public String f78369d;

    /* JADX INFO: renamed from: e */
    public InterfaceC20606y f78370e;

    /* JADX INFO: renamed from: f */
    public int f78371f;

    /* JADX INFO: renamed from: g */
    public int f78372g;

    /* JADX INFO: renamed from: h */
    public boolean f78373h;

    /* JADX INFO: renamed from: i */
    public long f78374i;

    /* JADX INFO: renamed from: j */
    public C18822o1 f78375j;

    /* JADX INFO: renamed from: k */
    public int f78376k;

    /* JADX INFO: renamed from: l */
    public long f78377l;

    public C14208c(String str) {
        C15679a0 c15679a0 = new C15679a0(new byte[128]);
        this.f78366a = c15679a0;
        this.f78367b = new C15681b0(c15679a0.f83766a);
        this.f78371f = 0;
        this.f78377l = -9223372036854775807L;
        this.f78368c = str;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78371f = 0;
        this.f78372g = 0;
        this.f78373h = false;
        this.f78377l = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m74708b(C15681b0 c15681b0, byte[] bArr, int i10) {
        int iMin = Math.min(c15681b0.m80436a(), i10 - this.f78372g);
        c15681b0.m80445j(bArr, this.f78372g, iMin);
        int i11 = this.f78372g + iMin;
        this.f78372g = i11;
        return i11 == i10;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        C15678a.m80396h(this.f78370e);
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78371f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c15681b0.m80436a(), this.f78376k - this.f78372g);
                        this.f78370e.m97150a(c15681b0, iMin);
                        int i11 = this.f78372g + iMin;
                        this.f78372g = i11;
                        int i12 = this.f78376k;
                        if (i11 == i12) {
                            long j10 = this.f78377l;
                            if (j10 != -9223372036854775807L) {
                                this.f78370e.mo88146b(j10, 1, i12, 0, null);
                                this.f78377l += this.f78374i;
                            }
                            this.f78371f = 0;
                        }
                    }
                } else if (m74708b(c15681b0, this.f78367b.m80439d(), 128)) {
                    m74713g();
                    this.f78367b.m80434P(0);
                    this.f78370e.m97150a(this.f78367b, 128);
                    this.f78371f = 2;
                }
            } else if (m74714h(c15681b0)) {
                this.f78371f = 1;
                this.f78367b.m80439d()[0] = 11;
                this.f78367b.m80439d()[1] = 119;
                this.f78372g = 2;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78377l = j10;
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
        this.f78369d = dVar.m74784b();
        this.f78370e = interfaceC20591j.mo9215l(dVar.m74785c(), 1);
    }

    /* JADX INFO: renamed from: g */
    public final void m74713g() {
        this.f78366a.m80413p(0);
        C19286b.b bVarM93162e = C19286b.m93162e(this.f78366a);
        C18822o1 c18822o1 = this.f78375j;
        if (c18822o1 == null || bVarM93162e.f97438d != c18822o1.f95627y || bVarM93162e.f97437c != c18822o1.f95628z || !C15703m0.m80620c(bVarM93162e.f97435a, c18822o1.f95614l)) {
            C18822o1 c18822o1M91448E = new C18822o1.b().m91462S(this.f78369d).m91474e0(bVarM93162e.f97435a).m91451H(bVarM93162e.f97438d).m91475f0(bVarM93162e.f97437c).m91465V(this.f78368c).m91448E();
            this.f78375j = c18822o1M91448E;
            this.f78370e.mo88149e(c18822o1M91448E);
        }
        this.f78376k = bVarM93162e.f97439e;
        this.f78374i = (((long) bVarM93162e.f97440f) * 1000000) / ((long) this.f78375j.f95628z);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m74714h(C15681b0 c15681b0) {
        while (true) {
            if (c15681b0.m80436a() <= 0) {
                return false;
            }
            if (this.f78373h) {
                int iM80422D = c15681b0.m80422D();
                if (iM80422D == 119) {
                    this.f78373h = false;
                    return true;
                }
                this.f78373h = iM80422D == 11;
            } else {
                this.f78373h = c15681b0.m80422D() == 11;
            }
        }
    }

    public C14208c() {
        this(null);
    }
}

package p032bc;

import md.C15952a;
import p456ld.C15681b0;
import p456ld.C15715x;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: bc.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C1583f extends AbstractC1582e {

    /* JADX INFO: renamed from: b */
    public final C15681b0 f7237b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f7238c;

    /* JADX INFO: renamed from: d */
    public int f7239d;

    /* JADX INFO: renamed from: e */
    public boolean f7240e;

    /* JADX INFO: renamed from: f */
    public boolean f7241f;

    /* JADX INFO: renamed from: g */
    public int f7242g;

    public C1583f(InterfaceC20606y interfaceC20606y) {
        super(interfaceC20606y);
        this.f7237b = new C15681b0(C15715x.f83880a);
        this.f7238c = new C15681b0(4);
    }

    @Override // p032bc.AbstractC1582e
    /* JADX INFO: renamed from: b */
    public boolean mo8240b(C15681b0 c15681b0) throws AbstractC1582e.a {
        int iM80422D = c15681b0.m80422D();
        int i10 = (iM80422D >> 4) & 15;
        int i11 = iM80422D & 15;
        if (i11 == 7) {
            this.f7242g = i10;
            return i10 != 5;
        }
        StringBuilder sb2 = new StringBuilder(39);
        sb2.append("Video format not supported: ");
        sb2.append(i11);
        throw new AbstractC1582e.a(sb2.toString());
    }

    @Override // p032bc.AbstractC1582e
    /* JADX INFO: renamed from: c */
    public boolean mo8241c(C15681b0 c15681b0, long j10) throws C18798j2 {
        int iM80422D = c15681b0.m80422D();
        long jM80450o = j10 + (((long) c15681b0.m80450o()) * 1000);
        if (iM80422D == 0 && !this.f7240e) {
            C15681b0 c15681b1 = new C15681b0(new byte[c15681b0.m80436a()]);
            c15681b0.m80445j(c15681b1.m80439d(), 0, c15681b0.m80436a());
            C15952a c15952aM81464b = C15952a.m81464b(c15681b1);
            this.f7239d = c15952aM81464b.f84488b;
            this.f7236a.mo88149e(new C18822o1.b().m91474e0("video/avc").m91452I(c15952aM81464b.f84492f).m91479j0(c15952aM81464b.f84489c).m91460Q(c15952aM81464b.f84490d).m91470a0(c15952aM81464b.f84491e).m91463T(c15952aM81464b.f84487a).m91448E());
            this.f7240e = true;
            return false;
        }
        if (iM80422D != 1 || !this.f7240e) {
            return false;
        }
        int i10 = this.f7242g == 1 ? 1 : 0;
        if (!this.f7241f && i10 == 0) {
            return false;
        }
        byte[] bArrM80439d = this.f7238c.m80439d();
        bArrM80439d[0] = 0;
        bArrM80439d[1] = 0;
        bArrM80439d[2] = 0;
        int i11 = 4 - this.f7239d;
        int i12 = 0;
        while (c15681b0.m80436a() > 0) {
            c15681b0.m80445j(this.f7238c.m80439d(), i11, this.f7239d);
            this.f7238c.m80434P(0);
            int iM80426H = this.f7238c.m80426H();
            this.f7237b.m80434P(0);
            this.f7236a.m97150a(this.f7237b, 4);
            this.f7236a.m97150a(c15681b0, iM80426H);
            i12 = i12 + 4 + iM80426H;
        }
        this.f7236a.mo88146b(jM80450o, i10, i12, 0, null);
        this.f7241f = true;
        return true;
    }
}

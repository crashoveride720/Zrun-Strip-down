package p619s3;

import androidx.media3.common.C1072a;
import p472m3.C15865d;
import p472m3.InterfaceC15888o0;
import p567q2.C17555d0;
import p631t2.C18615i0;
import p647u2.C18949g;

/* JADX INFO: renamed from: s3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18353f extends AbstractC18352e {

    /* JADX INFO: renamed from: b */
    public final C18615i0 f93698b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f93699c;

    /* JADX INFO: renamed from: d */
    public int f93700d;

    /* JADX INFO: renamed from: e */
    public boolean f93701e;

    /* JADX INFO: renamed from: f */
    public boolean f93702f;

    /* JADX INFO: renamed from: g */
    public int f93703g;

    public C18353f(InterfaceC15888o0 interfaceC15888o0) {
        super(interfaceC15888o0);
        this.f93698b = new C18615i0(C18949g.f96222a);
        this.f93699c = new C18615i0(4);
    }

    @Override // p619s3.AbstractC18352e
    /* JADX INFO: renamed from: b */
    public boolean mo89038b(C18615i0 c18615i0) throws AbstractC18352e.a {
        int iM90096L = c18615i0.m90096L();
        int i10 = (iM90096L >> 4) & 15;
        int i11 = iM90096L & 15;
        if (i11 == 7) {
            this.f93703g = i10;
            return i10 != 5;
        }
        throw new AbstractC18352e.a("Video format not supported: " + i11);
    }

    @Override // p619s3.AbstractC18352e
    /* JADX INFO: renamed from: c */
    public boolean mo89039c(C18615i0 c18615i0, long j10) throws C17555d0 {
        int iM90096L = c18615i0.m90096L();
        long jM90133v = j10 + (((long) c18615i0.m90133v()) * 1000);
        if (iM90096L == 0 && !this.f93701e) {
            C18615i0 c18615i1 = new C18615i0(new byte[c18615i0.m90111a()]);
            c18615i0.m90128q(c18615i1.m90119f(), 0, c18615i0.m90111a());
            C15865d c15865dM81136b = C15865d.m81136b(c18615i1);
            this.f93700d = c15865dM81136b.f84189b;
            this.f93697a.mo72592a(new C1072a.b().m5461W("video/x-flv").m5489y0("video/avc").m5459U(c15865dM81136b.f84199l).m5453D0(c15865dM81136b.f84190c).m5472h0(c15865dM81136b.f84191d).m5485u0(c15865dM81136b.f84198k).m5475k0(c15865dM81136b.f84188a).m5454P());
            this.f93701e = true;
            return false;
        }
        if (iM90096L != 1 || !this.f93701e) {
            return false;
        }
        int i10 = this.f93703g == 1 ? 1 : 0;
        if (!this.f93702f && i10 == 0) {
            return false;
        }
        byte[] bArrM90119f = this.f93699c.m90119f();
        bArrM90119f[0] = 0;
        bArrM90119f[1] = 0;
        bArrM90119f[2] = 0;
        int i11 = 4 - this.f93700d;
        int i12 = 0;
        while (c18615i0.m90111a() > 0) {
            c18615i0.m90128q(this.f93699c.m90119f(), i11, this.f93700d);
            this.f93699c.m90112a0(0);
            int iM90100P = this.f93699c.m90100P();
            this.f93698b.m90112a0(0);
            this.f93697a.m81268f(this.f93698b, 4);
            this.f93697a.m81268f(c18615i0, iM90100P);
            i12 = i12 + 4 + iM90100P;
        }
        this.f93697a.mo72593b(jM90133v, i10, i12, 0, null);
        this.f93702f = true;
        return true;
    }
}

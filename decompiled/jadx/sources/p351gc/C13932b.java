package p351gc;

import java.util.Arrays;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p754yb.C20595n;
import p754yb.C20596o;
import p754yb.C20597p;
import p754yb.C20598q;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: gc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13932b extends AbstractC13939i {

    /* JADX INFO: renamed from: n */
    public C20598q f77284n;

    /* JADX INFO: renamed from: o */
    public a f77285o;

    /* JADX INFO: renamed from: gc.b$a */
    public static final class a implements InterfaceC13937g {

        /* JADX INFO: renamed from: a */
        public C20598q f77286a;

        /* JADX INFO: renamed from: b */
        public C20598q.a f77287b;

        /* JADX INFO: renamed from: c */
        public long f77288c = -1;

        /* JADX INFO: renamed from: d */
        public long f77289d = -1;

        public a(C20598q c20598q, C20598q.a aVar) {
            this.f77286a = c20598q;
            this.f77287b = aVar;
        }

        @Override // p351gc.InterfaceC13937g
        /* JADX INFO: renamed from: a */
        public long mo73715a(InterfaceC20590i interfaceC20590i) {
            long j10 = this.f77289d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f77289d = -1L;
            return j11;
        }

        @Override // p351gc.InterfaceC13937g
        /* JADX INFO: renamed from: b */
        public InterfaceC20604w mo73716b() {
            C15678a.m80394f(this.f77288c != -1);
            return new C20597p(this.f77286a, this.f77288c);
        }

        @Override // p351gc.InterfaceC13937g
        /* JADX INFO: renamed from: c */
        public void mo73717c(long j10) {
            long[] jArr = this.f77287b.f101358a;
            this.f77289d = jArr[C15703m0.m80632i(jArr, j10, true, true)];
        }

        /* JADX INFO: renamed from: d */
        public void m73728d(long j10) {
            this.f77288c = j10;
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m73722o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m73723p(C15681b0 c15681b0) {
        return c15681b0.m80436a() >= 5 && c15681b0.m80422D() == 127 && c15681b0.m80424F() == 1179402563;
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: f */
    public long mo73724f(C15681b0 c15681b0) {
        if (m73722o(c15681b0.m80439d())) {
            return m73727n(c15681b0);
        }
        return -1L;
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: h */
    public boolean mo73725h(C15681b0 c15681b0, long j10, AbstractC13939i.b bVar) {
        byte[] bArrM80439d = c15681b0.m80439d();
        C20598q c20598q = this.f77284n;
        if (c20598q == null) {
            C20598q c20598q2 = new C20598q(bArrM80439d, 17);
            this.f77284n = c20598q2;
            bVar.f77325a = c20598q2.m97142g(Arrays.copyOfRange(bArrM80439d, 9, c15681b0.m80441f()), null);
            return true;
        }
        if ((bArrM80439d[0] & 127) == 3) {
            C20598q.a aVarM97129f = C20596o.m97129f(c15681b0);
            C20598q c20598qM97138b = c20598q.m97138b(aVarM97129f);
            this.f77284n = c20598qM97138b;
            this.f77285o = new a(c20598qM97138b, aVarM97129f);
            return true;
        }
        if (!m73722o(bArrM80439d)) {
            return true;
        }
        a aVar = this.f77285o;
        if (aVar != null) {
            aVar.m73728d(j10);
            bVar.f77326b = this.f77285o;
        }
        C15678a.m80393e(bVar.f77325a);
        return false;
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: l */
    public void mo73726l(boolean z10) {
        super.mo73726l(z10);
        if (z10) {
            this.f77284n = null;
            this.f77285o = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m73727n(C15681b0 c15681b0) {
        int i10 = (c15681b0.m80439d()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            c15681b0.m80435Q(4);
            c15681b0.m80429K();
        }
        int iM97123j = C20595n.m97123j(c15681b0, i10);
        c15681b0.m80434P(0);
        return iM97123j;
    }
}

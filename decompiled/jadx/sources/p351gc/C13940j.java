package p351gc;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p754yb.C20583b0;

/* JADX INFO: renamed from: gc.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C13940j extends AbstractC13939i {

    /* JADX INFO: renamed from: n */
    public a f77327n;

    /* JADX INFO: renamed from: o */
    public int f77328o;

    /* JADX INFO: renamed from: p */
    public boolean f77329p;

    /* JADX INFO: renamed from: q */
    public C20583b0.d f77330q;

    /* JADX INFO: renamed from: r */
    public C20583b0.b f77331r;

    /* JADX INFO: renamed from: gc.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20583b0.d f77332a;

        /* JADX INFO: renamed from: b */
        public final C20583b0.b f77333b;

        /* JADX INFO: renamed from: c */
        public final byte[] f77334c;

        /* JADX INFO: renamed from: d */
        public final C20583b0.c[] f77335d;

        /* JADX INFO: renamed from: e */
        public final int f77336e;

        public a(C20583b0.d dVar, C20583b0.b bVar, byte[] bArr, C20583b0.c[] cVarArr, int i10) {
            this.f77332a = dVar;
            this.f77333b = bVar;
            this.f77334c = bArr;
            this.f77335d = cVarArr;
            this.f77336e = i10;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m73755n(C15681b0 c15681b0, long j10) {
        if (c15681b0.m80437b() < c15681b0.m80441f() + 4) {
            c15681b0.m80431M(Arrays.copyOf(c15681b0.m80439d(), c15681b0.m80441f() + 4));
        } else {
            c15681b0.m80433O(c15681b0.m80441f() + 4);
        }
        byte[] bArrM80439d = c15681b0.m80439d();
        bArrM80439d[c15681b0.m80441f() - 4] = (byte) (j10 & 255);
        bArrM80439d[c15681b0.m80441f() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrM80439d[c15681b0.m80441f() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrM80439d[c15681b0.m80441f() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: o */
    public static int m73756o(byte b10, a aVar) {
        boolean z10 = aVar.f77335d[m73757p(b10, aVar.f77336e, 1)].f101289a;
        C20583b0.d dVar = aVar.f77332a;
        return !z10 ? dVar.f101299g : dVar.f101300h;
    }

    /* JADX INFO: renamed from: p */
    public static int m73757p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m73758r(C15681b0 c15681b0) {
        try {
            return C20583b0.m97083m(1, c15681b0, true);
        } catch (C18798j2 unused) {
            return false;
        }
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: e */
    public void mo73749e(long j10) {
        super.mo73749e(j10);
        this.f77329p = j10 != 0;
        C20583b0.d dVar = this.f77330q;
        this.f77328o = dVar != null ? dVar.f101299g : 0;
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: f */
    public long mo73724f(C15681b0 c15681b0) {
        if ((c15681b0.m80439d()[0] & 1) == 1) {
            return -1L;
        }
        int iM73756o = m73756o(c15681b0.m80439d()[0], (a) C15678a.m80396h(this.f77327n));
        long j10 = this.f77329p ? (this.f77328o + iM73756o) / 4 : 0;
        m73755n(c15681b0, j10);
        this.f77329p = true;
        this.f77328o = iM73756o;
        return j10;
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: h */
    public boolean mo73725h(C15681b0 c15681b0, long j10, AbstractC13939i.b bVar) throws IOException {
        if (this.f77327n != null) {
            C15678a.m80393e(bVar.f77325a);
            return false;
        }
        a aVarM73759q = m73759q(c15681b0);
        this.f77327n = aVarM73759q;
        if (aVarM73759q == null) {
            return true;
        }
        C20583b0.d dVar = aVarM73759q.f77332a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f101302j);
        arrayList.add(aVarM73759q.f77334c);
        bVar.f77325a = new C18822o1.b().m91474e0("audio/vorbis").m91450G(dVar.f101297e).m91469Z(dVar.f101296d).m91451H(dVar.f101294b).m91475f0(dVar.f101295c).m91463T(arrayList).m91467X(C20583b0.m97073c(AbstractC15407z.m79737y(aVarM73759q.f77333b.f101287b))).m91448E();
        return true;
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: l */
    public void mo73726l(boolean z10) {
        super.mo73726l(z10);
        if (z10) {
            this.f77327n = null;
            this.f77330q = null;
            this.f77331r = null;
        }
        this.f77328o = 0;
        this.f77329p = false;
    }

    /* JADX INFO: renamed from: q */
    public a m73759q(C15681b0 c15681b0) throws IOException {
        C20583b0.d dVar = this.f77330q;
        if (dVar == null) {
            this.f77330q = C20583b0.m97081k(c15681b0);
            return null;
        }
        C20583b0.b bVar = this.f77331r;
        if (bVar == null) {
            this.f77331r = C20583b0.m97079i(c15681b0);
            return null;
        }
        byte[] bArr = new byte[c15681b0.m80441f()];
        System.arraycopy(c15681b0.m80439d(), 0, bArr, 0, c15681b0.m80441f());
        C20583b0.c[] cVarArrM97082l = C20583b0.m97082l(c15681b0, dVar.f101294b);
        return new a(dVar, bVar, bArr, cVarArrM97082l, C20583b0.m97071a(cVarArrM97082l.length - 1));
    }
}

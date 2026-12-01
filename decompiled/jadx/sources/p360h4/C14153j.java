package p360h4;

import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kg.AbstractC15407z;
import p472m3.C15894r0;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: h4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C14153j extends AbstractC14152i {

    /* JADX INFO: renamed from: n */
    public a f78180n;

    /* JADX INFO: renamed from: o */
    public int f78181o;

    /* JADX INFO: renamed from: p */
    public boolean f78182p;

    /* JADX INFO: renamed from: q */
    public C15894r0.c f78183q;

    /* JADX INFO: renamed from: r */
    public C15894r0.a f78184r;

    /* JADX INFO: renamed from: h4.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C15894r0.c f78185a;

        /* JADX INFO: renamed from: b */
        public final C15894r0.a f78186b;

        /* JADX INFO: renamed from: c */
        public final byte[] f78187c;

        /* JADX INFO: renamed from: d */
        public final C15894r0.b[] f78188d;

        /* JADX INFO: renamed from: e */
        public final int f78189e;

        public a(C15894r0.c cVar, C15894r0.a aVar, byte[] bArr, C15894r0.b[] bVarArr, int i10) {
            this.f78185a = cVar;
            this.f78186b = aVar;
            this.f78187c = bArr;
            this.f78188d = bVarArr;
            this.f78189e = i10;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m74536n(C18615i0 c18615i0, long j10) {
        if (c18615i0.m90113b() < c18615i0.m90121j() + 4) {
            c18615i0.m90108X(Arrays.copyOf(c18615i0.m90119f(), c18615i0.m90121j() + 4));
        } else {
            c18615i0.m90110Z(c18615i0.m90121j() + 4);
        }
        byte[] bArrM90119f = c18615i0.m90119f();
        bArrM90119f[c18615i0.m90121j() - 4] = (byte) (j10 & 255);
        bArrM90119f[c18615i0.m90121j() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrM90119f[c18615i0.m90121j() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrM90119f[c18615i0.m90121j() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: o */
    public static int m74537o(byte b10, a aVar) {
        boolean z10 = aVar.f78188d[m74538p(b10, aVar.f78189e, 1)].f84337a;
        C15894r0.c cVar = aVar.f78185a;
        return !z10 ? cVar.f84347g : cVar.f84348h;
    }

    /* JADX INFO: renamed from: p */
    public static int m74538p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m74539r(C18615i0 c18615i0) {
        try {
            return C15894r0.m81293o(1, c18615i0, true);
        } catch (C17555d0 unused) {
            return false;
        }
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: e */
    public void mo74530e(long j10) {
        super.mo74530e(j10);
        this.f78182p = j10 != 0;
        C15894r0.c cVar = this.f78183q;
        this.f78181o = cVar != null ? cVar.f84347g : 0;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: f */
    public long mo74506f(C18615i0 c18615i0) {
        if ((c18615i0.m90119f()[0] & 1) == 1) {
            return -1L;
        }
        int iM74537o = m74537o(c18615i0.m90119f()[0], (a) C18598a.m90020i(this.f78180n));
        long j10 = this.f78182p ? (this.f78181o + iM74537o) / 4 : 0;
        m74536n(c18615i0, j10);
        this.f78182p = true;
        this.f78181o = iM74537o;
        return j10;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: i */
    public boolean mo74507i(C18615i0 c18615i0, long j10, AbstractC14152i.b bVar) throws IOException {
        if (this.f78180n != null) {
            C18598a.m90016e(bVar.f78178a);
            return false;
        }
        a aVarM74540q = m74540q(c18615i0);
        this.f78180n = aVarM74540q;
        if (aVarM74540q == null) {
            return true;
        }
        C15894r0.c cVar = aVarM74540q.f78185a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f84350j);
        arrayList.add(aVarM74540q.f78187c);
        bVar.f78178a = new C1072a.b().m5461W("audio/ogg").m5489y0("audio/vorbis").m5457S(cVar.f84345e).m5484t0(cVar.f84344d).m5458T(cVar.f84342b).m5490z0(cVar.f84343c).m5475k0(arrayList).m5482r0(C15894r0.m81282d(AbstractC15407z.m79737y(aVarM74540q.f78186b.f84335b))).m5454P();
        return true;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: l */
    public void mo74508l(boolean z10) {
        super.mo74508l(z10);
        if (z10) {
            this.f78180n = null;
            this.f78183q = null;
            this.f78184r = null;
        }
        this.f78181o = 0;
        this.f78182p = false;
    }

    /* JADX INFO: renamed from: q */
    public a m74540q(C18615i0 c18615i0) throws IOException {
        C15894r0.c cVar = this.f78183q;
        if (cVar == null) {
            this.f78183q = C15894r0.m81290l(c18615i0);
            return null;
        }
        C15894r0.a aVar = this.f78184r;
        if (aVar == null) {
            this.f78184r = C15894r0.m81288j(c18615i0);
            return null;
        }
        byte[] bArr = new byte[c18615i0.m90121j()];
        System.arraycopy(c18615i0.m90119f(), 0, bArr, 0, c18615i0.m90121j());
        C15894r0.b[] bVarArrM81291m = C15894r0.m81291m(c18615i0, cVar.f84342b);
        return new a(cVar, aVar, bArr, bVarArrM81291m, C15894r0.m81280b(bVarArrM81291m.length - 1));
    }
}

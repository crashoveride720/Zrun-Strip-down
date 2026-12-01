package p360h4;

import java.util.Arrays;
import p472m3.C15899v;
import p472m3.C15900w;
import p472m3.C15901x;
import p472m3.C15902y;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15891q;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: h4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C14145b extends AbstractC14152i {

    /* JADX INFO: renamed from: n */
    public C15902y f78136n;

    /* JADX INFO: renamed from: o */
    public a f78137o;

    /* JADX INFO: renamed from: h4.b$a */
    public static final class a implements InterfaceC14150g {

        /* JADX INFO: renamed from: a */
        public C15902y f78138a;

        /* JADX INFO: renamed from: b */
        public C15902y.a f78139b;

        /* JADX INFO: renamed from: c */
        public long f78140c = -1;

        /* JADX INFO: renamed from: d */
        public long f78141d = -1;

        public a(C15902y c15902y, C15902y.a aVar) {
            this.f78138a = c15902y;
            this.f78139b = aVar;
        }

        @Override // p360h4.InterfaceC14150g
        /* JADX INFO: renamed from: a */
        public long mo74497a(InterfaceC15891q interfaceC15891q) {
            long j10 = this.f78141d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f78141d = -1L;
            return j11;
        }

        @Override // p360h4.InterfaceC14150g
        /* JADX INFO: renamed from: b */
        public InterfaceC15878j0 mo74498b() {
            C18598a.m90018g(this.f78140c != -1);
            return new C15901x(this.f78138a, this.f78140c);
        }

        @Override // p360h4.InterfaceC14150g
        /* JADX INFO: renamed from: c */
        public void mo74499c(long j10) {
            long[] jArr = this.f78139b.f84368a;
            this.f78141d = jArr[C18643w0.m90420g(jArr, j10, true, true)];
        }

        /* JADX INFO: renamed from: d */
        public void m74510d(long j10) {
            this.f78140c = j10;
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m74504o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m74505p(C18615i0 c18615i0) {
        return c18615i0.m90111a() >= 5 && c18615i0.m90096L() == 127 && c18615i0.m90098N() == 1179402563;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: f */
    public long mo74506f(C18615i0 c18615i0) {
        if (m74504o(c18615i0.m90119f())) {
            return m74509n(c18615i0);
        }
        return -1L;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: i */
    public boolean mo74507i(C18615i0 c18615i0, long j10, AbstractC14152i.b bVar) {
        byte[] bArrM90119f = c18615i0.m90119f();
        C15902y c15902y = this.f78136n;
        if (c15902y == null) {
            C15902y c15902y2 = new C15902y(bArrM90119f, 17);
            this.f78136n = c15902y2;
            bVar.f78178a = c15902y2.m81330g(Arrays.copyOfRange(bArrM90119f, 9, c18615i0.m90121j()), null).m5405b().m5461W("audio/ogg").m5454P();
            return true;
        }
        if ((bArrM90119f[0] & 127) == 3) {
            C15902y.a aVarM81318g = C15900w.m81318g(c18615i0);
            C15902y c15902yM81326b = c15902y.m81326b(aVarM81318g);
            this.f78136n = c15902yM81326b;
            this.f78137o = new a(c15902yM81326b, aVarM81318g);
            return true;
        }
        if (!m74504o(bArrM90119f)) {
            return true;
        }
        a aVar = this.f78137o;
        if (aVar != null) {
            aVar.m74510d(j10);
            bVar.f78179b = this.f78137o;
        }
        C18598a.m90016e(bVar.f78178a);
        return false;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: l */
    public void mo74508l(boolean z10) {
        super.mo74508l(z10);
        if (z10) {
            this.f78136n = null;
            this.f78137o = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m74509n(C18615i0 c18615i0) {
        int i10 = (c18615i0.m90119f()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            c18615i0.m90114b0(4);
            c18615i0.m90105U();
        }
        int iM81311j = C15899v.m81311j(c18615i0, i10);
        c18615i0.m90112a0(0);
        return iM81311j;
    }
}

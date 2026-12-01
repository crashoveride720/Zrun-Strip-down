package p393ic;

import android.util.Pair;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p640tb.C18798j2;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: ic.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C14583d {

    /* JADX INFO: renamed from: ic.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f79823a;

        /* JADX INFO: renamed from: b */
        public final long f79824b;

        public a(int i10, long j10) {
            this.f79823a = i10;
            this.f79824b = j10;
        }

        /* JADX INFO: renamed from: a */
        public static a m75917a(InterfaceC20590i interfaceC20590i, C15681b0 c15681b0) throws IOException {
            interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 8);
            c15681b0.m80434P(0);
            return new a(c15681b0.m80449n(), c15681b0.m80455t());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m75912a(InterfaceC20590i interfaceC20590i) throws IOException {
        C15681b0 c15681b0 = new C15681b0(8);
        int i10 = a.m75917a(interfaceC20590i, c15681b0).f79823a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 4);
        c15681b0.m80434P(0);
        int iM80449n = c15681b0.m80449n();
        if (iM80449n == 1463899717) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(34);
        sb2.append("Unsupported form type: ");
        sb2.append(iM80449n);
        C15710s.m80711c("WavHeaderReader", sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static C14582c m75913b(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArr;
        C15681b0 c15681b0 = new C15681b0(16);
        a aVarM75915d = m75915d(1718449184, interfaceC20590i, c15681b0);
        C15678a.m80394f(aVarM75915d.f79824b >= 16);
        interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 16);
        c15681b0.m80434P(0);
        int iM80457v = c15681b0.m80457v();
        int iM80457v2 = c15681b0.m80457v();
        int iM80456u = c15681b0.m80456u();
        int iM80456u2 = c15681b0.m80456u();
        int iM80457v3 = c15681b0.m80457v();
        int iM80457v4 = c15681b0.m80457v();
        int i10 = ((int) aVarM75915d.f79824b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC20590i.mo97096k(bArr, 0, i10);
        } else {
            bArr = C15703m0.f83827f;
        }
        byte[] bArr2 = bArr;
        interfaceC20590i.mo97094i((int) (interfaceC20590i.mo9212f() - interfaceC20590i.getPosition()));
        return new C14582c(iM80457v, iM80457v2, iM80456u, iM80456u2, iM80457v3, iM80457v4, bArr2);
    }

    /* JADX INFO: renamed from: c */
    public static long m75914c(InterfaceC20590i interfaceC20590i) throws IOException {
        C15681b0 c15681b0 = new C15681b0(8);
        a aVarM75917a = a.m75917a(interfaceC20590i, c15681b0);
        if (aVarM75917a.f79823a != 1685272116) {
            interfaceC20590i.mo97090d();
            return -1L;
        }
        interfaceC20590i.mo97092g(8);
        c15681b0.m80434P(0);
        interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 8);
        long jM80453r = c15681b0.m80453r();
        interfaceC20590i.mo97094i(((int) aVarM75917a.f79824b) + 8);
        return jM80453r;
    }

    /* JADX INFO: renamed from: d */
    public static a m75915d(int i10, InterfaceC20590i interfaceC20590i, C15681b0 c15681b0) throws IOException {
        a aVarM75917a = a.m75917a(interfaceC20590i, c15681b0);
        while (true) {
            int i11 = aVarM75917a.f79823a;
            if (i11 == i10) {
                return aVarM75917a;
            }
            StringBuilder sb2 = new StringBuilder(39);
            sb2.append("Ignoring unknown WAV chunk: ");
            sb2.append(i11);
            C15710s.m80717i("WavHeaderReader", sb2.toString());
            long j10 = aVarM75917a.f79824b + 8;
            if (j10 > 2147483647L) {
                int i12 = aVarM75917a.f79823a;
                StringBuilder sb3 = new StringBuilder(51);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i12);
                throw C18798j2.m91186c(sb3.toString());
            }
            interfaceC20590i.mo97094i((int) j10);
            aVarM75917a = a.m75917a(interfaceC20590i, c15681b0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Pair<Long, Long> m75916e(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.mo97090d();
        a aVarM75915d = m75915d(1684108385, interfaceC20590i, new C15681b0(8));
        interfaceC20590i.mo97094i(8);
        return Pair.create(Long.valueOf(interfaceC20590i.getPosition()), Long.valueOf(aVarM75915d.f79824b));
    }
}

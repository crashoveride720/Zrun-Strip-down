package p472m3;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p005a4.C0131h;
import p567q2.C17555d0;
import p567q2.C17593z;
import p614rp.C18246q0;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p746y3.C20529a;

/* JADX INFO: renamed from: m3.w */
/* JADX INFO: loaded from: classes.dex */
public final class C15900w {

    /* JADX INFO: renamed from: m3.w$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C15902y f84353a;

        public a(C15902y c15902y) {
            this.f84353a = c15902y;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81312a(InterfaceC15891q interfaceC15891q) throws IOException {
        C18615i0 c18615i0 = new C18615i0(4);
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 4);
        return c18615i0.m90098N() == 1716281667;
    }

    /* JADX INFO: renamed from: b */
    public static int m81313b(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81219d();
        C18615i0 c18615i0 = new C18615i0(2);
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 2);
        int iM90104T = c18615i0.m90104T();
        if ((iM90104T >> 2) == 16382) {
            interfaceC15891q.mo81219d();
            return iM90104T;
        }
        interfaceC15891q.mo81219d();
        throw C17555d0.m85644a("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: c */
    public static C17593z m81314c(InterfaceC15891q interfaceC15891q, boolean z10) throws Throwable {
        C17593z c17593zM81137a = new C15866d0().m81137a(interfaceC15891q, z10 ? null : C0131h.f532b);
        if (c17593zM81137a == null || c17593zM81137a.m85987e() == 0) {
            return null;
        }
        return c17593zM81137a;
    }

    /* JADX INFO: renamed from: d */
    public static C17593z m81315d(InterfaceC15891q interfaceC15891q, boolean z10) throws Throwable {
        interfaceC15891q.mo81219d();
        long jMo81221f = interfaceC15891q.mo81221f();
        C17593z c17593zM81314c = m81314c(interfaceC15891q, z10);
        interfaceC15891q.mo81224i((int) (interfaceC15891q.mo81221f() - jMo81221f));
        return c17593zM81314c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81316e(InterfaceC15891q interfaceC15891q, a aVar) throws IOException {
        interfaceC15891q.mo81219d();
        C18613h0 c18613h0 = new C18613h0(new byte[4]);
        interfaceC15891q.mo81226k(c18613h0.f94447a, 0, 4);
        boolean zM90064g = c18613h0.m90064g();
        int iM90065h = c18613h0.m90065h(7);
        int iM90065h2 = c18613h0.m90065h(24) + 4;
        if (iM90065h == 0) {
            aVar.f84353a = m81319h(interfaceC15891q);
            return zM90064g;
        }
        C15902y c15902y = aVar.f84353a;
        if (c15902y == null) {
            C18246q0.m88765a();
            return false;
        }
        if (iM90065h == 3) {
            aVar.f84353a = c15902y.m81326b(m81317f(interfaceC15891q, iM90065h2));
            return zM90064g;
        }
        if (iM90065h == 4) {
            aVar.f84353a = c15902y.m81327c(m81321j(interfaceC15891q, iM90065h2));
            return zM90064g;
        }
        if (iM90065h != 6) {
            interfaceC15891q.mo81224i(iM90065h2);
            return zM90064g;
        }
        C18615i0 c18615i0 = new C18615i0(iM90065h2);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, iM90065h2);
        c18615i0.m90114b0(4);
        aVar.f84353a = c15902y.m81325a(AbstractC15407z.m79720D(C20529a.m96901b(c18615i0)));
        return zM90064g;
    }

    /* JADX INFO: renamed from: f */
    public static C15902y.a m81317f(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        C18615i0 c18615i0 = new C18615i0(i10);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, i10);
        return m81318g(c18615i0);
    }

    /* JADX INFO: renamed from: g */
    public static C15902y.a m81318g(C18615i0 c18615i0) {
        c18615i0.m90114b0(1);
        int iM90099O = c18615i0.m90099O();
        long jM90120g = ((long) c18615i0.m90120g()) + ((long) iM90099O);
        int i10 = iM90099O / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jM90089E = c18615i0.m90089E();
            if (jM90089E == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jM90089E;
            jArrCopyOf2[i11] = c18615i0.m90089E();
            c18615i0.m90114b0(2);
        }
        c18615i0.m90114b0((int) (jM90120g - ((long) c18615i0.m90120g())));
        return new C15902y.a(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: h */
    public static C15902y m81319h(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArr = new byte[38];
        interfaceC15891q.readFully(bArr, 0, 38);
        return new C15902y(bArr, 4);
    }

    /* JADX INFO: renamed from: i */
    public static void m81320i(InterfaceC15891q interfaceC15891q) throws IOException {
        C18615i0 c18615i0 = new C18615i0(4);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, 4);
        if (c18615i0.m90098N() != 1716281667) {
            throw C17555d0.m85644a("Failed to read FLAC stream marker.", null);
        }
    }

    /* JADX INFO: renamed from: j */
    public static List<String> m81321j(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        C18615i0 c18615i0 = new C18615i0(i10);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, i10);
        c18615i0.m90114b0(4);
        return Arrays.asList(C15894r0.m81289k(c18615i0, false, false).f84335b);
    }
}

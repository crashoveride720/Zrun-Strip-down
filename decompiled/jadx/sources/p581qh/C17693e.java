package p581qh;

import java.util.Map;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.EnumC17670e;
import p732xg.C20165b;
import p732xg.C20168e;
import p784zg.C21248a;
import p784zg.C21250c;
import p784zg.C21252e;

/* JADX INFO: renamed from: qh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C17693e {

    /* JADX INFO: renamed from: a */
    public final C21250c f90376a = new C21250c(C21248a.f102990l);

    /* JADX INFO: renamed from: a */
    public final void m86287a(byte[] bArr, int i10) throws C17669d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        try {
            this.f90376a.m99087a(iArr, bArr.length - i10);
            for (int i12 = 0; i12 < i10; i12++) {
                bArr[i12] = (byte) iArr[i12];
            }
        } catch (C21252e unused) {
            throw C17669d.m86235a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C20168e m86288b(C17689a c17689a, Map<EnumC17670e, ?> map) throws C17673h, C17669d {
        C17698j c17698jM86271e = c17689a.m86271e();
        EnumC17694f enumC17694fM86296d = c17689a.m86270d().m86296d();
        C17690b[] c17690bArrM86274b = C17690b.m86274b(c17689a.m86269c(), c17698jM86271e, enumC17694fM86296d);
        int iM86276c = 0;
        for (C17690b c17690b : c17690bArrM86274b) {
            iM86276c += c17690b.m86276c();
        }
        byte[] bArr = new byte[iM86276c];
        int i10 = 0;
        for (C17690b c17690b2 : c17690bArrM86274b) {
            byte[] bArrM86275a = c17690b2.m86275a();
            int iM86276c2 = c17690b2.m86276c();
            m86287a(bArrM86275a, iM86276c2);
            int i11 = 0;
            while (i11 < iM86276c2) {
                bArr[i10] = bArrM86275a[i11];
                i11++;
                i10++;
            }
        }
        return C17692d.m86279a(bArr, c17698jM86271e, enumC17694fM86296d, map);
    }

    /* JADX INFO: renamed from: c */
    public C20168e m86289c(C20165b c20165b, Map<EnumC17670e, ?> map) throws C17673h, C17669d {
        C17669d e10;
        C17689a c17689a = new C17689a(c20165b);
        C17673h c17673h = null;
        try {
            return m86288b(c17689a, map);
        } catch (C17669d e11) {
            e10 = e11;
            try {
                c17689a.m86272f();
                c17689a.m86273g(true);
                c17689a.m86271e();
                c17689a.m86270d();
                c17689a.m86268b();
                C20168e c20168eM86288b = m86288b(c17689a, map);
                c20168eM86288b.m95448m(new C17697i(true));
                return c20168eM86288b;
            } catch (C17669d | C17673h unused) {
                if (c17673h != null) {
                    throw c17673h;
                }
                throw e10;
            }
        } catch (C17673h e12) {
            e10 = null;
            c17673h = e12;
            c17689a.m86272f();
            c17689a.m86273g(true);
            c17689a.m86271e();
            c17689a.m86270d();
            c17689a.m86268b();
            C20168e c20168eM86288b2 = m86288b(c17689a, map);
            c20168eM86288b2.m95448m(new C17697i(true));
            return c20168eM86288b2;
        }
    }
}

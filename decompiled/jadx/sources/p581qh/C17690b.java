package p581qh;

import p614rp.C18246q0;

/* JADX INFO: renamed from: qh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C17690b {

    /* JADX INFO: renamed from: a */
    public final int f90363a;

    /* JADX INFO: renamed from: b */
    public final byte[] f90364b;

    public C17690b(int i10, byte[] bArr) {
        this.f90363a = i10;
        this.f90364b = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static C17690b[] m86274b(byte[] bArr, C17698j c17698j, EnumC17694f enumC17694f) {
        if (bArr.length != c17698j.m86309h()) {
            C18246q0.m88765a();
            return null;
        }
        C17698j.b bVarM86308f = c17698j.m86308f(enumC17694f);
        C17698j.a[] aVarArrM86313a = bVarM86308f.m86313a();
        int iM86311a = 0;
        for (C17698j.a aVar : aVarArrM86313a) {
            iM86311a += aVar.m86311a();
        }
        C17690b[] c17690bArr = new C17690b[iM86311a];
        int i10 = 0;
        for (C17698j.a aVar2 : aVarArrM86313a) {
            int i11 = 0;
            while (i11 < aVar2.m86311a()) {
                int iM86312b = aVar2.m86312b();
                c17690bArr[i10] = new C17690b(iM86312b, new byte[bVarM86308f.m86314b() + iM86312b]);
                i11++;
                i10++;
            }
        }
        int length = c17690bArr[0].f90364b.length;
        int i12 = iM86311a - 1;
        while (i12 >= 0 && c17690bArr[i12].f90364b.length != length) {
            i12--;
        }
        int i13 = i12 + 1;
        int iM86314b = length - bVarM86308f.m86314b();
        int i14 = 0;
        for (int i15 = 0; i15 < iM86314b; i15++) {
            int i16 = 0;
            while (i16 < i10) {
                c17690bArr[i16].f90364b[i15] = bArr[i14];
                i16++;
                i14++;
            }
        }
        int i17 = i13;
        while (i17 < i10) {
            c17690bArr[i17].f90364b[iM86314b] = bArr[i14];
            i17++;
            i14++;
        }
        int length2 = c17690bArr[0].f90364b.length;
        while (iM86314b < length2) {
            int i18 = 0;
            while (i18 < i10) {
                c17690bArr[i18].f90364b[i18 < i13 ? iM86314b : iM86314b + 1] = bArr[i14];
                i18++;
                i14++;
            }
            iM86314b++;
        }
        return c17690bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m86275a() {
        return this.f90364b;
    }

    /* JADX INFO: renamed from: c */
    public int m86276c() {
        return this.f90363a;
    }
}

package p581qh;

import p580qg.C17673h;
import p732xg.C20165b;

/* JADX INFO: renamed from: qh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C17689a {

    /* JADX INFO: renamed from: a */
    public final C20165b f90359a;

    /* JADX INFO: renamed from: b */
    public C17698j f90360b;

    /* JADX INFO: renamed from: c */
    public C17695g f90361c;

    /* JADX INFO: renamed from: d */
    public boolean f90362d;

    public C17689a(C20165b c20165b) throws C17673h {
        int iM95420i = c20165b.m95420i();
        if (iM95420i < 21 || (iM95420i & 3) != 1) {
            throw C17673h.m86239a();
        }
        this.f90359a = c20165b;
    }

    /* JADX INFO: renamed from: a */
    public final int m86267a(int i10, int i11, int i12) {
        boolean z10 = this.f90362d;
        C20165b c20165b = this.f90359a;
        return z10 ? c20165b.m95417f(i11, i10) : c20165b.m95417f(i10, i11) ? (i12 << 1) | 1 : i12 << 1;
    }

    /* JADX INFO: renamed from: b */
    public void m86268b() {
        int i10 = 0;
        while (i10 < this.f90359a.m95423l()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f90359a.m95420i(); i12++) {
                if (this.f90359a.m95417f(i10, i12) != this.f90359a.m95417f(i12, i10)) {
                    this.f90359a.m95416d(i12, i10);
                    this.f90359a.m95416d(i10, i12);
                }
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m86269c() throws C17673h {
        C17695g c17695gM86270d = m86270d();
        C17698j c17698jM86271e = m86271e();
        EnumC17691c enumC17691c = EnumC17691c.values()[c17695gM86270d.m86295c()];
        int iM95420i = this.f90359a.m95420i();
        enumC17691c.m86278b(this.f90359a, iM95420i);
        C20165b c20165bM86305a = c17698jM86271e.m86305a();
        byte[] bArr = new byte[c17698jM86271e.m86309h()];
        int i10 = iM95420i - 1;
        boolean z10 = true;
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i11 > 0) {
            if (i11 == 6) {
                i11--;
            }
            for (int i15 = 0; i15 < iM95420i; i15++) {
                int i16 = z10 ? i10 - i15 : i15;
                for (int i17 = 0; i17 < 2; i17++) {
                    int i18 = i11 - i17;
                    if (!c20165bM86305a.m95417f(i18, i16)) {
                        i13++;
                        i14 <<= 1;
                        if (this.f90359a.m95417f(i18, i16)) {
                            i14 |= 1;
                        }
                        if (i13 == 8) {
                            bArr[i12] = (byte) i14;
                            i12++;
                            i13 = 0;
                            i14 = 0;
                        }
                    }
                }
            }
            z10 = !z10;
            i11 -= 2;
        }
        if (i12 == c17698jM86271e.m86309h()) {
            return bArr;
        }
        throw C17673h.m86239a();
    }

    /* JADX INFO: renamed from: d */
    public C17695g m86270d() throws C17673h {
        C17695g c17695g = this.f90361c;
        if (c17695g != null) {
            return c17695g;
        }
        int iM86267a = 0;
        int iM86267a2 = 0;
        for (int i10 = 0; i10 < 6; i10++) {
            iM86267a2 = m86267a(i10, 8, iM86267a2);
        }
        int iM86267a3 = m86267a(8, 7, m86267a(8, 8, m86267a(7, 8, iM86267a2)));
        for (int i11 = 5; i11 >= 0; i11--) {
            iM86267a3 = m86267a(8, i11, iM86267a3);
        }
        int iM95420i = this.f90359a.m95420i();
        int i12 = iM95420i - 7;
        for (int i13 = iM95420i - 1; i13 >= i12; i13--) {
            iM86267a = m86267a(8, i13, iM86267a);
        }
        for (int i14 = iM95420i - 8; i14 < iM95420i; i14++) {
            iM86267a = m86267a(i14, 8, iM86267a);
        }
        C17695g c17695gM86292a = C17695g.m86292a(iM86267a3, iM86267a);
        this.f90361c = c17695gM86292a;
        if (c17695gM86292a != null) {
            return c17695gM86292a;
        }
        throw C17673h.m86239a();
    }

    /* JADX INFO: renamed from: e */
    public C17698j m86271e() throws C17673h {
        C17698j c17698j = this.f90360b;
        if (c17698j != null) {
            return c17698j;
        }
        int iM95420i = this.f90359a.m95420i();
        int i10 = (iM95420i - 17) / 4;
        if (i10 <= 6) {
            return C17698j.m86304i(i10);
        }
        int i11 = iM95420i - 11;
        int iM86267a = 0;
        int iM86267a2 = 0;
        for (int i12 = 5; i12 >= 0; i12--) {
            for (int i13 = iM95420i - 9; i13 >= i11; i13--) {
                iM86267a2 = m86267a(i13, i12, iM86267a2);
            }
        }
        C17698j c17698jM86302c = C17698j.m86302c(iM86267a2);
        if (c17698jM86302c != null && c17698jM86302c.m86307e() == iM95420i) {
            this.f90360b = c17698jM86302c;
            return c17698jM86302c;
        }
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = iM95420i - 9; i15 >= i11; i15--) {
                iM86267a = m86267a(i14, i15, iM86267a);
            }
        }
        C17698j c17698jM86302c2 = C17698j.m86302c(iM86267a);
        if (c17698jM86302c2 == null || c17698jM86302c2.m86307e() != iM95420i) {
            throw C17673h.m86239a();
        }
        this.f90360b = c17698jM86302c2;
        return c17698jM86302c2;
    }

    /* JADX INFO: renamed from: f */
    public void m86272f() {
        if (this.f90361c == null) {
            return;
        }
        EnumC17691c.values()[this.f90361c.m86295c()].m86278b(this.f90359a, this.f90359a.m95420i());
    }

    /* JADX INFO: renamed from: g */
    public void m86273g(boolean z10) {
        this.f90360b = null;
        this.f90361c = null;
        this.f90362d = z10;
    }
}

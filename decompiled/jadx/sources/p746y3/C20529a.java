package p746y3;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p567q2.C17549a0;
import p567q2.C17592y;
import p567q2.C17593z;
import p631t2.C18615i0;

/* JADX INFO: renamed from: y3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C20529a implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final int f101135a;

    /* JADX INFO: renamed from: b */
    public final String f101136b;

    /* JADX INFO: renamed from: c */
    public final String f101137c;

    /* JADX INFO: renamed from: d */
    public final int f101138d;

    /* JADX INFO: renamed from: e */
    public final int f101139e;

    /* JADX INFO: renamed from: f */
    public final int f101140f;

    /* JADX INFO: renamed from: g */
    public final int f101141g;

    /* JADX INFO: renamed from: h */
    public final byte[] f101142h;

    public C20529a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f101135a = i10;
        this.f101136b = str;
        this.f101137c = str2;
        this.f101138d = i11;
        this.f101139e = i12;
        this.f101140f = i13;
        this.f101141g = i14;
        this.f101142h = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static C20529a m96901b(C18615i0 c18615i0) {
        int iM90132u = c18615i0.m90132u();
        String strM85627p = C17549a0.m85627p(c18615i0.m90094J(c18615i0.m90132u(), StandardCharsets.US_ASCII));
        String strM90093I = c18615i0.m90093I(c18615i0.m90132u());
        int iM90132u2 = c18615i0.m90132u();
        int iM90132u3 = c18615i0.m90132u();
        int iM90132u4 = c18615i0.m90132u();
        int iM90132u5 = c18615i0.m90132u();
        int iM90132u6 = c18615i0.m90132u();
        byte[] bArr = new byte[iM90132u6];
        c18615i0.m90128q(bArr, 0, iM90132u6);
        return new C20529a(iM90132u, strM85627p, strM90093I, iM90132u2, iM90132u3, iM90132u4, iM90132u5, bArr);
    }

    @Override // p567q2.C17593z.a
    /* JADX INFO: renamed from: a */
    public void mo660a(C17592y.b bVar) {
        bVar.m85947K(this.f101142h, this.f101135a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20529a.class == obj.getClass()) {
            C20529a c20529a = (C20529a) obj;
            if (this.f101135a == c20529a.f101135a && this.f101136b.equals(c20529a.f101136b) && this.f101137c.equals(c20529a.f101137c) && this.f101138d == c20529a.f101138d && this.f101139e == c20529a.f101139e && this.f101140f == c20529a.f101140f && this.f101141g == c20529a.f101141g && Arrays.equals(this.f101142h, c20529a.f101142h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f101135a) * 31) + this.f101136b.hashCode()) * 31) + this.f101137c.hashCode()) * 31) + this.f101138d) * 31) + this.f101139e) * 31) + this.f101140f) * 31) + this.f101141g) * 31) + Arrays.hashCode(this.f101142h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f101136b + ", description=" + this.f101137c;
    }
}

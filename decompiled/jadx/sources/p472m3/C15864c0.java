package p472m3;

import java.util.Collections;
import java.util.List;
import p567q2.C17555d0;
import p631t2.C18615i0;
import p631t2.C18616j;
import p647u2.C18949g;

/* JADX INFO: renamed from: m3.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15864c0 {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f84171a;

    /* JADX INFO: renamed from: b */
    public final int f84172b;

    /* JADX INFO: renamed from: c */
    public final int f84173c;

    /* JADX INFO: renamed from: d */
    public final int f84174d;

    /* JADX INFO: renamed from: e */
    public final int f84175e;

    /* JADX INFO: renamed from: f */
    public final int f84176f;

    /* JADX INFO: renamed from: g */
    public final int f84177g;

    /* JADX INFO: renamed from: h */
    public final int f84178h;

    /* JADX INFO: renamed from: i */
    public final int f84179i;

    /* JADX INFO: renamed from: j */
    public final int f84180j;

    /* JADX INFO: renamed from: k */
    public final int f84181k;

    /* JADX INFO: renamed from: l */
    public final int f84182l;

    /* JADX INFO: renamed from: m */
    public final int f84183m;

    /* JADX INFO: renamed from: n */
    public final float f84184n;

    /* JADX INFO: renamed from: o */
    public final int f84185o;

    /* JADX INFO: renamed from: p */
    public final String f84186p;

    /* JADX INFO: renamed from: q */
    public final C18949g.k f84187q;

    public C15864c0(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, float f10, int i22, String str, C18949g.k kVar) {
        this.f84171a = list;
        this.f84172b = i10;
        this.f84173c = i11;
        this.f84174d = i12;
        this.f84175e = i13;
        this.f84176f = i14;
        this.f84177g = i15;
        this.f84178h = i16;
        this.f84179i = i17;
        this.f84180j = i18;
        this.f84181k = i19;
        this.f84182l = i20;
        this.f84183m = i21;
        this.f84184n = f10;
        this.f84185o = i22;
        this.f84186p = str;
        this.f84187q = kVar;
    }

    /* JADX INFO: renamed from: a */
    public static C15864c0 m81132a(C18615i0 c18615i0) throws C17555d0 {
        return m81133b(c18615i0, false, null);
    }

    /* JADX INFO: renamed from: b */
    public static C15864c0 m81133b(C18615i0 c18615i0, boolean z10, C18949g.k kVar) throws C17555d0 {
        boolean z11;
        int i10;
        C18949g.g gVarM92088t;
        try {
            if (z10) {
                c18615i0.m90114b0(4);
            } else {
                c18615i0.m90114b0(21);
            }
            int iM90096L = c18615i0.m90096L() & 3;
            int iM90096L2 = c18615i0.m90096L();
            int iM90120g = c18615i0.m90120g();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                z11 = true;
                if (i12 >= iM90096L2) {
                    break;
                }
                c18615i0.m90114b0(1);
                int iM90104T = c18615i0.m90104T();
                for (int i14 = 0; i14 < iM90104T; i14++) {
                    int iM90104T2 = c18615i0.m90104T();
                    i13 += iM90104T2 + 4;
                    c18615i0.m90114b0(iM90104T2);
                }
                i12++;
            }
            c18615i0.m90112a0(iM90120g);
            byte[] bArr = new byte[i13];
            C18949g.k kVar2 = kVar;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            float f10 = 1.0f;
            String strM90154j = null;
            int i27 = 0;
            int i28 = 0;
            while (i27 < iM90096L2) {
                int iM90096L3 = c18615i0.m90096L() & 63;
                int iM90104T3 = c18615i0.m90104T();
                int i29 = i11;
                C18949g.k kVarM92093y = kVar2;
                while (i29 < iM90104T3) {
                    int iM90104T4 = c18615i0.m90104T();
                    boolean z12 = z11;
                    byte[] bArr2 = C18949g.f96222a;
                    int i30 = iM90096L;
                    System.arraycopy(bArr2, i11, bArr, i28, bArr2.length);
                    int length = i28 + bArr2.length;
                    System.arraycopy(c18615i0.m90119f(), c18615i0.m90120g(), bArr, length, iM90104T4);
                    if (iM90096L3 == 32 && i29 == 0) {
                        kVarM92093y = C18949g.m92093y(bArr, length, length + iM90104T4);
                        i10 = iM90096L2;
                    } else {
                        if (iM90096L3 == 33 && i29 == 0) {
                            C18949g.h hVarM92089u = C18949g.m92089u(bArr, length, length + iM90104T4, kVarM92093y);
                            i15 = hVarM92089u.f96256b + 1;
                            i16 = hVarM92089u.f96262h;
                            int i31 = hVarM92089u.f96263i;
                            int i32 = hVarM92089u.f96264j;
                            i10 = iM90096L2;
                            int i33 = hVarM92089u.f96265k;
                            i20 = hVarM92089u.f96259e + 8;
                            i21 = hVarM92089u.f96260f + 8;
                            int i34 = hVarM92089u.f96268n;
                            int i35 = hVarM92089u.f96269o;
                            int i36 = hVarM92089u.f96270p;
                            float f11 = hVarM92089u.f96266l;
                            int i37 = hVarM92089u.f96267m;
                            C18949g.c cVar = hVarM92089u.f96257c;
                            if (cVar != null) {
                                strM90154j = C18616j.m90154j(cVar.f96231a, cVar.f96232b, cVar.f96233c, cVar.f96234d, cVar.f96235e, cVar.f96236f);
                            }
                            f10 = f11;
                            i26 = i37;
                            i23 = i35;
                            i24 = i36;
                            i19 = i33;
                            i22 = i34;
                            i18 = i32;
                            i17 = i31;
                        } else {
                            i10 = iM90096L2;
                            if (iM90096L3 == 39 && i29 == 0 && (gVarM92088t = C18949g.m92088t(bArr, length, length + iM90104T4)) != null && kVarM92093y != null) {
                                i11 = 0;
                                i25 = gVarM92088t.f96249d == kVarM92093y.f96277b.get(0).f96227b ? 4 : 5;
                            }
                        }
                        i11 = 0;
                    }
                    i28 = length + iM90104T4;
                    c18615i0.m90114b0(iM90104T4);
                    i29++;
                    z11 = z12;
                    iM90096L = i30;
                    iM90096L2 = i10;
                }
                i27++;
                kVar2 = kVarM92093y;
            }
            return new C15864c0(i13 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM90096L + 1, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, f10, i26, strM90154j, kVar2);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C17555d0.m85644a("Error parsing".concat(z10 ? "L-HEVC config" : "HEVC config"), e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C15864c0 m81134c(C18615i0 c18615i0, C18949g.k kVar) throws C17555d0 {
        return m81133b(c18615i0, true, kVar);
    }
}

package p345g4;

import androidx.media3.common.C1072a;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.jieli.jl_rcsp.constant.WatchConstant;
import kg.AbstractC15407z;
import p005a4.AbstractC0132i;
import p005a4.C0124a;
import p005a4.C0128e;
import p005a4.C0133j;
import p005a4.C0134k;
import p005a4.C0137n;
import p472m3.C15862b0;
import p567q2.C17593z;
import p631t2.C18615i0;
import p631t2.C18642w;
import p647u2.AbstractC18946d;
import p647u2.C18944b;

/* JADX INFO: renamed from: g4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13836j {
    /* JADX INFO: renamed from: a */
    public static C18944b m73468a(C17593z c17593z, String str) {
        for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
            C17593z.a aVarM85986d = c17593z.m85986d(i10);
            if (aVarM85986d instanceof C18944b) {
                C18944b c18944b = (C18944b) aVarM85986d;
                if (c18944b.f96207a.equals(str)) {
                    return c18944b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C0128e m73469b(int i10, C18615i0 c18615i0) {
        int iM90132u = c18615i0.m90132u();
        if (c18615i0.m90132u() == 1684108385) {
            c18615i0.m90114b0(8);
            String strM90091G = c18615i0.m90091G(iM90132u - 16);
            return new C0128e("und", strM90091G, strM90091G);
        }
        C18642w.m90344i("MetadataUtil", "Failed to parse comment attribute: " + AbstractC18946d.m92052a(i10));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static C0124a m73470c(C18615i0 c18615i0) {
        String str;
        int iM90132u = c18615i0.m90132u();
        if (c18615i0.m90132u() != 1684108385) {
            C18642w.m90344i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM73373p = C13828b.m73373p(c18615i0.m90132u());
        if (iM73373p == 13) {
            str = "image/jpeg";
        } else {
            str = iM73373p == 14 ? "image/png" : null;
        }
        if (str == null) {
            C18642w.m90344i("MetadataUtil", "Unrecognized cover art flags: " + iM73373p);
            return null;
        }
        c18615i0.m90114b0(4);
        int i10 = iM90132u - 16;
        byte[] bArr = new byte[i10];
        c18615i0.m90128q(bArr, 0, i10);
        return new C0124a(str, null, 3, bArr);
    }

    /* JADX INFO: renamed from: d */
    public static C17593z.a m73471d(C18615i0 c18615i0) {
        int iM90120g = c18615i0.m90120g() + c18615i0.m90132u();
        int iM90132u = c18615i0.m90132u();
        int i10 = (iM90132u >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iM90132u;
                if (i11 == 6516084) {
                    C0128e c0128eM73469b = m73469b(iM90132u, c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0128eM73469b;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    C0137n c0137nM73478k = m73478k(iM90132u, "TIT2", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    C0137n c0137nM73478k2 = m73478k(iM90132u, "TCOM", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k2;
                }
                if (i11 == 6578553) {
                    C0137n c0137nM73478k3 = m73478k(iM90132u, "TDRC", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k3;
                }
                if (i11 == 4280916) {
                    C0137n c0137nM73478k4 = m73478k(iM90132u, "TPE1", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k4;
                }
                if (i11 == 7630703) {
                    C0137n c0137nM73478k5 = m73478k(iM90132u, "TSSE", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k5;
                }
                if (i11 == 6384738) {
                    C0137n c0137nM73478k6 = m73478k(iM90132u, "TALB", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k6;
                }
                if (i11 == 7108978) {
                    C0137n c0137nM73478k7 = m73478k(iM90132u, "USLT", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k7;
                }
                if (i11 == 6776174) {
                    C0137n c0137nM73478k8 = m73478k(iM90132u, "TCON", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k8;
                }
                if (i11 == 6779504) {
                    C0137n c0137nM73478k9 = m73478k(iM90132u, "TIT1", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k9;
                }
            } else {
                if (iM90132u == 1735291493) {
                    C0137n c0137nM73477j = m73477j(c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73477j;
                }
                if (iM90132u == 1684632427) {
                    C0137n c0137nM73472e = m73472e(iM90132u, "TPOS", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73472e;
                }
                if (iM90132u == 1953655662) {
                    C0137n c0137nM73472e2 = m73472e(iM90132u, "TRCK", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73472e2;
                }
                if (iM90132u == 1953329263) {
                    AbstractC0132i abstractC0132iM73474g = m73474g(iM90132u, "TBPM", c18615i0, true, false);
                    c18615i0.m90112a0(iM90120g);
                    return abstractC0132iM73474g;
                }
                if (iM90132u == 1668311404) {
                    AbstractC0132i abstractC0132iM73474g2 = m73474g(iM90132u, "TCMP", c18615i0, true, true);
                    c18615i0.m90112a0(iM90120g);
                    return abstractC0132iM73474g2;
                }
                if (iM90132u == 1668249202) {
                    C0124a c0124aM73470c = m73470c(c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0124aM73470c;
                }
                if (iM90132u == 1631670868) {
                    C0137n c0137nM73478k10 = m73478k(iM90132u, "TPE2", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k10;
                }
                if (iM90132u == 1936682605) {
                    C0137n c0137nM73478k11 = m73478k(iM90132u, "TSOT", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k11;
                }
                if (iM90132u == 1936679276) {
                    C0137n c0137nM73478k12 = m73478k(iM90132u, "TSOA", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k12;
                }
                if (iM90132u == 1936679282) {
                    C0137n c0137nM73478k13 = m73478k(iM90132u, "TSOP", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k13;
                }
                if (iM90132u == 1936679265) {
                    C0137n c0137nM73478k14 = m73478k(iM90132u, "TSO2", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k14;
                }
                if (iM90132u == 1936679791) {
                    C0137n c0137nM73478k15 = m73478k(iM90132u, "TSOC", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k15;
                }
                if (iM90132u == 1920233063) {
                    AbstractC0132i abstractC0132iM73474g3 = m73474g(iM90132u, "ITUNESADVISORY", c18615i0, false, false);
                    c18615i0.m90112a0(iM90120g);
                    return abstractC0132iM73474g3;
                }
                if (iM90132u == 1885823344) {
                    AbstractC0132i abstractC0132iM73474g4 = m73474g(iM90132u, "ITUNESGAPLESS", c18615i0, false, true);
                    c18615i0.m90112a0(iM90120g);
                    return abstractC0132iM73474g4;
                }
                if (iM90132u == 1936683886) {
                    C0137n c0137nM73478k16 = m73478k(iM90132u, "TVSHOWSORT", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k16;
                }
                if (iM90132u == 1953919848) {
                    C0137n c0137nM73478k17 = m73478k(iM90132u, "TVSHOW", c18615i0);
                    c18615i0.m90112a0(iM90120g);
                    return c0137nM73478k17;
                }
                if (iM90132u == 757935405) {
                    AbstractC0132i abstractC0132iM73475h = m73475h(c18615i0, iM90120g);
                    c18615i0.m90112a0(iM90120g);
                    return abstractC0132iM73475h;
                }
            }
            C18642w.m90337b("MetadataUtil", "Skipped unknown metadata entry: " + AbstractC18946d.m92052a(iM90132u));
            c18615i0.m90112a0(iM90120g);
            return null;
        } catch (Throwable th2) {
            c18615i0.m90112a0(iM90120g);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C0137n m73472e(int i10, String str, C18615i0 c18615i0) {
        int iM90132u = c18615i0.m90132u();
        if (c18615i0.m90132u() == 1684108385 && iM90132u >= 22) {
            c18615i0.m90114b0(10);
            int iM90104T = c18615i0.m90104T();
            if (iM90104T > 0) {
                String str2 = "" + iM90104T;
                int iM90104T2 = c18615i0.m90104T();
                if (iM90104T2 > 0) {
                    str2 = str2 + WatchConstant.FAT_FS_ROOT + iM90104T2;
                }
                return new C0137n(str, null, AbstractC15407z.m79720D(str2));
            }
        }
        C18642w.m90344i("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC18946d.m92052a(i10));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static int m73473f(C18615i0 c18615i0) {
        int iM90132u = c18615i0.m90132u();
        if (c18615i0.m90132u() == 1684108385) {
            c18615i0.m90114b0(8);
            int i10 = iM90132u - 16;
            if (i10 == 1) {
                return c18615i0.m90096L();
            }
            if (i10 == 2) {
                return c18615i0.m90104T();
            }
            if (i10 == 3) {
                return c18615i0.m90099O();
            }
            if (i10 == 4 && (c18615i0.m90125n() & 128) == 0) {
                return c18615i0.m90100P();
            }
        }
        C18642w.m90344i("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC0132i m73474g(int i10, String str, C18615i0 c18615i0, boolean z10, boolean z11) {
        int iM73473f = m73473f(c18615i0);
        if (z11) {
            iM73473f = Math.min(1, iM73473f);
        }
        if (iM73473f >= 0) {
            return z10 ? new C0137n(str, null, AbstractC15407z.m79720D(Integer.toString(iM73473f))) : new C0128e("und", str, Integer.toString(iM73473f));
        }
        C18642w.m90344i("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC18946d.m92052a(i10));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC0132i m73475h(C18615i0 c18615i0, int i10) {
        String strM90091G = null;
        String strM90091G2 = null;
        int i11 = -1;
        int i12 = -1;
        while (c18615i0.m90120g() < i10) {
            int iM90120g = c18615i0.m90120g();
            int iM90132u = c18615i0.m90132u();
            int iM90132u2 = c18615i0.m90132u();
            c18615i0.m90114b0(4);
            if (iM90132u2 == 1835360622) {
                strM90091G = c18615i0.m90091G(iM90132u - 12);
            } else if (iM90132u2 == 1851878757) {
                strM90091G2 = c18615i0.m90091G(iM90132u - 12);
            } else {
                if (iM90132u2 == 1684108385) {
                    i11 = iM90120g;
                    i12 = iM90132u;
                }
                c18615i0.m90114b0(iM90132u - 12);
            }
        }
        if (strM90091G == null || strM90091G2 == null || i11 == -1) {
            return null;
        }
        c18615i0.m90112a0(i11);
        c18615i0.m90114b0(16);
        return new C0134k(strM90091G, strM90091G2, c18615i0.m90091G(i12 - 16));
    }

    /* JADX INFO: renamed from: i */
    public static C18944b m73476i(C18615i0 c18615i0, int i10, String str) {
        while (true) {
            int iM90120g = c18615i0.m90120g();
            if (iM90120g >= i10) {
                return null;
            }
            int iM90132u = c18615i0.m90132u();
            if (c18615i0.m90132u() == 1684108385) {
                int iM90132u2 = c18615i0.m90132u();
                int iM90132u3 = c18615i0.m90132u();
                int i11 = iM90132u - 16;
                byte[] bArr = new byte[i11];
                c18615i0.m90128q(bArr, 0, i11);
                return new C18944b(str, bArr, iM90132u3, iM90132u2);
            }
            c18615i0.m90112a0(iM90120g + iM90132u);
        }
    }

    /* JADX INFO: renamed from: j */
    public static C0137n m73477j(C18615i0 c18615i0) {
        String strM692a = C0133j.m692a(m73473f(c18615i0) - 1);
        if (strM692a != null) {
            return new C0137n("TCON", null, AbstractC15407z.m79720D(strM692a));
        }
        C18642w.m90344i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static C0137n m73478k(int i10, String str, C18615i0 c18615i0) {
        int iM90132u = c18615i0.m90132u();
        if (c18615i0.m90132u() == 1684108385) {
            c18615i0.m90114b0(8);
            return new C0137n(str, null, AbstractC15407z.m79720D(c18615i0.m90091G(iM90132u - 16)));
        }
        C18642w.m90344i("MetadataUtil", "Failed to parse text attribute: " + AbstractC18946d.m92052a(i10));
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static void m73479l(int i10, C15862b0 c15862b0, C1072a.b bVar) {
        if (i10 == 1 && c15862b0.m81116a()) {
            bVar.m5468d0(c15862b0.f84156a).m5469e0(c15862b0.f84157b);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m73480m(int i10, C17593z c17593z, C1072a.b bVar, C17593z c17593z2, C17593z... c17593zArr) {
        if (c17593z2 == null) {
            c17593z2 = new C17593z(new C17593z.a[0]);
        }
        if (c17593z != null) {
            for (int i11 = 0; i11 < c17593z.m85987e(); i11++) {
                C17593z.a aVarM85986d = c17593z.m85986d(i11);
                if (aVarM85986d instanceof C18944b) {
                    C18944b c18944b = (C18944b) aVarM85986d;
                    if (!c18944b.f96207a.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                        c17593z2 = c17593z2.m85983a(c18944b);
                    } else if (i10 == 2) {
                        c17593z2 = c17593z2.m85983a(c18944b);
                    }
                }
            }
        }
        for (C17593z c17593z3 : c17593zArr) {
            c17593z2 = c17593z2.m85984b(c17593z3);
        }
        if (c17593z2.m85987e() > 0) {
            bVar.m5482r0(c17593z2);
        }
    }
}

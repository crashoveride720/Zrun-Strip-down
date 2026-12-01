package p373hh;

import gh.AbstractC13982r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p580qg.InterfaceC17686u;
import p732xg.C20164a;
import p758yg.C20666a;

/* JADX INFO: renamed from: hh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C14371e extends AbstractC14367a {

    /* JADX INFO: renamed from: i */
    public static final int[] f79060i = {1, 10, 34, 70, WebSocketProtocol.PAYLOAD_SHORT};

    /* JADX INFO: renamed from: j */
    public static final int[] f79061j = {4, 20, 48, 81};

    /* JADX INFO: renamed from: k */
    public static final int[] f79062k = {0, 161, 961, 2015, 2715};

    /* JADX INFO: renamed from: l */
    public static final int[] f79063l = {0, 336, 1036, 1516};

    /* JADX INFO: renamed from: m */
    public static final int[] f79064m = {8, 6, 4, 3, 1};

    /* JADX INFO: renamed from: n */
    public static final int[] f79065n = {2, 4, 6, 8};

    /* JADX INFO: renamed from: o */
    public static final int[][] f79066o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* JADX INFO: renamed from: g */
    public final List<C14370d> f79067g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final List<C14370d> f79068h = new ArrayList();

    /* JADX INFO: renamed from: r */
    public static void m75143r(Collection<C14370d> collection, C14370d c14370d) {
        if (c14370d == null) {
            return;
        }
        for (C14370d c14370d2 : collection) {
            if (c14370d2.m75136b() == c14370d.m75136b()) {
                c14370d2.m75142e();
                return;
            }
        }
        collection.add(c14370d);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m75144t(C14370d c14370d, C14370d c14370d2) {
        int iM75135a = (c14370d.m75135a() + (c14370d2.m75135a() * 16)) % 79;
        int iM75139c = (c14370d.m75141d().m75139c() * 9) + c14370d2.m75141d().m75139c();
        if (iM75139c > 72) {
            iM75139c--;
        }
        if (iM75139c > 8) {
            iM75139c--;
        }
        return iM75135a == iM75139c;
    }

    /* JADX INFO: renamed from: u */
    public static C17683r m75145u(C14370d c14370d, C14370d c14370d2) {
        String strValueOf = String.valueOf((((long) c14370d.m75136b()) * 4537077) + ((long) c14370d2.m75136b()));
        StringBuilder sb2 = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(strValueOf);
        int i10 = 0;
        for (int i11 = 0; i11 < 13; i11++) {
            int iCharAt = sb2.charAt(i11) - '0';
            if ((i11 & 1) == 0) {
                iCharAt *= 3;
            }
            i10 += iCharAt;
        }
        int i12 = 10 - (i10 % 10);
        if (i12 == 10) {
            i12 = 0;
        }
        sb2.append(i12);
        C17685t[] c17685tArrM75137a = c14370d.m75141d().m75137a();
        C17685t[] c17685tArrM75137a2 = c14370d2.m75141d().m75137a();
        return new C17683r(sb2.toString(), null, new C17685t[]{c17685tArrM75137a[0], c17685tArrM75137a[1], c17685tArrM75137a2[0], c17685tArrM75137a2[1]}, EnumC17666a.RSS_14);
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m {
        m75143r(this.f79067g, m75148w(c20164a, false, i10, map));
        c20164a.m95408p();
        m75143r(this.f79068h, m75148w(c20164a, true, i10, map));
        c20164a.m95408p();
        for (C14370d c14370d : this.f79067g) {
            if (c14370d.m75140c() > 1) {
                for (C14370d c14370d2 : this.f79068h) {
                    if (c14370d2.m75140c() > 1 && m75144t(c14370d, c14370d2)) {
                        return m75145u(c14370d, c14370d2);
                    }
                }
            }
        }
        throw C17678m.m86252a();
    }

    @Override // gh.AbstractC13982r, p580qg.InterfaceC17681p
    public void reset() {
        this.f79067g.clear();
        this.f79068h.clear();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[PHI: r6 r7
      0x0025: PHI (r6v7 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r7v11 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[PHI: r6 r7
      0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r6 r7
      0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: s */
    public final void m75146s(boolean z10, int i10) throws C17678m {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int iM97274d = C20666a.m97274d(m75133m());
        int iM97274d2 = C20666a.m97274d(m75131k());
        boolean z15 = true;
        if (z10) {
            if (iM97274d > 12) {
                z12 = true;
                z11 = false;
            } else if (iM97274d < 4) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iM97274d2 > 12) {
                z14 = true;
                z13 = false;
            } else if (iM97274d2 < 4) {
                z13 = true;
                z14 = false;
            } else {
                z13 = false;
                z14 = false;
            }
        } else {
            if (iM97274d > 11) {
                z12 = true;
                z11 = false;
            } else if (iM97274d < 5) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iM97274d2 > 10) {
                z14 = true;
                z13 = false;
            } else if (iM97274d2 < 4) {
                z13 = true;
                z14 = false;
            } else {
                z13 = false;
                z14 = false;
            }
        }
        int i11 = (iM97274d + iM97274d2) - i10;
        boolean z16 = (iM97274d & 1) == z10;
        boolean z17 = (iM97274d2 & 1) == 1;
        if (i11 != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw C17678m.m86252a();
                }
                if (z16) {
                    if (z17) {
                        throw C17678m.m86252a();
                    }
                    z12 = true;
                } else {
                    if (!z17) {
                        throw C17678m.m86252a();
                    }
                    z14 = true;
                }
            } else if (z16) {
                if (!z17) {
                    throw C17678m.m86252a();
                }
                if (iM97274d < iM97274d2) {
                    z14 = true;
                } else {
                    z13 = true;
                    z12 = true;
                }
            } else if (z17) {
                throw C17678m.m86252a();
            }
            z15 = z11;
        } else if (z16) {
            if (z17) {
                throw C17678m.m86252a();
            }
        } else {
            if (!z17) {
                throw C17678m.m86252a();
            }
            z13 = true;
            z15 = z11;
        }
        if (z15) {
            if (z12) {
                throw C17678m.m86252a();
            }
            AbstractC14367a.m75126o(m75133m(), m75134n());
        }
        if (z12) {
            AbstractC14367a.m75125h(m75133m(), m75134n());
        }
        if (z13) {
            if (z14) {
                throw C17678m.m86252a();
            }
            AbstractC14367a.m75126o(m75131k(), m75134n());
        }
        if (z14) {
            AbstractC14367a.m75125h(m75131k(), m75132l());
        }
    }

    /* JADX INFO: renamed from: v */
    public final C14368b m75147v(C20164a c20164a, C14369c c14369c, boolean z10) throws C17678m {
        int[] iArrM75129i = m75129i();
        Arrays.fill(iArrM75129i, 0);
        if (z10) {
            AbstractC13982r.m73838g(c20164a, c14369c.m75138b()[0], iArrM75129i);
        } else {
            AbstractC13982r.m73837f(c20164a, c14369c.m75138b()[1], iArrM75129i);
            int i10 = 0;
            for (int length = iArrM75129i.length - 1; i10 < length; length--) {
                int i11 = iArrM75129i[i10];
                iArrM75129i[i10] = iArrM75129i[length];
                iArrM75129i[length] = i11;
                i10++;
            }
        }
        int i12 = z10 ? 16 : 15;
        float fM97274d = C20666a.m97274d(iArrM75129i) / i12;
        int[] iArrM75133m = m75133m();
        int[] iArrM75131k = m75131k();
        float[] fArrM75134n = m75134n();
        float[] fArrM75132l = m75132l();
        for (int i13 = 0; i13 < iArrM75129i.length; i13++) {
            float f10 = iArrM75129i[i13] / fM97274d;
            int i14 = (int) (0.5f + f10);
            if (i14 <= 0) {
                i14 = 1;
            } else if (i14 > 8) {
                i14 = 8;
            }
            int i15 = i13 / 2;
            if ((i13 & 1) == 0) {
                iArrM75133m[i15] = i14;
                fArrM75134n[i15] = f10 - i14;
            } else {
                iArrM75131k[i15] = i14;
                fArrM75132l[i15] = f10 - i14;
            }
        }
        m75146s(z10, i12);
        int i16 = 0;
        int i17 = 0;
        for (int length2 = iArrM75133m.length - 1; length2 >= 0; length2--) {
            int i18 = iArrM75133m[length2];
            i16 = (i16 * 9) + i18;
            i17 += i18;
        }
        int i19 = 0;
        int i20 = 0;
        for (int length3 = iArrM75131k.length - 1; length3 >= 0; length3--) {
            int i21 = iArrM75131k[length3];
            i19 = (i19 * 9) + i21;
            i20 += i21;
        }
        int i22 = i16 + (i19 * 3);
        if (!z10) {
            if ((i20 & 1) != 0 || i20 > 10 || i20 < 4) {
                throw C17678m.m86252a();
            }
            int i23 = (10 - i20) / 2;
            int i24 = f79065n[i23];
            return new C14368b((C14372f.m75152b(iArrM75131k, 9 - i24, false) * f79061j[i23]) + C14372f.m75152b(iArrM75133m, i24, true) + f79063l[i23], i22);
        }
        if ((i17 & 1) != 0 || i17 > 12 || i17 < 4) {
            throw C17678m.m86252a();
        }
        int i25 = (12 - i17) / 2;
        int i26 = f79064m[i25];
        return new C14368b((C14372f.m75152b(iArrM75133m, i26, false) * f79060i[i25]) + C14372f.m75152b(iArrM75131k, 9 - i26, true) + f79062k[i25], i22);
    }

    /* JADX INFO: renamed from: w */
    public final C14370d m75148w(C20164a c20164a, boolean z10, int i10, Map<EnumC17670e, ?> map) {
        try {
            C14369c c14369cM75150y = m75150y(c20164a, i10, z10, m75149x(c20164a, z10));
            InterfaceC17686u interfaceC17686u = map == null ? null : (InterfaceC17686u) map.get(EnumC17670e.NEED_RESULT_POINT_CALLBACK);
            if (interfaceC17686u != null) {
                int[] iArrM75138b = c14369cM75150y.m75138b();
                float fM95405l = ((iArrM75138b[0] + iArrM75138b[1]) - 1) / 2.0f;
                if (z10) {
                    fM95405l = (c20164a.m95405l() - 1) - fM95405l;
                }
                interfaceC17686u.mo70439a(new C17685t(fM95405l, i10));
            }
            C14368b c14368bM75147v = m75147v(c20164a, c14369cM75150y, true);
            C14368b c14368bM75147v2 = m75147v(c20164a, c14369cM75150y, false);
            return new C14370d((c14368bM75147v.m75136b() * 1597) + c14368bM75147v2.m75136b(), c14368bM75147v.m75135a() + (c14368bM75147v2.m75135a() * 4), c14369cM75150y);
        } catch (C17678m unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public final int[] m75149x(C20164a c20164a, boolean z10) throws C17678m {
        int[] iArrM75130j = m75130j();
        iArrM75130j[0] = 0;
        iArrM75130j[1] = 0;
        iArrM75130j[2] = 0;
        iArrM75130j[3] = 0;
        int iM95405l = c20164a.m95405l();
        int i10 = 0;
        boolean z11 = false;
        while (i10 < iM95405l) {
            z11 = !c20164a.m95401h(i10);
            if (z10 == z11) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        int i12 = i10;
        while (i10 < iM95405l) {
            if (c20164a.m95401h(i10) != z11) {
                iArrM75130j[i11] = iArrM75130j[i11] + 1;
            } else {
                if (i11 != 3) {
                    i11++;
                } else {
                    if (AbstractC14367a.m75127p(iArrM75130j)) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArrM75130j[0] + iArrM75130j[1];
                    iArrM75130j[0] = iArrM75130j[2];
                    iArrM75130j[1] = iArrM75130j[3];
                    iArrM75130j[2] = 0;
                    iArrM75130j[3] = 0;
                    i11--;
                }
                iArrM75130j[i11] = 1;
                z11 = !z11;
            }
            i10++;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: y */
    public final C14369c m75150y(C20164a c20164a, int i10, boolean z10, int[] iArr) throws C17678m {
        int i11;
        boolean zM95401h = c20164a.m95401h(iArr[0]);
        int i12 = iArr[0] - 1;
        while (i12 >= 0 && zM95401h != c20164a.m95401h(i12)) {
            i12--;
        }
        int i13 = i12 + 1;
        int i14 = iArr[0] - i13;
        int[] iArrM75130j = m75130j();
        System.arraycopy(iArrM75130j, 0, iArrM75130j, 1, iArrM75130j.length - 1);
        iArrM75130j[0] = i14;
        int iM75128q = AbstractC14367a.m75128q(iArrM75130j, f79066o);
        int iM95405l = iArr[1];
        if (z10) {
            int iM95405l2 = (c20164a.m95405l() - 1) - i13;
            iM95405l = (c20164a.m95405l() - 1) - iM95405l;
            i11 = iM95405l2;
        } else {
            i11 = i13;
        }
        return new C14369c(iM75128q, new int[]{i13, iArr[1]}, i11, iM95405l, i10);
    }
}

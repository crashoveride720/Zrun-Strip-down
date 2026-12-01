package p460lh;

import java.lang.reflect.Array;
import java.util.ArrayList;
import kh.C15409a;
import mh.C15990a;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17685t;
import p732xg.C20165b;
import p732xg.C20168e;
import p758yg.C20666a;

/* JADX INFO: renamed from: lh.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C15736j {

    /* JADX INFO: renamed from: a */
    public static final C15990a f83971a = new C15990a();

    /* JADX INFO: renamed from: a */
    public static C15729c m80852a(C15734h c15734h) throws C17678m {
        int[] iArrM80843j;
        if (c15734h == null || (iArrM80843j = c15734h.m80843j()) == null) {
            return null;
        }
        int iM80867p = m80867p(iArrM80843j);
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArrM80843j) {
            i11 += iM80867p - i12;
            if (i12 > 0) {
                break;
            }
        }
        C15730d[] c15730dArrM80837d = c15734h.m80837d();
        for (int i13 = 0; i11 > 0 && c15730dArrM80837d[i13] == null; i13++) {
            i11--;
        }
        for (int length = iArrM80843j.length - 1; length >= 0; length--) {
            int i14 = iArrM80843j[length];
            i10 += iM80867p - i14;
            if (i14 > 0) {
                break;
            }
        }
        for (int length2 = c15730dArrM80837d.length - 1; i10 > 0 && c15730dArrM80837d[length2] == null; length2--) {
            i10--;
        }
        return c15734h.m80834a().m80791a(i11, i10, c15734h.m80844k());
    }

    /* JADX INFO: renamed from: b */
    public static void m80853b(C15732f c15732f, C15728b[][] c15728bArr) throws C17678m {
        C15728b c15728b = c15728bArr[0][1];
        int[] iArrM80788a = c15728b.m80788a();
        int iM80826j = (c15732f.m80826j() * c15732f.m80828l()) - m80869r(c15732f.m80827k());
        if (iArrM80788a.length == 0) {
            if (iM80826j <= 0 || iM80826j > 928) {
                throw C17678m.m86252a();
            }
            c15728b.m80789b(iM80826j);
            return;
        }
        if (iArrM80788a[0] == iM80826j || iM80826j <= 0 || iM80826j > 928) {
            return;
        }
        c15728b.m80789b(iM80826j);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static int m80854c(C20165b c20165b, int i10, int i11, boolean z10, int i12, int i13) {
        int i14 = z10 ? -1 : 1;
        int i15 = i12;
        for (int i16 = 0; i16 < 2; i16++) {
            while (true) {
                if (!z10) {
                    if (i15 >= i11) {
                        break;
                    }
                    if (z10 == c20165b.m95417f(i15, i13)) {
                        break;
                        break;
                    }
                    if (Math.abs(i12 - i15) > 2) {
                        return i12;
                    }
                    i15 += i14;
                } else {
                    if (i15 < i10) {
                        break;
                    }
                    if (z10 == c20165b.m95417f(i15, i13)) {
                        break;
                    }
                    if (Math.abs(i12 - i15) > 2) {
                        return i12;
                    }
                    i15 += i14;
                }
            }
            i14 = -i14;
            z10 = !z10;
        }
        return i15;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m80855d(int i10, int i11, int i12) {
        return i11 + (-2) <= i10 && i10 <= i12 + 2;
    }

    /* JADX INFO: renamed from: e */
    public static int m80856e(int[] iArr, int[] iArr2, int i10) throws C17669d {
        if ((iArr2 == null || iArr2.length <= (i10 / 2) + 3) && i10 >= 0 && i10 <= 512) {
            return f83971a.m81628a(iArr, i10, iArr2);
        }
        throw C17669d.m86235a();
    }

    /* JADX INFO: renamed from: f */
    public static C15728b[][] m80857f(C15732f c15732f) {
        int iM80802c;
        C15728b[][] c15728bArr = (C15728b[][]) Array.newInstance((Class<?>) C15728b.class, c15732f.m80828l(), c15732f.m80826j() + 2);
        for (C15728b[] c15728bArr2 : c15728bArr) {
            int i10 = 0;
            while (true) {
                if (i10 < c15728bArr2.length) {
                    c15728bArr2[i10] = new C15728b();
                    i10++;
                }
            }
        }
        int i11 = 0;
        for (C15733g c15733g : c15732f.m80831o()) {
            if (c15733g != null) {
                for (C15730d c15730d : c15733g.m80837d()) {
                    if (c15730d != null && (iM80802c = c15730d.m80802c()) >= 0 && iM80802c < c15728bArr.length) {
                        c15728bArr[iM80802c][i11].m80789b(c15730d.m80804e());
                    }
                }
            }
            i11++;
        }
        return c15728bArr;
    }

    /* JADX INFO: renamed from: g */
    public static C20168e m80858g(C15732f c15732f) throws C17678m, C17673h, C17669d {
        C15728b[][] c15728bArrM80857f = m80857f(c15732f);
        m80853b(c15732f, c15728bArrM80857f);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c15732f.m80828l() * c15732f.m80826j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < c15732f.m80828l(); i10++) {
            int i11 = 0;
            while (i11 < c15732f.m80826j()) {
                int i12 = i11 + 1;
                int[] iArrM80788a = c15728bArrM80857f[i10][i12].m80788a();
                int iM80826j = (c15732f.m80826j() * i10) + i11;
                if (iArrM80788a.length == 0) {
                    arrayList.add(Integer.valueOf(iM80826j));
                } else if (iArrM80788a.length == 1) {
                    iArr[iM80826j] = iArrM80788a[0];
                } else {
                    arrayList3.add(Integer.valueOf(iM80826j));
                    arrayList2.add(iArrM80788a);
                }
                i11 = i12;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i13 = 0; i13 < size; i13++) {
            iArr2[i13] = (int[]) arrayList2.get(i13);
        }
        return m80859h(c15732f.m80827k(), iArr, C15409a.m79760b(arrayList), C15409a.m79760b(arrayList3), iArr2);
    }

    /* JADX INFO: renamed from: h */
    public static C20168e m80859h(int i10, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws C17673h, C17669d {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i11 = 100;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                throw C17669d.m86235a();
            }
            for (int i13 = 0; i13 < length; i13++) {
                iArr[iArr3[i13]] = iArr4[i13][iArr5[i13]];
            }
            try {
                return m80861j(iArr, i10, iArr2);
            } catch (C17669d unused) {
                if (length == 0) {
                    throw C17669d.m86235a();
                }
                for (int i14 = 0; i14 < length; i14++) {
                    int i15 = iArr5[i14];
                    if (i15 < iArr4[i14].length - 1) {
                        iArr5[i14] = i15 + 1;
                        break;
                    }
                    iArr5[i14] = 0;
                    if (i14 == length - 1) {
                        throw C17669d.m86235a();
                    }
                }
                i11 = i12;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ef A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static C20168e m80860i(C20165b c20165b, C17685t c17685t, C17685t c17685t2, C17685t c17685t3, C17685t c17685t4, int i10, int i11) throws C17678m, C17673h, C17669d {
        C15733g c15734h;
        C15733g c15733g;
        int i12;
        int i13;
        C15730d c15730dM80862k;
        C15734h c15734h2 = null;
        boolean z10 = true;
        C15729c c15729c = new C15729c(c20165b, c17685t, c17685t2, c17685t3, c17685t4);
        C15734h c15734hM80870s = null;
        boolean z11 = true;
        while (true) {
            C15734h c15734hM80870s2 = c17685t != null ? m80870s(c20165b, c15729c, c17685t, true, i10, i11) : c15734h2;
            if (c17685t3 != null) {
                c15734hM80870s = m80870s(c20165b, c15729c, c17685t3, false, i10, i11);
            }
            C15729c c15729c2 = c15729c;
            C15732f c15732fM80873v = m80873v(c15734hM80870s2, c15734hM80870s);
            if (c15732fM80873v == null) {
                throw C17678m.m86252a();
            }
            c15729c = c15732fM80873v.m80829m();
            if (!z11 || c15729c == null || (c15729c.m80797g() >= c15729c2.m80797g() && c15729c.m80795e() <= c15729c2.m80795e())) {
                c15732fM80873v.m80832p(c15729c2);
                int iM80826j = c15732fM80873v.m80826j() + 1;
                c15732fM80873v.m80833q(0, c15734hM80870s2);
                c15732fM80873v.m80833q(iM80826j, c15734hM80870s);
                boolean z12 = c15734hM80870s2 != null;
                int i14 = i10;
                int i15 = i11;
                int i16 = 1;
                while (i16 <= iM80826j) {
                    int i17 = z12 ? i16 : iM80826j - i16;
                    if (c15732fM80873v.m80830n(i17) == null) {
                        if (i17 == 0 || i17 == iM80826j) {
                            c15734h = new C15734h(c15729c2, i17 == 0 ? z10 : false);
                        } else {
                            c15734h = new C15733g(c15729c2);
                        }
                        c15732fM80873v.m80833q(i17, c15734h);
                        int i18 = -1;
                        int iMin = i14;
                        int iMax = i15;
                        int iM80797g = c15729c2.m80797g();
                        int i19 = -1;
                        while (iM80797g <= c15729c2.m80795e()) {
                            int iM80871t = m80871t(c15732fM80873v, i17, iM80797g, z12);
                            if (iM80871t >= 0 && iM80871t <= c15729c2.m80794d()) {
                                c15733g = c15734h;
                                i12 = i18;
                                i13 = iM80871t;
                                c15730dM80862k = m80862k(c20165b, c15729c2.m80796f(), c15729c2.m80794d(), z12, i13, iM80797g, iMin, iMax);
                                if (c15730dM80862k != null) {
                                    c15733g.m80839f(iM80797g, c15730dM80862k);
                                    iMin = Math.min(iMin, c15730dM80862k.m80805f());
                                    iMax = Math.max(iMax, c15730dM80862k.m80805f());
                                    i19 = i13;
                                }
                            } else if (i19 != i18) {
                                iM80871t = i19;
                                c15733g = c15734h;
                                i12 = i18;
                                i13 = iM80871t;
                                c15730dM80862k = m80862k(c20165b, c15729c2.m80796f(), c15729c2.m80794d(), z12, i13, iM80797g, iMin, iMax);
                                if (c15730dM80862k != null) {
                                    c15733g.m80839f(iM80797g, c15730dM80862k);
                                    iMin = Math.min(iMin, c15730dM80862k.m80805f());
                                    iMax = Math.max(iMax, c15730dM80862k.m80805f());
                                    i19 = i13;
                                }
                            } else {
                                c15733g = c15734h;
                                i12 = i18;
                            }
                            iM80797g++;
                            c15734h = c15733g;
                            i18 = i12;
                        }
                        i14 = iMin;
                        i15 = iMax;
                    }
                    i16++;
                    z10 = true;
                }
                return m80858g(c15732fM80873v);
            }
            c15734h2 = c15734hM80870s2;
            z11 = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static C20168e m80861j(int[] iArr, int i10, int[] iArr2) throws C17673h, C17669d {
        if (iArr.length == 0) {
            throw C17673h.m86239a();
        }
        int i11 = 1 << (i10 + 1);
        int iM80856e = m80856e(iArr, iArr2, i11);
        m80874w(iArr, i11);
        C20168e c20168eM80811b = C15731e.m80811b(iArr, String.valueOf(i10));
        c20168eM80811b.m95446k(Integer.valueOf(iM80856e));
        c20168eM80811b.m95445j(Integer.valueOf(iArr2.length));
        return c20168eM80811b;
    }

    /* JADX INFO: renamed from: k */
    public static C15730d m80862k(C20165b c20165b, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
        int i16;
        int iM80850d;
        int iM79759a;
        int iM80854c = m80854c(c20165b, i10, i11, z10, i12, i13);
        int[] iArrM80868q = m80868q(c20165b, i10, i11, z10, iM80854c, i13);
        if (iArrM80868q == null) {
            return null;
        }
        int iM97274d = C20666a.m97274d(iArrM80868q);
        if (z10) {
            i16 = iM80854c + iM97274d;
        } else {
            for (int i17 = 0; i17 < iArrM80868q.length / 2; i17++) {
                int i18 = iArrM80868q[i17];
                iArrM80868q[i17] = iArrM80868q[(iArrM80868q.length - 1) - i17];
                iArrM80868q[(iArrM80868q.length - 1) - i17] = i18;
            }
            iM80854c -= iM97274d;
            i16 = iM80854c;
        }
        if (m80855d(iM97274d, i14, i15) && (iM79759a = C15409a.m79759a((iM80850d = C15735i.m80850d(iArrM80868q)))) != -1) {
            return new C15730d(iM80854c, i16, m80865n(iM80850d), iM79759a);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C15727a m80863l(C15734h c15734h, C15734h c15734h2) {
        C15727a c15727aM80842i;
        C15727a c15727aM80842i2;
        if (c15734h == null || (c15727aM80842i = c15734h.m80842i()) == null) {
            if (c15734h2 == null) {
                return null;
            }
            return c15734h2.m80842i();
        }
        if (c15734h2 == null || (c15727aM80842i2 = c15734h2.m80842i()) == null || c15727aM80842i.m80783a() == c15727aM80842i2.m80783a() || c15727aM80842i.m80784b() == c15727aM80842i2.m80784b() || c15727aM80842i.m80785c() == c15727aM80842i2.m80785c()) {
            return c15727aM80842i;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static int[] m80864m(int i10) {
        int[] iArr = new int[8];
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i10 & 1;
            if (i13 != i11) {
                i12--;
                if (i12 < 0) {
                    return iArr;
                }
                i11 = i13;
            }
            iArr[i12] = iArr[i12] + 1;
            i10 >>= 1;
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m80865n(int i10) {
        return m80866o(m80864m(i10));
    }

    /* JADX INFO: renamed from: o */
    public static int m80866o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* JADX INFO: renamed from: p */
    public static int m80867p(int[] iArr) {
        int iMax = -1;
        for (int i10 : iArr) {
            iMax = Math.max(iMax, i10);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 A[EDGE_INSN: B:28:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:7:0x000c->B:31:0x000c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001b A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public static int[] m80868q(C20165b c20165b, int i10, int i11, boolean z10, int i12, int i13) {
        int[] iArr = new int[8];
        int i14 = z10 ? 1 : -1;
        int i15 = 0;
        boolean z11 = z10;
        while (true) {
            if (!z10) {
                if (i12 < i10) {
                    break;
                }
                if (i15 < 8) {
                    break;
                    break;
                }
                if (c20165b.m95417f(i12, i13) == z11) {
                    iArr[i15] = iArr[i15] + 1;
                    i12 += i14;
                } else {
                    i15++;
                    z11 = !z11;
                }
            } else {
                if (i12 >= i11) {
                    break;
                }
                if (i15 < 8) {
                    break;
                }
                if (c20165b.m95417f(i12, i13) == z11) {
                    iArr[i15] = iArr[i15] + 1;
                    i12 += i14;
                } else {
                    i15++;
                    z11 = !z11;
                }
            }
        }
        if (i15 != 8) {
            if (z10) {
                i10 = i11;
            }
            if (i12 != i10 || i15 != 7) {
                return null;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: r */
    public static int m80869r(int i10) {
        return 2 << i10;
    }

    /* JADX INFO: renamed from: s */
    public static C15734h m80870s(C20165b c20165b, C15729c c15729c, C17685t c17685t, boolean z10, int i10, int i11) {
        C15734h c15734h = new C15734h(c15729c, z10);
        int i12 = 0;
        while (i12 < 2) {
            int i13 = i12 == 0 ? 1 : -1;
            int iM86265c = (int) c17685t.m86265c();
            for (int iM86266d = (int) c17685t.m86266d(); iM86266d <= c15729c.m80795e() && iM86266d >= c15729c.m80797g(); iM86266d += i13) {
                C15730d c15730dM80862k = m80862k(c20165b, 0, c20165b.m95423l(), z10, iM86265c, iM86266d, i10, i11);
                if (c15730dM80862k != null) {
                    c15734h.m80839f(iM86266d, c15730dM80862k);
                    iM86265c = z10 ? c15730dM80862k.m80803d() : c15730dM80862k.m80801b();
                }
            }
            i12++;
        }
        return c15734h;
    }

    /* JADX INFO: renamed from: t */
    public static int m80871t(C15732f c15732f, int i10, int i11, boolean z10) {
        int i12 = z10 ? 1 : -1;
        int i13 = i10 - i12;
        C15730d c15730dM80835b = m80872u(c15732f, i13) ? c15732f.m80830n(i13).m80835b(i11) : null;
        if (c15730dM80835b != null) {
            return z10 ? c15730dM80835b.m80801b() : c15730dM80835b.m80803d();
        }
        C15730d c15730dM80836c = c15732f.m80830n(i10).m80836c(i11);
        if (c15730dM80836c != null) {
            return z10 ? c15730dM80836c.m80803d() : c15730dM80836c.m80801b();
        }
        if (m80872u(c15732f, i13)) {
            c15730dM80836c = c15732f.m80830n(i13).m80836c(i11);
        }
        if (c15730dM80836c != null) {
            return z10 ? c15730dM80836c.m80801b() : c15730dM80836c.m80803d();
        }
        int i14 = 0;
        while (true) {
            i10 -= i12;
            if (!m80872u(c15732f, i10)) {
                C15729c c15729cM80829m = c15732f.m80829m();
                return z10 ? c15729cM80829m.m80796f() : c15729cM80829m.m80794d();
            }
            for (C15730d c15730d : c15732f.m80830n(i10).m80837d()) {
                if (c15730d != null) {
                    return (z10 ? c15730d.m80801b() : c15730d.m80803d()) + (i12 * i14 * (c15730d.m80801b() - c15730d.m80803d()));
                }
            }
            i14++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static boolean m80872u(C15732f c15732f, int i10) {
        return i10 >= 0 && i10 <= c15732f.m80826j() + 1;
    }

    /* JADX INFO: renamed from: v */
    public static C15732f m80873v(C15734h c15734h, C15734h c15734h2) throws C17678m {
        C15727a c15727aM80863l;
        if ((c15734h == null && c15734h2 == null) || (c15727aM80863l = m80863l(c15734h, c15734h2)) == null) {
            return null;
        }
        return new C15732f(c15727aM80863l, C15729c.m80790j(m80852a(c15734h), m80852a(c15734h2)));
    }

    /* JADX INFO: renamed from: w */
    public static void m80874w(int[] iArr, int i10) throws C17673h {
        if (iArr.length < 4) {
            throw C17673h.m86239a();
        }
        int i11 = iArr[0];
        if (i11 > iArr.length) {
            throw C17673h.m86239a();
        }
        if (i11 == 0) {
            if (i10 >= iArr.length) {
                throw C17673h.m86239a();
            }
            iArr[0] = iArr.length - i10;
        }
    }
}

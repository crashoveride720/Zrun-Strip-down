package gh;

import java.util.Arrays;
import java.util.Map;
import p580qg.AbstractC17682q;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p580qg.EnumC17684s;
import p580qg.InterfaceC17686u;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.y */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13989y extends AbstractC13982r {

    /* JADX INFO: renamed from: d */
    public static final int[] f77449d = {1, 1, 1};

    /* JADX INFO: renamed from: e */
    public static final int[] f77450e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f */
    public static final int[] f77451f = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: g */
    public static final int[][] f77452g;

    /* JADX INFO: renamed from: h */
    public static final int[][] f77453h;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f77454a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    public final C13988x f77455b = new C13988x();

    /* JADX INFO: renamed from: c */
    public final C13977m f77456c = new C13977m();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f77452g = iArr;
        int[][] iArr2 = new int[20][];
        f77453h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f77452g[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f77453h[i10] = iArr4;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m73856i(CharSequence charSequence) throws C17673h {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        return m73861r(charSequence.subSequence(0, i10)) == Character.digit(charSequence.charAt(i10), 10);
    }

    /* JADX INFO: renamed from: j */
    public static int m73857j(C20164a c20164a, int[] iArr, int i10, int[][] iArr2) throws C17678m {
        AbstractC13982r.m73837f(c20164a, i10, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float fM73836e = AbstractC13982r.m73836e(iArr, iArr2[i12], 0.7f);
            if (fM73836e < f10) {
                i11 = i12;
                f10 = fM73836e;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: n */
    public static int[] m73858n(C20164a c20164a, int i10, boolean z10, int[] iArr) throws C17678m {
        return m73859o(c20164a, i10, z10, iArr, new int[iArr.length]);
    }

    /* JADX INFO: renamed from: o */
    public static int[] m73859o(C20164a c20164a, int i10, boolean z10, int[] iArr, int[] iArr2) throws C17678m {
        int iM95405l = c20164a.m95405l();
        int iM95404k = z10 ? c20164a.m95404k(i10) : c20164a.m95403j(i10);
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = iM95404k;
        while (iM95404k < iM95405l) {
            if (c20164a.m95401h(iM95404k) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (AbstractC13982r.m73836e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, iM95404k};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            iM95404k++;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: p */
    public static int[] m73860p(C20164a c20164a) throws C17678m {
        int[] iArr = new int[f77449d.length];
        int[] iArrM73859o = null;
        boolean zM95407n = false;
        int i10 = 0;
        while (!zM95407n) {
            int[] iArr2 = f77449d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrM73859o = m73859o(c20164a, i10, false, iArr2, iArr);
            int i11 = iArrM73859o[0];
            int i12 = iArrM73859o[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                zM95407n = c20164a.m95407n(i13, i11, false);
            }
            i10 = i12;
        }
        return iArrM73859o;
    }

    /* JADX INFO: renamed from: r */
    public static int m73861r(CharSequence charSequence) throws C17673h {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int iCharAt = charSequence.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw C17673h.m86239a();
            }
            i10 += iCharAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int iCharAt2 = charSequence.charAt(i13) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw C17673h.m86239a();
            }
            i12 += iCharAt2;
        }
        return (1000 - i12) % 10;
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        return mo73845m(i10, c20164a, m73860p(c20164a), map);
    }

    /* JADX INFO: renamed from: h */
    public boolean mo73800h(String str) throws C17673h {
        return m73856i(str);
    }

    /* JADX INFO: renamed from: k */
    public int[] mo73801k(C20164a c20164a, int i10) throws C17678m {
        return m73858n(c20164a, i10, false, f77449d);
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo73802l(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m;

    /* JADX INFO: renamed from: m */
    public C17683r mo73845m(int i10, C20164a c20164a, int[] iArr, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        int length;
        String strM73828c;
        InterfaceC17686u interfaceC17686u = map == null ? null : (InterfaceC17686u) map.get(EnumC17670e.NEED_RESULT_POINT_CALLBACK);
        int i11 = 0;
        if (interfaceC17686u != null) {
            interfaceC17686u.mo70439a(new C17685t((iArr[0] + iArr[1]) / 2.0f, i10));
        }
        StringBuilder sb2 = this.f77454a;
        sb2.setLength(0);
        int iMo73802l = mo73802l(c20164a, iArr, sb2);
        if (interfaceC17686u != null) {
            interfaceC17686u.mo70439a(new C17685t(iMo73802l, i10));
        }
        int[] iArrMo73801k = mo73801k(c20164a, iMo73802l);
        if (interfaceC17686u != null) {
            interfaceC17686u.mo70439a(new C17685t((iArrMo73801k[0] + iArrMo73801k[1]) / 2.0f, i10));
        }
        int i12 = iArrMo73801k[1];
        int i13 = (i12 - iArrMo73801k[0]) + i12;
        if (i13 >= c20164a.m95405l() || !c20164a.m95407n(i12, i13, false)) {
            throw C17678m.m86252a();
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw C17673h.m86239a();
        }
        if (!mo73800h(string)) {
            throw C17669d.m86235a();
        }
        float f10 = (iArr[1] + iArr[0]) / 2.0f;
        float f11 = (iArrMo73801k[1] + iArrMo73801k[0]) / 2.0f;
        EnumC17666a enumC17666aMo73803q = mo73803q();
        float f12 = i10;
        C17683r c17683r = new C17683r(string, null, new C17685t[]{new C17685t(f10, f12), new C17685t(f11, f12)}, enumC17666aMo73803q);
        try {
            C17683r c17683rM73855a = this.f77455b.m73855a(i10, c20164a, iArrMo73801k[1]);
            c17683r.m86261h(EnumC17684s.UPC_EAN_EXTENSION, c17683rM73855a.m86259f());
            c17683r.m86260g(c17683rM73855a.m86257d());
            c17683r.m86254a(c17683rM73855a.m86258e());
            length = c17683rM73855a.m86259f().length();
        } catch (AbstractC17682q unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(EnumC17670e.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            while (true) {
                if (i11 >= length2) {
                    throw C17678m.m86252a();
                }
                if (length == iArr2[i11]) {
                    break;
                }
                i11++;
            }
        }
        if ((enumC17666aMo73803q == EnumC17666a.EAN_13 || enumC17666aMo73803q == EnumC17666a.UPC_A) && (strM73828c = this.f77456c.m73828c(string)) != null) {
            c17683r.m86261h(EnumC17684s.POSSIBLE_COUNTRY, strM73828c);
        }
        return c17683r;
    }

    /* JADX INFO: renamed from: q */
    public abstract EnumC17666a mo73803q();
}

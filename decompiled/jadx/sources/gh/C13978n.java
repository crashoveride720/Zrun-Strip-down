package gh;

import java.util.Map;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C13978n extends AbstractC13982r {

    /* JADX INFO: renamed from: b */
    public static final int[] f77426b = {6, 8, 10, 12, 14};

    /* JADX INFO: renamed from: c */
    public static final int[] f77427c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d */
    public static final int[][] f77428d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* JADX INFO: renamed from: e */
    public static final int[][] f77429e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: a */
    public int f77430a = -1;

    /* JADX INFO: renamed from: h */
    public static int m73829h(int[] iArr) throws C17678m {
        int length = f77429e.length;
        float f10 = 0.38f;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            float fM73836e = AbstractC13982r.m73836e(iArr, f77429e[i11], 0.5f);
            if (fM73836e < f10) {
                i10 = i11;
                f10 = fM73836e;
            } else if (fM73836e == f10) {
                i10 = -1;
            }
        }
        if (i10 >= 0) {
            return i10 % 10;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: j */
    public static void m73830j(C20164a c20164a, int i10, int i11, StringBuilder sb2) throws C17678m {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i10 < i11) {
            AbstractC13982r.m73837f(c20164a, i10, iArr);
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = i12 * 2;
                iArr2[i12] = iArr[i13];
                iArr3[i12] = iArr[i13 + 1];
            }
            sb2.append((char) (m73829h(iArr2) + 48));
            sb2.append((char) (m73829h(iArr3) + 48));
            for (int i14 = 0; i14 < 10; i14++) {
                i10 += iArr[i14];
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static int[] m73831l(C20164a c20164a, int i10, int[] iArr) throws C17678m {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iM95405l = c20164a.m95405l();
        int i11 = i10;
        boolean z10 = false;
        int i12 = 0;
        while (i10 < iM95405l) {
            if (c20164a.m95401h(i10) != z10) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (AbstractC13982r.m73836e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i11, i10};
                    }
                    i11 += iArr2[0] + iArr2[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z10 = !z10;
            }
            i10++;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: m */
    public static int m73832m(C20164a c20164a) throws C17678m {
        int iM95405l = c20164a.m95405l();
        int iM95403j = c20164a.m95403j(0);
        if (iM95403j != iM95405l) {
            return iM95403j;
        }
        throw C17678m.m86252a();
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h {
        boolean z10;
        int[] iArrM73834k = m73834k(c20164a);
        int[] iArrM73833i = m73833i(c20164a);
        StringBuilder sb2 = new StringBuilder(20);
        m73830j(c20164a, iArrM73834k[1], iArrM73833i[0], sb2);
        String string = sb2.toString();
        int[] iArr = map != null ? (int[]) map.get(EnumC17670e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f77426b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= length2) {
                z10 = false;
                break;
            }
            int i13 = iArr[i11];
            if (length == i13) {
                z10 = true;
                break;
            }
            if (i13 > i12) {
                i12 = i13;
            }
            i11++;
        }
        if (!z10 && length > i12) {
            z10 = true;
        }
        if (!z10) {
            throw C17673h.m86239a();
        }
        float f10 = i10;
        return new C17683r(string, null, new C17685t[]{new C17685t(iArrM73834k[1], f10), new C17685t(iArrM73833i[0], f10)}, EnumC17666a.ITF);
    }

    /* JADX INFO: renamed from: i */
    public final int[] m73833i(C20164a c20164a) throws C17678m {
        int[] iArrM73831l;
        c20164a.m95408p();
        try {
            int iM73832m = m73832m(c20164a);
            try {
                iArrM73831l = m73831l(c20164a, iM73832m, f77428d[0]);
            } catch (C17678m unused) {
                iArrM73831l = m73831l(c20164a, iM73832m, f77428d[1]);
            }
            m73835n(c20164a, iArrM73831l[0]);
            int i10 = iArrM73831l[0];
            iArrM73831l[0] = c20164a.m95405l() - iArrM73831l[1];
            iArrM73831l[1] = c20164a.m95405l() - i10;
            c20164a.m95408p();
            return iArrM73831l;
        } catch (Throwable th2) {
            c20164a.m95408p();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int[] m73834k(C20164a c20164a) throws C17678m {
        int[] iArrM73831l = m73831l(c20164a, m73832m(c20164a), f77427c);
        int i10 = iArrM73831l[1];
        int i11 = iArrM73831l[0];
        this.f77430a = (i10 - i11) / 4;
        m73835n(c20164a, i11);
        return iArrM73831l;
    }

    /* JADX INFO: renamed from: n */
    public final void m73835n(C20164a c20164a, int i10) throws C17678m {
        int iMin = Math.min(this.f77430a * 10, i10);
        for (int i11 = i10 - 1; iMin > 0 && i11 >= 0 && !c20164a.m95401h(i11); i11--) {
            iMin--;
        }
        if (iMin != 0) {
            throw C17678m.m86252a();
        }
    }
}

package p607rh;

import com.zijun.voicelib.llm.LlmConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p580qg.C17678m;
import p580qg.C17685t;
import p580qg.EnumC17670e;
import p580qg.InterfaceC17686u;
import p732xg.C20165b;

/* JADX INFO: renamed from: rh.e */
/* JADX INFO: loaded from: classes4.dex */
public class C18145e {

    /* JADX INFO: renamed from: f */
    public static final b f93235f = new b();

    /* JADX INFO: renamed from: a */
    public final C20165b f93236a;

    /* JADX INFO: renamed from: c */
    public boolean f93238c;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17686u f93240e;

    /* JADX INFO: renamed from: b */
    public final List<C18144d> f93237b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final int[] f93239d = new int[5];

    /* JADX INFO: renamed from: rh.e$b */
    public static final class b implements Serializable, Comparator<C18144d> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C18144d c18144d, C18144d c18144d2) {
            return Float.compare(c18144d.m88439i(), c18144d2.m88439i());
        }
    }

    public C18145e(C20165b c20165b, InterfaceC17686u interfaceC17686u) {
        this.f93236a = c20165b;
        this.f93240e = interfaceC17686u;
    }

    /* JADX INFO: renamed from: a */
    public static float m88440a(int[] iArr, int i10) {
        return ((i10 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* JADX INFO: renamed from: e */
    public static void m88441e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    /* JADX INFO: renamed from: f */
    public static void m88442f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m88443i(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 2.0f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m88444j(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 1.333f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    /* JADX INFO: renamed from: o */
    public static double m88445o(C18144d c18144d, C18144d c18144d2) {
        double dM86265c = c18144d.m86265c() - c18144d2.m86265c();
        double dM86266d = c18144d.m86266d() - c18144d2.m86266d();
        return (dM86265c * dM86265c) + (dM86266d * dM86266d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m88446b(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int[] iArrM88451k = m88451k();
        int i15 = 0;
        while (i10 >= i15 && i11 >= i15 && this.f93236a.m95417f(i11 - i15, i10 - i15)) {
            iArrM88451k[2] = iArrM88451k[2] + 1;
            i15++;
        }
        if (iArrM88451k[2] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && !this.f93236a.m95417f(i11 - i15, i10 - i15)) {
            iArrM88451k[1] = iArrM88451k[1] + 1;
            i15++;
        }
        if (iArrM88451k[1] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && this.f93236a.m95417f(i11 - i15, i10 - i15)) {
            iArrM88451k[0] = iArrM88451k[0] + 1;
            i15++;
        }
        if (iArrM88451k[0] == 0) {
            return false;
        }
        int iM95420i = this.f93236a.m95420i();
        int iM95423l = this.f93236a.m95423l();
        int i16 = 1;
        while (true) {
            int i17 = i10 + i16;
            if (i17 >= iM95420i || (i14 = i11 + i16) >= iM95423l || !this.f93236a.m95417f(i14, i17)) {
                break;
            }
            iArrM88451k[2] = iArrM88451k[2] + 1;
            i16++;
        }
        while (true) {
            int i18 = i10 + i16;
            if (i18 >= iM95420i || (i13 = i11 + i16) >= iM95423l || this.f93236a.m95417f(i13, i18)) {
                break;
            }
            iArrM88451k[3] = iArrM88451k[3] + 1;
            i16++;
        }
        if (iArrM88451k[3] == 0) {
            return false;
        }
        while (true) {
            int i19 = i10 + i16;
            if (i19 >= iM95420i || (i12 = i11 + i16) >= iM95423l || !this.f93236a.m95417f(i12, i19)) {
                break;
            }
            iArrM88451k[4] = iArrM88451k[4] + 1;
            i16++;
        }
        if (iArrM88451k[4] == 0) {
            return false;
        }
        return m88444j(iArrM88451k);
    }

    /* JADX INFO: renamed from: c */
    public final float m88447c(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        C20165b c20165b = this.f93236a;
        int iM95423l = c20165b.m95423l();
        int[] iArrM88451k = m88451k();
        int i17 = i10;
        while (i17 >= 0 && c20165b.m95417f(i17, i11)) {
            iArrM88451k[2] = iArrM88451k[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !c20165b.m95417f(i17, i11)) {
            int i18 = iArrM88451k[1];
            if (i18 > i12) {
                break;
            }
            iArrM88451k[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && iArrM88451k[1] <= i12) {
            while (i17 >= 0 && c20165b.m95417f(i17, i11) && (i16 = iArrM88451k[0]) <= i12) {
                iArrM88451k[0] = i16 + 1;
                i17--;
            }
            if (iArrM88451k[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < iM95423l && c20165b.m95417f(i19, i11)) {
                iArrM88451k[2] = iArrM88451k[2] + 1;
                i19++;
            }
            if (i19 == iM95423l) {
                return Float.NaN;
            }
            while (i19 < iM95423l && !c20165b.m95417f(i19, i11) && (i15 = iArrM88451k[3]) < i12) {
                iArrM88451k[3] = i15 + 1;
                i19++;
            }
            if (i19 != iM95423l && iArrM88451k[3] < i12) {
                while (i19 < iM95423l && c20165b.m95417f(i19, i11) && (i14 = iArrM88451k[4]) < i12) {
                    iArrM88451k[4] = i14 + 1;
                    i19++;
                }
                int i20 = iArrM88451k[4];
                if (i20 < i12 && Math.abs(((((iArrM88451k[0] + iArrM88451k[1]) + iArrM88451k[2]) + iArrM88451k[3]) + i20) - i13) * 5 < i13 && m88443i(iArrM88451k)) {
                    return m88440a(iArrM88451k, i19);
                }
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: d */
    public final float m88448d(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        C20165b c20165b = this.f93236a;
        int iM95420i = c20165b.m95420i();
        int[] iArrM88451k = m88451k();
        int i17 = i10;
        while (i17 >= 0 && c20165b.m95417f(i11, i17)) {
            iArrM88451k[2] = iArrM88451k[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !c20165b.m95417f(i11, i17)) {
            int i18 = iArrM88451k[1];
            if (i18 > i12) {
                break;
            }
            iArrM88451k[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && iArrM88451k[1] <= i12) {
            while (i17 >= 0 && c20165b.m95417f(i11, i17) && (i16 = iArrM88451k[0]) <= i12) {
                iArrM88451k[0] = i16 + 1;
                i17--;
            }
            if (iArrM88451k[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < iM95420i && c20165b.m95417f(i11, i19)) {
                iArrM88451k[2] = iArrM88451k[2] + 1;
                i19++;
            }
            if (i19 == iM95420i) {
                return Float.NaN;
            }
            while (i19 < iM95420i && !c20165b.m95417f(i11, i19) && (i15 = iArrM88451k[3]) < i12) {
                iArrM88451k[3] = i15 + 1;
                i19++;
            }
            if (i19 != iM95420i && iArrM88451k[3] < i12) {
                while (i19 < iM95420i && c20165b.m95417f(i11, i19) && (i14 = iArrM88451k[4]) < i12) {
                    iArrM88451k[4] = i14 + 1;
                    i19++;
                }
                int i20 = iArrM88451k[4];
                if (i20 < i12 && Math.abs(((((iArrM88451k[0] + iArrM88451k[1]) + iArrM88451k[2]) + iArrM88451k[3]) + i20) - i13) * 5 < i13 * 2 && m88443i(iArrM88451k)) {
                    return m88440a(iArrM88451k, i19);
                }
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: g */
    public final C18146f m88449g(Map<EnumC17670e, ?> map) throws C17678m {
        boolean z10 = map != null && map.containsKey(EnumC17670e.TRY_HARDER);
        int iM95420i = this.f93236a.m95420i();
        int iM95423l = this.f93236a.m95423l();
        int i10 = (iM95420i * 3) / 388;
        if (i10 < 3 || z10) {
            i10 = 3;
        }
        int[] iArr = new int[5];
        int i11 = i10 - 1;
        boolean zM88453m = false;
        while (i11 < iM95420i && !zM88453m) {
            m88441e(iArr);
            int i12 = 0;
            int i13 = 0;
            while (i12 < iM95423l) {
                if (this.f93236a.m95417f(i12, i11)) {
                    if ((i13 & 1) == 1) {
                        i13++;
                    }
                    iArr[i13] = iArr[i13] + 1;
                } else if ((i13 & 1) != 0) {
                    iArr[i13] = iArr[i13] + 1;
                } else if (i13 != 4) {
                    i13++;
                    iArr[i13] = iArr[i13] + 1;
                } else if (m88443i(iArr) && m88452l(iArr, i11, i12)) {
                    if (this.f93238c) {
                        zM88453m = m88453m();
                    } else {
                        int iM88450h = m88450h();
                        int i14 = iArr[2];
                        if (iM88450h > i14) {
                            i11 += (iM88450h - i14) - 2;
                            i12 = iM95423l - 1;
                        }
                    }
                    m88441e(iArr);
                    i10 = 2;
                    i13 = 0;
                } else {
                    m88442f(iArr);
                    i13 = 3;
                }
                i12++;
            }
            if (m88443i(iArr) && m88452l(iArr, i11, iM95423l)) {
                i10 = iArr[0];
                if (this.f93238c) {
                    zM88453m = m88453m();
                }
            }
            i11 += i10;
        }
        C18144d[] c18144dArrM88454n = m88454n();
        C17685t.m86264e(c18144dArrM88454n);
        return new C18146f(c18144dArrM88454n);
    }

    /* JADX INFO: renamed from: h */
    public final int m88450h() {
        if (this.f93237b.size() <= 1) {
            return 0;
        }
        C18144d c18144d = null;
        for (C18144d c18144d2 : this.f93237b) {
            if (c18144d2.m88438h() >= 2) {
                if (c18144d != null) {
                    this.f93238c = true;
                    return ((int) (Math.abs(c18144d.m86265c() - c18144d2.m86265c()) - Math.abs(c18144d.m86266d() - c18144d2.m86266d()))) / 2;
                }
                c18144d = c18144d2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final int[] m88451k() {
        m88441e(this.f93239d);
        return this.f93239d;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m88452l(int[] iArr, int i10, int i11) {
        int i12 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iM88440a = (int) m88440a(iArr, i11);
        float fM88448d = m88448d(i10, iM88440a, iArr[2], i12);
        if (!Float.isNaN(fM88448d)) {
            int i13 = (int) fM88448d;
            float fM88447c = m88447c(iM88440a, i13, iArr[2], i12);
            if (!Float.isNaN(fM88447c) && m88446b(i13, (int) fM88447c)) {
                float f10 = i12 / 7.0f;
                for (int i14 = 0; i14 < this.f93237b.size(); i14++) {
                    C18144d c18144d = this.f93237b.get(i14);
                    if (c18144d.m88436f(f10, fM88448d, fM88447c)) {
                        this.f93237b.set(i14, c18144d.m88437g(fM88448d, fM88447c, f10));
                        return true;
                    }
                }
                C18144d c18144d2 = new C18144d(fM88447c, fM88448d, f10);
                this.f93237b.add(c18144d2);
                InterfaceC17686u interfaceC17686u = this.f93240e;
                if (interfaceC17686u != null) {
                    interfaceC17686u.mo70439a(c18144d2);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m88453m() {
        int size = this.f93237b.size();
        float fAbs = LlmConfig.TEMPERATURE_MIN;
        int i10 = 0;
        float fM88439i = 0.0f;
        for (C18144d c18144d : this.f93237b) {
            if (c18144d.m88438h() >= 2) {
                i10++;
                fM88439i += c18144d.m88439i();
            }
        }
        if (i10 < 3) {
            return false;
        }
        float f10 = fM88439i / size;
        Iterator<C18144d> it = this.f93237b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().m88439i() - f10);
        }
        return fAbs <= fM88439i * 0.05f;
    }

    /* JADX INFO: renamed from: n */
    public final C18144d[] m88454n() throws C17678m {
        double d10;
        if (this.f93237b.size() < 3) {
            throw C17678m.m86252a();
        }
        this.f93237b.sort(f93235f);
        C18144d[] c18144dArr = new C18144d[3];
        int i10 = 0;
        double d11 = Double.MAX_VALUE;
        while (i10 < this.f93237b.size() - 2) {
            C18144d c18144d = this.f93237b.get(i10);
            float fM88439i = c18144d.m88439i();
            i10++;
            int i11 = i10;
            while (i11 < this.f93237b.size() - 1) {
                C18144d c18144d2 = this.f93237b.get(i11);
                double dM88445o = m88445o(c18144d, c18144d2);
                i11++;
                for (int i12 = i11; i12 < this.f93237b.size(); i12++) {
                    C18144d c18144d3 = this.f93237b.get(i12);
                    if (c18144d3.m88439i() <= 1.4f * fM88439i) {
                        double dM88445o2 = m88445o(c18144d2, c18144d3);
                        double dM88445o3 = m88445o(c18144d, c18144d3);
                        if (dM88445o < dM88445o2) {
                            if (dM88445o2 <= dM88445o3) {
                                dM88445o3 = dM88445o2;
                                dM88445o2 = dM88445o3;
                            } else if (dM88445o >= dM88445o3) {
                                d10 = dM88445o3;
                                dM88445o3 = dM88445o;
                            }
                            d10 = dM88445o;
                        } else {
                            if (dM88445o2 >= dM88445o3) {
                                d10 = dM88445o3;
                                dM88445o3 = dM88445o2;
                            } else if (dM88445o < dM88445o3) {
                                d10 = dM88445o2;
                                dM88445o2 = dM88445o3;
                                dM88445o3 = dM88445o;
                            } else {
                                d10 = dM88445o2;
                            }
                            dM88445o2 = dM88445o;
                        }
                        double dAbs = Math.abs(dM88445o2 - (dM88445o3 * 2.0d)) + Math.abs(dM88445o2 - (d10 * 2.0d));
                        if (dAbs < d11) {
                            c18144dArr[0] = c18144d;
                            c18144dArr[1] = c18144d2;
                            c18144dArr[2] = c18144d3;
                            d11 = dAbs;
                        }
                    }
                }
            }
        }
        if (d11 != Double.MAX_VALUE) {
            return c18144dArr;
        }
        throw C17678m.m86252a();
    }
}

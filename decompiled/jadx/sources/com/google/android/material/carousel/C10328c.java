package com.google.android.material.carousel;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p333ff.C13670a;
import p439kf.AbstractC15338f;
import p439kf.InterfaceC15334b;
import p503o1.C16638a;

/* JADX INFO: renamed from: com.google.android.material.carousel.c */
/* JADX INFO: loaded from: classes4.dex */
public class C10328c {

    /* JADX INFO: renamed from: a */
    public final C10327b f62631a;

    /* JADX INFO: renamed from: b */
    public final List<C10327b> f62632b;

    /* JADX INFO: renamed from: c */
    public final List<C10327b> f62633c;

    /* JADX INFO: renamed from: d */
    public final float[] f62634d;

    /* JADX INFO: renamed from: e */
    public final float[] f62635e;

    /* JADX INFO: renamed from: f */
    public final float f62636f;

    /* JADX INFO: renamed from: g */
    public final float f62637g;

    public C10328c(C10327b c10327b, List<C10327b> list, List<C10327b> list2) {
        this.f62631a = c10327b;
        this.f62632b = Collections.unmodifiableList(list);
        this.f62633c = Collections.unmodifiableList(list2);
        float f10 = list.get(list.size() - 1).m60057c().f62623a - c10327b.m60057c().f62623a;
        this.f62636f = f10;
        float f11 = c10327b.m60064j().f62623a - list2.get(list2.size() - 1).m60064j().f62623a;
        this.f62637g = f11;
        this.f62634d = m60083m(f10, list, true);
        this.f62635e = m60083m(f11, list2, false);
    }

    /* JADX INFO: renamed from: b */
    public static int m60078b(C10327b c10327b, float f10) {
        for (int iM60063i = c10327b.m60063i(); iM60063i < c10327b.m60061g().size(); iM60063i++) {
            if (f10 == c10327b.m60061g().get(iM60063i).f62625c) {
                return iM60063i;
            }
        }
        return c10327b.m60061g().size() - 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m60079c(C10327b c10327b) {
        for (int i10 = 0; i10 < c10327b.m60061g().size(); i10++) {
            if (!c10327b.m60061g().get(i10).f62627e) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m60080d(C10327b c10327b, float f10) {
        for (int iM60056b = c10327b.m60056b() - 1; iM60056b >= 0; iM60056b--) {
            if (f10 == c10327b.m60061g().get(iM60056b).f62625c) {
                return iM60056b;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m60081e(C10327b c10327b) {
        for (int size = c10327b.m60061g().size() - 1; size >= 0; size--) {
            if (!c10327b.m60061g().get(size).f62627e) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static C10328c m60082f(InterfaceC15334b interfaceC15334b, C10327b c10327b, float f10, float f11, float f12) {
        return new C10328c(c10327b, m60086p(interfaceC15334b, c10327b, f10, f11), m60084n(interfaceC15334b, c10327b, f10, f12));
    }

    /* JADX INFO: renamed from: m */
    public static float[] m60083m(float f10, List<C10327b> list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            C10327b c10327b = list.get(i11);
            C10327b c10327b2 = list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? c10327b2.m60057c().f62623a - c10327b.m60057c().f62623a : c10327b.m60064j().f62623a - c10327b2.m60064j().f62623a) / f10);
            i10++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: n */
    public static List<C10327b> m60084n(InterfaceC15334b interfaceC15334b, C10327b c10327b, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c10327b);
        int iM60081e = m60081e(c10327b);
        float fMo60014a = interfaceC15334b.mo60020d() ? interfaceC15334b.mo60014a() : interfaceC15334b.mo60016b();
        if (!m60088r(interfaceC15334b, c10327b) && iM60081e != -1) {
            int iM60063i = iM60081e - c10327b.m60063i();
            float f12 = c10327b.m60057c().f62624b - (c10327b.m60057c().f62626d / 2.0f);
            if (iM60063i <= 0 && c10327b.m60062h().f62628f > LlmConfig.TEMPERATURE_MIN) {
                arrayList.add(m60092v(c10327b, f12 - c10327b.m60062h().f62628f, fMo60014a));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iM60063i) {
                C10327b c10327b2 = (C10327b) arrayList.get(arrayList.size() - 1);
                int i11 = iM60081e - i10;
                float f14 = f13 + c10327b.m60061g().get(i11).f62628f;
                int i12 = i11 + 1;
                C10327b c10327bM60090t = m60090t(c10327b2, iM60081e, i12 < c10327b.m60061g().size() ? m60080d(c10327b2, c10327b.m60061g().get(i12).f62625c) + 1 : 0, f12 - f14, c10327b.m60056b() + i10 + 1, c10327b.m60063i() + i10 + 1, fMo60014a);
                if (i10 == iM60063i - 1 && f11 > LlmConfig.TEMPERATURE_MIN) {
                    c10327bM60090t = m60091u(c10327bM60090t, f11, fMo60014a, false, f10);
                }
                arrayList.add(c10327bM60090t);
                i10++;
                f13 = f14;
            }
        } else if (f11 > LlmConfig.TEMPERATURE_MIN) {
            arrayList.add(m60091u(c10327b, f11, fMo60014a, false, f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static float[] m60085o(List<C10327b> list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, 1.0f, f11, f12, f10), i10 - 1, i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
    }

    /* JADX INFO: renamed from: p */
    public static List<C10327b> m60086p(InterfaceC15334b interfaceC15334b, C10327b c10327b, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c10327b);
        int iM60079c = m60079c(c10327b);
        float fMo60014a = interfaceC15334b.mo60020d() ? interfaceC15334b.mo60014a() : interfaceC15334b.mo60016b();
        if (!m60087q(c10327b) && iM60079c != -1) {
            int iM60056b = c10327b.m60056b() - iM60079c;
            float f12 = c10327b.m60057c().f62624b - (c10327b.m60057c().f62626d / 2.0f);
            if (iM60056b <= 0 && c10327b.m60055a().f62628f > LlmConfig.TEMPERATURE_MIN) {
                arrayList.add(m60092v(c10327b, f12 + c10327b.m60055a().f62628f, fMo60014a));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iM60056b) {
                C10327b c10327b2 = (C10327b) arrayList.get(arrayList.size() - 1);
                int i11 = iM60079c + i10;
                int size = c10327b.m60061g().size() - 1;
                float f14 = f13 + c10327b.m60061g().get(i11).f62628f;
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    size = m60078b(c10327b2, c10327b.m60061g().get(i12).f62625c) - 1;
                }
                C10327b c10327bM60090t = m60090t(c10327b2, iM60079c, size, f12 + f14, (c10327b.m60056b() - i10) - 1, (c10327b.m60063i() - i10) - 1, fMo60014a);
                if (i10 == iM60056b - 1 && f11 > LlmConfig.TEMPERATURE_MIN) {
                    c10327bM60090t = m60091u(c10327bM60090t, f11, fMo60014a, true, f10);
                }
                arrayList.add(c10327bM60090t);
                i10++;
                f13 = f14;
            }
        } else if (f11 > LlmConfig.TEMPERATURE_MIN) {
            arrayList.add(m60091u(c10327b, f11, fMo60014a, true, f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m60087q(C10327b c10327b) {
        return c10327b.m60055a().f62624b - (c10327b.m60055a().f62626d / 2.0f) >= LlmConfig.TEMPERATURE_MIN && c10327b.m60055a() == c10327b.m60058d();
    }

    /* JADX INFO: renamed from: r */
    public static boolean m60088r(InterfaceC15334b interfaceC15334b, C10327b c10327b) {
        int iMo60016b = interfaceC15334b.mo60016b();
        if (interfaceC15334b.mo60020d()) {
            iMo60016b = interfaceC15334b.mo60014a();
        }
        return c10327b.m60062h().f62624b + (c10327b.m60062h().f62626d / 2.0f) <= ((float) iMo60016b) && c10327b.m60062h() == c10327b.m60065k();
    }

    /* JADX INFO: renamed from: s */
    public static C10327b m60089s(List<C10327b> list, float f10, float[] fArr) {
        float[] fArrM60085o = m60085o(list, f10, fArr);
        return C10327b.m60053m(list.get((int) fArrM60085o[1]), list.get((int) fArrM60085o[2]), fArrM60085o[0]);
    }

    /* JADX INFO: renamed from: t */
    public static C10327b m60090t(C10327b c10327b, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(c10327b.m60061g());
        arrayList.add(i11, (C10327b.c) arrayList.remove(i10));
        C10327b.b bVar = new C10327b.b(c10327b.m60060f(), f11);
        int i14 = 0;
        while (i14 < arrayList.size()) {
            C10327b.c cVar = (C10327b.c) arrayList.get(i14);
            float f12 = cVar.f62626d;
            bVar.m60072e(f10 + (f12 / 2.0f), cVar.f62625c, f12, i14 >= i12 && i14 <= i13, cVar.f62627e, cVar.f62628f);
            f10 += cVar.f62626d;
            i14++;
        }
        return bVar.m60076i();
    }

    /* JADX INFO: renamed from: u */
    public static C10327b m60091u(C10327b c10327b, float f10, float f11, boolean z10, float f12) {
        ArrayList arrayList = new ArrayList(c10327b.m60061g());
        C10327b.b bVar = new C10327b.b(c10327b.m60060f(), f11);
        float fM60066l = f10 / c10327b.m60066l();
        float f13 = z10 ? f10 : 0.0f;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C10327b.c cVar = (C10327b.c) arrayList.get(i10);
            if (cVar.f62627e) {
                bVar.m60072e(cVar.f62624b, cVar.f62625c, cVar.f62626d, false, true, cVar.f62628f);
            } else {
                boolean z11 = i10 >= c10327b.m60056b() && i10 <= c10327b.m60063i();
                float f14 = cVar.f62626d - fM60066l;
                float fM79305b = AbstractC15338f.m79305b(f14, c10327b.m60060f(), f12);
                float f15 = (f14 / 2.0f) + f13;
                float f16 = f15 - cVar.f62624b;
                bVar.m60073f(f15, fM79305b, f14, z11, false, cVar.f62628f, z10 ? f16 : 0.0f, z10 ? 0.0f : f16);
                f13 += f14;
            }
            i10++;
        }
        return bVar.m60076i();
    }

    /* JADX INFO: renamed from: v */
    public static C10327b m60092v(C10327b c10327b, float f10, float f11) {
        return m60090t(c10327b, 0, 0, f10, c10327b.m60056b(), c10327b.m60063i(), f11);
    }

    /* JADX INFO: renamed from: a */
    public final C10327b m60093a(List<C10327b> list, float f10, float[] fArr) {
        float[] fArrM60085o = m60085o(list, f10, fArr);
        return fArrM60085o[0] >= 0.5f ? list.get((int) fArrM60085o[2]) : list.get((int) fArrM60085o[1]);
    }

    /* JADX INFO: renamed from: g */
    public C10327b m60094g() {
        return this.f62631a;
    }

    /* JADX INFO: renamed from: h */
    public C10327b m60095h() {
        List<C10327b> list = this.f62633c;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: i */
    public Map<Integer, C10327b> m60096i(int i10, int i11, int i12, boolean z10) {
        float fM60060f = this.f62631a.m60060f();
        HashMap map = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z10 ? (i10 - i13) - 1 : i13;
            if (i15 * fM60060f * (z10 ? -1 : 1) > i12 - this.f62637g || i13 >= i10 - this.f62633c.size()) {
                Integer numValueOf = Integer.valueOf(i15);
                List<C10327b> list = this.f62633c;
                map.put(numValueOf, list.get(C16638a.m83414b(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z10 ? (i10 - i17) - 1 : i17;
            if (i18 * fM60060f * (z10 ? -1 : 1) < i11 + this.f62636f || i17 < this.f62632b.size()) {
                Integer numValueOf2 = Integer.valueOf(i18);
                List<C10327b> list2 = this.f62632b;
                map.put(numValueOf2, list2.get(C16638a.m83414b(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public C10327b m60097j(float f10, float f11, float f12) {
        return m60098k(f10, f11, f12, false);
    }

    /* JADX INFO: renamed from: k */
    public C10327b m60098k(float f10, float f11, float f12, boolean z10) {
        float fM72987b;
        List<C10327b> list;
        float[] fArr;
        float f13 = this.f62636f + f11;
        float f14 = f12 - this.f62637g;
        float f15 = m60099l().m60055a().f62629g;
        float f16 = m60095h().m60062h().f62630h;
        if (this.f62636f == f15) {
            f13 += f15;
        }
        if (this.f62637g == f16) {
            f14 -= f16;
        }
        if (f10 < f13) {
            fM72987b = C13670a.m72987b(1.0f, LlmConfig.TEMPERATURE_MIN, f11, f13, f10);
            list = this.f62632b;
            fArr = this.f62634d;
        } else {
            if (f10 <= f14) {
                return this.f62631a;
            }
            fM72987b = C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, 1.0f, f14, f12, f10);
            list = this.f62633c;
            fArr = this.f62635e;
        }
        return z10 ? m60093a(list, fM72987b, fArr) : m60089s(list, fM72987b, fArr);
    }

    /* JADX INFO: renamed from: l */
    public C10327b m60099l() {
        List<C10327b> list = this.f62632b;
        return list.get(list.size() - 1);
    }
}

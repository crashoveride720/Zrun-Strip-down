package p013ah;

import java.util.Map;
import p286dh.C13083e;
import p286dh.C13087i;
import p286dh.C13088j;
import p286dh.C13089k;
import p286dh.EnumC13090l;
import p490n6.C16412h0;
import p580qg.C17671f;
import p580qg.EnumC17666a;
import p580qg.EnumC17672g;
import p580qg.InterfaceC17687v;
import p732xg.C20165b;
import ph.C17462b;
import sh.C18491b;

/* JADX INFO: renamed from: ah.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C0226b implements InterfaceC17687v {
    /* JADX INFO: renamed from: b */
    public static C20165b m1151b(C18491b c18491b, int i10, int i11) {
        C20165b c20165b;
        int iM89696e = c18491b.m89696e();
        int iM89695d = c18491b.m89695d();
        int iMax = Math.max(i10, iM89696e);
        int iMax2 = Math.max(i11, iM89695d);
        int iMin = Math.min(iMax / iM89696e, iMax2 / iM89695d);
        int i12 = (iMax - (iM89696e * iMin)) / 2;
        int i13 = (iMax2 - (iM89695d * iMin)) / 2;
        if (i11 < iM89695d || i10 < iM89696e) {
            c20165b = new C20165b(iM89696e, iM89695d);
            i12 = 0;
            i13 = 0;
        } else {
            c20165b = new C20165b(i10, i11);
        }
        c20165b.m95414b();
        int i14 = 0;
        while (i14 < iM89695d) {
            int i15 = i12;
            int i16 = 0;
            while (i16 < iM89696e) {
                if (c18491b.m89693b(i16, i14) == 1) {
                    c20165b.m95426o(i15, i13, iMin, iMin);
                }
                i16++;
                i15 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return c20165b;
    }

    /* JADX INFO: renamed from: c */
    public static C20165b m1152c(C13083e c13083e, C13089k c13089k, int i10, int i11) {
        int iM70429h = c13089k.m70429h();
        int iM70428g = c13089k.m70428g();
        C18491b c18491b = new C18491b(c13089k.m70431j(), c13089k.m70430i());
        int i12 = 0;
        for (int i13 = 0; i13 < iM70428g; i13++) {
            if (i13 % c13089k.f73757e == 0) {
                int i14 = 0;
                for (int i15 = 0; i15 < c13089k.m70431j(); i15++) {
                    c18491b.m89698g(i14, i12, i15 % 2 == 0);
                    i14++;
                }
                i12++;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < iM70429h; i17++) {
                if (i17 % c13089k.f73756d == 0) {
                    c18491b.m89698g(i16, i12, true);
                    i16++;
                }
                c18491b.m89698g(i16, i12, c13083e.m70377e(i17, i13));
                int i18 = i16 + 1;
                int i19 = c13089k.f73756d;
                if (i17 % i19 == i19 - 1) {
                    c18491b.m89698g(i18, i12, i13 % 2 == 0);
                    i16 += 2;
                } else {
                    i16 = i18;
                }
            }
            int i20 = i12 + 1;
            int i21 = c13089k.f73757e;
            if (i13 % i21 == i21 - 1) {
                int i22 = 0;
                for (int i23 = 0; i23 < c13089k.m70431j(); i23++) {
                    c18491b.m89698g(i22, i20, true);
                    i22++;
                }
                i12 += 2;
            } else {
                i12 = i20;
            }
        }
        return m1151b(c18491b, i10, i11);
    }

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) {
        C17671f c17671f;
        if (str.isEmpty()) {
            C16412h0.m82600a("Found empty contents");
            return null;
        }
        if (enumC17666a != EnumC17666a.DATA_MATRIX) {
            C16412h0.m82600a("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(enumC17666a)));
            return null;
        }
        if (i10 < 0 || i11 < 0) {
            C17462b.m85408a("Requested dimensions can't be negative: ", i10, i11);
            return null;
        }
        EnumC13090l enumC13090l = EnumC13090l.FORCE_NONE;
        C17671f c17671f2 = null;
        if (map != null) {
            EnumC13090l enumC13090l2 = (EnumC13090l) map.get(EnumC17672g.DATA_MATRIX_SHAPE);
            if (enumC13090l2 != null) {
                enumC13090l = enumC13090l2;
            }
            C17671f c17671f3 = (C17671f) map.get(EnumC17672g.MIN_SIZE);
            if (c17671f3 == null) {
                c17671f3 = null;
            }
            c17671f = (C17671f) map.get(EnumC17672g.MAX_SIZE);
            if (c17671f == null) {
                c17671f = null;
            }
            c17671f2 = c17671f3;
        } else {
            c17671f = null;
        }
        String strM70409b = C13088j.m70409b(str, enumC13090l, c17671f2, c17671f);
        C13089k c13089kM70423l = C13089k.m70423l(strM70409b.length(), enumC13090l, c17671f2, c17671f, true);
        C13083e c13083e = new C13083e(C13087i.m70407b(strM70409b, c13089kM70423l), c13089kM70423l.m70429h(), c13089kM70423l.m70428g());
        c13083e.m70380h();
        return m1152c(c13083e, c13089kM70423l, i10, i11);
    }
}

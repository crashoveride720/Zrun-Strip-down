package ph;

import com.umeng.analytics.pro.C11759a0;
import java.util.Map;
import p490n6.C16412h0;
import p580qg.C17688w;
import p580qg.EnumC17666a;
import p580qg.EnumC17672g;
import p580qg.InterfaceC17687v;
import p581qh.EnumC17694f;
import p732xg.C20165b;
import sh.C18491b;
import sh.C18492c;
import sh.C18495f;

/* JADX INFO: renamed from: ph.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C17463c implements InterfaceC17687v {
    /* JADX INFO: renamed from: b */
    public static C20165b m85409b(C18495f c18495f, int i10, int i11, int i12) {
        C18491b c18491bM89749a = c18495f.m89749a();
        if (c18491bM89749a == null) {
            C11759a0.m64510a();
            return null;
        }
        int iM89696e = c18491bM89749a.m89696e();
        int iM89695d = c18491bM89749a.m89695d();
        int i13 = i12 << 1;
        int i14 = iM89696e + i13;
        int i15 = i13 + iM89695d;
        int iMax = Math.max(i10, i14);
        int iMax2 = Math.max(i11, i15);
        int iMin = Math.min(iMax / i14, iMax2 / i15);
        int i16 = (iMax - (iM89696e * iMin)) / 2;
        int i17 = (iMax2 - (iM89695d * iMin)) / 2;
        C20165b c20165b = new C20165b(iMax, iMax2);
        int i18 = 0;
        while (i18 < iM89695d) {
            int i19 = 0;
            int i20 = i16;
            while (i19 < iM89696e) {
                if (c18491bM89749a.m89693b(i19, i18) == 1) {
                    c20165b.m95426o(i20, i17, iMin, iMin);
                }
                i19++;
                i20 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return c20165b;
    }

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) throws C17688w {
        if (str.isEmpty()) {
            C16412h0.m82600a("Found empty contents");
            return null;
        }
        if (enumC17666a != EnumC17666a.QR_CODE) {
            C16412h0.m82600a("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC17666a)));
            return null;
        }
        if (i10 < 0 || i11 < 0) {
            C17462b.m85408a("Requested dimensions are too small: ", i10, i11);
            return null;
        }
        EnumC17694f enumC17694fValueOf = EnumC17694f.L;
        int i12 = 4;
        if (map != null) {
            EnumC17672g enumC17672g = EnumC17672g.ERROR_CORRECTION;
            if (map.containsKey(enumC17672g)) {
                enumC17694fValueOf = EnumC17694f.valueOf(map.get(enumC17672g).toString());
            }
            EnumC17672g enumC17672g2 = EnumC17672g.MARGIN;
            if (map.containsKey(enumC17672g2)) {
                i12 = Integer.parseInt(map.get(enumC17672g2).toString());
            }
        }
        return m85409b(C18492c.m89712n(str, enumC17694fValueOf, map), i10, i11, i12);
    }
}

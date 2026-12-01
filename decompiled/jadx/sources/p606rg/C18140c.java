package p606rg;

import com.umeng.analytics.pro.C11759a0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import p490n6.C16412h0;
import p580qg.EnumC17666a;
import p580qg.EnumC17672g;
import p580qg.InterfaceC17687v;
import p732xg.C20165b;
import ug.C19076a;
import ug.C19078c;

/* JADX INFO: renamed from: rg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C18140c implements InterfaceC17687v {
    /* JADX INFO: renamed from: b */
    public static C20165b m88417b(String str, EnumC17666a enumC17666a, int i10, int i11, Charset charset, int i12, int i13) {
        if (enumC17666a == EnumC17666a.AZTEC) {
            return m88418c(C19078c.m92479d(str.getBytes(charset), i12, i13), i10, i11);
        }
        C16412h0.m82600a("Can only encode AZTEC, but got ".concat(String.valueOf(enumC17666a)));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static C20165b m88418c(C19076a c19076a, int i10, int i11) {
        C20165b c20165bM92469a = c19076a.m92469a();
        if (c20165bM92469a == null) {
            C11759a0.m64510a();
            return null;
        }
        int iM95423l = c20165bM92469a.m95423l();
        int iM95420i = c20165bM92469a.m95420i();
        int iMax = Math.max(i10, iM95423l);
        int iMax2 = Math.max(i11, iM95420i);
        int iMin = Math.min(iMax / iM95423l, iMax2 / iM95420i);
        int i12 = (iMax - (iM95423l * iMin)) / 2;
        int i13 = (iMax2 - (iM95420i * iMin)) / 2;
        C20165b c20165b = new C20165b(iMax, iMax2);
        int i14 = 0;
        while (i14 < iM95420i) {
            int i15 = 0;
            int i16 = i12;
            while (i15 < iM95423l) {
                if (c20165bM92469a.m95417f(i15, i14)) {
                    c20165b.m95426o(i16, i13, iMin, iMin);
                }
                i15++;
                i16 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return c20165b;
    }

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i12 = 33;
        int i13 = 0;
        if (map != null) {
            EnumC17672g enumC17672g = EnumC17672g.CHARACTER_SET;
            if (map.containsKey(enumC17672g)) {
                charsetForName = Charset.forName(map.get(enumC17672g).toString());
            }
            EnumC17672g enumC17672g2 = EnumC17672g.ERROR_CORRECTION;
            i12 = map.containsKey(enumC17672g2) ? Integer.parseInt(map.get(enumC17672g2).toString()) : 33;
            EnumC17672g enumC17672g3 = EnumC17672g.AZTEC_LAYERS;
            if (map.containsKey(enumC17672g3)) {
                i13 = Integer.parseInt(map.get(enumC17672g3).toString());
            }
        }
        return m88417b(str, enumC17666a, i10, i11, charsetForName, i12, i13);
    }
}

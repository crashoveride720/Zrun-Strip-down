package kh;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p490n6.C16412h0;
import p519oh.C16863d;
import p519oh.C16864e;
import p519oh.EnumC16862c;
import p580qg.C17688w;
import p580qg.EnumC17666a;
import p580qg.EnumC17672g;
import p580qg.InterfaceC17687v;
import p732xg.C20165b;

/* JADX INFO: renamed from: kh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C15412d implements InterfaceC17687v {
    /* JADX INFO: renamed from: b */
    public static C20165b m79778b(byte[][] bArr, int i10) {
        int i11 = i10 * 2;
        C20165b c20165b = new C20165b(bArr[0].length + i11, bArr.length + i11);
        c20165b.m95414b();
        int iM95420i = (c20165b.m95420i() - i10) - 1;
        int i12 = 0;
        while (i12 < bArr.length) {
            byte[] bArr2 = bArr[i12];
            for (int i13 = 0; i13 < bArr[0].length; i13++) {
                if (bArr2[i13] == 1) {
                    c20165b.m95425n(i13 + i10, iM95420i);
                }
            }
            i12++;
            iM95420i--;
        }
        return c20165b;
    }

    /* JADX INFO: renamed from: c */
    public static C20165b m79779c(C16864e c16864e, String str, int i10, int i11, int i12, int i13) throws C17688w {
        boolean z10;
        c16864e.m84235e(str, i10);
        byte[][] bArrM84221b = c16864e.m84236f().m84221b(1, 4);
        if ((i12 > i11) != (bArrM84221b[0].length < bArrM84221b.length)) {
            bArrM84221b = m79780d(bArrM84221b);
            z10 = true;
        } else {
            z10 = false;
        }
        int iMin = Math.min(i11 / bArrM84221b[0].length, i12 / bArrM84221b.length);
        if (iMin <= 1) {
            return m79778b(bArrM84221b, i13);
        }
        byte[][] bArrM84221b2 = c16864e.m84236f().m84221b(iMin, iMin << 2);
        if (z10) {
            bArrM84221b2 = m79780d(bArrM84221b2);
        }
        return m79778b(bArrM84221b2, i13);
    }

    /* JADX INFO: renamed from: d */
    public static byte[][] m79780d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) throws C17688w {
        if (enumC17666a != EnumC17666a.PDF_417) {
            C16412h0.m82600a("Can only encode PDF_417, but got ".concat(String.valueOf(enumC17666a)));
            return null;
        }
        C16864e c16864e = new C16864e();
        int i12 = 30;
        int i13 = 2;
        if (map != null) {
            EnumC17672g enumC17672g = EnumC17672g.PDF417_COMPACT;
            if (map.containsKey(enumC17672g)) {
                c16864e.m84237h(Boolean.parseBoolean(map.get(enumC17672g).toString()));
            }
            EnumC17672g enumC17672g2 = EnumC17672g.PDF417_COMPACTION;
            if (map.containsKey(enumC17672g2)) {
                c16864e.m84238i(EnumC16862c.valueOf(map.get(enumC17672g2).toString()));
            }
            EnumC17672g enumC17672g3 = EnumC17672g.PDF417_DIMENSIONS;
            if (map.containsKey(enumC17672g3)) {
                C16863d c16863d = (C16863d) map.get(enumC17672g3);
                c16864e.m84239j(c16863d.m84226a(), c16863d.m84228c(), c16863d.m84227b(), c16863d.m84229d());
            }
            EnumC17672g enumC17672g4 = EnumC17672g.MARGIN;
            i12 = map.containsKey(enumC17672g4) ? Integer.parseInt(map.get(enumC17672g4).toString()) : 30;
            EnumC17672g enumC17672g5 = EnumC17672g.ERROR_CORRECTION;
            i13 = map.containsKey(enumC17672g5) ? Integer.parseInt(map.get(enumC17672g5).toString()) : 2;
            EnumC17672g enumC17672g6 = EnumC17672g.CHARACTER_SET;
            if (map.containsKey(enumC17672g6)) {
                c16864e.m84240k(Charset.forName(map.get(enumC17672g6).toString()));
            }
        }
        return m79779c(c16864e, str, i13, i10, i11, i12);
    }
}

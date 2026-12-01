package p472m3;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p274d4.C12995a;
import p567q2.C17555d0;
import p567q2.C17593z;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p746y3.C20529a;

/* JADX INFO: renamed from: m3.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15894r0 {

    /* JADX INFO: renamed from: m3.r0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f84334a;

        /* JADX INFO: renamed from: b */
        public final String[] f84335b;

        /* JADX INFO: renamed from: c */
        public final int f84336c;

        public a(String str, String[] strArr, int i10) {
            this.f84334a = str;
            this.f84335b = strArr;
            this.f84336c = i10;
        }
    }

    /* JADX INFO: renamed from: m3.r0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final boolean f84337a;

        /* JADX INFO: renamed from: b */
        public final int f84338b;

        /* JADX INFO: renamed from: c */
        public final int f84339c;

        /* JADX INFO: renamed from: d */
        public final int f84340d;

        public b(boolean z10, int i10, int i11, int i12) {
            this.f84337a = z10;
            this.f84338b = i10;
            this.f84339c = i11;
            this.f84340d = i12;
        }
    }

    /* JADX INFO: renamed from: m3.r0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f84341a;

        /* JADX INFO: renamed from: b */
        public final int f84342b;

        /* JADX INFO: renamed from: c */
        public final int f84343c;

        /* JADX INFO: renamed from: d */
        public final int f84344d;

        /* JADX INFO: renamed from: e */
        public final int f84345e;

        /* JADX INFO: renamed from: f */
        public final int f84346f;

        /* JADX INFO: renamed from: g */
        public final int f84347g;

        /* JADX INFO: renamed from: h */
        public final int f84348h;

        /* JADX INFO: renamed from: i */
        public final boolean f84349i;

        /* JADX INFO: renamed from: j */
        public final byte[] f84350j;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f84341a = i10;
            this.f84342b = i11;
            this.f84343c = i12;
            this.f84344d = i13;
            this.f84345e = i14;
            this.f84346f = i15;
            this.f84347g = i16;
            this.f84348h = i17;
            this.f84349i = z10;
            this.f84350j = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int[] m81279a(int i10) {
        if (i10 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i10 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i10 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i10 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i10 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    /* JADX INFO: renamed from: b */
    public static int m81280b(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static long m81281c(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    /* JADX INFO: renamed from: d */
    public static C17593z m81282d(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrM90407b1 = C18643w0.m90407b1(str, "=");
            if (strArrM90407b1.length != 2) {
                C18642w.m90344i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM90407b1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C20529a.m96901b(new C18615i0(Base64.decode(strArrM90407b1[1], 0))));
                } catch (RuntimeException e10) {
                    C18642w.m90345j("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new C12995a(strArrM90407b1[0], strArrM90407b1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C17593z(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC15407z<byte[]> m81283e(byte[] bArr) {
        C18615i0 c18615i0 = new C18615i0(bArr);
        c18615i0.m90114b0(1);
        int i10 = 0;
        while (c18615i0.m90111a() > 0 && c18615i0.m90125n() == 255) {
            i10 += 255;
            c18615i0.m90114b0(1);
        }
        int iM90096L = i10 + c18615i0.m90096L();
        int i11 = 0;
        while (c18615i0.m90111a() > 0 && c18615i0.m90125n() == 255) {
            i11 += 255;
            c18615i0.m90114b0(1);
        }
        int iM90096L2 = i11 + c18615i0.m90096L();
        byte[] bArr2 = new byte[iM90096L];
        int iM90120g = c18615i0.m90120g();
        System.arraycopy(bArr, iM90120g, bArr2, 0, iM90096L);
        int i12 = iM90120g + iM90096L + iM90096L2;
        int length = bArr.length - i12;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i12, bArr3, 0, length);
        return AbstractC15407z.m79721E(bArr2, bArr3);
    }

    /* JADX INFO: renamed from: f */
    public static void m81284f(C15892q0 c15892q0) throws C17555d0 {
        int iM81277d = c15892q0.m81277d(6) + 1;
        for (int i10 = 0; i10 < iM81277d; i10++) {
            int iM81277d2 = c15892q0.m81277d(16);
            if (iM81277d2 == 0) {
                c15892q0.m81278e(8);
                c15892q0.m81278e(16);
                c15892q0.m81278e(16);
                c15892q0.m81278e(6);
                c15892q0.m81278e(8);
                int iM81277d3 = c15892q0.m81277d(4) + 1;
                for (int i11 = 0; i11 < iM81277d3; i11++) {
                    c15892q0.m81278e(8);
                }
            } else {
                if (iM81277d2 != 1) {
                    throw C17555d0.m85644a("floor type greater than 1 not decodable: " + iM81277d2, null);
                }
                int iM81277d4 = c15892q0.m81277d(5);
                int[] iArr = new int[iM81277d4];
                int i12 = -1;
                for (int i13 = 0; i13 < iM81277d4; i13++) {
                    int iM81277d5 = c15892q0.m81277d(4);
                    iArr[i13] = iM81277d5;
                    if (iM81277d5 > i12) {
                        i12 = iM81277d5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = c15892q0.m81277d(3) + 1;
                    int iM81277d6 = c15892q0.m81277d(2);
                    if (iM81277d6 > 0) {
                        c15892q0.m81278e(8);
                    }
                    for (int i16 = 0; i16 < (1 << iM81277d6); i16++) {
                        c15892q0.m81278e(8);
                    }
                }
                c15892q0.m81278e(2);
                int iM81277d7 = c15892q0.m81277d(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < iM81277d4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        c15892q0.m81278e(iM81277d7);
                        i18++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m81285g(int i10, C15892q0 c15892q0) throws C17555d0 {
        int iM81277d = c15892q0.m81277d(6) + 1;
        for (int i11 = 0; i11 < iM81277d; i11++) {
            int iM81277d2 = c15892q0.m81277d(16);
            if (iM81277d2 != 0) {
                C18642w.m90339d("VorbisUtil", "mapping type other than 0 not supported: " + iM81277d2);
            } else {
                int iM81277d3 = c15892q0.m81276c() ? c15892q0.m81277d(4) + 1 : 1;
                if (c15892q0.m81276c()) {
                    int iM81277d4 = c15892q0.m81277d(8) + 1;
                    for (int i12 = 0; i12 < iM81277d4; i12++) {
                        int i13 = i10 - 1;
                        c15892q0.m81278e(m81280b(i13));
                        c15892q0.m81278e(m81280b(i13));
                    }
                }
                if (c15892q0.m81277d(2) != 0) {
                    throw C17555d0.m85644a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM81277d3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        c15892q0.m81278e(4);
                    }
                }
                for (int i15 = 0; i15 < iM81277d3; i15++) {
                    c15892q0.m81278e(8);
                    c15892q0.m81278e(8);
                    c15892q0.m81278e(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static b[] m81286h(C15892q0 c15892q0) {
        int iM81277d = c15892q0.m81277d(6) + 1;
        b[] bVarArr = new b[iM81277d];
        for (int i10 = 0; i10 < iM81277d; i10++) {
            bVarArr[i10] = new b(c15892q0.m81276c(), c15892q0.m81277d(16), c15892q0.m81277d(16), c15892q0.m81277d(8));
        }
        return bVarArr;
    }

    /* JADX INFO: renamed from: i */
    public static void m81287i(C15892q0 c15892q0) throws C17555d0 {
        int iM81277d = c15892q0.m81277d(6) + 1;
        for (int i10 = 0; i10 < iM81277d; i10++) {
            if (c15892q0.m81277d(16) > 2) {
                throw C17555d0.m85644a("residueType greater than 2 is not decodable", null);
            }
            c15892q0.m81278e(24);
            c15892q0.m81278e(24);
            c15892q0.m81278e(24);
            int iM81277d2 = c15892q0.m81277d(6) + 1;
            c15892q0.m81278e(8);
            int[] iArr = new int[iM81277d2];
            for (int i11 = 0; i11 < iM81277d2; i11++) {
                iArr[i11] = ((c15892q0.m81276c() ? c15892q0.m81277d(5) : 0) * 8) + c15892q0.m81277d(3);
            }
            for (int i12 = 0; i12 < iM81277d2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        c15892q0.m81278e(8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static a m81288j(C18615i0 c18615i0) throws C17555d0 {
        return m81289k(c18615i0, true, true);
    }

    /* JADX INFO: renamed from: k */
    public static a m81289k(C18615i0 c18615i0, boolean z10, boolean z11) throws C17555d0 {
        if (z10) {
            m81293o(3, c18615i0, false);
        }
        String strM90093I = c18615i0.m90093I((int) c18615i0.m90086B());
        int length = strM90093I.length();
        long jM90086B = c18615i0.m90086B();
        String[] strArr = new String[(int) jM90086B];
        int length2 = length + 15;
        for (int i10 = 0; i10 < jM90086B; i10++) {
            String strM90093I2 = c18615i0.m90093I((int) c18615i0.m90086B());
            strArr[i10] = strM90093I2;
            length2 = length2 + 4 + strM90093I2.length();
        }
        if (z11 && (c18615i0.m90096L() & 1) == 0) {
            throw C17555d0.m85644a("framing bit expected to be set", null);
        }
        return new a(strM90093I, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static c m81290l(C18615i0 c18615i0) throws C17555d0 {
        m81293o(1, c18615i0, false);
        int iM90087C = c18615i0.m90087C();
        int iM90096L = c18615i0.m90096L();
        int iM90087C2 = c18615i0.m90087C();
        int iM90136y = c18615i0.m90136y();
        if (iM90136y <= 0) {
            iM90136y = -1;
        }
        int iM90136y2 = c18615i0.m90136y();
        if (iM90136y2 <= 0) {
            iM90136y2 = -1;
        }
        int iM90136y3 = c18615i0.m90136y();
        if (iM90136y3 <= 0) {
            iM90136y3 = -1;
        }
        int iM90096L2 = c18615i0.m90096L();
        return new c(iM90087C, iM90096L, iM90087C2, iM90136y, iM90136y2, iM90136y3, (int) Math.pow(2.0d, iM90096L2 & 15), (int) Math.pow(2.0d, (iM90096L2 & 240) >> 4), (c18615i0.m90096L() & 1) > 0, Arrays.copyOf(c18615i0.m90119f(), c18615i0.m90121j()));
    }

    /* JADX INFO: renamed from: m */
    public static b[] m81291m(C18615i0 c18615i0, int i10) throws C17555d0 {
        m81293o(5, c18615i0, false);
        int iM90096L = c18615i0.m90096L() + 1;
        C15892q0 c15892q0 = new C15892q0(c18615i0.m90119f());
        c15892q0.m81278e(c18615i0.m90120g() * 8);
        for (int i11 = 0; i11 < iM90096L; i11++) {
            m81292n(c15892q0);
        }
        int iM81277d = c15892q0.m81277d(6) + 1;
        for (int i12 = 0; i12 < iM81277d; i12++) {
            if (c15892q0.m81277d(16) != 0) {
                throw C17555d0.m85644a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m81284f(c15892q0);
        m81287i(c15892q0);
        m81285g(i10, c15892q0);
        b[] bVarArrM81286h = m81286h(c15892q0);
        if (c15892q0.m81276c()) {
            return bVarArrM81286h;
        }
        throw C17555d0.m85644a("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: n */
    public static void m81292n(C15892q0 c15892q0) throws C17555d0 {
        long jM81281c;
        if (c15892q0.m81277d(24) != 5653314) {
            throw C17555d0.m85644a("expected code book to start with [0x56, 0x43, 0x42] at " + c15892q0.m81275b(), null);
        }
        int iM81277d = c15892q0.m81277d(16);
        int iM81277d2 = c15892q0.m81277d(24);
        int iM81277d3 = 0;
        if (c15892q0.m81276c()) {
            c15892q0.m81278e(5);
            while (iM81277d3 < iM81277d2) {
                iM81277d3 += c15892q0.m81277d(m81280b(iM81277d2 - iM81277d3));
            }
        } else {
            boolean zM81276c = c15892q0.m81276c();
            while (iM81277d3 < iM81277d2) {
                if (!zM81276c) {
                    c15892q0.m81278e(5);
                } else if (c15892q0.m81276c()) {
                    c15892q0.m81278e(5);
                }
                iM81277d3++;
            }
        }
        int iM81277d4 = c15892q0.m81277d(4);
        if (iM81277d4 > 2) {
            throw C17555d0.m85644a("lookup type greater than 2 not decodable: " + iM81277d4, null);
        }
        if (iM81277d4 == 1 || iM81277d4 == 2) {
            c15892q0.m81278e(32);
            c15892q0.m81278e(32);
            int iM81277d5 = c15892q0.m81277d(4) + 1;
            c15892q0.m81278e(1);
            if (iM81277d4 == 1) {
                jM81281c = iM81277d != 0 ? m81281c(iM81277d2, iM81277d) : 0L;
            } else {
                jM81281c = ((long) iM81277d) * ((long) iM81277d2);
            }
            c15892q0.m81278e((int) (jM81281c * ((long) iM81277d5)));
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m81293o(int i10, C18615i0 c18615i0, boolean z10) throws C17555d0 {
        if (c18615i0.m90111a() < 7) {
            if (z10) {
                return false;
            }
            throw C17555d0.m85644a("too short header: " + c18615i0.m90111a(), null);
        }
        if (c18615i0.m90096L() != i10) {
            if (z10) {
                return false;
            }
            throw C17555d0.m85644a("expected header type " + Integer.toHexString(i10), null);
        }
        if (c18615i0.m90096L() == 118 && c18615i0.m90096L() == 111 && c18615i0.m90096L() == 114 && c18615i0.m90096L() == 98 && c18615i0.m90096L() == 105 && c18615i0.m90096L() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw C17555d0.m85644a("expected characters 'vorbis'", null);
    }
}

package p754yb;

import android.util.Base64;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p640tb.C18798j2;

/* JADX INFO: renamed from: yb.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C20583b0 {

    /* JADX INFO: renamed from: yb.b0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f101281a;

        /* JADX INFO: renamed from: b */
        public final int f101282b;

        /* JADX INFO: renamed from: c */
        public final long[] f101283c;

        /* JADX INFO: renamed from: d */
        public final int f101284d;

        /* JADX INFO: renamed from: e */
        public final boolean f101285e;

        public a(int i10, int i11, long[] jArr, int i12, boolean z10) {
            this.f101281a = i10;
            this.f101282b = i11;
            this.f101283c = jArr;
            this.f101284d = i12;
            this.f101285e = z10;
        }
    }

    /* JADX INFO: renamed from: yb.b0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f101286a;

        /* JADX INFO: renamed from: b */
        public final String[] f101287b;

        /* JADX INFO: renamed from: c */
        public final int f101288c;

        public b(String str, String[] strArr, int i10) {
            this.f101286a = str;
            this.f101287b = strArr;
            this.f101288c = i10;
        }
    }

    /* JADX INFO: renamed from: yb.b0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final boolean f101289a;

        /* JADX INFO: renamed from: b */
        public final int f101290b;

        /* JADX INFO: renamed from: c */
        public final int f101291c;

        /* JADX INFO: renamed from: d */
        public final int f101292d;

        public c(boolean z10, int i10, int i11, int i12) {
            this.f101289a = z10;
            this.f101290b = i10;
            this.f101291c = i11;
            this.f101292d = i12;
        }
    }

    /* JADX INFO: renamed from: yb.b0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f101293a;

        /* JADX INFO: renamed from: b */
        public final int f101294b;

        /* JADX INFO: renamed from: c */
        public final int f101295c;

        /* JADX INFO: renamed from: d */
        public final int f101296d;

        /* JADX INFO: renamed from: e */
        public final int f101297e;

        /* JADX INFO: renamed from: f */
        public final int f101298f;

        /* JADX INFO: renamed from: g */
        public final int f101299g;

        /* JADX INFO: renamed from: h */
        public final int f101300h;

        /* JADX INFO: renamed from: i */
        public final boolean f101301i;

        /* JADX INFO: renamed from: j */
        public final byte[] f101302j;

        public d(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f101293a = i10;
            this.f101294b = i11;
            this.f101295c = i12;
            this.f101296d = i13;
            this.f101297e = i14;
            this.f101298f = i15;
            this.f101299g = i16;
            this.f101300h = i17;
            this.f101301i = z10;
            this.f101302j = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m97071a(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static long m97072b(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    /* JADX INFO: renamed from: c */
    public static Metadata m97073c(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrM80588G0 = C15703m0.m80588G0(str, "=");
            if (strArrM80588G0.length != 2) {
                String strValueOf = String.valueOf(str);
                C15710s.m80717i("VorbisUtil", strValueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(strValueOf) : new String("Failed to parse Vorbis comment: "));
            } else if (strArrM80588G0[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.fromPictureBlock(new C15681b0(Base64.decode(strArrM80588G0[1], 0))));
                } catch (RuntimeException e10) {
                    C15710s.m80718j("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new VorbisComment(strArrM80588G0[0], strArrM80588G0[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public static a m97074d(C20581a0 c20581a0) throws C18798j2 {
        if (c20581a0.m97066d(24) != 5653314) {
            int iM97064b = c20581a0.m97064b();
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb2.append(iM97064b);
            throw C18798j2.m91184a(sb2.toString(), null);
        }
        int iM97066d = c20581a0.m97066d(16);
        int iM97066d2 = c20581a0.m97066d(24);
        long[] jArr = new long[iM97066d2];
        boolean zM97065c = c20581a0.m97065c();
        long jM97072b = 0;
        if (zM97065c) {
            int iM97066d3 = c20581a0.m97066d(5) + 1;
            int i10 = 0;
            while (i10 < iM97066d2) {
                int iM97066d4 = c20581a0.m97066d(m97071a(iM97066d2 - i10));
                for (int i11 = 0; i11 < iM97066d4 && i10 < iM97066d2; i11++) {
                    jArr[i10] = iM97066d3;
                    i10++;
                }
                iM97066d3++;
            }
        } else {
            boolean zM97065c2 = c20581a0.m97065c();
            for (int i12 = 0; i12 < iM97066d2; i12++) {
                if (!zM97065c2) {
                    jArr[i12] = c20581a0.m97066d(5) + 1;
                } else if (c20581a0.m97065c()) {
                    jArr[i12] = c20581a0.m97066d(5) + 1;
                } else {
                    jArr[i12] = 0;
                }
            }
        }
        int iM97066d5 = c20581a0.m97066d(4);
        if (iM97066d5 > 2) {
            StringBuilder sb3 = new StringBuilder(53);
            sb3.append("lookup type greater than 2 not decodable: ");
            sb3.append(iM97066d5);
            throw C18798j2.m91184a(sb3.toString(), null);
        }
        if (iM97066d5 == 1 || iM97066d5 == 2) {
            c20581a0.m97067e(32);
            c20581a0.m97067e(32);
            int iM97066d6 = c20581a0.m97066d(4) + 1;
            c20581a0.m97067e(1);
            if (iM97066d5 != 1) {
                jM97072b = ((long) iM97066d2) * ((long) iM97066d);
            } else if (iM97066d != 0) {
                jM97072b = m97072b(iM97066d2, iM97066d);
            }
            c20581a0.m97067e((int) (jM97072b * ((long) iM97066d6)));
        }
        return new a(iM97066d, iM97066d2, jArr, iM97066d5, zM97065c);
    }

    /* JADX INFO: renamed from: e */
    public static void m97075e(C20581a0 c20581a0) throws C18798j2 {
        int iM97066d = c20581a0.m97066d(6) + 1;
        for (int i10 = 0; i10 < iM97066d; i10++) {
            int iM97066d2 = c20581a0.m97066d(16);
            if (iM97066d2 == 0) {
                c20581a0.m97067e(8);
                c20581a0.m97067e(16);
                c20581a0.m97067e(16);
                c20581a0.m97067e(6);
                c20581a0.m97067e(8);
                int iM97066d3 = c20581a0.m97066d(4) + 1;
                for (int i11 = 0; i11 < iM97066d3; i11++) {
                    c20581a0.m97067e(8);
                }
            } else {
                if (iM97066d2 != 1) {
                    StringBuilder sb2 = new StringBuilder(52);
                    sb2.append("floor type greater than 1 not decodable: ");
                    sb2.append(iM97066d2);
                    throw C18798j2.m91184a(sb2.toString(), null);
                }
                int iM97066d4 = c20581a0.m97066d(5);
                int[] iArr = new int[iM97066d4];
                int i12 = -1;
                for (int i13 = 0; i13 < iM97066d4; i13++) {
                    int iM97066d5 = c20581a0.m97066d(4);
                    iArr[i13] = iM97066d5;
                    if (iM97066d5 > i12) {
                        i12 = iM97066d5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = c20581a0.m97066d(3) + 1;
                    int iM97066d6 = c20581a0.m97066d(2);
                    if (iM97066d6 > 0) {
                        c20581a0.m97067e(8);
                    }
                    for (int i16 = 0; i16 < (1 << iM97066d6); i16++) {
                        c20581a0.m97067e(8);
                    }
                }
                c20581a0.m97067e(2);
                int iM97066d7 = c20581a0.m97066d(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < iM97066d4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        c20581a0.m97067e(iM97066d7);
                        i18++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m97076f(int i10, C20581a0 c20581a0) throws C18798j2 {
        int iM97066d = c20581a0.m97066d(6) + 1;
        for (int i11 = 0; i11 < iM97066d; i11++) {
            int iM97066d2 = c20581a0.m97066d(16);
            if (iM97066d2 != 0) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("mapping type other than 0 not supported: ");
                sb2.append(iM97066d2);
                C15710s.m80711c("VorbisUtil", sb2.toString());
            } else {
                int iM97066d3 = c20581a0.m97065c() ? c20581a0.m97066d(4) + 1 : 1;
                if (c20581a0.m97065c()) {
                    int iM97066d4 = c20581a0.m97066d(8) + 1;
                    for (int i12 = 0; i12 < iM97066d4; i12++) {
                        int i13 = i10 - 1;
                        c20581a0.m97067e(m97071a(i13));
                        c20581a0.m97067e(m97071a(i13));
                    }
                }
                if (c20581a0.m97066d(2) != 0) {
                    throw C18798j2.m91184a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM97066d3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        c20581a0.m97067e(4);
                    }
                }
                for (int i15 = 0; i15 < iM97066d3; i15++) {
                    c20581a0.m97067e(8);
                    c20581a0.m97067e(8);
                    c20581a0.m97067e(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static c[] m97077g(C20581a0 c20581a0) {
        int iM97066d = c20581a0.m97066d(6) + 1;
        c[] cVarArr = new c[iM97066d];
        for (int i10 = 0; i10 < iM97066d; i10++) {
            cVarArr[i10] = new c(c20581a0.m97065c(), c20581a0.m97066d(16), c20581a0.m97066d(16), c20581a0.m97066d(8));
        }
        return cVarArr;
    }

    /* JADX INFO: renamed from: h */
    public static void m97078h(C20581a0 c20581a0) throws C18798j2 {
        int iM97066d = c20581a0.m97066d(6) + 1;
        for (int i10 = 0; i10 < iM97066d; i10++) {
            if (c20581a0.m97066d(16) > 2) {
                throw C18798j2.m91184a("residueType greater than 2 is not decodable", null);
            }
            c20581a0.m97067e(24);
            c20581a0.m97067e(24);
            c20581a0.m97067e(24);
            int iM97066d2 = c20581a0.m97066d(6) + 1;
            c20581a0.m97067e(8);
            int[] iArr = new int[iM97066d2];
            for (int i11 = 0; i11 < iM97066d2; i11++) {
                iArr[i11] = ((c20581a0.m97065c() ? c20581a0.m97066d(5) : 0) * 8) + c20581a0.m97066d(3);
            }
            for (int i12 = 0; i12 < iM97066d2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        c20581a0.m97067e(8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static b m97079i(C15681b0 c15681b0) throws C18798j2 {
        return m97080j(c15681b0, true, true);
    }

    /* JADX INFO: renamed from: j */
    public static b m97080j(C15681b0 c15681b0, boolean z10, boolean z11) throws C18798j2 {
        if (z10) {
            m97083m(3, c15681b0, false);
        }
        String strM80419A = c15681b0.m80419A((int) c15681b0.m80455t());
        int length = strM80419A.length();
        long jM80455t = c15681b0.m80455t();
        String[] strArr = new String[(int) jM80455t];
        int length2 = length + 15;
        for (int i10 = 0; i10 < jM80455t; i10++) {
            String strM80419A2 = c15681b0.m80419A((int) c15681b0.m80455t());
            strArr[i10] = strM80419A2;
            length2 = length2 + 4 + strM80419A2.length();
        }
        if (z11 && (c15681b0.m80422D() & 1) == 0) {
            throw C18798j2.m91184a("framing bit expected to be set", null);
        }
        return new b(strM80419A, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: k */
    public static d m97081k(C15681b0 c15681b0) throws C18798j2 {
        m97083m(1, c15681b0, false);
        int iM80456u = c15681b0.m80456u();
        int iM80422D = c15681b0.m80422D();
        int iM80456u2 = c15681b0.m80456u();
        int iM80452q = c15681b0.m80452q();
        if (iM80452q <= 0) {
            iM80452q = -1;
        }
        int iM80452q2 = c15681b0.m80452q();
        if (iM80452q2 <= 0) {
            iM80452q2 = -1;
        }
        int iM80452q3 = c15681b0.m80452q();
        if (iM80452q3 <= 0) {
            iM80452q3 = -1;
        }
        int iM80422D2 = c15681b0.m80422D();
        return new d(iM80456u, iM80422D, iM80456u2, iM80452q, iM80452q2, iM80452q3, (int) Math.pow(2.0d, iM80422D2 & 15), (int) Math.pow(2.0d, (iM80422D2 & 240) >> 4), (c15681b0.m80422D() & 1) > 0, Arrays.copyOf(c15681b0.m80439d(), c15681b0.m80441f()));
    }

    /* JADX INFO: renamed from: l */
    public static c[] m97082l(C15681b0 c15681b0, int i10) throws C18798j2 {
        m97083m(5, c15681b0, false);
        int iM80422D = c15681b0.m80422D() + 1;
        C20581a0 c20581a0 = new C20581a0(c15681b0.m80439d());
        c20581a0.m97067e(c15681b0.m80440e() * 8);
        for (int i11 = 0; i11 < iM80422D; i11++) {
            m97074d(c20581a0);
        }
        int iM97066d = c20581a0.m97066d(6) + 1;
        for (int i12 = 0; i12 < iM97066d; i12++) {
            if (c20581a0.m97066d(16) != 0) {
                throw C18798j2.m91184a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m97075e(c20581a0);
        m97078h(c20581a0);
        m97076f(i10, c20581a0);
        c[] cVarArrM97077g = m97077g(c20581a0);
        if (c20581a0.m97065c()) {
            return cVarArrM97077g;
        }
        throw C18798j2.m91184a("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m97083m(int i10, C15681b0 c15681b0, boolean z10) throws C18798j2 {
        if (c15681b0.m80436a() < 7) {
            if (z10) {
                return false;
            }
            int iM80436a = c15681b0.m80436a();
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("too short header: ");
            sb2.append(iM80436a);
            throw C18798j2.m91184a(sb2.toString(), null);
        }
        if (c15681b0.m80422D() != i10) {
            if (z10) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i10));
            throw C18798j2.m91184a(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (c15681b0.m80422D() == 118 && c15681b0.m80422D() == 111 && c15681b0.m80422D() == 114 && c15681b0.m80422D() == 98 && c15681b0.m80422D() == 105 && c15681b0.m80422D() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw C18798j2.m91184a("expected characters 'vorbis'", null);
    }
}

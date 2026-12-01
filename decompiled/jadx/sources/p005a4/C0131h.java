package p005a4;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kg.AbstractC15407z;
import p416jg.C14880c;
import p567q2.C17549a0;
import p567q2.C17593z;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p672v3.AbstractC19205c;
import p672v3.C19204b;

/* JADX INFO: renamed from: a4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0131h extends AbstractC19205c {

    /* JADX INFO: renamed from: b */
    public static final a f532b = new a() { // from class: a4.g
        @Override // p005a4.C0131h.a
        /* JADX INFO: renamed from: a */
        public final boolean mo661a(int i10, int i11, int i12, int i13, int i14) {
            return C0131h.m664c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a */
    public final a f533a;

    /* JADX INFO: renamed from: a4.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo661a(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: renamed from: a4.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f534a;

        /* JADX INFO: renamed from: b */
        public final boolean f535b;

        /* JADX INFO: renamed from: c */
        public final int f536c;

        public b(int i10, boolean z10, int i11) {
            this.f534a = i10;
            this.f535b = z10;
            this.f536c = i11;
        }
    }

    public C0131h(a aVar) {
        this.f533a = aVar;
    }

    /* JADX INFO: renamed from: A */
    public static int m662A(C18615i0 c18615i0, int i10) {
        byte[] bArrM90119f = c18615i0.m90119f();
        int iM90120g = c18615i0.m90120g();
        int i11 = iM90120g;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iM90120g + i10) {
                return i10;
            }
            if ((bArrM90119f[i11] & 255) == 255 && bArrM90119f[i12] == 0) {
                System.arraycopy(bArrM90119f, i11 + 2, bArrM90119f, i12, (i10 - (i11 - iM90120g)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: B */
    public static boolean m663B(C18615i0 c18615i0, int i10, int i11, boolean z10) {
        int iM90099O;
        long jM90099O;
        int iM90104T;
        int i12;
        int iM90120g = c18615i0.m90120g();
        while (true) {
            try {
                boolean z11 = true;
                if (c18615i0.m90111a() < i11) {
                    c18615i0.m90112a0(iM90120g);
                    return true;
                }
                if (i10 >= 3) {
                    iM90099O = c18615i0.m90132u();
                    jM90099O = c18615i0.m90098N();
                    iM90104T = c18615i0.m90104T();
                } else {
                    iM90099O = c18615i0.m90099O();
                    jM90099O = c18615i0.m90099O();
                    iM90104T = 0;
                }
                if (iM90099O == 0 && jM90099O == 0 && iM90104T == 0) {
                    c18615i0.m90112a0(iM90120g);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jM90099O) != 0) {
                        c18615i0.m90112a0(iM90120g);
                        return false;
                    }
                    jM90099O = (((jM90099O >> 24) & 255) << 21) | (jM90099O & 255) | (((jM90099O >> 8) & 255) << 7) | (((jM90099O >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iM90104T & 64) != 0 ? 1 : 0;
                    if ((iM90104T & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iM90104T & 32) != 0 ? 1 : 0;
                    if ((iM90104T & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jM90099O < i12) {
                    c18615i0.m90112a0(iM90120g);
                    return false;
                }
                if (c18615i0.m90111a() < jM90099O) {
                    c18615i0.m90112a0(iM90120g);
                    return false;
                }
                c18615i0.m90114b0((int) jM90099O);
            } catch (Throwable th2) {
                c18615i0.m90112a0(iM90120g);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m664c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m665d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? C18643w0.f94552f : Arrays.copyOfRange(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static C0124a m666f(C18615i0 c18615i0, int i10, int i11) {
        int iM686z;
        String strConcat;
        int iM90096L = c18615i0.m90096L();
        Charset charsetM683w = m683w(iM90096L);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        c18615i0.m90128q(bArr, 0, i12);
        if (i11 == 2) {
            strConcat = "image/" + C14880c.m77251e(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iM686z = 2;
        } else {
            iM686z = m686z(bArr, 0);
            String strM77251e = C14880c.m77251e(new String(bArr, 0, iM686z, StandardCharsets.ISO_8859_1));
            strConcat = strM77251e.indexOf(47) == -1 ? "image/".concat(strM77251e) : strM77251e;
        }
        int i13 = bArr[iM686z + 1] & 255;
        int i14 = iM686z + 2;
        int iM685y = m685y(bArr, i14, iM90096L);
        return new C0124a(strConcat, new String(bArr, i14, iM685y - i14, charsetM683w), i13, m665d(bArr, iM685y + m682v(iM90096L), i12));
    }

    /* JADX INFO: renamed from: g */
    public static C0125b m667g(C18615i0 c18615i0, int i10, String str) {
        byte[] bArr = new byte[i10];
        c18615i0.m90128q(bArr, 0, i10);
        return new C0125b(str, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static C0126c m668h(C18615i0 c18615i0, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iM90120g = c18615i0.m90120g();
        int iM686z = m686z(c18615i0.m90119f(), iM90120g);
        String str = new String(c18615i0.m90119f(), iM90120g, iM686z - iM90120g, StandardCharsets.ISO_8859_1);
        c18615i0.m90112a0(iM686z + 1);
        int iM90132u = c18615i0.m90132u();
        int iM90132u2 = c18615i0.m90132u();
        long jM90098N = c18615i0.m90098N();
        if (jM90098N == 4294967295L) {
            jM90098N = -1;
        }
        long jM90098N2 = c18615i0.m90098N();
        long j10 = jM90098N2 == 4294967295L ? -1L : jM90098N2;
        ArrayList arrayList = new ArrayList();
        int i13 = iM90120g + i10;
        while (c18615i0.m90120g() < i13) {
            AbstractC0132i abstractC0132iM671k = m671k(i11, c18615i0, z10, i12, aVar);
            if (abstractC0132iM671k != null) {
                arrayList.add(abstractC0132iM671k);
            }
        }
        return new C0126c(str, iM90132u, iM90132u2, jM90098N, j10, (AbstractC0132i[]) arrayList.toArray(new AbstractC0132i[0]));
    }

    /* JADX INFO: renamed from: i */
    public static C0127d m669i(C18615i0 c18615i0, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iM90120g = c18615i0.m90120g();
        int iM686z = m686z(c18615i0.m90119f(), iM90120g);
        String str = new String(c18615i0.m90119f(), iM90120g, iM686z - iM90120g, StandardCharsets.ISO_8859_1);
        c18615i0.m90112a0(iM686z + 1);
        int iM90096L = c18615i0.m90096L();
        boolean z11 = (iM90096L & 2) != 0;
        boolean z12 = (iM90096L & 1) != 0;
        int iM90096L2 = c18615i0.m90096L();
        String[] strArr = new String[iM90096L2];
        for (int i13 = 0; i13 < iM90096L2; i13++) {
            int iM90120g2 = c18615i0.m90120g();
            int iM686z2 = m686z(c18615i0.m90119f(), iM90120g2);
            strArr[i13] = new String(c18615i0.m90119f(), iM90120g2, iM686z2 - iM90120g2, StandardCharsets.ISO_8859_1);
            c18615i0.m90112a0(iM686z2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iM90120g + i10;
        while (c18615i0.m90120g() < i14) {
            AbstractC0132i abstractC0132iM671k = m671k(i11, c18615i0, z10, i12, aVar);
            if (abstractC0132iM671k != null) {
                arrayList.add(abstractC0132iM671k);
            }
        }
        return new C0127d(str, z11, z12, strArr, (AbstractC0132i[]) arrayList.toArray(new AbstractC0132i[0]));
    }

    /* JADX INFO: renamed from: j */
    public static C0128e m670j(C18615i0 c18615i0, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iM90096L = c18615i0.m90096L();
        Charset charsetM683w = m683w(iM90096L);
        byte[] bArr = new byte[3];
        c18615i0.m90128q(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        c18615i0.m90128q(bArr2, 0, i11);
        int iM685y = m685y(bArr2, 0, iM90096L);
        String str2 = new String(bArr2, 0, iM685y, charsetM683w);
        int iM682v = iM685y + m682v(iM90096L);
        return new C0128e(str, str2, m676p(bArr2, iM682v, m685y(bArr2, iM682v, iM90096L), charsetM683w));
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [a4.i] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [t2.i0] */
    /* JADX WARN: Type inference failed for: r1v11, types: [t2.i0] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [t2.i0] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: k */
    public static AbstractC0132i m671k(int i10, C18615i0 c18615i0, boolean z10, int i11, a aVar) throws Throwable {
        int iM90100P;
        ?? r10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ?? r11;
        Throwable th2;
        ?? r12;
        int i12;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        C17593z.a aVarM667g;
        int i13 = i10;
        C18615i0 c18615i1 = c18615i0;
        int iM90096L = c18615i1.m90096L();
        int iM90096L2 = c18615i1.m90096L();
        int iM90096L3 = c18615i1.m90096L();
        boolean z15 = false;
        int iM90096L4 = i13 >= 3 ? c18615i1.m90096L() : 0;
        if (i13 == 4) {
            iM90100P = c18615i1.m90100P();
            if (!z10) {
                iM90100P = (((iM90100P >> 24) & 255) << 21) | (iM90100P & 255) | (((iM90100P >> 8) & 255) << 7) | (((iM90100P >> 16) & 255) << 14);
            }
        } else {
            iM90100P = i13 == 3 ? c18615i1.m90100P() : c18615i1.m90099O();
        }
        int iM662A = iM90100P;
        int iM90104T = i13 >= 3 ? c18615i1.m90104T() : 0;
        if (iM90096L == 0 && iM90096L2 == 0 && iM90096L3 == 0 && iM90096L4 == 0 && iM662A == 0 && iM90104T == 0) {
            c18615i1.m90112a0(c18615i1.m90121j());
            return null;
        }
        int iM90120g = c18615i1.m90120g() + iM662A;
        if (iM90120g > c18615i1.m90121j()) {
            C18642w.m90344i("Id3Decoder", "Frame size exceeds remaining tag data");
            c18615i1.m90112a0(c18615i1.m90121j());
            return null;
        }
        if (aVar != null) {
            boolean zMo661a = aVar.mo661a(i13, iM90096L, iM90096L2, iM90096L3, iM90096L4);
            i13 = i13;
            r10 = iM90096L;
            iM662A = iM90096L2;
            if (!zMo661a) {
                c18615i1.m90112a0(iM90120g);
                return null;
            }
        } else {
            iM662A = iM90096L2;
            r10 = iM90096L;
        }
        if (i13 == 3) {
            z11 = (iM90104T & 128) != 0;
            z13 = (iM90104T & 64) != 0;
            z12 = (iM90104T & 32) != 0;
            z14 = false;
            z15 = z11;
        } else if (i13 == 4) {
            boolean z16 = (iM90104T & 64) != 0;
            boolean z17 = (iM90104T & 8) != 0;
            boolean z18 = (iM90104T & 4) != 0;
            z14 = (iM90104T & 2) != 0;
            z15 = (iM90104T & 1) != 0;
            z12 = z16;
            z11 = z15;
            z15 = z17;
            z13 = z18;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if (z15 || z13) {
            C18642w.m90344i("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            c18615i1.m90112a0(iM90120g);
            return null;
        }
        if (z12) {
            iM662A--;
            c18615i1.m90114b0(1);
        }
        if (z11) {
            iM662A -= 4;
            c18615i1.m90114b0(4);
        }
        if (z14) {
            iM662A = m662A(c18615i1, iM662A);
        }
        try {
            try {
                if (r10 == 84 && iM662A == 88 && iM90096L3 == 88 && (i13 == 2 || iM90096L4 == 88)) {
                    aVarM667g = m679s(c18615i1, iM662A);
                } else if (r10 == 84) {
                    aVarM667g = m677q(c18615i1, iM662A, m684x(i13, r10, iM662A, iM90096L3, iM90096L4));
                } else if (r10 == 87 && iM662A == 88 && iM90096L3 == 88 && (i13 == 2 || iM90096L4 == 88)) {
                    aVarM667g = m681u(c18615i1, iM662A);
                } else if (r10 == 87) {
                    aVarM667g = m680t(c18615i1, iM662A, m684x(i13, r10, iM662A, iM90096L3, iM90096L4));
                } else {
                    if (r10 != 80 || iM662A != 82 || iM90096L3 != 73 || iM90096L4 != 86) {
                        if (r10 == 71 && iM662A == 69 && iM90096L3 == 79 && (iM90096L4 == 66 || i13 == 2)) {
                            aVarM667g = m672l(c18615i1, iM662A);
                        } else {
                            th2 = null;
                            try {
                                if (i13 != 2 ? r10 == 65 && iM662A == 80 && iM90096L3 == 73 && iM90096L4 == 67 : r10 == 80 && iM662A == 73 && iM90096L3 == 67) {
                                    aVarM667g = m666f(c18615i1, iM662A, i13);
                                } else {
                                    if (r10 != 67 || iM662A != 79 || iM90096L3 != 77 || (iM90096L4 != 77 && i13 != 2)) {
                                        if (r10 == 67 && iM662A == 72 && iM90096L3 == 65 && iM90096L4 == 80) {
                                            r10 = r10;
                                            iM662A = iM662A;
                                            iM90096L4 = iM90096L4;
                                            iM662A = iM662A;
                                            i12 = iM90096L3;
                                            try {
                                                aVarM667g = m668h(c18615i1, iM662A, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = c18615i0;
                                            } catch (Exception e10) {
                                                e = e10;
                                                i13 = i10;
                                                r14 = c18615i0;
                                                r13 = r10;
                                                r14.m90112a0(iM90120g);
                                                r15 = th2;
                                                r16 = r13;
                                            } catch (OutOfMemoryError e11) {
                                                e = e11;
                                                i13 = i10;
                                                r14 = c18615i0;
                                                r13 = r10;
                                                r14.m90112a0(iM90120g);
                                                r15 = th2;
                                                r16 = r13;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r12 = c18615i0;
                                                r12.m90112a0(iM90120g);
                                                throw th;
                                            }
                                        } else {
                                            r10 = r10;
                                            iM662A = iM662A;
                                            iM90096L4 = iM90096L4;
                                            iM662A = iM662A;
                                            i12 = iM90096L3;
                                            try {
                                                if (r10 == 67 && iM662A == 84 && i12 == 79 && iM90096L4 == 67) {
                                                    i13 = i10;
                                                    C18615i0 c18615i2 = c18615i0;
                                                    aVarM667g = m669i(c18615i2, iM662A, i13, z10, i11, aVar);
                                                    r10 = c18615i2;
                                                } else {
                                                    i13 = i10;
                                                    C18615i0 c18615i3 = c18615i0;
                                                    if (r10 == 77 && iM662A == 76 && i12 == 76 && iM90096L4 == 84) {
                                                        aVarM667g = m674n(c18615i3, iM662A);
                                                        r10 = c18615i3;
                                                    } else {
                                                        aVarM667g = m667g(c18615i3, iM662A, m684x(i13, r10, iM662A, i12, iM90096L4));
                                                        r10 = c18615i3;
                                                    }
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.m90112a0(iM90120g);
                                                r15 = th2;
                                                r16 = r13;
                                            } catch (OutOfMemoryError e13) {
                                                e = e13;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.m90112a0(iM90120g);
                                                r15 = th2;
                                                r16 = r13;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r12 = r10;
                                                r12.m90112a0(iM90120g);
                                                throw th;
                                            }
                                        }
                                        if (r15 == 0) {
                                            C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
                                        }
                                        return r15;
                                    }
                                    aVarM667g = m670j(c18615i1, iM662A);
                                }
                                r10 = c18615i1;
                                iM662A = iM662A;
                                r10 = r10;
                                i12 = iM90096L3;
                            } catch (Exception e14) {
                                e = e14;
                                r11 = r10;
                                iM662A = iM662A;
                                i12 = iM90096L3;
                                r14 = c18615i1;
                                r13 = r11;
                                r14.m90112a0(iM90120g);
                                r15 = th2;
                                r16 = r13;
                                if (r15 == 0) {
                                    C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
                                }
                                return r15;
                            } catch (OutOfMemoryError e15) {
                                e = e15;
                                r11 = r10;
                                iM662A = iM662A;
                                i12 = iM90096L3;
                                r14 = c18615i1;
                                r13 = r11;
                                r14.m90112a0(iM90120g);
                                r15 = th2;
                                r16 = r13;
                                if (r15 == 0) {
                                    C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
                                }
                                return r15;
                            }
                        }
                        r10.m90112a0(iM90120g);
                        r15 = aVarM667g;
                        e = th2;
                        r16 = r10;
                        if (r15 == 0) {
                            C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
                        }
                        return r15;
                    }
                    aVarM667g = m675o(c18615i1, iM662A);
                }
                r10 = c18615i1;
                iM662A = iM662A;
                th2 = null;
                r10 = r10;
                i12 = iM90096L3;
                r10.m90112a0(iM90120g);
                r15 = aVarM667g;
                e = th2;
                r16 = r10;
            } catch (Throwable th5) {
                th = th5;
                r12 = c18615i1;
            }
        } catch (Exception e16) {
            e = e16;
            r11 = r10;
            iM662A = iM662A;
            th2 = null;
            i12 = iM90096L3;
            r14 = c18615i1;
            r13 = r11;
            r14.m90112a0(iM90120g);
            r15 = th2;
            r16 = r13;
            if (r15 == 0) {
                C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
            }
            return r15;
        } catch (OutOfMemoryError e17) {
            e = e17;
            r11 = r10;
            iM662A = iM662A;
            th2 = null;
            i12 = iM90096L3;
            r14 = c18615i1;
            r13 = r11;
            r14.m90112a0(iM90120g);
            r15 = th2;
            r16 = r13;
            if (r15 == 0) {
                C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
            }
            return r15;
        }
        if (r15 == 0) {
            C18642w.m90345j("Id3Decoder", "Failed to decode frame: id=" + m684x(i13, r16, iM662A, i12, iM90096L4) + ", frameSize=" + iM662A, e);
        }
        return r15;
    }

    /* JADX INFO: renamed from: l */
    public static C0129f m672l(C18615i0 c18615i0, int i10) {
        int iM90096L = c18615i0.m90096L();
        Charset charsetM683w = m683w(iM90096L);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c18615i0.m90128q(bArr, 0, i11);
        int iM686z = m686z(bArr, 0);
        String strM85627p = C17549a0.m85627p(new String(bArr, 0, iM686z, StandardCharsets.ISO_8859_1));
        int i12 = iM686z + 1;
        int iM685y = m685y(bArr, i12, iM90096L);
        String strM676p = m676p(bArr, i12, iM685y, charsetM683w);
        int iM682v = iM685y + m682v(iM90096L);
        int iM685y2 = m685y(bArr, iM682v, iM90096L);
        return new C0129f(strM85627p, strM676p, m676p(bArr, iM682v, iM685y2, charsetM683w), m665d(bArr, iM685y2 + m682v(iM90096L), i11));
    }

    /* JADX INFO: renamed from: m */
    public static b m673m(C18615i0 c18615i0) {
        if (c18615i0.m90111a() < 10) {
            C18642w.m90344i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM90099O = c18615i0.m90099O();
        if (iM90099O != 4801587) {
            C18642w.m90344i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iM90099O))));
            return null;
        }
        int iM90096L = c18615i0.m90096L();
        c18615i0.m90114b0(1);
        int iM90096L2 = c18615i0.m90096L();
        int iM90095K = c18615i0.m90095K();
        if (iM90096L == 2) {
            if ((iM90096L2 & 64) != 0) {
                C18642w.m90344i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM90096L == 3) {
            if ((iM90096L2 & 64) != 0) {
                int iM90132u = c18615i0.m90132u();
                c18615i0.m90114b0(iM90132u);
                iM90095K -= iM90132u + 4;
            }
        } else {
            if (iM90096L != 4) {
                C18642w.m90344i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM90096L);
                return null;
            }
            if ((iM90096L2 & 64) != 0) {
                int iM90095K2 = c18615i0.m90095K();
                c18615i0.m90114b0(iM90095K2 - 4);
                iM90095K -= iM90095K2;
            }
            if ((iM90096L2 & 16) != 0) {
                iM90095K -= 10;
            }
        }
        return new b(iM90096L, iM90096L < 4 && (iM90096L2 & 128) != 0, iM90095K);
    }

    /* JADX INFO: renamed from: n */
    public static C0135l m674n(C18615i0 c18615i0, int i10) {
        int iM90104T = c18615i0.m90104T();
        int iM90099O = c18615i0.m90099O();
        int iM90099O2 = c18615i0.m90099O();
        int iM90096L = c18615i0.m90096L();
        int iM90096L2 = c18615i0.m90096L();
        C18613h0 c18613h0 = new C18613h0();
        c18613h0.m90070m(c18615i0);
        int i11 = ((i10 - 10) * 8) / (iM90096L + iM90096L2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iM90065h = c18613h0.m90065h(iM90096L);
            int iM90065h2 = c18613h0.m90065h(iM90096L2);
            iArr[i12] = iM90065h;
            iArr2[i12] = iM90065h2;
        }
        return new C0135l(iM90104T, iM90099O, iM90099O2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: o */
    public static C0136m m675o(C18615i0 c18615i0, int i10) {
        byte[] bArr = new byte[i10];
        c18615i0.m90128q(bArr, 0, i10);
        int iM686z = m686z(bArr, 0);
        return new C0136m(new String(bArr, 0, iM686z, StandardCharsets.ISO_8859_1), m665d(bArr, iM686z + 1, i10));
    }

    /* JADX INFO: renamed from: p */
    public static String m676p(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    /* JADX INFO: renamed from: q */
    public static C0137n m677q(C18615i0 c18615i0, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iM90096L = c18615i0.m90096L();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c18615i0.m90128q(bArr, 0, i11);
        return new C0137n(str, null, m678r(bArr, iM90096L, 0));
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC15407z<String> m678r(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return AbstractC15407z.m79720D("");
        }
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        int iM685y = m685y(bArr, i11, i10);
        while (i11 < iM685y) {
            aVarM79731s.mo79454a(new String(bArr, i11, iM685y - i11, m683w(i10)));
            i11 = m682v(i10) + iM685y;
            iM685y = m685y(bArr, i11, i10);
        }
        AbstractC15407z<String> abstractC15407zM79747m = aVarM79731s.m79747m();
        return abstractC15407zM79747m.isEmpty() ? AbstractC15407z.m79720D("") : abstractC15407zM79747m;
    }

    /* JADX INFO: renamed from: s */
    public static C0137n m679s(C18615i0 c18615i0, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iM90096L = c18615i0.m90096L();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c18615i0.m90128q(bArr, 0, i11);
        int iM685y = m685y(bArr, 0, iM90096L);
        return new C0137n("TXXX", new String(bArr, 0, iM685y, m683w(iM90096L)), m678r(bArr, iM90096L, iM685y + m682v(iM90096L)));
    }

    /* JADX INFO: renamed from: t */
    public static C0138o m680t(C18615i0 c18615i0, int i10, String str) {
        byte[] bArr = new byte[i10];
        c18615i0.m90128q(bArr, 0, i10);
        return new C0138o(str, null, new String(bArr, 0, m686z(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: u */
    public static C0138o m681u(C18615i0 c18615i0, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iM90096L = c18615i0.m90096L();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c18615i0.m90128q(bArr, 0, i11);
        int iM685y = m685y(bArr, 0, iM90096L);
        String str = new String(bArr, 0, iM685y, m683w(iM90096L));
        int iM682v = iM685y + m682v(iM90096L);
        return new C0138o("WXXX", str, m676p(bArr, iM682v, m686z(bArr, iM682v), StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: v */
    public static int m682v(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: w */
    public static Charset m683w(int i10) {
        if (i10 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i10 != 2) {
            return i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    /* JADX INFO: renamed from: x */
    public static String m684x(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    /* JADX INFO: renamed from: y */
    public static int m685y(byte[] bArr, int i10, int i11) {
        int iM686z = m686z(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iM686z;
        }
        while (iM686z < bArr.length - 1) {
            if ((iM686z - i10) % 2 == 0 && bArr[iM686z + 1] == 0) {
                return iM686z;
            }
            iM686z = m686z(bArr, iM686z + 1);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: z */
    public static int m686z(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    @Override // p672v3.AbstractC19205c
    /* JADX INFO: renamed from: b */
    public C17593z mo687b(C19204b c19204b, ByteBuffer byteBuffer) {
        return m688e(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: e */
    public C17593z m688e(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        C18615i0 c18615i0 = new C18615i0(bArr, i10);
        b bVarM673m = m673m(c18615i0);
        if (bVarM673m == null) {
            return null;
        }
        int iM90120g = c18615i0.m90120g();
        int i11 = bVarM673m.f534a == 2 ? 6 : 10;
        int iM662A = bVarM673m.f536c;
        if (bVarM673m.f535b) {
            iM662A = m662A(c18615i0, bVarM673m.f536c);
        }
        c18615i0.m90110Z(iM90120g + iM662A);
        boolean z10 = false;
        if (!m663B(c18615i0, bVarM673m.f534a, i11, false)) {
            if (bVarM673m.f534a != 4 || !m663B(c18615i0, 4, i11, true)) {
                C18642w.m90344i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM673m.f534a);
                return null;
            }
            z10 = true;
        }
        while (c18615i0.m90111a() >= i11) {
            AbstractC0132i abstractC0132iM671k = m671k(bVarM673m.f534a, c18615i0, z10, i11, this.f533a);
            if (abstractC0132iM671k != null) {
                arrayList.add(abstractC0132iM671k);
            }
        }
        return new C17593z(arrayList);
    }

    public C0131h() {
        this(null);
    }
}

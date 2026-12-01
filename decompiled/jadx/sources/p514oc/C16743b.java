package p514oc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.bouncycastle.i18n.LocalizedMessage;
import p416jg.C14880c;
import p437kc.AbstractC15291e;
import p437kc.C15289c;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: oc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16743b extends AbstractC15291e {

    /* JADX INFO: renamed from: b */
    public static final a f86979b = new a() { // from class: oc.a
        @Override // p514oc.C16743b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo71728a(int i10, int i11, int i12, int i13, int i14) {
            return C16743b.m83829c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a */
    public final a f86980a;

    /* JADX INFO: renamed from: oc.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo71728a(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: renamed from: oc.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f86981a;

        /* JADX INFO: renamed from: b */
        public final boolean f86982b;

        /* JADX INFO: renamed from: c */
        public final int f86983c;

        public b(int i10, boolean z10, int i11) {
            this.f86981a = i10;
            this.f86982b = z10;
            this.f86983c = i11;
        }
    }

    public C16743b(a aVar) {
        this.f86980a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: A */
    public static boolean m83828A(C15681b0 c15681b0, int i10, int i11, boolean z10) {
        int iM80425G;
        long jM80425G;
        int iM80428J;
        int i12;
        int iM80440e = c15681b0.m80440e();
        while (true) {
            try {
                boolean z11 = true;
                if (c15681b0.m80436a() < i11) {
                    c15681b0.m80434P(iM80440e);
                    return true;
                }
                if (i10 >= 3) {
                    iM80425G = c15681b0.m80449n();
                    jM80425G = c15681b0.m80424F();
                    iM80428J = c15681b0.m80428J();
                } else {
                    iM80425G = c15681b0.m80425G();
                    jM80425G = c15681b0.m80425G();
                    iM80428J = 0;
                }
                if (iM80425G == 0 && jM80425G == 0 && iM80428J == 0) {
                    c15681b0.m80434P(iM80440e);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jM80425G) != 0) {
                        c15681b0.m80434P(iM80440e);
                        return false;
                    }
                    jM80425G = (((jM80425G >> 24) & 255) << 21) | (jM80425G & 255) | (((jM80425G >> 8) & 255) << 7) | (((jM80425G >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iM80428J & 64) != 0 ? 1 : 0;
                    if ((iM80428J & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iM80428J & 32) != 0 ? 1 : 0;
                    if ((iM80428J & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jM80425G < i12) {
                    c15681b0.m80434P(iM80440e);
                    return false;
                }
                if (c15681b0.m80436a() < jM80425G) {
                    c15681b0.m80434P(iM80440e);
                    return false;
                }
                c15681b0.m80435Q((int) jM80425G);
            } catch (Throwable th2) {
                c15681b0.m80434P(iM80440e);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m83829c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m83830d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? C15703m0.f83827f : Arrays.copyOfRange(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static ApicFrame m83831f(C15681b0 c15681b0, int i10, int i11) throws UnsupportedEncodingException {
        int iM83850y;
        String strM77251e;
        int iM80422D = c15681b0.m80422D();
        String strM83847v = m83847v(iM80422D);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        c15681b0.m80445j(bArr, 0, i12);
        if (i11 == 2) {
            String strValueOf = String.valueOf(C14880c.m77251e(new String(bArr, 0, 3, LocalizedMessage.DEFAULT_ENCODING)));
            strM77251e = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strM77251e)) {
                strM77251e = "image/jpeg";
            }
            iM83850y = 2;
        } else {
            iM83850y = m83850y(bArr, 0);
            strM77251e = C14880c.m77251e(new String(bArr, 0, iM83850y, LocalizedMessage.DEFAULT_ENCODING));
            if (strM77251e.indexOf(47) == -1) {
                strM77251e = strM77251e.length() != 0 ? "image/".concat(strM77251e) : new String("image/");
            }
        }
        int i13 = bArr[iM83850y + 1] & 255;
        int i14 = iM83850y + 2;
        int iM83849x = m83849x(bArr, i14, iM80422D);
        return new ApicFrame(strM77251e, new String(bArr, i14, iM83849x - i14, strM83847v), i13, m83830d(bArr, iM83849x + m83846u(iM80422D), i12));
    }

    /* JADX INFO: renamed from: g */
    public static BinaryFrame m83832g(C15681b0 c15681b0, int i10, String str) {
        byte[] bArr = new byte[i10];
        c15681b0.m80445j(bArr, 0, i10);
        return new BinaryFrame(str, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static ChapterFrame m83833h(C15681b0 c15681b0, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iM80440e = c15681b0.m80440e();
        int iM83850y = m83850y(c15681b0.m80439d(), iM80440e);
        String str = new String(c15681b0.m80439d(), iM80440e, iM83850y - iM80440e, LocalizedMessage.DEFAULT_ENCODING);
        c15681b0.m80434P(iM83850y + 1);
        int iM80449n = c15681b0.m80449n();
        int iM80449n2 = c15681b0.m80449n();
        long jM80424F = c15681b0.m80424F();
        if (jM80424F == 4294967295L) {
            jM80424F = -1;
        }
        long jM80424F2 = c15681b0.m80424F();
        long j10 = jM80424F2 == 4294967295L ? -1L : jM80424F2;
        ArrayList arrayList = new ArrayList();
        int i13 = iM80440e + i10;
        while (c15681b0.m80440e() < i13) {
            Id3Frame id3FrameM83836k = m83836k(i11, c15681b0, z10, i12, aVar);
            if (id3FrameM83836k != null) {
                arrayList.add(id3FrameM83836k);
            }
        }
        return new ChapterFrame(str, iM80449n, iM80449n2, jM80424F, j10, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: i */
    public static ChapterTocFrame m83834i(C15681b0 c15681b0, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iM80440e = c15681b0.m80440e();
        int iM83850y = m83850y(c15681b0.m80439d(), iM80440e);
        String str = new String(c15681b0.m80439d(), iM80440e, iM83850y - iM80440e, LocalizedMessage.DEFAULT_ENCODING);
        c15681b0.m80434P(iM83850y + 1);
        int iM80422D = c15681b0.m80422D();
        boolean z11 = (iM80422D & 2) != 0;
        boolean z12 = (iM80422D & 1) != 0;
        int iM80422D2 = c15681b0.m80422D();
        String[] strArr = new String[iM80422D2];
        for (int i13 = 0; i13 < iM80422D2; i13++) {
            int iM80440e2 = c15681b0.m80440e();
            int iM83850y2 = m83850y(c15681b0.m80439d(), iM80440e2);
            strArr[i13] = new String(c15681b0.m80439d(), iM80440e2, iM83850y2 - iM80440e2, LocalizedMessage.DEFAULT_ENCODING);
            c15681b0.m80434P(iM83850y2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iM80440e + i10;
        while (c15681b0.m80440e() < i14) {
            Id3Frame id3FrameM83836k = m83836k(i11, c15681b0, z10, i12, aVar);
            if (id3FrameM83836k != null) {
                arrayList.add(id3FrameM83836k);
            }
        }
        return new ChapterTocFrame(str, z11, z12, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: j */
    public static CommentFrame m83835j(C15681b0 c15681b0, int i10) throws UnsupportedEncodingException {
        if (i10 < 4) {
            return null;
        }
        int iM80422D = c15681b0.m80422D();
        String strM83847v = m83847v(iM80422D);
        byte[] bArr = new byte[3];
        c15681b0.m80445j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        c15681b0.m80445j(bArr2, 0, i11);
        int iM83849x = m83849x(bArr2, 0, iM80422D);
        String str2 = new String(bArr2, 0, iM83849x, strM83847v);
        int iM83846u = iM83849x + m83846u(iM80422D);
        return new CommentFrame(str, str2, m83841p(bArr2, iM83846u, m83849x(bArr2, iM83846u, iM80422D), strM83847v));
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0214 A[Catch: all -> 0x01f5, UnsupportedEncodingException -> 0x0242, TRY_LEAVE, TryCatch #1 {UnsupportedEncodingException -> 0x0242, blocks: (B:174:0x0214, B:162:0x01f0, B:171:0x0205, B:172:0x020a), top: B:185:0x010b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8, types: [com.google.android.exoplayer2.metadata.id3.Id3Frame] */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [ld.b0] */
    /* JADX WARN: Type inference failed for: r1v13, types: [ld.b0] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22, types: [ld.b0] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13, types: [int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    /* JADX INFO: renamed from: k */
    public static Id3Frame m83836k(int i10, C15681b0 c15681b0, boolean z10, int i11, a aVar) throws Throwable {
        int iM80426H;
        ?? r10;
        boolean z11;
        boolean z12;
        ?? r15;
        boolean z13;
        ?? r16;
        ?? r11;
        int i12;
        Id3Frame id3FrameM83832g;
        ?? r12;
        ?? r17;
        int i13 = i10;
        C15681b0 c15681b1 = c15681b0;
        int iM80422D = c15681b1.m80422D();
        int iM80422D2 = c15681b1.m80422D();
        int iM80422D3 = c15681b1.m80422D();
        boolean z14 = false;
        int iM80422D4 = i13 >= 3 ? c15681b1.m80422D() : 0;
        if (i13 == 4) {
            iM80426H = c15681b1.m80426H();
            if (!z10) {
                iM80426H = (((iM80426H >> 24) & 255) << 21) | (iM80426H & 255) | (((iM80426H >> 8) & 255) << 7) | (((iM80426H >> 16) & 255) << 14);
            }
        } else {
            iM80426H = i13 == 3 ? c15681b1.m80426H() : c15681b1.m80425G();
        }
        int iM83851z = iM80426H;
        int iM80428J = i13 >= 3 ? c15681b1.m80428J() : 0;
        if (iM80422D == 0 && iM80422D2 == 0 && iM80422D3 == 0 && iM80422D4 == 0 && iM83851z == 0 && iM80428J == 0) {
            c15681b1.m80434P(c15681b1.m80441f());
            return null;
        }
        int iM80440e = c15681b1.m80440e() + iM83851z;
        if (iM80440e > c15681b1.m80441f()) {
            C15710s.m80717i("Id3Decoder", "Frame size exceeds remaining tag data");
            c15681b1.m80434P(c15681b1.m80441f());
            return null;
        }
        if (aVar != null) {
            boolean zMo71728a = aVar.mo71728a(i13, iM80422D, iM80422D2, iM80422D3, iM80422D4);
            i13 = i13;
            r10 = iM80422D2;
            if (!zMo71728a) {
                c15681b1.m80434P(iM80440e);
                return null;
            }
        } else {
            r10 = iM80422D2;
        }
        if (i13 == 3) {
            z11 = (iM80428J & 128) != 0;
            boolean z15 = (iM80428J & 64) != 0;
            z12 = (iM80428J & 32) != 0;
            z13 = false;
            z14 = z11;
            r15 = z15;
        } else if (i13 == 4) {
            boolean z16 = (iM80428J & 64) != 0;
            boolean z17 = (iM80428J & 8) != 0;
            r16 = (iM80428J & 4) != 0 ? 1 : 0;
            z13 = (iM80428J & 2) != 0;
            z14 = (iM80428J & 1) != 0;
            z12 = z16;
            z11 = z14;
            z14 = z17;
            r15 = r16;
        } else {
            z11 = false;
            z12 = false;
            r15 = 0;
            z13 = false;
        }
        if (z14 || r15 != 0) {
            C15710s.m80717i("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            c15681b1.m80434P(iM80440e);
            return null;
        }
        if (z12) {
            iM83851z--;
            c15681b1.m80435Q(1);
        }
        if (z11) {
            iM83851z -= 4;
            c15681b1.m80435Q(4);
        }
        if (z13) {
            iM83851z = m83851z(c15681b1, iM83851z);
        }
        try {
            try {
                try {
                    try {
                        if (iM80422D == 84 && r10 == 88 && iM80422D3 == 88 && (i13 == 2 || iM80422D4 == 88)) {
                            id3FrameM83832g = m83843r(c15681b1, iM83851z);
                        } else if (iM80422D == 84) {
                            id3FrameM83832g = m83842q(c15681b1, iM83851z, m83848w(i13, iM80422D, r10, iM80422D3, iM80422D4));
                        } else if (iM80422D == 87 && r10 == 88 && iM80422D3 == 88 && (i13 == 2 || iM80422D4 == 88)) {
                            id3FrameM83832g = m83845t(c15681b1, iM83851z);
                        } else if (iM80422D == 87) {
                            id3FrameM83832g = m83844s(c15681b1, iM83851z, m83848w(i13, iM80422D, r10, iM80422D3, iM80422D4));
                        } else {
                            if (iM80422D != 80 || r10 != 82 || iM80422D3 != 73 || iM80422D4 != 86) {
                                if (iM80422D == 71 && r10 == 69 && iM80422D3 == 79 && (iM80422D4 == 66 || i13 == 2)) {
                                    id3FrameM83832g = m83837l(c15681b1, iM83851z);
                                } else {
                                    r16 = 0;
                                    try {
                                        if (i13 != 2 ? iM80422D == 65 && r10 == 80 && iM80422D3 == 73 && iM80422D4 == 67 : iM80422D == 80 && r10 == 73 && iM80422D3 == 67) {
                                            id3FrameM83832g = m83831f(c15681b1, iM83851z, i13);
                                        } else if (iM80422D == 67 && r10 == 79 && iM80422D3 == 77 && (iM80422D4 == 77 || i13 == 2)) {
                                            id3FrameM83832g = m83835j(c15681b1, iM83851z);
                                        } else if (iM80422D == 67 && r10 == 72 && iM80422D3 == 65 && iM80422D4 == 80) {
                                            r12 = r10;
                                            iM80422D3 = iM80422D3;
                                            iM83851z = iM83851z;
                                            i12 = iM80422D4;
                                            try {
                                                id3FrameM83832g = m83833h(c15681b1, iM83851z, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = c15681b0;
                                                r16 = r16;
                                            } catch (UnsupportedEncodingException unused) {
                                                r10 = c15681b0;
                                                C15710s.m80717i("Id3Decoder", "Unsupported character encoding");
                                                r10.m80434P(iM80440e);
                                                return r16;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r11 = c15681b0;
                                                r11.m80434P(iM80440e);
                                                throw th;
                                            }
                                        } else {
                                            ?? r13 = r10;
                                            iM80422D3 = iM80422D3;
                                            iM83851z = iM83851z;
                                            i12 = iM80422D4;
                                            if (iM80422D == 67 && r13 == 84 && iM80422D3 == 79 && i12 == 67) {
                                                i13 = i10;
                                                C15681b0 c15681b2 = c15681b0;
                                                id3FrameM83832g = m83834i(c15681b2, iM83851z, i13, z10, i11, aVar);
                                                r10 = c15681b2;
                                                r12 = r13;
                                                r16 = r16;
                                            } else {
                                                i13 = i10;
                                                C15681b0 c15681b3 = c15681b0;
                                                if (iM80422D == 77 && r13 == 76 && iM80422D3 == 76 && i12 == 84) {
                                                    id3FrameM83832g = m83839n(c15681b3, iM83851z);
                                                    r10 = c15681b3;
                                                    r12 = r13;
                                                    r16 = r16;
                                                } else {
                                                    id3FrameM83832g = m83832g(c15681b3, iM83851z, m83848w(i13, iM80422D, r13, iM80422D3, i12));
                                                    r10 = c15681b3;
                                                    r12 = r13;
                                                    r16 = r16;
                                                }
                                            }
                                        }
                                        r17 = r16;
                                        i12 = iM80422D4;
                                        r10 = c15681b1;
                                        r12 = r10;
                                        r16 = r17;
                                    } catch (UnsupportedEncodingException unused2) {
                                        r10 = c15681b1;
                                    }
                                }
                                if (id3FrameM83832g == null) {
                                    String strM83848w = m83848w(i13, iM80422D, r12, iM80422D3, i12);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(strM83848w).length() + 50);
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strM83848w);
                                    sb2.append(", frameSize=");
                                    sb2.append(iM83851z);
                                    C15710s.m80717i("Id3Decoder", sb2.toString());
                                }
                                r10.m80434P(iM80440e);
                                return id3FrameM83832g;
                            }
                            id3FrameM83832g = m83840o(c15681b1, iM83851z);
                        }
                        r17 = 0;
                        i12 = iM80422D4;
                        r10 = c15681b1;
                        r12 = r10;
                        r16 = r17;
                        if (id3FrameM83832g == null) {
                            String strM83848w2 = m83848w(i13, iM80422D, r12, iM80422D3, i12);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(strM83848w2).length() + 50);
                            sb3.append("Failed to decode frame: id=");
                            sb3.append(strM83848w2);
                            sb3.append(", frameSize=");
                            sb3.append(iM83851z);
                            C15710s.m80717i("Id3Decoder", sb3.toString());
                        }
                        r10.m80434P(iM80440e);
                        return id3FrameM83832g;
                    } catch (UnsupportedEncodingException unused3) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r11 = c15681b1;
                }
            } catch (Throwable th4) {
                th = th4;
                r11 = r10;
            }
        } catch (UnsupportedEncodingException unused4) {
            r10 = c15681b1;
            r16 = 0;
        }
    }

    /* JADX INFO: renamed from: l */
    public static GeobFrame m83837l(C15681b0 c15681b0, int i10) throws UnsupportedEncodingException {
        int iM80422D = c15681b0.m80422D();
        String strM83847v = m83847v(iM80422D);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c15681b0.m80445j(bArr, 0, i11);
        int iM83850y = m83850y(bArr, 0);
        String str = new String(bArr, 0, iM83850y, LocalizedMessage.DEFAULT_ENCODING);
        int i12 = iM83850y + 1;
        int iM83849x = m83849x(bArr, i12, iM80422D);
        String strM83841p = m83841p(bArr, i12, iM83849x, strM83847v);
        int iM83846u = iM83849x + m83846u(iM80422D);
        int iM83849x2 = m83849x(bArr, iM83846u, iM80422D);
        return new GeobFrame(str, strM83841p, m83841p(bArr, iM83846u, iM83849x2, strM83847v), m83830d(bArr, iM83849x2 + m83846u(iM80422D), i11));
    }

    /* JADX INFO: renamed from: m */
    public static b m83838m(C15681b0 c15681b0) {
        if (c15681b0.m80436a() < 10) {
            C15710s.m80717i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM80425G = c15681b0.m80425G();
        if (iM80425G != 4801587) {
            String str = String.format("%06X", Integer.valueOf(iM80425G));
            C15710s.m80717i("Id3Decoder", str.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(str) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
            return null;
        }
        int iM80422D = c15681b0.m80422D();
        c15681b0.m80435Q(1);
        int iM80422D2 = c15681b0.m80422D();
        int iM80421C = c15681b0.m80421C();
        if (iM80422D == 2) {
            if ((iM80422D2 & 64) != 0) {
                C15710s.m80717i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM80422D == 3) {
            if ((iM80422D2 & 64) != 0) {
                int iM80449n = c15681b0.m80449n();
                c15681b0.m80435Q(iM80449n);
                iM80421C -= iM80449n + 4;
            }
        } else {
            if (iM80422D != 4) {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(iM80422D);
                C15710s.m80717i("Id3Decoder", sb2.toString());
                return null;
            }
            if ((iM80422D2 & 64) != 0) {
                int iM80421C2 = c15681b0.m80421C();
                c15681b0.m80435Q(iM80421C2 - 4);
                iM80421C -= iM80421C2;
            }
            if ((iM80422D2 & 16) != 0) {
                iM80421C -= 10;
            }
        }
        return new b(iM80422D, iM80422D < 4 && (iM80422D2 & 128) != 0, iM80421C);
    }

    /* JADX INFO: renamed from: n */
    public static MlltFrame m83839n(C15681b0 c15681b0, int i10) {
        int iM80428J = c15681b0.m80428J();
        int iM80425G = c15681b0.m80425G();
        int iM80425G2 = c15681b0.m80425G();
        int iM80422D = c15681b0.m80422D();
        int iM80422D2 = c15681b0.m80422D();
        C15679a0 c15679a0 = new C15679a0();
        c15679a0.m80410m(c15681b0);
        int i11 = ((i10 - 10) * 8) / (iM80422D + iM80422D2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iM80405h = c15679a0.m80405h(iM80422D);
            int iM80405h2 = c15679a0.m80405h(iM80422D2);
            iArr[i12] = iM80405h;
            iArr2[i12] = iM80405h2;
        }
        return new MlltFrame(iM80428J, iM80425G, iM80425G2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: o */
    public static PrivFrame m83840o(C15681b0 c15681b0, int i10) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i10];
        c15681b0.m80445j(bArr, 0, i10);
        int iM83850y = m83850y(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iM83850y, LocalizedMessage.DEFAULT_ENCODING), m83830d(bArr, iM83850y + 1, i10));
    }

    /* JADX INFO: renamed from: p */
    public static String m83841p(byte[] bArr, int i10, int i11, String str) throws UnsupportedEncodingException {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, str);
    }

    /* JADX INFO: renamed from: q */
    public static TextInformationFrame m83842q(C15681b0 c15681b0, int i10, String str) throws UnsupportedEncodingException {
        if (i10 < 1) {
            return null;
        }
        int iM80422D = c15681b0.m80422D();
        String strM83847v = m83847v(iM80422D);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c15681b0.m80445j(bArr, 0, i11);
        return new TextInformationFrame(str, null, new String(bArr, 0, m83849x(bArr, 0, iM80422D), strM83847v));
    }

    /* JADX INFO: renamed from: r */
    public static TextInformationFrame m83843r(C15681b0 c15681b0, int i10) throws UnsupportedEncodingException {
        if (i10 < 1) {
            return null;
        }
        int iM80422D = c15681b0.m80422D();
        String strM83847v = m83847v(iM80422D);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c15681b0.m80445j(bArr, 0, i11);
        int iM83849x = m83849x(bArr, 0, iM80422D);
        String str = new String(bArr, 0, iM83849x, strM83847v);
        int iM83846u = iM83849x + m83846u(iM80422D);
        return new TextInformationFrame("TXXX", str, m83841p(bArr, iM83846u, m83849x(bArr, iM83846u, iM80422D), strM83847v));
    }

    /* JADX INFO: renamed from: s */
    public static UrlLinkFrame m83844s(C15681b0 c15681b0, int i10, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i10];
        c15681b0.m80445j(bArr, 0, i10);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m83850y(bArr, 0), LocalizedMessage.DEFAULT_ENCODING));
    }

    /* JADX INFO: renamed from: t */
    public static UrlLinkFrame m83845t(C15681b0 c15681b0, int i10) throws UnsupportedEncodingException {
        if (i10 < 1) {
            return null;
        }
        int iM80422D = c15681b0.m80422D();
        String strM83847v = m83847v(iM80422D);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c15681b0.m80445j(bArr, 0, i11);
        int iM83849x = m83849x(bArr, 0, iM80422D);
        String str = new String(bArr, 0, iM83849x, strM83847v);
        int iM83846u = iM83849x + m83846u(iM80422D);
        return new UrlLinkFrame("WXXX", str, m83841p(bArr, iM83846u, m83850y(bArr, iM83846u), LocalizedMessage.DEFAULT_ENCODING));
    }

    /* JADX INFO: renamed from: u */
    public static int m83846u(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: v */
    public static String m83847v(int i10) {
        if (i10 == 1) {
            return "UTF-16";
        }
        if (i10 != 2) {
            return i10 != 3 ? LocalizedMessage.DEFAULT_ENCODING : "UTF-8";
        }
        return "UTF-16BE";
    }

    /* JADX INFO: renamed from: w */
    public static String m83848w(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    /* JADX INFO: renamed from: x */
    public static int m83849x(byte[] bArr, int i10, int i11) {
        int iM83850y = m83850y(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iM83850y;
        }
        while (iM83850y < bArr.length - 1) {
            if ((iM83850y - i10) % 2 == 0 && bArr[iM83850y + 1] == 0) {
                return iM83850y;
            }
            iM83850y = m83850y(bArr, iM83850y + 1);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: y */
    public static int m83850y(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: z */
    public static int m83851z(C15681b0 c15681b0, int i10) {
        byte[] bArrM80439d = c15681b0.m80439d();
        int iM80440e = c15681b0.m80440e();
        int i11 = iM80440e;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iM80440e + i10) {
                return i10;
            }
            if ((bArrM80439d[i11] & 255) == 255 && bArrM80439d[i12] == 0) {
                System.arraycopy(bArrM80439d, i11 + 2, bArrM80439d, i12, (i10 - (i11 - iM80440e)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    @Override // p437kc.AbstractC15291e
    /* JADX INFO: renamed from: b */
    public Metadata mo79136b(C15289c c15289c, ByteBuffer byteBuffer) {
        return m83852e(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: e */
    public Metadata m83852e(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        C15681b0 c15681b0 = new C15681b0(bArr, i10);
        b bVarM83838m = m83838m(c15681b0);
        if (bVarM83838m == null) {
            return null;
        }
        int iM80440e = c15681b0.m80440e();
        int i11 = bVarM83838m.f86981a == 2 ? 6 : 10;
        int iM83851z = bVarM83838m.f86983c;
        if (bVarM83838m.f86982b) {
            iM83851z = m83851z(c15681b0, bVarM83838m.f86983c);
        }
        c15681b0.m80433O(iM80440e + iM83851z);
        boolean z10 = false;
        if (!m83828A(c15681b0, bVarM83838m.f86981a, i11, false)) {
            if (bVarM83838m.f86981a != 4 || !m83828A(c15681b0, 4, i11, true)) {
                int i12 = bVarM83838m.f86981a;
                StringBuilder sb2 = new StringBuilder(56);
                sb2.append("Failed to validate ID3 tag with majorVersion=");
                sb2.append(i12);
                C15710s.m80717i("Id3Decoder", sb2.toString());
                return null;
            }
            z10 = true;
        }
        while (c15681b0.m80436a() >= i11) {
            Id3Frame id3FrameM83836k = m83836k(bVarM83838m.f86981a, c15681b0, z10, i11, this.f86980a);
            if (id3FrameM83836k != null) {
                arrayList.add(id3FrameM83836k);
            }
        }
        return new Metadata(arrayList);
    }

    public C16743b() {
        this(null);
    }
}

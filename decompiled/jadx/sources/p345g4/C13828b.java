package p345g4;

import android.util.Pair;
import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.umeng.analytics.pro.C11759a0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import ng.C16475f;
import p416jg.C14885h;
import p416jg.InterfaceC14884g;
import p472m3.C15862b0;
import p472m3.C15864c0;
import p472m3.C15865d;
import p472m3.C15895s;
import p490n6.C16412h0;
import p567q2.C17549a0;
import p567q2.C17555d0;
import p567q2.C17564i;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18616j;
import p631t2.C18642w;
import p631t2.C18643w0;
import p647u2.AbstractC18946d;
import p647u2.C18943a;
import p647u2.C18944b;
import p647u2.C18945c;
import p647u2.C18947e;
import p647u2.C18948f;
import p647u2.C18949g;

/* JADX INFO: renamed from: g4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13828b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f76815a = C18643w0.m90439o0("OpusHead");

    /* JADX INFO: renamed from: g4.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f76816a;

        /* JADX INFO: renamed from: b */
        public final long f76817b;

        public a(long j10, long j11) {
            this.f76816a = j10;
            this.f76817b = j11;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ long m73384a(a aVar) {
            return aVar.f76817b;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ long m73385b(a aVar) {
            return aVar.f76816a;
        }
    }

    /* JADX INFO: renamed from: g4.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f76818a;

        /* JADX INFO: renamed from: b */
        public int f76819b;

        /* JADX INFO: renamed from: c */
        public int f76820c;

        /* JADX INFO: renamed from: d */
        public long f76821d;

        /* JADX INFO: renamed from: e */
        public final boolean f76822e;

        /* JADX INFO: renamed from: f */
        public final C18615i0 f76823f;

        /* JADX INFO: renamed from: g */
        public final C18615i0 f76824g;

        /* JADX INFO: renamed from: h */
        public int f76825h;

        /* JADX INFO: renamed from: i */
        public int f76826i;

        public b(C18615i0 c18615i0, C18615i0 c18615i1, boolean z10) throws C17555d0 {
            this.f76824g = c18615i0;
            this.f76823f = c18615i1;
            this.f76822e = z10;
            c18615i1.m90112a0(12);
            this.f76818a = c18615i1.m90100P();
            c18615i0.m90112a0(12);
            this.f76826i = c18615i0.m90100P();
            C15895s.m81294a(c18615i0.m90132u() == 1, "first_chunk must be 1");
            this.f76819b = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m73386a() {
            int i10 = this.f76819b + 1;
            this.f76819b = i10;
            if (i10 == this.f76818a) {
                return false;
            }
            boolean z10 = this.f76822e;
            C18615i0 c18615i0 = this.f76823f;
            this.f76821d = z10 ? c18615i0.m90103S() : c18615i0.m90098N();
            if (this.f76819b == this.f76825h) {
                this.f76820c = this.f76824g.m90100P();
                this.f76824g.m90114b0(4);
                int i11 = this.f76826i - 1;
                this.f76826i = i11;
                this.f76825h = i11 > 0 ? this.f76824g.m90100P() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: g4.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f76827a;

        /* JADX INFO: renamed from: b */
        public final byte[] f76828b;

        /* JADX INFO: renamed from: c */
        public final long f76829c;

        /* JADX INFO: renamed from: d */
        public final long f76830d;

        public c(String str, byte[] bArr, long j10, long j11) {
            this.f76827a = str;
            this.f76828b = bArr;
            this.f76829c = j10;
            this.f76830d = j11;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ String m73387a(c cVar) {
            return cVar.f76827a;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ long m73388b(c cVar) {
            return cVar.f76830d;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ long m73389c(c cVar) {
            return cVar.f76829c;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ byte[] m73390d(c cVar) {
            return cVar.f76828b;
        }
    }

    /* JADX INFO: renamed from: g4.b$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final g f76831a;

        public d(g gVar) {
            this.f76831a = gVar;
        }
    }

    /* JADX INFO: renamed from: g4.b$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final long f76832a;

        /* JADX INFO: renamed from: b */
        public final long f76833b;

        /* JADX INFO: renamed from: c */
        public final String f76834c;

        public e(long j10, long j11, String str) {
            this.f76832a = j10;
            this.f76833b = j11;
            this.f76834c = str;
        }
    }

    /* JADX INFO: renamed from: g4.b$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        int mo73395a();

        /* JADX INFO: renamed from: b */
        int mo73396b();

        /* JADX INFO: renamed from: c */
        int mo73397c();
    }

    /* JADX INFO: renamed from: g4.b$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final boolean f76835a;

        /* JADX INFO: renamed from: b */
        public final boolean f76836b;

        /* JADX INFO: renamed from: c */
        public final boolean f76837c;

        public g(boolean z10, boolean z11, boolean z12) {
            this.f76835a = z10;
            this.f76836b = z11;
            this.f76837c = z12;
        }
    }

    /* JADX INFO: renamed from: g4.b$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final C13847u[] f76838a;

        /* JADX INFO: renamed from: b */
        public C1072a f76839b;

        /* JADX INFO: renamed from: c */
        public int f76840c;

        /* JADX INFO: renamed from: d */
        public int f76841d = 0;

        public h(int i10) {
            this.f76838a = new C13847u[i10];
        }
    }

    /* JADX INFO: renamed from: g4.b$i */
    public static final class i implements f {

        /* JADX INFO: renamed from: a */
        public final int f76842a;

        /* JADX INFO: renamed from: b */
        public final int f76843b;

        /* JADX INFO: renamed from: c */
        public final C18615i0 f76844c;

        public i(AbstractC18946d.c cVar, C1072a c1072a) {
            C18615i0 c18615i0 = cVar.f96216b;
            this.f76844c = c18615i0;
            c18615i0.m90112a0(12);
            int iM90100P = c18615i0.m90100P();
            if ("audio/raw".equals(c1072a.f4704o)) {
                int iM90418f0 = C18643w0.m90418f0(c1072a.f4681I, c1072a.f4679G);
                if (iM90100P == 0 || iM90100P % iM90418f0 != 0) {
                    C18642w.m90344i("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iM90418f0 + ", stsz sample size: " + iM90100P);
                    iM90100P = iM90418f0;
                }
            }
            this.f76842a = iM90100P == 0 ? -1 : iM90100P;
            this.f76843b = c18615i0.m90100P();
        }

        @Override // p345g4.C13828b.f
        /* JADX INFO: renamed from: a */
        public int mo73395a() {
            int i10 = this.f76842a;
            return i10 == -1 ? this.f76844c.m90100P() : i10;
        }

        @Override // p345g4.C13828b.f
        /* JADX INFO: renamed from: b */
        public int mo73396b() {
            return this.f76842a;
        }

        @Override // p345g4.C13828b.f
        /* JADX INFO: renamed from: c */
        public int mo73397c() {
            return this.f76843b;
        }
    }

    /* JADX INFO: renamed from: g4.b$j */
    public static final class j implements f {

        /* JADX INFO: renamed from: a */
        public final C18615i0 f76845a;

        /* JADX INFO: renamed from: b */
        public final int f76846b;

        /* JADX INFO: renamed from: c */
        public final int f76847c;

        /* JADX INFO: renamed from: d */
        public int f76848d;

        /* JADX INFO: renamed from: e */
        public int f76849e;

        public j(AbstractC18946d.c cVar) {
            C18615i0 c18615i0 = cVar.f96216b;
            this.f76845a = c18615i0;
            c18615i0.m90112a0(12);
            this.f76847c = c18615i0.m90100P() & 255;
            this.f76846b = c18615i0.m90100P();
        }

        @Override // p345g4.C13828b.f
        /* JADX INFO: renamed from: a */
        public int mo73395a() {
            int i10 = this.f76847c;
            if (i10 == 8) {
                return this.f76845a.m90096L();
            }
            if (i10 == 16) {
                return this.f76845a.m90104T();
            }
            int i11 = this.f76848d;
            this.f76848d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f76849e & 15;
            }
            int iM90096L = this.f76845a.m90096L();
            this.f76849e = iM90096L;
            return (iM90096L & 240) >> 4;
        }

        @Override // p345g4.C13828b.f
        /* JADX INFO: renamed from: b */
        public int mo73396b() {
            return -1;
        }

        @Override // p345g4.C13828b.f
        /* JADX INFO: renamed from: c */
        public int mo73397c() {
            return this.f76846b;
        }
    }

    /* JADX INFO: renamed from: g4.b$k */
    public static final class k {

        /* JADX INFO: renamed from: a */
        public final int f76850a;

        /* JADX INFO: renamed from: b */
        public final long f76851b;

        /* JADX INFO: renamed from: c */
        public final int f76852c;

        /* JADX INFO: renamed from: d */
        public final int f76853d;

        /* JADX INFO: renamed from: e */
        public final int f76854e;

        /* JADX INFO: renamed from: f */
        public final int f76855f;

        public k(int i10, long j10, int i11, int i12, int i13, int i14) {
            this.f76850a = i10;
            this.f76851b = j10;
            this.f76852c = i11;
            this.f76853d = i12;
            this.f76854e = i13;
            this.f76855f = i14;
        }
    }

    /* JADX INFO: renamed from: g4.b$l */
    public static final class l {

        /* JADX INFO: renamed from: a */
        public final d f76856a;

        public l(d dVar) {
            this.f76856a = dVar;
        }

        /* JADX INFO: renamed from: b */
        public boolean m73408b() {
            d dVar = this.f76856a;
            return dVar != null && dVar.f76831a.f76835a && this.f76856a.f76831a.f76836b;
        }
    }

    /* JADX INFO: renamed from: A */
    public static C13847u m73344A(C18615i0 c18615i0, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            c18615i0.m90112a0(i14);
            int iM90132u = c18615i0.m90132u();
            if (c18615i0.m90132u() == 1952804451) {
                int iM73374q = m73374q(c18615i0.m90132u());
                c18615i0.m90114b0(1);
                if (iM73374q == 0) {
                    c18615i0.m90114b0(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iM90096L = c18615i0.m90096L();
                    i12 = iM90096L & 15;
                    i13 = (iM90096L & 240) >> 4;
                }
                boolean z10 = c18615i0.m90096L() == 1;
                int iM90096L2 = c18615i0.m90096L();
                byte[] bArr2 = new byte[16];
                c18615i0.m90128q(bArr2, 0, 16);
                if (z10 && iM90096L2 == 0) {
                    int iM90096L3 = c18615i0.m90096L();
                    bArr = new byte[iM90096L3];
                    c18615i0.m90128q(bArr, 0, iM90096L3);
                }
                return new C13847u(z10, str, iM90096L2, bArr2, i13, i12, bArr);
            }
            i14 += iM90132u;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r22v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [int] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r8v10, types: [int] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX INFO: renamed from: B */
    public static C13849w m73345B(C13846t c13846t, AbstractC18946d.b bVar, C15862b0 c15862b0) throws C17555d0 {
        f jVar;
        boolean z10;
        int iM90100P;
        int iM90100P2;
        int iM90100P3;
        boolean z11;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        boolean z12;
        long[] jArr;
        int[] iArr2;
        long j10;
        long j11;
        int i14;
        long[] jArr2;
        int[] iArr3;
        int[] iArr4;
        int i15;
        boolean z13;
        int i16;
        C13846t c13846tM73532a = c13846t;
        AbstractC18946d.c cVarM92056e = bVar.m92056e(1937011578);
        if (cVarM92056e != null) {
            jVar = new i(cVarM92056e, c13846tM73532a.f76991g);
        } else {
            AbstractC18946d.c cVarM92056e2 = bVar.m92056e(1937013298);
            if (cVarM92056e2 == null) {
                throw C17555d0.m85644a("Track has no sample table size information", null);
            }
            jVar = new j(cVarM92056e2);
        }
        int iMo73397c = jVar.mo73397c();
        if (iMo73397c == 0) {
            return new C13849w(c13846tM73532a, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (c13846tM73532a.f76986b == 2) {
            long j12 = c13846tM73532a.f76990f;
            if (j12 > 0) {
                c13846tM73532a = c13846tM73532a.m73532a(c13846tM73532a.f76991g.m5405b().m5470f0(iMo73397c / (j12 / 1000000.0f)).m5454P());
            }
        }
        AbstractC18946d.c cVarM92056e3 = bVar.m92056e(1937007471);
        if (cVarM92056e3 == null) {
            cVarM92056e3 = (AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        C18615i0 c18615i0 = cVarM92056e3.f96216b;
        C18615i0 c18615i1 = ((AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1937011555))).f96216b;
        C18615i0 c18615i2 = ((AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1937011827))).f96216b;
        AbstractC18946d.c cVarM92056e4 = bVar.m92056e(1937011571);
        C18615i0 c18615i3 = cVarM92056e4 != null ? cVarM92056e4.f96216b : null;
        AbstractC18946d.c cVarM92056e5 = bVar.m92056e(1668576371);
        C18615i0 c18615i4 = cVarM92056e5 != null ? cVarM92056e5.f96216b : null;
        b bVar2 = new b(c18615i1, c18615i0, z10);
        c18615i2.m90112a0(12);
        int iM90100P4 = c18615i2.m90100P() - 1;
        int iM90100P5 = c18615i2.m90100P();
        int iM90100P6 = c18615i2.m90100P();
        if (c18615i4 != null) {
            c18615i4.m90112a0(12);
            iM90100P = c18615i4.m90100P();
        } else {
            iM90100P = 0;
        }
        if (c18615i3 != null) {
            c18615i3.m90112a0(12);
            iM90100P3 = c18615i3.m90100P();
            if (iM90100P3 > 0) {
                iM90100P2 = c18615i3.m90100P() - 1;
                z11 = false;
            } else {
                iM90100P2 = -1;
                z11 = false;
                c18615i3 = null;
            }
        } else {
            iM90100P2 = -1;
            iM90100P3 = 0;
            z11 = false;
        }
        int iMo73396b = jVar.mo73396b();
        String str = c13846tM73532a.f76991g.f4704o;
        if ((iMo73396b == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iM90100P4 == 0 && iM90100P == 0 && iM90100P3 == 0)) ? z11 ? 1 : 0 : true) {
            int i17 = bVar2.f76818a;
            long[] jArr3 = new long[i17];
            int[] iArr5 = new int[i17];
            while (bVar2.m73386a()) {
                int i18 = bVar2.f76819b;
                jArr3[i18] = bVar2.f76821d;
                iArr5[i18] = bVar2.f76820c;
            }
            C13830d.b bVarM73409a = C13830d.m73409a(iMo73396b, jArr3, iArr5, iM90100P6);
            long[] jArr4 = bVarM73409a.f76861a;
            int[] iArr6 = bVarM73409a.f76862b;
            int i19 = bVarM73409a.f76863c;
            long[] jArr5 = bVarM73409a.f76864d;
            int[] iArr7 = bVarM73409a.f76865e;
            long j13 = bVarM73409a.f76866f;
            j11 = bVarM73409a.f76867g;
            j10 = j13;
            i10 = 1;
            jArr = jArr5;
            iArr2 = iArr7;
            i14 = i19;
            iArr3 = iArr6;
            jArr2 = jArr4;
        } else {
            long[] jArr6 = new long[iMo73397c];
            int[] iArr8 = new int[iMo73397c];
            long[] jArrCopyOf = new long[iMo73397c];
            i10 = 1;
            int[] iArrCopyOf = new int[iMo73397c];
            C18615i0 c18615i5 = c18615i4;
            f fVar = jVar;
            int iM90132u = iM90100P6;
            C18615i0 c18615i6 = c18615i3;
            long j14 = 0;
            long j15 = 0;
            int i20 = iM90100P;
            int iM90100P7 = iM90100P2;
            int i21 = z11 ? 1 : 0;
            int iM90132u2 = i21;
            int i22 = iM90132u2 == true ? 1 : 0;
            int i23 = i22;
            int iM90100P8 = iM90100P5;
            long j16 = 0;
            int i24 = iM90100P4;
            int i25 = iM90100P3;
            int i26 = i23 == true ? 1 : 0;
            while (true) {
                if (i21 >= iMo73397c) {
                    boolean z14 = iMo73397c == true ? 1 : 0;
                    i11 = i24;
                    i12 = iM90100P8;
                    iArr = iArr8;
                    i13 = i22;
                    break;
                }
                long j17 = j15;
                int i27 = i22;
                boolean zM73386a = true;
                while (i27 == 0) {
                    zM73386a = bVar2.m73386a();
                    if (!zM73386a) {
                        break;
                    }
                    int i28 = i24;
                    long j18 = bVar2.f76821d;
                    i27 = bVar2.f76820c;
                    j17 = j18;
                    i24 = i28;
                    iM90100P8 = iM90100P8;
                    iMo73397c = iMo73397c == true ? 1 : 0;
                }
                int i29 = iMo73397c;
                i11 = i24;
                i12 = iM90100P8;
                if (!zM73386a) {
                    C18642w.m90344i("BoxParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr6, i21);
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr8, i21);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i21);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i21);
                    jArr6 = jArrCopyOf2;
                    iArr = iArrCopyOf2;
                    iMo73397c = i21;
                    i13 = i27;
                    break;
                }
                if (c18615i5 != null) {
                    int iM90100P9 = i23 == true ? 1 : 0;
                    while (iM90100P9 == 0 && i20 > 0) {
                        iM90100P9 = c18615i5.m90100P();
                        iM90132u2 = c18615i5.m90132u();
                        i20--;
                    }
                    i23 = iM90100P9 - 1;
                }
                jArr6[i21] = j17;
                int iMo73395a = fVar.mo73395a();
                iArr8[i21] = iMo73395a;
                j16 += (long) iMo73395a;
                if (iMo73395a > i26) {
                    i26 = iMo73395a;
                }
                jArrCopyOf[i21] = j14 + ((long) iM90132u2);
                iArrCopyOf[i21] = c18615i6 == null ? 1 : z11 ? 1 : 0;
                if (i21 == iM90100P7) {
                    iArrCopyOf[i21] = 1;
                    i25--;
                    if (i25 > 0) {
                        iM90100P7 = ((C18615i0) C18598a.m90016e(c18615i6)).m90100P() - 1;
                    }
                }
                j14 += (long) iM90132u;
                iM90100P8 = i12 - 1;
                if (iM90100P8 != 0 || i11 <= 0) {
                    i24 = i11;
                } else {
                    i24 = i11 - 1;
                    iM90100P8 = c18615i2.m90100P();
                    iM90132u = c18615i2.m90132u();
                }
                long j19 = j17 + ((long) iArr8[i21]);
                i22 = i27 - 1;
                i21++;
                j15 = j19;
                iMo73397c = i29 == true ? 1 : 0;
            }
            long j20 = j14 + ((long) iM90132u2);
            if (c18615i5 == null) {
                z12 = true;
                break;
            }
            while (true) {
                if (i20 <= 0) {
                    z12 = true;
                    break;
                }
                if (c18615i5.m90100P() != 0) {
                    z12 = z11 ? 1 : 0;
                    break;
                }
                c18615i5.m90132u();
                i20--;
            }
            if (i25 != 0 || i12 != 0 || i13 != 0 || i11 != 0 || i23 != 0 || !z12) {
                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                sb2.append(c13846tM73532a.f76985a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i25);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i12);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i13);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i11);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i23 == true ? 1 : 0 ? 1 : 0);
                sb2.append(!z12 ? ", ctts invalid" : "");
                C18642w.m90344i("BoxParsers", sb2.toString());
            }
            jArr = jArrCopyOf;
            iArr2 = iArrCopyOf;
            j10 = j20;
            j11 = j16;
            i14 = i26 == true ? 1 : 0;
            jArr2 = jArr6;
            iArr3 = iArr;
        }
        long j21 = c13846tM73532a.f76990f;
        if (j21 > 0) {
            long jM90397X0 = C18643w0.m90397X0(j11 * 8, 1000000L, j21, RoundingMode.HALF_DOWN);
            if (jM90397X0 > 0 && jM90397X0 < 2147483647L) {
                c13846tM73532a = c13846tM73532a.m73532a(c13846tM73532a.f76991g.m5405b().m5457S((int) jM90397X0).m5454P());
            }
        }
        C13846t c13846tM73532a2 = c13846tM73532a;
        long jM90393V0 = C18643w0.m90393V0(j10, 1000000L, c13846tM73532a2.f76987c);
        long[] jArr7 = c13846tM73532a2.f76993i;
        if (jArr7 == null) {
            C18643w0.m90395W0(jArr, 1000000L, c13846tM73532a2.f76987c);
            return new C13849w(c13846tM73532a2, jArr2, iArr3, i14 == true ? 1 : 0, jArr, iArr2, jM90393V0);
        }
        int[] iArr9 = iArr2;
        int i30 = i10;
        if (jArr7.length == i30 && c13846tM73532a2.f76986b == i30 && jArr.length >= 2) {
            long j22 = ((long[]) C18598a.m90016e(c13846tM73532a2.f76994j))[z11 ? 1 : 0];
            long jM90393V1 = j22 + C18643w0.m90393V0(c13846tM73532a2.f76993i[z11 ? 1 : 0], c13846tM73532a2.f76987c, c13846tM73532a2.f76988d);
            if (m73359b(jArr, j10, j22, jM90393V1)) {
                long jM90393V2 = C18643w0.m90393V0(j22 - jArr[z11 ? 1 : 0], c13846tM73532a2.f76991g.f4680H, c13846tM73532a2.f76987c);
                long jM90393V3 = C18643w0.m90393V0(j10 - jM90393V1, c13846tM73532a2.f76991g.f4680H, c13846tM73532a2.f76987c);
                if ((jM90393V2 != 0 || jM90393V3 != 0) && jM90393V2 <= 2147483647L && jM90393V3 <= 2147483647L) {
                    c15862b0.f84156a = (int) jM90393V2;
                    c15862b0.f84157b = (int) jM90393V3;
                    C18643w0.m90395W0(jArr, 1000000L, c13846tM73532a2.f76987c);
                    return new C13849w(c13846tM73532a2, jArr2, iArr3, i14 == true ? 1 : 0, jArr, iArr9, C18643w0.m90393V0(c13846tM73532a2.f76993i[z11 ? 1 : 0], 1000000L, c13846tM73532a2.f76988d));
                }
            }
        }
        long[] jArr8 = c13846tM73532a2.f76993i;
        if (jArr8.length == 1 && jArr8[z11 ? 1 : 0] == 0) {
            long j23 = ((long[]) C18598a.m90016e(c13846tM73532a2.f76994j))[z11 ? 1 : 0];
            for (int i31 = z11 ? 1 : 0; i31 < jArr.length; i31++) {
                jArr[i31] = C18643w0.m90393V0(jArr[i31] - j23, 1000000L, c13846tM73532a2.f76987c);
            }
            return new C13849w(c13846tM73532a2, jArr2, iArr3, i14 == true ? 1 : 0, jArr, iArr9, C18643w0.m90393V0(j10 - j23, 1000000L, c13846tM73532a2.f76987c));
        }
        boolean z15 = c13846tM73532a2.f76986b == 1 ? true : z11 ? 1 : 0;
        int[] iArr10 = new int[jArr8.length];
        int[] iArr11 = new int[jArr8.length];
        long[] jArr9 = (long[]) C18598a.m90016e(c13846tM73532a2.f76994j);
        int i32 = z11 ? 1 : 0;
        int i33 = i32;
        int i34 = i33 == true ? 1 : 0;
        int i35 = i34;
        while (true) {
            long[] jArr10 = c13846tM73532a2.f76993i;
            iArr4 = iArr11;
            if (i32 >= jArr10.length) {
                break;
            }
            int i36 = i32;
            int i37 = i33;
            long j24 = jArr9[i36 == true ? 1 : 0];
            if (j24 != -1) {
                long jM90393V4 = C18643w0.m90393V0(jArr10[i36 == true ? 1 : 0], c13846tM73532a2.f76987c, c13846tM73532a2.f76988d);
                i15 = i36 == true ? 1 : 0;
                iArr10[i15 == true ? 1 : 0] = C18643w0.m90420g(jArr, j24, true, true);
                long j25 = j24 + jM90393V4;
                z13 = z11;
                iArr4[i15 == true ? 1 : 0] = C18643w0.m90411d(jArr, j25, z15, z13);
                int i38 = iArr10[i15 == true ? 1 : 0];
                while (true) {
                    i16 = iArr10[i15 == true ? 1 : 0];
                    if (i16 < 0 || (iArr9[i16] & 1) != 0) {
                        break;
                    }
                    iArr10[i15 == true ? 1 : 0] = i16 - 1;
                }
                if (i16 < 0) {
                    iArr10[i15 == true ? 1 : 0] = i38;
                    while (true) {
                        int i39 = iArr10[i15 == true ? 1 : 0];
                        if (i39 >= iArr4[i15 == true ? 1 : 0] || (iArr9[i39] & 1) != 0) {
                            break;
                        }
                        iArr10[i15 == true ? 1 : 0] = i39 + 1;
                    }
                }
                if (c13846tM73532a2.f76986b == 2 && iArr10[i15 == true ? 1 : 0] != iArr4[i15 == true ? 1 : 0]) {
                    while (true) {
                        int i40 = iArr4[i15 == true ? 1 : 0];
                        if (i40 >= jArr.length - 1 || jArr[i40 + 1] > j25) {
                            break;
                        }
                        iArr4[i15 == true ? 1 : 0] = i40 + 1;
                    }
                }
                int i41 = iArr4[i15 == true ? 1 : 0];
                int i42 = iArr10[i15 == true ? 1 : 0];
                i34 += i41 - i42;
                i33 = (i37 == true ? 1 : 0) | (i35 != i42 ? 1 : z13 ? 1 : 0);
                i35 = i41;
            } else {
                i15 = i36 == true ? 1 : 0;
                z13 = z11;
                i33 = i37 == true ? 1 : 0;
            }
            i32 = i15 + 1;
            z11 = z13;
            iArr3 = iArr3;
            iArr11 = iArr4;
            i14 = i14;
        }
        ?? r15 = iArr3;
        int i43 = i14;
        boolean z16 = z11;
        boolean z17 = (i33 == true ? 1 : 0) | (i34 != iMo73397c ? true : z16);
        long[] jArr11 = z17 != 0 ? new long[i34] : jArr2;
        ?? r10 = z17 != 0 ? new int[i34] : r15;
        boolean z18 = z17 != 0 ? z16 : i43 == true ? 1 : 0;
        int[] iArr12 = z17 != 0 ? new int[i34] : iArr9;
        long[] jArr12 = new long[i34];
        ?? r23 = z18;
        boolean z19 = z16;
        int i44 = z19 ? 1 : 0;
        long j26 = 0;
        boolean z20 = z17;
        boolean z21 = z19;
        for (?? r11 = z16; r11 < c13846tM73532a2.f76993i.length; r11++) {
            long j27 = c13846tM73532a2.f76994j[r11];
            int i45 = iArr10[r11];
            int i46 = iArr4[r11];
            boolean z22 = z20;
            if (z20 != 0) {
                int i47 = i46 - i45;
                System.arraycopy(jArr2, i45, jArr11, i44, i47);
                System.arraycopy(r15, i45, r10, i44, i47);
                System.arraycopy(iArr9, i45, iArr12, i44, i47);
            }
            ?? r12 = r23;
            boolean z23 = z21;
            while (i45 < i46) {
                long[] jArr13 = jArr11;
                int[] iArr13 = iArr10;
                long jM90393V5 = C18643w0.m90393V0(j26, 1000000L, c13846tM73532a2.f76988d);
                long jM90393V6 = C18643w0.m90393V0(jArr[i45] - j27, 1000000L, c13846tM73532a2.f76987c);
                boolean z24 = z23;
                if (jM90393V6 < 0) {
                    z24 = true;
                }
                jArr12[i44] = jM90393V5 + jM90393V6;
                if (z22 != 0 && r10[i44] > r12) {
                    r12 = r15[i45];
                }
                i44++;
                i45++;
                iArr10 = iArr13;
                jArr11 = jArr13;
                r12 = r12;
                z23 = z24;
            }
            j26 += c13846tM73532a2.f76993i[r11];
            r23 = r12;
            jArr11 = jArr11;
            z20 = z22;
            z21 = z23;
        }
        long[] jArr14 = jArr11;
        long jM90393V7 = C18643w0.m90393V0(j26, 1000000L, c13846tM73532a2.f76988d);
        if (z21) {
            c13846tM73532a2 = c13846tM73532a2.m73532a(c13846tM73532a2.f76991g.m5405b().m5471g0(true).m5454P());
        }
        return new C13849w(c13846tM73532a2, jArr14, r10, r23, jArr12, iArr12, jM90393V7);
    }

    /* JADX INFO: renamed from: C */
    public static d m73346C(C18615i0 c18615i0, int i10, int i11) throws C17555d0 {
        c18615i0.m90112a0(i10 + 8);
        int iM90120g = c18615i0.m90120g();
        while (iM90120g - i10 < i11) {
            c18615i0.m90112a0(iM90120g);
            int iM90132u = c18615i0.m90132u();
            C15895s.m81294a(iM90132u > 0, "childAtomSize must be positive");
            if (c18615i0.m90132u() == 1937011305) {
                c18615i0.m90114b0(4);
                int iM90096L = c18615i0.m90096L();
                return new d(new g((iM90096L & 1) == 1, (iM90096L & 2) == 2, (iM90096L & 8) == 8));
            }
            iM90120g += iM90132u;
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static h m73347D(C18615i0 c18615i0, k kVar, String str, DrmInitData drmInitData, boolean z10) throws C17555d0 {
        c18615i0.m90112a0(12);
        int iM90132u = c18615i0.m90132u();
        h hVar = new h(iM90132u);
        for (int i10 = 0; i10 < iM90132u; i10++) {
            int iM90120g = c18615i0.m90120g();
            int iM90132u2 = c18615i0.m90132u();
            C15895s.m81294a(iM90132u2 > 0, "childAtomSize must be positive");
            int iM90132u3 = c18615i0.m90132u();
            if (iM90132u3 == 1635148593 || iM90132u3 == 1635148595 || iM90132u3 == 1701733238 || iM90132u3 == 1831958048 || iM90132u3 == 1836070006 || iM90132u3 == 1752589105 || iM90132u3 == 1751479857 || iM90132u3 == 1932670515 || iM90132u3 == 1211250227 || iM90132u3 == 1748121139 || iM90132u3 == 1987063864 || iM90132u3 == 1987063865 || iM90132u3 == 1635135537 || iM90132u3 == 1685479798 || iM90132u3 == 1685479729 || iM90132u3 == 1685481573 || iM90132u3 == 1685481521 || iM90132u3 == 1634760241) {
                m73355L(c18615i0, iM90132u3, iM90120g, iM90132u2, kVar.f76850a, str, kVar.f76853d, drmInitData, hVar, i10);
            } else if (iM90132u3 == 1836069985 || iM90132u3 == 1701733217 || iM90132u3 == 1633889587 || iM90132u3 == 1700998451 || iM90132u3 == 1633889588 || iM90132u3 == 1835823201 || iM90132u3 == 1685353315 || iM90132u3 == 1685353317 || iM90132u3 == 1685353320 || iM90132u3 == 1685353324 || iM90132u3 == 1685353336 || iM90132u3 == 1935764850 || iM90132u3 == 1935767394 || iM90132u3 == 1819304813 || iM90132u3 == 1936684916 || iM90132u3 == 1953984371 || iM90132u3 == 778924082 || iM90132u3 == 778924083 || iM90132u3 == 1835557169 || iM90132u3 == 1835560241 || iM90132u3 == 1634492771 || iM90132u3 == 1634492791 || iM90132u3 == 1970037111 || iM90132u3 == 1332770163 || iM90132u3 == 1716281667 || iM90132u3 == 1767992678 || iM90132u3 == 1768973165 || iM90132u3 == 1718641517) {
                m73366i(c18615i0, iM90132u3, iM90120g, iM90132u2, kVar.f76850a, str, z10, drmInitData, hVar, i10);
            } else if (iM90132u3 == 1414810956 || iM90132u3 == 1954034535 || iM90132u3 == 2004251764 || iM90132u3 == 1937010800 || iM90132u3 == 1664495672 || iM90132u3 == 1836070003) {
                h hVar2 = hVar;
                m73348E(c18615i0, iM90132u3, iM90120g, iM90132u2, kVar, str, hVar2);
                hVar = hVar2;
            } else if (iM90132u3 == 1835365492) {
                m73379v(c18615i0, iM90132u3, iM90120g, kVar.f76850a, hVar);
            } else if (iM90132u3 == 1667329389) {
                hVar.f76839b = new C1072a.b().m5473i0(kVar.f76850a).m5489y0("application/x-camera-motion").m5454P();
            }
            c18615i0.m90112a0(iM90120g + iM90132u2);
        }
        return hVar;
    }

    /* JADX INFO: renamed from: E */
    public static void m73348E(C18615i0 c18615i0, int i10, int i11, int i12, k kVar, String str, h hVar) {
        c18615i0.m90112a0(i11 + 16);
        String str2 = "application/ttml+xml";
        AbstractC15407z abstractC15407zM79720D = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i13 = i12 - 16;
                byte[] bArr = new byte[i13];
                c18615i0.m90128q(bArr, 0, i13);
                abstractC15407zM79720D = AbstractC15407z.m79720D(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else if (i10 == 1664495672) {
                hVar.f76841d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                if (i10 != 1836070003) {
                    C11759a0.m64510a();
                    return;
                }
                int iM90120g = c18615i0.m90120g();
                c18615i0.m90114b0(4);
                if (c18615i0.m90132u() == 1702061171) {
                    c cVarM73371n = m73371n(c18615i0, iM90120g);
                    if (cVarM73371n.f76828b == null || cVarM73371n.f76828b.length != 64) {
                        return;
                    }
                    abstractC15407zM79720D = AbstractC15407z.m79720D(C18643w0.m90439o0(m73361d(cVarM73371n.f76828b, kVar.f76854e, kVar.f76855f)));
                    str2 = "application/vobsub";
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            hVar.f76839b = new C1072a.b().m5473i0(kVar.f76850a).m5489y0(str2).m5478n0(str).m5452C0(j10).m5475k0(abstractC15407zM79720D).m5454P();
        }
    }

    /* JADX INFO: renamed from: F */
    public static k m73349F(C18615i0 c18615i0) {
        long j10;
        c18615i0.m90112a0(8);
        int iM73374q = m73374q(c18615i0.m90132u());
        c18615i0.m90114b0(iM73374q == 0 ? 8 : 16);
        int iM90132u = c18615i0.m90132u();
        c18615i0.m90114b0(4);
        int iM90120g = c18615i0.m90120g();
        int i10 = iM73374q == 0 ? 4 : 8;
        int i11 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i11 >= i10) {
                c18615i0.m90114b0(i10);
                break;
            }
            if (c18615i0.m90119f()[iM90120g + i11] != -1) {
                long jM90098N = iM73374q == 0 ? c18615i0.m90098N() : c18615i0.m90103S();
                if (jM90098N == 0) {
                    break;
                }
                j10 = jM90098N;
                break;
            }
            i11++;
        }
        c18615i0.m90114b0(10);
        int i12 = 0;
        long j11 = j10;
        int iM90104T = c18615i0.m90104T();
        c18615i0.m90114b0(4);
        int iM90132u2 = c18615i0.m90132u();
        int iM90132u3 = c18615i0.m90132u();
        c18615i0.m90114b0(4);
        int iM90132u4 = c18615i0.m90132u();
        int iM90132u5 = c18615i0.m90132u();
        if (iM90132u2 == 0 && iM90132u3 == 65536 && ((iM90132u4 == -65536 || iM90132u4 == 65536) && iM90132u5 == 0)) {
            i12 = 90;
        } else if (iM90132u2 == 0 && iM90132u3 == -65536 && ((iM90132u4 == 65536 || iM90132u4 == -65536) && iM90132u5 == 0)) {
            i12 = 270;
        } else if ((iM90132u2 == -65536 || iM90132u2 == 65536) && iM90132u3 == 0 && iM90132u4 == 0 && iM90132u5 == -65536) {
            i12 = 180;
        }
        int i13 = i12;
        c18615i0.m90114b0(16);
        short sM90092H = c18615i0.m90092H();
        c18615i0.m90114b0(2);
        return new k(iM90132u, j11, iM90104T, i13, sM90092H, c18615i0.m90092H());
    }

    /* JADX INFO: renamed from: G */
    public static C13846t m73350G(AbstractC18946d.b bVar, AbstractC18946d.c cVar, long j10, DrmInitData drmInitData, boolean z10, boolean z11) throws C17555d0 {
        long[] jArr;
        long[] jArr2;
        C1072a c1072aM5454P;
        AbstractC18946d.b bVarM92055d;
        Pair<long[], long[]> pairM73370m;
        AbstractC18946d.b bVar2 = (AbstractC18946d.b) C18598a.m90016e(bVar.m92055d(1835297121));
        int iM73363f = m73363f(m73375r(((AbstractC18946d.c) C18598a.m90016e(bVar2.m92056e(1751411826))).f96216b));
        if (iM73363f == -1) {
            return null;
        }
        k kVarM73349F = m73349F(((AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1953196132))).f96216b);
        long j11 = j10 == -9223372036854775807L ? kVarM73349F.f76851b : j10;
        long j12 = m73380w(cVar.f96216b).f96221c;
        long jM90393V0 = j11 != -9223372036854775807L ? C18643w0.m90393V0(j11, 1000000L, j12) : -9223372036854775807L;
        AbstractC18946d.b bVar3 = (AbstractC18946d.b) C18598a.m90016e(((AbstractC18946d.b) C18598a.m90016e(bVar2.m92055d(1835626086))).m92055d(1937007212));
        e eVarM73377t = m73377t(((AbstractC18946d.c) C18598a.m90016e(bVar2.m92056e(1835296868))).f96216b);
        AbstractC18946d.c cVarM92056e = bVar3.m92056e(1937011556);
        if (cVarM92056e == null) {
            throw C17555d0.m85644a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        h hVarM73347D = m73347D(cVarM92056e.f96216b, kVarM73349F, eVarM73377t.f76834c, drmInitData, z11);
        if (z10 || (bVarM92055d = bVar.m92055d(1701082227)) == null || (pairM73370m = m73370m(bVarM92055d)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM73370m.first;
            jArr2 = (long[]) pairM73370m.second;
            jArr = jArr3;
        }
        if (hVarM73347D.f76839b == null) {
            return null;
        }
        if (kVarM73349F.f76852c != 0) {
            C18945c c18945c = new C18945c(kVarM73349F.f76852c);
            C1072a.b bVarM5405b = hVarM73347D.f76839b.m5405b();
            C17593z c17593z = hVarM73347D.f76839b.f4701l;
            c1072aM5454P = bVarM5405b.m5482r0(c17593z != null ? c17593z.m85983a(c18945c) : new C17593z(c18945c)).m5454P();
        } else {
            c1072aM5454P = hVarM73347D.f76839b;
        }
        return new C13846t(kVarM73349F.f76850a, iM73363f, eVarM73377t.f76832a, j12, jM90393V0, eVarM73377t.f76833b, c1072aM5454P, hVarM73347D.f76841d, hVarM73347D.f76838a, hVarM73347D.f76840c, jArr, jArr2);
    }

    /* JADX INFO: renamed from: H */
    public static List<C13849w> m73351H(AbstractC18946d.b bVar, C15862b0 c15862b0, long j10, DrmInitData drmInitData, boolean z10, boolean z11, InterfaceC14884g<C13846t, C13846t> interfaceC14884g) throws C17555d0 {
        C13846t c13846tApply;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < bVar.f96215d.size(); i10++) {
            AbstractC18946d.b bVar2 = bVar.f96215d.get(i10);
            if (bVar2.f96212a == 1953653099 && (c13846tApply = interfaceC14884g.apply(m73350G(bVar2, (AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1836476516)), j10, drmInitData, z10, z11))) != null) {
                arrayList.add(m73345B(c13846tApply, (AbstractC18946d.b) C18598a.m90016e(((AbstractC18946d.b) C18598a.m90016e(((AbstractC18946d.b) C18598a.m90016e(bVar2.m92055d(1835297121))).m92055d(1835626086))).m92055d(1937007212)), c15862b0));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    public static C17593z m73352I(AbstractC18946d.c cVar) {
        C18615i0 c18615i0 = cVar.f96216b;
        c18615i0.m90112a0(8);
        C17593z c17593z = new C17593z(new C17593z.a[0]);
        while (c18615i0.m90111a() >= 8) {
            int iM90120g = c18615i0.m90120g();
            int iM90132u = c18615i0.m90132u();
            int iM90132u2 = c18615i0.m90132u();
            if (iM90132u2 == 1835365473) {
                c18615i0.m90112a0(iM90120g);
                c17593z = c17593z.m85984b(m73353J(c18615i0, iM90120g + iM90132u));
            } else if (iM90132u2 == 1936553057) {
                c18615i0.m90112a0(iM90120g);
                c17593z = c17593z.m85984b(C13844r.m73527b(c18615i0, iM90120g + iM90132u));
            } else if (iM90132u2 == -1451722374) {
                c17593z = c17593z.m85984b(m73356M(c18615i0));
            }
            c18615i0.m90112a0(iM90120g + iM90132u);
        }
        return c17593z;
    }

    /* JADX INFO: renamed from: J */
    public static C17593z m73353J(C18615i0 c18615i0, int i10) {
        c18615i0.m90114b0(8);
        m73364g(c18615i0);
        while (c18615i0.m90120g() < i10) {
            int iM90120g = c18615i0.m90120g();
            int iM90132u = c18615i0.m90132u();
            if (c18615i0.m90132u() == 1768715124) {
                c18615i0.m90112a0(iM90120g);
                return m73376s(c18615i0, iM90120g + iM90132u);
            }
            c18615i0.m90112a0(iM90120g + iM90132u);
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public static l m73354K(C18615i0 c18615i0, int i10, int i11) throws C17555d0 {
        c18615i0.m90112a0(i10 + 8);
        int iM90120g = c18615i0.m90120g();
        d dVarM73346C = null;
        while (iM90120g - i10 < i11) {
            c18615i0.m90112a0(iM90120g);
            int iM90132u = c18615i0.m90132u();
            C15895s.m81294a(iM90132u > 0, "childAtomSize must be positive");
            if (c18615i0.m90132u() == 1702454643) {
                dVarM73346C = m73346C(c18615i0, iM90120g, iM90132u);
            }
            iM90120g += iM90132u;
        }
        if (dVarM73346C == null) {
            return null;
        }
        return new l(dVarM73346C);
    }

    /* JADX INFO: renamed from: L */
    public static void m73355L(C18615i0 c18615i0, int i10, int i11, int i12, int i13, String str, int i14, DrmInitData drmInitData, h hVar, int i15) throws C17555d0 {
        String str2;
        int i16;
        String str3;
        int iM85715k;
        int i17;
        C18949g.k kVar;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = i11;
        int i23 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        h hVar2 = hVar;
        c18615i0.m90112a0(i22 + 16);
        c18615i0.m90114b0(16);
        int iM90104T = c18615i0.m90104T();
        int iM90104T2 = c18615i0.m90104T();
        c18615i0.m90114b0(50);
        int iM90120g = c18615i0.m90120g();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, C13847u> pairM73383z = m73383z(c18615i0, i22, i23);
            if (pairM73383z != null) {
                iIntValue = ((Integer) pairM73383z.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((C13847u) pairM73383z.second).f76998b);
                hVar2.f76838a[i15] = (C13847u) pairM73383z.second;
            }
            c18615i0.m90112a0(iM90120g);
        }
        String str4 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str2 = "video/mpeg";
        } else {
            str2 = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fM73381x = 1.0f;
        int i24 = 8;
        int i25 = 8;
        ByteBuffer byteBufferM73358a = null;
        List<byte[]> listM79747m = null;
        String str5 = null;
        byte[] bArrM73382y = null;
        int i26 = -1;
        int i27 = -1;
        int i28 = -1;
        int i29 = -1;
        int i30 = -1;
        int i31 = -1;
        int i32 = -1;
        int iM85716l = -1;
        a aVarM73368k = null;
        c cVarM73371n = null;
        C18949g.k kVar2 = null;
        boolean z10 = false;
        while (iM90120g - i22 < i23) {
            c18615i0.m90112a0(iM90120g);
            int iM90120g2 = c18615i0.m90120g();
            int iM90132u = c18615i0.m90132u();
            if (iM90132u == 0 && c18615i0.m90120g() - i11 == i23) {
                break;
            }
            C15895s.m81294a(iM90132u > 0, "childAtomSize must be positive");
            int iM90132u2 = c18615i0.m90132u();
            if (iM90132u2 == 1635148611) {
                C15895s.m81294a(str2 == null, null);
                c18615i0.m90112a0(iM90120g2 + 8);
                C15865d c15865dM81136b = C15865d.m81136b(c18615i0);
                List<byte[]> list = c15865dM81136b.f84188a;
                hVar2.f76840c = c15865dM81136b.f84189b;
                if (!z10) {
                    fM73381x = c15865dM81136b.f84198k;
                }
                String str6 = c15865dM81136b.f84199l;
                int i33 = c15865dM81136b.f84197j;
                int i34 = c15865dM81136b.f84194g;
                int i35 = c15865dM81136b.f84195h;
                listM79747m = list;
                int i36 = c15865dM81136b.f84196i;
                int i37 = c15865dM81136b.f84192e;
                C18949g.k kVar3 = kVar2;
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                kVar = kVar3;
                i25 = c15865dM81136b.f84193f;
                i16 = iM90120g;
                iIntValue = iIntValue;
                str3 = str4;
                iM85715k = i34;
                i17 = i35;
                iM85716l = i36;
                i24 = i37;
                str5 = str6;
                str2 = "video/avc";
                i27 = i33;
            } else {
                i16 = iM90120g;
                if (iM90132u2 == 1752589123) {
                    C15895s.m81294a(str2 == null, null);
                    c18615i0.m90112a0(iM90120g2 + 8);
                    C15864c0 c15864c0M81132a = C15864c0.m81132a(c18615i0);
                    List<byte[]> list2 = c15864c0M81132a.f84171a;
                    hVar2.f76840c = c15864c0M81132a.f84172b;
                    if (!z10) {
                        fM73381x = c15864c0M81132a.f84184n;
                    }
                    int i38 = c15864c0M81132a.f84185o;
                    int i39 = c15864c0M81132a.f84173c;
                    String str7 = c15864c0M81132a.f84186p;
                    int i40 = c15864c0M81132a.f84183m;
                    listM79747m = list2;
                    if (i40 != -1) {
                        i26 = i40;
                    }
                    int i41 = c15864c0M81132a.f84176f;
                    int i42 = c15864c0M81132a.f84177g;
                    int i43 = c15864c0M81132a.f84180j;
                    int i44 = c15864c0M81132a.f84181k;
                    int i45 = c15864c0M81132a.f84182l;
                    i30 = i42;
                    i24 = c15864c0M81132a.f84178h;
                    i25 = c15864c0M81132a.f84179i;
                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                    iIntValue = iIntValue;
                    str3 = str4;
                    iM85715k = i43;
                    i17 = i44;
                    iM85716l = i45;
                    kVar = c15864c0M81132a.f84187q;
                    i27 = i38;
                    i28 = i39;
                    i29 = i41;
                    str2 = "video/hevc";
                    str5 = str7;
                } else {
                    str3 = str4;
                    if (iM90132u2 == 1818785347) {
                        C15895s.m81294a("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                        C18949g.k kVar4 = kVar2;
                        C15895s.m81294a(kVar4 != null && kVar4.f96277b.size() >= 2, "must have at least two layers");
                        c18615i0.m90112a0(iM90120g2 + 8);
                        C15864c0 c15864c0M81134c = C15864c0.m81134c(c18615i0, (C18949g.k) C18598a.m90016e(kVar4));
                        C15895s.m81294a(hVar2.f76840c == c15864c0M81134c.f84172b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i46 = c15864c0M81134c.f84180j;
                        int i47 = i31;
                        if (i46 != -1) {
                            C15895s.m81294a(i47 == i46, "colorSpace must be the same for both views");
                        }
                        int i48 = c15864c0M81134c.f84181k;
                        int i49 = i32;
                        if (i48 != -1) {
                            C15895s.m81294a(i49 == i48, "colorRange must be the same for both views");
                        }
                        int i50 = c15864c0M81134c.f84182l;
                        if (i50 != -1) {
                            int i51 = iM85716l;
                            i21 = i51;
                            C15895s.m81294a(i51 == i50, "colorTransfer must be the same for both views");
                        } else {
                            i21 = iM85716l;
                        }
                        C15895s.m81294a(i24 == c15864c0M81134c.f84178h, "bitdepthLuma must be the same for both views");
                        C15895s.m81294a(i25 == c15864c0M81134c.f84179i, "bitdepthChroma must be the same for both views");
                        List<byte[]> listM79747m2 = listM79747m;
                        if (listM79747m2 != null) {
                            listM79747m2 = AbstractC15407z.m79731s().m79745k(listM79747m2).m79745k(c15864c0M81134c.f84171a).m79747m();
                        } else {
                            C15895s.m81294a(false, "initializationData must be already set from hvcC atom");
                        }
                        str2 = "video/mv-hevc";
                        i17 = i49;
                        iM85715k = i47;
                        iM85716l = i21;
                        str5 = c15864c0M81134c.f84186p;
                        kVar = kVar4;
                        listM79747m = listM79747m2;
                    } else {
                        List<byte[]> listM90157m = listM79747m;
                        iM85715k = i31;
                        i17 = i32;
                        int i52 = iM85716l;
                        C18949g.k kVar5 = kVar2;
                        if (iM90132u2 == 1986361461) {
                            l lVarM73354K = m73354K(c18615i0, iM90120g2, iM90132u);
                            if (lVarM73354K == null || lVarM73354K.f76856a == null) {
                                i20 = i26;
                                i26 = i20;
                            } else if (kVar5 == null || kVar5.f96277b.size() < 2) {
                                i20 = i26;
                                if (i20 == -1) {
                                    i26 = lVarM73354K.f76856a.f76831a.f76837c ? 5 : 4;
                                } else {
                                    i26 = i20;
                                }
                            } else {
                                C15895s.m81294a(lVarM73354K.m73408b(), "both eye views must be marked as available");
                                C15895s.m81294a(!lVarM73354K.f76856a.f76831a.f76837c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i20 = i26;
                                i26 = i20;
                            }
                            listM79747m = listM90157m;
                            iM85716l = i52;
                            kVar = kVar5;
                        } else {
                            int i53 = i26;
                            kVar = kVar5;
                            if (iM90132u2 == 1685480259 || iM90132u2 == 1685485123 || iM90132u2 == 1685485379) {
                                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                                iIntValue = iIntValue;
                                i18 = i53;
                                i25 = i25;
                                float f10 = fM73381x;
                                int i54 = i24;
                                i19 = i52;
                                int i55 = iM90132u - 8;
                                byte[] bArr = new byte[i55];
                                c18615i0.m90128q(bArr, 0, i55);
                                if (listM90157m != null) {
                                    listM79747m = AbstractC15407z.m79731s().m79745k(listM90157m).mo79454a(bArr).m79747m();
                                } else {
                                    C15895s.m81294a(false, "initializationData must already be set from hvcC or avcC atom");
                                    listM79747m = listM90157m;
                                }
                                c18615i0.m90112a0(iM90120g2 + 8);
                                C18943a c18943aM92048a = C18943a.m92048a(c18615i0);
                                if (c18943aM92048a != null) {
                                    str2 = "video/dolby-vision";
                                    str5 = c18943aM92048a.f96206c;
                                }
                                iM85715k = iM85715k;
                                i24 = i54;
                                fM73381x = f10;
                            } else if (iM90132u2 == 1987076931) {
                                C15895s.m81294a(str2 == null, null);
                                String str8 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                c18615i0.m90112a0(iM90120g2 + 12);
                                byte bM90096L = (byte) c18615i0.m90096L();
                                byte bM90096L2 = (byte) c18615i0.m90096L();
                                int iM90096L = c18615i0.m90096L();
                                i24 = iM90096L >> 4;
                                iIntValue = iIntValue;
                                byte b10 = (byte) ((iM90096L >> 1) & 7);
                                if (str8.equals("video/x-vnd.on2.vp9")) {
                                    listM90157m = C18616j.m90157m(bM90096L, bM90096L2, (byte) i24, b10);
                                }
                                boolean z11 = (iM90096L & 1) != 0;
                                int iM90096L2 = c18615i0.m90096L();
                                int iM90096L3 = c18615i0.m90096L();
                                int iM85715k2 = C17564i.m85715k(iM90096L2);
                                int i56 = z11 ? 1 : 2;
                                iM85716l = C17564i.m85716l(iM90096L3);
                                str2 = str8;
                                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                                i17 = i56;
                                kVar = kVar;
                                iM85715k = iM85715k2;
                                listM79747m = listM90157m;
                                i26 = i53;
                                i25 = i24;
                            } else {
                                iIntValue = iIntValue;
                                if (iM90132u2 == 1635135811) {
                                    int i57 = iM90132u - 8;
                                    byte[] bArr2 = new byte[i57];
                                    c18615i0.m90128q(bArr2, 0, i57);
                                    listM79747m = AbstractC15407z.m79720D(bArr2);
                                    c18615i0.m90112a0(iM90120g2 + 8);
                                    C17564i c17564iM73367j = m73367j(c18615i0);
                                    int i58 = c17564iM73367j.f89491e;
                                    int i59 = c17564iM73367j.f89492f;
                                    int i60 = c17564iM73367j.f89487a;
                                    int i61 = c17564iM73367j.f89488b;
                                    iM85716l = c17564iM73367j.f89489c;
                                    i24 = i58;
                                    i25 = i59;
                                    iM85715k = i60;
                                    i17 = i61;
                                    str2 = "video/av01";
                                } else if (iM90132u2 == 1668050025) {
                                    if (byteBufferM73358a == null) {
                                        byteBufferM73358a = m73358a();
                                    }
                                    ByteBuffer byteBuffer = byteBufferM73358a;
                                    byteBuffer.position(21);
                                    byteBuffer.putShort(c18615i0.m90092H());
                                    byteBuffer.putShort(c18615i0.m90092H());
                                    byteBufferM73358a = byteBuffer;
                                    listM79747m = listM90157m;
                                    i25 = i25;
                                    iM85716l = i52;
                                } else if (iM90132u2 == 1835295606) {
                                    if (byteBufferM73358a == null) {
                                        byteBufferM73358a = m73358a();
                                    }
                                    ByteBuffer byteBuffer2 = byteBufferM73358a;
                                    short sM90092H = c18615i0.m90092H();
                                    short sM90092H2 = c18615i0.m90092H();
                                    short sM90092H3 = c18615i0.m90092H();
                                    short sM90092H4 = c18615i0.m90092H();
                                    i25 = i25;
                                    short sM90092H5 = c18615i0.m90092H();
                                    int i62 = i24;
                                    short sM90092H6 = c18615i0.m90092H();
                                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                                    short sM90092H7 = c18615i0.m90092H();
                                    short sM90092H8 = c18615i0.m90092H();
                                    long jM90098N = c18615i0.m90098N();
                                    long jM90098N2 = c18615i0.m90098N();
                                    byteBuffer2.position(1);
                                    byteBuffer2.putShort(sM90092H5);
                                    byteBuffer2.putShort(sM90092H6);
                                    byteBuffer2.putShort(sM90092H);
                                    byteBuffer2.putShort(sM90092H2);
                                    byteBuffer2.putShort(sM90092H3);
                                    byteBuffer2.putShort(sM90092H4);
                                    byteBuffer2.putShort(sM90092H7);
                                    byteBuffer2.putShort(sM90092H8);
                                    byteBuffer2.putShort((short) (jM90098N / 10000));
                                    byteBuffer2.putShort((short) (jM90098N2 / 10000));
                                    byteBufferM73358a = byteBuffer2;
                                    listM79747m = listM90157m;
                                    kVar = kVar;
                                    i24 = i62;
                                    iM85716l = i52;
                                    i26 = i53;
                                    fM73381x = fM73381x;
                                } else {
                                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                                    i18 = i53;
                                    i25 = i25;
                                    float f11 = fM73381x;
                                    i24 = i24;
                                    if (iM90132u2 == 1681012275) {
                                        C15895s.m81294a(str2 == null, null);
                                        listM79747m = listM90157m;
                                        str2 = str3;
                                    } else if (iM90132u2 == 1702061171) {
                                        C15895s.m81294a(str2 == null, null);
                                        cVarM73371n = m73371n(c18615i0, iM90120g2);
                                        String str9 = cVarM73371n.f76827a;
                                        byte[] bArr3 = cVarM73371n.f76828b;
                                        listM79747m = bArr3 != null ? AbstractC15407z.m79720D(bArr3) : listM90157m;
                                        str2 = str9;
                                    } else {
                                        if (iM90132u2 == 1651798644) {
                                            aVarM73368k = m73368k(c18615i0, iM90120g2);
                                        } else if (iM90132u2 == 1885434736) {
                                            fM73381x = m73381x(c18615i0, iM90120g2);
                                            listM79747m = listM90157m;
                                            kVar = kVar;
                                            i24 = i24;
                                            iM85716l = i52;
                                            i26 = i18;
                                            z10 = true;
                                        } else if (iM90132u2 == 1937126244) {
                                            bArrM73382y = m73382y(c18615i0, iM90120g2, iM90132u);
                                        } else if (iM90132u2 == 1936995172) {
                                            int iM90096L4 = c18615i0.m90096L();
                                            c18615i0.m90114b0(3);
                                            if (iM90096L4 == 0) {
                                                int iM90096L5 = c18615i0.m90096L();
                                                if (iM90096L5 == 0) {
                                                    i18 = 0;
                                                } else if (iM90096L5 == 1) {
                                                    i18 = 1;
                                                } else if (iM90096L5 == 2) {
                                                    i18 = 2;
                                                } else if (iM90096L5 == 3) {
                                                    i18 = 3;
                                                }
                                            }
                                        } else if (iM90132u2 == 1634760259) {
                                            int i63 = iM90132u - 12;
                                            byte[] bArr4 = new byte[i63];
                                            c18615i0.m90112a0(iM90120g2 + 12);
                                            c18615i0.m90128q(bArr4, 0, i63);
                                            listM79747m = AbstractC15407z.m79720D(bArr4);
                                            C17564i c17564iM73365h = m73365h(new C18615i0(bArr4));
                                            int i64 = c17564iM73365h.f89491e;
                                            int i65 = c17564iM73365h.f89492f;
                                            int i66 = c17564iM73365h.f89487a;
                                            int i67 = c17564iM73365h.f89488b;
                                            iM85716l = c17564iM73365h.f89489c;
                                            i24 = i64;
                                            i25 = i65;
                                            iM85715k = i66;
                                            i17 = i67;
                                            str2 = "video/apv";
                                            kVar = kVar;
                                            i26 = i18;
                                            fM73381x = f11;
                                        } else {
                                            if (iM90132u2 == 1668246642) {
                                                i19 = i52;
                                                if (iM85715k == -1 && i19 == -1) {
                                                    int iM90132u3 = c18615i0.m90132u();
                                                    if (iM90132u3 == 1852009592 || iM90132u3 == 1852009571) {
                                                        int iM90104T3 = c18615i0.m90104T();
                                                        int iM90104T4 = c18615i0.m90104T();
                                                        c18615i0.m90114b0(2);
                                                        boolean z12 = iM90132u == 19 && (c18615i0.m90096L() & 128) != 0;
                                                        iM85715k = C17564i.m85715k(iM90104T3);
                                                        listM79747m = listM90157m;
                                                        i17 = z12 ? 1 : 2;
                                                        kVar = kVar;
                                                        i24 = i24;
                                                        i26 = i18;
                                                        fM73381x = f11;
                                                        iM85716l = C17564i.m85716l(iM90104T4);
                                                    } else {
                                                        C18642w.m90344i("BoxParsers", "Unsupported color type: " + AbstractC18946d.m92052a(iM90132u3));
                                                    }
                                                }
                                            } else {
                                                i19 = i52;
                                            }
                                            listM79747m = listM90157m;
                                            iM85715k = iM85715k;
                                            i24 = i24;
                                            fM73381x = f11;
                                        }
                                        listM79747m = listM90157m;
                                    }
                                    iM85716l = i52;
                                    i26 = i18;
                                    fM73381x = f11;
                                }
                                i26 = i53;
                            }
                            iM85716l = i19;
                            kVar = kVar;
                            i26 = i18;
                        }
                    }
                }
            }
            iM90120g = i16 + iM90132u;
            DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
            kVar2 = kVar;
            drmInitDataCopyWithSchemeType = drmInitData2;
            i22 = i11;
            i23 = i12;
            hVar2 = hVar;
            i25 = i25;
            iIntValue = iIntValue;
            str4 = str3;
            i31 = iM85715k;
            i32 = i17;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        float f12 = fM73381x;
        List<byte[]> list3 = listM79747m;
        int i68 = i26;
        int i69 = i31;
        int i70 = i32;
        int i71 = iM85716l;
        int i72 = i25;
        int i73 = i24;
        if (str2 == null) {
            return;
        }
        C1072a.b bVarM5460V = new C1072a.b().m5473i0(i13).m5489y0(str2).m5459U(str5).m5453D0(iM90104T).m5472h0(iM90104T2).m5466b0(i29).m5465a0(i30).m5485u0(f12).m5488x0(i14).m5486v0(bArrM73382y).m5451B0(i68).m5475k0(list3).m5480p0(i27).m5481q0(i28).m5467c0(drmInitData3).m5478n0(str).m5460V(new C17564i.b().m85726d(i69).m85725c(i70).m85727e(i71).m85728f(byteBufferM73358a != null ? byteBufferM73358a.array() : null).m85729g(i73).m85724b(i72).m85723a());
        if (aVarM73368k != null) {
            bVarM5460V.m5457S(C16475f.m82790m(aVarM73368k.f76816a)).m5484t0(C16475f.m82790m(aVarM73368k.f76817b));
        } else if (cVarM73371n != null) {
            bVarM5460V.m5457S(C16475f.m82790m(cVarM73371n.f76829c)).m5484t0(C16475f.m82790m(cVarM73371n.f76830d));
        }
        hVar.f76839b = bVarM5460V.m5454P();
    }

    /* JADX INFO: renamed from: M */
    public static C17593z m73356M(C18615i0 c18615i0) {
        short sM90092H = c18615i0.m90092H();
        c18615i0.m90114b0(2);
        String strM90093I = c18615i0.m90093I(sM90092H);
        int iMax = Math.max(strM90093I.lastIndexOf(43), strM90093I.lastIndexOf(45));
        try {
            return new C17593z(new C18947e(Float.parseFloat(strM90093I.substring(0, iMax)), Float.parseFloat(strM90093I.substring(iMax, strM90093I.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: N */
    public static int m73357N(int i10) {
        int i11 = (i10 >> 16) & 255;
        int i12 = ((i10 >> 8) & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION;
        int i13 = (i10 & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION;
        return C18643w0.m90436n(i11 + ((i13 * 17790) / 10000), 0, 255) | (C18643w0.m90436n(((i12 * 14075) / 10000) + i11, 0, 255) << 16) | (C18643w0.m90436n((i11 - ((i13 * 3455) / 10000)) - ((i12 * 7169) / 10000), 0, 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m73358a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m73359b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[C18643w0.m90436n(4, 0, length)] && jArr[C18643w0.m90436n(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    /* JADX INFO: renamed from: c */
    public static int m73360c(C18615i0 c18615i0, int i10, int i11, int i12) throws C17555d0 {
        int iM90120g = c18615i0.m90120g();
        C15895s.m81294a(iM90120g >= i11, null);
        while (iM90120g - i11 < i12) {
            c18615i0.m90112a0(iM90120g);
            int iM90132u = c18615i0.m90132u();
            C15895s.m81294a(iM90132u > 0, "childAtomSize must be positive");
            if (c18615i0.m90132u() == i10) {
                return iM90120g;
            }
            iM90120g += iM90132u;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static String m73361d(byte[] bArr, int i10, int i11) {
        C18598a.m90018g(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i12 = 0; i12 < bArr.length - 3; i12 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(m73357N(C16475f.m82786i(bArr[i12], bArr[i12 + 1], bArr[i12 + 2], bArr[i12 + 3])))));
        }
        return "size: " + i10 + "x" + i11 + "\npalette: " + C14885h.m77261g(", ").m77265d(arrayList) + "\n";
    }

    /* JADX INFO: renamed from: e */
    public static String m73362e(int i10) {
        char[] cArr = {(char) (((i10 >> 10) & 31) + 96), (char) (((i10 >> 5) & 31) + 96), (char) ((i10 & 31) + 96)};
        for (int i11 = 0; i11 < 3; i11++) {
            char c10 = cArr[i11];
            if (c10 < 'a' || c10 > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: f */
    public static int m73363f(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728 || i10 == 1937072752) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    /* JADX INFO: renamed from: g */
    public static void m73364g(C18615i0 c18615i0) {
        int iM90120g = c18615i0.m90120g();
        c18615i0.m90114b0(4);
        if (c18615i0.m90132u() != 1751411826) {
            iM90120g += 4;
        }
        c18615i0.m90112a0(iM90120g);
    }

    /* JADX INFO: renamed from: h */
    public static C17564i m73365h(C18615i0 c18615i0) {
        C17564i.b bVar = new C17564i.b();
        C18613h0 c18613h0 = new C18613h0(c18615i0.m90119f());
        c18613h0.m90073p(c18615i0.m90120g() * 8);
        c18613h0.m90076s(1);
        int iM90065h = c18613h0.m90065h(8);
        for (int i10 = 0; i10 < iM90065h; i10++) {
            c18613h0.m90076s(1);
            int iM90065h2 = c18613h0.m90065h(8);
            for (int i11 = 0; i11 < iM90065h2; i11++) {
                c18613h0.m90075r(6);
                boolean zM90064g = c18613h0.m90064g();
                c18613h0.m90074q();
                c18613h0.m90076s(11);
                c18613h0.m90075r(4);
                int iM90065h3 = c18613h0.m90065h(4) + 8;
                bVar.m85729g(iM90065h3);
                bVar.m85724b(iM90065h3);
                c18613h0.m90076s(1);
                if (zM90064g) {
                    int iM90065h4 = c18613h0.m90065h(8);
                    int iM90065h5 = c18613h0.m90065h(8);
                    c18613h0.m90076s(1);
                    bVar.m85726d(C17564i.m85715k(iM90065h4)).m85725c(c18613h0.m90064g() ? 1 : 2).m85727e(C17564i.m85716l(iM90065h5));
                }
            }
        }
        return bVar.m85723a();
    }

    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: androidx.media3.common.a$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: androidx.media3.common.a$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: androidx.media3.common.a$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: androidx.media3.common.a$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: androidx.media3.common.a$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: androidx.media3.common.a$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v51 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v27 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v31 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: byte
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* JADX INFO: renamed from: i */
    public static void m73366i(p631t2.C18615i0 r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, androidx.media3.common.DrmInitData r33, p345g4.C13828b.h r34, int r35) throws p567q2.C17555d0 {
        /*
            Method dump skipped, instruction units count: 1293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p345g4.C13828b.m73366i(t2.i0, int, int, int, int, java.lang.String, boolean, androidx.media3.common.DrmInitData, g4.b$h, int):void");
    }

    /* JADX INFO: renamed from: j */
    public static C17564i m73367j(C18615i0 c18615i0) {
        C17564i.b bVar = new C17564i.b();
        C18613h0 c18613h0 = new C18613h0(c18615i0.m90119f());
        c18613h0.m90073p(c18615i0.m90120g() * 8);
        c18613h0.m90076s(1);
        int iM90065h = c18613h0.m90065h(3);
        c18613h0.m90075r(6);
        boolean zM90064g = c18613h0.m90064g();
        boolean zM90064g2 = c18613h0.m90064g();
        if (iM90065h == 2 && zM90064g) {
            bVar.m85729g(zM90064g2 ? 12 : 10);
            bVar.m85724b(zM90064g2 ? 12 : 10);
        } else if (iM90065h <= 2) {
            bVar.m85729g(zM90064g ? 10 : 8);
            bVar.m85724b(zM90064g ? 10 : 8);
        }
        c18613h0.m90075r(13);
        c18613h0.m90074q();
        int iM90065h2 = c18613h0.m90065h(4);
        if (iM90065h2 != 1) {
            C18642w.m90342g("BoxParsers", "Unsupported obu_type: " + iM90065h2);
            return bVar.m85723a();
        }
        if (c18613h0.m90064g()) {
            C18642w.m90342g("BoxParsers", "Unsupported obu_extension_flag");
            return bVar.m85723a();
        }
        boolean zM90064g3 = c18613h0.m90064g();
        c18613h0.m90074q();
        if (zM90064g3 && c18613h0.m90065h(8) > 127) {
            C18642w.m90342g("BoxParsers", "Excessive obu_size");
            return bVar.m85723a();
        }
        int iM90065h3 = c18613h0.m90065h(3);
        c18613h0.m90074q();
        if (c18613h0.m90064g()) {
            C18642w.m90342g("BoxParsers", "Unsupported reduced_still_picture_header");
            return bVar.m85723a();
        }
        if (c18613h0.m90064g()) {
            C18642w.m90342g("BoxParsers", "Unsupported timing_info_present_flag");
            return bVar.m85723a();
        }
        if (c18613h0.m90064g()) {
            C18642w.m90342g("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.m85723a();
        }
        int iM90065h4 = c18613h0.m90065h(5);
        boolean z10 = false;
        for (int i10 = 0; i10 <= iM90065h4; i10++) {
            c18613h0.m90075r(12);
            if (c18613h0.m90065h(5) > 7) {
                c18613h0.m90074q();
            }
        }
        int iM90065h5 = c18613h0.m90065h(4);
        int iM90065h6 = c18613h0.m90065h(4);
        c18613h0.m90075r(iM90065h5 + 1);
        c18613h0.m90075r(iM90065h6 + 1);
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(7);
        }
        c18613h0.m90075r(7);
        boolean zM90064g4 = c18613h0.m90064g();
        if (zM90064g4) {
            c18613h0.m90075r(2);
        }
        if ((c18613h0.m90064g() ? 2 : c18613h0.m90065h(1)) > 0 && !c18613h0.m90064g()) {
            c18613h0.m90075r(1);
        }
        if (zM90064g4) {
            c18613h0.m90075r(3);
        }
        c18613h0.m90075r(3);
        boolean zM90064g5 = c18613h0.m90064g();
        if (iM90065h3 == 2 && zM90064g5) {
            c18613h0.m90074q();
        }
        if (iM90065h3 != 1 && c18613h0.m90064g()) {
            z10 = true;
        }
        if (c18613h0.m90064g()) {
            int iM90065h7 = c18613h0.m90065h(8);
            int iM90065h8 = c18613h0.m90065h(8);
            bVar.m85726d(C17564i.m85715k(iM90065h7)).m85725c(((z10 || iM90065h7 != 1 || iM90065h8 != 13 || c18613h0.m90065h(8) != 0) ? c18613h0.m90065h(1) : 1) != 1 ? 2 : 1).m85727e(C17564i.m85716l(iM90065h8));
        }
        return bVar.m85723a();
    }

    /* JADX INFO: renamed from: k */
    public static a m73368k(C18615i0 c18615i0, int i10) {
        c18615i0.m90112a0(i10 + 8);
        c18615i0.m90114b0(4);
        return new a(c18615i0.m90098N(), c18615i0.m90098N());
    }

    /* JADX INFO: renamed from: l */
    public static Pair<Integer, C13847u> m73369l(C18615i0 c18615i0, int i10, int i11) throws C17555d0 {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strM90093I = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            c18615i0.m90112a0(i12);
            int iM90132u = c18615i0.m90132u();
            int iM90132u2 = c18615i0.m90132u();
            if (iM90132u2 == 1718775137) {
                numValueOf = Integer.valueOf(c18615i0.m90132u());
            } else if (iM90132u2 == 1935894637) {
                c18615i0.m90114b0(4);
                strM90093I = c18615i0.m90093I(4);
            } else if (iM90132u2 == 1935894633) {
                i13 = i12;
                i14 = iM90132u;
            }
            i12 += iM90132u;
        }
        if (!"cenc".equals(strM90093I) && !"cbc1".equals(strM90093I) && !"cens".equals(strM90093I) && !"cbcs".equals(strM90093I)) {
            return null;
        }
        C15895s.m81294a(numValueOf != null, "frma atom is mandatory");
        C15895s.m81294a(i13 != -1, "schi atom is mandatory");
        C13847u c13847uM73344A = m73344A(c18615i0, i13, i14, strM90093I);
        C15895s.m81294a(c13847uM73344A != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (C13847u) C18643w0.m90423h(c13847uM73344A));
    }

    /* JADX INFO: renamed from: m */
    public static Pair<long[], long[]> m73370m(AbstractC18946d.b bVar) {
        AbstractC18946d.c cVarM92056e = bVar.m92056e(1701606260);
        if (cVarM92056e == null) {
            return null;
        }
        C18615i0 c18615i0 = cVarM92056e.f96216b;
        c18615i0.m90112a0(8);
        int iM73374q = m73374q(c18615i0.m90132u());
        int iM90100P = c18615i0.m90100P();
        long[] jArr = new long[iM90100P];
        long[] jArr2 = new long[iM90100P];
        for (int i10 = 0; i10 < iM90100P; i10++) {
            jArr[i10] = iM73374q == 1 ? c18615i0.m90103S() : c18615i0.m90098N();
            jArr2[i10] = iM73374q == 1 ? c18615i0.m90089E() : c18615i0.m90132u();
            if (c18615i0.m90092H() != 1) {
                C16412h0.m82600a("Unsupported media rate.");
                return null;
            }
            c18615i0.m90114b0(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX INFO: renamed from: n */
    public static c m73371n(C18615i0 c18615i0, int i10) {
        c18615i0.m90112a0(i10 + 12);
        c18615i0.m90114b0(1);
        m73372o(c18615i0);
        c18615i0.m90114b0(2);
        int iM90096L = c18615i0.m90096L();
        if ((iM90096L & 128) != 0) {
            c18615i0.m90114b0(2);
        }
        if ((iM90096L & 64) != 0) {
            c18615i0.m90114b0(c18615i0.m90096L());
        }
        if ((iM90096L & 32) != 0) {
            c18615i0.m90114b0(2);
        }
        c18615i0.m90114b0(1);
        m73372o(c18615i0);
        String strM85618g = C17549a0.m85618g(c18615i0.m90096L());
        if ("audio/mpeg".equals(strM85618g) || "audio/vnd.dts".equals(strM85618g) || "audio/vnd.dts.hd".equals(strM85618g)) {
            return new c(strM85618g, null, -1L, -1L);
        }
        c18615i0.m90114b0(4);
        long jM90098N = c18615i0.m90098N();
        long jM90098N2 = c18615i0.m90098N();
        c18615i0.m90114b0(1);
        int iM73372o = m73372o(c18615i0);
        long j10 = jM90098N2;
        byte[] bArr = new byte[iM73372o];
        c18615i0.m90128q(bArr, 0, iM73372o);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new c(strM85618g, bArr, j10, jM90098N > 0 ? jM90098N : -1L);
    }

    /* JADX INFO: renamed from: o */
    public static int m73372o(C18615i0 c18615i0) {
        int iM90096L = c18615i0.m90096L();
        int i10 = iM90096L & 127;
        while ((iM90096L & 128) == 128) {
            iM90096L = c18615i0.m90096L();
            i10 = (i10 << 7) | (iM90096L & 127);
        }
        return i10;
    }

    /* JADX INFO: renamed from: p */
    public static int m73373p(int i10) {
        return i10 & 16777215;
    }

    /* JADX INFO: renamed from: q */
    public static int m73374q(int i10) {
        return (i10 >> 24) & 255;
    }

    /* JADX INFO: renamed from: r */
    public static int m73375r(C18615i0 c18615i0) {
        c18615i0.m90112a0(16);
        return c18615i0.m90132u();
    }

    /* JADX INFO: renamed from: s */
    public static C17593z m73376s(C18615i0 c18615i0, int i10) {
        c18615i0.m90114b0(8);
        ArrayList arrayList = new ArrayList();
        while (c18615i0.m90120g() < i10) {
            C17593z.a aVarM73471d = C13836j.m73471d(c18615i0);
            if (aVarM73471d != null) {
                arrayList.add(aVarM73471d);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C17593z(arrayList);
    }

    /* JADX INFO: renamed from: t */
    public static e m73377t(C18615i0 c18615i0) {
        long j10;
        c18615i0.m90112a0(8);
        int iM73374q = m73374q(c18615i0.m90132u());
        c18615i0.m90114b0(iM73374q == 0 ? 8 : 16);
        long jM90098N = c18615i0.m90098N();
        int iM90120g = c18615i0.m90120g();
        int i10 = iM73374q == 0 ? 4 : 8;
        int i11 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i11 >= i10) {
                c18615i0.m90114b0(i10);
                break;
            }
            if (c18615i0.m90119f()[iM90120g + i11] != -1) {
                long jM90098N2 = iM73374q == 0 ? c18615i0.m90098N() : c18615i0.m90103S();
                if (jM90098N2 == 0) {
                    break;
                }
                long jM90393V0 = C18643w0.m90393V0(jM90098N2, 1000000L, jM90098N);
                jM90098N = jM90098N;
                j10 = jM90393V0;
                break;
            }
            i11++;
        }
        return new e(jM90098N, j10, m73362e(c18615i0.m90104T()));
    }

    /* JADX INFO: renamed from: u */
    public static C17593z m73378u(AbstractC18946d.b bVar) {
        AbstractC18946d.c cVarM92056e = bVar.m92056e(1751411826);
        AbstractC18946d.c cVarM92056e2 = bVar.m92056e(1801812339);
        AbstractC18946d.c cVarM92056e3 = bVar.m92056e(1768715124);
        if (cVarM92056e == null || cVarM92056e2 == null || cVarM92056e3 == null || m73375r(cVarM92056e.f96216b) != 1835299937) {
            return null;
        }
        C18615i0 c18615i0 = cVarM92056e2.f96216b;
        c18615i0.m90112a0(12);
        int iM90132u = c18615i0.m90132u();
        String[] strArr = new String[iM90132u];
        for (int i10 = 0; i10 < iM90132u; i10++) {
            int iM90132u2 = c18615i0.m90132u();
            c18615i0.m90114b0(4);
            strArr[i10] = c18615i0.m90093I(iM90132u2 - 8);
        }
        C18615i0 c18615i1 = cVarM92056e3.f96216b;
        c18615i1.m90112a0(8);
        ArrayList arrayList = new ArrayList();
        while (c18615i1.m90111a() > 8) {
            int iM90120g = c18615i1.m90120g();
            int iM90132u3 = c18615i1.m90132u();
            int iM90132u4 = c18615i1.m90132u() - 1;
            if (iM90132u4 < 0 || iM90132u4 >= iM90132u) {
                C18642w.m90344i("BoxParsers", "Skipped metadata with unknown key index: " + iM90132u4);
            } else {
                C18944b c18944bM73476i = C13836j.m73476i(c18615i1, iM90120g + iM90132u3, strArr[iM90132u4]);
                if (c18944bM73476i != null) {
                    arrayList.add(c18944bM73476i);
                }
            }
            c18615i1.m90112a0(iM90120g + iM90132u3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C17593z(arrayList);
    }

    /* JADX INFO: renamed from: v */
    public static void m73379v(C18615i0 c18615i0, int i10, int i11, int i12, h hVar) {
        c18615i0.m90112a0(i11 + 16);
        if (i10 == 1835365492) {
            c18615i0.m90090F();
            String strM90090F = c18615i0.m90090F();
            if (strM90090F != null) {
                hVar.f76839b = new C1072a.b().m5473i0(i12).m5489y0(strM90090F).m5454P();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static C18948f m73380w(C18615i0 c18615i0) {
        long jM90089E;
        long jM90089E2;
        c18615i0.m90112a0(8);
        if (m73374q(c18615i0.m90132u()) == 0) {
            jM90089E = c18615i0.m90098N();
            jM90089E2 = c18615i0.m90098N();
        } else {
            jM90089E = c18615i0.m90089E();
            jM90089E2 = c18615i0.m90089E();
        }
        return new C18948f(jM90089E, jM90089E2, c18615i0.m90098N());
    }

    /* JADX INFO: renamed from: x */
    public static float m73381x(C18615i0 c18615i0, int i10) {
        c18615i0.m90112a0(i10 + 8);
        return c18615i0.m90100P() / c18615i0.m90100P();
    }

    /* JADX INFO: renamed from: y */
    public static byte[] m73382y(C18615i0 c18615i0, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            c18615i0.m90112a0(i12);
            int iM90132u = c18615i0.m90132u();
            if (c18615i0.m90132u() == 1886547818) {
                return Arrays.copyOfRange(c18615i0.m90119f(), i12, iM90132u + i12);
            }
            i12 += iM90132u;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static Pair<Integer, C13847u> m73383z(C18615i0 c18615i0, int i10, int i11) throws C17555d0 {
        Pair<Integer, C13847u> pairM73369l;
        int iM90120g = c18615i0.m90120g();
        while (iM90120g - i10 < i11) {
            c18615i0.m90112a0(iM90120g);
            int iM90132u = c18615i0.m90132u();
            C15895s.m81294a(iM90132u > 0, "childAtomSize must be positive");
            if (c18615i0.m90132u() == 1936289382 && (pairM73369l = m73369l(c18615i0, iM90120g, iM90132u)) != null) {
                return pairM73369l;
            }
            iM90120g += iM90132u;
        }
        return null;
    }
}

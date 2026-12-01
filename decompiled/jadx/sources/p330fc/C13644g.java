package p330fc;

import android.util.Pair;
import android.util.SparseArray;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import mc.C15951b;
import p416jg.InterfaceC14884g;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15715x;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19288c;
import p754yb.C20582b;
import p754yb.C20584c;
import p754yb.C20600s;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: fc.g */
/* JADX INFO: loaded from: classes3.dex */
public class C13644g implements InterfaceC20589h {

    /* JADX INFO: renamed from: I */
    public static final InterfaceC20594m f76236I = new InterfaceC20594m() { // from class: fc.e
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C13644g.m72771b();
        }
    };

    /* JADX INFO: renamed from: J */
    public static final byte[] f76237J = {CommandCode.COMMAND_TEST_LOED, 57, 79, CommandCode.COMMAND_GET_CONTACTS, 90, -101, 79, 20, CommandCode.COMMAND_TEST_LOED, 68, 108, CommandCode.COMMAND_GET_NOTIFY_TYPE, 124, 100, CommandCode.COMMAND_CON_INTERPRETATION, -12};

    /* JADX INFO: renamed from: K */
    public static final C18822o1 f76238K = new C18822o1.b().m91474e0("application/x-emsg").m91448E();

    /* JADX INFO: renamed from: A */
    public int f76239A;

    /* JADX INFO: renamed from: B */
    public int f76240B;

    /* JADX INFO: renamed from: C */
    public int f76241C;

    /* JADX INFO: renamed from: D */
    public boolean f76242D;

    /* JADX INFO: renamed from: E */
    public InterfaceC20591j f76243E;

    /* JADX INFO: renamed from: F */
    public InterfaceC20606y[] f76244F;

    /* JADX INFO: renamed from: G */
    public InterfaceC20606y[] f76245G;

    /* JADX INFO: renamed from: H */
    public boolean f76246H;

    /* JADX INFO: renamed from: a */
    public final int f76247a;

    /* JADX INFO: renamed from: b */
    public final C13652o f76248b;

    /* JADX INFO: renamed from: c */
    public final List<C18822o1> f76249c;

    /* JADX INFO: renamed from: d */
    public final SparseArray<b> f76250d;

    /* JADX INFO: renamed from: e */
    public final C15681b0 f76251e;

    /* JADX INFO: renamed from: f */
    public final C15681b0 f76252f;

    /* JADX INFO: renamed from: g */
    public final C15681b0 f76253g;

    /* JADX INFO: renamed from: h */
    public final byte[] f76254h;

    /* JADX INFO: renamed from: i */
    public final C15681b0 f76255i;

    /* JADX INFO: renamed from: j */
    public final C15697j0 f76256j;

    /* JADX INFO: renamed from: k */
    public final C15951b f76257k;

    /* JADX INFO: renamed from: l */
    public final C15681b0 f76258l;

    /* JADX INFO: renamed from: m */
    public final ArrayDeque<AbstractC13638a.a> f76259m;

    /* JADX INFO: renamed from: n */
    public final ArrayDeque<a> f76260n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC20606y f76261o;

    /* JADX INFO: renamed from: p */
    public int f76262p;

    /* JADX INFO: renamed from: q */
    public int f76263q;

    /* JADX INFO: renamed from: r */
    public long f76264r;

    /* JADX INFO: renamed from: s */
    public int f76265s;

    /* JADX INFO: renamed from: t */
    public C15681b0 f76266t;

    /* JADX INFO: renamed from: u */
    public long f76267u;

    /* JADX INFO: renamed from: v */
    public int f76268v;

    /* JADX INFO: renamed from: w */
    public long f76269w;

    /* JADX INFO: renamed from: x */
    public long f76270x;

    /* JADX INFO: renamed from: y */
    public long f76271y;

    /* JADX INFO: renamed from: z */
    public b f76272z;

    /* JADX INFO: renamed from: fc.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f76273a;

        /* JADX INFO: renamed from: b */
        public final boolean f76274b;

        /* JADX INFO: renamed from: c */
        public final int f76275c;

        public a(long j10, boolean z10, int i10) {
            this.f76273a = j10;
            this.f76274b = z10;
            this.f76275c = i10;
        }
    }

    /* JADX INFO: renamed from: fc.g$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20606y f76276a;

        /* JADX INFO: renamed from: d */
        public C13655r f76279d;

        /* JADX INFO: renamed from: e */
        public C13640c f76280e;

        /* JADX INFO: renamed from: f */
        public int f76281f;

        /* JADX INFO: renamed from: g */
        public int f76282g;

        /* JADX INFO: renamed from: h */
        public int f76283h;

        /* JADX INFO: renamed from: i */
        public int f76284i;

        /* JADX INFO: renamed from: l */
        public boolean f76287l;

        /* JADX INFO: renamed from: b */
        public final C13654q f76277b = new C13654q();

        /* JADX INFO: renamed from: c */
        public final C15681b0 f76278c = new C15681b0();

        /* JADX INFO: renamed from: j */
        public final C15681b0 f76285j = new C15681b0(1);

        /* JADX INFO: renamed from: k */
        public final C15681b0 f76286k = new C15681b0();

        public b(InterfaceC20606y interfaceC20606y, C13655r c13655r, C13640c c13640c) {
            this.f76276a = interfaceC20606y;
            this.f76279d = c13655r;
            this.f76280e = c13640c;
            m72805j(c13655r, c13640c);
        }

        /* JADX INFO: renamed from: c */
        public int m72798c() {
            int i10;
            if (this.f76287l) {
                i10 = this.f76277b.f76357k[this.f76281f] ? 1 : 0;
            } else {
                i10 = this.f76279d.f76371g[this.f76281f];
            }
            return m72802g() != null ? i10 | MemoryConstants.f12967GB : i10;
        }

        /* JADX INFO: renamed from: d */
        public long m72799d() {
            return !this.f76287l ? this.f76279d.f76367c[this.f76281f] : this.f76277b.f76353g[this.f76283h];
        }

        /* JADX INFO: renamed from: e */
        public long m72800e() {
            return !this.f76287l ? this.f76279d.f76370f[this.f76281f] : this.f76277b.m72868c(this.f76281f);
        }

        /* JADX INFO: renamed from: f */
        public int m72801f() {
            return !this.f76287l ? this.f76279d.f76368d[this.f76281f] : this.f76277b.f76355i[this.f76281f];
        }

        /* JADX INFO: renamed from: g */
        public C13653p m72802g() {
            if (!this.f76287l) {
                return null;
            }
            int i10 = ((C13640c) C15703m0.m80634j(this.f76277b.f76347a)).f76225a;
            C13653p c13653pM72864a = this.f76277b.f76360n;
            if (c13653pM72864a == null) {
                c13653pM72864a = this.f76279d.f76365a.m72864a(i10);
            }
            if (c13653pM72864a == null || !c13653pM72864a.f76342a) {
                return null;
            }
            return c13653pM72864a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m72803h() {
            this.f76281f++;
            if (!this.f76287l) {
                return false;
            }
            int i10 = this.f76282g + 1;
            this.f76282g = i10;
            int[] iArr = this.f76277b.f76354h;
            int i11 = this.f76283h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f76283h = i11 + 1;
            this.f76282g = 0;
            return false;
        }

        /* JADX INFO: renamed from: i */
        public int m72804i(int i10, int i11) {
            C15681b0 c15681b0;
            C13653p c13653pM72802g = m72802g();
            if (c13653pM72802g == null) {
                return 0;
            }
            int length = c13653pM72802g.f76345d;
            if (length != 0) {
                c15681b0 = this.f76277b.f76361o;
            } else {
                byte[] bArr = (byte[]) C15703m0.m80634j(c13653pM72802g.f76346e);
                this.f76286k.m80432N(bArr, bArr.length);
                C15681b0 c15681b1 = this.f76286k;
                length = bArr.length;
                c15681b0 = c15681b1;
            }
            boolean zM72872g = this.f76277b.m72872g(this.f76281f);
            boolean z10 = zM72872g || i11 != 0;
            this.f76285j.m80439d()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f76285j.m80434P(0);
            this.f76276a.mo88148d(this.f76285j, 1, 1);
            this.f76276a.mo88148d(c15681b0, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zM72872g) {
                this.f76278c.m80430L(8);
                byte[] bArrM80439d = this.f76278c.m80439d();
                bArrM80439d[0] = 0;
                bArrM80439d[1] = 1;
                bArrM80439d[2] = (byte) ((i11 >> 8) & 255);
                bArrM80439d[3] = (byte) (i11 & 255);
                bArrM80439d[4] = (byte) ((i10 >> 24) & 255);
                bArrM80439d[5] = (byte) ((i10 >> 16) & 255);
                bArrM80439d[6] = (byte) ((i10 >> 8) & 255);
                bArrM80439d[7] = (byte) (i10 & 255);
                this.f76276a.mo88148d(this.f76278c, 8, 1);
                return length + 9;
            }
            C15681b0 c15681b2 = this.f76277b.f76361o;
            int iM80428J = c15681b2.m80428J();
            c15681b2.m80435Q(-2);
            int i12 = (iM80428J * 6) + 2;
            if (i11 != 0) {
                this.f76278c.m80430L(i12);
                byte[] bArrM80439d2 = this.f76278c.m80439d();
                c15681b2.m80445j(bArrM80439d2, 0, i12);
                int i13 = (((bArrM80439d2[2] & 255) << 8) | (bArrM80439d2[3] & 255)) + i11;
                bArrM80439d2[2] = (byte) ((i13 >> 8) & 255);
                bArrM80439d2[3] = (byte) (i13 & 255);
                c15681b2 = this.f76278c;
            }
            this.f76276a.mo88148d(c15681b2, i12, 1);
            return length + 1 + i12;
        }

        /* JADX INFO: renamed from: j */
        public void m72805j(C13655r c13655r, C13640c c13640c) {
            this.f76279d = c13655r;
            this.f76280e = c13640c;
            this.f76276a.mo88149e(c13655r.f76365a.f76336f);
            m72806k();
        }

        /* JADX INFO: renamed from: k */
        public void m72806k() {
            this.f76277b.m72871f();
            this.f76281f = 0;
            this.f76283h = 0;
            this.f76282g = 0;
            this.f76284i = 0;
            this.f76287l = false;
        }

        /* JADX INFO: renamed from: l */
        public void m72807l(long j10) {
            int i10 = this.f76281f;
            while (true) {
                C13654q c13654q = this.f76277b;
                if (i10 >= c13654q.f76352f || c13654q.m72868c(i10) >= j10) {
                    return;
                }
                if (this.f76277b.f76357k[i10]) {
                    this.f76284i = i10;
                }
                i10++;
            }
        }

        /* JADX INFO: renamed from: m */
        public void m72808m() {
            C13653p c13653pM72802g = m72802g();
            if (c13653pM72802g == null) {
                return;
            }
            C15681b0 c15681b0 = this.f76277b.f76361o;
            int i10 = c13653pM72802g.f76345d;
            if (i10 != 0) {
                c15681b0.m80435Q(i10);
            }
            if (this.f76277b.m72872g(this.f76281f)) {
                c15681b0.m80435Q(c15681b0.m80428J() * 6);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m72809n(DrmInitData drmInitData) {
            C13653p c13653pM72864a = this.f76279d.f76365a.m72864a(((C13640c) C15703m0.m80634j(this.f76277b.f76347a)).f76225a);
            this.f76276a.mo88149e(this.f76279d.f76365a.f76336f.m91414b().m91456M(drmInitData.copyWithSchemeType(c13653pM72864a != null ? c13653pM72864a.f76343b : null)).m91448E());
        }
    }

    public C13644g(int i10, C15697j0 c15697j0, C13652o c13652o, List<C18822o1> list, InterfaceC20606y interfaceC20606y) {
        this.f76247a = i10;
        this.f76256j = c15697j0;
        this.f76248b = c13652o;
        this.f76249c = Collections.unmodifiableList(list);
        this.f76261o = interfaceC20606y;
        this.f76257k = new C15951b();
        this.f76258l = new C15681b0(16);
        this.f76251e = new C15681b0(C15715x.f83880a);
        this.f76252f = new C15681b0(5);
        this.f76253g = new C15681b0();
        byte[] bArr = new byte[16];
        this.f76254h = bArr;
        this.f76255i = new C15681b0(bArr);
        this.f76259m = new ArrayDeque<>();
        this.f76260n = new ArrayDeque<>();
        this.f76250d = new SparseArray<>();
        this.f76270x = -9223372036854775807L;
        this.f76269w = -9223372036854775807L;
        this.f76271y = -9223372036854775807L;
        this.f76243E = InterfaceC20591j.f101340n1;
        this.f76244F = new InterfaceC20606y[0];
        this.f76245G = new InterfaceC20606y[0];
    }

    /* JADX INFO: renamed from: A */
    public static long m72760A(C15681b0 c15681b0) {
        c15681b0.m80434P(8);
        return AbstractC13638a.m72717c(c15681b0.m80449n()) == 1 ? c15681b0.m80427I() : c15681b0.m80424F();
    }

    /* JADX INFO: renamed from: B */
    public static b m72761B(C15681b0 c15681b0, SparseArray<b> sparseArray, boolean z10) {
        c15681b0.m80434P(8);
        int iM72716b = AbstractC13638a.m72716b(c15681b0.m80449n());
        b bVarValueAt = z10 ? sparseArray.valueAt(0) : sparseArray.get(c15681b0.m80449n());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iM72716b & 1) != 0) {
            long jM80427I = c15681b0.m80427I();
            C13654q c13654q = bVarValueAt.f76277b;
            c13654q.f76349c = jM80427I;
            c13654q.f76350d = jM80427I;
        }
        C13640c c13640c = bVarValueAt.f76280e;
        bVarValueAt.f76277b.f76347a = new C13640c((iM72716b & 2) != 0 ? c15681b0.m80449n() - 1 : c13640c.f76225a, (iM72716b & 8) != 0 ? c15681b0.m80449n() : c13640c.f76226b, (iM72716b & 16) != 0 ? c15681b0.m80449n() : c13640c.f76227c, (iM72716b & 32) != 0 ? c15681b0.m80449n() : c13640c.f76228d);
        return bVarValueAt;
    }

    /* JADX INFO: renamed from: C */
    public static void m72762C(AbstractC13638a.a aVar, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws C18798j2 {
        b bVarM72761B = m72761B(((AbstractC13638a.b) C15678a.m80393e(aVar.m72721g(1952868452))).f76199b, sparseArray, z10);
        if (bVarM72761B == null) {
            return;
        }
        C13654q c13654q = bVarM72761B.f76277b;
        long j10 = c13654q.f76363q;
        boolean z11 = c13654q.f76364r;
        bVarM72761B.m72806k();
        bVarM72761B.f76287l = true;
        AbstractC13638a.b bVarM72721g = aVar.m72721g(1952867444);
        if (bVarM72721g == null || (i10 & 2) != 0) {
            c13654q.f76363q = j10;
            c13654q.f76364r = z11;
        } else {
            c13654q.f76363q = m72760A(bVarM72721g.f76199b);
            c13654q.f76364r = true;
        }
        m72765F(aVar, bVarM72761B, i10);
        C13653p c13653pM72864a = bVarM72761B.f76279d.f76365a.m72864a(((C13640c) C15678a.m80393e(c13654q.f76347a)).f76225a);
        AbstractC13638a.b bVarM72721g2 = aVar.m72721g(1935763834);
        if (bVarM72721g2 != null) {
            m72779v((C13653p) C15678a.m80393e(c13653pM72864a), bVarM72721g2.f76199b, c13654q);
        }
        AbstractC13638a.b bVarM72721g3 = aVar.m72721g(1935763823);
        if (bVarM72721g3 != null) {
            m72778u(bVarM72721g3.f76199b, c13654q);
        }
        AbstractC13638a.b bVarM72721g4 = aVar.m72721g(1936027235);
        if (bVarM72721g4 != null) {
            m72782y(bVarM72721g4.f76199b, c13654q);
        }
        m72780w(aVar, c13653pM72864a != null ? c13653pM72864a.f76343b : null, c13654q);
        int size = aVar.f76197c.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC13638a.b bVar = aVar.f76197c.get(i11);
            if (bVar.f76195a == 1970628964) {
                m72766G(bVar.f76199b, c13654q, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static Pair<Integer, C13640c> m72763D(C15681b0 c15681b0) {
        c15681b0.m80434P(12);
        return Pair.create(Integer.valueOf(c15681b0.m80449n()), new C13640c(c15681b0.m80449n() - 1, c15681b0.m80449n(), c15681b0.m80449n(), c15681b0.m80449n()));
    }

    /* JADX INFO: renamed from: E */
    public static int m72764E(b bVar, int i10, int i11, C15681b0 c15681b0, int i12) throws C18798j2 {
        int iM80449n;
        c15681b0.m80434P(8);
        int iM72716b = AbstractC13638a.m72716b(c15681b0.m80449n());
        C13652o c13652o = bVar.f76279d.f76365a;
        C13654q c13654q = bVar.f76277b;
        C13640c c13640c = (C13640c) C15703m0.m80634j(c13654q.f76347a);
        c13654q.f76354h[i10] = c15681b0.m80426H();
        long[] jArr = c13654q.f76353g;
        long j10 = c13654q.f76349c;
        jArr[i10] = j10;
        if ((iM72716b & 1) != 0) {
            jArr[i10] = j10 + ((long) c15681b0.m80449n());
        }
        boolean z10 = (iM72716b & 4) != 0;
        int iM80449n2 = c13640c.f76228d;
        if (z10) {
            iM80449n2 = c15681b0.m80449n();
        }
        boolean z11 = (iM72716b & 256) != 0;
        boolean z12 = (iM72716b & 512) != 0;
        boolean z13 = (iM72716b & 1024) != 0;
        boolean z14 = (iM72716b & 2048) != 0;
        long[] jArr2 = c13652o.f76338h;
        long j11 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j11 = ((long[]) C15703m0.m80634j(c13652o.f76339i))[0];
        }
        int[] iArr = c13654q.f76355i;
        long[] jArr3 = c13654q.f76356j;
        boolean[] zArr = c13654q.f76357k;
        boolean z15 = z14;
        boolean z16 = c13652o.f76332b == 2 && (i11 & 1) != 0;
        int i13 = i12 + c13654q.f76354h[i10];
        boolean z17 = z10;
        long j12 = c13652o.f76333c;
        long j13 = c13654q.f76363q;
        int i14 = i12;
        while (i14 < i13) {
            int iM72772c = m72772c(z11 ? c15681b0.m80449n() : c13640c.f76226b);
            int iM72772c2 = m72772c(z12 ? c15681b0.m80449n() : c13640c.f76227c);
            if (z13) {
                iM80449n = c15681b0.m80449n();
            } else {
                iM80449n = (i14 == 0 && z17) ? iM80449n2 : c13640c.f76228d;
            }
            int i15 = i14;
            long jM80582D0 = C15703m0.m80582D0((((long) (z15 ? c15681b0.m80449n() : 0)) + j13) - j11, 1000000L, j12);
            jArr3[i15] = jM80582D0;
            if (!c13654q.f76364r) {
                jArr3[i15] = jM80582D0 + bVar.f76279d.f76372h;
            }
            iArr[i15] = iM72772c2;
            zArr[i15] = ((iM80449n >> 16) & 1) == 0 && (!z16 || i15 == 0);
            j13 += (long) iM72772c;
            i14 = i15 + 1;
            i13 = i13;
            z16 = z16;
        }
        int i16 = i13;
        c13654q.f76363q = j13;
        return i16;
    }

    /* JADX INFO: renamed from: F */
    public static void m72765F(AbstractC13638a.a aVar, b bVar, int i10) throws C18798j2 {
        List<AbstractC13638a.b> list = aVar.f76197c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            AbstractC13638a.b bVar2 = list.get(i13);
            if (bVar2.f76195a == 1953658222) {
                C15681b0 c15681b0 = bVar2.f76199b;
                c15681b0.m80434P(12);
                int iM80426H = c15681b0.m80426H();
                if (iM80426H > 0) {
                    i12 += iM80426H;
                    i11++;
                }
            }
        }
        bVar.f76283h = 0;
        bVar.f76282g = 0;
        bVar.f76281f = 0;
        bVar.f76277b.m72870e(i11, i12);
        int i14 = 0;
        int iM72764E = 0;
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC13638a.b bVar3 = list.get(i15);
            if (bVar3.f76195a == 1953658222) {
                iM72764E = m72764E(bVar, i14, i10, bVar3.f76199b, iM72764E);
                i14++;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m72766G(C15681b0 c15681b0, C13654q c13654q, byte[] bArr) throws C18798j2 {
        c15681b0.m80434P(8);
        c15681b0.m80445j(bArr, 0, 16);
        if (Arrays.equals(bArr, f76237J)) {
            m72781x(c15681b0, 16, c13654q);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m72767H(long j10) throws C18798j2 {
        while (!this.f76259m.isEmpty() && this.f76259m.peek().f76196b == j10) {
            m72790m(this.f76259m.pop());
        }
        m72773d();
    }

    /* JADX INFO: renamed from: I */
    private boolean m72768I(InterfaceC20590i interfaceC20590i) throws IOException {
        if (this.f76265s == 0) {
            if (!interfaceC20590i.mo97091e(this.f76258l.m80439d(), 0, 8, true)) {
                return false;
            }
            this.f76265s = 8;
            this.f76258l.m80434P(0);
            this.f76264r = this.f76258l.m80424F();
            this.f76263q = this.f76258l.m80449n();
        }
        long j10 = this.f76264r;
        if (j10 == 1) {
            interfaceC20590i.readFully(this.f76258l.m80439d(), 8, 8);
            this.f76265s += 8;
            this.f76264r = this.f76258l.m80427I();
        } else if (j10 == 0) {
            long length = interfaceC20590i.getLength();
            if (length == -1 && !this.f76259m.isEmpty()) {
                length = this.f76259m.peek().f76196b;
            }
            if (length != -1) {
                this.f76264r = (length - interfaceC20590i.getPosition()) + ((long) this.f76265s);
            }
        }
        if (this.f76264r < this.f76265s) {
            throw C18798j2.m91186c("Atom size less than header length (unsupported).");
        }
        long position = interfaceC20590i.getPosition() - ((long) this.f76265s);
        int i10 = this.f76263q;
        if ((i10 == 1836019558 || i10 == 1835295092) && !this.f76246H) {
            this.f76243E.mo9216u(new InterfaceC20604w.b(this.f76270x, position));
            this.f76246H = true;
        }
        if (this.f76263q == 1836019558) {
            int size = this.f76250d.size();
            for (int i11 = 0; i11 < size; i11++) {
                C13654q c13654q = this.f76250d.valueAt(i11).f76277b;
                c13654q.f76348b = position;
                c13654q.f76350d = position;
                c13654q.f76349c = position;
            }
        }
        int i12 = this.f76263q;
        if (i12 == 1835295092) {
            this.f76272z = null;
            this.f76267u = position + this.f76264r;
            this.f76262p = 2;
            return true;
        }
        if (m72769M(i12)) {
            long position2 = (interfaceC20590i.getPosition() + this.f76264r) - 8;
            this.f76259m.push(new AbstractC13638a.a(this.f76263q, position2));
            if (this.f76264r == this.f76265s) {
                m72767H(position2);
            } else {
                m72773d();
            }
        } else if (m72770N(this.f76263q)) {
            if (this.f76265s != 8) {
                throw C18798j2.m91186c("Leaf atom defines extended atom size (unsupported).");
            }
            long j11 = this.f76264r;
            if (j11 > 2147483647L) {
                throw C18798j2.m91186c("Leaf atom with length > 2147483647 (unsupported).");
            }
            C15681b0 c15681b0 = new C15681b0((int) j11);
            System.arraycopy(this.f76258l.m80439d(), 0, c15681b0.m80439d(), 0, 8);
            this.f76266t = c15681b0;
            this.f76262p = 1;
        } else {
            if (this.f76264r > 2147483647L) {
                throw C18798j2.m91186c("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f76266t = null;
            this.f76262p = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: M */
    private static boolean m72769M(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    /* JADX INFO: renamed from: N */
    private static boolean m72770N(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m72771b() {
        return new InterfaceC20589h[]{new C13644g()};
    }

    /* JADX INFO: renamed from: c */
    public static int m72772c(int i10) throws C18798j2 {
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Unexpected negative value: ");
        sb2.append(i10);
        throw C18798j2.m91184a(sb2.toString(), null);
    }

    /* JADX INFO: renamed from: d */
    private void m72773d() {
        this.f76262p = 0;
        this.f76265s = 0;
    }

    /* JADX INFO: renamed from: f */
    public static DrmInitData m72774f(List<AbstractC13638a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC13638a.b bVar = list.get(i10);
            if (bVar.f76195a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM80439d = bVar.f76199b.m80439d();
                UUID uuidM72848f = C13649l.m72848f(bArrM80439d);
                if (uuidM72848f == null) {
                    C15710s.m80717i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidM72848f, "video/mp4", bArrM80439d));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* JADX INFO: renamed from: j */
    public static b m72775j(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVarValueAt = sparseArray.valueAt(i10);
            if ((bVarValueAt.f76287l || bVarValueAt.f76281f != bVarValueAt.f76279d.f76366b) && (!bVarValueAt.f76287l || bVarValueAt.f76283h != bVarValueAt.f76277b.f76351e)) {
                long jM72799d = bVarValueAt.m72799d();
                if (jM72799d < j10) {
                    bVar = bVarValueAt;
                    j10 = jM72799d;
                }
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: s */
    public static long m72776s(C15681b0 c15681b0) {
        c15681b0.m80434P(8);
        return AbstractC13638a.m72717c(c15681b0.m80449n()) == 0 ? c15681b0.m80424F() : c15681b0.m80427I();
    }

    /* JADX INFO: renamed from: t */
    public static void m72777t(AbstractC13638a.a aVar, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws C18798j2 {
        int size = aVar.f76198d.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC13638a.a aVar2 = aVar.f76198d.get(i11);
            if (aVar2.f76195a == 1953653094) {
                m72762C(aVar2, sparseArray, z10, i10, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m72778u(C15681b0 c15681b0, C13654q c13654q) throws C18798j2 {
        c15681b0.m80434P(8);
        int iM80449n = c15681b0.m80449n();
        if ((AbstractC13638a.m72716b(iM80449n) & 1) == 1) {
            c15681b0.m80435Q(8);
        }
        int iM80426H = c15681b0.m80426H();
        if (iM80426H == 1) {
            c13654q.f76350d += AbstractC13638a.m72717c(iM80449n) == 0 ? c15681b0.m80424F() : c15681b0.m80427I();
        } else {
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Unexpected saio entry count: ");
            sb2.append(iM80426H);
            throw C18798j2.m91184a(sb2.toString(), null);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m72779v(C13653p c13653p, C15681b0 c15681b0, C13654q c13654q) throws C18798j2 {
        int i10;
        int i11 = c13653p.f76345d;
        c15681b0.m80434P(8);
        if ((AbstractC13638a.m72716b(c15681b0.m80449n()) & 1) == 1) {
            c15681b0.m80435Q(8);
        }
        int iM80422D = c15681b0.m80422D();
        int iM80426H = c15681b0.m80426H();
        int i12 = c13654q.f76352f;
        if (iM80426H > i12) {
            StringBuilder sb2 = new StringBuilder(78);
            sb2.append("Saiz sample count ");
            sb2.append(iM80426H);
            sb2.append(" is greater than fragment sample count");
            sb2.append(i12);
            throw C18798j2.m91184a(sb2.toString(), null);
        }
        if (iM80422D == 0) {
            boolean[] zArr = c13654q.f76359m;
            i10 = 0;
            for (int i13 = 0; i13 < iM80426H; i13++) {
                int iM80422D2 = c15681b0.m80422D();
                i10 += iM80422D2;
                zArr[i13] = iM80422D2 > i11;
            }
        } else {
            i10 = iM80422D * iM80426H;
            Arrays.fill(c13654q.f76359m, 0, iM80426H, iM80422D > i11);
        }
        Arrays.fill(c13654q.f76359m, iM80426H, c13654q.f76352f, false);
        if (i10 > 0) {
            c13654q.m72869d(i10);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m72780w(AbstractC13638a.a aVar, String str, C13654q c13654q) throws C18798j2 {
        byte[] bArr = null;
        C15681b0 c15681b0 = null;
        C15681b0 c15681b1 = null;
        for (int i10 = 0; i10 < aVar.f76197c.size(); i10++) {
            AbstractC13638a.b bVar = aVar.f76197c.get(i10);
            C15681b0 c15681b2 = bVar.f76199b;
            int i11 = bVar.f76195a;
            if (i11 == 1935828848) {
                c15681b2.m80434P(12);
                if (c15681b2.m80449n() == 1936025959) {
                    c15681b0 = c15681b2;
                }
            } else if (i11 == 1936158820) {
                c15681b2.m80434P(12);
                if (c15681b2.m80449n() == 1936025959) {
                    c15681b1 = c15681b2;
                }
            }
        }
        if (c15681b0 == null || c15681b1 == null) {
            return;
        }
        c15681b0.m80434P(8);
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        c15681b0.m80435Q(4);
        if (iM72717c == 1) {
            c15681b0.m80435Q(4);
        }
        if (c15681b0.m80449n() != 1) {
            throw C18798j2.m91186c("Entry count in sbgp != 1 (unsupported).");
        }
        c15681b1.m80434P(8);
        int iM72717c2 = AbstractC13638a.m72717c(c15681b1.m80449n());
        c15681b1.m80435Q(4);
        if (iM72717c2 == 1) {
            if (c15681b1.m80424F() == 0) {
                throw C18798j2.m91186c("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM72717c2 >= 2) {
            c15681b1.m80435Q(4);
        }
        if (c15681b1.m80424F() != 1) {
            throw C18798j2.m91186c("Entry count in sgpd != 1 (unsupported).");
        }
        c15681b1.m80435Q(1);
        int iM80422D = c15681b1.m80422D();
        int i12 = (iM80422D & 240) >> 4;
        int i13 = iM80422D & 15;
        boolean z10 = c15681b1.m80422D() == 1;
        if (z10) {
            int iM80422D2 = c15681b1.m80422D();
            byte[] bArr2 = new byte[16];
            c15681b1.m80445j(bArr2, 0, 16);
            if (iM80422D2 == 0) {
                int iM80422D3 = c15681b1.m80422D();
                bArr = new byte[iM80422D3];
                c15681b1.m80445j(bArr, 0, iM80422D3);
            }
            c13654q.f76358l = true;
            c13654q.f76360n = new C13653p(z10, str, iM80422D2, bArr2, i12, i13, bArr);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m72781x(C15681b0 c15681b0, int i10, C13654q c13654q) throws C18798j2 {
        c15681b0.m80434P(i10 + 8);
        int iM72716b = AbstractC13638a.m72716b(c15681b0.m80449n());
        if ((iM72716b & 1) != 0) {
            throw C18798j2.m91186c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iM72716b & 2) != 0;
        int iM80426H = c15681b0.m80426H();
        if (iM80426H == 0) {
            Arrays.fill(c13654q.f76359m, 0, c13654q.f76352f, false);
            return;
        }
        int i11 = c13654q.f76352f;
        if (iM80426H == i11) {
            Arrays.fill(c13654q.f76359m, 0, iM80426H, z10);
            c13654q.m72869d(c15681b0.m80436a());
            c13654q.m72866a(c15681b0);
        } else {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Senc sample count ");
            sb2.append(iM80426H);
            sb2.append(" is different from fragment sample count");
            sb2.append(i11);
            throw C18798j2.m91184a(sb2.toString(), null);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m72782y(C15681b0 c15681b0, C13654q c13654q) throws C18798j2 {
        m72781x(c15681b0, 0, c13654q);
    }

    /* JADX INFO: renamed from: z */
    public static Pair<Long, C20584c> m72783z(C15681b0 c15681b0, long j10) throws C18798j2 {
        long jM80427I;
        long jM80427I2;
        c15681b0.m80434P(8);
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        c15681b0.m80435Q(4);
        long jM80424F = c15681b0.m80424F();
        if (iM72717c == 0) {
            jM80427I = c15681b0.m80424F();
            jM80427I2 = c15681b0.m80424F();
        } else {
            jM80427I = c15681b0.m80427I();
            jM80427I2 = c15681b0.m80427I();
        }
        long j11 = j10 + jM80427I2;
        long jM80582D0 = C15703m0.m80582D0(jM80427I, 1000000L, jM80424F);
        c15681b0.m80435Q(2);
        int iM80428J = c15681b0.m80428J();
        int[] iArr = new int[iM80428J];
        long[] jArr = new long[iM80428J];
        long[] jArr2 = new long[iM80428J];
        long[] jArr3 = new long[iM80428J];
        long j12 = j11;
        long jM80582D1 = jM80582D0;
        int i10 = 0;
        while (i10 < iM80428J) {
            int iM80449n = c15681b0.m80449n();
            if ((Integer.MIN_VALUE & iM80449n) != 0) {
                throw C18798j2.m91184a("Unhandled indirect reference", null);
            }
            long jM80424F2 = c15681b0.m80424F();
            iArr[i10] = iM80449n & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = jM80582D1;
            jM80427I += jM80424F2;
            long[] jArr4 = jArr3;
            jM80582D1 = C15703m0.m80582D0(jM80427I, 1000000L, jM80424F);
            jArr2[i10] = jM80582D1 - jArr4[i10];
            c15681b0.m80435Q(4);
            j12 += (long) iArr[i10];
            i10++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jM80582D0), new C20584c(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: J */
    public final void m72784J(InterfaceC20590i interfaceC20590i) throws IOException {
        int i10 = ((int) this.f76264r) - this.f76265s;
        C15681b0 c15681b0 = this.f76266t;
        if (c15681b0 != null) {
            interfaceC20590i.readFully(c15681b0.m80439d(), 8, i10);
            m72792o(new AbstractC13638a.b(this.f76263q, c15681b0), interfaceC20590i.getPosition());
        } else {
            interfaceC20590i.mo97094i(i10);
        }
        m72767H(interfaceC20590i.getPosition());
    }

    /* JADX INFO: renamed from: K */
    public final void m72785K(InterfaceC20590i interfaceC20590i) throws IOException {
        int size = this.f76250d.size();
        long j10 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i10 = 0; i10 < size; i10++) {
            C13654q c13654q = this.f76250d.valueAt(i10).f76277b;
            if (c13654q.f76362p) {
                long j11 = c13654q.f76350d;
                if (j11 < j10) {
                    bVarValueAt = this.f76250d.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f76262p = 3;
            return;
        }
        int position = (int) (j10 - interfaceC20590i.getPosition());
        if (position < 0) {
            throw C18798j2.m91184a("Offset to encryption data was negative.", null);
        }
        interfaceC20590i.mo97094i(position);
        bVarValueAt.f76277b.m72867b(interfaceC20590i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: L */
    public final boolean m72786L(InterfaceC20590i interfaceC20590i) throws IOException {
        boolean z10;
        int iM97151f;
        b bVarM72775j = this.f76272z;
        Throwable th2 = null;
        if (bVarM72775j == null) {
            bVarM72775j = m72775j(this.f76250d);
            if (bVarM72775j == null) {
                int position = (int) (this.f76267u - interfaceC20590i.getPosition());
                if (position < 0) {
                    throw C18798j2.m91184a("Offset to end of mdat was negative.", null);
                }
                interfaceC20590i.mo97094i(position);
                m72773d();
                return false;
            }
            int iM72799d = (int) (bVarM72775j.m72799d() - interfaceC20590i.getPosition());
            if (iM72799d < 0) {
                C15710s.m80717i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM72799d = 0;
            }
            interfaceC20590i.mo97094i(iM72799d);
            this.f76272z = bVarM72775j;
        }
        int i10 = 4;
        int i11 = 1;
        if (this.f76262p == 3) {
            int iM72801f = bVarM72775j.m72801f();
            this.f76239A = iM72801f;
            if (bVarM72775j.f76281f < bVarM72775j.f76284i) {
                interfaceC20590i.mo97094i(iM72801f);
                bVarM72775j.m72808m();
                if (!bVarM72775j.m72803h()) {
                    this.f76272z = null;
                }
                this.f76262p = 3;
                return true;
            }
            if (bVarM72775j.f76279d.f76365a.f76337g == 1) {
                this.f76239A = iM72801f - 8;
                interfaceC20590i.mo97094i(8);
            }
            boolean zEquals = "audio/ac4".equals(bVarM72775j.f76279d.f76365a.f76336f.f95614l);
            int i12 = this.f76239A;
            if (zEquals) {
                this.f76240B = bVarM72775j.m72804i(i12, 7);
                C19288c.m93174a(this.f76239A, this.f76255i);
                bVarM72775j.f76276a.m97150a(this.f76255i, 7);
                this.f76240B += 7;
            } else {
                this.f76240B = bVarM72775j.m72804i(i12, 0);
            }
            this.f76239A += this.f76240B;
            this.f76262p = 4;
            this.f76241C = 0;
        }
        C13652o c13652o = bVarM72775j.f76279d.f76365a;
        InterfaceC20606y interfaceC20606y = bVarM72775j.f76276a;
        long jM72800e = bVarM72775j.m72800e();
        C15697j0 c15697j0 = this.f76256j;
        if (c15697j0 != null) {
            jM72800e = c15697j0.m80553a(jM72800e);
        }
        if (c13652o.f76340j == 0) {
            z10 = 1;
            while (true) {
                int i13 = this.f76240B;
                int i14 = this.f76239A;
                if (i13 >= i14) {
                    break;
                }
                this.f76240B += interfaceC20606y.m97151f(interfaceC20590i, i14 - i13, false);
            }
        } else {
            byte[] bArrM80439d = this.f76252f.m80439d();
            bArrM80439d[0] = 0;
            bArrM80439d[1] = 0;
            bArrM80439d[2] = 0;
            int i15 = c13652o.f76340j;
            int i16 = i15 + 1;
            int i17 = 4 - i15;
            while (this.f76240B < this.f76239A) {
                int i18 = this.f76241C;
                if (i18 == 0) {
                    interfaceC20590i.readFully(bArrM80439d, i17, i16);
                    this.f76252f.m80434P(0);
                    int iM80449n = this.f76252f.m80449n();
                    if (iM80449n < i11) {
                        throw C18798j2.m91184a("Invalid NAL length", th2);
                    }
                    this.f76241C = iM80449n - 1;
                    this.f76251e.m80434P(0);
                    interfaceC20606y.m97150a(this.f76251e, i10);
                    interfaceC20606y.m97150a(this.f76252f, i11);
                    this.f76242D = (this.f76245G.length <= 0 || !C15715x.m80751g(c13652o.f76336f.f95614l, bArrM80439d[i10])) ? 0 : i11;
                    this.f76240B += 5;
                    this.f76239A += i17;
                } else {
                    if (this.f76242D) {
                        this.f76253g.m80430L(i18);
                        interfaceC20590i.readFully(this.f76253g.m80439d(), 0, this.f76241C);
                        interfaceC20606y.m97150a(this.f76253g, this.f76241C);
                        iM97151f = this.f76241C;
                        int iM80761q = C15715x.m80761q(this.f76253g.m80439d(), this.f76253g.m80441f());
                        this.f76253g.m80434P("video/hevc".equals(c13652o.f76336f.f95614l) ? 1 : 0);
                        this.f76253g.m80433O(iM80761q);
                        C20582b.m97068a(jM72800e, this.f76253g, this.f76245G);
                    } else {
                        iM97151f = interfaceC20606y.m97151f(interfaceC20590i, i18, false);
                    }
                    this.f76240B += iM97151f;
                    this.f76241C -= iM97151f;
                    i11 = i11;
                    th2 = null;
                    i10 = 4;
                }
            }
            z10 = i11;
        }
        int iM72798c = bVarM72775j.m72798c();
        C13653p c13653pM72802g = bVarM72775j.m72802g();
        interfaceC20606y.mo88146b(jM72800e, iM72798c, this.f76239A, 0, c13653pM72802g != null ? c13653pM72802g.f76344c : null);
        m72795r(jM72800e);
        if (!bVarM72775j.m72803h()) {
            this.f76272z = null;
        }
        this.f76262p = 3;
        return z10;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        int size = this.f76250d.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f76250d.valueAt(i10).m72806k();
        }
        this.f76260n.clear();
        this.f76268v = 0;
        this.f76269w = j11;
        this.f76259m.clear();
        m72773d();
    }

    /* JADX INFO: renamed from: e */
    public final C13640c m72787e(SparseArray<C13640c> sparseArray, int i10) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (C13640c) C15678a.m80393e(sparseArray.get(i10));
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f76243E = interfaceC20591j;
        m72773d();
        m72788k();
        C13652o c13652o = this.f76248b;
        if (c13652o != null) {
            this.f76250d.put(0, new b(interfaceC20591j.mo9215l(0, c13652o.f76332b), new C13655r(this.f76248b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new C13640c(0, 0, 0, 0)));
            this.f76243E.mo9214j();
        }
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        while (true) {
            int i10 = this.f76262p;
            if (i10 != 0) {
                if (i10 == 1) {
                    m72784J(interfaceC20590i);
                } else if (i10 == 2) {
                    m72785K(interfaceC20590i);
                } else if (m72786L(interfaceC20590i)) {
                    return 0;
                }
            } else if (!m72768I(interfaceC20590i)) {
                return -1;
            }
        }
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        return C13651n.m72861b(interfaceC20590i);
    }

    /* JADX INFO: renamed from: k */
    public final void m72788k() {
        int i10;
        InterfaceC20606y[] interfaceC20606yArr = new InterfaceC20606y[2];
        this.f76244F = interfaceC20606yArr;
        InterfaceC20606y interfaceC20606y = this.f76261o;
        int i11 = 0;
        if (interfaceC20606y != null) {
            interfaceC20606yArr[0] = interfaceC20606y;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f76247a & 4) != 0) {
            interfaceC20606yArr[i10] = this.f76243E.mo9215l(100, 5);
            i12 = 101;
            i10++;
        }
        InterfaceC20606y[] interfaceC20606yArr2 = (InterfaceC20606y[]) C15703m0.m80667z0(this.f76244F, i10);
        this.f76244F = interfaceC20606yArr2;
        for (InterfaceC20606y interfaceC20606y2 : interfaceC20606yArr2) {
            interfaceC20606y2.mo88149e(f76238K);
        }
        this.f76245G = new InterfaceC20606y[this.f76249c.size()];
        while (i11 < this.f76245G.length) {
            InterfaceC20606y interfaceC20606yMo9215l = this.f76243E.mo9215l(i12, 3);
            interfaceC20606yMo9215l.mo88149e(this.f76249c.get(i11));
            this.f76245G[i11] = interfaceC20606yMo9215l;
            i11++;
            i12++;
        }
    }

    /* JADX INFO: renamed from: l */
    public C13652o m72789l(C13652o c13652o) {
        return c13652o;
    }

    /* JADX INFO: renamed from: m */
    public final void m72790m(AbstractC13638a.a aVar) throws C18798j2 {
        int i10 = aVar.f76195a;
        if (i10 == 1836019574) {
            m72794q(aVar);
        } else if (i10 == 1836019558) {
            m72793p(aVar);
        } else {
            if (this.f76259m.isEmpty()) {
                return;
            }
            this.f76259m.peek().m72718d(aVar);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m72791n(C15681b0 c15681b0) {
        String str;
        String str2;
        long jM80582D0;
        long jM80582D1;
        long jM80424F;
        long jM80553a;
        if (this.f76244F.length == 0) {
            return;
        }
        c15681b0.m80434P(8);
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        if (iM72717c == 0) {
            str = (String) C15678a.m80393e(c15681b0.m80459x());
            str2 = (String) C15678a.m80393e(c15681b0.m80459x());
            long jM80424F2 = c15681b0.m80424F();
            jM80582D0 = C15703m0.m80582D0(c15681b0.m80424F(), 1000000L, jM80424F2);
            long j10 = this.f76271y;
            long j11 = j10 != -9223372036854775807L ? j10 + jM80582D0 : -9223372036854775807L;
            jM80582D1 = C15703m0.m80582D0(c15681b0.m80424F(), 1000L, jM80424F2);
            jM80424F = c15681b0.m80424F();
            jM80553a = j11;
        } else {
            if (iM72717c != 1) {
                StringBuilder sb2 = new StringBuilder(46);
                sb2.append("Skipping unsupported emsg version: ");
                sb2.append(iM72717c);
                C15710s.m80717i("FragmentedMp4Extractor", sb2.toString());
                return;
            }
            long jM80424F3 = c15681b0.m80424F();
            jM80553a = C15703m0.m80582D0(c15681b0.m80427I(), 1000000L, jM80424F3);
            long jM80582D2 = C15703m0.m80582D0(c15681b0.m80424F(), 1000L, jM80424F3);
            long jM80424F4 = c15681b0.m80424F();
            str = (String) C15678a.m80393e(c15681b0.m80459x());
            str2 = (String) C15678a.m80393e(c15681b0.m80459x());
            jM80582D1 = jM80582D2;
            jM80424F = jM80424F4;
            jM80582D0 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[c15681b0.m80436a()];
        c15681b0.m80445j(bArr, 0, c15681b0.m80436a());
        C15681b0 c15681b1 = new C15681b0(this.f76257k.m81462a(new EventMessage(str3, str4, jM80582D1, jM80424F, bArr)));
        int iM80436a = c15681b1.m80436a();
        for (InterfaceC20606y interfaceC20606y : this.f76244F) {
            c15681b1.m80434P(0);
            interfaceC20606y.m97150a(c15681b1, iM80436a);
        }
        ArrayDeque<a> arrayDeque = this.f76260n;
        if (jM80553a == -9223372036854775807L) {
            arrayDeque.addLast(new a(jM80582D0, true, iM80436a));
            this.f76268v += iM80436a;
            return;
        }
        if (!arrayDeque.isEmpty()) {
            this.f76260n.addLast(new a(jM80553a, false, iM80436a));
            this.f76268v += iM80436a;
            return;
        }
        C15697j0 c15697j0 = this.f76256j;
        if (c15697j0 != null) {
            jM80553a = c15697j0.m80553a(jM80553a);
        }
        long j12 = jM80553a;
        for (InterfaceC20606y interfaceC20606y2 : this.f76244F) {
            interfaceC20606y2.mo88146b(j12, 1, iM80436a, 0, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m72792o(AbstractC13638a.b bVar, long j10) throws C18798j2 {
        if (!this.f76259m.isEmpty()) {
            this.f76259m.peek().m72719e(bVar);
            return;
        }
        int i10 = bVar.f76195a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                m72791n(bVar.f76199b);
            }
        } else {
            Pair<Long, C20584c> pairM72783z = m72783z(bVar.f76199b, j10);
            this.f76271y = ((Long) pairM72783z.first).longValue();
            this.f76243E.mo9216u((InterfaceC20604w) pairM72783z.second);
            this.f76246H = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m72793p(AbstractC13638a.a aVar) throws C18798j2 {
        m72777t(aVar, this.f76250d, this.f76248b != null, this.f76247a, this.f76254h);
        DrmInitData drmInitDataM72774f = m72774f(aVar.f76197c);
        if (drmInitDataM72774f != null) {
            int size = this.f76250d.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f76250d.valueAt(i10).m72809n(drmInitDataM72774f);
            }
        }
        if (this.f76269w != -9223372036854775807L) {
            int size2 = this.f76250d.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f76250d.valueAt(i11).m72807l(this.f76269w);
            }
            this.f76269w = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m72794q(AbstractC13638a.a aVar) throws C18798j2 {
        int i10 = 0;
        C15678a.m80395g(this.f76248b == null, "Unexpected moov box.");
        DrmInitData drmInitDataM72774f = m72774f(aVar.f76197c);
        AbstractC13638a.a aVar2 = (AbstractC13638a.a) C15678a.m80393e(aVar.m72720f(1836475768));
        SparseArray<C13640c> sparseArray = new SparseArray<>();
        int size = aVar2.f76197c.size();
        long jM72776s = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC13638a.b bVar = aVar2.f76197c.get(i11);
            int i12 = bVar.f76195a;
            if (i12 == 1953654136) {
                Pair<Integer, C13640c> pairM72763D = m72763D(bVar.f76199b);
                sparseArray.put(((Integer) pairM72763D.first).intValue(), (C13640c) pairM72763D.second);
            } else if (i12 == 1835362404) {
                jM72776s = m72776s(bVar.f76199b);
            }
        }
        List<C13655r> listM72722A = C13639b.m72722A(aVar, new C20600s(), jM72776s, drmInitDataM72774f, (this.f76247a & 16) != 0, false, new InterfaceC14884g() { // from class: fc.f
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return this.f76235a.m72789l((C13652o) obj);
            }
        });
        int size2 = listM72722A.size();
        if (this.f76250d.size() != 0) {
            C15678a.m80394f(this.f76250d.size() == size2);
            while (i10 < size2) {
                C13655r c13655r = listM72722A.get(i10);
                C13652o c13652o = c13655r.f76365a;
                this.f76250d.get(c13652o.f76331a).m72805j(c13655r, m72787e(sparseArray, c13652o.f76331a));
                i10++;
            }
            return;
        }
        while (i10 < size2) {
            C13655r c13655r2 = listM72722A.get(i10);
            C13652o c13652o2 = c13655r2.f76365a;
            this.f76250d.put(c13652o2.f76331a, new b(this.f76243E.mo9215l(i10, c13652o2.f76332b), c13655r2, m72787e(sparseArray, c13652o2.f76331a)));
            this.f76270x = Math.max(this.f76270x, c13652o2.f76335e);
            i10++;
        }
        this.f76243E.mo9214j();
    }

    /* JADX INFO: renamed from: r */
    public final void m72795r(long j10) {
        while (!this.f76260n.isEmpty()) {
            a aVarRemoveFirst = this.f76260n.removeFirst();
            this.f76268v -= aVarRemoveFirst.f76275c;
            long jM80553a = aVarRemoveFirst.f76273a;
            if (aVarRemoveFirst.f76274b) {
                jM80553a += j10;
            }
            C15697j0 c15697j0 = this.f76256j;
            if (c15697j0 != null) {
                jM80553a = c15697j0.m80553a(jM80553a);
            }
            long j11 = jM80553a;
            for (InterfaceC20606y interfaceC20606y : this.f76244F) {
                interfaceC20606y.mo88146b(j11, 1, aVarRemoveFirst.f76275c, this.f76268v, null);
            }
        }
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    public C13644g(int i10) {
        this(i10, null);
    }

    public C13644g(int i10, C15697j0 c15697j0) {
        this(i10, c15697j0, null, Collections.EMPTY_LIST);
    }

    public C13644g(int i10, C15697j0 c15697j0, C13652o c13652o, List<C18822o1> list) {
        this(i10, c15697j0, c13652o, list, null);
    }

    public C13644g() {
        this(0);
    }
}

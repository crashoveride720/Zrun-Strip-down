package p345g4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.artillery.ctc.uitls.MemoryConstants;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kg.AbstractC15407z;
import p405j4.C14754t;
import p405j4.InterfaceC14753s;
import p416jg.InterfaceC14884g;
import p472m3.C15862b0;
import p472m3.C15863c;
import p472m3.C15869f;
import p472m3.C15871g;
import p472m3.C15873h;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15886n0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p647u2.AbstractC18946d;
import p647u2.C18949g;
import p647u2.C18952j;
import p719x3.C19934a;
import p719x3.C19936c;

/* JADX INFO: renamed from: g4.h */
/* JADX INFO: loaded from: classes.dex */
public class C13834h implements InterfaceC15889p {

    /* JADX INFO: renamed from: P */
    @Deprecated
    public static final InterfaceC15898u f76870P = new InterfaceC15898u() { // from class: g4.f
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C13834h.m73430b();
        }
    };

    /* JADX INFO: renamed from: Q */
    public static final byte[] f76871Q = {CommandCode.COMMAND_TEST_LOED, 57, 79, CommandCode.COMMAND_GET_CONTACTS, 90, -101, 79, 20, CommandCode.COMMAND_TEST_LOED, 68, 108, CommandCode.COMMAND_GET_NOTIFY_TYPE, 124, 100, CommandCode.COMMAND_CON_INTERPRETATION, -12};

    /* JADX INFO: renamed from: R */
    public static final C1072a f76872R = new C1072a.b().m5489y0("application/x-emsg").m5454P();

    /* JADX INFO: renamed from: A */
    public long f76873A;

    /* JADX INFO: renamed from: B */
    public long f76874B;

    /* JADX INFO: renamed from: C */
    public long f76875C;

    /* JADX INFO: renamed from: D */
    public b f76876D;

    /* JADX INFO: renamed from: E */
    public int f76877E;

    /* JADX INFO: renamed from: F */
    public int f76878F;

    /* JADX INFO: renamed from: G */
    public int f76879G;

    /* JADX INFO: renamed from: H */
    public boolean f76880H;

    /* JADX INFO: renamed from: I */
    public boolean f76881I;

    /* JADX INFO: renamed from: J */
    public InterfaceC15893r f76882J;

    /* JADX INFO: renamed from: K */
    public InterfaceC15888o0[] f76883K;

    /* JADX INFO: renamed from: L */
    public InterfaceC15888o0[] f76884L;

    /* JADX INFO: renamed from: M */
    public boolean f76885M;

    /* JADX INFO: renamed from: N */
    public boolean f76886N;

    /* JADX INFO: renamed from: O */
    public long f76887O;

    /* JADX INFO: renamed from: a */
    public final InterfaceC14753s.a f76888a;

    /* JADX INFO: renamed from: b */
    public final int f76889b;

    /* JADX INFO: renamed from: c */
    public final C13846t f76890c;

    /* JADX INFO: renamed from: d */
    public final List<C1072a> f76891d;

    /* JADX INFO: renamed from: e */
    public final SparseArray<b> f76892e;

    /* JADX INFO: renamed from: f */
    public final C18615i0 f76893f;

    /* JADX INFO: renamed from: g */
    public final C18615i0 f76894g;

    /* JADX INFO: renamed from: h */
    public final C18615i0 f76895h;

    /* JADX INFO: renamed from: i */
    public final byte[] f76896i;

    /* JADX INFO: renamed from: j */
    public final C18615i0 f76897j;

    /* JADX INFO: renamed from: k */
    public final C18627o0 f76898k;

    /* JADX INFO: renamed from: l */
    public final C19936c f76899l;

    /* JADX INFO: renamed from: m */
    public final C18615i0 f76900m;

    /* JADX INFO: renamed from: n */
    public final ArrayDeque<AbstractC18946d.b> f76901n;

    /* JADX INFO: renamed from: o */
    public final ArrayDeque<a> f76902o;

    /* JADX INFO: renamed from: p */
    public final C18952j f76903p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC15888o0 f76904q;

    /* JADX INFO: renamed from: r */
    public final C15873h f76905r;

    /* JADX INFO: renamed from: s */
    public AbstractC15407z<InterfaceC15886n0> f76906s;

    /* JADX INFO: renamed from: t */
    public int f76907t;

    /* JADX INFO: renamed from: u */
    public int f76908u;

    /* JADX INFO: renamed from: v */
    public long f76909v;

    /* JADX INFO: renamed from: w */
    public int f76910w;

    /* JADX INFO: renamed from: x */
    public C18615i0 f76911x;

    /* JADX INFO: renamed from: y */
    public long f76912y;

    /* JADX INFO: renamed from: z */
    public int f76913z;

    /* JADX INFO: renamed from: g4.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f76914a;

        /* JADX INFO: renamed from: b */
        public final boolean f76915b;

        /* JADX INFO: renamed from: c */
        public final int f76916c;

        public a(long j10, boolean z10, int i10) {
            this.f76914a = j10;
            this.f76915b = z10;
            this.f76916c = i10;
        }
    }

    /* JADX INFO: renamed from: g4.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15888o0 f76917a;

        /* JADX INFO: renamed from: d */
        public C13849w f76920d;

        /* JADX INFO: renamed from: e */
        public C13829c f76921e;

        /* JADX INFO: renamed from: f */
        public int f76922f;

        /* JADX INFO: renamed from: g */
        public int f76923g;

        /* JADX INFO: renamed from: h */
        public int f76924h;

        /* JADX INFO: renamed from: i */
        public int f76925i;

        /* JADX INFO: renamed from: j */
        public final C1072a f76926j;

        /* JADX INFO: renamed from: m */
        public boolean f76929m;

        /* JADX INFO: renamed from: b */
        public final C13848v f76918b = new C13848v();

        /* JADX INFO: renamed from: c */
        public final C18615i0 f76919c = new C18615i0();

        /* JADX INFO: renamed from: k */
        public final C18615i0 f76927k = new C18615i0(1);

        /* JADX INFO: renamed from: l */
        public final C18615i0 f76928l = new C18615i0();

        public b(InterfaceC15888o0 interfaceC15888o0, C13849w c13849w, C13829c c13829c, C1072a c1072a) {
            this.f76917a = interfaceC15888o0;
            this.f76920d = c13849w;
            this.f76921e = c13829c;
            this.f76926j = c1072a;
            m73463j(c13849w, c13829c);
        }

        /* JADX INFO: renamed from: c */
        public int m73456c() {
            int i10;
            if (this.f76929m) {
                i10 = this.f76918b.f77012k[this.f76922f] ? 1 : 0;
            } else {
                i10 = this.f76920d.f77026g[this.f76922f];
            }
            return m73460g() != null ? i10 | MemoryConstants.f12967GB : i10;
        }

        /* JADX INFO: renamed from: d */
        public long m73457d() {
            return !this.f76929m ? this.f76920d.f77022c[this.f76922f] : this.f76918b.f77008g[this.f76924h];
        }

        /* JADX INFO: renamed from: e */
        public long m73458e() {
            return !this.f76929m ? this.f76920d.f77025f[this.f76922f] : this.f76918b.m73537c(this.f76922f);
        }

        /* JADX INFO: renamed from: f */
        public int m73459f() {
            return !this.f76929m ? this.f76920d.f77023d[this.f76922f] : this.f76918b.f77010i[this.f76922f];
        }

        /* JADX INFO: renamed from: g */
        public C13847u m73460g() {
            if (!this.f76929m) {
                return null;
            }
            int i10 = ((C13829c) C18643w0.m90423h(this.f76918b.f77002a)).f76857a;
            C13847u c13847uM73533b = this.f76918b.f77015n;
            if (c13847uM73533b == null) {
                c13847uM73533b = this.f76920d.f77020a.m73533b(i10);
            }
            if (c13847uM73533b == null || !c13847uM73533b.f76997a) {
                return null;
            }
            return c13847uM73533b;
        }

        /* JADX INFO: renamed from: h */
        public boolean m73461h() {
            this.f76922f++;
            if (!this.f76929m) {
                return false;
            }
            int i10 = this.f76923g + 1;
            this.f76923g = i10;
            int[] iArr = this.f76918b.f77009h;
            int i11 = this.f76924h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f76924h = i11 + 1;
            this.f76923g = 0;
            return false;
        }

        /* JADX INFO: renamed from: i */
        public int m73462i(int i10, int i11) {
            C18615i0 c18615i0;
            C13847u c13847uM73460g = m73460g();
            if (c13847uM73460g == null) {
                return 0;
            }
            int length = c13847uM73460g.f77000d;
            if (length != 0) {
                c18615i0 = this.f76918b.f77016o;
            } else {
                byte[] bArr = (byte[]) C18643w0.m90423h(c13847uM73460g.f77001e);
                this.f76928l.m90109Y(bArr, bArr.length);
                C18615i0 c18615i1 = this.f76928l;
                length = bArr.length;
                c18615i0 = c18615i1;
            }
            boolean zM73541g = this.f76918b.m73541g(this.f76922f);
            boolean z10 = zM73541g || i11 != 0;
            this.f76927k.m90119f()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f76927k.m90112a0(0);
            this.f76917a.mo72595g(this.f76927k, 1, 1);
            this.f76917a.mo72595g(c18615i0, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zM73541g) {
                this.f76919c.m90107W(8);
                byte[] bArrM90119f = this.f76919c.m90119f();
                bArrM90119f[0] = 0;
                bArrM90119f[1] = 1;
                bArrM90119f[2] = (byte) ((i11 >> 8) & 255);
                bArrM90119f[3] = (byte) (i11 & 255);
                bArrM90119f[4] = (byte) ((i10 >> 24) & 255);
                bArrM90119f[5] = (byte) ((i10 >> 16) & 255);
                bArrM90119f[6] = (byte) ((i10 >> 8) & 255);
                bArrM90119f[7] = (byte) (i10 & 255);
                this.f76917a.mo72595g(this.f76919c, 8, 1);
                return length + 9;
            }
            C18615i0 c18615i2 = this.f76918b.f77016o;
            int iM90104T = c18615i2.m90104T();
            c18615i2.m90114b0(-2);
            int i12 = (iM90104T * 6) + 2;
            if (i11 != 0) {
                this.f76919c.m90107W(i12);
                byte[] bArrM90119f2 = this.f76919c.m90119f();
                c18615i2.m90128q(bArrM90119f2, 0, i12);
                int i13 = (((bArrM90119f2[2] & 255) << 8) | (bArrM90119f2[3] & 255)) + i11;
                bArrM90119f2[2] = (byte) ((i13 >> 8) & 255);
                bArrM90119f2[3] = (byte) (i13 & 255);
                c18615i2 = this.f76919c;
            }
            this.f76917a.mo72595g(c18615i2, i12, 1);
            return length + 1 + i12;
        }

        /* JADX INFO: renamed from: j */
        public void m73463j(C13849w c13849w, C13829c c13829c) {
            this.f76920d = c13849w;
            this.f76921e = c13829c;
            this.f76917a.mo72592a(this.f76926j);
            m73464k();
        }

        /* JADX INFO: renamed from: k */
        public void m73464k() {
            this.f76918b.m73540f();
            this.f76922f = 0;
            this.f76924h = 0;
            this.f76923g = 0;
            this.f76925i = 0;
            this.f76929m = false;
        }

        /* JADX INFO: renamed from: l */
        public void m73465l(long j10) {
            int i10 = this.f76922f;
            while (true) {
                C13848v c13848v = this.f76918b;
                if (i10 >= c13848v.f77007f || c13848v.m73537c(i10) > j10) {
                    return;
                }
                if (this.f76918b.f77012k[i10]) {
                    this.f76925i = i10;
                }
                i10++;
            }
        }

        /* JADX INFO: renamed from: m */
        public void m73466m() {
            C13847u c13847uM73460g = m73460g();
            if (c13847uM73460g == null) {
                return;
            }
            C18615i0 c18615i0 = this.f76918b.f77016o;
            int i10 = c13847uM73460g.f77000d;
            if (i10 != 0) {
                c18615i0.m90114b0(i10);
            }
            if (this.f76918b.m73541g(this.f76922f)) {
                c18615i0.m90114b0(c18615i0.m90104T() * 6);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m73467n(DrmInitData drmInitData) {
            C13847u c13847uM73533b = this.f76920d.f77020a.m73533b(((C13829c) C18643w0.m90423h(this.f76918b.f77002a)).f76857a);
            this.f76917a.mo72592a(this.f76926j.m5405b().m5467c0(drmInitData.copyWithSchemeType(c13847uM73533b != null ? c13847uM73533b.f76998b : null)).m5454P());
        }
    }

    public C13834h(InterfaceC14753s.a aVar, int i10, C18627o0 c18627o0, C13846t c13846t, List<C1072a> list, InterfaceC15888o0 interfaceC15888o0) {
        this.f76888a = aVar;
        this.f76889b = i10;
        this.f76898k = c18627o0;
        this.f76890c = c13846t;
        this.f76891d = Collections.unmodifiableList(list);
        this.f76904q = interfaceC15888o0;
        this.f76899l = new C19936c();
        this.f76900m = new C18615i0(16);
        this.f76893f = new C18615i0(C18949g.f96222a);
        this.f76894g = new C18615i0(6);
        this.f76895h = new C18615i0();
        byte[] bArr = new byte[16];
        this.f76896i = bArr;
        this.f76897j = new C18615i0(bArr);
        this.f76901n = new ArrayDeque<>();
        this.f76902o = new ArrayDeque<>();
        this.f76892e = new SparseArray<>();
        this.f76906s = AbstractC15407z.m79719C();
        this.f76874B = -9223372036854775807L;
        this.f76873A = -9223372036854775807L;
        this.f76875C = -9223372036854775807L;
        this.f76882J = InterfaceC15893r.f84333m1;
        this.f76883K = new InterfaceC15888o0[0];
        this.f76884L = new InterfaceC15888o0[0];
        this.f76903p = new C18952j(new C18952j.b() { // from class: g4.g
            @Override // p647u2.C18952j.b
            /* JADX INFO: renamed from: a */
            public final void mo73410a(long j10, C18615i0 c18615i0) {
                C15869f.m81182a(j10, c18615i0, this.f76869a.f76884L);
            }
        });
        this.f76905r = new C15873h();
        this.f76887O = -1L;
    }

    /* JADX INFO: renamed from: A */
    public static long m73411A(C18615i0 c18615i0) {
        c18615i0.m90112a0(8);
        return C13828b.m73374q(c18615i0.m90132u()) == 0 ? c18615i0.m90098N() : c18615i0.m90103S();
    }

    /* JADX INFO: renamed from: B */
    public static void m73412B(AbstractC18946d.b bVar, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws C17555d0 {
        int size = bVar.f96215d.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC18946d.b bVar2 = bVar.f96215d.get(i11);
            if (bVar2.f96212a == 1953653094) {
                m73421K(bVar2, sparseArray, z10, i10, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m73413C(C18615i0 c18615i0, C13848v c13848v) throws C17555d0 {
        c18615i0.m90112a0(8);
        int iM90132u = c18615i0.m90132u();
        if ((C13828b.m73373p(iM90132u) & 1) == 1) {
            c18615i0.m90114b0(8);
        }
        int iM90100P = c18615i0.m90100P();
        if (iM90100P == 1) {
            c13848v.f77005d += C13828b.m73374q(iM90132u) == 0 ? c18615i0.m90098N() : c18615i0.m90103S();
        } else {
            throw C17555d0.m85644a("Unexpected saio entry count: " + iM90100P, null);
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m73414D(C13847u c13847u, C18615i0 c18615i0, C13848v c13848v) throws C17555d0 {
        int i10;
        int i11 = c13847u.f77000d;
        c18615i0.m90112a0(8);
        if ((C13828b.m73373p(c18615i0.m90132u()) & 1) == 1) {
            c18615i0.m90114b0(8);
        }
        int iM90096L = c18615i0.m90096L();
        int iM90100P = c18615i0.m90100P();
        if (iM90100P > c13848v.f77007f) {
            throw C17555d0.m85644a("Saiz sample count " + iM90100P + " is greater than fragment sample count" + c13848v.f77007f, null);
        }
        if (iM90096L == 0) {
            boolean[] zArr = c13848v.f77014m;
            i10 = 0;
            for (int i12 = 0; i12 < iM90100P; i12++) {
                int iM90096L2 = c18615i0.m90096L();
                i10 += iM90096L2;
                zArr[i12] = iM90096L2 > i11;
            }
        } else {
            i10 = iM90096L * iM90100P;
            Arrays.fill(c13848v.f77014m, 0, iM90100P, iM90096L > i11);
        }
        Arrays.fill(c13848v.f77014m, iM90100P, c13848v.f77007f, false);
        if (i10 > 0) {
            c13848v.m73538d(i10);
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m73415E(AbstractC18946d.b bVar, String str, C13848v c13848v) throws C17555d0 {
        byte[] bArr = null;
        C18615i0 c18615i0 = null;
        C18615i0 c18615i1 = null;
        for (int i10 = 0; i10 < bVar.f96214c.size(); i10++) {
            AbstractC18946d.c cVar = bVar.f96214c.get(i10);
            C18615i0 c18615i2 = cVar.f96216b;
            int i11 = cVar.f96212a;
            if (i11 == 1935828848) {
                c18615i2.m90112a0(12);
                if (c18615i2.m90132u() == 1936025959) {
                    c18615i0 = c18615i2;
                }
            } else if (i11 == 1936158820) {
                c18615i2.m90112a0(12);
                if (c18615i2.m90132u() == 1936025959) {
                    c18615i1 = c18615i2;
                }
            }
        }
        if (c18615i0 == null || c18615i1 == null) {
            return;
        }
        c18615i0.m90112a0(8);
        int iM73374q = C13828b.m73374q(c18615i0.m90132u());
        c18615i0.m90114b0(4);
        if (iM73374q == 1) {
            c18615i0.m90114b0(4);
        }
        if (c18615i0.m90132u() != 1) {
            throw C17555d0.m85646c("Entry count in sbgp != 1 (unsupported).");
        }
        c18615i1.m90112a0(8);
        int iM73374q2 = C13828b.m73374q(c18615i1.m90132u());
        c18615i1.m90114b0(4);
        if (iM73374q2 == 1) {
            if (c18615i1.m90098N() == 0) {
                throw C17555d0.m85646c("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM73374q2 >= 2) {
            c18615i1.m90114b0(4);
        }
        if (c18615i1.m90098N() != 1) {
            throw C17555d0.m85646c("Entry count in sgpd != 1 (unsupported).");
        }
        c18615i1.m90114b0(1);
        int iM90096L = c18615i1.m90096L();
        int i12 = (iM90096L & 240) >> 4;
        int i13 = iM90096L & 15;
        boolean z10 = c18615i1.m90096L() == 1;
        if (z10) {
            int iM90096L2 = c18615i1.m90096L();
            byte[] bArr2 = new byte[16];
            c18615i1.m90128q(bArr2, 0, 16);
            if (iM90096L2 == 0) {
                int iM90096L3 = c18615i1.m90096L();
                bArr = new byte[iM90096L3];
                c18615i1.m90128q(bArr, 0, iM90096L3);
            }
            c13848v.f77013l = true;
            c13848v.f77015n = new C13847u(z10, str, iM90096L2, bArr2, i12, i13, bArr);
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m73416F(C18615i0 c18615i0, int i10, C13848v c13848v) throws C17555d0 {
        c18615i0.m90112a0(i10 + 8);
        int iM73373p = C13828b.m73373p(c18615i0.m90132u());
        if ((iM73373p & 1) != 0) {
            throw C17555d0.m85646c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iM73373p & 2) != 0;
        int iM90100P = c18615i0.m90100P();
        if (iM90100P == 0) {
            Arrays.fill(c13848v.f77014m, 0, c13848v.f77007f, false);
            return;
        }
        if (iM90100P == c13848v.f77007f) {
            Arrays.fill(c13848v.f77014m, 0, iM90100P, z10);
            c13848v.m73538d(c18615i0.m90111a());
            c13848v.m73536b(c18615i0);
        } else {
            throw C17555d0.m85644a("Senc sample count " + iM90100P + " is different from fragment sample count" + c13848v.f77007f, null);
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m73417G(C18615i0 c18615i0, C13848v c13848v) throws C17555d0 {
        m73416F(c18615i0, 0, c13848v);
    }

    /* JADX INFO: renamed from: H */
    public static Pair<Long, C15871g> m73418H(C18615i0 c18615i0, long j10) throws C17555d0 {
        long jM90103S;
        long jM90103S2;
        c18615i0.m90112a0(8);
        int iM73374q = C13828b.m73374q(c18615i0.m90132u());
        c18615i0.m90114b0(4);
        long jM90098N = c18615i0.m90098N();
        if (iM73374q == 0) {
            jM90103S = c18615i0.m90098N();
            jM90103S2 = c18615i0.m90098N();
        } else {
            jM90103S = c18615i0.m90103S();
            jM90103S2 = c18615i0.m90103S();
        }
        long j11 = j10 + jM90103S2;
        long jM90393V0 = C18643w0.m90393V0(jM90103S, 1000000L, jM90098N);
        c18615i0.m90114b0(2);
        int iM90104T = c18615i0.m90104T();
        int[] iArr = new int[iM90104T];
        long[] jArr = new long[iM90104T];
        long[] jArr2 = new long[iM90104T];
        long[] jArr3 = new long[iM90104T];
        long j12 = j11;
        long jM90393V1 = jM90393V0;
        int i10 = 0;
        while (i10 < iM90104T) {
            int iM90132u = c18615i0.m90132u();
            if ((Integer.MIN_VALUE & iM90132u) != 0) {
                throw C17555d0.m85644a("Unhandled indirect reference", null);
            }
            long jM90098N2 = c18615i0.m90098N();
            iArr[i10] = iM90132u & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = jM90393V1;
            jM90103S += jM90098N2;
            long[] jArr4 = jArr3;
            jM90393V1 = C18643w0.m90393V0(jM90103S, 1000000L, jM90098N);
            jArr2[i10] = jM90393V1 - jArr4[i10];
            c18615i0.m90114b0(4);
            j12 += (long) iArr[i10];
            i10++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jM90393V0), new C15871g(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: I */
    public static long m73419I(C18615i0 c18615i0) {
        c18615i0.m90112a0(8);
        return C13828b.m73374q(c18615i0.m90132u()) == 1 ? c18615i0.m90103S() : c18615i0.m90098N();
    }

    /* JADX INFO: renamed from: J */
    public static b m73420J(C18615i0 c18615i0, SparseArray<b> sparseArray, boolean z10) {
        c18615i0.m90112a0(8);
        int iM73373p = C13828b.m73373p(c18615i0.m90132u());
        b bVarValueAt = z10 ? sparseArray.valueAt(0) : sparseArray.get(c18615i0.m90132u());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iM73373p & 1) != 0) {
            long jM90103S = c18615i0.m90103S();
            C13848v c13848v = bVarValueAt.f76918b;
            c13848v.f77004c = jM90103S;
            c13848v.f77005d = jM90103S;
        }
        C13829c c13829c = bVarValueAt.f76921e;
        bVarValueAt.f76918b.f77002a = new C13829c((iM73373p & 2) != 0 ? c18615i0.m90132u() - 1 : c13829c.f76857a, (iM73373p & 8) != 0 ? c18615i0.m90132u() : c13829c.f76858b, (iM73373p & 16) != 0 ? c18615i0.m90132u() : c13829c.f76859c, (iM73373p & 32) != 0 ? c18615i0.m90132u() : c13829c.f76860d);
        return bVarValueAt;
    }

    /* JADX INFO: renamed from: K */
    public static void m73421K(AbstractC18946d.b bVar, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws C17555d0 {
        b bVarM73420J = m73420J(((AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1952868452))).f96216b, sparseArray, z10);
        if (bVarM73420J == null) {
            return;
        }
        C13848v c13848v = bVarM73420J.f76918b;
        long j10 = c13848v.f77018q;
        boolean z11 = c13848v.f77019r;
        bVarM73420J.m73464k();
        bVarM73420J.f76929m = true;
        AbstractC18946d.c cVarM92056e = bVar.m92056e(1952867444);
        if (cVarM92056e == null || (i10 & 2) != 0) {
            c13848v.f77018q = j10;
            c13848v.f77019r = z11;
        } else {
            c13848v.f77018q = m73419I(cVarM92056e.f96216b);
            c13848v.f77019r = true;
        }
        m73424N(bVar, bVarM73420J, i10);
        C13847u c13847uM73533b = bVarM73420J.f76920d.f77020a.m73533b(((C13829c) C18598a.m90016e(c13848v.f77002a)).f76857a);
        AbstractC18946d.c cVarM92056e2 = bVar.m92056e(1935763834);
        if (cVarM92056e2 != null) {
            m73414D((C13847u) C18598a.m90016e(c13847uM73533b), cVarM92056e2.f96216b, c13848v);
        }
        AbstractC18946d.c cVarM92056e3 = bVar.m92056e(1935763823);
        if (cVarM92056e3 != null) {
            m73413C(cVarM92056e3.f96216b, c13848v);
        }
        AbstractC18946d.c cVarM92056e4 = bVar.m92056e(1936027235);
        if (cVarM92056e4 != null) {
            m73417G(cVarM92056e4.f96216b, c13848v);
        }
        m73415E(bVar, c13847uM73533b != null ? c13847uM73533b.f76998b : null, c13848v);
        int size = bVar.f96214c.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC18946d.c cVar = bVar.f96214c.get(i11);
            if (cVar.f96212a == 1970628964) {
                m73425O(cVar.f96216b, c13848v, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static Pair<Integer, C13829c> m73422L(C18615i0 c18615i0) {
        c18615i0.m90112a0(12);
        return Pair.create(Integer.valueOf(c18615i0.m90132u()), new C13829c(c18615i0.m90132u() - 1, c18615i0.m90132u(), c18615i0.m90132u(), c18615i0.m90132u()));
    }

    /* JADX INFO: renamed from: M */
    public static int m73423M(b bVar, int i10, int i11, C18615i0 c18615i0, int i12) throws C17555d0 {
        int iM90132u;
        c18615i0.m90112a0(8);
        int iM73373p = C13828b.m73373p(c18615i0.m90132u());
        C13846t c13846t = bVar.f76920d.f77020a;
        C13848v c13848v = bVar.f76918b;
        C13829c c13829c = (C13829c) C18643w0.m90423h(c13848v.f77002a);
        c13848v.f77009h[i10] = c18615i0.m90100P();
        long[] jArr = c13848v.f77008g;
        long j10 = c13848v.f77004c;
        jArr[i10] = j10;
        if ((iM73373p & 1) != 0) {
            jArr[i10] = j10 + ((long) c18615i0.m90132u());
        }
        boolean z10 = (iM73373p & 4) != 0;
        int iM90132u2 = c13829c.f76860d;
        if (z10) {
            iM90132u2 = c18615i0.m90132u();
        }
        boolean z11 = (iM73373p & 256) != 0;
        boolean z12 = (iM73373p & 512) != 0;
        boolean z13 = (iM73373p & 1024) != 0;
        boolean z14 = (iM73373p & 2048) != 0;
        long j11 = m73438r(c13846t) ? ((long[]) C18643w0.m90423h(c13846t.f76994j))[0] : 0L;
        int[] iArr = c13848v.f77010i;
        long[] jArr2 = c13848v.f77011j;
        boolean[] zArr = c13848v.f77012k;
        boolean z15 = z14;
        boolean z16 = c13846t.f76986b == 2 && (i11 & 1) != 0;
        int i13 = i12 + c13848v.f77009h[i10];
        boolean z17 = z10;
        long j12 = c13846t.f76987c;
        long j13 = c13848v.f77018q;
        int i14 = i12;
        while (i14 < i13) {
            int iM73433e = m73433e(z11 ? c18615i0.m90132u() : c13829c.f76858b);
            int iM73433e2 = m73433e(z12 ? c18615i0.m90132u() : c13829c.f76859c);
            if (z13) {
                iM90132u = c18615i0.m90132u();
            } else {
                iM90132u = (i14 == 0 && z17) ? iM90132u2 : c13829c.f76860d;
            }
            int i15 = i14;
            long jM90393V0 = C18643w0.m90393V0((((long) (z15 ? c18615i0.m90132u() : 0)) + j13) - j11, 1000000L, j12);
            jArr2[i15] = jM90393V0;
            if (!c13848v.f77019r) {
                jArr2[i15] = jM90393V0 + bVar.f76920d.f77027h;
            }
            iArr[i15] = iM73433e2;
            zArr[i15] = ((iM90132u >> 16) & 1) == 0 && (!z16 || i15 == 0);
            j13 += (long) iM73433e;
            i14 = i15 + 1;
            i13 = i13;
            z16 = z16;
        }
        int i16 = i13;
        c13848v.f77018q = j13;
        return i16;
    }

    /* JADX INFO: renamed from: N */
    public static void m73424N(AbstractC18946d.b bVar, b bVar2, int i10) throws C17555d0 {
        List<AbstractC18946d.c> list = bVar.f96214c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            AbstractC18946d.c cVar = list.get(i13);
            if (cVar.f96212a == 1953658222) {
                C18615i0 c18615i0 = cVar.f96216b;
                c18615i0.m90112a0(12);
                int iM90100P = c18615i0.m90100P();
                if (iM90100P > 0) {
                    i12 += iM90100P;
                    i11++;
                }
            }
        }
        bVar2.f76924h = 0;
        bVar2.f76923g = 0;
        bVar2.f76922f = 0;
        bVar2.f76918b.m73539e(i11, i12);
        int i14 = 0;
        int iM73423M = 0;
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC18946d.c cVar2 = list.get(i15);
            if (cVar2.f96212a == 1953658222) {
                iM73423M = m73423M(bVar2, i14, i10, cVar2.f96216b, iM73423M);
                i14++;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m73425O(C18615i0 c18615i0, C13848v c13848v, byte[] bArr) throws C17555d0 {
        c18615i0.m90112a0(8);
        c18615i0.m90128q(bArr, 0, 16);
        if (Arrays.equals(bArr, f76871Q)) {
            m73416F(c18615i0, 16, c13848v);
        }
    }

    /* JADX INFO: renamed from: P */
    private void m73426P(long j10) throws C17555d0 {
        while (!this.f76901n.isEmpty() && this.f76901n.peek().f96213b == j10) {
            m73448u(this.f76901n.pop());
        }
        m73435h();
    }

    /* JADX INFO: renamed from: Q */
    private boolean m73427Q(InterfaceC15891q interfaceC15891q) throws IOException {
        if (this.f76910w == 0) {
            if (!interfaceC15891q.mo81220e(this.f76900m.m90119f(), 0, 8, true)) {
                return false;
            }
            this.f76910w = 8;
            this.f76900m.m90112a0(0);
            this.f76909v = this.f76900m.m90098N();
            this.f76908u = this.f76900m.m90132u();
        }
        long j10 = this.f76909v;
        if (j10 == 1) {
            interfaceC15891q.readFully(this.f76900m.m90119f(), 8, 8);
            this.f76910w += 8;
            this.f76909v = this.f76900m.m90103S();
        } else if (j10 == 0) {
            long length = interfaceC15891q.getLength();
            if (length == -1 && !this.f76901n.isEmpty()) {
                length = this.f76901n.peek().f96213b;
            }
            if (length != -1) {
                this.f76909v = (length - interfaceC15891q.getPosition()) + ((long) this.f76910w);
            }
        }
        long j11 = this.f76909v;
        int i10 = this.f76910w;
        if (j11 < i10) {
            throw C17555d0.m85646c("Atom size less than header length (unsupported).");
        }
        if (this.f76887O != -1) {
            if (this.f76908u == 1936286840) {
                this.f76897j.m90107W((int) j11);
                System.arraycopy(this.f76900m.m90119f(), 0, this.f76897j.m90119f(), 0, 8);
                interfaceC15891q.readFully(this.f76897j.m90119f(), 8, (int) (this.f76909v - ((long) this.f76910w)));
                this.f76905r.m81200a((C15871g) m73418H(new AbstractC18946d.c(1936286840, this.f76897j).f96216b, interfaceC15891q.mo81221f()).second);
            } else {
                interfaceC15891q.mo81227m((int) (j11 - ((long) i10)), true);
            }
            m73435h();
            return true;
        }
        long position = interfaceC15891q.getPosition() - ((long) this.f76910w);
        int i11 = this.f76908u;
        if ((i11 == 1836019558 || i11 == 1835295092) && !this.f76885M) {
            this.f76882J.mo72505u(new InterfaceC15878j0.b(this.f76874B, position));
            this.f76885M = true;
        }
        if (this.f76908u == 1836019558) {
            int size = this.f76892e.size();
            for (int i12 = 0; i12 < size; i12++) {
                C13848v c13848v = this.f76892e.valueAt(i12).f76918b;
                c13848v.f77003b = position;
                c13848v.f77005d = position;
                c13848v.f77004c = position;
            }
        }
        int i13 = this.f76908u;
        if (i13 == 1835295092) {
            this.f76876D = null;
            this.f76912y = position + this.f76909v;
            this.f76907t = 2;
            return true;
        }
        if (m73428U(i13)) {
            long position2 = interfaceC15891q.getPosition();
            long j12 = this.f76909v;
            long j13 = (position2 + j12) - 8;
            if (j12 != this.f76910w && this.f76908u == 1835365473) {
                m73439s(interfaceC15891q);
            }
            this.f76901n.push(new AbstractC18946d.b(this.f76908u, j13));
            if (this.f76909v == this.f76910w) {
                m73426P(j13);
            } else {
                m73435h();
            }
        } else if (m73429V(this.f76908u)) {
            if (this.f76910w != 8) {
                throw C17555d0.m85646c("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f76909v > 2147483647L) {
                throw C17555d0.m85646c("Leaf atom with length > 2147483647 (unsupported).");
            }
            C18615i0 c18615i0 = new C18615i0((int) this.f76909v);
            System.arraycopy(this.f76900m.m90119f(), 0, c18615i0.m90119f(), 0, 8);
            this.f76911x = c18615i0;
            this.f76907t = 1;
        } else {
            if (this.f76909v > 2147483647L) {
                throw C17555d0.m85646c("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f76911x = null;
            this.f76907t = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: U */
    private static boolean m73428U(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227 || i10 == 1835365473;
    }

    /* JADX INFO: renamed from: V */
    private static boolean m73429V(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m73430b() {
        return new InterfaceC15889p[]{new C13834h(InterfaceC14753s.a.f80380a, 32)};
    }

    /* JADX INFO: renamed from: d */
    private boolean m73432d(C1072a c1072a) {
        if (Objects.equals(c1072a.f4704o, "video/avc")) {
            return (this.f76889b & 64) != 0;
        }
        return Objects.equals(c1072a.f4704o, "video/hevc") && (this.f76889b & 128) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m73433e(int i10) throws C17555d0 {
        if (i10 >= 0) {
            return i10;
        }
        throw C17555d0.m85644a("Unexpected negative value: " + i10, null);
    }

    /* JADX INFO: renamed from: f */
    public static int m73434f(int i10) {
        int i11 = (i10 & 1) != 0 ? 64 : 0;
        return (i10 & 2) != 0 ? i11 | 128 : i11;
    }

    /* JADX INFO: renamed from: h */
    private void m73435h() {
        this.f76907t = 0;
        this.f76910w = 0;
    }

    /* JADX INFO: renamed from: n */
    public static DrmInitData m73436n(List<AbstractC18946d.c> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC18946d.c cVar = list.get(i10);
            if (cVar.f96212a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM90119f = cVar.f96216b.m90119f();
                UUID uuidM73517f = C13842p.m73517f(bArrM90119f);
                if (uuidM73517f == null) {
                    C18642w.m90344i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidM73517f, "video/mp4", bArrM90119f));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* JADX INFO: renamed from: o */
    public static b m73437o(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVarValueAt = sparseArray.valueAt(i10);
            if ((bVarValueAt.f76929m || bVarValueAt.f76922f != bVarValueAt.f76920d.f77021b) && (!bVarValueAt.f76929m || bVarValueAt.f76924h != bVarValueAt.f76918b.f77006e)) {
                long jM73457d = bVarValueAt.m73457d();
                if (jM73457d < j10) {
                    bVar = bVarValueAt;
                    j10 = jM73457d;
                }
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m73438r(C13846t c13846t) {
        long[] jArr = c13846t.f76993i;
        if (jArr != null && jArr.length == 1 && c13846t.f76994j != null) {
            long j10 = jArr[0];
            if (j10 == 0 || C18643w0.m90393V0(j10, 1000000L, c13846t.f76988d) + C18643w0.m90393V0(c13846t.f76994j[0], 1000000L, c13846t.f76987c) >= c13846t.f76989e) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    private void m73439s(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f76897j.m90107W(8);
        interfaceC15891q.mo81226k(this.f76897j.m90119f(), 0, 8);
        C13828b.m73364g(this.f76897j);
        interfaceC15891q.mo81224i(this.f76897j.m90120g());
        interfaceC15891q.mo81219d();
    }

    /* JADX INFO: renamed from: R */
    public final void m73440R(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10 = (int) (this.f76909v - ((long) this.f76910w));
        C18615i0 c18615i0 = this.f76911x;
        if (c18615i0 != null) {
            interfaceC15891q.readFully(c18615i0.m90119f(), 8, i10);
            m73450w(new AbstractC18946d.c(this.f76908u, c18615i0), interfaceC15891q);
        } else {
            interfaceC15891q.mo81224i(i10);
        }
        m73426P(interfaceC15891q.getPosition());
    }

    /* JADX INFO: renamed from: S */
    public final void m73441S(InterfaceC15891q interfaceC15891q) throws IOException {
        int size = this.f76892e.size();
        long j10 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i10 = 0; i10 < size; i10++) {
            C13848v c13848v = this.f76892e.valueAt(i10).f76918b;
            if (c13848v.f77017p) {
                long j11 = c13848v.f77005d;
                if (j11 < j10) {
                    bVarValueAt = this.f76892e.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f76907t = 3;
            return;
        }
        int position = (int) (j10 - interfaceC15891q.getPosition());
        if (position < 0) {
            throw C17555d0.m85644a("Offset to encryption data was negative.", null);
        }
        interfaceC15891q.mo81224i(position);
        bVarValueAt.f76918b.m73535a(interfaceC15891q);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX INFO: renamed from: T */
    public final boolean m73442T(InterfaceC15891q interfaceC15891q) throws IOException {
        int iM81267e;
        int iM92083o;
        b bVarM73437o = this.f76876D;
        if (bVarM73437o == null) {
            bVarM73437o = m73437o(this.f76892e);
            if (bVarM73437o == null) {
                int position = (int) (this.f76912y - interfaceC15891q.getPosition());
                if (position < 0) {
                    throw C17555d0.m85644a("Offset to end of mdat was negative.", null);
                }
                interfaceC15891q.mo81224i(position);
                m73435h();
                return false;
            }
            int iM73457d = (int) (bVarM73437o.m73457d() - interfaceC15891q.getPosition());
            if (iM73457d < 0) {
                C18642w.m90344i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM73457d = 0;
            }
            interfaceC15891q.mo81224i(iM73457d);
            this.f76876D = bVarM73437o;
        }
        if (this.f76907t == 3) {
            this.f76877E = bVarM73437o.m73459f();
            this.f76880H = !m73432d(bVarM73437o.f76920d.f77020a.f76991g);
            if (bVarM73437o.f76922f < bVarM73437o.f76925i) {
                interfaceC15891q.mo81224i(this.f76877E);
                bVarM73437o.m73466m();
                if (!bVarM73437o.m73461h()) {
                    this.f76876D = null;
                }
                this.f76907t = 3;
                return true;
            }
            if (bVarM73437o.f76920d.f77020a.f76992h == 1) {
                this.f76877E -= 8;
                interfaceC15891q.mo81224i(8);
            }
            boolean zEquals = "audio/ac4".equals(bVarM73437o.f76920d.f77020a.f76991g.f4704o);
            int i10 = this.f76877E;
            if (zEquals) {
                this.f76878F = bVarM73437o.m73462i(i10, 7);
                C15863c.m81120b(this.f76877E, this.f76897j);
                bVarM73437o.f76917a.m81268f(this.f76897j, 7);
                this.f76878F += 7;
            } else {
                this.f76878F = bVarM73437o.m73462i(i10, 0);
            }
            this.f76877E += this.f76878F;
            this.f76907t = 4;
            this.f76879G = 0;
        }
        C13846t c13846t = bVarM73437o.f76920d.f77020a;
        InterfaceC15888o0 interfaceC15888o0 = bVarM73437o.f76917a;
        long jM73458e = bVarM73437o.m73458e();
        C18627o0 c18627o0 = this.f76898k;
        if (c18627o0 != null) {
            jM73458e = c18627o0.m90225a(jM73458e);
        }
        if (c13846t.f76995k == 0) {
            while (true) {
                int i11 = this.f76878F;
                int i12 = this.f76877E;
                if (i11 >= i12) {
                    break;
                }
                this.f76878F += interfaceC15888o0.m81267e(interfaceC15891q, i12 - i11, false);
            }
        } else {
            byte[] bArrM90119f = this.f76894g.m90119f();
            bArrM90119f[0] = 0;
            bArrM90119f[1] = 0;
            bArrM90119f[2] = 0;
            int i13 = 4 - c13846t.f76995k;
            while (this.f76878F < this.f76877E) {
                int i14 = this.f76879G;
                if (i14 == 0) {
                    if (this.f76884L.length > 0 || !this.f76880H) {
                        iM92083o = C18949g.m92083o(c13846t.f76991g);
                        if (c13846t.f76995k + iM92083o > this.f76877E - this.f76878F) {
                            iM92083o = 0;
                        }
                    } else {
                        iM92083o = 0;
                    }
                    interfaceC15891q.readFully(bArrM90119f, i13, c13846t.f76995k + iM92083o);
                    this.f76894g.m90112a0(0);
                    int iM90132u = this.f76894g.m90132u();
                    if (iM90132u < 0) {
                        throw C17555d0.m85644a("Invalid NAL length", null);
                    }
                    this.f76879G = iM90132u - iM92083o;
                    this.f76893f.m90112a0(0);
                    interfaceC15888o0.m81268f(this.f76893f, 4);
                    this.f76878F += 4;
                    this.f76877E += i13;
                    this.f76881I = this.f76884L.length > 0 && iM92083o > 0 && C18949g.m92082n(c13846t.f76991g, bArrM90119f[4]);
                    interfaceC15888o0.m81268f(this.f76894g, iM92083o);
                    this.f76878F += iM92083o;
                    if (iM92083o > 0 && !this.f76880H && C18949g.m92079k(bArrM90119f, 4, iM92083o, c13846t.f76991g)) {
                        this.f76880H = true;
                    }
                } else {
                    if (this.f76881I) {
                        this.f76895h.m90107W(i14);
                        interfaceC15891q.readFully(this.f76895h.m90119f(), 0, this.f76879G);
                        interfaceC15888o0.m81268f(this.f76895h, this.f76879G);
                        iM81267e = this.f76879G;
                        int iM92068L = C18949g.m92068L(this.f76895h.m90119f(), this.f76895h.m90121j());
                        this.f76895h.m90112a0(0);
                        this.f76895h.m90110Z(iM92068L);
                        int i15 = c13846t.f76991g.f4706q;
                        C18952j c18952j = this.f76903p;
                        if (i15 != -1) {
                            int iM92123f = c18952j.m92123f();
                            int i16 = c13846t.f76991g.f4706q;
                            if (iM92123f != i16) {
                                this.f76903p.m92124g(i16);
                            }
                        } else if (c18952j.m92123f() != 0) {
                            this.f76903p.m92124g(0);
                        }
                        this.f76903p.m92118a(jM73458e, this.f76895h);
                        if ((bVarM73437o.m73456c() & 4) != 0) {
                            this.f76903p.m92121d();
                        }
                    } else {
                        iM81267e = interfaceC15888o0.m81267e(interfaceC15891q, i14, false);
                    }
                    this.f76878F += iM81267e;
                    this.f76879G -= iM81267e;
                }
            }
        }
        int iM73456c = bVarM73437o.m73456c();
        if (!this.f76880H) {
            iM73456c |= 67108864;
        }
        int i17 = iM73456c;
        C13847u c13847uM73460g = bVarM73437o.m73460g();
        interfaceC15888o0.mo72593b(jM73458e, i17, this.f76877E, 0, c13847uM73460g != null ? c13847uM73460g.f76999c : null);
        m73453z(jM73458e);
        if (!bVarM73437o.m73461h()) {
            this.f76876D = null;
        }
        this.f76907t = 3;
        return true;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        int size = this.f76892e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f76892e.valueAt(i10).m73464k();
        }
        this.f76902o.clear();
        this.f76913z = 0;
        this.f76903p.m92119b();
        this.f76873A = j11;
        this.f76901n.clear();
        m73435h();
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        if ((this.f76889b & 32) == 0) {
            interfaceC15893r = new C14754t(interfaceC15893r, this.f76888a);
        }
        this.f76882J = interfaceC15893r;
        m73435h();
        m73446q();
        C13846t c13846t = this.f76890c;
        if (c13846t != null) {
            C1072a.b bVarM5405b = c13846t.f76991g.m5405b();
            bVarM5405b.m5461W(C13837k.m73481a(this.f76890c.f76991g));
            this.f76892e.put(0, new b(this.f76882J.mo72503l(0, this.f76890c.f76986b), new C13849w(this.f76890c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new C13829c(0, 0, 0, 0), bVarM5405b.m5454P()));
            this.f76882J.mo72500j();
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        InterfaceC15886n0 interfaceC15886n0M73529b = C13845s.m73529b(interfaceC15891q);
        this.f76906s = interfaceC15886n0M73529b != null ? AbstractC15407z.m79720D(interfaceC15886n0M73529b) : AbstractC15407z.m79719C();
        return interfaceC15886n0M73529b == null;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        while (true) {
            int i10 = this.f76907t;
            if (i10 != 0) {
                if (i10 == 1) {
                    m73440R(interfaceC15891q);
                } else if (i10 == 2) {
                    m73441S(interfaceC15891q);
                } else if (m73442T(interfaceC15891q)) {
                    return 0;
                }
            } else if (!m73427Q(interfaceC15891q)) {
                long j10 = this.f76887O;
                if (j10 == -1) {
                    this.f76903p.m92121d();
                    return -1;
                }
                c15876i0.f84255a = j10;
                this.f76887O = -1L;
                this.f76882J.mo72505u(this.f76905r.m81201b());
                this.f76886N = true;
                return 1;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final C13829c m73444m(SparseArray<C13829c> sparseArray, int i10) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (C13829c) C18598a.m90016e(sparseArray.get(i10));
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC15407z<InterfaceC15886n0> mo73443k() {
        return this.f76906s;
    }

    /* JADX INFO: renamed from: q */
    public final void m73446q() {
        int i10;
        InterfaceC15888o0[] interfaceC15888o0Arr = new InterfaceC15888o0[2];
        this.f76883K = interfaceC15888o0Arr;
        InterfaceC15888o0 interfaceC15888o0 = this.f76904q;
        int i11 = 0;
        if (interfaceC15888o0 != null) {
            interfaceC15888o0Arr[0] = interfaceC15888o0;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f76889b & 4) != 0) {
            interfaceC15888o0Arr[i10] = this.f76882J.mo72503l(100, 5);
            i12 = 101;
            i10++;
        }
        InterfaceC15888o0[] interfaceC15888o0Arr2 = (InterfaceC15888o0[]) C18643w0.m90381P0(this.f76883K, i10);
        this.f76883K = interfaceC15888o0Arr2;
        for (InterfaceC15888o0 interfaceC15888o1 : interfaceC15888o0Arr2) {
            interfaceC15888o1.mo72592a(f76872R);
        }
        this.f76884L = new InterfaceC15888o0[this.f76891d.size()];
        while (i11 < this.f76884L.length) {
            InterfaceC15888o0 interfaceC15888o0Mo72503l = this.f76882J.mo72503l(i12, 3);
            interfaceC15888o0Mo72503l.mo72592a(this.f76891d.get(i11));
            this.f76884L[i11] = interfaceC15888o0Mo72503l;
            i11++;
            i12++;
        }
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    /* JADX INFO: renamed from: t */
    public C13846t m73447t(C13846t c13846t) {
        return c13846t;
    }

    /* JADX INFO: renamed from: u */
    public final void m73448u(AbstractC18946d.b bVar) throws C17555d0 {
        int i10 = bVar.f96212a;
        if (i10 == 1836019574) {
            m73452y(bVar);
        } else if (i10 == 1836019558) {
            m73451x(bVar);
        } else {
            if (this.f76901n.isEmpty()) {
                return;
            }
            this.f76901n.peek().m92053b(bVar);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m73449v(C18615i0 c18615i0) {
        String str;
        String str2;
        long jM90393V0;
        long jM90393V1;
        long jM90098N;
        long jM90225a;
        if (this.f76883K.length == 0) {
            return;
        }
        c18615i0.m90112a0(8);
        int iM73374q = C13828b.m73374q(c18615i0.m90132u());
        if (iM73374q == 0) {
            str = (String) C18598a.m90016e(c18615i0.m90090F());
            str2 = (String) C18598a.m90016e(c18615i0.m90090F());
            long jM90098N2 = c18615i0.m90098N();
            jM90393V0 = C18643w0.m90393V0(c18615i0.m90098N(), 1000000L, jM90098N2);
            long j10 = this.f76875C;
            long j11 = j10 != -9223372036854775807L ? j10 + jM90393V0 : -9223372036854775807L;
            jM90393V1 = C18643w0.m90393V0(c18615i0.m90098N(), 1000L, jM90098N2);
            jM90098N = c18615i0.m90098N();
            jM90225a = j11;
        } else {
            if (iM73374q != 1) {
                C18642w.m90344i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iM73374q);
                return;
            }
            long jM90098N3 = c18615i0.m90098N();
            jM90225a = C18643w0.m90393V0(c18615i0.m90103S(), 1000000L, jM90098N3);
            long jM90393V2 = C18643w0.m90393V0(c18615i0.m90098N(), 1000L, jM90098N3);
            long jM90098N4 = c18615i0.m90098N();
            str = (String) C18598a.m90016e(c18615i0.m90090F());
            str2 = (String) C18598a.m90016e(c18615i0.m90090F());
            jM90393V1 = jM90393V2;
            jM90098N = jM90098N4;
            jM90393V0 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[c18615i0.m90111a()];
        c18615i0.m90128q(bArr, 0, c18615i0.m90111a());
        C18615i0 c18615i1 = new C18615i0(this.f76899l.m94567a(new C19934a(str3, str4, jM90393V1, jM90098N, bArr)));
        int iM90111a = c18615i1.m90111a();
        for (InterfaceC15888o0 interfaceC15888o0 : this.f76883K) {
            c18615i1.m90112a0(0);
            interfaceC15888o0.m81268f(c18615i1, iM90111a);
        }
        ArrayDeque<a> arrayDeque = this.f76902o;
        if (jM90225a == -9223372036854775807L) {
            arrayDeque.addLast(new a(jM90393V0, true, iM90111a));
            this.f76913z += iM90111a;
            return;
        }
        if (!arrayDeque.isEmpty()) {
            this.f76902o.addLast(new a(jM90225a, false, iM90111a));
            this.f76913z += iM90111a;
            return;
        }
        C18627o0 c18627o0 = this.f76898k;
        if (c18627o0 != null && !c18627o0.m90231g()) {
            this.f76902o.addLast(new a(jM90225a, false, iM90111a));
            this.f76913z += iM90111a;
            return;
        }
        C18627o0 c18627o1 = this.f76898k;
        if (c18627o1 != null) {
            jM90225a = c18627o1.m90225a(jM90225a);
        }
        long j12 = jM90225a;
        for (InterfaceC15888o0 interfaceC15888o1 : this.f76883K) {
            interfaceC15888o1.mo72593b(j12, 1, iM90111a, 0, null);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m73450w(AbstractC18946d.c cVar, InterfaceC15891q interfaceC15891q) throws IOException {
        if (!this.f76901n.isEmpty()) {
            this.f76901n.peek().m92054c(cVar);
            return;
        }
        int i10 = cVar.f96212a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                m73449v(cVar.f96216b);
                return;
            }
            return;
        }
        Pair<Long, C15871g> pairM73418H = m73418H(cVar.f96216b, interfaceC15891q.getPosition());
        this.f76905r.m81200a((C15871g) pairM73418H.second);
        if (!this.f76885M) {
            this.f76875C = ((Long) pairM73418H.first).longValue();
            this.f76882J.mo72505u((InterfaceC15878j0) pairM73418H.second);
            this.f76885M = true;
        } else {
            if ((this.f76889b & 256) == 0 || this.f76886N || this.f76905r.m81202c() <= 1) {
                return;
            }
            this.f76887O = interfaceC15891q.getPosition();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m73451x(AbstractC18946d.b bVar) throws C17555d0 {
        m73412B(bVar, this.f76892e, this.f76890c != null, this.f76889b, this.f76896i);
        DrmInitData drmInitDataM73436n = m73436n(bVar.f96214c);
        if (drmInitDataM73436n != null) {
            int size = this.f76892e.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f76892e.valueAt(i10).m73467n(drmInitDataM73436n);
            }
        }
        if (this.f76873A != -9223372036854775807L) {
            int size2 = this.f76892e.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f76892e.valueAt(i11).m73465l(this.f76873A);
            }
            this.f76873A = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m73452y(AbstractC18946d.b bVar) throws C17555d0 {
        int i10 = 0;
        C18598a.m90019h(this.f76890c == null, "Unexpected moov box.");
        DrmInitData drmInitDataM73436n = m73436n(bVar.f96214c);
        AbstractC18946d.b bVar2 = (AbstractC18946d.b) C18598a.m90016e(bVar.m92055d(1836475768));
        SparseArray<C13829c> sparseArray = new SparseArray<>();
        int size = bVar2.f96214c.size();
        long jM73411A = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC18946d.c cVar = bVar2.f96214c.get(i11);
            int i12 = cVar.f96212a;
            if (i12 == 1953654136) {
                Pair<Integer, C13829c> pairM73422L = m73422L(cVar.f96216b);
                sparseArray.put(((Integer) pairM73422L.first).intValue(), (C13829c) pairM73422L.second);
            } else if (i12 == 1835362404) {
                jM73411A = m73411A(cVar.f96216b);
            }
        }
        AbstractC18946d.b bVarM92055d = bVar.m92055d(1835365473);
        C17593z c17593zM73352I = null;
        C17593z c17593zM73378u = bVarM92055d != null ? C13828b.m73378u(bVarM92055d) : null;
        C15862b0 c15862b0 = new C15862b0();
        AbstractC18946d.c cVarM92056e = bVar.m92056e(1969517665);
        if (cVarM92056e != null) {
            c17593zM73352I = C13828b.m73352I(cVarM92056e);
            c15862b0.m81118c(c17593zM73352I);
        }
        C17593z c17593z = c17593zM73352I;
        C17593z c17593z2 = new C17593z(C13828b.m73380w(((AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1836476516))).f96216b));
        List<C13849w> listM73351H = C13828b.m73351H(bVar, c15862b0, jM73411A, drmInitDataM73436n, (this.f76889b & 16) != 0, false, new InterfaceC14884g() { // from class: g4.e
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return this.f76868a.m73447t((C13846t) obj);
            }
        });
        int size2 = listM73351H.size();
        if (this.f76892e.size() != 0) {
            C18598a.m90018g(this.f76892e.size() == size2);
            while (i10 < size2) {
                C13849w c13849w = listM73351H.get(i10);
                C13846t c13846t = c13849w.f77020a;
                this.f76892e.get(c13846t.f76985a).m73463j(c13849w, m73444m(sparseArray, c13846t.f76985a));
                i10++;
            }
            return;
        }
        String strM73482b = C13837k.m73482b(listM73351H);
        while (i10 < size2) {
            C13849w c13849w2 = listM73351H.get(i10);
            C13846t c13846t2 = c13849w2.f77020a;
            InterfaceC15888o0 interfaceC15888o0Mo72503l = this.f76882J.mo72503l(i10, c13846t2.f76986b);
            interfaceC15888o0Mo72503l.m81266d(c13846t2.f76989e);
            C1072a.b bVarM5405b = c13846t2.f76991g.m5405b();
            bVarM5405b.m5461W(strM73482b);
            C13836j.m73479l(c13846t2.f76986b, c15862b0, bVarM5405b);
            C13836j.m73480m(c13846t2.f76986b, c17593zM73378u, bVarM5405b, c13846t2.f76991g.f4701l, c17593z, c17593z2);
            this.f76892e.put(c13846t2.f76985a, new b(interfaceC15888o0Mo72503l, c13849w2, m73444m(sparseArray, c13846t2.f76985a), bVarM5405b.m5454P()));
            this.f76874B = Math.max(this.f76874B, c13846t2.f76989e);
            i10++;
            c15862b0 = c15862b0;
        }
        this.f76882J.mo72500j();
    }

    /* JADX INFO: renamed from: z */
    public final void m73453z(long j10) {
        while (!this.f76902o.isEmpty()) {
            a aVarRemoveFirst = this.f76902o.removeFirst();
            this.f76913z -= aVarRemoveFirst.f76916c;
            long jM90225a = aVarRemoveFirst.f76914a;
            if (aVarRemoveFirst.f76915b) {
                jM90225a += j10;
            }
            C18627o0 c18627o0 = this.f76898k;
            if (c18627o0 != null) {
                jM90225a = c18627o0.m90225a(jM90225a);
            }
            long j11 = jM90225a;
            for (InterfaceC15888o0 interfaceC15888o0 : this.f76883K) {
                interfaceC15888o0.mo72593b(j11, 1, aVarRemoveFirst.f76916c, this.f76913z, null);
            }
        }
    }

    public C13834h(InterfaceC14753s.a aVar, int i10) {
        this(aVar, i10, null, null, AbstractC15407z.m79719C(), null);
    }
}

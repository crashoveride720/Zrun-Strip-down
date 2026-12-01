package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rz5 implements gy5, InterfaceC8919e6, InterfaceC9137k1, InterfaceC9324p1, b06 {

    /* JADX INFO: renamed from: I */
    public static final Map f55916I;

    /* JADX INFO: renamed from: J */
    public static final lv5 f55917J;

    /* JADX INFO: renamed from: A */
    public pz5 f55918A;

    /* JADX INFO: renamed from: B */
    public InterfaceC8920e7 f55919B;

    /* JADX INFO: renamed from: C */
    public long f55920C;

    /* JADX INFO: renamed from: D */
    public boolean f55921D;

    /* JADX INFO: renamed from: F */
    public int f55923F;

    /* JADX INFO: renamed from: G */
    public boolean f55924G;

    /* JADX INFO: renamed from: H */
    public boolean f55925H;

    /* JADX INFO: renamed from: a */
    public final Uri f55926a;

    /* JADX INFO: renamed from: b */
    public final ux4 f55927b;

    /* JADX INFO: renamed from: c */
    public final iv5 f55928c;

    /* JADX INFO: renamed from: d */
    public final ty5 f55929d;

    /* JADX INFO: renamed from: e */
    public final dv5 f55930e;

    /* JADX INFO: renamed from: f */
    public final hz5 f55931f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC9659y0 f55932g;

    /* JADX INFO: renamed from: h */
    public final long f55933h;

    /* JADX INFO: renamed from: i */
    public final long f55934i;

    /* JADX INFO: renamed from: k */
    public final dz5 f55936k;

    /* JADX INFO: renamed from: r */
    public fy5 f55943r;

    /* JADX INFO: renamed from: s */
    public C9145k9 f55944s;

    /* JADX INFO: renamed from: w */
    public boolean f55948w;

    /* JADX INFO: renamed from: x */
    public boolean f55949x;

    /* JADX INFO: renamed from: y */
    public boolean f55950y;

    /* JADX INFO: renamed from: z */
    public boolean f55951z;

    /* JADX INFO: renamed from: j */
    public final C9436s1 f55935j = new C9436s1("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: l */
    public final du1 f55937l = new du1(zp1.f61197a);

    /* JADX INFO: renamed from: m */
    public final Runnable f55938m = new Runnable() { // from class: com.google.android.gms.internal.ads.mz5
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.f52937a.m55380r();
        }
    };

    /* JADX INFO: renamed from: n */
    public final Runnable f55939n = new Runnable() { // from class: com.google.android.gms.internal.ads.jz5
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.f51051a.m55381s();
        }
    };

    /* JADX INFO: renamed from: o */
    public final Handler f55940o = m93.m52683D(null);

    /* JADX INFO: renamed from: v */
    public oz5[] f55947v = new oz5[0];

    /* JADX INFO: renamed from: u */
    public c06[] f55946u = new c06[0];

    /* JADX INFO: renamed from: t */
    public fz5[] f55945t = new fz5[0];

    /* JADX INFO: renamed from: p */
    public final List f55941p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public final iz5 f55942q = new iz5();

    /* JADX INFO: renamed from: E */
    public int f55922E = 1;

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        f55916I = Collections.unmodifiableMap(map);
        gt5 gt5Var = new gt5();
        gt5Var.m49949A("icy");
        gt5Var.m50022u0("application/x-icy");
        f55917J = gt5Var.m50013q();
    }

    public rz5(Uri uri, ux4 ux4Var, dz5 dz5Var, iv5 iv5Var, dv5 dv5Var, C9100j1 c9100j1, ty5 ty5Var, hz5 hz5Var, InterfaceC9659y0 interfaceC9659y0, String str, int i10, boolean z10, int i11, lv5 lv5Var, long j10, InterfaceExecutorC9660y1 interfaceExecutorC9660y1) {
        this.f55926a = uri;
        this.f55927b = ux4Var;
        this.f55928c = iv5Var;
        this.f55930e = dv5Var;
        this.f55929d = ty5Var;
        this.f55931f = hz5Var;
        this.f55932g = interfaceC9659y0;
        this.f55933h = i10;
        this.f55936k = dz5Var;
        this.f55934i = j10;
    }

    /* JADX INFO: renamed from: P */
    private final void m55358P() {
        g64.m49637h(this.f55949x);
        this.f55918A.getClass();
        this.f55919B.getClass();
    }

    /* JADX INFO: renamed from: R */
    public static int m55359R(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 != 3) {
            return i10 != 4 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ long m55360C() {
        return this.f55933h;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ Runnable m55361D() {
        return this.f55939n;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ Handler m55362E() {
        return this.f55940o;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ C9145k9 m55363F() {
        return this.f55944s;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m55364G(C9145k9 c9145k9) {
        this.f55944s = c9145k9;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long m55365H() {
        return this.f55920C;
    }

    /* JADX INFO: renamed from: I */
    public final void m55366I(int i10) {
        m55358P();
        boolean[] zArrM54499d = this.f55918A.m54499d();
        if (zArrM54499d[i10]) {
            return;
        }
        lv5 lv5VarM58391a = this.f55918A.m54496a().m53225a(i10).m58391a(0);
        this.f55929d.m56372h(new ey5(1, C9676yh.m58228f(lv5VarM58391a.f52281p), lv5VarM58391a, 0, null, m93.m52698S(this.f55942q.m51021i()), -9223372036854775807L));
        zArrM54499d[i10] = true;
    }

    /* JADX INFO: renamed from: J */
    public final void m55367J(int i10) {
        m55358P();
        iz5 iz5Var = this.f55942q;
        if (iz5Var.m51016d()) {
            if ((!this.f55950y || this.f55918A.m54497b()[i10]) && !this.f55946u[i10].m47472P(false)) {
                iz5Var.m51036x();
                for (c06 c06Var : this.f55946u) {
                    c06Var.m47458B(false);
                }
                fy5 fy5Var = this.f55943r;
                fy5Var.getClass();
                fy5Var.mo46717n(this);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC9293o7 m55368K(oz5 oz5Var) {
        int length = this.f55946u.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (oz5Var.equals(this.f55947v[i10])) {
                return this.f55946u[i10];
            }
        }
        if (this.f55948w) {
            int i11 = oz5Var.f54144a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 55);
            sb2.append("Extractor added new track (id=");
            sb2.append(i11);
            sb2.append(") after finishing tracks.");
            t82.m56035c("ProgressiveMediaPeriod", sb2.toString());
            return new C9664y5();
        }
        c06 c06Var = new c06(this.f55932g, this.f55928c, this.f55930e);
        fz5 fz5Var = new fz5(c06Var);
        c06Var.m47484j(this);
        int i12 = length + 1;
        oz5[] oz5VarArr = (oz5[]) Arrays.copyOf(this.f55947v, i12);
        oz5VarArr[length] = oz5Var;
        String str = m93.f52494a;
        this.f55947v = oz5VarArr;
        c06[] c06VarArr = (c06[]) Arrays.copyOf(this.f55946u, i12);
        c06VarArr[length] = c06Var;
        this.f55946u = c06VarArr;
        fz5[] fz5VarArr = (fz5[]) Arrays.copyOf(this.f55945t, i12);
        fz5VarArr[length] = fz5Var;
        this.f55945t = fz5VarArr;
        return fz5Var;
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void m55380r() {
        int i10;
        if (this.f55925H || this.f55949x || !this.f55948w || this.f55919B == null) {
            return;
        }
        for (c06 c06Var : this.f55946u) {
            if (c06Var.m47468L() == null) {
                return;
            }
        }
        this.f55937l.m48364b();
        int length = this.f55946u.length;
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            lv5 lv5VarM47468L = this.f55946u[i13].m47468L();
            lv5VarM47468L.getClass();
            int iM58228f = C9676yh.m58228f(lv5VarM47468L.f52281p);
            int iM55359R = m55359R(iM58228f);
            int iM55359R2 = m55359R(i11);
            if (iM55359R > iM55359R2) {
                i11 = iM58228f;
            }
            if (iM55359R > iM55359R2) {
                i12 = i13;
            }
        }
        C9691yw[] c9691ywArr = new C9691yw[length];
        boolean[] zArr = new boolean[length];
        for (int i14 = 0; i14 < length; i14++) {
            lv5 lv5VarM47468L2 = this.f55946u[i14].m47468L();
            lv5VarM47468L2.getClass();
            String str = lv5VarM47468L2.f52281p;
            boolean zM58223a = C9676yh.m58223a(str);
            boolean z10 = zM58223a || C9676yh.m58224b(str);
            zArr[i14] = z10;
            this.f55950y = z10 | this.f55950y;
            this.f55951z = this.f55934i != -9223372036854775807L && length == 1 && C9676yh.m58225c(str);
            C9145k9 c9145k9 = this.f55944s;
            if (c9145k9 != null) {
                if (zM58223a || this.f55947v[i14].f54145b) {
                    C9524ue c9524ue = lv5VarM47468L2.f52277l;
                    C9524ue c9524ue2 = c9524ue == null ? new C9524ue(-9223372036854775807L, c9145k9) : c9524ue.m56548g(c9145k9);
                    gt5 gt5VarM52485a = lv5VarM47468L2.m52485a();
                    gt5VarM52485a.m50016r0(c9524ue2);
                    lv5VarM47468L2 = gt5VarM52485a.m50013q();
                }
                if (zM58223a && lv5VarM47468L2.f52273h == -1 && lv5VarM47468L2.f52274i == -1 && (i10 = c9145k9.f51234a) != -1) {
                    gt5 gt5VarM52485a2 = lv5VarM47468L2.m52485a();
                    gt5VarM52485a2.m50010o0(i10);
                    lv5VarM47468L2 = gt5VarM52485a2.m50013q();
                }
            }
            lv5 lv5VarM52486b = lv5VarM47468L2.m52486b(this.f55928c.mo49461a(lv5VarM47468L2));
            if (i14 != i12) {
                gt5 gt5VarM52485a3 = lv5VarM52486b.m52485a();
                gt5VarM52485a3.m50018s0(Integer.toString(i12));
                lv5VarM52486b = gt5VarM52485a3.m50013q();
            }
            c9691ywArr[i14] = new C9691yw(Integer.toString(i14), lv5VarM52486b);
            this.f55946u[i14].m47460D(Long.MIN_VALUE);
        }
        this.f55918A = new pz5(new n06(c9691ywArr), zArr);
        if (this.f55951z && this.f55920C == -9223372036854775807L) {
            this.f55920C = this.f55934i;
            this.f55919B = new ez5(this, this.f55919B);
        }
        this.f55931f.mo50505g(this.f55920C, this.f55919B, this.f55921D);
        this.f55949x = true;
        fy5 fy5Var = this.f55943r;
        fy5Var.getClass();
        fy5Var.mo46714k(this);
    }

    /* JADX INFO: renamed from: M */
    public final void m55370M() {
        iz5 iz5Var = this.f55942q;
        boolean zM51019g = iz5Var.m51019g();
        long jM51020h = zM51019g ? iz5Var.m51020h() : -9223372036854775807L;
        iz5Var.m51031s(this.f55949x, Long.MIN_VALUE, this.f55920C, m55371N());
        if (iz5Var.m51013a()) {
            return;
        }
        gz5 gz5Var = new gz5(this, this.f55926a, this.f55927b, this.f55936k, this, this.f55937l);
        if (this.f55949x) {
            int i10 = 0;
            if (zM51019g) {
                InterfaceC8920e7 interfaceC8920e7 = this.f55919B;
                interfaceC8920e7.getClass();
                gz5Var.m50122b(interfaceC8920e7.mo46908a(jM51020h).f45161a.f47381b, jM51020h);
                c06[] c06VarArr = this.f55946u;
                int length = c06VarArr.length;
                while (i10 < length) {
                    c06VarArr[i10].m47459C(jM51020h);
                    i10++;
                }
            } else {
                m55358P();
                g64.m49637h(this.f55923F > 0);
                int i11 = 0;
                long jM51021i = Long.MAX_VALUE;
                while (true) {
                    if (i11 >= this.f55946u.length) {
                        g64.m49637h(jM51021i != Long.MAX_VALUE);
                        break;
                    }
                    if (this.f55918A.m54498c()[i11] && (this.f55918A.m54497b()[i11] || !this.f55918A.m54500e())) {
                        long jM47469M = this.f55946u[i11].m47469M();
                        if (jM47469M == Long.MIN_VALUE) {
                            jM51021i = iz5Var.m51021i();
                            break;
                        }
                        jM51021i = Math.min(jM51021i, jM47469M);
                    }
                    i11++;
                }
                InterfaceC8920e7 interfaceC8920e8 = this.f55919B;
                interfaceC8920e8.getClass();
                C8958f7 c8958f7 = interfaceC8920e8.mo46908a(jM51021i).f45161a;
                gz5Var.m50122b(c8958f7.f47381b, c8958f7.f47380a);
                c06[] c06VarArr2 = this.f55946u;
                int length2 = c06VarArr2.length;
                while (i10 < length2) {
                    c06VarArr2[i10].m47461E();
                    i10++;
                }
            }
        }
        this.f55935j.m55389c(gz5Var, this, C9100j1.m51059a(this.f55922E));
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: M0 */
    public final void mo46702M0() throws IOException {
        m55376U();
        if (this.f55942q.m51013a() && !this.f55949x) {
            throw C8896dj.m48237b("Loading finished before preparation is complete.", null);
        }
    }

    /* JADX INFO: renamed from: N */
    public final int m55371N() {
        int iM47462F = 0;
        for (c06 c06Var : this.f55946u) {
            iM47462F += c06Var.m47462F();
        }
        return iM47462F;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX INFO: renamed from: O */
    public final long m55372O(boolean z10) {
        int i10 = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            c06[] c06VarArr = this.f55946u;
            if (i10 >= c06VarArr.length) {
                return jMax;
            }
            if (z10) {
                jMax = Math.max(jMax, c06VarArr[i10].m47469M());
            } else {
                pz5 pz5Var = this.f55918A;
                pz5Var.getClass();
                if (pz5Var.m54498c()[i10]) {
                    jMax = Math.max(jMax, c06VarArr[i10].m47469M());
                }
            }
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: O0 */
    public final n06 mo46703O0() {
        m55358P();
        return this.f55918A.m54496a();
    }

    /* JADX INFO: renamed from: Q */
    public final void m55373Q() {
        if (this.f55949x) {
            for (c06 c06Var : this.f55946u) {
                c06Var.m47464H();
            }
        }
        this.f55935j.m55392f(this);
        this.f55940o.removeCallbacksAndMessages(null);
        this.f55943r = null;
        this.f55925H = true;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m55374S(int i10) {
        iz5 iz5Var = this.f55942q;
        return !iz5Var.m51024l() && this.f55946u[i10].m47472P(iz5Var.m51013a());
    }

    /* JADX INFO: renamed from: T */
    public final void m55375T(int i10) throws IOException {
        this.f55946u[i10].m47465I();
        m55376U();
    }

    /* JADX INFO: renamed from: U */
    public final void m55376U() throws IOException {
        this.f55935j.m55393g(C9100j1.m51059a(this.f55922E));
    }

    /* JADX INFO: renamed from: V */
    public final int m55377V(int i10, dm5 dm5Var, wi5 wi5Var, int i11) {
        iz5 iz5Var = this.f55942q;
        if (iz5Var.m51024l()) {
            return -3;
        }
        m55366I(i10);
        int iM47473Q = this.f55946u[i10].m47473Q(dm5Var, wi5Var, i11, iz5Var.m51013a());
        if (iM47473Q == -3) {
            m55367J(i10);
        }
        return iM47473Q;
    }

    /* JADX INFO: renamed from: W */
    public final int m55378W(int i10, long j10) {
        iz5 iz5Var = this.f55942q;
        if (iz5Var.m51024l()) {
            return 0;
        }
        m55366I(i10);
        c06 c06Var = this.f55946u[i10];
        int iM47476T = c06Var.m47476T(j10, iz5Var.m51013a());
        c06Var.m47477U(iM47476T);
        if (iM47476T != 0) {
            return iM47476T;
        }
        m55367J(i10);
        return 0;
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC9293o7 m55379X() {
        return m55368K(new oz5(0, true));
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: a */
    public final void mo46704a(long j10) {
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: b */
    public final void mo46705b(long j10, boolean z10) {
        if (this.f55951z) {
            return;
        }
        m55358P();
        if (this.f55942q.m51019g()) {
            return;
        }
        boolean[] zArrM54498c = this.f55918A.m54498c();
        int length = this.f55946u.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f55946u[i10].m47482h(j10, false, zArrM54498c[i10]);
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: c */
    public final boolean mo46706c(hm5 hm5Var) {
        if (!this.f55942q.m51028p(this.f55949x, this.f55923F)) {
            return false;
        }
        du1 du1Var = this.f55937l;
        C9436s1 c9436s1 = this.f55935j;
        boolean zM48363a = du1Var.m48363a();
        if (c9436s1.m55390d()) {
            return zM48363a;
        }
        m55370M();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: d */
    public final void mo46707d(fy5 fy5Var, long j10) {
        this.f55943r = fy5Var;
        this.f55937l.m48363a();
        m55370M();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9324p1
    /* JADX INFO: renamed from: e */
    public final void mo54073e() {
        for (c06 c06Var : this.f55946u) {
            c06Var.m47457A();
        }
        this.f55936k.mo48452p();
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: f */
    public final long mo46709f() {
        return this.f55942q.m51029q(m55371N());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9137k1
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void mo51578g(InterfaceC9287o1 interfaceC9287o1, long j10, long j11) {
        gz5 gz5Var = (gz5) interfaceC9287o1;
        if (this.f55920C == -9223372036854775807L && this.f55919B != null) {
            long jM55372O = m55372O(true);
            long j12 = jM55372O == Long.MIN_VALUE ? 0L : jM55372O + 10000;
            this.f55920C = j12;
            this.f55931f.mo50505g(j12, this.f55919B, this.f55921D);
        }
        gz5Var.m50124d();
        zx5 zx5Var = new zx5(new yx5(gz5Var.m50123c(), gz5Var.m50126f(), j10), null);
        gz5Var.m50123c();
        this.f55929d.m56369e(zx5Var, new ey5(1, -1, null, 0, null, m93.m52698S(gz5Var.m50125e()), m93.m52698S(this.f55920C)));
        this.f55942q.m51032t();
        fy5 fy5Var = this.f55943r;
        fy5Var.getClass();
        fy5Var.mo46717n(this);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: h */
    public final long mo46711h(long j10) {
        Iterator it = this.f55941p.iterator();
        while (it.hasNext()) {
            ((bz5) it.next()).m47423f();
        }
        m55358P();
        boolean[] zArrM54497b = this.f55918A.m54497b();
        boolean z10 = true;
        if (true != this.f55919B.mo46910p()) {
            j10 = 0;
        }
        iz5 iz5Var = this.f55942q;
        boolean zM51019g = iz5Var.m51019g();
        boolean zM51017e = iz5Var.m51017e(j10);
        if (!iz5Var.m51027o(this.f55922E)) {
            z10 = false;
            break;
        }
        int length = this.f55946u.length;
        for (int i10 = 0; i10 < length; i10++) {
            c06 c06Var = this.f55946u[i10];
            if (this.f55945t[i10].m49524i() && (c06Var.m47467K() != 0 || !zM51017e)) {
                if (!(this.f55951z ? c06Var.m47474R(c06Var.m47466J()) : c06Var.m47475S(j10, iz5Var.m51013a())) && (zArrM54497b[i10] || !this.f55950y)) {
                    z10 = false;
                    break;
                }
            }
        }
        iz5Var.m51037y(j10, z10);
        if (!z10 && !zM51019g) {
            if (iz5Var.m51025m()) {
                for (c06 c06Var2 : this.f55946u) {
                    c06Var2.m47483i();
                }
                this.f55935j.m55391e();
                return j10;
            }
            this.f55935j.m55388b();
            for (c06 c06Var3 : this.f55946u) {
                c06Var3.m47458B(false);
            }
        }
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: i */
    public final boolean mo46712i() {
        return this.f55942q.m51026n() && this.f55937l.m48368f();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: j */
    public final long mo46713j(long j10, qn5 qn5Var) {
        long j11;
        boolean z10;
        long j12;
        boolean z11;
        m55358P();
        if (!this.f55919B.mo46910p()) {
            return 0L;
        }
        C8846c7 c8846c7Mo46908a = this.f55919B.mo46908a(j10);
        C8958f7 c8958f7 = c8846c7Mo46908a.f45161a;
        C8958f7 c8958f8 = c8846c7Mo46908a.f45162b;
        long j13 = qn5Var.f55076a;
        if (j13 == 0) {
            return j10;
        }
        String str = m93.f52494a;
        long j14 = j10 - j13;
        long j15 = Long.MAX_VALUE;
        long j16 = (((j10 ^ j14) > 0L ? 1 : ((j10 ^ j14) == 0L ? 0 : -1)) >= 0) | (((j13 ^ j10) > 0L ? 1 : ((j13 ^ j10) == 0L ? 0 : -1)) >= 0) ? j14 : ((j14 >>> 63) ^ 1) + Long.MAX_VALUE;
        long j17 = Long.MIN_VALUE;
        if (j16 != Long.MIN_VALUE) {
            if (j16 == Long.MAX_VALUE) {
                if (j14 != Long.MAX_VALUE) {
                    j16 = Long.MIN_VALUE;
                } else {
                    j16 = Long.MAX_VALUE;
                }
            }
        } else if (j14 == Long.MIN_VALUE) {
            j14 = Long.MIN_VALUE;
            if (j16 == Long.MAX_VALUE) {
                if (j14 != Long.MAX_VALUE) {
                    j16 = Long.MIN_VALUE;
                } else {
                    j16 = Long.MAX_VALUE;
                }
            }
        } else {
            j16 = Long.MIN_VALUE;
        }
        if (j10 == Long.MIN_VALUE) {
            if (j10 == Long.MIN_VALUE) {
            }
            j11 = c8958f7.f47380a;
            if (j16 <= j11 || j11 > j15) {
                z10 = false;
            } else {
                z10 = true;
            }
            j12 = c8958f8.f47380a;
            z11 = j16 > j12 && j12 <= j15;
            if (!z10 && z11) {
                if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                    return j11;
                }
                return j12;
            }
            if (!z10) {
                if (z11) {
                    return j12;
                }
                return j16;
            }
            return j11;
        }
        j17 = j10;
        if (j10 == Long.MAX_VALUE) {
            int i10 = (j17 > Long.MAX_VALUE ? 1 : (j17 == Long.MAX_VALUE ? 0 : -1));
        } else {
            j15 = j10;
        }
        j11 = c8958f7.f47380a;
        if (j16 <= j11) {
            z10 = false;
        } else {
            z10 = false;
        }
        j12 = c8958f8.f47380a;
        if (j16 > j12) {
        }
        if (!z10) {
        }
        if (!z10) {
            if (z11) {
                return j12;
            }
            return j16;
        }
        return j11;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9137k1
    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9212m1 mo51579k(InterfaceC9287o1 interfaceC9287o1, long j10, long j11, IOException iOException, int i10) {
        long jMin;
        C9212m1 c9212m1M55387a;
        InterfaceC8920e7 interfaceC8920e7;
        gz5 gz5Var = (gz5) interfaceC9287o1;
        gz5Var.m50124d();
        zx5 zx5Var = new zx5(new yx5(gz5Var.m50123c(), gz5Var.m50126f(), j10), null);
        gz5Var.m50125e();
        String str = m93.f52494a;
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i10 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof C8896dj) || (cause instanceof FileNotFoundException) || (cause instanceof ic5) || (cause instanceof C9399r1) || ((cause instanceof vy4) && ((vy4) cause).f58814a == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            iz5 iz5Var = this.f55942q;
            c9212m1M55387a = C9436s1.f56093e;
            iz5Var.m51034v();
        } else {
            int iM55371N = m55371N();
            iz5 iz5Var2 = this.f55942q;
            boolean zM51018f = iz5Var2.m51018f(iM55371N);
            boolean z10 = true;
            if (!this.f55924G && ((interfaceC8920e7 = this.f55919B) == null || interfaceC8920e7.mo46909k() == -9223372036854775807L)) {
                z10 = false;
            }
            iz5Var2.m51035w(z10, this.f55949x, iM55371N);
            if (iz5Var2.m51016d()) {
                c9212m1M55387a = C9436s1.f56092d;
            } else {
                if (!z10) {
                    for (c06 c06Var : this.f55946u) {
                        c06Var.m47458B(false);
                    }
                    gz5Var.m50122b(0L, 0L);
                }
                c9212m1M55387a = C9436s1.m55387a(zM51018f, jMin);
            }
        }
        boolean zM52564a = c9212m1M55387a.m52564a();
        this.f55929d.m56371g(zx5Var, new ey5(1, -1, null, 0, null, m93.m52698S(gz5Var.m50125e()), m93.m52698S(this.f55920C)), iOException, !zM52564a);
        if (!zM52564a) {
            gz5Var.m50123c();
        }
        return c9212m1M55387a;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: l */
    public final void mo46715l() {
        this.f55942q.m51022j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: m */
    public final long mo46716m(InterfaceC9248n0[] interfaceC9248n0Arr, boolean[] zArr, d06[] d06VarArr, boolean[] zArr2, long j10) {
        String str;
        ?? r12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        byte[] bArr;
        String str2;
        InterfaceC9248n0 interfaceC9248n0;
        int i10;
        d06 d06Var;
        InterfaceC9248n0[] interfaceC9248n0Arr2 = interfaceC9248n0Arr;
        long jMo46711h = j10;
        m55358P();
        n06 n06VarM54496a = this.f55918A.m54496a();
        boolean[] zArrM54498c = this.f55918A.m54498c();
        int i11 = this.f55923F;
        int i12 = 0;
        while (true) {
            str = "application/x-itut-t35";
            r12 = 1;
            if (i12 >= interfaceC9248n0Arr2.length) {
                z10 = false;
                break;
            }
            InterfaceC9248n0 interfaceC9248n1 = interfaceC9248n0Arr2[i12];
            if (interfaceC9248n1 != null && Objects.equals(n06VarM54496a.m53225a(n06VarM54496a.m53226b(interfaceC9248n1.mo50510k())).m58391a(0).f52281p, "application/x-itut-t35")) {
                z10 = true;
                break;
            }
            i12++;
        }
        for (int i13 = 0; i13 < interfaceC9248n0Arr2.length; i13++) {
            d06 d06Var2 = d06VarArr[i13];
            if (d06Var2 != null && (interfaceC9248n0Arr2[i13] == null || !zArr[i13] || (z10 && (d06Var2 instanceof bz5)))) {
                if (d06Var2 instanceof bz5) {
                    bz5 bz5Var = (bz5) d06Var2;
                    this.f55941p.remove(bz5Var);
                    int iM53691c = ((nz5) bz5Var.m47420c()).m53691c();
                    g64.m49637h(zArrM54498c[iM53691c]);
                    d06Var = null;
                    this.f55923F--;
                    zArrM54498c[iM53691c] = false;
                    int iM53691c2 = ((nz5) bz5Var.m47421d()).m53691c();
                    g64.m49637h(zArrM54498c[iM53691c2]);
                    this.f55923F--;
                    zArrM54498c[iM53691c2] = false;
                } else {
                    d06Var = null;
                    int iM53691c3 = ((nz5) d06Var2).m53691c();
                    g64.m49637h(zArrM54498c[iM53691c3]);
                    this.f55923F--;
                    zArrM54498c[iM53691c3] = false;
                }
                d06VarArr[i13] = d06Var;
            }
        }
        byte[] bArr2 = null;
        iz5 iz5Var = this.f55942q;
        boolean zM51023k = !iz5Var.m51023k() ? jMo46711h == 0 || this.f55951z : i11 != 0;
        int i14 = 0;
        boolean z14 = false;
        boolean z15 = z10;
        while (i14 < interfaceC9248n0Arr2.length) {
            if (d06VarArr[i14] != null || (interfaceC9248n0 = interfaceC9248n0Arr2[i14]) == null) {
                z12 = zM51023k;
                z13 = z15;
                bArr = bArr2;
                str2 = str;
            } else {
                g64.m49637h(interfaceC9248n0.mo50509i() == r12 ? r12 : 0);
                g64.m49637h(interfaceC9248n0.mo50508c(0) == 0 ? r12 : 0);
                int iM53226b = n06VarM54496a.m53226b(interfaceC9248n0.mo50510k());
                g64.m49637h(!zArrM54498c[iM53226b]);
                boolean z16 = r12;
                this.f55923F++;
                zArrM54498c[iM53226b] = z16;
                z14 |= interfaceC9248n0.zzc().f52287v;
                z12 = zM51023k;
                d06 nz5Var = new nz5(this, iM53226b, interfaceC9248n0.zzc().f52287v, bArr2);
                if (Build.VERSION.SDK_INT < 37 || z15 || !C9676yh.m58224b(interfaceC9248n0.zzc().f52281p)) {
                    i10 = iM53226b;
                    z13 = z15;
                    str2 = str;
                    bArr = null;
                    break;
                }
                int i15 = 0;
                z15 = z15;
                while (true) {
                    if (i15 >= n06VarM54496a.f53060a) {
                        i10 = iM53226b;
                        z13 = z15;
                        str2 = str;
                        bArr = null;
                        break;
                    }
                    i10 = iM53226b;
                    lv5 lv5VarM58391a = n06VarM54496a.m53225a(i15).m58391a(0);
                    byte[] bArr3 = bs1.f44668a;
                    if (Objects.equals(lv5VarM58391a.f52281p, str)) {
                        Iterator it = lv5VarM58391a.f52284s.iterator();
                        z15 = z15;
                        while (it.hasNext()) {
                            byte[] bArr4 = (byte[]) it.next();
                            Iterator it2 = it;
                            if (bs1.m47259j(bArr4, bArr4.length)) {
                                g64.m49637h(!zArrM54498c[i15]);
                                this.f55923F++;
                                zArrM54498c[i15] = z16;
                                z13 = z15;
                                str2 = str;
                                bArr = null;
                                bz5 bz5Var2 = new bz5(nz5Var, new nz5(this, i15, false, null), interfaceC9248n0.zzc());
                                this.f55941p.add(bz5Var2);
                                nz5Var = bz5Var2;
                                break;
                            }
                            it = it2;
                            z15 = z15;
                        }
                    }
                    i15++;
                    str = str;
                    iM53226b = i10;
                    z15 = z15;
                }
                d06VarArr[i14] = nz5Var;
                zArr2[i14] = z16;
                z13 = z13;
                if (!this.f55945t[i10].m49524i()) {
                    zM51023k = z12 | iz5Var.m51023k();
                } else if (!z12) {
                    c06 c06Var = this.f55946u[i10];
                    zM51023k = (c06Var.m47467K() == 0 || c06Var.m47475S(jMo46711h, z16)) ? false : true;
                }
                i14++;
                interfaceC9248n0Arr2 = interfaceC9248n0Arr;
                str = str2;
                r12 = 1;
                bArr2 = bArr;
                z15 = z13;
            }
            zM51023k = z12;
            i14++;
            interfaceC9248n0Arr2 = interfaceC9248n0Arr;
            str = str2;
            r12 = 1;
            bArr2 = bArr;
            z15 = z13;
        }
        boolean z17 = zM51023k;
        iz5Var.m51030r(z14, this.f55923F);
        int i16 = 0;
        while (true) {
            if (i16 >= n06VarM54496a.f53060a) {
                z11 = false;
                break;
            }
            if (zArrM54498c[i16] && this.f55918A.m54497b()[i16]) {
                z11 = true;
                break;
            }
            i16++;
        }
        this.f55918A.m54501f(z11);
        int length = zArrM54498c.length;
        boolean[] zArr3 = new boolean[length];
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = n06VarM54496a.m53225a(i17).f60525c;
            zArr3[i17] = !(i18 == 2 || i18 == 4) || zArrM54498c[i17];
        }
        int i19 = 0;
        while (true) {
            fz5[] fz5VarArr = this.f55945t;
            if (i19 >= fz5VarArr.length) {
                break;
            }
            fz5VarArr[i19].m49523h(zArr3[i19]);
            i19++;
        }
        if (this.f55923F == 0) {
            if (iz5Var.m51025m()) {
                for (c06 c06Var2 : this.f55946u) {
                    c06Var2.m47483i();
                }
                this.f55935j.m55391e();
                return jMo46711h;
            }
            this.f55935j.m55388b();
            for (c06 c06Var3 : this.f55946u) {
                c06Var3.m47458B(false);
            }
        } else if (z17) {
            jMo46711h = mo46711h(jMo46711h);
            for (int i20 = 0; i20 < d06VarArr.length; i20++) {
                d06 d06Var3 = d06VarArr[i20];
                if (d06Var3 != null) {
                    zArr2[i20] = true;
                    if (d06Var3 instanceof bz5) {
                        ((bz5) d06Var3).m47423f();
                    }
                }
            }
        }
        return jMo46711h;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9137k1
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void mo51580n(InterfaceC9287o1 interfaceC9287o1, long j10, long j11, int i10) {
        gz5 gz5Var = (gz5) interfaceC9287o1;
        gz5Var.m50124d();
        yx5 yx5Var = new yx5(gz5Var.m50123c(), gz5Var.m50126f(), j10);
        this.f55929d.m56368d(new zx5(yx5Var, null), new ey5(1, -1, null, 0, null, m93.m52698S(gz5Var.m50125e()), m93.m52698S(this.f55920C)), i10 == 0 ? 0 : i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9137k1
    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void mo51581o(InterfaceC9287o1 interfaceC9287o1, long j10, long j11, boolean z10) {
        gz5 gz5Var = (gz5) interfaceC9287o1;
        gz5Var.m50124d();
        zx5 zx5Var = new zx5(new yx5(gz5Var.m50123c(), gz5Var.m50126f(), j10), null);
        gz5Var.m50123c();
        this.f55929d.m56370f(zx5Var, new ey5(1, -1, null, 0, null, m93.m52698S(gz5Var.m50125e()), m93.m52698S(this.f55920C)));
        iz5 iz5Var = this.f55942q;
        iz5Var.m51033u(z10, false);
        if (z10) {
            return;
        }
        if (iz5Var.m51014b()) {
            if (iz5Var.m51015c()) {
                this.f55935j.m55391e();
            } else if (iz5Var.m51014b()) {
                for (c06 c06Var : this.f55946u) {
                    long jM47470N = c06Var.m47470N();
                    long j12 = Long.MIN_VALUE;
                    if (jM47470N != Long.MIN_VALUE) {
                        j12 = 1 + jM47470N;
                    }
                    c06Var.m47463G(j12);
                }
            }
        } else if (iz5Var.m51019g()) {
            for (c06 c06Var2 : this.f55946u) {
                c06Var2.m47458B(false);
            }
        }
        if (this.f55923F <= 0 || iz5Var.m51013a()) {
            return;
        }
        fy5 fy5Var = this.f55943r;
        fy5Var.getClass();
        fy5Var.mo46717n(this);
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: p */
    public final long mo46719p() {
        long jM55372O;
        m55358P();
        iz5 iz5Var = this.f55942q;
        if (iz5Var.m51013a() || this.f55923F == 0) {
            return Long.MIN_VALUE;
        }
        if (iz5Var.m51019g()) {
            return iz5Var.m51020h();
        }
        if (this.f55950y) {
            int length = this.f55946u.length;
            jM55372O = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                if (this.f55918A.m54497b()[i10] && this.f55918A.m54498c()[i10] && !this.f55946u[i10].m47471O()) {
                    jM55372O = Math.min(jM55372O, this.f55946u[i10].m47469M());
                }
            }
        } else {
            jM55372O = Long.MAX_VALUE;
        }
        if (jM55372O == Long.MAX_VALUE) {
            jM55372O = m55372O(false);
        }
        return jM55372O == Long.MIN_VALUE ? iz5Var.m51021i() : jM55372O;
    }

    @Override // com.google.android.gms.internal.ads.b06
    /* JADX INFO: renamed from: q */
    public final void mo46788q(lv5 lv5Var) {
        this.f55940o.post(this.f55938m);
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m55381s() {
        if (this.f55925H) {
            return;
        }
        fy5 fy5Var = this.f55943r;
        fy5Var.getClass();
        fy5Var.mo46717n(this);
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m55382t(InterfaceC8920e7 interfaceC8920e7) {
        this.f55919B = this.f55944s == null ? interfaceC8920e7 : new C8884d7(-9223372036854775807L, 0L);
        this.f55920C = interfaceC8920e7.mo46909k();
        boolean z10 = false;
        if (!this.f55924G && interfaceC8920e7.mo46909k() == -9223372036854775807L) {
            z10 = true;
        }
        this.f55921D = z10;
        this.f55922E = true == z10 ? 7 : 1;
        if (this.f55949x) {
            this.f55931f.mo50505g(this.f55920C, interfaceC8920e7, z10);
        } else {
            m55380r();
        }
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m55383u() {
        this.f55924G = true;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m55384v() {
        this.f55940o.post(new Runnable() { // from class: com.google.android.gms.internal.ads.lz5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f52344a.m55383u();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: w */
    public final void mo46051w() {
        this.f55948w = true;
        this.f55940o.post(this.f55938m);
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ long m55385x(boolean z10) {
        return m55372O(true);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: y */
    public final InterfaceC9293o7 mo46052y(int i10, int i11) {
        return m55368K(new oz5(i10, false));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: z */
    public final void mo46053z(final InterfaceC8920e7 interfaceC8920e7) {
        this.f55940o.post(new Runnable() { // from class: com.google.android.gms.internal.ads.kz5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f51738a.m55382t(interfaceC8920e7);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    public final long zzc() {
        return mo46719p();
    }
}

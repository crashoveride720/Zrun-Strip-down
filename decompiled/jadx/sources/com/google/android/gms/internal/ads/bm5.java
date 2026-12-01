package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.baidu.p057b.p065d.C3573d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class bm5 implements Handler.Callback, fy5, InterfaceC9472t0, xm5, ij5, cn5, ul0, InterfaceC9252n3 {

    /* JADX INFO: renamed from: e0 */
    public static final long f44539e0 = m93.m52698S(10000);

    /* JADX INFO: renamed from: A */
    public qn5 f44540A;

    /* JADX INFO: renamed from: C */
    public boolean f44542C;

    /* JADX INFO: renamed from: D */
    public boolean f44543D;

    /* JADX INFO: renamed from: E */
    public am5 f44544E;

    /* JADX INFO: renamed from: F */
    public int f44545F;

    /* JADX INFO: renamed from: G */
    public an5 f44546G;

    /* JADX INFO: renamed from: H */
    public xl5 f44547H;

    /* JADX INFO: renamed from: I */
    public boolean f44548I;

    /* JADX INFO: renamed from: K */
    public boolean f44550K;

    /* JADX INFO: renamed from: L */
    public boolean f44551L;

    /* JADX INFO: renamed from: N */
    public boolean f44553N;

    /* JADX INFO: renamed from: Q */
    public boolean f44556Q;

    /* JADX INFO: renamed from: R */
    public int f44557R;

    /* JADX INFO: renamed from: S */
    public am5 f44558S;

    /* JADX INFO: renamed from: T */
    public long f44559T;

    /* JADX INFO: renamed from: U */
    public long f44560U;

    /* JADX INFO: renamed from: V */
    public int f44561V;

    /* JADX INFO: renamed from: W */
    public boolean f44562W;

    /* JADX INFO: renamed from: X */
    public lj5 f44563X;

    /* JADX INFO: renamed from: Z */
    public wj5 f44565Z;

    /* JADX INFO: renamed from: a */
    public final mn5[] f44566a;

    /* JADX INFO: renamed from: b */
    public final kn5[] f44568b;

    /* JADX INFO: renamed from: b0 */
    public boolean f44569b0;

    /* JADX INFO: renamed from: c */
    public final boolean[] f44570c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9510u0 f44572d;

    /* JADX INFO: renamed from: d0 */
    public final ej5 f44573d0;

    /* JADX INFO: renamed from: e */
    public final C9547v0 f44574e;

    /* JADX INFO: renamed from: f */
    public final fm5 f44575f;

    /* JADX INFO: renamed from: g */
    public final m12 f44576g;

    /* JADX INFO: renamed from: h */
    public final bn5 f44577h;

    /* JADX INFO: renamed from: i */
    public final Looper f44578i;

    /* JADX INFO: renamed from: j */
    public final C9615wu f44579j;

    /* JADX INFO: renamed from: k */
    public final C9539ut f44580k;

    /* JADX INFO: renamed from: l */
    public final long f44581l;

    /* JADX INFO: renamed from: m */
    public final jj5 f44582m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f44583n;

    /* JADX INFO: renamed from: o */
    public final zp1 f44584o;

    /* JADX INFO: renamed from: p */
    public final zl5 f44585p;

    /* JADX INFO: renamed from: q */
    public final mm5 f44586q;

    /* JADX INFO: renamed from: r */
    public final ym5 f44587r;

    /* JADX INFO: renamed from: s */
    public final long f44588s;

    /* JADX INFO: renamed from: t */
    public final oq5 f44589t;

    /* JADX INFO: renamed from: u */
    public final boolean f44590u;

    /* JADX INFO: renamed from: v */
    public final un5 f44591v;

    /* JADX INFO: renamed from: w */
    public final m12 f44592w;

    /* JADX INFO: renamed from: x */
    public final boolean f44593x;

    /* JADX INFO: renamed from: y */
    public final tm0 f44594y;

    /* JADX INFO: renamed from: z */
    public boolean f44595z;

    /* JADX INFO: renamed from: a0 */
    public long f44567a0 = -9223372036854775807L;

    /* JADX INFO: renamed from: O */
    public int f44554O = 0;

    /* JADX INFO: renamed from: P */
    public boolean f44555P = false;

    /* JADX INFO: renamed from: J */
    public boolean f44549J = false;

    /* JADX INFO: renamed from: c0 */
    public float f44571c0 = 1.0f;

    /* JADX INFO: renamed from: B */
    public pn5 f44541B = pn5.f54564i;

    /* JADX INFO: renamed from: Y */
    public long f44564Y = -9223372036854775807L;

    /* JADX INFO: renamed from: M */
    public long f44552M = -9223372036854775807L;

    public bm5(Context context, in5[] in5VarArr, in5[] in5VarArr2, AbstractC9510u0 abstractC9510u0, C9547v0 c9547v0, fm5 fm5Var, InterfaceC8914e1 interfaceC8914e1, int i10, boolean z10, un5 un5Var, qn5 qn5Var, ej5 ej5Var, long j10, boolean z11, boolean z12, boolean z13, Looper looper, zp1 zp1Var, zl5 zl5Var, oq5 oq5Var, bn5 bn5Var, wj5 wj5Var, final InterfaceC9252n3 interfaceC9252n3, boolean z14) {
        this.f44585p = zl5Var;
        this.f44572d = abstractC9510u0;
        this.f44574e = c9547v0;
        this.f44575f = fm5Var;
        this.f44540A = qn5Var;
        this.f44573d0 = ej5Var;
        this.f44588s = j10;
        this.f44590u = z12;
        this.f44584o = zp1Var;
        this.f44589t = oq5Var;
        this.f44565Z = wj5Var;
        this.f44591v = un5Var;
        this.f44595z = z14;
        this.f44581l = fm5Var.mo49378b(oq5Var);
        fm5Var.mo49381e(oq5Var);
        AbstractC9653xv abstractC9653xv = AbstractC9653xv.f59903a;
        an5 an5VarM46382a = an5.m46382a(c9547v0);
        this.f44546G = an5VarM46382a;
        this.f44547H = new xl5(an5VarM46382a);
        int length = in5VarArr.length;
        this.f44568b = new kn5[2];
        this.f44570c = new boolean[2];
        jn5 jn5VarMo52100g = abstractC9510u0.mo52100g();
        this.f44566a = new mn5[2];
        boolean z15 = false;
        for (int i11 = 0; i11 < 2; i11++) {
            in5VarArr[i11].mo50784d(i11, oq5Var, zp1Var);
            this.f44568b[i11] = in5VarArr[i11].mo50791p();
            this.f44568b[i11].mo51870x(jn5VarMo52100g);
            in5 in5Var = in5VarArr2[i11];
            if (in5Var != null) {
                in5Var.mo50784d(i11, oq5Var, zp1Var);
                z15 = true;
            }
            this.f44566a[i11] = new mn5(in5VarArr[i11], in5VarArr2[i11], i11);
        }
        this.f44593x = z15;
        this.f44582m = new jj5(this, zp1Var);
        this.f44583n = new ArrayList();
        this.f44579j = new C9615wu();
        this.f44580k = new C9539ut();
        abstractC9510u0.mo52095b(this, interfaceC8914e1);
        this.f44562W = true;
        m12 m12VarMo49555a = zp1Var.mo49555a(looper, null);
        this.f44592w = m12VarMo49555a;
        this.f44586q = new mm5(un5Var, m12VarMo49555a, new tl5(this), wj5Var, 2);
        this.f44587r = new ym5(this, un5Var, m12VarMo49555a, oq5Var, interfaceC8914e1);
        bn5 bn5Var2 = new bn5(null);
        this.f44577h = bn5Var2;
        Looper looperM47169a = bn5Var2.m47169a();
        this.f44578i = looperM47169a;
        m12 m12VarMo49555a2 = zp1Var.mo49555a(looperM47169a, this);
        this.f44576g = m12VarMo49555a2;
        this.f44594y = new tm0(context, looperM47169a, this);
        m12VarMo49555a2.mo50594j(35, new InterfaceC9252n3() { // from class: com.google.android.gms.internal.ads.ol5
            @Override // com.google.android.gms.internal.ads.InterfaceC9252n3
            /* JADX INFO: renamed from: e */
            public final /* synthetic */ void mo47119e(long j11, long j12, lv5 lv5Var, MediaFormat mediaFormat) {
                this.f53945a.mo47119e(j11, j12, lv5Var, mediaFormat);
            }
        }).mo50158k();
        m12VarMo49555a2.mo50594j(39, new mv5(this) { // from class: com.google.android.gms.internal.ads.pl5
        }).mo50158k();
    }

    /* JADX INFO: renamed from: E0 */
    public static int m47072E0(C9615wu c9615wu, C9539ut c9539ut, int i10, boolean z10, Object obj, AbstractC9653xv abstractC9653xv, AbstractC9653xv abstractC9653xv2) {
        AbstractC9653xv abstractC9653xv3 = abstractC9653xv;
        Object obj2 = abstractC9653xv3.mo47403b(abstractC9653xv3.mo57868o(obj, c9539ut).f58076c, c9615wu, 0L).f59353a;
        for (int i11 = 0; i11 < abstractC9653xv2.mo47985a(); i11++) {
            if (abstractC9653xv2.mo47403b(i11, c9615wu, 0L).f59353a.equals(obj2)) {
                return i11;
            }
        }
        int iMo47405e = abstractC9653xv3.mo47405e(obj);
        int iMo47986c = abstractC9653xv3.mo47986c();
        int iMo47405e2 = -1;
        int i12 = 0;
        while (i12 < iMo47986c && iMo47405e2 == -1) {
            AbstractC9653xv abstractC9653xv4 = abstractC9653xv3;
            int iM57993l = abstractC9653xv4.m57993l(iMo47405e, c9539ut, c9615wu, i10, z10);
            if (iM57993l == -1) {
                iMo47405e2 = -1;
                break;
            }
            iMo47405e2 = abstractC9653xv2.mo47405e(abstractC9653xv4.mo47406f(iM57993l));
            i12++;
            abstractC9653xv3 = abstractC9653xv4;
            iMo47405e = iM57993l;
        }
        if (iMo47405e2 == -1) {
            return -1;
        }
        return abstractC9653xv2.mo47404d(iMo47405e2, c9539ut, false).f58076c;
    }

    /* JADX INFO: renamed from: F */
    private final void m47073F() throws lj5 {
        int i10 = 0;
        while (true) {
            mn5[] mn5VarArr = this.f44566a;
            if (i10 >= 2) {
                return;
            }
            mn5VarArr[i10].m53012a0(this.f44542C ? this.f44541B : null);
            i10++;
        }
    }

    /* JADX INFO: renamed from: M */
    public static boolean m47074M(an5 an5Var, C9539ut c9539ut) {
        iy5 iy5Var = an5Var.f42871b;
        AbstractC9653xv abstractC9653xv = an5Var.f42870a;
        return abstractC9653xv.m57992g() || abstractC9653xv.mo57868o(iy5Var.f50140a, c9539ut).f58079f;
    }

    /* JADX INFO: renamed from: O */
    public static Pair m47075O(AbstractC9653xv abstractC9653xv, am5 am5Var, boolean z10, int i10, boolean z11, C9615wu c9615wu, C9539ut c9539ut) {
        AbstractC9653xv abstractC9653xv2 = am5Var.f42858a;
        if (abstractC9653xv.m57992g()) {
            return null;
        }
        boolean zM57992g = abstractC9653xv2.m57992g();
        AbstractC9653xv abstractC9653xv3 = abstractC9653xv2;
        if (true == zM57992g) {
            abstractC9653xv3 = abstractC9653xv;
        }
        try {
            Pair pairM57994m = abstractC9653xv3.m57994m(c9615wu, c9539ut, am5Var.f42859b, am5Var.f42860c);
            AbstractC9653xv abstractC9653xv4 = abstractC9653xv3;
            if (abstractC9653xv.equals(abstractC9653xv4)) {
                return pairM57994m;
            }
            int iMo47405e = abstractC9653xv.mo47405e(pairM57994m.first);
            Object obj = pairM57994m.first;
            if (iMo47405e != -1) {
                return (abstractC9653xv4.mo57868o(obj, c9539ut).f58079f && abstractC9653xv4.mo47403b(c9539ut.f58076c, c9615wu, 0L).f59365m == abstractC9653xv4.mo47405e(pairM57994m.first)) ? abstractC9653xv.m57994m(c9615wu, c9539ut, abstractC9653xv.mo57868o(pairM57994m.first, c9539ut).f58076c, am5Var.f42860c) : pairM57994m;
            }
            int iM47072E0 = m47072E0(c9615wu, c9539ut, i10, z11, obj, abstractC9653xv4, abstractC9653xv);
            if (iM47072E0 != -1) {
                return abstractC9653xv.m57994m(c9615wu, c9539ut, iM47072E0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: P */
    public static final void m47076P(en5 en5Var) throws lj5 {
        en5Var.m48799h();
        try {
            en5Var.m48792a().mo45991y(en5Var.m48794c(), en5Var.m48796e());
        } finally {
            en5Var.m48800i(true);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static final boolean m47077Q(jm5 jm5Var) {
        if (jm5Var != null) {
            try {
                if (jm5Var.f50904e) {
                    d06[] d06VarArr = jm5Var.f50902c;
                    for (int i10 = 0; i10 < 2; i10++) {
                        d06 d06Var = d06VarArr[i10];
                        if (d06Var != null) {
                            d06Var.mo47424j();
                        }
                    }
                } else {
                    jm5Var.f50900a.mo46702M0();
                }
                if (jm5Var.m51417g() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static final boolean m47078R(jm5 jm5Var) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (!jm5Var.m51431u(i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    public static final void m47079S(jm5 jm5Var) {
        for (int i10 = 0; i10 < 2; i10++) {
            jm5Var.m51430t(i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ void m47080h(en5 en5Var) {
        try {
            m47076P(en5Var);
        } catch (lj5 e10) {
            t82.m56038f("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            C3573d.m15456a(e10);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private final void m47081k0() throws lj5 {
        g64.m49637h(!m47118d0());
        m47131l0(new boolean[2], this.f44586q.m52945G().m51413c());
    }

    /* JADX INFO: renamed from: A */
    public final boolean m47082A(AbstractC9653xv abstractC9653xv, iy5 iy5Var) {
        if (!iy5Var.m50982b() && !abstractC9653xv.m57992g()) {
            int i10 = abstractC9653xv.mo57868o(iy5Var.f50140a, this.f44580k).f58076c;
            C9615wu c9615wu = this.f44579j;
            abstractC9653xv.mo47403b(i10, c9615wu, 0L);
            if (c9615wu.m57605b() && c9615wu.f59360h && c9615wu.f59357e != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m47083A0(int i10, boolean z10) {
        m12 m12Var = this.f44576g;
        k02 k02VarMo50585a = m12Var.mo50585a(40, i10, 0);
        if (z10) {
            m12Var.mo50590f(k02VarMo50585a);
        } else {
            k02VarMo50585a.mo50158k();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m47084B(long j10) {
        boolean zM47097I0 = m47097I0();
        an5 an5Var = this.f44546G;
        long jMin = 1000;
        boolean z10 = false;
        if (zM47097I0) {
            jMin = an5Var.f42874e != 3 ? f44539e0 : 1000L;
            mn5[] mn5VarArr = this.f44566a;
            for (int i10 = 0; i10 < 2; i10++) {
                jMin = Math.min(jMin, m93.m52698S(mn5VarArr[i10].m52996L(this.f44559T, this.f44560U)));
            }
            if (this.f44546G.m46394m()) {
                mm5 mm5Var = this.f44586q;
                jm5 jm5VarM51426p = mm5Var.m52943E() != null ? mm5Var.m52943E().m51426p() : null;
                if (jm5VarM51426p != null) {
                    if (this.f44559T + (m93.m52699T(jMin) * this.f44546G.f42884o.f47644a) >= jm5VarM51426p.m51413c()) {
                        jMin = Math.min(jMin, f44539e0);
                    }
                }
            }
        } else if (an5Var.f42874e != 3 || m47144s0()) {
            jMin = f44539e0;
        }
        if (m47144s0() && jMin > f44539e0) {
            z10 = true;
        }
        an5 an5Var2 = this.f44546G;
        if (an5Var2.f42886q != z10) {
            this.f44546G = new an5(an5Var2.f42870a, an5Var2.f42871b, an5Var2.f42872c, an5Var2.f42873d, an5Var2.f42874e, an5Var2.f42875f, an5Var2.f42876g, an5Var2.f42877h, an5Var2.f42878i, an5Var2.f42879j, an5Var2.f42880k, an5Var2.f42881l, an5Var2.f42882m, an5Var2.f42883n, an5Var2.f42884o, an5Var2.f42887r, an5Var2.f42888s, an5Var2.f42889t, an5Var2.f42890u, false, z10);
        }
        this.f44576g.mo50591g(2, j10 + jMin);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m47085B0(Object obj, long j10) {
        if (this.f44548I || !this.f44578i.getThread().isAlive()) {
            return true;
        }
        du1 du1Var = new du1(this.f44584o);
        this.f44576g.mo50594j(30, new Pair(obj, du1Var)).mo50158k();
        if (j10 != -9223372036854775807L) {
            return du1Var.m48367e(j10);
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    public final void m47086C(am5 am5Var) throws Throwable {
        long j10;
        iy5 iy5VarM52958b;
        boolean z10;
        long jLongValue;
        long j11;
        boolean z11;
        long j12;
        long j13;
        long jMo46713j;
        an5 an5Var;
        int i10;
        boolean z12;
        long j14;
        long j15;
        long jM47088D;
        boolean z13;
        an5 an5Var2;
        iy5 iy5Var;
        AbstractC9653xv abstractC9653xv;
        long j16;
        if (this.f44543D) {
            if (this.f44544E != null) {
                this.f44545F++;
                this.f44547H.m57896a(1);
            }
            this.f44544E = am5Var;
            return;
        }
        this.f44547H.m57896a(1);
        AbstractC9653xv abstractC9653xv2 = this.f44546G.f42870a;
        int i11 = this.f44554O;
        boolean z14 = this.f44555P;
        C9615wu c9615wu = this.f44579j;
        C9539ut c9539ut = this.f44580k;
        Pair pairM47075O = m47075O(abstractC9653xv2, am5Var, true, i11, z14, c9615wu, c9539ut);
        long jMax = -9223372036854775807L;
        if (pairM47075O == null) {
            Pair pairM47096I = m47096I(this.f44546G.f42870a);
            iy5 iy5Var2 = (iy5) pairM47096I.first;
            jLongValue = ((Long) pairM47096I.second).longValue();
            z10 = !this.f44546G.f42870a.m57992g();
            iy5VarM52958b = iy5Var2;
            j10 = -9223372036854775807L;
        } else {
            Object obj = pairM47075O.first;
            long jLongValue2 = ((Long) pairM47075O.second).longValue();
            long j17 = am5Var.f42860c;
            long j18 = j17 == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            mm5 mm5Var = this.f44586q;
            j10 = -9223372036854775807L;
            an5 an5Var3 = this.f44546G;
            iy5VarM52958b = mm5Var.m52958b(an5Var3, an5Var3.f42870a, obj, jLongValue2, true, false);
            if (iy5VarM52958b.m50982b()) {
                this.f44546G.f42870a.mo57868o(iy5VarM52958b.f50140a, c9539ut);
                int i12 = iy5VarM52958b.f50141b;
                if (c9539ut.m56696d(i12) == iy5VarM52958b.f50142c) {
                    c9539ut.m56701i();
                }
                long j19 = c9539ut.f58080g.m57438a(i12).f42429a;
                z10 = true;
                jMax = Math.max(j18, 0L);
                jLongValue = 0;
            } else {
                z10 = j17 == -9223372036854775807L;
                jMax = j18;
                jLongValue = jLongValue2;
            }
        }
        try {
            if (!this.f44546G.f42870a.m57992g()) {
                an5 an5Var4 = this.f44546G;
                if (pairM47075O == null) {
                    if (an5Var4.f42874e != 1) {
                        m47128j(4);
                    }
                    m47094H(false, true, false, true);
                } else {
                    try {
                        try {
                            try {
                                if (iy5VarM52958b.equals(an5Var4.f42871b)) {
                                    try {
                                        jm5 jm5VarM52943E = this.f44586q.m52943E();
                                        if (jm5VarM52943E == null || !jm5VarM52943E.f50904e || jLongValue == 0) {
                                            jMo46713j = jLongValue;
                                        } else {
                                            gy5 gy5Var = jm5VarM52943E.f50900a;
                                            long j20 = c9615wu.f59364l;
                                            if (this.f44542C && j20 != j10) {
                                                Double d10 = this.f44541B.f54566b;
                                            }
                                            jMo46713j = gy5Var.mo46713j(jLongValue, this.f44540A);
                                        }
                                        j13 = jMax;
                                        try {
                                            if (m93.m52698S(jMo46713j) == m93.m52698S(this.f44546G.f42889t) && ((i10 = (an5Var = this.f44546G).f42874e) == 2 || i10 == 3)) {
                                                jLongValue = an5Var.f42889t;
                                                z12 = z10;
                                                j14 = jLongValue;
                                                j15 = j13;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j11 = j13;
                                            z11 = z10;
                                            j12 = jLongValue;
                                            this.f44546G = m47129j0(iy5VarM52958b, j12, j11, j12, z11, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j13 = jMax;
                                        j11 = j13;
                                        z11 = z10;
                                        j12 = jLongValue;
                                        this.f44546G = m47129j0(iy5VarM52958b, j12, j11, j12, z11, 2);
                                        throw th;
                                    }
                                } else {
                                    j13 = jMax;
                                    jMo46713j = jLongValue;
                                }
                                m47112a0(abstractC9653xv, iy5Var, abstractC9653xv, an5Var2.f42871b, j16, true);
                                iy5VarM52958b = iy5Var;
                                j15 = j16;
                                j14 = jM47088D;
                                z12 = z13;
                            } catch (Throwable th4) {
                                th = th4;
                                iy5VarM52958b = iy5Var;
                                j11 = j16;
                                j12 = jM47088D;
                                z11 = z13;
                                this.f44546G = m47129j0(iy5VarM52958b, j12, j11, j12, z11, 2);
                                throw th;
                            }
                            abstractC9653xv = an5Var2.f42870a;
                            z10 = true;
                            j16 = j13;
                        } catch (Throwable th5) {
                            th = th5;
                            iy5VarM52958b = iy5Var;
                            j11 = j13;
                            j12 = jM47088D;
                            z11 = z13;
                            this.f44546G = m47129j0(iy5VarM52958b, j12, j11, j12, z11, 2);
                            throw th;
                        }
                        an5Var2 = this.f44546G;
                        iy5Var = iy5VarM52958b;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    jM47088D = m47088D(iy5VarM52958b, jMo46713j, m47118d0(), this.f44546G.f42874e == 4);
                    z13 = z10 | (jLongValue != jM47088D);
                }
                this.f44546G = m47129j0(iy5VarM52958b, j14, j15, j14, z12, 2);
            }
            this.f44558S = am5Var;
            z12 = z10;
            j15 = jMax;
            j14 = jLongValue;
            this.f44546G = m47129j0(iy5VarM52958b, j14, j15, j14, z12, 2);
        } catch (Throwable th7) {
            th = th7;
            j11 = jMax;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m47087C0() {
        if (this.f44548I || !this.f44578i.getThread().isAlive()) {
            return true;
        }
        this.f44548I = true;
        du1 du1Var = new du1(this.f44584o);
        this.f44576g.mo50594j(7, du1Var).mo50158k();
        return du1Var.m48367e(this.f44588s);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    /* JADX INFO: renamed from: D */
    public final long m47088D(iy5 iy5Var, long j10, boolean z10, boolean z11) throws lj5 {
        m47147u();
        boolean z12 = true;
        m47103N(false, true);
        if (z11 || this.f44546G.f42874e == 3) {
            m47128j(2);
        }
        mm5 mm5Var = this.f44586q;
        jm5 jm5VarM52943E = mm5Var.m52943E();
        jm5 jm5VarM51426p = jm5VarM52943E;
        while (jm5VarM51426p != null && !iy5Var.equals(jm5VarM51426p.f50906g.f51484a)) {
            jm5VarM51426p = jm5VarM51426p.m51426p();
        }
        if (z10 || jm5VarM52943E != jm5VarM51426p || (jm5VarM51426p != null && jm5VarM51426p.m51411a() + j10 < 0)) {
            m47105U();
            if (jm5VarM51426p != null) {
                while (mm5Var.m52943E() != jm5VarM51426p) {
                    mm5Var.m52951M();
                }
                mm5Var.m52952N(jm5VarM51426p);
                jm5VarM51426p.m51412b(1000000000000L);
                m47081k0();
                m47079S(jm5VarM51426p);
            }
        }
        m47106V();
        if (this.f44542C) {
            mn5[] mn5VarArr = this.f44566a;
            for (int i10 = 0; i10 < 2; i10++) {
                mn5 mn5Var = mn5VarArr[i10];
                if (mn5Var.m53025n()) {
                    if (mn5Var.m52990F() == 2) {
                        this.f44543D = true;
                        break;
                    }
                    mn5Var.m52990F();
                }
            }
        }
        if (jm5VarM51426p != null) {
            mm5Var.m52952N(jm5VarM51426p);
            if (!jm5VarM51426p.f50904e) {
                jm5VarM51426p.f50906g = jm5VarM51426p.f50906g.m51864a(j10, -9223372036854775807L);
            } else if (jm5VarM51426p.f50905f) {
                if (this.f44542C) {
                    boolean z13 = this.f44541B.f54572h;
                    if (this.f44546G.f42870a.m57992g() || !jm5VarM51426p.f50906g.f51484a.equals(this.f44546G.f42871b)) {
                        gy5 gy5Var = jm5VarM51426p.f50900a;
                        j10 = gy5Var.mo46711h(j10);
                        gy5Var.mo46705b(j10 - this.f44581l, false);
                    } else {
                        long jM51411a = jm5VarM51426p.m51411a() + j10;
                        mn5[] mn5VarArr2 = this.f44566a;
                        boolean zM53017f = true;
                        for (int i11 = 0; i11 < 2; i11++) {
                            mn5 mn5Var2 = mn5VarArr2[i11];
                            if (mn5Var2.m53025n()) {
                                zM53017f &= mn5Var2.m53017f(jm5VarM51426p, jM51411a);
                            }
                        }
                        if (zM53017f) {
                            gy5 gy5Var2 = jm5VarM51426p.f50900a;
                            long j11 = this.f44546G.f42889t;
                            qn5 qn5Var = qn5.f55074d;
                            if (gy5Var2.mo46713j(j11, qn5Var) == gy5Var2.mo46713j(j10, qn5Var)) {
                                z12 = false;
                            } else {
                                gy5 gy5Var3 = jm5VarM51426p.f50900a;
                                j10 = gy5Var3.mo46711h(j10);
                                gy5Var3.mo46705b(j10 - this.f44581l, false);
                            }
                        } else {
                            gy5 gy5Var4 = jm5VarM51426p.f50900a;
                            j10 = gy5Var4.mo46711h(j10);
                            gy5Var4.mo46705b(j10 - this.f44581l, false);
                        }
                    }
                } else {
                    gy5 gy5Var5 = jm5VarM51426p.f50900a;
                    j10 = gy5Var5.mo46711h(j10);
                    gy5Var5.mo46705b(j10 - this.f44581l, false);
                }
            }
            m47090E(j10, z12);
            m47125h0();
        } else {
            mm5Var.m52955Q();
            m47090E(j10, true);
        }
        m47134n0(false);
        this.f44576g.mo50588d(2);
        return j10;
    }

    /* JADX INFO: renamed from: D0 */
    public final Looper m47089D0() {
        return this.f44578i;
    }

    /* JADX INFO: renamed from: E */
    public final void m47090E(long j10, boolean z10) throws lj5 {
        jm5 jm5VarM52943E = this.f44586q.m52943E();
        long jM51411a = j10 + (jm5VarM52943E == null ? 1000000000000L : jm5VarM52943E.m51411a());
        this.f44559T = jM51411a;
        this.f44582m.m51381c(jM51411a);
        mn5[] mn5VarArr = this.f44566a;
        for (int i10 = 0; i10 < 2; i10++) {
            mn5VarArr[i10].m53016e(jm5VarM52943E, this.f44559T, z10);
        }
        for (jm5 jm5VarM52943E2 = r0.m52943E(); jm5VarM52943E2 != null; jm5VarM52943E2 = jm5VarM52943E2.m51426p()) {
            for (InterfaceC9248n0 interfaceC9248n0 : jm5VarM52943E2.m51428r().f58262c) {
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final /* synthetic */ jm5 m47091F0(km5 km5Var, long j10) {
        InterfaceC9659y0 interfaceC9659y0Mo49379c = this.f44575f.mo49379c(this.f44589t);
        long j11 = this.f44565Z.f59138a;
        C9547v0 c9547v0 = this.f44574e;
        ym5 ym5Var = this.f44587r;
        return new jm5(this.f44568b, j10, this.f44572d, interfaceC9659y0Mo49379c, ym5Var, km5Var, c9547v0, -9223372036854775807L, false);
    }

    /* JADX INFO: renamed from: G */
    public final void m47092G(boolean z10, boolean z11) {
        m47094H(!this.f44556Q, false, true, false);
        this.f44547H.m57896a(z11 ? 1 : 0);
        this.f44575f.mo49384h(this.f44589t);
        this.f44594y.m56176c(this.f44546G.f42881l, 1);
        m47128j(1);
    }

    /* JADX INFO: renamed from: G0 */
    public final /* synthetic */ void m47093G0(int i10, boolean z10) {
        this.f44591v.mo46490z(i10, this.f44566a[i10].m52990F(), z10);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad A[PHI: r2 r7 r9
      0x00ad: PHI (r2v2 com.google.android.gms.internal.ads.iy5) = (r2v1 com.google.android.gms.internal.ads.iy5), (r2v11 com.google.android.gms.internal.ads.iy5) binds: [B:31:0x0083, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r7v3 long) = (r7v2 long), (r7v11 long) binds: [B:31:0x0083, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r9v2 long) = (r9v1 long), (r9v7 long) binds: [B:31:0x0083, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1 A[PHI: r3
      0x00f1: PHI (r3v3 com.google.android.gms.internal.ads.xv) = 
      (r3v2 com.google.android.gms.internal.ads.xv)
      (r3v2 com.google.android.gms.internal.ads.xv)
      (r3v12 com.google.android.gms.internal.ads.xv)
      (r3v12 com.google.android.gms.internal.ads.xv)
     binds: [B:37:0x00ba, B:39:0x00be, B:41:0x00cf, B:43:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: H */
    public final void m47094H(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        iy5 iy5Var;
        AbstractC9653xv abstractC9653xv;
        this.f44576g.mo50584S0(2);
        an5 an5Var = this.f44546G;
        if (an5Var.f42886q) {
            this.f44546G = an5Var.m46391j(SystemClock.elapsedRealtime());
        }
        this.f44543D = false;
        if (this.f44544E != null) {
            this.f44547H.m57896a(1);
            this.f44544E = null;
        }
        this.f44563X = null;
        m47103N(false, true);
        this.f44582m.m51380b();
        this.f44559T = 1000000000000L;
        try {
            m47105U();
        } catch (lj5 | RuntimeException e10) {
            t82.m56038f("ExoPlayerImplInternal", "Disable failed.", e10);
        }
        if (z10) {
            mn5[] mn5VarArr = this.f44566a;
            for (int i10 = 0; i10 < 2; i10++) {
                try {
                    mn5VarArr[i10].m53018g();
                } catch (RuntimeException e11) {
                    t82.m56038f("ExoPlayerImplInternal", "Reset failed.", e11);
                }
            }
        }
        this.f44557R = 0;
        an5 an5Var2 = this.f44546G;
        iy5 iy5Var2 = an5Var2.f42871b;
        long jLongValue = an5Var2.f42889t;
        long j10 = (this.f44546G.f42871b.m50982b() || m47074M(this.f44546G, this.f44580k)) ? this.f44546G.f42872c : this.f44546G.f42889t;
        if (z11) {
            this.f44558S = null;
            Pair pairM47096I = m47096I(this.f44546G.f42870a);
            iy5Var2 = (iy5) pairM47096I.first;
            jLongValue = ((Long) pairM47096I.second).longValue();
            j10 = -9223372036854775807L;
            z14 = iy5Var2.equals(this.f44546G.f42871b) ? false : true;
        }
        long j11 = jLongValue;
        long j12 = j10;
        mm5 mm5Var = this.f44586q;
        mm5Var.m52955Q();
        this.f44553N = false;
        AbstractC9653xv abstractC9653xvM49809z = this.f44546G.f42870a;
        if (z12 && (abstractC9653xvM49809z instanceof gn5)) {
            abstractC9653xvM49809z = ((gn5) abstractC9653xvM49809z).m49809z(this.f44587r.m58308q());
            if (iy5Var2.f50141b != -1) {
                Object obj = iy5Var2.f50140a;
                C9539ut c9539ut = this.f44580k;
                abstractC9653xvM49809z.mo57868o(obj, c9539ut);
                C9615wu c9615wu = this.f44579j;
                abstractC9653xvM49809z.mo47403b(c9539ut.f58076c, c9615wu, 0L);
                if (c9615wu.m57605b()) {
                    abstractC9653xv = abstractC9653xvM49809z;
                    iy5Var = new iy5(obj, iy5Var2.f50143d);
                } else {
                    iy5Var = iy5Var2;
                    abstractC9653xv = abstractC9653xvM49809z;
                }
            } else {
                iy5Var = iy5Var2;
                abstractC9653xv = abstractC9653xvM49809z;
            }
        } else {
            iy5Var = iy5Var2;
            abstractC9653xv = abstractC9653xvM49809z;
        }
        an5 an5Var3 = this.f44546G;
        int i11 = an5Var3.f42874e;
        lj5 lj5Var = z13 ? null : an5Var3.f42875f;
        n06 n06Var = z14 ? n06.f53059d : an5Var3.f42877h;
        C9547v0 c9547v0 = z14 ? this.f44574e : an5Var3.f42878i;
        List listM52735r = z14 ? m94.m52735r() : an5Var3.f42879j;
        an5 an5Var4 = this.f44546G;
        this.f44546G = new an5(abstractC9653xv, iy5Var, j12, j11, i11, lj5Var, false, n06Var, c9547v0, listM52735r, iy5Var, an5Var4.f42881l, an5Var4.f42882m, an5Var4.f42883n, an5Var4.f42884o, j11, 0L, j11, 0L, false, false);
        if (z12) {
            mm5Var.m52940B();
            this.f44587r.m58298g();
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final /* synthetic */ void m47095H0(int i10) {
        this.f44591v.mo46483s(i10);
    }

    /* JADX INFO: renamed from: I */
    public final Pair m47096I(AbstractC9653xv abstractC9653xv) {
        long j10 = 0;
        if (abstractC9653xv.m57992g()) {
            return Pair.create(an5.m46383b(), 0L);
        }
        int iMo57193k = abstractC9653xv.mo57193k(this.f44555P);
        C9615wu c9615wu = this.f44579j;
        C9539ut c9539ut = this.f44580k;
        Pair pairM57994m = abstractC9653xv.m57994m(c9615wu, c9539ut, iMo57193k, -9223372036854775807L);
        iy5 iy5VarM52958b = this.f44586q.m52958b(this.f44546G, abstractC9653xv, pairM57994m.first, 0L, true, false);
        long jLongValue = ((Long) pairM57994m.second).longValue();
        if (iy5VarM52958b.m50982b()) {
            abstractC9653xv.mo57868o(iy5VarM52958b.f50140a, c9539ut);
            if (iy5VarM52958b.f50142c == c9539ut.m56696d(iy5VarM52958b.f50141b)) {
                c9539ut.m56701i();
            }
        } else {
            j10 = jLongValue;
        }
        return Pair.create(iy5VarM52958b, Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: J */
    public final void m47098J(int i10) throws Throwable {
        mn5 mn5Var = this.f44566a[i10];
        try {
            jm5 jm5VarM52943E = this.f44586q.m52943E();
            if (jm5VarM52943E == null) {
                throw null;
            }
            mn5Var.m53006V(jm5VarM52943E);
        } catch (IOException e10) {
            e = e10;
            mn5Var.m52990F();
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            mn5Var.m52990F();
            throw e;
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final /* synthetic */ m12 m47099J0() {
        return this.f44576g;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m47100K() {
        if (!this.f44593x) {
            return false;
        }
        mn5[] mn5VarArr = this.f44566a;
        for (int i10 = 0; i10 < 2; i10++) {
            if (mn5VarArr[i10].m52988D()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m47101K0(List list, int i10, long j10, g06 g06Var) {
        this.f44576g.mo50594j(17, new ul5(list, g06Var, i10, j10, null)).mo50158k();
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final boolean m47097I0() {
        if (!this.f44590u) {
            if (!this.f44542C) {
                return false;
            }
            boolean z10 = this.f44541B.f54570f;
        }
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final void m47103N(boolean z10, boolean z11) {
        this.f44551L = z10;
        long jElapsedRealtime = -9223372036854775807L;
        if (z10 && !z11) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f44552M = jElapsedRealtime;
    }

    /* JADX INFO: renamed from: T */
    public final void m47104T(AbstractC9653xv abstractC9653xv, AbstractC9653xv abstractC9653xv2) {
        if (abstractC9653xv.m57992g() && abstractC9653xv2.m57992g()) {
            return;
        }
        ArrayList arrayList = this.f44583n;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((wl5) arrayList.get(size)).f59172a;
            String str = m93.f52494a;
            throw null;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m47105U() throws lj5 {
        int i10 = 0;
        while (true) {
            mn5[] mn5VarArr = this.f44566a;
            if (i10 >= 2) {
                this.f44567a0 = -9223372036854775807L;
                return;
            }
            int iM52989E = mn5VarArr[i10].m52989E();
            mn5VarArr[i10].m53011a(this.f44582m);
            m47155y(i10, false);
            this.f44557R -= iM52989E;
            i10++;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m47106V() {
        if (this.f44593x && m47100K()) {
            mn5[] mn5VarArr = this.f44566a;
            for (int i10 = 0; i10 < 2; i10++) {
                mn5 mn5Var = mn5VarArr[i10];
                int iM52989E = mn5Var.m52989E();
                mn5Var.m53014c(this.f44582m);
                this.f44557R -= iM52989E - mn5Var.m52989E();
            }
            this.f44567a0 = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m47107W() throws lj5 {
        m47108X();
        m47143s(true);
    }

    /* JADX INFO: renamed from: X */
    public final void m47108X() throws lj5 {
        C9547v0 c9547v0M51421k;
        C9547v0 c9547v0;
        boolean z10;
        bm5 bm5Var;
        int i10;
        jj5 jj5Var = this.f44582m;
        float f10 = jj5Var.mo50763I0().f47644a;
        mm5 mm5Var = this.f44586q;
        jm5 jm5VarM52943E = mm5Var.m52943E();
        jm5 jm5VarM52946H = mm5Var.m52946H();
        C9547v0 c9547v1 = null;
        boolean z11 = true;
        loop0: while (true) {
            if (jm5VarM52943E == null || !jm5VarM52943E.f50904e) {
                return;
            }
            an5 an5Var = this.f44546G;
            c9547v0M51421k = jm5VarM52943E.m51421k(f10, an5Var.f42870a, an5Var.f42881l);
            c9547v0 = jm5VarM52943E == mm5Var.m52943E() ? c9547v0M51421k : c9547v1;
            C9547v0 c9547v0M51428r = jm5VarM52943E.m51428r();
            z10 = false;
            if (c9547v0M51428r == null) {
                break;
            }
            InterfaceC9248n0[] interfaceC9248n0Arr = c9547v0M51421k.f58262c;
            if (c9547v0M51428r.f58262c.length != interfaceC9248n0Arr.length) {
                break;
            }
            for (int i11 = 0; i11 < interfaceC9248n0Arr.length; i11++) {
                if (!c9547v0M51421k.m56814b(c9547v0M51428r, i11)) {
                    break loop0;
                }
            }
            if (jm5VarM52943E != jm5VarM52946H) {
                z10 = true;
            }
            z11 &= z10;
            jm5VarM52943E = jm5VarM52943E.m51426p();
            c9547v1 = c9547v0;
        }
        if (z11) {
            jm5 jm5VarM52943E2 = mm5Var.m52943E();
            int iM52952N = mm5Var.m52952N(jm5VarM52943E2) & 1;
            mn5[] mn5VarArr = this.f44566a;
            boolean[] zArr = new boolean[2];
            c9547v0.getClass();
            long jM51423m = jm5VarM52943E2.m51423m(c9547v0, this.f44546G.f42889t, 1 == iM52952N, zArr);
            an5 an5Var2 = this.f44546G;
            if (an5Var2.f42874e != 4 && jM51423m != an5Var2.f42889t) {
                z10 = true;
            }
            an5 an5Var3 = this.f44546G;
            i10 = 2;
            bm5Var = this;
            bm5Var.f44546G = m47129j0(an5Var3.f42871b, jM51423m, an5Var3.f42872c, an5Var3.f42873d, z10, 5);
            if (z10) {
                bm5Var.m47090E(jM51423m, true);
            }
            bm5Var.m47106V();
            boolean[] zArr2 = new boolean[2];
            for (int i12 = 0; i12 < 2; i12++) {
                int iM52989E = mn5VarArr[i12].m52989E();
                zArr2[i12] = mn5VarArr[i12].m53025n();
                mn5VarArr[i12].m53015d(jm5VarM52943E2.f50902c[i12], jj5Var, bm5Var.f44559T, zArr[i12]);
                if (iM52989E - mn5VarArr[i12].m52989E() > 0) {
                    bm5Var.m47155y(i12, false);
                }
                bm5Var.f44557R -= iM52989E - mn5VarArr[i12].m52989E();
            }
            bm5Var.m47131l0(zArr2, bm5Var.f44559T);
            m47079S(jm5VarM52943E2);
        } else {
            bm5Var = this;
            i10 = 2;
            mm5Var.m52952N(jm5VarM52943E);
            if (jm5VarM52943E.f50904e) {
                long jMax = Math.max(jm5VarM52943E.f50906g.f51485b, bm5Var.f44559T - jm5VarM52943E.m51411a());
                if (bm5Var.f44593x) {
                    int i13 = 0;
                    while (true) {
                        mn5[] mn5VarArr2 = bm5Var.f44566a;
                        if (i13 >= 2) {
                            break;
                        }
                        if (Objects.equals(mm5Var.m52947I(i13), jm5VarM52943E) && mn5VarArr2[i13].m53002R(jm5VarM52943E)) {
                            bm5Var.m47106V();
                            break;
                        }
                        i13++;
                    }
                }
                jm5VarM52943E.m51422l(c9547v0M51421k, jMax, false);
            }
        }
        bm5Var.m47134n0(true);
        if (bm5Var.f44546G.f42874e != 4) {
            bm5Var.m47125h0();
            bm5Var.m47149v();
            bm5Var.f44576g.mo50588d(i10);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m47109Y() {
        jm5 jm5VarM52943E = this.f44586q.m52943E();
        long j10 = jm5VarM52943E.f50906g.f51488e;
        if (jm5VarM52943E.f50904e) {
            return j10 == -9223372036854775807L || this.f44546G.f42889t < j10 || !m47144s0();
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: Z */
    public final void m47110Z(com.google.android.gms.internal.ads.AbstractC9653xv r37, boolean r38) throws com.google.android.gms.internal.ads.lj5 {
        /*
            Method dump skipped, instruction units count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bm5.m47110Z(com.google.android.gms.internal.ads.xv, boolean):void");
    }

    @Override // com.google.android.gms.internal.ads.ul0
    /* JADX INFO: renamed from: a */
    public final void mo47111a(float f10) {
        this.f44576g.mo50588d(34);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m47112a0(AbstractC9653xv abstractC9653xv, iy5 iy5Var, AbstractC9653xv abstractC9653xv2, iy5 iy5Var2, long j10, boolean z10) throws lj5 {
        if (!m47082A(abstractC9653xv, iy5Var)) {
            C8972fl c8972fl = iy5Var.m50982b() ? C8972fl.f47643d : this.f44546G.f42884o;
            if (this.f44582m.mo50763I0().equals(c8972fl)) {
                return;
            }
            m47151w(c8972fl);
            m47124g0(this.f44546G.f42884o, c8972fl.f47644a, false, false);
            return;
        }
        Object obj = iy5Var.f50140a;
        C9539ut c9539ut = this.f44580k;
        int i10 = abstractC9653xv.mo57868o(obj, c9539ut).f58076c;
        C9615wu c9615wu = this.f44579j;
        abstractC9653xv.mo47403b(i10, c9615wu, 0L);
        ej5 ej5Var = this.f44573d0;
        C9178l4 c9178l4 = c9615wu.f59361i;
        String str = m93.f52494a;
        ej5Var.m48746a(c9178l4);
        if (j10 != -9223372036854775807L) {
            ej5Var.m48747b(m47157z(abstractC9653xv, obj, j10));
            return;
        }
        if (!Objects.equals(!abstractC9653xv2.m57992g() ? abstractC9653xv2.mo47403b(abstractC9653xv2.mo57868o(iy5Var2.f50140a, c9539ut).f58076c, c9615wu, 0L).f59353a : null, c9615wu.f59353a) || z10) {
            ej5Var.m48747b(-9223372036854775807L);
        }
    }

    @Override // com.google.android.gms.internal.ads.ul0
    /* JADX INFO: renamed from: b */
    public final void mo47113b(int i10) {
        this.f44576g.mo50585a(33, i10, 0).mo50158k();
    }

    /* JADX INFO: renamed from: b0 */
    public final long m47114b0(jm5 jm5Var, int i10) {
        if (jm5Var == null) {
            return 0L;
        }
        if (jm5Var.f50904e) {
            mn5[] mn5VarArr = this.f44566a;
            if (mn5VarArr[i10].m53001Q(jm5Var)) {
                return mn5VarArr[i10].m52991G(jm5Var);
            }
        }
        return jm5Var.m51411a();
    }

    @Override // com.google.android.gms.internal.ads.ij5
    /* JADX INFO: renamed from: c */
    public final void mo47115c(C8972fl c8972fl) {
        this.f44576g.mo50594j(16, c8972fl).mo50158k();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m47116c0() {
        mm5 mm5Var = this.f44586q;
        mm5Var.m52953O();
        jm5 jm5VarM52942D = mm5Var.m52942D();
        if (jm5VarM52942D != null) {
            if (!jm5VarM52942D.f50903d || jm5VarM52942D.f50904e) {
                gy5 gy5Var = jm5VarM52942D.f50900a;
                if (gy5Var.mo46712i()) {
                    return;
                }
                if (this.f44575f.mo49383g(this.f44589t, this.f44546G.f42870a, jm5VarM52942D.f50906g.f51484a, jm5VarM52942D.f50904e ? gy5Var.mo46719p() : 0L)) {
                    if (!jm5VarM52942D.f50903d) {
                        jm5VarM52942D.m51429s(this, jm5VarM52942D.f50906g.f51485b);
                        return;
                    }
                    gm5 gm5Var = new gm5();
                    gm5Var.m49788a(this.f44559T - jm5VarM52942D.m51411a());
                    gm5Var.m49789b(this.f44582m.mo50763I0().f47644a);
                    gm5Var.m49790c(this.f44552M);
                    jm5VarM52942D.m51420j(new hm5(gm5Var, null));
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.cn5
    /* JADX INFO: renamed from: d */
    public final void mo47117d(en5 en5Var) {
        if (!this.f44548I && this.f44578i.getThread().isAlive()) {
            this.f44576g.mo50594j(14, en5Var).mo50158k();
        } else {
            t82.m56035c("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            en5Var.m48800i(false);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m47118d0() {
        for (int i10 = 0; i10 < 2; i10++) {
            mm5 mm5Var = this.f44586q;
            if (!Objects.equals(mm5Var.m52943E(), mm5Var.m52944F(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9252n3
    /* JADX INFO: renamed from: e */
    public final void mo47119e(long j10, long j11, lv5 lv5Var, MediaFormat mediaFormat) {
        if (this.f44543D) {
            this.f44576g.mo50587c(37).mo50158k();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m47120e0() {
        jm5 jm5VarM52943E = this.f44586q.m52943E();
        boolean z10 = false;
        if (jm5VarM52943E != null && jm5VarM52943E.f50906g.f51491h && this.f44549J) {
            z10 = true;
        }
        this.f44550K = z10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9472t0
    /* JADX INFO: renamed from: f */
    public final void mo47121f(l50 l50Var) {
        this.f44576g.mo50594j(10, l50Var).mo50158k();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m47122f0(C8972fl c8972fl, boolean z10) throws lj5 {
        m47124g0(c8972fl, c8972fl.f47644a, true, z10);
    }

    @Override // com.google.android.gms.internal.ads.xm5
    /* JADX INFO: renamed from: g */
    public final void mo47123g() {
        m12 m12Var = this.f44576g;
        m12Var.mo50584S0(2);
        m12Var.mo50588d(22);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m47124g0(C8972fl c8972fl, float f10, boolean z10, boolean z11) throws lj5 {
        int i10;
        if (z10) {
            if (z11) {
                this.f44547H.m57896a(1);
            }
            an5 an5Var = this.f44546G;
            if (an5Var.f42886q) {
                this.f44546G = an5Var.m46391j(SystemClock.elapsedRealtime());
            }
            an5 an5Var2 = this.f44546G;
            this.f44546G = new an5(an5Var2.f42870a, an5Var2.f42871b, an5Var2.f42872c, an5Var2.f42873d, an5Var2.f42874e, an5Var2.f42875f, an5Var2.f42876g, an5Var2.f42877h, an5Var2.f42878i, an5Var2.f42879j, an5Var2.f42880k, an5Var2.f42881l, an5Var2.f42882m, an5Var2.f42883n, c8972fl, an5Var2.f42887r, an5Var2.f42888s, an5Var2.f42889t, an5Var2.f42890u, false, an5Var2.f42886q);
        }
        float f11 = c8972fl.f47644a;
        jm5 jm5VarM52943E = this.f44586q.m52943E();
        while (true) {
            i10 = 0;
            if (jm5VarM52943E == null) {
                break;
            }
            InterfaceC9248n0[] interfaceC9248n0Arr = jm5VarM52943E.m51428r().f58262c;
            int length = interfaceC9248n0Arr.length;
            while (i10 < length) {
                InterfaceC9248n0 interfaceC9248n0 = interfaceC9248n0Arr[i10];
                i10++;
            }
            jm5VarM52943E = jm5VarM52943E.m51426p();
        }
        mn5[] mn5VarArr = this.f44566a;
        while (i10 < 2) {
            mn5VarArr[i10].m52998N(f10, f11);
            i10++;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m47125h0() {
        long jM51411a;
        mm5 mm5Var = this.f44586q;
        boolean zMo49386j = false;
        if (m47077Q(mm5Var.m52941C())) {
            jm5 jm5VarM52941C = mm5Var.m52941C();
            long jM47138p0 = m47138p0(jm5VarM52941C.m51417g());
            jm5 jm5VarM52943E = mm5Var.m52943E();
            long jM51411a2 = this.f44559T;
            if (jm5VarM52941C == jm5VarM52943E) {
                jM51411a = jm5VarM52941C.m51411a();
            } else {
                jM51411a2 -= jm5VarM52941C.m51411a();
                jM51411a = jm5VarM52941C.f50906g.f51485b;
            }
            em5 em5Var = new em5(this.f44589t, this.f44546G.f42870a, jm5VarM52941C.f50906g.f51484a, jM51411a2 - jM51411a, jM47138p0, this.f44582m.mo50763I0().f47644a, this.f44546G.f42881l, this.f44551L, m47082A(this.f44546G.f42870a, jm5VarM52941C.f50906g.f51484a) ? this.f44573d0.m48750e() : -9223372036854775807L, this.f44552M);
            fm5 fm5Var = this.f44575f;
            boolean zMo49386j2 = fm5Var.mo49386j(em5Var);
            jm5 jm5VarM52943E2 = mm5Var.m52943E();
            if (zMo49386j2 || !jm5VarM52943E2.f50904e || jM47138p0 >= 500000 || this.f44581l <= 0) {
                zMo49386j = zMo49386j2;
            } else {
                jm5VarM52943E2.f50900a.mo46705b(this.f44546G.f42889t, false);
                zMo49386j = fm5Var.mo49386j(em5Var);
            }
        }
        this.f44553N = zMo49386j;
        if (zMo49386j) {
            jm5 jm5VarM52941C2 = mm5Var.m52941C();
            jm5VarM52941C2.getClass();
            gm5 gm5Var = new gm5();
            gm5Var.m49788a(this.f44559T - jm5VarM52941C2.m51411a());
            gm5Var.m49789b(this.f44582m.mo50763I0().f47644a);
            gm5Var.m49790c(this.f44552M);
            jm5VarM52941C2.m51420j(new hm5(gm5Var, null));
        }
        m47127i0();
    }

    /* JADX WARN: Code duplicated, block: B:258:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:260:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:263:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:265:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:271:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:274:0x05e7 A[LOOP:9: B:272:0x05dd->B:274:0x05e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:288:0x0634  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z10;
        lj5 lj5Var;
        int i10;
        mm5 mm5Var;
        jm5 jm5VarM52943E;
        iy5 iy5Var;
        try {
            ja1 ja1Var = null;
            try {
                switch (message.what) {
                    case 1:
                        z10 = true;
                        boolean z11 = message.arg1 != 0;
                        int i11 = message.arg2;
                        m47135o(z11, i11 >> 4, true, i11 & 15);
                        m47130l(message.what);
                        return z10;
                    case 2:
                        z10 = true;
                        m47153x();
                        m47130l(message.what);
                        return z10;
                    case 3:
                        z10 = true;
                        m47086C((am5) message.obj);
                        m47130l(message.what);
                        return z10;
                    case 4:
                        z10 = true;
                        m47151w((C8972fl) message.obj);
                        m47122f0(this.f44582m.mo50763I0(), true);
                        m47130l(message.what);
                        return z10;
                    case 5:
                        z10 = true;
                        this.f44540A = (qn5) message.obj;
                        m47130l(message.what);
                        return z10;
                    case 6:
                        z10 = true;
                        m47092G(false, true);
                        m47130l(message.what);
                        return z10;
                    case 7:
                        du1 du1Var = (du1) message.obj;
                        try {
                            m47094H(true, false, true, false);
                            int i12 = 0;
                            while (true) {
                                mn5[] mn5VarArr = this.f44566a;
                                if (i12 >= 2) {
                                    this.f44575f.mo49382f(this.f44589t);
                                    this.f44594y.m56177d();
                                    this.f44572d.mo52097d();
                                    m47128j(1);
                                    return true;
                                }
                                this.f44568b[i12].mo51869w();
                                mn5VarArr[i12].m53020i();
                                i12++;
                            }
                        } finally {
                            this.f44576g.mo50589e(null);
                            this.f44577h.m47170b();
                            du1Var.m48363a();
                        }
                        break;
                    case 8:
                        gy5 gy5Var = (gy5) message.obj;
                        mm5 mm5Var2 = this.f44586q;
                        if (mm5Var2.m52974v(gy5Var)) {
                            jm5 jm5VarM52941C = mm5Var2.m52941C();
                            if (jm5VarM52941C == null) {
                                throw null;
                            }
                            if (!jm5VarM52941C.f50904e) {
                                float f10 = this.f44582m.mo50763I0().f47644a;
                                an5 an5Var = this.f44546G;
                                jm5VarM52941C.m51418h(f10, an5Var.f42870a, an5Var.f42881l);
                            }
                            m47142r0(jm5VarM52941C.f50906g.f51484a, jm5VarM52941C.m51427q(), jm5VarM52941C.m51428r());
                            if (jm5VarM52941C == mm5Var2.m52943E()) {
                                m47090E(jm5VarM52941C.f50906g.f51485b, true);
                                m47081k0();
                                m47079S(jm5VarM52941C);
                                an5 an5Var2 = this.f44546G;
                                iy5 iy5Var2 = an5Var2.f42871b;
                                long j10 = jm5VarM52941C.f50906g.f51485b;
                                z10 = true;
                                this.f44546G = m47129j0(iy5Var2, j10, an5Var2.f42872c, j10, false, 5);
                            } else {
                                z10 = true;
                            }
                            m47125h0();
                        } else {
                            z10 = true;
                            jm5 jm5VarM52954P = mm5Var2.m52954P(gy5Var);
                            if (jm5VarM52954P != null) {
                                g64.m49637h(!jm5VarM52954P.f50904e);
                                float f11 = this.f44582m.mo50763I0().f47644a;
                                an5 an5Var3 = this.f44546G;
                                jm5VarM52954P.m51418h(f11, an5Var3.f42870a, an5Var3.f42881l);
                                if (mm5Var2.m52975w(gy5Var)) {
                                    m47116c0();
                                }
                            }
                        }
                        m47130l(message.what);
                        return z10;
                    case 9:
                        gy5 gy5Var2 = (gy5) message.obj;
                        mm5 mm5Var3 = this.f44586q;
                        if (mm5Var3.m52974v(gy5Var2)) {
                            mm5Var3.m52976x(this.f44559T);
                            m47125h0();
                        } else if (mm5Var3.m52975w(gy5Var2)) {
                            m47116c0();
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 10:
                        this.f44572d.mo52096c((l50) message.obj);
                        m47108X();
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 11:
                        int i13 = message.arg1;
                        this.f44554O = i13;
                        int iM52971s = this.f44586q.m52971s(this.f44546G.f42870a, i13);
                        if ((iM52971s & 1) != 0) {
                            m47143s(true);
                        } else if ((iM52971s & 2) != 0) {
                            m47106V();
                        }
                        m47134n0(false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 12:
                        boolean z12 = message.arg1 != 0;
                        this.f44555P = z12;
                        int iM52972t = this.f44586q.m52972t(this.f44546G.f42870a, z12);
                        if ((iM52972t & 1) != 0) {
                            m47143s(true);
                        } else if ((iM52972t & 2) != 0) {
                            m47106V();
                        }
                        m47134n0(false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 13:
                        boolean z13 = message.arg1 != 0;
                        du1 du1Var2 = (du1) message.obj;
                        if (this.f44556Q != z13) {
                            this.f44556Q = z13;
                            if (!z13) {
                                mn5[] mn5VarArr2 = this.f44566a;
                                for (int i14 = 0; i14 < 2; i14++) {
                                    mn5VarArr2[i14].m53018g();
                                }
                            }
                        }
                        if (du1Var2 != null) {
                            du1Var2.m48363a();
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 14:
                        en5 en5Var = (en5) message.obj;
                        if (en5Var.m48797f() == this.f44578i) {
                            m47076P(en5Var);
                            int i15 = this.f44546G.f42874e;
                            if (i15 == 3 || i15 == 2) {
                                this.f44576g.mo50588d(2);
                            }
                        } else {
                            this.f44576g.mo50594j(15, en5Var).mo50158k();
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 15:
                        final en5 en5Var2 = (en5) message.obj;
                        Looper looperM48797f = en5Var2.m48797f();
                        if (looperM48797f.getThread().isAlive()) {
                            this.f44584o.mo49555a(looperM48797f, null).mo50593i(new Runnable(this) { // from class: com.google.android.gms.internal.ads.sl5
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    bm5.m47080h(en5Var2);
                                }
                            });
                        } else {
                            t82.m56035c("TAG", "Trying to send message on a dead thread.");
                            en5Var2.m48800i(false);
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 16:
                        m47122f0((C8972fl) message.obj, false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 17:
                        ul5 ul5Var = (ul5) message.obj;
                        this.f44547H.m57896a(1);
                        if (ul5Var.m56624b() != -1) {
                            this.f44558S = new am5(new gn5(ul5Var.m56623a(), ul5Var.m56626d()), ul5Var.m56624b(), ul5Var.m56625c());
                        }
                        m47110Z(this.f44587r.m58303l(ul5Var.m56623a(), ul5Var.m56626d()), false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 18:
                        ul5 ul5Var2 = (ul5) message.obj;
                        int iM58294c = message.arg1;
                        this.f44547H.m57896a(1);
                        ym5 ym5Var = this.f44587r;
                        if (iM58294c == -1) {
                            iM58294c = ym5Var.m58294c();
                        }
                        m47110Z(ym5Var.m58304m(iM58294c, ul5Var2.m56623a(), ul5Var2.m56626d()), false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 19:
                        vl5 vl5Var = (vl5) message.obj;
                        this.f44547H.m57896a(1);
                        ym5 ym5Var2 = this.f44587r;
                        int i16 = vl5Var.f58566a;
                        m47110Z(ym5Var2.m58306o(0, 0, 0, null), false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 20:
                        int i17 = message.arg1;
                        int i18 = message.arg2;
                        g06 g06Var = (g06) message.obj;
                        this.f44547H.m57896a(1);
                        m47110Z(this.f44587r.m58305n(i17, i18, g06Var), false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 21:
                        g06 g06Var2 = (g06) message.obj;
                        this.f44547H.m57896a(1);
                        m47110Z(this.f44587r.m58307p(g06Var2), false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 22:
                        m47110Z(this.f44587r.m58299h(), true);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 23:
                        this.f44549J = message.arg1 != 0;
                        m47120e0();
                        if (this.f44550K && m47118d0()) {
                            m47143s(true);
                            m47134n0(false);
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 24:
                        this.f44595z = message.arg1 != 0;
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 25:
                        m47107W();
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 26:
                        m47107W();
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 27:
                        int i19 = message.arg1;
                        int i20 = message.arg2;
                        List list = (List) message.obj;
                        this.f44547H.m57896a(1);
                        m47110Z(this.f44587r.m58292a(i19, i20, list), false);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 28:
                        wj5 wj5Var = (wj5) message.obj;
                        this.f44565Z = wj5Var;
                        this.f44586q.m52973u(this.f44546G.f42870a, wj5Var);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 29:
                        this.f44547H.m57896a(1);
                        m47094H(false, false, false, true);
                        this.f44575f.mo49377a(this.f44589t);
                        m47128j(true != this.f44546G.f42870a.m57992g() ? 2 : 4);
                        m47137p();
                        this.f44587r.m58295d();
                        this.f44576g.mo50588d(2);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 30:
                        Pair pair = (Pair) message.obj;
                        Object obj = pair.first;
                        du1 du1Var3 = (du1) pair.second;
                        mn5[] mn5VarArr3 = this.f44566a;
                        for (int i21 = 0; i21 < 2; i21++) {
                            mn5VarArr3[i21].m53021j(obj);
                        }
                        int i22 = this.f44546G.f42874e;
                        if (i22 == 3 || i22 == 2) {
                            this.f44576g.mo50588d(2);
                        }
                        if (du1Var3 != null) {
                            du1Var3.m48363a();
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 31:
                        ja1 ja1Var2 = (ja1) message.obj;
                        int i23 = message.arg1;
                        this.f44572d.mo52099f(ja1Var2);
                        tm0 tm0Var = this.f44594y;
                        if (i23 != 0) {
                            ja1Var = ja1Var2;
                        }
                        tm0Var.m56175b(ja1Var);
                        m47137p();
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 32:
                        m47132m(((Float) message.obj).floatValue());
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 33:
                        int i24 = message.arg1;
                        an5 an5Var4 = this.f44546G;
                        m47141r(an5Var4.f42881l, i24, an5Var4.f42883n, an5Var4.f42882m);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 34:
                        m47132m(this.f44571c0);
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 35:
                        InterfaceC9252n3 interfaceC9252n3 = (InterfaceC9252n3) message.obj;
                        mn5[] mn5VarArr4 = this.f44566a;
                        for (int i25 = 0; i25 < 2; i25++) {
                            mn5VarArr4[i25].m53022k(interfaceC9252n3);
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 36:
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        if (!zBooleanValue) {
                            if (this.f44544E != null && this.f44543D && !this.f44576g.mo50586b(37)) {
                                this.f44545F++;
                            }
                            final int i26 = this.f44545F;
                            if (i26 > 0) {
                                this.f44592w.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.rl5
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f55679a.m47095H0(i26);
                                    }
                                });
                            }
                            this.f44545F = 0;
                            this.f44543D = false;
                            this.f44576g.mo50584S0(37);
                            am5 am5Var = this.f44544E;
                            if (am5Var != null) {
                                m47086C(am5Var);
                                this.f44544E = null;
                                this.f44543D = false;
                            }
                        }
                        this.f44542C = zBooleanValue;
                        m47073F();
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 37:
                        this.f44543D = false;
                        am5 am5Var2 = this.f44544E;
                        if (am5Var2 != null) {
                            m47086C(am5Var2);
                            this.f44544E = null;
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 38:
                        this.f44541B = (pn5) message.obj;
                        m47073F();
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 39:
                        mn5[] mn5VarArr5 = this.f44566a;
                        for (int i27 = 0; i27 < 2; i27++) {
                            mn5VarArr5[i27].m52990F();
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    case 40:
                        int i28 = message.arg1;
                        mn5[] mn5VarArr6 = this.f44566a;
                        for (int i29 = 0; i29 < 2; i29++) {
                            mn5VarArr6[i29].m53024m(i28);
                        }
                        z10 = true;
                        m47130l(message.what);
                        return z10;
                    default:
                        return false;
                }
            } catch (av5 e10) {
                e = e10;
                m47126i(e, e.f43080a);
            } catch (C8896dj e11) {
                e = e11;
                m47126i(e, e.f45974b == 1 ? true != e.f45973a ? 3003 : 3001 : 1000);
            } catch (lj5 e12) {
                e = e12;
                if (e.f52039c == 1 && e.f52044h == null) {
                    mn5[] mn5VarArr7 = this.f44566a;
                    int i30 = e.f52041e;
                    mm5 mm5Var4 = this.f44586q;
                    mn5 mn5Var = mn5VarArr7[i30];
                    jm5 jm5VarM52943E2 = mm5Var4.m52943E();
                    while (jm5VarM52943E2 != null && !mn5Var.m53001Q(jm5VarM52943E2)) {
                        jm5VarM52943E2 = jm5VarM52943E2.m51426p();
                    }
                    if (jm5VarM52943E2 == null) {
                        jm5VarM52943E2 = mm5Var4.m52945G();
                    }
                    if (jm5VarM52943E2 != null) {
                        e = e.m52324d(jm5VarM52943E2.f50906g.f51484a);
                    }
                }
                if (e.f52039c != 1 || (iy5Var = e.f52044h) == null) {
                    lj5Var = this.f44563X;
                    if (lj5Var != null) {
                        lj5Var.addSuppressed(e);
                        e = this.f44563X;
                    }
                    if (e.f52039c == 1) {
                        mm5Var = this.f44586q;
                        if (mm5Var.m52943E() != mm5Var.m52946H()) {
                            jm5VarM52943E = mm5Var.m52943E();
                            while (jm5VarM52943E != null && !Objects.equals(jm5VarM52943E.f50906g.f51484a, e.f52044h)) {
                                jm5VarM52943E = jm5VarM52943E.m51426p();
                            }
                            if (jm5VarM52943E == null) {
                                jm5VarM52943E = mm5Var.m52945G();
                            }
                            while (!Objects.equals(mm5Var.m52943E(), jm5VarM52943E)) {
                                mm5Var.m52951M();
                            }
                            jm5 jm5VarM52943E3 = mm5Var.m52943E();
                            jm5VarM52943E3.getClass();
                            m47130l(message.what);
                            km5 km5Var = jm5VarM52943E3.f50906g;
                            iy5 iy5Var3 = km5Var.f51484a;
                            long j11 = km5Var.f51485b;
                            this.f44546G = m47129j0(iy5Var3, j11, km5Var.f51487d, j11, true, 0);
                        }
                    }
                    if (e.f52045i || !(this.f44563X == null || (i10 = e.f46994a) == 5004 || i10 == 5003)) {
                        t82.m56038f("ExoPlayerImplInternal", "Playback error", e);
                        m47094H(true, false, true, false);
                        this.f44547H.m57896a(0);
                        this.f44575f.mo49384h(this.f44589t);
                        this.f44594y.m56176c(this.f44546G.f42881l, 1);
                        m47128j(1);
                        this.f44546G = this.f44546G.m46387f(e);
                    } else {
                        t82.m56036d("ExoPlayerImplInternal", "Recoverable renderer error", e);
                        if (this.f44563X == null) {
                            this.f44563X = e;
                        }
                        m12 m12Var = this.f44576g;
                        m12Var.mo50590f(m12Var.mo50594j(25, e));
                    }
                } else {
                    int i31 = e.f52041e;
                    mm5 mm5Var5 = this.f44586q;
                    if (mm5Var5.m52947I(i31) != null && mm5Var5.m52947I(i31).f50906g.f51484a.equals(iy5Var) && this.f44566a[i31].m53002R(mm5Var5.m52947I(i31))) {
                        this.f44569b0 = true;
                        m47106V();
                        jm5 jm5VarM52947I = mm5Var5.m52947I(i31);
                        jm5 jm5VarM52943E4 = mm5Var5.m52943E();
                        if (mm5Var5.m52943E() != jm5VarM52947I) {
                            while (jm5VarM52943E4 != null && jm5VarM52943E4.m51426p() != jm5VarM52947I) {
                                jm5VarM52943E4 = jm5VarM52943E4.m51426p();
                            }
                        }
                        mm5Var5.m52952N(jm5VarM52943E4);
                        if (this.f44546G.f42874e != 4) {
                            m47125h0();
                            this.f44576g.mo50588d(2);
                        }
                    } else {
                        lj5Var = this.f44563X;
                        if (lj5Var != null) {
                            lj5Var.addSuppressed(e);
                            e = this.f44563X;
                        }
                        if (e.f52039c == 1) {
                            mm5Var = this.f44586q;
                            if (mm5Var.m52943E() != mm5Var.m52946H()) {
                                jm5VarM52943E = mm5Var.m52943E();
                                while (jm5VarM52943E != null) {
                                    jm5VarM52943E = jm5VarM52943E.m51426p();
                                }
                                if (jm5VarM52943E == null) {
                                    jm5VarM52943E = mm5Var.m52945G();
                                }
                                while (!Objects.equals(mm5Var.m52943E(), jm5VarM52943E)) {
                                    mm5Var.m52951M();
                                }
                                jm5 jm5VarM52943E5 = mm5Var.m52943E();
                                jm5VarM52943E5.getClass();
                                m47130l(message.what);
                                km5 km5Var2 = jm5VarM52943E5.f50906g;
                                iy5 iy5Var4 = km5Var2.f51484a;
                                long j12 = km5Var2.f51485b;
                                this.f44546G = m47129j0(iy5Var4, j12, km5Var2.f51487d, j12, true, 0);
                            }
                        }
                        if (e.f52045i) {
                            t82.m56038f("ExoPlayerImplInternal", "Playback error", e);
                            m47094H(true, false, true, false);
                            this.f44547H.m57896a(0);
                            this.f44575f.mo49384h(this.f44589t);
                            this.f44594y.m56176c(this.f44546G.f42881l, 1);
                            m47128j(1);
                            this.f44546G = this.f44546G.m46387f(e);
                        } else {
                            t82.m56038f("ExoPlayerImplInternal", "Playback error", e);
                            m47094H(true, false, true, false);
                            this.f44547H.m57896a(0);
                            this.f44575f.mo49384h(this.f44589t);
                            this.f44594y.m56176c(this.f44546G.f42881l, 1);
                            m47128j(1);
                            this.f44546G = this.f44546G.m46387f(e);
                        }
                    }
                }
            } catch (vy4 e13) {
                e = e13;
                m47126i(e, e.f58814a);
            } catch (IOException e14) {
                e = e14;
                m47126i(e, 2000);
            } catch (RuntimeException e15) {
                e = e15;
                int i32 = 1004;
                if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                    i32 = 1000;
                }
                lj5 lj5VarM52323c = lj5.m52323c(e, i32);
                t82.m56038f("ExoPlayerImplInternal", "Playback error", lj5VarM52323c);
                m47094H(true, false, true, false);
                this.f44547H.m57896a(0);
                this.f44575f.mo49384h(this.f44589t);
                this.f44594y.m56176c(this.f44546G.f42881l, 1);
                m47128j(1);
                this.f44546G = this.f44546G.m46387f(lj5VarM52323c);
            }
        } catch (av5 e16) {
            e = e16;
            z10 = true;
        } catch (C8896dj e17) {
            e = e17;
            z10 = true;
        } catch (lj5 e18) {
            e = e18;
            z10 = true;
        } catch (vy4 e19) {
            e = e19;
            z10 = true;
        } catch (IOException e20) {
            e = e20;
            z10 = true;
        } catch (RuntimeException e21) {
            e = e21;
            z10 = true;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m47126i(IOException iOException, int i10) {
        mm5 mm5Var = this.f44586q;
        lj5 lj5VarM52321a = lj5.m52321a(iOException, i10);
        jm5 jm5VarM52943E = mm5Var.m52943E();
        if (jm5VarM52943E != null) {
            lj5VarM52321a = lj5VarM52321a.m52324d(jm5VarM52943E.f50906g.f51484a);
        }
        t82.m56038f("ExoPlayerImplInternal", "Playback error", lj5VarM52321a);
        m47092G(false, false);
        this.f44546G = this.f44546G.m46387f(lj5VarM52321a);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m47127i0() {
        jm5 jm5VarM52941C = this.f44586q.m52941C();
        boolean z10 = true;
        if (!this.f44553N && (jm5VarM52941C == null || !jm5VarM52941C.f50900a.mo46712i())) {
            z10 = false;
        }
        an5 an5Var = this.f44546G;
        if (z10 != an5Var.f42876g) {
            this.f44546G = an5Var.m46388g(z10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m47128j(int i10) {
        an5 an5Var = this.f44546G;
        if (an5Var.f42874e != i10) {
            if (i10 != 2) {
                this.f44564Y = -9223372036854775807L;
            }
            this.f44546G = an5Var.m46386e(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX INFO: renamed from: j0 */
    public final an5 m47129j0(iy5 iy5Var, long j10, long j11, long j12, boolean z10, int i10) {
        List list;
        n06 n06Var;
        C9547v0 c9547v0;
        jm5 jm5VarM52943E;
        int i11 = 0;
        this.f44562W = (!this.f44562W && j10 == this.f44546G.f42889t && iy5Var.equals(this.f44546G.f42871b)) ? false : true;
        m47120e0();
        an5 an5Var = this.f44546G;
        n06 n06Var2 = an5Var.f42877h;
        C9547v0 c9547v1 = an5Var.f42878i;
        List listM52735r = an5Var.f42879j;
        if (this.f44587r.m58293b()) {
            mm5 mm5Var = this.f44586q;
            jm5 jm5VarM52943E2 = mm5Var.m52943E();
            n06 n06VarM51427q = jm5VarM52943E2 == null ? n06.f53059d : jm5VarM52943E2.m51427q();
            C9547v0 c9547v0M51428r = jm5VarM52943E2 == null ? this.f44574e : jm5VarM52943E2.m51428r();
            InterfaceC9248n0[] interfaceC9248n0Arr = c9547v0M51428r.f58262c;
            i94 i94Var = new i94();
            boolean z11 = false;
            for (InterfaceC9248n0 interfaceC9248n0 : interfaceC9248n0Arr) {
                if (interfaceC9248n0 != null) {
                    C9524ue c9524ue = interfaceC9248n0.mo50507b(0).f52277l;
                    if (c9524ue == null) {
                        i94Var.m50653g(new C9524ue(-9223372036854775807L, new InterfaceC9486td[0]));
                    } else {
                        i94Var.m50653g(c9524ue);
                        z11 = true;
                    }
                }
            }
            m94 m94VarM50656j = z11 ? i94Var.m50656j() : m94.m52735r();
            if (jm5VarM52943E2 != null) {
                km5 km5Var = jm5VarM52943E2.f50906g;
                if (km5Var.f51487d != j11) {
                    jm5VarM52943E2.f50906g = km5Var.m51865b(j11);
                }
            }
            if (!m47118d0() && (jm5VarM52943E = mm5Var.m52943E()) != null) {
                C9547v0 c9547v0M51428r2 = jm5VarM52943E.m51428r();
                while (true) {
                    mn5[] mn5VarArr = this.f44566a;
                    if (i11 >= 2) {
                        break;
                    }
                    if (c9547v0M51428r2.m56813a(i11)) {
                        if (mn5VarArr[i11].m52990F() != 1) {
                            break;
                        }
                        int i12 = c9547v0M51428r2.f58261b[i11].f52094a;
                    }
                    i11++;
                }
            }
            list = m94VarM50656j;
            n06Var = n06VarM51427q;
            c9547v0 = c9547v0M51428r;
        } else {
            if (!iy5Var.equals(this.f44546G.f42871b)) {
                c9547v1 = this.f44574e;
                n06Var2 = n06.f53059d;
                listM52735r = m94.m52735r();
            }
            list = listM52735r;
            n06Var = n06Var2;
            c9547v0 = c9547v1;
        }
        if (z10) {
            this.f44547H.m57898c(i10);
        }
        return this.f44546G.m46384c(iy5Var, j10, j11, j12, m47136o0(), SystemClock.elapsedRealtime(), n06Var, c9547v0, list);
    }

    @Override // com.google.android.gms.internal.ads.fy5
    /* JADX INFO: renamed from: k */
    public final void mo46714k(gy5 gy5Var) {
        this.f44576g.mo50594j(8, gy5Var).mo50158k();
    }

    /* JADX INFO: renamed from: l */
    public final void m47130l(int i10) {
        this.f44547H.m57897b(this.f44546G);
        if (this.f44547H.m57899d()) {
            if (!this.f44546G.f42870a.m57992g()) {
                an5 an5Var = this.f44546G;
                boolean z10 = an5Var.f42870a.mo47405e(an5Var.f42871b.f50140a) != -1;
                Locale locale = Locale.US;
                an5 an5Var2 = this.f44546G;
                g64.m49638i(z10, String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", an5Var2.f42871b.f50140a, an5Var2.f42870a.getClass().getName(), Integer.valueOf(this.f44546G.f42870a.mo47985a()), Integer.valueOf(i10)));
            }
            this.f44585p.mo49755a(this.f44547H);
            this.f44547H = new xl5(this.f44546G);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m47131l0(boolean[] zArr, long j10) throws lj5 {
        mn5[] mn5VarArr;
        long j11;
        g64.m49637h(!m47118d0());
        jm5 jm5VarM52945G = this.f44586q.m52945G();
        C9547v0 c9547v0M51428r = jm5VarM52945G.m51428r();
        int i10 = 0;
        while (true) {
            mn5VarArr = this.f44566a;
            if (i10 >= 2) {
                break;
            }
            if (!c9547v0M51428r.m56813a(i10)) {
                mn5VarArr[i10].m53018g();
            }
            i10++;
        }
        int i11 = 0;
        while (i11 < 2) {
            if (!c9547v0M51428r.m56813a(i11) || mn5VarArr[i11].m53001Q(jm5VarM52945G)) {
                j11 = j10;
            } else {
                j11 = j10;
                m47133m0(jm5VarM52945G, i11, zArr[i11], j11);
            }
            i11++;
            j10 = j11;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m47132m(float f10) throws lj5 {
        this.f44571c0 = f10;
        float fM56174a = f10 * this.f44594y.m56174a();
        int i10 = 0;
        while (true) {
            mn5[] mn5VarArr = this.f44566a;
            if (i10 >= 2) {
                return;
            }
            mn5VarArr[i10].m53023l(fM56174a);
            i10++;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m47133m0(jm5 jm5Var, int i10, boolean z10, long j10) throws lj5 {
        mn5 mn5Var = this.f44566a[i10];
        if (mn5Var.m53025n()) {
            return;
        }
        boolean z11 = jm5Var == this.f44586q.m52943E();
        C9547v0 c9547v0M51428r = jm5Var.m51428r();
        ln5 ln5Var = c9547v0M51428r.f58261b[i10];
        InterfaceC9248n0 interfaceC9248n0 = c9547v0M51428r.f58262c[i10];
        boolean z12 = m47144s0() && this.f44546G.f42874e == 3;
        boolean z13 = !z10 && z12;
        this.f44557R++;
        mn5Var.m53009Y(ln5Var, interfaceC9248n0, jm5Var.f50902c[i10], this.f44559T, z13, z11, j10, jm5Var.m51411a(), jm5Var.f50906g.f51484a, this.f44582m);
        mn5Var.m53010Z(11, new nl5(this), jm5Var);
        if (z12 && z11) {
            mn5Var.m53007W();
        }
    }

    @Override // com.google.android.gms.internal.ads.e06
    /* JADX INFO: renamed from: n */
    public final /* bridge */ /* synthetic */ void mo46717n(f06 f06Var) {
        this.f44576g.mo50594j(9, (gy5) f06Var).mo50158k();
    }

    /* JADX INFO: renamed from: n0 */
    public final void m47134n0(boolean z10) {
        jm5 jm5VarM52941C = this.f44586q.m52941C();
        iy5 iy5Var = jm5VarM52941C == null ? this.f44546G.f42871b : jm5VarM52941C.f50906g.f51484a;
        boolean zEquals = this.f44546G.f42880k.equals(iy5Var);
        if (!zEquals) {
            this.f44546G = this.f44546G.m46389h(iy5Var);
        }
        an5 an5Var = this.f44546G;
        an5Var.f42887r = jm5VarM52941C == null ? an5Var.f42889t : jm5VarM52941C.m51416f();
        this.f44546G.f42888s = m47136o0();
        if ((!zEquals || z10) && jm5VarM52941C != null && jm5VarM52941C.f50904e) {
            m47142r0(jm5VarM52941C.f50906g.f51484a, jm5VarM52941C.m51427q(), jm5VarM52941C.m51428r());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m47135o(boolean z10, int i10, boolean z11, int i11) throws lj5 {
        this.f44547H.m57896a(z11 ? 1 : 0);
        m47139q(z10, i10, i11);
    }

    /* JADX INFO: renamed from: o0 */
    public final long m47136o0() {
        return m47138p0(this.f44546G.f42887r);
    }

    /* JADX INFO: renamed from: p */
    public final void m47137p() throws lj5 {
        an5 an5Var = this.f44546G;
        m47139q(an5Var.f42881l, an5Var.f42883n, an5Var.f42882m);
    }

    /* JADX INFO: renamed from: p0 */
    public final long m47138p0(long j10) {
        jm5 jm5VarM52941C = this.f44586q.m52941C();
        if (jm5VarM52941C == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.f44559T - jm5VarM52941C.m51411a()));
    }

    /* JADX INFO: renamed from: q */
    public final void m47139q(boolean z10, int i10, int i11) throws lj5 {
        m47141r(z10, this.f44594y.m56176c(z10, this.f44546G.f42874e), i10, i11);
    }

    /* JADX INFO: renamed from: q0 */
    public final long m47140q0(jm5 jm5Var) {
        g64.m49637h(jm5Var.f50904e);
        return (long) ((jm5Var.m51413c() - this.f44559T) / this.f44582m.mo50763I0().f47644a);
    }

    /* JADX INFO: renamed from: r */
    public final void m47141r(boolean z10, int i10, int i11, int i12) throws lj5 {
        boolean z11;
        if (!z10) {
            z11 = false;
        } else if (i10 != -1) {
            z11 = true;
        } else {
            i10 = -1;
            z11 = false;
        }
        if (i10 == -1) {
            i12 = 2;
        } else if (i12 == 2) {
            i12 = 1;
        }
        boolean z12 = this.f44542C;
        if (i10 == 0) {
            i11 = 1;
        } else if (i11 == 1) {
            i11 = z12 ? 4 : 0;
        }
        an5 an5Var = this.f44546G;
        if (an5Var.f42881l == z11 && an5Var.f42883n == i11 && an5Var.f42882m == i12) {
            return;
        }
        this.f44546G = an5Var.m46390i(z11, i12, i11);
        m47103N(false, false);
        mm5 mm5Var = this.f44586q;
        for (jm5 jm5VarM52943E = mm5Var.m52943E(); jm5VarM52943E != null; jm5VarM52943E = jm5VarM52943E.m51426p()) {
            for (InterfaceC9248n0 interfaceC9248n0 : jm5VarM52943E.m51428r().f58262c) {
            }
        }
        if (!m47144s0()) {
            m47147u();
            m47149v();
            boolean z13 = this.f44546G.f42885p;
            mm5Var.m52976x(this.f44559T);
            return;
        }
        int i13 = this.f44546G.f42874e;
        if (i13 == 3) {
            this.f44582m.m51379a();
            m47145t();
            this.f44576g.mo50588d(2);
        } else if (i13 == 2) {
            this.f44576g.mo50588d(2);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m47142r0(iy5 iy5Var, n06 n06Var, C9547v0 c9547v0) {
        long jM51411a;
        mm5 mm5Var = this.f44586q;
        jm5 jm5VarM52941C = mm5Var.m52941C();
        jm5VarM52941C.getClass();
        jm5 jm5VarM52943E = mm5Var.m52943E();
        long jM51411a2 = this.f44559T;
        if (jm5VarM52941C == jm5VarM52943E) {
            jM51411a = jm5VarM52941C.m51411a();
        } else {
            jM51411a2 -= jm5VarM52941C.m51411a();
            jM51411a = jm5VarM52941C.f50906g.f51485b;
        }
        this.f44575f.mo49380d(new em5(this.f44589t, this.f44546G.f42870a, iy5Var, jM51411a2 - jM51411a, m47138p0(jm5VarM52941C.m51416f()), this.f44582m.mo50763I0().f47644a, this.f44546G.f42881l, this.f44551L, m47082A(this.f44546G.f42870a, jm5VarM52941C.f50906g.f51484a) ? this.f44573d0.m48750e() : -9223372036854775807L, this.f44552M), n06Var, c9547v0.f58262c);
    }

    /* JADX INFO: renamed from: s */
    public final void m47143s(boolean z10) throws lj5 {
        iy5 iy5Var = this.f44586q.m52943E().f50906g.f51484a;
        long jM47088D = m47088D(iy5Var, this.f44546G.f42889t, true, false);
        if (jM47088D != this.f44546G.f42889t) {
            an5 an5Var = this.f44546G;
            this.f44546G = m47129j0(iy5Var, jM47088D, an5Var.f42872c, an5Var.f42873d, z10, 5);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m47144s0() {
        an5 an5Var = this.f44546G;
        return an5Var.f42881l && an5Var.f42883n == 0;
    }

    /* JADX INFO: renamed from: t */
    public final void m47145t() throws lj5 {
        jm5 jm5VarM52943E = this.f44586q.m52943E();
        if (jm5VarM52943E == null) {
            return;
        }
        C9547v0 c9547v0M51428r = jm5VarM52943E.m51428r();
        int i10 = 0;
        while (true) {
            mn5[] mn5VarArr = this.f44566a;
            if (i10 >= 2) {
                return;
            }
            if (c9547v0M51428r.m56813a(i10)) {
                mn5VarArr[i10].m53007W();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m47146t0() {
        this.f44576g.mo50587c(29).mo50158k();
    }

    /* JADX INFO: renamed from: u */
    public final void m47147u() throws lj5 {
        this.f44582m.m51380b();
        int i10 = 0;
        while (true) {
            mn5[] mn5VarArr = this.f44566a;
            if (i10 >= 2) {
                return;
            }
            mn5VarArr[i10].m53008X();
            i10++;
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m47148u0(boolean z10, int i10, int i11) {
        this.f44576g.mo50585a(1, z10 ? 1 : 0, (i11 << 4) | 1).mo50158k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a7, code lost:
    
        r13 = null;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m47149v() throws lj5 {
        wl5 wl5Var;
        mm5 mm5Var = this.f44586q;
        jm5 jm5VarM52943E = mm5Var.m52943E();
        if (jm5VarM52943E == null) {
            return;
        }
        long jMo46709f = jm5VarM52943E.f50904e ? jm5VarM52943E.f50900a.mo46709f() : -9223372036854775807L;
        if (jMo46709f != -9223372036854775807L) {
            if (!jm5VarM52943E.m51414d()) {
                mm5Var.m52952N(jm5VarM52943E);
                m47106V();
                m47134n0(false);
                m47125h0();
            }
            m47090E(jMo46709f, true);
            if (jMo46709f != this.f44546G.f42889t) {
                an5 an5Var = this.f44546G;
                long j10 = jMo46709f;
                this.f44546G = m47129j0(an5Var.f42871b, j10, an5Var.f42872c, j10, true, 5);
            }
        } else {
            jj5 jj5Var = this.f44582m;
            long jM51384g = jj5Var.m51384g(m47118d0());
            this.f44559T = jM51384g;
            long jM51411a = jM51384g - jm5VarM52943E.m51411a();
            long j11 = this.f44546G.f42889t;
            ArrayList arrayList = this.f44583n;
            if (!arrayList.isEmpty() && !this.f44546G.f42871b.m50982b()) {
                if (this.f44562W) {
                    j11--;
                    this.f44562W = false;
                }
                an5 an5Var2 = this.f44546G;
                int iMo47405e = an5Var2.f42870a.mo47405e(an5Var2.f42871b.f50140a);
                int iMin = Math.min(this.f44561V, arrayList.size());
                if (iMin > 0) {
                    wl5Var = (wl5) arrayList.get(iMin - 1);
                    while (wl5Var != null && (iMo47405e < 0 || (iMo47405e == 0 && j11 < 0))) {
                        int i10 = iMin - 1;
                        if (i10 > 0) {
                            wl5Var = (wl5) arrayList.get(iMin - 2);
                            iMin = i10;
                        } else {
                            iMin = i10;
                            wl5Var = null;
                        }
                    }
                    if (iMin < arrayList.size()) {
                    }
                    this.f44561V = iMin;
                } else {
                    wl5Var = null;
                }
            }
            if (jj5Var.mo50762H0()) {
                boolean z10 = !this.f44547H.f59801d;
                an5 an5Var3 = this.f44546G;
                this.f44546G = m47129j0(an5Var3.f42871b, jM51411a, an5Var3.f42872c, jM51411a, z10, 6);
            } else {
                this.f44546G.m46392k(jM51411a, SystemClock.elapsedRealtime());
            }
        }
        this.f44546G.f42887r = mm5Var.m52941C().m51416f();
        this.f44546G.f42888s = m47136o0();
        an5 an5Var4 = this.f44546G;
        if (an5Var4.f42881l && an5Var4.f42874e == 3 && m47082A(an5Var4.f42870a, an5Var4.f42871b)) {
            an5 an5Var5 = this.f44546G;
            if (an5Var5.f42884o.f47644a == 1.0f) {
                float fM48749d = this.f44573d0.m48749d(m47157z(an5Var5.f42870a, an5Var5.f42871b.f50140a, an5Var5.f42889t), this.f44546G.f42888s);
                jj5 jj5Var2 = this.f44582m;
                if (jj5Var2.mo50763I0().f47644a != fM48749d) {
                    m47151w(new C8972fl(fM48749d, this.f44546G.f42884o.f47645b));
                    m47124g0(this.f44546G.f42884o, jj5Var2.mo50763I0().f47644a, false, false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m47150v0(AbstractC9653xv abstractC9653xv, int i10, long j10) {
        this.f44576g.mo50594j(3, new am5(abstractC9653xv, i10, j10)).mo50158k();
    }

    /* JADX INFO: renamed from: w */
    public final void m47151w(C8972fl c8972fl) {
        this.f44576g.mo50584S0(16);
        this.f44582m.mo50765u(c8972fl);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m47152w0(pn5 pn5Var) {
        this.f44576g.mo50594j(38, pn5Var).mo50158k();
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026b A[LOOP:14: B:125:0x0269->B:126:0x026b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x0379  */
    /* JADX WARN: Code duplicated, block: B:281:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:308:0x0594  */
    /* JADX WARN: Code duplicated, block: B:311:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:319:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:321:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:323:0x05d4 A[LOOP:9: B:322:0x05d2->B:323:0x05d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:332:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:334:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:353:0x0645  */
    /* JADX WARN: Code duplicated, block: B:359:0x0659  */
    /* JADX WARN: Code duplicated, block: B:405:0x0601 A[EDGE_INSN: B:405:0x0601->B:336:0x0601 BREAK  A[LOOP:10: B:330:0x05ee->B:335:0x05fd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x05fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0143 A[EDGE_INSN: B:71:0x0143->B:146:0x02b1 BREAK  A[LOOP:11: B:80:0x016a->B:83:0x0174]] */
    /* JADX WARN: Instruction removed from duplicated block: B:321:0x05ca, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX INFO: renamed from: x */
    public final void m47153x() throws Throwable {
        m12 m12Var;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        long j10;
        int i11;
        boolean z13;
        boolean z14;
        int i12;
        int i13;
        mn5[] mn5VarArr;
        an5 an5Var;
        jm5 jm5VarM52943E;
        int i14;
        boolean zMo49385i;
        mn5[] mn5VarArr2;
        mm5 mm5Var;
        long j11;
        C9547v0 c9547v0;
        int i15;
        boolean z15;
        jm5 jm5VarM52943E2;
        jm5 jm5VarM51426p;
        boolean z16;
        mn5[] mn5VarArr3;
        jm5 jm5VarM52948J;
        C9547v0 c9547v1;
        mm5 mm5Var2;
        km5 km5VarM52978z;
        m12 m12Var2 = this.f44576g;
        long jUptimeMillis = SystemClock.uptimeMillis();
        m12Var2.mo50584S0(2);
        an5 an5Var2 = this.f44546G;
        int i16 = an5Var2.f42874e;
        boolean z17 = true;
        if (i16 == 1 || i16 == 4) {
            return;
        }
        if (an5Var2.f42870a.m57992g() || !this.f44587r.m58293b()) {
            m12Var = m12Var2;
            z10 = true;
            i10 = 3;
        } else {
            mm5 mm5Var3 = this.f44586q;
            mm5Var3.m52976x(this.f44559T);
            if (mm5Var3.m52977y() && (km5VarM52978z = mm5Var3.m52978z(this.f44559T, this.f44546G)) != null) {
                jm5 jm5VarM52939A = mm5Var3.m52939A(km5VarM52978z);
                if (!jm5VarM52939A.f50903d) {
                    jm5VarM52939A.m51429s(this, km5VarM52978z.f51485b);
                } else if (jm5VarM52939A.f50904e) {
                    m12Var2.mo50594j(8, jm5VarM52939A.f50900a).mo50158k();
                }
                if (mm5Var3.m52943E() == jm5VarM52939A) {
                    m47090E(km5VarM52978z.f51485b, true);
                }
                m47134n0(false);
            }
            if (this.f44553N) {
                this.f44553N = m47077Q(mm5Var3.m52941C());
                m47127i0();
            } else {
                m47125h0();
            }
            if (this.f44550K || !this.f44593x || this.f44569b0 || m47100K() || (jm5VarM52948J = mm5Var3.m52948J()) == null || !jm5VarM52948J.equals(mm5Var3.m52945G()) || jm5VarM52948J.m51426p() == null || !jm5VarM52948J.m51426p().f50904e || m47140q0(jm5VarM52948J.m51426p()) > 10000000) {
                z10 = true;
                mm5Var = mm5Var3;
            } else {
                mm5Var3.m52950L();
                jm5 jm5VarM52948J2 = mm5Var3.m52948J();
                if (jm5VarM52948J2 != null) {
                    C9547v0 c9547v0M51428r = jm5VarM52948J2.m51428r();
                    mm5 mm5Var4 = mm5Var3;
                    int i17 = 0;
                    while (true) {
                        mn5[] mn5VarArr4 = this.f44566a;
                        if (i17 >= 2) {
                            break;
                        }
                        if (c9547v0M51428r.m56813a(i17) && mn5VarArr4[i17].m52986A() && !mn5VarArr4[i17].m52988D()) {
                            mn5VarArr4[i17].m52987C();
                            c9547v1 = c9547v0M51428r;
                            mm5Var2 = mm5Var4;
                            m47133m0(jm5VarM52948J2, i17, false, jm5VarM52948J2.m51413c());
                        } else {
                            c9547v1 = c9547v0M51428r;
                            mm5Var2 = mm5Var4;
                        }
                        i17++;
                        mm5Var4 = mm5Var2;
                        c9547v0M51428r = c9547v1;
                        z17 = z17;
                    }
                    z10 = z17;
                    mm5Var = mm5Var4;
                    if (m47100K()) {
                        this.f44567a0 = jm5VarM52948J2.f50900a.mo46709f();
                        if (!jm5VarM52948J2.m51414d()) {
                            mm5Var.m52952N(jm5VarM52948J2);
                            m47134n0(false);
                            m47125h0();
                        }
                    }
                } else {
                    z10 = true;
                    mm5Var = mm5Var3;
                }
            }
            jm5 jm5VarM52945G = mm5Var.m52945G();
            if (jm5VarM52945G == null) {
                m12Var = m12Var2;
                j11 = -9223372036854775807L;
                break;
            }
            if (jm5VarM52945G.m51426p() != null && !this.f44550K) {
                jm5 jm5VarM52945G2 = mm5Var.m52945G();
                if (!jm5VarM52945G2.f50904e) {
                    m12Var = m12Var2;
                    j11 = -9223372036854775807L;
                    break;
                }
                mn5[] mn5VarArr5 = this.f44566a;
                int i18 = 0;
                while (true) {
                    if (i18 >= 2) {
                        if ((!m47100K() || !Objects.equals(mm5Var.m52948J(), mm5Var.m52945G())) && ((jm5VarM52945G.m51426p().f50904e || this.f44559T >= jm5VarM52945G.m51426p().m51413c()) && (!jm5VarM52945G.m51426p().f50904e || m47140q0(jm5VarM52945G.m51426p()) <= 10000000))) {
                            C9547v0 c9547v0M51428r2 = jm5VarM52945G.m51428r();
                            jm5 jm5VarM52949K = mm5Var.m52949K();
                            C9547v0 c9547v0M51428r3 = jm5VarM52949K.m51428r();
                            AbstractC9653xv abstractC9653xv = this.f44546G.f42870a;
                            m12Var = m12Var2;
                            C9547v0 c9547v2 = c9547v0M51428r3;
                            j11 = -9223372036854775807L;
                            m47112a0(abstractC9653xv, jm5VarM52949K.f50906g.f51484a, abstractC9653xv, jm5VarM52945G.f50906g.f51484a, -9223372036854775807L, false);
                            if (jm5VarM52949K.f50904e && (((z15 = this.f44593x) && this.f44567a0 != -9223372036854775807L) || jm5VarM52949K.f50900a.mo46709f() != -9223372036854775807L)) {
                                this.f44567a0 = -9223372036854775807L;
                                if (z15 && !this.f44569b0) {
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 >= 2) {
                                            c9547v0 = c9547v2;
                                            for (i15 = 0; i15 < 2; i15++) {
                                                mn5VarArr5[i15].m52994J(c9547v0M51428r2, c9547v0, jm5VarM52949K.m51413c());
                                            }
                                            break;
                                            break;
                                        }
                                        C9547v0 c9547v3 = c9547v2;
                                        if (c9547v3.m56813a(i19)) {
                                            mn5VarArr5[i19].m52990F();
                                            InterfaceC9248n0[] interfaceC9248n0Arr = c9547v3.f58262c;
                                            if (C9676yh.m58226d(interfaceC9248n0Arr[i19].zzc().f52281p, interfaceC9248n0Arr[i19].zzc().f52276k) || mn5VarArr5[i19].m52988D()) {
                                            }
                                        }
                                        i19++;
                                        c9547v2 = c9547v3;
                                    }
                                }
                                long jM51413c = jm5VarM52949K.m51413c();
                                for (int i20 = 0; i20 < 2; i20++) {
                                    mn5VarArr5[i20].m52995K(jM51413c);
                                }
                                if (!jm5VarM52949K.m51414d()) {
                                    mm5Var.m52952N(jm5VarM52949K);
                                    m47134n0(false);
                                    m47125h0();
                                    break;
                                }
                                break;
                            }
                            c9547v0 = c9547v2;
                            while (i15 < 2) {
                                mn5VarArr5[i15].m52994J(c9547v0M51428r2, c9547v0, jm5VarM52949K.m51413c());
                            }
                            break;
                        }
                    } else if (mn5VarArr5[i18].m53003S(jm5VarM52945G2)) {
                        i18++;
                    }
                    m12Var = m12Var2;
                    j11 = -9223372036854775807L;
                    break;
                }
            } else {
                m12Var = m12Var2;
                j11 = -9223372036854775807L;
                if (jm5VarM52945G.f50906g.f51492i || this.f44550K) {
                    mn5[] mn5VarArr6 = this.f44566a;
                    for (int i21 = 0; i21 < 2; i21++) {
                        mn5 mn5Var = mn5VarArr6[i21];
                        if (mn5Var.m53001Q(jm5VarM52945G) && mn5Var.m52992H(jm5VarM52945G)) {
                            long j12 = jm5VarM52945G.f50906g.f51488e;
                            mn5Var.m52993I(jm5VarM52945G, (j12 == -9223372036854775807L || j12 == Long.MIN_VALUE) ? -9223372036854775807L : jm5VarM52945G.m51411a() + j12);
                        }
                    }
                }
            }
            jm5 jm5VarM52945G3 = mm5Var.m52945G();
            if (jm5VarM52945G3 != null && mm5Var.m52943E() != jm5VarM52945G3 && !m47078R(jm5VarM52945G3)) {
                jm5 jm5VarM52945G4 = mm5Var.m52945G();
                C9547v0 c9547v0M51428r4 = jm5VarM52945G4.m51428r();
                mn5[] mn5VarArr7 = this.f44566a;
                ?? r10 = z10;
                int i22 = 0;
                while (i22 < 2) {
                    mn5 mn5Var2 = mn5VarArr7[i22];
                    int iM52989E = mn5Var2.m52989E();
                    int iM53019h = mn5Var2.m53019h(jm5VarM52945G4, c9547v0M51428r4, this.f44582m);
                    this.f44557R -= iM52989E - mn5Var2.m52989E();
                    i22++;
                    r10 &= iM53019h & 1;
                }
                if (r10 != 0) {
                    for (int i23 = 0; i23 < 2; i23++) {
                        if (c9547v0M51428r4.m56813a(i23) && !mn5VarArr7[i23].m53001Q(jm5VarM52945G4)) {
                            m47133m0(jm5VarM52945G4, i23, false, jm5VarM52945G4.m51413c());
                        }
                    }
                    m47079S(mm5Var.m52945G());
                }
            }
            boolean z18 = false;
            while (m47144s0() && !this.f44550K && (jm5VarM52943E2 = mm5Var.m52943E()) != null && (jm5VarM51426p = jm5VarM52943E2.m51426p()) != null && this.f44559T >= jm5VarM51426p.m51413c() && m47078R(jm5VarM51426p)) {
                if (z18) {
                    m47130l(-1);
                }
                this.f44569b0 = false;
                jm5 jm5VarM52951M = mm5Var.m52951M();
                jm5VarM52951M.getClass();
                if (this.f44546G.f42871b.f50140a.equals(jm5VarM52951M.f50906g.f51484a.f50140a)) {
                    iy5 iy5Var = this.f44546G.f42871b;
                    if (iy5Var.f50141b == -1) {
                        iy5 iy5Var2 = jm5VarM52951M.f50906g.f51484a;
                        if (iy5Var2.f50141b != -1 || iy5Var.f50144e == iy5Var2.f50144e) {
                            z16 = false;
                        } else {
                            z16 = z10;
                        }
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                km5 km5Var = jm5VarM52951M.f50906g;
                iy5 iy5Var3 = km5Var.f51484a;
                long j13 = km5Var.f51485b;
                this.f44546G = m47129j0(iy5Var3, j13, km5Var.f51487d, j13, !z16, 0);
                m47120e0();
                m47149v();
                int i24 = 0;
                while (true) {
                    mn5VarArr3 = this.f44566a;
                    if (i24 >= 2) {
                        break;
                    }
                    if (this.f44593x && mn5VarArr3[i24].m52988D() && jm5VarM52951M.equals(mm5Var.m52947I(i24))) {
                        mn5VarArr3[i24].m53013b();
                    }
                    i24++;
                }
                if (this.f44546G.f42874e == 3) {
                    m47145t();
                }
                C9547v0 c9547v0M51428r5 = mm5Var.m52943E().m51428r();
                for (int i25 = 0; i25 < 2; i25++) {
                    if (c9547v0M51428r5.m56813a(i25)) {
                        mn5VarArr3[i25].m52997M();
                    }
                }
                z18 = z10;
                j11 = -9223372036854775807L;
            }
            i10 = 3;
            long j14 = this.f44565Z.f59138a;
        }
        mm5 mm5Var5 = this.f44586q;
        jm5 jm5VarM52943E3 = mm5Var5.m52943E();
        if (jm5VarM52943E3 == null) {
            m47084B(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        m47149v();
        if (jm5VarM52943E3.f50904e) {
            this.f44560U = m93.m52699T(SystemClock.elapsedRealtime());
            boolean z19 = false;
            jm5VarM52943E3.f50900a.mo46705b(this.f44546G.f42889t - this.f44581l, false);
            int i26 = 0;
            z11 = z10;
            z12 = z11;
            while (true) {
                mn5VarArr2 = this.f44566a;
                if (i26 >= 2) {
                    break;
                }
                mn5 mn5Var3 = mn5VarArr2[i26];
                if (mn5Var3.m52989E() == 0) {
                    m47155y(i26, z19);
                } else {
                    mn5Var3.m53004T(this.f44559T, this.f44560U);
                    z11 = (z11 && mn5Var3.m53000P()) ? z10 : false;
                    boolean zM53005U = mn5Var3.m53005U(jm5VarM52943E3);
                    m47155y(i26, zM53005U);
                    z12 = (z12 && zM53005U) ? z10 : false;
                    if (!zM53005U) {
                        m47098J(i26);
                    }
                }
                i26++;
                z19 = false;
            }
            if (this.f44543D) {
                m12 m12Var3 = m12Var;
                if (!m12Var3.mo50586b(37)) {
                    int i27 = 0;
                    while (true) {
                        if (i27 >= 2) {
                            m12Var3.mo50587c(37).mo50158k();
                            break;
                        }
                        mn5 mn5Var4 = mn5VarArr2[i27];
                        if (mn5Var4.m53025n()) {
                            if (mn5Var4.m52990F() == 2) {
                                if (!mn5Var4.m53000P()) {
                                    break;
                                }
                            } else {
                                mn5Var4.m52990F();
                            }
                        }
                        i27++;
                    }
                }
            }
        } else {
            jm5VarM52943E3.f50900a.mo46702M0();
            z11 = z10;
            z12 = z11;
        }
        long j15 = jm5VarM52943E3.f50906g.f51488e;
        if (z11 && jm5VarM52943E3.f50904e) {
            j10 = -9223372036854775807L;
            if (j15 == -9223372036854775807L || j15 <= this.f44546G.f42889t) {
                if (this.f44550K) {
                    this.f44550K = false;
                    m47135o(false, this.f44546G.f42883n, false, 5);
                }
                if (jm5VarM52943E3.f50906g.f51492i) {
                    m47128j(4);
                    m47147u();
                    j10 = -9223372036854775807L;
                }
            }
            i11 = 2;
            if (this.f44546G.f42874e == 2) {
                i13 = 0;
                while (true) {
                    mn5VarArr = this.f44566a;
                    if (i13 < i11) {
                        break;
                    }
                    if (mn5VarArr[i13].m53001Q(jm5VarM52943E3)) {
                        m47098J(i13);
                    }
                    i13++;
                    i11 = 2;
                }
                an5Var = this.f44546G;
                if (an5Var.f42876g && an5Var.f42888s < 500000 && m47077Q(mm5Var5.m52941C()) && m47144s0()) {
                    if (this.f44564Y == j10) {
                        this.f44564Y = SystemClock.elapsedRealtime();
                    } else if (SystemClock.elapsedRealtime() - this.f44564Y >= 4000) {
                        throw new f13(0, 4000);
                    }
                    z13 = false;
                } else {
                    z13 = false;
                    this.f44564Y = j10;
                }
            } else {
                z13 = false;
                this.f44564Y = j10;
            }
            if (m47144s0() || this.f44546G.f42874e != i10) {
                z14 = z13;
            } else {
                z14 = z10;
            }
            an5 an5Var3 = this.f44546G;
            boolean z20 = an5Var3.f42885p;
            i12 = an5Var3.f42874e;
            if (i12 != 4 && (z14 || i12 == 2 || (i12 == i10 && this.f44557R != 0))) {
                m47084B(jUptimeMillis);
            }
            Trace.endSection();
        }
        j10 = -9223372036854775807L;
        an5 an5Var4 = this.f44546G;
        if (an5Var4.f42874e != 2) {
            j10 = j10;
            if (this.f44546G.f42874e == i10 && (this.f44557R != 0 ? !z12 : !m47109Y())) {
                m47103N(m47144s0(), false);
                m47128j(2);
                if (this.f44551L) {
                    for (jm5VarM52943E = mm5Var5.m52943E(); jm5VarM52943E != null; jm5VarM52943E = jm5VarM52943E.m51426p()) {
                        for (InterfaceC9248n0 interfaceC9248n0 : jm5VarM52943E.m51428r().f58262c) {
                        }
                    }
                    this.f44573d0.m48748c();
                }
                m47147u();
            }
        } else {
            if (this.f44557R == 0) {
                zMo49385i = m47109Y();
            } else {
                if (z12) {
                    if (an5Var4.f42876g) {
                        jm5 jm5VarM52943E4 = mm5Var5.m52943E();
                        long jM48750e = m47082A(this.f44546G.f42870a, jm5VarM52943E4.f50906g.f51484a) ? this.f44573d0.m48750e() : j10;
                        jm5 jm5VarM52941C = mm5Var5.m52941C();
                        boolean z21 = (jm5VarM52941C.m51414d() && jm5VarM52941C.f50906g.f51492i) ? z10 : false;
                        boolean z22 = (!jm5VarM52941C.f50906g.f51484a.m50982b() || jm5VarM52941C.f50904e) ? false : z10;
                        if (!z21 && !z22) {
                            zMo49385i = this.f44575f.mo49385i(new em5(this.f44589t, this.f44546G.f42870a, jm5VarM52943E4.f50906g.f51484a, this.f44559T - jm5VarM52943E4.m51411a(), m47138p0(jm5VarM52941C.m51416f()), this.f44582m.mo50763I0().f47644a, this.f44546G.f42881l, this.f44551L, jM48750e, this.f44552M));
                        }
                        m47128j(i10);
                        this.f44563X = null;
                        if (m47144s0()) {
                            m47103N(false, false);
                            this.f44582m.m51379a();
                            m47145t();
                        }
                    }
                    j10 = j10;
                    m47128j(i10);
                    this.f44563X = null;
                    if (m47144s0()) {
                        m47103N(false, false);
                        this.f44582m.m51379a();
                        m47145t();
                    }
                } else {
                    j10 = j10;
                }
                if (this.f44546G.f42874e == i10) {
                    m47103N(m47144s0(), false);
                    m47128j(2);
                    if (this.f44551L) {
                        while (jm5VarM52943E != null) {
                            while (i14 < r5) {
                            }
                        }
                        this.f44573d0.m48748c();
                    }
                    m47147u();
                }
            }
            if (zMo49385i) {
                m47128j(i10);
                this.f44563X = null;
                if (m47144s0()) {
                    m47103N(false, false);
                    this.f44582m.m51379a();
                    m47145t();
                }
            } else if (this.f44546G.f42874e == i10) {
                m47103N(m47144s0(), false);
                m47128j(2);
                if (this.f44551L) {
                    while (jm5VarM52943E != null) {
                        while (i14 < r5) {
                        }
                    }
                    this.f44573d0.m48748c();
                }
                m47147u();
            }
        }
        i11 = 2;
        if (this.f44546G.f42874e == 2) {
            i13 = 0;
            while (true) {
                mn5VarArr = this.f44566a;
                if (i13 < i11) {
                    break;
                    break;
                }
                if (mn5VarArr[i13].m53001Q(jm5VarM52943E3)) {
                    m47098J(i13);
                }
                i13++;
                i11 = 2;
            }
            an5Var = this.f44546G;
            if (an5Var.f42876g) {
                z13 = false;
                this.f44564Y = j10;
            } else {
                z13 = false;
                this.f44564Y = j10;
            }
        } else {
            z13 = false;
            this.f44564Y = j10;
        }
        if (m47144s0()) {
            z14 = z13;
        } else {
            z14 = z13;
        }
        an5 an5Var5 = this.f44546G;
        boolean z23 = an5Var5.f42885p;
        i12 = an5Var5.f42874e;
        if (i12 != 4) {
            m47084B(jUptimeMillis);
        }
        Trace.endSection();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m47154x0() {
        this.f44576g.mo50587c(6).mo50158k();
    }

    /* JADX INFO: renamed from: y */
    public final void m47155y(final int i10, final boolean z10) {
        boolean[] zArr = this.f44570c;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.f44592w.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.ql5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f55048a.m47093G0(i10, z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m47156y0(ja1 ja1Var, boolean z10) {
        this.f44576g.mo50597m(31, 0, 0, ja1Var).mo50158k();
    }

    /* JADX INFO: renamed from: z */
    public final long m47157z(AbstractC9653xv abstractC9653xv, Object obj, long j10) {
        int i10 = abstractC9653xv.mo57868o(obj, this.f44580k).f58076c;
        C9615wu c9615wu = this.f44579j;
        abstractC9653xv.mo47403b(i10, c9615wu, 0L);
        if (c9615wu.f59357e == -9223372036854775807L || !c9615wu.m57605b() || !c9615wu.f59360h) {
            return -9223372036854775807L;
        }
        long j11 = c9615wu.f59358f;
        String str = m93.f52494a;
        return m93.m52699T((j11 == -9223372036854775807L ? System.currentTimeMillis() : j11 + SystemClock.elapsedRealtime()) - c9615wu.f59357e) - j10;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m47158z0(float f10) {
        this.f44576g.mo50594j(32, Float.valueOf(f10)).mo50158k();
    }
}

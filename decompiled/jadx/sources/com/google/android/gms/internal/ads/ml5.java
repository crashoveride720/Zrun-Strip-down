package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class ml5 extends ts2 implements xj5 {

    /* JADX INFO: renamed from: e0 */
    public static final /* synthetic */ int f52672e0 = 0;

    /* JADX INFO: renamed from: A */
    public final xn1 f52673A;

    /* JADX INFO: renamed from: B */
    public final e03 f52674B;

    /* JADX INFO: renamed from: C */
    public final ll5 f52675C;

    /* JADX INFO: renamed from: D */
    public final zj5 f52676D;

    /* JADX INFO: renamed from: E */
    public final zj5 f52677E;

    /* JADX INFO: renamed from: F */
    public int f52678F;

    /* JADX INFO: renamed from: G */
    public int f52679G;

    /* JADX INFO: renamed from: H */
    public boolean f52680H;

    /* JADX INFO: renamed from: I */
    public pn5 f52681I;

    /* JADX INFO: renamed from: J */
    public qn5 f52682J;

    /* JADX INFO: renamed from: K */
    public wj5 f52683K;

    /* JADX INFO: renamed from: L */
    public C9049hn f52684L;

    /* JADX INFO: renamed from: M */
    public C9447sc f52685M;

    /* JADX INFO: renamed from: N */
    public Object f52686N;

    /* JADX INFO: renamed from: O */
    public Surface f52687O;

    /* JADX INFO: renamed from: P */
    public int f52688P;

    /* JADX INFO: renamed from: Q */
    public sr2 f52689Q;

    /* JADX INFO: renamed from: R */
    public ja1 f52690R;

    /* JADX INFO: renamed from: S */
    public float f52691S;

    /* JADX INFO: renamed from: T */
    public boolean f52692T;

    /* JADX INFO: renamed from: U */
    public boolean f52693U;

    /* JADX INFO: renamed from: V */
    public boolean f52694V;

    /* JADX INFO: renamed from: W */
    public int f52695W;

    /* JADX INFO: renamed from: X */
    public boolean f52696X;

    /* JADX INFO: renamed from: Y */
    public C9447sc f52697Y;

    /* JADX INFO: renamed from: Z */
    public an5 f52698Z;

    /* JADX INFO: renamed from: a0 */
    public int f52699a0;

    /* JADX INFO: renamed from: b */
    public final C9547v0 f52700b;

    /* JADX INFO: renamed from: b0 */
    public long f52701b0;

    /* JADX INFO: renamed from: c */
    public final C9049hn f52702c;

    /* JADX INFO: renamed from: c0 */
    public long f52703c0;

    /* JADX INFO: renamed from: d */
    public final du1 f52704d = new du1(zp1.f61197a);

    /* JADX INFO: renamed from: d0 */
    public g06 f52705d0;

    /* JADX INFO: renamed from: e */
    public final Context f52706e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9425rr f52707f;

    /* JADX INFO: renamed from: g */
    public final in5[] f52708g;

    /* JADX INFO: renamed from: h */
    public final in5[] f52709h;

    /* JADX INFO: renamed from: i */
    public final AbstractC9510u0 f52710i;

    /* JADX INFO: renamed from: j */
    public final m12 f52711j;

    /* JADX INFO: renamed from: k */
    public final zl5 f52712k;

    /* JADX INFO: renamed from: l */
    public final bm5 f52713l;

    /* JADX INFO: renamed from: m */
    public final s72 f52714m;

    /* JADX INFO: renamed from: n */
    public final CopyOnWriteArraySet f52715n;

    /* JADX INFO: renamed from: o */
    public final C9539ut f52716o;

    /* JADX INFO: renamed from: p */
    public final List f52717p;

    /* JADX INFO: renamed from: q */
    public final boolean f52718q;

    /* JADX INFO: renamed from: r */
    public final un5 f52719r;

    /* JADX INFO: renamed from: s */
    public final Looper f52720s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8914e1 f52721t;

    /* JADX INFO: renamed from: u */
    public final zp1 f52722u;

    /* JADX INFO: renamed from: v */
    public final fk5 f52723v;

    /* JADX INFO: renamed from: w */
    public final fl5 f52724w;

    /* JADX INFO: renamed from: x */
    public final sf3 f52725x;

    /* JADX INFO: renamed from: y */
    public final uh3 f52726y;

    /* JADX INFO: renamed from: z */
    public final long f52727z;

    static {
        C9371qa.m54641b("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public ml5(vj5 vj5Var, InterfaceC9425rr interfaceC9425rr) {
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = m93.f52494a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 31 + String.valueOf(str).length() + 1);
            sb2.append("Init ");
            sb2.append(hexString);
            sb2.append(" [AndroidXMedia3/1.11.0] [");
            sb2.append(str);
            sb2.append("]");
            t82.m56034b("ExoPlayerImpl", sb2.toString());
            this.f52706e = vj5Var.f58520a.getApplicationContext();
            this.f52719r = (un5) vj5Var.f58527h.apply(vj5Var.f58521b);
            this.f52695W = vj5Var.f58529j;
            this.f52690R = vj5Var.f58530k;
            this.f52688P = vj5Var.f58531l;
            this.f52692T = false;
            this.f52727z = vj5Var.f58536q;
            fk5 fk5Var = new fk5(this, null);
            this.f52723v = fk5Var;
            this.f52724w = new fl5(null);
            in5[] in5VarArrMo53531a = ((nn5) vj5Var.f58522c.mo46013k()).mo53531a(new Handler(vj5Var.f58528i), fk5Var, fk5Var, fk5Var, fk5Var);
            this.f52708g = in5VarArrMo53531a;
            int length = in5VarArrMo53531a.length;
            this.f52709h = new in5[2];
            int i10 = 0;
            while (true) {
                in5[] in5VarArr = this.f52709h;
                int length2 = in5VarArr.length;
                if (i10 >= 2) {
                    break;
                }
                in5 in5Var = this.f52708g[i10];
                in5VarArr[i10] = null;
                i10++;
            }
            AbstractC9510u0 abstractC9510u0 = (AbstractC9510u0) vj5Var.f58524e.mo46013k();
            this.f52710i = abstractC9510u0;
            InterfaceC8914e1 interfaceC8914e1 = (InterfaceC8914e1) vj5Var.f58526g.mo46013k();
            this.f52721t = interfaceC8914e1;
            this.f52718q = vj5Var.f58532m;
            this.f52682J = vj5Var.f58533n;
            this.f52681I = vj5Var.f58534o;
            Looper looper = vj5Var.f58528i;
            this.f52720s = looper;
            zp1 zp1Var = vj5Var.f58521b;
            this.f52722u = zp1Var;
            this.f52707f = interfaceC9425rr;
            this.f52703c0 = -9223372036854775807L;
            this.f52714m = new s72(looper, zp1Var, new o32() { // from class: com.google.android.gms.internal.ads.el5
                @Override // com.google.android.gms.internal.ads.o32
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo48767a(Object obj, fs5 fs5Var) {
                    this.f47007a.m52920n((InterfaceC9161kp) obj, fs5Var);
                }
            });
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.f52715n = copyOnWriteArraySet;
            this.f52717p = new ArrayList();
            this.f52705d0 = new g06(0);
            this.f52683K = wj5.f59137b;
            int length3 = this.f52708g.length;
            C9547v0 c9547v0 = new C9547v0(new ln5[2], new InterfaceC9248n0[2], m70.f52471b, null);
            this.f52700b = c9547v0;
            this.f52716o = new C9539ut();
            C9011gm c9011gm = new C9011gm();
            c9011gm.m49781c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            abstractC9510u0.mo52098e();
            c9011gm.m49780b(29, true);
            c9011gm.m49780b(23, false);
            c9011gm.m49780b(25, false);
            c9011gm.m49780b(33, false);
            c9011gm.m49780b(26, false);
            c9011gm.m49780b(34, false);
            C9049hn c9049hnM49783e = c9011gm.m49783e();
            this.f52702c = c9049hnM49783e;
            C9011gm c9011gm2 = new C9011gm();
            c9011gm2.m49782d(c9049hnM49783e);
            c9011gm2.m49779a(4);
            c9011gm2.m49779a(10);
            this.f52684L = c9011gm2.m49783e();
            this.f52711j = zp1Var.mo49555a(looper, null);
            zl5 zl5Var = new zl5() { // from class: com.google.android.gms.internal.ads.gk5
                @Override // com.google.android.gms.internal.ads.zl5
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo49755a(xl5 xl5Var) {
                    this.f48401a.m52921o(xl5Var);
                }
            };
            this.f52712k = zl5Var;
            this.f52698Z = an5.m46382a(c9547v0);
            this.f52719r.mo46426A(interfaceC9425rr, looper);
            final oq5 oq5Var = new oq5(vj5Var.f58543x);
            bm5 bm5Var = new bm5(this.f52706e, this.f52708g, this.f52709h, abstractC9510u0, c9547v0, (fm5) vj5Var.f58525f.mo46013k(), interfaceC8914e1, 0, false, this.f52719r, this.f52682J, vj5Var.f58519A, vj5Var.f58535p, false, vj5Var.f58544y, false, looper, zp1Var, zl5Var, oq5Var, null, this.f52683K, this.f52724w, vj5Var.f58545z);
            this.f52713l = bm5Var;
            Looper looperM47089D0 = bm5Var.m47089D0();
            this.f52691S = 1.0f;
            C9447sc c9447sc = C9447sc.f56334C;
            this.f52685M = c9447sc;
            this.f52697Y = c9447sc;
            this.f52699a0 = -1;
            hb4 hb4Var = ka1.f51268a;
            this.f52693U = true;
            mo52869F(this.f52719r);
            interfaceC8914e1.mo48470b(new Handler(looper), this.f52719r);
            copyOnWriteArraySet.add(this.f52723v);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                final Context context = this.f52706e;
                final boolean z10 = vj5Var.f58541v;
                zp1Var.mo49555a(bm5Var.m47089D0(), null).mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.yj5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        kq5 kq5VarM51894t = kq5.m51894t(context);
                        if (kq5VarM51894t == null) {
                            t82.m56035c("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z10) {
                            this.mo52900a(kq5VarM51894t);
                        }
                        oq5Var.m53979b(kq5VarM51894t.m51909u());
                    }
                });
            }
            xn1 xn1Var = new xn1(0, looperM47089D0, looper, zp1Var, new wm1() { // from class: com.google.android.gms.internal.ads.rk5
                @Override // com.google.android.gms.internal.ads.wm1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo55142a(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    this.f55671a.m52922p(((Integer) obj).intValue(), iIntValue);
                }
            });
            this.f52673A = xn1Var;
            xn1Var.m57913d(new Runnable() { // from class: com.google.android.gms.internal.ads.xk5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59792a.m52924r();
                }
            });
            new bj0(vj5Var.f58520a, looperM47089D0, vj5Var.f58528i, this.f52723v, zp1Var);
            boolean z11 = (vj5Var.f58538s == Integer.MAX_VALUE || vj5Var.f58539t == Integer.MAX_VALUE) ? false : true;
            sf3 sf3Var = new sf3(vj5Var.f58520a, looperM47089D0, zp1Var);
            this.f52725x = sf3Var;
            sf3Var.m55648a(z11);
            this.f52726y = new uh3(vj5Var.f58520a, looperM47089D0, zp1Var);
            int i12 = yl5.f60349a;
            df0 df0Var = df0.f45924d;
            this.f52689Q = sr2.f56557c;
            this.f52675C = i11 >= 34 ? new ll5(this, vj5Var.f58520a, null) : null;
            this.f52676D = new zj5(this, 1, null);
            this.f52677E = new zj5(this, 2, null);
            this.f52674B = new e03(this, this.f52723v, zp1Var, vj5Var.f58537r, vj5Var.f58538s, vj5Var.f58539t, vj5Var.f58540u);
            bm5Var.m47152w0(this.f52681I);
            bm5Var.m47156y0(this.f52690R, false);
            m52918l0(1, 3, this.f52690R);
            m52918l0(2, 4, Integer.valueOf(this.f52688P));
            m52918l0(2, 5, 0);
            m52918l0(1, 9, Boolean.valueOf(this.f52692T));
            m52918l0(6, 8, this.f52724w);
            m52918l0(-1, 16, Integer.valueOf(this.f52695W));
        } finally {
            this.f52704d.m48363a();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static long m52861a0(an5 an5Var) {
        C9615wu c9615wu = new C9615wu();
        C9539ut c9539ut = new C9539ut();
        AbstractC9653xv abstractC9653xv = an5Var.f42870a;
        abstractC9653xv.mo57868o(an5Var.f42871b.f50140a, c9539ut);
        long j10 = an5Var.f42872c;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = abstractC9653xv.mo47403b(c9539ut.f58076c, c9615wu, 0L).f59363k;
        return 0L;
    }

    /* JADX INFO: renamed from: c0 */
    public static an5 m52862c0(an5 an5Var, long j10) {
        return an5Var.f42886q ? an5Var.m46391j(j10) : an5Var;
    }

    /* JADX INFO: renamed from: d0 */
    public static an5 m52863d0(an5 an5Var, int i10) {
        an5 an5VarM46386e = an5Var.m46386e(i10);
        return (i10 == 1 || i10 == 4) ? an5VarM46386e.m46388g(false) : an5VarM46386e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: A */
    public final void mo52864A(float f10) {
        m52916k0();
        String str = m93.f52494a;
        final float fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(f10, 1.0f));
        if (this.f52691S == fMax) {
            return;
        }
        this.f52691S = fMax;
        this.f52713l.m47158z0(fMax);
        s72 s72Var = this.f52714m;
        s72Var.m55558e(22, new n22() { // from class: com.google.android.gms.internal.ads.zk5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                int i10 = ml5.f52672e0;
                ((InterfaceC9161kp) obj).mo46450X(fMax);
            }
        });
        s72Var.m55559f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: B */
    public final void mo52865B(Surface surface) {
        m52916k0();
        m52911h0(surface);
        int i10 = surface == null ? 0 : -1;
        m52873I(i10, i10);
    }

    @Override // com.google.android.gms.internal.ads.xj5
    /* JADX INFO: renamed from: C */
    public final void mo52866C() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = m93.f52494a;
        String strM54640a = C9371qa.m54640a();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 34 + String.valueOf(str).length() + 3 + String.valueOf(strM54640a).length() + 1);
        sb2.append("Release ");
        sb2.append(hexString);
        sb2.append(" [AndroidXMedia3/1.11.0] [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(strM54640a);
        sb2.append("]");
        t82.m56034b("ExoPlayerImpl", sb2.toString());
        m52916k0();
        this.f52725x.m55649b(false);
        this.f52726y.m56598a(false);
        ll5 ll5Var = this.f52675C;
        if (ll5Var != null && Build.VERSION.SDK_INT >= 34) {
            ll5Var.m52354a();
        }
        this.f52674B.m48461a();
        if (!this.f52713l.m47087C0()) {
            s72 s72Var = this.f52714m;
            s72Var.m55558e(10, new n22() { // from class: com.google.android.gms.internal.ads.yk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj) {
                    int i10 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj).mo46433H(lj5.m52323c(new cm5(1), 1003));
                }
            });
            s72Var.m55559f();
        }
        this.f52714m.m55560g();
        this.f52711j.mo50589e(null);
        InterfaceC8914e1 interfaceC8914e1 = this.f52721t;
        un5 un5Var = this.f52719r;
        interfaceC8914e1.mo48469a(un5Var);
        an5 an5VarM52862c0 = m52862c0(this.f52698Z, SystemClock.elapsedRealtime());
        this.f52698Z = an5VarM52862c0;
        an5 an5VarM52863d0 = m52863d0(an5VarM52862c0, 1);
        this.f52698Z = an5VarM52863d0;
        an5 an5VarM46389h = an5VarM52863d0.m46389h(an5VarM52863d0.f42871b);
        this.f52698Z = an5VarM46389h;
        an5VarM46389h.f42887r = an5VarM46389h.f42889t;
        this.f52698Z.f42888s = 0L;
        un5Var.mo46484t();
        Surface surface = this.f52687O;
        if (surface != null) {
            surface.release();
            this.f52687O = null;
        }
        hb4 hb4Var = ka1.f51268a;
        this.f52696X = true;
        if (this.f52698Z.f42870a.m57992g()) {
            return;
        }
        an5 an5Var = this.f52698Z;
        boolean z10 = an5Var.f42870a.mo47405e(an5Var.f42871b.f50140a) != -1;
        Locale locale = Locale.US;
        an5 an5Var2 = this.f52698Z;
        g64.m49638i(z10, String.format(locale, "periodUid %s not found in timeline %s with size %d", an5Var2.f42871b.f50140a, an5Var2.f42870a.getClass().getName(), Integer.valueOf(this.f52698Z.f42870a.mo47985a())));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: D */
    public final void mo52867D(boolean z10) {
        m52916k0();
        an5 an5Var = this.f52698Z;
        int i10 = an5Var.f42883n;
        int i11 = 0;
        if (i10 == 1) {
            if (z10) {
                i10 = 1;
            } else {
                i10 = 1;
                i11 = 1;
            }
        }
        if (an5Var.f42881l == z10 && i10 == i11 && an5Var.f42882m == 1) {
            return;
        }
        this.f52678F++;
        an5 an5VarM46390i = m52862c0(an5Var, SystemClock.elapsedRealtime()).m46390i(z10, 1, i11);
        this.f52713l.m47148u0(z10, 1, i11);
        m52899Z(an5VarM46390i, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: E */
    public final void mo52868E(InterfaceC9161kp interfaceC9161kp) {
        m52916k0();
        interfaceC9161kp.getClass();
        this.f52714m.m55557d(interfaceC9161kp);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: F */
    public final void mo52869F(InterfaceC9161kp interfaceC9161kp) {
        interfaceC9161kp.getClass();
        this.f52714m.m55556c(interfaceC9161kp);
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m52870G(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m52911h0(surface);
        this.f52687O = surface;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m52871H(Object obj) {
        m52911h0(null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: H0 */
    public final int mo52872H0() {
        m52916k0();
        return this.f52698Z.f42874e;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m52874J(int i10, int i11, Object obj) {
        m52918l0(1, 19, obj);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: J0 */
    public final boolean mo52875J0() {
        m52916k0();
        return this.f52698Z.f42881l;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ s72 m52876K() {
        return this.f52714m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: K0 */
    public final int mo52877K0() {
        m52916k0();
        return 0;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ un5 m52878L() {
        return this.f52719r;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: L0 */
    public final int mo52879L0() {
        m52916k0();
        return this.f52698Z.f42883n;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Looper m52880M() {
        return this.f52720s;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: M0 */
    public final boolean mo52881M0() {
        m52916k0();
        return false;
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ zp1 m52882N() {
        return this.f52722u;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: N0 */
    public final AbstractC9653xv mo52883N0() {
        m52916k0();
        return this.f52698Z.f42870a;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ xn1 m52884O() {
        return this.f52673A;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: O0 */
    public final C8972fl mo52885O0() {
        m52916k0();
        return this.f52698Z.f42884o;
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ zj5 m52886P() {
        return this.f52676D;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: P0 */
    public final void mo52887P0() {
        m52916k0();
        m52931y(null);
        new ka1(m94.m52735r(), this.f52698Z.f42889t);
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ zj5 m52888Q() {
        return this.f52677E;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: Q0 */
    public final long mo52889Q0() {
        m52916k0();
        if (!mo52891R0()) {
            AbstractC9653xv abstractC9653xvMo52883N0 = mo52883N0();
            if (abstractC9653xvMo52883N0.m57992g()) {
                return -9223372036854775807L;
            }
            return m93.m52698S(abstractC9653xvMo52883N0.mo47403b(mo52906f(), this.f57356a, 0L).f59364l);
        }
        an5 an5Var = this.f52698Z;
        iy5 iy5Var = an5Var.f42871b;
        AbstractC9653xv abstractC9653xv = an5Var.f42870a;
        Object obj = iy5Var.f50140a;
        C9539ut c9539ut = this.f52716o;
        abstractC9653xv.mo57868o(obj, c9539ut);
        return m93.m52698S(c9539ut.m56700h(iy5Var.f50141b, iy5Var.f50142c));
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ Object m52890R() {
        return this.f52686N;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: R0 */
    public final boolean mo52891R0() {
        m52916k0();
        return this.f52698Z.f42871b.m50982b();
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ boolean m52892S() {
        return this.f52692T;
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ void m52893T(boolean z10) {
        this.f52692T = z10;
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ boolean m52894U() {
        return this.f52696X;
    }

    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final void m52931y(lj5 lj5Var) {
        an5 an5Var = this.f52698Z;
        an5 an5VarM52862c0 = m52862c0(an5Var.m46389h(an5Var.f42871b), SystemClock.elapsedRealtime());
        an5VarM52862c0.f42887r = an5VarM52862c0.f42889t;
        an5VarM52862c0.f42888s = 0L;
        an5 an5VarM52863d0 = m52863d0(an5VarM52862c0, 1);
        if (lj5Var != null) {
            an5VarM52863d0 = an5VarM52863d0.m46387f(lj5Var);
        }
        this.f52678F++;
        this.f52713l.m47154x0();
        m52899Z(an5VarM52863d0, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: W */
    public final int m52896W(an5 an5Var) {
        AbstractC9653xv abstractC9653xv = an5Var.f42870a;
        return abstractC9653xv.m57992g() ? this.f52699a0 : abstractC9653xv.mo57868o(an5Var.f42871b.f50140a, this.f52716o).f58076c;
    }

    /* JADX INFO: renamed from: X */
    public final long m52897X(an5 an5Var) {
        iy5 iy5Var = an5Var.f42871b;
        if (!iy5Var.m50982b()) {
            return m93.m52698S(m52898Y(an5Var));
        }
        AbstractC9653xv abstractC9653xv = an5Var.f42870a;
        abstractC9653xv.mo57868o(iy5Var.f50140a, this.f52716o);
        long j10 = an5Var.f42872c;
        if (j10 != -9223372036854775807L) {
            return m93.m52698S(0L) + m93.m52698S(j10);
        }
        long j11 = abstractC9653xv.mo47403b(m52896W(an5Var), this.f57356a, 0L).f59363k;
        return m93.m52698S(0L);
    }

    /* JADX INFO: renamed from: Y */
    public final long m52898Y(an5 an5Var) {
        AbstractC9653xv abstractC9653xv = an5Var.f42870a;
        if (abstractC9653xv.m57992g()) {
            return m93.m52699T(this.f52701b0);
        }
        long jM46393l = an5Var.f42886q ? an5Var.m46393l(SystemClock.elapsedRealtime()) : an5Var.f42889t;
        if (an5Var == this.f52698Z) {
            long j10 = this.f52703c0;
            if (j10 == -9223372036854775807L || jM46393l >= j10) {
                this.f52703c0 = jM46393l;
            } else {
                jM46393l = j10;
            }
        }
        iy5 iy5Var = an5Var.f42871b;
        if (iy5Var.m50982b()) {
            return jM46393l;
        }
        m52907f0(abstractC9653xv, iy5Var, jM46393l);
        return jM46393l;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024d  */
    /* JADX WARN: Code duplicated, block: B:102:0x025a  */
    /* JADX WARN: Code duplicated, block: B:104:0x025f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0267  */
    /* JADX WARN: Code duplicated, block: B:107:0x026a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0272  */
    /* JADX WARN: Code duplicated, block: B:110:0x0279  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:114:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:118:0x0301  */
    /* JADX WARN: Code duplicated, block: B:120:0x0323  */
    /* JADX WARN: Code duplicated, block: B:122:0x0329  */
    /* JADX WARN: Code duplicated, block: B:123:0x0335  */
    /* JADX WARN: Code duplicated, block: B:126:0x033e  */
    /* JADX WARN: Code duplicated, block: B:128:0x034a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0358  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c  */
    /* JADX WARN: Code duplicated, block: B:135:0x037c  */
    /* JADX WARN: Code duplicated, block: B:138:0x038c  */
    /* JADX WARN: Code duplicated, block: B:141:0x039a  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:149:0x03be  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:158:0x040c  */
    /* JADX WARN: Code duplicated, block: B:160:0x041e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0422  */
    /* JADX WARN: Code duplicated, block: B:165:0x042f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0434  */
    /* JADX WARN: Code duplicated, block: B:168:0x0446  */
    /* JADX WARN: Code duplicated, block: B:169:0x0449  */
    /* JADX WARN: Code duplicated, block: B:172:0x0455  */
    /* JADX WARN: Code duplicated, block: B:173:0x0457  */
    /* JADX WARN: Code duplicated, block: B:175:0x0467  */
    /* JADX WARN: Code duplicated, block: B:178:0x0472  */
    /* JADX WARN: Code duplicated, block: B:180:0x0484  */
    /* JADX WARN: Code duplicated, block: B:182:0x0488  */
    /* JADX WARN: Code duplicated, block: B:185:0x0495  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:191:0x04bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:215:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:224:0x0506 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x050c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0514 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x051a  */
    /* JADX WARN: Code duplicated, block: B:234:0x052c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0153  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184 A[LOOP:1: B:66:0x017e->B:68:0x0184, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01db  */
    /* JADX WARN: Code duplicated, block: B:82:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x020d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0235  */
    /* JADX WARN: Code duplicated, block: B:99:0x0247  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.gms.internal.ads.xv] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.google.android.gms.internal.ads.iy5] */
    /* JADX INFO: renamed from: Z */
    public final void m52899Z(final an5 an5Var, final int i10, boolean z10, int i11, long j10, int i12, boolean z11) {
        int i13;
        int i14;
        Pair pair;
        int i15;
        boolean zBooleanValue;
        final int iIntValue;
        final C9332p9 c9332p9;
        C9409rb c9409rbM55615a;
        List list;
        int i16;
        C9524ue c9524ue;
        int i17;
        AbstractC9653xv abstractC9653xvMo52883N0;
        C9447sc c9447scM55053W;
        boolean zEquals;
        int i18;
        int i19;
        int i20;
        lj5 lj5Var;
        lj5 lj5Var2;
        C9547v0 c9547v0;
        C9547v0 c9547v1;
        C9049hn c9049hn;
        InterfaceC9425rr interfaceC9425rr;
        ts2 ts2Var;
        AbstractC9653xv abstractC9653xvMo52883N1;
        InterfaceC9425rr interfaceC9425rr2;
        boolean z12;
        AbstractC9653xv abstractC9653xvMo52883N2;
        ?? r14;
        int iMo57191i;
        int i21;
        boolean z13;
        ?? Mo52883N0;
        int iMo52906f;
        ?? r10;
        AbstractC9653xv abstractC9653xvMo52883N3;
        long j11;
        AbstractC9653xv abstractC9653xvMo52883N4;
        boolean z14;
        boolean zM57992g;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        int i22;
        boolean z20;
        int i23;
        boolean z21;
        C9049hn c9049hnM49783e;
        s72 s72Var;
        C9539ut c9539ut;
        int i24;
        int i25;
        Object obj;
        C9332p9 c9332p10;
        Object obj2;
        iy5 iy5Var;
        boolean zM50982b;
        long j12;
        long jM52861a0;
        long jM52861a1;
        int iMo52906f2;
        int iMo52917l;
        int i26;
        Object obj3;
        C9332p9 c9332p11;
        Object obj4;
        long jM52698S;
        long jM52698S2;
        final int i27 = i11;
        an5 an5Var2 = this.f52698Z;
        this.f52698Z = an5Var;
        if (z10) {
            this.f52703c0 = -9223372036854775807L;
        } else {
            ?? r11 = an5Var2.f42871b;
            iy5 iy5Var2 = an5Var.f42871b;
            if (r11.equals(iy5Var2)) {
                AbstractC9653xv abstractC9653xv = an5Var2.f42870a;
                if (!abstractC9653xv.m57992g()) {
                    AbstractC9653xv abstractC9653xv2 = an5Var.f42870a;
                    if (!abstractC9653xv2.m57992g()) {
                        Object obj5 = r11.f50140a;
                        C9539ut c9539ut2 = this.f52716o;
                        boolean z22 = abstractC9653xv.mo57868o(obj5, c9539ut2).f58079f;
                        boolean z23 = abstractC9653xv2.mo57868o(iy5Var2.f50140a, c9539ut2).f58079f;
                        if (z22 && !z23) {
                            this.f52703c0 = -9223372036854775807L;
                        }
                    }
                }
            } else {
                this.f52703c0 = -9223372036854775807L;
            }
        }
        AbstractC9653xv abstractC9653xv3 = an5Var.f42870a;
        if (!abstractC9653xv3.m57992g()) {
            Object obj6 = an5Var.f42871b.f50140a;
            g64.m49638i(abstractC9653xv3.mo47405e(obj6) != -1, String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", obj6, abstractC9653xv3.getClass().getName(), Integer.valueOf(abstractC9653xv3.mo47985a())));
        }
        AbstractC9653xv abstractC9653xv4 = an5Var2.f42870a;
        boolean zEquals2 = abstractC9653xv4.equals(abstractC9653xv3);
        if (!abstractC9653xv3.m57992g() || !abstractC9653xv4.m57992g()) {
            i13 = 3;
            if (abstractC9653xv3.m57992g() != abstractC9653xv4.m57992g()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else {
                iy5 iy5Var3 = an5Var2.f42871b;
                Object obj7 = iy5Var3.f50140a;
                C9539ut c9539ut3 = this.f52716o;
                int i28 = abstractC9653xv4.mo57868o(obj7, c9539ut3).f58076c;
                C9615wu c9615wu = this.f57356a;
                Object obj8 = abstractC9653xv4.mo47403b(i28, c9615wu, 0L).f59353a;
                i14 = 0;
                iy5 iy5Var4 = an5Var.f42871b;
                if (!obj8.equals(abstractC9653xv3.mo47403b(abstractC9653xv3.mo57868o(iy5Var4.f50140a, c9539ut3).f58076c, c9615wu, 0L).f59353a)) {
                    if (!z10) {
                        if (!zEquals2) {
                            C11759a0.m64510a();
                            return;
                        }
                        i15 = 3;
                    } else if (i27 == 0) {
                        i27 = 0;
                        i15 = 1;
                    } else if (i27 == 1) {
                        i15 = 2;
                    } else {
                        if (!zEquals2) {
                            C11759a0.m64510a();
                            return;
                        }
                        i15 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i15));
                } else if (!z10 || i27 != 0) {
                    pair = new Pair(Boolean.FALSE, -1);
                } else if (iy5Var3.f50143d < iy5Var4.f50143d) {
                    pair = new Pair(Boolean.TRUE, 0);
                    i27 = 0;
                } else {
                    i27 = 0;
                    pair = new Pair(Boolean.FALSE, -1);
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (abstractC9653xv3.m57992g()) {
                    c9332p9 = null;
                } else {
                    c9332p9 = abstractC9653xv3.mo47403b(abstractC9653xv3.mo57868o(an5Var.f42871b.f50140a, this.f52716o).f58076c, this.f57356a, 0L).f59355c;
                }
                this.f52697Y = C9447sc.f56334C;
            } else {
                c9332p9 = null;
            }
            if (zBooleanValue || !an5Var2.f42879j.equals(an5Var.f42879j)) {
                c9409rbM55615a = this.f52697Y.m55615a();
                list = an5Var.f42879j;
                for (i16 = i14; i16 < list.size(); i16++) {
                    c9524ue = (C9524ue) list.get(i16);
                    for (i17 = i14; i17 < c9524ue.m56542a(); i17++) {
                        c9524ue.m56543b(i17).mo46891a(c9409rbM55615a);
                    }
                }
                this.f52697Y = c9409rbM55615a.m55053W();
            }
            abstractC9653xvMo52883N0 = mo52883N0();
            if (abstractC9653xvMo52883N0.m57992g()) {
                c9447scM55053W = this.f52697Y;
            } else {
                C9332p9 c9332p12 = abstractC9653xvMo52883N0.mo47403b(mo52906f(), this.f57356a, 0L).f59355c;
                C9409rb c9409rbM55615a2 = this.f52697Y.m55615a();
                c9409rbM55615a2.m55052V(c9332p12.f54288d);
                c9447scM55053W = c9409rbM55615a2.m55053W();
            }
            zEquals = c9447scM55053W.equals(this.f52685M);
            this.f52685M = c9447scM55053W;
            if (an5Var2.f42881l != an5Var.f42881l) {
                i18 = 1;
            } else {
                i18 = i14;
            }
            if (an5Var2.f42874e != an5Var.f42874e) {
                i19 = 1;
            } else {
                i19 = i14;
            }
            if (i19 == 0 || i18 != 0) {
                m52915j0();
            }
            if (an5Var2.f42876g != an5Var.f42876g) {
                i20 = 1;
            } else {
                i20 = i14;
            }
            if (!zEquals2) {
                this.f52714m.m55558e(i14, new n22() { // from class: com.google.android.gms.internal.ads.al5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj9) {
                        int i29 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj9).mo46443R(an5Var.f42870a, i10);
                    }
                });
            }
            if (z10) {
                c9539ut = new C9539ut();
                if (abstractC9653xv4.m57992g()) {
                    i24 = i12;
                    i25 = i24;
                    obj = null;
                    c9332p10 = null;
                    obj2 = null;
                } else {
                    Object obj9 = an5Var2.f42871b.f50140a;
                    abstractC9653xv4.mo57868o(obj9, c9539ut);
                    int i29 = c9539ut.f58076c;
                    int iMo47405e = abstractC9653xv4.mo47405e(obj9);
                    C9615wu c9615wu2 = this.f57356a;
                    obj = abstractC9653xv4.mo47403b(i29, c9615wu2, 0L).f59353a;
                    c9332p10 = c9615wu2.f59355c;
                    obj2 = obj9;
                    i24 = i29;
                    i25 = iMo47405e;
                }
                iy5Var = an5Var2.f42871b;
                if (i27 == 0) {
                    zM50982b = iy5Var.m50982b();
                    j12 = an5Var2.f42889t;
                    if (zM50982b) {
                        jM52861a0 = j12;
                        jM52861a1 = m52861a0(an5Var2);
                    } else {
                        jM52861a0 = j12;
                        jM52861a1 = jM52861a0;
                    }
                } else if (iy5Var.m50982b()) {
                    jM52861a0 = c9539ut.m56700h(iy5Var.f50141b, iy5Var.f50142c);
                    jM52861a1 = m52861a0(an5Var2);
                } else {
                    if (iy5Var.f50144e != -1) {
                        jM52861a0 = m52861a0(this.f52698Z);
                    } else {
                        jM52861a0 = c9539ut.f58077d;
                    }
                    jM52861a1 = jM52861a0;
                }
                String str = m93.f52494a;
                iy5 iy5Var5 = an5Var2.f42871b;
                final C9237mq c9237mq = new C9237mq(obj, i24, c9332p10, obj2, i25, m93.m52698S(jM52861a0), m93.m52698S(jM52861a1), iy5Var5.f50141b, iy5Var5.f50142c);
                iMo52906f2 = mo52906f();
                iMo52917l = mo52917l();
                if (this.f52698Z.f42870a.m57992g()) {
                    i26 = iMo52917l;
                    obj3 = null;
                    c9332p11 = null;
                    obj4 = null;
                } else {
                    an5 an5Var3 = this.f52698Z;
                    Object obj10 = an5Var3.f42871b.f50140a;
                    an5Var3.f42870a.mo57868o(obj10, this.f52716o);
                    int iMo47405e2 = this.f52698Z.f42870a.mo47405e(obj10);
                    AbstractC9653xv abstractC9653xv5 = this.f52698Z.f42870a;
                    C9615wu c9615wu3 = this.f57356a;
                    i26 = iMo47405e2;
                    obj3 = abstractC9653xv5.mo47403b(iMo52906f2, c9615wu3, 0L).f59353a;
                    c9332p11 = c9615wu3.f59355c;
                    obj4 = obj10;
                }
                jM52698S = m93.m52698S(j10);
                if (this.f52698Z.f42871b.m50982b()) {
                    jM52698S2 = m93.m52698S(m52861a0(this.f52698Z));
                } else {
                    jM52698S2 = jM52698S;
                }
                iy5 iy5Var6 = this.f52698Z.f42871b;
                final C9237mq c9237mq2 = new C9237mq(obj3, iMo52906f2, c9332p11, obj4, i26, jM52698S, jM52698S2, iy5Var6.f50141b, iy5Var6.f50142c);
                this.f52714m.m55558e(11, new n22() { // from class: com.google.android.gms.internal.ads.bl5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46444S(c9237mq, c9237mq2, i27);
                    }
                });
            } else {
                i18 = i18;
                zEquals = zEquals;
            }
            if (zBooleanValue) {
                this.f52714m.m55558e(1, new n22() { // from class: com.google.android.gms.internal.ads.cl5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46456b0(c9332p9, iIntValue);
                    }
                });
            }
            lj5Var = an5Var2.f42875f;
            lj5Var2 = an5Var.f42875f;
            if (lj5Var != lj5Var2) {
                s72Var = this.f52714m;
                s72Var.m55558e(10, new n22() { // from class: com.google.android.gms.internal.ads.dl5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46432G(an5Var.f42875f);
                    }
                });
                if (lj5Var2 != null) {
                    s72Var.m55558e(10, new n22() { // from class: com.google.android.gms.internal.ads.hk5
                        @Override // com.google.android.gms.internal.ads.n22
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo46321a(Object obj11) {
                            int i30 = ml5.f52672e0;
                            ((InterfaceC9161kp) obj11).mo46433H(an5Var.f42875f);
                        }
                    });
                }
            }
            c9547v0 = an5Var2.f42878i;
            c9547v1 = an5Var.f42878i;
            if (c9547v0 != c9547v1) {
                this.f52710i.mo54904h(c9547v1.f58264e);
                this.f52714m.m55558e(2, new n22() { // from class: com.google.android.gms.internal.ads.ik5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46442Q(an5Var.f42878i.f58263d);
                    }
                });
            }
            if (!zEquals) {
                final C9447sc c9447sc = this.f52685M;
                this.f52714m.m55558e(14, new n22() { // from class: com.google.android.gms.internal.ads.jk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46436K(c9447sc);
                    }
                });
            }
            if (i20 != 0) {
                this.f52714m.m55558e(i13, new n22() { // from class: com.google.android.gms.internal.ads.kk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46434I(an5Var.f42876g);
                    }
                });
            }
            if (i19 == 0 || i18 != 0) {
                this.f52714m.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.lk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        an5 an5Var4 = an5Var;
                        ((InterfaceC9161kp) obj11).mo46439N(an5Var4.f42881l, an5Var4.f42874e);
                    }
                });
            }
            if (i19 != 0) {
                this.f52714m.m55558e(4, new n22() { // from class: com.google.android.gms.internal.ads.mk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46427B(an5Var.f42874e);
                    }
                });
            }
            if (i18 == 0 || an5Var2.f42882m != an5Var.f42882m) {
                this.f52714m.m55558e(5, new n22() { // from class: com.google.android.gms.internal.ads.nk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        an5 an5Var4 = an5Var;
                        ((InterfaceC9161kp) obj11).mo46438M(an5Var4.f42881l, an5Var4.f42882m);
                    }
                });
            }
            if (an5Var2.f42883n != an5Var.f42883n) {
                this.f52714m.m55558e(6, new n22() { // from class: com.google.android.gms.internal.ads.ok5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46445S0(an5Var.f42883n);
                    }
                });
            }
            if (an5Var2.m46394m() != an5Var.m46394m()) {
                this.f52714m.m55558e(7, new n22() { // from class: com.google.android.gms.internal.ads.pk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46437L(an5Var.m46394m());
                    }
                });
            }
            if (!an5Var2.f42884o.equals(an5Var.f42884o)) {
                this.f52714m.m55558e(12, new n22() { // from class: com.google.android.gms.internal.ads.qk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj11).mo46431F(an5Var.f42884o);
                    }
                });
            }
            c9049hn = this.f52684L;
            interfaceC9425rr = this.f52707f;
            C9049hn c9049hn2 = this.f52702c;
            String str2 = m93.f52494a;
            boolean zMo52891R0 = interfaceC9425rr.mo52891R0();
            ts2Var = (ts2) interfaceC9425rr;
            abstractC9653xvMo52883N1 = ts2Var.mo52883N0();
            if (!abstractC9653xvMo52883N1.m57992g()) {
                interfaceC9425rr2 = interfaceC9425rr;
                z12 = abstractC9653xvMo52883N1.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, 0L).f59359g;
                abstractC9653xvMo52883N2 = ts2Var.mo52883N0();
                if (abstractC9653xvMo52883N2.m57992g()) {
                    i21 = -1;
                    r14 = 0;
                    z13 = false;
                } else {
                    int iMo52906f3 = ts2Var.mo52906f();
                    ts2Var.mo52877K0();
                    ts2Var.mo52881M0();
                    r14 = 0;
                    r14 = 0;
                    iMo57191i = abstractC9653xvMo52883N2.mo57191i(iMo52906f3, 0, false);
                    i21 = -1;
                    if (iMo57191i != -1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
                Mo52883N0 = ts2Var.mo52883N0();
                if (Mo52883N0.m57992g()) {
                    r10 = r14;
                } else {
                    iMo52906f = ts2Var.mo52906f();
                    ts2Var.mo52877K0();
                    ts2Var.mo52881M0();
                    if (Mo52883N0.mo57190h(iMo52906f, r14, r14) != i21) {
                        r10 = 1;
                    } else {
                        r10 = r14;
                    }
                }
                abstractC9653xvMo52883N3 = ts2Var.mo52883N0();
                if (!abstractC9653xvMo52883N3.m57992g()) {
                    j11 = 0;
                    boolean z24 = abstractC9653xvMo52883N3.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, 0L).m57605b();
                    abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
                    if (abstractC9653xvMo52883N4.m57992g() && abstractC9653xvMo52883N4.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, j11).f59360h) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
                    C9011gm c9011gm = new C9011gm();
                    c9011gm.m49782d(c9049hn2);
                    boolean z25 = !zMo52891R0;
                    c9011gm.m49780b(4, z25);
                    if (z12 || zMo52891R0) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    c9011gm.m49780b(5, z15);
                    if (z13 || zMo52891R0) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    c9011gm.m49780b(6, z16);
                    if (!zM57992g || (!(z13 || !z24 || z12) || zMo52891R0)) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    c9011gm.m49780b(7, z17);
                    if (r10 != 0 || zMo52891R0) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    c9011gm.m49780b(8, z18);
                    if (!zM57992g || ((r10 == 0 && !(z24 && z14)) || zMo52891R0)) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    c9011gm.m49780b(9, z19);
                    c9011gm.m49780b(10, z25);
                    if (z12 || zMo52891R0) {
                        i22 = 11;
                        z20 = false;
                    } else {
                        i22 = 11;
                        z20 = true;
                    }
                    c9011gm.m49780b(i22, z20);
                    if (z12 || zMo52891R0) {
                        i23 = 12;
                        z21 = false;
                    } else {
                        i23 = 12;
                        z21 = true;
                    }
                    c9011gm.m49780b(i23, z21);
                    c9049hnM49783e = c9011gm.m49783e();
                    this.f52684L = c9049hnM49783e;
                    if (!c9049hnM49783e.equals(c9049hn)) {
                        this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                            @Override // com.google.android.gms.internal.ads.n22
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ void mo46321a(Object obj11) {
                                this.f56495a.m52925s((InterfaceC9161kp) obj11);
                            }
                        });
                    }
                    this.f52714m.m55559f();
                }
                j11 = 0;
                abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
                if (abstractC9653xvMo52883N4.m57992g()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
                C9011gm c9011gm2 = new C9011gm();
                c9011gm2.m49782d(c9049hn2);
                boolean z26 = !zMo52891R0;
                c9011gm2.m49780b(4, z26);
                if (z12) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                c9011gm2.m49780b(5, z15);
                if (z13) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                c9011gm2.m49780b(6, z16);
                if (zM57992g) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                c9011gm2.m49780b(7, z17);
                if (r10 != 0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                c9011gm2.m49780b(8, z18);
                if (zM57992g) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                c9011gm2.m49780b(9, z19);
                c9011gm2.m49780b(10, z26);
                if (z12) {
                    i22 = 11;
                    z20 = false;
                } else {
                    i22 = 11;
                    z20 = false;
                }
                c9011gm2.m49780b(i22, z20);
                if (z12) {
                    i23 = 12;
                    z21 = false;
                } else {
                    i23 = 12;
                    z21 = false;
                }
                c9011gm2.m49780b(i23, z21);
                c9049hnM49783e = c9011gm2.m49783e();
                this.f52684L = c9049hnM49783e;
                if (!c9049hnM49783e.equals(c9049hn)) {
                    this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                        @Override // com.google.android.gms.internal.ads.n22
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo46321a(Object obj11) {
                            this.f56495a.m52925s((InterfaceC9161kp) obj11);
                        }
                    });
                }
                this.f52714m.m55559f();
            }
            interfaceC9425rr2 = interfaceC9425rr;
            abstractC9653xvMo52883N2 = ts2Var.mo52883N0();
            if (abstractC9653xvMo52883N2.m57992g()) {
                i21 = -1;
                r14 = 0;
                z13 = false;
            } else {
                int iMo52906f4 = ts2Var.mo52906f();
                ts2Var.mo52877K0();
                ts2Var.mo52881M0();
                r14 = 0;
                r14 = 0;
                iMo57191i = abstractC9653xvMo52883N2.mo57191i(iMo52906f4, 0, false);
                i21 = -1;
                if (iMo57191i != -1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            Mo52883N0 = ts2Var.mo52883N0();
            if (Mo52883N0.m57992g()) {
                r10 = r14;
            } else {
                iMo52906f = ts2Var.mo52906f();
                ts2Var.mo52877K0();
                ts2Var.mo52881M0();
                if (Mo52883N0.mo57190h(iMo52906f, r14, r14) != i21) {
                    r10 = 1;
                } else {
                    r10 = r14;
                }
            }
            abstractC9653xvMo52883N3 = ts2Var.mo52883N0();
            if (!abstractC9653xvMo52883N3.m57992g()) {
                j11 = 0;
                if (abstractC9653xvMo52883N3.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, 0L).m57605b()) {
                }
                abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
                if (abstractC9653xvMo52883N4.m57992g()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
                C9011gm c9011gm3 = new C9011gm();
                c9011gm3.m49782d(c9049hn2);
                boolean z27 = !zMo52891R0;
                c9011gm3.m49780b(4, z27);
                if (z12) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                c9011gm3.m49780b(5, z15);
                if (z13) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                c9011gm3.m49780b(6, z16);
                if (zM57992g) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                c9011gm3.m49780b(7, z17);
                if (r10 != 0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                c9011gm3.m49780b(8, z18);
                if (zM57992g) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                c9011gm3.m49780b(9, z19);
                c9011gm3.m49780b(10, z27);
                if (z12) {
                    i22 = 11;
                    z20 = false;
                } else {
                    i22 = 11;
                    z20 = false;
                }
                c9011gm3.m49780b(i22, z20);
                if (z12) {
                    i23 = 12;
                    z21 = false;
                } else {
                    i23 = 12;
                    z21 = false;
                }
                c9011gm3.m49780b(i23, z21);
                c9049hnM49783e = c9011gm3.m49783e();
                this.f52684L = c9049hnM49783e;
                if (!c9049hnM49783e.equals(c9049hn)) {
                    this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                        @Override // com.google.android.gms.internal.ads.n22
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo46321a(Object obj11) {
                            this.f56495a.m52925s((InterfaceC9161kp) obj11);
                        }
                    });
                }
                this.f52714m.m55559f();
            }
            j11 = 0;
            abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
            if (abstractC9653xvMo52883N4.m57992g()) {
                z14 = false;
            } else {
                z14 = false;
            }
            zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
            C9011gm c9011gm4 = new C9011gm();
            c9011gm4.m49782d(c9049hn2);
            boolean z28 = !zMo52891R0;
            c9011gm4.m49780b(4, z28);
            if (z12) {
                z15 = false;
            } else {
                z15 = false;
            }
            c9011gm4.m49780b(5, z15);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            c9011gm4.m49780b(6, z16);
            if (zM57992g) {
                z17 = false;
            } else {
                z17 = false;
            }
            c9011gm4.m49780b(7, z17);
            if (r10 != 0) {
                z18 = false;
            } else {
                z18 = false;
            }
            c9011gm4.m49780b(8, z18);
            if (zM57992g) {
                z19 = false;
            } else {
                z19 = false;
            }
            c9011gm4.m49780b(9, z19);
            c9011gm4.m49780b(10, z28);
            if (z12) {
                i22 = 11;
                z20 = false;
            } else {
                i22 = 11;
                z20 = false;
            }
            c9011gm4.m49780b(i22, z20);
            if (z12) {
                i23 = 12;
                z21 = false;
            } else {
                i23 = 12;
                z21 = false;
            }
            c9011gm4.m49780b(i23, z21);
            c9049hnM49783e = c9011gm4.m49783e();
            this.f52684L = c9049hnM49783e;
            if (!c9049hnM49783e.equals(c9049hn)) {
                this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj11) {
                        this.f56495a.m52925s((InterfaceC9161kp) obj11);
                    }
                });
            }
            this.f52714m.m55559f();
        }
        i13 = 3;
        pair = new Pair(Boolean.FALSE, -1);
        i14 = 0;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (abstractC9653xv3.m57992g()) {
                c9332p9 = abstractC9653xv3.mo47403b(abstractC9653xv3.mo57868o(an5Var.f42871b.f50140a, this.f52716o).f58076c, this.f57356a, 0L).f59355c;
            } else {
                c9332p9 = null;
            }
            this.f52697Y = C9447sc.f56334C;
        } else {
            c9332p9 = null;
        }
        if (zBooleanValue) {
            c9409rbM55615a = this.f52697Y.m55615a();
            list = an5Var.f42879j;
            while (i16 < list.size()) {
                c9524ue = (C9524ue) list.get(i16);
                while (i17 < c9524ue.m56542a()) {
                    c9524ue.m56543b(i17).mo46891a(c9409rbM55615a);
                }
            }
            this.f52697Y = c9409rbM55615a.m55053W();
        } else {
            c9409rbM55615a = this.f52697Y.m55615a();
            list = an5Var.f42879j;
            while (i16 < list.size()) {
                c9524ue = (C9524ue) list.get(i16);
                while (i17 < c9524ue.m56542a()) {
                    c9524ue.m56543b(i17).mo46891a(c9409rbM55615a);
                }
            }
            this.f52697Y = c9409rbM55615a.m55053W();
        }
        abstractC9653xvMo52883N0 = mo52883N0();
        if (abstractC9653xvMo52883N0.m57992g()) {
            c9447scM55053W = this.f52697Y;
        } else {
            C9332p9 c9332p13 = abstractC9653xvMo52883N0.mo47403b(mo52906f(), this.f57356a, 0L).f59355c;
            C9409rb c9409rbM55615a3 = this.f52697Y.m55615a();
            c9409rbM55615a3.m55052V(c9332p13.f54288d);
            c9447scM55053W = c9409rbM55615a3.m55053W();
        }
        zEquals = c9447scM55053W.equals(this.f52685M);
        this.f52685M = c9447scM55053W;
        if (an5Var2.f42881l != an5Var.f42881l) {
            i18 = 1;
        } else {
            i18 = i14;
        }
        if (an5Var2.f42874e != an5Var.f42874e) {
            i19 = 1;
        } else {
            i19 = i14;
        }
        if (i19 == 0) {
            m52915j0();
        } else {
            m52915j0();
        }
        if (an5Var2.f42876g != an5Var.f42876g) {
            i20 = 1;
        } else {
            i20 = i14;
        }
        if (!zEquals2) {
            this.f52714m.m55558e(i14, new n22() { // from class: com.google.android.gms.internal.ads.al5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj11) {
                    int i210 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj11).mo46443R(an5Var.f42870a, i10);
                }
            });
        }
        if (z10) {
            c9539ut = new C9539ut();
            if (abstractC9653xv4.m57992g()) {
                Object obj11 = an5Var2.f42871b.f50140a;
                abstractC9653xv4.mo57868o(obj11, c9539ut);
                int i210 = c9539ut.f58076c;
                int iMo47405e3 = abstractC9653xv4.mo47405e(obj11);
                C9615wu c9615wu4 = this.f57356a;
                obj = abstractC9653xv4.mo47403b(i210, c9615wu4, 0L).f59353a;
                c9332p10 = c9615wu4.f59355c;
                obj2 = obj11;
                i24 = i210;
                i25 = iMo47405e3;
            } else {
                i24 = i12;
                i25 = i24;
                obj = null;
                c9332p10 = null;
                obj2 = null;
            }
            iy5Var = an5Var2.f42871b;
            if (i27 == 0) {
                zM50982b = iy5Var.m50982b();
                j12 = an5Var2.f42889t;
                if (zM50982b) {
                    jM52861a0 = j12;
                    jM52861a1 = m52861a0(an5Var2);
                } else {
                    jM52861a0 = j12;
                    jM52861a1 = jM52861a0;
                }
            } else if (iy5Var.m50982b()) {
                jM52861a0 = c9539ut.m56700h(iy5Var.f50141b, iy5Var.f50142c);
                jM52861a1 = m52861a0(an5Var2);
            } else {
                if (iy5Var.f50144e != -1) {
                    jM52861a0 = m52861a0(this.f52698Z);
                } else {
                    jM52861a0 = c9539ut.f58077d;
                }
                jM52861a1 = jM52861a0;
            }
            String str3 = m93.f52494a;
            iy5 iy5Var7 = an5Var2.f42871b;
            final C9237mq c9237mq3 = new C9237mq(obj, i24, c9332p10, obj2, i25, m93.m52698S(jM52861a0), m93.m52698S(jM52861a1), iy5Var7.f50141b, iy5Var7.f50142c);
            iMo52906f2 = mo52906f();
            iMo52917l = mo52917l();
            if (this.f52698Z.f42870a.m57992g()) {
                an5 an5Var4 = this.f52698Z;
                Object obj12 = an5Var4.f42871b.f50140a;
                an5Var4.f42870a.mo57868o(obj12, this.f52716o);
                int iMo47405e4 = this.f52698Z.f42870a.mo47405e(obj12);
                AbstractC9653xv abstractC9653xv6 = this.f52698Z.f42870a;
                C9615wu c9615wu5 = this.f57356a;
                i26 = iMo47405e4;
                obj3 = abstractC9653xv6.mo47403b(iMo52906f2, c9615wu5, 0L).f59353a;
                c9332p11 = c9615wu5.f59355c;
                obj4 = obj12;
            } else {
                i26 = iMo52917l;
                obj3 = null;
                c9332p11 = null;
                obj4 = null;
            }
            jM52698S = m93.m52698S(j10);
            if (this.f52698Z.f42871b.m50982b()) {
                jM52698S2 = m93.m52698S(m52861a0(this.f52698Z));
            } else {
                jM52698S2 = jM52698S;
            }
            iy5 iy5Var8 = this.f52698Z.f42871b;
            final C9237mq c9237mq4 = new C9237mq(obj3, iMo52906f2, c9332p11, obj4, i26, jM52698S, jM52698S2, iy5Var8.f50141b, iy5Var8.f50142c);
            this.f52714m.m55558e(11, new n22() { // from class: com.google.android.gms.internal.ads.bl5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46444S(c9237mq3, c9237mq4, i27);
                }
            });
        } else {
            i18 = i18;
            zEquals = zEquals;
        }
        if (zBooleanValue) {
            this.f52714m.m55558e(1, new n22() { // from class: com.google.android.gms.internal.ads.cl5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46456b0(c9332p9, iIntValue);
                }
            });
        }
        lj5Var = an5Var2.f42875f;
        lj5Var2 = an5Var.f42875f;
        if (lj5Var != lj5Var2) {
            s72Var = this.f52714m;
            s72Var.m55558e(10, new n22() { // from class: com.google.android.gms.internal.ads.dl5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46432G(an5Var.f42875f);
                }
            });
            if (lj5Var2 != null) {
                s72Var.m55558e(10, new n22() { // from class: com.google.android.gms.internal.ads.hk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj13) {
                        int i30 = ml5.f52672e0;
                        ((InterfaceC9161kp) obj13).mo46433H(an5Var.f42875f);
                    }
                });
            }
        }
        c9547v0 = an5Var2.f42878i;
        c9547v1 = an5Var.f42878i;
        if (c9547v0 != c9547v1) {
            this.f52710i.mo54904h(c9547v1.f58264e);
            this.f52714m.m55558e(2, new n22() { // from class: com.google.android.gms.internal.ads.ik5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46442Q(an5Var.f42878i.f58263d);
                }
            });
        }
        if (!zEquals) {
            final C9447sc c9447sc2 = this.f52685M;
            this.f52714m.m55558e(14, new n22() { // from class: com.google.android.gms.internal.ads.jk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46436K(c9447sc2);
                }
            });
        }
        if (i20 != 0) {
            this.f52714m.m55558e(i13, new n22() { // from class: com.google.android.gms.internal.ads.kk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46434I(an5Var.f42876g);
                }
            });
        }
        if (i19 == 0) {
            this.f52714m.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.lk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    an5 an5Var5 = an5Var;
                    ((InterfaceC9161kp) obj13).mo46439N(an5Var5.f42881l, an5Var5.f42874e);
                }
            });
        } else {
            this.f52714m.m55558e(-1, new n22() { // from class: com.google.android.gms.internal.ads.lk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    an5 an5Var5 = an5Var;
                    ((InterfaceC9161kp) obj13).mo46439N(an5Var5.f42881l, an5Var5.f42874e);
                }
            });
        }
        if (i19 != 0) {
            this.f52714m.m55558e(4, new n22() { // from class: com.google.android.gms.internal.ads.mk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46427B(an5Var.f42874e);
                }
            });
        }
        if (i18 == 0) {
            this.f52714m.m55558e(5, new n22() { // from class: com.google.android.gms.internal.ads.nk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    an5 an5Var5 = an5Var;
                    ((InterfaceC9161kp) obj13).mo46438M(an5Var5.f42881l, an5Var5.f42882m);
                }
            });
        } else {
            this.f52714m.m55558e(5, new n22() { // from class: com.google.android.gms.internal.ads.nk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    an5 an5Var5 = an5Var;
                    ((InterfaceC9161kp) obj13).mo46438M(an5Var5.f42881l, an5Var5.f42882m);
                }
            });
        }
        if (an5Var2.f42883n != an5Var.f42883n) {
            this.f52714m.m55558e(6, new n22() { // from class: com.google.android.gms.internal.ads.ok5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46445S0(an5Var.f42883n);
                }
            });
        }
        if (an5Var2.m46394m() != an5Var.m46394m()) {
            this.f52714m.m55558e(7, new n22() { // from class: com.google.android.gms.internal.ads.pk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46437L(an5Var.m46394m());
                }
            });
        }
        if (!an5Var2.f42884o.equals(an5Var.f42884o)) {
            this.f52714m.m55558e(12, new n22() { // from class: com.google.android.gms.internal.ads.qk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    int i30 = ml5.f52672e0;
                    ((InterfaceC9161kp) obj13).mo46431F(an5Var.f42884o);
                }
            });
        }
        c9049hn = this.f52684L;
        interfaceC9425rr = this.f52707f;
        C9049hn c9049hn3 = this.f52702c;
        String str4 = m93.f52494a;
        boolean zMo52891R1 = interfaceC9425rr.mo52891R0();
        ts2Var = (ts2) interfaceC9425rr;
        abstractC9653xvMo52883N1 = ts2Var.mo52883N0();
        if (!abstractC9653xvMo52883N1.m57992g()) {
            interfaceC9425rr2 = interfaceC9425rr;
            if (abstractC9653xvMo52883N1.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, 0L).f59359g) {
            }
            abstractC9653xvMo52883N2 = ts2Var.mo52883N0();
            if (abstractC9653xvMo52883N2.m57992g()) {
                i21 = -1;
                r14 = 0;
                z13 = false;
            } else {
                int iMo52906f5 = ts2Var.mo52906f();
                ts2Var.mo52877K0();
                ts2Var.mo52881M0();
                r14 = 0;
                r14 = 0;
                iMo57191i = abstractC9653xvMo52883N2.mo57191i(iMo52906f5, 0, false);
                i21 = -1;
                if (iMo57191i != -1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            Mo52883N0 = ts2Var.mo52883N0();
            if (Mo52883N0.m57992g()) {
                r10 = r14;
            } else {
                iMo52906f = ts2Var.mo52906f();
                ts2Var.mo52877K0();
                ts2Var.mo52881M0();
                if (Mo52883N0.mo57190h(iMo52906f, r14, r14) != i21) {
                    r10 = 1;
                } else {
                    r10 = r14;
                }
            }
            abstractC9653xvMo52883N3 = ts2Var.mo52883N0();
            if (!abstractC9653xvMo52883N3.m57992g()) {
                j11 = 0;
                if (abstractC9653xvMo52883N3.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, 0L).m57605b()) {
                }
                abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
                if (abstractC9653xvMo52883N4.m57992g()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
                C9011gm c9011gm5 = new C9011gm();
                c9011gm5.m49782d(c9049hn3);
                boolean z29 = !zMo52891R1;
                c9011gm5.m49780b(4, z29);
                if (z12) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                c9011gm5.m49780b(5, z15);
                if (z13) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                c9011gm5.m49780b(6, z16);
                if (zM57992g) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                c9011gm5.m49780b(7, z17);
                if (r10 != 0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                c9011gm5.m49780b(8, z18);
                if (zM57992g) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                c9011gm5.m49780b(9, z19);
                c9011gm5.m49780b(10, z29);
                if (z12) {
                    i22 = 11;
                    z20 = false;
                } else {
                    i22 = 11;
                    z20 = false;
                }
                c9011gm5.m49780b(i22, z20);
                if (z12) {
                    i23 = 12;
                    z21 = false;
                } else {
                    i23 = 12;
                    z21 = false;
                }
                c9011gm5.m49780b(i23, z21);
                c9049hnM49783e = c9011gm5.m49783e();
                this.f52684L = c9049hnM49783e;
                if (!c9049hnM49783e.equals(c9049hn)) {
                    this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                        @Override // com.google.android.gms.internal.ads.n22
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo46321a(Object obj13) {
                            this.f56495a.m52925s((InterfaceC9161kp) obj13);
                        }
                    });
                }
                this.f52714m.m55559f();
            }
            j11 = 0;
            abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
            if (abstractC9653xvMo52883N4.m57992g()) {
                z14 = false;
            } else {
                z14 = false;
            }
            zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
            C9011gm c9011gm6 = new C9011gm();
            c9011gm6.m49782d(c9049hn3);
            boolean z210 = !zMo52891R1;
            c9011gm6.m49780b(4, z210);
            if (z12) {
                z15 = false;
            } else {
                z15 = false;
            }
            c9011gm6.m49780b(5, z15);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            c9011gm6.m49780b(6, z16);
            if (zM57992g) {
                z17 = false;
            } else {
                z17 = false;
            }
            c9011gm6.m49780b(7, z17);
            if (r10 != 0) {
                z18 = false;
            } else {
                z18 = false;
            }
            c9011gm6.m49780b(8, z18);
            if (zM57992g) {
                z19 = false;
            } else {
                z19 = false;
            }
            c9011gm6.m49780b(9, z19);
            c9011gm6.m49780b(10, z210);
            if (z12) {
                i22 = 11;
                z20 = false;
            } else {
                i22 = 11;
                z20 = false;
            }
            c9011gm6.m49780b(i22, z20);
            if (z12) {
                i23 = 12;
                z21 = false;
            } else {
                i23 = 12;
                z21 = false;
            }
            c9011gm6.m49780b(i23, z21);
            c9049hnM49783e = c9011gm6.m49783e();
            this.f52684L = c9049hnM49783e;
            if (!c9049hnM49783e.equals(c9049hn)) {
                this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj13) {
                        this.f56495a.m52925s((InterfaceC9161kp) obj13);
                    }
                });
            }
            this.f52714m.m55559f();
        }
        interfaceC9425rr2 = interfaceC9425rr;
        abstractC9653xvMo52883N2 = ts2Var.mo52883N0();
        if (abstractC9653xvMo52883N2.m57992g()) {
            i21 = -1;
            r14 = 0;
            z13 = false;
        } else {
            int iMo52906f6 = ts2Var.mo52906f();
            ts2Var.mo52877K0();
            ts2Var.mo52881M0();
            r14 = 0;
            r14 = 0;
            iMo57191i = abstractC9653xvMo52883N2.mo57191i(iMo52906f6, 0, false);
            i21 = -1;
            if (iMo57191i != -1) {
                z13 = true;
            } else {
                z13 = false;
            }
        }
        Mo52883N0 = ts2Var.mo52883N0();
        if (Mo52883N0.m57992g()) {
            r10 = r14;
        } else {
            iMo52906f = ts2Var.mo52906f();
            ts2Var.mo52877K0();
            ts2Var.mo52881M0();
            if (Mo52883N0.mo57190h(iMo52906f, r14, r14) != i21) {
                r10 = 1;
            } else {
                r10 = r14;
            }
        }
        abstractC9653xvMo52883N3 = ts2Var.mo52883N0();
        if (!abstractC9653xvMo52883N3.m57992g()) {
            j11 = 0;
            if (abstractC9653xvMo52883N3.mo47403b(ts2Var.mo52906f(), ts2Var.f57356a, 0L).m57605b()) {
            }
            abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
            if (abstractC9653xvMo52883N4.m57992g()) {
                z14 = false;
            } else {
                z14 = false;
            }
            zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
            C9011gm c9011gm7 = new C9011gm();
            c9011gm7.m49782d(c9049hn3);
            boolean z211 = !zMo52891R1;
            c9011gm7.m49780b(4, z211);
            if (z12) {
                z15 = false;
            } else {
                z15 = false;
            }
            c9011gm7.m49780b(5, z15);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            c9011gm7.m49780b(6, z16);
            if (zM57992g) {
                z17 = false;
            } else {
                z17 = false;
            }
            c9011gm7.m49780b(7, z17);
            if (r10 != 0) {
                z18 = false;
            } else {
                z18 = false;
            }
            c9011gm7.m49780b(8, z18);
            if (zM57992g) {
                z19 = false;
            } else {
                z19 = false;
            }
            c9011gm7.m49780b(9, z19);
            c9011gm7.m49780b(10, z211);
            if (z12) {
                i22 = 11;
                z20 = false;
            } else {
                i22 = 11;
                z20 = false;
            }
            c9011gm7.m49780b(i22, z20);
            if (z12) {
                i23 = 12;
                z21 = false;
            } else {
                i23 = 12;
                z21 = false;
            }
            c9011gm7.m49780b(i23, z21);
            c9049hnM49783e = c9011gm7.m49783e();
            this.f52684L = c9049hnM49783e;
            if (!c9049hnM49783e.equals(c9049hn)) {
                this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                    @Override // com.google.android.gms.internal.ads.n22
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46321a(Object obj13) {
                        this.f56495a.m52925s((InterfaceC9161kp) obj13);
                    }
                });
            }
            this.f52714m.m55559f();
        }
        j11 = 0;
        abstractC9653xvMo52883N4 = ts2Var.mo52883N0();
        if (abstractC9653xvMo52883N4.m57992g()) {
            z14 = false;
        } else {
            z14 = false;
        }
        zM57992g = interfaceC9425rr2.mo52883N0().m57992g();
        C9011gm c9011gm8 = new C9011gm();
        c9011gm8.m49782d(c9049hn3);
        boolean z212 = !zMo52891R1;
        c9011gm8.m49780b(4, z212);
        if (z12) {
            z15 = false;
        } else {
            z15 = false;
        }
        c9011gm8.m49780b(5, z15);
        if (z13) {
            z16 = false;
        } else {
            z16 = false;
        }
        c9011gm8.m49780b(6, z16);
        if (zM57992g) {
            z17 = false;
        } else {
            z17 = false;
        }
        c9011gm8.m49780b(7, z17);
        if (r10 != 0) {
            z18 = false;
        } else {
            z18 = false;
        }
        c9011gm8.m49780b(8, z18);
        if (zM57992g) {
            z19 = false;
        } else {
            z19 = false;
        }
        c9011gm8.m49780b(9, z19);
        c9011gm8.m49780b(10, z212);
        if (z12) {
            i22 = 11;
            z20 = false;
        } else {
            i22 = 11;
            z20 = false;
        }
        c9011gm8.m49780b(i22, z20);
        if (z12) {
            i23 = 12;
            z21 = false;
        } else {
            i23 = 12;
            z21 = false;
        }
        c9011gm8.m49780b(i23, z21);
        c9049hnM49783e = c9011gm8.m49783e();
        this.f52684L = c9049hnM49783e;
        if (!c9049hnM49783e.equals(c9049hn)) {
            this.f52714m.m55558e(13, new n22() { // from class: com.google.android.gms.internal.ads.sk5
                @Override // com.google.android.gms.internal.ads.n22
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46321a(Object obj13) {
                    this.f56495a.m52925s((InterfaceC9161kp) obj13);
                }
            });
        }
        this.f52714m.m55559f();
    }

    @Override // com.google.android.gms.internal.ads.xj5
    /* JADX INFO: renamed from: a */
    public final void mo52900a(xn5 xn5Var) {
        this.f52719r.mo46469i(xn5Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX INFO: renamed from: b0 */
    public final an5 m52901b0(an5 an5Var, AbstractC9653xv abstractC9653xv, Pair pair) {
        boolean z10;
        g64.m49630a(abstractC9653xv.m57992g() || pair != null);
        AbstractC9653xv abstractC9653xv2 = an5Var.f42870a;
        long jM52897X = m52897X(an5Var);
        an5 an5VarM46385d = an5Var.m46385d(abstractC9653xv);
        if (abstractC9653xv.m57992g()) {
            iy5 iy5VarM46383b = an5.m46383b();
            long jM52699T = m93.m52699T(this.f52701b0);
            an5 an5VarM46389h = an5VarM46385d.m46384c(iy5VarM46383b, jM52699T, jM52699T, jM52699T, 0L, SystemClock.elapsedRealtime(), n06.f53059d, this.f52700b, m94.m52735r()).m46389h(iy5VarM46383b);
            an5VarM46389h.f42887r = an5VarM46389h.f42889t;
            return an5VarM46389h;
        }
        iy5 iy5Var = an5VarM46385d.f42871b;
        Object obj = iy5Var.f50140a;
        String str = m93.f52494a;
        boolean zEquals = obj.equals(pair.first);
        iy5 iy5Var2 = !zEquals ? new iy5(pair.first, -1L) : iy5Var;
        long jLongValue = ((Long) pair.second).longValue();
        long jM52699T2 = m93.m52699T(jM52897X);
        if (abstractC9653xv2.m57992g()) {
            z10 = true;
        } else {
            C9539ut c9539ut = this.f52716o;
            abstractC9653xv2.mo57868o(obj, c9539ut);
            if (zEquals && jM52699T2 - jLongValue == 1) {
                C9539ut c9539utMo57868o = abstractC9653xv2.mo57868o(obj, c9539ut);
                z10 = true;
                if (jM52699T2 == c9539utMo57868o.f58077d) {
                    jM52699T2--;
                }
            } else {
                z10 = true;
            }
        }
        if (!zEquals || jLongValue < jM52699T2) {
            g64.m49637h(iy5Var2.m50982b() ^ z10);
            iy5 iy5Var3 = iy5Var2;
            an5 an5VarM46389h2 = an5VarM46385d.m46384c(iy5Var3, jLongValue, jLongValue, jLongValue, 0L, SystemClock.elapsedRealtime(), !zEquals ? n06.f53059d : an5VarM46385d.f42877h, !zEquals ? this.f52700b : an5VarM46385d.f42878i, !zEquals ? m94.m52735r() : an5VarM46385d.f42879j).m46389h(iy5Var3);
            an5VarM46389h2.f42887r = jLongValue;
            return an5VarM46389h2;
        }
        if (jLongValue != jM52699T2) {
            g64.m49637h(iy5Var2.m50982b() ^ z10);
            long jMax = Math.max(0L, an5VarM46385d.f42888s - (jLongValue - jM52699T2));
            long j10 = an5VarM46385d.f42887r;
            if (an5VarM46385d.f42880k.equals(iy5Var)) {
                j10 = jLongValue + jMax;
            }
            an5 an5VarM46384c = an5VarM46385d.m46384c(iy5Var2, jLongValue, jLongValue, jLongValue, jMax, SystemClock.elapsedRealtime(), an5VarM46385d.f42877h, an5VarM46385d.f42878i, an5VarM46385d.f42879j);
            an5VarM46384c.f42887r = j10;
            return an5VarM46384c;
        }
        int iMo47405e = abstractC9653xv.mo47405e(an5VarM46385d.f42880k.f50140a);
        if (iMo47405e != -1) {
            C9539ut c9539ut2 = this.f52716o;
            if (abstractC9653xv.mo47404d(iMo47405e, c9539ut2, false).f58076c == abstractC9653xv.mo57868o(iy5Var2.f50140a, c9539ut2).f58076c) {
                return an5VarM46385d;
            }
        }
        Object obj2 = iy5Var2.f50140a;
        C9539ut c9539ut3 = this.f52716o;
        abstractC9653xv.mo57868o(obj2, c9539ut3);
        long jM56700h = iy5Var2.m50982b() ? c9539ut3.m56700h(iy5Var2.f50141b, iy5Var2.f50142c) : c9539ut3.f58077d;
        iy5 iy5Var4 = iy5Var2;
        an5 an5VarM46389h3 = an5VarM46385d.m46384c(iy5Var4, an5VarM46385d.f42889t, an5VarM46385d.f42889t, an5VarM46385d.f42873d, jM56700h - an5VarM46385d.f42889t, SystemClock.elapsedRealtime(), an5VarM46385d.f42877h, an5VarM46385d.f42878i, an5VarM46385d.f42879j).m46389h(iy5Var4);
        an5VarM46389h3.f42887r = jM56700h;
        return an5VarM46389h3;
    }

    @Override // com.google.android.gms.internal.ads.xj5
    /* JADX INFO: renamed from: c */
    public final void mo52902c(xn5 xn5Var) {
        m52916k0();
        this.f52719r.mo46463f(xn5Var);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0097  */
    @Override // com.google.android.gms.internal.ads.xj5
    /* JADX INFO: renamed from: d */
    public final void mo52903d(ky5 ky5Var) {
        m52916k0();
        List listSingletonList = Collections.singletonList(ky5Var);
        m52916k0();
        m52916k0();
        m52896W(this.f52698Z);
        mo52919m();
        this.f52678F++;
        List list = this.f52717p;
        list.clear();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listSingletonList.size(); i10++) {
            vm5 vm5Var = new vm5((ky5) listSingletonList.get(i10), this.f52718q);
            arrayList.add(vm5Var);
            list.add(i10, new gl5(vm5Var.f58649b, vm5Var.f58648a));
        }
        this.f52705d0 = this.f52705d0.m49537g().m49536f(0, arrayList.size());
        gn5 gn5Var = new gn5(list, this.f52705d0);
        if (!gn5Var.m57992g() && gn5Var.mo47985a() < 0) {
            throw new nw5(gn5Var, -1, -9223372036854775807L);
        }
        int iMo57193k = gn5Var.mo57193k(false);
        an5 an5VarM52901b0 = m52901b0(this.f52698Z, gn5Var, m52905e0(gn5Var, iMo57193k, -9223372036854775807L));
        int i11 = an5VarM52901b0.f42874e;
        if (i11 == 1) {
            i11 = 1;
        } else if (gn5Var.m57992g()) {
            i11 = 4;
        } else if (iMo57193k != -1) {
            if (iMo57193k >= gn5Var.mo47985a()) {
                i11 = 4;
            } else {
                i11 = 2;
            }
        }
        an5 an5VarM52863d0 = m52863d0(an5VarM52901b0, i11);
        this.f52713l.m47101K0(arrayList, iMo57193k, m93.m52699T(-9223372036854775807L), this.f52705d0);
        m52899Z(an5VarM52863d0, 0, (this.f52698Z.f42871b.f50140a.equals(an5VarM52863d0.f42871b.f50140a) || this.f52698Z.f42870a.m57992g()) ? false : true, 4, m52898Y(an5VarM52863d0), -1, false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: e */
    public final void mo52904e() {
        m52916k0();
        an5 an5Var = this.f52698Z;
        if (an5Var.f42874e != 1) {
            return;
        }
        an5 an5VarM46387f = an5Var.m46387f(null);
        an5 an5VarM52863d0 = m52863d0(an5VarM46387f, true != an5VarM46387f.f42870a.m57992g() ? 2 : 4);
        this.f52678F++;
        this.f52713l.m47146t0();
        m52899Z(an5VarM52863d0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: e0 */
    public final Pair m52905e0(AbstractC9653xv abstractC9653xv, int i10, long j10) {
        if (abstractC9653xv.m57992g()) {
            this.f52699a0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f52701b0 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= abstractC9653xv.mo47985a()) {
            i10 = abstractC9653xv.mo57193k(false);
            long j11 = abstractC9653xv.mo47403b(i10, this.f57356a, 0L).f59363k;
            j10 = m93.m52698S(0L);
        }
        return abstractC9653xv.m57994m(this.f57356a, this.f52716o, i10, m93.m52699T(j10));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: f */
    public final int mo52906f() {
        m52916k0();
        int iM52896W = m52896W(this.f52698Z);
        if (iM52896W == -1) {
            return 0;
        }
        return iM52896W;
    }

    /* JADX INFO: renamed from: f0 */
    public final long m52907f0(AbstractC9653xv abstractC9653xv, iy5 iy5Var, long j10) {
        abstractC9653xv.mo57868o(iy5Var.f50140a, this.f52716o);
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: g */
    public final m70 mo52908g() {
        m52916k0();
        return this.f52698Z.f42878i.f58263d;
    }

    /* JADX INFO: renamed from: g0 */
    public final en5 m52909g0(dn5 dn5Var) {
        int iM52896W = m52896W(this.f52698Z);
        AbstractC9653xv abstractC9653xv = this.f52698Z.f42870a;
        if (iM52896W == -1) {
            iM52896W = 0;
        }
        zp1 zp1Var = this.f52722u;
        bm5 bm5Var = this.f52713l;
        return new en5(bm5Var, dn5Var, abstractC9653xv, iM52896W, zp1Var, bm5Var.m47089D0());
    }

    @Override // com.google.android.gms.internal.ads.ts2
    /* JADX INFO: renamed from: h */
    public final void mo52910h(int i10, long j10, int i11, boolean z10) {
        m52916k0();
        if (i10 == -1) {
            return;
        }
        g64.m49630a(i10 >= 0);
        AbstractC9653xv abstractC9653xv = this.f52698Z.f42870a;
        if (abstractC9653xv.m57992g() || i10 < abstractC9653xv.mo47985a()) {
            this.f52719r.mo46485u();
            this.f52678F++;
            if (mo52891R0()) {
                t82.m56035c("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                xl5 xl5Var = new xl5(this.f52698Z);
                xl5Var.m57896a(1);
                this.f52712k.mo49755a(xl5Var);
                return;
            }
            an5 an5VarM52863d0 = this.f52698Z;
            int i12 = an5VarM52863d0.f42874e;
            if (i12 == 3 || (i12 == 4 && !abstractC9653xv.m57992g())) {
                an5VarM52863d0 = m52863d0(this.f52698Z, 2);
            }
            int iMo52906f = mo52906f();
            an5 an5VarM52901b0 = m52901b0(an5VarM52863d0, abstractC9653xv, m52905e0(abstractC9653xv, i10, j10));
            this.f52713l.m47150v0(abstractC9653xv, i10, m93.m52699T(j10));
            m52899Z(an5VarM52901b0, 0, true, 1, m52898Y(an5VarM52901b0), iMo52906f, false);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m52911h0(Object obj) {
        Object obj2 = this.f52686N;
        boolean z10 = false;
        if (obj2 != null && obj2 != obj) {
            z10 = true;
        }
        boolean zM47085B0 = this.f52713l.m47085B0(obj, z10 ? this.f52727z : -9223372036854775807L);
        if (z10) {
            Object obj3 = this.f52686N;
            Surface surface = this.f52687O;
            if (obj3 == surface) {
                surface.release();
                this.f52687O = null;
            }
        }
        this.f52686N = obj;
        if (zM47085B0) {
            return;
        }
        m52931y(lj5.m52323c(new cm5(3), 1003));
    }

    /* JADX INFO: renamed from: i */
    public final lj5 m52912i() {
        m52916k0();
        return this.f52698Z.f42875f;
    }

    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final void m52873I(final int i10, final int i11) {
        if (i10 == this.f52689Q.m55804a() && i11 == this.f52689Q.m55805b()) {
            return;
        }
        this.f52689Q = new sr2(i10, i11);
        s72 s72Var = this.f52714m;
        s72Var.m55558e(24, new n22() { // from class: com.google.android.gms.internal.ads.tk5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                int i12 = ml5.f52672e0;
                ((InterfaceC9161kp) obj).mo46435J(i10, i11);
            }
        });
        s72Var.m55559f();
        m52918l0(2, 14, new sr2(i10, i11));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: j */
    public final Looper mo52914j() {
        return this.f52720s;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m52915j0() {
        int iMo52872H0 = mo52872H0();
        if (iMo52872H0 != 2 && iMo52872H0 != 3) {
            this.f52725x.m55649b(false);
            this.f52726y.m56598a(false);
        } else {
            m52916k0();
            boolean z10 = this.f52698Z.f42885p;
            this.f52725x.m55649b(mo52875J0());
            this.f52726y.m56598a(mo52875J0());
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m52916k0() {
        this.f52704d.m48366d();
        Looper looper = this.f52720s;
        if (Thread.currentThread() != looper.getThread()) {
            Object[] objArr = {Thread.currentThread().getName(), looper.getThread().getName()};
            String str = m93.f52494a;
            String str2 = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", objArr);
            if (this.f52693U) {
                C18248r0.m88772a(str2);
            } else {
                t82.m56036d("ExoPlayerImpl", str2, this.f52694V ? null : new IllegalStateException());
                this.f52694V = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: l */
    public final int mo52917l() {
        m52916k0();
        if (!this.f52698Z.f42870a.m57992g()) {
            an5 an5Var = this.f52698Z;
            return an5Var.f42870a.mo47405e(an5Var.f42871b.f50140a);
        }
        int i10 = this.f52699a0;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m52918l0(int i10, int i11, Object obj) {
        in5[] in5VarArr = this.f52708g;
        int length = in5VarArr.length;
        for (int i12 = 0; i12 < 2; i12++) {
            in5 in5Var = in5VarArr[i12];
            if (i10 == -1 || in5Var.mo50788k() == i10) {
                en5 en5VarM52909g0 = m52909g0(in5Var);
                en5VarM52909g0.m48793b(i11);
                en5VarM52909g0.m48795d(obj);
                en5VarM52909g0.m48798g();
            }
        }
        in5[] in5VarArr2 = this.f52709h;
        int length2 = in5VarArr2.length;
        for (int i13 = 0; i13 < 2; i13++) {
            in5 in5Var2 = in5VarArr2[i13];
            if (in5Var2 != null && (i10 == -1 || in5Var2.mo50788k() == i10)) {
                en5 en5VarM52909g1 = m52909g0(in5Var2);
                en5VarM52909g1.m48793b(i11);
                en5VarM52909g1.m48795d(obj);
                en5VarM52909g1.m48798g();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: m */
    public final long mo52919m() {
        m52916k0();
        return m93.m52698S(m52898Y(this.f52698Z));
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m52920n(InterfaceC9161kp interfaceC9161kp, fs5 fs5Var) {
        interfaceC9161kp.mo46440O(this.f52707f, new C9123jo(fs5Var));
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m52921o(final xl5 xl5Var) {
        this.f52711j.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.wk5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f59163a.m52930x(xl5Var);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m52922p(int i10, final int i11) {
        m52916k0();
        this.f52713l.m47083A0(i11, false);
        n22 n22Var = new n22() { // from class: com.google.android.gms.internal.ads.uk5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                int i12 = ml5.f52672e0;
                ((InterfaceC9161kp) obj).mo46429D(i11);
            }
        };
        s72 s72Var = this.f52714m;
        s72Var.m55558e(21, n22Var);
        s72Var.m55559f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: q */
    public final int mo52923q() {
        m52916k0();
        if (mo52891R0()) {
            return this.f52698Z.f42871b.f50142c;
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m52924r() {
        String str = m93.f52494a;
        int iGenerateAudioSessionId = rs0.m55291a(this.f52706e).generateAudioSessionId();
        if (iGenerateAudioSessionId == -1) {
            iGenerateAudioSessionId = 0;
        }
        xn1 xn1Var = this.f52673A;
        if (((Integer) xn1Var.m57910a()).intValue() != iGenerateAudioSessionId) {
            xn1Var.m57912c(Integer.valueOf(iGenerateAudioSessionId));
            this.f52713l.m47083A0(iGenerateAudioSessionId, true);
        }
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m52925s(InterfaceC9161kp interfaceC9161kp) {
        interfaceC9161kp.mo46441P(this.f52684L);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: t */
    public final int mo52926t() {
        m52916k0();
        if (mo52891R0()) {
            return this.f52698Z.f42871b.f50141b;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: u */
    public final long mo52927u() {
        m52916k0();
        return m52897X(this.f52698Z);
    }

    @Override // com.google.android.gms.internal.ads.xj5
    /* JADX INFO: renamed from: v */
    public final int mo52928v() {
        m52916k0();
        int length = this.f52708g.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: w */
    public final long mo52929w() {
        m52916k0();
        return m93.m52698S(this.f52698Z.f42888s);
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m52930x(xl5 xl5Var) {
        int i10;
        long j10;
        boolean z10;
        int i11 = this.f52678F - xl5Var.f59800c;
        this.f52678F = i11;
        boolean z11 = true;
        if (xl5Var.f59801d) {
            this.f52679G = xl5Var.f59802e;
            this.f52680H = true;
        }
        if (i11 == 0) {
            AbstractC9653xv abstractC9653xv = xl5Var.f59799b.f42870a;
            int iMo52906f = -1;
            if (!this.f52698Z.f42870a.m57992g() && abstractC9653xv.m57992g()) {
                this.f52699a0 = -1;
                this.f52701b0 = 0L;
            }
            if (!abstractC9653xv.m57992g()) {
                List listM49808y = ((gn5) abstractC9653xv).m49808y();
                int size = listM49808y.size();
                List list = this.f52717p;
                g64.m49637h(size == list.size());
                for (int i12 = 0; i12 < listM49808y.size(); i12++) {
                    ((gl5) list.get(i12)).m49776a((AbstractC9653xv) listM49808y.get(i12));
                }
            }
            long j11 = -9223372036854775807L;
            if (this.f52680H) {
                boolean z12 = xl5Var.f59799b.f42870a.m57992g() && this.f52698Z.f42870a.m57992g();
                boolean zM50983c = xl5Var.f59799b.f42871b.m50983c(this.f52698Z.f42871b);
                long j12 = xl5Var.f59799b.f42873d;
                long j13 = this.f52698Z.f42889t;
                if (z12 || (zM50983c && j12 == j13)) {
                    z11 = false;
                }
                if (z11) {
                    iMo52906f = mo52906f();
                    if (abstractC9653xv.m57992g() || xl5Var.f59799b.f42871b.m50982b()) {
                        j11 = xl5Var.f59799b.f42873d;
                    } else {
                        an5 an5Var = xl5Var.f59799b;
                        iy5 iy5Var = an5Var.f42871b;
                        long j14 = an5Var.f42873d;
                        m52907f0(abstractC9653xv, iy5Var, j14);
                        j11 = j14;
                    }
                }
                z10 = z11;
                long j15 = j11;
                i10 = iMo52906f;
                j10 = j15;
            } else {
                i10 = -1;
                j10 = -9223372036854775807L;
                z10 = false;
            }
            this.f52680H = false;
            m52899Z(xl5Var.f59799b, 1, z10, this.f52679G, j10, i10, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9425rr
    /* JADX INFO: renamed from: z */
    public final long mo52932z() {
        m52916k0();
        if (mo52891R0()) {
            an5 an5Var = this.f52698Z;
            return an5Var.f42880k.equals(an5Var.f42871b) ? m93.m52698S(this.f52698Z.f42887r) : mo52889Q0();
        }
        m52916k0();
        if (this.f52698Z.f42870a.m57992g()) {
            return this.f52701b0;
        }
        an5 an5Var2 = this.f52698Z;
        long j10 = 0;
        if (an5Var2.f42880k.f50143d != an5Var2.f42871b.f50143d) {
            return m93.m52698S(an5Var2.f42870a.mo47403b(mo52906f(), this.f57356a, 0L).f59364l);
        }
        long j11 = an5Var2.f42887r;
        if (this.f52698Z.f42880k.m50982b()) {
            an5 an5Var3 = this.f52698Z;
            an5Var3.f42870a.mo57868o(an5Var3.f42880k.f50140a, this.f52716o).m56695c(this.f52698Z.f42880k.f50141b);
        } else {
            j10 = j11;
        }
        an5 an5Var4 = this.f52698Z;
        m52907f0(an5Var4.f42870a, an5Var4.f42880k, j10);
        return m93.m52698S(j10);
    }
}

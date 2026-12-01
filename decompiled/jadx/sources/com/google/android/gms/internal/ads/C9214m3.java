package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.m3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9214m3 implements dd0 {

    /* JADX INFO: renamed from: a */
    public final Context f52382a;

    /* JADX INFO: renamed from: b */
    public final kc0 f52383b;

    /* JADX INFO: renamed from: c */
    public final SparseArray f52384c;

    /* JADX INFO: renamed from: d */
    public final boolean f52385d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9589w4 f52386e;

    /* JADX INFO: renamed from: f */
    public final zp1 f52387f;

    /* JADX INFO: renamed from: g */
    public final CopyOnWriteArraySet f52388g;

    /* JADX INFO: renamed from: h */
    public final long f52389h;

    /* JADX INFO: renamed from: i */
    public final C9401r3 f52390i;

    /* JADX INFO: renamed from: j */
    public j53 f52391j = new j53(10);

    /* JADX INFO: renamed from: k */
    public lv5 f52392k;

    /* JADX INFO: renamed from: l */
    public m12 f52393l;

    /* JADX INFO: renamed from: m */
    public Pair f52394m;

    /* JADX INFO: renamed from: n */
    public int f52395n;

    /* JADX INFO: renamed from: o */
    public int f52396o;

    /* JADX INFO: renamed from: p */
    public long f52397p;

    /* JADX INFO: renamed from: q */
    public long f52398q;

    /* JADX INFO: renamed from: r */
    public int f52399r;

    public /* synthetic */ C9214m3(C8880d3 c8880d3, byte[] bArr) {
        this.f52382a = c8880d3.m48025e();
        kc0 kc0VarM48027g = c8880d3.m48027g();
        kc0VarM48027g.getClass();
        this.f52383b = kc0VarM48027g;
        this.f52384c = new SparseArray();
        m94.m52735r();
        this.f52385d = c8880d3.m48028h();
        zp1 zp1VarM48029i = c8880d3.m48029i();
        this.f52387f = zp1VarM48029i;
        this.f52389h = -c8880d3.m48030j();
        C9401r3 c9401r3M48031k = c8880d3.m48031k();
        this.f52390i = c9401r3M48031k;
        this.f52386e = new C9288o2(c8880d3.m48026f(), c9401r3M48031k, zp1VarM48029i);
        new C8842c3(this);
        this.f52388g = new CopyOnWriteArraySet();
        this.f52392k = new gt5().m50013q();
        this.f52397p = -9223372036854775807L;
        this.f52398q = -9223372036854775807L;
        this.f52399r = -1;
        this.f52396o = 0;
    }

    /* JADX INFO: renamed from: c */
    public static final y15 m52576c(y15 y15Var) {
        return (y15Var == null || !y15Var.m58071f()) ? y15.f60040h : y15Var;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m52577A(j53 j53Var) {
        this.f52391j = j53Var;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ long m52578B() {
        return this.f52397p;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ long m52579C() {
        return this.f52398q;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m52580a(long j10) {
        this.f52398q = j10;
    }

    /* JADX INFO: renamed from: d */
    public final void m52581d(int i10) {
        this.f52399r = 1;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC9589w4 m52582e(int i10) {
        SparseArray sparseArray = this.f52384c;
        if (m93.m52680A(sparseArray, 0)) {
            return (InterfaceC9589w4) sparseArray.get(0);
        }
        C8992g3 c8992g3 = new C8992g3(this, this.f52382a, 0);
        this.f52388g.add(c8992g3);
        sparseArray.put(0, c8992g3);
        return c8992g3;
    }

    /* JADX INFO: renamed from: f */
    public final void m52583f(Surface surface, sr2 sr2Var) {
        Pair pair = this.f52394m;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((sr2) this.f52394m.second).equals(sr2Var)) {
            return;
        }
        this.f52394m = Pair.create(surface, sr2Var);
        sr2Var.m55804a();
        sr2Var.m55805b();
    }

    /* JADX INFO: renamed from: g */
    public final void m52584g() {
        sr2 sr2Var = sr2.f56557c;
        sr2Var.m55804a();
        sr2Var.m55805b();
        this.f52394m = null;
    }

    /* JADX INFO: renamed from: h */
    public final void m52585h() {
        this.f52386e.mo49582k();
    }

    /* JADX INFO: renamed from: i */
    public final void m52586i() {
        this.f52386e.mo49583p();
    }

    /* JADX INFO: renamed from: j */
    public final void m52587j() {
        if (this.f52396o == 2) {
            return;
        }
        m12 m12Var = this.f52393l;
        if (m12Var != null) {
            m12Var.mo50589e(null);
        }
        this.f52394m = null;
        this.f52396o = 2;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m52588k() {
        this.f52395n--;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[Catch: hy1 -> 0x0031, TRY_LEAVE, TryCatch #0 {hy1 -> 0x0031, blocks: (B:7:0x0010, B:9:0x0015, B:11:0x001b, B:14:0x0023, B:18:0x0034, B:20:0x003a, B:23:0x0041, B:28:0x0062), top: B:34:0x0010 }] */
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean m52589l(lv5 lv5Var, int i10) throws C9551v4 {
        g64.m49637h(this.f52396o == 0);
        y15 y15VarM52576c = m52576c(lv5Var.f52254G);
        try {
            int i11 = y15VarM52576c.f60043c;
            if (i11 != 7) {
                if (iz1.m50987c(i11) && Build.VERSION.SDK_INT >= 29) {
                    Object[] objArr = {Integer.valueOf(i11)};
                    String str = m93.f52494a;
                    t82.m56035c("PlaybackVidGraphWrapper", String.format(Locale.US, "Color transfer %d is not supported. Falling back to OpenGl tone mapping.", objArr));
                    y15VarM52576c = y15.f60040h;
                } else if (i11 != 2 || i11 == 10) {
                    y15VarM52576c = y15.f60040h;
                }
            } else if (Build.VERSION.SDK_INT >= 34 || !iz1.m50988d()) {
                i11 = 7;
                if (iz1.m50987c(i11)) {
                    if (i11 != 2) {
                        y15VarM52576c = y15.f60040h;
                    } else {
                        y15VarM52576c = y15.f60040h;
                    }
                } else if (i11 != 2) {
                    y15VarM52576c = y15.f60040h;
                } else {
                    y15VarM52576c = y15.f60040h;
                }
            } else {
                la4 la4VarM58069d = y15VarM52576c.m58069d();
                la4VarM58069d.m52219c(6);
                y15VarM52576c = la4VarM58069d.m52223g();
            }
            y15 y15Var = y15VarM52576c;
            zp1 zp1Var = this.f52387f;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            final m12 m12VarMo49555a = zp1Var.mo49555a(looperMyLooper, null);
            this.f52393l = m12VarMo49555a;
            kc0 kc0Var = this.f52383b;
            Context context = this.f52382a;
            vk5 vk5Var = vk5.f58553a;
            Objects.requireNonNull(m12VarMo49555a);
            kc0Var.mo51597a(context, y15Var, vk5Var, this, new Executor() { // from class: com.google.android.gms.internal.ads.e3
                @Override // java.util.concurrent.Executor
                public final /* synthetic */ void execute(Runnable runnable) {
                    m12VarMo49555a.mo50593i(runnable);
                }
            }, 0L, false);
            throw null;
        } catch (hy1 e10) {
            throw new C9551v4(e10, lv5Var);
        }
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean m52590m(boolean z10) {
        return this.f52386e.mo49567T0(false);
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m52591n() {
        this.f52386e.mo49563L0();
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m52592o(long j10, long j11) throws C9551v4 {
        this.f52386e.mo49573Z0(j10, j11);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m52593p(boolean z10) {
        j53 j53Var;
        if (this.f52396o == 1) {
            this.f52395n++;
            InterfaceC9589w4 interfaceC9589w4 = this.f52386e;
            interfaceC9589w4.mo49568U0(z10);
            while (true) {
                int iM51109c = this.f52391j.m51109c();
                j53Var = this.f52391j;
                if (iM51109c <= 1) {
                    break;
                } else {
                    j53Var.m51110d();
                }
            }
            if (j53Var.m51109c() == 1) {
                C9177l3 c9177l3 = (C9177l3) this.f52391j.m51110d();
                c9177l3.getClass();
                interfaceC9589w4.mo49575b1(1, this.f52392k, c9177l3.f51790a, c9177l3.f51791b, m94.m52735r());
            }
            this.f52397p = -9223372036854775807L;
            if (z10) {
                this.f52398q = -9223372036854775807L;
            }
            m12 m12Var = this.f52393l;
            m12Var.getClass();
            m12Var.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.h3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49075a.m52588k();
                }
            });
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m52594q(boolean z10) {
        this.f52386e.mo49569V0(z10);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m52595r() {
        this.f52386e.mo49565Q0();
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m52596s(InterfaceC9252n3 interfaceC9252n3) {
        this.f52386e.mo49574a1(interfaceC9252n3);
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m52597t(float f10) {
        this.f52390i.m54941c(f10);
        this.f52386e.mo49576c1(f10);
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m52598u(int i10) {
        this.f52386e.mo49578e1(i10);
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean m52599v() {
        int i10 = this.f52399r;
        return i10 != -1 && i10 == 0;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ boolean m52600w() {
        return this.f52385d;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ long m52601x() {
        return this.f52389h;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C9401r3 m52602y() {
        return this.f52390i;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ j53 m52603z() {
        return this.f52391j;
    }
}

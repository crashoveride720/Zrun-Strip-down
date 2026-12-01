package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.o2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9288o2 implements InterfaceC9589w4 {

    /* JADX INFO: renamed from: a */
    public final C9364q3 f53631a;

    /* JADX INFO: renamed from: b */
    public final C9401r3 f53632b;

    /* JADX INFO: renamed from: c */
    public final C8881d4 f53633c;

    /* JADX INFO: renamed from: d */
    public final Queue f53634d;

    /* JADX INFO: renamed from: e */
    public final C9400r2 f53635e;

    /* JADX INFO: renamed from: f */
    public Surface f53636f;

    /* JADX INFO: renamed from: g */
    public lv5 f53637g;

    /* JADX INFO: renamed from: h */
    public long f53638h;

    /* JADX INFO: renamed from: i */
    public InterfaceC9477t4 f53639i;

    /* JADX INFO: renamed from: j */
    public Executor f53640j;

    /* JADX INFO: renamed from: k */
    public InterfaceC9252n3 f53641k;

    public C9288o2(final C9364q3 c9364q3, C9401r3 c9401r3, zp1 zp1Var) {
        this.f53631a = c9364q3;
        this.f53632b = c9401r3;
        c9364q3.m54545h(zp1Var);
        C9400r2 c9400r2 = new C9400r2(new InterfaceC9325p2() { // from class: com.google.android.gms.internal.ads.j2
            @Override // com.google.android.gms.internal.ads.InterfaceC9325p2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo51081a(float f10) {
                c9364q3.m54543f(f10);
            }
        });
        this.f53635e = c9400r2;
        this.f53633c = new C8881d4(new C9251n2(this, null), c9364q3, c9401r3, c9400r2);
        this.f53634d = new ArrayDeque();
        this.f53637g = new gt5().m50013q();
        this.f53638h = -9223372036854775807L;
        this.f53639i = InterfaceC9477t4.f56783a;
        this.f53640j = new Executor() { // from class: com.google.android.gms.internal.ads.g2
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
            }
        };
        this.f53641k = new InterfaceC9252n3() { // from class: com.google.android.gms.internal.ads.h2
            @Override // com.google.android.gms.internal.ads.InterfaceC9252n3
            /* JADX INFO: renamed from: e */
            public final /* synthetic */ void mo47119e(long j10, long j11, lv5 lv5Var, MediaFormat mediaFormat) {
            }
        };
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: G0 */
    public final void mo49560G0() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: I0 */
    public final boolean mo49561I0() {
        return this.f53633c.m48050g();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: J0 */
    public final Surface mo49562J0() {
        Surface surface = this.f53636f;
        surface.getClass();
        return surface;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: L0 */
    public final void mo49563L0() {
        this.f53633c.m48049f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: N0 */
    public final void mo49564N0() {
        this.f53636f = null;
        this.f53631a.m54542e(null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: Q0 */
    public final void mo49565Q0() {
        this.f53631a.m54546i();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: R0 */
    public final void mo49566R0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: T0 */
    public final boolean mo49567T0(boolean z10) {
        return this.f53631a.m54547j(z10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: U0 */
    public final void mo49568U0(boolean z10) {
        if (z10) {
            this.f53631a.m54551n();
        }
        this.f53632b.m54942d();
        this.f53633c.m48044a();
        this.f53634d.clear();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: V0 */
    public final void mo49569V0(boolean z10) {
        this.f53631a.m54548k(z10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: W0 */
    public final boolean mo49570W0(lv5 lv5Var) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: X0 */
    public final void mo49571X0(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: Y0 */
    public final void mo49572Y0(InterfaceC9477t4 interfaceC9477t4, Executor executor) {
        this.f53639i = interfaceC9477t4;
        this.f53640j = executor;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: Z0 */
    public final void mo49573Z0(long j10, long j11) throws C9551v4 {
        try {
            this.f53633c.m48045b(j10, j11);
        } catch (lj5 e10) {
            throw new C9551v4(e10, this.f53637g);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Surface m53706a() {
        return this.f53636f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: a1 */
    public final void mo49574a1(InterfaceC9252n3 interfaceC9252n3) {
        this.f53641k = interfaceC9252n3;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9477t4 m53707b() {
        return this.f53639i;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: b1 */
    public final void mo49575b1(int i10, lv5 lv5Var, long j10, int i11, List list) {
        g64.m49637h(list.isEmpty());
        int i12 = lv5Var.f52288w;
        lv5 lv5Var2 = this.f53637g;
        if (i12 != lv5Var2.f52288w || lv5Var.f52289x != lv5Var2.f52289x) {
            this.f53633c.m48046c(i12, lv5Var.f52289x);
        }
        float f10 = lv5Var.f52248A;
        if (f10 != this.f53637g.f52248A) {
            this.f53635e.m54924a(f10);
        }
        this.f53637g = lv5Var;
        if (j10 != this.f53638h) {
            this.f53633c.m48047d(i11, j10);
            this.f53638h = j10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Executor m53708c() {
        return this.f53640j;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: c1 */
    public final void mo49576c1(float f10) {
        this.f53631a.m54553p(f10);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC9252n3 m53709d() {
        return this.f53641k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: d1 */
    public final boolean mo49577d1(long j10, InterfaceC9514u4 interfaceC9514u4) {
        this.f53634d.add(interfaceC9514u4);
        this.f53633c.m48048e(j10);
        this.f53640j.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.i2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f49723a.m53710e();
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m53710e() {
        this.f53639i.mo55981k();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: e1 */
    public final void mo49578e1(int i10) {
        this.f53631a.m54552o(i10);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Queue m53711f() {
        return this.f53634d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: f1 */
    public final void mo49579f1(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: g1 */
    public final void mo49580g1(Surface surface, sr2 sr2Var) {
        this.f53636f = surface;
        this.f53631a.m54542e(surface);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: i */
    public final boolean mo49581i() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: k */
    public final void mo49582k() {
        this.f53632b.m54942d();
        this.f53631a.m54540c();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: p */
    public final void mo49583p() {
        this.f53632b.m54942d();
        this.f53631a.m54541d();
    }
}

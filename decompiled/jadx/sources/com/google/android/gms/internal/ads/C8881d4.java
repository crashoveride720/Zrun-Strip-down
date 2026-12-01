package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.d4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8881d4 {

    /* JADX INFO: renamed from: a */
    public final C9364q3 f45702a;

    /* JADX INFO: renamed from: f */
    public final C9401r3 f45707f;

    /* JADX INFO: renamed from: g */
    public final C9400r2 f45708g;

    /* JADX INFO: renamed from: l */
    public long f45713l;

    /* JADX INFO: renamed from: m */
    public final C9251n2 f45714m;

    /* JADX INFO: renamed from: b */
    public final C9289o3 f45703b = new C9289o3();

    /* JADX INFO: renamed from: c */
    public final j53 f45704c = new j53(10);

    /* JADX INFO: renamed from: d */
    public final j53 f45705d = new j53(10);

    /* JADX INFO: renamed from: e */
    public final wa2 f45706e = new wa2(16);

    /* JADX INFO: renamed from: h */
    public long f45709h = -9223372036854775807L;

    /* JADX INFO: renamed from: k */
    public df0 f45712k = df0.f45924d;

    /* JADX INFO: renamed from: i */
    public long f45710i = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    public long f45711j = -9223372036854775807L;

    public C8881d4(C9251n2 c9251n2, C9364q3 c9364q3, C9401r3 c9401r3, C9400r2 c9400r2) {
        this.f45714m = c9251n2;
        this.f45702a = c9364q3;
        this.f45707f = c9401r3;
        this.f45708g = c9400r2;
    }

    /* JADX INFO: renamed from: h */
    public static Object m48043h(j53 j53Var) {
        g64.m49630a(j53Var.m51109c() > 0);
        while (j53Var.m51109c() > 1) {
            j53Var.m51110d();
        }
        Object objM51110d = j53Var.m51110d();
        objM51110d.getClass();
        return objM51110d;
    }

    /* JADX INFO: renamed from: a */
    public final void m48044a() {
        this.f45706e.m57316e();
        this.f45709h = -9223372036854775807L;
        this.f45710i = -9223372036854775807L;
        this.f45711j = -9223372036854775807L;
        j53 j53Var = this.f45705d;
        if (j53Var.m51109c() > 0) {
            this.f45713l = ((Long) m48043h(j53Var)).longValue();
        }
        j53 j53Var2 = this.f45704c;
        if (j53Var2.m51109c() > 0) {
            j53Var2.m51107a(0L, (df0) m48043h(j53Var2));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m48045b(long j10, long j11) throws lj5 {
        while (true) {
            wa2 wa2Var = this.f45706e;
            if (wa2Var.m57315d()) {
                return;
            }
            j53 j53Var = this.f45705d;
            long jM57314c = wa2Var.m57314c();
            Long l10 = (Long) j53Var.m51111e(jM57314c);
            if (l10 != null && l10.longValue() != this.f45713l) {
                this.f45713l = l10.longValue();
                this.f45702a.m54539b(2);
            }
            C9400r2 c9400r2 = this.f45708g;
            c9400r2.m54925b(1000 * jM57314c);
            C9364q3 c9364q3 = this.f45702a;
            long j12 = this.f45713l;
            C9289o3 c9289o3 = this.f45703b;
            int iM54550m = c9364q3.m54550m(jM57314c, j10, j11, j12, false, false, c9400r2.m54926c(), c9400r2.m54927d(), c9289o3);
            if (iM54550m != 5 && iM54550m != 4) {
                this.f45707f.m54939a(jM57314c, c9289o3.m53715a());
            }
            if (iM54550m == 0 || iM54550m == 1) {
                this.f45710i = jM57314c;
                long jM57313b = wa2Var.m57313b();
                df0 df0Var = (df0) this.f45704c.m51111e(jM57313b);
                if (df0Var != null && !df0Var.equals(df0.f45924d) && !df0Var.equals(this.f45712k)) {
                    this.f45712k = df0Var;
                    this.f45714m.m53246a(df0Var);
                }
                this.f45714m.m53247b(iM54550m == 0 ? System.nanoTime() : c9289o3.m53716b(), jM57313b, c9364q3.m54544g());
            } else if (iM54550m == 2 || iM54550m == 3) {
                this.f45710i = jM57314c;
                wa2Var.m57313b();
                final C9251n2 c9251n2 = this.f45714m;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.l2
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c9251n2.f53091b.m53707b().zzc();
                    }
                };
                C9288o2 c9288o2 = c9251n2.f53091b;
                c9288o2.m53708c().execute(runnable);
                ((InterfaceC9514u4) c9288o2.m53711f().remove()).mo47565p();
            } else if (iM54550m != 4) {
                return;
            } else {
                this.f45710i = jM57314c;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m48046c(int i10, int i11) {
        long j10 = this.f45709h;
        this.f45704c.m51107a(j10 == -9223372036854775807L ? 0L : j10 + 1, new df0(i10, i11, 1.0f));
    }

    /* JADX INFO: renamed from: d */
    public final void m48047d(int i10, long j10) {
        if (this.f45706e.m57315d()) {
            this.f45702a.m54539b(i10);
            this.f45713l = j10;
        } else {
            j53 j53Var = this.f45705d;
            long j11 = this.f45709h;
            j53Var.m51107a(j11 == -9223372036854775807L ? -4611686018427387904L : j11 + 1, Long.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m48048e(long j10) {
        this.f45706e.m57312a(j10);
        this.f45709h = j10;
        this.f45711j = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: f */
    public final void m48049f() {
        long j10 = this.f45709h;
        if (j10 == -9223372036854775807L) {
            j10 = Long.MIN_VALUE;
            this.f45709h = Long.MIN_VALUE;
            this.f45710i = Long.MIN_VALUE;
        }
        this.f45711j = j10;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m48050g() {
        long j10 = this.f45711j;
        return j10 != -9223372036854775807L && this.f45710i == j10;
    }
}

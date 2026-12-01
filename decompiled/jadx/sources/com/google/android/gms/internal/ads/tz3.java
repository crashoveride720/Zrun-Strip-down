package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class tz3 implements mz3 {

    /* JADX INFO: renamed from: a */
    public final Context f57470a;

    /* JADX INFO: renamed from: b */
    public final lh5 f57471b;

    /* JADX INFO: renamed from: c */
    public final h04 f57472c;

    /* JADX INFO: renamed from: d */
    public final a34 f57473d;

    /* JADX INFO: renamed from: e */
    public final ExecutorService f57474e;

    /* JADX INFO: renamed from: f */
    public final fy3 f57475f;

    /* JADX INFO: renamed from: g */
    public final tj3 f57476g;

    public tz3(Context context, lh5 lh5Var, h04 h04Var, a34 a34Var, ExecutorService executorService, fy3 fy3Var, tj3 tj3Var) {
        this.f57470a = context;
        this.f57471b = lh5Var;
        this.f57472c = h04Var;
        this.f57473d = a34Var;
        this.f57474e = executorService;
        this.f57475f = fy3Var;
        this.f57476g = tj3Var;
    }

    /* JADX INFO: renamed from: e */
    public static cs3 m56381e(int i10) {
        bs3 bs3VarM47917i0 = cs3.m47917i0();
        bs3VarM47917i0.m47266D(i10);
        return (cs3) bs3VarM47917i0.m48133v();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int m56382a(EnumC9392qv enumC9392qv) {
        if (tk3.m56165a(enumC9392qv)) {
            return 0;
        }
        this.f57473d.m46007c(15204, enumC9392qv.name());
        throw new nz3(null);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC16850n m56383b(Integer num) {
        return this.f57472c.mo50140p();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ cs3 m56384c(es3 es3Var) {
        String strM46646f0 = es3Var.m48840f0().m46646f0();
        String strM46647g0 = es3Var.m48840f0().m46647g0();
        y24 y24VarM46005a = this.f57473d.m46005a(15203);
        try {
            y24VarM46005a.m58087a();
            zzgbm zzgbmVarM48756a = ek3.m48756a(this.f57470a, 1, (EnumC9392qv) this.f57471b.m52294p(), strM46646f0, strM46647g0, "1", this.f57476g);
            y24VarM46005a.m58089c();
            int i10 = 2;
            if (zzgbmVarM48756a.zzc == 2) {
                this.f57473d.m46006b(15208);
                return m56381e(4);
            }
            byte[] bArr = zzgbmVarM48756a.zzb;
            if (bArr == null || bArr.length == 0) {
                this.f57473d.m46006b(5010);
                return m56381e(8);
            }
            try {
                C9466sv c9466svM55862j0 = C9466sv.m55862j0(bArr, t85.m56048c());
                if (c9466svM55862j0.m55864f0().m46646f0().isEmpty() || c9466svM55862j0.m55864f0().m46647g0().isEmpty() || c9466svM55862j0.m55866h0().m47695e().length == 0) {
                    this.f57473d.m46006b(15207);
                } else {
                    if (es3Var.equals(es3.m48838m0()) || !TextUtils.equals(es3Var.m48840f0().m46646f0(), c9466svM55862j0.m55864f0().m46646f0()) || !TextUtils.equals(es3Var.m48840f0().m46647g0(), c9466svM55862j0.m55864f0().m46647g0())) {
                        int i11 = zzgbmVarM48756a.zzc;
                        if (i11 == 4) {
                            if (!this.f57475f.m49497a(c9466svM55862j0.m55865g0().m47695e())) {
                                this.f57473d.m46006b(15206);
                                return m56381e(12);
                            }
                            i11 = 4;
                        }
                        bs3 bs3VarM47917i0 = cs3.m47917i0();
                        if (i11 == 2) {
                            i10 = 4;
                        } else if (i11 != 3) {
                            if (i11 != 4) {
                                i10 = i11 != 6 ? 1 : 5;
                            } else {
                                i10 = 3;
                            }
                        }
                        bs3VarM47917i0.m47266D(i10);
                        ds3 ds3VarM48837l0 = es3.m48837l0();
                        ds3VarM48837l0.m48346A(c9466svM55862j0.m55864f0());
                        ds3VarM48837l0.m48348C((EnumC9392qv) this.f57471b.m52294p());
                        bs3VarM47917i0.m47263A((es3) ds3VarM48837l0.m48133v());
                        bs3VarM47917i0.m47265C(c9466svM55862j0.m55865g0());
                        bs3VarM47917i0.m47264B(c9466svM55862j0.m55866h0());
                        return (cs3) bs3VarM47917i0.m48133v();
                    }
                    this.f57473d.m46006b(15209);
                }
                return m56381e(11);
            } catch (ca5 e10) {
                this.f57473d.m46008d(15205, e10);
                return m56381e(9);
            } catch (NullPointerException unused) {
                this.f57473d.m46006b(15210);
                return m56381e(10);
            }
        } catch (Throwable th2) {
            try {
                y24VarM46005a.m58088b(th2);
                throw th2;
            } catch (Throwable th3) {
                y24VarM46005a.m58089c();
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.mz3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo47456k() {
        final lh5 lh5Var = this.f57471b;
        Objects.requireNonNull(lh5Var);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.oz3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return lh5Var.m52294p();
            }
        };
        ExecutorService executorService = this.f57474e;
        ze4 ze4Var = (ze4) jf4.m51324g((ze4) jf4.m51328k((ze4) jf4.m51327j((ze4) jf4.m51328k(ze4.m58686C(jf4.m51321d(callable, executorService)), new x54() { // from class: com.google.android.gms.internal.ads.sz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                this.f56714a.m56382a((EnumC9392qv) obj);
                return new Integer(0);
            }
        }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.pz3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f54715a.m56383b((Integer) obj);
            }
        }, ag4.m46226a()), new x54() { // from class: com.google.android.gms.internal.ads.qz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f55267a.m56384c((es3) obj);
            }
        }, executorService), nz3.class, new x54() { // from class: com.google.android.gms.internal.ads.rz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return tz3.m56381e(5);
            }
        }, ag4.m46226a());
        this.f57473d.m46009e(15202, ze4Var);
        return ze4Var;
    }
}

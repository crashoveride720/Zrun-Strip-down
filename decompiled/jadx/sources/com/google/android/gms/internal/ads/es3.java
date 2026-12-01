package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class es3 extends l95 implements sa5 {
    private static final es3 zzf;
    private int zza;
    private Object zzc;
    private int zzd;
    private int zzb = 0;
    private t95 zze = l95.m52186t();

    static {
        es3 es3Var = new es3();
        zzf = es3Var;
        l95.m52178V(es3.class, es3Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static es3 m48835j0(c85 c85Var) throws ca5 {
        return (es3) l95.m52170A(zzf, c85Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static es3 m48836k0(byte[] bArr, t85 t85Var) throws ca5 {
        return (es3) l95.m52173D(zzf, bArr, t85Var);
    }

    /* JADX INFO: renamed from: l0 */
    public static ds3 m48837l0() {
        return (ds3) zzf.m52201O();
    }

    /* JADX INFO: renamed from: m0 */
    public static es3 m48838m0() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003᠌\u0000\u0004'", new Object[]{"zzc", "zzb", "zza", C8797aw.class, C9690yv.class, "zzd", EnumC9392qv.m54861b(), "zze"});
        }
        if (iOrdinal == 3) {
            return new es3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ds3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final C8797aw m48840f0() {
        return this.zzb == 1 ? (C8797aw) this.zzc : C8797aw.m46644n0();
    }

    /* JADX INFO: renamed from: g0 */
    public final C9690yv m48841g0() {
        return this.zzb == 2 ? (C9690yv) this.zzc : C9690yv.m58371i0();
    }

    /* JADX INFO: renamed from: h0 */
    public final EnumC9392qv m48842h0() {
        EnumC9392qv enumC9392qvM54860a = EnumC9392qv.m54860a(this.zzd);
        return enumC9392qvM54860a == null ? EnumC9392qv.UNSUPPORTED : enumC9392qvM54860a;
    }

    /* JADX INFO: renamed from: i0 */
    public final List m48843i0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m48844n0(C8797aw c8797aw) {
        Objects.requireNonNull(c8797aw);
        this.zzc = c8797aw;
        this.zzb = 1;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m48845o0(C9690yv c9690yv) {
        Objects.requireNonNull(c9690yv);
        this.zzc = c9690yv;
        this.zzb = 2;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m48846p0(EnumC9392qv enumC9392qv) {
        this.zzd = enumC9392qv.mo46754k();
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m48847q0(Iterable iterable) {
        t95 t95Var = this.zze;
        if (!t95Var.mo53306k()) {
            this.zze = l95.m52187u(t95Var);
        }
        k75.m51684n(iterable, this.zze);
    }
}

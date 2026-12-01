package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ug4 extends l95 implements sa5 {
    private static final ug4 zzd;
    private int zza;
    private long zzb;
    private int zzc;

    static {
        ug4 ug4Var = new ug4();
        zzd = ug4Var;
        l95.m52178V(ug4.class, ug4Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static tg4 m56592f0() {
        return (tg4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", rg4.f55618a});
        }
        if (iOrdinal == 3) {
            return new ug4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new tg4(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m56594g0(long j10) {
        this.zza |= 1;
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m56595i0(int i10) {
        this.zzc = i10 - 1;
        this.zza |= 2;
    }
}

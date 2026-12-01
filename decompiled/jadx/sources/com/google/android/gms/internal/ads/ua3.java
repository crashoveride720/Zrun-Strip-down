package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ua3 extends l95 implements sa5 {
    private static final ua3 zzc;
    private int zza;
    private long zzb;

    static {
        ua3 ua3Var = new ua3();
        zzc = ua3Var;
        l95.m52178V(ua3.class, ua3Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static ta3 m56450f0() {
        return (ta3) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0002", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new ua3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ta3(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m56452g0(long j10) {
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m56453i0(int i10) {
        this.zza = i10 - 2;
    }
}

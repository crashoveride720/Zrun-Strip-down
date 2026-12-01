package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class f00 extends l95<f00, a00> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final f00 zzf;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        f00 f00Var = new f00();
        zzf = f00Var;
        l95.m52178V(f00.class, f00Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static a00 m49000g0() {
        return (a00) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzc", "zzd", d00.m47997b(), "zze", b00.m46752b()});
        }
        if (iOrdinal == 3) {
            return new f00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new a00(bArr);
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final void m49004i0(b00 b00Var) {
        this.zze = b00Var.mo46754k();
        this.zzc |= 2;
    }

    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final void m49003h0(d00 d00Var) {
        this.zzd = d00Var.mo46754k();
        this.zzc |= 1;
    }
}

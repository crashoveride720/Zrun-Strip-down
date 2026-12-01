package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class r20 extends l95<r20, q20> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final r20 zzv;
    private int zzi;
    private x00 zzk;
    private int zzl;
    private z00 zzm;
    private int zzn;
    private String zzj = "";
    private int zzo = 1000;
    private int zzp = 1000;
    private int zzu = 1000;

    static {
        r20 r20Var = new r20();
        zzv = r20Var;
        l95.m52178V(r20.class, r20Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static r20 m54929f0() {
        return zzv;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzv, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", w20.m57233b(), "zzp", w20.m57233b(), "zzu", w20.m57233b()});
        }
        if (iOrdinal == 3) {
            return new r20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new q20(bArr);
    }

    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final void m54931g0(String str) {
        Objects.requireNonNull(str);
        this.zzi |= 1;
        this.zzj = str;
    }

    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final void m54932h0(z00 z00Var) {
        Objects.requireNonNull(z00Var);
        this.zzm = z00Var;
        this.zzi |= 8;
    }
}

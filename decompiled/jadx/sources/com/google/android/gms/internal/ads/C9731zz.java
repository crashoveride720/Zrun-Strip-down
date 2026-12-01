package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9731zz extends l95<C9731zz, C9694yz> implements sa5 {
    private static final C9731zz zzB;
    public static final int zza = 7;
    public static final int zzb = 8;
    public static final int zzc = 9;
    public static final int zzd = 10;
    public static final int zze = 11;
    public static final int zzf = 12;
    public static final int zzg = 13;
    public static final int zzh = 14;
    public static final int zzi = 15;
    public static final int zzj = 16;
    public static final int zzk = 17;
    private int zzl;
    private int zzm;
    private l20 zzo;
    private n20 zzp;
    private p20 zzv;
    private p00 zzw;
    private h00 zzx;
    private d30 zzy;
    private f30 zzz;
    private int zzn = 1000;
    private w95<j20> zzu = l95.m52190x();
    private w95<b10> zzA = l95.m52190x();

    static {
        C9731zz c9731zz = new C9731zz();
        zzB = c9731zz;
        l95.m52178V(C9731zz.class, c9731zz);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9731zz m58845f0() {
        return zzB;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzB, "\u0004\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzl", "zzm", EnumC9620wz.m57648b(), "zzn", w20.m57233b(), "zzo", "zzp", "zzu", j20.class, "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", b10.class});
        }
        if (iOrdinal == 3) {
            return new C9731zz();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9694yz(bArr);
    }

    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final void m58847g0(EnumC9620wz enumC9620wz) {
        this.zzm = enumC9620wz.mo46754k();
        this.zzl |= 1;
    }

    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final void m58848h0(n20 n20Var) {
        Objects.requireNonNull(n20Var);
        this.zzp = n20Var;
        this.zzl |= 8;
    }

    /* JADX INFO: renamed from: l0 */
    public n20 m58851l0() {
        n20 n20Var = this.zzp;
        return n20Var == null ? n20.m53248f0() : n20Var;
    }
}

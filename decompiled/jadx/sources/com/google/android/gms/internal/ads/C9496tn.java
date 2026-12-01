package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tn */
/* JADX INFO: loaded from: classes4.dex */
public final class C9496tn extends l95 implements sa5 {
    private static final C9496tn zzj;
    private int zza;
    private int zzb;
    private boolean zze;
    private C9235mo zzg;
    private C9459so zzh;
    private boolean zzi;
    private boolean zzc = true;
    private String zzd = "unknown_host";
    private boolean zzf = true;

    static {
        C9496tn c9496tn = new C9496tn();
        zzj = c9496tn;
        l95.m52178V(C9496tn.class, c9496tn);
    }

    /* JADX INFO: renamed from: j0 */
    public static C9458sn m56193j0() {
        return (C9458sn) zzj.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဇ\u0007", new Object[]{"zza", "zzb", C9608wn.f59176a, "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new C9496tn();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9458sn(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m56195f0() {
        return this.zzd;
    }

    @Deprecated
    /* JADX INFO: renamed from: g0 */
    public final boolean m56196g0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: h0 */
    public final C9235mo m56197h0() {
        C9235mo c9235mo = this.zzg;
        return c9235mo == null ? C9235mo.m53035i0() : c9235mo;
    }

    /* JADX INFO: renamed from: i0 */
    public final C9459so m56198i0() {
        C9459so c9459so = this.zzh;
        return c9459so == null ? C9459so.m55752f0() : c9459so;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m56199k0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m56200l0(boolean z10) {
        this.zza |= 8;
        this.zze = z10;
    }
}

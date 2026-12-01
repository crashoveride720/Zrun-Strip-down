package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ax4 extends l95 implements sa5 {
    private static final ax4 zzd;
    private String zza = "";
    private c85 zzb = c85.f45180b;
    private int zzc;

    static {
        ax4 ax4Var = new ax4();
        zzd = ax4Var;
        l95.m52178V(ax4.class, ax4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static zw4 m46680h0() {
        return (zw4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: i0 */
    public static ax4 m46681i0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new ax4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m46683f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m46684g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m46685j0(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m46686k0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzb = c85Var;
    }

    /* JADX INFO: renamed from: m0 */
    public final int m46687m0() {
        int i10 = this.zzc;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 == 2) {
                i11 = 4;
            } else if (i10 != 3) {
                i11 = i10 != 4 ? 0 : 6;
            } else {
                i11 = 5;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m46688n0(int i10) {
        this.zzc = i10 - 2;
    }
}

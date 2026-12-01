package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ov */
/* JADX INFO: loaded from: classes4.dex */
public final class C9317ov extends l95 implements sa5 {
    private static final C9317ov zzd;
    private int zza;
    private w95 zzb = l95.m52190x();
    private C9020gv zzc;

    static {
        C9317ov c9317ov = new C9317ov();
        zzd = c9317ov;
        l95.m52178V(C9317ov.class, c9317ov);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9280nv m54021f0() {
        return (C9280nv) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", C9242mv.class, "zzc"});
        }
        if (iOrdinal == 3) {
            return new C9317ov();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9280nv(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m54023g0(C9242mv c9242mv) {
        Objects.requireNonNull(c9242mv);
        w95 w95Var = this.zzb;
        if (!w95Var.mo53306k()) {
            this.zzb = l95.m52191y(w95Var);
        }
        this.zzb.add(c9242mv);
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m54024h0(C9020gv c9020gv) {
        Objects.requireNonNull(c9020gv);
        this.zzc = c9020gv;
        this.zza |= 1;
    }
}

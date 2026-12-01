package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9424rq extends l95 implements sa5 {
    private static final C9424rq zzf;
    private int zza;
    private w95 zzb = l95.m52190x();
    private c85 zzc = c85.f45180b;
    private int zzd = 1;
    private int zze = 1;

    static {
        C9424rq c9424rq = new C9424rq();
        zzf = c9424rq;
        l95.m52178V(C9424rq.class, c9424rq);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9387qq m55223f0() {
        return (C9387qq) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zza", "zzb", "zzc", "zzd", C9125jq.f50935a, "zze", C8939eq.f47071a});
        }
        if (iOrdinal == 3) {
            return new C9424rq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9387qq(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m55225g0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        w95 w95Var = this.zzb;
        if (!w95Var.mo53306k()) {
            this.zzb = l95.m52191y(w95Var);
        }
        this.zzb.add(c85Var);
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m55226h0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 1;
        this.zzc = c85Var;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m55227j0(int i10) {
        this.zzd = 4;
        this.zza |= 2;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m55228k0(int i10) {
        this.zze = i10 - 1;
        this.zza |= 4;
    }
}

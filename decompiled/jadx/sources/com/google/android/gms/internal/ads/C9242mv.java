package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9242mv extends l95 implements sa5 {
    private static final C9242mv zzc;
    private int zza;
    private C9570vn zzb;

    static {
        C9242mv c9242mv = new C9242mv();
        zzc = c9242mv;
        l95.m52178V(C9242mv.class, c9242mv);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9205lv m53151f0() {
        return (C9205lv) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new C9242mv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9205lv(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m53153g0(C9570vn c9570vn) {
        Objects.requireNonNull(c9570vn);
        this.zzb = c9570vn;
        this.zza |= 1;
    }
}

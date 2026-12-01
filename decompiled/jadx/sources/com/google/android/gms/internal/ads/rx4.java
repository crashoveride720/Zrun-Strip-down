package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rx4 extends l95 implements sa5 {
    private static final rx4 zzb;
    private String zza = "";

    static {
        rx4 rx4Var = new rx4();
        zzb = rx4Var;
        l95.m52178V(rx4.class, rx4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static rx4 m55335g0(c85 c85Var, t85 t85Var) throws ca5 {
        return (rx4) l95.m52171B(zzb, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static qx4 m55336h0() {
        return (qx4) zzb.m52201O();
    }

    /* JADX INFO: renamed from: i0 */
    public static rx4 m55337i0() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new rx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qx4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m55339f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m55340j0(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }
}

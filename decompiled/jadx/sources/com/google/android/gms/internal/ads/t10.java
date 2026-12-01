package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class t10 extends l95<t10, m10> implements sa5 {
    public static final int zza = 1;
    private static final t10 zzc;
    private w95<l10> zzb = l95.m52190x();

    static {
        t10 t10Var = new t10();
        zzc = t10Var;
        l95.m52178V(t10.class, t10Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static m10 m55934i0() {
        return (m10) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", l10.class});
        }
        if (iOrdinal == 3) {
            return new t10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new m10(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m55935g0() {
        w95<l10> w95Var = this.zzb;
        if (w95Var.mo53306k()) {
            return;
        }
        this.zzb = l95.m52191y(w95Var);
    }

    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final void m55937j0(l10 l10Var) {
        Objects.requireNonNull(l10Var);
        m55935g0();
        this.zzb.add(l10Var);
    }
}

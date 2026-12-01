package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class dn3 extends l95 implements sa5 {
    private static final dn3 zzb;
    private ma5 zza = ma5.m52754a();

    static {
        dn3 dn3Var = new dn3();
        zzb = dn3Var;
        l95.m52178V(dn3.class, dn3Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static dn3 m48285h0(InputStream inputStream) throws IOException {
        return (dn3) l95.m52174E(zzb, inputStream);
    }

    /* JADX INFO: renamed from: i0 */
    public static dn3 m48286i0() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zza", la5.m52224a(fc5.f47469k, "", fc5.f47471m, an3.m46351x0())});
        }
        if (iOrdinal == 3) {
            return new dn3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new cn3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m48288f0() {
        return this.zza.size();
    }

    /* JADX INFO: renamed from: g0 */
    public final Map m48289g0() {
        return Collections.unmodifiableMap(this.zza);
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ Map m48290j0() {
        if (!this.zza.m52759f()) {
            this.zza = this.zza.m52757c();
        }
        return this.zza;
    }
}

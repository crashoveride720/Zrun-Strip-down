package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jx4 extends l95 implements sa5 {
    private static final jx4 zzc;
    private int zza;
    private w95 zzb = l95.m52190x();

    static {
        jx4 jx4Var = new jx4();
        zzc = jx4Var;
        l95.m52178V(jx4.class, jx4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static jx4 m51523i0(byte[] bArr, t85 t85Var) throws ca5 {
        return (jx4) l95.m52173D(zzc, bArr, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static jx4 m51524j0(InputStream inputStream, t85 t85Var) throws IOException {
        return (jx4) l95.m52175F(zzc, inputStream, t85Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static gx4 m51525k0() {
        return (gx4) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", ix4.class});
        }
        if (iOrdinal == 3) {
            return new jx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new gx4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m51527f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: g0 */
    public final List m51528g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: h0 */
    public final int m51529h0() {
        return this.zzb.size();
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m51530l0(int i10) {
        this.zza = i10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m51531m0(ix4 ix4Var) {
        Objects.requireNonNull(ix4Var);
        w95 w95Var = this.zzb;
        if (!w95Var.mo53306k()) {
            this.zzb = l95.m52191y(w95Var);
        }
        this.zzb.add(ix4Var);
    }
}

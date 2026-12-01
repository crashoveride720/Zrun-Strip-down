package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class yw4 extends l95 implements sa5 {
    private static final yw4 zzc;
    private int zza;
    private int zzb;

    static {
        yw4 yw4Var = new yw4();
        zzc = yw4Var;
        l95.m52178V(yw4.class, yw4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static xw4 m58418h0() {
        return (xw4) zzc.m52201O();
    }

    /* JADX INFO: renamed from: i0 */
    public static yw4 m58419i0() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new yw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final rw4 m58421f0() {
        rw4 rw4VarM55327a = rw4.m55327a(this.zza);
        return rw4VarM55327a == null ? rw4.UNRECOGNIZED : rw4VarM55327a;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m58422g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m58423j0(rw4 rw4Var) {
        this.zza = rw4Var.mo46754k();
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m58424k0(int i10) {
        this.zzb = i10;
    }
}

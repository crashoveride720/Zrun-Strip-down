package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class jq3 extends l95 implements sa5 {
    private static final jq3 zzf;
    private int zza;
    private float zzc;
    private String zzb = "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1";
    private long zzd = 1000;
    private long zze = 60000;

    static {
        jq3 jq3Var = new jq3();
        zzf = jq3Var;
        l95.m52178V(jq3.class, jq3Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static iq3 m51455j0() {
        return (iq3) zzf.m52201O();
    }

    /* JADX INFO: renamed from: k0 */
    public static jq3 m51456k0() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new jq3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new iq3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m51458f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final float m51459g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final long m51460h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: i0 */
    public final long m51461i0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m51462l0(float f10) {
        this.zza |= 2;
        this.zzc = f10;
    }
}

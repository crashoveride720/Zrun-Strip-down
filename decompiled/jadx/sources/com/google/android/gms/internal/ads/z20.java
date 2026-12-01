package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class z20 extends l95<z20, y20> implements sa5 {
    private static final z20 zzF;
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private f00 zzA;
    private C9731zz zzB;
    private n00 zzC;
    private f20 zzD;
    private t10 zzE;
    private int zzn;
    private int zzo;
    private int zzu;
    private z00 zzw;
    private r20 zzy;
    private v20 zzz;
    private String zzp = "";
    private int zzv = 1000;
    private v95 zzx = l95.m52188v();

    static {
        z20 z20Var = new z20();
        zzF = z20Var;
        l95.m52178V(z20.class, z20Var);
    }

    /* JADX INFO: renamed from: A0 */
    public static y20 m58465A0() {
        return (y20) zzF.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzF, "\u0004\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzn", "zzo", "zzp", "zzu", "zzv", w20.m57233b(), "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE"});
        }
        if (iOrdinal == 3) {
            return new z20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new y20(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public r20 m58467f0() {
        r20 r20Var = this.zzy;
        return r20Var == null ? r20.m54929f0() : r20Var;
    }

    /* JADX INFO: renamed from: h0 */
    public C9731zz m58469h0() {
        C9731zz c9731zz = this.zzB;
        return c9731zz == null ? C9731zz.m58845f0() : c9731zz;
    }

    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final void m58468g0(String str) {
        Objects.requireNonNull(str);
        this.zzn |= 2;
        this.zzp = str;
    }

    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final void m58476p0(n00 n00Var) {
        Objects.requireNonNull(n00Var);
        this.zzC = n00Var;
        this.zzn |= 512;
    }

    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final void m58477q0(f20 f20Var) {
        Objects.requireNonNull(f20Var);
        this.zzD = f20Var;
        this.zzn |= 1024;
    }

    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final void m58470i0(t10 t10Var) {
        Objects.requireNonNull(t10Var);
        this.zzE = t10Var;
        this.zzn |= 2048;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m58481u0() {
        v95 v95Var = this.zzx;
        if (v95Var.mo53306k()) {
            return;
        }
        this.zzx = l95.m52189w(v95Var);
    }

    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final void m58472l0(Iterable<? extends Long> iterable) {
        m58481u0();
        k75.m51684n(iterable, this.zzx);
    }

    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final void m58473m0() {
        this.zzx = l95.m52188v();
    }

    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final void m58474n0(r20 r20Var) {
        Objects.requireNonNull(r20Var);
        this.zzy = r20Var;
        this.zzn |= 32;
    }

    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public final void m58475o0(C9731zz c9731zz) {
        Objects.requireNonNull(c9731zz);
        this.zzB = c9731zz;
        this.zzn |= 256;
    }

    /* JADX INFO: renamed from: z0 */
    public String m58486z0() {
        return this.zzp;
    }
}

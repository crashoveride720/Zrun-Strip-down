package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class n00 extends l95<n00, k00> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final n00 zzv;
    private int zzi;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzp;
    private int zzu;
    private w95<i00> zzj = l95.m52190x();
    private String zzn = "";
    private String zzo = "";

    static {
        n00 n00Var = new n00();
        zzv = n00Var;
        l95.m52178V(n00.class, n00Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static k00 m53205f0() {
        return (k00) zzv.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzv, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzi", "zzj", i00.class, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu"});
        }
        if (iOrdinal == 3) {
            return new n00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new k00(bArr);
    }

    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final void m53215o0(long j10) {
        this.zzi |= 32;
        this.zzp = j10;
    }

    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final void m53216p0(int i10) {
        this.zzi |= 64;
        this.zzu = i10;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m53217r0() {
        w95<i00> w95Var = this.zzj;
        if (w95Var.mo53306k()) {
            return;
        }
        this.zzj = l95.m52191y(w95Var);
    }

    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final void m53207g0(Iterable<? extends i00> iterable) {
        m53217r0();
        k75.m51684n(iterable, this.zzj);
    }

    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final void m53208h0(int i10) {
        this.zzi |= 1;
        this.zzk = i10;
    }

    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final void m53209i0(int i10) {
        this.zzi |= 2;
        this.zzl = i10;
    }

    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final void m53210j0(long j10) {
        this.zzi |= 4;
        this.zzm = j10;
    }

    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final void m53211k0(String str) {
        Objects.requireNonNull(str);
        this.zzi |= 8;
        this.zzn = str;
    }

    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final void m53214n0(String str) {
        Objects.requireNonNull(str);
        this.zzi |= 16;
        this.zzo = str;
    }
}

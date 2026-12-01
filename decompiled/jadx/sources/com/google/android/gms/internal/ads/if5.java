package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class if5 extends l95 implements sa5 {
    private static final if5 zzQ;
    private ef5 zzA;
    private pd5 zzC;
    private gd5 zzE;
    private int zzG;
    private long zzJ;
    private hf5 zzK;
    private ie5 zzL;
    private bf5 zzN;
    private int zza;
    private int zzb;
    private int zzc;
    private ld5 zzg;
    private oe5 zzk;
    private boolean zzl;
    private boolean zzo;
    private boolean zzp;
    private ve5 zzv;
    private boolean zzw;
    private byte zzP = 2;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private w95 zzh = l95.m52190x();
    private w95 zzi = l95.m52190x();
    private String zzj = "";
    private w95 zzm = l95.m52190x();
    private String zzn = "";
    private c85 zzu = c85.f45180b;
    private String zzx = "";
    private w95 zzy = l95.m52190x();
    private w95 zzz = l95.m52190x();
    private w95 zzB = l95.m52190x();
    private String zzD = "";
    private w95 zzF = l95.m52190x();
    private w95 zzH = l95.m52190x();
    private w95 zzI = l95.m52190x();
    private String zzM = "";
    private w95 zzO = l95.m52190x();

    static {
        if5 if5Var = new if5();
        zzQ = if5Var;
        l95.m52178V(if5.class, if5Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static id5 m50708i0() {
        return (id5) zzQ.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzP);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzP = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return l95.m52179X(zzQ, "\u0001$\u0000\u0001\u0001%$\u0000\n\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001d᠌\u0014\u001e\u001b\u001f\u001b ဂ\u0015!ဉ\u0016\"ဉ\u0017#ဈ\u0018$ဉ\u0019%\u001b", new Object[]{"zza", "zzd", "zze", "zzf", "zzh", te5.class, "zzl", "zzm", "zzn", "zzo", "zzp", "zzb", pe5.f54442a, "zzc", hd5.f49219a, "zzg", "zzj", "zzk", "zzu", "zzi", nf5.class, "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", tf5.class, "zzC", "zzD", "zzE", "zzF", td5.class, "zzG", cf5.f45287a, "zzH", ge5.class, "zzI", le5.class, "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", ye5.class});
        }
        if (iOrdinal == 3) {
            return new if5();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new id5(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m50710f0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: g0 */
    public final List m50711g0() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: h0 */
    public final String m50712h0() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m50713j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m50714k0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m50715l0(ld5 ld5Var) {
        Objects.requireNonNull(ld5Var);
        this.zzg = ld5Var;
        this.zza |= 32;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m50716m0(te5 te5Var) {
        Objects.requireNonNull(te5Var);
        w95 w95Var = this.zzh;
        if (!w95Var.mo53306k()) {
            this.zzh = l95.m52191y(w95Var);
        }
        this.zzh.add(te5Var);
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m50717n0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzj = str;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m50718o0() {
        this.zza &= -65;
        this.zzj = zzQ.zzj;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m50719p0(oe5 oe5Var) {
        Objects.requireNonNull(oe5Var);
        this.zzk = oe5Var;
        this.zza |= 128;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m50720q0(ve5 ve5Var) {
        Objects.requireNonNull(ve5Var);
        this.zzv = ve5Var;
        this.zza |= 8192;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m50721r0(Iterable iterable) {
        w95 w95Var = this.zzy;
        if (!w95Var.mo53306k()) {
            this.zzy = l95.m52191y(w95Var);
        }
        k75.m51684n(iterable, this.zzy);
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m50722s0(Iterable iterable) {
        w95 w95Var = this.zzz;
        if (!w95Var.mo53306k()) {
            this.zzz = l95.m52191y(w95Var);
        }
        k75.m51684n(iterable, this.zzz);
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m50723u0(int i10) {
        this.zzb = i10 - 1;
        this.zza |= 1;
    }
}

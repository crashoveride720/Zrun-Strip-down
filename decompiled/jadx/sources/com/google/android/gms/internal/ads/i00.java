package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i00 extends l95<i00, j00> implements sa5 {
    private static final i00 zzG;
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final u95<g20> zzx = new C9064a();
    private int zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private long zzF;
    private int zzn;
    private long zzo;
    private int zzp;
    private long zzu;
    private long zzv;
    private t95 zzw = l95.m52186t();
    private f00 zzy;
    private int zzz;

    /* JADX INFO: renamed from: com.google.android.gms.internal.ads.i00$a */
    public class C9064a implements u95<g20> {
    }

    static {
        i00 i00Var = new i00();
        zzG = i00Var;
        l95.m52178V(i00.class, i00Var);
    }

    /* JADX INFO: renamed from: J0 */
    public static i00 m50512J0(byte[] bArr) throws ca5 {
        return (i00) l95.m52172C(zzG, bArr);
    }

    /* JADX INFO: renamed from: K0 */
    public static j00 m50513K0() {
        return (j00) zzG.m52201O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public void m50525f0(long j10) {
        this.zzn |= 1;
        this.zzo = j10;
    }

    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public final void m50527h0(long j10) {
        this.zzn |= 4;
        this.zzu = j10;
    }

    /* JADX INFO: renamed from: B0 */
    public long m50517B0() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public final void m50537r0(w20 w20Var) {
        this.zzA = w20Var.mo46754k();
        this.zzn |= 64;
    }

    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final void m50538s0(w20 w20Var) {
        this.zzB = w20Var.mo46754k();
        this.zzn |= 128;
    }

    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final void m50539t0(int i10) {
        this.zzn |= 256;
        this.zzC = i10;
    }

    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final void m50540u0(w20 w20Var) {
        this.zzD = w20Var.mo46754k();
        this.zzn |= 512;
    }

    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public final void m50541v0(l00 l00Var) {
        this.zzE = l00Var.mo46754k();
        this.zzn |= 1024;
    }

    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public final void m50542w0(long j10) {
        this.zzn |= 2048;
        this.zzF = j10;
    }

    /* JADX INFO: renamed from: I0 */
    public w20 m50524I0() {
        w20 w20VarM57232a = w20.m57232a(this.zzp);
        return w20VarM57232a == null ? w20.ENUM_FALSE : w20VarM57232a;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzG, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzn", "zzo", "zzp", w20.m57233b(), "zzu", "zzv", "zzw", g20.m49553b(), "zzy", "zzz", w20.m57233b(), "zzA", w20.m57233b(), "zzB", w20.m57233b(), "zzC", "zzD", w20.m57233b(), "zzE", l00.m52108b(), "zzF"});
        }
        if (iOrdinal == 3) {
            return new i00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new j00(bArr);
    }

    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final void m50528i0(long j10) {
        this.zzn |= 8;
        this.zzv = j10;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m50531l0() {
        t95 t95Var = this.zzw;
        if (t95Var.mo53306k()) {
            return;
        }
        this.zzw = l95.m52187u(t95Var);
    }

    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final void m50529j0(Iterable<? extends g20> iterable) {
        m50531l0();
        Iterator<? extends g20> it = iterable.iterator();
        while (it.hasNext()) {
            this.zzw.mo52746B(it.next().mo46754k());
        }
    }

    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public final void m50535p0(f00 f00Var) {
        Objects.requireNonNull(f00Var);
        this.zzy = f00Var;
        this.zzn |= 16;
    }

    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public final void m50536q0(w20 w20Var) {
        this.zzz = w20Var.mo46754k();
        this.zzn |= 32;
    }

    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public final void m50526g0(w20 w20Var) {
        this.zzp = w20Var.mo46754k();
        this.zzn |= 2;
    }
}

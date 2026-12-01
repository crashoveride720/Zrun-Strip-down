package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.component.utils.SystemUtil;
import java.util.Objects;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9572vp extends l95 implements sa5 {
    private static final C9572vp zzbs;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzH;
    private long zzI;
    private long zzJ;
    private long zzL;
    private C9647xp zzO;
    private int zza;
    private C9386qp zzaF;
    private C9311op zzaG;
    private long zzaM;
    private long zzaN;
    private long zzaQ;
    private C8901dp zzaR;
    private C8976fp zzaS;
    private int zzaV;
    private C9460sp zzag;
    private C9535up zzai;
    private int zzat;
    private int zzau;
    private int zzav;
    private int zzaw;
    private C9350pq zzax;
    private int zzb;
    private int zzba;
    private C8828bp zzbb;
    private boolean zzbc;
    private long zzbd;
    private boolean zzbg;
    private long zzbi;
    private C9275nq zzbj;
    private int zzbq;
    private int zzc;
    private int zzd;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;
    private String zze = "";
    private String zzf = "";
    private String zzu = "";
    private String zzE = "";
    private String zzF = "D";
    private String zzG = "";
    private String zzK = "";
    private long zzM = -1;
    private long zzN = -1;
    private long zzP = -1;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private long zzT = -1;
    private long zzU = -1;
    private String zzV = "D";
    private String zzW = "D";
    private long zzX = -1;
    private int zzY = 1000;
    private int zzZ = 1000;
    private long zzaa = -1;
    private long zzab = -1;
    private long zzac = -1;
    private long zzad = -1;
    private long zzae = -1;
    private int zzaf = 1000;
    private w95 zzah = l95.m52190x();
    private long zzaj = -1;
    private long zzak = -1;
    private long zzal = -1;
    private long zzam = -1;
    private long zzan = -1;
    private long zzao = -1;
    private long zzap = -1;
    private long zzaq = -1;
    private String zzar = "D";
    private long zzas = -1;
    private long zzay = -1;
    private int zzaz = 1000;
    private int zzaA = 1000;
    private String zzaB = "D";
    private w95 zzaC = l95.m52190x();
    private int zzaD = 1000;
    private w95 zzaE = l95.m52190x();
    private String zzaH = "";
    private long zzaI = -1;
    private long zzaJ = -1;
    private long zzaK = -1;
    private long zzaL = -1;
    private long zzaO = -1;
    private String zzaP = "";
    private long zzaT = -1;
    private long zzaU = -1;
    private String zzaW = "";
    private String zzaX = "";
    private long zzaY = -1;
    private long zzaZ = -1;
    private String zzbe = "";
    private int zzbf = 2;
    private String zzbh = "";
    private long zzbk = -1;
    private String zzbl = "";
    private t95 zzbm = l95.m52186t();
    private long zzbn = -1;
    private int zzbo = 1000;
    private int zzbp = 1000;
    private String zzbr = "";

    static {
        C9572vp c9572vp = new C9572vp();
        zzbs = c9572vp;
        l95.m52178V(C9572vp.class, c9572vp);
    }

    /* JADX INFO: renamed from: n1 */
    public static C9572vp m57060n1(byte[] bArr, t85 t85Var) throws ca5 {
        return (C9572vp) l95.m52173D(zzbs, bArr, t85Var);
    }

    /* JADX INFO: renamed from: o1 */
    public static C9497to m57061o1() {
        return (C9497to) zzbs.m52201O();
    }

    /* JADX INFO: renamed from: p1 */
    public static C9572vp m57062p1() {
        return zzbs;
    }

    /* JADX INFO: renamed from: A0 */
    public final /* synthetic */ void m57063A0(long j10) {
        this.zzb |= 8192;
        this.zzab = j10;
    }

    /* JADX INFO: renamed from: A1 */
    public final /* synthetic */ void m57064A1(long j10) {
        this.zza |= 65536;
        this.zzy = j10;
    }

    /* JADX INFO: renamed from: B0 */
    public final /* synthetic */ void m57065B0(long j10) {
        this.zzb |= 16384;
        this.zzac = j10;
    }

    /* JADX INFO: renamed from: B1 */
    public final /* synthetic */ void m57066B1(long j10) {
        this.zza |= 524288;
        this.zzB = j10;
    }

    /* JADX INFO: renamed from: C0 */
    public final /* synthetic */ void m57067C0(EnumC9015gq enumC9015gq) {
        this.zzaf = enumC9015gq.mo46754k();
        this.zzb |= 131072;
    }

    /* JADX INFO: renamed from: C1 */
    public final /* synthetic */ void m57068C1(long j10) {
        this.zza |= 1048576;
        this.zzC = j10;
    }

    /* JADX INFO: renamed from: D0 */
    public final /* synthetic */ void m57069D0(C9460sp c9460sp) {
        Objects.requireNonNull(c9460sp);
        this.zzag = c9460sp;
        this.zzb |= RouteGuideParams.EnlargeMapHideType.HIDE_FRONT;
    }

    /* JADX INFO: renamed from: E0 */
    public final /* synthetic */ void m57070E0(C9460sp c9460sp) {
        Objects.requireNonNull(c9460sp);
        w95 w95Var = this.zzah;
        if (!w95Var.mo53306k()) {
            this.zzah = l95.m52191y(w95Var);
        }
        this.zzah.add(c9460sp);
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m57071F0() {
        return (this.zza & 524288) != 0;
    }

    /* JADX INFO: renamed from: G0 */
    public final /* synthetic */ void m57072G0() {
        this.zzah = l95.m52190x();
    }

    /* JADX INFO: renamed from: H0 */
    public final /* synthetic */ void m57073H0(C9535up c9535up) {
        Objects.requireNonNull(c9535up);
        this.zzai = c9535up;
        this.zzb |= 524288;
    }

    /* JADX INFO: renamed from: I0 */
    public final /* synthetic */ void m57074I0(long j10) {
        this.zzb |= 1048576;
        this.zzaj = j10;
    }

    /* JADX INFO: renamed from: J0 */
    public final /* synthetic */ void m57075J0(long j10) {
        this.zzb |= BmLocated.ALIGN_BOTTOM;
        this.zzak = j10;
    }

    /* JADX INFO: renamed from: K0 */
    public final /* synthetic */ void m57076K0(long j10) {
        this.zzb |= BmLocated.ALIGN_LEFT;
        this.zzal = j10;
    }

    /* JADX INFO: renamed from: L0 */
    public final /* synthetic */ void m57077L0(long j10) {
        this.zzb |= BmLocated.ALIGN_RIGHT;
        this.zzam = j10;
    }

    /* JADX INFO: renamed from: M0 */
    public final /* synthetic */ void m57078M0(long j10) {
        this.zzb |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        this.zzan = j10;
    }

    /* JADX INFO: renamed from: N0 */
    public final /* synthetic */ void m57079N0(long j10) {
        this.zzb |= 67108864;
        this.zzap = j10;
    }

    /* JADX INFO: renamed from: O0 */
    public final /* synthetic */ void m57080O0(long j10) {
        this.zzb |= 134217728;
        this.zzaq = j10;
    }

    /* JADX INFO: renamed from: P0 */
    public final /* synthetic */ void m57081P0(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 268435456;
        this.zzar = str;
    }

    /* JADX INFO: renamed from: Q0 */
    public final /* synthetic */ void m57082Q0(EnumC9015gq enumC9015gq) {
        this.zzaz = enumC9015gq.mo46754k();
        this.zzc |= 16;
    }

    /* JADX INFO: renamed from: R0 */
    public final /* synthetic */ void m57083R0(EnumC9015gq enumC9015gq) {
        this.zzaA = enumC9015gq.mo46754k();
        this.zzc |= 32;
    }

    /* JADX INFO: renamed from: S0 */
    public final /* synthetic */ void m57084S0(String str) {
        Objects.requireNonNull(str);
        this.zzc |= 1024;
        this.zzaH = str;
    }

    /* JADX INFO: renamed from: T0 */
    public final /* synthetic */ void m57085T0(long j10) {
        this.zzc |= 2048;
        this.zzaI = j10;
    }

    /* JADX INFO: renamed from: U0 */
    public final /* synthetic */ void m57086U0(long j10) {
        this.zzc |= 4096;
        this.zzaJ = j10;
    }

    /* JADX INFO: renamed from: V0 */
    public final /* synthetic */ void m57087V0(long j10) {
        this.zzc |= 8192;
        this.zzaK = j10;
    }

    /* JADX INFO: renamed from: W0 */
    public final /* synthetic */ void m57088W0(long j10) {
        this.zzc |= 16384;
        this.zzaL = j10;
    }

    /* JADX INFO: renamed from: X0 */
    public final /* synthetic */ void m57089X0(String str) {
        Objects.requireNonNull(str);
        this.zzc |= RouteGuideParams.EnlargeMapHideType.HIDE_FRONT;
        this.zzaP = str;
    }

    /* JADX INFO: renamed from: Y0 */
    public final /* synthetic */ void m57090Y0(C8901dp c8901dp) {
        Objects.requireNonNull(c8901dp);
        this.zzaR = c8901dp;
        this.zzc |= 1048576;
    }

    /* JADX INFO: renamed from: Z0 */
    public final /* synthetic */ void m57091Z0(long j10) {
        this.zzc |= BmLocated.ALIGN_RIGHT;
        this.zzaU = j10;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            r95 r95Var = C9646xo.f59823a;
            r95 r95Var2 = C8977fq.f47682a;
            return l95.m52179X(zzbs, "\u0001r\u0000\u0004\u0001Įr\u0000\u0004\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ`\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈa\u0019ဂe\u001a᠌b\u001bဈ\u0016\u001cဇc\u001dဈ\u0018\u001eဈd\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌AEဉBFဂCGဂ8Hဂ9I᠌DJဂ)Kဈ\u0017L᠌EMဈFN\u001bO᠌GP\u001bQဉHRဈJSဂKTဂLUဂMVဂNWဂOXဂQYဈRZဉT[ဉU\\ဂV]ဂW^᠌X_᠌@`ဉIaဂPbဈYcဈZdဂ[eဂ\\f᠌]gဂShဉ^iဇ_j'kဂil᠌jm᠌kn᠌loဈmÉဉfĭဂgĮဈh", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzbd", "zzC", "zzD", "zzbe", "zzbi", "zzbf", r95Var, "zzE", "zzbg", "zzG", "zzbh", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzah", C9460sp.class, "zzT", "zzU", "zzV", "zzW", "zzY", r95Var2, "zzZ", r95Var2, "zzag", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", r95Var2, "zzai", "zzaj", "zzak", "zzal", "zzam", "zzap", "zzaq", "zzas", "zzat", C8939eq.f47071a, "zzau", C9125jq.f50935a, "zzar", "zzaw", C9534uo.f58025a, "zzax", "zzay", "zzan", "zzao", "zzaz", r95Var2, "zzX", "zzF", "zzaA", r95Var2, "zzaB", "zzaC", C9236mp.class, "zzaD", r95Var2, "zzaE", C9609wo.class, "zzaF", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaO", "zzaP", "zzaR", "zzaS", "zzaT", "zzaU", "zzaV", C9051hp.f49379a, "zzav", C9683yo.f60380a, "zzaG", "zzaN", "zzaW", "zzaX", "zzaY", "zzaZ", "zzba", C9124jp.f50928a, "zzaQ", "zzbb", "zzbc", "zzbm", "zzbn", "zzbo", r95Var2, "zzbp", r95Var2, "zzbq", C9014gp.f48444a, "zzbr", "zzbj", "zzbk", "zzbl"});
        }
        if (iOrdinal == 3) {
            return new C9572vp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9497to(bArr);
    }

    /* JADX INFO: renamed from: a1 */
    public final /* synthetic */ void m57092a1(EnumC9088ip enumC9088ip) {
        this.zzaV = enumC9088ip.mo46754k();
        this.zzc |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
    }

    /* JADX INFO: renamed from: b1 */
    public final /* synthetic */ void m57093b1(long j10) {
        this.zzd |= 32;
        this.zzbi = j10;
    }

    /* JADX INFO: renamed from: c1 */
    public final /* synthetic */ void m57094c1(C9275nq c9275nq) {
        Objects.requireNonNull(c9275nq);
        this.zzbj = c9275nq;
        this.zzd |= 64;
    }

    /* JADX INFO: renamed from: d1 */
    public final /* synthetic */ void m57095d1(EnumC9015gq enumC9015gq) {
        this.zzbo = enumC9015gq.mo46754k();
        this.zzd |= 1024;
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m57096f0(long j10) {
        this.zza |= BmLocated.ALIGN_BOTTOM;
        this.zzD = j10;
    }

    /* JADX INFO: renamed from: f1 */
    public final long m57097f1() {
        return this.zzB;
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m57098g0(String str) {
        Objects.requireNonNull(str);
        this.zza |= BmLocated.ALIGN_LEFT;
        this.zzE = str;
    }

    /* JADX INFO: renamed from: g1 */
    public final boolean m57099g1() {
        return (this.zza & BmLocated.ALIGN_LEFT) != 0;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m57100h0(String str) {
        Objects.requireNonNull(str);
        this.zza |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        this.zzG = str;
    }

    /* JADX INFO: renamed from: h1 */
    public final String m57101h1() {
        return this.zzE;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m57102i0(long j10) {
        this.zza |= SystemUtil.FLAG_MUTABLE;
        this.zzH = j10;
    }

    /* JADX INFO: renamed from: i1 */
    public final boolean m57103i1() {
        return (this.zzb & 1048576) != 0;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m57104j0(long j10) {
        this.zza |= 67108864;
        this.zzI = j10;
    }

    /* JADX INFO: renamed from: j1 */
    public final long m57105j1() {
        return this.zzaj;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m57106k0(long j10) {
        this.zza |= 134217728;
        this.zzJ = j10;
    }

    /* JADX INFO: renamed from: k1 */
    public final long m57107k1() {
        return this.zzan;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m57108l0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 268435456;
        this.zzK = str;
    }

    /* JADX INFO: renamed from: l1 */
    public final boolean m57109l1() {
        return (this.zzd & 64) != 0;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m57110m0(long j10) {
        this.zza |= 536870912;
        this.zzL = j10;
    }

    /* JADX INFO: renamed from: m1 */
    public final C9275nq m57111m1() {
        C9275nq c9275nq = this.zzbj;
        return c9275nq == null ? C9275nq.m53588l0() : c9275nq;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m57112n0(long j10) {
        this.zza |= MemoryConstants.f12967GB;
        this.zzM = j10;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m57113o0(long j10) {
        this.zza |= Integer.MIN_VALUE;
        this.zzN = j10;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m57114p0(long j10) {
        this.zzb |= 2;
        this.zzP = j10;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m57115q0(long j10) {
        this.zzb |= 4;
        this.zzQ = j10;
    }

    /* JADX INFO: renamed from: q1 */
    public final /* synthetic */ void m57116q1(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m57117r0(long j10) {
        this.zzb |= 8;
        this.zzR = j10;
    }

    /* JADX INFO: renamed from: r1 */
    public final /* synthetic */ void m57118r1(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m57119s0(long j10) {
        this.zzb |= 16;
        this.zzS = j10;
    }

    /* JADX INFO: renamed from: s1 */
    public final /* synthetic */ void m57120s1(long j10) {
        this.zza |= 4;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: t0 */
    public final /* synthetic */ void m57121t0(long j10) {
        this.zzb |= 32;
        this.zzT = j10;
    }

    /* JADX INFO: renamed from: t1 */
    public final /* synthetic */ void m57122t1(long j10) {
        this.zza |= 16;
        this.zzi = j10;
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m57123u0(long j10) {
        this.zzb |= 64;
        this.zzU = j10;
    }

    /* JADX INFO: renamed from: u1 */
    public final /* synthetic */ void m57124u1(long j10) {
        this.zza |= 32;
        this.zzj = j10;
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m57125v0(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 128;
        this.zzV = str;
    }

    /* JADX INFO: renamed from: v1 */
    public final /* synthetic */ void m57126v1(long j10) {
        this.zza |= 1024;
        this.zzo = j10;
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m57127w0(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 256;
        this.zzW = str;
    }

    /* JADX INFO: renamed from: w1 */
    public final /* synthetic */ void m57128w1(long j10) {
        this.zza |= 2048;
        this.zzp = j10;
    }

    /* JADX INFO: renamed from: x0 */
    public final /* synthetic */ void m57129x0(EnumC9015gq enumC9015gq) {
        this.zzY = enumC9015gq.mo46754k();
        this.zzb |= 1024;
    }

    /* JADX INFO: renamed from: x1 */
    public final /* synthetic */ void m57130x1(long j10) {
        this.zza |= 8192;
        this.zzv = j10;
    }

    /* JADX INFO: renamed from: y0 */
    public final /* synthetic */ void m57131y0(EnumC9015gq enumC9015gq) {
        this.zzZ = enumC9015gq.mo46754k();
        this.zzb |= 2048;
    }

    /* JADX INFO: renamed from: y1 */
    public final /* synthetic */ void m57132y1(long j10) {
        this.zza |= 16384;
        this.zzw = j10;
    }

    /* JADX INFO: renamed from: z0 */
    public final /* synthetic */ void m57133z0(long j10) {
        this.zzb |= 4096;
        this.zzaa = j10;
    }

    /* JADX INFO: renamed from: z1 */
    public final /* synthetic */ void m57134z1(long j10) {
        this.zza |= 32768;
        this.zzx = j10;
    }
}

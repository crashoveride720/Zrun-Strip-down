package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class qi2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f55004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ c53 f55005b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ z43 f55006c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f55007d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ jd3 f55008e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ l53 f55009f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ si2 f55010g;

    public qi2(si2 si2Var, long j10, c53 c53Var, z43 z43Var, String str, jd3 jd3Var, l53 l53Var) {
        this.f55004a = j10;
        this.f55005b = c53Var;
        this.f55006c = z43Var;
        this.f55007d = str;
        this.f55008e = jd3Var;
        this.f55009f = l53Var;
        Objects.requireNonNull(si2Var);
        this.f55010g = si2Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007a A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0 A[Catch: all -> 0x0080, DONT_GENERATE, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00df A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        int i10;
        int i11;
        zze zzeVarM50707b;
        Integer numValueOf;
        zze zzeVarM57258a;
        int i12;
        zze zzeVar;
        si2 si2Var = this.f55010g;
        long jMo89627a = si2Var.m55710j().mo89627a() - this.f55004a;
        if (!(th2 instanceof TimeoutException)) {
            if (th2 instanceof zh2) {
                i10 = 3;
            } else if (th2 instanceof CancellationException) {
                i11 = 4;
            } else {
                if (!(th2 instanceof a63)) {
                    if (th2 instanceof g72) {
                        i11 = w63.m57258a(th2).zza == 3 ? 1 : 6;
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44172v2)).booleanValue() && (th2 instanceof if2) && (zzeVarM50707b = ((if2) th2).m50707b()) != null) {
                            numValueOf = Integer.valueOf(zzeVarM50707b.zza);
                            i10 = i11;
                        }
                    } else {
                        i10 = 6;
                    }
                    synchronized (si2Var) {
                        try {
                            if (si2Var.m55714n()) {
                                si2Var.m55711k().m56600a(this.f55005b, this.f55006c, i10, th2 instanceof if2 ? (if2) th2 : null, jMo89627a);
                                jMo89627a = jMo89627a;
                            }
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43666S9)).booleanValue()) {
                                nd3 nd3VarM55712l = si2Var.m55712l();
                                jd3 jd3Var = this.f55008e;
                                l53 l53Var = this.f55009f;
                                z43 z43Var = this.f55006c;
                                nd3VarM55712l.m53394a(jd3Var.m51268a(l53Var, z43Var, false, "", "", z43Var.f60767n, null, null), z43Var.f60788x0);
                            }
                            if (si2Var.m55716p()) {
                                return;
                            }
                            LinkedHashMap linkedHashMapM55713m = si2Var.m55713m();
                            z43 z43Var2 = this.f55006c;
                            linkedHashMapM55713m.put(z43Var2, new ri2(this.f55007d, z43Var2.f60752f0, i10, jMo89627a, numValueOf));
                            zzeVarM57258a = w63.m57258a(th2);
                            i12 = zzeVarM57258a.zza;
                            if ((i12 != 3 || i12 == 0) && (zzeVar = zzeVarM57258a.zzd) != null && !zzeVar.zzc.equals("com.google.android.gms.ads")) {
                            }
                            si2Var.m55715o().m51311e(z43Var2, jMo89627a, zzeVarM57258a);
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                i11 = 5;
            }
            numValueOf = null;
            synchronized (si2Var) {
                if (si2Var.m55714n()) {
                    si2Var.m55711k().m56600a(this.f55005b, this.f55006c, i10, th2 instanceof if2 ? (if2) th2 : null, jMo89627a);
                    jMo89627a = jMo89627a;
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43666S9)).booleanValue()) {
                    nd3 nd3VarM55712l2 = si2Var.m55712l();
                    jd3 jd3Var2 = this.f55008e;
                    l53 l53Var2 = this.f55009f;
                    z43 z43Var3 = this.f55006c;
                    nd3VarM55712l2.m53394a(jd3Var2.m51268a(l53Var2, z43Var3, false, "", "", z43Var3.f60767n, null, null), z43Var3.f60788x0);
                }
                if (si2Var.m55716p()) {
                    return;
                }
                LinkedHashMap linkedHashMapM55713m2 = si2Var.m55713m();
                z43 z43Var4 = this.f55006c;
                linkedHashMapM55713m2.put(z43Var4, new ri2(this.f55007d, z43Var4.f60752f0, i10, jMo89627a, numValueOf));
                zzeVarM57258a = w63.m57258a(th2);
                i12 = zzeVarM57258a.zza;
                zzeVarM57258a = i12 != 3 ? w63.m57258a(new if2(13, zzeVarM57258a.zzd)) : w63.m57258a(new if2(13, zzeVarM57258a.zzd));
                si2Var.m55715o().m51311e(z43Var4, jMo89627a, zzeVarM57258a);
            }
        }
        i11 = 2;
        i10 = i11;
        numValueOf = null;
        synchronized (si2Var) {
            if (si2Var.m55714n()) {
                si2Var.m55711k().m56600a(this.f55005b, this.f55006c, i10, th2 instanceof if2 ? (if2) th2 : null, jMo89627a);
                jMo89627a = jMo89627a;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43666S9)).booleanValue()) {
                nd3 nd3VarM55712l3 = si2Var.m55712l();
                jd3 jd3Var3 = this.f55008e;
                l53 l53Var3 = this.f55009f;
                z43 z43Var5 = this.f55006c;
                nd3VarM55712l3.m53394a(jd3Var3.m51268a(l53Var3, z43Var5, false, "", "", z43Var5.f60767n, null, null), z43Var5.f60788x0);
            }
            if (si2Var.m55716p()) {
                return;
            }
            LinkedHashMap linkedHashMapM55713m3 = si2Var.m55713m();
            z43 z43Var6 = this.f55006c;
            linkedHashMapM55713m3.put(z43Var6, new ri2(this.f55007d, z43Var6.f60752f0, i10, jMo89627a, numValueOf));
            zzeVarM57258a = w63.m57258a(th2);
            i12 = zzeVarM57258a.zza;
            if (i12 != 3) {
            }
            si2Var.m55715o().m51311e(z43Var6, jMo89627a, zzeVarM57258a);
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final void mo46077b(Object obj) {
        long j10;
        si2 si2Var = this.f55010g;
        long jMo89627a = si2Var.m55710j().mo89627a() - this.f55004a;
        synchronized (si2Var) {
            try {
                if (si2Var.m55714n()) {
                    j10 = jMo89627a;
                    si2Var.m55711k().m56600a(this.f55005b, this.f55006c, 0, null, j10);
                } else {
                    j10 = jMo89627a;
                }
                if (si2Var.m55716p()) {
                    return;
                }
                z43 z43Var = this.f55006c;
                if (si2Var.m55709i(z43Var)) {
                    ((ri2) si2Var.m55713m().get(z43Var)).f55635d = j10;
                } else {
                    long j11 = j10;
                    j10 = j11;
                    si2Var.m55713m().put(z43Var, new ri2(this.f55007d, z43Var.f60752f0, 0, j11, null));
                }
                si2Var.m55715o().m51310d(z43Var, j10, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

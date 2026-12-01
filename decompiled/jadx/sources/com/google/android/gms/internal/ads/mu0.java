package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;
import se.C18472k;

/* JADX INFO: loaded from: classes4.dex */
public final class mu0 extends mp4 {

    /* JADX INFO: renamed from: e */
    public final Context f52851e;

    /* JADX INFO: renamed from: f */
    public final ux4 f52852f;

    /* JADX INFO: renamed from: g */
    public final ku0 f52853g;

    /* JADX INFO: renamed from: h */
    public final String f52854h;

    /* JADX INFO: renamed from: i */
    public final int f52855i;

    /* JADX INFO: renamed from: j */
    public final boolean f52856j;

    /* JADX INFO: renamed from: k */
    public InputStream f52857k;

    /* JADX INFO: renamed from: l */
    public boolean f52858l;

    /* JADX INFO: renamed from: m */
    public Uri f52859m;

    /* JADX INFO: renamed from: n */
    public volatile zzbic f52860n;

    /* JADX INFO: renamed from: o */
    public boolean f52861o;

    /* JADX INFO: renamed from: p */
    public boolean f52862p;

    /* JADX INFO: renamed from: q */
    public boolean f52863q;

    /* JADX INFO: renamed from: r */
    public boolean f52864r;

    /* JADX INFO: renamed from: s */
    public long f52865s;

    /* JADX INFO: renamed from: t */
    public InterfaceFutureC16850n f52866t;

    /* JADX INFO: renamed from: u */
    public final AtomicLong f52867u;

    public mu0(Context context, ux4 ux4Var, String str, int i10, ni5 ni5Var, ku0 ku0Var) {
        super(false);
        this.f52851e = context;
        this.f52852f = ux4Var;
        this.f52853g = ku0Var;
        this.f52854h = str;
        this.f52855i = i10;
        this.f52861o = false;
        this.f52862p = false;
        this.f52863q = false;
        this.f52864r = false;
        this.f52865s = 0L;
        this.f52867u = new AtomicLong(-1L);
        this.f52866t = null;
        this.f52856j = ((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue();
        mo46822a(ni5Var);
    }

    /* JADX INFO: renamed from: P0 */
    public final long m53135P0() {
        return this.f52865s;
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f52858l) {
            C2923a0.m12816a("Attempt to read closed GcacheDataSource.");
            return 0;
        }
        InputStream inputStream = this.f52857k;
        int iMo46821U0 = inputStream != null ? inputStream.read(bArr, i10, i11) : this.f52852f.mo46821U0(bArr, i10, i11);
        if (this.f52856j && this.f52857k == null) {
            return iMo46821U0;
        }
        m53063f(iMo46821U0);
        return iMo46821U0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws Throwable {
        zzbhz zzbhzVarM58832c;
        Long l10;
        boolean z10;
        boolean z11;
        long jMo89627a;
        StringBuilder sb2;
        if (this.f52858l) {
            C2923a0.m12816a("Attempt to open an already open GcacheDataSource.");
            return 0L;
        }
        boolean z12 = true;
        this.f52858l = true;
        Uri uri = z15Var.f60662a;
        this.f52859m = uri;
        boolean z13 = this.f52856j;
        if (z13 == 0) {
            m53062e(z15Var);
        }
        this.f52860n = zzbic.zza(uri);
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44247z5)).booleanValue();
        zzbic zzbicVar = this.f52860n;
        if (!zBooleanValue) {
            if (zzbicVar != null) {
                this.f52860n.zzh = z15Var.f60666e;
                this.f52860n.zzi = y64.m58145a(this.f52854h);
                this.f52860n.zzj = this.f52855i;
                zzbhzVarM58832c = C19070s.m92448n().m58832c(this.f52860n);
            } else {
                zzbhzVarM58832c = null;
            }
            if (zzbhzVarM58832c != null && zzbhzVarM58832c.zza()) {
                this.f52861o = zzbhzVarM58832c.zzd();
                this.f52863q = zzbhzVarM58832c.zzg();
                this.f52864r = zzbhzVarM58832c.zze();
                this.f52865s = zzbhzVarM58832c.zzf();
                this.f52862p = true;
                if (!m53142o()) {
                    this.f52857k = zzbhzVarM58832c.zzb();
                    if (this.f52856j) {
                        m53062e(z15Var);
                    }
                    return -1L;
                }
            }
        } else if (zzbicVar != null) {
            this.f52860n.zzh = z15Var.f60666e;
            this.f52860n.zzi = y64.m58145a(this.f52854h);
            this.f52860n.zzj = this.f52855i;
            if (this.f52860n.zzg) {
                l10 = (Long) C19327a0.m93451c().m58502d(b40.f43372B5);
            } else {
                l10 = (Long) C19327a0.m93451c().m58502d(b40.f43354A5);
            }
            long jLongValue = l10.longValue();
            long jMo89627a2 = C19070s.m92449o().mo89627a();
            C19070s.m92434D();
            Future futureM53688a = C9284nz.m53688a(this.f52851e, this.f52860n);
            try {
                try {
                    C9321oz c9321oz = (C9321oz) futureM53688a.get(jLongValue, TimeUnit.MILLISECONDS);
                    try {
                        this.f52861o = c9321oz.m54050c();
                        this.f52863q = c9321oz.m54051d();
                        this.f52864r = c9321oz.m54053f();
                        this.f52865s = c9321oz.m54052e();
                        if (!m53142o()) {
                            this.f52857k = c9321oz.m54049b();
                            if (z13 != 0) {
                                m53062e(z15Var);
                            }
                            long jMo89627a3 = C19070s.m92449o().mo89627a() - jMo89627a2;
                            this.f52853g.mo51957a(true, jMo89627a3);
                            this.f52862p = true;
                            StringBuilder sb3 = new StringBuilder(String.valueOf(jMo89627a3).length() + 24);
                            sb3.append("Cache connection took ");
                            sb3.append(jMo89627a3);
                            sb3.append("ms");
                            C21183m1.m98902k(sb3.toString());
                            return -1L;
                        }
                        long jMo89627a4 = C19070s.m92449o().mo89627a() - jMo89627a2;
                        this.f52853g.mo51957a(true, jMo89627a4);
                        this.f52862p = true;
                        sb2 = new StringBuilder(String.valueOf(jMo89627a4).length() + 24);
                        sb2.append("Cache connection took ");
                        sb2.append(jMo89627a4);
                    } catch (InterruptedException unused) {
                        z11 = true;
                        futureM53688a.cancel(true);
                        Thread.currentThread().interrupt();
                        jMo89627a = C19070s.m92449o().mo89627a() - jMo89627a2;
                        this.f52853g.mo51957a(z11, jMo89627a);
                        this.f52862p = z11;
                        int length = String.valueOf(jMo89627a).length() + 24;
                        sb2 = new StringBuilder(length);
                        z13 = length;
                        sb2.append("Cache connection took ");
                        sb2.append(jMo89627a);
                    } catch (ExecutionException | TimeoutException unused2) {
                        z10 = true;
                        futureM53688a.cancel(true);
                        jMo89627a = C19070s.m92449o().mo89627a() - jMo89627a2;
                        this.f52853g.mo51957a(z10, jMo89627a);
                        this.f52862p = z10;
                        int length2 = String.valueOf(jMo89627a).length() + 24;
                        sb2 = new StringBuilder(length2);
                        z13 = length2;
                        sb2.append("Cache connection took ");
                        sb2.append(jMo89627a);
                    } catch (Throwable th2) {
                        th = th2;
                        long jMo89627a5 = C19070s.m92449o().mo89627a() - jMo89627a2;
                        this.f52853g.mo51957a(z12, jMo89627a5);
                        this.f52862p = z12;
                        StringBuilder sb4 = new StringBuilder(String.valueOf(jMo89627a5).length() + 24);
                        sb4.append("Cache connection took ");
                        sb4.append(jMo89627a5);
                        sb4.append("ms");
                        C21183m1.m98902k(sb4.toString());
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z12 = z13;
                }
            } catch (InterruptedException unused3) {
                z11 = false;
            } catch (ExecutionException | TimeoutException unused4) {
                z10 = false;
            } catch (Throwable th4) {
                th = th4;
                z12 = false;
            }
            sb2.append("ms");
            C21183m1.m98902k(sb2.toString());
        }
        this.f52862p = false;
        if (this.f52860n != null) {
            x05 x05VarM58464b = z15Var.m58464b();
            x05VarM58464b.m57670a(Uri.parse(this.f52860n.zza));
            z15Var = x05VarM58464b.m57674e();
        }
        return this.f52852f.mo46823b(z15Var);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m53136h() {
        return this.f52861o;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m53137i() {
        return this.f52862p;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws IOException {
        if (!this.f52858l) {
            C2923a0.m12816a("Attempt to close an already closed GcacheDataSource.");
            return;
        }
        this.f52858l = false;
        this.f52859m = null;
        boolean z10 = (this.f52856j && this.f52857k == null) ? false : true;
        InputStream inputStream = this.f52857k;
        if (inputStream != null) {
            C18472k.m89649a(inputStream);
            this.f52857k = null;
        } else {
            this.f52852f.mo46826j();
        }
        if (z10) {
            m53064g();
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m53138k() {
        return this.f52863q;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m53139l() {
        return this.f52864r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final long m53140m() {
        if (this.f52860n != null) {
            AtomicLong atomicLong = this.f52867u;
            if (atomicLong.get() != -1) {
                return atomicLong.get();
            }
            synchronized (this) {
                try {
                    if (this.f52866t == null) {
                        this.f52866t = kq0.f51517a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.lu0
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.f52210a.m53141n();
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f52866t.isDone()) {
                try {
                    this.f52867u.compareAndSet(-1L, ((Long) this.f52866t.get()).longValue());
                    return this.f52867u.get();
                } catch (InterruptedException | ExecutionException unused) {
                }
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Long m53141n() {
        return Long.valueOf(C19070s.m92448n().m58833d(this.f52860n));
    }

    /* JADX INFO: renamed from: o */
    public final boolean m53142o() {
        if (!this.f52856j) {
            return false;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43390C5)).booleanValue() || this.f52863q) {
            return ((Boolean) C19327a0.m93451c().m58502d(b40.f43407D5)).booleanValue() && !this.f52864r;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f52859m;
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p657ud.C19070s;
import p680vd.C19327a0;
import se.C18472k;

/* JADX INFO: loaded from: classes4.dex */
public final class dt0 implements ux4 {

    /* JADX INFO: renamed from: a */
    public final Context f46155a;

    /* JADX INFO: renamed from: b */
    public final ux4 f46156b;

    /* JADX INFO: renamed from: c */
    public final String f46157c;

    /* JADX INFO: renamed from: d */
    public final int f46158d;

    /* JADX INFO: renamed from: e */
    public final boolean f46159e;

    /* JADX INFO: renamed from: f */
    public InputStream f46160f;

    /* JADX INFO: renamed from: g */
    public boolean f46161g;

    /* JADX INFO: renamed from: h */
    public Uri f46162h;

    /* JADX INFO: renamed from: i */
    public volatile zzbic f46163i;

    /* JADX INFO: renamed from: j */
    public boolean f46164j = false;

    /* JADX INFO: renamed from: k */
    public boolean f46165k = false;

    /* JADX INFO: renamed from: l */
    public z15 f46166l;

    public dt0(Context context, ux4 ux4Var, String str, int i10, ni5 ni5Var, ct0 ct0Var) {
        this.f46155a = context;
        this.f46156b = ux4Var;
        this.f46157c = str;
        this.f46158d = i10;
        new AtomicLong(-1L);
        this.f46159e = ((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f46161g) {
            InputStream inputStream = this.f46160f;
            return inputStream != null ? inputStream.read(bArr, i10, i11) : this.f46156b.mo46821U0(bArr, i10, i11);
        }
        C2923a0.m12816a("Attempt to read closed CacheDataSource.");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: a */
    public final void mo46822a(ni5 ni5Var) {
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws IOException {
        Long l10;
        if (this.f46161g) {
            C2923a0.m12816a("Attempt to open an already open CacheDataSource.");
            return 0L;
        }
        this.f46161g = true;
        Uri uri = z15Var.f60662a;
        this.f46162h = uri;
        this.f46166l = z15Var;
        this.f46163i = zzbic.zza(uri);
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44247z5)).booleanValue();
        zzbic zzbicVar = this.f46163i;
        zzbhz zzbhzVarM58832c = null;
        if (!zBooleanValue) {
            if (zzbicVar != null) {
                this.f46163i.zzh = z15Var.f60666e;
                this.f46163i.zzi = this.f46157c;
                this.f46163i.zzj = this.f46158d;
                zzbhzVarM58832c = C19070s.m92448n().m58832c(this.f46163i);
            }
            if (zzbhzVarM58832c != null && zzbhzVarM58832c.zza()) {
                this.f46164j = zzbhzVarM58832c.zzg();
                this.f46165k = zzbhzVarM58832c.zze();
                if (!m48351d()) {
                    this.f46160f = zzbhzVarM58832c.zzb();
                    return -1L;
                }
            }
        } else if (zzbicVar != null) {
            this.f46163i.zzh = z15Var.f60666e;
            this.f46163i.zzi = this.f46157c;
            this.f46163i.zzj = this.f46158d;
            if (this.f46163i.zzg) {
                l10 = (Long) C19327a0.m93451c().m58502d(b40.f43372B5);
            } else {
                l10 = (Long) C19327a0.m93451c().m58502d(b40.f43354A5);
            }
            long jLongValue = l10.longValue();
            C19070s.m92449o().mo89627a();
            C19070s.m92434D();
            Future futureM53688a = C9284nz.m53688a(this.f46155a, this.f46163i);
            try {
                try {
                    try {
                        C9321oz c9321oz = (C9321oz) futureM53688a.get(jLongValue, TimeUnit.MILLISECONDS);
                        c9321oz.m54050c();
                        this.f46164j = c9321oz.m54051d();
                        this.f46165k = c9321oz.m54053f();
                        c9321oz.m54052e();
                        if (!m48351d()) {
                            this.f46160f = c9321oz.m54049b();
                        }
                    } catch (ExecutionException | TimeoutException unused) {
                        futureM53688a.cancel(false);
                    }
                } catch (InterruptedException unused2) {
                    futureM53688a.cancel(false);
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable unused3) {
            }
            C19070s.m92449o().mo89627a();
            throw null;
        }
        if (this.f46163i != null) {
            x05 x05VarM58464b = z15Var.m58464b();
            x05VarM58464b.m57670a(Uri.parse(this.f46163i.zza));
            this.f46166l = x05VarM58464b.m57674e();
        }
        return this.f46156b.mo46823b(this.f46166l);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m48351d() {
        if (!this.f46159e) {
            return false;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43390C5)).booleanValue() || this.f46164j) {
            return ((Boolean) C19327a0.m93451c().m58502d(b40.f43407D5)).booleanValue() && !this.f46165k;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws IOException {
        if (!this.f46161g) {
            C2923a0.m12816a("Attempt to close an already closed CacheDataSource.");
            return;
        }
        this.f46161g = false;
        this.f46162h = null;
        InputStream inputStream = this.f46160f;
        if (inputStream == null) {
            this.f46156b.mo46826j();
        } else {
            C18472k.m89649a(inputStream);
            this.f46160f = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f46162h;
    }
}

package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class k73 implements j73 {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f51203a;

    /* JADX INFO: renamed from: b */
    public final zzfof f51204b;

    /* JADX INFO: renamed from: c */
    public final n73 f51205c = new n73();

    public k73(zzfof zzfofVar) {
        this.f51203a = new ConcurrentHashMap(zzfofVar.zzd);
        this.f51204b = zzfofVar;
    }

    @Override // com.google.android.gms.internal.ads.j73
    @Deprecated
    /* JADX INFO: renamed from: a */
    public final t73 mo51120a(zzm zzmVar, String str, zzx zzxVar) {
        zzfof zzfofVar = this.f51204b;
        return new u73(zzmVar, str, new dm0(zzfofVar.zza).m48276a().f47019j, zzfofVar.zzf, zzxVar);
    }

    @Override // com.google.android.gms.internal.ads.j73
    /* JADX INFO: renamed from: b */
    public final synchronized boolean mo51121b(t73 t73Var, s73 s73Var) {
        boolean zM50631a;
        try {
            ConcurrentHashMap concurrentHashMap = this.f51203a;
            i73 i73Var = (i73) concurrentHashMap.get(t73Var);
            s73Var.f56280d = C19070s.m92449o().mo89628b();
            if (i73Var == null) {
                zzfof zzfofVar = this.f51204b;
                i73 i73Var2 = new i73(zzfofVar.zzd, zzfofVar.zze * 1000);
                if (concurrentHashMap.size() == zzfofVar.zzc) {
                    int i10 = zzfofVar.zzg;
                    int i11 = i10 - 1;
                    t73 t73Var2 = null;
                    if (i10 == 0) {
                        throw null;
                    }
                    long jM50634d = Long.MAX_VALUE;
                    if (i11 == 0) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (((i73) entry.getValue()).m50634d() < jM50634d) {
                                jM50634d = ((i73) entry.getValue()).m50634d();
                                t73Var2 = (t73) entry.getKey();
                            }
                        }
                        if (t73Var2 != null) {
                            concurrentHashMap.remove(t73Var2);
                        }
                    } else if (i11 == 1) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            if (((i73) entry2.getValue()).m50635e() < jM50634d) {
                                jM50634d = ((i73) entry2.getValue()).m50635e();
                                t73Var2 = (t73) entry2.getKey();
                            }
                        }
                        if (t73Var2 != null) {
                            concurrentHashMap.remove(t73Var2);
                        }
                    } else if (i11 == 2) {
                        int iM50636f = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                            if (((i73) entry3.getValue()).m50636f() < iM50636f) {
                                iM50636f = ((i73) entry3.getValue()).m50636f();
                                t73Var2 = (t73) entry3.getKey();
                            }
                        }
                        if (t73Var2 != null) {
                            concurrentHashMap.remove(t73Var2);
                        }
                    }
                    this.f51205c.m53298d();
                }
                concurrentHashMap.put(t73Var, i73Var2);
                this.f51205c.m53297c();
                i73Var = i73Var2;
            }
            zM50631a = i73Var.m50631a(s73Var);
            n73 n73Var = this.f51205c;
            n73Var.m53299e();
            m73 m73VarM53300f = n73Var.m53300f();
            g83 g83VarM50638h = i73Var.m50638h();
            m10 m10VarM55934i0 = t10.m55934i0();
            k10 k10VarM52114k0 = l10.m52114k0();
            k10VarM52114k0.m51582A(n10.IN_MEMORY);
            r10 r10VarM55400k0 = s10.m55400k0();
            r10VarM55400k0.m54910A(m73VarM53300f.f52479a);
            r10VarM55400k0.m54911B(m73VarM53300f.f52480b);
            r10VarM55400k0.m54912C(g83VarM50638h.f48227b);
            k10VarM52114k0.m51585D(r10VarM55400k0);
            m10VarM55934i0.m52567A(k10VarM52114k0);
            s73Var.f56277a.mo48457k().m53329d().mo52332j(m10VarM55934i0.m48133v());
            m51683e();
        } catch (Throwable th2) {
            throw th2;
        }
        return zM50631a;
    }

    @Override // com.google.android.gms.internal.ads.j73
    /* JADX INFO: renamed from: c */
    public final synchronized boolean mo51122c(t73 t73Var) {
        i73 i73Var = (i73) this.f51203a.get(t73Var);
        if (i73Var == null) {
            return true;
        }
        return i73Var.m50633c() < this.f51204b.zzd;
    }

    @Override // com.google.android.gms.internal.ads.j73
    /* JADX INFO: renamed from: d */
    public final synchronized s73 mo51123d(t73 t73Var) {
        s73 s73VarM50632b;
        try {
            i73 i73Var = (i73) this.f51203a.get(t73Var);
            if (i73Var != null) {
                s73VarM50632b = i73Var.m50632b();
                if (s73VarM50632b == null) {
                    this.f51205c.m53296b();
                }
                g83 g83VarM50638h = i73Var.m50638h();
                if (s73VarM50632b != null) {
                    m10 m10VarM55934i0 = t10.m55934i0();
                    k10 k10VarM52114k0 = l10.m52114k0();
                    k10VarM52114k0.m51582A(n10.IN_MEMORY);
                    p10 p10VarM54508g0 = q10.m54508g0();
                    p10VarM54508g0.m54074A(g83VarM50638h.f48226a);
                    p10VarM54508g0.m54075B(g83VarM50638h.f48227b);
                    k10VarM52114k0.m51584C(p10VarM54508g0);
                    m10VarM55934i0.m52567A(k10VarM52114k0);
                    s73VarM50632b.f56277a.mo48457k().m53329d().mo52334v0(m10VarM55934i0.m48133v());
                }
                m51683e();
            } else {
                this.f51205c.m53295a();
                m51683e();
                s73VarM50632b = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return s73VarM50632b;
    }

    /* JADX INFO: renamed from: e */
    public final void m51683e() {
        Parcelable.Creator<zzfof> creator = zzfof.CREATOR;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43356A7)).booleanValue()) {
            StringBuilder sb2 = new StringBuilder();
            zzfof zzfofVar = this.f51204b;
            sb2.append(zzfofVar.zzb);
            sb2.append(" PoolCollection");
            sb2.append(this.f51205c.m53301g());
            int i10 = 0;
            for (Map.Entry entry : this.f51203a.entrySet()) {
                i10++;
                sb2.append(i10);
                sb2.append(". ");
                sb2.append(entry.getValue());
                sb2.append("#");
                sb2.append(((t73) entry.getKey()).hashCode());
                sb2.append("    ");
                for (int i11 = 0; i11 < ((i73) entry.getValue()).m50633c(); i11++) {
                    sb2.append("[O]");
                }
                for (int iM50633c = ((i73) entry.getValue()).m50633c(); iM50633c < zzfofVar.zzd; iM50633c++) {
                    sb2.append("[ ]");
                }
                sb2.append("\n");
                sb2.append(((i73) entry.getValue()).m50637g());
                sb2.append("\n");
            }
            while (i10 < zzfofVar.zzc) {
                i10++;
                sb2.append(i10);
                sb2.append(".\n");
            }
            String string = sb2.toString();
            int i12 = C21183m1.f102850b;
            C0195o.m902a(string);
        }
    }

    @Override // com.google.android.gms.internal.ads.j73
    /* JADX INFO: renamed from: i */
    public final zzfof mo51124i() {
        return this.f51204b;
    }
}

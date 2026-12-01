package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import com.umeng.ccg.C11902a;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import p370he.C14272g1;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class o12 implements yj1, InterfaceC19326a, lf1, ve1, oh1 {

    /* JADX INFO: renamed from: a */
    public final Context f53610a;

    /* JADX INFO: renamed from: b */
    public final n63 f53611b;

    /* JADX INFO: renamed from: c */
    public final j22 f53612c;

    /* JADX INFO: renamed from: d */
    public final l53 f53613d;

    /* JADX INFO: renamed from: e */
    public final z43 f53614e;

    /* JADX INFO: renamed from: f */
    public final qd2 f53615f;

    /* JADX INFO: renamed from: g */
    public final String f53616g;

    /* JADX INFO: renamed from: i */
    public Boolean f53618i;

    /* JADX INFO: renamed from: h */
    public long f53617h = -1;

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f53620k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f53621l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j */
    public final boolean f53619j = ((Boolean) C19327a0.m93451c().m58502d(b40.f43783Z7)).booleanValue();

    public o12(Context context, n63 n63Var, j22 j22Var, l53 l53Var, z43 z43Var, qd2 qd2Var, String str) {
        this.f53610a = context;
        this.f53611b = n63Var;
        this.f53612c = j22Var;
        this.f53613d = l53Var;
        this.f53614e = z43Var;
        this.f53615f = qd2Var;
        this.f53616g = str;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m53701a() {
        String strM98817c0;
        if (this.f53618i == null) {
            synchronized (this) {
                if (this.f53618i == null) {
                    String str = (String) C19327a0.m93451c().m58502d(b40.f44010m2);
                    C19070s.m92441g();
                    try {
                        strM98817c0 = C21148d2.m98817c0(this.f53610a);
                    } catch (RemoteException unused) {
                        strM98817c0 = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strM98817c0 != null) {
                        try {
                            zMatches = Pattern.matches(str, strM98817c0);
                        } catch (RuntimeException e10) {
                            C19070s.m92446l().m57511l(e10, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.f53618i = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.f53618i.booleanValue();
    }

    /* JADX INFO: renamed from: h */
    private final boolean m53702h() {
        int i10 = this.f53614e.f60743b;
        return i10 == 2 || i10 == 5 || i10 == 6 || i10 == 7;
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        if (this.f53614e.m58515b()) {
            m53704g(m53703e("click"));
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: E */
    public final void mo48664E() {
        if (m53701a()) {
            i22 i22VarM53703e = m53703e("adapter_impression");
            i22VarM53703e.m50570c("imp_type", String.valueOf(this.f53614e.f60749e));
            if (this.f53621l.get()) {
                i22VarM53703e.m50570c("po", "1");
                i22VarM53703e.m50570c("pil", String.valueOf(C19070s.m92449o().mo89628b() - this.f53617h));
            } else {
                i22VarM53703e.m50570c("po", "0");
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43451Ff)).booleanValue() && m53702h()) {
                C19070s.m92441g();
                i22VarM53703e.m50570c("foreground", true != C21148d2.m98830j(this.f53610a) ? "1" : "0");
                i22VarM53703e.m50570c("fg_show", true != this.f53620k.get() ? "0" : "1");
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43468Gf)).booleanValue() && m53702h()) {
                i22VarM53703e.m50570c("fg_al", true == C19070s.m92445k().m52521f() ? "1" : "0");
            }
            i22VarM53703e.m50571d();
        }
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        if (m53701a() || this.f53614e.m58515b()) {
            i22 i22VarM53703e = m53703e("impression");
            i22VarM53703e.m50570c("imp_type", String.valueOf(this.f53614e.f60749e));
            if (this.f53617h > 0) {
                i22VarM53703e.m50570c("p_imp_l", String.valueOf(C19070s.m92449o().mo89628b() - this.f53617h));
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43451Ff)).booleanValue() && m53702h()) {
                C19070s.m92441g();
                i22VarM53703e.m50570c("foreground", true != C21148d2.m98830j(this.f53610a) ? "1" : "0");
                i22VarM53703e.m50570c("fg_show", true == this.f53620k.get() ? "1" : "0");
            }
            m53704g(i22VarM53703e);
        }
    }

    @Override // com.google.android.gms.internal.ads.oh1
    /* JADX INFO: renamed from: J0 */
    public final void mo48538J0() {
        if (m53701a()) {
            this.f53621l.set(true);
            this.f53617h = C19070s.m92449o().mo89628b();
            i22 i22VarM53703e = m53703e("presentation");
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43451Ff)).booleanValue() && m53702h()) {
                AtomicBoolean atomicBoolean = this.f53620k;
                C19070s.m92441g();
                atomicBoolean.set(!C21148d2.m98830j(this.f53610a));
                i22VarM53703e.m50570c("foreground", true != atomicBoolean.get() ? "0" : "1");
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43468Gf)).booleanValue() && m53702h()) {
                i22VarM53703e.m50570c("fg_al", true != C19070s.m92445k().m52521f() ? "0" : "1");
            }
            i22VarM53703e.m50571d();
        }
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: O */
    public final void mo46216O(xp1 xp1Var) {
        if (this.f53619j) {
            i22 i22VarM53703e = m53703e("ifts");
            i22VarM53703e.m50570c("reason", "exception");
            if (!TextUtils.isEmpty(xp1Var.getMessage())) {
                i22VarM53703e.m50570c("msg", xp1Var.getMessage());
            }
            i22VarM53703e.m50571d();
        }
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: Z */
    public final void mo46217Z(zze zzeVar) {
        zze zzeVar2;
        if (this.f53619j) {
            i22 i22VarM53703e = m53703e("ifts");
            i22VarM53703e.m50570c("reason", "adapter");
            int i10 = zzeVar.zza;
            String str = zzeVar.zzb;
            if (zzeVar.zzc.equals("com.google.android.gms.ads") && (zzeVar2 = zzeVar.zzd) != null && !zzeVar2.zzc.equals("com.google.android.gms.ads")) {
                zze zzeVar3 = zzeVar.zzd;
                i10 = zzeVar3.zza;
                str = zzeVar3.zzb;
            }
            if (i10 >= 0) {
                i22VarM53703e.m50570c("arec", String.valueOf(i10));
            }
            String strM53290a = this.f53611b.m53290a(str);
            if (strM53290a != null) {
                i22VarM53703e.m50570c("areec", strM53290a);
            }
            i22VarM53703e.m50571d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final i22 m53703e(String str) {
        l53 l53Var = this.f53613d;
        k53 k53Var = l53Var.f51866b;
        i22 i22VarM51083a = this.f53612c.m51083a();
        i22VarM51083a.m50568a(k53Var.f51171b);
        z43 z43Var = this.f53614e;
        i22VarM51083a.m50569b(z43Var);
        i22VarM51083a.m50570c(C11902a.f67838w, str);
        i22VarM51083a.m50570c("ad_format", this.f53616g.toUpperCase(Locale.ROOT));
        List list = z43Var.f60779t;
        if (!list.isEmpty()) {
            i22VarM51083a.m50570c("ancn", (String) list.get(0));
        }
        if (z43Var.m58515b()) {
            i22VarM51083a.m50570c("device_connectivity", true != C19070s.m92446l().m57523x(this.f53610a) ? "offline" : "online");
            i22VarM51083a.m50570c("event_timestamp", String.valueOf(C19070s.m92449o().mo89628b()));
            i22VarM51083a.m50570c("offline_ad", "1");
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43909g8)).booleanValue()) {
            boolean zM74996a = C14272g1.m74996a(l53Var);
            i22VarM51083a.m50570c("scar", String.valueOf(zM74996a));
            if (zM74996a) {
                zzm zzmVar = l53Var.f51865a.f49108a.f56827d;
                i22VarM51083a.m50570c("ragent", zzmVar.zzp);
                i22VarM51083a.m50570c("rtype", C14272g1.m74997b(C14272g1.m74998c(zzmVar)));
            }
        }
        return i22VarM51083a;
    }

    /* JADX INFO: renamed from: g */
    public final void m53704g(i22 i22Var) {
        if (!this.f53614e.m58515b()) {
            i22Var.m50571d();
            return;
        }
        this.f53615f.m54671j(new sd2(C19070s.m92449o().mo89628b(), this.f53613d.f51866b.f51171b.f45117b, i22Var.m50574g(), 2));
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: i */
    public final void mo46218i() {
        if (this.f53619j) {
            i22 i22VarM53703e = m53703e("ifts");
            i22VarM53703e.m50570c("reason", "blocked");
            i22VarM53703e.m50571d();
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: n */
    public final void mo48669n() {
        if (m53701a()) {
            m53703e("adapter_shown").m50571d();
        }
    }
}

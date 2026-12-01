package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.google.android.gms.ads.internal.client.zze;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class e51 implements re1, gg1, lf1, InterfaceC19326a, hf1, xm1, oh1 {

    /* JADX INFO: renamed from: a */
    public final Context f46738a;

    /* JADX INFO: renamed from: b */
    public final Executor f46739b;

    /* JADX INFO: renamed from: c */
    public final Executor f46740c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f46741d;

    /* JADX INFO: renamed from: e */
    public final l53 f46742e;

    /* JADX INFO: renamed from: f */
    public final z43 f46743f;

    /* JADX INFO: renamed from: g */
    public final jd3 f46744g;

    /* JADX INFO: renamed from: h */
    public final g63 f46745h;

    /* JADX INFO: renamed from: i */
    public final C9017gs f46746i;

    /* JADX INFO: renamed from: j */
    public final j50 f46747j;

    /* JADX INFO: renamed from: k */
    public final WeakReference f46748k;

    /* JADX INFO: renamed from: l */
    public final WeakReference f46749l;

    /* JADX INFO: renamed from: m */
    public final td1 f46750m;

    /* JADX INFO: renamed from: n */
    public final ih1 f46751n;

    /* JADX INFO: renamed from: o */
    public final kd1 f46752o;

    /* JADX INFO: renamed from: p */
    public final Set f46753p;

    /* JADX INFO: renamed from: q */
    public boolean f46754q;

    /* JADX INFO: renamed from: r */
    public final AtomicBoolean f46755r = new AtomicBoolean();

    /* JADX INFO: renamed from: s */
    public xp0 f46756s = null;

    public e51(Context context, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, l53 l53Var, z43 z43Var, jd3 jd3Var, g63 g63Var, View view, sv0 sv0Var, C9017gs c9017gs, j50 j50Var, m50 m50Var, hb3 hb3Var, td1 td1Var, ih1 ih1Var, kd1 kd1Var, Set set) {
        this.f46738a = context;
        this.f46739b = executor;
        this.f46740c = executor2;
        this.f46741d = scheduledExecutorService;
        this.f46742e = l53Var;
        this.f46743f = z43Var;
        this.f46744g = jd3Var;
        this.f46745h = g63Var;
        this.f46746i = c9017gs;
        this.f46748k = new WeakReference(view);
        this.f46749l = new WeakReference(sv0Var);
        this.f46747j = j50Var;
        this.f46750m = td1Var;
        this.f46751n = ih1Var;
        this.f46752o = kd1Var;
        this.f46753p = set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final void m48552q() {
        String strMo47249i;
        int i10;
        z43 z43Var = this.f46743f;
        List list = z43Var.f60747d;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43621Pf)).booleanValue() && this.f46756s == null) {
            this.f46756s = C19070s.m92446l().m57522w().m47211l(this.f46753p, this.f46742e.f51865a.f49108a.f56830g);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43474H4)).booleanValue()) {
            strMo47249i = this.f46746i.m49852b().mo47249i(this.f46738a, (View) this.f46748k.get(), null);
        } else {
            strMo47249i = null;
        }
        if ((((Boolean) C19327a0.m93451c().m58502d(b40.f43973k1)).booleanValue() && this.f46742e.f51866b.f51171b.f45123h) || !((Boolean) d60.f45754h.m53280e()).booleanValue()) {
            this.f46745h.m49627a(this.f46744g.m51268a(this.f46742e, z43Var, false, strMo47249i, null, m48536E(), this.f46752o, this.f46756s), this.f46751n);
            return;
        }
        if (((Boolean) d60.f45753g.m53280e()).booleanValue() && ((i10 = z43Var.f60743b) == 1 || i10 == 2 || i10 == 5)) {
        }
        jf4.m51336s((ze4) jf4.m51326i(ze4.m58686C(jf4.m51318a(null)), ((Long) C19327a0.m93451c().m58502d(b40.f43607P1)).longValue(), TimeUnit.MILLISECONDS, this.f46741d), new x41(this, strMo47249i), this.f46739b);
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        if (!(((Boolean) C19327a0.m93451c().m58502d(b40.f43973k1)).booleanValue() && this.f46742e.f51866b.f51171b.f45123h) && ((Boolean) d60.f45750d.m53280e()).booleanValue()) {
            jf4.m51336s((ze4) jf4.m51324g(ze4.m58686C(this.f46747j.m51105b()), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.c51
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return "failure_click_attok";
                }
            }, kq0.f51524h), new w41(this), this.f46739b);
            return;
        }
        g63 g63Var = this.f46745h;
        jd3 jd3Var = this.f46744g;
        l53 l53Var = this.f46742e;
        z43 z43Var = this.f46743f;
        g63Var.m49628b(jd3Var.m51268a(l53Var, z43Var, false, "", "", z43Var.f60745c, null, null), true == C19070s.m92446l().m57523x(this.f46738a) ? 2 : 1);
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        if (this.f46755r.compareAndSet(false, true)) {
            int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43627Q4)).intValue();
            if (iIntValue > 0) {
                m48547U(iIntValue, ((Integer) C19327a0.m93451c().m58502d(b40.f43644R4)).intValue());
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43610P4)).booleanValue()) {
                this.f46740c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.y41
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f60080a.m48549g();
                    }
                });
            } else {
                m48552q();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: G0 */
    public final void mo47614G0() {
        jd3 jd3Var = this.f46744g;
        l53 l53Var = this.f46742e;
        z43 z43Var = this.f46743f;
        this.f46745h.m49627a(jd3Var.m51268a(l53Var, z43Var, false, "", "", z43Var.f60757i, null, null), null);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: H */
    public final void mo47615H(mm0 mm0Var, String str, String str2) {
        jd3 jd3Var = this.f46744g;
        g63 g63Var = this.f46745h;
        z43 z43Var = this.f46743f;
        g63Var.m49627a(jd3Var.m51269b(z43Var, z43Var.f60755h, mm0Var), null);
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ Context m48537J() {
        return this.f46738a;
    }

    @Override // com.google.android.gms.internal.ads.oh1
    /* JADX INFO: renamed from: J0 */
    public final void mo48538J0() {
        z43 z43Var = this.f46743f;
        if (z43Var.f60749e == 4) {
            this.f46745h.m49627a(this.f46744g.m51268a(this.f46742e, z43Var, false, "", "", z43Var.f60704A0, null, null), null);
        }
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ l53 m48539K() {
        return this.f46742e;
    }

    @Override // com.google.android.gms.internal.ads.xm1
    /* JADX INFO: renamed from: L0 */
    public final void mo48540L0() {
        jd3 jd3Var = this.f46744g;
        l53 l53Var = this.f46742e;
        z43 z43Var = this.f46743f;
        this.f46745h.m49627a(jd3Var.m51268a(l53Var, z43Var, false, "", "", z43Var.f60782u0, null, null), null);
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ z43 m48541M() {
        return this.f46743f;
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ jd3 m48542N() {
        return this.f46744g;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ g63 m48543O() {
        return this.f46745h;
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ih1 m48544Q() {
        return this.f46751n;
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ kd1 m48545S() {
        return this.f46752o;
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ xp0 m48546T() {
        return this.f46756s;
    }

    /* JADX INFO: renamed from: U */
    public final void m48547U(final int i10, final int i11) {
        View view;
        if (i10 <= 0 || !((view = (View) this.f46748k.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            m48552q();
        } else {
            this.f46741d.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.z41
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f60699a.m48550j(i10, i11);
                }
            }, i11, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List m48536E() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43985kd)).booleanValue()) {
            C19070s.m92441g();
            Context context = this.f46738a;
            if (C21148d2.m98820e(context)) {
                C19070s.m92441g();
                Integer numM98823f0 = C21148d2.m98823f0(context);
                if (numM98823f0 != null) {
                    int iMin = Math.min(numM98823f0.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = this.f46743f.f60747d.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Uri.parse((String) it.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(iMin)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return this.f46743f.f60747d;
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final synchronized void mo46416e() {
        td1 td1Var;
        try {
            if (this.f46754q) {
                ArrayList arrayList = new ArrayList(m48536E());
                z43 z43Var = this.f46743f;
                arrayList.addAll(z43Var.f60751f);
                this.f46745h.m49627a(this.f46744g.m51268a(this.f46742e, z43Var, true, null, null, arrayList, null, null), null);
            } else {
                g63 g63Var = this.f46745h;
                jd3 jd3Var = this.f46744g;
                l53 l53Var = this.f46742e;
                z43 z43Var2 = this.f46743f;
                g63Var.m49627a(jd3Var.m51268a(l53Var, z43Var2, false, "", "", z43Var2.f60765m, null, null), null);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43559M4)).booleanValue() && (td1Var = this.f46750m) != null) {
                    List list = td1Var.m56094b().f60765m;
                    String strM55707g = td1Var.m56095c().m55707g();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(jd3.m51264c((String) it.next(), "@gw_adnetstatus@", strM55707g));
                    }
                    long jM55708h = td1Var.m56095c().m55708h();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(jd3.m51264c((String) it2.next(), "@gw_ttr@", Long.toString(jM55708h, 10)));
                    }
                    g63Var.m49627a(jd3Var.m51268a(td1Var.m56093a(), td1Var.m56094b(), false, "", "", arrayList3, null, null), null);
                }
                g63Var.m49627a(jd3Var.m51268a(l53Var, z43Var2, false, "", "", z43Var2.f60751f, null, null), null);
            }
            this.f46754q = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m48549g() {
        this.f46739b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.b51
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44287a.m48552q();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.hf1
    /* JADX INFO: renamed from: h */
    public final void mo47624h(zze zzeVar) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44046o2)).booleanValue()) {
            int i10 = zzeVar.zza;
            z43 z43Var = this.f46743f;
            ArrayList arrayList = new ArrayList();
            for (String str : z43Var.f60769o) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 2);
                sb2.append("2.");
                sb2.append(i10);
                arrayList.add(jd3.m51264c(str, "@gw_mpe@", sb2.toString()));
            }
            this.f46745h.m49627a(this.f46744g.m51268a(this.f46742e, z43Var, false, "", "", arrayList, null, null), null);
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: i */
    public final void mo47625i() {
        jd3 jd3Var = this.f46744g;
        l53 l53Var = this.f46742e;
        z43 z43Var = this.f46743f;
        this.f46745h.m49627a(jd3Var.m51268a(l53Var, z43Var, false, "", "", z43Var.f60753g, null, null), null);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m48550j(final int i10, final int i11) {
        this.f46739b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.a51
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42582a.m48551n(i10, i11);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: k */
    public final void mo47627k() {
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m48551n(int i10, int i11) {
        m48547U(i10 - 1, i11);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: o */
    public final void mo47629o() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: t */
    public final void mo47631t() {
    }
}

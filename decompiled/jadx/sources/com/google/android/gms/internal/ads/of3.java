package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.common.internal.C8690k;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import p515od.EnumC16748c;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19328a1;
import p680vd.InterfaceC19342c1;
import p680vd.InterfaceC19457v2;
import p781zd.C21148d2;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class of3 {

    /* JADX INFO: renamed from: a */
    public final ClientApi f53838a;

    /* JADX INFO: renamed from: b */
    public final Context f53839b;

    /* JADX INFO: renamed from: c */
    public final int f53840c;

    /* JADX INFO: renamed from: d */
    public final q63 f53841d;

    /* JADX INFO: renamed from: e */
    public AtomicReference f53842e;

    /* JADX INFO: renamed from: f */
    public final zd3 f53843f;

    /* JADX INFO: renamed from: g */
    public AtomicBoolean f53844g;

    /* JADX INFO: renamed from: h */
    public InterfaceC19328a1 f53845h;

    /* JADX INFO: renamed from: i */
    public InterfaceC19342c1 f53846i;

    /* JADX INFO: renamed from: j */
    public final Queue f53847j;

    /* JADX INFO: renamed from: k */
    public final ie3 f53848k;

    /* JADX INFO: renamed from: l */
    public final String f53849l;

    /* JADX INFO: renamed from: m */
    public AtomicBoolean f53850m;

    /* JADX INFO: renamed from: n */
    public final ScheduledExecutorService f53851n;

    /* JADX INFO: renamed from: o */
    public final l93 f53852o;

    /* JADX INFO: renamed from: p */
    public AtomicBoolean f53853p;

    /* JADX INFO: renamed from: q */
    public pe3 f53854q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC18466e f53855r;

    /* JADX INFO: renamed from: s */
    public final xe3 f53856s;

    public of3(String str, ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e, zd3 zd3Var) {
        this.f53849l = str;
        this.f53838a = clientApi;
        this.f53839b = context;
        this.f53840c = i10;
        this.f53841d = q63Var;
        this.f53842e = new AtomicReference(zzfpVar);
        this.f53847j = ((Boolean) C19327a0.m93451c().m58502d(b40.f43919h0)).booleanValue() ? new rf3() : new PriorityQueue(Math.max(1, zzfpVar.zzd), new Comparator() { // from class: com.google.android.gms.internal.ads.kf3
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                ze3 ze3Var = (ze3) obj2;
                ze3 ze3Var2 = (ze3) obj;
                int iCompare = Double.compare(ze3Var.m58684e(), ze3Var2.m58684e());
                return iCompare == 0 ? Long.compare(ze3Var2.m58683d(), ze3Var.m58683d()) : iCompare;
            }
        });
        this.f53844g = new AtomicBoolean(true);
        this.f53850m = new AtomicBoolean(false);
        this.f53851n = scheduledExecutorService;
        this.f53852o = l93Var;
        this.f53848k = ie3Var;
        this.f53853p = new AtomicBoolean(true);
        this.f53855r = interfaceC18466e;
        we3 we3Var = new we3(zzfpVar.zza, EnumC16748c.m83871a(((zzfp) this.f53842e.get()).zzb));
        we3Var.m57374a(str);
        this.f53856s = new xe3(we3Var, null);
        this.f53843f = zd3Var;
    }

    /* JADX INFO: renamed from: v */
    public static final String m53833v(InterfaceC19457v2 interfaceC19457v2) {
        if (interfaceC19457v2 instanceof je1) {
            return ((je1) interfaceC19457v2).m51282j();
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final void m53834A() {
        if (this.f53850m.compareAndSet(false, true)) {
            if (!this.f53844g.get() || m53849P() >= ((zzfp) this.f53842e.get()).zzd) {
                this.f53850m.set(false);
            } else {
                this.f53851n.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.nf3
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f53318a.m53855V();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m53835B() {
        boolean zIsEmpty;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43588O)).booleanValue()) {
            this.f53848k.m50699a();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43469H)).booleanValue() && this.f53843f == null) {
            m53854U();
        } else {
            m53861f();
        }
        Queue queue = this.f53847j;
        synchronized (queue) {
            zIsEmpty = queue.isEmpty();
        }
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: C */
    public final Object m53836C() {
        final ze3 ze3Var;
        final boolean z10;
        final ze3 ze3Var2;
        zd3 zd3Var;
        final int iM53849P = m53849P();
        Queue queue = this.f53847j;
        synchronized (queue) {
            try {
                ze3Var = (ze3) queue.poll();
                boolean z11 = false;
                if (ze3Var != null && queue.isEmpty()) {
                    z11 = true;
                }
                z10 = z11;
                ze3Var2 = (ze3Var == null || queue.isEmpty()) ? null : (ze3) queue.peek();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43775Z)).booleanValue() && (zd3Var = this.f53843f) != null) {
            zd3Var.m58637c(this);
        }
        final long jMo89628b = this.f53855r.mo89628b();
        final int iM53848O = m53848O();
        final int iM53849P2 = m53849P();
        this.f53851n.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.if3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f49873a.m53859d(iM53849P, ze3Var, ze3Var2, jMo89628b, iM53848O, iM53849P2, z10);
            }
        });
        if (ze3Var == null) {
            return null;
        }
        return ze3Var.m58680a();
    }

    /* JADX INFO: renamed from: D */
    public final void m53837D() {
        this.f53844g.set(false);
        this.f53853p.set(false);
    }

    /* JADX INFO: renamed from: E */
    public final void m53838E() {
        this.f53844g.set(false);
    }

    /* JADX INFO: renamed from: F */
    public final void m53839F() {
        this.f53844g.set(true);
        this.f53853p.set(true);
        zd3 zd3Var = this.f53843f;
        if (zd3Var == null) {
            this.f53851n.submit(new cf3(this));
        } else {
            zd3Var.m58639e(this, 0);
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m53840G(zzfp zzfpVar) {
        return ((zzfp) this.f53842e.get()).equals(zzfpVar);
    }

    /* JADX INFO: renamed from: H */
    public final String m53841H() {
        ze3 ze3Var;
        Queue queue = this.f53847j;
        synchronized (queue) {
            ze3Var = (ze3) queue.peek();
        }
        Object objM58680a = ze3Var == null ? null : ze3Var.m58680a();
        return m53833v(objM58680a != null ? mo50321y(objM58680a) : null);
    }

    /* JADX INFO: renamed from: I */
    public final void m53842I(pe3 pe3Var) {
        this.f53854q = pe3Var;
    }

    /* JADX INFO: renamed from: J */
    public final void m53843J(int i10) {
        C8690k.m45789a(i10 >= 5);
        this.f53848k.m50704f(i10);
    }

    /* JADX INFO: renamed from: K */
    public final zzfp m53844K() {
        return (zzfp) this.f53842e.get();
    }

    /* JADX INFO: renamed from: L */
    public final String m53845L() {
        return this.f53849l;
    }

    /* JADX INFO: renamed from: M */
    public final EnumC16748c m53846M() {
        return EnumC16748c.m83871a(((zzfp) this.f53842e.get()).zzb);
    }

    /* JADX INFO: renamed from: N */
    public final String m53847N() {
        return ((zzfp) this.f53842e.get()).zza;
    }

    /* JADX INFO: renamed from: O */
    public final int m53848O() {
        return ((zzfp) this.f53842e.get()).zzd;
    }

    /* JADX INFO: renamed from: P */
    public final int m53849P() {
        int size;
        Queue queue = this.f53847j;
        synchronized (queue) {
            size = queue.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m53850Q() {
        if (!this.f53844g.get() || this.f53850m.get() || m53849P() >= m53848O()) {
            return false;
        }
        ie3 ie3Var = this.f53848k;
        return (ie3Var.m50702d() || ie3Var.m50703e()) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public final void m53851R() {
        Queue queue = this.f53847j;
        synchronized (queue) {
            queue.clear();
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m53852S() {
        return this.f53850m.get();
    }

    /* JADX INFO: renamed from: T */
    public final int m53853T() {
        int iM53849P = m53849P();
        int i10 = iM53849P - 1;
        if (!this.f53850m.get()) {
            iM53849P = i10;
        }
        return Math.max(iM53849P, 0);
    }

    /* JADX INFO: renamed from: U */
    public final void m53854U() {
        m53861f();
        if (this.f53850m.compareAndSet(false, true)) {
            if (!this.f53844g.get() || m53849P() >= ((zzfp) this.f53842e.get()).zzd) {
                this.f53850m.set(false);
            } else {
                m53855V();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m53855V() {
        InterfaceFutureC16850n interfaceFutureC16850nMo50319w;
        Activity activityM52519d = C19070s.m92445k().m52519d();
        if (activityM52519d == null) {
            String strValueOf = String.valueOf(((zzfp) this.f53842e.get()).zza);
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Empty activity context at preloading: ".concat(strValueOf));
            interfaceFutureC16850nMo50319w = mo50319w(this.f53839b);
        } else {
            interfaceFutureC16850nMo50319w = mo50319w(activityM52519d);
        }
        jf4.m51336s(interfaceFutureC16850nMo50319w, new af3(this), this.f53851n);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX INFO: renamed from: a */
    public final void m53856a(final int i10) {
        int size;
        zd3 zd3Var;
        boolean z10 = true;
        int size2 = 0;
        C8690k.m45789a(i10 > 0);
        zzfp zzfpVar = (zzfp) this.f53842e.getAndUpdate(new UnaryOperator() { // from class: com.google.android.gms.internal.ads.jf3
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return ((zzfp) obj).zza(i10);
            }
        });
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(zzfpVar.zzb);
        int i11 = zzfpVar.zzd;
        Queue queue = this.f53847j;
        synchronized (queue) {
            try {
                size = queue.size();
                if (queue.size() <= i10) {
                    z10 = false;
                } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f43366B)).booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    while (size2 < i10) {
                        ze3 ze3Var = (ze3) queue.poll();
                        if (ze3Var != null) {
                            arrayList.add(ze3Var);
                        }
                        size2++;
                    }
                    queue.clear();
                    queue.addAll(arrayList);
                    size2 = arrayList.size();
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10 && size > size2 && (zd3Var = this.f53843f) != null) {
            int i12 = size - size2;
            if (size2 == 0) {
                i12--;
            }
            zd3Var.m58639e(this, i12);
        }
        pe3 pe3Var = this.f53854q;
        if (pe3Var == null || enumC16748cM83871a == null) {
            return;
        }
        pe3Var.m54227c(i11, i10, this.f53855r.mo89628b(), new xe3(new we3(((zzfp) this.f53842e.get()).zza, enumC16748cM83871a), null));
    }

    /* JADX INFO: renamed from: b */
    public final void m53857b(zzm zzmVar) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43452G)).booleanValue()) {
            Bundle bundle = zzmVar.zzC;
            bundle.putInt("plcs", m53849P());
            bundle.putInt("plbs", m53848O());
            bundle.putString("plid", this.f53849l);
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m53858c() {
        long jMo50320x = mo50320x();
        if (jMo50320x >= 0) {
            return jMo50320x;
        }
        return ((Long) C19327a0.m93451c().m58502d(b40.f43690U)).longValue();
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m53859d(int i10, ze3 ze3Var, ze3 ze3Var2, long j10, int i11, int i12, boolean z10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43622Q)).booleanValue()) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43605P)).booleanValue() || i10 == 1) {
                this.f53848k.m50699a();
            }
        }
        if (ze3Var != null && ze3Var2 != null) {
            EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(((zzfp) this.f53842e.get()).zzb);
            String strM53833v = m53833v(mo50321y(ze3Var.m58680a()));
            if (enumC16748cM83871a != null && strM53833v != null && ze3Var2.m58683d() < ze3Var.m58683d()) {
                this.f53854q.m54231g(j10, i11, i12, strM53833v, this.f53856s, m53868m());
            }
        }
        zd3 zd3Var = this.f53843f;
        if (zd3Var != null) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43775Z)).booleanValue()) {
                zd3Var.m58637c(this);
            }
        } else {
            long jM53858c = m53858c();
            if (jM53858c > 0) {
                this.f53851n.schedule(new cf3(this), jM53858c, TimeUnit.MILLISECONDS);
            } else {
                m53854U();
            }
        }
        if (z10) {
            m53874t();
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m53862g(Object obj) {
        Object obj2;
        if (obj != null) {
            this.f53848k.m50699a();
            InterfaceC19457v2 interfaceC19457v2Mo50321y = mo50321y(obj);
            double dM51276J0 = !(interfaceC19457v2Mo50321y instanceof je1) ? 0.0d : ((je1) interfaceC19457v2Mo50321y).m51276J0();
            InterfaceC19457v2 interfaceC19457v2Mo50321y2 = mo50321y(obj);
            obj2 = obj;
            ze3 ze3Var = new ze3(obj2, this.f53855r, dM51276J0, interfaceC19457v2Mo50321y2 instanceof je1 ? ((je1) interfaceC19457v2Mo50321y2).m51279c6() : 2);
            Queue queue = this.f53847j;
            synchronized (queue) {
                queue.add(ze3Var);
            }
            InterfaceC19457v2 interfaceC19457v2Mo50321y3 = mo50321y(obj2);
            long jMo89628b = this.f53855r.mo89628b();
            if (this.f53853p.get()) {
                C21148d2.f102776l.post(new df3(this, interfaceC19457v2Mo50321y3));
            }
            ScheduledExecutorService scheduledExecutorService = this.f53851n;
            scheduledExecutorService.execute(new ef3(this, jMo89628b, interfaceC19457v2Mo50321y3));
            if (this.f53843f != null) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43486I)).booleanValue()) {
                    this.f53852o.m52165a(new Runnable() { // from class: com.google.android.gms.internal.ads.mf3
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f52595a.m53861f();
                        }
                    }, ze3Var.m58682c(), TimeUnit.MILLISECONDS);
                } else {
                    scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.lf3
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f51965a.m53860e();
                        }
                    }, ze3Var.m58682c(), TimeUnit.MILLISECONDS);
                }
            } else {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43486I)).booleanValue()) {
                    this.f53852o.m52165a(new cf3(this), ze3Var.m58682c(), TimeUnit.MILLISECONDS);
                } else {
                    scheduledExecutorService.schedule(new cf3(this), ze3Var.m58682c(), TimeUnit.MILLISECONDS);
                }
            }
        } else {
            obj2 = obj;
        }
        this.f53850m.set(false);
        if (obj2 == null || this.f53843f == null) {
            m53872r(obj2 == null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m53863h(Throwable th2) {
        this.f53850m.set(false);
        if ((th2 instanceof ae3) && ((ae3) th2).m46211a() == 0) {
            throw null;
        }
        m53872r(true);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m53864i(zze zzeVar) {
        if (this.f53853p.get()) {
            C21148d2.f102776l.post(new ff3(this, zzeVar));
        }
        this.f53850m.set(false);
        int i10 = zzeVar.zza;
        if (i10 != 1 && i10 != 8 && i10 != 10 && i10 != 11) {
            m53872r(true);
            return;
        }
        int i11 = ((zzfp) this.f53842e.get()).zzb;
        String str = ((zzfp) this.f53842e.get()).zza;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 26 + String.valueOf(str).length() + 61);
        sb2.append("Preloading ");
        sb2.append(i11);
        sb2.append(", for adUnitId:");
        sb2.append(str);
        sb2.append(", Ad load failed. Stop preloading due to non-retriable error:");
        String string = sb2.toString();
        int i12 = C21183m1.f102850b;
        C0195o.m906e(string);
        this.f53844g.set(false);
        zd3 zd3Var = this.f53843f;
        if (zd3Var != null) {
            zd3Var.m58636b(this);
        }
        we3 we3Var = new we3(((zzfp) this.f53842e.get()).zza, m53846M());
        we3Var.m57374a(this.f53849l);
        this.f53854q.m54235k(this.f53855r.mo89628b(), new xe3(we3Var, null), zzeVar, m53848O(), m53849P(), m53868m());
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m53865j(zze zzeVar) {
        InterfaceC19342c1 interfaceC19342c1 = this.f53846i;
        if (interfaceC19342c1 != null) {
            try {
                interfaceC19342c1.mo93464F4(this.f53849l, zzeVar);
            } catch (RemoteException unused) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Failed to call onAdFailedToPreload");
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m53866k(InterfaceC19457v2 interfaceC19457v2) {
        InterfaceC19328a1 interfaceC19328a1 = this.f53845h;
        if (interfaceC19328a1 != null) {
            try {
                interfaceC19328a1.mo93453T1((zzfp) this.f53842e.get());
            } catch (RemoteException unused) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Failed to call onAdsAvailable");
            }
        }
        InterfaceC19342c1 interfaceC19342c1 = this.f53846i;
        if (interfaceC19342c1 != null) {
            try {
                interfaceC19342c1.mo93463E5(this.f53849l, interfaceC19457v2);
            } catch (RemoteException unused2) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("Failed to call onAdPreloaded");
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m53867l() {
        InterfaceC19328a1 interfaceC19328a1 = this.f53845h;
        if (interfaceC19328a1 != null) {
            try {
                interfaceC19328a1.mo93454Y0((zzfp) this.f53842e.get());
            } catch (RemoteException unused) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Failed to call onAdsExhausted");
            }
        }
        InterfaceC19342c1 interfaceC19342c1 = this.f53846i;
        if (interfaceC19342c1 != null) {
            try {
                interfaceC19342c1.mo93465n(this.f53849l);
            } catch (RemoteException unused2) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("Failed to call onAdsExhausted");
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ pe3 m53869n() {
        return this.f53854q;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC18466e m53870o() {
        return this.f53855r;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ xe3 m53871p() {
        return this.f53856s;
    }

    /* JADX INFO: renamed from: r */
    public final void m53872r(boolean z10) {
        zd3 zd3Var = this.f53843f;
        if (zd3Var != null) {
            if (z10) {
                this.f53848k.m50701c();
            }
            zd3Var.m58636b(this);
        } else {
            ie3 ie3Var = this.f53848k;
            if (ie3Var.m50703e()) {
                return;
            }
            if (z10) {
                ie3Var.m50701c();
            }
            this.f53851n.schedule(new cf3(this), ie3Var.m50700b(), TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m53861f() {
        boolean z10;
        int i10;
        int i11;
        Queue queue = this.f53847j;
        synchronized (queue) {
            try {
                Iterator it = queue.iterator();
                z10 = false;
                i10 = 0;
                while (it.hasNext()) {
                    if (((ze3) it.next()).m58681b()) {
                        it.remove();
                        i10++;
                    }
                }
                if (i10 > 0 && queue.isEmpty()) {
                    z10 = true;
                }
                i11 = (i10 <= 0 || !queue.isEmpty()) ? i10 : i10 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        zd3 zd3Var = this.f53843f;
        if (zd3Var != null && i10 > 0) {
            zd3Var.m58639e(this, i11);
        }
        if (z10) {
            m53874t();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m53874t() {
        if (this.f53853p.get()) {
            C21148d2.f102776l.post(new gf3(this));
        }
        this.f53851n.execute(new hf3(this));
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final String m53868m() {
        return true != "none".equals(this.f53849l) ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1";
    }

    /* JADX INFO: renamed from: w */
    public abstract InterfaceFutureC16850n mo50319w(Context context);

    /* JADX INFO: renamed from: x */
    public long mo50320x() {
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public abstract InterfaceC19457v2 mo50321y(Object obj);

    /* JADX INFO: renamed from: z */
    public final of3 m53876z() {
        this.f53851n.submit(new cf3(this));
        return this;
    }

    public of3(String str, ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, InterfaceC19342c1 interfaceC19342c1, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e, zd3 zd3Var) {
        this(str, clientApi, context, i10, q63Var, zzfpVar, scheduledExecutorService, l93Var, ie3Var, interfaceC18466e, zd3Var);
        this.f53846i = interfaceC19342c1;
    }

    public of3(ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, InterfaceC19328a1 interfaceC19328a1, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e) {
        this("none", clientApi, context, i10, q63Var, zzfpVar, scheduledExecutorService, l93Var, ie3Var, interfaceC18466e, null);
        this.f53845h = interfaceC19328a1;
    }
}

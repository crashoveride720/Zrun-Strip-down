package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import com.umeng.analytics.pro.C11807bt;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p756yd.InterfaceC20626c0;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class p51 implements InterfaceC9356pw, mf1, InterfaceC20626c0, lf1 {

    /* JADX INFO: renamed from: a */
    public final k51 f54223a;

    /* JADX INFO: renamed from: b */
    public final l51 f54224b;

    /* JADX INFO: renamed from: d */
    public final cg0 f54226d;

    /* JADX INFO: renamed from: e */
    public final Executor f54227e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18466e f54228f;

    /* JADX INFO: renamed from: c */
    public final Set f54225c = new HashSet();

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f54229g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h */
    public final o51 f54230h = new o51();

    /* JADX INFO: renamed from: i */
    public boolean f54231i = false;

    /* JADX INFO: renamed from: j */
    public WeakReference f54232j = new WeakReference(this);

    public p51(zf0 zf0Var, l51 l51Var, Executor executor, k51 k51Var, InterfaceC18466e interfaceC18466e) {
        this.f54223a = k51Var;
        kf0 kf0Var = nf0.f53311a;
        this.f54226d = zf0Var.m58687a("google.afma.activeView.handleUpdate", kf0Var, kf0Var);
        this.f54224b = l51Var;
        this.f54227e = executor;
        this.f54228f = interfaceC18466e;
    }

    /* JADX INFO: renamed from: l */
    private final void m54111l() {
        Iterator it = this.f54225c.iterator();
        while (it.hasNext()) {
            this.f54223a.m51656c((sv0) it.next());
        }
        this.f54223a.m51657d();
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final synchronized void mo46223F() {
        if (this.f54229g.compareAndSet(false, true)) {
            this.f54223a.m51654a(this);
            m54112e();
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final synchronized void mo46411K4() {
        this.f54230h.f53667b = true;
        m54112e();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final synchronized void mo46414U3() {
        this.f54230h.f53667b = false;
        m54112e();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final synchronized void mo46348V(C9318ow c9318ow) {
        o51 o51Var = this.f54230h;
        o51Var.f53666a = c9318ow.f54092j;
        o51Var.f53671f = c9318ow;
        m54112e();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: a */
    public final synchronized void mo50160a(Context context) {
        this.f54230h.f53670e = C11807bt.f67030aN;
        m54112e();
        m54111l();
        this.f54231i = true;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m54112e() {
        try {
            if (this.f54232j.get() == null) {
                m54113i();
                return;
            }
            if (this.f54231i || !this.f54229g.get()) {
                return;
            }
            try {
                o51 o51Var = this.f54230h;
                o51Var.f53669d = this.f54228f.mo89627a();
                final JSONObject jSONObjectM52146a = this.f54224b.mo51304b(o51Var);
                for (final sv0 sv0Var : this.f54225c) {
                    this.f54227e.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.n51
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            JSONObject jSONObject = jSONObjectM52146a;
                            String string = jSONObject.toString();
                            StringBuilder sb2 = new StringBuilder(string.length() + 31);
                            sb2.append("Calling AFMA_updateActiveView(");
                            sb2.append(string);
                            sb2.append(")");
                            String string2 = sb2.toString();
                            int i10 = C21183m1.f102850b;
                            C0195o.m902a(string2);
                            sv0Var.mo49204e("AFMA_updateActiveView", jSONObject);
                        }
                    });
                }
                nq0.m53597b(this.f54226d.m47775b(jSONObjectM52146a), "ActiveViewListener.callActiveViewJs");
            } catch (Exception e10) {
                C21183m1.m98903l("Failed to call ActiveViewJS", e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: g */
    public final synchronized void mo50161g(Context context) {
        this.f54230h.f53667b = true;
        m54112e();
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: h */
    public final synchronized void mo50162h(Context context) {
        this.f54230h.f53667b = false;
        m54112e();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m54113i() {
        m54111l();
        this.f54231i = true;
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m54114j(sv0 sv0Var) {
        this.f54225c.add(sv0Var);
        this.f54223a.m51655b(sv0Var);
    }

    /* JADX INFO: renamed from: k */
    public final void m54115k(Object obj) {
        this.f54232j = new WeakReference(obj);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
    }
}

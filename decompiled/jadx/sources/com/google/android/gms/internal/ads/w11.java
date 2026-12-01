package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.C8690k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19456v1;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19379i2;
import p781zd.C21148d2;
import p781zd.C21183m1;
import p781zd.C21206u;

/* JADX INFO: loaded from: classes4.dex */
public final class w11 extends AbstractBinderC19456v1 {

    /* JADX INFO: renamed from: a */
    public final Context f58855a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f58856b;

    /* JADX INFO: renamed from: c */
    public final xz1 f58857c;

    /* JADX INFO: renamed from: d */
    public final gf2 f58858d;

    /* JADX INFO: renamed from: e */
    public final ol2 f58859e;

    /* JADX INFO: renamed from: f */
    public final x42 f58860f;

    /* JADX INFO: renamed from: g */
    public final to0 f58861g;

    /* JADX INFO: renamed from: h */
    public final c02 f58862h;

    /* JADX INFO: renamed from: i */
    public final t52 f58863i;

    /* JADX INFO: renamed from: j */
    public final z60 f58864j;

    /* JADX INFO: renamed from: k */
    public final kb3 f58865k;

    /* JADX INFO: renamed from: l */
    public final q63 f58866l;

    /* JADX INFO: renamed from: m */
    public final vb1 f58867m;

    /* JADX INFO: renamed from: n */
    public final j22 f58868n;

    /* JADX INFO: renamed from: o */
    public final b72 f58869o;

    /* JADX INFO: renamed from: p */
    public boolean f58870p = false;

    /* JADX INFO: renamed from: q */
    public final Long f58871q = Long.valueOf(C19070s.m92449o().mo89627a());

    public w11(Context context, VersionInfoParcel versionInfoParcel, xz1 xz1Var, gf2 gf2Var, ol2 ol2Var, x42 x42Var, to0 to0Var, c02 c02Var, t52 t52Var, z60 z60Var, kb3 kb3Var, q63 q63Var, vb1 vb1Var, j22 j22Var, b72 b72Var) {
        this.f58855a = context;
        this.f58856b = versionInfoParcel;
        this.f58857c = xz1Var;
        this.f58858d = gf2Var;
        this.f58859e = ol2Var;
        this.f58860f = x42Var;
        this.f58861g = to0Var;
        this.f58862h = c02Var;
        this.f58863i = t52Var;
        this.f58864j = z60Var;
        this.f58865k = kb3Var;
        this.f58866l = q63Var;
        this.f58867m = vb1Var;
        this.f58868n = j22Var;
        this.f58869o = b72Var;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: A2 */
    public final void mo57207A2(InterfaceC19379i2 interfaceC19379i2) throws RemoteException {
        this.f58863i.m56005p(interfaceC19379i2, s52.API);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: J */
    public final synchronized void mo57208J(String str) {
        Context context = this.f58855a;
        b40.m46816a(context);
        if (!TextUtils.isEmpty(str)) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43942i5)).booleanValue()) {
                C19070s.m92450p().m92403a(context, this.f58856b, str, null, this.f58865k, null, null, this.f58863i.m56009t());
            }
        }
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: J0 */
    public final synchronized float mo57209J0() {
        return C19070s.m92447m().m98784b();
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: K0 */
    public final synchronized boolean mo57210K0() {
        return C19070s.m92447m().m98786d();
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: M0 */
    public final String mo57211M0() {
        return this.f58856b.afmaVersion;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: N0 */
    public final List mo57212N0() throws RemoteException {
        return this.f58860f.m57702d();
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: N1 */
    public final void mo57213N1(String str) {
        this.f58859e.m53919e(str);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: O2 */
    public final void mo57214O2(zzfr zzfrVar) throws RemoteException {
        this.f58861g.m56284c(this.f58855a, zzfrVar);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: Q */
    public final void mo57215Q(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43876eb)).booleanValue()) {
            C19070s.m92446l().m57524y(str);
        }
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: T0 */
    public final synchronized void mo57216T0(boolean z10) {
        C19070s.m92447m().m98785c(z10);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: X5 */
    public final void mo57217X5(ed0 ed0Var) throws RemoteException {
        this.f58860f.m57700b(ed0Var);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: Z0 */
    public final void mo57218Z0(boolean z10) throws RemoteException {
        try {
            oo3.m53964a(this.f58855a).m53965b(z10);
        } catch (IOException e10) {
            throw new RemoteException(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: a6 */
    public final /* synthetic */ void m57219a6(Runnable runnable) {
        C8690k.m45793e("Adapters must be initialized on the main thread.");
        Map mapM55211f = C19070s.m92446l().m57519t().mo98911L0().m55211f();
        if (mapM55211f.isEmpty()) {
            return;
        }
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                int i10 = C21183m1.f102850b;
                C0195o.m908g("Could not initialize rewarded ads.", th2);
                return;
            }
        }
        if (this.f58857c.m58023c()) {
            HashMap map = new HashMap();
            Iterator it = mapM55211f.values().iterator();
            while (it.hasNext()) {
                for (dg0 dg0Var : ((fg0) it.next()).f47555a) {
                    String str = dg0Var.f45935b;
                    for (String str2 : dg0Var.f45934a) {
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        if (str != null) {
                            ((List) map.get(str2)).add(str);
                        }
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                try {
                    hf2 hf2VarMo48257a = this.f58858d.mo48257a(str3, jSONObject);
                    if (hf2VarMo48257a != null) {
                        s63 s63Var = (s63) hf2VarMo48257a.f49243b;
                        if (!s63Var.m55544s() && s63Var.m55547v()) {
                            s63Var.m55548w(this.f58855a, (vg2) hf2VarMo48257a.f49244c, (List) entry.getValue());
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 45);
                            sb2.append("Initialized rewarded video mediation adapter ");
                            sb2.append(str3);
                            String string = sb2.toString();
                            int i11 = C21183m1.f102850b;
                            C0195o.m902a(string);
                        }
                    }
                } catch (a63 e10) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 56);
                    sb3.append("Failed to initialize rewarded video mediation adapter \"");
                    sb3.append(str3);
                    sb3.append("\"");
                    String string2 = sb3.toString();
                    int i12 = C21183m1.f102850b;
                    C0195o.m908g(string2, e10);
                }
            }
        }
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: b5 */
    public final void mo57220b5(String str, InterfaceC19071a interfaceC19071a) {
        String strM98817c0;
        Runnable runnable;
        Context context = this.f58855a;
        b40.m46816a(context);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44067p5)).booleanValue()) {
            try {
                C19070s.m92441g();
                strM98817c0 = C21148d2.m98817c0(context);
            } catch (RemoteException | RuntimeException e10) {
                C19070s.m92446l().m57511l(e10, "NonagonMobileAdsSettingManager_AppId");
                strM98817c0 = "";
            }
        } else {
            strM98817c0 = "";
        }
        boolean z10 = true;
        String str2 = true == TextUtils.isEmpty(strM98817c0) ? str : strM98817c0;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43942i5)).booleanValue();
        s30 s30Var = b40.f43539L1;
        boolean zBooleanValue2 = zBooleanValue | ((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue();
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            final Runnable runnable2 = (Runnable) BinderC19072b.m92463z0(interfaceC19071a);
            runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.t11
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    tf4 tf4Var = kq0.f51522f;
                    final w11 w11Var = this.f56730a;
                    final Runnable runnable3 = runnable2;
                    tf4Var.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.u11
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            w11Var.m57219a6(runnable3);
                        }
                    });
                }
            };
        } else {
            runnable = null;
            z10 = zBooleanValue2;
        }
        Runnable runnable3 = runnable;
        if (z10) {
            C19070s.m92450p().m92403a(this.f58855a, this.f58856b, str2, runnable3, this.f58865k, this.f58868n, this.f58871q, this.f58863i.m56009t());
        }
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: f */
    public final void mo57221f() {
        this.f58860f.m57699a();
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: f0 */
    public final synchronized void mo57222f0(float f10) {
        C19070s.m92447m().m98783a(f10);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: g2 */
    public final void mo57223g2(mg0 mg0Var) throws RemoteException {
        this.f58866l.m54613c(mg0Var);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: g5 */
    public final void mo57224g5(InterfaceC19071a interfaceC19071a, String str) {
        if (interfaceC19071a == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        if (context == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m904c("Context is null. Failed to open debug menu.");
        } else {
            C21206u c21206u = new C21206u(context);
            c21206u.m98989c(str);
            c21206u.m98990d(this.f58856b.afmaVersion);
            c21206u.m98988b();
        }
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: i */
    public final synchronized void mo57225i() {
        if (this.f58870p) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Mobile ads is initialized already.");
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
            C19466x.m93624c();
        }
        Context context = this.f58855a;
        b40.m46816a(context);
        C19070s.m92446l().m57509j(context, this.f58856b, this.f58868n);
        this.f58867m.m56916b();
        C19070s.m92448n().m58830a(context);
        this.f58870p = true;
        this.f58860f.m57701c();
        this.f58859e.m53915a();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43977k5)).booleanValue()) {
            this.f58862h.m47433a();
        }
        this.f58863i.m55991b();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
            kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.v11
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f58289a.m57227k();
                }
            });
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43567Mc)).booleanValue()) {
            kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.s11
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f56097a.m57226j();
                }
            });
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43887f4)).booleanValue()) {
            kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.q11
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54741a.m57228p();
                }
            });
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43611P5)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43628Q5)).booleanValue()) {
                kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.r11
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f55289a.zzc();
                    }
                });
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43871e6)).booleanValue()) {
            final b72 b72Var = this.f58869o;
            tf4 tf4Var = kq0.f51522f;
            Objects.requireNonNull(b72Var);
            tf4Var.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.p11
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    b72Var.m46856a();
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m57226j() {
        this.f58864j.m58542a(new el0());
    }

    /* JADX INFO: renamed from: k */
    public final void m57227k() {
        if (C19070s.m92446l().m57519t().mo98925d()) {
            String strMo98914P = C19070s.m92446l().m57519t().mo98914P();
            if (C19070s.m92453s().m99016e(this.f58855a, strMo98914P, this.f58856b.afmaVersion)) {
                return;
            }
            C19070s.m92446l().m57519t().mo98946w(false);
            C19070s.m92446l().m57519t().mo98941r("");
        }
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m57228p() {
        z63.m58547a(this.f58855a, true);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: w */
    public final synchronized void mo57229w() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44065p3)).booleanValue()) {
            C19070s.m92456v().m50328c();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
                C19466x.m93625d();
            }
        }
    }

    public final /* synthetic */ void zzc() {
        C19070s.m92452r().m46828c(this.f58855a, this.f58868n);
    }
}

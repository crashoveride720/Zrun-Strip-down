package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19052a;
import p657ud.C19053b;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class px1 {

    /* JADX INFO: renamed from: b */
    public final C19052a f54682b;

    /* JADX INFO: renamed from: c */
    public final Context f54683c;

    /* JADX INFO: renamed from: d */
    public final j22 f54684d;

    /* JADX INFO: renamed from: e */
    public final Executor f54685e;

    /* JADX INFO: renamed from: f */
    public final C9017gs f54686f;

    /* JADX INFO: renamed from: g */
    public final VersionInfoParcel f54687g;

    /* JADX INFO: renamed from: i */
    public final qd2 f54689i;

    /* JADX INFO: renamed from: j */
    public final nd3 f54690j;

    /* JADX INFO: renamed from: k */
    public final ce2 f54691k;

    /* JADX INFO: renamed from: l */
    public final x53 f54692l;

    /* JADX INFO: renamed from: m */
    public final gd1 f54693m;

    /* JADX INFO: renamed from: n */
    public InterfaceFutureC16850n f54694n;

    /* JADX INFO: renamed from: a */
    public final cx1 f54681a = new cx1();

    /* JADX INFO: renamed from: h */
    public final yb0 f54688h = new yb0();

    public px1(nx1 nx1Var) {
        this.f54683c = nx1Var.m53640b();
        this.f54685e = nx1Var.m53643e();
        this.f54686f = nx1Var.m53644f();
        this.f54687g = nx1Var.m53645g();
        this.f54682b = nx1Var.m53639a();
        this.f54689i = nx1Var.m53642d();
        this.f54690j = nx1Var.m53646h();
        this.f54684d = nx1Var.m53641c();
        this.f54691k = nx1Var.m53647i();
        this.f54692l = nx1Var.m53648j();
        this.f54693m = nx1Var.m53649k();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m54459a() {
        String str = (String) C19327a0.m93451c().m58502d(b40.f43678T4);
        C9017gs c9017gs = this.f54686f;
        C19052a c19052a = this.f54682b;
        ce2 ce2Var = this.f54691k;
        InterfaceFutureC16850n interfaceFutureC16850nM51328k = jf4.m51328k(jw0.m51504b(this.f54683c, this.f54687g, str, c9017gs, c19052a, ce2Var, this.f54692l, this.f54684d), new x54() { // from class: com.google.android.gms.internal.ads.mx1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                sv0 sv0Var = (sv0) obj;
                this.f52911a.m54467i(sv0Var);
                return sv0Var;
            }
        }, this.f54685e);
        this.f54694n = interfaceFutureC16850nM51328k;
        nq0.m53596a(interfaceFutureC16850nM51328k, "NativeJavascriptExecutor.initializeEngine", kq0.f51524h);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m54460b() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f54694n;
        if (interfaceFutureC16850n == null) {
            return;
        }
        jf4.m51336s(interfaceFutureC16850n, new dx1(this), this.f54685e);
        this.f54694n = null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized InterfaceFutureC16850n m54461c(final String str, final JSONObject jSONObject) {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f54694n;
        if (interfaceFutureC16850n == null) {
            return jf4.m51318a(null);
        }
        return jf4.m51327j(interfaceFutureC16850n, new pe4() { // from class: com.google.android.gms.internal.ads.lx1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f52324a.m54468j(str, jSONObject, (sv0) obj);
            }
        }, this.f54685e);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m54462d(String str, eb0 eb0Var) {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f54694n;
        if (interfaceFutureC16850n == null) {
            return;
        }
        jf4.m51336s(interfaceFutureC16850n, new ex1(this, str, eb0Var), this.f54685e);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m54463e(String str, eb0 eb0Var) {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f54694n;
        if (interfaceFutureC16850n == null) {
            return;
        }
        jf4.m51336s(interfaceFutureC16850n, new fx1(this, str, eb0Var), this.f54685e);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m54464f(String str, Map map) {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f54694n;
        if (interfaceFutureC16850n == null) {
            return;
        }
        jf4.m51336s(interfaceFutureC16850n, new hx1(this, "sendMessageToNativeJs", map), this.f54685e);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m54465g(z43 z43Var, c53 c53Var, r41 r41Var) {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f54694n;
        if (interfaceFutureC16850n == null) {
            return;
        }
        jf4.m51336s(interfaceFutureC16850n, new ix1(this, z43Var, c53Var, r41Var), this.f54685e);
    }

    /* JADX INFO: renamed from: h */
    public final void m54466h(WeakReference weakReference, String str, eb0 eb0Var) {
        m54462d(str, new ox1(this, weakReference, str, eb0Var, null));
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ sv0 m54467i(sv0 sv0Var) {
        sv0Var.mo54429h1("/result", this.f54688h);
        tx0 tx0VarMo54418b0 = sv0Var.mo54418b0();
        C19053b c19053b = new C19053b(this.f54683c, null, null);
        gd1 gd1Var = this.f54693m;
        qd2 qd2Var = this.f54689i;
        nd3 nd3Var = this.f54690j;
        j22 j22Var = this.f54684d;
        cx1 cx1Var = this.f54681a;
        tx0VarMo54418b0.mo48893I(null, cx1Var, cx1Var, cx1Var, cx1Var, false, null, c19053b, null, null, qd2Var, nd3Var, j22Var, null, null, null, null, null, null, null, null, null, gd1Var);
        return sv0Var;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceFutureC16850n m54468j(String str, JSONObject jSONObject, sv0 sv0Var) {
        return this.f54688h.m58182c(sv0Var, str, jSONObject);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ cx1 m54469k() {
        return this.f54681a;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ j22 m54470l() {
        return this.f54684d;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ qd2 m54471m() {
        return this.f54689i;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ nd3 m54472n() {
        return this.f54690j;
    }
}

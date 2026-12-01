package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class z51 implements InterfaceC9356pw {

    /* JADX INFO: renamed from: a */
    public sv0 f60810a;

    /* JADX INFO: renamed from: b */
    public final Executor f60811b;

    /* JADX INFO: renamed from: c */
    public final l51 f60812c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18466e f60813d;

    /* JADX INFO: renamed from: e */
    public boolean f60814e = false;

    /* JADX INFO: renamed from: f */
    public boolean f60815f = false;

    /* JADX INFO: renamed from: g */
    public final o51 f60816g = new o51();

    public z51(Executor executor, l51 l51Var, InterfaceC18466e interfaceC18466e) {
        this.f60811b = executor;
        this.f60812c = l51Var;
        this.f60813d = interfaceC18466e;
    }

    /* JADX INFO: renamed from: j */
    private final void m58518j() {
        try {
            final JSONObject jSONObjectMo51304b = this.f60812c.mo51304b(this.f60816g);
            if (this.f60810a != null) {
                this.f60811b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.y51
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f60098a.m58523i(jSONObjectMo51304b);
                    }
                });
            }
        } catch (JSONException e10) {
            C21183m1.m98903l("Failed to call video active view js", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        boolean z10 = this.f60815f ? false : c9318ow.f54092j;
        o51 o51Var = this.f60816g;
        o51Var.f53666a = z10;
        o51Var.f53669d = this.f60813d.mo89627a();
        o51Var.f53671f = c9318ow;
        if (this.f60814e) {
            m58518j();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m58519a(sv0 sv0Var) {
        this.f60810a = sv0Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m58520e() {
        this.f60814e = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m58521g() {
        this.f60814e = true;
        m58518j();
    }

    /* JADX INFO: renamed from: h */
    public final void m58522h(boolean z10) {
        this.f60815f = z10;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m58523i(JSONObject jSONObject) {
        String string = jSONObject.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 31);
        sb2.append("Calling AFMA_updateActiveView(");
        sb2.append(string);
        sb2.append(")");
        String string2 = sb2.toString();
        int i10 = C21183m1.f102850b;
        C0195o.m902a(string2);
        this.f60810a.mo49204e("AFMA_updateActiveView", jSONObject);
    }
}

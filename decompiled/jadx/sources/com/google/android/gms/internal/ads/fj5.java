package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fj5 implements InterfaceC9659y0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f47617a;

    /* JADX INFO: renamed from: b */
    public final oq5 f47618b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ hj5 f47619c;

    public fj5(hj5 hj5Var, oq5 oq5Var) {
        Objects.requireNonNull(hj5Var);
        this.f47619c = hj5Var;
        this.f47617a = new HashMap();
        this.f47618b = oq5Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: a */
    public final synchronized void mo49009a(InterfaceC9622x0 interfaceC9622x0) {
        this.f47619c.m50368k().mo49009a(interfaceC9622x0);
        while (interfaceC9622x0 != null) {
            m49299c(interfaceC9622x0.mo57656j());
            interfaceC9622x0 = interfaceC9622x0.mo57655i();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: b */
    public final synchronized void mo49010b(C9584w0 c9584w0) {
        this.f47619c.m50368k().mo49010b(c9584w0);
        m49299c(c9584w0);
    }

    /* JADX INFO: renamed from: c */
    public final void m49299c(C9584w0 c9584w0) {
        oq5 oq5Var = (oq5) this.f47617a.remove(c9584w0);
        oq5Var.getClass();
        gj5 gj5Var = (gj5) this.f47619c.m50369l().get(oq5Var);
        if (gj5Var != null) {
            gj5Var.m49748b();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: j */
    public final synchronized void mo49015j() {
        this.f47619c.m50368k().mo49015j();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: k */
    public final synchronized C9584w0 mo49016k() {
        C9584w0 c9584w0Mo49016k;
        hj5 hj5Var = this.f47619c;
        C8951f1 c8951f1M50368k = hj5Var.m50368k();
        HashMap map = this.f47617a;
        c9584w0Mo49016k = c8951f1M50368k.mo49016k();
        oq5 oq5Var = this.f47618b;
        map.put(c9584w0Mo49016k, oq5Var);
        gj5 gj5Var = (gj5) hj5Var.m50369l().get(oq5Var);
        if (gj5Var != null) {
            gj5Var.m49747a();
        }
        return c9584w0Mo49016k;
    }
}

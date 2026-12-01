package com.google.android.gms.internal.ads;

import p604rd.InterfaceC18100i;
import p604rd.InterfaceC18101j;

/* JADX INFO: loaded from: classes4.dex */
public final class q90 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18101j f54873a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18100i f54874b;

    /* JADX INFO: renamed from: c */
    public l80 f54875c;

    public q90(InterfaceC18101j interfaceC18101j, InterfaceC18100i interfaceC18100i) {
        this.f54873a = interfaceC18101j;
        this.f54874b = interfaceC18100i;
    }

    /* JADX INFO: renamed from: a */
    public final x80 m54632a() {
        return new p90(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final u80 m54633b() {
        if (this.f54874b == null) {
            return null;
        }
        return new o90(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC18101j m54634c() {
        return this.f54873a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC18100i m54635d() {
        return this.f54874b;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final synchronized l80 m54636e(k80 k80Var) {
        l80 l80Var = this.f54875c;
        if (l80Var != null) {
            return l80Var;
        }
        l80 l80Var2 = new l80(k80Var);
        this.f54875c = l80Var2;
        return l80Var2;
    }
}

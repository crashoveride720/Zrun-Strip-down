package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Objects;
import p657ud.C19070s;
import p781zd.AbstractC21138b0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class sp0 extends AbstractC21138b0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wp0 f56536c;

    public sp0(wp0 wp0Var) {
        Objects.requireNonNull(wp0Var);
        this.f56536c = wp0Var;
    }

    @Override // p781zd.AbstractC21138b0
    /* JADX INFO: renamed from: a */
    public final void mo54001a() {
        wp0 wp0Var = this.f56536c;
        e40 e40Var = new e40(wp0Var.m57500a(), wp0Var.m57501b().afmaVersion);
        synchronized (wp0Var.m57499D()) {
            try {
                C19070s.m92451q();
                h40.m50159a(wp0Var.m57502c(), e40Var);
            } catch (IllegalArgumentException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m908g("Cannot config CSI reporter.", e10);
            }
        }
    }
}

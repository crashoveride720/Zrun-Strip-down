package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.InterfaceC19058g;

/* JADX INFO: loaded from: classes4.dex */
public final class rk2 implements InterfaceC19058g {

    /* JADX INFO: renamed from: a */
    public final pe1 f55663a;

    /* JADX INFO: renamed from: b */
    public final jf1 f55664b;

    /* JADX INFO: renamed from: c */
    public final in1 f55665c;

    /* JADX INFO: renamed from: d */
    public final an1 f55666d;

    /* JADX INFO: renamed from: e */
    public final p51 f55667e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f55668f = new AtomicBoolean(false);

    public rk2(pe1 pe1Var, jf1 jf1Var, in1 in1Var, an1 an1Var, p51 p51Var) {
        this.f55663a = pe1Var;
        this.f55664b = jf1Var;
        this.f55665c = in1Var;
        this.f55666d = an1Var;
        this.f55667e = p51Var;
    }

    @Override // p657ud.InterfaceC19058g
    /* JADX INFO: renamed from: a */
    public final synchronized void mo47828a(View view) {
        if (this.f55668f.compareAndSet(false, true)) {
            this.f55667e.mo46223F();
            this.f55666d.m46347R0(view);
        }
    }

    @Override // p657ud.InterfaceC19058g
    /* JADX INFO: renamed from: p */
    public final void mo47830p() {
        if (this.f55668f.get()) {
            this.f55663a.mo45060B();
        }
    }

    @Override // p657ud.InterfaceC19058g
    public final void zzc() {
        if (this.f55668f.get()) {
            this.f55664b.m51305k();
            this.f55665c.m50772k();
        }
    }
}

package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;
import p657ud.InterfaceC19058g;

/* JADX INFO: loaded from: classes4.dex */
public final class vk2 implements InterfaceC19058g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f58547a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ l53 f58548b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ z43 f58549c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ cl2 f58550d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ xk2 f58551e;

    public vk2(xk2 xk2Var, qq0 qq0Var, l53 l53Var, z43 z43Var, cl2 cl2Var) {
        this.f58547a = qq0Var;
        this.f58548b = l53Var;
        this.f58549c = z43Var;
        this.f58550d = cl2Var;
        Objects.requireNonNull(xk2Var);
        this.f58551e = xk2Var;
    }

    @Override // p657ud.InterfaceC19058g
    /* JADX INFO: renamed from: a */
    public final void mo47828a(View view) {
        cl2 cl2Var = this.f58550d;
        this.f58547a.m54791c(this.f58551e.m57891d().m50382a(this.f58548b, this.f58549c, view, cl2Var));
    }

    @Override // p657ud.InterfaceC19058g
    /* JADX INFO: renamed from: p */
    public final void mo47830p() {
    }

    @Override // p657ud.InterfaceC19058g
    public final void zzc() {
    }
}

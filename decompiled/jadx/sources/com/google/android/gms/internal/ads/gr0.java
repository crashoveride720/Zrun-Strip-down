package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class gr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48485a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f48486b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lr0 f48487c;

    public gr0(lr0 lr0Var, int i10, int i11) {
        this.f48485a = i10;
        this.f48486b = i11;
        Objects.requireNonNull(lr0Var);
        this.f48487c = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr0 lr0Var = this.f48487c;
        if (lr0Var.m52429I() != null) {
            lr0Var.m52429I().mo53077a(this.f48485a, this.f48486b);
        }
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ lr0 f47710a;

    public fr0(lr0 lr0Var) {
        Objects.requireNonNull(lr0Var);
        this.f47710a = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr0 lr0Var = this.f47710a;
        if (lr0Var.m52429I() != null) {
            lr0Var.m52429I().mo53082k();
        }
    }
}

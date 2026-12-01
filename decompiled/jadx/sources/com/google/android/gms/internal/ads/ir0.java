package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ir0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ lr0 f50038a;

    public ir0(lr0 lr0Var) {
        Objects.requireNonNull(lr0Var);
        this.f50038a = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr0 lr0Var = this.f50038a;
        if (lr0Var.m52429I() != null) {
            if (!lr0Var.m52430J()) {
                lr0Var.m52429I().mo53075J0();
                lr0Var.m52431K(true);
            }
            lr0Var.m52429I().zzc();
        }
    }
}

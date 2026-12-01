package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class dr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ lr0 f46138a;

    public dr0(lr0 lr0Var) {
        Objects.requireNonNull(lr0Var);
        this.f46138a = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr0 lr0Var = this.f46138a;
        if (lr0Var.m52429I() != null) {
            lr0Var.m52429I().mo53080i();
        }
    }
}

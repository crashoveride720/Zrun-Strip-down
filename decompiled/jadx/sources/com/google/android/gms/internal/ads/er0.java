package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class er0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f47089a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f47090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lr0 f47091c;

    public er0(lr0 lr0Var, String str, String str2) {
        this.f47089a = str;
        this.f47090b = str2;
        Objects.requireNonNull(lr0Var);
        this.f47091c = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr0 lr0Var = this.f47091c;
        if (lr0Var.m52429I() != null) {
            lr0Var.m52429I().mo53079c(this.f47089a, this.f47090b);
        }
    }
}

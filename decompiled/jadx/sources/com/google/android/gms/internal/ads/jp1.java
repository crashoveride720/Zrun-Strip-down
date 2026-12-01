package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class jp1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final mo1 f50929a;

    /* JADX INFO: renamed from: b */
    public final bi5 f50930b;

    public jp1(mo1 mo1Var, bi5 bi5Var) {
        this.f50929a = mo1Var;
        this.f50930b = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static jp1 m51448a(mo1 mo1Var, bi5 bi5Var) {
        return new jp1(mo1Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return this.f50929a.m53048g((Executor) this.f50930b.mo45900p());
    }
}

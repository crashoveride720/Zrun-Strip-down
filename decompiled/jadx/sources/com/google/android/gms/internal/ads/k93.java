package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class k93 {

    /* JADX INFO: renamed from: a */
    public final Runnable f51247a;

    /* JADX INFO: renamed from: b */
    public final long f51248b;

    /* JADX INFO: renamed from: c */
    public ScheduledFuture f51249c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ l93 f51250d;

    public k93(l93 l93Var, Runnable runnable, long j10) {
        Objects.requireNonNull(l93Var);
        this.f51250d = l93Var;
        this.f51247a = runnable;
        this.f51248b = j10;
    }
}

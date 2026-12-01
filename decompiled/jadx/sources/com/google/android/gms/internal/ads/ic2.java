package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class ic2 {

    /* JADX INFO: renamed from: a */
    public final ec2 f49834a;

    /* JADX INFO: renamed from: b */
    public final tf4 f49835b;

    public ic2(ec2 ec2Var, tf4 tf4Var) {
        this.f49834a = ec2Var;
        this.f49835b = tf4Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m50668a(h93 h93Var) {
        final ec2 ec2Var = this.f49834a;
        Objects.requireNonNull(ec2Var);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.hc2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return ec2Var.getWritableDatabase();
            }
        };
        tf4 tf4Var = this.f49835b;
        jf4.m51336s(tf4Var.submit(callable), new gc2(this, h93Var), tf4Var);
    }
}

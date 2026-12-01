package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cy0 extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f45591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ dy0 f45592b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy0(dy0 dy0Var, Runnable runnable, String str, Runnable runnable2) {
        super(runnable, str);
        this.f45591a = runnable2;
        Objects.requireNonNull(dy0Var);
        this.f45592b = dy0Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f45592b.m48430a());
        this.f45591a.run();
    }
}

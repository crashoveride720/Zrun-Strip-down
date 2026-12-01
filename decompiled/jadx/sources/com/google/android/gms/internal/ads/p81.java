package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class p81 implements InterfaceC9356pw {

    /* JADX INFO: renamed from: a */
    public final sv0 f54274a;

    /* JADX INFO: renamed from: b */
    public final Executor f54275b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f54276c = new AtomicReference();

    public p81(sv0 sv0Var, Executor executor) {
        this.f54274a = sv0Var;
        this.f54275b = executor;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final synchronized void mo46348V(C9318ow c9318ow) {
        final sv0 sv0Var = this.f54274a;
        if (sv0Var != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44238ye)).booleanValue()) {
                boolean z10 = c9318ow.f54092j;
                AtomicReference atomicReference = this.f54276c;
                if (z10) {
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        this.f54275b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.o81
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                sv0Var.onResume();
                            }
                        });
                    }
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference.getAndSet(bool2))) {
                        this.f54275b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.n81
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                sv0Var.onPause();
                            }
                        });
                    }
                }
            }
        }
    }
}

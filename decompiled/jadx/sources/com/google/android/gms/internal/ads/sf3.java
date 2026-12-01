package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class sf3 {

    /* JADX INFO: renamed from: a */
    public final re3 f56413a;

    /* JADX INFO: renamed from: b */
    public final m12 f56414b;

    /* JADX INFO: renamed from: c */
    public final m12 f56415c;

    /* JADX INFO: renamed from: d */
    public boolean f56416d;

    /* JADX INFO: renamed from: e */
    public boolean f56417e;

    public sf3(Context context, Looper looper, zp1 zp1Var) {
        this.f56413a = new re3(context.getApplicationContext());
        this.f56414b = zp1Var.mo49555a(looper, null);
        this.f56415c = zp1Var.mo49555a(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m55647h(boolean z10, boolean z11) {
        return z10 && z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m55648a(boolean z10) {
        if (this.f56416d == z10) {
            return;
        }
        this.f56416d = z10;
        m55653g(z10, this.f56417e);
    }

    /* JADX INFO: renamed from: b */
    public final void m55649b(boolean z10) {
        if (this.f56417e == z10) {
            return;
        }
        this.f56417e = z10;
        if (this.f56416d) {
            m55653g(true, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m55650c(final AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            final re3 re3Var = this.f56413a;
            new Thread(new Runnable() { // from class: com.google.android.gms.internal.ads.qd3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    re3Var.m55104a(atomicBoolean);
                }
            }, "ExoPlayer:WakeLockManager").start();
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m55651d(AtomicBoolean atomicBoolean, boolean z10, boolean z11) {
        atomicBoolean.set(false);
        this.f56413a.m55105b(z10, z11);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m55652e(boolean z10, boolean z11) {
        this.f56413a.m55105b(z10, z11);
    }

    /* JADX INFO: renamed from: g */
    public final void m55653g(final boolean z10, final boolean z11) {
        if (m55647h(z10, z11)) {
            this.f56414b.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.ob3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f53772a.m55652e(z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f56415c.mo50596l(new Runnable() { // from class: com.google.android.gms.internal.ads.pc3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f54410a.m55650c(atomicBoolean);
            }
        }, 1000L);
        this.f56414b.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.na3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f53225a.m55651d(atomicBoolean, z10, z11);
            }
        });
    }
}

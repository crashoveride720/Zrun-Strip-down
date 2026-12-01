package com.google.android.gms.internal.ads;

import android.app.Activity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class oz1 {

    /* JADX INFO: renamed from: a */
    public final bn3 f54129a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f54130b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f54131c = new AtomicBoolean(false);

    public oz1(bn3 bn3Var) {
        this.f54129a = bn3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m54056a(C9207lx c9207lx) {
        this.f54131c.set(true);
        c9207lx.m52522g(this);
        this.f54129a.mo47167k();
    }

    /* JADX INFO: renamed from: b */
    public final void m54057b(String str) {
        if (y64.m58147c(str) || !this.f54131c.get() || this.f54130b.getAndSet(true)) {
            return;
        }
        this.f54129a.mo47168o(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m54058c() {
        if (this.f54130b.get()) {
            this.f54129a.mo47164e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m54059d() {
        if (this.f54130b.getAndSet(false)) {
            this.f54129a.mo47165i();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m54060e(Activity activity) {
        if (this.f54130b.get()) {
            this.f54129a.mo47166j();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m54061f(Activity activity) {
        if (this.f54130b.get()) {
            this.f54129a.zzc();
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m54062g(Activity activity) {
        if (!this.f54130b.getAndSet(false)) {
            return false;
        }
        this.f54129a.mo47163G0();
        return false;
    }
}

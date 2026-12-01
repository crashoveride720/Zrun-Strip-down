package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class bg2 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f44446a;

    /* JADX INFO: renamed from: b */
    public final Executor f44447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ fk2 f44448c;

    public bg2(fk2 fk2Var, zd2 zd2Var, Executor executor) {
        Objects.requireNonNull(fk2Var);
        this.f44448c = fk2Var;
        this.f44446a = new WeakReference(zd2Var);
        this.f44447b = executor;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m46958a() {
        return this.f44446a.get() == null;
    }

    /* JADX INFO: renamed from: b */
    public final void m46959b() {
        this.f44447b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.af2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42730a.m46960c();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m46960c() {
        zd2 zd2Var = (zd2) this.f44446a.get();
        if (zd2Var != null) {
            zd2Var.mo49538a(this.f44448c.m49328c());
        }
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p306ef.AbstractC13350i;
import p306ef.C13353l;
import p306ef.InterfaceC13347f;

/* JADX INFO: loaded from: classes4.dex */
public final class lk3 {

    /* JADX INFO: renamed from: a */
    public final Context f52054a;

    /* JADX INFO: renamed from: b */
    public final Executor f52055b;

    /* JADX INFO: renamed from: c */
    public final tj3 f52056c;

    /* JADX INFO: renamed from: d */
    public final kk3 f52057d;

    /* JADX INFO: renamed from: e */
    public AbstractC13350i f52058e;

    public lk3(Context context, Executor executor, tj3 tj3Var, vj3 vj3Var, hk3 hk3Var) {
        this.f52054a = context;
        this.f52055b = executor;
        this.f52056c = tj3Var;
        this.f52057d = hk3Var;
    }

    /* JADX INFO: renamed from: a */
    public static lk3 m52338a(Context context, Executor executor, tj3 tj3Var, vj3 vj3Var) {
        final lk3 lk3Var = new lk3(context, executor, tj3Var, vj3Var, new hk3());
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.jk3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f50872a.m52340c();
            }
        };
        Executor executor2 = lk3Var.f52055b;
        lk3Var.f52058e = C13353l.m71781a(executor2, callable).mo71756d(executor2, new InterfaceC13347f() { // from class: com.google.android.gms.internal.ads.ik3
            @Override // p306ef.InterfaceC13347f
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo50750a(Exception exc) {
                this.f49956a.m52341d(exc);
            }
        });
        return lk3Var;
    }

    /* JADX INFO: renamed from: b */
    public final C9572vp m52339b() {
        kk3 kk3Var = this.f52057d;
        AbstractC13350i abstractC13350i = this.f52058e;
        return !abstractC13350i.mo71765m() ? kk3Var.mo50377k() : (C9572vp) abstractC13350i.mo71762j();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9572vp m52340c() throws PackageManager.NameNotFoundException {
        Context context = this.f52054a;
        return ck3.m47819a(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m52341d(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        this.f52056c.mo56156c(2025, -1L, exc);
    }
}

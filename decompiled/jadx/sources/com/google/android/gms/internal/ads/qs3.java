package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class qs3 implements qr3 {

    /* JADX INFO: renamed from: a */
    public final np3 f55147a;

    /* JADX INFO: renamed from: b */
    public final ms3 f55148b;

    /* JADX INFO: renamed from: c */
    public final gs3 f55149c;

    /* JADX INFO: renamed from: d */
    public final ExecutorService f55150d;

    /* JADX INFO: renamed from: e */
    public final a34 f55151e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference f55152f = new AtomicReference();

    public qs3(np3 np3Var, ms3 ms3Var, gs3 gs3Var, ExecutorService executorService, a34 a34Var) {
        this.f55147a = np3Var;
        this.f55148b = ms3Var;
        this.f55149c = gs3Var;
        this.f55150d = executorService;
        this.f55151e = a34Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m54835a(Context context) {
        return ((fs3) this.f55152f.get()).mo46668a(context);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m54836b(Context context, String str, View view, Activity activity) {
        return ((fs3) this.f55152f.get()).mo46669b(context, null, view, activity);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m54837c(Context context, String str, View view, Activity activity) {
        return ((fs3) this.f55152f.get()).mo46670c(context, str, view, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m54838d(InputEvent inputEvent) {
        fs3 fs3Var = (fs3) this.f55152f.get();
        if (fs3Var == null) {
            this.f55151e.m46006b(54);
        } else {
            fs3Var.mo46671d(inputEvent);
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ fs3 m54839e(fs3 fs3Var) {
        this.f55152f.set(fs3Var);
        return fs3Var;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ gs3 m54840f() {
        return this.f55149c;
    }

    /* JADX INFO: renamed from: g */
    public final int m54841g() {
        fs3 fs3Var = (fs3) this.f55152f.get();
        if (fs3Var == null) {
            return 1;
        }
        return fs3Var.mo46672e();
    }

    @Override // com.google.android.gms.internal.ads.qr3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46564k() {
        ms3 ms3Var = this.f55148b;
        np3 np3Var = this.f55147a;
        ze4 ze4Var = (ze4) jf4.m51328k(ze4.m58686C(ms3Var.m53109b(np3Var.m53577s0(), np3Var.m53583y0())), new x54() { // from class: com.google.android.gms.internal.ads.ps3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                fs3 fs3Var = (fs3) obj;
                this.f54630a.m54839e(fs3Var);
                return fs3Var;
            }
        }, ag4.m46226a());
        jf4.m51336s(ze4Var, new os3(this), this.f55150d);
        return ze4Var;
    }
}

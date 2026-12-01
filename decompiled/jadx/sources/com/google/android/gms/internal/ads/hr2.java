package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class hr2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f49437a;

    /* JADX INFO: renamed from: b */
    public final c02 f49438b;

    /* JADX INFO: renamed from: c */
    public final String f49439c;

    /* JADX INFO: renamed from: d */
    public final t53 f49440d;

    public hr2(tf4 tf4Var, c02 c02Var, t53 t53Var, String str) {
        this.f49437a = tf4Var;
        this.f49438b = c02Var;
        this.f49440d = t53Var;
        this.f49439c = str;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ir2 m50422a() {
        t53 t53Var = this.f49440d;
        c02 c02Var = this.f49438b;
        return new ir2(c02Var.m47434b(t53Var.f56830g, this.f49439c), c02Var.m47435c());
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f49437a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.gr2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f48489a.m50422a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 17;
    }
}

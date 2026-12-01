package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class tg2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f57006a;

    /* JADX INFO: renamed from: b */
    public final bi5 f57007b;

    /* JADX INFO: renamed from: c */
    public final bi5 f57008c;

    /* JADX INFO: renamed from: d */
    public final bi5 f57009d;

    /* JADX INFO: renamed from: e */
    public final bi5 f57010e;

    public tg2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f57006a = bi5Var;
        this.f57007b = bi5Var2;
        this.f57008c = bi5Var3;
        this.f57009d = bi5Var4;
        this.f57010e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static tg2 m56130a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new tg2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new sg2((Context) this.f57006a.mo45900p(), (Executor) this.f57007b.mo45900p(), (qp1) this.f57008c.mo45900p(), (y43) this.f57009d.mo45900p(), (j22) this.f57010e.mo45900p());
    }
}

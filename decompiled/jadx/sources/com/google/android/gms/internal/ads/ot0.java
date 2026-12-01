package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.AbstractC21138b0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class ot0 extends AbstractC21138b0 {

    /* JADX INFO: renamed from: c */
    public final is0 f54044c;

    /* JADX INFO: renamed from: d */
    public final xt0 f54045d;

    /* JADX INFO: renamed from: e */
    public final String f54046e;

    /* JADX INFO: renamed from: f */
    public final String[] f54047f;

    public ot0(is0 is0Var, xt0 xt0Var, String str, String[] strArr) {
        this.f54044c = is0Var;
        this.f54045d = xt0Var;
        this.f54046e = str;
        this.f54047f = strArr;
        C19070s.m92436b().m54381h(this);
    }

    @Override // p781zd.AbstractC21138b0
    /* JADX INFO: renamed from: a */
    public final void mo54001a() {
        try {
            this.f54045d.mo50036e(this.f54046e, this.f54047f);
        } finally {
            C21148d2.f102776l.post(new mt0(this));
        }
    }

    @Override // p781zd.AbstractC21138b0
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo54002b() {
        return (((Boolean) C19327a0.m93451c().m58502d(b40.f43608P2)).booleanValue() && (this.f54045d instanceof gu0)) ? kq0.f51522f.submit(new Callable() { // from class: com.google.android.gms.internal.ads.nt0
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f53512a.m54004e();
            }
        }) : super.mo54002b();
    }

    /* JADX INFO: renamed from: d */
    public final String m54003d() {
        return this.f54046e;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Boolean m54004e() {
        return Boolean.valueOf(this.f54045d.mo50037f(this.f54046e, this.f54047f, this));
    }
}

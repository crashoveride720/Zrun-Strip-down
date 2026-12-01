package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class zf0 {

    /* JADX INFO: renamed from: a */
    public final bf0 f61050a;

    /* JADX INFO: renamed from: b */
    public InterfaceFutureC16850n f61051b;

    public zf0(bf0 bf0Var) {
        this.f61050a = bf0Var;
    }

    /* JADX INFO: renamed from: a */
    public final cg0 m58687a(String str, jf0 jf0Var, if0 if0Var) {
        m58690d();
        return new cg0(this.f61051b, "google.afma.activeView.handleUpdate", jf0Var, if0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m58688b(final String str, final eb0 eb0Var) {
        m58690d();
        this.f61051b = jf4.m51327j(this.f61051b, new pe4() { // from class: com.google.android.gms.internal.ads.wf0
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                cf0 cf0Var = (cf0) obj;
                cf0Var.mo47772o(str, eb0Var);
                return jf4.m51318a(cf0Var);
            }
        }, kq0.f51524h);
    }

    /* JADX INFO: renamed from: c */
    public final void m58689c(final String str, final eb0 eb0Var) {
        this.f61051b = jf4.m51328k(this.f61051b, new x54() { // from class: com.google.android.gms.internal.ads.xf0
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                cf0 cf0Var = (cf0) obj;
                cf0Var.mo47771k(str, eb0Var);
                return cf0Var;
            }
        }, kq0.f51524h);
    }

    /* JADX INFO: renamed from: d */
    public final void m58690d() {
        if (this.f61051b == null) {
            final qq0 qq0Var = new qq0();
            this.f61051b = qq0Var;
            this.f61050a.m46941b(null).m57934a(new uq0() { // from class: com.google.android.gms.internal.ads.yf0
                @Override // com.google.android.gms.internal.ads.uq0
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo51783a(Object obj) {
                    qq0Var.m54791c((cf0) obj);
                }
            }, new sq0() { // from class: com.google.android.gms.internal.ads.vf0
                @Override // com.google.android.gms.internal.ads.sq0
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ void mo52275k() {
                    qq0Var.m54792d(new ff0("Cannot get Javascript Engine"));
                }
            });
        }
    }
}

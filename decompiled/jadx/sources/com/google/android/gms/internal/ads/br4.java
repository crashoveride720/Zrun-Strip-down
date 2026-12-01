package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class br4 {

    /* JADX INFO: renamed from: b */
    public static final br4 f44665b = (br4) es4.m48848a(new ds4() { // from class: com.google.android.gms.internal.ads.ar4
        @Override // com.google.android.gms.internal.ads.ds4
        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object mo46498k() throws GeneralSecurityException {
            br4 br4Var = new br4();
            br4Var.m47230b(new bq4(hq4.class, new cq4() { // from class: com.google.android.gms.internal.ads.yq4
                @Override // com.google.android.gms.internal.ads.cq4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
                    return ((hq4) gh4Var).m50419c(mi4Var);
                }
            }));
            br4Var.m47232d(new gr4(iq4.class, ei4.class, new hr4() { // from class: com.google.android.gms.internal.ads.zq4
                @Override // com.google.android.gms.internal.ads.hr4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
                    return ((iq4) yh4Var).m50825b();
                }
            }));
            return br4Var;
        }
    });

    /* JADX INFO: renamed from: a */
    public final AtomicReference f44666a = new AtomicReference(new bs4(new as4(), null));

    /* JADX INFO: renamed from: a */
    public static br4 m47229a() {
        return f44665b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m47230b(dq4 dq4Var) throws GeneralSecurityException {
        AtomicReference atomicReference = this.f44666a;
        as4 as4Var = new as4((bs4) atomicReference.get());
        as4Var.m46565a(dq4Var);
        atomicReference.set(new bs4(as4Var, null));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m47231c(aq4 aq4Var) throws GeneralSecurityException {
        AtomicReference atomicReference = this.f44666a;
        as4 as4Var = new as4((bs4) atomicReference.get());
        as4Var.m46566b(aq4Var);
        atomicReference.set(new bs4(as4Var, null));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m47232d(ir4 ir4Var) throws GeneralSecurityException {
        AtomicReference atomicReference = this.f44666a;
        as4 as4Var = new as4((bs4) atomicReference.get());
        as4Var.m46567c(ir4Var);
        atomicReference.set(new bs4(as4Var, null));
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m47233e(fr4 fr4Var) throws GeneralSecurityException {
        AtomicReference atomicReference = this.f44666a;
        as4 as4Var = new as4((bs4) atomicReference.get());
        as4Var.m46568d(fr4Var);
        atomicReference.set(new bs4(as4Var, null));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m47234f(ci4 ci4Var) {
        return ((bs4) this.f44666a.get()).m47271e(ci4Var);
    }

    /* JADX INFO: renamed from: g */
    public final gh4 m47235g(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        return ((bs4) this.f44666a.get()).mo47267a(ci4Var, mi4Var);
    }

    /* JADX INFO: renamed from: h */
    public final ci4 m47236h(gh4 gh4Var, mi4 mi4Var) throws GeneralSecurityException {
        return ((bs4) this.f44666a.get()).mo47269c(gh4Var, mi4Var);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m47237i(ei4 ei4Var) {
        return ((bs4) this.f44666a.get()).m47272f(ei4Var);
    }

    /* JADX INFO: renamed from: j */
    public final yh4 m47238j(ei4 ei4Var) throws GeneralSecurityException {
        return ((bs4) this.f44666a.get()).mo47270d(ei4Var);
    }

    /* JADX INFO: renamed from: k */
    public final ei4 m47239k(yh4 yh4Var) throws GeneralSecurityException {
        return ((bs4) this.f44666a.get()).mo47268b(yh4Var);
    }
}

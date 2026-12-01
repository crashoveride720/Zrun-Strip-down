package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import com.umeng.ccg.C11902a;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p559pd.InterfaceC17454d;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p680vd.InterfaceC19371h0;
import p680vd.InterfaceC19384j1;
import p680vd.InterfaceC19389k0;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19426q1;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class vm2 implements InterfaceC17454d, ai1, gg1, ue1, lf1, InterfaceC19326a, re1, kh1, hf1, gn1 {

    /* JADX INFO: renamed from: j */
    public final j22 f58643j;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f58634a = new AtomicReference();

    /* JADX INFO: renamed from: b */
    public final AtomicReference f58635b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f58636c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f58637d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f58638e = new AtomicReference();

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f58639f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f58640g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f58641h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public final AtomicReference f58642i = new AtomicReference();

    /* JADX INFO: renamed from: k */
    public final BlockingQueue f58644k = new ArrayBlockingQueue(((Integer) C19327a0.m93451c().m58502d(b40.f43359Aa)).intValue());

    public vm2(j22 j22Var) {
        this.f58643j = j22Var;
    }

    /* JADX INFO: renamed from: f */
    private final void m57014f() {
        if (this.f58640g.get() && this.f58641h.get()) {
            BlockingQueue<Pair> blockingQueue = this.f58644k;
            for (final Pair pair : blockingQueue) {
                c23.m47563a(this.f58635b, new b23() { // from class: com.google.android.gms.internal.ads.em2
                    @Override // com.google.android.gms.internal.ads.b23
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                        Pair pair2 = pair;
                        ((InterfaceC19384j1) obj).mo49476f5((String) pair2.first, (String) pair2.second);
                    }
                });
            }
            blockingQueue.clear();
            this.f58639f.set(false);
        }
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43361Ac)).booleanValue()) {
            return;
        }
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.km2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48520e();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final void mo47612E() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43361Ac)).booleanValue()) {
            c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.mm2
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((InterfaceC19371h0) obj).mo48520e();
                }
            });
        }
        c23.m47563a(this.f58638e, new b23() { // from class: com.google.android.gms.internal.ads.sm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19426q1) obj).mo93460i();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.nm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48517L0();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: G0 */
    public final void mo47614G0() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: H */
    public final void mo47615H(mm0 mm0Var, String str, String str2) {
    }

    /* JADX INFO: renamed from: J */
    public final void m57015J(InterfaceC19371h0 interfaceC19371h0) {
        this.f58634a.set(interfaceC19371h0);
    }

    /* JADX INFO: renamed from: K */
    public final void m57016K(ke3 ke3Var) {
        this.f58642i.set(ke3Var);
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
        this.f58639f.set(true);
        this.f58641h.set(false);
    }

    /* JADX INFO: renamed from: O */
    public final void m57017O(InterfaceC19384j1 interfaceC19384j1) {
        this.f58635b.set(interfaceC19384j1);
        this.f58640g.set(true);
        m57014f();
    }

    /* JADX INFO: renamed from: Q */
    public final void m57018Q(InterfaceC19415o2 interfaceC19415o2) {
        this.f58636c.set(interfaceC19415o2);
    }

    /* JADX INFO: renamed from: S */
    public final void m57019S(InterfaceC19389k0 interfaceC19389k0) {
        this.f58637d.set(interfaceC19389k0);
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final void mo47621T() {
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.lm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48516H0();
            }
        });
    }

    /* JADX INFO: renamed from: U */
    public final void m57020U(InterfaceC19426q1 interfaceC19426q1) {
        this.f58638e.set(interfaceC19426q1);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC19371h0 m57021a() {
        return (InterfaceC19371h0) this.f58634a.get();
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final synchronized void mo46416e() {
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.im2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48521i();
            }
        });
        c23.m47563a(this.f58637d, new b23() { // from class: com.google.android.gms.internal.ads.pm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19389k0) obj).mo52278k();
            }
        });
        this.f58641h.set(true);
        m57014f();
    }

    @Override // com.google.android.gms.internal.ads.kh1
    /* JADX INFO: renamed from: g */
    public final void mo47623g(final zzt zztVar) {
        c23.m47563a(this.f58636c, new b23() { // from class: com.google.android.gms.internal.ads.bm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19415o2) obj).mo93557p5(zztVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.hf1
    /* JADX INFO: renamed from: h */
    public final void mo47624h(final zze zzeVar) {
        c23.m47563a(this.f58638e, new b23() { // from class: com.google.android.gms.internal.ads.dm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19426q1) obj).mo93459W5(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: i */
    public final void mo47625i() {
    }

    @Override // p559pd.InterfaceC17454d
    /* JADX INFO: renamed from: j */
    public final synchronized void mo45063j(final String str, final String str2) {
        if (!this.f58639f.get()) {
            c23.m47563a(this.f58635b, new b23() { // from class: com.google.android.gms.internal.ads.cm2
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((InterfaceC19384j1) obj).mo49476f5(str, str2);
                }
            });
            return;
        }
        if (!this.f58644k.offer(new Pair(str, str2))) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("The queue for app events is full, dropping the new event.");
            j22 j22Var = this.f58643j;
            if (j22Var != null) {
                i22 i22VarM51083a = j22Var.m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "dae_action");
                i22VarM51083a.m50570c("dae_name", str);
                i22VarM51083a.m50570c("dae_data", str2);
                i22VarM51083a.m50571d();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: k */
    public final void mo47627k() {
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.gm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48522j();
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public final synchronized InterfaceC19384j1 m57022n() {
        return (InterfaceC19384j1) this.f58635b.get();
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: o */
    public final void mo47629o() {
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.jm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48515G0();
            }
        });
        AtomicReference atomicReference = this.f58638e;
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.qm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19426q1) obj).mo93462p();
            }
        });
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.rm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19426q1) obj).mo93461j();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(final zze zzeVar) {
        b23 b23Var = new b23() { // from class: com.google.android.gms.internal.ads.fm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48518Z(zzeVar);
            }
        };
        AtomicReference atomicReference = this.f58634a;
        c23.m47563a(atomicReference, b23Var);
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.zl2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48519b(zzeVar.zza);
            }
        });
        c23.m47563a(this.f58637d, new b23() { // from class: com.google.android.gms.internal.ads.am2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19389k0) obj).mo52277d5(zzeVar);
            }
        });
        this.f58639f.set(false);
        this.f58644k.clear();
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: t */
    public final void mo47631t() {
        c23.m47563a(this.f58634a, new b23() { // from class: com.google.android.gms.internal.ads.om2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19371h0) obj).mo48523k();
            }
        });
        c23.m47563a(this.f58638e, new b23() { // from class: com.google.android.gms.internal.ads.tm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19426q1) obj).zzc();
            }
        });
        c23.m47563a(this.f58642i, new b23() { // from class: com.google.android.gms.internal.ads.um2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) {
                ((ke3) obj).m51786a();
            }
        });
    }
}

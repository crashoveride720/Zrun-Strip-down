package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.common.internal.C8690k;
import p049ce.AbstractC2191s;
import p049ce.InterfaceC2181i;
import p049ce.InterfaceC2184l;
import p049ce.InterfaceC2186n;
import p515od.C16746b;
import p515od.C16768u;

/* JADX INFO: loaded from: classes4.dex */
public final class nh0 implements InterfaceC2181i, InterfaceC2184l, InterfaceC2186n {

    /* JADX INFO: renamed from: a */
    public final sg0 f53336a;

    /* JADX INFO: renamed from: b */
    public AbstractC2191s f53337b;

    /* JADX INFO: renamed from: c */
    public l80 f53338c;

    public nh0(sg0 sg0Var) {
        this.f53336a = sg0Var;
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: a */
    public final void mo9243a(MediationNativeAdapter mediationNativeAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdOpened.");
        try {
            this.f53336a.mo53493L0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2184l
    /* JADX INFO: renamed from: b */
    public final void mo9238b(MediationInterstitialAdapter mediationInterstitialAdapter, int i10) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 44);
        sb2.append("Adapter called onAdFailedToLoad with error ");
        sb2.append(i10);
        sb2.append(".");
        C0195o.m902a(sb2.toString());
        try {
            this.f53336a.mo53503r0(i10);
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2181i
    /* JADX INFO: renamed from: c */
    public final void mo9232c(MediationBannerAdapter mediationBannerAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdClicked.");
        try {
            this.f53336a.mo53499i();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: d */
    public final void mo9244d(MediationNativeAdapter mediationNativeAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdClosed.");
        try {
            this.f53336a.mo53490G0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: e */
    public final void mo9245e(MediationNativeAdapter mediationNativeAdapter, l80 l80Var) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdLoaded with template id ".concat(String.valueOf(l80Var.m52162b())));
        this.f53338c = l80Var;
        try {
            this.f53336a.mo53492I0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2181i
    /* JADX INFO: renamed from: f */
    public final void mo9233f(MediationBannerAdapter mediationBannerAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdLoaded.");
        try {
            this.f53336a.mo53492I0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2181i
    /* JADX INFO: renamed from: g */
    public final void mo9234g(MediationBannerAdapter mediationBannerAdapter, C16746b c16746b) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        int iM83866a = c16746b.m83866a();
        String strM83868c = c16746b.m83868c();
        String strM83867b = c16746b.m83867b();
        int length = String.valueOf(iM83866a).length();
        StringBuilder sb2 = new StringBuilder(length + 71 + String.valueOf(strM83868c).length() + 15 + String.valueOf(strM83867b).length());
        sb2.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb2.append(iM83866a);
        sb2.append(". ErrorMessage: ");
        sb2.append(strM83868c);
        sb2.append(". ErrorDomain: ");
        sb2.append(strM83867b);
        C0195o.m902a(sb2.toString());
        try {
            this.f53336a.mo53498a1(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: h */
    public final void mo9246h(MediationNativeAdapter mediationNativeAdapter, l80 l80Var, String str) {
        try {
            this.f53336a.mo53504t5(l80Var.m52161a(), str);
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2181i
    /* JADX INFO: renamed from: i */
    public final void mo9235i(MediationBannerAdapter mediationBannerAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdOpened.");
        try {
            this.f53336a.mo53493L0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: j */
    public final void mo9247j(MediationNativeAdapter mediationNativeAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        AbstractC2191s abstractC2191s = this.f53337b;
        if (this.f53338c == null) {
            if (abstractC2191s == null) {
                C0195o.m910i("#007 Could not call remote method.", null);
                return;
            } else if (!abstractC2191s.m9282n()) {
                C0195o.m902a("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                return;
            }
        }
        C0195o.m902a("Adapter called onAdImpression.");
        try {
            this.f53336a.mo49751J0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2181i
    /* JADX INFO: renamed from: k */
    public final void mo9236k(MediationBannerAdapter mediationBannerAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdClosed.");
        try {
            this.f53336a.mo53490G0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: l */
    public final void mo9248l(MediationNativeAdapter mediationNativeAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        AbstractC2191s abstractC2191s = this.f53337b;
        if (this.f53338c == null) {
            if (abstractC2191s == null) {
                C0195o.m910i("#007 Could not call remote method.", null);
                return;
            } else if (!abstractC2191s.m9281m()) {
                C0195o.m902a("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                return;
            }
        }
        C0195o.m902a("Adapter called onAdClicked.");
        try {
            this.f53336a.mo53499i();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2181i
    /* JADX INFO: renamed from: m */
    public final void mo9237m(MediationBannerAdapter mediationBannerAdapter, String str, String str2) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAppEvent.");
        try {
            this.f53336a.mo53500j3(str, str2);
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2184l
    /* JADX INFO: renamed from: n */
    public final void mo9239n(MediationInterstitialAdapter mediationInterstitialAdapter, C16746b c16746b) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        int iM83866a = c16746b.m83866a();
        String strM83868c = c16746b.m83868c();
        String strM83867b = c16746b.m83867b();
        int length = String.valueOf(iM83866a).length();
        StringBuilder sb2 = new StringBuilder(length + 71 + String.valueOf(strM83868c).length() + 15 + String.valueOf(strM83867b).length());
        sb2.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb2.append(iM83866a);
        sb2.append(". ErrorMessage: ");
        sb2.append(strM83868c);
        sb2.append(". ErrorDomain: ");
        sb2.append(strM83867b);
        C0195o.m902a(sb2.toString());
        try {
            this.f53336a.mo53498a1(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: o */
    public final void mo9249o(MediationNativeAdapter mediationNativeAdapter, C16746b c16746b) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        int iM83866a = c16746b.m83866a();
        String strM83868c = c16746b.m83868c();
        String strM83867b = c16746b.m83867b();
        int length = String.valueOf(iM83866a).length();
        StringBuilder sb2 = new StringBuilder(length + 71 + String.valueOf(strM83868c).length() + 15 + String.valueOf(strM83867b).length());
        sb2.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb2.append(iM83866a);
        sb2.append(". ErrorMessage: ");
        sb2.append(strM83868c);
        sb2.append(". ErrorDomain: ");
        sb2.append(strM83867b);
        C0195o.m902a(sb2.toString());
        try {
            this.f53336a.mo53498a1(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2184l
    /* JADX INFO: renamed from: p */
    public final void mo9240p(MediationInterstitialAdapter mediationInterstitialAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdLoaded.");
        try {
            this.f53336a.mo53492I0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2184l
    /* JADX INFO: renamed from: q */
    public final void mo9241q(MediationInterstitialAdapter mediationInterstitialAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdClosed.");
        try {
            this.f53336a.mo53490G0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2186n
    /* JADX INFO: renamed from: r */
    public final void mo9250r(MediationNativeAdapter mediationNativeAdapter, AbstractC2191s abstractC2191s) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdLoaded.");
        this.f53337b = abstractC2191s;
        if (!(mediationNativeAdapter instanceof AdMobAdapter)) {
            C16768u c16768u = new C16768u();
            c16768u.m83936b(new bh0());
            if (abstractC2191s != null && abstractC2191s.m9287s()) {
                abstractC2191s.m9264H(c16768u);
            }
        }
        try {
            this.f53336a.mo53492I0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p049ce.InterfaceC2184l
    /* JADX INFO: renamed from: s */
    public final void mo9242s(MediationInterstitialAdapter mediationInterstitialAdapter) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        C0195o.m902a("Adapter called onAdOpened.");
        try {
            this.f53336a.mo53493L0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC2191s m53472t() {
        return this.f53337b;
    }

    /* JADX INFO: renamed from: u */
    public final l80 m53473u() {
        return this.f53338c;
    }
}

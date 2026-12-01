package com.google.ads.mediation;

import ae.C0186f;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import be.AbstractC1586a;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.Iterator;
import java.util.Set;
import p049ce.InterfaceC2177e;
import p049ce.InterfaceC2181i;
import p049ce.InterfaceC2184l;
import p049ce.InterfaceC2186n;
import p049ce.InterfaceC2188p;
import p049ce.InterfaceC2190r;
import p049ce.InterfaceC2192t;
import p515od.C16753f;
import p515od.C16754g;
import p515od.C16756i;
import p680vd.C19466x;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter, InterfaceC2190r, InterfaceC2192t {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private C16753f adLoader;
    protected AdView mAdView;
    protected AbstractC1586a mInterstitialAd;

    public C16754g buildAdRequest(Context context, InterfaceC2177e interfaceC2177e, Bundle bundle, Bundle bundle2) {
        C16754g.a aVar = new C16754g.a();
        Set<String> setMo9231d = interfaceC2177e.mo9231d();
        if (setMo9231d != null) {
            Iterator<String> it = setMo9231d.iterator();
            while (it.hasNext()) {
                aVar.m83857b(it.next());
            }
        }
        if (interfaceC2177e.mo9230c()) {
            C19466x.m93622a();
            aVar.m83863h(C0186f.m855f(context));
        }
        if (interfaceC2177e.mo9228a() != -1) {
            aVar.m83864i(interfaceC2177e.mo9228a() == 1);
        }
        aVar.m83865j(interfaceC2177e.mo9229b());
        aVar.m83858c(AdMobAdapter.class, buildExtrasBundle(bundle, bundle2));
        return aVar.m83885k();
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public AbstractC1586a getInterstitialAd() {
        return this.mInterstitialAd;
    }

    @Override // p049ce.InterfaceC2192t
    public InterfaceC19475y2 getVideoController() {
        AdView adView = this.mAdView;
        if (adView != null) {
            return adView.m45542e().m83937c();
        }
        return null;
    }

    public C16753f.a newAdLoader(Context context, String str) {
        return new C16753f.a(context, str);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.m83910a();
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    @Override // p049ce.InterfaceC2190r
    public void onImmersiveModeUpdated(boolean z10) {
        AbstractC1586a abstractC1586a = this.mInterstitialAd;
        if (abstractC1586a != null) {
            abstractC1586a.mo8276d(z10);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.m83912c();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.m83913d();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, InterfaceC2181i interfaceC2181i, Bundle bundle, C16756i c16756i, InterfaceC2177e interfaceC2177e, Bundle bundle2) {
        AdView adView = new AdView(context);
        this.mAdView = adView;
        adView.setAdSize(new C16756i(c16756i.m83890c(), c16756i.m83888a()));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new C8529b(this, interfaceC2181i));
        this.mAdView.m83911b(buildAdRequest(context, interfaceC2177e, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, InterfaceC2184l interfaceC2184l, Bundle bundle, InterfaceC2177e interfaceC2177e, Bundle bundle2) {
        AbstractC1586a.m8273b(context, getAdUnitId(bundle), buildAdRequest(context, interfaceC2177e, bundle2, bundle), new C8530c(this, interfaceC2184l));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, InterfaceC2186n interfaceC2186n, Bundle bundle, InterfaceC2188p interfaceC2188p, Bundle bundle2) {
        C8532e c8532e = new C8532e(this, interfaceC2186n);
        C16753f.a aVarNewAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        aVarNewAdLoader.m83879c(c8532e);
        aVarNewAdLoader.m83883g(interfaceC2188p.mo9254r());
        aVarNewAdLoader.m83880d(interfaceC2188p.mo9253q());
        if (interfaceC2188p.mo9255s()) {
            aVarNewAdLoader.m83881e(c8532e);
        }
        if (interfaceC2188p.mo9251k()) {
            for (String str : interfaceC2188p.mo9252p().keySet()) {
                aVarNewAdLoader.m83882f(str, c8532e, true != ((Boolean) interfaceC2188p.mo9252p().get(str)).booleanValue() ? null : c8532e);
            }
        }
        C16753f c16753fM83877a = aVarNewAdLoader.m83877a();
        this.adLoader = c16753fM83877a;
        c16753fM83877a.m83874a(buildAdRequest(context, interfaceC2188p, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        AbstractC1586a abstractC1586a = this.mInterstitialAd;
        if (abstractC1586a != null) {
            abstractC1586a.mo8277e(null);
        }
    }
}

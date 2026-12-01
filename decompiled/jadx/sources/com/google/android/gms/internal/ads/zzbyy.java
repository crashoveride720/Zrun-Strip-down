package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import p049ce.InterfaceC2177e;
import p049ce.InterfaceC2184l;
import p501o.C16619d;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbyy implements MediationInterstitialAdapter {

    /* JADX INFO: renamed from: a */
    public Activity f61629a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2184l f61630b;

    /* JADX INFO: renamed from: c */
    public Uri f61631c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity m58853a() {
        return this.f61629a;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2184l m58854b() {
        return this.f61630b;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onDestroy() {
        C0195o.m902a("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onPause() {
        C0195o.m902a("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onResume() {
        C0195o.m902a("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, InterfaceC2184l interfaceC2184l, Bundle bundle, InterfaceC2177e interfaceC2177e, Bundle bundle2) {
        this.f61630b = interfaceC2184l;
        if (interfaceC2184l == null) {
            C0195o.m907f("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            C0195o.m907f("AdMobCustomTabs can only work with Activity context. Bailing out.");
            this.f61630b.mo9238b(this, 0);
            return;
        }
        if (!d50.m48062a(context)) {
            C0195o.m907f("Default browser does not support custom tabs. Bailing out.");
            this.f61630b.mo9238b(this, 0);
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            C0195o.m907f("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            this.f61630b.mo9238b(this, 0);
        } else {
            this.f61629a = (Activity) context;
            this.f61631c = Uri.parse(string);
            this.f61630b.mo9240p(this);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        C16619d c16619dM83286a = new C16619d.d().m83286a();
        c16619dM83286a.f86409a.setData(this.f61631c);
        C21148d2.f102776l.post(new zi0(this, new AdOverlayInfoParcel(new zzc(c16619dM83286a.f86409a, null), null, new yi0(this), null, new VersionInfoParcel(0, 0, false), null, null, "")));
        C19070s.m92446l().m57507h();
    }
}

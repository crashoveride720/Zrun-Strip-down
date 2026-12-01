package com.google.android.gms.ads.mediation.customevent;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.common.annotation.KeepName;
import de.C13068e;
import de.C13069f;
import de.C13070g;
import p049ce.InterfaceC2177e;
import p049ce.InterfaceC2181i;
import p049ce.InterfaceC2184l;
import p049ce.InterfaceC2186n;
import p049ce.InterfaceC2188p;
import p515od.C16746b;
import p515od.C16756i;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public final class CustomEventAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {

    /* JADX INFO: renamed from: e */
    public static final C16746b f42171e = new C16746b(0, "Could not instantiate custom event adapter", "com.google.android.gms.ads");

    /* JADX INFO: renamed from: a */
    public View f42172a;

    /* JADX INFO: renamed from: b */
    public CustomEventBanner f42173b;

    /* JADX INFO: renamed from: c */
    public CustomEventInterstitial f42174c;

    /* JADX INFO: renamed from: d */
    public CustomEventNative f42175d;

    /* JADX INFO: renamed from: a */
    public static Object m45570a(Class cls, String str) {
        try {
            if (str != null) {
                return cls.cast(Class.forName(str).getDeclaredConstructor(null).newInstance(null));
            }
            throw null;
        } catch (Throwable th2) {
            String message = th2.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(message).length());
            sb2.append("Could not instantiate custom event adapter: ");
            sb2.append(str);
            sb2.append(". ");
            sb2.append(message);
            C0195o.m907f(sb2.toString());
            return null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.f42172a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        CustomEventBanner customEventBanner = this.f42173b;
        if (customEventBanner != null) {
            customEventBanner.onDestroy();
        }
        CustomEventInterstitial customEventInterstitial = this.f42174c;
        if (customEventInterstitial != null) {
            customEventInterstitial.onDestroy();
        }
        CustomEventNative customEventNative = this.f42175d;
        if (customEventNative != null) {
            customEventNative.onDestroy();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        CustomEventBanner customEventBanner = this.f42173b;
        if (customEventBanner != null) {
            customEventBanner.onPause();
        }
        CustomEventInterstitial customEventInterstitial = this.f42174c;
        if (customEventInterstitial != null) {
            customEventInterstitial.onPause();
        }
        CustomEventNative customEventNative = this.f42175d;
        if (customEventNative != null) {
            customEventNative.onPause();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p049ce.InterfaceC2178f, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        CustomEventBanner customEventBanner = this.f42173b;
        if (customEventBanner != null) {
            customEventBanner.onResume();
        }
        CustomEventInterstitial customEventInterstitial = this.f42174c;
        if (customEventInterstitial != null) {
            customEventInterstitial.onResume();
        }
        CustomEventNative customEventNative = this.f42175d;
        if (customEventNative != null) {
            customEventNative.onResume();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, InterfaceC2181i interfaceC2181i, Bundle bundle, C16756i c16756i, InterfaceC2177e interfaceC2177e, Bundle bundle2) {
        CustomEventBanner customEventBanner = (CustomEventBanner) m45570a(CustomEventBanner.class, bundle.getString("class_name"));
        this.f42173b = customEventBanner;
        if (customEventBanner == null) {
            interfaceC2181i.mo9234g(this, f42171e);
            return;
        }
        Bundle bundle3 = bundle2 == null ? null : bundle2.getBundle(bundle.getString("class_name"));
        CustomEventBanner customEventBanner2 = this.f42173b;
        customEventBanner2.getClass();
        customEventBanner2.requestBannerAd(context, new C13068e(this, interfaceC2181i), bundle.getString("parameter"), c16756i, interfaceC2177e, bundle3);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, InterfaceC2184l interfaceC2184l, Bundle bundle, InterfaceC2177e interfaceC2177e, Bundle bundle2) {
        CustomEventInterstitial customEventInterstitial = (CustomEventInterstitial) m45570a(CustomEventInterstitial.class, bundle.getString("class_name"));
        this.f42174c = customEventInterstitial;
        if (customEventInterstitial == null) {
            interfaceC2184l.mo9239n(this, f42171e);
            return;
        }
        Bundle bundle3 = bundle2 == null ? null : bundle2.getBundle(bundle.getString("class_name"));
        CustomEventInterstitial customEventInterstitial2 = this.f42174c;
        customEventInterstitial2.getClass();
        customEventInterstitial2.requestInterstitialAd(context, new C13069f(this, this, interfaceC2184l), bundle.getString("parameter"), interfaceC2177e, bundle3);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, InterfaceC2186n interfaceC2186n, Bundle bundle, InterfaceC2188p interfaceC2188p, Bundle bundle2) {
        CustomEventNative customEventNative = (CustomEventNative) m45570a(CustomEventNative.class, bundle.getString("class_name"));
        this.f42175d = customEventNative;
        if (customEventNative == null) {
            interfaceC2186n.mo9249o(this, f42171e);
            return;
        }
        Bundle bundle3 = bundle2 == null ? null : bundle2.getBundle(bundle.getString("class_name"));
        CustomEventNative customEventNative2 = this.f42175d;
        customEventNative2.getClass();
        customEventNative2.requestNativeAd(context, new C13070g(this, interfaceC2186n), bundle.getString("parameter"), interfaceC2188p, bundle3);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        CustomEventInterstitial customEventInterstitial = this.f42174c;
        if (customEventInterstitial != null) {
            customEventInterstitial.showInterstitial();
        }
    }
}

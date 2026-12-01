package com.google.android.gms.ads.mediation.rtb;

import android.os.RemoteException;
import ee.C13336a;
import ee.InterfaceC13337b;
import p049ce.AbstractC2173a;
import p049ce.AbstractC2191s;
import p049ce.C2179g;
import p049ce.C2180h;
import p049ce.C2183k;
import p049ce.C2185m;
import p049ce.C2187o;
import p049ce.InterfaceC2176d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RtbAdapter extends AbstractC2173a {
    public abstract void collectSignals(C13336a c13336a, InterfaceC13337b interfaceC13337b);

    public void loadRtbAppOpenAd(C2179g c2179g, InterfaceC2176d<Object, Object> interfaceC2176d) {
        loadAppOpenAd(c2179g, interfaceC2176d);
    }

    public void loadRtbBannerAd(C2180h c2180h, InterfaceC2176d<Object, Object> interfaceC2176d) {
        loadBannerAd(c2180h, interfaceC2176d);
    }

    public void loadRtbInterstitialAd(C2183k c2183k, InterfaceC2176d<Object, Object> interfaceC2176d) {
        loadInterstitialAd(c2183k, interfaceC2176d);
    }

    @Deprecated
    public void loadRtbNativeAd(C2185m c2185m, InterfaceC2176d<AbstractC2191s, Object> interfaceC2176d) {
        loadNativeAd(c2185m, interfaceC2176d);
    }

    public void loadRtbNativeAdMapper(C2185m c2185m, InterfaceC2176d<Object, Object> interfaceC2176d) throws RemoteException {
        loadNativeAdMapper(c2185m, interfaceC2176d);
    }

    public void loadRtbRewardedAd(C2187o c2187o, InterfaceC2176d<Object, Object> interfaceC2176d) {
        loadRewardedAd(c2187o, interfaceC2176d);
    }

    public void loadRtbRewardedInterstitialAd(C2187o c2187o, InterfaceC2176d<Object, Object> interfaceC2176d) {
        loadRewardedInterstitialAd(c2187o, interfaceC2176d);
    }
}

package p049ce;

import android.content.Context;
import android.os.RemoteException;
import java.util.List;
import p515od.C16746b;
import p515od.C16767t;

/* JADX INFO: renamed from: ce.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2173a {
    public abstract C16767t getSDKVersionInfo();

    public abstract C16767t getVersionInfo();

    public abstract void initialize(Context context, InterfaceC2174b interfaceC2174b, List<C2182j> list);

    public void loadAppOpenAd(C2179g c2179g, InterfaceC2176d<Object, Object> interfaceC2176d) {
        interfaceC2176d.mo9227a(new C16746b(7, getClass().getSimpleName().concat(" does not support app open ads."), "com.google.android.gms.ads"));
    }

    public void loadBannerAd(C2180h c2180h, InterfaceC2176d<Object, Object> interfaceC2176d) {
        interfaceC2176d.mo9227a(new C16746b(7, getClass().getSimpleName().concat(" does not support banner ads."), "com.google.android.gms.ads"));
    }

    public void loadInterstitialAd(C2183k c2183k, InterfaceC2176d<Object, Object> interfaceC2176d) {
        interfaceC2176d.mo9227a(new C16746b(7, getClass().getSimpleName().concat(" does not support interstitial ads."), "com.google.android.gms.ads"));
    }

    @Deprecated
    public void loadNativeAd(C2185m c2185m, InterfaceC2176d<AbstractC2191s, Object> interfaceC2176d) {
        interfaceC2176d.mo9227a(new C16746b(7, getClass().getSimpleName().concat(" does not support native ads."), "com.google.android.gms.ads"));
    }

    public void loadNativeAdMapper(C2185m c2185m, InterfaceC2176d<Object, Object> interfaceC2176d) throws RemoteException {
        throw new RemoteException("Method is not found");
    }

    public void loadRewardedAd(C2187o c2187o, InterfaceC2176d<Object, Object> interfaceC2176d) {
        interfaceC2176d.mo9227a(new C16746b(7, getClass().getSimpleName().concat(" does not support rewarded ads."), "com.google.android.gms.ads"));
    }

    public void loadRewardedInterstitialAd(C2187o c2187o, InterfaceC2176d<Object, Object> interfaceC2176d) {
        interfaceC2176d.mo9227a(new C16746b(7, getClass().getSimpleName().concat(" does not support rewarded interstitial ads."), "com.google.android.gms.ads"));
    }
}
